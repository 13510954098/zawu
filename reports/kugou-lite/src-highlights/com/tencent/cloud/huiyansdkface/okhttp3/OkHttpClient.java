package com.tencent.cloud.huiyansdkface.okhttp3;

import com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.Util;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.cache.InternalCache;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.RealConnection;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.RouteDatabase;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.StreamAllocation;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.platform.Platform;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.proxy.NullProxySelector;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.tls.CertificateChainCleaner;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.tls.OkHostnameVerifier;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.ws.RealWebSocket;
import com.tencent.rdelivery.net.BaseProto;
import j$.time.Duration;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes6.dex */
public class OkHttpClient implements Call.Factory, WebSocket.Factory, Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final List<Protocol> f135870a = Util.immutableList(Protocol.HTTP_2, Protocol.HTTP_1_1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final List<ConnectionSpec> f135871b = Util.immutableList(ConnectionSpec.f135759b, ConnectionSpec.f135761d);
    final int A;
    final int B;
    final int C;
    final int D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final Dispatcher f135872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final Proxy f135873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final List<Protocol> f135874e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final List<ConnectionSpec> f135875f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final List<Interceptor> f135876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final List<Interceptor> f135877h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final EventListener.Factory f135878i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final ProxySelector f135879j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    final CookieJar f135880k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    final Cache f135881l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    final InternalCache f135882m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    final SocketFactory f135883n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    final SSLSocketFactory f135884o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    final CertificateChainCleaner f135885p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    final HostnameVerifier f135886q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    final CertificatePinner f135887r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    final Authenticator f135888s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    final Authenticator f135889t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    final ConnectionPool f135890u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    final Dns f135891v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    final boolean f135892w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    final boolean f135893x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    final boolean f135894y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    final int f135895z;

    public static final class Builder {
        int A;
        int B;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Dispatcher f135896a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Proxy f135897b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        List<Protocol> f135898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        List<ConnectionSpec> f135899d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final List<Interceptor> f135900e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final List<Interceptor> f135901f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        EventListener.Factory f135902g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        ProxySelector f135903h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        CookieJar f135904i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        Cache f135905j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        InternalCache f135906k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        SocketFactory f135907l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        SSLSocketFactory f135908m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        CertificateChainCleaner f135909n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        HostnameVerifier f135910o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        CertificatePinner f135911p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        Authenticator f135912q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        Authenticator f135913r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        ConnectionPool f135914s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        Dns f135915t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        boolean f135916u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        boolean f135917v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        boolean f135918w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f135919x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        int f135920y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        int f135921z;

        public Builder() {
            this.f135900e = new ArrayList();
            this.f135901f = new ArrayList();
            this.f135896a = new Dispatcher();
            this.f135898c = OkHttpClient.f135870a;
            this.f135899d = OkHttpClient.f135871b;
            this.f135902g = EventListener.a(EventListener.f135804a);
            ProxySelector proxySelector = ProxySelector.getDefault();
            this.f135903h = proxySelector;
            if (proxySelector == null) {
                this.f135903h = new NullProxySelector();
            }
            this.f135904i = CookieJar.f135794a;
            this.f135907l = SocketFactory.getDefault();
            this.f135910o = OkHostnameVerifier.f136428a;
            this.f135911p = CertificatePinner.f135667a;
            Authenticator authenticator = Authenticator.f135605a;
            this.f135912q = authenticator;
            this.f135913r = authenticator;
            this.f135914s = new ConnectionPool();
            this.f135915t = Dns.f135803a;
            this.f135916u = true;
            this.f135917v = true;
            this.f135918w = true;
            this.f135919x = 0;
            this.f135920y = 10000;
            this.f135921z = 10000;
            this.A = 10000;
            this.B = 0;
        }

        void a(InternalCache internalCache) {
            this.f135906k = internalCache;
            this.f135905j = null;
        }

        public Builder addInterceptor(Interceptor interceptor) {
            if (interceptor == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f135900e.add(interceptor);
            return this;
        }

        public Builder addNetworkInterceptor(Interceptor interceptor) {
            if (interceptor == null) {
                throw new IllegalArgumentException("interceptor == null");
            }
            this.f135901f.add(interceptor);
            return this;
        }

        public Builder authenticator(Authenticator authenticator) {
            if (authenticator == null) {
                throw new NullPointerException("authenticator == null");
            }
            this.f135913r = authenticator;
            return this;
        }

        public OkHttpClient build() {
            return new OkHttpClient(this);
        }

        public Builder cache(Cache cache) {
            this.f135905j = cache;
            this.f135906k = null;
            return this;
        }

        public Builder callTimeout(long j11, TimeUnit timeUnit) {
            this.f135919x = Util.checkDuration("timeout", j11, timeUnit);
            return this;
        }

        public Builder certificatePinner(CertificatePinner certificatePinner) {
            if (certificatePinner == null) {
                throw new NullPointerException("certificatePinner == null");
            }
            this.f135911p = certificatePinner;
            return this;
        }

        public Builder connectTimeout(long j11, TimeUnit timeUnit) {
            this.f135920y = Util.checkDuration("timeout", j11, timeUnit);
            return this;
        }

        public Builder connectionPool(ConnectionPool connectionPool) {
            if (connectionPool == null) {
                throw new NullPointerException("connectionPool == null");
            }
            this.f135914s = connectionPool;
            return this;
        }

        public Builder connectionSpecs(List<ConnectionSpec> list) {
            this.f135899d = Util.immutableList(list);
            return this;
        }

        public Builder cookieJar(CookieJar cookieJar) {
            if (cookieJar == null) {
                throw new NullPointerException("cookieJar == null");
            }
            this.f135904i = cookieJar;
            return this;
        }

        public Builder dispatcher(Dispatcher dispatcher) {
            if (dispatcher == null) {
                throw new IllegalArgumentException("dispatcher == null");
            }
            this.f135896a = dispatcher;
            return this;
        }

        public Builder dns(Dns dns) {
            if (dns == null) {
                throw new NullPointerException("dns == null");
            }
            this.f135915t = dns;
            return this;
        }

        public Builder eventListener(EventListener eventListener) {
            if (eventListener == null) {
                throw new NullPointerException("eventListener == null");
            }
            this.f135902g = EventListener.a(eventListener);
            return this;
        }

        public Builder eventListenerFactory(EventListener.Factory factory) {
            if (factory == null) {
                throw new NullPointerException("eventListenerFactory == null");
            }
            this.f135902g = factory;
            return this;
        }

        public Builder followRedirects(boolean z11) {
            this.f135917v = z11;
            return this;
        }

        public Builder followSslRedirects(boolean z11) {
            this.f135916u = z11;
            return this;
        }

        public Builder hostnameVerifier(HostnameVerifier hostnameVerifier) {
            if (hostnameVerifier == null) {
                throw new NullPointerException("hostnameVerifier == null");
            }
            this.f135910o = hostnameVerifier;
            return this;
        }

        public List<Interceptor> interceptors() {
            return this.f135900e;
        }

        public List<Interceptor> networkInterceptors() {
            return this.f135901f;
        }

        public Builder pingInterval(long j11, TimeUnit timeUnit) {
            this.B = Util.checkDuration(BaseProto.PullResponse.KEY_INTERVAL, j11, timeUnit);
            return this;
        }

        public Builder protocols(List<Protocol> list) {
            ArrayList arrayList = new ArrayList(list);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!arrayList.contains(protocol) && !arrayList.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException("protocols must contain h2_prior_knowledge or http/1.1: " + arrayList);
            }
            if (arrayList.contains(protocol) && arrayList.size() > 1) {
                throw new IllegalArgumentException("protocols containing h2_prior_knowledge cannot use other protocols: " + arrayList);
            }
            if (arrayList.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException("protocols must not contain http/1.0: " + arrayList);
            }
            if (arrayList.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            arrayList.remove(Protocol.SPDY_3);
            this.f135898c = DesugarCollections.unmodifiableList(arrayList);
            return this;
        }

        public Builder proxy(Proxy proxy) {
            this.f135897b = proxy;
            return this;
        }

        public Builder proxyAuthenticator(Authenticator authenticator) {
            if (authenticator == null) {
                throw new NullPointerException("proxyAuthenticator == null");
            }
            this.f135912q = authenticator;
            return this;
        }

        public Builder proxySelector(ProxySelector proxySelector) {
            if (proxySelector == null) {
                throw new NullPointerException("proxySelector == null");
            }
            this.f135903h = proxySelector;
            return this;
        }

        public Builder readTimeout(long j11, TimeUnit timeUnit) {
            this.f135921z = Util.checkDuration("timeout", j11, timeUnit);
            return this;
        }

        public Builder retryOnConnectionFailure(boolean z11) {
            this.f135918w = z11;
            return this;
        }

        public Builder socketFactory(SocketFactory socketFactory) {
            if (socketFactory == null) {
                throw new NullPointerException("socketFactory == null");
            }
            this.f135907l = socketFactory;
            return this;
        }

        public Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            this.f135908m = sSLSocketFactory;
            this.f135909n = Platform.get().buildCertificateChainCleaner(sSLSocketFactory);
            return this;
        }

        public Builder writeTimeout(long j11, TimeUnit timeUnit) {
            this.A = Util.checkDuration("timeout", j11, timeUnit);
            return this;
        }

        Builder(OkHttpClient okHttpClient) {
            ArrayList arrayList = new ArrayList();
            this.f135900e = arrayList;
            ArrayList arrayList2 = new ArrayList();
            this.f135901f = arrayList2;
            this.f135896a = okHttpClient.f135872c;
            this.f135897b = okHttpClient.f135873d;
            this.f135898c = okHttpClient.f135874e;
            this.f135899d = okHttpClient.f135875f;
            arrayList.addAll(okHttpClient.f135876g);
            arrayList2.addAll(okHttpClient.f135877h);
            this.f135902g = okHttpClient.f135878i;
            this.f135903h = okHttpClient.f135879j;
            this.f135904i = okHttpClient.f135880k;
            this.f135906k = okHttpClient.f135882m;
            this.f135905j = okHttpClient.f135881l;
            this.f135907l = okHttpClient.f135883n;
            this.f135908m = okHttpClient.f135884o;
            this.f135909n = okHttpClient.f135885p;
            this.f135910o = okHttpClient.f135886q;
            this.f135911p = okHttpClient.f135887r;
            this.f135912q = okHttpClient.f135888s;
            this.f135913r = okHttpClient.f135889t;
            this.f135914s = okHttpClient.f135890u;
            this.f135915t = okHttpClient.f135891v;
            this.f135916u = okHttpClient.f135892w;
            this.f135917v = okHttpClient.f135893x;
            this.f135918w = okHttpClient.f135894y;
            this.f135919x = okHttpClient.f135895z;
            this.f135920y = okHttpClient.A;
            this.f135921z = okHttpClient.B;
            this.A = okHttpClient.C;
            this.B = okHttpClient.D;
        }

        public Builder callTimeout(Duration duration) {
            this.f135919x = Util.checkDuration("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public Builder connectTimeout(Duration duration) {
            this.f135920y = Util.checkDuration("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public Builder pingInterval(Duration duration) {
            this.B = Util.checkDuration("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public Builder readTimeout(Duration duration) {
            this.f135921z = Util.checkDuration("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }

        public Builder sslSocketFactory(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
            if (sSLSocketFactory == null) {
                throw new NullPointerException("sslSocketFactory == null");
            }
            if (x509TrustManager == null) {
                throw new NullPointerException("trustManager == null");
            }
            this.f135908m = sSLSocketFactory;
            this.f135909n = CertificateChainCleaner.get(x509TrustManager);
            return this;
        }

        public Builder writeTimeout(Duration duration) {
            this.A = Util.checkDuration("timeout", duration.toMillis(), TimeUnit.MILLISECONDS);
            return this;
        }
    }

    static {
        Internal.f136004a = new Internal() { // from class: com.tencent.cloud.huiyansdkface.okhttp3.OkHttpClient.1
            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public void addLenient(Headers.Builder builder, String str) {
                builder.a(str);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public void apply(ConnectionSpec connectionSpec, SSLSocket sSLSocket, boolean z11) {
                connectionSpec.a(sSLSocket, z11);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public int code(Response.Builder builder) {
                return builder.f135976c;
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public boolean connectionBecameIdle(ConnectionPool connectionPool, RealConnection realConnection) {
                return connectionPool.b(realConnection);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public Socket deduplicate(ConnectionPool connectionPool, Address address, StreamAllocation streamAllocation) {
                return connectionPool.a(address, streamAllocation);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public boolean equalsNonHost(Address address, Address address2) {
                return address.a(address2);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public RealConnection get(ConnectionPool connectionPool, Address address, StreamAllocation streamAllocation, Route route) {
                return connectionPool.a(address, streamAllocation, route);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public boolean isInvalidHttpUrlHost(IllegalArgumentException illegalArgumentException) {
                return illegalArgumentException.getMessage().startsWith("Invalid URL host");
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public Call newWebSocketCall(OkHttpClient okHttpClient, Request request) {
                return RealCall.a(okHttpClient, request, true);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public void put(ConnectionPool connectionPool, RealConnection realConnection) {
                connectionPool.a(realConnection);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public RouteDatabase routeDatabase(ConnectionPool connectionPool) {
                return connectionPool.f135751a;
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public void setCache(Builder builder, InternalCache internalCache) {
                builder.a(internalCache);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public StreamAllocation streamAllocation(Call call) {
                return ((RealCall) call).a();
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public IOException timeoutExit(Call call, IOException iOException) {
                return ((RealCall) call).a(iOException);
            }

            @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal
            public void addLenient(Headers.Builder builder, String str, String str2) {
                builder.a(str, str2);
            }
        };
    }

    public OkHttpClient() {
        this(new Builder());
    }

    InternalCache a() {
        Cache cache = this.f135881l;
        return cache != null ? cache.f135606a : this.f135882m;
    }

    public Authenticator authenticator() {
        return this.f135889t;
    }

    public Cache cache() {
        return this.f135881l;
    }

    public int callTimeoutMillis() {
        return this.f135895z;
    }

    public CertificatePinner certificatePinner() {
        return this.f135887r;
    }

    public int connectTimeoutMillis() {
        return this.A;
    }

    public ConnectionPool connectionPool() {
        return this.f135890u;
    }

    public List<ConnectionSpec> connectionSpecs() {
        return this.f135875f;
    }

    public CookieJar cookieJar() {
        return this.f135880k;
    }

    public Dispatcher dispatcher() {
        return this.f135872c;
    }

    public Dns dns() {
        return this.f135891v;
    }

    public EventListener.Factory eventListenerFactory() {
        return this.f135878i;
    }

    public boolean followRedirects() {
        return this.f135893x;
    }

    public boolean followSslRedirects() {
        return this.f135892w;
    }

    public HostnameVerifier hostnameVerifier() {
        return this.f135886q;
    }

    public List<Interceptor> interceptors() {
        return this.f135876g;
    }

    public List<Interceptor> networkInterceptors() {
        return this.f135877h;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Call.Factory
    public Call newCall(Request request) {
        return RealCall.a(this, request, false);
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.WebSocket.Factory
    public WebSocket newWebSocket(Request request, WebSocketListener webSocketListener) {
        RealWebSocket realWebSocket = new RealWebSocket(request, webSocketListener, new Random(), this.D);
        realWebSocket.connect(this);
        return realWebSocket;
    }

    public int pingIntervalMillis() {
        return this.D;
    }

    public List<Protocol> protocols() {
        return this.f135874e;
    }

    public Proxy proxy() {
        return this.f135873d;
    }

    public Authenticator proxyAuthenticator() {
        return this.f135888s;
    }

    public ProxySelector proxySelector() {
        return this.f135879j;
    }

    public int readTimeoutMillis() {
        return this.B;
    }

    public boolean retryOnConnectionFailure() {
        return this.f135894y;
    }

    public SocketFactory socketFactory() {
        return this.f135883n;
    }

    public SSLSocketFactory sslSocketFactory() {
        return this.f135884o;
    }

    public int writeTimeoutMillis() {
        return this.C;
    }

    OkHttpClient(Builder builder) {
        boolean z11;
        CertificateChainCleaner certificateChainCleaner;
        this.f135872c = builder.f135896a;
        this.f135873d = builder.f135897b;
        this.f135874e = builder.f135898c;
        List<ConnectionSpec> list = builder.f135899d;
        this.f135875f = list;
        this.f135876g = Util.immutableList(builder.f135900e);
        this.f135877h = Util.immutableList(builder.f135901f);
        this.f135878i = builder.f135902g;
        this.f135879j = builder.f135903h;
        this.f135880k = builder.f135904i;
        this.f135881l = builder.f135905j;
        this.f135882m = builder.f135906k;
        this.f135883n = builder.f135907l;
        Iterator<ConnectionSpec> it = list.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z11 = z11 || it.next().isTls();
                }
            }
        }
        SSLSocketFactory sSLSocketFactory = builder.f135908m;
        if (sSLSocketFactory == null && z11) {
            X509TrustManager x509TrustManagerPlatformTrustManager = Util.platformTrustManager();
            this.f135884o = a(x509TrustManagerPlatformTrustManager);
            certificateChainCleaner = CertificateChainCleaner.get(x509TrustManagerPlatformTrustManager);
        } else {
            this.f135884o = sSLSocketFactory;
            certificateChainCleaner = builder.f135909n;
        }
        this.f135885p = certificateChainCleaner;
        if (this.f135884o != null) {
            Platform.get().configureSslSocketFactory(this.f135884o);
        }
        this.f135886q = builder.f135910o;
        this.f135887r = builder.f135911p.a(this.f135885p);
        this.f135888s = builder.f135912q;
        this.f135889t = builder.f135913r;
        this.f135890u = builder.f135914s;
        this.f135891v = builder.f135915t;
        this.f135892w = builder.f135916u;
        this.f135893x = builder.f135917v;
        this.f135894y = builder.f135918w;
        this.f135895z = builder.f135919x;
        this.A = builder.f135920y;
        this.B = builder.f135921z;
        this.C = builder.A;
        this.D = builder.B;
        if (this.f135876g.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f135876g);
        }
        if (this.f135877h.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f135877h);
        }
    }

    private static SSLSocketFactory a(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = Platform.get().getSSLContext();
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e11) {
            throw Util.assertionError("No System TLS", e11);
        }
    }
}
