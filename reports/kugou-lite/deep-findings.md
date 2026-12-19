# 深扫发现（签名 / 加密 / 风控 / 证书固定 / 硬编码候选）

- Java 文件总数：48923
- 命中打分文件：847（Top 80 见 highlights.txt）
- 名称含签名/加密关键词：112；网络相关：339；安全/风控相关：385；JSBridge：30；native loadLibrary：59

## 值得优先细读的类（按打分）
| 分数 | 文件 | 原因 |
|---|---|---|
| 7 | `com/tencent/cloud/huiyansdkface/okhttp3/internal/http/RetryAndFollowUpInterceptor.java` | name:net, okhttp-interceptor, cert/trust |
| 7 | `okhttp3/internal/http/RetryAndFollowUpInterceptor.java` | name:net, okhttp-interceptor, cert/trust |
| 6 | `com/tencent/cloud/huiyansdkface/okhttp3/internal/connection/RealConnection.java` | okhttp-interceptor, cert/trust |
| 6 | `com/tencent/cloud/huiyansdkface/wehttp2/WeConfig.java` | okhttp-interceptor, cert/trust |
| 6 | `okhttp3/internal/connection/RealConnection.java` | okhttp-interceptor, cert/trust |
| 5 | `com/tencent/turingfd/sdk/ams/ga/UrsaMajor.java` | name:sign/crypto, risk-sdk |
| 5 | `com/tencent/turingfd/sdk/ams/ga/UrsaMinor.java` | name:sign/crypto, risk-sdk |
| 4 | `com/kugou/android/voicehelper/dingdang/TVSService.java` | retrofit/其他 |
| 4 | `com/kugou/android/voicehelper/network/HttpLoggingInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/kugou/common/network/AbsHttpClient.java` | name:net, cert/trust |
| 4 | `com/kugou/common/network/intercept/AbsAckInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/kugou/common/network/intercept/WeakNetworkInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/kugou/common/network/interceptor/RetrofitRequestInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/kugou/fanxing/core/common/http/interceptor/LiveAndroidIdEncryptInterceptor.java` | name:sign/crypto, name:net |
| 4 | `com/kugou/qmethod/pandoraex/monitor/NetOkHttpMonitor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/okhttp3/OkHttpClient.java` | name:net, cert/trust |
| 4 | `com/tencent/cloud/huiyansdkface/okhttp3/internal/cache/CacheInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/okhttp3/internal/connection/ConnectInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/okhttp3/internal/http/BridgeInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/okhttp3/internal/http/CallServerInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/okhttp3/internal/http/RealInterceptorChain.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/wehttp2/MockInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/wehttp2/RetryInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/cloud/huiyansdkface/wehttp2/TimeoutInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/tencent/turingfd/sdk/ams/ga/ITuringDID.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/ITuringDIDCallback.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/ITuringDeviceInfoProvider.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/ITuringIoTFeatureMap.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/ITuringPkgProvider.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/ITuringPrivacyPolicy.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/RiskDetectReq.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/RiskDetectResp.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/TuringIDService.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/TuringRiskService.java` | name:sec, risk-sdk |
| 4 | `com/tencent/turingfd/sdk/ams/ga/TuringSDK.java` | name:sec, risk-sdk |
| 4 | `okhttp3/OkHttpClient.java` | name:net, cert/trust |
| 4 | `okhttp3/internal/cache/CacheInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `okhttp3/internal/connection/ConnectInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `okhttp3/internal/http/BridgeInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `okhttp3/internal/http/CallServerInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `okhttp3/internal/http/RealInterceptorChain.java` | name:net, okhttp-interceptor |
| 3 | `androidx/core/os/CancellationSignal.java` | name:sign/crypto |
| 3 | `androidx/webkit/internal/SpeculativeLoadingParametersAdapter.java` | name:sign/crypto |
| 3 | `com/byakv/z/TTEncryptUtils.java` | name:sign/crypto |
| 3 | `com/byazt/bj/hn.java` | cert/trust |
| 3 | `com/byazt/di/hn.java` | cert/trust |
| 3 | `com/byazt/ec/TTEncryptUtils.java` | name:sign/crypto |
| 3 | `com/byazt/jv/fo.java` | cert/trust |
| 3 | `com/byazt/lp/c.java` | cert/trust |
| 3 | `com/byazt/lp/pr.java` | cert/trust |
| 3 | `com/byazt/vl/pr.java` | cert/trust |
| 3 | `com/bytedance/sdk/openadsdk/mediation/ad/IMediationViewBinderReversal.java` | name:sign/crypto |
| 3 | `com/bytedance/sdk/openadsdk/mediation/ad/MApiIMediationViewBinderReversal.java` | name:sign/crypto |
| 3 | `com/google/common/hash/ChecksumHashFunction.java` | name:sign/crypto |
| 3 | `com/google/common/hash/MessageDigestHashFunction.java` | name:sign/crypto |
| 3 | `com/google/common/primitives/SignedBytes.java` | name:sign/crypto |
| 3 | `com/google/common/primitives/UnsignedBytes$LexicographicalComparatorHolder$PureJavaComparator.java` | name:sign/crypto |
| 3 | `com/google/common/primitives/UnsignedBytes$LexicographicalComparatorHolder$UnsafeComparator.java` | name:sign/crypto |
| 3 | `com/google/common/primitives/UnsignedInteger.java` | name:sign/crypto |
| 3 | `com/google/common/primitives/UnsignedInts.java` | name:sign/crypto |

## Retrofit 风格端点注解（Top 60，出现次数）
- `GET /mfx-shortvideo/conf/video/decode-mode` ×2
- `GET /opern/v1/detail/song_info` ×1
- `POST text_voice_order` ×1
- `POST asr` ×1
- `POST v1/richanswer` ×1
- `POST v1/richanswerV2` ×1
- `POST tts` ×1
- `POST /mfx-shortvideo/video/save/v2` ×1
- `GET /i` ×1
- `GET /i/v2` ×1
- `GET /download` ×1
- `GET /search` ×1
- `GET /mfx-shortvideo/kadian/recommend/audios` ×1
- `GET /mfx-shortvideo/kadian/recommend/general` ×1
- `GET /mfx-shortvideo/audio/identity/search` ×1
- `GET /mfx-shortvideo/conf/filters/v3` ×1
- `GET /mfx-shortvideo/conf/video/encode/blackList` ×1
- `POST /v3/upload` ×1
- `POST /v3/multipart/initiate` ×1
- `GET /v2/authorization` ×1
- `GET /v1/upload/auth` ×1
- `GET /interface/index` ×1
- `POST /upload/exPartupload` ×1
- `POST /v3/upload/video/part` ×1
- `POST /v3/upload/video/init` ×1
- `POST /v3/upload/video/status` ×1
- `POST /v3/multipart/upload` ×1
- `GET /multipart/query/partnumber` ×1
- `POST /mfx-shortvideo/video/digest` ×1
- `POST /v3/multipart/complete` ×1
- `POST /v3/upload/bss/part` ×1
- `POST /v3/upload/bss/init` ×1
- `POST /v3/upload/bss/status` ×1

## 字面量中的 x-* 头（Top 40）
- `x-pglcypher` ×15
- `x-bss-filename` ×15
- `x-bss-bucket` ×12
- `x-nws-log-uuid` ×8
- `x-bss-hash` ×7
- `x-real-host` ×6
- `x-ve-device` ×6
- `x-ve-traceid` ×6
- `x-ad-sdk-version` ×4
- `x-plugin-version` ×4
- `x-tt-logid` ×4
- `x-router` ×3
- `x-tt-env` ×2
- `x-use-ppe` ×2
- `x-up-calling-line-id` ×2
- `x-host` ×2
- `x-log-bodyrawsize` ×2
- `x-acs-security-token` ×2
- `x-cos-meta-edgepack-offset` ×2
- `x-android-sent-millis` ×1
- `x-ss-queries` ×1
- `x-cache` ×1
- `x-app-id` ×1
- `x-device-id` ×1
- `x-tt-traceid` ×1
- `x-given-ips` ×1
- `x-gzip` ×1
- `x-bss-etag` ×1
- `x-sentry-auth` ×1
- `x-request-id` ×1
- `x-log-apiversion` ×1
- `x-log-signaturemethod` ×1
- `x-log-compresstype` ×1
- `x-log-requestid` ×1
- `x-ams-token` ×1
- `x-online-host` ×1
- `x-tx-host` ×1
- `x-extra-servers` ×1
- `x-android` ×1
- `x-android-selected-transport` ×1

## 源码字面量里的域名（Top 50）
- 481 gateway.kugou.com
- 300 youthimgbssdl.kugou.com
- 164 youth.kugou.com
- 159 activity.kugou.com
- 56 imge.kugou.com
- 53 h5.kugou.com
- 51 m.kugou.com
- 27 acsing.kugou.com
- 23 sf3-fe-tos.pglstatp-toutiao.com
- 22 kugroup.mobile.kugou.com
- 20 acshow.kugou.com
- 18 www.kugou.com
- 17 172.17.12.129
- 17 172.17.13.41
- 17 10.16.4.102
- 17 10.16.4.158
- 17 10.16.4.101
- 17 10.16.4.161
- 15 schemas.android.com
- 15 expendablekmrcdn.kugou.com
- 15 ttc.gdt.qq.com
- 15 report.tencentmusic.com
- 14 sound.bssdlbig.kugou.com
- 12 ads.service.kugou.com
- 11 androidbizstaticbssdl.kugou.com
- 11 xs.gdt.qq.com
- 10 mclient.alipay.com
- 10 fx.service.kugou.com
- 10 openapi.kugou.com
- 10 mweb.bssdl.kugou.com
- 10 openmobile.qq.com
- 9 xmlpull.org
- 9 kugouvip.kugou.com
- 9 h5pkg.kugou.com
- 8 mobilelog.kugou.com
- 8 api-access.pangolin-sdk-toutiao.com
- 8 tools.mobile.kugou.com
- 8 msg.mobile.kugou.com
- 8 fxtest.fxwork.kugou.com
- 8 imgcache.qq.com
- 7 miniapp.kugou.com
- 7 www2.kugou.kugou.com
- 7 tmead.y.qq.com
- 6 bsstrackercdngz.kugou.com
- 6 127.0.0.1
- 6 lyrics.kugou.com
- 6 login.user.kugou.com
- 6 fx1.service.kugou.com
- 6 xsweb.gdt.qq.com
- 6 mdc.html5.qq.com

## native 库加载（System.loadLibrary）
- `TekEngineLib`  (TekEngineLib/Engine/TekNativeInterface.java)
- `tencentloc`  (c/t/m/g/p4.java)
- `jnirtk`  (c/t/m/g/p4.java)
- `glide-webp`  (com/bumptech/glide/integration/webp/WebpImage.java)
- `shadowhook`  (com/bytedance/shadowhook/ShadowHook.java)
- `dexloader`  (com/kugou/android/support/multidex/DexLoader.java)
- `oom_icu`  (com/kugou/art/LibART.java)
- `jengine`  (com/kugou/common/filemanager/downloadengine/Engine.java)
- `SingClassifier`  (com/kugou/common/player/kugouplayer/SingClassifier.java)
- `mini_yuv_decoder`  (com/kugou/fanxing/allinone/base/animationrender/core/mp4/media/producer/H264SoftDecoder.java)
- `glfilter`  (com/kugou/fanxing/allinone/base/faglfilter/NativeGLFilter.java)
- `liveutil`  (com/kugou/fanxing/mic/LiveMicController.java)
- `mic-core`  (com/kugou/fanxing/mic/LiveMicController.java)
- `msgcenter_jni`  (com/kugou/fanxing/msgcenter/MsgCenter.java)
- `msgcenter`  (com/kugou/fanxing/msgcenter/MsgCenter.java)
- `fxwebp`  (com/kugou/fanxing/webp/WebPFactory.java)
- `young_native`  (com/kugou/framework/detect/DetectUtils.java)
- `jnihook`  (com/kugou/framework/hack/JniHacker.java)
- `fp`  (com/kugou/framework/musichunter/fp2013/Fingerprint2013.java)
- `fph`  (com/kugou/framework/musichunter/fp2013/Fingerprint2013.java)
- `kugouplayer_covercqt`  (com/kugou/framework/musichunter/fp2013/Fingerprint2021.java)
- `magie`  (com/media/magie/Magic.java)
- `megface`  (com/megvii/action/fmp/liveness/lib/a/b.java)
- `MegActionFmpJni`  (com/megvii/action/fmp/liveness/lib/a/b.java)
- `ostar`  (com/ola/star/uin/U.java)
- `weibosdkcore`  (com/sina/weibo/sdk/net/HttpManager.java)
- `fg`  (com/tdsrightly/tds/fg/FileLockNativeCore.java)
- `YTCommonLiveness`  (com/tencent/cloud/huiyansdkface/c/a.java)
- `weyuv`  (com/tencent/cloud/huiyansdkface/record/WeWrapMp4Jni.java)
- `weconvert`  (com/tencent/cloud/huiyansdkface/record/WeWrapMp4Jni.java)
- `bspatch`  (com/tencent/kg/hippy/loader/bspatch/BspatchUtil.java)
- `kyctoolkit`  (com/tencent/kyc/toolkit/KycToolkit.java)
- `c++_shared`  (com/tencent/mars/xlog/Xlog.java)
- `marsxlog`  (com/tencent/mars/xlog/Xlog.java)
- `mmkv`  (com/tencent/mmkv/MMKV.java)
- `bsdiff`  (com/tencent/rdelivery/reshub/util/PatchUtil.java)
- `DownloadProxy`  (com/tencent/thumbplayer/core/downloadproxy/jni/TPDownloadProxyNative.java)
- `tmeshield`  (com/tencent/tme/shield/TMEShield.java)
- `turingmfa`  (com/tencent/turingcam/CFgXs.java)
- `turingga`  (com/tencent/turingfd/sdk/ams/ga/Sugarcane.java)
- `TMEMars`  (com/tencentmusic/ad/base/encrypt/EncryptManager.java)
- `FireEye-rqd`  (com/tme/fireeye/crash/protector/CrashProtector.java)
- `fireeye-memory`  (com/tme/fireeye/memory/util/MemoryUtil.java)
- `ZegoLiveRoom`  (com/zego/zegoliveroom/ZegoLiveRoomJNI.java)

## 硬编码密钥候选（值已打码，仅示字段名与长度）
- `appid` =  + t…(16) ×8
- `app_id` = ap… ×7
- `appid` =  + t…(19) ×7
- `appid` =  + s…(9) ×7
- `app_id` =  + P…(22) ×6
- `appid` =  + j…(9) ×4
- `appkey` =  + t…(17) ×3
- `app_key` = 0AND…(16) ×3
- `app_id` =  + t…(17) ×2
- `appid` =  + s…(12) ×2
- `appid` =  + S…(22) ×2
- `appid` =  + i…(9) ×2
- `appid` =  + q…(24) ×2
- `app_key` = app_…(7) ×2
- `app_id` =  + Q…(67) ×2
- `appid` =  + t…(22) ×2
- `app_id` = 1112…(10) ×1
- `appid` =  + q…(21) ×1
- `appid` =  + s…(16) ×1
- `app_id` = wx72…(18) ×1
- `appid` =  + s…(18) ×1
- `appid` =  + m…(27) ×1
- `appid` = ).co…(53) ×1
- `appkey` =  + t…(19) ×1
- `app_id` = logi…(10) ×1
- `appid` =  + c…(19) ×1
- `app_id` = setH…(12) ×1
- `app_id` = setI…(13) ×1
- `appid` = unkn…(7) ×1
- `app_id` = 81b4…(10) ×1
- `appid` =  + t…(32) ×1
- `app_id` = wxAp…(7) ×1
- `appid` = M188…(10) ×1
- `appid` =  + a…(11) ×1
- `appid` =  + s…(13) ×1
- `appid` = 1006…(9) ×1
- `appid` = ap… ×1
- `appid` = key_…(15) ×1
- `appid` = mini…(18) ×1
- `app_key` = 0M10…(16) ×1

## 长随机串候选（>=32 位、字母数字混合，值已打码，Top 20）
- TLS_…(35) ×40
- ca53…(32) ×35
- 137f…(32) ×35
- 94f1…(32) ×34
- db36…(32) ×31
- TLS_…(37) ×22
- TLS_…(36) ×18
- TLS_…(34) ×18
- TLS_…(32) ×18
- OTA1…(32) ×17
- pers…(34) ×16
- R6sn…(32) ×14
- TLS_…(39) ×12
- /jso…(41) ×11
- /jso…(37) ×10
- /jso…(38) ×10
- /sys…(53) ×9
- /jso…(32) ×8
- /jso…(39) ×8
- /fri…(54) ×8

