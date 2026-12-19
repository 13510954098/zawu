package com.bytedance.ug.sdk.luckydog.api.network;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.jsonopt.JsonOptUtil;
import com.bytedance.bdlocation.monitor.LocationMonitorConst;
import com.bytedance.knot.base.Context;
import com.bytedance.knot.base.annotation.ExcludeScope;
import com.bytedance.knot.base.annotation.MatchScope;
import com.bytedance.knot.base.annotation.Proxy;
import com.bytedance.knot.base.annotation.ProxyType;
import com.bytedance.knot.base.annotation.Scope;
import com.bytedance.platform.godzilla.bytecode.opt.instrument.StringHelper;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.AppExtraConfig;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.model.ColdPathInfo;
import com.bytedance.ug.sdk.luckydog.api.settings.model.CoolingConfig;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogUtils;
import com.bytedance.ug.sdk.luckydog.api.util.UriUtils;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionCompatibleHelper;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.zip.GZIPInputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class LuckyDogCookieInterceptor implements Interceptor {
    @MatchScope(type = Scope.ALL)
    @ExcludeScope({"com.bytedance.platform.godzilla.bytecode.opt.instrument.StringHelper"})
    @Proxy(type = ProxyType.NEW, value = "java.lang.String")
    public static String h(Context context, byte[] bArr) {
        return StringHelper.c(bArr);
    }

    @MatchScope(type = Scope.ALL)
    @ExcludeScope({"com.bytedance.platform.godzilla.bytecode.opt.instrument.StringHelper"})
    @Proxy(type = ProxyType.NEW, value = "java.lang.String")
    public static String i(Context context, byte[] bArr, String str) throws UnsupportedEncodingException {
        return StringHelper.g(bArr, str);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0273 A[Catch: all -> 0x02cd, TRY_LEAVE, TryCatch #19 {all -> 0x02cd, blocks: (B:102:0x0259, B:104:0x0273, B:106:0x0279, B:112:0x028b, B:113:0x0290, B:115:0x02a7, B:117:0x02b7, B:118:0x02bb, B:109:0x0281), top: B:238:0x0259, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0288  */
    /* JADX WARN: Code duplicated, block: B:112:0x028b A[Catch: all -> 0x02cd, TryCatch #19 {all -> 0x02cd, blocks: (B:102:0x0259, B:104:0x0273, B:106:0x0279, B:112:0x028b, B:113:0x0290, B:115:0x02a7, B:117:0x02b7, B:118:0x02bb, B:109:0x0281), top: B:238:0x0259, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x02a7 A[Catch: all -> 0x02cd, TryCatch #19 {all -> 0x02cd, blocks: (B:102:0x0259, B:104:0x0273, B:106:0x0279, B:112:0x028b, B:113:0x0290, B:115:0x02a7, B:117:0x02b7, B:118:0x02bb, B:109:0x0281), top: B:238:0x0259, inners: #6 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:200:0x0335 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x032c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x00e2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x014c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x033e A[EXC_TOP_SPLITTER, PHI: r1 r2 r3 r22 r25 r27
      0x033e: PHI (r1v8 java.lang.String) = (r1v7 java.lang.String), (r1v26 java.lang.String) binds: [B:178:0x03a3, B:145:0x033c] A[DONT_GENERATE, DONT_INLINE]
      0x033e: PHI (r2v10 java.util.zip.GZIPInputStream) = (r2v9 java.util.zip.GZIPInputStream), (r2v21 java.util.zip.GZIPInputStream) binds: [B:178:0x03a3, B:145:0x033c] A[DONT_GENERATE, DONT_INLINE]
      0x033e: PHI (r3v5 com.bytedance.retrofit2.mime.TypedOutput) = (r3v4 com.bytedance.retrofit2.mime.TypedOutput), (r3v11 com.bytedance.retrofit2.mime.TypedOutput) binds: [B:178:0x03a3, B:145:0x033c] A[DONT_GENERATE, DONT_INLINE]
      0x033e: PHI (r22v5 com.bytedance.retrofit2.client.Request) = (r22v4 com.bytedance.retrofit2.client.Request), (r22v12 com.bytedance.retrofit2.client.Request) binds: [B:178:0x03a3, B:145:0x033c] A[DONT_GENERATE, DONT_INLINE]
      0x033e: PHI (r25v5 java.lang.String) = (r25v4 java.lang.String), (r25v13 java.lang.String) binds: [B:178:0x03a3, B:145:0x033c] A[DONT_GENERATE, DONT_INLINE]
      0x033e: PHI (r27v5 java.util.ArrayList) = (r27v4 java.util.ArrayList), (r27v13 java.util.ArrayList) binds: [B:178:0x03a3, B:145:0x033c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:222:0x0393 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x038a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x0323 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x024e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:260:0x039c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0190 A[EDGE_INSN: B:268:0x0190->B:70:0x0190 BREAK  A[LOOP:0: B:246:0x016f->B:67:0x017c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0099 A[Catch: all -> 0x035e, TRY_ENTER, TRY_LEAVE, TryCatch #32 {all -> 0x035e, blocks: (B:15:0x0057, B:22:0x0085, B:29:0x0099, B:32:0x00ad, B:36:0x00b9), top: B:264:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x00a7 A[Catch: all -> 0x0082, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x0082, blocks: (B:18:0x0071, B:25:0x008e, B:31:0x00a7, B:34:0x00b3), top: B:224:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b3 A[Catch: all -> 0x0082, TRY_ENTER, TRY_LEAVE, TryCatch #12 {all -> 0x0082, blocks: (B:18:0x0071, B:25:0x008e, B:31:0x00a7, B:34:0x00b3), top: B:224:0x0071 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00b9 A[Catch: all -> 0x035e, TRY_ENTER, TRY_LEAVE, TryCatch #32 {all -> 0x035e, blocks: (B:15:0x0057, B:22:0x0085, B:29:0x0099, B:32:0x00ad, B:36:0x00b9), top: B:264:0x0057 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00db A[Catch: all -> 0x0351, TRY_LEAVE, TryCatch #24 {all -> 0x0351, blocks: (B:38:0x00c7, B:40:0x00db), top: B:248:0x00c7 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0138  */
    /* JADX WARN: Code duplicated, block: B:65:0x0178  */
    /* JADX WARN: Code duplicated, block: B:95:0x023e  */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request;
        GZIPInputStream gZIPInputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayInputStream byteArrayInputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        String queryParameter;
        Uri.Builder builderBuildUpon;
        TypedOutput typedOutput;
        Uri.Builder builder;
        String str;
        Uri.Builder builder2;
        String strH;
        TypedOutput typedOutput2;
        String str2;
        GZIPInputStream gZIPInputStream2;
        ByteArrayInputStream byteArrayInputStream2;
        ByteArrayOutputStream byteArrayOutputStream3;
        JSONObject jSONObject;
        byte[] bytes;
        Pair<byte[], String> pairTryCompressData;
        ByteArrayOutputStream byteArrayOutputStream4;
        ByteArrayInputStream byteArrayInputStream3;
        GZIPInputStream gZIPInputStream3;
        GZIPInputStream gZIPInputStream4;
        ByteArrayInputStream byteArrayInputStream4;
        TypedOutput typedOutput3;
        ByteArrayOutputStream byteArrayOutputStream5;
        byte[] bArr;
        int i11;
        Request request2 = chain.request();
        if (request2 == null) {
            return chain.proceed(null);
        }
        Request requestB = NetWorkColourManager.a().b(request2);
        String url = requestB.getUrl();
        String path = requestB.getPath();
        if (!InterceptorUtil.c(path)) {
            return chain.proceed(requestB);
        }
        if (g(path)) {
            return chain.proceed(null);
        }
        ArrayList arrayList = new ArrayList(requestB.getHeaders());
        String strC = c(requestB.getHeaders());
        TypedOutput body = requestB.getBody();
        try {
            arrayList.add(new Header("X-Bdn-Env", LuckyDogLocalStorage.c()));
            LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.A;
            if (luckyDogApiConfigManager.l() != 2329) {
                try {
                    arrayList.add(new Header("X-Siren", d(10)));
                    if (!TextUtils.equals(path, "/luckycat/activity/settings/get_static_settings/") || TextUtils.equals(path, "/luckycat/activity/settings/get_dynamic_settings/")) {
                        queryParameter = Uri.parse(url).getQueryParameter("device_platform");
                        if (luckyDogApiConfigManager.V()) {
                            url = UriUtils.f94377a.b(url, "device_platform", true);
                        }
                        if (!TextUtils.isEmpty(queryParameter) || luckyDogApiConfigManager.V()) {
                            LuckyDogLogger.d("LuckyDogCookieInterceptor", "device_platform is empty");
                            url = UriUtils.f94377a.a(url, "device_platform", RomUtils.OS_ANDROID);
                        }
                    }
                    url = url;
                    try {
                        try {
                            builderBuildUpon = Uri.parse(url).buildUpon();
                            if (!"get".equalsIgnoreCase(requestB.getMethod())) {
                                if (body instanceof TypedByteArray) {
                                    try {
                                        byte[] bytes2 = ((TypedByteArray) body).getBytes();
                                        str = DownloadHelper.GZIP;
                                        builder2 = builderBuildUpon;
                                        arrayList = arrayList;
                                        url = url;
                                        try {
                                            strH = h(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/api/network/LuckyDogCookieInterceptor", "intercept", "", "LuckyDogCookieInterceptor"), bytes2);
                                            request = requestB;
                                            typedOutput2 = body;
                                            str2 = strC;
                                            gZIPInputStream2 = null;
                                            byteArrayInputStream2 = null;
                                            byteArrayOutputStream3 = null;
                                            byteArrayOutputStream2 = null;
                                            path = path;
                                            try {
                                                LuckyDogLogger.a("LuckyDogCookieInterceptor", "originBody = " + strH);
                                                if (TextUtils.isEmpty(strH) && LuckyDogUtils.h(strH)) {
                                                    try {
                                                        jSONObject = new JSONObject(strH);
                                                    } catch (JSONException e11) {
                                                        LuckyDogLogger.i("LuckyDogCookieInterceptor", e11.getMessage());
                                                        jSONObject = null;
                                                    }
                                                    if (jSONObject == null) {
                                                        jSONObject = new JSONObject();
                                                    }
                                                    jSONObject.put("act_common", b());
                                                    bytes = jSONObject.toString().getBytes();
                                                    if (str.equalsIgnoreCase(str2)) {
                                                        bytes = (byte[]) pairTryCompressData.first;
                                                    }
                                                    gZIPInputStream = gZIPInputStream2;
                                                    byteArrayInputStream = byteArrayInputStream2;
                                                    body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    builder = builder2;
                                                    url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                                    LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    if (byteArrayInputStream != null) {
                                                        byteArrayInputStream.close();
                                                    }
                                                    if (byteArrayOutputStream2 != null) {
                                                        byteArrayOutputStream2.close();
                                                    }
                                                    if (gZIPInputStream != null) {
                                                        gZIPInputStream.close();
                                                    }
                                                } else {
                                                    jSONObject = null;
                                                    if (jSONObject == null) {
                                                        jSONObject = new JSONObject();
                                                    }
                                                    jSONObject.put("act_common", b());
                                                    bytes = jSONObject.toString().getBytes();
                                                    if (str.equalsIgnoreCase(str2) && (pairTryCompressData = RetrofitUtils.tryCompressData(jSONObject.toString().getBytes(), RetrofitUtils.CompressType.GZIP)) != null) {
                                                        bytes = (byte[]) pairTryCompressData.first;
                                                    }
                                                    gZIPInputStream = gZIPInputStream2;
                                                    byteArrayInputStream = byteArrayInputStream2;
                                                    body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    builder = builder2;
                                                    try {
                                                        url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                                        try {
                                                            LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                                            if (byteArrayOutputStream != null) {
                                                                try {
                                                                    byteArrayOutputStream.close();
                                                                } catch (IOException unused) {
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "outputStream close meet IOException");
                                                                }
                                                            }
                                                            if (byteArrayInputStream != null) {
                                                                try {
                                                                    byteArrayInputStream.close();
                                                                } catch (IOException unused2) {
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "inputStream close meet IOException");
                                                                }
                                                            }
                                                            if (byteArrayOutputStream2 != null) {
                                                                try {
                                                                    byteArrayOutputStream2.close();
                                                                } catch (IOException unused3) {
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "byteArrayOutputStream close meet IOException");
                                                                }
                                                            }
                                                            if (gZIPInputStream != null) {
                                                                try {
                                                                    gZIPInputStream.close();
                                                                } catch (IOException unused4) {
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "gis close meet IOException");
                                                                }
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                                                            if (byteArrayOutputStream != null) {
                                                                try {
                                                                    byteArrayOutputStream.close();
                                                                } catch (IOException unused5) {
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "outputStream close meet IOException");
                                                                }
                                                            }
                                                            if (byteArrayInputStream != null) {
                                                                try {
                                                                    byteArrayInputStream.close();
                                                                } catch (IOException unused6) {
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "inputStream close meet IOException");
                                                                }
                                                            }
                                                            if (byteArrayOutputStream2 != null) {
                                                                try {
                                                                    byteArrayOutputStream2.close();
                                                                } catch (IOException unused7) {
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "byteArrayOutputStream close meet IOException");
                                                                }
                                                            }
                                                            if (gZIPInputStream != null) {
                                                                gZIPInputStream.close();
                                                            }
                                                        }
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        url = url;
                                                    }
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                byteArrayInputStream = byteArrayInputStream2;
                                                byteArrayOutputStream = byteArrayOutputStream3;
                                                body = typedOutput2;
                                                gZIPInputStream = gZIPInputStream2;
                                                url = url;
                                                LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                                                if (byteArrayOutputStream != null) {
                                                    byteArrayOutputStream.close();
                                                }
                                                if (byteArrayInputStream != null) {
                                                    byteArrayInputStream.close();
                                                }
                                                if (byteArrayOutputStream2 != null) {
                                                    byteArrayOutputStream2.close();
                                                }
                                                if (gZIPInputStream != null) {
                                                    gZIPInputStream.close();
                                                }
                                                Request requestBuild = request.newBuilder().url(url).headers(arrayList).method(request.getMethod(), body).build();
                                                j(requestBuild);
                                                SsResponse ssResponseProceed = chain.proceed(requestBuild);
                                                e(path, ssResponseProceed);
                                                return ssResponseProceed;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            path = path;
                                            request = requestB;
                                            url = url;
                                            body = body;
                                            gZIPInputStream = null;
                                            byteArrayOutputStream = null;
                                            byteArrayInputStream = null;
                                            byteArrayOutputStream2 = null;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        request = requestB;
                                        url = url;
                                        gZIPInputStream = null;
                                        byteArrayOutputStream = null;
                                        byteArrayInputStream = null;
                                        byteArrayOutputStream2 = null;
                                        LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                                        if (byteArrayOutputStream != null) {
                                            byteArrayOutputStream.close();
                                        }
                                        if (byteArrayInputStream != null) {
                                            byteArrayInputStream.close();
                                        }
                                        if (byteArrayOutputStream2 != null) {
                                            byteArrayOutputStream2.close();
                                        }
                                        if (gZIPInputStream != null) {
                                            gZIPInputStream.close();
                                        }
                                        Request requestBuild2 = request.newBuilder().url(url).headers(arrayList).method(request.getMethod(), body).build();
                                        j(requestBuild2);
                                        SsResponse ssResponseProceed2 = chain.proceed(requestBuild2);
                                        e(path, ssResponseProceed2);
                                        return ssResponseProceed2;
                                    }
                                } else {
                                    str = DownloadHelper.GZIP;
                                    builder2 = builderBuildUpon;
                                    arrayList = arrayList;
                                    url = url;
                                    try {
                                        if (str.equalsIgnoreCase(strC)) {
                                            try {
                                                byteArrayOutputStream4 = new ByteArrayOutputStream();
                                                try {
                                                    body.writeTo(byteArrayOutputStream4);
                                                    byteArrayInputStream3 = new ByteArrayInputStream(byteArrayOutputStream4.toByteArray());
                                                    try {
                                                        byteArrayOutputStream2 = new ByteArrayOutputStream();
                                                        try {
                                                            gZIPInputStream3 = new GZIPInputStream(byteArrayInputStream3);
                                                            try {
                                                                bArr = new byte[1024];
                                                                byteArrayInputStream4 = byteArrayInputStream3;
                                                                while (true) {
                                                                    try {
                                                                        i11 = gZIPInputStream3.read(bArr);
                                                                        gZIPInputStream4 = gZIPInputStream3;
                                                                        if (i11 != -1) {
                                                                            break;
                                                                        }
                                                                        try {
                                                                            byteArrayOutputStream2.write(bArr, 0, i11);
                                                                            gZIPInputStream3 = gZIPInputStream4;
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            byteArrayOutputStream2 = byteArrayOutputStream2;
                                                                            body = body;
                                                                            path = path;
                                                                            request = requestB;
                                                                            url = url;
                                                                            byteArrayInputStream = byteArrayInputStream4;
                                                                            gZIPInputStream = gZIPInputStream4;
                                                                            byteArrayOutputStream = byteArrayOutputStream4;
                                                                        }
                                                                    } catch (Throwable th8) {
                                                                        th = th8;
                                                                        gZIPInputStream4 = gZIPInputStream3;
                                                                    }
                                                                }
                                                                try {
                                                                    path = path;
                                                                    byteArrayOutputStream2 = byteArrayOutputStream2;
                                                                    typedOutput3 = body;
                                                                    byteArrayOutputStream5 = byteArrayOutputStream4;
                                                                    request = requestB;
                                                                    str2 = strC;
                                                                    try {
                                                                        strH = i(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/api/network/LuckyDogCookieInterceptor", "intercept", "", "LuckyDogCookieInterceptor"), byteArrayOutputStream2.toByteArray(), "utf-8");
                                                                        byteArrayInputStream2 = byteArrayInputStream4;
                                                                        gZIPInputStream2 = gZIPInputStream4;
                                                                        byteArrayOutputStream3 = byteArrayOutputStream5;
                                                                        typedOutput2 = typedOutput3;
                                                                        LuckyDogLogger.a("LuckyDogCookieInterceptor", "originBody = " + strH);
                                                                        if (TextUtils.isEmpty(strH)) {
                                                                            jSONObject = null;
                                                                            if (jSONObject == null) {
                                                                                jSONObject = new JSONObject();
                                                                            }
                                                                            jSONObject.put("act_common", b());
                                                                            bytes = jSONObject.toString().getBytes();
                                                                            if (str.equalsIgnoreCase(str2)) {
                                                                                bytes = (byte[]) pairTryCompressData.first;
                                                                            }
                                                                            gZIPInputStream = gZIPInputStream2;
                                                                            byteArrayInputStream = byteArrayInputStream2;
                                                                            body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                                                            byteArrayOutputStream = byteArrayOutputStream3;
                                                                            builder = builder2;
                                                                            url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                                                            LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                                                            if (byteArrayOutputStream != null) {
                                                                                byteArrayOutputStream.close();
                                                                            }
                                                                            if (byteArrayInputStream != null) {
                                                                                byteArrayInputStream.close();
                                                                            }
                                                                            if (byteArrayOutputStream2 != null) {
                                                                                byteArrayOutputStream2.close();
                                                                            }
                                                                            if (gZIPInputStream != null) {
                                                                                gZIPInputStream.close();
                                                                            }
                                                                        } else {
                                                                            jSONObject = null;
                                                                            if (jSONObject == null) {
                                                                                jSONObject = new JSONObject();
                                                                            }
                                                                            jSONObject.put("act_common", b());
                                                                            bytes = jSONObject.toString().getBytes();
                                                                            if (str.equalsIgnoreCase(str2)) {
                                                                                bytes = (byte[]) pairTryCompressData.first;
                                                                            }
                                                                            gZIPInputStream = gZIPInputStream2;
                                                                            byteArrayInputStream = byteArrayInputStream2;
                                                                            body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                                                            byteArrayOutputStream = byteArrayOutputStream3;
                                                                            builder = builder2;
                                                                            url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                                                            LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                                                            if (byteArrayOutputStream != null) {
                                                                                byteArrayOutputStream.close();
                                                                            }
                                                                            if (byteArrayInputStream != null) {
                                                                                byteArrayInputStream.close();
                                                                            }
                                                                            if (byteArrayOutputStream2 != null) {
                                                                                byteArrayOutputStream2.close();
                                                                            }
                                                                            if (gZIPInputStream != null) {
                                                                                gZIPInputStream.close();
                                                                            }
                                                                        }
                                                                    } catch (Throwable th9) {
                                                                        th = th9;
                                                                        url = url;
                                                                        byteArrayInputStream = byteArrayInputStream4;
                                                                        gZIPInputStream = gZIPInputStream4;
                                                                        byteArrayOutputStream = byteArrayOutputStream5;
                                                                        body = typedOutput3;
                                                                    }
                                                                } catch (Throwable th10) {
                                                                    th = th10;
                                                                    typedOutput3 = body;
                                                                    byteArrayOutputStream5 = byteArrayOutputStream4;
                                                                    path = path;
                                                                    request = requestB;
                                                                    url = url;
                                                                    byteArrayInputStream = byteArrayInputStream4;
                                                                    gZIPInputStream = gZIPInputStream4;
                                                                    byteArrayOutputStream = byteArrayOutputStream5;
                                                                    body = typedOutput3;
                                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                                                                    if (byteArrayOutputStream != null) {
                                                                        byteArrayOutputStream.close();
                                                                    }
                                                                    if (byteArrayInputStream != null) {
                                                                        byteArrayInputStream.close();
                                                                    }
                                                                    if (byteArrayOutputStream2 != null) {
                                                                        byteArrayOutputStream2.close();
                                                                    }
                                                                    if (gZIPInputStream != null) {
                                                                        gZIPInputStream.close();
                                                                    }
                                                                    Request requestBuild3 = request.newBuilder().url(url).headers(arrayList).method(request.getMethod(), body).build();
                                                                    j(requestBuild3);
                                                                    SsResponse ssResponseProceed3 = chain.proceed(requestBuild3);
                                                                    e(path, ssResponseProceed3);
                                                                    return ssResponseProceed3;
                                                                }
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                gZIPInputStream4 = gZIPInputStream3;
                                                                byteArrayInputStream4 = byteArrayInputStream3;
                                                            }
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                            byteArrayOutputStream2 = byteArrayOutputStream2;
                                                            path = path;
                                                            request = requestB;
                                                            url = url;
                                                            byteArrayInputStream = byteArrayInputStream3;
                                                            byteArrayOutputStream = byteArrayOutputStream4;
                                                            body = body;
                                                            gZIPInputStream = null;
                                                        }
                                                    } catch (Throwable th13) {
                                                        th = th13;
                                                        path = path;
                                                        request = requestB;
                                                        url = url;
                                                        byteArrayInputStream = byteArrayInputStream3;
                                                        byteArrayOutputStream = byteArrayOutputStream4;
                                                        body = body;
                                                        gZIPInputStream = null;
                                                        byteArrayOutputStream2 = null;
                                                    }
                                                } catch (Throwable th14) {
                                                    th = th14;
                                                    path = path;
                                                    request = requestB;
                                                    byteArrayOutputStream = byteArrayOutputStream4;
                                                    body = body;
                                                    gZIPInputStream = null;
                                                    byteArrayInputStream = null;
                                                    byteArrayOutputStream2 = null;
                                                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    if (byteArrayInputStream != null) {
                                                        byteArrayInputStream.close();
                                                    }
                                                    if (byteArrayOutputStream2 != null) {
                                                        byteArrayOutputStream2.close();
                                                    }
                                                    if (gZIPInputStream != null) {
                                                        gZIPInputStream.close();
                                                    }
                                                    Request requestBuild4 = request.newBuilder().url(url).headers(arrayList).method(request.getMethod(), body).build();
                                                    j(requestBuild4);
                                                    SsResponse ssResponseProceed4 = chain.proceed(requestBuild4);
                                                    e(path, ssResponseProceed4);
                                                    return ssResponseProceed4;
                                                }
                                            } catch (Throwable th15) {
                                                th = th15;
                                                path = path;
                                                request = requestB;
                                                url = url;
                                                body = body;
                                                gZIPInputStream = null;
                                                byteArrayOutputStream = null;
                                                byteArrayInputStream = null;
                                                byteArrayOutputStream2 = null;
                                                LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                                                if (byteArrayOutputStream != null) {
                                                    byteArrayOutputStream.close();
                                                }
                                                if (byteArrayInputStream != null) {
                                                    byteArrayInputStream.close();
                                                }
                                                if (byteArrayOutputStream2 != null) {
                                                    byteArrayOutputStream2.close();
                                                }
                                                if (gZIPInputStream != null) {
                                                    gZIPInputStream.close();
                                                }
                                                Request requestBuild5 = request.newBuilder().url(url).headers(arrayList).method(request.getMethod(), body).build();
                                                j(requestBuild5);
                                                SsResponse ssResponseProceed5 = chain.proceed(requestBuild5);
                                                e(path, ssResponseProceed5);
                                                return ssResponseProceed5;
                                            }
                                        } else {
                                            path = path;
                                            request = requestB;
                                            str2 = strC;
                                            try {
                                                byteArrayOutputStream3 = new ByteArrayOutputStream();
                                                typedOutput2 = body;
                                                if (typedOutput2 != null) {
                                                    try {
                                                        typedOutput2.writeTo(byteArrayOutputStream3);
                                                    } catch (Throwable th16) {
                                                        th = th16;
                                                        body = typedOutput2;
                                                        byteArrayOutputStream = byteArrayOutputStream3;
                                                        gZIPInputStream = null;
                                                        byteArrayInputStream = null;
                                                        byteArrayOutputStream2 = null;
                                                    }
                                                }
                                                strH = byteArrayOutputStream3.toString();
                                                gZIPInputStream2 = null;
                                                byteArrayInputStream2 = null;
                                                byteArrayOutputStream2 = null;
                                                LuckyDogLogger.a("LuckyDogCookieInterceptor", "originBody = " + strH);
                                                if (TextUtils.isEmpty(strH)) {
                                                    jSONObject = null;
                                                    if (jSONObject == null) {
                                                        jSONObject = new JSONObject();
                                                    }
                                                    jSONObject.put("act_common", b());
                                                    bytes = jSONObject.toString().getBytes();
                                                    if (str.equalsIgnoreCase(str2)) {
                                                        bytes = (byte[]) pairTryCompressData.first;
                                                    }
                                                    gZIPInputStream = gZIPInputStream2;
                                                    byteArrayInputStream = byteArrayInputStream2;
                                                    body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    builder = builder2;
                                                    url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                                    LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    if (byteArrayInputStream != null) {
                                                        byteArrayInputStream.close();
                                                    }
                                                    if (byteArrayOutputStream2 != null) {
                                                        byteArrayOutputStream2.close();
                                                    }
                                                    if (gZIPInputStream != null) {
                                                        gZIPInputStream.close();
                                                    }
                                                } else {
                                                    jSONObject = null;
                                                    if (jSONObject == null) {
                                                        jSONObject = new JSONObject();
                                                    }
                                                    jSONObject.put("act_common", b());
                                                    bytes = jSONObject.toString().getBytes();
                                                    if (str.equalsIgnoreCase(str2)) {
                                                        bytes = (byte[]) pairTryCompressData.first;
                                                    }
                                                    gZIPInputStream = gZIPInputStream2;
                                                    byteArrayInputStream = byteArrayInputStream2;
                                                    body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                                    byteArrayOutputStream = byteArrayOutputStream3;
                                                    builder = builder2;
                                                    url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                                    LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                                    if (byteArrayOutputStream != null) {
                                                        byteArrayOutputStream.close();
                                                    }
                                                    if (byteArrayInputStream != null) {
                                                        byteArrayInputStream.close();
                                                    }
                                                    if (byteArrayOutputStream2 != null) {
                                                        byteArrayOutputStream2.close();
                                                    }
                                                    if (gZIPInputStream != null) {
                                                        gZIPInputStream.close();
                                                    }
                                                }
                                            } catch (Throwable th17) {
                                                th = th17;
                                                typedOutput = body;
                                                body = typedOutput;
                                                url = url;
                                                gZIPInputStream = null;
                                                byteArrayOutputStream = null;
                                                byteArrayInputStream = null;
                                                byteArrayOutputStream2 = null;
                                            }
                                        }
                                    } catch (Throwable th18) {
                                        th = th18;
                                        path = path;
                                        request = requestB;
                                        typedOutput = body;
                                    }
                                }
                            } else {
                                typedOutput = body;
                                builder = builderBuildUpon;
                                arrayList = arrayList;
                                path = path;
                                url = url;
                                request = requestB;
                                try {
                                    a(builder);
                                    body = typedOutput;
                                    gZIPInputStream = null;
                                    byteArrayOutputStream = null;
                                    byteArrayInputStream = null;
                                    byteArrayOutputStream2 = null;
                                    url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                    LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                    if (byteArrayOutputStream != null) {
                                        byteArrayOutputStream.close();
                                    }
                                    if (byteArrayInputStream != null) {
                                        byteArrayInputStream.close();
                                    }
                                    if (byteArrayOutputStream2 != null) {
                                        byteArrayOutputStream2.close();
                                    }
                                    if (gZIPInputStream != null) {
                                        gZIPInputStream.close();
                                    }
                                } catch (Throwable th19) {
                                    th = th19;
                                    body = typedOutput;
                                    url = url;
                                    gZIPInputStream = null;
                                    byteArrayOutputStream = null;
                                    byteArrayInputStream = null;
                                    byteArrayOutputStream2 = null;
                                }
                            }
                        } catch (Throwable th20) {
                            th = th20;
                        }
                        LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        if (byteArrayInputStream != null) {
                            byteArrayInputStream.close();
                        }
                        if (byteArrayOutputStream2 != null) {
                            byteArrayOutputStream2.close();
                        }
                        if (gZIPInputStream != null) {
                            gZIPInputStream.close();
                        }
                    } catch (Throwable th21) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException unused8) {
                                LuckyDogLogger.d("LuckyDogCookieInterceptor", "outputStream close meet IOException");
                            }
                        }
                        if (byteArrayInputStream != null) {
                            try {
                                byteArrayInputStream.close();
                            } catch (IOException unused9) {
                                LuckyDogLogger.d("LuckyDogCookieInterceptor", "inputStream close meet IOException");
                            }
                        }
                        if (byteArrayOutputStream2 != null) {
                            try {
                                byteArrayOutputStream2.close();
                            } catch (IOException unused10) {
                                LuckyDogLogger.d("LuckyDogCookieInterceptor", "byteArrayOutputStream close meet IOException");
                            }
                        }
                        if (gZIPInputStream != null) {
                            try {
                                gZIPInputStream.close();
                                throw th21;
                            } catch (IOException unused11) {
                                LuckyDogLogger.d("LuckyDogCookieInterceptor", "gis close meet IOException");
                                throw th21;
                            }
                        }
                        throw th21;
                    }
                } catch (Throwable th22) {
                    th = th22;
                    arrayList = arrayList;
                    path = path;
                    request = requestB;
                    gZIPInputStream = null;
                    byteArrayOutputStream = null;
                    byteArrayInputStream = null;
                    byteArrayOutputStream2 = null;
                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    if (byteArrayOutputStream2 != null) {
                        byteArrayOutputStream2.close();
                    }
                    if (gZIPInputStream != null) {
                        gZIPInputStream.close();
                    }
                    Request requestBuild6 = request.newBuilder().url(url).headers(arrayList).method(request.getMethod(), body).build();
                    j(requestBuild6);
                    SsResponse ssResponseProceed6 = chain.proceed(requestBuild6);
                    e(path, ssResponseProceed6);
                    return ssResponseProceed6;
                }
            } else {
                if (!TextUtils.equals(path, "/luckycat/activity/settings/get_static_settings/")) {
                    queryParameter = Uri.parse(url).getQueryParameter("device_platform");
                    if (luckyDogApiConfigManager.V()) {
                        url = UriUtils.f94377a.b(url, "device_platform", true);
                    }
                    if (!TextUtils.isEmpty(queryParameter)) {
                        LuckyDogLogger.d("LuckyDogCookieInterceptor", "device_platform is empty");
                        url = UriUtils.f94377a.a(url, "device_platform", RomUtils.OS_ANDROID);
                    } else {
                        LuckyDogLogger.d("LuckyDogCookieInterceptor", "device_platform is empty");
                        url = UriUtils.f94377a.a(url, "device_platform", RomUtils.OS_ANDROID);
                    }
                } else {
                    queryParameter = Uri.parse(url).getQueryParameter("device_platform");
                    if (luckyDogApiConfigManager.V()) {
                        url = UriUtils.f94377a.b(url, "device_platform", true);
                    }
                    if (!TextUtils.isEmpty(queryParameter)) {
                        LuckyDogLogger.d("LuckyDogCookieInterceptor", "device_platform is empty");
                        url = UriUtils.f94377a.a(url, "device_platform", RomUtils.OS_ANDROID);
                    } else {
                        LuckyDogLogger.d("LuckyDogCookieInterceptor", "device_platform is empty");
                        url = UriUtils.f94377a.a(url, "device_platform", RomUtils.OS_ANDROID);
                    }
                }
                url = url;
                builderBuildUpon = Uri.parse(url).buildUpon();
                if (!"get".equalsIgnoreCase(requestB.getMethod())) {
                    if (body instanceof TypedByteArray) {
                        byte[] bytes3 = ((TypedByteArray) body).getBytes();
                        str = DownloadHelper.GZIP;
                        builder2 = builderBuildUpon;
                        arrayList = arrayList;
                        url = url;
                        strH = h(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/api/network/LuckyDogCookieInterceptor", "intercept", "", "LuckyDogCookieInterceptor"), bytes3);
                        request = requestB;
                        typedOutput2 = body;
                        str2 = strC;
                        gZIPInputStream2 = null;
                        byteArrayInputStream2 = null;
                        byteArrayOutputStream3 = null;
                        byteArrayOutputStream2 = null;
                        path = path;
                        LuckyDogLogger.a("LuckyDogCookieInterceptor", "originBody = " + strH);
                        if (TextUtils.isEmpty(strH)) {
                            jSONObject = null;
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            jSONObject.put("act_common", b());
                            bytes = jSONObject.toString().getBytes();
                            if (str.equalsIgnoreCase(str2)) {
                                bytes = (byte[]) pairTryCompressData.first;
                            }
                            gZIPInputStream = gZIPInputStream2;
                            byteArrayInputStream = byteArrayInputStream2;
                            body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                            byteArrayOutputStream = byteArrayOutputStream3;
                            builder = builder2;
                            url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                            LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                            if (byteArrayOutputStream2 != null) {
                                byteArrayOutputStream2.close();
                            }
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                        } else {
                            jSONObject = null;
                            if (jSONObject == null) {
                                jSONObject = new JSONObject();
                            }
                            jSONObject.put("act_common", b());
                            bytes = jSONObject.toString().getBytes();
                            if (str.equalsIgnoreCase(str2)) {
                                bytes = (byte[]) pairTryCompressData.first;
                            }
                            gZIPInputStream = gZIPInputStream2;
                            byteArrayInputStream = byteArrayInputStream2;
                            body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                            byteArrayOutputStream = byteArrayOutputStream3;
                            builder = builder2;
                            url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                            LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                            if (byteArrayOutputStream != null) {
                                byteArrayOutputStream.close();
                            }
                            if (byteArrayInputStream != null) {
                                byteArrayInputStream.close();
                            }
                            if (byteArrayOutputStream2 != null) {
                                byteArrayOutputStream2.close();
                            }
                            if (gZIPInputStream != null) {
                                gZIPInputStream.close();
                            }
                        }
                    } else {
                        str = DownloadHelper.GZIP;
                        builder2 = builderBuildUpon;
                        arrayList = arrayList;
                        url = url;
                        if (str.equalsIgnoreCase(strC)) {
                            byteArrayOutputStream4 = new ByteArrayOutputStream();
                            body.writeTo(byteArrayOutputStream4);
                            byteArrayInputStream3 = new ByteArrayInputStream(byteArrayOutputStream4.toByteArray());
                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                            gZIPInputStream3 = new GZIPInputStream(byteArrayInputStream3);
                            bArr = new byte[1024];
                            byteArrayInputStream4 = byteArrayInputStream3;
                            while (true) {
                                i11 = gZIPInputStream3.read(bArr);
                                gZIPInputStream4 = gZIPInputStream3;
                                if (i11 != -1) {
                                    break;
                                    break;
                                }
                                byteArrayOutputStream2.write(bArr, 0, i11);
                                gZIPInputStream3 = gZIPInputStream4;
                            }
                            path = path;
                            byteArrayOutputStream2 = byteArrayOutputStream2;
                            typedOutput3 = body;
                            byteArrayOutputStream5 = byteArrayOutputStream4;
                            request = requestB;
                            str2 = strC;
                            strH = i(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/api/network/LuckyDogCookieInterceptor", "intercept", "", "LuckyDogCookieInterceptor"), byteArrayOutputStream2.toByteArray(), "utf-8");
                            byteArrayInputStream2 = byteArrayInputStream4;
                            gZIPInputStream2 = gZIPInputStream4;
                            byteArrayOutputStream3 = byteArrayOutputStream5;
                            typedOutput2 = typedOutput3;
                            LuckyDogLogger.a("LuckyDogCookieInterceptor", "originBody = " + strH);
                            if (TextUtils.isEmpty(strH)) {
                                jSONObject = null;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                jSONObject.put("act_common", b());
                                bytes = jSONObject.toString().getBytes();
                                if (str.equalsIgnoreCase(str2)) {
                                    bytes = (byte[]) pairTryCompressData.first;
                                }
                                gZIPInputStream = gZIPInputStream2;
                                byteArrayInputStream = byteArrayInputStream2;
                                body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                byteArrayOutputStream = byteArrayOutputStream3;
                                builder = builder2;
                                url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                                if (byteArrayOutputStream2 != null) {
                                    byteArrayOutputStream2.close();
                                }
                                if (gZIPInputStream != null) {
                                    gZIPInputStream.close();
                                }
                            } else {
                                jSONObject = null;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                jSONObject.put("act_common", b());
                                bytes = jSONObject.toString().getBytes();
                                if (str.equalsIgnoreCase(str2)) {
                                    bytes = (byte[]) pairTryCompressData.first;
                                }
                                gZIPInputStream = gZIPInputStream2;
                                byteArrayInputStream = byteArrayInputStream2;
                                body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                byteArrayOutputStream = byteArrayOutputStream3;
                                builder = builder2;
                                url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                                if (byteArrayOutputStream2 != null) {
                                    byteArrayOutputStream2.close();
                                }
                                if (gZIPInputStream != null) {
                                    gZIPInputStream.close();
                                }
                            }
                        } else {
                            path = path;
                            request = requestB;
                            str2 = strC;
                            byteArrayOutputStream3 = new ByteArrayOutputStream();
                            typedOutput2 = body;
                            if (typedOutput2 != null) {
                                typedOutput2.writeTo(byteArrayOutputStream3);
                            }
                            strH = byteArrayOutputStream3.toString();
                            gZIPInputStream2 = null;
                            byteArrayInputStream2 = null;
                            byteArrayOutputStream2 = null;
                            LuckyDogLogger.a("LuckyDogCookieInterceptor", "originBody = " + strH);
                            if (TextUtils.isEmpty(strH)) {
                                jSONObject = null;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                jSONObject.put("act_common", b());
                                bytes = jSONObject.toString().getBytes();
                                if (str.equalsIgnoreCase(str2)) {
                                    bytes = (byte[]) pairTryCompressData.first;
                                }
                                gZIPInputStream = gZIPInputStream2;
                                byteArrayInputStream = byteArrayInputStream2;
                                body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                byteArrayOutputStream = byteArrayOutputStream3;
                                builder = builder2;
                                url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                                if (byteArrayOutputStream2 != null) {
                                    byteArrayOutputStream2.close();
                                }
                                if (gZIPInputStream != null) {
                                    gZIPInputStream.close();
                                }
                            } else {
                                jSONObject = null;
                                if (jSONObject == null) {
                                    jSONObject = new JSONObject();
                                }
                                jSONObject.put("act_common", b());
                                bytes = jSONObject.toString().getBytes();
                                if (str.equalsIgnoreCase(str2)) {
                                    bytes = (byte[]) pairTryCompressData.first;
                                }
                                gZIPInputStream = gZIPInputStream2;
                                byteArrayInputStream = byteArrayInputStream2;
                                body = new TypedByteArray("application/json; charset=UTF-8", bytes, new String[0]);
                                byteArrayOutputStream = byteArrayOutputStream3;
                                builder = builder2;
                                url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                                LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                                if (byteArrayOutputStream != null) {
                                    byteArrayOutputStream.close();
                                }
                                if (byteArrayInputStream != null) {
                                    byteArrayInputStream.close();
                                }
                                if (byteArrayOutputStream2 != null) {
                                    byteArrayOutputStream2.close();
                                }
                                if (gZIPInputStream != null) {
                                    gZIPInputStream.close();
                                }
                            }
                        }
                    }
                } else {
                    typedOutput = body;
                    builder = builderBuildUpon;
                    arrayList = arrayList;
                    path = path;
                    url = url;
                    request = requestB;
                    a(builder);
                    body = typedOutput;
                    gZIPInputStream = null;
                    byteArrayOutputStream = null;
                    byteArrayInputStream = null;
                    byteArrayOutputStream2 = null;
                    url = LuckyDogApiConfigManager.A.b(builder.build().toString(), true);
                    LuckyDogLogger.a("LuckyDogCookieInterceptor", "url is " + url);
                    if (byteArrayOutputStream != null) {
                        byteArrayOutputStream.close();
                    }
                    if (byteArrayInputStream != null) {
                        byteArrayInputStream.close();
                    }
                    if (byteArrayOutputStream2 != null) {
                        byteArrayOutputStream2.close();
                    }
                    if (gZIPInputStream != null) {
                        gZIPInputStream.close();
                    }
                }
                LuckyDogLogger.d("LuckyDogCookieInterceptor", "url: " + url + ", throwable is " + th);
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.close();
                }
                if (byteArrayInputStream != null) {
                    byteArrayInputStream.close();
                }
                if (byteArrayOutputStream2 != null) {
                    byteArrayOutputStream2.close();
                }
                if (gZIPInputStream != null) {
                    gZIPInputStream.close();
                }
            }
        } catch (Throwable th23) {
            th = th23;
        }
        Request requestBuild7 = request.newBuilder().url(url).headers(arrayList).method(request.getMethod(), body).build();
        j(requestBuild7);
        SsResponse ssResponseProceed7 = chain.proceed(requestBuild7);
        e(path, ssResponseProceed7);
        return ssResponseProceed7;
    }

    private void e(String str, SsResponse ssResponse) {
        long jOptLong;
        if (TextUtils.isEmpty(str) || ssResponse == null) {
            return;
        }
        String strH = "";
        if (ssResponse.raw() != null && ssResponse.isSuccessful()) {
            try {
                TypedInput body = ssResponse.raw().getBody();
                if (body instanceof TypedByteArray) {
                    TypedByteArray typedByteArray = (TypedByteArray) body;
                    if (typedByteArray != null) {
                        strH = h(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/api/network/LuckyDogCookieInterceptor", "handleSettingsNeedle", "", "LuckyDogCookieInterceptor"), typedByteArray.getBytes());
                    }
                } else {
                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "intercept() 不是TypedByteArray类型，没发解析 name = " + body.getClass().getName() + " path = " + str);
                }
            } catch (Throwable th2) {
                LuckyDogLogger.d("LuckyDogCookieInterceptor", "intercept() body转化成string异常了: body类型为：" + ssResponse.body().getClass().getName() + " path = " + str + ", e: " + th2.getLocalizedMessage());
            }
        }
        if (TextUtils.isEmpty(strH)) {
            return;
        }
        try {
            AppExtraConfig appExtraConfigK = LuckyDogApiConfigManager.A.k();
            long jOptLong2 = -1;
            if (appExtraConfigK != null && appExtraConfigK.x()) {
                LuckyDogLogger.a("xilh", "interrupt isEnableMemoryOptimize is true");
                String strA = JsonOptUtil.a("act_common", strH);
                if (TextUtils.isEmpty(strA)) {
                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "actCommon is null before get version");
                    return;
                }
                String strA2 = JsonOptUtil.a("static_settings_version", strA);
                jOptLong = !TextUtils.isEmpty(strA2) ? Long.parseLong(strA2) : -1L;
                String strA3 = JsonOptUtil.a("dynamic_settings_version", strA);
                if (!TextUtils.isEmpty(strA3)) {
                    jOptLong2 = Long.parseLong(strA3);
                }
            } else {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strH).optJSONObject("act_common");
                if (jSONObjectOptJSONObject == null) {
                    LuckyDogLogger.d("LuckyDogCookieInterceptor", "actCommon is null before get version");
                    return;
                } else {
                    jOptLong = jSONObjectOptJSONObject.optLong("static_settings_version", -1L);
                    jOptLong2 = jSONObjectOptJSONObject.optLong("dynamic_settings_version", -1L);
                }
            }
            long j11 = jOptLong;
            long jH = NetworkManager.e().h();
            long jC = NetworkManager.e().c();
            if (jH < j11 && !"/luckycat/activity/settings/get_static_settings/".equals(str)) {
                LuckyDogLogger.f("LuckyDogCookieInterceptor", "handleSettingsVersion() 触发static 静态settings探针，localStaticVersion = " + jH + ", staticVersion = " + j11);
                ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.b(ILuckyDogSettingsService.class);
                if (iLuckyDogSettingsService != null) {
                    iLuckyDogSettingsService.updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel.STATIC, "needle");
                    LuckyDogEventHelper.x(0, str, jH, j11);
                }
            }
            if (jC >= jOptLong2 || "/luckycat/activity/settings/get_dynamic_settings/".equals(str)) {
                return;
            }
            LuckyDogLogger.f("LuckyDogCookieInterceptor", "handleSettingsVersion() 触发dynamic 动态settings探针，localDynamicVersion = " + jC + ", dynamicVersion = " + jOptLong2);
            ILuckyDogSettingsService iLuckyDogSettingsService2 = (ILuckyDogSettingsService) ABServiceManager.b(ILuckyDogSettingsService.class);
            if (iLuckyDogSettingsService2 != null) {
                iLuckyDogSettingsService2.updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "needle");
                LuckyDogEventHelper.x(1, str, jC, jOptLong2);
            }
        } catch (Exception e11) {
            LuckyDogLogger.f("LuckyDogCookieInterceptor", e11.getLocalizedMessage());
        }
    }

    private JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_version", LuckyDogUtils.f());
            jSONObject.put(LocationMonitorConst.API_VERSION, LuckyDogUtils.e());
            jSONObject.put("static_settings_version", NetworkManager.e().h());
            jSONObject.put("dynamic_settings_version", NetworkManager.e().c());
            jSONObject.put("polling_settings_version", NetworkManager.e().g());
            jSONObject.put("act_base", TokenUnionCompatibleHelper.e().b());
            jSONObject.put("act_data", TokenUnionCompatibleHelper.e().c());
            jSONObject.put("act_token", TokenUnionCompatibleHelper.e().d());
        } catch (Throwable th2) {
            LuckyDogLogger.d("LuckyDogCookieInterceptor", "getCommonJson meet throwable, throwable is " + th2);
        }
        return jSONObject;
    }

    private void a(Uri.Builder builder) {
        if (builder == null) {
            return;
        }
        Set<String> queryParameterNames = builder.build().getQueryParameterNames();
        for (Map.Entry<String, String> entry : NetworkManager.e().b().entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!queryParameterNames.contains(key) && !TextUtils.isEmpty(value)) {
                builder.appendQueryParameter(key, value);
            }
        }
    }

    private static String d(int i11) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i12 = 0; i12 < i11; i12++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    public static String c(List<Header> list) {
        for (Header header : list) {
            if (header != null && "Content-Encoding".equalsIgnoreCase(header.getName())) {
                return header.getValue();
            }
        }
        return "";
    }

    private static boolean g(String str) {
        ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.b(ILuckyDogSettingsService.class);
        CoolingConfig coolingConfig = iLuckyDogSettingsService != null ? (CoolingConfig) iLuckyDogSettingsService.getSettingsByKey(ILuckyDogCommonSettingsService.Channel.STATIC, "data.common_info.cooling", CoolingConfig.class) : null;
        if (coolingConfig == null) {
            coolingConfig = new CoolingConfig();
        }
        boolean z11 = coolingConfig.b() && f(str, coolingConfig.a());
        LuckyDogLogger.f("LuckyDogCookieInterceptor", "isNeedBlockReqByPath called, path is " + str + " , result is " + z11);
        return z11;
    }

    private static boolean f(String str, List<ColdPathInfo> list) {
        boolean z11 = false;
        if (!TextUtils.isEmpty(str) && list != null && !list.isEmpty()) {
            long j11 = 0;
            for (ColdPathInfo coldPathInfo : list) {
                if (str.startsWith(coldPathInfo.f94084a)) {
                    j11 = coldPathInfo.f94085b;
                    LuckyDogLogger.a("LuckyDogCookieInterceptor", "coldTime is " + j11);
                }
            }
            long jF = NetworkManager.e().f(str);
            LuckyDogLogger.a("LuckyDogCookieInterceptor", "lastReqTimeOnPath is " + jF);
            long jF2 = TimeManager.h().f();
            LuckyDogLogger.a("LuckyDogCookieInterceptor", "currentTime is " + jF2);
            if (jF2 > 0 && jF > 0 && j11 > 0) {
                long j12 = jF2 - jF;
                if (j12 > 0 && j12 < j11) {
                    z11 = true;
                }
            }
            LuckyDogLogger.a("LuckyDogCookieInterceptor", "isCurPathInColdTime called, path is " + str + " , result is " + z11);
        }
        return z11;
    }

    private void j(Request request) {
        if (request == null || TextUtils.isEmpty(request.getPath())) {
            return;
        }
        NetworkManager.e().k(request.getPath());
    }
}
