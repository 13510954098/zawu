package com.byazt.lp;

import android.net.ssl.SSLSockets;
import android.os.Build;
import android.util.Log;
import com.byazt.di.uc;
import com.byazt.jv.rc;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.kugou.qmethod.pandoraex.monitor.ReflectMonitor;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.Security;
import java.security.cert.Certificate;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.List;
import javax.net.ssl.SNIHostName;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;
import m2.d;

/* JADX INFO: loaded from: classes.dex */
@com.byazt.vzx.pr(pr = {0, 1, 199, 37})
public class pr extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x<Socket> f15001c;

    /* JADX INFO: renamed from: hn, reason: collision with root package name */
    public final x<Socket> f15002hn;

    /* JADX INFO: renamed from: hw, reason: collision with root package name */
    public final x<Socket> f15003hw;

    /* JADX INFO: renamed from: pr, reason: collision with root package name */
    public final Class<?> f15004pr;

    /* JADX INFO: renamed from: uc, reason: collision with root package name */
    public final hn f15005uc = hn.pr();

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final x<Socket> f15006x;

    @com.byazt.vzx.pr(pr = {0, 1, 199, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_AVERAGE_BITRATE})
    static final class hw implements uc {

        /* JADX INFO: renamed from: hw, reason: collision with root package name */
        public final Method f15010hw;

        /* JADX INFO: renamed from: pr, reason: collision with root package name */
        public final X509TrustManager f15011pr;

        public hw(X509TrustManager x509TrustManager, Method method) {
            this.f15010hw = method;
            this.f15011pr = x509TrustManager;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof hw)) {
                return false;
            }
            hw hwVar = (hw) obj;
            return this.f15011pr.equals(hwVar.f15011pr) && this.f15010hw.equals(hwVar.f15010hw);
        }

        public int hashCode() {
            return this.f15011pr.hashCode() + (this.f15010hw.hashCode() * 31);
        }

        @Override // com.byazt.di.uc
        public X509Certificate pr(X509Certificate x509Certificate) {
            try {
                TrustAnchor trustAnchor = (TrustAnchor) ReflectMonitor.invoke(this.f15010hw, this.f15011pr, x509Certificate);
                if (trustAnchor != null) {
                    return trustAnchor.getTrustedCert();
                }
            } catch (IllegalAccessException e11) {
                throw com.byazt.xx.hn.pr("unable to get issues and signature", (Exception) e11);
            } catch (InvocationTargetException unused) {
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.lp.pr$pr, reason: collision with other inner class name */
    @com.byazt.vzx.pr(pr = {0, 1, 199, 123})
    static final class C0171pr extends com.byazt.di.hn {

        /* JADX INFO: renamed from: hw, reason: collision with root package name */
        public final Method f15012hw;

        /* JADX INFO: renamed from: pr, reason: collision with root package name */
        public final Object f15013pr;

        public C0171pr(Object obj, Method method) {
            this.f15013pr = obj;
            this.f15012hw = method;
        }

        public boolean equals(Object obj) {
            return obj instanceof C0171pr;
        }

        public int hashCode() {
            return 0;
        }

        @Override // com.byazt.di.hn
        public List<Certificate> pr(List<Certificate> list, String str) throws SSLPeerUnverifiedException {
            try {
                return (List) ReflectMonitor.invoke(this.f15012hw, this.f15013pr, (X509Certificate[]) list.toArray(new X509Certificate[list.size()]), "RSA", str);
            } catch (IllegalAccessException e11) {
                throw new AssertionError(e11);
            } catch (InvocationTargetException e12) {
                SSLPeerUnverifiedException sSLPeerUnverifiedException = new SSLPeerUnverifiedException(e12.getMessage());
                sSLPeerUnverifiedException.initCause(e12);
                throw sSLPeerUnverifiedException;
            }
        }
    }

    public pr(Class<?> cls, x<Socket> xVar, x<Socket> xVar2, x<Socket> xVar3, x<Socket> xVar4) {
        this.f15004pr = cls;
        this.f15003hw = xVar;
        this.f15002hn = xVar2;
        this.f15006x = xVar3;
        this.f15001c = xVar4;
    }

    private static boolean x() {
        if (Security.getProvider("GMSCore_OpenSSL") != null) {
            return true;
        }
        try {
            Class.forName("android.net.Network");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @Override // com.byazt.lp.c
    public boolean hw(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return pr(str, cls, ReflectMonitor.invoke(cls.getMethod("getInstance", null), null, new Object[0]));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return super.hw(str);
        } catch (IllegalAccessException e11) {
            e = e11;
            throw com.byazt.xx.hn.pr("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e12) {
            e = e12;
            throw com.byazt.xx.hn.pr("unable to determine cleartext support", e);
        } catch (NoClassDefFoundError unused2) {
            if (Build.VERSION.SDK_INT < 23) {
                return super.hw(str);
            }
            return false;
        } catch (InvocationTargetException e13) {
            e = e13;
            throw com.byazt.xx.hn.pr("unable to determine cleartext support", e);
        }
    }

    @Override // com.byazt.lp.c
    public void pr(Socket socket, InetSocketAddress inetSocketAddress, int i11) throws IOException {
        try {
            socket.connect(inetSocketAddress, i11);
        } catch (AssertionError e11) {
            if (!com.byazt.xx.hn.pr(e11)) {
                throw e11;
            }
            throw new IOException(e11);
        } catch (ClassCastException e12) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e12;
            }
            IOException iOException = new IOException("Exception in connect");
            iOException.initCause(e12);
            throw iOException;
        } catch (SecurityException e13) {
            IOException iOException2 = new IOException("Exception in connect");
            iOException2.initCause(e13);
            throw iOException2;
        } catch (Exception unused) {
        }
    }

    @com.byazt.vzx.pr(pr = {0, 1, 199, 313})
    static final class hn {

        /* JADX INFO: renamed from: hn, reason: collision with root package name */
        public final Method f15007hn;

        /* JADX INFO: renamed from: hw, reason: collision with root package name */
        public final Method f15008hw;

        /* JADX INFO: renamed from: pr, reason: collision with root package name */
        public final Method f15009pr;

        public hn(Method method, Method method2, Method method3) {
            this.f15009pr = method;
            this.f15008hw = method2;
            this.f15007hn = method3;
        }

        public Object pr(String str) {
            Method method = this.f15009pr;
            if (method != null) {
                try {
                    Object objInvoke = ReflectMonitor.invoke(method, null, new Object[0]);
                    ReflectMonitor.invoke(this.f15008hw, objInvoke, str);
                    return objInvoke;
                } catch (Exception unused) {
                }
            }
            return null;
        }

        public boolean pr(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                ReflectMonitor.invoke(this.f15007hn, obj, new Object[0]);
                return true;
            } catch (Exception unused) {
                return false;
            }
        }

        public static hn pr() throws NoSuchMethodException {
            Method method;
            Method method2;
            Method method3 = null;
            try {
                Class<?> cls = Class.forName("dalvik.system.CloseGuard");
                Method method4 = cls.getMethod("get", null);
                method2 = cls.getMethod("open", String.class);
                method = cls.getMethod("warnIfOpen", null);
                method3 = method4;
            } catch (Exception unused) {
                method = null;
                method2 = null;
            }
            return new hn(method3, method2, method);
        }
    }

    private boolean hw(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) ReflectMonitor.invoke(cls.getMethod("isCleartextTrafficPermitted", null), obj, new Object[0])).booleanValue();
        } catch (NoSuchMethodException unused) {
            return super.hw(str);
        }
    }

    @Override // com.byazt.lp.c
    public void pr(SSLSocket sSLSocket, String str, List<rc> list) {
        if (str != null) {
            if (Build.VERSION.SDK_INT >= 30) {
                try {
                    SSLSockets.setUseSessionTickets(sSLSocket, true);
                    d.a();
                    SNIHostName sNIHostNameA = m2.c.a(str);
                    SSLParameters sSLParameters = sSLSocket.getSSLParameters();
                    sSLParameters.setServerNames(Collections.singletonList(sNIHostNameA));
                    sSLSocket.setSSLParameters(sSLParameters);
                } catch (Throwable unused) {
                }
            } else {
                this.f15003hw.hw(sSLSocket, Boolean.TRUE);
                this.f15002hn.hw(sSLSocket, str);
            }
        }
        x<Socket> xVar = this.f15001c;
        if (xVar == null || !xVar.pr(sSLSocket)) {
            return;
        }
        this.f15001c.x(sSLSocket, c.hw(list));
    }

    @Override // com.byazt.lp.c
    public uc hw(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new hw(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.hw(x509TrustManager);
        }
    }

    @Override // com.byazt.lp.c
    public String pr(SSLSocket sSLSocket) {
        byte[] bArr;
        x<Socket> xVar = this.f15006x;
        if (xVar == null || !xVar.pr(sSLSocket) || (bArr = (byte[]) this.f15006x.x(sSLSocket, new Object[0])) == null) {
            return null;
        }
        return new String(bArr, com.byazt.xx.hn.f24631c);
    }

    @Override // com.byazt.lp.c
    public void pr(int i11, String str, Throwable th2) {
        int iMin;
        if (th2 != null) {
            str = str + '\n' + Log.getStackTraceString(th2);
        }
        int length = str.length();
        int i12 = 0;
        while (i12 < length) {
            int iIndexOf = str.indexOf(10, i12);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i12 + 4000);
                str.substring(i12, iMin);
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i12 = iMin;
                }
            }
            i12 = iMin + 1;
        }
    }

    @Override // com.byazt.lp.c
    public Object pr(String str) {
        return this.f15005uc.pr(str);
    }

    @Override // com.byazt.lp.c
    public void pr(String str, Object obj) {
        if (this.f15005uc.pr(obj)) {
            return;
        }
        pr(5, str, (Throwable) null);
    }

    private boolean pr(String str, Class<?> cls, Object obj) throws IllegalAccessException, InvocationTargetException {
        try {
            return ((Boolean) ReflectMonitor.invoke(cls.getMethod("isCleartextTrafficPermitted", String.class), obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            return hw(str, cls, obj);
        }
    }

    @Override // com.byazt.lp.c
    public com.byazt.di.hn pr(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new C0171pr(cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager), cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class));
        } catch (Exception unused) {
            return super.pr(x509TrustManager);
        }
    }

    public static c pr() {
        Class<?> cls;
        x xVar;
        x xVar2;
        try {
            try {
                cls = Class.forName("com.android.org.conscrypt.SSLParametersImpl");
            } catch (ClassNotFoundException unused) {
                cls = Class.forName("org.apache.harmony.xnet.provider.jsse.SSLParametersImpl");
            }
            Class<?> cls2 = cls;
            x xVar3 = new x(null, "setUseSessionTickets", Boolean.TYPE);
            x xVar4 = new x(null, "setHostname", String.class);
            if (x()) {
                xVar = new x(byte[].class, "getAlpnSelectedProtocol", new Class[0]);
                xVar2 = new x(null, "setAlpnProtocols", byte[].class);
            } else {
                xVar = null;
                xVar2 = null;
            }
            return new pr(cls2, xVar3, xVar4, xVar, xVar2);
        } catch (ClassNotFoundException unused2) {
            return null;
        }
    }
}
