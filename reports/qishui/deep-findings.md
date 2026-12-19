# 深扫发现（签名 / 加密 / 风控 / 证书固定 / 硬编码候选）

- Java 文件总数：92594
- 命中打分文件：3368（Top 80 见 highlights.txt）
- 名称含签名/加密关键词：1317；网络相关：1401；安全/风控相关：578；JSBridge：27；native loadLibrary：0

## 值得优先细读的类（按打分）
| 分数 | 文件 | 原因 |
|---|---|---|
| 20 | `com/luna/biz/aicreate/api/AIMusicApi.java` | retrofit/其他 |
| 16 | `com/bytedance/antiaddiction/protection/api/TeenModeApi.java` | okhttp-interceptor |
| 15 | `com/luna/biz/aicreate/chatbot/net/MusicChatbotApi.java` | retrofit/其他 |
| 11 | `com/luna/biz/explore/playlist/net/PlaylistApi.java` | retrofit/其他 |
| 10 | `com/luna/biz/entitlement/net/api/EntitlementApi.java` | retrofit/其他 |
| 8 | `com/luna/biz/ad/repo/net/AdApi.java` | retrofit/其他 |
| 8 | `com/luna/biz/ai_v2/delegate/content/repo/net/IAiAssistantApi.java` | retrofit/其他 |
| 8 | `com/luna/biz/comment/net/CommentApi.java` | retrofit/其他 |
| 7 | `com/bytedance/frameworks/baselib/network/http/ok3/impl/OkHttp3Builder.java` | name:net, okhttp-interceptor, cert/trust |
| 7 | `com/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi.java` | retrofit/其他 |
| 7 | `com/luna/biz/lucky/impl/repo/LuckyApi.java` | retrofit/其他 |
| 7 | `okhttp3/internal/http/RetryAndFollowUpInterceptor.java` | name:net, okhttp-interceptor, cert/trust |
| 6 | `com/bytedance/bdturing/ttnet/BdTuringInterceptor.java` | name:net, name:sec, okhttp-interceptor |
| 6 | `com/bytedance/frameworks/baselib/network/http/ok3/impl/OkHttp3SecurityFactorInterceptor.java` | name:net, name:sec, okhttp-interceptor |
| 6 | `com/luna/biz/listentogether/repo/IListenTogetherApi.java` | retrofit/其他 |
| 6 | `com/luna/biz/me/user/net/UserApi.java` | retrofit/其他 |
| 6 | `okhttp3/internal/connection/RealConnection.java` | okhttp-interceptor, cert/trust |
| 5 | `com/luna/biz/entitlement/abilities/redeem/api/RedeemApi.java` | retrofit/其他 |
| 5 | `com/luna/biz/explore/artist/net/ArtistApi.java` | retrofit/其他 |
| 5 | `com/luna/biz/pay/net/PayApi.java` | retrofit/其他 |
| 5 | `com/luna/common/arch/sync/net/block/UserBlockApi.java` | retrofit/其他 |
| 5 | `kotlin/reflect/jvm/internal/impl/load/kotlin/DescriptorBasedTypeSignatureMappingKt.java` | name:sign/crypto, root/emu/hook-check |
| 4 | `com/bytedance/android/ad/sdk/impl/network/auth/AdDouyinAuthHeaderInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/android/live/network/impl/interceptor/FuseRequestAdaptorInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/android/logsdk/collect/observer/LogNetworkInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/android/sdk/bdticketguard/TicketGuardInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/android/sif/container/SifAdRootContainer.java` | name:sec, root/emu/hook-check |
| 4 | `com/bytedance/android/sif/container/SifCommonRootContainer.java` | name:sec, root/emu/hook-check |
| 4 | `com/bytedance/apm/agent/instrumentation/interceptor/AddHeaderInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/apm/agent/instrumentation/okhttp3/InterceptorImpl.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/apm/ttnet/TTNetSampleInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/bdinstall/DeviceInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/bdinstall/dtrait/interceptor/DTraitNetworkInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/bdp/appbase/network/interceptor/OkHttpEncodeResponseInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/caijing/sdk/infra/base/impl/ttnet/CJPayWithoutLoginTTInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/caijing/sdk/infra/base/impl/ttnet/SaasTTInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/frameworks/baselib/network/http/ok3/impl/OkHttp3CookieInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/frameworks/baselib/network/http/ok3/impl/OkHttp3PureControlInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/frameworks/baselib/network/http/ok3/impl/OkHttp3TTPSandBoxInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/frameworks/baselib/netx/partner/NetworkPartnerGroup.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/frameworks/baselib/netx/weaknet/BizAggregationInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/frameworks/baselib/netx/weaknet/PostBodyCompressInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/frankie/utils/NetworkSignUtils.java` | name:sign/crypto, name:net |
| 4 | `com/bytedance/iesgurd/strategy/ProbeInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/retrofit2/intercept/RealInterceptorChain.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/retrofit2/ttnet/TTInternalInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/ug/sdk/luckydog/api/network/LuckyDogActCommonInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/ug/sdk/luckydog/api/network/LuckyDogCookieInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/ug/sdk/luckydog/api/network/LuckyDogFeedbackInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/ug/sdk/luckydog/api/network/LuckyDogNeedleInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/ug/sdk/luckydog/api/network/LuckyDogTimeInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/ug/sdk/luckydog/api/network/NetworkFreqCheckInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/ug/sdk/luckydog/tokenunion/interceptor/TokenUnionInterceptor.java` | name:net, okhttp-interceptor |
| 4 | `com/bytedance/upc/common/network/UpcDefaultNetworkClient.java` | name:net, okhttp-interceptor |
| 4 | `com/facebook/net/FrescoOkHttpClient.java` | name:net, okhttp-interceptor |
| 4 | `com/huawei/secure/android/common/HiCloudX509TrustManager.java` | name:net, cert/trust |
| 4 | `com/huawei/secure/android/common/SecureX509TrustManager.java` | name:net, cert/trust |
| 4 | `com/huawei/secure/android/common/ssl/HiCloudX509TrustManager.java` | name:net, cert/trust |
| 4 | `com/huawei/secure/android/common/ssl/SecureSSLSocketFactory.java` | name:net, cert/trust |
| 4 | `com/huawei/secure/android/common/ssl/SecureSSLSocketFactoryNew.java` | name:net, cert/trust |

## Retrofit 风格端点注解（Top 60，出现次数）
- `POST /webcast/trace/report/` ×3
- `GET /model/api/arithmetics/` ×2
- `POST /luna/ads/dsp/retrieve` ×2
- `POST /luna/ads/config` ×2
- `GET /luna/comments/{comment_id}/replies` ×2
- `GET /luna/hashtag/recommend` ×2
- `POST /luna/commerce/code/check` ×2
- `POST /luna/commerce/code/redeem` ×2
- `POST /luna/ent/share_product_benefit` ×2
- `GET /luna/share_info` ×2
- `GET /stream/atp/getAutoTrackConfig/` ×1
- `POST /webcast/experience/feature/` ×1
- `POST /monitor_web/settings/hybrid-settings` ×1
- `POST /aweme/v2/commerce/activity/list/impression` ×1
- `POST /api/ad/v1/dislike/` ×1
- `POST /ky/compliance/teen_mode/sms_code/check` ×1
- `POST /ky/compliance/v1/auth/ticket` ×1
- `GET /ky/compliance/v1/settings` ×1
- `GET /ky/compliance/teen_mode/phone_number` ×1
- `POST /ky/compliance/v1/verify_result/check` ×1
- `POST /ky/compliance/v1/password/change` ×1
- `POST /ky/compliance/v1/password/update` ×1
- `POST /ky/compliance/v1/password/check` ×1
- `POST /ky/compliance/teen_mode/sms_code/send` ×1
- `POST /ky/compliance/v1/teen_mode/reset` ×1
- `POST /ky/compliance/v1/addictions/update` ×1
- `POST /ky/compliance/v1/screen_time/record` ×1
- `POST /ky/compliance/v1/teen_mode/update` ×1
- `GET /api/timon_config_proxy/config/get` ×1
- `POST /luckycat/activity/phone_score/` ×1
- `POST /luckycat/activity/settings/get_dynamic_settings/` ×1
- `POST /luckycat/activity/settings/get_polling_settings/` ×1
- `POST /luckycat/activity/settings/get_static_settings/` ×1
- `POST /luckycat/activity/i/api/v:version/resource/gcall/launch/` ×1
- `POST /luna/ads/report` ×1
- `POST /luna/ads/retrieve` ×1
- `POST /luna/ads/select` ×1
- `POST /luna/advert/splash/brand/report` ×1
- `GET /luna/advert/splash/brand/retrieve` ×1
- `POST /luna/advert/splash/launch/report` ×1
- `GET /luna/advert/splash/launch/retrieve` ×1
- `POST /luna/advert/incentive/done` ×1
- `POST /luna/media_ads` ×1
- `GET /luna/advert/incentive/config` ×1
- `GET /luna/advert/incentive/retrieve` ×1
- `GET /luna/advert/fallback/done/info` ×1
- `POST /luna/ads/report/dsp/show` ×1
- `POST /luna/assistant/ai_chat/adjust` ×1
- `POST /luna/assistant/ai_chat/feedback` ×1
- `POST /luna/assistant/ai_chat/action_bar` ×1
- `GET /luna/assistant/ai_chat/config` ×1
- `POST /luna/assistant/ai_chat/guide` ×1
- `POST /luna/assistant/ai_chat/hint` ×1
- `POST /luna/assistant/ai_chat/config` ×1
- `POST /luna/assistant/ai_chat/welcome` ×1
- `POST /luna/media/assistant/related` ×1
- `POST /luna/assistant/agent_proactive/guide` ×1
- `POST /luna/assistant/ai_proactive/question` ×1
- `POST /luna/assistant/agent_proactive/action` ×1
- `POST /luna/assistant/ai_proactive/action` ×1

## 字面量中的 x-* 头（Top 40）
- `x-tt-logid` ×88
- `x-tt-token` ×56
- `x-lottie` ×23
- `x-tt-env` ×22
- `x-tt-trace-id` ×19
- `x-pglcypher` ×17
- `x-ss-cookie` ×15
- `x-overlay` ×10
- `x-tt-tnc-control` ×10
- `x-tt-token-last` ×9
- `x-use-ppe` ×8
- `x-tt-encrypt-queries` ×8
- `x-tt-device-dtrait` ×7
- `x-gecko-proxy-pkgid` ×7
- `x-response-cache` ×7
- `x-overlay-ng` ×7
- `x-imagex-extra` ×7
- `x-bridge` ×6
- `x-pia-ssr-fallback` ×6
- `x-bytepay-samplehit` ×5
- `x-input-ng` ×5
- `x-native-devinfo` ×4
- `x-forest-preload-from` ×4
- `x-forest-injected-ua` ×4
- `x-refresh-view` ×4
- `x-textarea` ×4
- `x-text` ×4
- `x-ad-sdk-version` ×4
- `x-plugin-version` ×4
- `x-bytesync-flag` ×4
- `x-ss-canary` ×4
- `x-comment-inputview-card` ×4
- `x-textarea-ng` ×4
- `x-cjpay-sdk-info` ×3
- `x-use-boe` ×3
- `x-ttnet-httpdns-auth-id` ×3
- `x-ttnet-httpdns-auth-key` ×3
- `x-gw-type` ×3
- `x-ttweb-control-extra-header-obj-id` ×3
- `x-mars-date` ×3

## 源码字面量里的域名（Top 50）
- 41 polaris.zijieapi.com
- 38 lf1-webcastcdn-tos.douyinstatic.com
- 30 lf3-webcastcdn-tos.douyinstatic.com
- 25 webcast.amemv.com
- 25 lf3-static.bytednsdoc.com
- 17 ad.zijieapi.com
- 17 mon.zijieapi.com
- 14 mon.snssdk.com
- 14 apps.bytesfield.com
- 13 tp-pay.snssdk.com
- 12 aweme.snssdk.com
- 12 i.snssdk.com
- 10 mclient.alipay.com
- 10 log.snssdk.com
- 10 openmobile.qq.com
- 9 lf-ecom-gr-sourcecdn.bytegecko.com
- 9 ib.snssdk.com
- 8 schemas.android.com
- 8 is.snssdk.com
- 8 127.0.0.1
- 8 log.zijieapi.com
- 8 xmlpull.org
- 8 restsdk.amap.com
- 7 scc.bytedance.com
- 7 tosv.byted.org
- 7 wap.cmpassport.com
- 7 ma.zijieapi.com
- 7 sf3-fe-tos.pglstatp-toutiao.com
- 7 login.imgcache.qq.com
- 6 wappaygw.alipay.com
- 6 monsetting.toutiao.com
- 6 zlink.toutiao.com
- 6 lf-sourcecdn-tos.bytegecko.com
- 5 cashier.ulpay.com
- 5 praisewindow.ugsdk.cn
- 5 abroad.apilocate.amap.com
- 5 api.qishui.com
- 5 p3-luna.douyinpic.com
- 4 localhost
- 4 p3-webcast.douyinpic.com
- 4 p9.douyinpic.com
- 4 p1-webcast.douyinpic.com
- 4 lf-webcast-gr-sourcecdn.bytegecko.com
- 4 site.bytedance.net
- 4 toblog.ctobsnssdk.com
- 4 luna-api-boe.bytedance.net
- 4 lf3-cdn-tos.draftstatic.com
- 4 p6-luna.douyinpic.com
- 4 p26-luna.douyinpic.com
- 4 ichannel.snssdk.com

## native 库加载（System.loadLibrary）

## 硬编码密钥候选（值已打码，仅示字段名与长度）
- `accesskey` =  + a…(15) ×45
- `appid` =  + t…(16) ×23
- `accesskey` =  + t…(20) ×20
- `apikey` =  + a…(12) ×14
- `app_id` = ap… ×11
- `appid` =  + s…(9) ×10
- `appid` =  + t…(24) ×9
- `apikey` =  + t…(17) ×7
- `app_id` =  + t…(17) ×4
- `appid` =  + t…(18) ×3
- `app_id` = carr…(14) ×3
- `access_key` = acce…(10) ×3
- `appid` =  + m…(14) ×2
- `app_id` = mini…(10) ×2
- `access_key` = 5fb3…(32) ×2
- `access_key` = 3672…(32) ×2
- `appid` =  + g…(16) ×2
- `accesskey` =  + t…(21) ×2
- `appid` =  + t…(34) ×2
- `accesskey` =  + G…(68) ×2
- `accesskey` = afe5…(32) ×2
- `accesskey` = d8fe…(32) ×2
- `accesskey` = e192…(32) ×2
- `access_key` = afe5…(32) ×2
- `access_key` = d8fe…(32) ×2
- `access_key` = e192…(32) ×2
- `accesskey` =  + t…(26) ×2
- `accesskey` =  + g…(33) ×2
- `accesskey` =  + s…(10) ×2
- `appid` =  + s…(10) ×2
- `appid` =  + t…(19) ×2
- `access_key` = bcdd…(32) ×2
- `app_id` = cert…(11) ×2
- `appkey` = ap… ×2
- `app_id` = 33… ×2
- `appid` =  + q…(24) ×2
- `app_id` = key_…(10) ×1
- `appid` = NA20…(26) ×1
- `app_id` =  + d…(46) ×1
- `accesskey` = bcdd…(32) ×1

## 长随机串候选（>=32 位、字母数字混合，值已打码，Top 20）
- TLS_…(35) ×40
- Magi…(37) ×30
- Colo…(38) ×25
- PBEW…(32) ×24
- TLS_…(37) ×20
- TLS_…(32) ×18
- getD…(36) ×17
- FFFF…(64) ×17
- SEI_…(33) ×16
- TLS_…(36) ×16
- TLS_…(34) ×16
- getD…(37) ×15
- getF…(34) ×15
- getL…(41) ×15
- getL…(43) ×13
- getP…(36) ×12
- 5fb3…(32) ×12
- andr…(38) ×12
- com/…(48) ×12
- mEnt…(32) ×12

