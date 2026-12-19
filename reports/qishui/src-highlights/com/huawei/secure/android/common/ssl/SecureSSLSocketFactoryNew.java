package com.huawei.secure.android.common.ssl;

import android.content.Context;
import com.huawei.secure.android.common.ssl.util.e;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes4.dex */
public class SecureSSLSocketFactoryNew extends SSLSocketFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected SSLContext f101151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SSLSocket f101152b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Context f101153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected String[] f101154d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected X509TrustManager f101155e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected String[] f101156f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String[] f101157g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected String[] f101158h;

    private void a(Socket socket) {
        boolean zE;
        boolean zH = false;
        if (com.huawei.secure.android.common.ssl.util.a.a(this.f101158h)) {
            zE = false;
        } else {
            e.e("SSLFNew", "set protocols");
            zE = SSLUtil.e((SSLSocket) socket, this.f101158h);
        }
        if (!com.huawei.secure.android.common.ssl.util.a.a(this.f101157g) || !com.huawei.secure.android.common.ssl.util.a.a(this.f101156f)) {
            e.e("SSLFNew", "set cipher");
            SSLSocket sSLSocket = (SSLSocket) socket;
            SSLUtil.d(sSLSocket);
            zH = !com.huawei.secure.android.common.ssl.util.a.a(this.f101157g) ? SSLUtil.h(sSLSocket, this.f101157g) : SSLUtil.b(sSLSocket, this.f101156f);
        }
        if (!zE) {
            e.e("SSLFNew", "set default protocols");
            SSLUtil.d((SSLSocket) socket);
        }
        if (zH) {
            return;
        }
        e.e("SSLFNew", "set default cipher");
        SSLUtil.c((SSLSocket) socket);
    }

    public void b(X509TrustManager x509TrustManager) {
        this.f101155e = x509TrustManager;
    }

    @Override // javax.net.SocketFactory
    public Socket createSocket(String str, int i11) throws IOException {
        e.e("SSLFNew", "createSocket: host , port");
        Socket socketCreateSocket = this.f101151a.getSocketFactory().createSocket(str, i11);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f101152b = sSLSocket;
            this.f101154d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public Context getContext() {
        return this.f101153c;
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getDefaultCipherSuites() {
        return new String[0];
    }

    @Override // javax.net.ssl.SSLSocketFactory
    public String[] getSupportedCipherSuites() {
        String[] strArr = this.f101154d;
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
        e.e("SSLFNew", "createSocket");
        Socket socketCreateSocket = this.f101151a.getSocketFactory().createSocket(socket, str, i11, z11);
        if (socketCreateSocket instanceof SSLSocket) {
            a(socketCreateSocket);
            SSLSocket sSLSocket = (SSLSocket) socketCreateSocket;
            this.f101152b = sSLSocket;
            this.f101154d = (String[]) sSLSocket.getEnabledCipherSuites().clone();
        }
        return socketCreateSocket;
    }

    public SecureSSLSocketFactoryNew(X509TrustManager x509TrustManager, SecureRandom secureRandom) throws NoSuchAlgorithmException, KeyManagementException, IllegalArgumentException {
        this.f101151a = null;
        this.f101151a = SSLUtil.f();
        b(x509TrustManager);
        this.f101151a.init(null, new X509TrustManager[]{x509TrustManager}, secureRandom);
    }
}
