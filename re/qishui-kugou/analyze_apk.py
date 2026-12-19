#!/usr/bin/env python3
# APK 静态首轮分析（只读解包产物，不执行 APK 代码）
# 用法: analyze_apk.py --apk work/app.apk --decoded work/decoded --apkid work/apkid.json --outdir work
import argparse, hashlib, json, os, re, zipfile, subprocess, tempfile
import xml.etree.ElementTree as ET
from collections import Counter, defaultdict

AND = '{http://schemas.android.com/apk/res/android}'

# 常见 SDK / 基础库（按包前缀匹配，类数=命中的类描述符条数）
SDK = [
    # 字节系
    ('字节 穿山甲 Pangle', ['com/bytedance/sdk/openadsdk', 'com/bytedance/sdk/openads', 'com/pangle', 'com/ss/android/ugc']),
    ('字节 基础库 (com.bytedance.*)', ['com/bytedance']),
    ('字节 TTNet 网络库', ['com/ttnet', 'com/bytedance/ttnet']),
    ('字节 APM / Crash', ['com/bytedance/crash', 'com/bytedance/apm', 'com/bytedance/helios']),
    ('字节 Tea 埋点', ['com/bytedance/applog', 'com/bytedance/tea']),
    ('字节 Hybrid WebView', ['com/bytedance/hybrid', 'com/bytedance/ies/ugc']),
    ('字节 直播/音视频', ['com/bytedance/live', 'com/ss/ttvideo', 'com/bytedance/ttvideo']),
    ('字节 风控 / 安全', ['com/bytedance/security', 'com/bytedance/tob', 'com/bytedance/sysoptimizer']),
    ('字节 数据 / 序列化', ['com/bytedance/serialization', 'com/bytedance/bdump']),
    # 腾讯 / 酷狗
    ('酷狗 (com.kugou.*)', ['com/kugou']),
    ('腾讯 基础 (com.tencent.*)', ['com/tencent']),
    ('腾讯 风控 Turing', ['com/tencent/turingfd', 'com/tencent/turing']),
    ('腾讯 推送 TPNS', ['com/tencent/tpns']),
    ('腾讯 灯塔 Beacon', ['com/tencent/beacon', 'com/tencent/mobileqq/msf']),
    ('腾讯 广点通 GDT', ['com/qq/e', 'com/tencent/gdt']),
    ('腾讯 乐器/音视频', ['com/tencent/media', 'com/tencent/ugc', 'com/tencent/liteav', 'com/tencent/rtmp']),
    ('腾讯 MMKV / 存储', ['com/tencent/mmkv']),
    # 其他常见
    ('数美 风控 Shumei', ['com/ishumei', 'com/ishumei/smantifraud']),
    ('快手广告 kwad', ['com/kwad']),
    ('倍孜 Beizi', ['com/beizi']),
    ('Sigmob', ['com/sigmob']),
    ('TopOn AnyThink', ['com/anythink']),
    ('TalkingData', ['com/tendcloud']),
    ('友盟 Umeng', ['com/umeng']),
    ('AppsFlyer', ['com/appsflyer']), ('Adjust', ['com/adjust']),
    ('Google AdMob / GMS', ['com/google/android/gms/ads', 'com/google/android/gms']),
    ('Google Play Services 其余', ['com/google']),
    ('Meta / Facebook', ['com/facebook']),
    ('华为 HMS', ['com/huawei/hms']), ('小米', ['com/miui', 'com/xiaomi']),
    ('OPPO / HeyTap', ['com/opos', 'com/heytap']), ('vivo', ['com/vivo']),
    ('Flutter', ['io/flutter']),
    ('React Native', ['com/facebook/react']),
    ('Unity', ['com/unity3d']),
    ('OkHttp', ['okhttp3']), ('Retrofit', ['retrofit2']),
    ('Gson', ['com/google/gson']), ('Fastjson', ['com/alibaba/fastjson']),
    ('Kotlin 协程/标准库', ['kotlinx/coroutines', 'kotlin']),
    ('RxJava', ['io/reactivex', 'rx/subjects']),
    ('Dagger / Hilt', ['dagger', 'com/google/dagger']),
    ('BouncyCastle', ['org/bouncycastle']),
    ('Glide', ['com/bumptech/glide']), ('Lottie', ['com/airbnb/lottie']),
    ('MMKV (通用)', ['com/tencent/mmkv']),
    ('SQLCipher / 加密库', ['net/sqlcipher', 'org/spongycastle']),
    ('WebRTC', ['org/webrtc']), ('ExoPlayer', ['com/google/android/exoplayer2', 'androidx/media3']),
    ('Apache HttpClient', ['org/apache/http']),
    ('Protobuf', ['com/google/protobuf']),
    ('WorkManager / AndroidX', ['androidx/work', 'androidx']),
]

RISK = {
    'android.permission.REQUEST_INSTALL_PACKAGES': '可拉起安装其他 APK',
    'android.permission.QUERY_ALL_PACKAGES': '可枚举全部已装应用',
    'android.permission.READ_PHONE_STATE': '可读设备/运营商标识',
    'android.permission.ACCESS_FINE_LOCATION': '精确定位',
    'android.permission.ACCESS_COARSE_LOCATION': '粗略定位',
    'android.permission.READ_EXTERNAL_STORAGE': '读外部存储',
    'android.permission.WRITE_EXTERNAL_STORAGE': '写外部存储',
    'android.permission.GET_TASKS': '读运行任务栈',
    'android.permission.READ_MEDIA_AUDIO': '读音频媒体',
    'android.permission.READ_MEDIA_VIDEO': '读视频媒体',
    'android.permission.READ_MEDIA_IMAGES': '读图片媒体',
    'android.permission.RECORD_AUDIO': '录音',
    'android.permission.CAMERA': '相机',
    'android.permission.SYSTEM_ALERT_WINDOW': '悬浮窗',
    'android.permission.ACCESS_WIFI_STATE': '读 WiFi 状态',
    'android.permission.CHANGE_WIFI_STATE': '改 WiFi 状态',
    'android.permission.BLUETOOTH_CONNECT': '蓝牙连接',
    'com.google.android.gms.permission.AD_ID': '读广告 ID(GAID)',
    'android.permission.POST_NOTIFICATIONS': '发送通知',
}

URL = re.compile(r'(?:https?|wss?)://([A-Za-z0-9][A-Za-z0-9._-]{2,60})')
CLS = re.compile(rb'(?<![A-Za-z0-9_$])L((?:[A-Za-z][A-Za-z0-9_$]{0,40}/){1,6}[A-Za-z0-9_$]{1,90});')
KEY = re.compile(r'(?i)(app[_-]?id|app[_-]?key|app[_-]?secret|access[_-]?key|secret[_-]?key|aes[_-]?key|sign[_-]?key|hmac[_-]?key|client[_-]?secret)')


def sha256(p):
    h = hashlib.sha256()
    with open(p, 'rb') as f:
        for c in iter(lambda: f.read(1 << 20), b''):
            h.update(c)
    return h.hexdigest()


def md5(p):
    h = hashlib.md5()
    with open(p, 'rb') as f:
        for c in iter(lambda: f.read(1 << 20), b''):
            h.update(c)
    return h.hexdigest()


def take(buf, pos):
    n = int.from_bytes(buf[pos:pos + 4], 'little')
    return buf[pos + 4:pos + 4 + n], pos + 4 + n


def signature(path):
    out = {'schemes': {}, 'cert_dn': None, 'cert_sha256': None, 'notes': []}
    try:
        data = open(path, 'rb').read()
        eocd = data.rfind(bytes([80, 75, 5, 6]))
        if eocd > 0:
            cd = int.from_bytes(data[eocd + 16:eocd + 20], 'little')
            if data[cd - 16:cd] == b'APK Sig Block 42':
                size = int.from_bytes(data[cd - 24:cd - 16], 'little')
                pos, pairs = cd - size, {}
                while pos < cd - 24:
                    n = int.from_bytes(data[pos:pos + 8], 'little')
                    if n <= 0 or pos + 8 + n > cd - 24:
                        break
                    pairs[data[pos + 8:pos + 12]] = data[pos + 12:pos + 8 + n]
                    pos += 8 + n
                v2, v3 = bytes.fromhex('1a870971'), bytes.fromhex('c06853f0')
                out['schemes']['v2'] = v2 in pairs
                out['schemes']['v3'] = v3 in pairs
                blob = pairs.get(v2) or pairs.get(v3)
                if blob:
                    try:
                        signers, _ = take(blob, 0)
                        signer, _ = take(signers, 0)
                        signed, _ = take(signer, 0)
                        _, p = take(signed, 0)
                        certs, _ = take(signed, p)
                        der, _ = take(certs, 0)
                        out['cert_sha256'] = hashlib.sha256(der).hexdigest()
                        with tempfile.NamedTemporaryFile(suffix='.der', delete=False) as f:
                            f.write(der)
                            tmp = f.name
                        r = subprocess.run(['openssl', 'x509', '-inform', 'DER', '-noout', '-subject', '-issuer', '-serial', '-in', tmp],
                                           capture_output=True, text=True)
                        os.unlink(tmp)
                        for ln in r.stdout.splitlines():
                            if 'subject=' in ln:
                                out['cert_dn'] = ln.split('subject=', 1)[1].strip()
                            elif 'issuer=' in ln:
                                out['cert_issuer'] = ln.split('issuer=', 1)[1].strip()
                            elif 'serial=' in ln:
                                out['cert_serial'] = ln.split('serial=', 1)[1].strip()
                    except Exception as e:
                        out['notes'].append('v2 证书解析失败: %s' % e)
        with zipfile.ZipFile(path) as z:
            names = z.namelist()
            out['schemes']['v1'] = any(n.startswith('META-INF/') and n.upper().endswith(('.RSA', '.DSA', '.EC')) for n in names)
            out['entries'] = len(names)
    except Exception as e:
        out['notes'].append('signature parse error: %s' % e)
    return out


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument('--apk', required=True)
    ap.add_argument('--decoded', required=True)
    ap.add_argument('--apkid', default=None)
    ap.add_argument('--outdir', default='.')
    a = ap.parse_args()
    os.makedirs(a.outdir, exist_ok=True)

    man = {'permissions': [], 'components': [], 'links': [], 'meta_data': []}
    root = ET.parse(os.path.join(a.decoded, 'AndroidManifest.xml')).getroot()
    man['package'] = root.get('package')
    man['compile_sdk'] = root.get(AND + 'compileSdkVersion')
    try:
        man['compile_sdk'] = str(int(man['compile_sdk'], 16)) if man['compile_sdk'] and not man['compile_sdk'].isdigit() else man['compile_sdk']
    except Exception:
        pass
    yml = open(os.path.join(a.decoded, 'apktool.yml'), encoding='utf-8', errors='ignore').read()
    for k, dst in (('versionName', 'version_name'), ('versionCode', 'version_code'),
                   ('minSdkVersion', 'min_sdk'), ('targetSdkVersion', 'target_sdk')):
        m = re.search(r'%s:[ ]*(.+)' % k, yml)
        man[dst] = m.group(1).strip() if m else None
    man['uses_cleartext'] = root.get(AND + 'usesCleartextTraffic')
    man['network_security_config'] = root.get(AND + 'networkSecurityConfig')
    man['allow_backup'] = root.get(AND + 'allowBackup')
    man['debuggable'] = root.get(AND + 'debuggable')
    for el in root.findall('uses-permission') + root.findall('uses-permission-sdk-23'):
        man['permissions'].append(el.get(AND + 'name'))
    app = root.find('application')
    if app is not None:
        man['app_class'] = app.get(AND + 'name')
        for el in app.findall('meta-data'):
            man['meta_data'].append(el.get(AND + 'name'))
        for kind in ('activity', 'activity-alias', 'service', 'receiver', 'provider'):
            for el in app.findall(kind):
                filters = el.findall('intent-filter')
                exp = el.get(AND + 'exported')
                man['components'].append({'type': kind, 'name': el.get(AND + 'name'),
                                          'exported': exp if exp else ('true' if filters else 'false'),
                                          'filters': len(filters)})
                for f in filters:
                    for d in f.findall('data'):
                        s = d.get(AND + 'scheme')
                        if s and s not in ('http', 'https', 'content', 'file'):
                            man['links'].append({'scheme': s, 'host': d.get(AND + 'host')})

    p2, p3, blob, nd = Counter(), Counter(), [], 0
    for f in sorted(os.listdir(a.decoded)):
        if not re.match('classes[0-9]*[.]dex$', f):
            continue
        raw = open(os.path.join(a.decoded, f), 'rb').read()
        nd += len(raw)
        for m in CLS.finditer(raw):
            n = m.group(1).decode('utf-8', 'ignore')
            seg = n.split('/')
            if len(seg) >= 2:
                p2['/'.join(seg[:2])] += 1
            if len(seg) >= 3:
                p3['/'.join(seg[:3])] += 1
        blob.append(raw.decode('latin-1', 'ignore'))

    libs = defaultdict(lambda: {'abis': [], 'bytes': 0})
    for r, _, fs in os.walk(os.path.join(a.decoded, 'lib')):
        for f in fs:
            libs[f]['abis'].append(os.path.basename(r))
            libs[f]['bytes'] += os.path.getsize(os.path.join(r, f))

    tr = '\n'.join(blob)
    la = os.path.join(a.decoded, 'lib', 'arm64-v8a', 'libapp.so')
    if os.path.exists(la):
        tr += open(la, 'rb').read().decode('latin-1', 'ignore')
    # 资源/字符串也纳入 host 统计（仅取 utf8 文本）
    for sub in ('assets', 'res/values'):
        base = os.path.join(a.decoded, sub)
        if os.path.isdir(base):
            for r, _, fs in os.walk(base):
                for f in fs:
                    if f.endswith(('.json', '.xml', '.txt', '.js')):
                        try:
                            if os.path.getsize(os.path.join(r, f)) < 2 * 1024 * 1024:
                                tr += open(os.path.join(r, f), 'r', errors='ignore').read()
                        except Exception:
                            pass
    hosts = Counter(h.lower() for h in URL.findall(tr))

    sdks = []
    for name, pfx in SDK:
        n = sum(p3[p] for p in pfx)
        if n:
            sdks.append((name, n))
    sdks.sort(key=lambda x: -x[1])
    risk = [(p, RISK[p]) for p in man['permissions'] if p in RISK]
    keys = Counter(m.group(0).lower() for m in KEY.finditer(tr)).most_common(12)
    fat = os.path.join(a.decoded, 'assets', 'flutter_assets')
    sig = signature(a.apk)
    apkid = None
    if a.apkid and os.path.exists(a.apkid):
        try:
            j = json.load(open(a.apkid))
            agg = defaultdict(Counter)
            if isinstance(j, dict) and 'files' in j:  # apkid 3.x: {"files":[{"filename":..,"matches":{cat:[...]}}]}
                for f in j.get('files', []):
                    for cat, vals in (f.get('matches') or {}).items():
                        for v in vals or []:
                            agg[cat][v] += 1
            elif isinstance(j, dict):  # 旧式 {filename: {cat:[...]}}
                for _, m in j.items():
                    if isinstance(m, dict):
                        for cat, vals in m.items():
                            if isinstance(vals, list):
                                for v in vals:
                                    agg[cat][v] += 1
            if agg:
                apporder = ['packer', 'protector', 'obfuscator', 'anti_vm', 'anti_debug', 'anti_hook', 'anti_disassembly', 'compiler']
                apkid = {}
                for cat in apporder + [c for c in agg if c not in apporder]:
                    if cat in agg and agg[cat]:
                        apkid[cat] = ['%s ×%d' % (n, c) for n, c in agg[cat].most_common()]
        except Exception:
            pass

    # 技术栈判断（存在性，不做归属推断）
    libnames = set(libs.keys())
    stack = {
        'flutter': {'flutter_assets': os.path.isdir(fat), 'libflutter_so': 'libflutter.so' in libnames, 'libapp_so': 'libapp.so' in libnames,
                    'libapp_bytes': os.path.getsize(la) if os.path.exists(la) else 0},
        'react_native': {'libreactnativejni': 'libreactnativejni.so' in libnames, 'index_android_bundle': os.path.exists(os.path.join(a.decoded, 'assets', 'index.android.bundle'))},
        'hermes': 'libhermes.so' in libnames,
        'unity': any(n.startswith('libunity') for n in libnames),
        'tbs_x5': 'libtbs' in ''.join(libnames).lower() or any('tbs' in n.lower() for n in libnames),
        'protobuf_wire': 'libprotobuf' in ''.join(libnames).lower(),
        'play_core': 'libil2cpp.so' in libnames or 'libmono.so' in libnames,
    }

    facts = {'apk': {'bytes': os.path.getsize(a.apk), 'sha256': sha256(a.apk), 'md5': md5(a.apk)}, 'manifest': man,
             'dex': {'bytes': nd, 'class_count': sum(p3.values()), 'top_p2': p2.most_common(30), 'top_p3': p3.most_common(30)},
             'native_libs': dict(libs), 'sdks': sdks, 'hosts': hosts.most_common(120),
             'key_names': keys, 'signature': sig, 'apkid': apkid, 'flutter': stack['flutter'], 'stack': stack}
    open(os.path.join(a.outdir, 'facts.json'), 'w').write(json.dumps(facts, ensure_ascii=False, indent=2))
    open(os.path.join(a.outdir, 'domains.txt'), 'w').write('\n'.join('%s  %d' % (h, n) for h, n in hosts.most_common()) + '\n')

    L = []
    L.append('# %s APK 静态分析报告（首轮）' % os.environ.get('TITLE', ''))
    L.append('> 仅静态读取（解包、读 DEX/so/资源、验签）。未运行 App、未抓流量、未调用接口。')
    L.append('')
    L.append('## 身份')
    L.append('- 包名 `%s`，v%s（versionCode %s）' % (man['package'], man['version_name'], man['version_code']))
    L.append('- minSdk %s / targetSdk %s / compileSdk %s' % (man['min_sdk'], man['target_sdk'], man['compile_sdk']))
    L.append('- 大小 %.2f MB，SHA-256 `%s`' % (facts['apk']['bytes'] / 1048576.0, facts['apk']['sha256']))
    L.append('- MD5 `%s`' % facts['apk']['md5'])
    L.append('')
    L.append('### 签名')
    L.append('- 主体：`%s`' % sig.get('cert_dn'))
    L.append('- 证书 SHA-256：`%s`' % sig.get('cert_sha256'))
    if sig.get('cert_serial'):
        L.append('- 证书序列号：`%s`' % sig.get('cert_serial'))
    L.append('- 方案：' + '、'.join('%s=%s' % (k, v) for k, v in sig['schemes'].items()))
    for n in sig['notes']:
        L.append('- 注意：' + n)
    L.append('')
    L.append('## 技术栈')
    L.append('- DEX 合计 %.1f MB，类描述符约 %d 个' % (nd / 1048576.0, sum(p3.values())))
    L.append('- Flutter：%s（flutter_assets=%s, libflutter.so=%s, libapp.so=%s）'
             % ('是' if (stack['flutter']['flutter_assets'] or stack['flutter']['libflutter_so']) else '未发现',
                stack['flutter']['flutter_assets'], stack['flutter']['libflutter_so'], stack['flutter']['libapp_so']))
    L.append('- 其他运行时特征：RN=%s, Hermes=%s, Unity=%s, TBS/X5=%s' % (
        stack['react_native']['libreactnativejni'] or stack['react_native']['index_android_bundle'],
        stack['hermes'], stack['unity'], stack['tbs_x5']))
    L.append('- 原生库 %d 个：' % len(libs) + '、'.join('`%s`(%dKB)' % (k, v['bytes'] // 1024) for k, v in sorted(libs.items(), key=lambda x: -x[1]['bytes'])[:14]))
    L.append('- ABI：' + '、'.join(sorted({ab for v in libs.values() for ab in v['abis']})))
    L.append('')
    L.append('## 第三方 SDK / 基础库（按类数）')
    L.append('| 名称 | 类数 |')
    L.append('|---|---|')
    for name, n in sdks:
        L.append('| %s | %d |' % (name, n))
    L.append('')
    L.append('## 权限（%d 条，敏感 %d 条）' % (len(man['permissions']), len(risk)))
    for p, why in risk:
        L.append('- `%s` — %s' % (p.split('.')[-1], why))
    L.append('')
    L.append('## 组件（%d 个，对外可见 %d 个）' % (len(man['components']), sum(1 for c in man['components'] if c['exported'] == 'true')))
    for c in [x for x in man['components'] if x['exported'] == 'true'][:30]:
        L.append('- [%s] `%s` filters=%d' % (c['type'], c['name'], c['filters']))
    if man['links']:
        L.append('自定义 scheme：' + '、'.join('`%s://%s`' % (d['scheme'], d['host'] or '') for d in man['links'][:30]))
    L.append('')
    L.append('## 网络安全配置')
    L.append('- usesCleartextTraffic=%s, networkSecurityConfig=%s, allowBackup=%s, debuggable=%s'
             % (man['uses_cleartext'], man['network_security_config'], man['allow_backup'], man['debuggable']))
    L.append('- meta-data %d 条：%s' % (len(man['meta_data']), '、'.join('`%s`' % m for m in man['meta_data'][:30])))
    L.append('')
    L.append('## 网络端点（%d 个唯一 host，Top 40）' % len(hosts))
    L.append('| host | 次数 |')
    L.append('|---|---|')
    for h, n in hosts.most_common(40):
        L.append('| `%s` | %d |' % (h, n))
    L.append('')
    L.append('## 凭据相关字段名（只统计字段名，不列出取值）')
    L.append('- ' + ('、'.join('`%s`×%d' % k for k in keys) if keys else '无命中'))
    L.append('')
    L.append('## 加固指纹（apkid）')
    if apkid:
        for k, v in apkid.items():
            if isinstance(v, list) and v:
                L.append('- %s: %s' % (k, '、'.join(str(x) for x in v[:10])))
            elif v:
                L.append('- %s: %s' % (k, str(v)[:200]))
    else:
        L.append('- 未检出已知加固壳 / 反调试 / 反虚拟机特征（apkid 无命中或未运行）')
    L.append('')
    L.append('## 局限')
    L.append('- 静态结论；运行期行为需设备或抓包证据。签名仅做 v2/v3 块与证书主体提取，未做密码学验签。')
    open(os.path.join(a.outdir, 'report.md'), 'w').write('\n'.join(L) + '\n')
    print('report written; hosts=%d classes=%d libs=%d' % (len(hosts), sum(p3.values()), len(libs)))


if __name__ == '__main__':
    main()