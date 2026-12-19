# 汽水音乐 APK 静态分析报告（首轮）
> 仅静态读取（解包、读 DEX/so/资源、验签）。未运行 App、未抓流量、未调用接口。

## 身份
- 包名 `com.luna.music`，v22.1.0（versionCode 100221030）
- minSdk 21 / targetSdk 30 / compileSdk 34
- 大小 125.49 MB，SHA-256 `4ebab12053d710b3c7ec6262441f9cfd1238f0c92b9626c98181ea5eaea9ee2e`
- MD5 `c5a7c846e784ce7d5f4f51a8c88a1fec`

### 签名
- 主体：`C=CN, ST=Sh, L=Sh, O=Luna, OU=Luna, CN=Luna`
- 证书 SHA-256：`8e3486ea321e7322eca201abd234567c7e4ed328466c393284063a948837557c`
- 证书序列号：`6F53017F`
- 方案：v2=True、v3=True、v1=True

## 技术栈
- DEX 合计 221.2 MB，类描述符约 180128 个
- Flutter：未发现（flutter_assets=False, libflutter.so=False, libapp.so=False）
- 其他运行时特征：RN=False, Hermes=False, Unity=False, TBS/X5=False
- 原生库 155 个：`libaudioeffect.so`(7541KB)、`libsscronet.so`(6012KB)、`liblynx.so`(4399KB)、`libbmf_hydra.so`(4282KB)、`libttquic.so`(4046KB)、`libttffmpeg.so`(3689KB)、`libmetasec_ml.so`(3576KB)、`libbytenn.so`(3074KB)、`libbdbadger.so`(3063KB)、`libttmplayer.so`(2950KB)、`libavmdlv2.so`(2658KB)、`libmali_gpu_perf_counter.so`(2530KB)、`liblivestrategy.so`(2466KB)、`libpreload.so`(2417KB)
- ABI：arm64-v8a

## 第三方 SDK / 基础库（按类数）
| 名称 | 类数 |
|---|---|
| 字节 APM / Crash | 1507 |
| Gson | 624 |
| 华为 HMS | 571 |
| 字节 Tea 埋点 | 349 |
| Lottie | 301 |
| 字节 风控 / 安全 | 240 |
| 字节 直播/音视频 | 186 |
| 字节 TTNet 网络库 | 168 |
| Apache HttpClient | 100 |
| 字节 Hybrid WebView | 28 |

## 权限（219 条，敏感 13 条）
- `CHANGE_WIFI_STATE` — 改 WiFi 状态
- `ACCESS_WIFI_STATE` — 读 WiFi 状态
- `CAMERA` — 相机
- `REQUEST_INSTALL_PACKAGES` — 可拉起安装其他 APK
- `READ_EXTERNAL_STORAGE` — 读外部存储
- `SYSTEM_ALERT_WINDOW` — 悬浮窗
- `WRITE_EXTERNAL_STORAGE` — 写外部存储
- `RECORD_AUDIO` — 录音
- `QUERY_ALL_PACKAGES` — 可枚举全部已装应用
- `ACCESS_COARSE_LOCATION` — 粗略定位
- `ACCESS_FINE_LOCATION` — 精确定位
- `BLUETOOTH_CONNECT` — 蓝牙连接
- `POST_NOTIFICATIONS` — 发送通知

## 组件（686 个，对外可见 75 个）
- [activity] `com.luna.biz.main.main.MainActivity` filters=1
- [activity] `com.luna.biz.main.main.SchemeActivity` filters=6
- [activity] `com.luna.music.wxapi.WXEntryActivity` filters=0
- [activity] `com.luna.music.douyinapi.DouYinEntryActivity` filters=0
- [activity] `com.minix.ShortcutProxyActivity` filters=0
- [activity] `com.minix.game.ShortcutProxyActivity` filters=0
- [activity] `com.luna.biz.profile.impl.account.DouyinEntryActivity` filters=0
- [activity] `com.luna.music.wxapi.WXPayEntryActivity` filters=0
- [activity] `com.bytedance.ug.sdk.luckydog.tokenunion.dataunion.DataUnionActivity` filters=1
- [activity] `com.alipay.sdk.app.AlipayResultActivity` filters=1
- [activity] `com.bytedance.caijing.sdk.infra.base.impl.alipay.CJPayAlipaySignReturnActivity` filters=1
- [activity] `com.bytedance.account.sdk.login.entry.DouyinEntryActivity` filters=0
- [activity] `com.bytedance.account.sdk.login.entry.TTEntryActivity` filters=0
- [activity] `com.bytedance.push.notification.PushActivity` filters=1
- [activity] `com.bytedance.push.alliance.partner.Activity21` filters=0
- [activity] `com.bytedance.push.alliance.partner.Activity22` filters=0
- [activity] `com.bytedance.push.alliance.partner.Activity23` filters=0
- [activity] `com.ss.android.account.group_onekey.AccountGroupAuthCallbackActivity` filters=0
- [activity] `com.ss.android.account.share.data.write.activity.ShareDataActivity` filters=0
- [activity] `com.bytedance.sdk.open.douyin.impl.openapp.startapp.DouYinSDKEntryActivity` filters=0
- [activity] `com.sina.weibo.sdk.share.ShareResultActivity` filters=2
- [activity] `com.alipay.sdk.app.PayResultActivity` filters=0
- [activity] `com.xiaomi.mipush.sdk.NotificationClickedActivity` filters=0
- [activity-alias] `com.luna.music.auth.AccountGroupAuthCallbackActivity` filters=0
- [service] `com.ss.android.message.NotifyService` filters=1
- [service] `com.heytap.msp.push.service.DataMessageCallbackService` filters=1
- [service] `com.xiaomi.mipush.sdk.PushMessageHandler` filters=0
- [service] `com.xiaomi.mipush.sdk.WidgetProviderPushMessageHandler` filters=0
- [service] `com.luna.biz.playing.player.PlayerService` filters=2
- [service] `com.bytedance.ug.sdk.luckydog.task.CrossoverService` filters=1
自定义 scheme：`luna://`、`cj_pay_alipay_sign://`、`cjsign://com.luna.music`

## 网络安全配置
- usesCleartextTraffic=None, networkSecurityConfig=None, allowBackup=None, debuggable=None
- meta-data 48 条：`VERSION_NAME`、`RELEASE_BUILD`、`VERSION_CODE`、`UPDATE_VERSION_CODE`、`SS_VERSION_NAME`、`SS_VERSION_CODE`、`UPDATE_VERSION_CODE`、`design_width`、`design_height`、`meta_channel`、`support_vivo_musicwidgetmix_value`、`support_vivo_musicwidgetmix_token`、`support_vivo_musicwidgetmix_logo_color`、`com.amap.api.v2.apikey`、`com.huawei.hms.client.appid`、`APPKEY`、`com.vivo.push.app_id`、`com.vivo.push.api_key`、`com.hihonor.push.app_id`、`com.alliance.sdk.version.name`、`com.alliance.sdk.version.code`、`com.alliance.sdk.update.version.code`、`com.depths.sdk.support.mr`、`com.depths.sdk.support.md`、`com.xiaomi.security.xsof.client.version`、`com.bytedance.org.chromium.content.browser.SANDBOXED_SERVICES_NAME`、`com.bytedance.org.chromium.content.browser.NUM_SANDBOXED_SERVICES`、`com.bytedance.org.chromium.content.browser.PRIVILEGED_SERVICES_NAME`、`com.bytedance.org.chromium.content.browser.NUM_PRIVILEGED_SERVICES`、`org.chromium.content.browser.SANDBOXED_SERVICES_NAME`

## 网络端点（281 个唯一 host，Top 40）
| host | 次数 |
|---|---|
| `sf3-fe-tos.pglstatp-toutiao.com` | 56 |
| `p3-luna.douyinpic.com` | 33 |
| `lf1-webcastcdn-tos.douyinstatic.com` | 30 |
| `lf-webcast-gr-sourcecdn.bytegecko.com` | 29 |
| `p26-luna.douyinpic.com` | 28 |
| `p6-luna.douyinpic.com` | 28 |
| `bytedance.feishu.cn` | 26 |
| `lf3-webcastcdn-tos.douyinstatic.com` | 26 |
| `lf3-static.bytednsdoc.com` | 25 |
| `polaris.zijieapi.com` | 23 |
| `mon.snssdk.com` | 22 |
| `mon.zijieapi.com` | 18 |
| `p3-ecop-imagex.byteimg.com` | 18 |
| `ad.zijieapi.com` | 12 |
| `aweme.snssdk.com` | 12 |
| `lf-ecom-gr-sourcecdn.bytegecko.com` | 10 |
| `www.w3.org` | 9 |
| `i.snssdk.com` | 9 |
| `log.snssdk.com` | 9 |
| `apps.bytesfield.com` | 8 |
| `webcast.amemv.com` | 8 |
| `openmobile.qq.com` | 8 |
| `restsdk.amap.com` | 8 |
| `is.snssdk.com` | 7 |
| `schemas.android.com` | 7 |
| `mclient.alipay.com` | 7 |
| `scc.bytedance.com` | 7 |
| `tosv.byted.org` | 7 |
| `lf3-cdn-tos.draftstatic.com` | 7 |
| `log.zijieapi.com` | 6 |
| `tp-pay.snssdk.com` | 6 |
| `127.0.0.1` | 6 |
| `login.imgcache.qq.com` | 6 |
| `lf-webcast-sourcecdn-tos.bytegecko.com` | 6 |
| `wap.cmpassport.com` | 6 |
| `lf-sourcecdn-tos.bytegecko.com` | 6 |
| `xmlpull.org` | 5 |
| `monsetting.toutiao.com` | 5 |
| `bytedance.larkoffice.com` | 5 |
| `praisewindow.ugsdk.cn` | 5 |

## 凭据相关字段名（只统计字段名，不列出取值）
- `appid`×711、`accesskey`×311、`app_id`×243、`secretkey`×202、`appkey`×79、`access_key`×78、`hmackey`×51、`aeskey`×23、`app_key`×20、`secret_key`×16、`appsecret`×9、`app-id`×5

## 加固指纹（apkid）
- packer: DexGuard ×1
- protector: Xiaomi Security Open Service Client SDK ×1
- anti_vm: Build.MANUFACTURER check ×18、SIM operator check ×10、Build.MODEL check ×9、Build.FINGERPRINT check ×8、Build.BOARD check ×7、network operator name check ×7、possible Build.SERIAL check ×7、Build.PRODUCT check ×5、subscriber ID check ×2、ro.kernel.qemu check ×2
- anti_hook: syscalls ×7
- compiler: r8 ×21

## 局限
- 静态结论；运行期行为需设备或抓包证据。签名仅做 v2/v3 块与证书主体提取，未做密码学验签。
