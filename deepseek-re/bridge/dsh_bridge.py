#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""DeepSeek Harness (dsh) <-> DeepSeek Android 客户端协议 桥接代理。

根据 com.deepseek.chat 2.10.4 静态逆向产物（见《DeepSeek-逆向分析报告.md》）实现：
  * POST /api/v0/chat/create_pow_challenge  -> 挑战（DeepSeekHashV1）
  * PoW 求解（../pow/deepseek_pow.py：SHA3-256 海绵 + 23 轮 Keccak-f）
  * X-DS-PoW-Response = base64(JSON(AuthedPowSolution))   （vg0.java / ug0.java）
  * POST /api/v0/chat/completion           -> SSE
      - 默认事件：{"p": path, "o": "SET"|"APPEND"|"BATCH", "v": value}
        对文档（根为 {"response": 消息对象}）打补丁（ns0.G / vz.k / p94.l）
      - 具名事件：ready / title / close / toast / hint / finish ...
  * 把 delta 文档里的 fragments（THINK / RESPONSE）实时翻译成
    OpenAI Chat Completions 兼容的 SSE chunk（reasoning_content / content），
    这样 dsh 的自定义模型 API（协议 openai-completions）就能直接接。

用法:
  export DEEPSEEK_TOKEN=<chat.deepseek.com 的 Bearer token>
  python3 dsh_bridge.py --port 8787

  dsh 侧（$DSH_HOME/profiles/web/cordis.patch.yml 或 Web UI「自定义模型 API」）:
    Provider ID: deepseek-android
    API 协议:    OpenAI Chat Completions (openai-completions)
    基础 URL:    http://127.0.0.1:8787/v1
    API 密钥:    随意非空（或直接填 DeepSeek token；本代理优先用请求头里的真 token）
    模型:        deepseek-chat (不思考) / deepseek-reasoner (thinking_enabled=true)

仅依赖 Python 标准库。
"""
from __future__ import annotations

import argparse
import base64
import json
import os
import sys
import threading
import time
import urllib.error
import urllib.request
import uuid
from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer

_HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, os.path.normpath(os.path.join(_HERE, "..", "pow")))
import deepseek_pow  # noqa: E402

DEFAULT_UPSTREAM = "https://chat.deepseek.com"
DEFAULT_MODELS = ["deepseek-chat", "deepseek-reasoner"]
PLACEHOLDER_TOKENS = {"", "sk-local", "local", "dsh", "dummy", "none", "x"}

VERSION = "0.1.0"


def log(msg: str) -> None:
    if VERBOSE:
        sys.stderr.write(f"[bridge {time.strftime('%H:%M:%S')}] {msg}\n")
        sys.stderr.flush()


VERBOSE = False


# --------------------------------------------------------------------------
# 上游客户端：DeepSeek Android 协议
# --------------------------------------------------------------------------
class UpstreamError(Exception):
    def __init__(self, message: str, status: int = 502, code: str = "upstream_error"):
        super().__init__(message)
        self.status = status
        self.code = code


class DeepSeekClient:
    def __init__(self, base_url: str = DEFAULT_UPSTREAM, token: str = "",
                 device_id: str = "", rangers_id: str = "",
                 timeout: float = 120.0, locale: str = "zh_CN",
                 device_model: str = "Pixel 5", tz_offset: int = 28800):
        self.base_url = (base_url or DEFAULT_UPSTREAM).rstrip("/")
        self.token = token or ""
        self.device_id = device_id or str(uuid.uuid4())
        self.rangers_id = rangers_id or uuid.uuid4().hex[:22]
        self.timeout = timeout
        self.locale = locale
        self.device_model = device_model
        self.tz_offset = tz_offset

    # -- 默认头（eja.java case 1 + db6.java case 3 + qb.java）----------------
    def base_headers(self, token: str = "") -> dict:
        h = {
            "Accept": "*/*",
            "Accept-Language": "zh-CN,zh;q=0.9",
            "Content-Type": "application/json",
            "User-Agent": "okhttp/4.12.0",
            "Referer": "https://chat.deepseek.com",
            "x-client-platform": "android",
            "x-client-version": "2.10.4",
            "x-client-locale": self.locale,
            "x-client-bundle-id": "com.deepseek.chat",
            "x-client-timezone-offset": str(self.tz_offset),
            "x-device-model": self.device_model,
            "x-device-id": self.device_id,
            "x-rangers-id": self.rangers_id,
        }
        tok = token or self.token
        if tok:
            h["Authorization"] = f"Bearer {tok}"
        return h

    def _request(self, method: str, path: str, body: dict | None, headers: dict):
        url = self.base_url + path
        data = None if body is None else json.dumps(body, ensure_ascii=False).encode("utf-8")
        req = urllib.request.Request(url, data=data, headers=headers, method=method)
        log(f"{method} {url} headers={ {k: v for k, v in headers.items() if k not in ('Authorization',)} }"[:600])
        try:
            return urllib.request.urlopen(req, timeout=self.timeout)
        except urllib.error.HTTPError as e:
            try:
                raw = e.read().decode("utf-8", "replace")
            except Exception:
                raw = ""
            raise UpstreamError(f"HTTP {e.code} from {path}: {raw[:500]}", status=e.code) from None
        except urllib.error.URLError as e:
            raise UpstreamError(f"网络错误 {path}: {e.reason}", status=502) from None

    @staticmethod
    def _unwrap_envelope(raw: bytes) -> dict:
        """ServerBodyResponse{code,msg,data} -> 内层 biz_data（laa/hba/qw1.java）。"""
        try:
            top = json.loads(raw.decode("utf-8", "replace"))
        except Exception:
            raise UpstreamError(f"响应不是 JSON: {raw[:300]!r}", status=502) from None
        if not isinstance(top, dict):
            raise UpstreamError(f"响应类型异常: {type(top).__name__}", status=502)
        code = top.get("code")
        if code not in (0, None):
            toast = top.get("toast")
            toast_msg = toast.get("content") if isinstance(toast, dict) else None
            extra = f" toast={toast_msg!r}" if toast_msg else ""
            raise UpstreamError(f"服务端 code={code} msg={top.get('msg')!r}{extra}",
                                status=401 if code in (40002, 40003) else 502,
                                code="deepseek_error")
        data = top.get("data")
        if isinstance(data, dict) and ("biz_code" in data or "biz_data" in data):
            biz_code = data.get("biz_code")
            if biz_code not in (0, None):
                raise UpstreamError(
                    f"biz_code={biz_code} biz_msg={data.get('biz_msg')!r}", status=502, code="biz_error")
            biz = data.get("biz_data")
            return biz if isinstance(biz, dict) else {}
        return data if isinstance(data, dict) else {}

    # -- create_pow_challenge ------------------------------------------------
    def create_pow_challenge(self, target_path: str, token: str = "") -> dict:
        headers = self.base_headers(token)
        resp = self._request("POST", "/api/v0/chat/create_pow_challenge",
                             {"target_path": target_path}, headers)
        raw = resp.read()
        biz = self._unwrap_envelope(raw)
        ch = biz.get("challenge") if isinstance(biz, dict) else None
        if not isinstance(ch, dict):
            raise UpstreamError(f"challenge 响应无 challenge 字段: {raw[:300]!r}", status=502)
        log(f"challenge algorithm={ch.get('algorithm')} difficulty={ch.get('difficulty')} "
            f"expire_at={ch.get('expire_at')} target_path={ch.get('target_path')}")
        return ch

    def solve_pow_header(self, ch: dict, target_path: str) -> str:
        """返回 X-DS-PoW-Response 的值：base64(JSON(AuthedPowSolution))。"""
        algo = ch.get("algorithm") or ""
        if algo != "DeepSeekHashV1":
            raise UpstreamError(f"不支持的 PoW 算法: {algo!r}", status=502)
        salt = ch.get("salt") or ""
        expire_at = int(ch.get("expire_at") or 0)
        challenge_hex = ch.get("challenge") or ""
        difficulty = int(ch.get("difficulty") or 0)
        t0 = time.time()
        answer = deepseek_pow.solve(salt, expire_at, challenge_hex, difficulty)
        if answer < 0:
            raise UpstreamError("PoW 在 difficulty 范围内无解", status=502, code="pow_failed")
        log(f"PoW 求解 answer={answer} 用时 {time.time() - t0:.3f}s (difficulty={difficulty})")
        solution = {
            "algorithm": algo,
            "challenge": challenge_hex,
            "salt": salt,
            "signature": ch.get("signature") or "",
            "answer": answer,
            "target_path": ch.get("target_path") or target_path,
        }
        payload = json.dumps(solution, separators=(",", ":"), ensure_ascii=False).encode("utf-8")
        return base64.b64encode(payload).decode("ascii")

    # -- /api/v0/chat/completion --------------------------------------------
    def open_completion(self, prompt: str, thinking_enabled: bool,
                        token: str = "", shumei_device_id: str = "") -> urllib.response.addinfourl:
        target = "/api/v0/chat/completion"
        ch = self.create_pow_challenge(target, token=token)
        pow_header = self.solve_pow_header(ch, target)
        headers = self.base_headers(token)
        headers["X-DS-PoW-Response"] = pow_header
        headers["Accept"] = "text/event-stream"
        x_model_type = "deepseek-reasoner" if thinking_enabled else "deepseek-chat"
        headers["x-model-type"] = x_model_type
        headers["X-Thinking-Enabled"] = "1" if thinking_enabled else "0"
        body = {
            "chat_session_id": None,           # 新建会话
            "parent_message_id": None,
            "prompt": prompt,
            "ref_file_ids": [],
            "thinking_enabled": bool(thinking_enabled),
            "search_enabled": False,
            "audio_id": None,
            "preempt": False,
            "model_type": x_model_type,
            "action": None,
            "client_stream_id": uuid.uuid4().hex,
            "shumei_device_id": shumei_device_id or self.device_id,
        }
        return self._request("POST", target, body, headers)


# --------------------------------------------------------------------------
# SSE delta 文档引擎（ns0.G / vz / l12 / p94 语义的 Python 复刻）
# --------------------------------------------------------------------------
class DeltaDoc:
    """维护 {"response": {...消息...}} 文档，把 delta 命令翻译成文本增量。"""

    def __init__(self):
        self.doc: dict = {}
        self.last_path = ""
        self.last_op = "SET"
        self.frag_text = {}   # fragment index -> 上次已发出的内容

    # 返回 (reasoning_delta, content_delta)
    def apply(self, cmd: dict) -> tuple[str, str]:
        if not isinstance(cmd, dict):
            return "", ""
        p = cmd.get("p")
        o = cmd.get("o")
        self.last_path = p if isinstance(p, str) and p != "" else self.last_path
        self.last_op = o if isinstance(o, str) and o != "" else self.last_op
        self._apply_raw(self.last_path, self.last_op, cmd.get("v"))
        return self._diff()

    def _apply_raw(self, path: str, op: str, value) -> None:
        if op == "BATCH":
            if not isinstance(value, list):
                return
            last_p, last_o = "", "SET"
            for sub in value:
                if not isinstance(sub, dict):
                    continue
                sp = sub.get("p") if sub.get("p") is not None else last_p
                so = sub.get("o") if sub.get("o") is not None else last_o
                last_p, last_o = sp, so
                self._apply_raw(sp, so, sub.get("v"))
            return
        parts = path.split("/")
        if not parts or parts == [""]:
            # 空路径：整文档替换（极少见）
            if op == "SET" and isinstance(value, dict):
                self.doc = value
            return
        node = self.doc
        for comp in parts[:-1]:
            if isinstance(node, dict):
                node = node.get(comp)
            elif isinstance(node, list):
                try:
                    node = node[int(comp)]
                except Exception:
                    return
            else:
                return
            if node is None:
                return
        leaf = parts[-1]
        if isinstance(node, list):
            try:
                idx = int(leaf)
            except ValueError:
                return
            if op == "SET":
                if 0 <= idx < len(node):
                    node[idx] = value
                elif idx == len(node):
                    node.append(value)
            elif op == "APPEND":
                if isinstance(value, list):
                    if idx < len(node):
                        target = node[idx]
                        if isinstance(target, list):
                            target.extend(value)
                        else:
                            node[idx:idx + 1] = value if len(value) != 1 else value
                    else:
                        node.extend(value)
                else:
                    node.append(value)
            return
        if not isinstance(node, dict):
            return
        cur = node.get(leaf)
        if op == "SET":
            node[leaf] = value
        elif op == "APPEND":
            if isinstance(cur, list):
                if isinstance(value, list):
                    cur.extend(value)
                else:
                    cur.append(value)
            elif isinstance(cur, str):
                node[leaf] = cur + (value if isinstance(value, str) else json.dumps(value, ensure_ascii=False))
            elif cur is None:
                node[leaf] = value if isinstance(value, list) else [value]
            else:
                node[leaf] = value

    def _diff(self) -> tuple[str, str]:
        resp = self.doc.get("response")
        if not isinstance(resp, dict):
            return "", ""
        frags = resp.get("fragments")
        if not isinstance(frags, list):
            return "", ""
        reasoning, content = [], []
        for idx, frag in enumerate(frags):
            if not isinstance(frag, dict):
                continue
            ftype = frag.get("type")
            text = frag.get("content")
            if not isinstance(text, str):
                continue
            prev = self.frag_text.get(idx, "")
            if text == prev:
                continue
            delta = text[len(prev):] if text.startswith(prev) else text
            self.frag_text[idx] = text
            if not delta:
                continue
            if ftype == "THINK":
                reasoning.append(delta)
            elif ftype in ("RESPONSE", "TEMPLATE_RESPONSE"):
                content.append(delta)
        return "".join(reasoning), "".join(content)

    @property
    def message(self) -> dict:
        r = self.doc.get("response")
        return r if isinstance(r, dict) else {}


class SSESession:
    """逐行读取上游 SSE：`event: xxx` + `data: {...}`（lv1.java）。"""

    def __init__(self, resp):
        self.resp = resp
        self.event = None

    def __iter__(self):
        for raw in self.resp:
            if isinstance(raw, bytes):
                line = raw.decode("utf-8", "replace")
            else:
                line = raw
            line = line.rstrip("\r\n")
            if line.startswith("event: "):
                self.event = line[len("event: "):]
                continue
            if line.startswith("data: "):
                yield self.event, line[len("data: "):]
                self.event = None
                continue
            if line == "":
                self.event = None


def translate_stream(upstream_resp, model: str, include_usage: bool = False):
    """产出 OpenAI chat.completion.chunk 事件 dict（不含 [DONE]）。"""
    cid = "chatcmpl-" + uuid.uuid4().hex[:24]
    created = int(time.time())
    first = True

    def chunk(delta: dict | None = None, finish_reason=None):
        return {
            "id": cid,
            "object": "chat.completion.chunk",
            "created": created,
            "model": model,
            "choices": [{"index": 0, "delta": delta or {}, "finish_reason": finish_reason}],
        }

    doc = DeltaDoc()
    for event, data in SSESession(upstream_resp):
        if event in (None, ""):
            try:
                cmd = json.loads(data)
            except Exception:
                log(f"忽略非 JSON data: {data[:120]!r}")
                continue
            r_delta, c_delta = doc.apply(cmd)
            if r_delta or c_delta:
                if first:
                    first = False
                    delta = {"role": "assistant"}
                    if r_delta:
                        delta["reasoning_content"] = r_delta
                    if c_delta:
                        delta["content"] = c_delta
                    yield chunk(delta)
                else:
                    if r_delta:
                        yield chunk({"reasoning_content": r_delta})
                    if c_delta:
                        yield chunk({"content": c_delta})
            continue
        # 具名事件
        if event == "close":
            break
        if event in ("finish", "ready", "title", "update_session", "update_parent_message",
                     "update_chat_status", "update_file", "check_client_update",
                     "auto_tts_capability"):
            log(f"事件 {event}: {data[:160]}")
            continue
        if event in ("toast", "hint"):
            log(f"事件 {event}: {data[:200]}")
            continue
        log(f"未知事件 {event}: {data[:160]}")
    if first:
        # 一帧内容都没有也补一个 role 帧
        yield chunk({"role": "assistant"})
    msg = doc.message
    finish = "stop"
    status = msg.get("status") or msg.get("quasi_status")
    if status and str(status).upper() in ("FAILED", "ERROR"):
        finish = "content_filter"
    yield chunk({}, finish_reason=finish)
    if include_usage:
        yield {
            "id": cid, "object": "chat.completion.chunk", "created": created, "model": model,
            "choices": [], "usage": {"prompt_tokens": 0, "completion_tokens": 0, "total_tokens": 0},
        }


# --------------------------------------------------------------------------
# OpenAI 请求 -> DeepSeek prompt
# --------------------------------------------------------------------------
def content_to_text(content) -> str:
    if isinstance(content, str):
        return content
    if isinstance(content, list):
        parts = []
        for p in content:
            if isinstance(p, dict):
                if p.get("type") in ("text", "input_text", "output_text"):
                    parts.append(str(p.get("text") or ""))
                elif p.get("type") in ("image_url", "input_image"):
                    parts.append("[image omitted]")
            elif isinstance(p, str):
                parts.append(p)
        return "\n".join(x for x in parts if x)
    return "" if content is None else str(content)


def build_prompt(messages: list) -> str:
    """把 OpenAI messages 拍平成 DeepSeek 客户端单轮 prompt 字符串。"""
    if not isinstance(messages, list):
        return ""
    sys_parts, turns = [], []
    for m in messages:
        if not isinstance(m, dict):
            continue
        role = m.get("role") or "user"
        text = content_to_text(m.get("content"))
        if role in ("system", "developer"):
            if text:
                sys_parts.append(text)
        else:
            turns.append((role, text))
    if len(turns) == 1 and turns[0][0] == "user" and not sys_parts:
        return turns[0][1]
    blocks = []
    if sys_parts:
        blocks.append("\n\n".join(sys_parts))
    for role, text in turns:
        if role == "user":
            blocks.append("User: " + text)
        elif role == "assistant":
            blocks.append("Assistant: " + text)
        elif role == "tool":
            blocks.append("Tool: " + text)
        else:
            blocks.append(f"{role}: {text}")
    return "\n\n".join(blocks)


# --------------------------------------------------------------------------
# HTTP Server
# --------------------------------------------------------------------------
class BridgeState:
    def __init__(self, upstream: str, token: str, models: list[str], device_id: str,
                 rangers_id: str, timeout: float):
        self.upstream = upstream
        self.token = token
        self.models = models
        self.client = DeepSeekClient(base_url=upstream, token=token,
                                     device_id=device_id, rangers_id=rangers_id,
                                     timeout=timeout)


STATE: BridgeState | None = None


class Handler(BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"
    server_version = "dsh-deepseek-bridge/" + VERSION

    def log_message(self, fmt, *args):
        log("%s %s" % (self.address_string(), fmt % args))

    # -- helpers -----------------------------------------------------------
    def _send_json(self, status: int, obj: dict):
        body = json.dumps(obj, ensure_ascii=False).encode("utf-8")
        self.send_response(status)
        self.send_header("Content-Type", "application/json; charset=utf-8")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)

    def _error(self, status: int, message: str, etype: str = "invalid_request_error", code: str | None = None):
        self._send_json(status, {"error": {"message": message, "type": etype, "code": code or str(status)}})

    def _read_json(self) -> dict:
        try:
            n = int(self.headers.get("Content-Length") or 0)
        except ValueError:
            n = 0
        raw = self.rfile.read(n) if n > 0 else b""
        if not raw:
            return {}
        return json.loads(raw.decode("utf-8", "replace"))

    def _token_from_request(self) -> str:
        auth = self.headers.get("Authorization") or ""
        tok = auth[7:].strip() if auth.lower().startswith("bearer ") else ""
        if tok and tok.lower() not in PLACEHOLDER_TOKENS:
            return tok
        return STATE.token if STATE else ""

    # -- routes ------------------------------------------------------------
    def do_GET(self):
        path = self.path.split("?", 1)[0]
        if path in ("/v1/models", "/models"):
            data = []
            for m in (STATE.models if STATE else DEFAULT_MODELS):
                data.append({"id": m, "object": "model", "created": 1766100000,
                             "owned_by": "deepseek-android"})
            self._send_json(200, {"object": "list", "data": data})
            return
        if path in ("/health", "/healthz", "/"):
            self._send_json(200, {"ok": True, "version": VERSION,
                                  "upstream": STATE.upstream if STATE else None})
            return
        self._error(404, f"未找到路由 GET {path}")

    def do_POST(self):
        path = self.path.split("?", 1)[0]
        if path in ("/v1/chat/completions", "/chat/completions"):
            self._handle_chat()
            return
        if path in ("/v1/responses", "/responses"):
            self._error(400, "本代理只实现 OpenAI Chat Completions（openai-completions），请把 dsh 提供商的 API 协议选为 OpenAI Chat Completions")
            return
        self._error(404, f"未找到路由 POST {path}")

    # -- /v1/chat/completions ---------------------------------------------
    def _handle_chat(self):
        try:
            req = self._read_json()
        except Exception as e:
            self._error(400, f"请求体不是合法 JSON: {e}")
            return
        model = req.get("model") or "deepseek-chat"
        messages = req.get("messages") or []
        stream = bool(req.get("stream", False))
        prompt = build_prompt(messages)
        if not prompt.strip():
            self._error(400, "messages 为空或不含文本")
            return
        thinking = ("reason" in model.lower() or "think" in model.lower() or model.lower().endswith("r1"))
        token = self._token_from_request()
        if not token:
            self._error(401, "缺少 DeepSeek 账号 token：请设置环境变量 DEEPSEEK_TOKEN，或在 dsh 的 API 密钥字段里填 token",
                        etype="authentication_error", code="missing_token")
            return

        try:
            upstream = STATE.client.open_completion(prompt, thinking, token=token)
        except UpstreamError as e:
            etype = "authentication_error" if e.status == 401 else "upstream_error"
            self._error(e.status, str(e), etype=etype, code=e.code)
            return
        except Exception as e:  # noqa: BLE001
            self._error(502, f"上游异常: {e}", etype="upstream_error")
            return

        try:
            if stream:
                self._stream_response(upstream, model, bool(req.get("stream_options", {}).get("include_usage")))
            else:
                self._collect_response(upstream, model)
        except (BrokenPipeError, ConnectionResetError):
            log("客户端断开连接")
        finally:
            try:
                upstream.close()
            except Exception:
                pass

    def _stream_response(self, upstream, model: str, include_usage: bool = False):
        self.send_response(200)
        self.send_header("Content-Type", "text/event-stream; charset=utf-8")
        self.send_header("Cache-Control", "no-cache")
        self.send_header("Connection", "close")
        self.end_headers()
        self.close_connection = True
        try:
            for ch in translate_stream(upstream, model, include_usage=include_usage):
                payload = "data: " + json.dumps(ch, ensure_ascii=False) + "\n\n"
                self.wfile.write(payload.encode("utf-8"))
                self.wfile.flush()
            self.wfile.write(b"data: [DONE]\n\n")
            self.wfile.flush()
        except Exception as e:  # noqa: BLE001
            log(f"流式转发中断: {e}")
            try:
                err = {"error": {"message": f"上游流中断: {e}", "type": "upstream_error", "code": "stream_error"}}
                self.wfile.write(("data: " + json.dumps(err, ensure_ascii=False) + "\n\n").encode("utf-8"))
                self.wfile.flush()
            except Exception:
                pass

    def _collect_response(self, upstream, model: str):
        reasoning, content = [], []
        status = None
        doc = DeltaDoc()
        for event, data in SSESession(upstream):
            if event in (None, ""):
                try:
                    cmd = json.loads(data)
                except Exception:
                    continue
                r, c = doc.apply(cmd)
                if r:
                    reasoning.append(r)
                if c:
                    content.append(c)
            elif event == "close":
                break
        msg = doc.message
        status = msg.get("status") or msg.get("quasi_status")
        out_msg = {"role": "assistant", "content": "".join(content)}
        if reasoning:
            out_msg["reasoning_content"] = "".join(reasoning)
        finish = "stop"
        if status and str(status).upper() in ("FAILED", "ERROR"):
            finish = "content_filter"
        self._send_json(200, {
            "id": "chatcmpl-" + uuid.uuid4().hex[:24],
            "object": "chat.completion",
            "created": int(time.time()),
            "model": model,
            "choices": [{"index": 0, "message": out_msg, "finish_reason": finish}],
            "usage": {"prompt_tokens": 0, "completion_tokens": 0, "total_tokens": 0},
        })


def main(argv=None):
    global VERBOSE, STATE
    ap = argparse.ArgumentParser(description="DeepSeek Android 协议 -> OpenAI 兼容桥接（给 dsh 用）")
    ap.add_argument("--host", default=os.environ.get("DSH_BRIDGE_HOST", "127.0.0.1"))
    ap.add_argument("--port", type=int, default=int(os.environ.get("DSH_BRIDGE_PORT", "8787")))
    ap.add_argument("--upstream", default=os.environ.get("DEEPSEEK_BASE_URL", DEFAULT_UPSTREAM),
                    help="上游地址，默认 https://chat.deepseek.com")
    ap.add_argument("--token", default=os.environ.get("DEEPSEEK_TOKEN", ""),
                    help="DeepSeek 账号 Bearer token（也可用 DEEPSEEK_TOKEN 环境变量）")
    ap.add_argument("--device-id", default=os.environ.get("DSH_BRIDGE_DEVICE_ID", ""))
    ap.add_argument("--rangers-id", default=os.environ.get("DSH_BRIDGE_RANGERS_ID", ""))
    ap.add_argument("--timeout", type=float, default=float(os.environ.get("DSH_BRIDGE_TIMEOUT", "120")))
    ap.add_argument("--models", default=os.environ.get("DSH_BRIDGE_MODELS", ",".join(DEFAULT_MODELS)))
    ap.add_argument("--verbose", "-v", action="store_true", default=os.environ.get("DSH_BRIDGE_VERBOSE", "") not in ("", "0"))
    args = ap.parse_args(argv)

    VERBOSE = args.verbose
    models = [m.strip() for m in args.models.split(",") if m.strip()]
    STATE = BridgeState(args.upstream, args.token, models, args.device_id, args.rangers_id, args.timeout)

    srv = ThreadingHTTPServer((args.host, args.port), Handler)
    srv.daemon_threads = True
    print(f"[dsh-bridge] listening on http://{args.host}:{args.port}  upstream={args.upstream}  "
          f"token={'set' if args.token else 'from-request-or-env'}  models={models}", flush=True)
    try:
        srv.serve_forever()
    except KeyboardInterrupt:
        pass
    finally:
        srv.server_close()


if __name__ == "__main__":
    main()