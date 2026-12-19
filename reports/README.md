# 汽水音乐 × 酷狗概念版 反编译总览（runner 自动生成）

> 数据来源：各 app 的 `reports/<app>/facts.json`（静态读取 APK 得出，未运行 App）。

| 项目 | 汽水音乐 (qishui) | 酷狗概念版 (kugou-lite) |
|---|---|---|
| 包名 | com.luna.music | com.kugou.android.lite |
| 版本 | 22.1.0 | 5.3.4 |
| versionCode | 100221030 | 11640 |
| 大小 | 125.49 MB | 112.66 MB |
| SHA-256 | 4ebab12053d710b3c7ec6262441f9cfd1238f0c92b9626c98181ea5eaea9ee2e | 801fc2ea4791c2f1dcb73f9ae21bd72161e2d2de4c243749b9587f501dbf9040 |
| MD5 | c5a7c846e784ce7d5f4f51a8c88a1fec | d9f4ea36baea4b3554d3b5fc5912e381 |
| DEX(MB) | 221.2 | 111.6 |
| 类数 | 180128 | 103671 |
| Flutter | False | False |
| 原生库数 | 155 | 108 |
| 加固/反调试(apkid) | packer:DexGuard; protector:Xiaomi Security Open Service Client SDK; anti_hook:syscalls | obfuscator:Obfuscator-LLVM version 9.x; anti_debug:Debug.isDebuggerConnected() check; anti_hook:syscalls |
| 组件数 | 686 | 456 |
| 导出组件数 | 75 | 51 |
| 权限数 | 219 | 104 |
| 唯一 host 数 | 281 | 415 |
| minSdk / targetSdk | 21 / 30 | 22 / 30 |
| 签名主体 | C=CN, ST=Sh, L=Sh, O=Luna, OU=Luna, CN=Luna | C=China, ST=GuangDong, L=GuangZhou, O=KuGou, OU=Kugou Networks, CN=Mobile Kugou |
| 证书SHA-256 | 8e3486ea321e7322eca201abd234567c7e4ed328466c393284063a948837557c | f82fcbad134685bfd459f937066995043cd11fc0f96588e24ba3d04a7563bcf1 |

## 汽水音乐（qishui）
- 主要 SDK/基础库：字节 APM / Crash(1507)、Gson(624)、华为 HMS(571)、字节 Tea 埋点(349)、Lottie(301)、字节 风控 / 安全(240)、字节 直播/音视频(186)、字节 TTNet 网络库(168)
- Top host：sf3-fe-tos.pglstatp-toutiao.com(56)、p3-luna.douyinpic.com(33)、lf1-webcastcdn-tos.douyinstatic.com(30)、lf-webcast-gr-sourcecdn.bytegecko.com(29)、p26-luna.douyinpic.com(28)、p6-luna.douyinpic.com(28)、bytedance.feishu.cn(26)、lf3-webcastcdn-tos.douyinstatic.com(26)
- 详见 `reports/qishui/report.md`、`static-summary.md`、`deep-findings.md`、`api-paths.txt`

## 酷狗概念版（kugou-lite）
- 主要 SDK/基础库：腾讯 广点通 GDT(1162)、腾讯 乐器/音视频(739)、Glide(585)、华为 HMS(488)、Protobuf(461)、Gson(299)、Apache HttpClient(295)、Lottie(288)
- Top host：gateway.kugou.com(429)、youthimgbssdl.kugou.com(233)、youth.kugou.com(148)、activity.kugou.com(142)、sf3-fe-tos.pglstatp-toutiao.com(65)、h5.kugou.com(52)、m.kugou.com(48)、imge.kugou.com(46)
- 详见 `reports/kugou-lite/report.md`、`static-summary.md`、`deep-findings.md`、`api-paths.txt`

