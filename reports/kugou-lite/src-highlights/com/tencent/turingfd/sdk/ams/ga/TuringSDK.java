package com.tencent.turingfd.sdk.ams.ga;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class TuringSDK extends Pear {

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Context f142737a;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public ITuringPrivacyPolicy f142755s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public ITuringDeviceInfoProvider f142756t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public ITuringPkgProvider f142757u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public ITuringIoTFeatureMap f142758v;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f142738b = "";

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f142739c = 5000;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f142740d = 60000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f142741e = 3;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public String f142742f = "";

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public String f142743g = "";

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f142744h = 0;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public String f142745i = "";

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public int f142746j = 0;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public Map<Integer, String> f142747k = new HashMap();

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f142748l = true;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public String f142749m = "";

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public String f142750n = "";

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public boolean f142751o = true;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public boolean f142752p = false;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public boolean f142753q = false;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public boolean f142754r = true;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public boolean f142759w = false;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public boolean f142760x = false;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f142761y = false;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public boolean f142762z = false;
        public boolean A = false;
        public boolean B = false;
        public boolean C = false;
        public boolean D = false;

        public Builder(Context context, ITuringPrivacyPolicy iTuringPrivacyPolicy) {
            this.f142737a = context.getApplicationContext();
            this.f142755s = iTuringPrivacyPolicy;
        }

        public final Builder appid(String str) {
            this.f142749m = str;
            return this;
        }

        public final Builder autoRequestBg(boolean z11) {
            this.f142752p = z11;
            return this;
        }

        public final TuringSDK build() {
            return new TuringSDK(this);
        }

        public final Builder channel(int i11) {
            this.f142746j = i11;
            return this;
        }

        public final Builder clientBuildNo(int i11) {
            this.f142744h = i11;
            return this;
        }

        public final Builder clientChannel(String str) {
            this.f142742f = str;
            return this;
        }

        public final Builder clientLc(String str) {
            this.f142745i = str;
            return this;
        }

        public final Builder clientMetaDataMap(Map<Integer, String> map) {
            this.f142747k = map;
            return this;
        }

        public final Builder clientVersion(String str) {
            this.f142743g = str;
            return this;
        }

        public final Builder disableAppVirusStateCloudCheck() {
            this.D = true;
            return this;
        }

        public final Builder disableGetProp() {
            this.B = true;
            return this;
        }

        public final Builder disableSystemImageScan() {
            this.C = true;
            return this;
        }

        public final Builder enableClickRisk() {
            this.f142760x = true;
            return this;
        }

        public final Builder enableDRM() {
            this.f142762z = true;
            return this;
        }

        public final Builder enableWiFiRisk() {
            this.f142761y = true;
            return this;
        }

        public final Builder forceReqServiceEveryTime(boolean z11) {
            this.f142753q = z11;
            return this;
        }

        public final Builder honorOAIDPreferred() {
            this.A = true;
            return this;
        }

        public final Builder initNetwork(boolean z11) {
            this.f142754r = z11;
            return this;
        }

        public final Builder loadLibrary(boolean z11) {
            this.f142748l = z11;
            return this;
        }

        public final Builder phyFeature(boolean z11) {
            this.f142751o = z11;
            return this;
        }

        public final Builder retryTime(int i11) {
            if (i11 < 1) {
                i11 = 1;
            }
            if (i11 > 10) {
                i11 = 10;
            }
            this.f142741e = i11;
            return this;
        }

        public final Builder riskDetectTimeout(int i11) {
            if (i11 < 100) {
                i11 = 100;
            }
            if (i11 > 60000) {
                i11 = 60000;
            }
            this.f142740d = i11;
            return this;
        }

        public final Builder soFilePath(String str) {
            this.f142750n = str;
            return this;
        }

        @Deprecated
        public final Builder timeout(int i11) {
            if (i11 < 100) {
                i11 = 100;
            }
            if (i11 > 60000) {
                i11 = 60000;
            }
            this.f142739c = i11;
            return this;
        }

        public final Builder turingDeviceInfoProvider(ITuringDeviceInfoProvider iTuringDeviceInfoProvider) {
            this.f142756t = iTuringDeviceInfoProvider;
            return this;
        }

        public final Builder turingIoTFeatureMap(ITuringIoTFeatureMap iTuringIoTFeatureMap) {
            this.f142758v = iTuringIoTFeatureMap;
            return this;
        }

        public final Builder turingPkgProvider(ITuringPkgProvider iTuringPkgProvider) {
            this.f142757u = iTuringPkgProvider;
            return this;
        }

        public final Builder tvOS(boolean z11) {
            this.f142759w = z11;
            return this;
        }

        public final Builder uniqueId(String str) {
            this.f142738b = str;
            return this;
        }
    }

    public TuringSDK(Builder builder) {
        a(builder.f142737a);
        this.f142557g = builder.f142738b;
        this.f142573w = builder.f142739c;
        this.f142574x = builder.f142740d;
        this.f142575y = builder.f142741e;
        this.f142563m = builder.f142743g;
        this.f142562l = builder.f142742f;
        this.f142564n = builder.f142744h;
        this.f142565o = builder.f142745i;
        this.f142566p = builder.f142747k;
        this.f142556f = builder.f142746j;
        this.f142558h = builder.f142748l;
        this.f142567q = builder.f142749m;
        this.f142561k = builder.f142750n;
        this.f142570t = builder.f142751o;
        this.f142568r = builder.f142752p;
        this.f142569s = builder.f142753q;
        this.f142571u = builder.f142754r;
        this.f142552b = builder.f142755s;
        this.f142553c = builder.f142756t;
        this.f142554d = builder.f142757u;
        this.f142555e = builder.f142758v;
        this.f142572v = builder.f142759w;
        this.A = builder.f142760x;
        this.B = builder.f142761y;
        this.D = builder.f142762z;
        this.F = builder.A;
        this.E = builder.B;
        this.G = builder.C;
        this.H = builder.D;
        a();
    }

    public static Builder createConf(Context context, ITuringPrivacyPolicy iTuringPrivacyPolicy) {
        return new Builder(context, iTuringPrivacyPolicy);
    }

    public static String getVersionInfo() {
        return Sugarcane.b();
    }

    public int init() {
        AtomicBoolean atomicBoolean = Sugarcane.f142688c;
        synchronized (atomicBoolean) {
            try {
                if (atomicBoolean.get()) {
                    return 0;
                }
                if (Build.VERSION.SDK_INT == 23) {
                    String strA = Melon.a("M String fixed1".getBytes(), "UTF-8");
                    if (strA == null) {
                        strA = "M String fixed1 failed";
                    }
                    Log.i("TuringFdJava", strA);
                    String strA2 = Melon.a("M String fixed2".getBytes(), null);
                    if (strA2 == null) {
                        strA2 = "M String fixed2 failed";
                    }
                    Log.i("TuringFdJava", strA2);
                }
                int i11 = this.f142556f;
                if (i11 > 0) {
                    Grape.f142458a = i11;
                }
                if (Grape.f142458a == 0) {
                    Log.e("TuringFdJava", "please input valid channel!");
                    return -10018;
                }
                Grape.f142459b = this.A;
                synchronized (Pear.class) {
                    Pear.I = this;
                }
                Log.i("TuringFdJava", Sugarcane.b());
                AtomicReference<String> atomicReference = Cstrictfp.f142934a;
                if (!TextUtils.isEmpty(null)) {
                    AtomicReference<String> atomicReference2 = Cstrictfp.f142934a;
                    synchronized (atomicReference2) {
                        atomicReference2.set(null);
                    }
                }
                System.currentTimeMillis();
                Tangerine.a();
                int iB = Sugarcane.b(this);
                if (iB == 0) {
                    iB = Sugarcane.c(this);
                    if (iB == 0) {
                        Sugarcane.d(this);
                        Sugarcane.a(this);
                        atomicBoolean.set(true);
                        return 0;
                    }
                }
                return iB;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
