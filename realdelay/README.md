# realdelay — 改造版 v2rayN 真延迟三连测

Actions runner 上一条龙：下载最新版 v2rayN → 改造（注入无头入口）→ `dotnet publish` 编译 → 真延迟连测 3 轮 → 出 CSV。

## 改造点

- `git clone` 2dust/v2rayN 最新 release tag（含子模块 GlobalHotKeys）。
- `patch/RealdelayCli*.cs` 注入到 `v2rayN.Desktop`，`patch/apply.py` 在 `Program.Main` 首行插入
  `if (RealdelayCli.TryRun(args)) { return; }`：命中 `--realdelay` 时不启动 Avalonia，直接走无头测试。
- 编译全部交给 runner，参数同官方 Debian 打包脚本：
  `dotnet publish -c Release -r linux-x64 -p:PublishSingleFile=false -p:SelfContained=true`。
- 内核用 Xray 官方 linux-64，放到 v2rayN 约定的 `bin/xray/xray`。

## 测法

每个 IP 一个本地 socks 入口，出站按节点自己的 vless + ws + tls 参数生成，通过 socks 真实 GET
`https://www.gstatic.com/generate_204`，量到的耗时即真连接延迟；同一批节点连测 3 轮。

## 输入

- `nodes/template.txt`：一条 vless URI，IP 处用 `{IP}` 占位。
- `nodes/cf-blocks.txt`：23 个 CF 网段，`tools/gen_ips.py` 按「每个 /24 取 60/120/180」展开，
  正好 17865 个 IP，与上传的节点清单完全一致。
- 换清单：`nodes` 传一个「每行一条 vless URI」的文件即可。

## 输出

`results/realdelay-latest.csv`，列：`ip,port,round1_ms,round2_ms,round3_ms,ok_rounds,min_ms,median_ms`（失败轮记 `-1`）；
同时上传 artifact 并回写仓库。

## 手动跑

Actions → `v2rayN 真延迟三连测` → Run workflow。先 `limit=50`、`batch=50` 冒烟，再跑全量。
