package com.bytedance.apm.agent.instrumentation.interceptor;

import android.text.TextUtils;
import com.bytedance.apm.data.pipeline.NetDataPipeline;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes12.dex */
public class AddHeaderInterceptor implements Interceptor {
    public static final String X_TT_TRACE_LOG = "x-tt-trace-log";

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        if (TextUtils.isEmpty(request.header(X_TT_TRACE_LOG)) && NetDataPipeline.v().H()) {
            if (NetDataPipeline.v().C() && NetDataPipeline.v().D()) {
                builderNewBuilder.addHeader(X_TT_TRACE_LOG, HiAnalyticsConstant.KeyAndValue.NUMBER_01);
            } else if (NetDataPipeline.v().w() == 1 && NetDataPipeline.v().D()) {
                builderNewBuilder.addHeader(X_TT_TRACE_LOG, "02");
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
