// install.cpp — 新极点五笔安装器（需要管理员权限）
#include <windows.h>
#include <objbase.h>
#include <msctf.h>
#include <cstdio>
#include <cstring>
#include <cwchar>
#include <string>

static const CLSID kClsid =
    {0x8f1b3e92, 0x4c3a, 0x4d7e, {0x9b, 0x21, 0x7c, 0x3e, 0x9d, 0x0a, 0x5b, 0x61}};
static const GUID kProfile =
    {0x5e2e3b71, 0x6b8d, 0x4c2a, {0x8e, 0x31, 0x0f, 0x2b, 0x7a, 0xa9, 0xc1, 0x23}};
static const wchar_t* kClsidStr = L"{8F1B3E92-4C3A-4D7E-9B21-7C3E9D0A5B61}";
static const wchar_t* kProfileStr = L"{5E2E3B71-6B8D-4C2A-8E31-0F2B7AA9C123}";
// {71C6E74C-0F28-11D8-A82A-00065B84435C} = CLSID_ITfInputProcessorProfileMgr
static const GUID kClsidProfileMgr =
    {0x71c6e74c, 0x0f28, 0x11d8, {0xa8, 0x2a, 0x00, 0x06, 0x5b, 0x84, 0x43, 0x5c}};

static bool SetStr(HKEY root, const std::wstring& sub, const wchar_t* name, const std::wstring& val)
{
    HKEY k = nullptr;
    LONG r = RegCreateKeyExW(root, sub.c_str(), 0, nullptr, 0,
                             KEY_WRITE | KEY_SET_VALUE, nullptr, &k, nullptr);
    if (r != ERROR_SUCCESS) return false;
    r = RegSetValueExW(k, name, 0, REG_SZ, (const BYTE*)val.c_str(),
                       (DWORD)((val.size() + 1) * sizeof(wchar_t)));
    RegCloseKey(k);
    return r == ERROR_SUCCESS;
}

static bool SetDword(HKEY root, const std::wstring& sub, const wchar_t* name, DWORD v)
{
    HKEY k = nullptr;
    LONG r = RegCreateKeyExW(root, sub.c_str(), 0, nullptr, 0,
                             KEY_WRITE | KEY_SET_VALUE, nullptr, &k, nullptr);
    if (r != ERROR_SUCCESS) return false;
    r = RegSetValueExW(k, name, 0, REG_DWORD, (const BYTE*)&v, sizeof(v));
    RegCloseKey(k);
    return r == ERROR_SUCCESS;
}

static std::wstring ExeDir()
{
    wchar_t buf[MAX_PATH];
    DWORD n = GetModuleFileNameW(nullptr, buf, MAX_PATH);
    std::wstring s(buf, n);
    size_t p = s.find_last_of(L"\\/");
    return p == std::wstring::npos ? L"." : s.substr(0, p);
}

static std::wstring DestDir()
{
    wchar_t pf[MAX_PATH] = L"";
    DWORD n = GetEnvironmentVariableW(L"ProgramW6432", pf, MAX_PATH);
    if (n == 0) n = GetEnvironmentVariableW(L"ProgramFiles", pf, MAX_PATH);
    std::wstring base = n ? std::wstring(pf) : std::wstring(L"C:\\Program Files");
    return base + L"\\FreewbNext";
}

static void RegisterTip()
{
    ITfInputProcessorProfileMgr* mgr = nullptr;
    HRESULT hr = CoCreateInstance(kClsidProfileMgr, nullptr, CLSCTX_INPROC_SERVER,
                                  IID_ITfInputProcessorProfileMgr, (void**)&mgr);
    if (SUCCEEDED(hr) && mgr)
    {
        const wchar_t* desc = L"新极点五笔";
        hr = mgr->RegisterProfile(kClsid, 0x0804, kProfile,
                                  desc, (ULONG)wcslen(desc),
                                  nullptr, 0, 0,
                                  nullptr, 0, TRUE, 0);
        wprintf(L"[i] RegisterProfile hr=0x%08X\n", (unsigned)hr);
        mgr->Release();
    }
    else
    {
        wprintf(L"[i] 创建 ProfileMgr 失败 hr=0x%08X\n", (unsigned)hr);
    }

    ITfCategoryMgr* cat = nullptr;
    hr = CoCreateInstance(CLSID_TF_CategoryMgr, nullptr, CLSCTX_INPROC_SERVER,
                          IID_ITfCategoryMgr, (void**)&cat);
    if (SUCCEEDED(hr) && cat)
    {
        HRESULT h1 = cat->RegisterCategory(kClsid, GUID_TFCAT_TIP_KEYBOARD, kClsid);
        wprintf(L"[i] RegisterCategory(KEYBOARD) hr=0x%08X\n", (unsigned)h1);
        cat->RegisterCategory(kClsid, GUID_TFCAT_TIPCAP_INPUTMODECOMPARTMENT, kClsid);
        cat->RegisterCategory(kClsid, GUID_TFCAT_TIPCAP_UIELEMENTENABLED, kClsid);
        cat->RegisterCategory(kClsid, GUID_TFCAT_TIPCAP_SECUREMODE, kClsid);
        cat->RegisterCategory(kClsid, GUID_TFCAT_TIPCAP_COMLESS, kClsid);
        cat->Release();
    }
    else
    {
        wprintf(L"[i] 创建 CategoryMgr 失败 hr=0x%08X\n", (unsigned)hr);
    }
}

static int DoInstall()
{
    std::wstring srcDir = ExeDir();
    std::wstring srcDll = srcDir + L"\\FreewbNext.dll";
    std::wstring srcTsv = srcDir + L"\\freewb86.tsv";
    if (GetFileAttributesW(srcDll.c_str()) == INVALID_FILE_ATTRIBUTES)
    {
        wprintf(L"[x] 找不到 %s\n", srcDll.c_str());
        return 2;
    }

    std::wstring dstDir = DestDir();
    CreateDirectoryW(dstDir.c_str(), nullptr);
    std::wstring dstDll = dstDir + L"\\FreewbNext.dll";
    std::wstring dstTsv = dstDir + L"\\freewb86.tsv";

    if (!CopyFileW(srcDll.c_str(), dstDll.c_str(), FALSE))
    {
        wprintf(L"[x] 复制 DLL 失败: %lu（是否以管理员身份运行？）\n", GetLastError());
        return 3;
    }
    if (!CopyFileW(srcTsv.c_str(), dstTsv.c_str(), FALSE))
        wprintf(L"[!] 复制词库失败: %lu\n", GetLastError());

    std::wstring clsidKey = std::wstring(L"SOFTWARE\\Classes\\CLSID\\") + kClsidStr;
    if (!SetStr(HKEY_LOCAL_MACHINE, clsidKey, nullptr, L"新极点五笔 Text Service"))
    {
        wprintf(L"[x] 写 CLSID 注册表失败: %lu（是否以管理员身份运行？）\n", GetLastError());
        return 4;
    }
    SetStr(HKEY_LOCAL_MACHINE, clsidKey + L"\\InprocServer32", nullptr, dstDll);
    SetStr(HKEY_LOCAL_MACHINE, clsidKey + L"\\InprocServer32", L"ThreadingModel", L"Apartment");

    std::wstring tipKey = std::wstring(L"SOFTWARE\\Microsoft\\CTF\\TIP\\") + kClsidStr;
    SetStr(HKEY_LOCAL_MACHINE, tipKey, nullptr, L"新极点五笔");
    std::wstring langKey = tipKey + L"\\LanguageProfile\\0x00000804\\" + kProfileStr;
    SetStr(HKEY_LOCAL_MACHINE, langKey, L"Description", L"新极点五笔");
    SetDword(HKEY_LOCAL_MACHINE, langKey, L"Enable", 1);

    wprintf(L"[ok] 已安装到 %s\n", dstDir.c_str());
    wprintf(L"[ok] CLSID  : %s\n", kClsidStr);
    wprintf(L"[ok] Profile: %s\n", kProfileStr);
    wprintf(L"提示: 若输入法列表里没立刻出现，注销/重启一次；或到 设置->语言->中文 里添加“新极点五笔”。\n");
    return 0;
}

static int DoUninstall()
{
    std::wstring clsidKey = std::wstring(L"SOFTWARE\\Classes\\CLSID\\") + kClsidStr;
    std::wstring tipKey = std::wstring(L"SOFTWARE\\Microsoft\\CTF\\TIP\\") + kClsidStr;
    RegDeleteTreeW(HKEY_LOCAL_MACHINE, clsidKey.c_str());
    RegDeleteTreeW(HKEY_LOCAL_MACHINE, tipKey.c_str());
    std::wstring dstDir = DestDir();
    DeleteFileW((dstDir + L"\\FreewbNext.dll").c_str());
    DeleteFileW((dstDir + L"\\freewb86.tsv").c_str());
    RemoveDirectoryW(dstDir.c_str());
    wprintf(L"[ok] 已卸载（注册表项与文件已清理）\n");
    return 0;
}

int wmain(int argc, wchar_t** argv)
{
    bool uninstall = (argc > 1 && _wcsicmp(argv[1], L"uninstall") == 0);
    CoInitializeEx(nullptr, COINIT_APARTMENTTHREADED);
    int rc;
    if (uninstall)
    {
        rc = DoUninstall();
    }
    else
    {
        rc = DoInstall();
        if (rc == 0) RegisterTip();
    }
    CoUninitialize();
    return rc;
}
