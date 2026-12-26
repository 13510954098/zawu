#include "textservice.h"
#include "dict.h"
#include "candwin.h"
#include <new>
#include <algorithm>
#include <functional>
#include <cwctype>

static const size_t kPageSize = 5;
static const size_t kMaxCodeLen = 4;

// ------------------------- 同步编辑会话 -------------------------
class CEditSession : public ITfEditSession
{
public:
    explicit CEditSession(std::function<void(TfEditCookie)> fn)
        : _cRef(1), _fn(std::move(fn)) {}

    STDMETHODIMP QueryInterface(REFIID riid, void** ppv) override
    {
        if (!ppv) return E_POINTER;
        if (IsEqualIID(riid, IID_IUnknown) || IsEqualIID(riid, IID_ITfEditSession))
        {
            *ppv = static_cast<ITfEditSession*>(this);
            AddRef();
            return S_OK;
        }
        *ppv = nullptr;
        return E_NOINTERFACE;
    }
    STDMETHODIMP_(ULONG) AddRef() override { return (ULONG)InterlockedIncrement(&_cRef); }
    STDMETHODIMP_(ULONG) Release() override
    {
        LONG c = InterlockedDecrement(&_cRef);
        if (c == 0) delete this;
        return (ULONG)c;
    }
    STDMETHODIMP DoEditSession(TfEditCookie ec) override
    {
        if (_fn) _fn(ec);
        return S_OK;
    }

private:
    LONG _cRef;
    std::function<void(TfEditCookie)> _fn;
};

static void RunEdit(ITfContext* ctx, TfClientId tid, std::function<void(TfEditCookie)> fn)
{
    if (!ctx) return;
    CEditSession* ses = new (std::nothrow) CEditSession(std::move(fn));
    if (!ses) return;
    HRESULT hr = S_OK;
    ctx->RequestEditSession(tid, ses, TF_ES_SYNC | TF_ES_READWRITE, &hr);
    ses->Release();
}

// ------------------------- CTextService -------------------------
CTextService::CTextService()
    : _cRef(1), _pThreadMgr(nullptr), _pSource(nullptr), _tid(0), _dwSinkCookie(TF_INVALID_COOKIE),
      _pKeystrokeMgr(nullptr), _pContext(nullptr), _pComposition(nullptr),
      _page(0), _english(false)
{
    _anchor.x = 0;
    _anchor.y = 0;
}

CTextService::~CTextService() {}

STDMETHODIMP CTextService::QueryInterface(REFIID riid, void** ppv)
{
    if (!ppv) return E_POINTER;
    if (IsEqualIID(riid, IID_IUnknown) ||
        IsEqualIID(riid, IID_ITfTextInputProcessor) ||
        IsEqualIID(riid, IID_ITfTextInputProcessorEx))
    {
        *ppv = static_cast<ITfTextInputProcessorEx*>(this);
    }
    else if (IsEqualIID(riid, IID_ITfThreadMgrEventSink))
    {
        *ppv = static_cast<ITfThreadMgrEventSink*>(this);
    }
    else if (IsEqualIID(riid, IID_ITfKeyEventSink))
    {
        *ppv = static_cast<ITfKeyEventSink*>(this);
    }
    else if (IsEqualIID(riid, IID_ITfCompositionSink))
    {
        *ppv = static_cast<ITfCompositionSink*>(this);
    }
    else
    {
        *ppv = nullptr;
        return E_NOINTERFACE;
    }
    AddRef();
    return S_OK;
}

STDMETHODIMP_(ULONG) CTextService::AddRef()
{
    return (ULONG)InterlockedIncrement(&_cRef);
}

STDMETHODIMP_(ULONG) CTextService::Release()
{
    LONG c = InterlockedDecrement(&_cRef);
    if (c == 0) delete this;
    return (ULONG)c;
}

STDMETHODIMP CTextService::Activate(ITfThreadMgr* ptim, TfClientId tid)
{
    return ActivateEx(ptim, tid, 0);
}

STDMETHODIMP CTextService::ActivateEx(ITfThreadMgr* ptim, TfClientId tid, DWORD)
{
    if (!ptim) return E_INVALIDARG;
    _pThreadMgr = ptim;
    _pThreadMgr->AddRef();
    _tid = tid;

    HRESULT hr = _pThreadMgr->QueryInterface(IID_PPV_ARGS(&_pSource));
    if (SUCCEEDED(hr) && _pSource)
    {
        hr = _pSource->AdviseSink(IID_ITfThreadMgrEventSink,
                                  static_cast<ITfThreadMgrEventSink*>(this),
                                  &_dwSinkCookie);
        if (FAILED(hr)) _dwSinkCookie = TF_INVALID_COOKIE;
    }

    if (SUCCEEDED(_pThreadMgr->QueryInterface(IID_PPV_ARGS(&_pKeystrokeMgr))) && _pKeystrokeMgr)
    {
        _pKeystrokeMgr->AdviseKeyEventSink(tid, static_cast<ITfKeyEventSink*>(this), TRUE);
    }
    return S_OK;
}

STDMETHODIMP CTextService::Deactivate()
{
    _ResetState();
    if (_pKeystrokeMgr)
    {
        _pKeystrokeMgr->UnadviseKeyEventSink(_tid);
        _pKeystrokeMgr->Release();
        _pKeystrokeMgr = nullptr;
    }
    if (_pSource)
    {
        if (_dwSinkCookie != TF_INVALID_COOKIE)
        {
            _pSource->UnadviseSink(_dwSinkCookie);
            _dwSinkCookie = TF_INVALID_COOKIE;
        }
        _pSource->Release();
        _pSource = nullptr;
    }
    if (_pThreadMgr)
    {
        _pThreadMgr->Release();
        _pThreadMgr = nullptr;
    }
    if (_pContext)
    {
        _pContext->Release();
        _pContext = nullptr;
    }
    return S_OK;
}

void CTextService::_ResetState()
{
    _code.clear();
    _cands.clear();
    _page = 0;
    CandWindow::Instance().Hide();
    if (_pComposition)
    {
        _pComposition->Release();
        _pComposition = nullptr;
    }
}

void CTextService::_SetContext(ITfContext* pic)
{
    if (pic == _pContext) return;
    if (_pContext) _pContext->Release();
    _pContext = pic;
    if (_pContext) _pContext->AddRef();
}

STDMETHODIMP CTextService::OnSetFocus(ITfDocumentMgr* pdimFocus, ITfDocumentMgr*)
{
    if (_pComposition || !_code.empty() || !_cands.empty())
    {
        _code.clear();
        _cands.clear();
        _page = 0;
        CandWindow::Instance().Hide();
        _pComposition = nullptr;
    }
    ITfContext* ctx = nullptr;
    if (pdimFocus && SUCCEEDED(pdimFocus->GetTop(&ctx)) && ctx)
    {
        _SetContext(ctx);
        ctx->Release();
    }
    return S_OK;
}

STDMETHODIMP CTextService::OnSetFocus(BOOL)
{
    return S_OK;
}

bool CTextService::_KeyIsOurs(WPARAM wParam) const
{
    if (_english) return wParam == VK_RSHIFT;

    if (wParam >= 'A' && wParam <= 'Z')
        return _code.size() < kMaxCodeLen;

    if (wParam == VK_RSHIFT)
        return true;

    if (!_code.empty())
    {
        if (wParam == VK_SPACE || wParam == VK_BACK || wParam == VK_RETURN || wParam == VK_ESCAPE)
            return true;
        if (wParam >= '1' && wParam <= '9')
            return true;
        if (wParam == VK_OEM_1 || wParam == VK_OEM_7 || wParam == VK_OEM_PLUS || wParam == VK_OEM_MINUS)
            return true;
    }
    return false;
}

STDMETHODIMP CTextService::OnTestKeyDown(ITfContext*, WPARAM wParam, LPARAM, BOOL* pfEaten)
{
    if (!pfEaten) return E_POINTER;
    *pfEaten = _KeyIsOurs(wParam) ? TRUE : FALSE;
    return S_OK;
}

void CTextService::_RefreshCandidates()
{
    _cands.clear();
    _page = 0;
    GetWubiDict().Query(_code, _cands, 100);
}

STDMETHODIMP CTextService::OnKeyDown(ITfContext* pic, WPARAM wParam, LPARAM, BOOL* pfEaten)
{
    if (!pfEaten) return E_POINTER;
    *pfEaten = FALSE;
    _SetContext(pic);

    if (_english)
    {
        if (wParam == VK_RSHIFT)
        {
            _english = false;
            *pfEaten = TRUE;
        }
        return S_OK;
    }

    if (wParam == VK_RSHIFT)
    {
        if (!_code.empty())
        {
            if (!_cands.empty()) _SelectCandidate(0);
            else _CancelAll();
        }
        _english = true;
        *pfEaten = TRUE;
        return S_OK;
    }

    if (wParam >= 'A' && wParam <= 'Z')
    {
        if (_code.size() < kMaxCodeLen)
        {
            _code.push_back((wchar_t)towlower((wint_t)wParam));
            _RefreshCandidates();
            _UpdateComposition();
            if (_code.size() >= 2 && _cands.size() == 1)
            {
                _SelectCandidate(0);
            }
            else
            {
                _ShowWindowAtCaret();
            }
            *pfEaten = TRUE;
        }
        return S_OK;
    }

    if (_code.empty()) return S_OK;

    if (wParam >= '1' && wParam <= '9')
    {
        _SelectCandidate((size_t)(wParam - '1'));
        *pfEaten = TRUE;
        return S_OK;
    }

    switch (wParam)
    {
    case VK_SPACE:
        _SelectCandidate(0);
        *pfEaten = TRUE;
        return S_OK;

    case VK_OEM_1:   // ; 第二重码
        _SelectCandidate(1);
        *pfEaten = TRUE;
        return S_OK;

    case VK_OEM_7:   // ' 第三重码
        _SelectCandidate(2);
        *pfEaten = TRUE;
        return S_OK;

    case VK_OEM_PLUS:   // = 下一页
    {
        size_t pages = (_cands.size() + kPageSize - 1) / kPageSize;
        if (_page + 1 < pages)
        {
            _page++;
            _ShowWindowAtCaret();
        }
        *pfEaten = TRUE;
        return S_OK;
    }

    case VK_OEM_MINUS:   // - 上一页
    {
        if (_page > 0)
        {
            _page--;
            _ShowWindowAtCaret();
        }
        *pfEaten = TRUE;
        return S_OK;
    }

    case VK_BACK:
        _code.pop_back();
        if (_code.empty())
        {
            _CancelAll();
        }
        else
        {
            _RefreshCandidates();
            _UpdateComposition();
            _ShowWindowAtCaret();
        }
        *pfEaten = TRUE;
        return S_OK;

    case VK_RETURN:
    case VK_ESCAPE:
        _CancelAll();
        *pfEaten = TRUE;
        return S_OK;
    }
    return S_OK;
}

void CTextService::_UpdateComposition()
{
    ITfContext* ctx = _pContext;
    if (!ctx) return;
    std::wstring code = _code;
    CTextService* self = this;

    RunEdit(ctx, _tid, [self, code](TfEditCookie ec) {
        if (!self->_pComposition)
        {
            ITfContextComposition* cc = nullptr;
            if (SUCCEEDED(self->_pContext->QueryInterface(IID_PPV_ARGS(&cc))) && cc)
            {
                TF_SELECTION sel = {};
                ULONG fetched = 0;
                if (SUCCEEDED(self->_pContext->GetSelection(ec, TF_DEFAULT_SELECTION, 1, &sel, &fetched)) &&
                    fetched > 0 && sel.range)
                {
                    ITfComposition* comp = nullptr;
                    self->AddRef(); // StartComposition 的 sink 引用，组合终止时由 TSF 释放
                    HRESULT hr = cc->StartComposition(ec, sel.range,
                                                      static_cast<ITfCompositionSink*>(self), &comp);
                    if (SUCCEEDED(hr) && comp)
                        self->_pComposition = comp;
                    else
                        self->Release();
                }
                if (sel.range) sel.range->Release();
                cc->Release();
            }
        }
        if (self->_pComposition)
        {
            ITfRange* range = nullptr;
            if (SUCCEEDED(self->_pComposition->GetRange(&range)) && range)
            {
                range->SetText(ec, 0, code.c_str(), (LONG)code.size());
                range->Release();
            }
        }
    });
}

void CTextService::_SelectCandidate(size_t n)
{
    size_t idx = _page * kPageSize + n;
    if (idx >= _cands.size()) return;

    std::wstring text = _cands[idx];
    _code.clear();
    _cands.clear();
    _page = 0;
    CandWindow::Instance().Hide();

    ITfContext* ctx = _pContext;
    if (!ctx) return;
    CTextService* self = this;

    RunEdit(ctx, _tid, [self, text](TfEditCookie ec) {
        if (!self->_pComposition) return;
        ITfRange* range = nullptr;
        if (SUCCEEDED(self->_pComposition->GetRange(&range)) && range)
        {
            range->SetText(ec, 0, text.c_str(), (LONG)text.size());
            range->Release();
        }
        ITfComposition* comp = self->_pComposition;
        self->_pComposition = nullptr;
        comp->EndComposition(ec);
        comp->Release();
    });
}

void CTextService::_CancelAll()
{
    _code.clear();
    _cands.clear();
    _page = 0;
    CandWindow::Instance().Hide();

    ITfContext* ctx = _pContext;
    if (!ctx) return;
    CTextService* self = this;

    RunEdit(ctx, _tid, [self](TfEditCookie ec) {
        if (!self->_pComposition) return;
        ITfRange* range = nullptr;
        if (SUCCEEDED(self->_pComposition->GetRange(&range)) && range)
        {
            range->SetText(ec, 0, L"", 0);
            range->Release();
        }
        ITfComposition* comp = self->_pComposition;
        self->_pComposition = nullptr;
        comp->EndComposition(ec);
        comp->Release();
    });
}

void CTextService::_ShowWindowAtCaret()
{
    if (_cands.empty())
    {
        CandWindow::Instance().Hide();
        return;
    }
    RECT rc = {0, 0, 0, 0};
    ITfContext* ctx = _pContext;
    if (ctx)
    {
        RECT* prc = &rc;
        CTextService* self = this;
        RunEdit(ctx, _tid, [self, prc](TfEditCookie ec) {
            ITfContextView* view = nullptr;
            if (SUCCEEDED(self->_pContext->GetActiveView(&view)) && view)
            {
                if (self->_pComposition)
                {
                    ITfRange* r = nullptr;
                    if (SUCCEEDED(self->_pComposition->GetRange(&r)) && r)
                    {
                        BOOL clipped = FALSE;
                        view->GetTextExt(ec, r, prc, &clipped);
                        r->Release();
                    }
                }
                view->Release();
            }
        });
    }
    POINT pt;
    if (rc.right > rc.left || rc.bottom > rc.top)
    {
        pt.x = rc.left;
        pt.y = rc.bottom + 2;
    }
    else
    {
        GetCursorPos(&pt);
        pt.y += 20;
    }
    _anchor = pt;
    CandWindow::Instance().Show(_cands, _page * kPageSize, kPageSize, pt);
}

STDMETHODIMP CTextService::OnCompositionTerminated(TfEditCookie, ITfComposition* pComposition)
{
    if (_pComposition == pComposition)
    {
        _pComposition = nullptr;
        pComposition->Release();
    }
    _code.clear();
    _cands.clear();
    _page = 0;
    CandWindow::Instance().Hide();
    return S_OK;
}
