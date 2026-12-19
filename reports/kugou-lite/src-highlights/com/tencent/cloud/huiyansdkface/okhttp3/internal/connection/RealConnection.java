package com.tencent.cloud.huiyansdkface.okhttp3.internal.connection;

import com.kugou.shortvideo.media.player.codec.MediaDecoder;
import com.kugou.svplayer.worklog.WorkLog;
import com.tencent.cloud.huiyansdkface.okhttp3.Address;
import com.tencent.cloud.huiyansdkface.okhttp3.Call;
import com.tencent.cloud.huiyansdkface.okhttp3.CertificatePinner;
import com.tencent.cloud.huiyansdkface.okhttp3.Connection;
import com.tencent.cloud.huiyansdkface.okhttp3.ConnectionPool;
import com.tencent.cloud.huiyansdkface.okhttp3.ConnectionSpec;
import com.tencent.cloud.huiyansdkface.okhttp3.EventListener;
import com.tencent.cloud.huiyansdkface.okhttp3.Handshake;
import com.tencent.cloud.huiyansdkface.okhttp3.HttpUrl;
import com.tencent.cloud.huiyansdkface.okhttp3.Interceptor;
import com.tencent.cloud.huiyansdkface.okhttp3.OkHttpClient;
import com.tencent.cloud.huiyansdkface.okhttp3.Protocol;
import com.tencent.cloud.huiyansdkface.okhttp3.Request;
import com.tencent.cloud.huiyansdkface.okhttp3.Response;
import com.tencent.cloud.huiyansdkface.okhttp3.Route;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.Internal;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.Util;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.Version;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http.HttpCodec;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http.HttpHeaders;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http1.Http1Codec;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http2.ErrorCode;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http2.Http2Codec;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http2.Http2Connection;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http2.Http2Stream;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.platform.Platform;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.tls.OkHostnameVerifier;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.ws.RealWebSocket;
import com.tencent.cloud.huiyansdkface.okio.BufferedSink;
import com.tencent.cloud.huiyansdkface.okio.BufferedSource;
import com.tencent.cloud.huiyansdkface.okio.Okio;
import com.tencent.cloud.huiyansdkface.okio.Source;
import com.tencent.cloud.huiyansdkface.okio.Timeout;
import com.tencent.mtt.hippy.adapter.http.HttpHeader;
import com.tencent.mtt.hippy.websocket.WebSocketClient;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes6.dex */
public final class RealConnection extends Http2Connection.Listener implements Connection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f136117a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f136118b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f136119c = 1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List<Reference<StreamAllocation>> f136120d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f136121e = MediaDecoder.PTS_EOS;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ConnectionPool f136122g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Route f136123h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Socket f136124i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Socket f136125j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Handshake f136126k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Protocol f136127l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Http2Connection f136128m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private BufferedSource f136129n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private BufferedSink f136130o;

    public RealConnection(ConnectionPool connectionPool, Route route) {
        this.f136122g = connectionPool;
        this.f136123h = route;
    }

    private Request a() throws IOException {
        Request requestBuild = new Request.Builder().url(this.f136123h.address().url()).method(WebSocketClient.DISCONNECT_REASON_CONNECT, null).header(HttpHeader.REQ.HOST, Util.hostHeader(this.f136123h.address().url(), true)).header("Proxy-Connection", "Keep-Alive").header("User-Agent", Version.userAgent()).build();
        Request requestAuthenticate = this.f136123h.address().proxyAuthenticator().authenticate(this.f136123h, new Response.Builder().request(requestBuild).protocol(Protocol.HTTP_1_1).code(407).message("Preemptive Authenticate").body(Util.f136008c).sentRequestAtMillis(-1L).receivedResponseAtMillis(-1L).header("Proxy-Authenticate", "OkHttp-Preemptive").build());
        return requestAuthenticate != null ? requestAuthenticate : requestBuild;
    }

    public static RealConnection testConnection(ConnectionPool connectionPool, Route route, Socket socket, long j11) {
        RealConnection realConnection = new RealConnection(connectionPool, route);
        realConnection.f136125j = socket;
        realConnection.f136121e = j11;
        return realConnection;
    }

    public void cancel() {
        Util.closeQuietly(this.f136124i);
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0131  */
    /* JADX WARN: Code duplicated, block: B:57:0x0137  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:? A[LOOP:0: B:73:0x0088->B:79:?, LOOP_END, SYNTHETIC] */
    public void connect(int i11, int i12, int i13, int i14, boolean z11, Call call, EventListener eventListener) throws Throwable {
        if (this.f136127l != null) {
            throw new IllegalStateException("already connected");
        }
        List<ConnectionSpec> listConnectionSpecs = this.f136123h.address().connectionSpecs();
        ConnectionSpecSelector connectionSpecSelector = new ConnectionSpecSelector(listConnectionSpecs);
        if (this.f136123h.address().sslSocketFactory() == null) {
            if (!listConnectionSpecs.contains(ConnectionSpec.f135761d)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String strHost = this.f136123h.address().url().host();
            if (!Platform.get().isCleartextTrafficPermitted(strHost)) {
                throw new RouteException(new UnknownServiceException("CLEARTEXT communication to " + strHost + " not permitted by network security policy"));
            }
        } else if (this.f136123h.address().protocols().contains(Protocol.H2_PRIOR_KNOWLEDGE)) {
            throw new RouteException(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        RouteException routeException = null;
        while (true) {
            try {
                if (this.f136123h.requiresTunnel()) {
                    a(i11, i12, i13, call, eventListener);
                    if (this.f136124i == null) {
                        break;
                    }
                } else {
                    try {
                        a(i11, i12, call, eventListener);
                    } catch (IOException e11) {
                        e = e11;
                        Util.closeQuietly(this.f136125j);
                        Util.closeQuietly(this.f136124i);
                        this.f136125j = null;
                        this.f136124i = null;
                        this.f136129n = null;
                        this.f136130o = null;
                        this.f136126k = null;
                        this.f136127l = null;
                        this.f136128m = null;
                        eventListener.connectFailed(call, this.f136123h.socketAddress(), this.f136123h.proxy(), null, e);
                        if (routeException == null) {
                            routeException = new RouteException(e);
                        } else {
                            routeException.addConnectException(e);
                        }
                        if (z11) {
                            throw routeException;
                        }
                        if (connectionSpecSelector.connectionFailed(e)) {
                            throw routeException;
                        }
                    }
                }
                try {
                    a(connectionSpecSelector, i14, call, eventListener);
                    eventListener.connectEnd(call, this.f136123h.socketAddress(), this.f136123h.proxy(), this.f136127l);
                    break;
                } catch (IOException e12) {
                    e = e12;
                    Util.closeQuietly(this.f136125j);
                    Util.closeQuietly(this.f136124i);
                    this.f136125j = null;
                    this.f136124i = null;
                    this.f136129n = null;
                    this.f136130o = null;
                    this.f136126k = null;
                    this.f136127l = null;
                    this.f136128m = null;
                    eventListener.connectFailed(call, this.f136123h.socketAddress(), this.f136123h.proxy(), null, e);
                    if (routeException == null) {
                        routeException = new RouteException(e);
                    } else {
                        routeException.addConnectException(e);
                    }
                    if (z11) {
                        throw routeException;
                    }
                    if (connectionSpecSelector.connectionFailed(e)) {
                        throw routeException;
                    }
                }
            } catch (IOException e13) {
                e = e13;
            }
        }
        if (this.f136123h.requiresTunnel() && this.f136124i == null) {
            throw new RouteException(new ProtocolException("Too many tunnel connections attempted: 21"));
        }
        if (this.f136128m != null) {
            synchronized (this.f136122g) {
                this.f136119c = this.f136128m.maxConcurrentStreams();
            }
        }
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Connection
    public Handshake handshake() {
        return this.f136126k;
    }

    public boolean isEligible(Address address, Route route) {
        if (this.f136120d.size() >= this.f136119c || this.f136117a || !Internal.f136004a.equalsNonHost(this.f136123h.address(), address)) {
            return false;
        }
        if (address.url().host().equals(route().address().url().host())) {
            return true;
        }
        if (this.f136128m == null || route == null) {
            return false;
        }
        Proxy.Type type = route.proxy().type();
        Proxy.Type type2 = Proxy.Type.DIRECT;
        if (type != type2 || this.f136123h.proxy().type() != type2 || !this.f136123h.socketAddress().equals(route.socketAddress()) || route.address().hostnameVerifier() != OkHostnameVerifier.f136428a || !supportsUrl(address.url())) {
            return false;
        }
        try {
            address.certificatePinner().check(address.url().host(), handshake().peerCertificates());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean isHealthy(boolean z11) {
        if (this.f136125j.isClosed() || this.f136125j.isInputShutdown() || this.f136125j.isOutputShutdown()) {
            return false;
        }
        Http2Connection http2Connection = this.f136128m;
        if (http2Connection != null) {
            return !http2Connection.isShutdown();
        }
        if (z11) {
            try {
                int soTimeout = this.f136125j.getSoTimeout();
                try {
                    this.f136125j.setSoTimeout(1);
                    if (this.f136129n.exhausted()) {
                        this.f136125j.setSoTimeout(soTimeout);
                        return false;
                    }
                    this.f136125j.setSoTimeout(soTimeout);
                    return true;
                } catch (Throwable th2) {
                    this.f136125j.setSoTimeout(soTimeout);
                    throw th2;
                }
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            }
        }
        return true;
    }

    public boolean isMultiplexed() {
        return this.f136128m != null;
    }

    public HttpCodec newCodec(OkHttpClient okHttpClient, Interceptor.Chain chain, StreamAllocation streamAllocation) throws SocketException {
        if (this.f136128m != null) {
            return new Http2Codec(okHttpClient, chain, streamAllocation, this.f136128m);
        }
        this.f136125j.setSoTimeout(chain.readTimeoutMillis());
        Timeout timeout = this.f136129n.timeout();
        long timeoutMillis = chain.readTimeoutMillis();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeout.timeout(timeoutMillis, timeUnit);
        this.f136130o.timeout().timeout(chain.writeTimeoutMillis(), timeUnit);
        return new Http1Codec(okHttpClient, streamAllocation, this.f136129n, this.f136130o);
    }

    public RealWebSocket.Streams newWebSocketStreams(final StreamAllocation streamAllocation) {
        return new RealWebSocket.Streams(true, this.f136129n, this.f136130o) { // from class: com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.RealConnection.1
            @Override // java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                StreamAllocation streamAllocation2 = streamAllocation;
                streamAllocation2.streamFinished(true, streamAllocation2.codec(), -1L, null);
            }
        };
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.http2.Http2Connection.Listener
    public void onSettings(Http2Connection http2Connection) {
        synchronized (this.f136122g) {
            this.f136119c = http2Connection.maxConcurrentStreams();
        }
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.internal.http2.Http2Connection.Listener
    public void onStream(Http2Stream http2Stream) throws IOException {
        http2Stream.close(ErrorCode.REFUSED_STREAM);
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Connection
    public Protocol protocol() {
        return this.f136127l;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Connection
    public Route route() {
        return this.f136123h;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Connection
    public Socket socket() {
        return this.f136125j;
    }

    public boolean supportsUrl(HttpUrl httpUrl) {
        if (httpUrl.port() != this.f136123h.address().url().port()) {
            return false;
        }
        if (httpUrl.host().equals(this.f136123h.address().url().host())) {
            return true;
        }
        return this.f136126k != null && OkHostnameVerifier.f136428a.verify(httpUrl.host(), (X509Certificate) this.f136126k.peerCertificates().get(0));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connection{");
        sb2.append(this.f136123h.address().url().host());
        sb2.append(WorkLog.SEPARATOR_KEY_VALUE);
        sb2.append(this.f136123h.address().url().port());
        sb2.append(", proxy=");
        sb2.append(this.f136123h.proxy());
        sb2.append(" hostAddress=");
        sb2.append(this.f136123h.socketAddress());
        sb2.append(" cipherSuite=");
        Handshake handshake = this.f136126k;
        sb2.append(handshake != null ? handshake.cipherSuite() : "none");
        sb2.append(" protocol=");
        sb2.append(this.f136127l);
        sb2.append('}');
        return sb2.toString();
    }

    private Request a(int i11, int i12, Request request, HttpUrl httpUrl) throws IOException {
        String str = "CONNECT " + Util.hostHeader(httpUrl, true) + " HTTP/1.1";
        while (true) {
            Http1Codec http1Codec = new Http1Codec(null, null, this.f136129n, this.f136130o);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f136129n.timeout().timeout(i11, timeUnit);
            this.f136130o.timeout().timeout(i12, timeUnit);
            http1Codec.writeRequest(request.headers(), str);
            http1Codec.finishRequest();
            Response responseBuild = http1Codec.readResponseHeaders(false).request(request).build();
            long jContentLength = HttpHeaders.contentLength(responseBuild);
            if (jContentLength == -1) {
                jContentLength = 0;
            }
            Source sourceNewFixedLengthSource = http1Codec.newFixedLengthSource(jContentLength);
            Util.skipAll(sourceNewFixedLengthSource, Integer.MAX_VALUE, timeUnit);
            sourceNewFixedLengthSource.close();
            int iCode = responseBuild.code();
            if (iCode == 200) {
                if (this.f136129n.buffer().exhausted() && this.f136130o.buffer().exhausted()) {
                    return null;
                }
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
            if (iCode != 407) {
                throw new IOException("Unexpected response code for CONNECT: " + responseBuild.code());
            }
            Request requestAuthenticate = this.f136123h.address().proxyAuthenticator().authenticate(this.f136123h, responseBuild);
            if (requestAuthenticate == null) {
                throw new IOException("Failed to authenticate with proxy");
            }
            if ("close".equalsIgnoreCase(responseBuild.header("Connection"))) {
                return requestAuthenticate;
            }
            request = requestAuthenticate;
        }
    }

    private void a(int i11) throws IOException {
        this.f136125j.setSoTimeout(0);
        Http2Connection http2ConnectionBuild = new Http2Connection.Builder(true).socket(this.f136125j, this.f136123h.address().url().host(), this.f136129n, this.f136130o).listener(this).pingIntervalMillis(i11).build();
        this.f136128m = http2ConnectionBuild;
        http2ConnectionBuild.start();
    }

    private void a(int i11, int i12, int i13, Call call, EventListener eventListener) throws IOException {
        Request requestA = a();
        HttpUrl httpUrlUrl = requestA.url();
        for (int i14 = 0; i14 < 21; i14++) {
            a(i11, i12, call, eventListener);
            requestA = a(i12, i13, requestA, httpUrlUrl);
            if (requestA == null) {
                return;
            }
            Util.closeQuietly(this.f136124i);
            this.f136124i = null;
            this.f136130o = null;
            this.f136129n = null;
            eventListener.connectEnd(call, this.f136123h.socketAddress(), this.f136123h.proxy(), null);
        }
    }

    private void a(int i11, int i12, Call call, EventListener eventListener) throws IOException {
        Proxy proxy = this.f136123h.proxy();
        this.f136124i = (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.HTTP) ? this.f136123h.address().socketFactory().createSocket() : new Socket(proxy);
        eventListener.connectStart(call, this.f136123h.socketAddress(), proxy);
        this.f136124i.setSoTimeout(i12);
        try {
            Platform.get().connectSocket(this.f136124i, this.f136123h.socketAddress(), i11);
            try {
                this.f136129n = Okio.buffer(Okio.source(this.f136124i));
                this.f136130o = Okio.buffer(Okio.sink(this.f136124i));
            } catch (NullPointerException e11) {
                if ("throw with null exception".equals(e11.getMessage())) {
                    throw new IOException(e11);
                }
            }
        } catch (ConnectException e12) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.f136123h.socketAddress());
            connectException.initCause(e12);
            throw connectException;
        }
    }

    private void a(ConnectionSpecSelector connectionSpecSelector) throws Throwable {
        Address address = this.f136123h.address();
        SSLSocket sSLSocket = null;
        try {
            try {
                SSLSocket sSLSocket2 = (SSLSocket) address.sslSocketFactory().createSocket(this.f136124i, address.url().host(), address.url().port(), true);
                try {
                    ConnectionSpec connectionSpecConfigureSecureSocket = connectionSpecSelector.configureSecureSocket(sSLSocket2);
                    if (connectionSpecConfigureSecureSocket.supportsTlsExtensions()) {
                        Platform.get().configureTlsExtensions(sSLSocket2, address.url().host(), address.protocols());
                    }
                    sSLSocket2.startHandshake();
                    SSLSession session = sSLSocket2.getSession();
                    Handshake handshake = Handshake.get(session);
                    if (address.hostnameVerifier().verify(address.url().host(), session)) {
                        address.certificatePinner().check(address.url().host(), handshake.peerCertificates());
                        String selectedProtocol = connectionSpecConfigureSecureSocket.supportsTlsExtensions() ? Platform.get().getSelectedProtocol(sSLSocket2) : null;
                        this.f136125j = sSLSocket2;
                        this.f136129n = Okio.buffer(Okio.source(sSLSocket2));
                        this.f136130o = Okio.buffer(Okio.sink(this.f136125j));
                        this.f136126k = handshake;
                        this.f136127l = selectedProtocol != null ? Protocol.get(selectedProtocol) : Protocol.HTTP_1_1;
                        Platform.get().afterHandshake(sSLSocket2);
                        return;
                    }
                    List<Certificate> listPeerCertificates = handshake.peerCertificates();
                    if (listPeerCertificates.isEmpty()) {
                        throw new SSLPeerUnverifiedException("Hostname " + address.url().host() + " not verified (no certificates)");
                    }
                    X509Certificate x509Certificate = (X509Certificate) listPeerCertificates.get(0);
                    throw new SSLPeerUnverifiedException("Hostname " + address.url().host() + " not verified:\n    certificate: " + CertificatePinner.pin(x509Certificate) + "\n    DN: " + x509Certificate.getSubjectDN().getName() + "\n    subjectAltNames: " + OkHostnameVerifier.allSubjectAltNames(x509Certificate));
                } catch (AssertionError e11) {
                    e = e11;
                    if (!Util.isAndroidGetsocknameError(e)) {
                        throw e;
                    }
                    throw new IOException(e);
                } catch (Throwable th2) {
                    th = th2;
                    sSLSocket = sSLSocket2;
                    if (sSLSocket != null) {
                        Platform.get().afterHandshake(sSLSocket);
                    }
                    Util.closeQuietly((Socket) sSLSocket);
                    throw th;
                }
            } catch (AssertionError e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    private void a(ConnectionSpecSelector connectionSpecSelector, int i11, Call call, EventListener eventListener) throws Throwable {
        if (this.f136123h.address().sslSocketFactory() != null) {
            eventListener.secureConnectStart(call);
            a(connectionSpecSelector);
            eventListener.secureConnectEnd(call, this.f136126k);
            if (this.f136127l == Protocol.HTTP_2) {
                a(i11);
                return;
            }
            return;
        }
        List<Protocol> listProtocols = this.f136123h.address().protocols();
        Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
        if (!listProtocols.contains(protocol)) {
            this.f136125j = this.f136124i;
            this.f136127l = Protocol.HTTP_1_1;
        } else {
            this.f136125j = this.f136124i;
            this.f136127l = protocol;
            a(i11);
        }
    }
}
