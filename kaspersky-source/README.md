# 卡巴斯基反编译源码包（JADX）

本目录是 `kaspersky.apk`（`com.kaspersky.security.cn` 11.132.4.15720，SHA-256 `e2ab239f16a957d8af034f8ae17bd066c1bb30cdc4e85a7a1c8cb129720d3f9f`）的 **JADX 反编译源码**，不是卡巴斯基原始 Gradle 工程源码。

## 文件与规模

| 包 | 压缩包 | Java 文件数 |
| --- | --- | ---: |
| `com.kaspersky` | `com-kaspersky-src.tar.gz` | 4,565 |
| `com.kaspersky_clean` | `com-kaspersky_clean-src.tar.gz` | 2,147 |
| `com.kms` | `com-kms-src.tar.gz` | 270 |
| `com.kavsdk` | `com-kavsdk-src.tar.gz` | 324 |
| **合计** |  | **7,306** |

解包后约 55 MB。四个包覆盖卡巴斯基自有业务、KMS 老框架、KavSDK 封装与主界面逻辑。

## 解包

```bash
mkdir -p src
tar -xzf com-kaspersky-src.tar.gz -C src
tar -xzf com-kaspersky_clean-src.tar.gz -C src
tar -xzf com-kms-src.tar.gz -C src
tar -xzf com-kavsdk-src.tar.gz -C src
```

## 重要限制

1. **不是原始源码**：由 JADX 1.5.7 对 DEX 反编译得到，变量名/行号/部分 Kotlin 结构会丢失或被重建。
2. **只包含自有代码四个包**：`x/*`（约 2.4 万个混淆类）、`androidx/*`、`kotlin/*`、`com/google/*`、`com/huawei/*` 等第三方/混淆代码未打包，需在 `re/kaspersky-jadx` 分支的 runner 产物或原始 DEX 中查。
3. **JADX 有 400 个方法报错**：个别 Kotlin 内联/协程类可能缺失或反编译不完整，不能保证 100% 覆盖。
4. 源码包来自 runner 的全量反编译（41,047 个 Java 文件），这里只回传自有包；完整 runner 日志与产物见 `re/kaspersky-jadx` 分支的 `reports/kaspersky-jadx/`。
5. 报告中标注为“未闭环”的 `x/f5` 无障碍管线、`x/jeg` Root 任务、`x/beg`/`x/wdg` Root 扫描适配等，需直接读 smali 或另行导出 `x/*` Java，源码包中不包含。

## 与报告的关系

- 主报告：仓库根目录 `KASPERSKY-逆向分析报告.md`
- 机器可读证据：`kaspersky-evidence/`
- 源码引用路径与报告附录 B 对应；源码中的类名、字段名可直接按包路径检索。
