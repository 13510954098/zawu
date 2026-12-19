package com.tencent.cloud.huiyansdkface.wehttp2;

import android.text.TextUtils;
import com.tencent.cloud.huiyansdkface.okhttp3.Interceptor;
import com.tencent.cloud.huiyansdkface.okhttp3.Request;
import com.tencent.cloud.huiyansdkface.okhttp3.Response;
import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class TimeoutInterceptor implements Interceptor {
    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        String strHeader = request.header("__wehttp__connect_timeout__");
        String strHeader2 = request.header("__wehttp__read_timeout__");
        String strHeader3 = request.header("__wehttp__write_timeout__");
        if (!TextUtils.isEmpty(strHeader)) {
            chain = chain.withConnectTimeout(Integer.valueOf(strHeader).intValue(), TimeUnit.MILLISECONDS);
        }
        if (!TextUtils.isEmpty(strHeader2)) {
            chain = chain.withReadTimeout(Integer.valueOf(strHeader2).intValue(), TimeUnit.MILLISECONDS);
        }
        if (!TextUtils.isEmpty(strHeader3)) {
            chain = chain.withWriteTimeout(Integer.valueOf(strHeader3).intValue(), TimeUnit.MILLISECONDS);
        }
        Request.Builder builderNewBuilder = request.newBuilder();
        builderNewBuilder.removeHeader("__wehttp__connect_timeout__");
        builderNewBuilder.removeHeader("__wehttp__read_timeout__");
        builderNewBuilder.removeHeader("__wehttp__write_timeout__");
        return chain.proceed(builderNewBuilder.build());
    }
}
