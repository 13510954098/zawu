#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""真实服务探测：从 runner 出口访问 chat.deepseek.com，验证桥接所依赖的协议。

用法:
  python3 probe_real.py            # 只测 create_pow_challenge + 无 token 的 completion（预期鉴权失败）
  DEEPSEEK_TOKEN=xxx python3 probe_real.py   # 额外带 token 跑一次真实 completion 流

输出不打印 token；回包只截断打印前 600 字符。
"""
import json
import os
import sys
import time

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
import dsh_bridge  # noqa: E402


def safe(obj, n=600):
    s = obj if isinstance(obj, str) else json.dumps(obj, ensure_ascii=False)
    return s[:n]


def main():
    dsh_bridge.VERBOSE = True
    token = os.environ.get("DEEPSEEK_TOKEN", "").strip()
    client = dsh_bridge.DeepSeekClient(base_url=os.environ.get("DEEPSEEK_BASE_URL", dsh_bridge.DEFAULT_UPSTREAM),
                                       token=token, timeout=60)
    print("== 1) create_pow_challenge ==")
    try:
        headers = client.base_headers(token)
        resp = client._request("POST", "/api/v0/chat/create_pow_challenge",
                               {"target_path": "/api/v0/chat/completion"}, headers)
        raw = resp.read().decode("utf-8", "replace")
        print("HTTP", resp.status, "len", len(raw))
        print("body:", raw[:800])
        try:
            biz = client._unwrap_envelope(raw.encode())
            ch = biz.get("challenge") if isinstance(biz, dict) else None
            print("parsed challenge:", safe(ch, 500))
            if ch:
                t0 = time.time()
                hdr = client.solve_pow_header(ch, "/api/v0/chat/completion")
                print("PoW solved in %.3fs; X-DS-PoW-Response len=%d" % (time.time() - t0, len(hdr)))
        except Exception as e:  # noqa: BLE001
            print("parse/solve failed:", repr(e))
    except Exception as e:  # noqa: BLE001
        print("challenge request failed:", repr(e))

    print("== 2) completion (token=%s) ==" % ("set" if token else "absent"))
    try:
        upstream = client.open_completion("用一句话回答：1+1 等于几？", False, token=token)
        print("HTTP", upstream.status)
        n = 0
        texts = []
        doc = dsh_bridge.DeltaDoc()
        for event, data in dsh_bridge.SSESession(upstream):
            n += 1
            if n <= 25:
                print(f"event={event!r} data={data[:300]}")
            if event in (None, ""):
                try:
                    r, c = doc.apply(json.loads(data))
                    if c:
                        texts.append(c)
                    if r:
                        texts.append("[think]" + r)
                except Exception:
                    pass
            elif event == "close":
                break
        print("events:", n, "text:", safe("".join(texts), 400))
        upstream.close()
    except Exception as e:  # noqa: BLE001
        print("completion failed:", repr(e))


if __name__ == "__main__":
    main()