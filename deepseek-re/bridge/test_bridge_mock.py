#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""本地端到端自测：mock 上游（模拟 DeepSeek 服务端协议）+ dsh_bridge 代理。

用法: python3 test_bridge_mock.py
"""
import base64
import http.server
import json
import os
import socket
import sys
import threading
import time
import urllib.error
import urllib.request


def hget(headers, name):
    """HTTP 头大小写不敏感查找。"""
    for k, v in headers.items():
        if k.lower() == name.lower():
            return v
    return None

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.normpath(os.path.join(HERE, "..", "pow")))
sys.path.insert(0, HERE)
import deepseek_pow  # noqa: E402
import dsh_bridge  # noqa: E402

SALT = "mock-salt-123"
EXPIRE_AT = 1766100000
ANSWER = 777
DIFFICULTY = 5000
CHALLENGE = deepseek_pow.make_challenge(SALT, EXPIRE_AT, ANSWER).hex()

SEEN = {}


class MockState:
    challenge_requests = []
    completion_requests = []
    pow_validation = []
    fail_challenge = False


class MockHandler(http.server.BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def log_message(self, *a):
        pass

    def _json(self, code, obj):
        body = json.dumps(obj).encode()
        self.send_response(code)
        self.send_header("Content-Type", "application/json")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def do_POST(self):
        n = int(self.headers.get("Content-Length") or 0)
        body = json.loads(self.rfile.read(n) or b"{}")
        path = self.path.split("?", 1)[0]
        if path == "/api/v0/chat/create_pow_challenge":
            MockState.challenge_requests.append({"headers": dict(self.headers), "body": body})
            if MockState.fail_challenge:
                self._json(200, {"code": 0, "msg": "", "data": {"biz_code": 1, "biz_msg": "mock failed"}})
                return
            self._json(200, {
                "code": 0, "msg": "", "data": {
                    "biz_code": 0, "biz_msg": "", "biz_toast": None,
                    "biz_data": {"challenge": {
                        "algorithm": "DeepSeekHashV1",
                        "challenge": CHALLENGE,
                        "salt": SALT,
                        "signature": "mock-signature",
                        "difficulty": DIFFICULTY,
                        "expire_at": EXPIRE_AT,
                        "expire_after": 300000,
                        "target_path": "/api/v0/chat/completion",
                    }},
                }})
            return
        if path == "/api/v0/chat/completion":
            MockState.completion_requests.append({"headers": dict(self.headers), "body": body})
            # 校验 PoW 头
            hdr = self.headers.get("X-DS-PoW-Response")
            ok = False
            if hdr:
                try:
                    sol = json.loads(base64.b64decode(hdr).decode())
                    recomputed = deepseek_pow.make_challenge(SALT, EXPIRE_AT, int(sol["answer"])).hex()
                    ok = (sol.get("algorithm") == "DeepSeekHashV1" and sol.get("salt") == SALT
                          and sol.get("signature") == "mock-signature" and sol.get("answer") == ANSWER
                          and sol.get("challenge") == CHALLENGE and recomputed == CHALLENGE
                          and sol.get("target_path") == "/api/v0/chat/completion")
                except Exception as e:  # noqa: BLE001
                    sol = {"error": repr(e)}
            else:
                sol = None
            MockState.pow_validation.append({"ok": ok, "solution": sol})
            if not ok:
                self._json(401, {"code": 40003, "msg": "pow invalid", "data": None})
                return
            self.send_response(200)
            self.send_header("Content-Type", "text/event-stream")
            self.send_header("Cache-Control", "no-cache")
            self.send_header("Connection", "close")
            self.end_headers()
            self.close_connection = True

            def emit(payload: str):
                self.wfile.write(payload.encode())
                self.wfile.flush()
                time.sleep(0.01)

            # 1) 整文档 SET（含消息头字段）
            emit("data: " + json.dumps({"p": "response", "o": "SET", "v": {
                "message_id": 1, "parent_id": None, "role": "ASSISTANT", "inserted_at": 1766100000.0,
                "status": "WIP", "fragments": [], "thinking_enabled": body.get("thinking_enabled", False),
            }}) + "\n\n")
            if body.get("thinking_enabled"):
                emit("data: " + json.dumps({"p": "response/fragments", "o": "APPEND", "v": [
                    {"type": "THINK", "id": "t1", "content": ""}]}) + "\n\n")
                emit("data: " + json.dumps({"p": "response/fragments/0/content", "o": "APPEND", "v": "Let me "}) + "\n\n")
                # 省略 p/o：继承上一条路径与操作（l8d.G 的默认行为）
                emit("data: " + json.dumps({"v": "think."}) + "\n\n")
            emit("data: " + json.dumps({"p": "response/fragments", "o": "APPEND", "v": [
                {"type": "RESPONSE", "id": "r1", "content": ""}]}) + "\n\n")
            ridx = 1 if body.get("thinking_enabled") else 0
            emit("data: " + json.dumps({"p": f"response/fragments/{ridx}/content", "o": "APPEND", "v": "Hello"}) + "\n\n")
            emit("data: " + json.dumps({"p": f"response/fragments/{ridx}/content", "o": "APPEND", "v": ", "}) + "\n\n")
            # BATCH 一次打多条
            emit("data: " + json.dumps({"o": "BATCH", "v": [
                {"p": f"response/fragments/{ridx}/content", "o": "APPEND", "v": "world"},
                {"p": "response/status", "o": "SET", "v": "FINISHED"},
            ]}) + "\n\n")
            emit("event: title\ndata: " + json.dumps({"title": "mock"}) + "\n\n")
            emit("event: close\ndata: " + json.dumps({"finish_reason": "stop"}) + "\n\n")
            return
        self._json(404, {"code": 404, "msg": "not found"})


def free_port():
    s = socket.socket()
    s.bind(("127.0.0.1", 0))
    p = s.getsockname()[1]
    s.close()
    return p


def post_json(url, obj, headers=None):
    data = json.dumps(obj).encode()
    req = urllib.request.Request(url, data=data, headers={"Content-Type": "application/json", **(headers or {})}, method="POST")
    try:
        return urllib.request.urlopen(req, timeout=30)
    except urllib.error.HTTPError as e:
        return e


def parse_sse(resp):
    events = []
    for raw in resp:
        line = raw.decode().rstrip("\r\n")
        if line.startswith("data: "):
            events.append(line[6:])
    return events


def main():
    mock_port = free_port()
    mock = http.server.ThreadingHTTPServer(("127.0.0.1", mock_port), MockHandler)
    threading.Thread(target=mock.serve_forever, daemon=True).start()

    bridge_port = free_port()
    dsh_bridge.VERBOSE = os.environ.get("VERBOSE", "") not in ("", "0")
    dsh_bridge.STATE = dsh_bridge.BridgeState(
        upstream=f"http://127.0.0.1:{mock_port}", token="",
        models=dsh_bridge.DEFAULT_MODELS, device_id="dev-1", rangers_id="ran-1", timeout=30)
    bridge = http.server.ThreadingHTTPServer(("127.0.0.1", bridge_port), dsh_bridge.Handler)
    threading.Thread(target=bridge.serve_forever, daemon=True).start()
    base = f"http://127.0.0.1:{bridge_port}"
    passed = 0
    failed = 0

    def check(name, cond, extra=""):
        nonlocal passed, failed
        if cond:
            passed += 1
            print(f"[PASS] {name}")
        else:
            failed += 1
            print(f"[FAIL] {name} {extra}")

    # 1. /v1/models
    with urllib.request.urlopen(base + "/v1/models") as r:
        models = json.loads(r.read())
    check("GET /v1/models", [m["id"] for m in models["data"]] == ["deepseek-chat", "deepseek-reasoner"], models)

    # 2. 流式 + thinking（deepseek-reasoner），token 走 Authorization
    r = post_json(base + "/v1/chat/completions", {
        "model": "deepseek-reasoner", "stream": True,
        "messages": [{"role": "user", "content": "hi"}],
    }, {"Authorization": "Bearer real-deepseek-token-123"})
    events = parse_sse(r)
    check("流式返回 [DONE]", events[-1] == "[DONE]", events[-1])
    chunks = [json.loads(e) for e in events[:-1]]
    reasoning = "".join(c["choices"][0]["delta"].get("reasoning_content", "") for c in chunks if c.get("choices"))
    content = "".join(c["choices"][0]["delta"].get("content", "") for c in chunks if c.get("choices"))
    check("流式 reasoning_content 拼接", reasoning == "Let me think.", repr(reasoning))
    check("流式 content 拼接", content == "Hello, world", repr(content))
    check("流式结束帧 finish_reason=stop", chunks[-1]["choices"][0]["finish_reason"] == "stop", chunks[-1])
    check("流式首帧带 role=assistant", chunks[0]["choices"][0]["delta"].get("role") == "assistant", chunks[0])
    req0 = MockState.completion_requests[0]
    check("上游请求头 x-client-platform=android", hget(req0["headers"], "x-client-platform") == "android", hget(req0["headers"], "x-client-platform"))
    check("上游请求头 x-client-version=2.10.4", hget(req0["headers"], "x-client-version") == "2.10.4")
    check("上游请求头 Authorization 透传", hget(req0["headers"], "Authorization") == "Bearer real-deepseek-token-123",
          hget(req0["headers"], "Authorization"))
    check("上游请求头 X-DS-PoW-Response 通过服务端校验", MockState.pow_validation[0]["ok"], MockState.pow_validation[0])
    check("上游 body thinking_enabled=true", req0["body"].get("thinking_enabled") is True, req0["body"])
    check("上游 body prompt 单轮直传", req0["body"].get("prompt") == "hi", req0["body"].get("prompt"))
    check("challenge 请求目标路径", MockState.challenge_requests[0]["body"] == {"target_path": "/api/v0/chat/completion"},
          MockState.challenge_requests[0]["body"])
    check("challenge 请求也带默认头", hget(MockState.challenge_requests[0]["headers"], "x-client-bundle-id") == "com.deepseek.chat")

    # 3. 非流式 + 多轮/system 拍平 + deepseek-chat
    r = post_json(base + "/v1/chat/completions", {
        "model": "deepseek-chat", "stream": False,
        "messages": [
            {"role": "system", "content": "You are a coding agent."},
            {"role": "user", "content": "list files"},
            {"role": "assistant", "content": "a.txt"},
            {"role": "user", "content": [{"type": "text", "text": "now read a.txt"}]},
        ],
    }, {"Authorization": "Bearer tok-2"})
    body = json.loads(r.read())
    msg = body["choices"][0]["message"]
    check("非流式 content", msg["content"] == "Hello, world", msg)
    check("非流式无 reasoning_content（chat 模式）", "reasoning_content" not in msg, msg)
    check("非流式 finish_reason=stop", body["choices"][0]["finish_reason"] == "stop")
    last_req = MockState.completion_requests[-1]
    prompt = last_req["body"]["prompt"]
    check("多轮 prompt 拍平含 system/User/Assistant",
          "You are a coding agent." in prompt and "User: list files" in prompt
          and "Assistant: a.txt" in prompt and "User: now read a.txt" in prompt, repr(prompt))
    check("deepseek-chat 时 thinking_enabled=false", last_req["body"].get("thinking_enabled") is False)
    check("PoW 头再次校验通过", MockState.pow_validation[-1]["ok"])

    # 4. 无 token -> 401
    r = post_json(base + "/v1/chat/completions", {"model": "deepseek-chat", "messages": [{"role": "user", "content": "x"}]})
    code = r.code
    err = json.loads(r.read())
    check("无 token 返回 401 OpenAI error", code == 401 and err["error"]["code"] == "missing_token", (code, err))

    # 5. 上游 biz_code 错误透传
    MockState.fail_challenge = True
    r = post_json(base + "/v1/chat/completions",
                  {"model": "deepseek-chat", "messages": [{"role": "user", "content": "x"}]},
                  {"Authorization": "Bearer tok-3"})
    code = r.code
    err = json.loads(r.read())
    check("上游 biz_code 错误 -> 502 error", code == 502 and "biz_code=1" in err["error"]["message"], (code, err))

    print(f"\n结果: {passed} PASS / {failed} FAIL")
    mock.shutdown()
    bridge.shutdown()
    return 0 if failed == 0 else 1


if __name__ == "__main__":
    sys.exit(main())