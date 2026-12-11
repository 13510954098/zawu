package com.v2ray.ang.service

import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.v2ray.ang.AppConfig
import com.v2ray.ang.core.CoreConfigManager
import com.v2ray.ang.core.CoreNativeManager
import com.v2ray.ang.handler.MmkvManager
import com.v2ray.ang.handler.SettingsManager
import com.v2ray.ang.util.LogUtil
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicInteger

/**
 * 批量真连接延迟测试：每个节点连续测 [rounds] 轮，逐节点记录每轮毫秒数，
 * 结果写成 CSV（Download/realdelay/ 或应用私有目录），并把最小值回写到节点延迟。
 *
 * 复用 App 自身链路：CoreConfigManager.getV2rayConfig4Speedtest + CoreNativeManager.measureOutboundDelay，
 * 与「测试真连接延迟」完全同一条测法，只是重复多轮并落盘。
 */
object BatchRealdelay {

    data class Target(
        val guid: String,
        val server: String,
        val port: String,
        val remarks: String,
    )

    fun run(
        context: Context,
        targets: List<Target>,
        rounds: Int = 3,
        concurrency: Int = 8,
    ): String {
        if (targets.isEmpty()) return "没有可测节点"
        if (rounds < 1) return "轮次无效"

        CoreNativeManager.initCoreEnv(context)
        val testUrl = SettingsManager.getDelayTestUrl()
        val total = targets.size
        val done = AtomicInteger(0)
        val results = ConcurrentHashMap<Int, LongArray>()
        val threads = concurrency.coerceIn(1, 32)

        val pool = Executors.newFixedThreadPool(threads)
        try {
            targets.forEachIndexed { index, target ->
                pool.execute {
                    val delays = LongArray(rounds) { -1L }
                    try {
                        val config = CoreConfigManager.getV2rayConfig4Speedtest(context, target.guid)
                        if (config.status && config.content.isNotEmpty()) {
                            for (i in 0 until rounds) {
                                delays[i] = CoreNativeManager.measureOutboundDelay(config.content, testUrl)
                            }
                        }
                    } catch (e: Throwable) {
                        LogUtil.e(AppConfig.TAG, "batch realdelay failed: ${target.server}", e)
                    }
                    results[index] = delays
                    val finished = done.incrementAndGet()
                    if (finished % 200 == 0) {
                        LogUtil.i(AppConfig.TAG, "batch realdelay progress: $finished / $total")
                    }
                }
            }
            pool.shutdown()
            pool.awaitTermination(8, TimeUnit.HOURS)
        } finally {
            pool.shutdownNow()
        }

        val csv = StringBuilder()
        csv.append("server,port")
        for (i in 1..rounds) csv.append(",round${i}_ms")
        csv.append(",ok_rounds,min_ms,remarks\n")

        var tested = 0
        var allOk = 0
        for (index in targets.indices) {
            val target = targets[index]
            val delays = results[index] ?: LongArray(rounds) { -1L }
            tested++
            var ok = 0
            var min = Long.MAX_VALUE
            for (d in delays) {
                if (d > 0) {
                    ok++
                    if (d < min) min = d
                }
            }
            val minValue = if (min == Long.MAX_VALUE) -1L else min
            if (ok == rounds) allOk++
            if (minValue > 0) {
                MmkvManager.encodeServerTestDelayMillis(target.guid, minValue)
            }
            csv.append(escape(target.server)).append(',').append(escape(target.port))
            for (d in delays) csv.append(',').append(d)
            csv.append(',').append(ok).append(',').append(minValue)
            csv.append(',').append(escape(target.remarks)).append('\n')
        }

        val stamp = SimpleDateFormat("yyyyMMdd'T'HHmmss'Z'", Locale.US).apply {
            timeZone = TimeZone.getTimeZone("UTC")
        }.format(Date())
        val fileName = "realdelay_$stamp.csv"
        val saved = saveCsv(context, fileName, csv.toString())
        return "三连测完成：$tested 个节点，三轮全通 $allOk 个，CSV → $saved"
    }

    private fun escape(value: String): String {
        if (value.isEmpty()) return ""
        return if (value.any { it == ',' || it == '"' || it == '\n' || it == '\r' }) {
            "\"" + value.replace("\"", "\"\"") + "\""
        } else {
            value
        }
    }

    private fun saveCsv(context: Context, fileName: String, content: String): String {
        val bytes = content.toByteArray(Charsets.UTF_8)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            try {
                val values = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(MediaStore.MediaColumns.MIME_TYPE, "text/csv")
                    put(
                        MediaStore.MediaColumns.RELATIVE_PATH,
                        Environment.DIRECTORY_DOWNLOADS + File.separator + "realdelay"
                    )
                }
                val uri = context.contentResolver.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, values)
                if (uri != null) {
                    context.contentResolver.openOutputStream(uri)?.use { it.write(bytes) }
                    return "下载/realdelay/$fileName"
                }
            } catch (e: Throwable) {
                LogUtil.e(AppConfig.TAG, "save to Download failed, fallback to app dir", e)
            }
        }
        val base = context.getExternalFilesDir(null) ?: context.filesDir
        val dir = File(base, "realdelay")
        if (!dir.exists()) dir.mkdirs()
        val file = File(dir, fileName)
        file.writeText(content, Charsets.UTF_8)
        return file.absolutePath
    }
}
