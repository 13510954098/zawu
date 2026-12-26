#include "dict.h"
#include "fwnext.h"
#include <algorithm>
#include <cwctype>

static WubiDict g_dict;

const WubiDict& GetWubiDict()
{
    static bool tried = false;
    if (!tried)
    {
        tried = true;
        std::wstring path = GetModuleDir() + L"\\freewb86.tsv";
        g_dict.LoadFromFile(path);
    }
    return g_dict;
}

bool WubiDict::LoadFromFile(const std::wstring& path)
{
    HANDLE h = CreateFileW(path.c_str(), GENERIC_READ, FILE_SHARE_READ, nullptr,
                           OPEN_EXISTING, FILE_ATTRIBUTE_NORMAL, nullptr);
    if (h == INVALID_HANDLE_VALUE) return false;

    LARGE_INTEGER sz;
    if (!GetFileSizeEx(h, &sz) || sz.QuadPart <= 0 || sz.QuadPart > 64LL * 1024 * 1024)
    {
        CloseHandle(h);
        return false;
    }
    std::string data((size_t)sz.QuadPart, '\0');
    DWORD got = 0;
    ReadFile(h, &data[0], (DWORD)data.size(), &got, nullptr);
    CloseHandle(h);
    data.resize(got);

    size_t pos = 0;
    if (data.size() >= 3 && (unsigned char)data[0] == 0xEF &&
        (unsigned char)data[1] == 0xBB && (unsigned char)data[2] == 0xBF)
        pos = 3;

    while (pos < data.size())
    {
        size_t eol = data.find('\n', pos);
        if (eol == std::string::npos) eol = data.size();
        std::string line = data.substr(pos, eol - pos);
        pos = eol + 1;
        if (!line.empty() && line.back() == '\r') line.pop_back();
        if (line.empty() || line[0] == '#') continue;

        size_t tab = line.find('\t');
        if (tab == std::string::npos) continue;

        std::string codeA = line.substr(0, tab);
        std::string textA = line.substr(tab + 1);
        if (codeA.empty() || textA.empty()) continue;

        std::wstring code(codeA.begin(), codeA.end());
        for (auto& ch : code) ch = (wchar_t)towlower((wint_t)ch);

        int wn = MultiByteToWideChar(CP_UTF8, 0, textA.data(), (int)textA.size(), nullptr, 0);
        if (wn <= 0) continue;
        std::wstring text((size_t)wn, L'\0');
        MultiByteToWideChar(CP_UTF8, 0, textA.data(), (int)textA.size(), &text[0], wn);

        _map[code].push_back(text);
    }
    return !_map.empty();
}

void WubiDict::Query(const std::wstring& code, std::vector<std::wstring>& out, size_t limit) const
{
    out.clear();
    if (code.empty()) return;

    std::vector<std::pair<int, const std::wstring*>> tmp;
    auto it = _map.lower_bound(code);
    for (; it != _map.end(); ++it)
    {
        if (it->first.size() < code.size()) continue;
        if (it->first.compare(0, code.size(), code) != 0) break;
        int d = (int)(it->first.size() - code.size());
        for (const auto& t : it->second) tmp.push_back({d, &t});
    }
    std::stable_sort(tmp.begin(), tmp.end(),
                     [](const auto& a, const auto& b) { return a.first < b.first; });
    for (const auto& p : tmp)
    {
        if (out.size() >= limit) break;
        if (std::find(out.begin(), out.end(), *p.second) == out.end())
            out.push_back(*p.second);
    }
}
