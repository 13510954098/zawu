package com.byazt.lp;

import com.byazt.di.uc;
import com.byazt.jv.fo;
import com.byazt.jv.rc;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
@com.byazt.vzx.pr(pr = {0, 1, 199, 133})
public class c {

    /* JADX INFO: renamed from: pr, reason: collision with root package name */
    public static final c f14990pr = pr();

    /* JADX INFO: renamed from: hw, reason: collision with root package name */
    public static final Logger f14989hw = Logger.getLogger(fo.class.getName());

    public String hn() {
        return "OkHttp";
    }

    public void hw(SSLSocket sSLSocket) {
    }

    public String pr(SSLSocket sSLSocket) {
        return null;
    }

    public boolean hw(String str) {
        return true;
    }

    public void pr(SSLSocket sSLSocket, String str, List<rc> list) {
    }

    public static c hw() {
        return f14990pr;
    }

    public void pr(Socket socket, InetSocketAddress inetSocketAddress, int i11) throws IOException {
        socket.connect(inetSocketAddress, i11);
    }

    public static byte[] hw(List<rc> list) {
        com.byazt.du.hn hnVar = new com.byazt.du.hn();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            rc rcVar = list.get(i11);
            if (rcVar != rc.HTTP_1_0) {
                hnVar.aj(rcVar.toString().length());
                hnVar.hw(rcVar.toString());
            }
        }
        try {
            return hnVar.yb();
        } catch (IOException unused) {
            return null;
        }
    }

    public void pr(int i11, String str, Throwable th2) {
        f14989hw.log(i11 == 5 ? Level.WARNING : Level.INFO, str, th2);
    }

    public Object pr(String str) {
        if (f14989hw.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public void pr(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        pr(5, str, (Throwable) obj);
    }

    public static List<String> pr(List<rc> list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            rc rcVar = list.get(i11);
            if (rcVar != rc.HTTP_1_0) {
                arrayList.add(rcVar.toString());
            }
        }
        return arrayList;
    }

    public uc hw(X509TrustManager x509TrustManager) {
        return new com.byazt.di.hw(x509TrustManager.getAcceptedIssuers());
    }

    public com.byazt.di.hn pr(X509TrustManager x509TrustManager) {
        return new com.byazt.di.pr(hw(x509TrustManager));
    }

    private static c pr() {
        c cVarPr = pr.pr();
        if (cVarPr != null) {
            return cVarPr;
        }
        hw hwVarPr = hw.pr();
        if (hwVarPr != null) {
            return hwVarPr;
        }
        c cVarPr2 = hn.pr();
        return cVarPr2 != null ? cVarPr2 : new c();
    }
}
