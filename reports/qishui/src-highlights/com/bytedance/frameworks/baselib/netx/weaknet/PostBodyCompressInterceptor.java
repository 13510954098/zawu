package com.bytedance.frameworks.baselib.netx.weaknet;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/frameworks/baselib/netx/weaknet/PostBodyCompressInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "()V", "intercept", "Lcom/bytedance/retrofit2/SsResponse;", "chain", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "netx_release"}, k = 1, mv = {1, 5, 1})
public final class PostBodyCompressInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @NotNull
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) {
        Request request = chain.request();
        if (Intrinsics.areEqual("POST", request.getMethod())) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(request.getHeaders());
            arrayList.add(new Header("x-metasec-content-encoding", "1"));
            return chain.proceed(request.newBuilder().headers(arrayList).build());
        }
        return chain.proceed(request);
    }
}
