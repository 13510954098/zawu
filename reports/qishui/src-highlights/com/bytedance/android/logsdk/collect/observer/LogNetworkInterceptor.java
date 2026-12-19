package com.bytedance.android.logsdk.collect.observer;

import android.net.Uri;
import android.util.Log;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.android.logsdk.format.SpmKt;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ad.splash.core.event.SplashAdEventConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u001c\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0012\u001a\u0006\u0012\u0002\b\u00030\u000bH\u0002J\u001c\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\u0010\u0014\u001a\u00060\u0015j\u0002`\u0016H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/bytedance/android/logsdk/collect/observer/LogNetworkInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "enableNetworkDetails", "", "(Z)V", "LOG_SPM", "", "TAG_SUFFIX", "getEnableNetworkDetails", "()Z", "intercept", "Lcom/bytedance/retrofit2/SsResponse;", "chain", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "report", "", "request", "Lcom/bytedance/retrofit2/client/Request;", SplashAdEventConstants.LABEL_RESPONSE, "reportException", "e", "Ljava/lang/Exception;", "Lkotlin/Exception;", "live-logsdk_saasRelease"}, k = 1, mv = {1, 4, 3})
public final class LogNetworkInterceptor implements Interceptor {
    private final String LOG_SPM = "network";
    private final String TAG_SUFFIX = "network";
    private final boolean enableNetworkDetails;

    public LogNetworkInterceptor(boolean z11) {
        this.enableNetworkDetails = z11;
    }

    public final boolean getEnableNetworkDetails() {
        return this.enableNetworkDetails;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @Nullable
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        try {
            SsResponse<?> ssResponseProceed = chain.proceed(request);
            report(request, ssResponseProceed);
            return ssResponseProceed;
        } catch (Exception e11) {
            reportException(request, e11);
            throw e11;
        }
    }

    private final void reportException(Request request, Exception e11) {
        Spm spmResult = Spm.INSTANCE.obtain("a100.b4000").result(100);
        String message = e11.getMessage();
        if (message == null) {
            message = "";
        }
        SpmKt.report(spmResult.reason(message).addArg("path", request.getPath()), this.TAG_SUFFIX);
    }

    private final void report(Request request, SsResponse<?> response) {
        String string;
        List<Header> listHeaders = response.headers();
        String value = null;
        if (listHeaders != null) {
            for (Header header : listHeaders) {
                if (Intrinsics.areEqual(header.getName(), "x-tt-logid")) {
                    value = header.getValue();
                }
            }
        }
        if (this.enableNetworkDetails) {
            try {
                Uri uri = Uri.parse(request.getUrl());
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                JSONObject jSONObject = new JSONObject();
                if (queryParameterNames != null && queryParameterNames.size() > 0) {
                    for (String str : queryParameterNames) {
                        String queryParameter = uri.getQueryParameter(str);
                        if (queryParameter == null) {
                            queryParameter = "";
                        }
                        jSONObject.put(str, queryParameter);
                    }
                }
                string = jSONObject.toString();
            } catch (Exception e11) {
                Log.e("LogNetworkInterceptor", e11.getLocalizedMessage());
                string = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
            }
        } else {
            string = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        if (value == null || value.length() == 0) {
            return;
        }
        SpmKt.report(Spm.INSTANCE.obtain("a100.b4000").result(response.code()).addArg("logid", value).addArg("param", string).addArg("path", request.getPath()), this.TAG_SUFFIX);
    }
}
