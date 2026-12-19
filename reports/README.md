# 汽水音乐 × 酷狗概念版 反编译总览（runner 自动生成）

> 数据来源：各 app 的 `reports/<app>/facts.json`（静态读取 APK 得出，未运行 App）。

| 项目 | kugou-lite | qishui |
|---|---|---|
| 包名 | com.kugou.android.lite | com.luna.music |
| 版本 | 5.3.4 | 22.1.0 |
| versionCode | 11640 | 100221030 |
| 大小 | 118132610 | 125943236 |
| SHA-256 | 801fc2ea4791c2f1dcb73f9ae21bd72161e2d2de4c243749b9587f501dbf9040 | 2dc3e6e5faf39c718296d8c471c2a1d5fb10a019ca421df19a7cd9aadff90fef |
| MD5 | d9f4ea36baea4b3554d3b5fc5912e381 | 12ec1ea0dd438ffc232a533e56053220 |
| DEX(MB) | 111.64492797851562 | 221.17653274536133 |
| 类数 | 103671 | 180128 |
| Flutter | False | False |
| 原生库数 | 108 | 150 |
| 加固(apkid) | - | - |
| 组件/导出 | 456 | 686 |
| 导出组件数 | 51 | 75 |
| 权限数 | 104 | 219 |
| 唯一host数 | 120 | 120 |
| minSdk / targetSdk | 22 / 30 | 21 / 30 |
| 签名主体 | C=China, ST=GuangDong, L=GuangZhou, O=KuGou, OU=Kugou Networks, CN=Mobile Kugou | C=CN, ST=Sh, L=Sh, O=Luna, OU=Luna, CN=Luna |
| 证书SHA-256 | f82fcbad134685bfd459f937066995043cd11fc0f96588e24ba3d04a7563bcf1 | 8e3486ea321e7322eca201abd234567c7e4ed328466c393284063a948837557c |

## kugou-lite（com.kugou.android.lite）
- 主要 SDK/基础库：腾讯 广点通 GDT(1162)、腾讯 乐器/音视频(739)、Glide(585)、华为 HMS(488)、Protobuf(461)、Gson(299)、Apache HttpClient(295)、Lottie(288)
- Top host：gateway.kugou.com(429)、youthimgbssdl.kugou.com(233)、youth.kugou.com(148)、activity.kugou.com(142)、sf3-fe-tos.pglstatp-toutiao.com(65)、h5.kugou.com(52)、m.kugou.com(48)、imge.kugou.com(46)
- 详见 `reports/kugou-lite/report.md`、`static-summary.md`、`deep-findings.md`、`api-paths.txt`

## qishui（com.luna.music）
- 主要 SDK/基础库：字节 APM / Crash(1507)、Gson(624)、华为 HMS(571)、字节 Tea 埋点(349)、Lottie(301)、字节 风控 / 安全(240)、字节 直播/音视频(186)、字节 TTNet 网络库(168)
- Top host：sf3-fe-tos.pglstatp-toutiao.com(56)、p3-luna.douyinpic.com(33)、lf1-webcastcdn-tos.douyinstatic.com(30)、lf-webcast-gr-sourcecdn.bytegecko.com(29)、p26-luna.douyinpic.com(28)、p6-luna.douyinpic.com(28)、bytedance.feishu.cn(26)、lf3-webcastcdn-tos.douyinstatic.com(26)
- 详见 `reports/qishui/report.md`、`static-summary.md`、`deep-findings.md`、`api-paths.txt`

