package com.bytedance.bdturing.ttnet;

import android.text.TextUtils;
import com.bytedance.bdturing.BuildConfig;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public class BdTuringInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile BdTuringInterceptor f42788b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Map<String, String> f42789a;

    public static BdTuringInterceptor b() {
        if (f42788b == null) {
            synchronized (BdTuringInterceptor.class) {
                if (f42788b == null) {
                    f42788b = new BdTuringInterceptor();
                }
            }
        }
        return f42788b;
    }

    private BdTuringInterceptor() {
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        LinkedList linkedList = new LinkedList();
        linkedList.addAll(request.getHeaders());
        Map<String, String> mapA = a();
        if (mapA != null) {
            for (Map.Entry<String, String> entry : mapA.entrySet()) {
                linkedList.add(new Header(entry.getKey(), entry.getValue()));
            }
        }
        return chain.proceed(request.newBuilder().headers(linkedList).build());
    }

    private Map<String, String> a() {
        if (this.f42789a == null) {
            this.f42789a = new HashMap();
        }
        if (TextUtils.isEmpty(this.f42789a.get("x-vc-bdturing-sdk-version"))) {
            this.f42789a.put("x-vc-bdturing-sdk-version", BuildConfig.VERSION_NAME);
        }
        return this.f42789a;
    }
}
