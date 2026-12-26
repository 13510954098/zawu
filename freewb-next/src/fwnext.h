#pragma once

#include <windows.h>
#include <msctf.h>
#include <string>
#include <vector>

// {8F1B3E92-4C3A-4D7E-9B21-7C3E9D0A5B61}
static const CLSID CLSID_FreewbNext =
    {0x8f1b3e92, 0x4c3a, 0x4d7e, {0x9b, 0x21, 0x7c, 0x3e, 0x9d, 0x0a, 0x5b, 0x61}};

// {5E2E3B71-6B8D-4C2A-8E31-0F2B7AA9C123}
static const GUID GUID_FreewbNextProfile =
    {0x5e2e3b71, 0x6b8d, 0x4c2a, {0x8e, 0x31, 0x0f, 0x2b, 0x7a, 0xa9, 0xc1, 0x23}};

extern HINSTANCE g_hInst;

std::wstring GetModuleDir();

#ifndef TF_INVALID_COOKIE
#define TF_INVALID_COOKIE 0xFFFFFFFF
#endif
#ifndef TF_ES_SYNC
#define TF_ES_SYNC 0x1
#endif
#ifndef TF_ES_READWRITE
#define TF_ES_READWRITE 0x8
#endif
