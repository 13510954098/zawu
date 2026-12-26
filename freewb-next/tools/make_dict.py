# -*- coding: utf-8 -*-
# 把 Rime wubi86 词库 (dict.yaml) 转成 极简 TSV: code<TAB>text
import sys, io, re

src, dst = sys.argv[1], sys.argv[2]
n = 0
with io.open(src, 'r', encoding='utf-8', errors='replace') as f, \
     io.open(dst, 'w', encoding='utf-8', newline='\n') as o:
    in_body = False
    for line in f:
        line = line.rstrip('\n').rstrip('\r')
        if not line.strip():
            continue
        if line.startswith('...'):
            in_body = True
            continue
        if not in_body or line.startswith('#'):
            continue
        parts = line.split('\t')
        if len(parts) < 2:
            parts = line.split()
        if len(parts) < 2:
            continue
        text, code = parts[0].strip(), parts[1].strip().lower()
        if not text or not re.fullmatch(r'[a-z]+', code):
            continue
        o.write('%s\t%s\n' % (code, text))
        n += 1

print('dict entries:', n)
if n < 1000:
    sys.exit('dictionary too small: %d' % n)
