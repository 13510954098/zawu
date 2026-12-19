package com.kugou.common.network.intercept;

import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.util.Pair;
import com.kugou.common.network.AbsHttpVars;
import com.kugou.common.network.KugouNetException;
import com.kugou.common.network.exception.ServerFlowControlException;
import com.kugou.common.network.netgate.AckHostConfigEntity;
import com.kugou.common.network.netgate.AckManager;
import com.kugou.common.network.netgate.HostKeyProtocolEntity;
import com.kugou.common.network.netgate.j;
import com.kugou.common.network.networkutils.NetLog;
import com.kugou.common.network.proxy.KGHttpProxy;
import com.kugou.common.network.retry.IHttpRetryMode;
import com.kugou.common.network.retry.IRetryStrategy;
import com.kugou.common.network.retry.l;
import com.kugou.common.network.retry.m;
import com.kugou.common.network.retry.q;
import com.kugou.common.network.x;
import com.kugou.svplayer.worklog.WorkLog;
import com.tencent.ams.mosaic.jsengine.common.Env;
import com.tencent.mtt.hippy.adapter.http.HttpHeader;
import com.tencent.vectorlayout.vnutil.constant.VLConstants;
import java.io.IOException;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import okhttp3.Dns;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.Header;
import org.apache.http.HttpHost;
import org.apache.http.message.HeaderGroup;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbsAckInterceptor implements Interceptor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static LinkedHashMap<Integer, String> f101270c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final AtomicInteger f101269b = new AtomicInteger(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f101271d = "";

    class a implements Dns {
        final /* synthetic */ q val$retryExtraParam;

        a(q qVar) {
            this.val$retryExtraParam = qVar;
        }

        @Override // okhttp3.Dns
        public List<InetAddress> lookup(String str) throws UnknownHostException {
            return Arrays.asList(InetAddress.getByAddress(str, this.val$retryExtraParam.f101618l));
        }
    }

    private void a(String str, List<IHttpRetryMode> list) {
        AbsHttpVars absHttpVarsD;
        q qVarA;
        Pair<String, String> pairL;
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty() || (absHttpVarsD = d()) == null) {
            return;
        }
        String strC = c(str);
        if (TextUtils.isEmpty(strC)) {
            return;
        }
        for (IHttpRetryMode iHttpRetryMode : list) {
            if (iHttpRetryMode != null && (qVarA = iHttpRetryMode.a()) != null) {
                String strC2 = c(qVarA.f101610d);
                if (!TextUtils.isEmpty(strC2) && (pairL = absHttpVarsD.l(strC, strC2)) != null && !TextUtils.isEmpty(pairL.first) && !TextUtils.isEmpty(pairL.second)) {
                    if (qVarA.f101612f == null) {
                        qVarA.f101612f = new HashMap();
                    }
                    qVarA.f101612f.put(pairL.first, pairL.second);
                }
            }
        }
    }

    private String b(Headers headers, Request.Builder builder, String str, HeaderGroup headerGroup, String str2, String str3, int i11) {
        Header[] allHeaders = headerGroup.getAllHeaders();
        if (allHeaders == null || allHeaders.length <= 0) {
            return str;
        }
        for (Header header : allHeaders) {
            builder.addHeader(header.getName(), header.getValue());
        }
        String str4 = headers.get(HttpHeader.REQ.HOST);
        if (TextUtils.isEmpty(str4)) {
            builder.addHeader("X-Real-Host", str2);
        } else {
            builder.addHeader("X-Real-Host", str4);
        }
        return j.b(str, i11, str3);
    }

    private String c(String str) {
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

    private List<String> e(List<String> list) {
        AbsHttpVars absHttpVarsD;
        com.kugou.common.network.b bVarD;
        String strM;
        if (list == null || list.isEmpty() || (absHttpVarsD = d()) == null) {
            return null;
        }
        String str = list.get(0);
        String strC = c(str);
        if (TextUtils.isEmpty(strC) || (bVarD = AckManager.d()) == null) {
            return null;
        }
        HostKeyProtocolEntity ackProtocolEntity = bVarD.getAckProtocolEntity(strC);
        String strG = absHttpVarsD.g(str, ackProtocolEntity != null ? ackProtocolEntity.f101411c : null);
        if (!TextUtils.isEmpty(strG) && (strM = m(str, strG)) != null && !"".equals(strM) && !strM.equals(str)) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(strM);
            return arrayList;
        }
        return null;
    }

    private Request.Builder f(Request request, AbsHttpVars absHttpVars, HttpUrl httpUrl, Headers headers, int i11, IHttpRetryMode iHttpRetryMode, q qVar) {
        Request.Builder builderNewBuilder = request.newBuilder();
        if (i11 > 0) {
            builderNewBuilder.headers(headers);
        }
        boolean zK = k(absHttpVars, iHttpRetryMode);
        if (iHttpRetryMode.f() != 2 || (zK && !(iHttpRetryMode.g() == null && absHttpVars.s()))) {
            builderNewBuilder.addHeader(HttpHeader.REQ.ACCEPT_ENCODING, "gzip, deflate");
        } else {
            builderNewBuilder.isQuic(true);
        }
        Map<String, String> map = qVar.f101612f;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                builderNewBuilder.addHeader(entry.getKey(), com.kugou.common.network.networkutils.f.a(entry.getValue()));
            }
        }
        HttpUrl httpUrlUrl = request.url();
        builderNewBuilder.addHeader("User-Agent", com.kugou.common.network.networkutils.f.a(j(httpUrlUrl != null ? httpUrlUrl.toString() : "", d(), httpUrl.getModuleName())));
        if (d().t() && !httpUrl.isIgnoreUrl()) {
            builderNewBuilder.addHeader("KG-RC", String.valueOf(i11 + 1));
        }
        if (d().y()) {
            builderNewBuilder.removeHeader("KG-FAKE");
            builderNewBuilder.addHeader("KG-FAKE", String.valueOf(d().p()));
        }
        if (d().x()) {
            builderNewBuilder.removeHeader("KG-FAKE-TYPE");
            String strO = d().o();
            if (!TextUtils.isEmpty(strO)) {
                builderNewBuilder.addHeader("KG-FAKE-TYPE", strO);
            }
        }
        if (d().w()) {
            builderNewBuilder.removeHeader("KG-FAKE-SUBTYPE");
            String strN = d().n();
            if (!TextUtils.isEmpty(strN)) {
                builderNewBuilder.addHeader("KG-FAKE-SUBTYPE", strN);
            }
        }
        if (d().u()) {
            int version = iHttpRetryMode.getVersion();
            int iIdentityHashCode = System.identityHashCode(request);
            builderNewBuilder.addHeader("KG-RF", h(version, (iIdentityHashCode & 65535) ^ (iIdentityHashCode >>> 16), absHttpVars.d()));
        }
        builderNewBuilder.addHeader("KG-RFB", AckManager.d().isInternalTestingUser() ? "1" : "0");
        return builderNewBuilder;
    }

    @NonNull
    private Pair<Response, Boolean> g(Interceptor.Chain chain, Request request, String str, StringBuilder sb2, int i11, int i12, int i13, int i14, String str2, IHttpRetryMode iHttpRetryMode, q qVar, Request.Builder builder, String str3, Proxy proxy) throws IOException {
        builder.url(str3);
        if (qVar.f101618l != null) {
            builder.privateDns(new a(qVar));
        }
        Request requestBuild = builder.build();
        if (proxy != null) {
            requestBuild.setRequestProxy(proxy);
        }
        HttpUrl httpUrlUrl = requestBuild.url();
        httpUrlUrl.setCacheStrategy(i13);
        httpUrlUrl.setFinalCustomCacheKey(str2);
        httpUrlUrl.setWeakNetStrategy(i14);
        qVar.f101619m.m(requestBuild.headers());
        qVar.f101614h = System.currentTimeMillis();
        qVar.f101609c = String.valueOf(Math.abs(request.hashCode()));
        try {
            Response responseProceed = chain.proceed(requestBuild);
            qVar.f101616j = System.currentTimeMillis() - qVar.f101614h;
            qVar.f101619m.j(httpUrlUrl.host());
            qVar.f101619m.o(responseProceed != null ? responseProceed.headers() : null);
            qVar.f101619m.q(com.kugou.common.network.q.f101537e.get());
            qVar.f101619m.h(TextUtils.equals(com.kugou.common.network.q.f101538f.get(), "1"));
            int iCode = responseProceed.code();
            qVar.f101617k = iCode;
            if (iCode >= 200 && iCode < 300) {
                iHttpRetryMode.h(i11, i12 + 1);
                return new Pair<>(responseProceed, Boolean.FALSE);
            }
            if (iCode >= 600) {
                if (iCode < 700) {
                    if (!x.e().g(responseProceed)) {
                        return new Pair<>(responseProceed, Boolean.TRUE);
                    }
                    x.e().a(str, x.e().c(responseProceed));
                    iHttpRetryMode.e(new KugouNetException(iCode, ""), i11, i12 + 1);
                    return new Pair<>(responseProceed, Boolean.FALSE);
                }
                if (iCode < 800) {
                    if (!x.e().g(responseProceed)) {
                        return new Pair<>(responseProceed, Boolean.TRUE);
                    }
                    iHttpRetryMode.e(new KugouNetException(iCode, ""), i11, i12 + 1);
                    return new Pair<>(responseProceed, Boolean.FALSE);
                }
            }
            sb2.append("[");
            sb2.append(i12);
            sb2.append("] code: ");
            sb2.append(iCode);
            iHttpRetryMode.e(new KugouNetException(iCode, ""), i11, i12 + 1);
            return new Pair<>(responseProceed, Boolean.TRUE);
        } catch (Throwable th2) {
            qVar.f101616j = System.currentTimeMillis() - qVar.f101614h;
            qVar.f101619m.j(httpUrlUrl.host());
            qVar.f101619m.o(null);
            qVar.f101619m.q(com.kugou.common.network.q.f101537e.get());
            qVar.f101619m.h(TextUtils.equals(com.kugou.common.network.q.f101538f.get(), "1"));
            throw th2;
        }
    }

    public static String h(int i11, int i12, String str) {
        int i13;
        if (f101270c == null) {
            f101270c = new LinkedHashMap<Integer, String>() { // from class: com.kugou.common.network.intercept.AbsAckInterceptor.2
                @Override // java.util.LinkedHashMap
                protected boolean removeEldestEntry(Map.Entry<Integer, String> entry) {
                    return size() > 64;
                }
            };
        }
        String str2 = f101270c.get(Integer.valueOf(i12));
        if (str2 != null) {
            return str2;
        }
        StringBuilder sb2 = new StringBuilder(Integer.toBinaryString(i11 & 255));
        while (true) {
            i13 = 0;
            if (sb2.length() >= 8) {
                break;
            }
            sb2.insert(0, "0");
        }
        StringBuilder sb3 = new StringBuilder(Integer.toBinaryString(f101269b.getAndIncrement() & 63));
        while (sb3.length() < 6) {
            sb3.insert(0, "0");
        }
        StringBuilder sb4 = new StringBuilder(Long.toBinaryString((System.currentTimeMillis() / 1000) & 1048575));
        while (sb4.length() < 20) {
            sb4.insert(0, "0");
        }
        StringBuilder sb5 = new StringBuilder(Integer.toBinaryString((new Random().nextInt(VLConstants.MAX_ANDROID_HEIGHT) + 1) & VLConstants.MAX_ANDROID_HEIGHT));
        while (sb5.length() < 30) {
            sb5.insert(0, "0");
        }
        if (TextUtils.isEmpty(f101271d) && !TextUtils.isEmpty(str)) {
            String string = new BigInteger(str).toString(2);
            f101271d = string;
            if (string.length() > 64) {
                f101271d = f101271d.substring(0, 64);
            }
        }
        sb2.append((CharSequence) sb5);
        sb2.append((CharSequence) sb3);
        sb2.append((CharSequence) sb4);
        sb2.append(f101271d);
        String string2 = sb2.toString();
        StringBuilder sb6 = new StringBuilder();
        while (i13 < string2.length() / 4) {
            int i14 = i13 * 4;
            i13++;
            sb6.append(Integer.toHexString(Integer.parseInt(string2.substring(i14, i13 * 4), 2)).toUpperCase());
        }
        String upperCase = sb6.toString().toUpperCase();
        f101270c.put(Integer.valueOf(i12), upperCase);
        return upperCase != null ? upperCase : "";
    }

    public static String i(AbsHttpVars absHttpVars, String str) {
        return j("", absHttpVars, str);
    }

    public static String j(String str, AbsHttpVars absHttpVars, String str2) throws Throwable {
        if (TextUtils.isEmpty(str2)) {
            str2 = com.kugou.common.network.networkutils.f.b("AutoGen");
        }
        String str3 = Env.PLATFORM_ANDROID + Build.VERSION.RELEASE.replace(VLConstants.THIS_STRING, "");
        String strF = absHttpVars.f();
        String strA = absHttpVars.a();
        String str4 = ((str3 + VLConstants.PROPERTY_KEY_DATA_DIVIDER + strF) + VLConstants.PROPERTY_KEY_DATA_DIVIDER + strA) + VLConstants.PROPERTY_KEY_DATA_DIVIDER + 0;
        String reportFo = AckManager.d().getReportFo(str);
        if (!TextUtils.isEmpty(reportFo)) {
            str4 = str4 + VLConstants.PROPERTY_KEY_DATA_DIVIDER + reportFo;
        }
        if (!TextUtils.isEmpty(str2)) {
            str4 = str4 + VLConstants.PROPERTY_KEY_DATA_DIVIDER + str2;
        }
        String strH = com.kugou.common.network.networkutils.c.h(AckManager.d().getContext());
        if (TextUtils.isEmpty(strH)) {
            return str4;
        }
        return str4 + VLConstants.PROPERTY_KEY_DATA_DIVIDER + strH;
    }

    private boolean k(AbsHttpVars absHttpVars, IHttpRetryMode iHttpRetryMode) {
        if (absHttpVars != null && iHttpRetryMode != null) {
            String strC = iHttpRetryMode.a() != null ? c(iHttpRetryMode.a().f101610d) : null;
            if (!TextUtils.isEmpty(strC)) {
                return absHttpVars.D(strC);
            }
        }
        return false;
    }

    private void l(int i11, IHttpRetryMode iHttpRetryMode) {
        if (NetLog.g()) {
            NetLog.a("zlx_net", "retryCount: " + i11);
            NetLog.a("zlx_net", "retryUrl: " + iHttpRetryMode.f() + " " + iHttpRetryMode.a().f101610d);
        }
    }

    private String m(String str, String str2) {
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

    protected abstract AbsHttpVars d();

    /* JADX WARN: Code duplicated, block: B:114:0x029e  */
    /* JADX WARN: Code duplicated, block: B:117:0x02b9 A[Catch: Exception -> 0x023c, TryCatch #1 {Exception -> 0x023c, blocks: (B:101:0x0238, B:115:0x02b1, B:117:0x02b9, B:120:0x02c0, B:140:0x0358, B:142:0x0384, B:119:0x02bd, B:121:0x02e7, B:123:0x02fb, B:125:0x0301, B:127:0x0307, B:129:0x030d, B:131:0x0311, B:132:0x0325, B:134:0x0331, B:135:0x0338, B:136:0x0344), top: B:167:0x0238 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x02bd A[Catch: Exception -> 0x023c, TryCatch #1 {Exception -> 0x023c, blocks: (B:101:0x0238, B:115:0x02b1, B:117:0x02b9, B:120:0x02c0, B:140:0x0358, B:142:0x0384, B:119:0x02bd, B:121:0x02e7, B:123:0x02fb, B:125:0x0301, B:127:0x0307, B:129:0x030d, B:131:0x0311, B:132:0x0325, B:134:0x0331, B:135:0x0338, B:136:0x0344), top: B:167:0x0238 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x02e7 A[Catch: Exception -> 0x023c, TryCatch #1 {Exception -> 0x023c, blocks: (B:101:0x0238, B:115:0x02b1, B:117:0x02b9, B:120:0x02c0, B:140:0x0358, B:142:0x0384, B:119:0x02bd, B:121:0x02e7, B:123:0x02fb, B:125:0x0301, B:127:0x0307, B:129:0x030d, B:131:0x0311, B:132:0x0325, B:134:0x0331, B:135:0x0338, B:136:0x0344), top: B:167:0x0238 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x0348  */
    /* JADX WARN: Code duplicated, block: B:144:0x0389  */
    /* JADX WARN: Code duplicated, block: B:150:0x0396  */
    /* JADX WARN: Code duplicated, block: B:158:0x03e8  */
    /* JADX WARN: Code duplicated, block: B:178:0x00ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:180:0x038f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:191:0x0384 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x03db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:196:0x03cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:50:0x0105 A[Catch: Exception -> 0x0277, TRY_LEAVE, TryCatch #7 {Exception -> 0x0277, blocks: (B:48:0x00ff, B:50:0x0105, B:53:0x0111, B:55:0x0117, B:57:0x0121, B:59:0x0127, B:60:0x012f, B:62:0x0135, B:65:0x013f, B:77:0x0170), top: B:178:0x00ff }] */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        List<String> arrayList;
        String string;
        String str;
        List<String> listE;
        List<IHttpRetryMode> listD;
        List<IHttpRetryMode> list;
        Headers headersBuild;
        int size;
        int i11;
        int i12;
        IHttpRetryMode iHttpRetryMode;
        q qVarA;
        IHttpRetryMode iHttpRetryMode2;
        int i13;
        int i14;
        List<IHttpRetryMode> list2;
        String str2;
        StringBuilder sb2;
        AbsHttpVars absHttpVars;
        int i15;
        StringBuilder sb3;
        int i16;
        String str3;
        KGHttpProxy kGHttpProxyG;
        int i17;
        Request.Builder builderF;
        int i18;
        nz.g gVarT;
        Request.Builder builder;
        int i19;
        nz.f fVarR;
        Request.Builder builder2;
        String strB;
        Proxy proxyA;
        Header[] allHeaders;
        String str4;
        nz.g gVar;
        Request.Builder builder3;
        nz.g gVar2;
        String str5;
        List<AckHostConfigEntity.UrlHostEntity> ackHostList;
        String str6;
        nz.g gVar3;
        Request.Builder builder4;
        int i21;
        Request.Builder builderF2;
        Pair<Response, Boolean> pairG;
        AbsAckInterceptor absAckInterceptor = this;
        Request request = chain.request();
        boolean zIsProxyEnable = request.isProxyEnable();
        AbsHttpVars absHttpVarsD = d();
        IRetryStrategy iRetryStrategyK = absHttpVarsD.k();
        HttpUrl httpUrlUrl = request.url();
        StringBuilder sb4 = new StringBuilder();
        if (iRetryStrategyK != null) {
            String[] multiUrl = httpUrlUrl.getMultiUrl();
            boolean z11 = true;
            if (multiUrl != null) {
                arrayList = new ArrayList<>(multiUrl.length);
                for (String str7 : multiUrl) {
                    try {
                        arrayList.add(httpUrlUrl.newBuilder().host(new URI(str7).getHost()).toString());
                    } catch (URISyntaxException e11) {
                        e11.printStackTrace();
                    }
                }
                if (multiUrl.length != 0) {
                    string = multiUrl[0];
                } else {
                    str = "";
                }
                if (!x.e().f(str)) {
                    throw new ServerFlowControlException("服务端流量控制");
                }
                listE = absAckInterceptor.e(arrayList);
                if (listE != null || listE.isEmpty()) {
                    z11 = false;
                } else {
                    arrayList = listE;
                }
                listD = iRetryStrategyK.d(arrayList, zIsProxyEnable, absHttpVarsD);
                if (listD != null || listD.size() == 0) {
                    listD = l.f().d(arrayList, zIsProxyEnable, absHttpVarsD);
                }
                list = listD;
                if (z11) {
                    absAckInterceptor.a(str, list);
                }
                headersBuild = request.headers().newBuilder().build();
                size = list.size();
                i11 = size - 1;
                i12 = 0;
                while (i12 <= i11) {
                    iHttpRetryMode = list.get(i12);
                    if (iHttpRetryMode == null) {
                        i13 = i12;
                        i16 = size;
                        list2 = list;
                        str2 = str;
                        sb3 = sb4;
                        absHttpVars = absHttpVarsD;
                        i15 = i11;
                    } else {
                        qVarA = iHttpRetryMode.a();
                        qVarA.f101619m.i(httpUrlUrl.isEnableWns());
                        try {
                            str3 = qVarA.f101610d;
                            kGHttpProxyG = iHttpRetryMode.g();
                            absAckInterceptor.l(i12, iHttpRetryMode);
                            iHttpRetryMode2 = iHttpRetryMode;
                            i17 = i12;
                            try {
                                builderF = f(request, absHttpVarsD, httpUrlUrl, headersBuild, i12, iHttpRetryMode, qVarA);
                                if (kGHttpProxyG != null) {
                                    try {
                                        gVarT = kGHttpProxyG.t();
                                        if (gVarT != null) {
                                            String strO = kGHttpProxyG.o();
                                            String str8 = "https";
                                            if (kGHttpProxyG.p() || TextUtils.isEmpty(strO) || (ackHostList = AckManager.d().getAckHostList(strO)) == null || ackHostList.size() <= 0) {
                                                str4 = "https";
                                                gVar = gVarT;
                                                builder3 = builderF;
                                                i19 = i11;
                                                i14 = size;
                                                list2 = list;
                                                str2 = str;
                                                sb2 = sb4;
                                                absHttpVars = absHttpVarsD;
                                            } else {
                                                Request.Builder builder5 = null;
                                                Response response = null;
                                                for (AckHostConfigEntity.UrlHostEntity urlHostEntity : ackHostList) {
                                                    if (urlHostEntity != null && (!m.i(str3) || TextUtils.isEmpty(urlHostEntity.f101359b) || urlHostEntity.f101359b.contains("com") || !m.j(urlHostEntity.f101359b))) {
                                                        gVarT.f162252c = urlHostEntity.f101359b;
                                                        if (urlHostEntity.f101360c != 2) {
                                                            if (builder5 != null) {
                                                                i21 = i11;
                                                                absHttpVars = absHttpVarsD;
                                                                builder4 = builderF;
                                                                try {
                                                                    builderF2 = f(request, absHttpVarsD, httpUrlUrl, headersBuild, i17, iHttpRetryMode2, qVarA);
                                                                } catch (Exception e12) {
                                                                    e = e12;
                                                                    list2 = list;
                                                                    str2 = str;
                                                                    sb2 = sb4;
                                                                    i13 = i17;
                                                                    i14 = size;
                                                                    i15 = i21;
                                                                    sb3 = sb2;
                                                                    sb3.append("[");
                                                                    sb3.append(i13);
                                                                    sb3.append("]");
                                                                    sb3.append(e.getMessage());
                                                                    i16 = i14;
                                                                    iHttpRetryMode2.e(e, i16, i13 + 1);
                                                                    if (i15 != i13) {
                                                                        e.addSuppressed(new IllegalStateException(sb3.toString()));
                                                                        throw e;
                                                                    }
                                                                    i12 = i13 + 1;
                                                                    absAckInterceptor = this;
                                                                    sb4 = sb3;
                                                                    i11 = i15;
                                                                    absHttpVarsD = absHttpVars;
                                                                    list = list2;
                                                                    str = str2;
                                                                    size = i16;
                                                                }
                                                            } else {
                                                                builder4 = builderF;
                                                                i21 = i11;
                                                                absHttpVars = absHttpVarsD;
                                                                builderF2 = builder4;
                                                            }
                                                            try {
                                                                String strB2 = b(headersBuild, builderF2, str3, gVarT.f162257h, gVarT.f162255f, urlHostEntity.f101359b, gVarT.c(str8.equalsIgnoreCase(Uri.parse(str3).getScheme())));
                                                                try {
                                                                    i18 = i21;
                                                                    i14 = size;
                                                                    list2 = list;
                                                                    str2 = str;
                                                                    sb2 = sb4;
                                                                    gVar3 = gVarT;
                                                                    str6 = str8;
                                                                    try {
                                                                        Pair<Response, Boolean> pairG2 = g(chain, request, str, sb4, size, i17, httpUrlUrl.getCacheStrategy(), httpUrlUrl.getWeakNetStrategy(), httpUrlUrl.getCustomCacheKey(), iHttpRetryMode2, qVarA, builderF2, strB2, null);
                                                                        if (!pairG2.second.booleanValue()) {
                                                                            return pairG2.first;
                                                                        }
                                                                        response = pairG2.first;
                                                                        builder5 = builderF2;
                                                                        str3 = strB2;
                                                                    } catch (Exception e13) {
                                                                        e = e13;
                                                                        try {
                                                                            e.printStackTrace();
                                                                        } catch (Exception e14) {
                                                                            e = e14;
                                                                            i13 = i17;
                                                                            i15 = i18;
                                                                            sb3 = sb2;
                                                                            sb3.append("[");
                                                                            sb3.append(i13);
                                                                            sb3.append("]");
                                                                            sb3.append(e.getMessage());
                                                                            i16 = i14;
                                                                            iHttpRetryMode2.e(e, i16, i13 + 1);
                                                                            if (i15 != i13) {
                                                                                e.addSuppressed(new IllegalStateException(sb3.toString()));
                                                                                throw e;
                                                                            }
                                                                            i12 = i13 + 1;
                                                                            absAckInterceptor = this;
                                                                            sb4 = sb3;
                                                                            i11 = i15;
                                                                            absHttpVarsD = absHttpVars;
                                                                            list = list2;
                                                                            str = str2;
                                                                            size = i16;
                                                                        }
                                                                    }
                                                                } catch (Exception e15) {
                                                                    e = e15;
                                                                    list2 = list;
                                                                    str2 = str;
                                                                    sb2 = sb4;
                                                                    gVar3 = gVarT;
                                                                    str6 = str8;
                                                                    i18 = i21;
                                                                    i14 = size;
                                                                }
                                                            } catch (Exception e16) {
                                                                e = e16;
                                                                list2 = list;
                                                                str2 = str;
                                                                sb2 = sb4;
                                                                i18 = i21;
                                                                i14 = size;
                                                            }
                                                        } else {
                                                            str6 = str8;
                                                            gVar3 = gVarT;
                                                            builder4 = builderF;
                                                            i18 = i11;
                                                            i14 = size;
                                                            list2 = list;
                                                            str2 = str;
                                                            sb2 = sb4;
                                                            absHttpVars = absHttpVarsD;
                                                        }
                                                        size = i14;
                                                        absHttpVarsD = absHttpVars;
                                                        builderF = builder4;
                                                        i11 = i18;
                                                        list = list2;
                                                        str = str2;
                                                        sb4 = sb2;
                                                        gVarT = gVar3;
                                                        str8 = str6;
                                                    }
                                                }
                                                str4 = str8;
                                                gVar = gVarT;
                                                builder3 = builderF;
                                                i19 = i11;
                                                i14 = size;
                                                list2 = list;
                                                str2 = str;
                                                sb2 = sb4;
                                                absHttpVars = absHttpVarsD;
                                                if (response != null) {
                                                    return response;
                                                }
                                            }
                                            String str9 = str3;
                                            gVar2 = gVar;
                                            if (TextUtils.isEmpty(gVar2.f162252c)) {
                                                str5 = gVar2.f162256g;
                                            } else {
                                                str5 = gVar2.f162252c;
                                            }
                                            strB = b(headersBuild, builder3, str9, gVar2.f162257h, gVar2.f162255f, str5, gVar2.c(str4.equalsIgnoreCase(Uri.parse(str9).getScheme())));
                                            proxyA = null;
                                            builder2 = builder3;
                                        } else {
                                            builder = builderF;
                                            i19 = i11;
                                            i14 = size;
                                            list2 = list;
                                            str2 = str;
                                            sb2 = sb4;
                                            absHttpVars = absHttpVarsD;
                                            fVarR = kGHttpProxyG.r();
                                            if (fVarR != null || fVarR.a() == null) {
                                                builder2 = builder;
                                            } else {
                                                HeaderGroup headerGroupN = kGHttpProxyG.n();
                                                if (headerGroupN != null && (allHeaders = headerGroupN.getAllHeaders()) != null) {
                                                    int length = allHeaders.length;
                                                    int i22 = 0;
                                                    while (i22 < length) {
                                                        Header header = allHeaders[i22];
                                                        Request.Builder builder6 = builder;
                                                        builder6.addHeader(header.getName(), header.getValue());
                                                        i22++;
                                                        builder = builder6;
                                                    }
                                                }
                                                builder2 = builder;
                                                HttpHost httpHostA = fVarR.a();
                                                if (fVarR.d()) {
                                                    fVarR.b();
                                                    nz.c.a();
                                                    httpHostA.getHostName();
                                                    httpHostA.getPort();
                                                    throw null;
                                                }
                                                strB = str3;
                                                proxyA = nz.e.a(fVarR, httpHostA);
                                            }
                                        }
                                        pairG = g(chain, request, str2, sb2, i14, i17, httpUrlUrl.getCacheStrategy(), httpUrlUrl.getWeakNetStrategy(), httpUrlUrl.getCustomCacheKey(), iHttpRetryMode2, qVarA, builder2, strB, proxyA);
                                        if (!pairG.second.booleanValue()) {
                                            return pairG.first;
                                        }
                                        i13 = i17;
                                        i15 = i19;
                                        if (i15 == i13) {
                                            try {
                                                return pairG.first;
                                            } catch (Exception e17) {
                                                e = e17;
                                                sb3 = sb2;
                                                sb3.append("[");
                                                sb3.append(i13);
                                                sb3.append("]");
                                                sb3.append(e.getMessage());
                                                i16 = i14;
                                                iHttpRetryMode2.e(e, i16, i13 + 1);
                                                if (i15 != i13) {
                                                    e.addSuppressed(new IllegalStateException(sb3.toString()));
                                                    throw e;
                                                }
                                                i12 = i13 + 1;
                                                absAckInterceptor = this;
                                                sb4 = sb3;
                                                i11 = i15;
                                                absHttpVarsD = absHttpVars;
                                                list = list2;
                                                str = str2;
                                                size = i16;
                                            }
                                        } else {
                                            i16 = i14;
                                            sb3 = sb2;
                                        }
                                    } catch (Exception e18) {
                                        e = e18;
                                        i18 = i11;
                                        i14 = size;
                                        list2 = list;
                                        str2 = str;
                                        sb2 = sb4;
                                        absHttpVars = absHttpVarsD;
                                    }
                                } else {
                                    i19 = i11;
                                    i14 = size;
                                    list2 = list;
                                    str2 = str;
                                    sb2 = sb4;
                                    absHttpVars = absHttpVarsD;
                                    builder2 = builderF;
                                }
                                strB = str3;
                                proxyA = null;
                                pairG = g(chain, request, str2, sb2, i14, i17, httpUrlUrl.getCacheStrategy(), httpUrlUrl.getWeakNetStrategy(), httpUrlUrl.getCustomCacheKey(), iHttpRetryMode2, qVarA, builder2, strB, proxyA);
                                if (!pairG.second.booleanValue()) {
                                    return pairG.first;
                                }
                                i13 = i17;
                                i15 = i19;
                                if (i15 == i13) {
                                    return pairG.first;
                                }
                                i16 = i14;
                                sb3 = sb2;
                            } catch (Exception e19) {
                                e = e19;
                                i14 = size;
                                list2 = list;
                                str2 = str;
                                sb2 = sb4;
                                absHttpVars = absHttpVarsD;
                                i13 = i17;
                                i15 = i11;
                                sb3 = sb2;
                                sb3.append("[");
                                sb3.append(i13);
                                sb3.append("]");
                                sb3.append(e.getMessage());
                                i16 = i14;
                                iHttpRetryMode2.e(e, i16, i13 + 1);
                                if (i15 != i13) {
                                    e.addSuppressed(new IllegalStateException(sb3.toString()));
                                    throw e;
                                }
                                i12 = i13 + 1;
                                absAckInterceptor = this;
                                sb4 = sb3;
                                i11 = i15;
                                absHttpVarsD = absHttpVars;
                                list = list2;
                                str = str2;
                                size = i16;
                            }
                        } catch (Exception e21) {
                            e = e21;
                            iHttpRetryMode2 = iHttpRetryMode;
                            i13 = i12;
                            i14 = size;
                            list2 = list;
                            str2 = str;
                            sb2 = sb4;
                            absHttpVars = absHttpVarsD;
                        }
                    }
                    i12 = i13 + 1;
                    absAckInterceptor = this;
                    sb4 = sb3;
                    i11 = i15;
                    absHttpVarsD = absHttpVars;
                    list = list2;
                    str = str2;
                    size = i16;
                }
            } else {
                arrayList = new ArrayList<>(1);
                arrayList.add(httpUrlUrl.toString());
                string = httpUrlUrl.toString();
            }
            str = string;
            if (!x.e().f(str)) {
                throw new ServerFlowControlException("服务端流量控制");
            }
            listE = absAckInterceptor.e(arrayList);
            if (listE != null) {
                z11 = false;
            } else {
                z11 = false;
            }
            listD = iRetryStrategyK.d(arrayList, zIsProxyEnable, absHttpVarsD);
            if (listD != null) {
                listD = l.f().d(arrayList, zIsProxyEnable, absHttpVarsD);
            } else {
                listD = l.f().d(arrayList, zIsProxyEnable, absHttpVarsD);
            }
            list = listD;
            if (z11) {
                absAckInterceptor.a(str, list);
            }
            headersBuild = request.headers().newBuilder().build();
            size = list.size();
            i11 = size - 1;
            i12 = 0;
            while (i12 <= i11) {
                iHttpRetryMode = list.get(i12);
                if (iHttpRetryMode == null) {
                    i13 = i12;
                    i16 = size;
                    list2 = list;
                    str2 = str;
                    sb3 = sb4;
                    absHttpVars = absHttpVarsD;
                    i15 = i11;
                } else {
                    qVarA = iHttpRetryMode.a();
                    qVarA.f101619m.i(httpUrlUrl.isEnableWns());
                    str3 = qVarA.f101610d;
                    kGHttpProxyG = iHttpRetryMode.g();
                    absAckInterceptor.l(i12, iHttpRetryMode);
                    iHttpRetryMode2 = iHttpRetryMode;
                    i17 = i12;
                    builderF = f(request, absHttpVarsD, httpUrlUrl, headersBuild, i12, iHttpRetryMode, qVarA);
                    if (kGHttpProxyG != null) {
                        gVarT = kGHttpProxyG.t();
                        if (gVarT != null) {
                            String strO2 = kGHttpProxyG.o();
                            String str10 = "https";
                            if (kGHttpProxyG.p()) {
                                str4 = "https";
                                gVar = gVarT;
                                builder3 = builderF;
                                i19 = i11;
                                i14 = size;
                                list2 = list;
                                str2 = str;
                                sb2 = sb4;
                                absHttpVars = absHttpVarsD;
                                String str11 = str3;
                                gVar2 = gVar;
                                if (TextUtils.isEmpty(gVar2.f162252c)) {
                                    str5 = gVar2.f162256g;
                                } else {
                                    str5 = gVar2.f162252c;
                                }
                                strB = b(headersBuild, builder3, str11, gVar2.f162257h, gVar2.f162255f, str5, gVar2.c(str4.equalsIgnoreCase(Uri.parse(str11).getScheme())));
                                proxyA = null;
                                builder2 = builder3;
                            } else {
                                str4 = "https";
                                gVar = gVarT;
                                builder3 = builderF;
                                i19 = i11;
                                i14 = size;
                                list2 = list;
                                str2 = str;
                                sb2 = sb4;
                                absHttpVars = absHttpVarsD;
                                String str12 = str3;
                                gVar2 = gVar;
                                if (TextUtils.isEmpty(gVar2.f162252c)) {
                                    str5 = gVar2.f162256g;
                                } else {
                                    str5 = gVar2.f162252c;
                                }
                                strB = b(headersBuild, builder3, str12, gVar2.f162257h, gVar2.f162255f, str5, gVar2.c(str4.equalsIgnoreCase(Uri.parse(str12).getScheme())));
                                proxyA = null;
                                builder2 = builder3;
                            }
                        } else {
                            builder = builderF;
                            i19 = i11;
                            i14 = size;
                            list2 = list;
                            str2 = str;
                            sb2 = sb4;
                            absHttpVars = absHttpVarsD;
                            fVarR = kGHttpProxyG.r();
                            if (fVarR != null) {
                            }
                            builder2 = builder;
                        }
                        pairG = g(chain, request, str2, sb2, i14, i17, httpUrlUrl.getCacheStrategy(), httpUrlUrl.getWeakNetStrategy(), httpUrlUrl.getCustomCacheKey(), iHttpRetryMode2, qVarA, builder2, strB, proxyA);
                        if (!pairG.second.booleanValue()) {
                            return pairG.first;
                        }
                        i13 = i17;
                        i15 = i19;
                        if (i15 == i13) {
                            return pairG.first;
                        }
                        i16 = i14;
                        sb3 = sb2;
                    } else {
                        i19 = i11;
                        i14 = size;
                        list2 = list;
                        str2 = str;
                        sb2 = sb4;
                        absHttpVars = absHttpVarsD;
                        builder2 = builderF;
                    }
                    strB = str3;
                    proxyA = null;
                    pairG = g(chain, request, str2, sb2, i14, i17, httpUrlUrl.getCacheStrategy(), httpUrlUrl.getWeakNetStrategy(), httpUrlUrl.getCustomCacheKey(), iHttpRetryMode2, qVarA, builder2, strB, proxyA);
                    if (!pairG.second.booleanValue()) {
                        return pairG.first;
                    }
                    i13 = i17;
                    i15 = i19;
                    if (i15 == i13) {
                        return pairG.first;
                    }
                    i16 = i14;
                    sb3 = sb2;
                }
                i12 = i13 + 1;
                absAckInterceptor = this;
                sb4 = sb3;
                i11 = i15;
                absHttpVarsD = absHttpVars;
                list = list2;
                str = str2;
                size = i16;
            }
        }
        return chain.proceed(request.newBuilder().addHeader(HttpHeader.REQ.ACCEPT_ENCODING, "gzip, deflate").addHeader("User-Agent", j(httpUrlUrl != null ? httpUrlUrl.toString() : "", d(), httpUrlUrl.getModuleName())).build());
    }
}
