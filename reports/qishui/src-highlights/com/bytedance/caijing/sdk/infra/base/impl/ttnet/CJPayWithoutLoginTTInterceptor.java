package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PluginPayWithoutLoginService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.monitor.cloudmessage.consts.CloudControlInf;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u0010"}, d2 = {"Lcom/bytedance/caijing/sdk/infra/base/impl/ttnet/CJPayWithoutLoginTTInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "chain", "Lcom/bytedance/retrofit2/SsResponse;", "intercept", "Lcom/bytedance/caijing/sdk/infra/base/api/alog/ALogService;", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "Lcom/bytedance/caijing/sdk/infra/base/api/alog/ALogService;", CloudControlInf.ALOG, "Lcom/bytedance/caijing/sdk/infra/base/api/plugin/PluginPayWithoutLoginService;", JvmAnnotationNames.SERIALIZED_IR_BYTES_FIELD_NAME, "Lcom/bytedance/caijing/sdk/infra/base/api/plugin/PluginPayWithoutLoginService;", "serviceImpl", "<init>", "()V", "cj-host-service-impl-ttnet_release"}, k = 1, mv = {1, 6, 0})
@SourceDebugExtension({"SMAP\nCJPayWithoutLoginTTInterceptor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CJPayWithoutLoginTTInterceptor.kt\ncom/bytedance/caijing/sdk/infra/base/impl/ttnet/CJPayWithoutLoginTTInterceptor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,35:1\n1#2:36\n*E\n"})
public final class CJPayWithoutLoginTTInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final ALogService alog;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private PluginPayWithoutLoginService serviceImpl;

    public CJPayWithoutLoginTTInterceptor() {
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        this.alog = (ALogService) cJServiceManager.getService(ALogService.class);
        this.serviceImpl = (PluginPayWithoutLoginService) cJServiceManager.getService(PluginPayWithoutLoginService.class);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @NotNull
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        PluginPayWithoutLoginService pluginPayWithoutLoginService = (PluginPayWithoutLoginService) CJServiceManager.INSTANCE.getService(PluginPayWithoutLoginService.class);
        this.serviceImpl = pluginPayWithoutLoginService;
        if (pluginPayWithoutLoginService != null) {
            if (!pluginPayWithoutLoginService.isPayWithoutLoginEnv()) {
                pluginPayWithoutLoginService = null;
            }
            if (pluginPayWithoutLoginService != null) {
                ALogService aLogService = this.alog;
                if (aLogService != null) {
                    aLogService.i("pay_without_login", "CJPayWithoutLoginTTInterceptor check is isSaasRequest, url is " + request.getUrl());
                }
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(request.getHeaders());
                for (Map.Entry<String, String> entry : pluginPayWithoutLoginService.getPayWithoutLoginHeaders().entrySet()) {
                    arrayList.add(new Header(entry.getKey(), entry.getValue()));
                }
                return chain.proceed(chain.request().newBuilder().headers(arrayList).build());
            }
        }
        return chain.proceed(request);
    }
}
