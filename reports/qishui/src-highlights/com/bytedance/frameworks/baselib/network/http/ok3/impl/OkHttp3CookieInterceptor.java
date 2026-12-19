package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.frameworks.baselib.network.http.util.BoeUtils;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.ss.android.http.legacy.luna.cookie.SM;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.http.RetryAndFollowUpInterceptor;

/* JADX INFO: loaded from: classes19.dex */
public class OkHttp3CookieInterceptor implements Interceptor {
    /* JADX WARN: Code duplicated, block: B:103:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x012b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d8 A[Catch: all -> 0x0139, TryCatch #1 {all -> 0x0139, blocks: (B:17:0x005b, B:19:0x0062, B:21:0x0068, B:23:0x006e, B:24:0x0072, B:26:0x0078, B:27:0x0086, B:29:0x008d, B:36:0x00ae, B:37:0x00b8, B:40:0x00bf, B:42:0x00c4, B:44:0x00ca, B:45:0x00d2, B:47:0x00d8, B:49:0x00f1, B:51:0x00f9, B:53:0x0101, B:55:0x010d, B:56:0x0118, B:58:0x011e, B:60:0x0126, B:61:0x012b, B:62:0x0131), top: B:90:0x005b, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x011e A[Catch: all -> 0x0139, TryCatch #1 {all -> 0x0139, blocks: (B:17:0x005b, B:19:0x0062, B:21:0x0068, B:23:0x006e, B:24:0x0072, B:26:0x0078, B:27:0x0086, B:29:0x008d, B:36:0x00ae, B:37:0x00b8, B:40:0x00bf, B:42:0x00c4, B:44:0x00ca, B:45:0x00d2, B:47:0x00d8, B:49:0x00f1, B:51:0x00f9, B:53:0x0101, B:55:0x010d, B:56:0x0118, B:58:0x011e, B:60:0x0126, B:61:0x012b, B:62:0x0131), top: B:90:0x005b, inners: #4 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0126 A[Catch: all -> 0x0139, TryCatch #1 {all -> 0x0139, blocks: (B:17:0x005b, B:19:0x0062, B:21:0x0068, B:23:0x006e, B:24:0x0072, B:26:0x0078, B:27:0x0086, B:29:0x008d, B:36:0x00ae, B:37:0x00b8, B:40:0x00bf, B:42:0x00c4, B:44:0x00ca, B:45:0x00d2, B:47:0x00d8, B:49:0x00f1, B:51:0x00f9, B:53:0x0101, B:55:0x010d, B:56:0x0118, B:58:0x011e, B:60:0x0126, B:61:0x012b, B:62:0x0131), top: B:90:0x005b, inners: #4 }] */
    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        URI uriCreateUriWithOutQuery;
        Set<String> setNames;
        boolean zEquals;
        String key;
        StringBuilder sb2;
        int i11;
        Map<String, List<String>> map;
        Set<String> setNames2;
        Request request = chain.request();
        if (request != null && request.headers() != null && "0".equals(request.header(com.bytedance.retrofit2.client.Request.KEY_BYPASS_TTNET_COOKIE_HEADER))) {
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.removeHeader(com.bytedance.retrofit2.client.Request.KEY_BYPASS_TTNET_COOKIE_HEADER);
            return chain.proceed(builderNewBuilder.build());
        }
        try {
            uriCreateUriWithOutQuery = request.url().uri();
        } catch (Exception unused) {
            uriCreateUriWithOutQuery = URIUtils.createUriWithOutQuery(request.url().toString());
        }
        Request.Builder builderNewBuilder2 = request.newBuilder();
        CookieHandler cookieHandler = CookieHandler.getDefault();
        Headers headers = request.headers();
        Map<String, List<String>> map2 = null;
        String strReplaceUrlWithoutBoeHttpSuffix = uriCreateUriWithOutQuery != null ? BoeUtils.replaceUrlWithoutBoeHttpSuffix(uriCreateUriWithOutQuery.toString()) : null;
        try {
            HashMap map3 = new HashMap();
            if (headers != null && (setNames2 = headers.names()) != null && !setNames2.isEmpty()) {
                for (String str : setNames2) {
                    map3.put(str, headers.values(str));
                }
            }
            if (request.headers() != null) {
                zEquals = "1".equals(request.header(com.bytedance.retrofit2.client.Request.KEY_BYPASS_OKHTTP_COOKIE));
                if ("1".equals(request.header(RetryAndFollowUpInterceptor.BYPASS_DOWNGRADE_COOKIE_HEADER))) {
                    zEquals = true;
                }
            } else {
                zEquals = false;
            }
            if (cookieHandler != null && !zEquals) {
                try {
                    if (strReplaceUrlWithoutBoeHttpSuffix != null) {
                        map = cookieHandler.get(new URI(strReplaceUrlWithoutBoeHttpSuffix), map3);
                    } else {
                        map = cookieHandler.get(uriCreateUriWithOutQuery, map3);
                    }
                    map2 = map;
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                if (map2 != null) {
                    for (Map.Entry<String, List<String>> entry : map2.entrySet()) {
                        key = entry.getKey();
                        sb2 = new StringBuilder();
                        if (!"X-SS-Cookie".equalsIgnoreCase(key)) {
                        }
                        if (!entry.getValue().isEmpty()) {
                            i11 = 0;
                            for (String str2 : entry.getValue()) {
                                if (i11 > 0) {
                                    sb2.append("; ");
                                }
                                sb2.append(str2);
                                i11++;
                            }
                            builderNewBuilder2.addHeader(key, sb2.toString());
                        }
                    }
                }
            } else if (map2 != null && map2.size() > 0) {
                while (r0.hasNext()) {
                    key = entry.getKey();
                    sb2 = new StringBuilder();
                    if (!"X-SS-Cookie".equalsIgnoreCase(key) || "Cookie".equalsIgnoreCase(key) || SM.COOKIE2.equalsIgnoreCase(key)) {
                        if (!entry.getValue().isEmpty()) {
                            i11 = 0;
                            while (r5.hasNext()) {
                                if (i11 > 0) {
                                    sb2.append("; ");
                                }
                                sb2.append(str2);
                                i11++;
                            }
                            builderNewBuilder2.addHeader(key, sb2.toString());
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        try {
            request = builderNewBuilder2.build();
        } catch (Throwable th3) {
            th3.printStackTrace();
        }
        Response responseProceed = chain.proceed(request);
        HashMap map4 = new HashMap();
        Headers headers2 = responseProceed.headers();
        if (headers2 != null && (setNames = headers2.names()) != null && !setNames.isEmpty()) {
            for (String str3 : setNames) {
                map4.put(str3, headers2.values(str3));
            }
        }
        if (cookieHandler != null) {
            try {
                if (strReplaceUrlWithoutBoeHttpSuffix != null) {
                    cookieHandler.put(new URI(strReplaceUrlWithoutBoeHttpSuffix), map4);
                } else {
                    cookieHandler.put(uriCreateUriWithOutQuery, map4);
                }
            } catch (Throwable th4) {
                th4.printStackTrace();
            }
        }
        return responseProceed;
    }
}
