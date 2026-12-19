package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes19.dex */
public class OkHttp3PureControlInterceptor implements Interceptor {
    public static final String KEY_METASEC_PREFIX = "x-metasec";
    public static final String TAG = "OkHttp3PureControlInterceptor";
    private static volatile ICheckPureRequestForUT sHook;

    public interface ICheckPureRequestForUT {
        void checkRequest(String str, String str2, Map<String, List<String>> map, String str3);
    }

    public static void setCheckRequestHook(ICheckPureRequestForUT iCheckPureRequestForUT) {
        sHook = iCheckPureRequestForUT;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        boolean zEquals = (request == null || request.headers() == null || request.headers().get(com.bytedance.retrofit2.client.Request.KEY_BYPASS_TTNET_FEATURES) == null) ? false : "1".equals(request.headers().get(com.bytedance.retrofit2.client.Request.KEY_BYPASS_TTNET_FEATURES));
        ArrayList arrayList = new ArrayList();
        Iterator<Map.Entry<String, List<String>>> it = request.headers().toMultimap().entrySet().iterator();
        while (it.hasNext()) {
            String key = it.next().getKey();
            if ((key.equals(com.bytedance.retrofit2.client.Request.KEY_BYPASS_DISPATCH) && zEquals) || key.startsWith(KEY_METASEC_PREFIX)) {
                arrayList.add(key);
            }
        }
        if (arrayList.size() > 0) {
            Request.Builder builderNewBuilder = request.newBuilder();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                builderNewBuilder.removeHeader((String) it2.next());
            }
            request = builderNewBuilder.build();
        }
        if (sHook != null) {
            sHook.checkRequest(request.method(), request.url().toString(), request.headers().toMultimap(), "");
        }
        return chain.proceed(request);
    }
}
