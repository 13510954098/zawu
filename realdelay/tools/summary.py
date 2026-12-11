#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把最新的 realdelay CSV 汇总到 GitHub job summary。"""
import csv
import pathlib
import sys

p = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else "realdelay/results/realdelay-latest.csv")
if not p.exists():
    print("## v2rayN 真延迟三连测")
    print("")
    print("未生成结果文件，见日志。")
    raise SystemExit(0)

rows = list(csv.DictReader(p.open(encoding="utf-8-sig")))
rk = [k for k in rows[0] if k.startswith("round")] if rows else []
ok = [r for r in rows if int(r["ok_rounds"]) > 0]
allok = [r for r in rows if int(r["ok_rounds"]) == len(rk)]

print("## v2rayN 真延迟三连测")
print("")
print(f"- IP 总数：{len(rows)}")
print(f"- 至少一轮连通：{len(ok)}")
print(f"- 三轮全通：{len(allok)}")
print("")
ok.sort(key=lambda r: int(r["median_ms"]))
print("| IP | 三轮(ms) | 中位数 |")
print("|---|---|---|")
for r in ok[:15]:
    trio = "/".join(r[k] for k in rk)
    print(f"| {r['ip']} | {trio} | {r['median_ms']} |")
