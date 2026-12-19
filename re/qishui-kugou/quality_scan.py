#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""在 jadx 反编译源码中搜索 "试听 / 高音质 / 音质" 相关代码。

用法: quality_scan.py --src work/jadx/sources --outdir work [--copy-limit 30]

产物:
  <outdir>/quality-hits.md      按命中强度排序的文件列表 + 命中行摘录
  <outdir>/quality-src/<rel>    命中最强的前 N 个文件（单文件 <= 400KB）原样拷贝
"""
import argparse
import os
import re
import shutil

# 强关键词（权重 3）：几乎只会出现在音质/试听相关业务代码里
STRONG = [
    r'试听', r'高音质', r'音质', r'无损', r'臻品', r'母带', r'hi[-_]?res', r'lossless',
    r'audition', r'try[-_]?listen', r'trial', r'preview[-_]?(?:quality|bitrate|audio)',
]
# 弱关键词（权重 1）：通用音频术语，噪声较多
WEAK = [
    r'quality', r'bitrate', r'bit_rate', r'sound_?quality', r'audio_?quality',
    r'definition', r'spatial', r'dolby', r'\bSQ\b', r'\bHQ\b', r'\bHR\b',
]
STRONG_RE = re.compile('|'.join(STRONG), re.I)
WEAK_RE = re.compile('|'.join(WEAK), re.I)
# 路径里出现这些通常是第三方库（网络、图片、加密等），降权
NOISE_PARTS = ('/okhttp3/', '/okio/', '/com/google/', '/kotlin/', '/androidx/', '/com/bumptech/',
               '/com/facebook/', '/com/huawei/', '/com/tencent/', '/com/bytedance/frameworks/',
               '/com/bytedance/retrofit2/', '/com/bytedance/apm/')


def scan(src):
    hits = []
    for root, _, files in os.walk(src):
        for fn in files:
            if not fn.endswith('.java') and not fn.endswith('.kt'):
                continue
            path = os.path.join(root, fn)
            rel = os.path.relpath(path, src)
            try:
                text = open(path, encoding='utf-8', errors='ignore').read()
            except Exception:
                continue
            lines = text.splitlines()
            strong, weak, sample = 0, 0, []
            for i, line in enumerate(lines, 1):
                s = STRONG_RE.findall(line)
                w = WEAK_RE.findall(line)
                if not s and not w:
                    continue
                strong += len(s)
                weak += len(w)
                if len(sample) < 12:
                    sample.append((i, line.strip()[:220]))
            if not strong and not weak:
                continue
            score = strong * 3 + weak
            if any(p in '/' + rel.replace(os.sep, '/') for p in NOISE_PARTS):
                score = score // 3
            hits.append({'rel': rel.replace(os.sep, '/'), 'score': score, 'strong': strong,
                         'weak': weak, 'size': os.path.getsize(path), 'sample': sample})
    hits.sort(key=lambda h: (-h['score'], h['rel']))
    return hits


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--src', required=True)
    ap.add_argument('--outdir', required=True)
    ap.add_argument('--copy-limit', type=int, default=30)
    a = ap.parse_args()

    hits = scan(a.src)
    os.makedirs(a.outdir, exist_ok=True)
    copy_dir = os.path.join(a.outdir, 'quality-src')
    shutil.rmtree(copy_dir, ignore_errors=True)

    L = ['# 汽水音乐：试听 / 高音质相关源码扫描', '',
         '> 静态关键词扫描 jadx 源码（未运行 App）。强关键词：试听、高音质、音质、无损、audition、trial、hires 等；'
         '弱关键词：quality、bitrate、sound quality 等。第三方库路径降权。', '',
         '- 命中文件数：%d' % len(hits),
         '- 强关键词命中文件数：%d' % sum(1 for h in hits if h['strong'] > 0), '']

    L.append('## 排名前 60 的文件')
    L.append('| 分数 | 强 | 弱 | 文件 |')
    L.append('|---|---|---|---|')
    for h in hits[:60]:
        L.append('| %d | %d | %d | `%s` |' % (h['score'], h['strong'], h['weak'], h['rel']))
    L.append('')

    L.append('## 命中行摘录（前 %d 个文件）' % min(40, len(hits)))
    for h in hits[:40]:
        L.append('### `%s`' % h['rel'])
        for ln, txt in h['sample']:
            L.append('- L%d: `%s`' % (ln, txt.replace('`', "'")))
        L.append('')

    copied = 0
    for h in hits:
        if copied >= a.copy_limit:
            break
        if h['strong'] == 0 or h['size'] > 400000:
            continue
        dst = os.path.join(copy_dir, h['rel'])
        os.makedirs(os.path.dirname(dst), exist_ok=True)
        shutil.copy(os.path.join(a.src, h['rel']), dst)
        copied += 1
    L.append('已拷贝 %d 个强命中源码到 `quality-src/`。' % copied)

    with open(os.path.join(a.outdir, 'quality-hits.md'), 'w', encoding='utf-8') as f:
        f.write('\n'.join(L) + '\n')
    print('quality_scan: hits=%d copied=%d' % (len(hits), copied))


if __name__ == '__main__':
    main()
