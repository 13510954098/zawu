#pragma once

#include <string>
#include <vector>
#include <map>

class WubiDict
{
public:
    bool LoadFromFile(const std::wstring& path);
    bool Loaded() const { return !_map.empty(); }
    // 按编码前缀查询候选：完全匹配优先，其次短码在前，去重，最多 limit 条
    void Query(const std::wstring& code, std::vector<std::wstring>& out, size_t limit = 100) const;

private:
    std::map<std::wstring, std::vector<std::wstring>> _map;
};

const WubiDict& GetWubiDict();
