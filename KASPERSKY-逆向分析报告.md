# 卡巴斯基 Android 官方客户端逆向分析报告

| 项目 | 内容 |
| --- | --- |
| 样本 | `kaspersky.apk`（卡巴斯基 Android 中文全功能客户端） |
| 包名 | `com.kaspersky.security.cn` |
| 版本 | `11.132.4.15720` / versionCode `67883` |
| 文件大小 | 211,242,970 字节 |
| SHA-256 | `e2ab239f16a957d8af034f8ae17bd066c1bb30cdc4e85a7a1c8cb129720d3f9f` |
| 分析日期 | 2026-12-05 |
| 分析方式 | 静态分析（APK 结构、DEX/Java、Manifest、Native ELF、字符串与 JNI） |
| 动态验证 | 未执行（本轮无可用 Android 设备/模拟器，结论均来自静态证据） |

> 说明：本报告只针对上述固定哈希的样本。样本签名、包名和版本与仓库 `kaspersky` 分支 README 一致；未发现重打包迹象，但“来自官方 CDN”这一事实来自 README 记录，本次未独立复现下载链路。

---

## 一、结论摘要

1. **这是官方签名的商业安全客户端，不是破解版或改包版。** APK 同时具备 v1、v2 签名，证书主体为 `O=Kaspersky Lab`，证书 SHA-256 为 `a9d6f534f2819ab7b62ded3f6847eb4905d6ef4f0a39810dc81ee7fec6743386`；v3/v3.1 不存在。

2. **整体是“Java/Kotlin 负责 UI 与业务编排，Native 负责安全核心”的架构。** 6 个 DEX 约 44.9 MB、41,101 个类；自有代码包名保留，`x/*` 为约 2.4 万个类的混淆层。杀毒引擎、KSN、UCP 许可、VPN 控制器、URL 检查器、Root 扫描等大量能力通过 JNI 落在 `libapp_services.so`（22 MB，365 个 JNI 导出）。

3. **Root 检测不是简单的 RootBeer 检查。** Java 侧的 `x/jeg` 只是“root_detector”扫描任务与缓存层；实际判定由杀毒引擎的 Root 扫描基（native 中的 `bases_storage::RootScanBaseImpl`、`IsRooted`、`rootdetector.jar`、`root.rdb` 等符号/字符串）完成。`x/xw3.J()` 确实是 RootBeer 风格的检查，但调用方只有 Firebase Crashlytics，与卡巴斯基自己的 Root 检测无关。

4. **攻击面较宽。** Manifest 共 199 个组件（104 Activity、35 Service、50 Receiver、10 Provider），其中 25 个组件 `exported=true` 且未声明权限；包含无障碍服务、通知监听、设备管理员、短信接收、VPN、安装包、全文件访问等高权限能力。部分导出组件有二次校验（如远程安全服务会校验调用方签名），但不能仅凭 Manifest 判定为“无保护”。

5. **隐私与遥测面较大。** 集成 AppsFlyer、Firebase/Crashlytics、华为 HMS、Yandex、Rustore、hCaptcha、Facebook 等 SDK；KSN/WLIP 会上报 APK/DEX 哈希、安装来源、设备与固件统计；泄漏检测会上报哈希后的邮箱/手机号查询。具体是否上传取决于功能开关与用户同意，本报告只确认代码能力。

---

## 二、样本与签名验证

### 2.1 文件与版本

- `versionName`：`11.132.4.15720`
- `versionCode`：`67883`
- `minSdkVersion`：28
- `targetSdkVersion`：36
- `compileSdkVersion`：36
- 安装位置：`internalOnly`
- `application`：`com.kaspersky.TheApplication`
- `allowBackup=false`、`usesCleartextTraffic=false`、`extractNativeLibs=false`、`largeHeap=true`、`persistent=true`
- `requestLegacyExternalStorage=true`、`preserveLegacyExternalStorage=true`

### 2.2 签名

使用 REA `inspect-apk-signature` 读取的结果：

| 签名方案 | 状态 |
| --- | --- |
| v1 | 存在，`META-INF/CRYPTO-P.SF` + `META-INF/CRYPTO-P.RSA` |
| v2 | 存在 |
| v3 | 不存在 |
| v3.1 | 不存在 |

证书信息：

- Subject：`C=RU, ST=Unknown, L=Moscow, O=Kaspersky Lab, OU=Unknown, CN=Unknown`
- Issuer 与 Subject 相同（自签名）
- Serial：`4D95AB76`
- 有效期：2011-04-01 至 2038-08-17
- 公钥算法：RSA
- 证书 SHA-256：`a9d6f534f2819ab7b62ded3f6847eb4905d6ef4f0a39810dc81ee7fec6743386`

**判断**：签名证书主体与卡巴斯基一致，v1/v2 均存在，未发现证书替换或多签名者冲突。`targetSdk 36` 下仍保留 v1 签名，说明发布链路对旧设备兼容性有保留；v3 缺失不影响 Android 7+ 的 v2 校验，但少了密钥轮换/签名 lineage 能力。

---

## 三、代码与 Native 结构

### 3.1 DEX

| 文件 | 大小（字节） |
| --- | ---: |
| `classes.dex` | 10,945,928 |
| `classes2.dex` | 1,220 |
| `classes3.dex` | 8,530,480 |
| `classes4.dex` | 11,515,128 |
| `classes5.dex` | 8,862,708 |
| `classes6.dex` | 5,030,580 |
| 合计 | 44,886,044 |

`classes2.dex` 仅 1.2 KB，基本是 Multidex 占位/空壳。全包 41,101 个类、7,150 个资源。

### 3.2 Native 库

四个 ABI：`arm64-v8a`、`armeabi-v7a`、`x86`、`x86_64`。以 arm64 为例，共 11 个 ELF：

| 库 | 大小（字节） | 作用判断 |
| --- | ---: | --- |
| `libapp_services.so` | 22,078,888 | 卡巴斯基核心服务：杀毒引擎、UCP/KSN/VPN/URL 检查等 |
| `libwireguard_go.so` | 2,623,560 | Go 实现的 WireGuard |
| `libcrashlytics-common.so` | 864,616 | Firebase Crashlytics |
| `libkisa_native.so` | 579,248 | 签名/哈希校验（`KisaSignatureChecker`） |
| `libscannative.so` | 506,216 | 华为 HMS ScanKit（条码/图像），不是卡巴斯基杀毒引擎 |
| `libcrashlytics.so` | 231,960 | Crashlytics |
| `libcrashlytics-handler.so` | 222,056 | Crashlytics |
| `libandroidx.graphics.path.so` | 10,096 | AndroidX |
| `libdatastore_shared_counter.so` | 7,112 | AndroidX DataStore |
| `libcore_dump_watchdog.so` | 5,240 | 崩溃转储看门狗 |
| `libcrashlytics-trampoline.so` | 4,744 | Crashlytics |

ELF 均为 PIE/DYN、`GNU_RELRO`、`BIND_NOW`、stripped，含 `__stack_chk_fail` 栈保护；`libwireguard_go.so` 为 Go 二进制，`BuildID` 被处理/不可读。整体是正常商业加固，不是国内常见“加固壳”形态。

### 3.3 混淆与 R8

- JADX 源码中大量 `/* JADX INFO: compiled from: r8-map-id-fe499aecb75831151fe022eb891727bb9c2250be1e94aa6435ea276f926504aa */`，说明使用 R8。
- 自有功能代码保留 `com.kaspersky`、`com.kaspersky_clean`、`com.kms`、`com.kavsdk` 包名，关键类有 `@NotObfuscated` 注解。
- `x/*` 是混淆命名空间，约 2.4 万个类，包含大量被合并的第三方/基础库逻辑。
- `apkid 3.2.0` 对整包给出 `packer: DexGuard`，但源码和字符串中没有发现 DexGuard/Guardsquare 的明文字符串、授权文件或许可证校验；该结果更像通用指纹误报，不能据此认定使用 DexGuard。
- `apkid` 的 `anti_vm`、`anti_debug` 命中大量来自 Firebase、AppsFlyer、华为、Google Play Core 等第三方库；卡巴斯基自有 Java 代码没有发现 `FRIDA`/`XPOSED` 常量。`FRIDA`、`XPOSED` 字符串实际位于 AppsFlyer 的 `AFa1ySDK$32512$AFa1uSDK` 类，属于 AppsFlyer 反作弊，不是卡巴斯基核心。
- 未发现 `ijiami`、`jiagu`、`bangcle`、`secneo`、`StringFog` 等国内加固/字符串加密特征。

---

## 四、启动与初始化

`com.kaspersky.TheApplication` 的关键路径：

1. `attachBaseContext()` 中初始化 `Injector`，创建 `AppComponent`，完成依赖注入容器搭建。
2. `onCreate()` 中：
   - 创建 `fp5` 配置对象，设置全局配置入口 `yka.o`；
   - 设置默认 `UncaughtExceptionHandler`；
   - 注入 `AppComponent`，初始化 `ContextProvider`；
   - 初始化主题、LeakCanary、BlockCanary、导航器；
   - 启用 `WhoCallsService` 与 `IncomingCallReceiver` 组件；
   - 注册 ActivityLifecycleCallbacks；
   - 最后调用 `initializationInteractorHelper.b()` 进入主初始化流程。
3. `onTerminate()` 中释放 `UserPresentReceiver`、停止 GPS 通知、调用 `Utils.freeNative()` 释放 native 资源。

`persistent=true` 在普通三方应用中通常不会生效（仅系统应用/特定特权应用可用），但 Manifest 保留该声明，说明代码按“常驻安全软件”设计。`largeHeap=true` 与 22 MB 主 native 库、38 MB `res/raw/bases.aac` 病毒库相匹配。

`WhoCalls` 在启动时即启用服务组件，说明来电识别是默认开启的基础能力之一；`KasperskyAccessibility` 与 `MtpNotificationListenerService` 则由用户在设置中授权后生效。

---

## 五、核心防护架构

### 5.1 Java 只是壳，Native 是核心

卡巴斯基的 Java 层大致分为：

- `com.kaspersky_clean`：应用壳、主界面、功能页面、初始化、DI；
- `com.kaspersky`：平台组件、功能模块、分析、VPN、反钓鱼、防盗等；
- `com.kms`：卡巴斯基移动安全老框架（KMS）；
- `com.kavsdk`：KavSDK，杀毒引擎的 Java 封装。

杀毒引擎的实际执行链：

```
业务层 / ScannerImpl
   -> com.kavsdk.antivirus.impl.a（KavSdkImpl 单例）
   -> com.kavsdk.remoting（LocalSocket 远程对象）
   -> libapp_services.so（native 引擎进程/服务）
```

`BasesStorage` 通过 `RemoteClient`、`ProxyObject`、`AvailableObjects.BASES_STORAGE` 与 native 通信；`ScannerImpl` 的扫描结果也通过远程对象返回。Java 侧只负责对象组装、文件遍历、进度/回调，真正的特征匹配、隔离区、KSN 判定在 native。

### 5.2 Native 证据

`libapp_services.so` 中可直接读到：

- Quarantine SQLite schema：`QUARANTINE_FILES`、`SHORT_HASH`、`APPS` 表及 SQL；
- `quarantine_index.db`、`verdicts.ini`；
- KSN 协议串：`VerdictRequestHash`、`VerdictRequestMobile`、`VerdictResponseMobile`、`BAD KSN protocol format`、`Can't connect to KSN cloud`；
- 检测名：`HEUR:Trojan.AndroidOS.Compromized`、`HEUR:Trojan.AndroidOS.Superuser.a.silent`，以及 `Trojan`/`Adware`/`Riskware`/`PUA`/`Malware` 计数；
- Root 扫描 RTTI/符号：`bases_storage::RootScanBaseImpl`、`IRootScanBase`、`IRootScanBaseInner`、`IsRooted`、`is_root_detector_used`、`rootdetector.jar`、`root.rdb`、`ShouldIgnoreIsRooted`；
- 文件/系统能力导入：`access`、`chmod`、`dlopen`、`dlsym`、`execl`、`fopen`、`stat`、`syscall`、`__system_property_get`、`popen`、`kill`、`socket`、`connect`。

这些导入是引擎做文件扫描、属性读取、进程/网络操作所需要的，但也意味着 native 层具备较强的本机操作能力；实际调用是否受签名/许可/配置约束，需要动态或更细的 native 反编译确认。

### 5.3 病毒库

`res/raw/bases.aac` 约 38 MB，是随包携带的病毒库/扫描基；`BasesStorage` 负责从 native 侧读取组件清单、解包/更新病毒库。`root.rdb`、`rootdetector.jar` 说明 Root 扫描也有独立的基/规则资源，而不是仅靠 Java 硬编码路径。

---

## 六、Root 检测与“弱设置”模块

### 6.1 数据模型

`com.kaspersky.feature_weak_settings.domain.ThreatType` 包含：

```
UsbDebugOn, InstallNonMarketAppsAllowed, DisabledPasswordProtection,
PasswordVisible, UnknownAccessibilityServicesEnabled, DevelopmentModeOn,
DeviceRooted, VerifyAppsOn
```

`DeviceRooted` 序号 6，`ThreatCategory.Firmware`，ID `1004`。`RootedThreatInfo` 继承 `BaseThreatInfo<Boolean>`，构造传 `Boolean.TRUE`，`getThreatType()` 返回 `DeviceRooted`，`promptFix()` 为空实现——Root 只作为风险项提示，不提供一键修复。

### 6.2 `x/jeg`：root_detector 扫描任务

`x/jeg` 继承 `x/b02`，构造参数为 `Context`、`undetectableThreats`、`initializationDispatcher`；SharedPreferences 名为 `root_detector`。

关键逻辑：

- 静态常量 `f = 1 天`、`g = 1 小时`。
- `e()` 返回 `setOf(ThreatType.DeviceRooted)`。
- `g(ScanTaskType)`：
  1. 若 `undetectableThreats` 包含 `DeviceRooted`，直接 `goto_5` 返回空列表（即该威胁被标记为“不可检测/隐藏”，不会产生 `RootedThreatInfo`）。
  2. 读取 `run_after_device_rebooted`（默认 `true`）。
  3. 读取 `last_scan_time`，计算距今天数；当 `scanTaskType != OnScheduled`、`run_after_device_rebooted == false` 且距上次扫描未超过 `1 天 - 1 小时` 时，直接返回缓存的 `last_scan_result`。
  4. 否则通过 `x/exk` 取 `com.kaspersky_clean.domain.antivirus.b`，调用 `a()` 返回的 `Completable.blockingAwait()`，阻塞等待杀毒引擎初始化/扫描。
  5. 通过 `x/wdg` 单例取 `x/beg`，调用 `x/xdg.c(true)` 得到布尔结果。
  6. 将 `run_after_device_rebooted=false`、`last_scan_result`、`last_scan_time` 写回 SharedPreferences。
  7. 结果为 true 时返回 `RootedThreatInfo` 列表，否则返回空列表。
- `c(ThreatType)`、`f(ThreatType)` 为空实现，说明这个任务不负责“修复”，只负责检测与缓存。
- 捕获 `com.kavsdk.license.SdkLicenseViolationException` 并包装为 `RuntimeException`，说明 Root 扫描受许可状态约束。

### 6.3 `x/wdg -> x/beg.d()`：真正调用引擎

`x/beg` 继承 `x/xdg`，`d()` 的关键步骤：

1. 从 `KavSdkImpl` 取 `Context`，用 `x/q8l.l(context)` 取一个扫描参数（从后续构造调用看，可能是并发/深度相关，未进一步确认）。
2. 读取远程配置项 `scan_self_root_enabled`（默认 `false`）。
3. 若开启，将该数值减 1 并至少保持为 1。
4. 懒加载 `x/i0c`：用 `KavSdkImpl` 的 `context`、`path`、`SocketAddressResolver`、`Signature[]`、上述数值、`LocalSocketConnectionFactory` 构造扫描客户端。
5. 读取 `BasesStorage` 的扫描基清单，遍历文件，调用 `x/i0c.e(...)` 执行扫描。
6. 将扫描结果转换为布尔值返回。

`scan_self_root_enabled` 这个配置名说明“是否扫描自身/本机 Root 风险”是可由远程配置控制的；这既是灰度能力，也是潜在的“关闭检测”开关。`ShouldIgnoreIsRooted` 是 native 中的另一个可疑开关字符串，具体语义未在 Java 层闭环。

### 6.4 开机清理

`com.kms.kmsdaemon.BootReceiver` 在 `BOOT_COMPLETED` 时：

- 注入 `AppComponent`；
- 观察初始化完成；
- 清空 `root_detector` SharedPreferences（`clear()` + `apply()`）。

这与 `x/jeg` 的 `run_after_device_rebooted` 默认 true 配合：重启后缓存被清空，下一次检查会重新扫描。该设计避免“重启后继续使用旧结果”。

### 6.5 重要否定结论：`x/xw3.J()` 不是卡巴斯基的 Root 检测

`x/xw3.J()` 是典型 RootBeer 逻辑：

- `Build.TAGS` 包含 `test-keys`；
- `/system/app/Superuser.apk` 存在；
- `/system/xbin/su` 存在；
- 结合 `I()` 的模拟器判断（`goldfish`、`ranchu`、`robolectric` 等）。

但全 DEX 交叉引用显示，`x/xw3;->J()` 只被 `com.google.firebase.crashlytics.internal.common.a` 和 `x/xw3` 自己调用，属于 Firebase Crashlytics 的 Root 检查，不是卡巴斯基 `root_detector` 的判定实现。卡巴斯基自有 Java 代码中没有 `test-keys`、`Superuser.apk`、`/system/xbin/su` 的直接判定。

因此，**“卡巴斯基只做 RootBeer 检查”这一常见判断不成立**；其 Root 检测主体在 native 的 `RootScanBaseImpl`/`root.rdb` 扫描基中。

### 6.6 `FirmwareStatistic.mIsRooted`

`com.kaspersky.components.statistics.firmware.FirmwareStatistic` 有 `mIsRooted` 字段，但源码中未找到 `setIsRooted` 调用；它更像是 native 侧填充/序列化的统计字段，不能单独作为“Root 检测结果”的证据。

---

## 七、License / UCP / My Kaspersky

### 7.1 UCP 是许可与账户的统一入口

`com.kaspersky.components.ucp` 包含大量 UCP（Unified Control Plane）客户端：

- `UcpLicenseClient`：`init`、`publishLicenseInfo`、`registerPartnerLicenseNative`、`close`；
- `UcpLicensingClient`：`requestCommercialLicenseInfoByActivationCodeNative`、`requestCommercialLicensesNative2`、`requestPremiumSupportContactsNative2`、`requestSaasLicensesNative`、`requestUserLicenseSignedBindingNative`、`requestUserLicenseSignedBindingV3Native`；
- `UcpMobileClient`：`reportGplayPushNotificationInfoChangeNative`、`reportPurchaseStore`、`reportPurchaseStoreV2`、`reportPushServiceRegistrationFcm/Hms`、`requestGplayInAppLicenseProductDetailsNative`、`requestInAppProductDetailsNative`；
- `UcpCommandClient`：接收服务端下发的防盗/防护命令；
- `UcpXmppChannelClient`、`UcpMobileClient`：XMPP/长连接与移动端状态上报；
- `PortalAuthTokenProviderImpl`、`MyKasperskyPortalRepositoryImpl`：My Kaspersky 门户令牌与激活/停用。

JNI 导出统计中，`com/kaspersky/components/ucp` 相关约 131 个，是 `libapp_services` 中最大的一组，说明许可/账户状态主要在 native 侧维护。

### 7.2 端点

Java 字符串中可见的 UCP/许可相关域名：

- `ucp.kaspersky-labs.com`、`beta.ucp.kaspersky-labs.com`、`demo.ucp.kaspersky-labs.com`
- `center.kaspersky-labs.com`、`center.beta.kaspersky-labs.com`、`center.demo.kaspersky-labs.com`
- `gfa.licensemanager.kaspersky-labs.com`、`gfa-bkg.licensemanager.kaspersky-labs.com`
- `api.ktag.kaspersky-labs.com`、`api.beta.ktag.kaspersky-labs.com`
- `api.petka.kaspersky-labs.com`、`api.beta.petka.kaspersky-labs.com`
- `ds.kaspersky.com:443`
- `my.kaspersky.com`、`redirect.kaspersky.com`
- `support.kaspersky.ru/avzscripts/wsmobile/`
- `mobile.kaspersky.local`（内部/本地测试域名）

### 7.3 许可控制

`com.kavsdk.license.SdkLicenseViolationException` 在 Root 扫描、实时防护开关、功能使用统计等路径被捕获/抛出，说明 KavSDK 在关键能力执行前会校验许可。`UcpCommandClient.onAvProtectionSwitchCommand` 中，如果 `Feature.RealtimeProtection` 未授权，会返回 `UcpCommandError.ErrorLicenseExpired`，而不是直接开启防护。

这意味着“服务端下发命令”并不等于“无条件执行”：防盗/防护命令仍受本机许可与功能开关约束。

---

## 八、KSN 与云查

### 8.1 请求管理

`com.kaspersky.components.ksncontrol.KsnRequestsManager` 的 native 方法包括：

- `enableKsnService(long, int, boolean)`
- `enableKsnStatistic(long, int, boolean)`
- `enableUnknownKsnRequestsNative(long, boolean)`
- `getKsnServiceInfo(long, int)`
- `getKsnStatisticInfo(long, int)`
- `isKsnServiceEnabled(long, int)`
- `isKsnStatisticEnabled(long, int)`
- `isUnknownKsnRequestsEnabledNative(long)`
- `setKpcHardwareIdAdditionalInfo(long, String)`
- `setKpcUserIdAdditionalInfo(long, String)`
- `setKpcUserInfoStatistics(long, String, String)`
- `setOsInfoStatistics(long, int, int, int)`
- `clearKpcHardwareIdAdditionalInfo`、`clearKpcUserIdAdditionalInfo`、`clearKpcUserInfoStatistics`、`clearOsInfoStatistics`

`KsnServiceType` 为 `Z, S, FR, U, V, P2P, CatM, CERTINFO, TC, PH, CF, MLA, I`；`KsnStatisticType` 包含 `APCLOUD, FIRMWARE, OAS, P2P, RAW, WAV, WIFI, WLIP, WLIPS, OVERLAP, WHOCALLS, KSNQ_2, FEATURE_USAGE, LIN, CALL_REPORT, CALL_FILTER, ODS, ERROR_STATISTICS, HTTP_TRANSPORT_QUALITY, PCFSD, CHILD_ACTIVITY_*` 等。

这些类型说明 KSN 不只是“查病毒”，还覆盖固件统计、Wi-Fi 信誉、来电过滤、特征使用、HTTP 传输质量、儿童活动等。

### 8.2 WLIP：应用信誉上报

`com.kaspersky.components.statistics.popularity.Wlip` 的 native 方法签名：

```
send(String name, String parent, String pkg, String installer,
     String pkgStats, int versionCode, byte[] apkMd5, byte[] dexMd5,
     long id, int wlipVerdict, int trustScenario,
     boolean safetyNetEnabled, int categoryOrdinal, byte[] apkSha256)
```

Java 侧取 `PackageInfo.applicationInfo.sourceDir`、APK/DEX MD5、installer package、SafetyNet 状态后上报。也就是说，**应用信誉/流行度统计会拿到被扫描应用的包名、安装来源、版本、APK/DEX 哈希**；这是云查所需，但隐私影响需要用户知悉。

### 8.3 SafetyNet / Play Integrity

`GoogleSafetyNetWrapper`、`GoogleSafetyNetListener`、`GoogleSafetyNetInfo` 用于校验应用；`GoogleSafetyNetInfo` 含 `apkSha256`、`isSafetyNetEnabledOnDevice`、`category`。`SafetyNetCategory` 覆盖 `BACKDOOR`、`CALL_FRAUD`、`DATA_COLLECTION`、`FRAUDWARE`、`PHISHING`、`RANSOMWARE`、`ROOTING`、`SPYWARE`、`TROJAN`、`WAP_FRAUD` 等。

`apkid` 在 classes3/classes5 标记 `Play Integrity API`，说明新版本可能已从 SafetyNet 向 Play Integrity 迁移；源码中仍保留 SafetyNet 包装类，属于兼容/过渡状态。

### 8.4 泄漏检测

`com.kaspersky.leak_checker` 通过 JNI 查询 KSN 泄漏数据：

- `EmailLeakCheckerApiImpl.checkAccount(byte[] sha1, long locatorPtr)`
- `PhoneLeakCheckerApiImpl.checkNumbersNative(int requestId, byte[][] phones)`
- 返回 `KsnBreach`、`KsnPhoneLeak`、`KsnResponse`、`KsnDataClass`

邮箱以 SHA-1 哈希传入，手机号以字节数组批量传入。该功能属于“账号泄露检查”，不是本地扫描；是否启用、是否上传取决于用户开启与隐私同意。

---

## 九、VPN

### 9.1 控制器

`com.kaspersky.saas.vpn.VpnControllerImpl` 继承 `qt3`，实现 `ServiceConnection`、`q0k`，持有 `VpnServiceEx`。native 方法共 22 个，包括：

- `nativeConnect(long, String countryCode, String regionLocationId, boolean paidOnly, String, String)`
- `nativeDisconnect`
- `nativeGetAvailableNodes`
- `nativeGetConnectionInfo`
- `nativeGetRemainingTrafficInfo`
- `nativeGetVpnKnownProblems`
- `nativeGetVpnProvidersWorkingMode`
- `nativeInitTrafficMonitor(long, int uid, int sdk)`
- `nativeNetworkStateChangedNotify`
- `nativeReconnectSettingsChangedNotify`
- `nativeSetAllowedFeatureMap(SparseBooleanArray)`
- `nativeSetLocalization`
- `nativeSetPreferredVpnProvider(int)`
- `nativeUpdateVpnKnownProblemsParameters`
- `nativeVpnProtocolChangedNotify`
- `nativeVpnServiceCanceledNotify`
- `nativeVpnServiceStoppedNotify`

`VpnServiceEx` 是 `android.net.VpnService` 子类，负责 `VpnService.Builder`、路由、DNS、前台通知、撤销回调。它在 `a()` 中调用 `addDisallowedApplication(getPackageName())`，把卡巴斯基自身流量排除在 VPN 之外，避免“自己查自己”的环路。

### 9.2 协议与提供方

`com.kaspersky.saas.vpn.c.a(VpnProtocol)` 的映射：

- `AUTO` -> `auto`
- `OPENVPN` -> `openvpn`
- `HYDRA` -> `hydra`
- `WIREGUARD` -> `wireguard`

`b(VpnProvider)` 的映射：

- `PURE` -> `pure`
- `PANGO` -> `pango`
- `SDWANU` -> `sdwanru`

`libwireguard_go.so` 是 Go 版 WireGuard，JNI 控制器在 `libapp_services`。此外还有 `split_tunneling`、`kill_switch`、`VpnProviderWorkingMode`、`RegionalRestrictionResponse` 等业务模型，说明 VPN 具备分流、 kill switch、区域限制、节点可用性/剩余流量等完整商业 VPN 能力。

### 9.3 流量监控

`nativeInitTrafficMonitor(p, applicationInfo.uid, Build.VERSION.SDK_INT)` 以自身 UID 初始化流量监控；`nativeGetRemainingTrafficInfo` 拉取剩余流量。这与 VPN 订阅套餐、流量统计相关。

---

## 十、反钓鱼 / Web 过滤 / 无障碍

### 10.1 无障碍服务

`com.kaspersky.components.accessibility.KasperskyAccessibility`：

- `onAccessibilityEvent` 直接委托给 `x/f5.f(this).e(this, event)`；
- `onServiceConnected` 注册 `AccessibilityManager.ACTION_SERVICE_INFO_CHANGED`、`ACTION_DISABLE_SERVICE`、`ACTION_PERFORM_GLOBAL_ACTION_BACK`/`HOME`、`ACTION_GET_ACCESSIBILITY_SERVICE` 等广播；
- `a()` 会动态更新 `AccessibilityServiceInfo` 的 `packageNames`/`eventTypes`，并处理 Android 11+ Binder 事务大小限制（`getSuggestedMaxIpcSizeBytes`）。

`res/xml/accessibility_service_config.xml`：

```
android:accessibilityFeedbackType="feedbackGeneric"
android:notificationTimeout="5"
android:accessibilityFlags="flagIncludeNotImportantViews|flagRetrieveInteractiveWindows"
android:canRetrieveWindowContent="true"
```

这表示服务可以读取当前窗口内容（包括浏览器地址栏、聊天页面文本），并以 5 ms 的通知超时接收事件。它是反钓鱼的核心数据来源，也是最高隐私敏感度的权限之一。

### 10.2 URL 检查器

`com.kaspersky.components.urlchecker.UrlChecker` 的 native 方法：

- `checkUrl(long, long, String, boolean, int)` -> `UrlInfo`
- `checkUrlExt(long, long, String, boolean, int)` -> `int[]`
- `init()` / `free(long)`

`UrlCategory` 覆盖 60+ 类别，其中关键安全类别：

- `Phishing(62)`
- `Malware(63)`
- `Counterfeit(20)`
- `Anonymizers(12)`
- `PaymentSystems(15)`
- `OnlineShopWithOwnPaymentSystem(19)`

`UrlCheckerClientEnum` 为 `WebClient(1)`、`SmsClient(2)`、`NotificationClient(3)`，说明同一套 URL 检查同时服务浏览器、短信、通知三条入口。

`UrlChecker.c()` 在命中钓鱼/恶意/广告/可疑网店时调用 `StatisticsSender` 上报；`payment_urls.txt` 用于支付URL白名单/特殊处理。

### 10.3 反钓鱼入口

`com.kaspersky_clean.presentation.features.antiphishing` 下有：

- `SafeMessagingRootActivity`、`SafeMessagingFeatureFragment`：短信/通知/应用内消息的安全消息功能；
- `NotificationsAntiPhishingActivity`、`NotificationsAntiPhishingViewModel`：通知反钓鱼；
- `BlockedLinksHistoryDialog`：拦截历史；
- `DownloadChromeDialog`、`RequiredToSetupChromeDialog`、`TelegramInAppBrowserDialog`：针对 Chrome/Telegram 内置浏览器的引导；
- `AccessibilityInfoDialog`、`NotificationListenerInfoDialog`、`SmsPermissionInstructionFragment`：权限引导。

`MtpNotificationListenerService`（Manifest 中 `BIND_NOTIFICATION_LISTENER_SERVICE`）读取通知内容，与无障碍服务形成“双通道”：无障碍读屏、通知监听读消息，URL 检查器做判定。

### 10.4 网络安全配置

`res/xml/network_security_config.xml` 仅允许两个域名明文：

- `ipm.kaspersky.com`（含子域）
- `touch.kaspersky.com`（含子域）

其余默认禁止明文。`usesCleartextTraffic=false` 与此一致。`ipm` 是应用内推广/内容下发，`touch` 可能是触摸/交互统计；明文例外说明这两个域名的部分请求仍走 HTTP，存在被链路层篡改的风险（具体请求是否含敏感数据未验证）。

---

## 十一、防盗 / DeviceAdmin / 短信 / 应用锁

### 11.1 DeviceAdmin

`com.kms.selfprotection.DeviceAdmin` 是 `DeviceAdminReceiver`，Manifest 中 `exported=false`、`permission=BIND_DEVICE_ADMIN`。`res/xml/device_admin.xml` 申请的策略：

```
limit-password
watch-login
reset-password
force-lock
wipe-data
disable-camera
expire-password
```

这是高影响组合：`wipe-data` 可远程清空设备，`reset-password` 可改锁屏密码，`force-lock` 可立即锁屏，`disable-camera` 可禁用相机。DeviceAdmin 的启用/停用会触发 `AndroidEventType.DeviceAdminEnabled` 等事件，密码失败会走 `oh6` 处理。

### 11.2 防盗命令

`AntiThiefCommandType`：

```
BlockDevice, HardReset, SoftReset, GetDeviceLocation,
GetPhotoFromDevice, Alarm, Unknown
```

`UcpCommandClient` 的 native 回调包括：

- `onAlarmCommand`：响铃；
- `onGpsFindCommand`：定位；
- `onWipeDataCommand`：`HardReset` / `SoftReset`；
- `onMugShotCommand` / `onMugshotUploadCommand`：拍照并上传；
- `onAvProtectionSwitchCommand`：开/关实时防护；
- `onUpdateBasesCommand`：更新病毒库；
- `onPrivacyProtectionSwitchCommand`：隐私保护开关。

这些命令由 UCP 服务端下发，客户端通过 `reportCommandSucceedNative`/`reportCommandError` 回执。`UcpCommandClient` 还维护 `mHandle` 与 `forceUpdateCommandsNative`，说明命令通道是长连接/推送式的。

### 11.3 短信接收

`com.kms.kmsdaemon.SMSReceiver` 监听：

- `android.provider.Telephony.SMS_RECEIVED`
- `android.intent.action.DATA_SMS_RECEIVED`
- `android.provider.Telephony.GSM_SMS_RECEIVED`

Manifest 中 `exported=true`、`permission=android.permission.BROADCAST_SMS`，即只有系统/持权应用能发送该广播。`onReceive` 解析 `pdus`，拼接短信正文、取 originating address，构造 `SmsEvent`，在持有 `READ_SMS` 时投递给 `ug3` 执行 anti-spam 分析。

**注意**：从静态代码看，短信入口主要进入反垃圾/反钓鱼管线，不是防盗命令的主要入口；防盗命令主要由 UCP 服务端下发。不要把它描述成“短信指令破解”。

### 11.4 应用锁

`com.kms.applock.AppLockForegroundService` 只是 `BaseForegroundService` 的空壳；`AppLockBlockActivity` 是拦截页，`AppLockBlockActivityPresenter` 负责解锁/返回逻辑。`AppLock` 在初始化时作为 `Feature.AppLock` 注册，受 `AppLockCustomModel` 的 `appLockAllowed` 配置控制。

静态自有代码中没有看到完整的“前台应用检测 + 遮挡”闭环；真正的前台判定/拦截很可能在 `x/f5` 或 native 中。由于 `x/*` 未纳入 JADX 源码包，本报告不对其具体实现下结论。

---

## 十二、组件与攻击面

### 12.1 总量

- 199 个组件：104 Activity、35 Service、50 Receiver、10 Provider。
- `exported=true` 且未声明权限的组件 25 个（包含第三方 SDK）。
- 其中卡巴斯基自有/功能相关的主要有：

| 类型 | 组件 | 说明 |
| --- | --- | --- |
| Activity | `com.kaspersky_clean.presentation.firebase_ipm.view.ShowFirebaseIpmActivity` | Firebase IPM 推广内容展示 |
| Activity | `com.kms.ipm.gui.IpmLicenseNotificationActivity` | IPM 许可通知 |
| Activity | `com.kaspersky_clean.presentation.launch.view.LauncherActivity` | 启动入口 |
| Activity | `com.kms.free.PermissionsActivityLauncher` | 权限引导别名 |
| Activity | `com.kaspersky_clean.presentation.deep_linking.DeepLinkingActivity` | 深链入口 |
| Activity | `com.kaspersky.check_phone_number.CpnActivity` | 号码检查 |
| Activity | `com.kaspersky.feature_sso.presentation.view.SsoActivity` | SSO |
| Activity | `com.kaspersky.platform.components.myk.auth.main.sso.signin.ui.SsoActivity` | My Kaspersky SSO |
| Activity | `com.kaspersky.platform.components.myk.auth.activation.accountbased.ui.DeepLinkActivationActivity` | 账户激活深链 |
| Receiver | `com.kms.kmsdaemon.BootReceiver` | 开机清理 root_detector 缓存 |
| Receiver | `com.kms.kmsdaemon.UserPresentReceiver` | 用户在场 |
| Receiver | `com.kms.kmsdaemon.WatchDogReceiver` | 看门狗 |
| Receiver | `com.kaspersky.whocalls.services.IncomingCallReceiver` | 来电识别 |
| Receiver | `com.kavsdk.StartReceiver` | SDK 启动 |
| Receiver | `com.kavsdk.AppInstallationReceiver` | 安装事件 |
| Receiver | `com.kavsdk.simwatch.generic.SimStateChangedBroadcastReceiver` | SIM 状态 |
| Service | `com.kms.free.KsConnectService` | 对外连接服务 |
| Service | `com.kaspersky.rss_server.remote.security_service.RemoteSecuritySubscriberService` | 远程安全订阅 Binder |
| Service | `com.kaspersky.data.fcm.FirebaseMessagingService` | FCM |

第三方导出组件包括 `com.appsflyer.MultipleInstallBroadcastReceiver`、`com.yandex.authsdk.internal.ChromeTabDataActivity`、`com.facebook.CustomTabActivity`、`androidx.compose.ui.tooling.PreviewActivity`、`com.huawei.hms.support.api.push.service.HmsMsgService`、`com.huawei.hms.support.api.push.PushProvider`。

### 12.2 需要重点关注的导出组件

1. **`KsConnectService`**：`exported=true`、无权限；`BaseKsConnectService.onBind()` 直接 `a()` 后返回裸 `Binder`，没有在基类做调用方校验。`KsConnectService.a()` 调用 `ml9.k()`，具体动作在混淆类中，未能确认。外部应用可绑定并触发该路径，存在被滥用/拒绝服务的可能。
2. **`RemoteSecuritySubscriberService`**：`exported=true`、无权限；但 `RemoteSecuritySubscriberImpl.H0()` 会通过 `Binder.getCallingUid()` 反查包名，并用 `R.raw.rss_client_signatures` 校验调用方证书，只有白名单应用能注册。属于“Manifest 无权限、代码有白名单”的典型。
3. **`ShowFirebaseIpmActivity` / `IpmLicenseNotificationActivity`**：导出且无权限，直接读取 `getIntent().getExtras()`。若外部应用可以构造 extras，可能拉起推广/许可页面；是否造成实际影响取决于 presenter 对参数的处理，静态未验证。
4. **`DeepLinkingActivity`**：导出并处理 `VIEW` 深链。代码对 `www.kaspersky.com/.../activate`、`.../deeplinks`、`kaspersky_exclusion.com`、`kaspersky_shareit.com` 做分支；`kaspersky_exclusion.com` 分支直接取 `url` 参数并 `Intrinsics.checkNotNull(queryParameter)`，参数缺失会抛异常。属于健壮性问题，未验证可利用性。
5. **`BootReceiver`/`UserPresentReceiver`/`WatchDogReceiver`/`IncomingCallReceiver`**：均为导出 Receiver；系统保护广播（BOOT_COMPLETED 等）普通应用不能随意发送，风险主要在“被其他系统应用/预装应用触发”的场景。
6. **`FileProvider`**：`authority=com.kaspersky.security.cn.provider`，`exported=false`、`grantUriPermissions=true`。未发现 `path traversal` 配置错误；具体 `<paths>` 未逐项审计。

### 12.3 深链

Manifest/代码中出现的 scheme/host：

- `kisa://`：`kaspersky_auth`、`kaspersky_exclusion.com`、`kaspersky_shareit.com`
- `kisaallsoft.page.link`
- `www.kaspersky.com`：`/android-security/deeplinks`、`/kaspersky-plus`、`/kaspersky-premium`、`/kaspersky-standard`
- My Kaspersky SSO、Yandex OAuth、Facebook `fbconnect`
- `sms://localhost`

深链主要用于激活、SSO、内容过滤排除、分享；未发现明显的 `javascript:`/`file://` 注入点。`DeepLinkingActivity` 对 URL 的处理仍建议做动态 fuzz。

### 12.4 权限面

56 个权限中高风险项包括：

- 短信：`READ_SMS`、`RECEIVE_SMS`
- 联系人：`READ_CONTACTS`、`WRITE_CONTACTS`
- 电话：`READ_PHONE_STATE`、`CALL_PHONE`
- 应用枚举：`QUERY_ALL_PACKAGES`
- 存储：`MANAGE_EXTERNAL_STORAGE`、`WRITE_EXTERNAL_STORAGE`
- 使用统计：`PACKAGE_USAGE_STATS`
- 悬浮窗：`SYSTEM_ALERT_WINDOW`
- 安装：`REQUEST_INSTALL_PACKAGES`、`UPDATE_PACKAGES_WITHOUT_USER_ACTION`
- 定位：`ACCESS_BACKGROUND_LOCATION`
- 前台服务：`FOREGROUND_SERVICE`、`FOREGROUND_SERVICE_SPECIAL_USE`、`FOREGROUND_SERVICE_DATA_SYNC`
- 生物识别：`USE_FACERECOGNITION`、`USE_BIOMETRIC`
- 电池优化：`REQUEST_IGNORE_BATTERY_OPTIMIZATIONS`
- 通知策略：`ACCESS_NOTIFICATION_POLICY`
- 蓝牙：`BLUETOOTH`、`BLUETOOTH_ADMIN`
- 广告：`AD_ID`、`ACCESS_ADSERVICES_*`
- 计费：`BILLING`
- 华为：`com.huawei.appmarket.service.commondata.permission.GET_COMMON_DATA`

自定义权限：

- `com.kaspersky.security.cn.permission.PROCESS_PUSH_MSG`
- `com.kaspersky.security.cn.permission.PUSH_PROVIDER`
- `com.kaspersky.security.cn.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION`

这些权限与“安全软件”的定位一致，但组合起来接近“设备管理/监控级”能力。用户安装前应理解其短信、联系人、无障碍、通知、设备管理员、全文件访问的授权含义。

---

## 十三、Privacy / 遥测 / 第三方

### 13.1 第三方 SDK

类名统计中可见：

- AppsFlyer：`com/appsflyer` 382 类，`app.appsflyer.com`、`go.onelink.me`
- Firebase：`firebaseinstallations`、`firebaseremoteconfig`、`firebaseremoteconfigrealtime`、`firebasestorage`、`crashlytics`
- 华为：`com/huawei` 2,400 类，HMS Push/Analytics/AAID/Update/ML
- Yandex：`com/yandex` 588 类，`login.yandex.ru`
- Rustore：`ru/rustore` 208 类，`stats.rustore.ru`
- hCaptcha：`com/hcaptcha` 31 类，`js.hcaptcha.com`
- Facebook：`com/facebook` 761 类，`www.facebook.com`、`graph`
- Google Ads：`pagead2.googlesyndication.com`、`www.googleadservices.com`

这些 SDK 会带来独立的设备标识、广告归因、崩溃上报、推送注册等数据流。报告不对其合规性下结论，仅确认集成事实。

### 13.2 主要数据流

| 数据 | 触发点 | 证据 |
| --- | --- | --- |
| 固件/设备统计 | 初始化/统计任务 | `FirmwareStatistic` 字段：codename、deviceName、display、fingerprint、manufacturer、model、product、release、isBasesAvailable、isRooted、license、thirdSources、verifyapps 等 |
| 应用信誉（WLIP） | 应用扫描/流行度统计 | `Wlip.send(...)` 传包名、installer、版本、APK/DEX MD5、APK SHA-256、SafetyNet 状态、类别 |
| KSN 云查 | 扫描/URL/文件判定 | `KsnRequestsManager`、`VerdictRequest*` |
| 泄漏检测 | 用户开启账号泄露检查 | `checkAccount(sha1)`、`checkNumbersNative(phones)` |
| VPN 遥测 | VPN 连接 | `VpnPerformanceAnalytics`、`dev_vpn_connect` 等 |
| 防盗命令回执 | 服务端下发命令 | `reportCommandSucceedNative`、`reportCommandError`、`reportGpsCommandResultNative` |

`FirmwareStatistic` 里的 `mIsRooted`、`mVerifyappsAdb` 等字段说明设备完整性状态会进入统计；但源码中没有找到 `setIsRooted` 调用，实际赋值可能由 native/序列化层完成。

---

## 十四、Native 细节

### 14.1 `libapp_services.so`

- 22,078,888 字节，365 个 JNI 导出。
- JNI 命名空间分布（按导出名前缀粗分）：
  - `com_kaspersky_components_*` 约 196（UCP、平台包装、统计、KSN、WhoCalls、URL、DNS 等）
  - `com_kaspersky_saas_*` 约 26（VPN/订阅）
  - `com_kaspersky_platform_*` 约 26
  - `com_kaspersky_whocalls_*` 约 25
  - `com_kaspersky_1clean_*` 约 21
  - `com_kavsdk_securestorage_*` 约 12
  - `com_kavsdk_shared_*` 约 10
  - 其余为 `com_kms_ksn`、`com_kavsdk_httpproxy`、`com_kavsdk_filemultiobserver`、`com_kavsdk_dnschecker`、`com_kaspersky_leak`、`com_kavsdk_featureusagestatistics`、`com_kaspersky_vpn`、`com_kavsdk_wifi` 等。
- 关键导出包括：
  - `UcpAddLicenseV2RepositoryImpl_nativeAddLicenseRequest/nativeCancelRequest/nativeInit`
  - `MyKasperskyPortalRepositoryImpl_activateNative/deactivateNative/sendStatus`
  - `KsnStatisticsControllerImpl_createNative/releaseNative/setStatisticsEnabledNative`
  - `VisitedSitesStatisticsRepositoryImpl_nativeSend`
  - `WhoCallsKsnProvider_initNative/getCallFilterStatisticAsync`
  - `VpnControllerImpl` 22 个
  - `NetworkScannerNativeImpl_nativeScanAddresses/nativeScanRange/nativeRequestPassiveDiscovery/...`
  - `UcpXmppChannelClient`、`UcpMobileClient`
  - `Pndb3Bridge`、`CryptoFile`、`PacketSenderImpl`、`P2PSender`
  - `FeatureUsageStatisticsSenderImpl`、`LibConfig`、`Architecture`、`EngineStarter`

这些导出名说明 native 不只是一个“扫描函数”，而是覆盖许可、账户、KSN、VPN、WhoCalls、P2P、NHDP 网络扫描、加密文件、统计的复合服务层。

### 14.2 `libkisa_native.so`

- 579,248 字节，Ghidra 12.1.4 分析到 1,595 个函数、657 个字符串。
- JNI 导出：
  - `Java_com_kms_signaturechecker_KisaSignatureChecker_construct`
  - `..._calculateHash`
  - `..._findHash`
  - `..._verifySignature`
  - `..._destroy`
  - `Java_com_kms_kmsshared_Utils_getPasswordHash`
  - `..._simulateNativeCrash`
  - `..._initNative`
  - `..._freeNative`
- `verifySignature` 的 Ghidra 伪代码显示，它通过 JNI 接口表调用 Java 对象方法，异常信息包括：
  - `Failed to initialize hashing property`
  - `Failed to initialize file params`
  - `Failed to initialize file body object`
  - `Failed to get context field`
  - `Failed to set hashing property`
  - `Failed to add file body object`
- Java 侧 `com.kms.signaturechecker.KisaSignatureChecker` 为 `@NotObfuscated`，方法 `construct(byte[][] registries)`、`calculateHash(String, InputStream)`、`findHash(byte[])`、`verifySignature(String, byte[])`；`findFileInRegistries` = `findHash(calculateHash(...))`。
- 唯一源码调用点：`com.kaspersky.components.ipm.e.java:474` 对下载的 IPM 内容调用 `verifySignature(name, byteArrayOutputStream.toByteArray())`。**它验证的是 IPM 推广内容包的签名，不是 APK 自校验。** 这一点需要特别澄清，避免把 `libkisa_native` 误判为“APK 完整性保护核心”。

### 14.3 `libscannative.so`

JNI 导出为：

```
Java_com_huawei_hms_scankit_util_OpencvJNI_adaptiveBinary
..._imageResize
..._imageRotate
..._multiBarcodeDetect
..._QuadFitting
```

这是华为 HMS ScanKit 的图像/条码处理库，不是卡巴斯基恶意软件扫描引擎。

### 14.4 `libwireguard_go.so`

Go 版 WireGuard，含 `vpn`、`wireguard` 字符串；`apkid` 报 `anti_hook: syscalls`，属于 Go 运行时/网络库特征。它是 VPN 数据面，不承担杀毒逻辑。

### 14.5 `libcore_dump_watchdog.so`

仅 5 KB，含 `DoCoreDump`、`dlopen/dlsym/dlclose`，更像崩溃转储辅助库，不是主要防护组件。

---

## 十五、风险与设计观察

> 以下为静态观察，未做动态利用验证；按“风险线索”而非“已确认漏洞”阅读。

1. **导出组件面偏宽**：25 个导出无权限组件，其中 `KsConnectService` 基类无调用方校验、`ShowFirebaseIpmActivity`/`IpmLicenseNotificationActivity` 直接消费外部 extras，建议重点动态测试。`RemoteSecuritySubscriberService` 有证书白名单，风险相对低。
2. **无障碍 + 通知监听 + 短信 + DeviceAdmin 的组合权限极强**：这使应用具备读屏、读通知、读短信、锁屏/清数据的能力。对安全软件而言是功能必需，但一旦被供应链或本地攻击滥用，影响远超普通应用。
3. **Root 检测受远程配置与缓存影响**：`scan_self_root_enabled` 可关闭“自我 Root 扫描”，`undetectableThreats` 可直接把 `DeviceRooted` 标记为不检测并返回空结果，`root_detector` 结果缓存 23 小时；`ShouldIgnoreIsRooted` 的存在说明 native 还有忽略开关。对 Root 规避而言，这些是比“找 RootBeer 字符串”更值得研究的方向；对普通用户而言，Root 检测并非不可绕过。
4. **签名校验范围有限**：`libkisa_native` 的 `verifySignature` 只用于 IPM 内容，未发现 APK 自校验/完整性校验链。APK 的完整性主要依赖 Android 安装时 v2 签名校验；运行时未看到自校验调用。
5. **明文例外**：`ipm.kaspersky.com`、`touch.kaspersky.com` 允许明文，若这些请求携带设备标识/推广参数，链路层可见。需要抓包确认实际内容。
6. **`persistent=true` 与 `requestLegacyExternalStorage=true`**：前者在普通应用上通常无效，后者在 target 36 上基本被 scoped storage 取代；保留这些声明更多是历史兼容/厂商白名单场景，不能据此判断实际权限。
7. **动态防护证据有限**：没有发现卡巴斯基自有 Java 代码的 `FRIDA`/`XPOSED` 检测；`apkid` 的 anti-VM/anti-debug 多数来自第三方。Native 是否有反调试/反注入未做完整逆向，不能下“没有”的结论。

---

## 十六、方法与可复现性

### 16.1 工具链

- REA CLI：`inspect-apk-signature`、`inspect-android-package`、`analyze`、`decompile`、`inspect-binary-layout`
- apktool 3.0.3：`apktool d --no-src`
- JADX 1.5.7：在 GitHub Actions runner 上执行全量反编译，`-Xmx10g`、`--threads-count 4`、timeout 5400s
- 自写 DEX parser：统计 DEX 类名、字符串、包分布
- apkid 3.2.0：加固/反调试指纹
- Ghidra 12.1.4：`libkisa_native.so` 函数/字符串/`verifySignature` 伪代码
- `strings`/`readelf`/`nm`：native 符号、导入、 hardening

### 16.2 Runner 过程

- 工作流：`.github/workflows/kaspersky-jadx.yml`，分支 `ci/kaspersky-jadx`
- 结果分支：`re/kaspersky-jadx`
- 共两轮：
  - run #1 打包步骤缺少 `mkdir -p dist/src/com`，tar 为空（108 字节）；
  - 修复后 run #2 成功产出 41,047 个 Java 文件，`jadx_exit=3`（400 个方法报错，属大包正常现象）。
- 仅有 `com.kaspersky`、`com.kaspersky_clean`、`com.kms`、`com.kavsdk` 四个自有包被打包，共 7,306 个 Java 文件、约 55 MB；`x/*` 与第三方库未纳入，避免源码包过大。

### 16.3 本分支附带材料

为便于复核，`kaspersky` 分支除本报告外还附带：

- `kaspersky-source/`：四个自有包的反编译源码压缩包（4,565 + 2,147 + 270 + 324 = 7,306 个 Java 文件）及 `README.md`；
- `kaspersky-evidence/`：`signature.json`、`androidpkg.json`、`apkid.json`、`jadx-SUMMARY.md`、`jni_app_services.txt`、`kisa_analyze.json`、`kisa_verify.json`、`summary.json`、`dex-sizes.txt` 及说明。

这些材料与正文结论对应；源码包不是原始工程，限制见 `kaspersky-source/README.md`。

### 16.4 局限

1. 未做动态执行：没有可用 Android 设备/模拟器，Frida/动态调试未执行；所有“行为”结论来自代码/字符串/Manifest。
2. Native 只对 `libkisa_native` 做了较完整 Ghidra 分析；`libapp_services` 22 MB 只做了 JNI/字符串/导入级分析，未逐函数反编译 Root 扫描、KSN 协议、UCP 状态机。
3. `x/*` 混淆类未在 JADX 源码包中，`x/f5`（无障碍事件管线）、`x/jeg`（root 任务）等只能通过 smali 局部阅读；部分调用链未闭环。
4. JADX 有 400 个方法报错，个别 Kotlin 内联/协程类可能缺失或反编译不完整。
5. 组件 `exported` 统计基于 Manifest 静态解析；`RemoteSecuritySubscriberService` 等有运行时白名单，不能仅凭 `exported` 判断可利用性。

---

## 十七、总体评价

卡巴斯基这版客户端是典型的“商业安全软件 + 重 native”架构：

- **防护核心成熟**：病毒库、隔离区、KSN、Root 扫描、URL 检查、VPN 数据面均有独立 native 组件；Java 层只做编排。
- **权限与能力极强**：无障碍、通知监听、短信、DeviceAdmin、全文件访问、悬浮窗、安装包等权限组合，符合安全软件定位，但攻击面与隐私面都很大。
- **Root 检测比表层复杂**：`rootdetector.jar`/`root.rdb`/`RootScanBaseImpl` 说明其使用引擎化 Root 扫描；`x/xw3.J()` 的 RootBeer 逻辑属于 Firebase，不应混淆。
- **导出组件值得继续动态验证**：`KsConnectService`、IPM Activity、DeepLinkingActivity 是下一轮动态测试的优先目标。
- **APK 自校验不是重点**：目前只确认 IPM 内容签名校验；若要评估“改包/重打包”防护，应重点看 native 是否在别处校验 APK 签名/摘要，而不是 `libkisa_native`。

---

## 附录 A：主要网络端点

**卡巴斯基自有/许可/KSN：**

- `ucp.kaspersky-labs.com`、`beta.ucp.kaspersky-labs.com`、`demo.ucp.kaspersky-labs.com`
- `center.kaspersky-labs.com`、`center.beta.kaspersky-labs.com`、`center.demo.kaspersky-labs.com`
- `gfa.licensemanager.kaspersky-labs.com`、`gfa-bkg.licensemanager.kaspersky-labs.com`
- `api.ktag.kaspersky-labs.com`、`api.beta.ktag.kaspersky-labs.com`
- `api.petka.kaspersky-labs.com`、`api.beta.petka.kaspersky-labs.com`
- `ds.kaspersky.com:443`
- `my.kaspersky.com`
- `redirect.kaspersky.com`
- `shop.kaspersky.ru`
- `support.kaspersky.ru/avzscripts/wsmobile/`
- `www.kaspersky.com`
- `touch.kaspersky.com`
- `ipm.kaspersky.com`、`ipmdemo.kaspersky.com`、`ipmdemostat.kaspersky.com`
- `uis.kaspersky.com`
- `mobile.kaspersky.local`

**第三方：**

- `app.appsflyer.com`、`go.onelink.me`
- `firebaseinstallations.googleapis.com`、`firebaseremoteconfig.googleapis.com`、`firebaseremoteconfigrealtime.googleapis.com`、`firebasestorage.googleapis.com`、`firebase-settings.crashlytics.com`
- `pagead2.googlesyndication.com`、`www.googleadservices.com`
- `accounts.google.com`、`www.googleapis.com`
- `login.yandex.ru`
- `stats.rustore.ru`
- `js.hcaptcha.com`
- `www.facebook.com`、`graph`
- `vk.com`、`m.vk.com`
- `avfw.orange.fr`

> `github.com`、`www.slf4j.org`、`developer.android.com` 等为库文档/开源地址，不是业务端点。

## 附录 B：关键源码/证据索引

| 主题 | 路径 |
| --- | --- |
| 应用入口 | `com/kaspersky/TheApplication.java` |
| 引擎单例 | `com/kavsdk/antivirus/impl/a.java` |
| 病毒库存储 | `com/kavsdk/antivirus/impl/BasesStorage.java` |
| Root 任务 | `x/jeg`（`smali_classes4`）、`x/beg`、`x/xdg`（`smali_classes5`） |
| 开机清理 | `com/kms/kmsdaemon/BootReceiver.java` |
| 设备管理员 | `com/kms/selfprotection/DeviceAdmin.java`、`res/xml/device_admin.xml` |
| 防盗命令 | `com/kaspersky/components/ucp/UcpCommandClient.java`、`com/kaspersky/kts/antitheft/remoting/AntiThiefCommandType.java` |
| 短信入口 | `com/kms/kmsdaemon/SMSReceiver.java` |
| 无障碍 | `com/kaspersky/components/accessibility/KasperskyAccessibility.java`、`res/xml/accessibility_service_config.xml` |
| URL 检查 | `com/kaspersky/components/urlchecker/UrlChecker.java`、`UrlCategory.java` |
| KSN | `com/kaspersky/components/ksncontrol/KsnRequestsManager.java` |
| 泄漏检测 | `com/kaspersky/leak_checker/domain/EmailLeakCheckerApiImpl.java`、`PhoneLeakCheckerApiImpl.java` |
| VPN | `com/kaspersky/saas/vpn/VpnControllerImpl.java`、`VpnServiceEx.java`、`c.java` |
| 签名校验 | `com/kms/signaturechecker/KisaSignatureChecker.java`、`libkisa_native.so` |
| 网络安全配置 | `res/xml/network_security_config.xml` |
| Runner 产物 | `reports/kaspersky-jadx/`（在 `re/kaspersky-jadx` 分支） |

## 附录 C：关键哈希/标识

- APK SHA-256：`e2ab239f16a957d8af034f8ae17bd066c1bb30cdc4e85a7a1c8cb129720d3f9f`
- 证书 SHA-256：`a9d6f534f2819ab7b62ded3f6847eb4905d6ef4f0a39810dc81ee7fec6743386`
- 证书序列号：`4D95AB76`
- 包名：`com.kaspersky.security.cn`
- 版本：`11.132.4.15720` / `67883`
- R8 map id：`fe499aecb75831151fe022eb891727bb9c2250be1e94aa6435ea276f926504aa`

---

*报告完。所有结论均来自上述固定样本的静态分析；未对任何服务器、账号或第三方系统进行未授权访问。*
