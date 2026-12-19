package com.tencent.cloud.huiyansdkface.wehttp2;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.kugou.framework.bilib.statistics.cscc.DataWrapper;
import com.tencent.cloud.huiyansdkface.okhttp3.CertificatePinner;
import com.tencent.cloud.huiyansdkface.okhttp3.Credentials;
import com.tencent.cloud.huiyansdkface.okhttp3.Dispatcher;
import com.tencent.cloud.huiyansdkface.okhttp3.Dns;
import com.tencent.cloud.huiyansdkface.okhttp3.HttpUrl;
import com.tencent.cloud.huiyansdkface.okhttp3.Interceptor;
import com.tencent.cloud.huiyansdkface.okhttp3.OkHttpClient;
import com.tencent.cloud.huiyansdkface.okhttp3.Response;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.platform.Platform;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.UnknownHostException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes6.dex */
public class WeConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f136718a = -1;
    private KeyManagerFactory A;
    private WeLog.ILogTag B;
    private Dispatcher C;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile OkHttpClient f136719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private OkHttpClient.Builder f136720c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f136721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private WeConfigLoader f136722e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private volatile String f136723f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Map<String, String> f136724g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Map<String, String> f136725h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Object f136726i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f136727j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile String f136728k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private List<Pin> f136729l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private volatile PinProvider f136730m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private volatile TypeAdapter f136731n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private volatile WeCookie f136732o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private volatile WeLog f136733p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private volatile WeCookieLog f136734q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private volatile MockInterceptor f136735r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private volatile RetryInterceptor f136736s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f136737t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private volatile IpStrategy f136738u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private volatile WeDns f136739v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private Context f136740w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f136741x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f136742y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f136743z;

    public enum IpStrategy {
        DNS_ORDER,
        IPV4_FIRST,
        IPV6_FIRST
    }

    public WeConfig() {
        this.f136721d = false;
        this.f136724g = new HashMap();
        this.f136725h = new HashMap();
        this.f136726i = new Object();
        this.f136727j = false;
        this.f136729l = new ArrayList();
        this.f136737t = false;
        this.f136738u = IpStrategy.DNS_ORDER;
        this.B = new WeLog.ILogTag() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.1
            @Override // com.tencent.cloud.huiyansdkface.wehttp2.WeLog.ILogTag
            public String tag(HttpUrl httpUrl, Object obj) {
                String str;
                if (obj != null) {
                    return obj.toString();
                }
                List<String> listPathSegments = httpUrl.pathSegments();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[");
                if (listPathSegments == null || listPathSegments.size() <= 0) {
                    str = HiAnalyticsConstant.Direction.REQUEST + WeConfig.b();
                } else {
                    str = listPathSegments.get(listPathSegments.size() - 1);
                }
                sb2.append(str);
                sb2.append("] ");
                return sb2.toString();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static synchronized int b() {
        int i11;
        i11 = f136718a + 1;
        f136718a = i11;
        return i11;
    }

    private void f() {
        clientConfig().addInterceptor(new Interceptor() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.7
            @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                return WeConfig.this.f136735r != null ? WeConfig.this.f136735r.intercept(chain) : chain.proceed(chain.request());
            }
        });
    }

    private X509TrustManager g() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            if (trustManagers.length == 1) {
                TrustManager trustManager = trustManagers[0];
                if (trustManager instanceof X509TrustManager) {
                    return (X509TrustManager) trustManager;
                }
            }
            throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
        } catch (KeyStoreException e11) {
            e = e11;
            e.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e12) {
            e = e12;
            e.printStackTrace();
            return null;
        }
    }

    private SSLSocketFactory h() {
        try {
            SSLContext sSLContext = Platform.get().getSSLContext();
            KeyManagerFactory keyManagerFactory = this.A;
            if (keyManagerFactory == null && this.f136741x != null) {
                InputStream inputStreamOpen = this.f136740w.getAssets().open(this.f136741x);
                String str = this.f136742y;
                if (str == null) {
                    str = "PKCS12";
                }
                KeyStore keyStore = KeyStore.getInstance(str);
                keyStore.load(inputStreamOpen, this.f136743z.toCharArray());
                keyManagerFactory = KeyManagerFactory.getInstance("X509");
                keyManagerFactory.init(keyStore, this.f136743z.toCharArray());
            }
            sSLContext.init(keyManagerFactory == null ? null : keyManagerFactory.getKeyManagers(), null, null);
            return sSLContext.getSocketFactory();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    public TypeAdapter adapter() {
        if (this.f136731n == null) {
            synchronized (this) {
                try {
                    if (this.f136731n == null) {
                        this.f136731n = new WeTypeAdapter();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f136731n;
    }

    public WeConfig addMock(MockInterceptor.Mock... mockArr) {
        mockConfig();
        for (int length = mockArr.length - 1; length >= 0; length--) {
            this.f136735r.addMock(mockArr[length]);
        }
        return this;
    }

    public WeConfig addPin(Pin... pinArr) {
        if (pinArr != null && pinArr.length > 0) {
            synchronized (this.f136726i) {
                try {
                    for (Pin pin : pinArr) {
                        if (pin != null && pin.getPattern() != null && pin.getPin() != null) {
                            this.f136729l.add(pin);
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this;
    }

    public WeConfig addPin4DefHost(String... strArr) {
        return addPin4Host(this.f136728k, strArr);
    }

    public WeConfig addPin4Host(String str, String... strArr) {
        if (strArr == null || strArr.length == 0) {
            return this;
        }
        if (str == null) {
            throw new IllegalArgumentException("host cannot be null");
        }
        synchronized (this.f136726i) {
            try {
                if (strArr.length == 1) {
                    this.f136729l.add(new Pin(str, strArr[0]));
                    return this;
                }
                this.f136729l.addAll(Pin.create(str, strArr));
                return this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public WeConfig baseUrl(String str) {
        if (str != null && !str.endsWith("/")) {
            str = str + "/";
        }
        this.f136723f = str;
        return this;
    }

    public WeConfig callTimeoutInMillis(long j11) {
        clientConfig().callTimeout(j11, TimeUnit.MILLISECONDS);
        return this;
    }

    public WeConfig clearPin4Host(String str) {
        synchronized (this.f136726i) {
            try {
                Iterator<Pin> it = this.f136729l.iterator();
                while (it.hasNext()) {
                    if (it.next().getPattern().equals(str)) {
                        it.remove();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return this;
    }

    public OkHttpClient client() {
        if (this.f136719b == null) {
            synchronized (this) {
                try {
                    if (this.f136719b == null) {
                        clientConfig().dns(new Dns() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.2
                            @Override // com.tencent.cloud.huiyansdkface.okhttp3.Dns
                            public List<InetAddress> lookup(String str) throws UnknownHostException {
                                return WeConfig.this.a(str);
                            }
                        });
                        clientConfig().certificatePinner(new CertificatePinner.Builder().pinProvider(new CertificatePinner.CertificatePinProvider() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.3
                            @Override // com.tencent.cloud.huiyansdkface.okhttp3.CertificatePinner.CertificatePinProvider
                            public Set<String> getPins(String str) {
                                return WeConfig.this.getPins(str);
                            }

                            @Override // com.tencent.cloud.huiyansdkface.okhttp3.CertificatePinner.CertificatePinProvider
                            public void onPinVerifyFailed(String str, List<String> list) {
                                if (WeConfig.this.f136730m != null) {
                                    WeConfig.this.f136730m.onPinVerifyFailed(str, list);
                                }
                            }
                        }).build());
                        e();
                        d();
                        c();
                        f();
                        if (this.f136741x != null) {
                            clientConfig().sslSocketFactory(h(), g());
                        }
                        this.f136719b = clientConfig().build();
                        WeConfigLoader weConfigLoader = this.f136722e;
                        if (weConfigLoader != null) {
                            weConfigLoader.save();
                        }
                        this.f136721d = true;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return this.f136719b;
    }

    public WeConfig clientCertPath(Context context, String str, String str2, String str3) {
        this.f136741x = str;
        this.f136740w = context.getApplicationContext();
        this.f136742y = str2;
        this.f136743z = str3;
        return this;
    }

    public OkHttpClient.Builder clientConfig() {
        if (this.f136720c == null) {
            this.f136720c = new OkHttpClient.Builder();
        }
        if (this.f136721d) {
            Log.w("WeConfig", "config after request");
        }
        return this.f136720c;
    }

    public WeConfig clientKeyManagerFactory(KeyManagerFactory keyManagerFactory) {
        this.A = keyManagerFactory;
        return this;
    }

    public WeConfig cookie(WeCookie weCookie) {
        this.f136732o = weCookie;
        if (weCookie != null) {
            clientConfig().cookieJar(weCookie);
        }
        return this;
    }

    public WeConfig cookieMemory() {
        this.f136732o = new MemoryCookieJar();
        clientConfig().cookieJar(this.f136732o);
        return this;
    }

    public WeConfig cookieWebView(Context context) {
        this.f136732o = new WeWebViewCookie(context);
        clientConfig().cookieJar(this.f136732o);
        return this;
    }

    public WeConfig dispatcherConfig(int i11, int i12, Runnable runnable) {
        if (this.C == null) {
            this.C = new Dispatcher();
            clientConfig().dispatcher(this.C);
        }
        this.C.setIdleCallback(runnable);
        this.C.setMaxRequests(i11);
        this.C.setMaxRequestsPerHost(i12);
        return this;
    }

    public WeConfig dns(WeDns weDns) {
        this.f136739v = weDns;
        return this;
    }

    public String getBaseUrl() {
        return this.f136723f;
    }

    public WeConfigLoader getConfigLoader() {
        return this.f136722e;
    }

    public Map<String, String> getHeaders() {
        return this.f136724g;
    }

    public Map<String, String> getParams() {
        return this.f136725h;
    }

    public List<String> getPin4HostPattern(String str) {
        ArrayList arrayList;
        synchronized (this.f136726i) {
            try {
                arrayList = new ArrayList();
                for (Pin pin : this.f136729l) {
                    if (pin.getPattern().equals(str)) {
                        arrayList.add(pin.getPin());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return arrayList;
    }

    public List<Pin> getPinList() {
        List<Pin> listUnmodifiableList;
        synchronized (this.f136726i) {
            listUnmodifiableList = DesugarCollections.unmodifiableList(this.f136729l);
        }
        return listUnmodifiableList;
    }

    public Set<String> getPins(String str) {
        Set<String> pinSet;
        if (!this.f136727j) {
            return Collections.emptySet();
        }
        HashSet hashSet = new HashSet();
        if (this.f136730m != null && (pinSet = this.f136730m.getPinSet(str)) != null && pinSet.size() > 0) {
            hashSet.addAll(pinSet);
        }
        synchronized (this.f136726i) {
            try {
                for (Pin pin : this.f136729l) {
                    if (pin.match(str)) {
                        hashSet.add(pin.getPin());
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hashSet;
    }

    public String getUrl(String str) {
        if (str == null) {
            return this.f136723f;
        }
        String strTrim = str.trim();
        if (strTrim.startsWith("https://") || strTrim.startsWith("http://")) {
            return strTrim;
        }
        if (strTrim.startsWith("/")) {
            strTrim = strTrim.substring(1);
        }
        return this.f136723f + strTrim;
    }

    public WeConfig header(String str, String str2) {
        this.f136724g.put(str, str2);
        return this;
    }

    public WeLog.ILogTag iLogTag() {
        return this.B;
    }

    public WeConfig ipStrategy(IpStrategy ipStrategy) {
        if (ipStrategy != null) {
            this.f136738u = ipStrategy;
        }
        return this;
    }

    public boolean isCertVerify() {
        return this.f136727j;
    }

    public WeConfig log(WeLog.Builder builder) {
        if (this.f136733p != null) {
            this.f136733p.setLevel(builder.f136781e).prettyLog(builder.f136777a).logTag(builder.f136778b).setLogger(builder.f136783g);
            this.f136733p.cutLongStr(builder.f136779c);
            this.f136733p.longStrLength(builder.f136780d);
        }
        this.f136733p = builder.build();
        this.f136734q = new WeCookieLog(this.f136733p);
        WeLog.ILogTag iLogTag = builder.f136782f;
        if (iLogTag != null) {
            this.B = iLogTag;
        }
        return this;
    }

    public MockInterceptor mockConfig() {
        if (this.f136735r == null) {
            this.f136735r = new MockInterceptor();
        }
        return this.f136735r;
    }

    public WeConfig params(String str, String str2) {
        this.f136725h.put(str, str2);
        return this;
    }

    public WeConfig pinCheckHost(String str) {
        if (str == null) {
            return this;
        }
        this.f136728k = str;
        return this;
    }

    public String pinListToString() {
        return pinListToString(null);
    }

    public WeConfig pinProvider(PinProvider pinProvider) {
        this.f136730m = pinProvider;
        return this;
    }

    public WeConfig proxy(String str, int i11, String str2, String str3) {
        clientConfig().proxy(new Proxy(Proxy.Type.HTTP, new InetSocketAddress(str, i11)));
        header("Proxy-Authorization", Credentials.basic(str2, str3));
        return this;
    }

    public WeConfig retryConfig(int i11, RetryInterceptor.RetryStrategy retryStrategy) {
        if (this.f136736s == null) {
            this.f136736s = new RetryInterceptor(i11, retryStrategy);
        }
        this.f136736s.setRetryStrategy(retryStrategy);
        this.f136736s.setMaxRetryCount(i11);
        return this;
    }

    public WeConfig retryCount(int i11) {
        return retryConfig(i11, null);
    }

    public WeConfig saveConfig() {
        WeConfigLoader weConfigLoader = this.f136722e;
        if (weConfigLoader == null) {
            throw new IllegalArgumentException("context must not be null");
        }
        weConfigLoader.save();
        return this;
    }

    public WeConfig setCertVerify(boolean z11) {
        this.f136727j = z11;
        return this;
    }

    @Deprecated
    public WeConfig setPin4DefHost(String... strArr) {
        return addPin4DefHost(strArr);
    }

    @Deprecated
    public WeConfig setPin4Host(String str, String... strArr) {
        return addPin4Host(str, strArr);
    }

    public WeConfig supportTls12Before5(boolean z11) {
        this.f136737t = z11;
        return this;
    }

    public WeConfig timeout(long j11, long j12, long j13) {
        OkHttpClient.Builder builderClientConfig = clientConfig();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builderClientConfig.connectTimeout(j11, timeUnit).readTimeout(j12, timeUnit).writeTimeout(j13, timeUnit);
        return this;
    }

    public WeConfig timeoutInMillis(long j11, long j12, long j13) {
        OkHttpClient.Builder builderClientConfig = clientConfig();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builderClientConfig.connectTimeout(j11, timeUnit).readTimeout(j12, timeUnit).writeTimeout(j13, timeUnit);
        return this;
    }

    public WeConfig(Context context, String str) {
        this.f136721d = false;
        this.f136724g = new HashMap();
        this.f136725h = new HashMap();
        this.f136726i = new Object();
        this.f136727j = false;
        this.f136729l = new ArrayList();
        this.f136737t = false;
        this.f136738u = IpStrategy.DNS_ORDER;
        this.B = new WeLog.ILogTag() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.1
            @Override // com.tencent.cloud.huiyansdkface.wehttp2.WeLog.ILogTag
            public String tag(HttpUrl httpUrl, Object obj) {
                String str2;
                if (obj != null) {
                    return obj.toString();
                }
                List<String> listPathSegments = httpUrl.pathSegments();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[");
                if (listPathSegments == null || listPathSegments.size() <= 0) {
                    str2 = HiAnalyticsConstant.Direction.REQUEST + WeConfig.b();
                } else {
                    str2 = listPathSegments.get(listPathSegments.size() - 1);
                }
                sb2.append(str2);
                sb2.append("] ");
                return sb2.toString();
            }
        };
        Context context2 = context == null ? ContextHelper.getContext() : context.getApplicationContext();
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("savedConfigName is empty");
        }
        if (context2 != null) {
            this.f136740w = context2;
            WeConfigLoader weConfigLoader = new WeConfigLoader(context2, this, str);
            this.f136722e = weConfigLoader;
            weConfigLoader.loadOnce();
        }
    }

    private void c() {
        clientConfig().addInterceptor(new Interceptor() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.4
            @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                WeLog weLog = WeConfig.this.f136733p;
                return weLog == null ? chain.proceed(chain.request()) : weLog.intercept(chain);
            }
        });
        clientConfig().addNetworkInterceptor(new Interceptor() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.5
            @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                return WeConfig.this.f136734q != null ? WeConfig.this.f136734q.intercept(chain) : chain.proceed(chain.request());
            }
        });
    }

    private void d() {
        clientConfig().addInterceptor(new Interceptor() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.6
            @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
            public Response intercept(Interceptor.Chain chain) throws IOException {
                return WeConfig.this.f136736s != null ? WeConfig.this.f136736s.intercept(chain) : chain.proceed(chain.request());
            }
        });
    }

    private void e() {
        clientConfig().addInterceptor(new TimeoutInterceptor());
    }

    public WeConfig adapter(TypeAdapter typeAdapter) {
        this.f136731n = typeAdapter;
        return this;
    }

    public WeCookie cookie() {
        return this.f136732o;
    }

    public WeConfig header(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            this.f136724g.putAll(map);
        }
        return this;
    }

    public WeConfig log(WeLog.Level level) {
        return log(level, WeLog.f136766a);
    }

    public WeConfig params(Map<String, String> map) {
        if (map != null && !map.isEmpty()) {
            this.f136725h.putAll(map);
        }
        return this;
    }

    public String pinListToString(String str) {
        String strTrim;
        synchronized (this.f136726i) {
            try {
                HashMap map = new HashMap();
                for (Pin pin : this.f136729l) {
                    String pattern = pin.getPattern();
                    if (str == null || str.equals(pattern)) {
                        List arrayList = (List) map.get(pattern);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            map.put(pattern, arrayList);
                        }
                        arrayList.add(pin.getPin());
                    }
                }
                StringBuilder sb2 = new StringBuilder();
                for (Map.Entry entry : map.entrySet()) {
                    sb2.append(((String) entry.getKey()) + ":\n");
                    Iterator it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        sb2.append(DataWrapper.MARK_SEPERATE + ((String) it.next()));
                    }
                    sb2.append("\n");
                }
                strTrim = sb2.toString().trim();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return strTrim;
    }

    public WeConfig(WeConfigLoader weConfigLoader) {
        this.f136721d = false;
        this.f136724g = new HashMap();
        this.f136725h = new HashMap();
        this.f136726i = new Object();
        this.f136727j = false;
        this.f136729l = new ArrayList();
        this.f136737t = false;
        this.f136738u = IpStrategy.DNS_ORDER;
        this.B = new WeLog.ILogTag() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.WeConfig.1
            @Override // com.tencent.cloud.huiyansdkface.wehttp2.WeLog.ILogTag
            public String tag(HttpUrl httpUrl, Object obj) {
                String str2;
                if (obj != null) {
                    return obj.toString();
                }
                List<String> listPathSegments = httpUrl.pathSegments();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("[");
                if (listPathSegments == null || listPathSegments.size() <= 0) {
                    str2 = HiAnalyticsConstant.Direction.REQUEST + WeConfig.b();
                } else {
                    str2 = listPathSegments.get(listPathSegments.size() - 1);
                }
                sb2.append(str2);
                sb2.append("] ");
                return sb2.toString();
            }
        };
        if (weConfigLoader == null) {
            throw new IllegalArgumentException("configLoader must not be null");
        }
        weConfigLoader.loadOnce();
        this.f136722e = weConfigLoader;
    }

    public WeConfig log(WeLog.Level level, WeLog.Logger logger) {
        return log(level, false, false, null, logger);
    }

    public WeConfig(String str) {
        this(null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<InetAddress> a(String str) throws UnknownHostException {
        List<InetAddress> listLookup = this.f136739v != null ? this.f136739v.lookup(str) : Dns.f135803a.lookup(str);
        if (this.f136738u == null || this.f136738u == IpStrategy.DNS_ORDER || listLookup == null || listLookup.size() == 0) {
            return listLookup;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (InetAddress inetAddress : listLookup) {
            if (inetAddress instanceof Inet4Address) {
                arrayList2.add(inetAddress);
            } else {
                arrayList3.add(inetAddress);
            }
        }
        if (this.f136738u == IpStrategy.IPV4_FIRST) {
            arrayList.addAll(arrayList2);
            arrayList.addAll(arrayList3);
        } else if (this.f136738u == IpStrategy.IPV6_FIRST) {
            arrayList.addAll(arrayList3);
            arrayList.addAll(arrayList2);
        } else {
            arrayList.addAll(listLookup);
        }
        return arrayList;
    }

    public WeConfig log(WeLog.Level level, boolean z11, boolean z12, WeLog.ILogTag iLogTag, WeLog.Logger logger) {
        if (this.f136733p != null) {
            this.f136733p.setLevel(level).prettyLog(z11).logTag(z12).setLogger(logger);
            return this;
        }
        this.f136733p = new WeLog.Builder().setLevel(level).setPrettyLog(z11).setLogWithTag(z12).setLogger(logger).build();
        if (iLogTag != null) {
            this.B = iLogTag;
        }
        return this;
    }

    private void a(OkHttpClient.Builder builder, SSLSocketFactory sSLSocketFactory) {
    }
}
