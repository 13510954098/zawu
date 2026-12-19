package com.kugou.qmethod.pandoraex.monitor;

import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import com.kugou.qmethod.pandoraex.core.ext.netcap.NetworkCaptureHelper;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public class NetOkHttpMonitor {

    @VisibleForTesting
    public static NetOkHttpMonitor sInstance = new NetOkHttpMonitor();

    static class OkHttpInterceptor implements Interceptor {
        static OkHttpInterceptor sInstance = new OkHttpInterceptor();

        private OkHttpInterceptor() {
        }

        @Override // okhttp3.Interceptor
        public Response intercept(Interceptor.Chain chain) throws IOException {
            if (SwordSwitches.switches8 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(chain, this, 782530157337668L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (Response) swordProxyResultProxy1Arg.result;
                }
            }
            return NetOkHttpMonitor.getInstance().wrap(chain);
        }
    }

    @VisibleForTesting
    NetOkHttpMonitor() {
    }

    public static NetOkHttpMonitor getInstance() {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 782534452304965L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (NetOkHttpMonitor) swordProxyResultProxy0Arg.result;
            }
        }
        return sInstance;
    }

    public static OkHttpClient inspectOkHttp(OkHttpClient.Builder builder) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(builder, null, 782538747272262L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (OkHttpClient) swordProxyResultProxy1Arg.result;
            }
        }
        if (!NetworkCaptureHelper.b()) {
            return builder.build();
        }
        if (!builder.interceptors().contains(OkHttpInterceptor.sInstance)) {
            builder.addInterceptor(OkHttpInterceptor.sInstance);
        }
        return builder.build();
    }

    com.kugou.qmethod.pandoraex.core.ext.netcap.j obtainOkHttpRecorder(Request request) {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(request, this, 782543042239559L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (com.kugou.qmethod.pandoraex.core.ext.netcap.j) swordProxyResultProxy1Arg.result;
            }
        }
        return new com.kugou.qmethod.pandoraex.core.ext.netcap.j(request);
    }

    Response wrap(Interceptor.Chain chain) throws IOException {
        if (SwordSwitches.switches8 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(chain, this, 782547337207360L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (Response) swordProxyResultProxy1Arg.result;
            }
        }
        Request request = chain.request();
        if (!NetworkCaptureHelper.l(request.url().host(), 2)) {
            return chain.proceed(request);
        }
        obtainOkHttpRecorder(request);
        return chain.proceed(request);
    }
}
