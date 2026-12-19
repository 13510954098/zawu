#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 reports/<app>/facts.json 汇总成一页对比总览 reports/README.md。"""
import glob
import json
import os

ROOT = os.environ.get('REPORTS_ROOT', 'reports')


def fmt_bytes(n):
    return '%.2f MB' % (n / 1048576.0)


def main():
    rows = []
    for fj in sorted(glob.glob(os.path.join(ROOT, '*', 'facts.json'))):
        app = os.path.basename(os.path.dirname(fj))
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
        for k, v in apkid.items():
            if isinstance(v, list):
                prot += [str(x) for x in v[:3]]
            elif v:
                prot.append(str(v)[:40])
        rows.append({
            'app': app, 'title': os.environ.get('TITLE_' + app.upper().replace('-', '_'), app),
            'package': m.get('package'), 'version': m.get('version_name'), 'vcode': m.get('version_code'),
            'size': apk.get('bytes', 0), 'sha256': apk.get('sha256', ''), 'md5': apk.get('md5', ''),
            'dex_mb': dex.get('bytes', 0) / 1048576.0, 'classes': dex.get('class_count', 0),
            'flutter': bool(fl.get('flutter_assets') or fl.get('libflutter_so')),
            'libs': len(libs), 'prot': ', '.join(prot[:3]) or '-',
            'exported': sum(1 for c in m.get('components', []) if c.get('exported') == 'true'),
            'components': len(m.get('components', [])), 'perms': len(m.get('permissions', [])),
            'hosts': len(f.get('hosts', [])), 'sdks': f.get('sdks', [])[:8],
            'top_hosts': f.get('hosts', [])[:8], 'cert': sig.get('cert_dn') or '-',
            'cert_sha': sig.get('cert_sha256') or '-', 'min_target': '%s / %s' % (m.get('min_sdk'), m.get('target_sdk')),
        })
    L = ['# 汽水音乐 × 酷狗概念版 反编译总览（runner 自动生成）', '']
    L.append('> 数据来源：各 app 的 `reports/<app>/facts.json`（静态读取 APK 得出，未运行 App）。')
    L.append('')
    L.append('| 项目 | ' + ' | '.join(r['app'] for r in rows) + ' |')
    L.append('|---|' + '---|' * len(rows))
    def row(name, key):
        L.append('| %s | ' % name + ' | '.join(str(r.get(key)) for r in rows) + ' |')
    row('包名', 'package'); row('版本', 'version'); row('versionCode', 'vcode')
    row('大小', 'size'); row('SHA-256', 'sha256'); row('MD5', 'md5')
    row('DEX(MB)', 'dex_mb'); row('类数', 'classes'); row('Flutter', 'flutter')
    row('原生库数', 'libs'); row('加固(apkid)', 'prot')
    row('组件/导出', 'components'); row('导出组件数', 'exported'); row('权限数', 'perms'); row('唯一host数', 'hosts')
    row('minSdk / targetSdk', 'min_target')
    row('签名主体', 'cert'); row('证书SHA-256', 'cert_sha')
    L.append('')
    for r in rows:
        L.append('## %s（%s）' % (r['app'], r['package']))
        L.append('- 主要 SDK/基础库：' + '、'.join('%s(%d)' % (n, c) for n, c in r['sdks']))
        L.append('- Top host：' + '、'.join('%s(%d)' % (h, c) for h, c in r['top_hosts']))
        L.append('- 详见 `reports/%s/report.md`、`static-summary.md`、`deep-findings.md`、`api-paths.txt`' % r['app'])
        L.append('')
    out = os.path.join(ROOT, 'README.md')
    open(out, 'w', encoding='utf-8').write('\n'.join(L) + '\n')
    print('digest written:', out, 'apps=', len(rows))


if __name__ == '__main__':
    main()