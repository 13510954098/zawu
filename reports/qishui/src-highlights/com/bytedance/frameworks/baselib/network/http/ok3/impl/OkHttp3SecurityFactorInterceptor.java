package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import java.io.IOException;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes19.dex */
public class OkHttp3SecurityFactorInterceptor implements Interceptor {
    private static final String KEY_BYPASS_MSSDK = "x-metasec-bypass-mssdk";
    private static final String KEY_OEC_OPAQUE_ENABLE = "x-tt-oec-opaque-enable";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if ("1".equals(request.headers().get(KEY_BYPASS_MSSDK))) {
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.removeHeader(KEY_BYPASS_MSSDK);
            return chain.proceed(builderNewBuilder.build());
        }
        Map<String, String> mapTryAddSecurityFactor = NetworkParams.tryAddSecurityFactor(request.url().toString(), request.headers().toMultimap());
        Map<String, String> mapTryAddOecSecurityFactor = "1".equals(request.headers().get(KEY_OEC_OPAQUE_ENABLE)) ? NetworkParams.tryAddOecSecurityFactor(request.url().toString(), request.headers().toMultimap()) : null;
        if (mapTryAddSecurityFactor == null && mapTryAddOecSecurityFactor == null) {
            return chain.proceed(request);
        }
        Request.Builder builder = new Request.Builder();
        builder.url(request.url());
        builder.method(request.method(), request.body());
        builder.tag(request.tag());
        Headers.Builder builderNewBuilder2 = request.headers().newBuilder();
        if (mapTryAddSecurityFactor != null) {
            for (Map.Entry<String, String> entry : mapTryAddSecurityFactor.entrySet()) {
                builderNewBuilder2.add(entry.getKey(), entry.getValue());
            }
        }
        if (mapTryAddOecSecurityFactor != null) {
            for (Map.Entry<String, String> entry2 : mapTryAddOecSecurityFactor.entrySet()) {
                builderNewBuilder2.add(entry2.getKey(), entry2.getValue());
            }
        }
        builderNewBuilder2.removeAll(KEY_OEC_OPAQUE_ENABLE);
        builder.headers(builderNewBuilder2.build());
        return chain.proceed(builder.build());
    }
}
