package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.ContextUtil;
import com.huawei.secure.android.common.ssl.util.e;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import org.apache.http.conn.ssl.BrowserCompatHostnameVerifier;
import org.apache.http.conn.ssl.StrictHostnameVerifier;
import org.apache.http.conn.ssl.X509HostnameVerifier;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public class SecureSSLSocketFactory extends SSLSocketFactory {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Deprecated
    public static final X509HostnameVerifier f101139i = new BrowserCompatHostnameVerifier();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Deprecated
    public static final X509HostnameVerifier f101140j = new StrictHostnameVerifier();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f101141k = SecureSSLSocketFactory.class.getSimpleName();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static volatile SecureSSLSocketFactory f101142l = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SSLContext f101143a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocket f101144b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f101145c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String[] f101146d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private X509TrustManager f101147e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String[] f101148f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String[] f101149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private String[] f101150h;

    @Deprecated
    public static SecureSSLSocketFactory b(Context context) throws IllegalAccessException, NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContextUtil.b(context);
        if (f101142l == null) {
            synchronized (SecureSSLSocketFactory.class) {
                if (f101142l == null) {
                    f101142l = new SecureSSLSocketFactory(context, null);
                }
            }
        }
        if (f101142l.f101145c == null && context != null) {
            f101142l.c(context);
        }
        e.b(f101141k, "getInstance: cost : " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
        return f101142l;
    }

    public void c(Context context) {
        this.f101145c = context.getApplicationContext();
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        e.e(f101141k, "createSocket: host , port");
        Socket socketCreateSocket = this.f101143a.getSocketFactory().createSocket(str, i11);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f101144b = sSLSocket;
            this.f101146d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public void d(SSLContext sSLContext) {
        this.f101143a = sSLContext;
    }

    public Context getContext() {
        return this.f101145c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f101146d;
        return strArr != null ? strArr : new String[0];
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11, InetAddress inetAddress, int i12) throws IOException {
        return createSocket(str, i11);
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(InetAddress inetAddress, int i11, InetAddress inetAddress2, int i12) throws IOException {
        return createSocket(inetAddress.getHostAddress(), i11);
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public Socket createSocket(Socket socket, String str, int i11, boolean z11) throws IOException {
        e.e(f101141k, "createSocket s host port autoClose");
        Socket socketCreateSocket = this.f101143a.getSocketFactory().createSocket(socket, str, i11, z11);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f101144b = sSLSocket;
            this.f101146d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    private void a(Socket socket) {
        boolean z11;
        boolean zB = false;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f101150h)) {
            z11 = false;
        } else {
            e.e(f101141k, "set protocols");
            SSLUtil.e((SSLSocket) socket, this.f101150h);
            z11 = true;
        }
        if (!com.huawei.secure.android.common.ssl.util.a.a(this.f101149g) || !com.huawei.secure.android.common.ssl.util.a.a(this.f101148f)) {
            e.e(f101141k, "set white cipher or black cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.d(sSLSocket);
            if (!com.huawei.secure.android.common.ssl.util.a.a(this.f101149g)) {
                zB = SSLUtil.h(sSLSocket, this.f101149g);
            } else {
                zB = SSLUtil.b(sSLSocket, this.f101148f);
            }
        }
        if (!z11) {
            e.e(f101141k, "set default protocols");
            SSLUtil.d((SSLSocket) socket);
        }
        if (zB) {
            return;
        }
        e.e(f101141k, "set default cipher suites");
        SSLUtil.c((SSLSocket) socket);
    }

    private SecureSSLSocketFactory(Context context, SecureRandom secureRandom) throws NoSuchAlgorithmException, IOException, CertificateException, KeyStoreException, KeyManagementException, NullPointerException {
        c(context);
        d(SSLUtil.f());
        SecureX509TrustManager secureX509TrustManagerA = SecureX509SingleInstance.a(context);
        this.f101147e = secureX509TrustManagerA;
        this.f101143a.init(null, new X509TrustManager[]{secureX509TrustManagerA}, secureRandom);
    }
}
