# DeepSeek Harness（dsh）↔ DeepSeek Android 客户端协议桥接

这个小工具把 **DeepSeek Harness（`@deepseek-ai/dsh`）** 的自定义模型 API 接回 **`com.deepseek.chat` 2.10.4 Android 客户端协议**。
它在本机起一个 OpenAI Chat Completions 兼容的 HTTP 服务，收到 dsh 的请求后：

1. 按客户端协议带齐请求头（`x-client-platform: android`、`x-client-version: 2.10.4`、`x-client-bundle-id: com.deepseek.chat`、`x-device-id` …）；
2. `POST /api/v0/chat/create_pow_challenge {"target_path":"/api/v0/chat/completion"}` 取挑战；
3. 用 `../pow/deepseek_pow.py` 求解 `DeepSeekHashV1` PoW，拼 `AuthedPowSolution` JSON → `base64` → 放进 `X-DS-PoW-Response` 请求头；
4. `POST /api/v0/chat/completion`（`chat_session_id=null` 新建会话、`thinking_enabled` 随模型切换）拿 SSE；
5. 把 SSE 里的 `{"p","o","v"}` **delta 补丁流**（`SET` / `APPEND` / `BATCH`）还原成 `response.fragments[]` 文档，再把 `THINK` / `RESPONSE` 片段增量翻译成 OpenAI 的 `reasoning_content` / `content` 流式 chunk。

协议依据全部来自静态逆向产物（详见根目录《DeepSeek-逆向分析报告.md》）：`eja.java`/`db6.java`/`qb.java`（默认头）、`z91.java`/`lw1.java`/`qw1.java`/`oaa.java`（挑战）、`sg0.java`/`pzb.java`（PoW）、`vg0.java`/`ug0.java`（PoW 响应头）、`t04.java`/`q12.java`/`s12.java`（completion 请求）、`by3.java`/`dy3.java`/`l8d.java`/`ns0.java`/`vz.java`/`l12.java`/`p94.java`（SSE delta）、`ey1.java`（事件分发）、`laa.java`/`hba.java`（响应信封）。

## 快速开始

```bash
# 1) 启动桥接（只需 Python 3.10+，无第三方依赖）
export DEEPSEEK_TOKEN='<chat.deepseek.com 的 Bearer token>'
python3 deepseek-re/bridge/dsh_bridge.py --port 8787 -v

# 2) 让 dsh 用上它——Web UI 的「设置 → 模型 → 添加模型提供商 → 自定义模型 API」：
#    Provider ID : deepseek-android
#    API 协议    : OpenAI Chat Completions
#    基础 URL    : http://127.0.0.1:8787/v1
#    API 密钥    : 任意非空（或直接填 DeepSeek token，优先用请求头里的真 token）
#    模型        : deepseek-chat（不思考） / deepseek-reasoner（thinking_enabled=true）
```

等价地，直接写 `$DSH_HOME/profiles/<profile>/cordis.patch.yml`（例如 `headless`）：

```yaml
- id: llm-pi-ai
  config:
    providers:
      deepseek-android:
        apiKeyEnv: DEEPSEEK_ANDROID_KEY   # 环境变量里随便填个非占位值，如 sk-local
        api: openai-completions
        baseURL: http://127.0.0.1:8787/v1
        models:
          - id: deepseek-chat
          - id: deepseek-reasoner
- id: agent-default-model
  config:
    provider: deepseek-android
    model: deepseek-reasoner
```

```bash
DEEPSEEK_ANDROID_KEY=sk-local dsh --profile headless "你好"
```

## token 从哪来

`/api/v0/chat/completion` 需要登录后的 `Authorization: Bearer <token>`。`DEEPSEEK_TOKEN` 环境变量 / `--token` 未设置时，桥接会直接把 dsh 发来的 `Authorization: Bearer ...`（即 dsh 里的 API 密钥）当作 DeepSeek token 用（`sk-local`/`local`/`dsh`/`dummy`/`x`/`none` 视为占位符）。

## 文件

| 文件 | 说明 |
|---|---|
| `dsh_bridge.py` | 桥接服务本体（OpenAI `/v1/chat/completions`、`/v1/models`、`/health`） |
| `test_bridge_mock.py` | 本地端到端自测：mock 上游严格校验 PoW 头与 Android 请求头，并回放 delta 协议 SSE（22 项断言） |
| `test_dsh_integration.py` | 可选：真实 `dsh --profile headless` → 桥接 → mock 上游 的集成验证（需本机有 dsh） |
| `probe_real.py` | 真实 `chat.deepseek.com` 探测脚本（需从非数据中心出口运行，如 GitHub Actions runner） |

## 已验证 / 未验证

* **已验证（本地）**：mock 上游端到端 22/22 PASS；真实 `@deepseek-ai/dsh@0.3.0-rc.4` headless + 自定义 `openai-completions` provider 经本桥接拿到流式 reasoning + 正文并正常退出（见 `test_dsh_integration.py`）。
* **已验证（runner 出口，真实 `chat.deepseek.com`）**：`gh workflow run 460077778 --ref re/deepseek-20261219 -f mode=bridge-probe`（run `50479357230`）。不带 token 时用本代理的请求头 POST `/api/v0/chat/create_pow_challenge`，服务端 HTTP 200 返回 `{"code":40002,"msg":"Missing Token","data":null,"toast":{"content":"登录信息已失效，请重新登录"}}`——信封字段与 `laa.java` 的 `ServerBodyResponse`（`code/msg/data/toast`）完全一致，且 runner 出口未被 WAF 拦截。
* **未验证（需真实账号 token）**：带 token 后的线上 challenge 下发与 `completion` 流。把 token 配成仓库 secret `DEEPSEEK_TOKEN` 后重跑 `mode=bridge-probe` 即可：脚本会自动取真实挑战、求解并跑一次真实 completion（或本机 `DEEPSEEK_TOKEN=... python3 deepseek-re/bridge/probe_real.py`）。云端 VM 出口被华为云 WAF 拦 429，必须走 runner 或其它非数据中心出口。

## 已知限制

* 每个请求都是新会话（`chat_session_id=null`），多轮上下文由 dsh 的 `messages` 拍平成 `User:/Assistant:` 文本后放进 `prompt`，不复用服务端会话状态（如 `thinking_enabled=true` 时服务端不返回历史思考内容，多轮推理连贯性会打折）。
* 不翻译 tools/function calling（dsh 的工具调用依赖模型原生输出，此协议桥接只做纯文本对话；需要工具调用时请用 dsh 官方 DeepSeek 路由）。
* `search_enabled=false`、`ref_file_ids=[]`；`shumei_device_id` 用本地持久 UUID 顶替数美 SDK 设备号。