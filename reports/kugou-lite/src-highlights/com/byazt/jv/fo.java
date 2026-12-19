package com.byazt.jv;

import android.os.Bundle;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
@com.byazt.vzx.pr(pr = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS})
public class fo implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hw f13672a;

    /* JADX INFO: renamed from: aj, reason: collision with root package name */
    public final nt.pr f13673aj;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<rc> f13675c;

    /* JADX INFO: renamed from: cz, reason: collision with root package name */
    public final vk f13676cz;

    /* JADX INFO: renamed from: fo, reason: collision with root package name */
    public final boolean f13677fo;

    /* JADX INFO: renamed from: fw, reason: collision with root package name */
    public final List<a> f13678fw;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final SocketFactory f13679g;

    /* JADX INFO: renamed from: gz, reason: collision with root package name */
    public final int f13680gz;

    /* JADX INFO: renamed from: hn, reason: collision with root package name */
    public final g f13681hn;

    /* JADX INFO: renamed from: ho, reason: collision with root package name */
    public final SSLSocketFactory f13682ho;

    /* JADX INFO: renamed from: iu, reason: collision with root package name */
    public final int f13683iu;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final hn f13684k;

    /* JADX INFO: renamed from: lb, reason: collision with root package name */
    public final fw f13685lb;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.byazt.gr.uc f13686m;

    /* JADX INFO: renamed from: nl, reason: collision with root package name */
    public Set<String> f13687nl;

    /* JADX INFO: renamed from: nt, reason: collision with root package name */
    public final com.byazt.di.hn f13688nt;

    /* JADX INFO: renamed from: ny, reason: collision with root package name */
    public final ho f13689ny;

    /* JADX INFO: renamed from: qa, reason: collision with root package name */
    public final hw f13690qa;

    /* JADX INFO: renamed from: rc, reason: collision with root package name */
    public final boolean f13691rc;

    /* JADX INFO: renamed from: uc, reason: collision with root package name */
    public final List<w> f13692uc;

    /* JADX INFO: renamed from: ve, reason: collision with root package name */
    public final int f13693ve;

    /* JADX INFO: renamed from: vk, reason: collision with root package name */
    public final ProxySelector f13694vk;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final m f13695w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Proxy f13696x;

    /* JADX INFO: renamed from: yb, reason: collision with root package name */
    public final HostnameVerifier f13697yb;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final boolean f13698z;

    /* JADX INFO: renamed from: zo, reason: collision with root package name */
    public final List<a> f13699zo;

    /* JADX INFO: renamed from: pr, reason: collision with root package name */
    public static final List<rc> f13671pr = com.byazt.xx.hn.pr(rc.HTTP_2, rc.HTTP_1_1);

    /* JADX INFO: renamed from: hw, reason: collision with root package name */
    public static final List<w> f13670hw = com.byazt.xx.hn.pr(w.f13899pr, w.f13897hn);

    @com.byazt.vzx.pr(pr = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_HIJACK_EXIT, 247})
    public static final class pr {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public ho f13700a;

        /* JADX INFO: renamed from: aj, reason: collision with root package name */
        public m f13701aj;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f13702b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<a> f13703c;

        /* JADX INFO: renamed from: cz, reason: collision with root package name */
        public boolean f13704cz;

        /* JADX INFO: renamed from: fo, reason: collision with root package name */
        public boolean f13705fo;

        /* JADX INFO: renamed from: fw, reason: collision with root package name */
        public nt.pr f13706fw;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public com.byazt.di.hn f13707g;

        /* JADX INFO: renamed from: gz, reason: collision with root package name */
        public Set<String> f13708gz;

        /* JADX INFO: renamed from: hn, reason: collision with root package name */
        public List<rc> f13709hn;

        /* JADX INFO: renamed from: ho, reason: collision with root package name */
        public HostnameVerifier f13710ho;

        /* JADX INFO: renamed from: hw, reason: collision with root package name */
        public Proxy f13711hw;

        /* JADX INFO: renamed from: iu, reason: collision with root package name */
        public int f13712iu;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public SocketFactory f13713k;

        /* JADX INFO: renamed from: lb, reason: collision with root package name */
        public hw f13714lb;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public SSLSocketFactory f13715m;

        /* JADX INFO: renamed from: nl, reason: collision with root package name */
        public TimeUnit f13716nl;

        /* JADX INFO: renamed from: nt, reason: collision with root package name */
        public fw f13717nt;

        /* JADX INFO: renamed from: ny, reason: collision with root package name */
        public boolean f13718ny;

        /* JADX INFO: renamed from: pr, reason: collision with root package name */
        public g f13719pr;

        /* JADX INFO: renamed from: qa, reason: collision with root package name */
        public vk f13720qa;

        /* JADX INFO: renamed from: rc, reason: collision with root package name */
        public int f13721rc;

        /* JADX INFO: renamed from: uc, reason: collision with root package name */
        public final List<a> f13722uc;

        /* JADX INFO: renamed from: ve, reason: collision with root package name */
        public Bundle f13723ve;

        /* JADX INFO: renamed from: vk, reason: collision with root package name */
        public hn f13724vk;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public com.byazt.gr.uc f13725w;

        /* JADX INFO: renamed from: ww, reason: collision with root package name */
        public TimeUnit f13726ww;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public List<w> f13727x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public TimeUnit f13728y;

        /* JADX INFO: renamed from: yb, reason: collision with root package name */
        public hw f13729yb;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f13730z;

        /* JADX INFO: renamed from: zo, reason: collision with root package name */
        public ProxySelector f13731zo;

        public pr() {
            this("");
        }

        public pr hn(long j11, TimeUnit timeUnit) {
            this.f13702b = com.byazt.xx.hn.pr("timeout", j11, timeUnit);
            return this;
        }

        public pr hw(long j11, TimeUnit timeUnit) {
            this.f13730z = com.byazt.xx.hn.pr("timeout", j11, timeUnit);
            return this;
        }

        public pr pr(long j11, TimeUnit timeUnit) {
            this.f13721rc = com.byazt.xx.hn.pr("timeout", j11, timeUnit);
            return this;
        }

        public pr(String str) {
            this.f13703c = new ArrayList();
            this.f13722uc = new ArrayList();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.f13716nl = timeUnit;
            this.f13728y = timeUnit;
            this.f13726ww = timeUnit;
            this.f13719pr = new g(str);
            this.f13709hn = fo.f13671pr;
            this.f13727x = fo.f13670hw;
            this.f13706fw = nt.pr(nt.f13818pr);
            this.f13731zo = ProxySelector.getDefault();
            this.f13701aj = m.f13814pr;
            this.f13713k = SocketFactory.getDefault();
            this.f13710ho = com.byazt.di.c.f6731pr;
            this.f13717nt = fw.f13732pr;
            hw hwVar = hw.f13794pr;
            this.f13729yb = hwVar;
            this.f13714lb = hwVar;
            this.f13720qa = new vk();
            this.f13700a = ho.f13793pr;
            this.f13704cz = true;
            this.f13718ny = true;
            this.f13705fo = true;
            this.f13721rc = 10000;
            this.f13730z = 10000;
            this.f13702b = 10000;
            this.f13712iu = 0;
        }

        public pr pr(Proxy proxy) {
            this.f13711hw = proxy;
            return this;
        }

        public pr pr(ho hoVar) {
            if (hoVar != null) {
                this.f13700a = hoVar;
                return this;
            }
            throw new NullPointerException("dns == null");
        }

        public pr pr(a aVar) {
            if (aVar != null) {
                this.f13703c.add(aVar);
                return this;
            }
            throw new IllegalArgumentException("interceptor == null");
        }

        public pr pr(nt ntVar) {
            if (ntVar != null) {
                this.f13706fw = nt.pr(ntVar);
                return this;
            }
            throw new NullPointerException("eventListener == null");
        }

        public fo pr() {
            return new fo(this);
        }
    }

    static {
        com.byazt.xx.pr.f24651pr = new com.byazt.xx.pr() { // from class: com.byazt.jv.fo.1
            @Override // com.byazt.xx.pr
            public void hw(vk vkVar, com.byazt.iaw.hn hnVar) {
                vkVar.pr(hnVar);
            }

            @Override // com.byazt.xx.pr
            public void pr(lb.pr prVar, String str) {
                prVar.pr(str);
            }

            @Override // com.byazt.xx.pr
            public void pr(lb.pr prVar, String str, String str2) {
                prVar.hw(str, str2);
            }

            @Override // com.byazt.xx.pr
            public boolean pr(vk vkVar, com.byazt.iaw.hn hnVar) {
                return vkVar.hw(hnVar);
            }

            @Override // com.byazt.xx.pr
            public com.byazt.iaw.hn pr(vk vkVar, com.byazt.jv.pr prVar, com.byazt.iaw.fw fwVar, y yVar) {
                return vkVar.pr(prVar, fwVar, yVar);
            }

            @Override // com.byazt.xx.pr
            public boolean pr(com.byazt.jv.pr prVar, com.byazt.jv.pr prVar2) {
                return prVar.pr(prVar2);
            }

            @Override // com.byazt.xx.pr
            public Socket pr(vk vkVar, com.byazt.jv.pr prVar, com.byazt.iaw.fw fwVar) {
                return vkVar.pr(prVar, fwVar);
            }

            @Override // com.byazt.xx.pr
            public com.byazt.iaw.x pr(vk vkVar) {
                return vkVar.f13892pr;
            }

            @Override // com.byazt.xx.pr
            public int pr(gz.pr prVar) {
                return prVar.f13765hn;
            }

            @Override // com.byazt.xx.pr
            public void pr(w wVar, SSLSocket sSLSocket, boolean z11) {
                wVar.pr(sSLSocket, z11);
            }
        };
    }

    public fo() {
        this(new pr());
    }

    private SSLSocketFactory pr(X509TrustManager x509TrustManager) {
        try {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(null, new TrustManager[]{x509TrustManager}, null);
            return sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e11) {
            throw com.byazt.xx.hn.pr("No System TLS", (Exception) e11);
        }
    }

    private X509TrustManager z() {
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
        } catch (GeneralSecurityException e11) {
            throw com.byazt.xx.hn.pr("No System TLS", (Exception) e11);
        }
    }

    public List<rc> a() {
        return this.f13675c;
    }

    public SocketFactory aj() {
        return this.f13679g;
    }

    public ProxySelector c() {
        return this.f13694vk;
    }

    public List<w> cz() {
        return this.f13692uc;
    }

    public List<a> fo() {
        return this.f13699zo;
    }

    public com.byazt.gr.uc fw() {
        hn hnVar = this.f13684k;
        return hnVar != null ? hnVar.f13776pr : this.f13686m;
    }

    public hw g() {
        return this.f13690qa;
    }

    public int hn() {
        return this.f13693ve;
    }

    public vk ho() {
        return this.f13676cz;
    }

    public int hw() {
        return this.f13683iu;
    }

    public fw k() {
        return this.f13685lb;
    }

    public boolean lb() {
        return this.f13698z;
    }

    public hw m() {
        return this.f13672a;
    }

    public boolean nt() {
        return this.f13677fo;
    }

    public List<a> ny() {
        return this.f13678fw;
    }

    public g qa() {
        return this.f13681hn;
    }

    public nt.pr rc() {
        return this.f13673aj;
    }

    public m uc() {
        return this.f13695w;
    }

    public SSLSocketFactory vk() {
        return this.f13682ho;
    }

    public HostnameVerifier w() {
        return this.f13697yb;
    }

    public Proxy x() {
        return this.f13696x;
    }

    public boolean yb() {
        return this.f13691rc;
    }

    public ho zo() {
        return this.f13689ny;
    }

    public fo(pr prVar) {
        boolean z11;
        this.f13681hn = prVar.f13719pr;
        this.f13696x = prVar.f13711hw;
        this.f13675c = prVar.f13709hn;
        List<w> list = prVar.f13727x;
        this.f13692uc = list;
        this.f13678fw = com.byazt.xx.hn.pr(prVar.f13703c);
        this.f13699zo = com.byazt.xx.hn.pr(prVar.f13722uc);
        this.f13673aj = prVar.f13706fw;
        this.f13694vk = prVar.f13731zo;
        this.f13695w = prVar.f13701aj;
        this.f13684k = prVar.f13724vk;
        this.f13686m = prVar.f13725w;
        this.f13679g = prVar.f13713k;
        this.f13687nl = prVar.f13708gz;
        Iterator<w> it = list.iterator();
        loop0: while (true) {
            while (true) {
                if (!it.hasNext()) {
                    break loop0;
                } else {
                    z11 = z11 || it.next().pr();
                }
            }
        }
        SSLSocketFactory sSLSocketFactory = prVar.f13715m;
        if (sSLSocketFactory == null && z11) {
            X509TrustManager x509TrustManagerZ = z();
            this.f13682ho = pr(x509TrustManagerZ);
            this.f13688nt = com.byazt.di.hn.pr(x509TrustManagerZ);
        } else {
            this.f13682ho = sSLSocketFactory;
            this.f13688nt = prVar.f13707g;
        }
        this.f13697yb = prVar.f13710ho;
        this.f13685lb = prVar.f13717nt.pr(this.f13688nt);
        this.f13690qa = prVar.f13729yb;
        this.f13672a = prVar.f13714lb;
        vk vkVar = prVar.f13720qa;
        this.f13676cz = vkVar;
        if (vkVar != null) {
            vkVar.pr(prVar.f13723ve);
        }
        this.f13689ny = prVar.f13700a;
        this.f13677fo = prVar.f13704cz;
        this.f13691rc = prVar.f13718ny;
        this.f13698z = prVar.f13705fo;
        this.f13674b = prVar.f13721rc;
        this.f13683iu = prVar.f13730z;
        this.f13693ve = prVar.f13702b;
        this.f13680gz = prVar.f13712iu;
        if (this.f13678fw.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f13678fw);
        }
        if (this.f13699zo.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f13699zo);
        }
    }

    public int pr() {
        return this.f13674b;
    }

    public c pr(b bVar) {
        return z.pr(this, bVar, false);
    }
}
