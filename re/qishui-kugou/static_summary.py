#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""对 apktool 解码目录 + jadx 反编译目录做一页式摘要（runner 上重算静态结论）。

用法: static_summary.py <decoded_dir> <jadx_sources_dir> <out.md> [api_paths.txt]
"""
import collections
import glob
import os
import re
import struct
import sys
import xml.etree.ElementTree as ET

A = "{http://schemas.android.com/apk/res/android}"

API_RE = re.compile(r'"(/(?:api|v\d+|rest|passport|music|user|login|sign|open|gateway|aweme|sns|webcast|service|app|m|kg|v2|v1|v3)[A-Za-z0-9_/{}.$-]{2,90})"')
HOST_RE = re.compile(r'https?://([A-Za-z0-9][A-Za-z0-9._-]{3,60})')
HDR_RE = re.compile(r'"(x-[a-z0-9-]{2,40})"', re.I)
SIGN_KW = ['x-argus', 'x-gorgon', 'x-khronos', 'x-ladon', 'x-medusa', 'x-ss-stub', 'x-tt-token', 'x-vc-bdturing',
           'x-sign', 'x_sign', 'sign', 'signature', 'aes', 'rsa', 'hmac', 'sha256', 'md5', 'checksum',
           'kgsig', 'kg_sig', 'dfid', 'mid', 'nonce', 'encrypt', 'decrypt', 'certificatepinner', 'trustmanager',
           'frida', 'xposed', 'isroot', 'emulator', 'turing', 'shumei', 'smantifraud']


def uleb(b, p):
    r = s = 0
    while True:
        x = b[p]; p += 1
        r |= (x & 0x7F) << s
        if not x & 0x80:
            break
        s += 7
    return r, p


def dex_stats(decoded):
    total_cls = 0
    lines = []
    for fn in sorted(glob.glob(os.path.join(decoded, "classes*.dex"))):
        b = open(fn, "rb").read()
        (str_sz, str_off, type_sz, type_off) = struct.unpack_from("<4I", b, 0x38)
        method_sz = struct.unpack_from("<I", b, 0x58)[0]
        cls_sz, cls_off = struct.unpack_from("<2I", b, 0x60)
        total_cls += cls_sz
        lines.append(f"- {os.path.basename(fn)}: {len(b)/1e6:.2f} MB, classes={cls_sz}, methods={method_sz}, strings={str_sz}")
    lines.insert(0, f"- 合计 classes={total_cls}")
    return lines


def manifest_section(decoded):
    r = ET.parse(os.path.join(decoded, "AndroidManifest.xml")).getroot()
    app = r.find("application")
    out = ["## Manifest", f"- package={r.get('package')} app={app.get(A+'name')}"]
    perms = []
    for el in r:
        if el.tag in ("uses-permission", "uses-permission-sdk-23"):
            n = el.get(A + "name") or ""
            if n.startswith("android.permission."):
                perms.append(n.split(".")[-1])
    out.append("- permissions(" + str(len(perms)) + "): " + ", ".join(perms))
    out.append("- exported 组件:")
    for tag in ("activity", "activity-alias", "service", "receiver", "provider"):
        for el in app.findall(tag):
            if el.get(A + "exported") == "true":
                filters = []
                for f in el.findall("intent-filter"):
                    acts = [a.get(A + "name").split(".")[-1] for a in f.findall("action")]
                    datas = [",".join(f"{k.split('}')[-1]}={v}" for k, v in d.attrib.items()) for d in f.findall("data")]
                    filters.append("actions=" + "|".join(acts) + ("; data=" + "|".join(datas) if datas else ""))
                out.append(f"  - [{tag}] {el.get(A+'name')} :: " + " ;; ".join(filters)[:400])
    md = app.findall("meta-data")
    out.append(f"- meta-data({len(md)}): " + ", ".join((el.get(A + "name") or "") for el in md))
    return out


def main():
    decoded, src = sys.argv[1], sys.argv[2]
    out_path = sys.argv[3] if len(sys.argv) > 3 else None
    api_out = sys.argv[4] if len(sys.argv) > 4 else None
    title = os.environ.get("TITLE", "")
    lines = [f"# {title} APK 静态摘要（runner 复算）", ""]
    lines += ["## DEX"] + dex_stats(decoded) + [""]
    lines += manifest_section(decoded) + [""]

    libs = sorted(glob.glob(os.path.join(decoded, "lib", "*", "*.so")))
    lines.append("## native libs")
    for l in libs:
        lines.append(f"- {l.split('/')[-1]} ({os.path.getsize(l)/1e6:.2f} MB)")
    lines.append("")

    files = glob.glob(os.path.join(src, "**", "*.java"), recursive=True)
    lines.append(f"## Java 源文件（jadx）: {len(files)}")
    api = collections.defaultdict(set)
    hosts = collections.Counter()
    headers = set()
    kw_hits = collections.Counter()
    for f in files:
        try:
            s = open(f, encoding="utf-8", errors="ignore").read()
        except Exception:
            continue
        low = s.lower()
        for m in API_RE.finditer(s):
            api[m.group(1)].add(os.path.basename(f))
        for m in HOST_RE.finditer(s):
            hosts[m.group(1).lower()] += 1
        for m in HDR_RE.finditer(s):
            headers.add(m.group(1).lower())
        for k in SIGN_KW:
            if k in low:
                kw_hits[k] += 1
    lines += ["", f"## API 路径 ({len(api)})"]
    for p in sorted(api)[:200]:
        lines.append(f"- {p}  [{','.join(sorted(api[p])[:3])}]")
    if len(api) > 200:
        lines.append(f"- …其余 {len(api)-200} 条见 api-paths.txt")
    lines += ["", "## 源码中出现的 HTTPS 域名 Top60"]
    for h, c in hosts.most_common(60):
        lines.append(f"- {c:4d} {h}")
    lines += ["", f"## 自定义 x-* 头 ({len(headers)})"]
    lines.append("- " + ", ".join(sorted(headers)))
    lines += ["", "## 关键字命中的 Java 文件数（粗筛）"]
    for k, c in kw_hits.most_common(40):
        lines.append(f"- {k}: {c}")
    text = "\n".join(lines) + "\n"
    if out_path:
        open(out_path, "w", encoding="utf-8").write(text)
    else:
        sys.stdout.write(text)
    if api_out:
        with open(api_out, "w", encoding="utf-8") as fo:
            for p in sorted(api):
                fo.write(f"{p}\t{','.join(sorted(api[p])[:3])}\n")


if __name__ == "__main__":
    main()