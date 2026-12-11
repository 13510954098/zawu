#!/usr/bin/env python3
"""把「真延迟三连测 + CSV」注入 v2rayNG 源码。用法: python3 apply.py <源码根目录>"""
import pathlib
import shutil
import sys

SRC = pathlib.Path(sys.argv[1]).resolve()
APP = SRC / "V2rayNG" / "app" / "src" / "main"
JAVA = APP / "java" / "com" / "v2ray" / "ang"
PATCH = pathlib.Path(__file__).resolve().parent

MARK = "REALDELAY"


def edit(path: pathlib.Path, anchor: str, insert: str, tag: str) -> None:
    text = path.read_text(encoding="utf-8")
    if tag in text:
        print(f"skip (already patched): {path.name}")
        return
    if anchor not in text:
        raise SystemExit(f"anchor not found in {path}: {anchor[:60]!r}")
    path.write_text(text.replace(anchor, insert + anchor, 1), encoding="utf-8")
    print(f"patched: {path.name} [{tag}]")


def main() -> None:
    # 1) 新文件：批量测试器 + 文案
    shutil.copyfile(PATCH / "BatchRealdelay.kt", JAVA / "service" / "BatchRealdelay.kt")
    shutil.copyfile(PATCH / "strings_realdelay.xml", APP / "res" / "values" / "strings_realdelay.xml")
    shutil.copyfile(PATCH / "strings_realdelay_zh-rCN.xml", APP / "res" / "values-zh-rCN" / "strings_realdelay.xml")
    print("copied: BatchRealdelay.kt, strings_realdelay.xml x2")

    # 1.5) 改包名，便于和官方版共存（避免签名冲突导致安装失败）
    gradle = SRC / "V2rayNG" / "app" / "build.gradle.kts"
    gtext = gradle.read_text(encoding="utf-8")
    if 'applicationId = "com.v2ray.ang.rd"' not in gtext:
        gtext = gtext.replace(
            'applicationId = "com.v2ray.ang"',
            'applicationId = "com.v2ray.ang.rd"',
            1,
        )
        gradle.write_text(gtext, encoding="utf-8")
    print("gradle applicationId:", 'com.v2ray.ang.rd' if 'com.v2ray.ang.rd' in gradle.read_text(encoding="utf-8") else "unchanged")

    # 2) MainAction
    edit(
        JAVA / "ui" / "main" / "MainContract.kt",
        "    data object TestRealAllServers : MainAction\n",
        "    // REALDELAY\n    data object TestRealPing3Rounds : MainAction\n",
        MARK,
    )

    # 3) 菜单项
    edit(
        JAVA / "ui" / "main" / "MainImportMenu.kt",
        "    TestAllRealPing(R.string.title_real_ping_all_server),\n",
        "    // REALDELAY\n    TestRealPing3Rounds(R.string.title_real_ping_3rounds),\n",
        MARK,
    )

    # 4) 菜单点击 -> action
    edit(
        JAVA / "ui" / "main" / "MainScreen.kt",
        "                            MainMoreMenuAction.TestAllRealPing -> onAction(MainAction.TestRealAllServers)\n",
        "                            // REALDELAY\n                            MainMoreMenuAction.TestRealPing3Rounds -> onAction(MainAction.TestRealPing3Rounds)\n",
        MARK,
    )

    # 5) ViewModel：分支 + 实现 + import
    edit(
        JAVA / "ui" / "main" / "MainViewModel.kt",
        "            MainAction.TestRealAllServers -> testAllRealPing()\n",
        "            // REALDELAY\n            MainAction.TestRealPing3Rounds -> realdelay3Rounds()\n",
        MARK,
    )
    edit(
        JAVA / "ui" / "main" / "MainViewModel.kt",
        "import com.v2ray.ang.ui.base.BaseViewModel\n",
        "import com.v2ray.ang.handler.SettingsManager\nimport com.v2ray.ang.service.BatchRealdelay\n",
        "import com.v2ray.ang.service.BatchRealdelay",
    )
    impl = '''    // REALDELAY: 真延迟三连测 + CSV
    fun realdelay3Rounds() {
        cancelAllPing()
        val servers = currentServers()
        if (servers.isEmpty()) return
        val targets = servers.map {
            BatchRealdelay.Target(
                guid = it.guid,
                server = it.profile.server.orEmpty(),
                port = it.profile.serverPort.orEmpty(),
                remarks = it.profile.remarks,
            )
        }
        _uiState.update { it.copy(isTesting = true, status = MainStatus.Testing) }
        bulkTestJob = viewModelScope.launch {
            val summary = withContext(ioDispatcher) {
                BatchRealdelay.run(
                    context = app,
                    targets = targets,
                    rounds = 3,
                    concurrency = SettingsManager.getRealPingConcurrency().coerceIn(4, 8),
                )
            }
            toast(summary)
            resetTestStatus()
            val groupIds = _uiState.value.groups.map { it.id }
            withContext(ioDispatcher) {
                cacheMutex.withLock { groupDataCache.clear() }
                reloadAllGroups(groupIds)
            }
        }
    }

'''
    edit(
        JAVA / "ui" / "main" / "MainViewModel.kt",
        "    private fun onTestsFinished(requestId: String) {\n",
        impl,
        "fun realdelay3Rounds()",
    )

    print("apply done")


if __name__ == "__main__":
    main()
