package com.bytedance.bdinstall;

import android.text.TextUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.deviceregister.DeviceRegisterManager;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes18.dex */
public class DeviceInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final IHostConfig f39009a;

    public interface IHostConfig {
        boolean a(String str);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        ArrayList arrayList = new ArrayList(request.getHeaders());
        if (this.f39009a.a(request.getUrl())) {
            Map<String, String> requestHeader = DeviceRegisterManager.getRequestHeader();
            if (requestHeader != null && !requestHeader.isEmpty()) {
                for (Map.Entry<String, String> entry : requestHeader.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        String strValueOf = key == null ? null : String.valueOf(key);
                        String strValueOf2 = value != null ? String.valueOf(value) : null;
                        if (!TextUtils.isEmpty(strValueOf) && strValueOf2 != null) {
                            arrayList.add(new Header(strValueOf, strValueOf2));
                        }
                    }
                }
            }
            return chain.proceed(request.newBuilder().headers(arrayList).build());
        }
        return chain.proceed(request);
    }
}
