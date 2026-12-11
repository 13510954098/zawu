package com.v2ray.ang.service

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.ContentValues
import android.content.Context
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import androidx.core.app.NotificationCompat
import com.v2ray.ang.AppConfig
import com.v2ray.ang.R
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
import java.util.concurrent.atomic.AtomicLong

/**
 * 批量真连接延迟测试：每个节点连续测 [rounds] 轮，逐节点记录每轮毫秒数，
 * 结果写成 CSV（Download/realdelay/ 或应用私有目录），并把最小值回写到节点延迟。
 *
 * 复用 App 自身链路：CoreConfigManager.getV2rayConfig4Speedtest + CoreNativeManager.measureOutboundDelay，
 * 与「测试真连接延迟」完全同一条测法，只是重复多轮并落盘。进度在通知栏实时显示。
 */
object BatchRealdelay {

    private const val CHANNEL_ID = "realdelay_progress"
    private const val NOTIFICATION_ID = 524401
    private const val PROGRESS_INTERVAL_MS = 800L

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
        val fullOk = AtomicInteger(0)
        val lastNotify = AtomicLong(0L)
        val results = ConcurrentHashMap<Int, LongArray>()
        val threads = concurrency.coerceIn(1, 32)

        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
        ensureChannel(context, manager)
        showProgress(context, manager, 0, total, 0, "准备中")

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
                    var ok = 0
                    for (d in delays) if (d > 0) ok++
                    if (ok == rounds) fullOk.incrementAndGet()
                    val finished = done.incrementAndGet()
                    val now = System.currentTimeMillis()
                    val last = lastNotify.get()
                    if (now - last >= PROGRESS_INTERVAL_MS && lastNotify.compareAndSet(last, now)) {
                        showProgress(context, manager, finished, total, fullOk.get(), "测速中")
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
        cancelProgress(manager)
        return "三连测完成：$tested 个节点，三轮全通 $allOk 个，CSV → $saved"
    }

    private fun ensureChannel(context: Context, manager: NotificationManager?) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && manager != null) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                context.getString(R.string.app_name),
                NotificationManager.IMPORTANCE_LOW
            )
            channel.setShowBadge(false)
            manager.createNotificationChannel(channel)
        }
    }

    private fun showProgress(
        context: Context,
        manager: NotificationManager?,
        done: Int,
        total: Int,
        allOk: Int,
        title: String,
    ) {
        if (manager == null) return
        val percent = if (total <= 0) 0 else (done * 100 / total).coerceIn(0, 100)
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(android.R.drawable.stat_sys_download)
            .setContentTitle("真延迟三连测 · $title")
            .setContentText("$done / $total　三轮全通 $allOk")
            .setProgress(100, percent, false)
            .setOngoing(true)
            .setOnlyAlertOnce(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .build()
        try {
            manager.notify(NOTIFICATION_ID, notification)
        } catch (e: Throwable) {
            LogUtil.e(AppConfig.TAG, "notify progress failed", e)
        }
    }

    private fun cancelProgress(manager: NotificationManager?) {
        try {
            manager?.cancel(NOTIFICATION_ID)
        } catch (e: Throwable) {
            LogUtil.e(AppConfig.TAG, "cancel progress notification failed", e)
        }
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
