package com.kugou.common.network;

import android.content.Context;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.Pair;
import com.kugou.common.network.exception.ServerFlowControlException;
import com.kugou.common.network.intercept.AbsAckInterceptor;
import com.kugou.common.network.netgate.AckHostConfigEntity;
import com.kugou.common.network.netgate.AckManager;
import com.kugou.common.network.netgate.HostKeyProtocolEntity;
import com.kugou.common.network.networkutils.NetLog;
import com.kugou.common.network.protocol.ISSARequest;
import com.kugou.common.network.protocol.ProtocolFeature;
import com.kugou.common.network.protocol.RequestPackage;
import com.kugou.common.network.protocol.ResponsePackage;
import com.kugou.common.network.proxy.KGHttpProxy;
import com.kugou.common.network.retry.IHttpRetryMode;
import com.kugou.common.network.retry.IRetryStrategy;
import com.kugou.framework.libcommon.NetworkType;
import com.kugou.svplayer.worklog.WorkLog;
import com.tencent.mtt.hippy.adapter.http.HttpHeader;
import java.io.IOException;
import java.io.InputStream;
import java.net.ConnectException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Observable;
import java.util.Observer;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import okhttp3.Call;
import okhttp3.Headers;
import okhttp3.OkHttpClient;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.ProtocolVersion;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.methods.HttpUriRequest;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.ConnectTimeoutException;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.scheme.SocketFactory;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.SingleClientConnManager;
import org.apache.http.message.BasicHeader;
import org.apache.http.params.HttpConnectionParams;
import org.apache.http.params.HttpParams;
import org.apache.http.util.EntityUtils;
import org.chromium.net.UrlRequest;
import org.java_websocket.WebSocket;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbsHttpClient implements Observer {
    protected String A;
    private String B;
    private String C;
    private t D;
    private com.kugou.common.network.retrystatics.d E;
    private IHttpRetryMode F;
    private EnumSet<ProtocolFeature> G;
    private HttpParams H;
    private n I;
    private List<com.kugou.common.network.a> J;
    private com.kugou.common.network.a K;
    private boolean L;
    private boolean M;
    private String N;
    private int O;
    protected SchemeCallBack P;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected HttpClient f101130a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AbsHttpVars f101131b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected i f101132c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected e f101133d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private IRetryStrategy f101134e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private INetworkState f101135f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f101136g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f101137h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f101138i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f101139j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f101140k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f101141l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f101142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f101143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f101144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f101145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private IRequestUrlReceiver f101146q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f101147r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f101148s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f101149t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f101150u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Context f101151v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f101152w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f101153x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private String f101154y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f101155z;

    public interface ICheckChinaIP {
        void a() throws Exception;

        boolean d();
    }

    public interface IContentBytes {
        void a(long j11);
    }

    public interface IHardCodeJsonSchema {
        String a();
    }

    public interface IHeadersHandler {
        boolean a();

        void b(Header[] headerArr);
    }

    public interface IHttpException {
        void f(int i11, String str, int i12, Header[] headerArr);

        void l(int i11, String str, int i12, byte[] bArr);
    }

    public interface IHttpProperty {
        boolean j(Header[] headerArr);

        boolean onContentType(String str);

        boolean onResponseCode(int i11);
    }

    public interface IKugouResTag {
    }

    public interface INoState {
    }

    public interface IRequestUrlReceiver {
        void a(String str, boolean z11);

        void b(String str);

        String c(String str);

        void g(String str);
    }

    public interface IStaticsRequest {
        boolean g();

        boolean n();
    }

    public interface IStreamHandler {
        void b(InputStream inputStream, long j11, IContentBytes iContentBytes) throws Exception;
    }

    public interface IUrlExtension {
        String c();
    }

    private interface ReqCallback {
        void callback() throws Exception;
    }

    public interface SchemeCallBack {
        byte[] a(byte[] bArr, String str);

        byte[] b(byte[] bArr, String str);

        void c(RequestPackage requestPackage, u uVar);
    }

    class a implements ReqCallback {
        final /* synthetic */ int val$nextIndex;
        final /* synthetic */ KGHttpProxy val$proxy;
        final /* synthetic */ u val$requestParams;
        final /* synthetic */ ResponsePackage val$responsePackage;
        final /* synthetic */ List val$retryDetails;
        final /* synthetic */ IHttpRetryMode val$retryMode;
        final /* synthetic */ int val$retrySize;

        a(u uVar, ResponsePackage responsePackage, IHttpRetryMode iHttpRetryMode, KGHttpProxy kGHttpProxy, int i11, int i12, List list) {
            this.val$requestParams = uVar;
            this.val$responsePackage = responsePackage;
            this.val$retryMode = iHttpRetryMode;
            this.val$proxy = kGHttpProxy;
            this.val$nextIndex = i11;
            this.val$retrySize = i12;
            this.val$retryDetails = list;
        }

        @Override // com.kugou.common.network.AbsHttpClient.ReqCallback
        public void callback() throws Exception {
            AbsHttpClient.this.r(this.val$requestParams, this.val$responsePackage, this.val$retryMode, this.val$proxy, this.val$nextIndex, this.val$retrySize, this.val$retryDetails);
        }
    }

    class b implements ReqCallback {
        final /* synthetic */ int val$nextIndex;
        final /* synthetic */ KGHttpProxy val$proxy;
        final /* synthetic */ u val$requestParams;
        final /* synthetic */ IHttpRetryMode val$retryMode;
        final /* synthetic */ int val$retrySize;
        final /* synthetic */ IStreamHandler val$streamHandler;

        b(u uVar, KGHttpProxy kGHttpProxy, IStreamHandler iStreamHandler, IHttpRetryMode iHttpRetryMode, int i11, int i12) {
            this.val$requestParams = uVar;
            this.val$proxy = kGHttpProxy;
            this.val$streamHandler = iStreamHandler;
            this.val$retryMode = iHttpRetryMode;
            this.val$nextIndex = i11;
            this.val$retrySize = i12;
        }

        @Override // com.kugou.common.network.AbsHttpClient.ReqCallback
        public void callback() throws Exception {
            if (AbsHttpClient.this.t0(this.val$requestParams, this.val$proxy, this.val$streamHandler, this.val$retryMode, this.val$nextIndex) == null || this.val$retryMode == null) {
                return;
            }
            AbsHttpClient absHttpClient = AbsHttpClient.this;
            absHttpClient.F = (absHttpClient.G.contains(ProtocolFeature.KEEPALIVE_WITH_RETRY) || AbsHttpClient.this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) ? this.val$retryMode : null;
            this.val$retryMode.h(this.val$retrySize, AbsHttpClient.this.O);
        }
    }

    class c implements IContentBytes {
        c() {
        }

        @Override // com.kugou.common.network.AbsHttpClient.IContentBytes
        public void a(long j11) {
            AbsHttpClient.this.f101142m += j11;
        }
    }

    private class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f101156a;

        private d() {
        }

        /* synthetic */ d(AbsHttpClient absHttpClient, a aVar) {
            this();
        }
    }

    public static class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public UrlRequest f101157a;
    }

    private class f extends DefaultHttpClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f101158a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f101159b;

        public f(String str, int i11) {
            this.f101158a = str;
            this.f101159b = i11;
        }

        @Override // org.apache.http.impl.client.DefaultHttpClient, org.apache.http.impl.client.AbstractHttpClient
        protected ClientConnectionManager createClientConnectionManager() {
            int i11;
            int i12;
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            try {
                h hVar = new h(AbsHttpClient.this, null);
                int i13 = 80;
                if ("http".equals(this.f101158a) && (i12 = this.f101159b) > 0) {
                    i13 = i12;
                }
                schemeRegistry.register(new Scheme("http", hVar, i13));
                g gVar = AbsHttpClient.this.new g(null);
                boolean zEquals = "https".equals(this.f101158a);
                int i14 = WebSocket.DEFAULT_WSS_PORT;
                if (zEquals && (i11 = this.f101159b) > 0) {
                    i14 = i11;
                }
                schemeRegistry.register(new Scheme("https", gVar, i14));
            } catch (KeyManagementException e11) {
                e11.printStackTrace();
            } catch (KeyStoreException e12) {
                e12.printStackTrace();
            } catch (NoSuchAlgorithmException e13) {
                e13.printStackTrace();
            } catch (UnrecoverableKeyException e14) {
                e14.printStackTrace();
            }
            return new SingleClientConnManager(getParams(), schemeRegistry);
        }
    }

    private class g extends SSLSocketFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SSLContext f101160a;

        public g(KeyStore keyStore) throws NoSuchAlgorithmException, UnrecoverableKeyException, KeyManagementException, KeyStoreException {
            super(keyStore);
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            this.f101160a = sSLContext;
            sSLContext.init(null, new TrustManager[]{new p()}, null);
        }

        @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
        public Socket connectSocket(Socket socket, String str, int i11, InetAddress inetAddress, int i12, HttpParams httpParams) throws IOException {
            return super.connectSocket(socket, str, i11, inetAddress, i12, httpParams);
        }

        @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.SocketFactory
        public Socket createSocket() throws IOException {
            return this.f101160a.getSocketFactory().createSocket();
        }

        @Override // org.apache.http.conn.ssl.SSLSocketFactory, org.apache.http.conn.scheme.LayeredSocketFactory
        public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
            InetAddress inetAddress = socket.getInetAddress();
            if (inetAddress == null) {
                inetAddress = InetAddress.getByName(str);
            }
            AbsHttpClient.this.w0(inetAddress);
            Socket socketCreateSocket = this.f101160a.getSocketFactory().createSocket(socket, str, i11, z11);
            AbsHttpClient.this.q0();
            return socketCreateSocket;
        }
    }

    private class h implements SocketFactory {
        private h() {
        }

        @Override // org.apache.http.conn.scheme.SocketFactory
        public Socket connectSocket(Socket socket, String str, int i11, InetAddress inetAddress, int i12, HttpParams httpParams) throws IOException {
            if (socket == null) {
                socket = createSocket();
            }
            if (inetAddress != null || i12 > 0) {
                if (i12 <= 0) {
                    i12 = 0;
                }
                socket.bind(new InetSocketAddress(inetAddress, i12));
            }
            InetAddress byName = InetAddress.getByName(str);
            InetSocketAddress inetSocketAddress = new InetSocketAddress(byName, i11);
            AbsHttpClient.this.w0(byName);
            AbsHttpClient.this.q0();
            try {
                int connectionTimeout = HttpConnectionParams.getConnectionTimeout(httpParams);
                int soTimeout = HttpConnectionParams.getSoTimeout(httpParams);
                socket.connect(inetSocketAddress, connectionTimeout);
                socket.setSoTimeout(soTimeout);
                return socket;
            } catch (SocketTimeoutException unused) {
                throw new ConnectTimeoutException("Connect to " + inetSocketAddress + " timed out");
            }
        }

        @Override // org.apache.http.conn.scheme.SocketFactory
        public Socket createSocket() throws IOException {
            return new Socket();
        }

        @Override // org.apache.http.conn.scheme.SocketFactory
        public boolean isSecure(Socket socket) throws IllegalArgumentException {
            return false;
        }

        /* synthetic */ h(AbsHttpClient absHttpClient, a aVar) {
            this();
        }
    }

    static class i {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f101161a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f101162b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        long f101163c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101164d = false;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        KGHttpProxy f101165e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Call f101166f;

        i() {
        }
    }

    protected AbsHttpClient(Context context, AbsHttpVars absHttpVars) {
        this.f101132c = new i();
        this.f101133d = new e();
        this.f101134e = com.kugou.common.network.retry.l.f();
        this.f101136g = 10000;
        this.f101137h = 10000;
        this.f101139j = false;
        this.f101140k = false;
        this.f101147r = true;
        this.f101148s = false;
        this.f101149t = true;
        this.f101150u = false;
        this.A = null;
        this.B = null;
        this.C = null;
        this.G = EnumSet.noneOf(ProtocolFeature.class);
        this.J = null;
        this.K = null;
        this.L = true;
        this.M = false;
        this.N = "";
        this.O = 0;
        this.P = null;
        this.f101151v = context;
        r0(absHttpVars);
        K();
        if (this.f101131b.k() != null) {
            this.f101134e = this.f101131b.k();
        }
    }

    private List<String> A(List<String> list) {
        com.kugou.common.network.b bVarD;
        String strY;
        if (list != null && !list.isEmpty()) {
            String str = list.get(0);
            String strX = x(str);
            if (TextUtils.isEmpty(strX) || (bVarD = AckManager.d()) == null) {
                return null;
            }
            HostKeyProtocolEntity ackProtocolEntity = bVarD.getAckProtocolEntity(strX);
            String strG = this.f101131b.g(str, ackProtocolEntity != null ? ackProtocolEntity.f101411c : null);
            if (!TextUtils.isEmpty(strG) && (strY = Y(str, strG)) != null && !"".equals(strY) && !strY.equals(str)) {
                ArrayList arrayList = new ArrayList(1);
                arrayList.add(strY);
                return arrayList;
            }
        }
        return null;
    }

    private Pair<String, String> E(IHttpRetryMode iHttpRetryMode) {
        if (iHttpRetryMode == null || iHttpRetryMode.a() == null || TextUtils.isEmpty(iHttpRetryMode.a().f101610d)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(iHttpRetryMode.a().f101610d);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            if (TextUtils.isEmpty(scheme) || TextUtils.isEmpty(host)) {
                return null;
            }
            return new Pair<>(scheme, host);
        } catch (Throwable unused) {
            return null;
        }
    }

    private int F() {
        return u() + C();
    }

    private int G(IHttpRetryMode iHttpRetryMode) {
        AbsHttpVars absHttpVars = this.f101131b;
        if (absHttpVars == null) {
            return 2;
        }
        return (((iHttpRetryMode == null && this.f101138i == 4) || (iHttpRetryMode != null && iHttpRetryMode.g() == null && iHttpRetryMode.f() == 2)) && absHttpVars.s()) ? 4 : 2;
    }

    private List<String> H(RequestPackage requestPackage) {
        com.kugou.common.network.b bVarD = AckManager.d();
        List<String> requestRetryUrls = bVarD == null ? null : bVarD.getRequestRetryUrls(requestPackage);
        if (requestRetryUrls != null && !requestRetryUrls.isEmpty()) {
            return requestRetryUrls;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(requestPackage.getUrl());
        return arrayList;
    }

    private boolean I(Object obj) {
        if (obj instanceof IHeadersHandler) {
            return ((IHeadersHandler) obj).a();
        }
        return false;
    }

    private void J(IHttpRetryMode iHttpRetryMode, u uVar, KGHttpProxy kGHttpProxy, HttpResponse httpResponse, Object obj, int i11, int i12, String str) throws Exception {
        KGHttpProxy kGHttpProxyG = iHttpRetryMode == null ? null : iHttpRetryMode.g();
        if (kGHttpProxyG == null || !kGHttpProxyG.j()) {
            throw new KugouNetException(i12, str);
        }
        KGHttpProxy kGHttpProxyQ = kGHttpProxyG.q(uVar.h(), httpResponse, this.f101130a);
        if (kGHttpProxyQ != null) {
            kGHttpProxyG = kGHttpProxyQ;
        }
        if (kGHttpProxyG.k()) {
            t0(uVar, kGHttpProxy, obj, iHttpRetryMode, i11);
        }
    }

    private void K() {
        String strJ = com.kugou.common.network.networkutils.c.j(this.f101151v);
        if ("wifi".equals(strJ)) {
            this.f101136g = AbsHttpVars.f101167e;
            this.f101137h = AbsHttpVars.f101168f;
        } else if (NetworkType.NET_3G.equals(strJ) || NetworkType.NET_4G.equals(strJ)) {
            this.f101136g = AbsHttpVars.f101169g;
            this.f101137h = AbsHttpVars.f101170h;
        } else {
            this.f101136g = AbsHttpVars.f101171i;
            this.f101137h = AbsHttpVars.f101172j;
        }
    }

    private boolean L(HttpEntity httpEntity) throws IllegalStateException, IOException {
        Header contentEncoding;
        return (httpEntity == null || (contentEncoding = httpEntity.getContentEncoding()) == null || contentEncoding.getValue() == null || !contentEncoding.getValue().toLowerCase(Locale.US).contains("gzip")) ? false : true;
    }

    private boolean O() {
        int i11 = this.f101138i;
        return i11 == 2 || i11 == 1;
    }

    private boolean P(HttpEntity httpEntity) {
        return (httpEntity == null || httpEntity.isRepeatable()) ? false : true;
    }

    private boolean R(String str, IHttpRetryMode iHttpRetryMode) {
        String strX;
        AbsHttpVars absHttpVars = this.f101131b;
        if (absHttpVars == null) {
            return false;
        }
        if (iHttpRetryMode == null || iHttpRetryMode.a() == null) {
            strX = !TextUtils.isEmpty(str) ? x(str) : null;
        } else {
            strX = x(iHttpRetryMode.a().f101610d);
        }
        if (TextUtils.isEmpty(strX)) {
            return false;
        }
        return absHttpVars.D(strX);
    }

    private void S(int i11, String str, int i12, byte[] bArr, Object obj) {
        if (obj instanceof IHttpException) {
            ((IHttpException) obj).l(i11, str, i12, bArr);
        }
    }

    private void T(int i11, String str, int i12, Header[] headerArr, Object obj) {
        if (obj instanceof IHttpException) {
            ((IHttpException) obj).f(i11, str, i12, headerArr);
        }
    }

    private byte[] U(byte[] bArr) {
        byte[] bArr2 = null;
        if (bArr != null && bArr.length != 0) {
            int i11 = 0;
            int iE0 = e0(bArr, 0, "<!--KG_TAG_RES_START-->".getBytes());
            if (iE0 < 0) {
                return null;
            }
            int i12 = iE0 + 23;
            int iE1 = e0(bArr, i12, "<!--KG_TAG_RES_END-->".getBytes());
            if (iE1 >= 0 && iE1 >= i12) {
                int i13 = iE1 - i12;
                bArr2 = new byte[i13];
                while (i11 < i13) {
                    bArr2[i11] = bArr[i12];
                    i11++;
                    i12++;
                }
            }
        }
        return bArr2;
    }

    private void V(@Nullable IHttpRetryMode iHttpRetryMode, Exception exc) {
    }

    private void W(u uVar, HttpResponse httpResponse, Object obj, com.kugou.common.network.retry.q qVar) throws Exception {
        HttpEntity entity = httpResponse.getEntity();
        if (!(obj instanceof ResponsePackage)) {
            if (obj instanceof IStreamHandler) {
                IStreamHandler iStreamHandler = (IStreamHandler) obj;
                if (iStreamHandler instanceof IHeadersHandler) {
                    ((IHeadersHandler) obj).b(httpResponse.getAllHeaders());
                }
                INetworkState iNetworkState = this.f101135f;
                if (iNetworkState != null) {
                    iNetworkState.e();
                }
                iStreamHandler.b((O() && L(entity)) ? new GZIPInputStream(entity.getContent()) : entity.getContent(), entity.getContentLength(), new c());
                INetworkState iNetworkState2 = this.f101135f;
                if (iNetworkState2 != null) {
                    iNetworkState2.i();
                    return;
                }
                return;
            }
            return;
        }
        ResponsePackage responsePackage = (ResponsePackage) obj;
        INetworkState iNetworkState3 = this.f101135f;
        if (iNetworkState3 != null) {
            iNetworkState3.e();
        }
        byte[] byteArray = (O() && L(entity)) ? EntityUtils.toByteArray(new com.kugou.common.network.i(entity)) : EntityUtils.toByteArray(entity);
        int i11 = 0;
        if (qVar != null) {
            String str = new String(byteArray);
            if (str.length() > 50) {
                str = str.substring(0, 50);
            }
            qVar.f101619m.g(str);
        }
        if (byteArray != null) {
            this.f101142m = byteArray.length;
        }
        INetworkState iNetworkState4 = this.f101135f;
        if (iNetworkState4 != null) {
            iNetworkState4.i();
        }
        if (this.f101141l) {
            byte[] bArrU = U(byteArray);
            if (bArrU == null) {
                throw new KugouNetException(3, "No kugou res tag", byteArray);
            }
            byteArray = bArrU;
        }
        if (responsePackage != null && responsePackage.k() != null && !responsePackage.k().a(byteArray)) {
            int iB = responsePackage.k().b();
            StringBuilder sb2 = new StringBuilder("Wrong response type ");
            sb2.append(iB);
            sb2.append(" :");
            if (byteArray != null) {
                int length = byteArray.length;
                while (i11 < length) {
                    sb2.append((int) byteArray[i11]);
                    sb2.append(" ");
                    i11++;
                }
            }
            throw new KugouNetException(4, sb2.toString());
        }
        int statusCode = httpResponse.getStatusLine().getStatusCode();
        if (NetLog.g()) {
            NetLog.a("AbsHttpClient", "responseCode: " + statusCode);
        }
        n nVarF = uVar.f();
        if (nVarF != null && n.f(httpResponse)) {
            i11 = 1;
        }
        if (statusCode == 304) {
            if (nVarF != null) {
                if (NetLog.g()) {
                    NetLog.a("AbsHttpClient", "304: updateCache");
                }
                nVarF.update(uVar, httpResponse);
                byteArray = nVarF.d().f101352g;
            } else {
                NetLog.c("AbsHttpClient", "check it");
            }
        } else if (i11 != 0) {
            try {
                nVarF.g(uVar, byteArray, httpResponse);
                if (NetLog.g()) {
                    NetLog.a("AbsHttpClient", "cache result");
                }
            } catch (Exception unused) {
            }
        }
        if (this.P != null) {
            RequestPackage requestPackageH = uVar.h();
            byteArray = (!(requestPackageH instanceof IHardCodeJsonSchema) || requestPackageH == null) ? this.P.b(byteArray, uVar.e()) : this.P.a(byteArray, ((IHardCodeJsonSchema) requestPackageH).a());
        }
        responsePackage.setContext(byteArray);
    }

    private void X(Object obj, HttpResponse httpResponse) throws Exception {
        if (obj instanceof IHeadersHandler) {
            ((IHeadersHandler) obj).b(httpResponse.getAllHeaders());
        }
        if (obj instanceof IStreamHandler) {
            ((IStreamHandler) obj).b(null, 0L, null);
        }
    }

    private String Y(String str, String str2) {
        String str3;
        String str4;
        try {
            URI uri = new URI(str);
            int port = uri.getPort();
            String rawPath = uri.getRawPath();
            String rawQuery = uri.getRawQuery();
            String rawFragment = uri.getRawFragment();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(uri.getScheme());
            sb2.append("://");
            sb2.append(str2);
            String str5 = "";
            if (port == -1 || port == 80) {
                str3 = "";
            } else {
                str3 = WorkLog.SEPARATOR_KEY_VALUE + port;
            }
            sb2.append(str3);
            if (TextUtils.isEmpty(rawPath)) {
                rawPath = "";
            }
            sb2.append(rawPath);
            if (TextUtils.isEmpty(rawQuery)) {
                str4 = "";
            } else {
                str4 = "?" + rawQuery;
            }
            sb2.append(str4);
            if (!TextUtils.isEmpty(rawFragment)) {
                str5 = "#" + rawFragment;
            }
            sb2.append(str5);
            return sb2.toString();
        } catch (URISyntaxException e11) {
            NetLog.h(e11);
            return null;
        }
    }

    private void a(String str, List<IHttpRetryMode> list) {
        com.kugou.common.network.retry.q qVarA;
        Pair<String, String> pairL;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        String strX = x(str);
        if (TextUtils.isEmpty(strX)) {
            return;
        }
        for (IHttpRetryMode iHttpRetryMode : list) {
            if (iHttpRetryMode != null && (qVarA = iHttpRetryMode.a()) != null) {
                String strX2 = x(qVarA.f101610d);
                if (!TextUtils.isEmpty(strX2) && (pairL = this.f101131b.l(strX, strX2)) != null && !TextUtils.isEmpty(pairL.first) && !TextUtils.isEmpty(pairL.second)) {
                    if (qVarA.f101612f == null) {
                        qVarA.f101612f = new HashMap();
                    }
                    qVarA.f101612f.put(pairL.first, pairL.second);
                }
            }
        }
    }

    public static String b(String str, String str2) {
        if (str == null || TextUtils.isEmpty(str2)) {
            return str;
        }
        if (!str2.startsWith("/")) {
            str2 = "/" + str2;
        }
        if (!str.contains("?")) {
            if (str.endsWith("/")) {
                str = str.substring(0, str.length() - 1);
            }
            return str + str2;
        }
        String[] strArrSplit = str.split("\\?", 2);
        String strSubstring = strArrSplit.length >= 1 ? strArrSplit[0] : "";
        String str3 = strArrSplit.length >= 2 ? strArrSplit[1] : "";
        if (strSubstring.endsWith("/")) {
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        }
        if (!TextUtils.isEmpty(str3)) {
            str3 = "?" + str3;
        }
        return strSubstring + str2 + str3;
    }

    private boolean c(Exception exc, u uVar, Object obj) {
        return this.f101140k && uVar.b() != null && (obj instanceof ResponsePackage) && d(exc) && !com.kugou.common.network.networkutils.c.o(this.f101151v);
    }

    private boolean c0(ReqCallback reqCallback, boolean z11, KGHttpProxy kGHttpProxy) throws Exception {
        nz.g gVarT;
        List<AckHostConfigEntity.UrlHostEntity> ackHostList;
        if (kGHttpProxy == null || (gVarT = kGHttpProxy.t()) == null) {
            return false;
        }
        String strO = kGHttpProxy.o();
        if (!kGHttpProxy.p() || TextUtils.isEmpty(strO) || (ackHostList = AckManager.d().getAckHostList(strO)) == null || ackHostList.size() <= 0) {
            return false;
        }
        for (int i11 = 0; i11 < ackHostList.size(); i11++) {
            AckHostConfigEntity.UrlHostEntity urlHostEntity = ackHostList.get(i11);
            if (urlHostEntity != null && (!z11 || TextUtils.isEmpty(urlHostEntity.f101359b) || urlHostEntity.f101359b.contains("com") || !com.kugou.common.network.retry.m.j(urlHostEntity.f101359b))) {
                gVarT.f162252c = urlHostEntity.f101359b;
                if (urlHostEntity.f101360c != 2) {
                    try {
                        reqCallback.callback();
                        break;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        if (i11 == ackHostList.size() - 1) {
                            throw e11;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return true;
    }

    private boolean d(Exception exc) {
        return (exc instanceof UnknownHostException) || (exc instanceof ConnectException) || (exc instanceof SocketException);
    }

    private void d0(List<com.kugou.common.network.retry.p> list, IHttpRetryMode iHttpRetryMode, long j11, Throwable th2) {
        Pair<String, String> pairE;
        if (list == null || j11 <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j11;
        if (jElapsedRealtime <= 0 || (pairE = E(iHttpRetryMode)) == null) {
            return;
        }
        list.add(new com.kugou.common.network.retry.p(pairE.first, pairE.second, this.f101154y, this.f101138i, th2, jElapsedRealtime, this.f101155z));
    }

    private void e(u uVar, IHttpRetryMode iHttpRetryMode) {
        if (uVar.l()) {
            String strJ = uVar.j();
            if (iHttpRetryMode != null && iHttpRetryMode.a().f101611e != null) {
                strJ = iHttpRetryMode.a().f101611e;
            }
            ((lz.c) uVar.h()).q(strJ);
        }
    }

    private int e0(byte[] bArr, int i11, byte[] bArr2) {
        if (bArr != null && bArr.length != 0 && bArr2 != null && bArr2.length != 0 && bArr.length >= bArr2.length + i11) {
            byte b11 = bArr2[0];
            boolean zV0 = v0(bArr2);
            while (bArr2.length + i11 <= bArr.length) {
                int i12 = i11 + 1;
                if (bArr[i11] == b11) {
                    int i13 = 0;
                    while (i13 < bArr2.length) {
                        int i14 = i11 + i13;
                        if (bArr[i14] != bArr2[i13]) {
                            if (!zV0) {
                                break;
                            }
                            i12 = i14;
                            break;
                        }
                        i13++;
                    }
                    if (i13 == bArr2.length) {
                        return i11;
                    }
                }
                i11 = i12;
            }
        }
        return -1;
    }

    private void f(u uVar) {
        if (uVar.m()) {
            return;
        }
        this.f101131b.J();
    }

    private void f0(RequestPackage requestPackage, ResponsePackage responsePackage, n.b bVar) {
        j(bVar.f101348c, requestPackage);
        t tVar = new t();
        this.D = tVar;
        tVar.f("HTTP-直接缓存");
        this.D.e(0L);
        responsePackage.setContext(bVar.a());
    }

    private boolean g(HttpResponse httpResponse, Object obj) {
        try {
            if (!(obj instanceof IHttpProperty)) {
                return true;
            }
            IHttpProperty iHttpProperty = (IHttpProperty) obj;
            Header[] headers = httpResponse.getHeaders("Content-Type");
            if (headers != null && headers.length != 0) {
                return iHttpProperty.onContentType(headers[0].getValue());
            }
            return iHttpProperty.onContentType(null);
        } catch (Exception e11) {
            e11.printStackTrace();
            return true;
        }
    }

    private void h(Object obj, HttpResponse httpResponse) throws KugouNetException {
        if (!g(httpResponse, obj)) {
            throw new KugouNetException(1, "wrong Content-Type", httpResponse.getHeaders("Content-Type"));
        }
        if (!i(httpResponse.getAllHeaders(), obj)) {
            throw new KugouNetException(5, "disagree HTTP headers", httpResponse.getAllHeaders());
        }
    }

    private boolean i(Header[] headerArr, Object obj) {
        if (obj instanceof IHttpProperty) {
            return ((IHttpProperty) obj).j(headerArr);
        }
        return true;
    }

    private boolean j(int i11, Object obj) {
        if (obj instanceof IHttpProperty) {
            return ((IHttpProperty) obj).onResponseCode(i11);
        }
        return true;
    }

    private void k(RequestPackage requestPackage) throws Exception {
        if (requestPackage instanceof ICheckChinaIP) {
            ((ICheckChinaIP) requestPackage).a();
        }
    }

    private void l() {
        UrlRequest urlRequest = this.f101133d.f101157a;
        if (urlRequest == null || urlRequest.isDone()) {
            return;
        }
        try {
            this.f101133d.f101157a.cancel();
        } catch (Exception unused) {
        }
    }

    private void m() {
        HttpClient httpClient = this.f101130a;
        if (httpClient != null) {
            try {
                httpClient.getConnectionManager().shutdown();
            } catch (AssertionError e11) {
                e11.printStackTrace();
            }
        }
    }

    private void m0(@Nullable IHttpRetryMode iHttpRetryMode, boolean z11) {
        if (AbsHttpVars.f101176n) {
            int iG = 2;
            if (iHttpRetryMode == null) {
                this.f101138i = z11 ? G(null) : 2;
                return;
            }
            int iF = iHttpRetryMode.f();
            if (iF != 0 && iF != 1) {
                if (iF == 2) {
                    if (iHttpRetryMode.g() == null) {
                        iG = z11 ? G(iHttpRetryMode) : 4;
                    }
                    this.f101138i = iG;
                    return;
                } else if (iF != 3) {
                    return;
                }
            }
            this.f101138i = 2;
        }
    }

    private void n() {
        Call call = this.f101132c.f101166f;
        if (call == null || call.isCanceled()) {
            return;
        }
        try {
            this.f101132c.f101166f.cancel();
        } catch (Exception unused) {
        }
    }

    @NonNull
    private HttpResponse o(u uVar, d dVar, IHttpRetryMode iHttpRetryMode, KGHttpProxy kGHttpProxy, int i11) throws Exception {
        HttpUriRequest httpGet;
        String strJ = iHttpRetryMode == null ? uVar.j() : iHttpRetryMode.a().f101610d;
        if (uVar.o()) {
            strJ = b(strJ, ((IUrlExtension) uVar.h()).c());
        }
        t tVar = this.D;
        if (tVar != null) {
            tVar.g(iHttpRetryMode != null ? iHttpRetryMode.b() : 0);
            this.D.f(iHttpRetryMode != null ? iHttpRetryMode.d() : "HTTP-直接URL");
            this.D.h(strJ);
        }
        String strC = uVar.c();
        if (!TextUtils.isEmpty(strC)) {
            StringBuilder sb2 = new StringBuilder(strJ);
            if (strJ.contains("?")) {
                if (!strJ.endsWith("&") && !strJ.endsWith("?")) {
                    sb2.append("&");
                }
                sb2.append((CharSequence) strC, strC.startsWith("?") ? 1 : 0, strC.length());
            } else {
                if (!strC.startsWith("?")) {
                    sb2.append("?");
                }
                sb2.append(strC);
            }
            strJ = sb2.toString();
        }
        if (this.f101141l) {
            strJ = x0(strJ);
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("connect url : ");
        sb3.append(strJ);
        sb3.append(", in retryMode(");
        sb3.append(iHttpRetryMode != null ? Integer.valueOf(iHttpRetryMode.getType()) : "null");
        sb3.append(")");
        NetLog.a("AbsHttpClient", sb3.toString());
        URI uri = new URI(strJ);
        if (dVar != null) {
            dVar.f101156a = strJ;
        }
        if ("GET".equalsIgnoreCase(uVar.i())) {
            IRequestUrlReceiver iRequestUrlReceiver = this.f101146q;
            if (iRequestUrlReceiver != null) {
                iRequestUrlReceiver.b(strJ);
            }
            httpGet = new HttpGet(uri);
        } else {
            IRequestUrlReceiver iRequestUrlReceiver2 = this.f101146q;
            if (iRequestUrlReceiver2 != null) {
                iRequestUrlReceiver2.g(strJ);
            }
            HttpPost httpPost = new HttpPost(uri);
            httpPost.setEntity(uVar.g());
            httpGet = httpPost;
        }
        httpGet.addHeader("User-Agent", uVar.k(this.f101151v, this.f101131b));
        if (!TextUtils.isEmpty(this.A) && this.f101131b.v() && this.L) {
            httpGet.addHeader("KG-THash", this.A);
        }
        if (this.f101131b.i() < 3) {
            httpGet.addHeader("KG-Rec", String.valueOf(this.f101131b.i()));
        }
        if (O()) {
            httpGet.addHeader(HttpHeader.REQ.ACCEPT_ENCODING, "gzip, deflate");
        }
        if (this.f101131b.t() && !Q()) {
            httpGet.addHeader("KG-RC", String.valueOf(i11));
        }
        if (this.f101131b.y()) {
            httpGet.setHeader("KG-FAKE", String.valueOf(this.f101131b.p()));
        }
        if (this.f101131b.x()) {
            String strO = this.f101131b.o();
            if (!TextUtils.isEmpty(strO)) {
                httpGet.setHeader("KG-FAKE-TYPE", strO);
            }
        }
        if (this.f101131b.w()) {
            String strN = this.f101131b.n();
            if (!TextUtils.isEmpty(strN)) {
                httpGet.setHeader("KG-FAKE-SUBTYPE", strN);
            }
        }
        if (this.f101131b.u()) {
            int version = iHttpRetryMode == null ? 32772 : iHttpRetryMode.getVersion();
            int iIdentityHashCode = System.identityHashCode(this);
            httpGet.addHeader("KG-RF", AbsAckInterceptor.h(version, (iIdentityHashCode & 65535) ^ (iIdentityHashCode >>> 16), this.f101131b.d()));
        }
        httpGet.addHeader("KG-RFB", AckManager.d().isInternalTestingUser() ? "1" : "0");
        if (AbsHttpVars.f101174l) {
            httpGet.addHeader("KG-USER-AGENT", this.f101131b.f() + "-kugoumusic-107");
        }
        Header[] headerArrD = uVar.d();
        if (headerArrD != null) {
            for (Header header : headerArrD) {
                httpGet.addHeader(header);
            }
        }
        if (iHttpRetryMode != null && iHttpRetryMode.a().f101612f != null) {
            for (Map.Entry<String, String> entry : iHttpRetryMode.a().f101612f.entrySet()) {
                httpGet.addHeader(entry.getKey(), entry.getValue());
            }
        }
        if (kGHttpProxy != null && kGHttpProxy.j() && kGHttpProxy.s() != null) {
            kGHttpProxy.m(httpGet);
            this.M = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (iHttpRetryMode != null) {
            iHttpRetryMode.a().f101609c = String.valueOf(Math.abs(hashCode()));
            iHttpRetryMode.a().f101614h = jCurrentTimeMillis;
            iHttpRetryMode.a().f101615i = SystemClock.elapsedRealtime();
            iHttpRetryMode.a().f101619m.n(httpGet.getAllHeaders());
        }
        if (this.J != null) {
            com.kugou.common.network.a aVar = new com.kugou.common.network.a();
            this.K = aVar;
            aVar.f101192a = strJ;
        }
        try {
            HttpResponse httpResponseY = y(httpGet, kGHttpProxy, iHttpRetryMode);
            if (iHttpRetryMode != null) {
                iHttpRetryMode.a().f101619m.p(httpResponseY == null ? null : httpResponseY.getAllHeaders());
                iHttpRetryMode.a().f101619m.k(httpGet.getProtocolVersion().toString());
                iHttpRetryMode.a().f101619m.q(v());
                iHttpRetryMode.a().f101619m.h(this.f101153x);
            }
            t tVar2 = this.D;
            if (tVar2 != null) {
                tVar2.e(System.currentTimeMillis() - jCurrentTimeMillis);
            }
            List<com.kugou.common.network.a> list = this.J;
            if (list != null) {
                list.add(this.K);
                this.K = null;
            }
            return httpResponseY;
        } catch (Throwable th2) {
            if (iHttpRetryMode != null) {
                iHttpRetryMode.a().f101619m.p(null);
                iHttpRetryMode.a().f101619m.k(httpGet.getProtocolVersion().toString());
                iHttpRetryMode.a().f101619m.q(v());
                iHttpRetryMode.a().f101619m.h(this.f101153x);
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void q0() {
        if (this.H != null) {
            int i11 = this.f101137h;
            int i12 = this.f101136g;
            if (this.f101144o > 0 && SystemClock.elapsedRealtime() - this.f101145p > this.f101144o) {
                i11 /= 2;
                i12 /= 2;
            }
            HttpConnectionParams.setConnectionTimeout(this.H, i12);
            HttpConnectionParams.setSoTimeout(this.H, i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(u uVar, ResponsePackage<Object> responsePackage, @Nullable IHttpRetryMode iHttpRetryMode, KGHttpProxy kGHttpProxy, int i11, int i12, List<com.kugou.common.network.retry.p> list) throws Exception {
        long j11;
        String strJ = uVar.j();
        if (iHttpRetryMode != null && iHttpRetryMode.a().f101611e != null) {
            strJ = iHttpRetryMode.a().f101611e;
        }
        String str = strJ;
        String strJ2 = iHttpRetryMode == null ? uVar.j() : iHttpRetryMode.a().f101610d;
        String str2 = (iHttpRetryMode == null || iHttpRetryMode.a().f101612f == null) ? null : iHttpRetryMode.a().f101612f.get(HttpHeader.REQ.HOST);
        try {
            this.D = new t();
            com.kugou.common.network.retrystatics.d dVar = this.E;
            if (dVar != null) {
                dVar.d(uVar.i());
                this.E.f(iHttpRetryMode != null ? iHttpRetryMode.getType() : 110, strJ2, str2);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            try {
                HttpResponse httpResponseT0 = t0(uVar, kGHttpProxy, responsePackage, iHttpRetryMode, i11);
                if (httpResponseT0 == null) {
                    return;
                }
                com.kugou.common.network.retrystatics.d dVar2 = this.E;
                if (dVar2 != null) {
                    dVar2.c(httpResponseT0.getStatusLine().getStatusCode());
                    this.E.b(null);
                }
                IRequestUrlReceiver iRequestUrlReceiver = this.f101146q;
                if (iRequestUrlReceiver != null) {
                    iRequestUrlReceiver.a(str, true);
                }
                if (iHttpRetryMode != null) {
                    this.F = (this.G.contains(ProtocolFeature.KEEPALIVE_WITH_RETRY) || this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) ? iHttpRetryMode : null;
                    iHttpRetryMode.h(i12, i11);
                    d0(list, iHttpRetryMode, jElapsedRealtime, null);
                    com.kugou.common.network.retry.q qVarA = iHttpRetryMode.a();
                    if (qVarA == null || !(responsePackage instanceof lz.b)) {
                        return;
                    }
                    ((lz.b) responsePackage).a(qVarA.f101610d);
                }
            } catch (Exception e11) {
                e = e11;
                j11 = jElapsedRealtime;
                this.F = null;
                if (iHttpRetryMode != null) {
                    iHttpRetryMode.e(e, i12, i11);
                    d0(list, iHttpRetryMode, j11, e);
                    com.kugou.common.network.retry.q qVarA2 = iHttpRetryMode.a();
                    if (qVarA2 != null && (responsePackage instanceof lz.b)) {
                        ((lz.b) responsePackage).a(qVarA2.f101610d);
                    }
                }
                com.kugou.common.network.retrystatics.d dVar3 = this.E;
                if (dVar3 != null) {
                    dVar3.b(e);
                }
                IRequestUrlReceiver iRequestUrlReceiver2 = this.f101146q;
                if (iRequestUrlReceiver2 != null) {
                    iRequestUrlReceiver2.a(str, false);
                }
                if (NetLog.g()) {
                    NetLog.d("AbsHttpClient", "doRequest failed. \n", e);
                }
                throw e;
            }
        } catch (Exception e12) {
            e = e12;
            j11 = 0;
        }
    }

    private HttpResponse s0(u uVar, IHttpRetryMode iHttpRetryMode, KGHttpProxy kGHttpProxy, int i11, HttpResponse httpResponse, d dVar, com.kugou.common.network.intercept.e eVar, Header header) throws Exception {
        if (eVar.b().tryLock()) {
            eVar.g();
            if (eVar.f(uVar.h().getUrl(), header.getValue(), eVar.c())) {
                Headers headers = eVar.c().getHeaders();
                if (headers != null) {
                    uVar.a(new BasicHeader("VerifyData", headers.get("VerifyData")));
                }
                HttpResponse httpResponseO = o(uVar, dVar, iHttpRetryMode, kGHttpProxy, i11);
                Header[] allHeaders = httpResponseO.getAllHeaders();
                HttpResponse httpResponseS0 = httpResponseO;
                for (Header header2 : allHeaders) {
                    if ("SSA-CODE".equalsIgnoreCase(header2.getName())) {
                        httpResponseS0 = s0(uVar, iHttpRetryMode, kGHttpProxy, i11, httpResponseS0, dVar, eVar, header2);
                    }
                }
                return httpResponseS0;
            }
        } else {
            eVar.b().lock();
            boolean zD = eVar.d();
            eVar.b().unlock();
            if (zD) {
                return o(uVar, dVar, iHttpRetryMode, kGHttpProxy, i11);
            }
        }
        return httpResponse;
    }

    private void t() {
        if (this.f101136g < 10000 || this.f101137h < 10000) {
            NetLog.b("the timeout value was set too short!");
        }
        if (this.f101136g <= 0) {
            this.f101136g = 5000;
        }
        if (this.f101137h <= 0) {
            this.f101137h = 5000;
        }
        i iVar = this.f101132c;
        iVar.f101161a = this.f101136g;
        int i11 = this.f101137h;
        iVar.f101162b = i11;
        iVar.f101163c = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:87:0x01cf A[Catch: all -> 0x00b9, Exception -> 0x00bc, Error -> 0x00c0, TRY_LEAVE, TryCatch #0 {Error -> 0x00c0, blocks: (B:10:0x0052, B:11:0x005e, B:13:0x0066, B:15:0x0072, B:17:0x007c, B:19:0x0082, B:21:0x008b, B:23:0x0099, B:25:0x00b4, B:35:0x00cd, B:38:0x00db, B:40:0x00df, B:41:0x00e2, B:43:0x00ec, B:44:0x0103, B:50:0x0111, B:53:0x0118, B:57:0x0120, B:59:0x0126, B:61:0x012a, B:63:0x0138, B:64:0x014a, B:85:0x01cb, B:87:0x01cf, B:69:0x0153, B:71:0x015d, B:72:0x016f, B:75:0x0189, B:78:0x0194, B:79:0x01a8, B:82:0x01c2, B:84:0x01c8, B:97:0x01f7, B:98:0x01fc), top: B:132:0x0052, outer: #4 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01ef  */
    @Nullable
    public HttpResponse t0(u uVar, KGHttpProxy kGHttpProxy, Object obj, IHttpRetryMode iHttpRetryMode, int i11) throws Exception {
        int i12;
        int i13;
        int i14;
        HttpResponse httpResponse;
        HttpResponse httpResponse2;
        INetworkState iNetworkState;
        com.kugou.common.network.retry.q qVarA;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("start retryMode = ");
        sb2.append(iHttpRetryMode != null ? iHttpRetryMode : "null");
        NetLog.a("AbsHttpClient", sb2.toString());
        p(uVar, iHttpRetryMode);
        NetModeControler.a().addObserver(this);
        this.f101142m = 0L;
        f(uVar);
        e(uVar, iHttpRetryMode);
        INetworkState iNetworkState2 = this.f101135f;
        if (iNetworkState2 != null) {
            iNetworkState2.m();
        }
        d dVar = new d(this, null);
        try {
            try {
                try {
                    HttpResponse httpResponseO = o(uVar, dVar, iHttpRetryMode, kGHttpProxy, i11);
                    int statusCode = httpResponseO.getStatusLine().getStatusCode();
                    try {
                        if (!(uVar.h() instanceof ISSARequest) || !((ISSARequest) uVar.h()).h() || com.kugou.common.network.intercept.e.a().c() == null || httpResponseO.getAllHeaders() == null) {
                            i14 = statusCode;
                            httpResponse = httpResponseO;
                        } else {
                            Header[] allHeaders = httpResponseO.getAllHeaders();
                            int length = allHeaders.length;
                            HttpResponse httpResponseS0 = httpResponseO;
                            int i15 = 0;
                            while (i15 < length) {
                                Header header = allHeaders[i15];
                                if ("SSA-CODE".equalsIgnoreCase(header.getName())) {
                                    i13 = statusCode;
                                    try {
                                        httpResponseS0 = s0(uVar, iHttpRetryMode, kGHttpProxy, i11, httpResponseS0, dVar, com.kugou.common.network.intercept.e.a(), header);
                                    } catch (Exception e11) {
                                        e = e11;
                                        i12 = i13;
                                        if (e instanceof KugouNetException) {
                                            KugouNetException kugouNetException = (KugouNetException) e;
                                            if (kugouNetException.getHeaders() != null) {
                                                T(kugouNetException.getError(), dVar.f101156a, i12, kugouNetException.getHeaders(), obj);
                                            }
                                            throw kugouNetException;
                                        }
                                        if (!c(e, uVar, obj)) {
                                            throw e;
                                        }
                                        f0(uVar.h(), (ResponsePackage) obj, uVar.b());
                                        if (!this.G.contains(ProtocolFeature.KEEPALIVE_WITH_RETRY) && !this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) {
                                            u0();
                                        }
                                        if (uVar.m()) {
                                            return null;
                                        }
                                        this.f101131b.K(this.f101142m);
                                        return null;
                                    }
                                } else {
                                    i13 = statusCode;
                                }
                                i15++;
                                statusCode = i13;
                                length = length;
                                allHeaders = allHeaders;
                            }
                            i14 = statusCode;
                            httpResponse = httpResponseS0;
                        }
                        INetworkState iNetworkState3 = this.f101135f;
                        if (iNetworkState3 != null) {
                            iNetworkState3.d(i14);
                        }
                        String reasonPhrase = httpResponse.getStatusLine().getReasonPhrase();
                        if (iHttpRetryMode != null) {
                            iHttpRetryMode.a().f101616j = SystemClock.elapsedRealtime() - iHttpRetryMode.a().f101615i;
                            iHttpRetryMode.a().f101617k = i14;
                        }
                        if (!j(i14, obj) || (i14 != 200 && i14 != 206)) {
                            if (i14 < 600) {
                                httpResponse2 = httpResponse;
                                if (i14 != 304 || !I(obj)) {
                                    throw new KugouNetException(i14, reasonPhrase);
                                }
                                X(obj, httpResponse2);
                            } else if (i14 < 700) {
                                if (x.e().h(httpResponse)) {
                                    x.e().a(this.N, x.e().d(httpResponse));
                                } else {
                                    httpResponse2 = httpResponse;
                                    J(iHttpRetryMode, uVar, kGHttpProxy, httpResponse, obj, i11, i14, reasonPhrase);
                                }
                            } else if (i14 >= 800 || !x.e().h(httpResponse)) {
                                httpResponse2 = httpResponse;
                                J(iHttpRetryMode, uVar, kGHttpProxy, httpResponse, obj, i11, i14, reasonPhrase);
                            }
                            iNetworkState = this.f101135f;
                            if (iNetworkState != null) {
                                iNetworkState.onStop();
                            }
                            if (!this.G.contains(ProtocolFeature.KEEPALIVE_WITH_RETRY) && !this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) {
                                u0();
                            }
                            if (!uVar.m()) {
                                this.f101131b.K(this.f101142m);
                            }
                            return httpResponse2;
                        }
                        h(obj, httpResponse);
                        if (obj != null) {
                            if (iHttpRetryMode != null) {
                                try {
                                    qVarA = iHttpRetryMode.a();
                                } catch (Exception e12) {
                                    if (e12 instanceof KugouNetException) {
                                        NetLog.d("AbsHttpClient", "read data failed. \n", e12);
                                        KugouNetException kugouNetException2 = (KugouNetException) e12;
                                        if (kugouNetException2.getData() != null) {
                                            S(kugouNetException2.getError(), dVar.f101156a, i14, kugouNetException2.getData(), obj);
                                        }
                                    }
                                    throw e12;
                                }
                            } else {
                                qVarA = null;
                            }
                            W(uVar, httpResponse, obj, qVarA);
                        }
                        httpResponse2 = httpResponse;
                        iNetworkState = this.f101135f;
                        if (iNetworkState != null) {
                            iNetworkState.onStop();
                        }
                        if (!this.G.contains(ProtocolFeature.KEEPALIVE_WITH_RETRY)) {
                            u0();
                        }
                        if (!uVar.m()) {
                            this.f101131b.K(this.f101142m);
                        }
                        return httpResponse2;
                    } catch (Exception e13) {
                        e = e13;
                        i13 = statusCode;
                    }
                } catch (Error e14) {
                    throw new KugouNetException(e14);
                }
            } catch (Exception e15) {
                e = e15;
                i12 = 0;
            }
        } catch (Throwable th2) {
            if (!this.G.contains(ProtocolFeature.KEEPALIVE_WITH_RETRY) && !this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) {
                u0();
            }
            if (!uVar.m()) {
                this.f101131b.K(this.f101142m);
            }
            throw th2;
        }
    }

    private boolean v0(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return false;
        }
        if (bArr.length == 1) {
            return true;
        }
        byte b11 = bArr[0];
        for (int i11 = 1; i11 < bArr.length; i11++) {
            if (bArr[i11] == b11) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w0(@NonNull InetAddress inetAddress) {
        String hostAddress = inetAddress.getHostAddress();
        this.f101152w = hostAddress;
        if (this.B == null) {
            this.B = hostAddress;
        }
        this.C = hostAddress;
        com.kugou.common.network.a aVar = this.K;
        if (aVar != null) {
            aVar.f101193b = hostAddress;
        }
    }

    private String x(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                return uri.getHost();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String x0(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str + (str.indexOf(63) >= 0 ? '&' : '?') + "with_res_tag=1";
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x003f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x005c  */
    /* JADX WARN: Code duplicated, block: B:31:0x006a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0072  */
    /* JADX WARN: Code duplicated, block: B:35:0x0078  */
    /* JADX WARN: Code duplicated, block: B:36:0x008f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0093  */
    /* JADX WARN: Code duplicated, block: B:64:0x0118 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x011a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0181  */
    /* JADX WARN: Code duplicated, block: B:76:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    private HttpResponse y(@NonNull HttpUriRequest httpUriRequest, KGHttpProxy kGHttpProxy, IHttpRetryMode iHttpRetryMode) throws IOException {
        boolean zD;
        int iF;
        boolean z11;
        int i11;
        String host;
        boolean zEqualsIgnoreCase;
        HttpResponse httpResponseC;
        ProtocolVersion protocolVersion;
        byte[] bArr = iHttpRetryMode == null ? null : iHttpRetryMode.a().f101618l;
        if (httpUriRequest.getURI() != null) {
            zD = this.f101131b.D(httpUriRequest.getURI().getHost());
            if (zD) {
                iF = this.f101131b.m();
                z11 = iF > 0;
                i11 = this.f101138i;
                if (i11 == 1) {
                    return this.f101130a.execute(httpUriRequest);
                }
                if (i11 != 2) {
                    if (i11 != 4) {
                        throw new UnsupportedOperationException("not support this network mode now!");
                    }
                    com.kugou.common.network.quic.b.d().a(this.f101151v, true);
                    com.kugou.common.network.quic.a aVar = new com.kugou.common.network.quic.a();
                    if (!z11) {
                        iF = F();
                    }
                    httpResponseC = aVar.c(iF, this.f101133d, httpUriRequest, zD);
                    if (httpResponseC != null || (protocolVersion = httpResponseC.getProtocolVersion()) == null) {
                        return httpResponseC;
                    }
                    this.f101155z = protocolVersion.getProtocol();
                    return httpResponseC;
                }
                if (httpUriRequest.getURI() != null) {
                    zEqualsIgnoreCase = "https".equalsIgnoreCase(httpUriRequest.getURI().getScheme());
                    host = httpUriRequest.getURI().getHost();
                } else {
                    host = null;
                    zEqualsIgnoreCase = false;
                }
                if (kGHttpProxy == null && kGHttpProxy.t() != null) {
                    nz.g gVarT = kGHttpProxy.t();
                    Header[] allHeaders = gVarT.f162257h.getAllHeaders();
                    if (allHeaders != null && allHeaders.length > 0) {
                        Header[] headers = httpUriRequest.getHeaders(HttpHeader.REQ.HOST);
                        if (headers == null || headers.length <= 0) {
                            httpUriRequest.addHeader("X-Real-Host", gVarT.f162255f);
                        } else {
                            httpUriRequest.addHeader("X-Real-Host", headers[0].getValue());
                        }
                        Header[] allHeaders2 = httpUriRequest.getAllHeaders();
                        URI uri = httpUriRequest.getURI();
                        String str = TextUtils.isEmpty(gVarT.f162252c) ? gVarT.f162256g : gVarT.f162252c;
                        String strB = com.kugou.common.network.netgate.j.b(uri.toString(), gVarT.c(zEqualsIgnoreCase), str);
                        if (httpUriRequest instanceof HttpGet) {
                            httpUriRequest = new HttpGet(strB);
                        } else if (httpUriRequest instanceof HttpPost) {
                            HttpPost httpPost = new HttpPost(strB);
                            httpPost.setEntity(((HttpPost) httpUriRequest).getEntity());
                            httpUriRequest = httpPost;
                        }
                        httpUriRequest.setHeaders((Header[]) com.kugou.common.network.networkutils.c.b(allHeaders, allHeaders2));
                        if (iHttpRetryMode != null) {
                            iHttpRetryMode.a().f101619m.j(str);
                        }
                    }
                    kGHttpProxy = null;
                } else if (iHttpRetryMode != null) {
                    iHttpRetryMode.a().f101619m.j(host);
                }
                OkHttpClient okHttpClientD = q.d(host);
                try {
                    t();
                    s(this.f101147r, kGHttpProxy);
                    return new r(okHttpClientD).c(this.f101132c, httpUriRequest, bArr);
                } finally {
                    this.f101152w = q.f101537e.get();
                    this.f101153x = TextUtils.equals(q.f101538f.get(), "1");
                    this.f101154y = q.f101539g.get();
                }
            }
            i11 = this.f101138i;
            if (i11 == 1) {
                return this.f101130a.execute(httpUriRequest);
            }
            if (i11 != 2) {
                if (i11 != 4) {
                    throw new UnsupportedOperationException("not support this network mode now!");
                }
                com.kugou.common.network.quic.b.d().a(this.f101151v, true);
                com.kugou.common.network.quic.a aVar2 = new com.kugou.common.network.quic.a();
                if (!z11) {
                    iF = F();
                }
                httpResponseC = aVar2.c(iF, this.f101133d, httpUriRequest, zD);
                if (httpResponseC != null) {
                    return httpResponseC;
                }
                return httpResponseC;
            }
            if (httpUriRequest.getURI() != null) {
                zEqualsIgnoreCase = "https".equalsIgnoreCase(httpUriRequest.getURI().getScheme());
                host = httpUriRequest.getURI().getHost();
            } else {
                host = null;
                zEqualsIgnoreCase = false;
            }
            if (kGHttpProxy == null) {
                if (iHttpRetryMode != null) {
                    iHttpRetryMode.a().f101619m.j(host);
                }
            } else if (iHttpRetryMode != null) {
                iHttpRetryMode.a().f101619m.j(host);
            }
            OkHttpClient okHttpClientD2 = q.d(host);
            t();
            s(this.f101147r, kGHttpProxy);
            return new r(okHttpClientD2).c(this.f101132c, httpUriRequest, bArr);
        }
        zD = false;
        iF = 0;
        i11 = this.f101138i;
        if (i11 == 1) {
            return this.f101130a.execute(httpUriRequest);
        }
        if (i11 != 2) {
            if (i11 != 4) {
                throw new UnsupportedOperationException("not support this network mode now!");
            }
            com.kugou.common.network.quic.b.d().a(this.f101151v, true);
            com.kugou.common.network.quic.a aVar3 = new com.kugou.common.network.quic.a();
            if (!z11) {
                iF = F();
            }
            httpResponseC = aVar3.c(iF, this.f101133d, httpUriRequest, zD);
            if (httpResponseC != null) {
                return httpResponseC;
            }
            return httpResponseC;
        }
        if (httpUriRequest.getURI() != null) {
            zEqualsIgnoreCase = "https".equalsIgnoreCase(httpUriRequest.getURI().getScheme());
            host = httpUriRequest.getURI().getHost();
        } else {
            host = null;
            zEqualsIgnoreCase = false;
        }
        if (kGHttpProxy == null) {
            if (iHttpRetryMode != null) {
                iHttpRetryMode.a().f101619m.j(host);
            }
        } else if (iHttpRetryMode != null) {
            iHttpRetryMode.a().f101619m.j(host);
        }
        OkHttpClient okHttpClientD3 = q.d(host);
        t();
        s(this.f101147r, kGHttpProxy);
        return new r(okHttpClientD3).c(this.f101132c, httpUriRequest, bArr);
    }

    public long B() {
        return this.f101142m;
    }

    public int C() {
        return this.f101137h;
    }

    public t D() {
        return this.D;
    }

    public boolean M() {
        return this.M;
    }

    public boolean N() {
        return this.L;
    }

    public boolean Q() {
        return false;
    }

    public void Z(RequestPackage requestPackage, ResponsePackage<Object> responsePackage) throws Exception {
        com.kugou.common.network.retrystatics.d dVar;
        boolean z11;
        List<IHttpRetryMode> listD;
        com.kugou.common.network.retrystatics.d dVar2;
        int i11;
        List<IHttpRetryMode> list;
        com.kugou.common.network.retrystatics.d dVar3;
        EnumSet<ProtocolFeature> enumSet = this.G;
        ProtocolFeature protocolFeature = ProtocolFeature.KEEPALIVE_WITH_RETRY;
        if ((enumSet.contains(protocolFeature) || this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) && this.f101143n != Thread.currentThread().getId()) {
            throw new ThreadNotSafeException("Client instance not share between threads");
        }
        if (!this.f101148s && !this.f101131b.A() && requestPackage != null && AckManager.d().checkOnline(requestPackage.getUrl()) && com.kugou.common.network.networkutils.c.o(this.f101151v)) {
            NetLog.c("AbsHttpClient", "Network is offline-mode");
            throw new IllegalStateException("network is offline-mode");
        }
        u uVar = new u(requestPackage);
        SchemeCallBack schemeCallBack = this.P;
        if (schemeCallBack != null) {
            schemeCallBack.c(requestPackage, uVar);
        }
        this.f101145p = SystemClock.elapsedRealtime();
        if (this.F == null) {
            k(requestPackage);
        }
        if (!uVar.n() && this.f101131b.C()) {
            com.kugou.common.network.retrystatics.d dVarB = this.f101134e.b(this.f101151v);
            this.E = dVarB;
            dVarB.a(requestPackage);
        }
        if (requestPackage instanceof IKugouResTag) {
            this.f101141l = AbsHttpVars.f101173k;
        }
        if (NetLog.g()) {
            NetLog.c("AbsHttpClient", "request start.");
        }
        if (this.I != null && uVar.i().equalsIgnoreCase("GET")) {
            if (NetLog.g()) {
                NetLog.a("AbsHttpClient", "needCheckCache");
            }
            n.b bVarC = this.I.c(uVar);
            if (bVarC != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                com.kugou.common.network.cache.a aVar = new com.kugou.common.network.cache.a(bVarC);
                if (aVar.a(jCurrentTimeMillis)) {
                    if (NetLog.g()) {
                        NetLog.a("AbsHttpClient", "local cache only");
                    }
                    f0(requestPackage, responsePackage, bVarC);
                    return;
                }
                if (NetLog.g()) {
                    NetLog.a("AbsHttpClient", "needRefreshCache");
                }
                Header headerB = aVar.b();
                if (headerB != null) {
                    uVar.a(headerB);
                }
                if (NetLog.g()) {
                    NetLog.a("AbsHttpClient", "isExpired cache" + uVar);
                }
                uVar.p(bVarC);
            }
            uVar.q(this.I);
        }
        this.f101134e.c(requestPackage, responsePackage, this);
        ArrayList arrayList = new ArrayList();
        try {
            List<String> listH = H(requestPackage);
            if (listH != null && !listH.isEmpty()) {
                this.N = listH.get(0);
                if (x.e().f(this.N)) {
                    throw new ServerFlowControlException("服务端流量控制");
                }
            }
            List<String> listA = A(listH);
            int i12 = 1;
            if (listA == null || listA.isEmpty()) {
                z11 = false;
            } else {
                listH = listA;
                z11 = true;
            }
            if (!this.f101149t || (listD = this.f101134e.d(listH, this.f101147r, this.f101131b)) == null || listD.size() == 0) {
                listD = com.kugou.common.network.retry.l.f().d(listH, this.f101147r, this.f101131b);
            }
            if (z11) {
                a(requestPackage.getUrl(), listD);
            }
            if (this.F != null) {
                if (this.G.contains(protocolFeature)) {
                    listD.add(0, this.F);
                } else if (this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) {
                    listD = new ArrayList<>();
                    listD.add(this.F);
                }
            }
            List<IHttpRetryMode> list2 = listD;
            int size = P(uVar.g()) ? 1 : list2.size();
            this.O = 0;
            int i13 = 0;
            while (i13 < size) {
                try {
                    this.O += i12;
                    IHttpRetryMode iHttpRetryMode = list2.get(i13);
                    m0(iHttpRetryMode, R(uVar.j(), iHttpRetryMode));
                    if (NetLog.g()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("retry count : ");
                        sb2.append(i13 + 1);
                        sb2.append(", ");
                        sb2.append(iHttpRetryMode == null ? "null" : iHttpRetryMode.toString());
                        NetLog.a("ACKRetryStrategy", sb2.toString());
                    }
                    KGHttpProxy kGHttpProxyG = (iHttpRetryMode == null || (iHttpRetryMode instanceof com.kugou.common.network.retry.c)) ? null : iHttpRetryMode.g();
                    try {
                        a aVar2 = new a(uVar, responsePackage, iHttpRetryMode, kGHttpProxyG, i13 + 1, size, arrayList);
                        if (!c0(aVar2, com.kugou.common.network.retry.m.i(uVar.j()), kGHttpProxyG)) {
                            aVar2.callback();
                            break;
                        }
                        if (!uVar.n() && (dVar3 = this.E) != null) {
                            this.f101131b.F(dVar3);
                        }
                        this.J = null;
                        this.K = null;
                        if (responsePackage instanceof lz.b) {
                            ((lz.b) responsePackage).b(arrayList);
                            return;
                        }
                        return;
                    } catch (Exception e11) {
                        e = e11;
                        if (NetLog.g()) {
                            i11 = i13;
                            list = list2;
                            V(list.get(i11), e);
                        } else {
                            i11 = i13;
                            list = list2;
                        }
                        if (i11 == size - 1) {
                            throw e;
                        }
                        i13 = i11 + 1;
                        list2 = list;
                        size = size;
                        i12 = 1;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            }
            if (!uVar.n() && (dVar2 = this.E) != null) {
                this.f101131b.F(dVar2);
            }
            this.J = null;
            this.K = null;
            if (responsePackage instanceof lz.b) {
                ((lz.b) responsePackage).b(arrayList);
            }
        } catch (Throwable th2) {
            if (!uVar.n() && (dVar = this.E) != null) {
                this.f101131b.F(dVar);
            }
            this.J = null;
            this.K = null;
            if (responsePackage instanceof lz.b) {
                ((lz.b) responsePackage).b(arrayList);
            }
            throw th2;
        }
    }

    public void a0(RequestPackage requestPackage, IStreamHandler iStreamHandler) throws Exception {
        boolean z11;
        int i11;
        int i12;
        EnumSet<ProtocolFeature> enumSet = this.G;
        ProtocolFeature protocolFeature = ProtocolFeature.KEEPALIVE_WITH_RETRY;
        if ((enumSet.contains(protocolFeature) || this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) && this.f101143n != Thread.currentThread().getId()) {
            throw new ThreadNotSafeException("Client instance not share between threads");
        }
        if (this.f101131b.A()) {
            u uVar = new u(requestPackage);
            this.f101145p = SystemClock.elapsedRealtime();
            if (this.F == null) {
                k(requestPackage);
            }
            NetLog.c("AbsHttpClient", "requestWithWatch start.");
            this.f101134e.a(requestPackage, iStreamHandler, this);
            try {
                try {
                    List<String> listH = H(requestPackage);
                    if (listH != null && !listH.isEmpty()) {
                        this.N = listH.get(0);
                        if (x.e().f(this.N)) {
                            throw new ServerFlowControlException("服务端流量控制");
                        }
                    }
                    List<String> listA = A(listH);
                    int i13 = 1;
                    if (listA == null || listA.isEmpty()) {
                        z11 = false;
                    } else {
                        listH = listA;
                        z11 = true;
                    }
                    List<IHttpRetryMode> listD = this.f101134e.d(listH, this.f101147r, this.f101131b);
                    if (listD == null || listD.size() == 0) {
                        listD = com.kugou.common.network.retry.l.f().d(listH, this.f101147r, this.f101131b);
                    }
                    if (z11) {
                        a(requestPackage.getUrl(), listD);
                    }
                    if (this.F != null) {
                        if (this.G.contains(protocolFeature)) {
                            listD.add(0, this.F);
                        } else if (this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY)) {
                            listD = new ArrayList<>();
                            listD.add(this.F);
                        }
                    }
                    List<IHttpRetryMode> list = listD;
                    int size = P(uVar.g()) ? 1 : list.size();
                    this.O = 0;
                    int i14 = 0;
                    while (i14 < size) {
                        IHttpRetryMode iHttpRetryMode = list.get(i14);
                        try {
                            this.O += i13;
                            m0(iHttpRetryMode, R(uVar.j(), iHttpRetryMode));
                            KGHttpProxy kGHttpProxyG = (iHttpRetryMode == null || (iHttpRetryMode instanceof com.kugou.common.network.retry.c)) ? null : iHttpRetryMode.g();
                            try {
                                b bVar = new b(uVar, kGHttpProxyG, iStreamHandler, iHttpRetryMode, i14 + 1, size);
                                if (!c0(bVar, com.kugou.common.network.retry.m.i(uVar.j()), kGHttpProxyG)) {
                                    bVar.callback();
                                    break;
                                } else {
                                    this.J = null;
                                    this.K = null;
                                    return;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                this.F = null;
                                if (iHttpRetryMode != null) {
                                    i11 = size;
                                    iHttpRetryMode.e(e, i11, this.O);
                                } else {
                                    i11 = size;
                                }
                                if (NetLog.g()) {
                                    i12 = i14;
                                    V(list.get(i12), e);
                                } else {
                                    i12 = i14;
                                }
                                if (i12 == i11 - 1) {
                                    throw e;
                                }
                                i14 = i12 + 1;
                                size = i11;
                                i13 = 1;
                            }
                        } catch (Exception e12) {
                            e = e12;
                        }
                    }
                    this.J = null;
                    this.K = null;
                } catch (Exception e13) {
                    NetLog.d("AbsHttpClient", "requestWithWatch failed. \n", e13);
                    throw e13;
                }
            } catch (Throwable th2) {
                this.J = null;
                this.K = null;
                throw th2;
            }
        }
    }

    public void b0(int i11, int i12) {
        this.f101139j = true;
        this.f101136g = i11;
        this.f101137h = i12;
    }

    public void g0(boolean z11) {
        this.f101147r = z11;
    }

    public void h0(int i11) {
        this.f101139j = true;
        this.f101136g = i11;
    }

    public void i0(boolean z11) {
        this.f101149t = z11;
    }

    public void j0(int i11) {
        if (i11 < 0) {
            NetLog.c("AbsHttpClient", "MaxWaitDuration not allow < 0");
        } else {
            this.f101144o = i11;
        }
    }

    public void k0(boolean z11) {
        this.L = z11;
    }

    public void l0(int i11) {
        this.f101138i = i11;
    }

    public void n0(INetworkState iNetworkState) {
        this.f101135f = iNetworkState;
    }

    public void o0(int i11) {
        this.f101139j = true;
        this.f101137h = i11;
    }

    public void p(u uVar, IHttpRetryMode iHttpRetryMode) {
        URI uri;
        if (this.f101130a == null || !(this.G.contains(ProtocolFeature.KEEPALIVE_WITH_RETRY) || this.G.contains(ProtocolFeature.KEEPALIVE_WITHOUT_RETRY))) {
            if (iHttpRetryMode != null) {
                try {
                    uri = iHttpRetryMode.a() == null ? new URI(uVar.j()) : new URI(iHttpRetryMode.a().f101610d);
                } catch (URISyntaxException e11) {
                    NetLog.c("AbsHttpClient", "retrymode url syntax exception + " + e11.getMessage());
                    return;
                }
            }
            f fVar = new f(uri.getScheme(), uri.getPort());
            HttpParams params = fVar.getParams();
            this.H = params;
            params.setParameter("http.protocol.expect-continue", Boolean.FALSE);
            if (iHttpRetryMode != null && iHttpRetryMode.g() != null && !(iHttpRetryMode instanceof com.kugou.common.network.retry.c)) {
                this.H.setParameter("http.route.default-proxy", iHttpRetryMode.g().s());
            }
            q0();
            this.f101130a = fVar;
        }
    }

    public void p0(IRequestUrlReceiver iRequestUrlReceiver) {
        this.f101146q = iRequestUrlReceiver;
    }

    public void q(boolean z11) {
        this.f101148s = z11;
    }

    public void r0(AbsHttpVars absHttpVars) {
        if (absHttpVars == null) {
            throw new NullPointerException("AbsHttpVars must not be null");
        }
        this.f101131b = absHttpVars;
        this.f101138i = AbsHttpVars.f101175m;
        NetLog.f(absHttpVars.c());
    }

    protected void s(boolean z11, KGHttpProxy kGHttpProxy) {
        i iVar = this.f101132c;
        iVar.f101164d = z11;
        iVar.f101165e = kGHttpProxy;
    }

    public int u() {
        return this.f101136g;
    }

    public void u0() {
        int i11 = this.f101138i;
        if (i11 == 1) {
            m();
        } else if (i11 == 2) {
            n();
        } else {
            if (i11 != 4) {
                throw new UnsupportedOperationException("not support this network mode now!");
            }
            l();
        }
        NetModeControler.a().deleteObserver(this);
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        if (observable instanceof NetModeControler) {
            NetModeControler.a aVar = (NetModeControler.a) obj;
            if (aVar.b() == 2 && ((Integer) aVar.a()).intValue() == 1 && Looper.getMainLooper() != Looper.myLooper()) {
                u0();
            }
        }
    }

    public String v() {
        return TextUtils.isEmpty(this.f101152w) ? "" : this.f101152w;
    }

    public String w() {
        return this.B;
    }

    public String z() {
        return this.C;
    }

    protected AbsHttpClient(boolean z11, Context context, AbsHttpVars absHttpVars) {
        this.f101132c = new i();
        this.f101133d = new e();
        this.f101134e = com.kugou.common.network.retry.l.f();
        this.f101136g = 10000;
        this.f101137h = 10000;
        this.f101139j = false;
        this.f101140k = false;
        this.f101147r = true;
        this.f101148s = false;
        this.f101149t = true;
        this.f101150u = false;
        this.A = null;
        this.B = null;
        this.C = null;
        this.G = EnumSet.noneOf(ProtocolFeature.class);
        this.J = null;
        this.K = null;
        this.L = true;
        this.M = false;
        this.N = "";
        this.O = 0;
        this.P = null;
        this.f101151v = context;
        r0(absHttpVars);
        this.f101147r = !z11;
        K();
        if (this.f101131b.k() != null) {
            this.f101134e = this.f101131b.k();
        }
    }
}
