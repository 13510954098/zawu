#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 reports/<app>/facts.json 汇总成一页对比总览 reports/README.md。"""
import json
import os

ROOT = os.environ.get('REPORTS_ROOT', 'reports')
ORDER = ['qishui', 'kugou-lite']
TITLES = {'qishui': '汽水音乐', 'kugou-lite': '酷狗概念版'}


def count_lines(path):
    try:
        return sum(1 for _ in open(path, encoding='utf-8', errors='ignore'))
    except Exception:
        return 0


def main():
    rows = []
    apps = [d for d in os.listdir(ROOT) if os.path.isdir(os.path.join(ROOT, d))]
    apps.sort(key=lambda a: (ORDER.index(a) if a in ORDER else 99, a))
    for app in apps:
        fj = os.path.join(ROOT, app, 'facts.json')
        if not os.path.exists(fj):
            continue
        try:
            f = json.load(open(fj, encoding='utf-8'))
        except Exception:
            continue
        m = f.get('manifest', {})
        apk = f.get('apk', {})
        dex = f.get('dex', {})
        sig = f.get('signature', {})
        fl = f.get('flutter', {})
        libs = f.get('native_libs', {})
        apkid = f.get('apkid') or {}
        prot = []
        for cat in ('packer', 'protector', 'obfuscator', 'anti_debug', 'anti_hook'):
            v = apkid.get(cat)
            if isinstance(v, list) and v:
                prot.append('%s:%s' % (cat, str(v[0]).split(' ×')[0]))
        rows.append({
            'app': app, 'name': TITLES.get(app, app),
            'package': m.get('package'), 'version': m.get('version_name'), 'vcode': m.get('version_code'),
            'size': '%.2f MB' % (apk.get('bytes', 0) / 1048576.0), 'sha256': apk.get('sha256', ''), 'md5': apk.get('md5', ''),
            'dex_mb': '%.1f' % (dex.get('bytes', 0) / 1048576.0), 'classes': dex.get('class_count', 0),
            'flutter': bool(fl.get('flutter_assets') or fl.get('libflutter_so')),
            'libs': len(libs), 'prot': '; '.join(prot[:4]) or '-',
            'components': len(m.get('components', [])),
            'exported': sum(1 for c in m.get('components', []) if c.get('exported') == 'true'),
            'perms': len(m.get('permissions', [])),
            'hosts': count_lines(os.path.join(ROOT, app, 'domains.txt')), 'sdks': f.get('sdks', [])[:8],
            'top_hosts': f.get('hosts', [])[:8], 'cert': sig.get('cert_dn') or '-',
            'cert_sha': sig.get('cert_sha256') or '-', 'min_target': '%s / %s' % (m.get('min_sdk'), m.get('target_sdk')),
        })
    L = ['# 汽水音乐 × 酷狗概念版 反编译总览（runner 自动生成）', '']
    L.append('> 数据来源：各 app 的 `reports/<app>/facts.json`（静态读取 APK 得出，未运行 App）。')
    L.append('')
    L.append('| 项目 | ' + ' | '.join('%s (%s)' % (r['name'], r['app']) for r in rows) + ' |')
    L.append('|---|' + '---|' * len(rows))

    def row(name, key):
        L.append('| %s | ' % name + ' | '.join(str(r.get(key)) for r in rows) + ' |')

    row('包名', 'package'); row('版本', 'version'); row('versionCode', 'vcode')
    row('大小', 'size'); row('SHA-256', 'sha256'); row('MD5', 'md5')
    row('DEX(MB)', 'dex_mb'); row('类数', 'classes'); row('Flutter', 'flutter')
    row('原生库数', 'libs'); row('加固/反调试(apkid)', 'prot')
    row('组件数', 'components'); row('导出组件数', 'exported'); row('权限数', 'perms'); row('唯一 host 数', 'hosts')
    row('minSdk / targetSdk', 'min_target')
    row('签名主体', 'cert'); row('证书SHA-256', 'cert_sha')
    L.append('')
    for r in rows:
        L.append('## %s（%s）' % (r['name'], r['app']))
        L.append('- 主要 SDK/基础库：' + '、'.join('%s(%d)' % (n, c) for n, c in r['sdks']))
        L.append('- Top host：' + '、'.join('%s(%d)' % (h, c) for h, c in r['top_hosts']))
        L.append('- 详见 `reports/%s/report.md`、`static-summary.md`、`deep-findings.md`、`api-paths.txt`' % r['app'])
        L.append('')
    out = os.path.join(ROOT, 'README.md')
    open(out, 'w', encoding='utf-8').write('\n'.join(L) + '\n')
    print('digest written:', out, 'apps=', len(rows))


if __name__ == '__main__':
    main()