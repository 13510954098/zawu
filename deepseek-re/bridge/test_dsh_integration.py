#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""可选集成测试：真实 dsh --profile headless → 本桥接 → mock 上游。

需要本机已安装 @deepseek-ai/dsh（例如 npm i @deepseek-ai/dsh@0.3.0-rc.4），
用环境变量 DSH_BIN 指向其 bin（默认从 PATH 找 dsh）:

  DSH_BIN=/path/to/node_modules/.bin/dsh python3 test_dsh_integration.py
"""
import http.server
import os
import shutil
import socket
import subprocess
import sys
import threading
import time

HERE = os.path.dirname(os.path.abspath(__file__))
sys.path.insert(0, HERE)
sys.path.insert(0, os.path.normpath(os.path.join(HERE, "..", "pow")))
import test_bridge_mock as M  # noqa: E402
import dsh_bridge  # noqa: E402


def free_port():
    s = socket.socket()
    s.bind(("127.0.0.1", 0))
    p = s.getsockname()[1]
    s.close()
    return p


def main():
    dsh_bin = os.environ.get("DSH_BIN") or shutil.which("dsh")
    if not dsh_bin:
        print("[SKIP] 未找到 dsh，可设置 DSH_BIN 后重跑")
        return 0
    mock_port, bridge_port = free_port(), free_port()
    mock = http.server.ThreadingHTTPServer(("127.0.0.1", mock_port), M.MockHandler)
    threading.Thread(target=mock.serve_forever, daemon=True).start()
    dsh_bridge.STATE = dsh_bridge.BridgeState(
        upstream=f"http://127.0.0.1:{mock_port}", token="env-deepseek-token",
        models=dsh_bridge.DEFAULT_MODELS, device_id="dev-1", rangers_id="ran-1", timeout=60)
    bridge = http.server.ThreadingHTTPServer(("127.0.0.1", bridge_port), dsh_bridge.Handler)
    threading.Thread(target=bridge.serve_forever, daemon=True).start()

    home = os.path.join("/tmp", "dshhome_bridge_test")
    shutil.rmtree(home, ignore_errors=True)
    os.makedirs(os.path.join(home, "profiles", "headless"), exist_ok=True)
    patch = f"""
- id: llm-pi-ai
  config:
    providers:
      deepseek-android:
        apiKeyEnv: DEEPSEEK_ANDROID_KEY
        api: openai-completions
        baseURL: http://127.0.0.1:{bridge_port}/v1
        models:
          - id: deepseek-reasoner
- id: agent-default-model
  config:
    provider: deepseek-android
    model: deepseek-reasoner
"""
    with open(os.path.join(home, "profiles", "headless", "cordis.patch.yml"), "w") as f:
        f.write(patch)

    env = dict(os.environ, DSH_HOME=home, DEEPSEEK_ANDROID_KEY="sk-local")
    env.pop("DEEPSEEK_TOKEN", None)
    t0 = time.time()
    p = subprocess.run([dsh_bin, "--profile", "headless", "hi"], env=env,
                       capture_output=True, text=True, timeout=240)
    print("exit=%d elapsed=%.1fs" % (p.returncode, time.time() - t0))
    print("stdout:", p.stdout.strip()[:500])
    print("stderr:", p.stderr.strip()[-800:])
    print("upstream completion calls:", len(M.MockState.completion_requests),
          "pow ok:", all(v["ok"] for v in M.MockState.pow_validation))
    ok = (p.returncode == 0 and "Hello, world" in p.stdout
          and M.MockState.completion_requests and all(v["ok"] for v in M.MockState.pow_validation))
    print("INTEGRATION", "PASS" if ok else "FAIL")
    mock.shutdown()
    bridge.shutdown()
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())