#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
改造 v2rayN：把无头真延迟入口挂到 Program.Main 的最前面。
用法: python3 apply.py <v2rayN 源码根目录>
幂等：已注入则直接跳过；锚点缺失则非 0 退出，避免“静默没改造”。
"""
import re
import sys
import pathlib

HOOK = "        if (RealdelayCli.TryRun(args)) { return; }"


def main() -> int:
    root = pathlib.Path(sys.argv[1] if len(sys.argv) > 1 else "_v2rayn")
    prog = root / "v2rayN" / "v2rayN.Desktop" / "Program.cs"
    if not prog.is_file():
        print(f"[patch] Program.cs 不存在: {prog}", file=sys.stderr)
        return 2

    src = prog.read_text(encoding="utf-8-sig")
    if "RealdelayCli.TryRun" in src:
        print("[patch] 已注入，跳过")
        return 0

    m = re.search(r"public static void Main\(string\[\]\??\s*args\)\s*\{", src)
    if not m:
        print("[patch] 找不到 Main 锚点，v2rayN 结构可能已变", file=sys.stderr)
        return 3

    patched = src[: m.end()] + "\n" + HOOK + src[m.end():]
    prog.write_text(patched, encoding="utf-8")
    print("[patch] 已注入 RealdelayCli.TryRun 到 Program.Main")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
