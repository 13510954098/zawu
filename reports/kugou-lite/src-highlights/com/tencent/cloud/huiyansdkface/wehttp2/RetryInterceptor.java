package com.tencent.cloud.huiyansdkface.wehttp2;

import com.tencent.cloud.huiyansdkface.okhttp3.Interceptor;
import com.tencent.cloud.huiyansdkface.okhttp3.Request;
import com.tencent.cloud.huiyansdkface.okhttp3.Response;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class RetryInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final RetryStrategy f136709a = new RetryStrategy() { // from class: com.tencent.cloud.huiyansdkface.wehttp2.RetryInterceptor.1
        @Override // com.tencent.cloud.huiyansdkface.wehttp2.RetryInterceptor.RetryStrategy
        public boolean needRetry(Request request, Response response, int i11) {
            return !response.isSuccessful();
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f136710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RetryStrategy f136711c;

    public interface RetryStrategy {
        boolean needRetry(Request request, Response response, int i11);
    }

    public RetryInterceptor(int i11, RetryStrategy retryStrategy) {
        this.f136710b = i11;
        this.f136711c = retryStrategy;
    }

    private boolean a(Request request, Response response, int i11) {
        RetryStrategy retryStrategy = this.f136711c;
        return retryStrategy != null ? retryStrategy.needRetry(request, response, i11) : f136709a.needRetry(request, response, i11);
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Response responseProceed = chain.proceed(request);
        int i11 = 0;
        while (a(request, responseProceed, i11) && i11 < this.f136710b) {
            i11++;
            responseProceed = chain.proceed(request);
        }
        return responseProceed;
    }

    public RetryInterceptor setMaxRetryCount(int i11) {
        this.f136710b = i11;
        return this;
    }

    public RetryInterceptor setRetryStrategy(RetryStrategy retryStrategy) {
        this.f136711c = retryStrategy;
        return this;
    }
}
