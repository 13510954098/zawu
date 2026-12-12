# zawu

个人杂物仓库：把多个互不相关的项目、实验和归档塞在同一个仓库里，用分支和标签区分。

**先读这几篇：**

| 文档 | 内容 |
| --- | --- |
| [docs/REPO_MAP.md](docs/REPO_MAP.md) | 全部分支 / 标签 / 体积盘点，以及每块内容是什么 |
| [docs/BRANCH_CLEANUP.md](docs/BRANCH_CLEANUP.md) | 分支与标签清理清单；第一节已于 2026-12-12 执行 |
| [docs/SECURITY_AND_COMPLIANCE.md](docs/SECURITY_AND_COMPLIANCE.md) | 凭据泄露、第三方知识产权与合规风险清单及处置建议 |

## 现状速览

- 20 个分支、8 个标签、855 个提交，`.git` 约 1.23 GiB（清理前是 23 个分支、129 个标签）。
- 2026-12-12 已清掉 121 个 `arc/*` 心跳标签和 4 个无内容分支（23 支 → 20 支）。
- `main` 只有 22 个文件：6 个工作流 + `lizi/` + `realdelay/` + 文档（4 个根目录压缩包已移除）。真正的历史资产都在其它分支。

## main 上有什么

| 路径 | 说明 |
| --- | --- |
| `realdelay/` | **当前活跃项目**。改造 v2rayN / v2rayNG，在 Actions runner 上编译并做节点真延迟三连测，产出 CSV。说明见 `realdelay/README.md`。 |
| `lizi/` | 针对第三方漫画 App 的自动化脚本（每日定时任务）。**存在合规风险，见安全文档。** |
| `.github/workflows/v2rayn-realdelay.yml` | 真延迟三连测流水线（编译 → 打包 → 发布 Release → 可选测试 → 回写 CSV） |
| `.github/workflows/v2rayng-apk.yml` | v2rayNG APK 流水线（runner 上 gradle 构建，独立包名 `-rd` 通道） |
| `.github/workflows/mirror-dubias.yml` | 每 20 分钟把上游仓库快照到 `mirror/dubias` 分支 |
| `.github/workflows/download-file.yml` | 手动触发：下载任意 URL 并发布为 Release 资产 |
| `.github/workflows/lizi-daily-unlock.yml` | 每日定时任务（配合 `lizi/`） |
| `.github/workflows/frida-hunt.yml` | 第三方 App 动态分析流水线（配合 `re/*` 分支）。**存在合规风险，见安全文档。** |

## 约定

- 分支命名：`arena/*`（项目工作区）、`re/*`（一次性分析/实验）、`ci/*`（仅流水线）、`mirror/*`（外部仓库快照）、`cleanup/*`（仓库治理）。
- 一次性实验分支用完即归档或删除，不要长期堆积；心跳式标签（`arc/*`）不再新增。
- 二进制产物（APK、压缩包、内存转储、CSV 以外的大文件）不要提交进 git，走 Release 资产或 Actions artifact。
- 任何账号口令、密钥、第三方提取的常量一律走 Actions secrets，不进代码、不进提交信息。

## 治理记录

- 2026-12-11：`cleanup/2026-12-11-repo-hygiene` —— 补齐仓库地图与风险文档、`.gitignore`、移除根目录 4 个压缩包、移除 `lizi/unlock.py` 中的明文账号口令。
- 2026-12-12：删除 121 个 `arc/*` 心跳标签、4 个无实质内容的分支（`arena/bde28a2b-zawu`、`ci/kaspersky-jadx`、`re/first-pass`、`re/dyn-20261121-090331`），分支降到 20 个、标签降到 8 个。
