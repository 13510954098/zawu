package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes19.dex */
public class OkHttp3TTPSandBoxInterceptor implements Interceptor {
    private static volatile ITncSandBox sSandBox;

    public interface ITncSandBox {
        boolean isTncRequestProceed(String str, String str2, Map<String, List<String>> map, String str3);
    }

    public static void setTncSandbox(ITncSandBox iTncSandBox) {
        sSandBox = iTncSandBox;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (sSandBox != null && "/get_domains/v5/".equals(request.url().encodedPath()) && !sSandBox.isTncRequestProceed(request.method(), request.url().toString(), request.headers().toMultimap(), "")) {
            throw new IOException("TNC requsest dropped by sandbox");
        }
        return chain.proceed(request);
    }
}
