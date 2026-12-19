package com.bytedance.iesgurd.strategy;

import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes20.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/bytedance/iesgurd/strategy/ProbeInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "()V", "intercept", "Lcom/bytedance/retrofit2/SsResponse;", "chain", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "geckox_noasanRelease"}, k = 1, mv = {1, 1, 16})
public final class ProbeInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @NotNull
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) throws Exception {
        String name;
        Request request = chain.request();
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        List<Header> listHeaders = ssResponseProceed.headers();
        if (listHeaders == null) {
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bytedance.retrofit2.client.Header?>");
        }
        Iterator<Header> it = listHeaders.iterator();
        while (it.hasNext()) {
            Header next = it.next();
            if (Intrinsics.areEqual((next == null || (name = next.getName()) == null) ? null : name.toLowerCase(Locale.ROOT), "x-tlb-probe")) {
                ProbeManager.f58999e.i(request.getHost() + request.getPath(), next.getValue());
                break;
            }
        }
        return ssResponseProceed;
    }
}
