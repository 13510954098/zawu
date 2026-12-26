# 新极点五笔（FreewbNext）

Win10 可用的 TSF 输入法，交互仿极点五笔 v7.1.5（第一阶段：五笔86 单字/词组）。
在 `zawu` 仓库的 GitHub Actions `windows-latest` runner 上编译，产物为 artifact。

## 目录

- `src/` — TSF 文本服务源码（C++ / COM DLL）
  - `textservice.cpp` — 核心：按键拦截、编码、候选、上屏
  - `dict.cpp` — 词库加载（`freewb86.tsv`，由 `tools/make_dict.py` 从开源 rime-wubi 词库生成）
  - `candwin.cpp` — 置顶候选窗（GDI）
  - `dllmain.cpp` — COM 类工厂与导出
- `installer/install.cpp` — 安装器：复制文件、写 CLSID/TIP 注册表、注册 Profile/Category
- `tools/make_dict.py` — 词库转换脚本
- `.github/workflows/freewb-next-build.yml` — 构建流水线

## 构建产物

- `FreewbNext.dll` — 64 位 TSF 输入法
- `install.exe` — 安装/卸载（`install.exe uninstall`），需管理员
- `freewb86.tsv` — 词库

## 已实现的交互（第一阶段）

- 字母键开始组字；空格 或 1-9 选第 1-5 个候选（每页 5 个）
- `;` 选第 2 个、`'` 选第 3 个（对应原版 `SelectSecond` / `SelectThird`）
- `=` 下一页、`-` 上一页
- 退格删编码（删空即取消）；回车 / Esc 清码
- 两码以上且候选唯一时自动上屏（原版 `AutoSelect=1`）
- 右 Shift 中/英切换（原版 `CN_EN=RShift`）
- 候选窗跟随光标下方（原版 `CandFollowCursor=1`）

## 安装（本机）

```powershell
# 管理员 PowerShell
cd <解压目录>
.\install.exe
# 然后：设置 -> 时间和语言 -> 语言 -> 中文(简体) -> 选项 -> 添加键盘 -> 新极点五笔
```

卸载：`.\install.exe uninstall`

## 后续（P1+）

五笔拼音混输、外码提示、Z 键拼音、Ctrl 快捷键、状态栏、皮肤、原版词库迁移等，见《新极点五笔-设计说明.md》。
