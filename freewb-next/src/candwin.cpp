#include "candwin.h"
#include "fwnext.h"
#include <cstdio>
#include <algorithm>

static const wchar_t* kCandClass = L"FreewbNextCandWnd";

CandWindow& CandWindow::Instance()
{
    static CandWindow inst;
    return inst;
}

void CandWindow::EnsureWindow()
{
    WNDCLASSEXW wc = {};
    if (!GetClassInfoExW(g_hInst, kCandClass, &wc))
    {
        wc.cbSize = sizeof(wc);
        wc.lpfnWndProc = WndProc;
        wc.hInstance = g_hInst;
        wc.hCursor = LoadCursorW(nullptr, IDC_ARROW);
        wc.lpszClassName = kCandClass;
        RegisterClassExW(&wc);
    }
    if (!_font)
    {
        _font = CreateFontW(-20, 0, 0, 0, FW_NORMAL, FALSE, FALSE, FALSE,
                            DEFAULT_CHARSET, OUT_DEFAULT_PRECIS, CLIP_DEFAULT_PRECIS,
                            CLEARTYPE_QUALITY, DEFAULT_PITCH | FF_SWISS,
                            L"Microsoft YaHei");
    }
    if (!_hwnd)
    {
        _hwnd = CreateWindowExW(WS_EX_TOPMOST | WS_EX_TOOLWINDOW | WS_EX_NOACTIVATE,
                                kCandClass, L"", WS_POPUP, 0, 0, 10, 10,
                                nullptr, nullptr, g_hInst, nullptr);
    }
}

void CandWindow::Show(const std::vector<std::wstring>& cands, size_t start, size_t count, POINT anchor)
{
    EnsureWindow();
    if (!_hwnd) return;

    _text.clear();
    wchar_t buf[16];
    size_t end = (std::min)(cands.size(), start + count);
    for (size_t i = start; i < end; ++i)
    {
        if (i != start) _text += L"   ";
        swprintf_s(buf, L"%u.", (unsigned)(i - start + 1));
        _text += buf;
        _text += cands[i];
    }
    if (_text.empty())
    {
        Hide();
        return;
    }

    SIZE sz = {};
    HDC hdc = GetDC(_hwnd);
    HGDIOBJ old = SelectObject(hdc, _font);
    GetTextExtentPoint32W(hdc, _text.c_str(), (int)_text.size(), &sz);
    SelectObject(hdc, old);
    ReleaseDC(_hwnd, hdc);

    int w = sz.cx + 24;
    int h = sz.cy + 16;
    SetWindowPos(_hwnd, HWND_TOPMOST, anchor.x, anchor.y, w, h,
                 SWP_NOACTIVATE | SWP_SHOWWINDOW);
    InvalidateRect(_hwnd, nullptr, TRUE);
    UpdateWindow(_hwnd);
}

void CandWindow::Hide()
{
    if (_hwnd) ShowWindow(_hwnd, SW_HIDE);
}

LRESULT CALLBACK CandWindow::WndProc(HWND hwnd, UINT msg, WPARAM wp, LPARAM lp)
{
    CandWindow& self = Instance();
    switch (msg)
    {
    case WM_PAINT:
    {
        PAINTSTRUCT ps;
        HDC hdc = BeginPaint(hwnd, &ps);
        RECT rc;
        GetClientRect(hwnd, &rc);
        HBRUSH bg = CreateSolidBrush(RGB(255, 255, 248));
        FillRect(hdc, &rc, bg);
        DeleteObject(bg);
        FrameRect(hdc, &rc, (HBRUSH)GetStockObject(GRAY_BRUSH));
        SetBkMode(hdc, TRANSPARENT);
        SetTextColor(hdc, RGB(0, 0, 0));
        HGDIOBJ old = SelectObject(hdc, self._font);
        RECT tr = rc;
        tr.left += 12;
        tr.top += 8;
        DrawTextW(hdc, self._text.c_str(), (int)self._text.size(), &tr,
                  DT_LEFT | DT_TOP | DT_SINGLELINE | DT_NOPREFIX);
        SelectObject(hdc, old);
        EndPaint(hwnd, &ps);
        return 0;
    }
    case WM_NCHITTEST:
        return HTTRANSPARENT;
    }
    return DefWindowProcW(hwnd, msg, wp, lp);
}
