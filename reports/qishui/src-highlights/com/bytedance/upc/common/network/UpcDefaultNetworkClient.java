package com.bytedance.upc.common.network;

import android.util.Pair;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.upc.common.log.LogUtils;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002J<\u0010\u000b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016JN\u0010\u000b\u001a\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u001a\u0010\u000e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\r\u0018\u00010\f2\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016R\u0016\u0010\u0012\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, d2 = {"Lcom/bytedance/upc/common/network/UpcDefaultNetworkClient;", "Lcom/bytedance/common/utility/NetworkClient;", "", "url", "", "requestHeaders", "Lcom/bytedance/common/utility/NetworkClient$ReqContext;", "ctx", "get", "", "data", "post", "", "Landroid/util/Pair;", "params", "Lokhttp3/OkHttpClient;", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "Lokhttp3/OkHttpClient;", "okHttpClient", "<init>", "()V", "com.bytedance.upc"}, k = 1, mv = {1, 4, 0})
public final class UpcDefaultNetworkClient extends NetworkClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private OkHttpClient okHttpClient;

    @Override // com.bytedance.common.utility.NetworkClient
    @NotNull
    public String post(@Nullable String url, @Nullable byte[] data, @Nullable Map<String, String> requestHeaders, @Nullable NetworkClient.ReqContext ctx) {
        return "";
    }

    public UpcDefaultNetworkClient() {
        OkHttpClient.Builder builderAddInterceptor = new OkHttpClient.Builder().addInterceptor(new Interceptor() { // from class: com.bytedance.upc.common.network.UpcDefaultNetworkClient$okHttpClient$1
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                boolean z11;
                int i11 = 3;
                Response responseProceed = null;
                do {
                    try {
                        responseProceed = chain.proceed(chain.request().newBuilder().addHeader("Content-type", "application/json").build());
                        z11 = false;
                    } catch (Throwable unused) {
                        z11 = true;
                    }
                    if (responseProceed != null && responseProceed.isSuccessful() && !z11) {
                        break;
                    }
                    i11--;
                } while (i11 > 0);
                return responseProceed != null ? responseProceed : new Response.Builder().build();
            }
        });
        TimeUnit timeUnit = TimeUnit.SECONDS;
        this.okHttpClient = builderAddInterceptor.readTimeout(15L, timeUnit).writeTimeout(15L, timeUnit).connectTimeout(15L, timeUnit).build();
    }

    @Override // com.bytedance.common.utility.NetworkClient
    @NotNull
    public String get(@Nullable String url, @Nullable Map<String, String> requestHeaders, @Nullable NetworkClient.ReqContext ctx) {
        String strString;
        try {
            Request.Builder builderUrl = new Request.Builder().url(url);
            if (requestHeaders != null) {
                for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                    builderUrl.addHeader(entry.getKey(), entry.getValue());
                }
            }
            ResponseBody responseBodyBody = this.okHttpClient.newCall(builderUrl.build()).execute().body();
            return (responseBodyBody == null || (strString = responseBodyBody.string()) == null) ? "" : strString;
        } catch (Throwable th2) {
            LogUtils.c(th2);
            return "";
        }
    }

    @Override // com.bytedance.common.utility.NetworkClient
    @NotNull
    public String post(@Nullable String url, @Nullable List<Pair<String, String>> params, @Nullable Map<String, String> requestHeaders, @Nullable NetworkClient.ReqContext ctx) {
        String strString;
        try {
            Request.Builder builderPost = new Request.Builder().url(url).post(RequestBody.create(MediaType.parse("application/json; charset=utf-8"), String.valueOf(params)));
            if (requestHeaders != null) {
                for (Map.Entry<String, String> entry : requestHeaders.entrySet()) {
                    builderPost.addHeader(entry.getKey(), entry.getValue());
                }
            }
            ResponseBody responseBodyBody = this.okHttpClient.newCall(builderPost.build()).execute().body();
            return (responseBodyBody == null || (strString = responseBodyBody.string()) == null) ? "" : strString;
        } catch (Throwable th2) {
            LogUtils.c(th2);
            return "";
        }
    }
}
