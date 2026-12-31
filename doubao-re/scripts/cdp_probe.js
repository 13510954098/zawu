const fs = require('fs');
const WebSocket = require('ws');

async function getJson(url) { const r = await fetch(url); return r.json(); }

function evalOn(wsUrl, expr, id) {
  return new Promise((resolve) => {
    const ws = new WebSocket(wsUrl, { perMessageDeflate: false });
    let done = false;
    const finish = (v) => { if (done) return; done = true; try { ws.close(); } catch (e) {} resolve(v); };
    ws.on('open', () => { ws.send(JSON.stringify({ id: id || 1, method: 'Runtime.evaluate', params: { expression: expr, returnByValue: true, awaitPromise: true } })); });
    ws.on('message', (m) => { try { const j = JSON.parse(m); if (j.id === (id || 1)) finish(j); } catch (e) {} });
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
  try {
    o.href = location.href; o.origin = location.origin; o.title = document.title;
    o.ua = navigator.userAgent; o.langs = navigator.languages; o.platform = navigator.platform;
    o.winKeyCount = Object.keys(window).length;
    o.winKeys = Object.keys(window).slice(0, 3000);
    try { o.localStorageKeys = Object.keys(localStorage).slice(0,300); o.localStorageSample = {}; Object.keys(localStorage).slice(0,40).forEach(function(k){ o.localStorageSample[k] = String(localStorage.getItem(k)).slice(0,300); }); } catch(e){ o.lsErr = String(e); }
    try { o.sessionStorageKeys = Object.keys(sessionStorage).slice(0,200); } catch(e){ o.ssErr = String(e); }
    try { o.cookieNames = document.cookie.split('; ').filter(Boolean).map(function(x){return x.split('=')[0]}).slice(0,80); } catch(e){ o.ckErr = String(e); }
    o.process = (typeof process !== 'undefined' && process) ? { type: process.type, versions: process.versions, argv: (process.argv||[]).slice(0,20) } : null;
    o.requireType = typeof require; o.moduleType = typeof module; o.globalType = typeof global;
    o.neotix = typeof window.neotix;
    if (window.neotix) { try { o.neotixKeys = Object.keys(window.neotix).slice(0,300); } catch(e){} }
    o.bridge = Object.keys(window).filter(function(k){ return /neotix|saman|doubao|aha|bridge|native|webview|electron|ipc/i.test(k); }).slice(0,200);
    o.scripts = Array.prototype.slice.call(document.scripts,0,30).map(function(s){return s.src || ('inline:'+ (s.textContent||'').length)});
    o.frames = window.frames.length;
  } catch(e) { o.topErr = String(e); }
  return JSON.stringify(o);
})()`;

(async () => {
  const out = {};
  try { out.version = await getJson('http://127.0.0.1:9222/json/version'); } catch (e) { out.version = String(e); }
  let targets = [];
  try { targets = await getJson('http://127.0.0.1:9222/json/list'); } catch (e) { out.targetsErr = String(e); }
  out.targets = targets;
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
  try {
    const nt = await getJson('http://127.0.0.1:9229/json/list');
    out.nodeTargets = nt;
    if (nt.length && nt[0].webSocketDebuggerUrl) {
      const expr = `JSON.stringify({argv:process.argv, execArgv:process.execArgv, versions:process.versions, execPath:process.execPath, resourcesPath:process.resourcesPath, cwd:process.cwd(), title:process.title, pid:process.pid, ppid:process.ppid, envKeys:Object.keys(process.env), platform:process.platform, arch:process.arch, mainModule: (process.mainModule && process.mainModule.filename) || null, modulePaths: module.paths, loadedModules: Object.keys(require.cache||{}).slice(0,300)})`;
      const r = await evalOn(nt[0].webSocketDebuggerUrl, expr, 1);
      try { out.nodeEval = (r && r.result && r.result.result && typeof r.result.result.value === 'string') ? JSON.parse(r.result.result.value) : r; } catch (e) { out.nodeEval = r; }
    }
  } catch (e) { out.nodeErr = String(e); }
  fs.writeFileSync('out/cdp_probe.json', JSON.stringify(out, null, 1));
  console.log('probe done targets=' + targets.length);
})().catch((e) => { console.error(e); process.exitCode = 1; });
