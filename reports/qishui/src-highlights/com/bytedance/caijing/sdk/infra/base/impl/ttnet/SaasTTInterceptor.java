package com.bytedance.caijing.sdk.infra.base.impl.ttnet;

import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.PlugInSaasService;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes19.dex */
public class SaasTTInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ALogService f43990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private PlugInSaasService f43991b;

    public SaasTTInterceptor() {
        CJServiceManager cJServiceManager = CJServiceManager.INSTANCE;
        this.f43990a = (ALogService) cJServiceManager.getService(ALogService.class);
        this.f43991b = (PlugInSaasService) cJServiceManager.getService(PlugInSaasService.class);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        for (Header header : request.getHeaders()) {
            if (this.f43991b.hasEnvHeader(header.getName())) {
                if (this.f43991b.isSaasRequest(header.getValue())) {
                    this.f43990a.i("Saas", "SaasTTInterceptor check is isSaasRequest, url is " + request.getUrl());
                    return chain.proceed(a(request, true));
                }
                if (this.f43991b.isSaasJsbRequest(header.getValue())) {
                    this.f43990a.i("Saas", "SaasTTInterceptor check is isSaasJsbRequest, url is " + request.getUrl());
                    return chain.proceed(a(request, false));
                }
                this.f43990a.i("Saas", "SaasTTInterceptor check is not saas request, url is " + request.getUrl());
                return chain.proceed(request);
            }
        }
        if (this.f43991b.checkIsCaijingSaasEnv()) {
            this.f43990a.i("Saas", "SaasTTInterceptor check is caijing sdk saas request, url is " + request.getUrl());
            return chain.proceed(a(request, true));
        }
        this.f43990a.i("Saas", "SaasTTInterceptor check is not caijing sdk saas request, url is " + request.getUrl());
        return chain.proceed(request);
    }

    private Request a(Request request, boolean z11) {
        String url = request.getUrl();
        if (z11) {
            url = this.f43991b.getSaasUrl(url);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(request.getHeaders());
        for (Map.Entry<String, String> entry : this.f43991b.getSaasHeaders().entrySet()) {
            arrayList.add(new Header(entry.getKey(), entry.getValue()));
        }
        this.f43990a.i("Saas", "SaasTTInterceptor send saas request, url is " + url);
        return request.newBuilder().url(url).headers(arrayList).build();
    }
}
