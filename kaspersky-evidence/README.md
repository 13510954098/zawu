# 卡巴斯基逆向证据包

本目录保存报告的关键机器可读证据，均为固定样本 `kaspersky.apk`（SHA-256 `e2ab239f16a957d8af034f8ae17bd066c1bb30cdc4e85a7a1c8cb129720d3f9f`）的静态分析结果。

| 文件 | 内容 |
| --- | --- |
| `signature.json` | REA `inspect-apk-signature` 结果：v1/v2/v3/v3.1、证书主体、序列号、SHA-256、有效期 |
| `androidpkg.json` | REA `inspect-android-package` 结果：包名、版本、min/target SDK、56 权限、199 组件、41,101 类 |
| `apkid.json` | apkid 3.2.0 结果：DexGuard 指纹、anti_vm/anti_debug/anti_hook 命中 |
| `jadx-SUMMARY.md` | runner JADX 运行摘要：41,047 Java 文件、400 方法报错、源码包范围 |
| `jni_app_services.txt` | `libapp_services.so` 的 365 个 JNI 导出名 |
| `kisa_analyze.json` | Ghidra 对 `libkisa_native.so` 的函数/字符串概览 |
| `kisa_verify.json` | Ghidra 对 `Java_com_kms_signaturechecker_KisaSignatureChecker_verifySignature` 的伪代码/字符串 |
| `summary.json` | DEX 字符串统计：包分布、hosts、关键词计数 |

## 说明

- 这些文件是分析过程的原始/半原始输出，字段命名与工具版本相关；报告中的结论是对它们的归纳。
- `androidpkg.json` 的组件字段为 `partial`：provider 的 `readPermission`/`writePermission` 未完全投影，报告中的 `exported` 统计按 Manifest 原文另行核对。
- `apkid.json` 的 `packer: DexGuard` 是自动指纹，报告已注明未获厂商字符串独立确认，不能单独作为 DexGuard 结论。
- `kisa_verify.json` 仅覆盖 `verifySignature` 一个 JNI 函数，不代表 `libkisa_native` 全貌；`libapp_services` 未做逐函数反编译。

## 复现

```bash
rea inspect-apk-signature kaspersky.apk > signature.json
rea inspect-android-package kaspersky.apk > androidpkg.json
apkid kaspersky.apk > apkid.json
# JNI/字符串/Ghidra 结果由报告第 16 节所述工具链生成
```
