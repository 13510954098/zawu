# 分支与标签清理清单

**第一节已在 2026-12-12 执行完毕，第二、三节仍只是清单。** 删除分支/标签不可逆（对象在 GitHub 侧会失去引用），执行前请先在本地留一份全量镜像。

## 一、可直接删除（无功能依赖）

### 1. 121 个 `arc/*` 心跳标签

这些标签只是自动化任务的心跳标记（`arc/f-*` 与 `arc/frida-*` 大量成对指向同一提交），没有代码依赖它们。

```bash
git clone --mirror https://github.com/13510954098/zawu.git zawu.git
cd zawu.git
git for-each-ref --format='%(refname:short)' refs/tags/arc/ \
  | xargs -r -n 20 git push origin --delete
```

### 2. 无实质内容的分支

| 分支 | 理由 |
| --- | --- |
| `arena/bde28a2b-zawu` | 只有 `download-file.yml` + 4 个压缩包 |
| `re/first-pass` | 只有流水线文件 |
| `re/dyn-20261121-090331` | 只有一次运行的日志 |
| `ci/kaspersky-jadx` | 只有流水线文件，产物已在 `re/kaspersky-jadx` |

```bash
git push origin --delete \
  arena/bde28a2b-zawu re/first-pass re/dyn-20261121-090331 ci/kaspersky-jadx
```

## 二、建议先归档再删除

这些分支里有分析报告和实验产物，确认不需要回看之后再删；需要保留的话，建议打一个归档标签或转成 Release 资产，而不是继续堆分支。

```bash
# 归档示例：打标签后删除分支
git tag archive/re-frida-20261122-v11 re/frida-20261122-v11
git push origin archive/re-frida-20261122-v11
git push origin --delete re/frida-20261122-v11
```

候选：`re/frida-20261121-m1`、`re/frida-20261122-020844-procfs`、`re/frida-20261122-021700-procfs`、`re/frida-20261122-021709-procfs`、`re/frida-20261122-024007-procfs`、`re/frida-20261122-v11`、`re/dyn-20261121-v35`、`re/dyn-20261121-v36`、`arena/438dce37-zawu`。

## 三、建议转私有或删除（合规风险）

详见 [SECURITY_AND_COMPLIANCE.md](SECURITY_AND_COMPLIANCE.md)。这些分支在公开仓库里包含第三方商业软件的逆向产物、内存转储、第三方接口常量：

`kaspersky`、`re/kaspersky-jadx`、`re/lzsign-20261121-1150`、`re/apk-235162605907`、`re/frida-*`、`re/dyn-*`。

**注意**：删分支不会抹掉历史，公开仓库的旧提交仍可能被访问到。要彻底清除需要改写历史（`git filter-repo`）+ 强推 + 联系 GitHub 清理缓存，这是高风险操作，建议仓库先转私有再处理。

## 四、不要删

| 名称 | 理由 |
| --- | --- |
| `main`、`mirror/dubias`、`arena/44f5d2ee-zawu`、`arena/6d46a18e-zawu`、`re/purity-jc-20261122` | 仍在使用或仍有价值 |
| `download-4/5/6/7/9` | 是 Release 标签，删除会让已发布资产的下载链接失效 |
| `v2rayn-7.25.6-realdelay`、`v2rayng-2.3.15-apk`、`v2rayng-2.3.15-apk-rd` | `realdelay` 流水线发布软件用的标签 |

## 五、后续约定

- 心跳式标签（`arc/*`）不再新增；一次性实验分支用完即归档。
- 二进制产物走 Release 资产 / Actions artifact，不进 git。
- 长期看，如果要真正缩小 1.23 GiB 的仓库，只能改写历史清掉 APK、内存转储和整站抓取包；这件事值得单独排期，不要和日常提交混在一起。

## 六、已执行（2026-12-12）

用户确认"无用的话就清了吧"后，只执行了本文第一节（无功能依赖）里的内容，第二节/第三节未动：

- 已删除 121 个 `arc/*` 心跳标签 → 标签从 129 个降到 8 个。
- 已删除 4 个无实质内容分支：`arena/bde28a2b-zawu`、`ci/kaspersky-jadx`、`re/first-pass`、`re/dyn-20261121-090331` → 分支从 23 个降到 20 个（含治理分支 `cleanup/2026-12-11-repo-hygiene`）。

未执行：

- `download-4/5/6/7/9` 标签与对应 Release 保留 —— 这些 Release 里是当时下载的文件（原始临时链接多半已失效），删除会永久丢失这些副本，需要你确认后再删。
- 第二节（建议归档）与第三节（合规风险）的分支全部保留，等你决定。
