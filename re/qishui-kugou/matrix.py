#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""输出 GitHub Actions matrix JSON（include 形态）。环境变量 ONLY 为空=两个 App 全跑。"""
import json
import os
import sys

APPS = [
    {
        'app': 'qishui',
        'title': '汽水音乐',
        'pkg': 'com.luna.music',
        'url': 'https://server-m.pp.cn/download/apk?ch=jrtt_direct_dl&ch_src=wdj_web&productId=2011&custom=0&fr=android&appId=8330567',
    },
    {
        'app': 'kugou-lite',
        'title': '酷狗概念版',
        'pkg': 'com.kugou.android.lite',
        'url': 'https://server-m.pp.cn/download/apk?ch=jrtt_direct_dl&ch_src=wdj_web&productId=2011&custom=0&fr=android&appId=8074843',
    },
]

only = (os.environ.get('ONLY') or '').strip()
apps = [a for a in APPS if (not only or a['app'] == only)]
if not apps:
    sys.stderr.write('unknown app: %r\n' % only)
    sys.exit(1)
print(json.dumps({'include': apps}, ensure_ascii=False))