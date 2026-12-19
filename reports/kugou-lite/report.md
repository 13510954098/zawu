# 酷狗概念版 APK 静态分析报告（首轮）
> 仅静态读取（解包、读 DEX/so/资源、验签）。未运行 App、未抓流量、未调用接口。

## 身份
- 包名 `com.kugou.android.lite`，v5.3.4（versionCode 11640）
- minSdk 22 / targetSdk 30 / compileSdk 34
- 大小 112.66 MB，SHA-256 `801fc2ea4791c2f1dcb73f9ae21bd72161e2d2de4c243749b9587f501dbf9040`
- MD5 `d9f4ea36baea4b3554d3b5fc5912e381`

### 签名
- 主体：`C=China, ST=GuangDong, L=GuangZhou, O=KuGou, OU=Kugou Networks, CN=Mobile Kugou`
- 证书 SHA-256：`f82fcbad134685bfd459f937066995043cd11fc0f96588e24ba3d04a7563bcf1`
- 证书序列号：`4D89A109`
- 方案：v2=True、v3=True、v1=True

## 技术栈
- DEX 合计 111.6 MB，类描述符约 103671 个
- Flutter：未发现（flutter_assets=False, libflutter.so=False, libapp.so=False）
- 其他运行时特征：RN=False, Hermes=False, Unity=False, TBS/X5=False
- 原生库 108 个：`libZegoLiveRoom.so`(15169KB)、`libhippy.so`(14722KB)、`libTPCore-master.so`(11139KB)、`libliteavsdk.so`(6836KB)、`libDownloadProxy.so`(6265KB)、`libffmpeg.so`(5754KB)、`libtp2p.so`(4549KB)、`libcronet.66.0.3359.158.so`(4397KB)、`libpag.so`(3606KB)、`libtxffmpeg.so`(2949KB)、`libkugouplayer.so`(2925KB)、`libmegface.so`(2233KB)、`libeffect0.so`(2198KB)、`libjengine.so`(2107KB)
- ABI：arm64-v8a

## 第三方 SDK / 基础库（按类数）
| 名称 | 类数 |
|---|---|
| 腾讯 广点通 GDT | 1162 |
| 腾讯 乐器/音视频 | 739 |
| Glide | 585 |
| 华为 HMS | 488 |
| Protobuf | 461 |
| Gson | 299 |
| Apache HttpClient | 295 |
| Lottie | 288 |
| 腾讯 风控 Turing | 232 |
| 腾讯 MMKV / 存储 | 28 |
| MMKV (通用) | 28 |
| 腾讯 灯塔 Beacon | 2 |

## 权限（104 条，敏感 15 条）
- `SYSTEM_ALERT_WINDOW` — 悬浮窗
- `READ_PHONE_STATE` — 可读设备/运营商标识
- `WRITE_EXTERNAL_STORAGE` — 写外部存储
- `ACCESS_WIFI_STATE` — 读 WiFi 状态
- `BLUETOOTH_CONNECT` — 蓝牙连接
- `GET_TASKS` — 读运行任务栈
- `CHANGE_WIFI_STATE` — 改 WiFi 状态
- `CAMERA` — 相机
- `RECORD_AUDIO` — 录音
- `REQUEST_INSTALL_PACKAGES` — 可拉起安装其他 APK
- `ACCESS_COARSE_LOCATION` — 粗略定位
- `ACCESS_FINE_LOCATION` — 精确定位
- `READ_EXTERNAL_STORAGE` — 读外部存储
- `POST_NOTIFICATIONS` — 发送通知
- `QUERY_ALL_PACKAGES` — 可枚举全部已装应用

## 组件（456 个，对外可见 51 个）
- [activity] `com.kugou.android.app.splash.foresplash.ForeSplashActivity` filters=1
- [activity] `com.kugou.android.app.splash.SplashActivity` filters=14
- [activity] `com.kugou.android.app.youngpush.HwPushTransferActivity` filters=4
- [activity] `com.kugou.android.lite.wxapi.WXEntryActivity` filters=0
- [activity] `com.kugou.android.lite.wxapi.WXPayEntryActivity` filters=0
- [activity] `com.kugou.android.userCenter.newest.SelectUserCenterBgPicActivity` filters=1
- [activity] `com.tencent.tauth.AuthActivity` filters=2
- [activity] `com.kugou.android.setting.activity.ForNoPrivacySettingActivity` filters=1
- [activity] `com.kugou.android.useraccount.VIPInfoFragment` filters=1
- [activity] `com.kugou.framework.musicfees.ui.feeintercept.FeeInterceptWebActivity` filters=1
- [activity] `com.kugou.android.useraccount.VIPUpgradeFragment` filters=1
- [activity] `com.kugou.framework.musicfees.ui.WalletRechargeSimpleActivity` filters=1
- [activity] `com.kugou.android.basic.BasicMainActivity` filters=1
- [activity] `com.kugou.android.app.splash.FxCoreLiveActivity` filters=1
- [activity] `com.kugou.android.app.splash.GCShortcutEntryActivity` filters=1
- [activity] `com.kugou.android.app.splash.MHShortcutEntryActivity` filters=1
- [activity] `com.kugou.android.app.splash.H5AreaShortcutEntryActivity` filters=1
- [activity] `com.kugou.android.app.splash.shortcut.ShortcutEntryActivity` filters=1
- [activity] `com.kugou.android.app.splash.MiniAppEntryActivity` filters=1
- [activity] `com.kugou.android.app.splash.PersonFMShortcutEntryActivity` filters=1
- [activity] `com.kugou.android.useraccount.CloudRegisterFragment` filters=1
- [activity] `com.xiaomi.mipush.sdk.NotificationClickedActivity` filters=0
- [activity] `com.alipay.sdk.app.PayResultActivity` filters=0
- [activity] `com.alipay.sdk.app.AlipayResultActivity` filters=0
- [activity] `com.bytedance.android.openliveplugin.stub.activity.DouyinAuthorizeActivityProxy` filters=0
- [activity] `com.bytedance.android.openliveplugin.stub.activity.DouyinAuthorizeActivityLiveProcessProxy` filters=0
- [activity] `com.xingin.xhssharesdk.core.XhsShareActivity` filters=0
- [activity] `com.sina.weibo.sdk.share.ShareTransActivity` filters=1
- [activity] `com.tme.karaoke.lib_remoteview.core.remote.RemoteZygoteActivity` filters=0
- [activity-alias] `com.kugou.android.lite.app.logo_icon_bak` filters=14
自定义 scheme：`kugouyouth://start.weixin`、`kugouyouth://startx5.com`、`kugouyouth://start.fanxing`、`kugouyouthURL://start.fanxing`、`kugouyouthurl://start.fanxing`、`kugouyouth://start.ktv`、`kugouyouthURL://start.ktv`、`young_kappid://kugou.app`、`kugouyouth://m.kugou.com`、`kugouyouth://kugou.com`、`kugouyouth://youth.kugou.com`、`customscheme://com.kugou.android.lite`、`kupush://com.kugou.lite`、`honorpushscheme://com.kugou.android.lite`、`vpushscheme://com.kugou.android.lite`、`tencent101706348://`、`tencent205141://`、`kugouyouth://start.weixin`、`kugouyouth://startx5.com`、`kugouyouth://start.fanxing`、`kugouyouthURL://start.fanxing`、`kugouyouthurl://start.fanxing`、`kugouyouth://start.ktv`、`kugouyouthURL://start.ktv`、`young_kappid://kugou.app`、`kugouyouth://m.kugou.com`、`kugouyouth://kugou.com`、`kugouyouth://youth.kugou.com`、`customscheme://com.kugou.android.lite`

## 网络安全配置
- usesCleartextTraffic=None, networkSecurityConfig=None, allowBackup=None, debuggable=None
- meta-data 39 条：`support_vivo_musicwidgetmix_value`、`support_vivo_musicwidgetmix_token`、`oplus.compat.features.disable`、`android.allow_multiple_resumed_activities`、`appid`、`quick_login_version`、`TINKER_ID`、`QIHOO_UPDATE_CHANNEL`、`com.baidu.lbsapi.API_KEY`、`com.kugou.glide.GlideConfiguration`、`android.max_aspect`、`91SMARTUPDATE_CHANNEL`、`FX_UMS_PRODUCT_ID`、`FX_UMS_PRODUCT_KEY`、`FX_UMS_CHANNEL`、`KTV_UMS_PRODUCT_ID`、`KTV_UMS_PRODUCT_KEY`、`KTV_UMS_CHANNEL`、`com.hihonor.push.app_id`、`com.vivo.push.api_key`、`com.vivo.push.app_id`、`MIPUSH_SDK_VERSION_CODE`、`MIPUSH_SDK_VERSION_NAME`、`com.hihonor.push.sdk_version`、`availableLoaded`、`com.huawei.hms.client.service.name:push`、`com.huawei.hms.min_api_level:push:push`、`com.huawei.hms.client.service.name:base`、`com.huawei.hms.min_api_level:base:hmscore`、`com.huawei.hms.client.service.name:opendevice`

## 网络端点（415 个唯一 host，Top 40）
| host | 次数 |
|---|---|
| `gateway.kugou.com` | 429 |
| `youthimgbssdl.kugou.com` | 233 |
| `youth.kugou.com` | 148 |
| `activity.kugou.com` | 142 |
| `sf3-fe-tos.pglstatp-toutiao.com` | 65 |
| `h5.kugou.com` | 52 |
| `m.kugou.com` | 48 |
| `imge.kugou.com` | 46 |
| `androidbizstaticbssdl.kugou.com` | 30 |
| `acsing.kugou.com` | 26 |
| `www.w3.org` | 25 |
| `kugroup.mobile.kugou.com` | 23 |
| `github.com` | 23 |
| `www.kugou.com` | 17 |
| `10.16.4.101` | 17 |
| `10.16.4.102` | 17 |
| `10.16.4.158` | 17 |
| `10.16.4.161` | 17 |
| `172.17.12.129` | 17 |
| `172.17.13.41` | 17 |
| `sound.bssdlbig.kugou.com` | 14 |
| `m3ws.kugou.com` | 13 |
| `ads.service.kugou.com` | 10 |
| `expendablekmrcdn.kugou.com` | 10 |
| `mweb.bssdl.kugou.com` | 10 |
| `ttc.gdt.qq.com` | 10 |
| `code.google.com` | 10 |
| `mclient.alipay.com` | 9 |
| `schemas.android.com` | 9 |
| `acshow.kugou.com` | 9 |
| `openapi.kugou.com` | 9 |
| `kugouvip.kugou.com` | 9 |
| `webimg.kgimg.com` | 9 |
| `fxvideoimg.bssdl.kugou.com` | 9 |
| `fx.service.kugou.com` | 9 |
| `user-images.githubusercontent.com` | 9 |
| `xs.gdt.qq.com` | 9 |
| `msg.mobile.kugou.com` | 8 |
| `openmobile.qq.com` | 8 |
| `reactjs.org` | 8 |

## 凭据相关字段名（只统计字段名，不列出取值）
- `appid`×520、`appkey`×88、`app_id`×87、`secretkey`×35、`aeskey`×29、`app_key`×13、`accesskey`×10、`aes_key`×5、`appsecret`×5、`app-id`×3、`secret_key`×3、`signkey`×2

## 加固指纹（apkid）
- 混淆器（obfuscator）: Obfuscator-LLVM version 9.x ×1
- 反虚拟机（anti_vm）: Build.MANUFACTURER check ×11、SIM operator check ×8、Build.MODEL check ×7、Build.PRODUCT check ×7、Build.BOARD check ×7、Build.FINGERPRINT check ×6、Build.TAGS check ×4、network operator name check ×4、subscriber ID check ×4、possible Build.SERIAL check ×4
- 反调试（anti_debug）: Debug.isDebuggerConnected() check ×2
- 反 Hook（anti_hook）: syscalls ×6
- 编译器（compiler）: r8 ×15、unknown (please file detection issue!) ×2、r8 without marker (suspicious) ×1、dx ×1

## 局限
- 静态结论；运行期行为需设备或抓包证据。签名仅做 v2/v3 块与证书主体提取，未做密码学验签。
