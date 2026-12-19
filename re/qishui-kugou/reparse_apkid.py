#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""从 reports/<app>/apkid.json（apkid 3.x JSON）重建加固指纹摘要，回填 facts.json 和 report.md。

幂等：重复运行结果一致。只改 reports/<app>/{facts.json,report.md} 两处。
"""
import argparse
import collections
import json
import os
import re

CAT_ORDER = ['packer', 'protector', 'obfuscator', 'anti_vm', 'anti_debug', 'anti_hook', 'anti_disassembly', 'compiler']
CAT_CN = {
    'packer': '加固壳', 'protector': '保护器/SDK 特征', 'obfuscator': '混淆器', 'compiler': '编译器',
    'anti_vm': '反虚拟机', 'anti_debug': '反调试', 'anti_hook': '反 Hook', 'anti_disassembly': '反反编译',
}


def summarize(path):
    j = json.load(open(path, encoding='utf-8'))
    agg = collections.defaultdict(collections.Counter)
    if isinstance(j, dict) and 'files' in j:  # apkid 3.x
        for f in j.get('files', []):
            for cat, vals in (f.get('matches') or {}).items():
                for v in vals or []:
                    agg[cat][v] += 1
    elif isinstance(j, dict):  # 旧式 {filename: {cat: [...]}}
        for _, m in j.items():
            if isinstance(m, dict):
                for cat, vals in m.items():
                    if isinstance(vals, list):
                        for v in vals:
                            agg[cat][v] += 1
    out = {}
    for cat in CAT_ORDER + [c for c in agg if c not in CAT_ORDER]:
        if cat in agg and agg[cat]:
            out[cat] = ['%s ×%d' % (n, c) for n, c in agg[cat].most_common()]
    return out


def render(summary):
    if not summary:
        return ['- 未检出已知加固壳 / 反调试 / 反虚拟机特征（apkid 无命中）']
    lines = []
    for cat, vals in summary.items():
        cn = CAT_CN.get(cat, cat)
        lines.append('- %s（%s）: %s' % (cn, cat, '、'.join(vals[:10])))
    return lines


def update_app(reports, app):
    d = os.path.join(reports, app)
    apkid_path = os.path.join(d, 'apkid.json')
    if not os.path.exists(apkid_path):
        print('[%s] no apkid.json, skip' % app)
        return False
    summary = summarize(apkid_path)
    # facts.json
    fj = os.path.join(d, 'facts.json')
    if os.path.exists(fj):
        try:
            facts = json.load(open(fj, encoding='utf-8'))
            facts['apkid'] = summary
            json.dump(facts, open(fj, 'w', encoding='utf-8'), ensure_ascii=False, indent=2)
        except Exception as e:
            print('[%s] facts.json update failed: %s' % (app, e))
    # report.md
    rp = os.path.join(d, 'report.md')
    if os.path.exists(rp):
        txt = open(rp, encoding='utf-8').read()
        block = '## 加固指纹（apkid）\n' + '\n'.join(render(summary)) + '\n\n'
        m = re.search(r'## 加固指纹（apkid）\n.*?(?=## )', txt, re.S)
        if m:
            txt = txt[:m.start()] + block + txt[m.end():]
        else:
            txt = txt.replace('## 局限', block + '## 局限')
        open(rp, 'w', encoding='utf-8').write(txt)
    print('[%s] apkid summary: %s' % (app, {k: len(v) for k, v in summary.items()}))
    return True


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--reports', default='reports')
    ap.add_argument('--only', default='')
    a = ap.parse_args()
    apps = [d for d in sorted(os.listdir(a.reports)) if os.path.isdir(os.path.join(a.reports, d))]
    if a.only:
        apps = [x for x in apps if x == a.only]
    n = sum(1 for app in apps if update_app(a.reports, app))
    print('reparsed apps:', n)


if __name__ == '__main__':
    main()