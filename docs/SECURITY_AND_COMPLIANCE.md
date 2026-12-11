# 安全与合规清单（2026-12-11 审计）

审计范围：`13510954098/zawu` 全部分支与标签的文本内容。**本文件不复制任何具体凭据或第三方常量的值**，只写位置和处置办法。

## 一、必须立刻处理

### 1. 账号口令明文写在公开仓库里 —— 最高优先级

- 位置：`lizi/unlock.py`（`main` 及多个分支都有同一份）；`.github/workflows/frida-hunt.yml` 的 UI 驱动步骤用 `adb input text` 硬编码了同一个账号的邮箱与口令。
- 情况：第三方漫画 App 的登录邮箱与口令以明文写在公开仓库里。
- 处置：
  1. **立即修改该账号口令**，并视为已泄露（历史提交里仍可取回，删文件不等于抹掉）。
  2. `lizi/unlock.py` 中的默认值已在本治理分支删除，改为必须由环境变量提供。
  3. `frida-hunt.yml` 中的同一组凭据**需要手动修改**（见第五节），或随该流水线一并处置。
  4. 如果这个口令在其它地方复用，一并更换。

### 2. 第三方接口常量进入代码与提交信息

- 位置：
  - `lizi/unlock.py` 中的签名常量；
  - `re/lzsign-20261121-1150` 的**提交信息**里也写了同一个常量；
  - `.github/workflows/frida-hunt.yml` 里一段 base64 内嵌的 Python 脚本，**含一整张从第三方 App 提取的密钥表**（签名盐、对称密钥、IV、盐值等）。
- 情况：这些都是从第三方 App 里提取出来的实现细节，公开后可能被用于伪造请求或解密内容。
- 处置：不要在提交信息里写这类值；相关分支与 `frida-hunt.yml` 建议转私有或删除（见 `BRANCH_CLEANUP.md`）。本治理分支只把 `lizi/unlock.py` 里的那一个常量改为环境变量，**没有改动 `frida-hunt.yml` 内嵌脚本**（改动它等于重构这套分析工具，超出本次治理范围）。

### 3. 公开仓库里的第三方逆向产物

| 内容 | 位置 | 风险 |
| --- | --- | --- |
| 商业安全软件的反编译源码与证据包 | `kaspersky`、`re/kaspersky-jadx` | 第三方商业软件的反编译产物公开分发 |
| 第三方 App 的内存转储、解密内容与密钥流 | `re/frida-*`、`re/dyn-*` | 含受版权保护的内容与保护机制细节 |
| 第三方 App 的 APK 原包与集成 APK | `arena/44f5d2ee-zawu` 的 `downloads/` | 第三方二进制再分发 |
| 第三方接口的签名/加密实现分析 | `arena/44f5d2ee-zawu` 的 `analysis/`、`reference/` | 绕过技术保护措施的细节 |

- 处置：这些内容放在**公开**仓库里，对仓库主人和第三方都不利。建议：仓库转私有 → 评估哪些必须保留 → 其余删除并按需改写历史。

### 4. 第三方整站抓取包

- 位置：根目录 `site-clone-arena.ai-2026-10-25-06-27-36.zip`（705 个文件，解压约 54 MB），23 个分支各存一份。
- 处置：本治理分支已从 `main` 移除；如需保留请放在私有位置。

## 二、应当修正

### 5. APK 签名口令硬编码在流水线里

- 位置：`.github/workflows/v2rayng-apk.yml`（`keytool -storepass/-keypass` 与 `-Pandroid.injected.signing.*`）。
- 风险评估：keystore 每次运行现生成、不入库，所以实际泄露影响有限；但口令写在公开工作流里属于坏习惯，且如果将来改为复用固定 keystore 就会变成真实风险。
- 处置：改用 Actions secrets（例如 `ANDROID_KEYSTORE_PASSWORD`）。

### 6. `download-file.yml` 可以把任意 URL 的文件发布成公开 Release 资产

- 位置：`.github/workflows/download-file.yml`，`permissions: contents: write`。
- 风险：公开仓库的 Release 资产可被任意下载，等于一个任意文件托管入口；也会持续制造 `download-*` 标签和 Release 垃圾。
- 处置：确认是否还需要这条流水线；需要的话加上允许的域名白名单，或把 `permissions` 收窄。

### 7. 仓库没有启用密钥扫描

- GitHub 侧返回 “Repository does not have GitHub Advanced Security enabled”，公开仓库可免费开启 Secret scanning 与 push protection。
- 处置：Settings → Code security and analysis → 开启 Secret scanning + Push protection。

## 三、需要留意但不紧急

### 8. 许可与版权

- 仓库根目录**没有 LICENSE**。仓库里同时存在：AGPL-3.0 的 Animeko overlay 代码（`arena/44f5d2ee-zawu`）、MIT 的 `mirror/dubias` 快照、第三方反编译产物。
- 处置：保留上游的 LICENSE 与版权声明（`mirror/dubias` 已带 LICENSE，保留即可）；如果要公开分发集成产物，注意 AGPL 的源码提供义务。是否给本仓库加 LICENSE 是权利人的决定，这里不替用户决定。

### 9. 镜像流水线每 20 分钟一次

- `.github/workflows/mirror-dubias.yml` 的 cron 是 `*/20 * * * *`，且每次都重新 `git init` 后强推（快照不含上游历史）。
- 处置：频率可以降到每小时或每天；强推前先比对 tree（脚本已做），避免无变化也推。

### 10. `frida-hunt.yml` 与 `lizi-daily-unlock.yml` 位于默认分支

- 两条流水线都在 `main` 上，且 `lizi-daily-unlock.yml` 是每日定时任务。
- 处置：它们的功能本身存在合规风险（见上文第 1、3 条），建议与相关分支一起处置；本治理分支**没有改动**这两个文件的功能逻辑。

## 四、本次治理做了什么 / 没做什么

做了：

- 新增仓库地图、清理清单、本文件、`.gitignore`、`.editorconfig`、根 `README.md`。
- 从 `main` 移除 4 个根目录压缩包（历史中仍可取回）。
- `lizi/unlock.py`：账号口令与接口签名盐改为必填环境变量，不再硬编码。
- `lizi-daily-unlock.yml`：相应传入 `LIZI_SIGN_SALT`。

没做（需要用户决定或超出安全边界）：

- 没有删除任何分支、标签、Release；没有改仓库可见性；没有强推；没有改写历史。
- 没有改动任何第三方 App 逆向 / 绕过相关代码的功能逻辑（`lizi/`、`frida-hunt.yml`、`re/*`、`arena/*` 内的分析代码）。
- 没有给仓库添加 LICENSE。
- `frida-hunt.yml` 的凭据清理没有随分支推送（见第五节）。

⚠️ 合并本分支前请注意：`lizi-daily-unlock.yml` 依赖三个 Actions secrets（`LIZI_EMAIL`、`LIZI_PWD`、`LIZI_SIGN_SALT`），**未配置时该定时任务会直接失败退出**。

## 五、待手动应用的改动

### `frida-hunt.yml` 中的明文账号口令

该文件约 82 KB，本次没有通过连接器推送改动。请手动完成三处修改（同时建议把口令改掉）：

1. 在 “7. UI 驱动” 这一步的 `if:` 与 `run:` 之间加入：

   ```yaml
   env:
     LIZI_EMAIL: ${{ secrets.LIZI_EMAIL }}
     LIZI_PWD: ${{ secrets.LIZI_PWD }}
   ```

2. 把该步骤里两处 `A input text "<邮箱>"` / `A input text "<口令>"` 改为 `A input text "$LIZI_EMAIL"` / `A input text "$LIZI_PWD"`。

3. 确认 `re/*` 各分支上的历史副本也一并处置（删分支不能抹掉历史，必要时应先转私有）。