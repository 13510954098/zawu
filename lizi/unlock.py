#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""栗子漫画：每日自动解锁「当天全天阅读时间」。

逆向出来的真实流程（关键：query 必须走在 progress 前面，否则服务端只回 201 不记账）：

    1) GET /app/api/ad/reward/query?transId=<uuid>                 # 登记任务
    2) GET /app/api/ad/reward/progress?transId=<uuid>&type=reading  # 结算，到账 30 分钟
    同一个 transId 走完这两步才算一次「看完广告」。每天 3 次：
    第 1、2 次各 +30 分钟，第 3 次把剩余时间直接拉到当天 24:00（即「全天」）。
    两次之间服务端给 cooldown_until（约 60 秒），必须等它过点。

本脚本：登录 → 按 query+progress 打满 3 次 → 用章节接口验证真的能取图 →
结果写进 GITHUB_STEP_SUMMARY，失败非 0 退出。

环境变量（全部必填，由 Actions secrets 传入，不要写回代码）：
    LIZI_EMAIL / LIZI_PWD   账号
    LIZI_SIGN_SALT          接口签名盐
    LIZI_CHAPTER            验证用章节 id（默认 492177）
    LIZI_GAP                两轮之间的最小间隔秒数（默认 60）
    LIZI_VERIFY_WAIT        最后一轮后等待生效的秒数（默认 30）
"""

import hashlib
import json
import os
import sys
import time
import urllib.error
import urllib.request
import uuid

def _required(name):
    """必填环境变量：缺失就立刻退出，避免回退到任何硬编码值。"""
    value = os.environ.get(name)
    if not value:
        raise SystemExit('缺少必需的环境变量 %s（请在 Actions secrets 中配置）' % name)
    return value


SEC = _required('LIZI_SIGN_SALT')   # 接口签名盐，来自 Actions secrets
BASE = 'http://cdn.mechat.fun'
UA = 'Dart/3.5 (dart:io)'

EMAIL = _required('LIZI_EMAIL')
PWD = _required('LIZI_PWD')
CHAPTER = os.environ.get('LIZI_CHAPTER') or '492177'
GAP = int(os.environ.get('LIZI_GAP') or 60)
VERIFY_WAIT = int(os.environ.get('LIZI_VERIFY_WAIT') or 30)
ROUNDS = 3          # 每天 3 次，第 3 次=全天


def log(msg):
    print(msg, flush=True)
    path = os.environ.get('GITHUB_STEP_SUMMARY')
    if path:
        try:
            with open(path, 'a', encoding='utf-8') as f:
                f.write(msg + '\n\n')
        except Exception:
            pass


def call(path, token=None, body=None, tries=4):
    """按 lzsign 规则签名后请求：MD5(盐 + path + 秒级时间戳)。"""
    last = None
    for _ in range(tries):
        t = int(time.time())
        sep = '&' if '?' in path else '?'
        sig = hashlib.md5((SEC + path + str(t)).encode()).hexdigest()
        url = '%s%s%slzsign=%s&t=%d' % (BASE, path, sep, sig, t)

        headers = {'User-Agent': UA}
        if token:
            headers['Authorization'] = token     # 裸 JWT，不加 Bearer
        data = None
        if body is not None:
            data = json.dumps(body).encode()
            headers['Content-Type'] = 'application/json'

        try:
            with urllib.request.urlopen(urllib.request.Request(url, data=data, headers=headers),
                                        timeout=30) as resp:
                return json.loads(resp.read())
        except urllib.error.HTTPError as e:
            try:
                return json.loads(e.read())      # 4xx 也带 JSON
            except Exception:
                last = 'HTTP %s' % e.code
        except Exception as e:
            last = str(e)[:80]
        time.sleep(3)
    return {'code': -1, 'msg': str(last)}


def login():
    r = call('/app/api/user/login', body={'email': EMAIL, 'pwd': PWD})
    if r.get('code') != 201:
        raise SystemExit('登录失败: %s' % r.get('msg'))
    return r['data']['token']


def one_reward(token):
    """走一次完整任务：query 登记 → progress 结算，返回 progress 的 data。"""
    tid = str(uuid.uuid4())
    q = call('/app/api/ad/reward/query?transId=%s' % tid, token=token)
    log('- query code=%s' % q.get('code'))
    time.sleep(3)                                # 模拟「广告播放」的间隔
    r = call('/app/api/ad/reward/progress?transId=%s&type=reading' % tid, token=token)
    d = r.get('data') or {}
    log('- progress code=%s completed=%s/%s 剩余次数=%s 剩余秒数=%s cooldown=%s'
        % (r.get('code'), d.get('completed_count'), d.get('daily_limit'),
           d.get('remaining_count'), d.get('remaining_seconds'), d.get('cooldown_until')))
    return d


def can_read(token):
    r = call('/app/api/chapter/v3/%s' % CHAPTER, token=token)
    pics = (r.get('data') or {}).get('pics') or []
    log('- 探活章节 %s → code=%s pics=%s msg=%s' % (CHAPTER, r.get('code'), len(pics), r.get('msg')))
    return r.get('code') == 201 and len(pics) > 0


def main():
    log('## 栗子漫画每日解锁')
    token = login()
    log('登录成功（token %s…）' % token[:12])

    d = {}
    for i in range(ROUNDS):
        d = one_reward(token)
        done = (d.get('completed_count') or 0) >= (d.get('daily_limit') or 3)
        if done:
            log('今日 %s 次已满，剩余时间已被拉到全天。' % d.get('completed_count'))
            break

        cd = d.get('cooldown_until') or 0
        wait = max(GAP, int(cd - time.time()) + 5) if cd else GAP
        if wait > 300:
            log('下次可打时间距今 %d 秒，超出本轮预算，先停。' % wait)
            break
        if i < ROUNDS - 1:
            log('等待 %d 秒（cooldown）…' % wait)
            time.sleep(wait)

    if VERIFY_WAIT > 0:
        time.sleep(VERIFY_WAIT)

    for attempt in range(3):
        if can_read(token):
            log('**解锁成功：剩余阅读时间 %s 秒（约 %.1f 小时）。**'
                % (d.get('remaining_seconds'), (d.get('remaining_seconds') or 0) / 3600.0))
            return 0
        if attempt < 2:
            log('还没生效，30 秒后重试（%d/3）…' % (attempt + 1))
            time.sleep(30)

    log('**解锁失败：章节接口仍然拒绝。**')
    return 1


if __name__ == '__main__':
    sys.exit(main())