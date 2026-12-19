#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""在 jadx 反编译源码里做定向深扫：签名/加密/风控/证书固定/硬编码密钥候选。
只读源码文本，不执行任何 App 代码。

用法: deep_scan.py --src <jadx_sources_dir> --outdir <dir>
输出: deep-findings.md, highlights.txt（值得细读的 java 文件相对路径）
"""
import argparse
import collections
import os
import re

SIGN_NAME = re.compile(r'(sign|signature|encrypt|decrypt|crypto|aes|rsa|hmac|md5|sha1|sha256|checksum|digest|keystore|cipher)', re.I)
NET_NAME = re.compile(r'(interceptor|okhttp|retrofit|apiclient|httpclient|netclient|network|ssl|tls|pinning|trustmanager)', re.I)
SEC_NAME = re.compile(r'(root|frida|xposed|emulator|detect|security|shield|turing|shumei|smanti|risk|safety)', re.I)
API_NAME = re.compile(r'(api|service|interface)$', re.I)

STR_LIT = re.compile(r'"([^"\n\\]{1,120})"')
HARDCODED = re.compile(r'(?i)(app[_-]?id|app[_-]?key|app[_-]?secret|access[_-]?key|secret[_-]?key|aes[_-]?key|sign[_-]?key|hmac[_-]?key|client[_-]?secret|api[_-]?key)\s*[=:]\s*"([^"\n]{6,120})"')
LONG_B64 = re.compile(r'"([A-Za-z0-9+/=_\-]{24,})"')
JNI_LOAD = re.compile(r'System\.loadLibrary\(\s*"([^"]+)"')
RETRO = re.compile(r'@(GET|POST|PUT|DELETE|PATCH|HTTP)\s*\(\s*(?:value\s*=\s*)?"([^"]+)"')
XHEADER = re.compile(r'"(x-[a-z0-9-]{2,40})"', re.I)
HOSTLIT = re.compile(r'https?://([A-Za-z0-9][A-Za-z0-9._-]{3,60})')
INTERFACE_JS = re.compile(r'@JavascriptInterface')


def mask(v):
    if len(v) <= 6:
        return v[:2] + '…'
    return v[:4] + '…' + ('(%d)' % len(v))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--src', required=True)
    ap.add_argument('--outdir', default='.')
    a = ap.parse_args()
    os.makedirs(a.outdir, exist_ok=True)

    files = []
    for r, _, fs in os.walk(a.src):
        for f in fs:
            if f.endswith('.java'):
                files.append(os.path.join(r, f))
    files.sort()

    scores = collections.Counter()
    reasons = collections.defaultdict(list)
    sign_files, net_files, sec_files, webview_files, native_load = [], [], [], [], []
    retro_paths = collections.Counter()
    retro_files = []
    xheaders = collections.Counter()
    hostlit = collections.Counter()
    hardcoded = []
    b64_lits = collections.Counter()
    jsoniface = []

    for p in files:
        rel = os.path.relpath(p, a.src)
        base = os.path.basename(p)
        try:
            if os.path.getsize(p) > 1_500_000:
                continue
            raw = open(p, encoding='utf-8', errors='ignore').read()
        except Exception:
            continue
        low = raw.lower()
        sc = 0
        if SIGN_NAME.search(base):
            sign_files.append(rel); sc += 3; reasons[rel].append('name:sign/crypto')
        if NET_NAME.search(base):
            net_files.append(rel); sc += 1; reasons[rel].append('name:net')
        if SEC_NAME.search(base):
            sec_files.append(rel); sc += 2; reasons[rel].append('name:sec')
        if '@JavascriptInterface' in raw:
            webview_files.append(rel); sc += 2; reasons[rel].append('jsbridge')
        if 'implements Interceptor' in raw or 'extends Interceptor' in raw or 'okhttp3.Interceptor' in raw:
            net_files.append(rel); sc += 3; reasons[rel].append('okhttp-interceptor')
        if 'CertificatePinner' in raw or 'X509TrustManager' in raw or 'TrustManager' in raw:
            net_files.append(rel); sc += 3; reasons[rel].append('cert/trust')
        if re.search(r'frida|/su[\s"\']|isroot|is_device_root|checkroot|emulator|goldfish|qemu', low):
            sec_files.append(rel); sc += 2; reasons[rel].append('root/emu/hook-check')
        if re.search(r'turingfd|ishumei|smantifraud|turingrisk|turingdemo', low):
            sec_files.append(rel); sc += 2; reasons[rel].append('risk-sdk')
        for m in RETRO.finditer(raw):
            retro_paths[(m.group(1) + ' ' + m.group(2))[:120]] += 1
            sc += 1
        if '@GET(' in raw or '@POST(' in raw:
            retro_files.append(rel)
        if 'System.loadLibrary' in raw:
            for m in JNI_LOAD.finditer(raw):
                native_load.append((rel, m.group(1)))

        # 字面量
        for m in STR_LIT.finditer(raw):
            s = m.group(1)
            sl = s.lower()
            if re.match(r'x-[a-z0-9-]{2,40}$', sl):
                xheaders[sl] += 1
            if '://' in s:
                for hm in HOSTLIT.finditer(s):
                    hostlit[hm.group(1).lower()] += 1
        for m in HARDCODED.finditer(raw):
            hardcoded.append((rel, m.group(1), mask(m.group(2))))
        for m in LONG_B64.finditer(raw):
            v = m.group(1)
            if len(v) >= 32 and re.search(r'[A-Za-z]', v) and re.search(r'\d', v):
                b64_lits[mask(v)] += 1
        if sc:
            scores[rel] = sc

    top = scores.most_common(120)
    with open(os.path.join(a.outdir, 'highlights.txt'), 'w', encoding='utf-8') as fo:
        for rel, _ in scores.most_common(80):
            fo.write(rel + '\n')

    L = []
    L.append('# 深扫发现（签名 / 加密 / 风控 / 证书固定 / 硬编码候选）')
    L.append('')
    L.append('- Java 文件总数：%d' % len(files))
    L.append('- 命中打分文件：%d（Top 80 见 highlights.txt）' % len(scores))
    L.append('- 名称含签名/加密关键词：%d；网络相关：%d；安全/风控相关：%d；JSBridge：%d；native loadLibrary：%d'
             % (len(sign_files), len(net_files), len(sec_files), len(webview_files), len(native_load)))
    L.append('')
    L.append('## 值得优先细读的类（按打分）')
    L.append('| 分数 | 文件 | 原因 |')
    L.append('|---|---|---|')
    for rel, sc in top[:60]:
        L.append('| %d | `%s` | %s |' % (sc, rel, ', '.join(reasons[rel][:4]) or 'retrofit/其他'))
    L.append('')
    L.append('## Retrofit 风格端点注解（Top 60，出现次数）')
    if retro_paths:
        for k, c in retro_paths.most_common(60):
            L.append('- `%s` ×%d' % (k, c))
    else:
        L.append('- 未发现 @GET/@POST 注解')
    L.append('')
    L.append('## 字面量中的 x-* 头（Top 40）')
    if xheaders:
        for k, c in xheaders.most_common(40):
            L.append('- `%s` ×%d' % (k, c))
    else:
        L.append('- 无')
    L.append('')
    L.append('## 源码字面量里的域名（Top 50）')
    for h, c in hostlit.most_common(50):
        L.append('- %d %s' % (c, h))
    L.append('')
    L.append('## native 库加载（System.loadLibrary）')
    seen = set()
    for rel, lib in native_load:
        if lib not in seen:
            seen.add(lib)
            L.append('- `%s`  (%s)' % (lib, rel))
    L.append('')
    L.append('## 硬编码密钥候选（值已打码，仅示字段名与长度）')
    cnt = collections.Counter((k.lower(), v) for _, k, v in hardcoded)
    if cnt:
        for (k, v), c in cnt.most_common(40):
            L.append('- `%s` = %s ×%d' % (k, v, c))
    else:
        L.append('- 无')
    L.append('')
    L.append('## 长随机串候选（>=32 位、字母数字混合，值已打码，Top 20）')
    for v, c in b64_lits.most_common(20):
        L.append('- %s ×%d' % (v, c))
    L.append('')
    open(os.path.join(a.outdir, 'deep-findings.md'), 'w', encoding='utf-8').write('\n'.join(L) + '\n')
    print('deep scan done: files=%d scored=%d retro=%d' % (len(files), len(scores), len(retro_paths)))


if __name__ == '__main__':
    main()