# DeepSeek 官方 Android APP 逆向分析报告（v2.10.4）

- 目标：`com.deepseek.chat`（DeepSeek 官方 Android 客户端）
- 版本：versionName `2.10.4` / versionCode `309`（minSdk 24，targetSdk 36）
- 分析分支：`re/deepseek-20261219`（zawu 仓库）
- 日期：2026-12-19
- 方法：静态（apktool + jadx 全量反编译 + REA/反编译关键 native 函数 + Unicorn 指令级仿真）+ 动态（GitHub Actions runner 上的 Android 11/API 30 x86_64 模拟器 + mitmproxy + tcpdump）

> 合规说明：本报告不含任何密钥/凭据明文。Manifest `meta-data` 中的 `custom-AppKey` / `custom-AppSecret` 值已打码；动态抓包证据中 `authorization` / `cookie` / `x-request-encryption-key` 等敏感头在采集脚本里即替换为 `<masked>`。APK 二进制不入库，仅记录哈希。

---

## 1. 摘要（结论先行）

| 主题 | 结论 |
|---|---|
| 样本 | 22,552,990 B，SHA-256 `64cc85172161d1f0a2964d0222f726f530af7c0aa21b7d78451047cf8a05a82f`；仅 `arm64-v8a`（16 个 .so）；v2-only 签名（RSA-2048 + SHA-256，自签名，CN=DeepSeek，有效期至 2052-03-22） |
| 代码形态 | Kotlin + Jetpack Compose；R8 混淆（15,980 个类里 13,675 个是 `defpackage` 单字母顶层类，仅保留 27 个 `com.deepseek.*` 类）；网络栈 Ktor Client + OkHttp 引擎 |
| 主 API host | `chat.deepseek.com`（默认头 `x-client-platform: android`、`x-client-version: 2.10.4`、`x-client-bundle-id: com.deepseek.chat`…） |
| 认证 | `Authorization: Bearer <token>`（Ktor Bearer Auth Provider `mp0.java`），历史残留 `x-auth-token` 头多处 |
| PoW 反爬（核心） | `DeepSeekHashV1`：**改版 SHA3-256**——海绵结构不变（rate=136，域分隔 0x06/末字节 0x80），但 Keccak-f[1600] **只跑标准 24 轮中的后 23 轮（RC[1..23]，跳过第 0 轮）**；输入 `"{salt}_{expire_at}_{answer}"`，在 `[0, difficulty)` 找最小 `answer` 使摘要等于 32 字节 challenge。native 实现 `librscrypto.so`，**已用 Unicorn 仿真 native 函数并交叉验证通过**，纯 Python 复现见 `deepseek-re/pow/deepseek_pow.py` |
| Challenge 流程 | 请求被挑战 → `et1.java`（ChallengePlugin）在 PoW 与 hCaptcha 之间二选一 → 重试时注入 `X-DS-PoW-Response` / `X-DS-Challenge-Response` / `X-DS-Guest-Pow-Response`；挑战端点 `/api/v0/chat/create_pow_challenge`、`/api/v0/users/create_guest_challenge`；另有 PoW 预取任务 `qi2.java`（MMKV 键 `kv_settings_pow_prefetch*`） |
| 遥测加密 | `/api/v0/telemetry`：JSON → gzip → 随机 16B AES key + 16B IV 做 AES-CBC/PKCS5；key||IV 用 RSA-OAEP(SHA-256,MGF1-SHA256) 包裹后 base64 放 `x-request-encryption-key`；`x-ds-compression: gzip` |
| 第三方 SDK | 腾讯 LiteAV/TRTC/RTMP（音视频通话）、WCDB（4.3MB）、MMKV、微信 OpenSDK、极光一键登录 `cn.fly`、数美风控 `com.ishumei.smantifraud`、hCaptcha（siteKey `352e5376-f2cc-43fe-a744-e51640449610`）、ByteDance APM+/applog/Volc 日志、Google 登录 |
| TLS | 反编译源码中**未发现业务侧 CertificatePinner**（只有 OkHttp 库自带类 `li8.java`）；Manifest `network_security_config`：基础配置 `cleartextTrafficPermitted=true` 但只信任系统 CA，`debug-overrides` 才信任用户 CA |
| 动态（runner） | API 30 x86_64 模拟器（自带 ARM64 转译）可安装并启动到 “Welcome to DeepSeek … Agree/Disagree” 弹窗，自动点中 Agree；系统 CA 用 `mount --bind` 成功注入；但数美 SDK 原生线程（`sm-thread-http*`）在 `libndk_translation` JNI 蹦床里调 `java.io.File.exists → getFilesDir` 时**稳定 SIGSEGV**（~7–30s），App 无法越过弹窗继续。详见第 12 节 |

---

## 2. 样本与签名

| 项 | 值 |
|---|---|
| 下载地址 | `https://download.deepseek.com/apk/deepseek.apk`（官方域名） |
| 大小 / SHA-256 | 22,552,990 B / `64cc85172161d1f0a2964d0222f726f530af7c0aa21b7d78451047cf8a05a82f` |
| 包名 / 版本 | `com.deepseek.chat`，versionName 2.10.4，versionCode 309 |
| SDK | minSdk 24，targetSdk 36 |
| ABI | 仅 `arm64-v8a` |
| 签名方案 | APK Signature Scheme v2（无 v1/v3），RSA-2048 + SHA-256 |
| 证书 SHA-256 | `c6893c5368f7b5122fecdafc6c4ecf49e0b3dc4e42bd166cdb646907788c7ffa` |
| Subject / Issuer | `C=cn, ST=zhejiang, L=hangzhou, O=DeepSeek, OU=DeepSeek, CN=DeepSeek`（自签名） |
| 序列号 / 有效期 | `478EA09C194ED805` / 2024-11-04 → 2052-03-22 |

---

## 3. 应用结构、混淆与技术栈

- 3 个 DEX：`classes.dex` 13.29 MB（12,555 类）、`classes2.dex` 2.53 MB（3,281 类）、`classes3.dex` 0.26 MB（144 类），合计 **15,980 个类**。
- R8 混淆：13,675 个顶层单字母类（`defpackage/*`），仅 27 个 `com.deepseek.*` 类保留原名：`App`、`MainActivity`、`crypto.PowCalculator`、若干 WebView/分享相关类等。
- UI：Jetpack Compose（含 androidx compose tracing receiver）；Kotlin 协程。
- 网络：Ktor Client（OkHttp 引擎），另有 OkHttp 直接调用与 WebSocket（`/api/v0/asr/ws`）。
- JADX 全量反编译：14,434 个 .java（约 93 MB），失败 70 个类（混淆/反射重度处）。
- runner 复算结果：`static/<TS>/static-summary.md`（`deepseek-re/scripts/static_summary.py` 生成，可重复）。

### 3.1 非混淆 SDK 包分布（Top）

| 包 | 类数 | 说明 |
|---|---|---|
| `com/tencent/liteav`, `com/tencent/trtc`, `com/tencent/rtmp`, `com/tencent/live2` | 457 + 143 + 51 + 45 | 腾讯云音视频通话（RTC） |
| `cn/fly/verify`, `cn/fly/commons` | 396 + 105 | 极光认证（一键登录） |
| `com/tencent/wcdb` | 73 | 微信 WCDB（SQLite 封装） |
| `com/tencent/mm` | 217 | 微信 OpenSDK（`wxapi.WXEntryActivity`） |
| `com/ishumei/smantifraud`, `com/ishumei/sdk` | 173 + 20 | 数美风控 SDK |
| `com/apm/insight`, `com/bytedance/apm`, `com/bytedance/applog` | 50 + 28 + 21 | ByteDance APM+ / 日志 |
| `com/hcaptcha/sdk` | 5 | hCaptcha 验证码 |
| `org/scilab`（JLaTeXMath） | 3 | LaTeX 渲染 |
| `org/chromium/support_lib_boundary` | 69 | AndroidX WebKit（WebView 支持库） |

### 3.2 native 库（`lib/arm64-v8a/`，16 个）

`libliteavsdk.so`、`libtxffmpeg.so`、`libtxsoundtouch.so`（腾讯 RTC/FFmpeg）、`libWCDB.so`、`libmmkv.so`、`libEncryptorP.so`、`libapminsighta.so`、`libapminsightb.so`、`libflipped.so`、`libvolc_log.so`、`libsmsdk.so`（数美）、`librscrypto.so`（PoW，Rust + sha3 crate 魔改）、`libc++_shared.so`、`libandroidx.graphics.path.so`、`libimage_processing_util_jni.so`、`libsurface_util_jni.so`

---

## 4. Manifest：权限、导出组件与网络安全配置

- **权限（21 条）**：INTERNET、ACCESS_NETWORK_STATE / ACCESS_WIFI_STATE、CHANGE_NETWORK_STATE / CHANGE_WIFI_STATE、CAMERA、READ_MEDIA_IMAGES、READ_MEDIA_VISUAL_USER_SELECTED、READ_EXTERNAL_STORAGE、WRITE_EXTERNAL_STORAGE（旧）、RECORD_AUDIO、MODIFY_AUDIO_SETTINGS、FOREGROUND_SERVICE、FOREGROUND_SERVICE_MEDIA_PLAYBACK、POST_NOTIFICATIONS、WAKE_LOCK 等。
- 标志：`allowBackup=false`，`largeHeap=true`，`usesCleartextTraffic=false`。
- **network_security_config**：`base-config cleartextTrafficPermitted="true"` 但 `trust-anchors` **仅系统 CA**；`debug-overrides` 才信任 user CA。→ 普通 release 包只认系统证书库。
- **导出组件**：
  - `com.deepseek.chat.MainActivity`（LAUNCHER；VIEW deep link：`com.deepseek.chat://authorized_android`，`dpsk://chat/new`，`dpsk://chat/share`）
  - `wxapi.WXEntryActivity`（微信回调，空 intent-filter 导出）
  - `ShareProxyActivity`（ACTION_SEND / SEND_MULTIPLE 多种 mimeType；VIEW content；PROCESS_TEXT；自定义 action `com.deepseek.chat.action.{NEW_CHAT,OPEN_CHAT,CAMERA_ASK,PICTURE_ASK}`）
  - 3 个快捷设置磁贴服务：`services.tile.{OpenChat,CameraAsk,PictureAsk}TileService`（QS_TILE，受 BIND_QUICK_SETTINGS_TILE 保护）
  - `com.google.android.gms.auth.api.signin.RevocationBoundService`、`com.deepseek.chat.system.ShareResultReceiver`、androidx 的 Compose tracing receiver、ProfileInstallReceiver（受 DUMP 保护）、ConnectedProfilerTracingReceiver
- **Provider**：`AppFileProvider`、`cn.fly.FlyProvider`、`androidx.startup.InitializationProvider`、`JLatexMathInitProvider`、ByteDance `MonitorContentProvider`（authority `com.deepseek.chat.apm`）
- **meta-data（5 条）**：`asset_statements`、`com.google.android.gms.version`、`custom-Https`、`custom-AppKey`（已打码 `<REDACTED>`）、`custom-AppSecret`（`<REDACTED>`）

---

## 5. 域名、端点与 API 路径

### 5.1 DeepSeek 自有域名

| 域名 | 用途/来源 |
|---|---|
| `chat.deepseek.com` | 主 API host（`eja.java` 默认 `azbVar.a="chat.deepseek.com"`） |
| `hif-dliq.deepseek.com/query`、`hif-leim.deepseek.com/query` | `r11.java` case10/11，各 3s 超时；请求头 `x-hif-dliq` / `x-hif-leim`（值来自 `yg5` 的 a/b 字段） |
| `cdn.deepseek.com` | WebView 资源：`client-resource/mobile_report_inject.js`、policies 页面等（出现 24 次） |
| `static.deepseek.com`、`download.deepseek.com` | 静态资源 / 更新包下载 |

### 5.2 第三方 / 遥测域名

- 遥测：`gator.volces.com`、`toblog/klink/tobapplog/abtest.volceapplog.com`、`apmplus.volces.com`、`apm.volccdn.com`、`tab.volces.com`、`databyterangers.com.cn`
- 数美：`fp-it-tracker.fengkongcloud.com/v3/tracker`、`api-device-eur.fengkongcloud.com`、`fp-sa-it-acc.fengkongcloud.com`、`castatic(-dev).fengkongcloud.com`、`captcha.fengkongcloud.cn`
- hCaptcha：`js.hcaptcha.com`
- 一键登录（中国移动/联通/电信）：`wap/rcs/config2.cmpassport.com`、`log2.cmpassport.com:9443`、`msv6.wosms.cn`、`auth.wosms.cn`、`ms.zzx9.cn`、`e.189.cn`
- Google：`accounts.google.com`、`www.googleapis.com`

### 5.3 API 路径（81 条，见 `deepseek-re/api-paths.txt`）

- 对话：`/api/v0/chat/{completion, continue, edit_message, regenerate, resume_stream, stop_stream, history_messages, message_feedback, status}`
- 挑战：`/api/v0/chat/create_pow_challenge`、`/api/v0/users/create_guest_challenge`
- 会话：`/api/v0/chat_session/{create, delete, delete_all, fetch_page, update_title, update_pinned, batch_update_pinned}`
- 语音/TTS：`/api/v0/chat/tts/voice`、`/api/v0/chat/tts/voices`、`/api/v0/asr/ws`（WebSocket）
- 客户端配置：`/api/v0/client/settings`、`/api/v0/client/settings/report`、`/api/v0/client/span`、`/api/v0/check_client_update`、`/api/v0/ip_to_country_code`
- 文件/导出/索引：`/api/v0/file/{fetch_files, fork_file_task, upload_file}`、`/api/v0/download_export_history`、`/api/v0/export_all`、`/api/v0/index/{prepare, query}`
- 分享：`/api/v0/share/{content, create, delete, fork, list}`
- 通话：`/api/v0/call/{config, start, update}`
- 遥测：`/api/v0/telemetry`
- 账号：`/api/v0/users/{login, login_by_mobile_sms, register, register_by_mobile, one_tap_login, logout, logout_all_sessions, unregister, current, settings, update_settings, auth_token/{check_device,list,revoke}, mfa/{create_verification_code,check_verification_code,verify_signature,trusted_device/register,trusted_device/verify}, oauth/{google/authorize,google/login,wechat/login,wechat/bind,wechat/unbind,wechat/mobile_verification,get_token}, create_email_verification_code, create_sms_verification_code, check_email_code, check_sms_code, email_reset_password, mobile_reset_password, rebind_mobile/{start,verify_disabled_old_mobile,finish}, get_birthday, set_birthday, set_minor_mode_mobile}`

---

## 6. 请求头与认证

- 默认头（`eja.java`）：`x-client-platform: android`、`x-client-version: 2.10.4`、`x-client-locale`、`x-client-bundle-id: com.deepseek.chat`、`x-client-timezone-offset`、`x-device-model: Build.MODEL`；`db6.java` 还有更完整的默认头集合。
- 设备标识：`x-device-id`（`qb.java` ← `q04.b()`）、`x-rangers-id`（`zx.a.g()`）、`x-ds-trace-id`、`x-rum-traceparent`、`x-tt-logid`。
- 认证：`Authorization: Bearer <token>`（`mp0.java` 实现 Ktor `BearerAuthProvider`，另 `fc7.java:1019` 直接拼头）；另有大量遗留 `x-auth-token` 头（bsc/csc/md7/oc7/p1d/qc7/rsc 等）。
- 挑战/验证：`X-DS-PoW-Response`、`X-DS-Guest-Pow-Response`、`X-DS-Challenge-Response`（hCaptcha）、`x-debug-recaptcha-challenge`。
- 其它自定义头（共 35 个 `x-*`，完整列表见 `static/<TS>/static-summary.md`）：`x-settings-token`、`x-request-encryption-key`、`x-ds-compression`、`x-ds-sse-heartbeat-timeout-secs`、`x-fetch-after-sec`、`x-file-size`、`x-model-type`、`x-thinking-enabled`、`X-Thinking-Enabled`、`x-server-time`、`X-Auth-Block`、`x-hif-dliq`、`x-hif-leim`、`x-hif-ttl`、`x-ds-served-by`、`x-rum-tracestate`、`x-large`、`x-small`、`x-log` 等。

---

## 7. Challenge 与 PoW 算法（重点）

### 7.1 Java 侧流程

1. 挑战模型 `oaa.java`（Gson 序列化顺序见 `maa.java`）：`algorithm, challenge(hex), salt, signature, difficulty(long), expire_at(long), expire_after(long), target_path(nullable)`。
2. `pzb.java` 取挑战后：若 `oaa.a == "DeepSeekHashV1"` 则调用 `com.deepseek.crypto.PowCalculator.nativeCalculateDeepSeekHashV1Pow(base, challenge, difficulty)`。
3. `sg0.java` 构造 `base = oaa.c + "_" + oaa.f + "_"`（salt + `_` + expire_at + `_`），`challenge = oaa.b`，`difficulty = oaa.e`；结果写入 `le6.java` → `{"salt": oaa.c, "answer": <long>}`，作为 `X-DS-PoW-Response` 重试。
4. 挑战端点：`/api/v0/chat/create_pow_challenge`（`z91.java`）；游客：`/api/v0/users/create_guest_challenge`（`nma.java`）。
5. 预取：`qi2.java` 为 PoW 预取任务；MMKV 键 `kv_settings_pow_prefetch`、`kv_settings_pow_prefetch_count`。
6. `et1.java`（ChallengePlugin，~683 行）决定用 PoW 还是 hCaptcha 应对 401/挑战响应，并在重试时注入对应头。

### 7.2 Native 实现（`librscrypto.so`）

- Rust JNI（字符串可见 `/root/.cargo/git/checkouts/rust-sha3-.../sha3c/src/lib.rs`、`A round_count greater than KECCAK_F_ROUND_COUNT is not supported!`），导出 `Java_com_deepseek_crypto_PowCalculator_nativeCalculateDeepSeekHashV1Pow`（vaddr 0x18e40）。
- REA 反编译核心函数（REA 地址 = ELF vaddr + 0x100000）：
  - `FUN_00119bc0(challenge_hex_ptr, challenge_hex_len, base_ptr, base_len, difficulty)`：核心循环，`answer = 0 … difficulty-1`，计算摘要并与 challenge 解码后的 32 字节比较，相等返回 answer，否则 -1。
  - `FUN_0011a7ec(state, round_count)`：Keccak 轮函数，调用处 `round=0x17=23`。
  - `FUN_0014d950`：UTF-8 / 长度校验。

### 7.3 算法还原

```
base      = f"{salt}_{expire_at}_"
for answer in 0 .. difficulty-1:
    if DS_Hash(base + str(answer)) == bytes.fromhex(challenge):
        return answer
DS_Hash   = SHA3-256 海绵（rate=136，padding 0x06 … 0x80）
            但 Keccak-f[1600] 只执行标准 24 轮中的第 1..23 轮（跳过 RC[0]，即 round index 1..23）
```

### 7.4 Python 复现与验证

- 纯 Python：`deepseek-re/pow/deepseek_pow.py`（`keccak_p(rounds=range(1,24))`、`deepseek_hash`、`solve`、自检向量）
- Unicorn 仿真验证：`deepseek-re/pow/validate_with_unicorn.py <librscrypto.so>`
  - 直接调用 native `FUN_00119bc0`（BASE=0x10000000，按 ELF PT_LOAD 映射，修 RELATIVE/GLOB_DAT 重定位，stub libc：malloc/free/memcpy/memcmp/strlen/__errno/pthread_* 等）
  - 三组向量（本地 VM 与 GitHub runner 均验证）：
    - `('testsalt123', 1766100000, 777, 5000)` → native=777，Python=777（challenge `5adaf9e0207c02fa9cd821b70f5b2c89fa79fdd5cdf6c9e49c4d8d43149f94ea`）
    - `('abc', 1766100001, 5, 100)` → 5
    - `('', 123, 0, 10)` → 0
  - runner 输出：`static/20261219-054746/pow-validate.txt`（6 项 PASS，ALL PASS）

### 7.5 未能验证的部分

- 未能从云端虚拟机直连 `https://chat.deepseek.com/api/v0/users/create_guest_challenge`：请求被华为云 WAF 拦截（HTTP 429，`Error - Request Blocked`，带 `block-event-id` / `HWWAFSESID` cookie），因此没有拿到真实服务端挑战做端到端验证。如需验证，需在可直连网络环境（如 runner 之外、或带合规出口的设备）按同样字段重放。

---

## 8. 遥测加密（`/api/v0/telemetry`）

- 调用链：`zn5.java` → `vn9.java` → `dtc.java` 的 `r(byte[])`。
- 流程：JSON → gzip → `dtc.r(byte[])`：
  1. 随机 16B AES key + 16B IV；`keyblob = key || IV`（32B）
  2. `RSA/ECB/OAEPPadding` + `OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256)` 用 `this.b`（PublicKey）加密 keyblob → base64 → 请求头 `x-request-encryption-key`
  3. 请求体用 `AES/CBC/PKCS5Padding` 加密；头 `x-ds-compression: gzip`
- RSA 公钥（`dtc.this.b`）的配置/下发来源未完全追到（后续可查 `dtc.java` 构造点与 `kv_remote_settings_*`）。

---

## 9. hCaptcha / 数美 / 一键登录

- **hCaptcha**：`bg6.java`（约 2610–2665 行）`HCaptchaConfig.builder().siteKey("352e5376-f2cc-43fe-a744-e51640449610")`；JS 桥 `le5.java`（`@JavascriptInterface`：`getConfig`/`onError`/`onLoaded`/`onOpen`/`onPass`）。
- **数美**：`ge5.java` 为 `com.ishumei.smantifraud` 的 JS 桥（`getDebugInfo`/`getSysDebug`/`getConfig`/`onRecordResultFetched` 等；枚举 DexFile 类名做 MD5 指纹，字符串 `sys_`）；原生库 `libsmsdk.so`；线上域名 `fp-it-tracker.fengkongcloud.com`、`api-device-eur...` 等。
- **一键登录**：`cn.fly`（极光）与运营商网关 `cmpassport.com`、`wosms.cn`、`zzx9.cn`、`e.189.cn` 交互，接口 `/api/v0/users/one_tap_login`。
- **Google 登录**：GMS credentials（`RevocationBoundService`），接口 `/api/v0/users/oauth/google/*`；微信 OAuth `/api/v0/users/oauth/wechat/*`。

---

## 10. WebView 与 JS 桥

- 桥对象：`le5`（hCaptcha）、`q5c`（getUserInfo）、`ge5`（数美）、`t4a`（onRecordResultFetched）、`bj7`/`th7`（onMermaidRendered / onPngBase64Exported）、`jh7`（onImageRenderFailed / onImageRendered）。
- 加载资源：`cdn.deepseek.com/client-resource/mobile_report_inject.js` 及 `assets` 内 `apmplus.hybrid.cn.js`、`mobile_report_inject.js`、`viewer.html/js`、`generator.html/js`、`html_preview.html`、`vendors.js`、`webview_monitor_js_file/{hybrid-rangers-site-sdk.js, hybrid_bridge.js}`、`shaders/fluid_blob*`、`ic_playing_bars_24.json`、`dexopt/baseline.prof(m)`。

---

## 11. 存储

- **MMKV**（`/data/data/com.deepseek.chat/files/mmkv/mmkv.default`）：键 `kv_*`，包括 `kv_settings_*` / `kv_remote_settings_*`（大量远程开关）、`kv_settings_pow_prefetch`、`kv_settings_pow_prefetch_count`、`kv_main_version`、`kv_model_version`、`kv_provider_version` 等。
- token 具体存储键未逐一定位（`np0.a` Bearer token 来源未追）；运行时数据目录（见第 12 节）另有 `files/volc_log/`、`files/apminsight/CrashLogNative/`（APM tombstone）、`shared_prefs/`、`databases/` 等。

---

## 12. 动态分析（GitHub Actions runner 模拟器）

### 12.1 环境与工作流

- 工作流：`.github/workflows/deepseek-probe.yml`（矩阵 `mode: [bind, direct]`）
- runner：ubuntu-latest（4 vCPU / 16 GB / KVM 可用），`system-images;android-30;google_apis;x86_64`（Android 11 x86_64 镜像**自带 ARM64 转译**；API 33 镜像无 ARM64 转译，安装会 `INSTALL_FAILED_NO_MATCHING_ABIS`）
- 观测：mitmproxy（`-http-proxy 127.0.0.1:8080`，addon 写 `/tmp/api-bodies-live.jsonl`，敏感头脱敏）+ 宿主机 tcpdump + `adb exec-out screencap` + `uiautomator dump` + `adb logcat` + `tar /data/data/com.deepseek.chat`
- 只做启动链路观测，不登录、不输入任何凭据。

### 12.2 结果

| 步骤 | 结果 |
|---|---|
| 模拟器启动 | API 30 镜像开机约 12–20s |
| 安装 | `adb install -r -t -g` 成功（ARM64 转译下可用；dex2oat 约 10s） |
| 启动 | `com.deepseek.chat/.MainActivity` `Displayed +1.7s`；首屏为英文同意弹窗：“Welcome to DeepSeek … Terms of Use and Privacy Policy … Agree / Disagree” |
| 自动交互 | `ui_tap.py` 精确命中 `Agree` 按钮（`MATCH Agree -> 729 1457`） |
| 系统 CA | `adb remount` 在 API 30 上显示成功但 `/system` 仍只读（overlayfs 需重启，而 API 30 上 `adb reboot` / 重启模拟器进程均回不来）；改用 `adb root` + `setenforce 0` + `mount --bind /data/local/tmp/cacerts /system/etc/security/cacerts`，`bind_exit=0`，证书 `c8750f0d.0` 可见 |
| **阻断问题** | App 启动后约 7–30 秒稳定崩溃：`Fatal signal 11 (SIGSEGV) SEGV_ACCERR in tid (sm-thread-http1/2)`，堆栈 `libndk_translation.so DoTrampoline_JNIEnv_CallObjectMethod → ContextWrapper.getFilesDir → ContextImpl.ensurePrivateDirExists → java.io.File.exists (boot.oat)`。发生在数美 SDK 原生线程做完环境探测（`/proc/version`、`/proc/misc`、`/proc/iomem`、keystore `KeyAttestation` 等）之后；与 CA 是否注入无关（direct/bind 两路均复现），屏蔽 `fengkongcloud` 域名也无用 |
| 结论 | x86_64 ARM 转译层与数美 native 线程（JNI 回调）存在固有冲突，App 无法越过同意弹窗继续；这是模拟器环境限制，不是 App 逻辑结论 |

### 12.3 已落盘证据（分支 `re/deepseek-20261219`）

- `dyn/20261219-071956-direct/`：run.log、logcat.txt（约 4 MB）、ui-*.xml、screen-*.png、api-flows.jsonl（207 条，均为系统连通性检查等 CONNECT 隧道，无 DeepSeek 明文）、datadir 抓取等
- `dyn/20261219-071955-bind/`：run.log（含 CA bind 步骤输出）、logcat.txt、ui-*.xml、screen-*.png、datadir-ls.txt、files.txt（mmkv.default / volc_log / apminsight CrashLogNative tombstone / shared_prefs 等）
- `dyn/20261219-061950-bind/`、`dyn/20261219-055605-direct/`、`dyn/20261219-054529/` 等为早期轮次
- `host.pcap`（~75 MB）不入库，保存在 Actions artifact（`dyn-deepseek-<TS>-<mode>`，保留 7 天）
- runner 静态复算：`static/20261219-054746/{static-summary.md, pow-validate.txt, run.log, jadx.log, apktool.log}`

### 12.4 其他动态观察

- logcat 可见：MMKV 初始化（`mmkv.default`）、数美 SDK 加载与反模拟器探测、Widevine DRM 探测、GMS/deviceid 查询（华为/小米/OPPO/vivo 等 OEM 设备 ID 服务均 not found）、`libsmsdk` 线程等。
- 应用在无 CA 时也在启动后崩溃（direct 路线），说明崩溃不是证书拦截引起。

---

## 13. 复现脚本与文件索引

| 路径 | 说明 |
|---|---|
| `deepseek-re/pow/deepseek_pow.py` | DeepSeekHashV1 纯 Python 实现 + 自检向量（`python3 deepseek_pow.py`） |
| `deepseek-re/pow/validate_with_unicorn.py` | Unicorn 仿真 librscrypto.so 的 `FUN_00119bc0`，三组向量交叉验证 |
| `deepseek-re/scripts/static_summary.py` | 从 apktool 解包 + jadx 源码生成一页式静态摘要（DEX/Manifest/API 路径/域名/头） |
| `deepseek-re/api-paths.txt` | 81 条 `/api/v0/...` 路径 |
| `.github/workflows/deepseek-probe.yml` | 动态探针（模拟器 + mitmproxy + tcpdump，矩阵 bind/direct） |
| `.github/workflows/deepseek-static.yml` | runner 静态重算（apktool/jadx/摘要/PoW 验证） |
| `static/<TS>/` | runner 静态结果 |
| `dyn/<TS>-<mode>/` | runner 动态证据 |

本地样本与中间产物（不入库）：`deepseek.apk`、`decoded/`、`jadx-out/sources/`（14,434 java）、`native/*.json`（REA 反编译）。

---

## 14. 局限与后续可做

1. 真实服务端 PoW 挑战端到端校验：受 WAF 429 限制未做；可用抓包或可直连环境重放（字段：salt/challenge/difficulty/expire_at）。
2. 动态：若要越过数美转译崩溃，可尝试 API 30 AOSP `default` 镜像、或替换 `libsmsdk.so`/屏蔽其 Java 入口的改包版本（需重签名，仅用于研究）；当前未实施。
3. 遥测 RSA 公钥来源、Bearer token 存储键位置未追完。
4. `/api/v0/chat/completion` 的完整请求体（含 `x-model-type`、`X-Thinking-Enabled` 等）只做了静态字段梳理，未做真实请求验证。