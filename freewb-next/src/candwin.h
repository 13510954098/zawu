#pragma once

#include <windows.h>
#include <string>
#include <vector>

class CandWindow
{
public:
    static CandWindow& Instance();
    void Show(const std::vector<std::wstring>& cands, size_t start, size_t count, POINT anchor);
    void Hide();

private:
    CandWindow() = default;
    static LRESULT CALLBACK WndProc(HWND hwnd, UINT msg, WPARAM wp, LPARAM lp);
    void EnsureWindow();

    HWND _hwnd = nullptr;
    HFONT _font = nullptr;
    std::wstring _text;
};
