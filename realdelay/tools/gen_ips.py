#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 cf-blocks.txt 展开成逐行 IP：每个 /24 取 60 / 120 / 180。"""
import ipaddress
import sys

HOSTS = (60, 120, 180)


def main() -> int:
    src = sys.argv[1] if len(sys.argv) > 1 else "realdelay/nodes/cf-blocks.txt"
    dst = sys.argv[2] if len(sys.argv) > 2 else "realdelay/nodes/ips.txt"
    out = []
    with open(src, encoding="utf-8") as fh:
        for line in fh:
            line = line.split("#")[0].strip()
            if not line:
                continue
            for sub in ipaddress.ip_network(line, strict=False).subnets(new_prefix=24):
                base = str(sub.network_address).rsplit(".", 1)[0]
                out.extend(f"{base}.{h}" for h in HOSTS)
    with open(dst, "w", encoding="utf-8") as fh:
        fh.write("\n".join(out) + "\n")
    print(f"{len(out)} IP -> {dst}")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
