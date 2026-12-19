package com.bytedance.bdinstall.dtrait.interceptor;

import android.text.TextUtils;
import com.bytedance.bdinstall.dtrait.DTraitApi;
import com.bytedance.bdinstall.dtrait.constant.DTraitRiskType;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public class DTraitNetworkInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IHostConfig f39284a;

    public interface IHostConfig {
        boolean a(String str);

        int b();

        DTraitRiskType c();
    }

    public DTraitNetworkInterceptor(IHostConfig iHostConfig) {
        this.f39284a = iHostConfig;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        ArrayList arrayList = new ArrayList(request.getHeaders());
        if (this.f39284a.a(request.getUrl())) {
            Map<String, String> mapA = DTraitApi.a(request.getPath(), this.f39284a.c(), this.f39284a.b());
            if (mapA != null && !mapA.isEmpty()) {
                for (Map.Entry<String, String> entry : mapA.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(value)) {
                            arrayList.add(new Header(key, value));
                        }
                    }
                }
            }
            return chain.proceed(request.newBuilder().headers(arrayList).build());
        }
        return chain.proceed(request);
    }
}
