const fs = require('fs');
const WebSocket = require('ws');

async function getJson(url) { const r = await fetch(url); return r.json(); }

function rpc(wsUrl, calls, timeoutMs) {
  return new Promise((resolve) => {
    const ws = new WebSocket(wsUrl, { perMessageDeflate: false });
    const results = {};
    let next = 0, done = false, timer = null;
    const finish = () => { if (done) return; done = true; clearTimeout(timer); try { ws.close(); } catch (e) {} resolve(results); };
    const sendNext = () => {
      if (next >= calls.length) { finish(); return; }
      const c = calls[next];
      const id = next + 1;
      ws.send(JSON.stringify({ id, method: c.method, params: c.params || {} }));
    };
    ws.on('open', sendNext);
    ws.on('message', (m) => { try { const j = JSON.parse(m); if (j.id && calls[j.id - 1]) { results[calls[j.id - 1].key] = j.result !== undefined ? j.result : j.error; next++; sendNext(); } } catch (e) {} });
    ws.on('error', (e) => { results.__error = String(e); finish(); });
    timer = setTimeout(finish, timeoutMs || 30000);
  });
}

function evalOn(wsUrl, expr, id) {
  return new Promise((resolve) => {
    const ws = new WebSocket(wsUrl, { perMessageDeflate: false });
    let done = false;
    const finish = (v) => { if (done) return; done = true; try { ws.close(); } catch (e) {} resolve(v); };
    ws.on('open', () => { ws.send(JSON.stringify({ id: 1, method: 'Runtime.evaluate', params: { expression: expr, returnByValue: true, awaitPromise: true } })); });
    ws.on('message', (m) => { try { const j = JSON.parse(m); if (j.id === 1) finish(j); } catch (e) {} });
    ws.on('error', (e) => finish({ error: String(e) }));
    setTimeout(() => finish({ error: 'timeout' }), 15000);
  });
}

function shotOn(wsUrl) {
  return new Promise((resolve) => {
    const ws = new WebSocket(wsUrl, { perMessageDeflate: false });
    let done = false;
    const finish = (v) => { if (done) return; done = true; try { ws.close(); } catch (e) {} resolve(v); };
    ws.on('open', () => {
      ws.send(JSON.stringify({ id: 1, method: 'Page.enable' }));
      ws.send(JSON.stringify({ id: 2, method: 'Page.captureScreenshot', params: { format: 'png' } }));
    });
    ws.on('message', (m) => { try { const j = JSON.parse(m); if (j.id === 2 && j.result && j.result.data) finish(j.result.data); } catch (e) {} });
    ws.on('error', () => finish(null));
    setTimeout(() => finish(null), 20000);
  });
}

const SCRIPT = `(function(){
  var o = {};
  function attempt(k, fn){ try { o[k] = fn(); } catch(e){ o[k] = '__ERR__ ' + String(e); } }
  attempt('href', function(){ return location.href; });
  attempt('origin', function(){ return location.origin; });
  attempt('title', function(){ return document.title; });
  attempt('ua', function(){ return navigator.userAgent; });
  attempt('langs', function(){ return navigator.languages; });
  attempt('platform', function(){ return navigator.platform; });
  attempt('uaData', function(){ return navigator.userAgentData ? {brands: navigator.userAgentData.brands, mobile: navigator.userAgentData.mobile, platform: navigator.userAgentData.platform} : null; });
  attempt('hw', function(){ return {hardwareConcurrency: navigator.hardwareConcurrency, deviceMemory: navigator.deviceMemory, webdriver: navigator.webdriver, onLine: navigator.onLine}; });
  attempt('winKeyCount', function(){ return Object.keys(window).length; });
  attempt('winKeys', function(){ return Object.keys(window); });
  attempt('neotix', function(){ return { type: typeof window.neotix, keys: window.neotix ? Object.keys(window.neotix) : null }; });
  attempt('aha_api', function(){ return { type: typeof window._aha_api, keys: window._aha_api ? Object.keys(window._aha_api) : null }; });
  attempt('saman', function(){ return { type: typeof window.saman, keys: window.saman ? Object.keys(window.saman).slice(0,200) : null }; });
  attempt('JSBridge', function(){ return { type: typeof window.JSBridge, keys: window.JSBridge ? Object.keys(window.JSBridge).slice(0,200) : null }; });
  attempt('Native2JSBridge', function(){ return { type: typeof window.Native2JSBridge, keys: window.Native2JSBridge ? Object.keys(window.Native2JSBridge).slice(0,200) : null }; });
  attempt('ToutiaoJSBridge', function(){ return { type: typeof window.ToutiaoJSBridge, keys: window.ToutiaoJSBridge ? Object.keys(window.ToutiaoJSBridge).slice(0,200) : null }; });
  attempt('native_extensions', function(){ return window.__neotix_native_extensions__; });
  attempt('bridgeLikeKeys', function(){ return Object.keys(window).filter(function(k){ return /neotix|saman|doubao|aha|bridge|native|webview|electron|ipc|samantha|toutiao/i.test(k); }); });
  attempt('process', function(){ return (typeof process !== 'undefined' && process) ? { type: process.type, versions: process.versions } : null; });
  attempt('require', function(){ return typeof require + '/' + typeof module + '/' + typeof global; });
  attempt('localStorage', function(){ var ks = Object.keys(localStorage); var sample = {}; ks.slice(0,120).forEach(function(k){ sample[k] = String(localStorage.getItem(k)).slice(0,1000); }); return { keys: ks, sample: sample }; });
  attempt('sessionStorage', function(){ var ks = Object.keys(sessionStorage); var sample = {}; ks.slice(0,80).forEach(function(k){ sample[k] = String(sessionStorage.getItem(k)).slice(0,500); }); return { keys: ks, sample: sample }; });
  attempt('cookie', function(){ return document.cookie; });
  attempt('scripts', function(){ return Array.prototype.slice.call(document.scripts,0,40).map(function(s){return s.src || ('inline:'+ (s.textContent||'').length)}); });
  attempt('frames', function(){ return window.frames.length; });
  attempt('resources', function(){ var es = performance.getEntriesByType('resource'); return { count: es.length, items: es.slice(0,300).map(function(e){ return { name: e.name.slice(0,240), type: e.initiatorType, dur: Math.round(e.duration), size: e.transferSize }; }) }; });
  return JSON.stringify(o);
})()`;

(async () => {
  const out = { ts: new Date().toISOString() };
  let version = null;
  try { version = await getJson('http://127.0.0.1:9222/json/version'); out.version = version; } catch (e) { out.versionErr = String(e); }
  if (version && version.webSocketDebuggerUrl) {
    out.browser = await rpc(version.webSocketDebuggerUrl, [
      { key: 'version', method: 'Browser.getVersion' },
      { key: 'targets', method: 'Target.getTargets' },
      { key: 'cookies', method: 'Storage.getCookies' },
      { key: 'processInfo', method: 'SystemInfo.getProcessInfo' }
    ], 20000);
    if (out.browser && out.browser.cookies && Array.isArray(out.browser.cookies.cookies)) {
      out.cookiesSummary = out.browser.cookies.cookies.map(c => ({ name: c.name, domain: c.domain, path: c.path, secure: c.secure, httpOnly: c.httpOnly, expires: c.expires, size: (c.value||'').length, valuePrefix: String(c.value||'').slice(0,24) }));
      delete out.browser.cookies;
    }
  }
  let targets = [];
  try { targets = await getJson('http://127.0.0.1:9222/json/list'); } catch (e) { out.targetsErr = String(e); }
  out.jsonTargets = targets.map(t => ({ id: t.id, type: t.type, url: t.url, title: t.title, description: t.description, attached: t.attached }));
  out.pages = [];
  let i = 0;
  for (const t of targets) {
    i++;
    if (!['page', 'webview', 'iframe', 'service_worker', 'background_page', 'worker'].includes(t.type)) continue;
    const rec = { id: t.id, type: t.type, url: t.url, title: t.title, ws: t.webSocketDebuggerUrl };
    if (t.webSocketDebuggerUrl) {
      const r = await evalOn(t.webSocketDebuggerUrl, SCRIPT, 1);
      try { rec.eval = (r && r.result && r.result.result && typeof r.result.result.value === 'string') ? JSON.parse(r.result.result.value) : r; } catch (e) { rec.eval = r; }
      if (t.type === 'page') {
        const pic = await shotOn(t.webSocketDebuggerUrl);
        if (pic) { const fn = 'out/shot_page_' + i + '.png'; fs.writeFileSync(fn, Buffer.from(pic, 'base64')); rec.screenshot = fn; }
      }
    }
    out.pages.push(rec);
  }
  fs.writeFileSync('out/cdp_probe.json', JSON.stringify(out, null, 1));
  console.log('probe done targets=' + targets.length + ' cookies=' + (out.cookiesSummary ? out.cookiesSummary.length : -1));
})().catch((e) => { console.error(e); process.exitCode = 1; });
