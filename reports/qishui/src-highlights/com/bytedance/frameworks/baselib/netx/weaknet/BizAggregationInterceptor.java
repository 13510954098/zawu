package com.bytedance.frameworks.baselib.netx.weaknet;

import com.bytedance.frameworks.baselib.netx.NetX;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0007\u001a\u00020\u0004H&J\b\u0010\b\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\u0004H&J\u0014\u0010\n\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/bytedance/frameworks/baselib/netx/weaknet/BizAggregationInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "()V", "ACTIVITY_NAME", "", "BIZ_TAG", "SCENE_TAG", "getBizTag", "getCurrentPage", "getSceneTag", "intercept", "Lcom/bytedance/retrofit2/SsResponse;", "chain", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "netx_release"}, k = 1, mv = {1, 5, 1})
public abstract class BizAggregationInterceptor implements Interceptor {
    private final String BIZ_TAG = "biz_tag";
    private final String SCENE_TAG = "scene_tag";
    private final String ACTIVITY_NAME = "activity_name";

    @NotNull
    public abstract String getBizTag();

    @NotNull
    public abstract String getSceneTag();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @NotNull
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) {
        Map<String, Object> map = chain.request().getMetrics().bizExtraInfo;
        map.put(this.BIZ_TAG, getBizTag());
        map.put(this.SCENE_TAG, getSceneTag());
        map.put(this.ACTIVITY_NAME, getCurrentPage());
        return chain.proceed(chain.request());
    }

    @NotNull
    public String getCurrentPage() {
        return NetX.INSTANCE.getNetXConfig().getActivityName();
    }
}
