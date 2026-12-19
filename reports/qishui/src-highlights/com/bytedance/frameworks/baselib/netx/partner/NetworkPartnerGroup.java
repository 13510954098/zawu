package com.bytedance.frameworks.baselib.netx.partner;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.frameworks.baselib.netx.partner.monitor.PartnerMetrics;
import com.bytedance.frameworks.baselib.netx.partner.monitor.PartnerMonitor;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableResponse;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ad.splash.core.event.SplashAdEventConstants;
import com.ss.android.socialbase.downloader.constants.DBDefinition;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes19.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0016B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0000J\u0006\u0010\u0013\u001a\u00020\u0014J\u0006\u0010\u0015\u001a\u00020\u0000R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00070\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartnerGroup;", "", "()V", "mBlockers", "", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$Blocker;", "mBystanders", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$Bystander;", "mExceptionHandlers", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$ExceptionHandler;", "mRequestHandlers", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$RequestHandler;", "mResponseHandlers", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$ResponseHandler;", "addNetworkPartner", "partner", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner;", "addPartnerGroup", "superGroup", "createInterceptor", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "newChildGroup", "PartnerInterceptor", "netx_release"}, k = 1, mv = {1, 5, 1})
public final class NetworkPartnerGroup {
    private final List<NetworkPartner.Blocker> mBlockers = new ArrayList();
    private final List<NetworkPartner.RequestHandler> mRequestHandlers = new ArrayList();
    private final List<NetworkPartner.ResponseHandler> mResponseHandlers = new ArrayList();
    private final List<NetworkPartner.ExceptionHandler> mExceptionHandlers = new ArrayList();
    private final List<NetworkPartner.Bystander> mBystanders = new ArrayList();

    @NotNull
    public final NetworkPartnerGroup addNetworkPartner(@NotNull NetworkPartner partner) {
        if (partner instanceof NetworkPartner.Bystander) {
            this.mBystanders.add(partner);
            return this;
        }
        if (partner instanceof NetworkPartner.Blocker) {
            this.mBlockers.add(partner);
        }
        if (partner instanceof NetworkPartner.ExceptionHandler) {
            this.mExceptionHandlers.add(partner);
        }
        if (partner instanceof NetworkPartner.ResponseHandler) {
            this.mResponseHandlers.add(partner);
        }
        if (partner instanceof NetworkPartner.RequestHandler) {
            this.mRequestHandlers.add(partner);
        }
        return this;
    }

    @NotNull
    public final NetworkPartnerGroup addPartnerGroup(@NotNull NetworkPartnerGroup superGroup) {
        this.mBlockers.addAll(superGroup.mBlockers);
        this.mRequestHandlers.addAll(superGroup.mRequestHandlers);
        this.mResponseHandlers.addAll(superGroup.mResponseHandlers);
        this.mExceptionHandlers.addAll(superGroup.mExceptionHandlers);
        this.mBystanders.addAll(superGroup.mBystanders);
        return this;
    }

    @NotNull
    public final NetworkPartnerGroup newChildGroup() {
        return new NetworkPartnerGroup().addPartnerGroup(this);
    }

    @NotNull
    public final Interceptor createInterceptor() {
        return new PartnerInterceptor(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0002\u0018\u0000 +2\u00020\u0001:\u0001+B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u001e\u0010\u0010\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u001e\u0010\u0016\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J(\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0018\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J \u0010\u001f\u001a\u0006\u0012\u0002\b\u00030\u00112\n\u0010 \u001a\u0006\u0012\u0002\b\u00030!2\u0006\u0010\u0014\u001a\u00020\u0015H\u0002J\u0014\u0010\"\u001a\u0006\u0012\u0002\b\u00030\u00112\u0006\u0010#\u001a\u00020$H\u0016J(\u0010%\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u001e2\f\u0010 \u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00112\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010'\u001a\u00020&2\u0006\u0010\u0019\u001a\u00020\u001aH\u0002J\u0010\u0010(\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u001eH\u0002J\u0010\u0010)\u001a\u00020&2\u0006\u0010\u0012\u001a\u00020\u001eH\u0002J\u0014\u0010*\u001a\u00020&2\n\u0010 \u001a\u0006\u0012\u0002\b\u00030\u0011H\u0002R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartnerGroup$PartnerInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "partnerGroup", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartnerGroup;", "(Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartnerGroup;)V", "mBlockers", "", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$Blocker;", "mBystanders", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$Bystander;", "mExceptionHandlers", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$ExceptionHandler;", "mRequestHandlers", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$RequestHandler;", "mResponseHandlers", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartner$ResponseHandler;", "blockAfterRequestReady", "Lcom/bytedance/retrofit2/SsResponse;", "request", "Lcom/bytedance/frameworks/baselib/netx/partner/mutable/MutableRequest;", "networkChain", "Lcom/bytedance/frameworks/baselib/netx/partner/NetworkChain;", "blockBeforeHandleRequest", "handlerException", "", "e", "", DBDefinition.RETRY_COUNT, "", "handlerRequest", "Lcom/bytedance/retrofit2/client/Request;", "handlerResponse", SplashAdEventConstants.LABEL_RESPONSE, "Lcom/bytedance/frameworks/baselib/netx/partner/mutable/MutableResponse;", "intercept", "chain", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "postComplete", "", "postException", "postHandleRequest", "postRequestReady", "postResponse", "Companion", "netx_release"}, k = 1, mv = {1, 5, 1})
    static final class PartnerInterceptor implements Interceptor {
        public static final int MAX_RETRY_COUNT = 10;
        private final List<NetworkPartner.Blocker> mBlockers;
        private final List<NetworkPartner.Bystander> mBystanders;
        private final List<NetworkPartner.ExceptionHandler> mExceptionHandlers;
        private final List<NetworkPartner.RequestHandler> mRequestHandlers;
        private final List<NetworkPartner.ResponseHandler> mResponseHandlers;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @NotNull
        private static final Lazy globalBystanderHandler$delegate = LazyKt__LazyJVMKt.lazy(new Function0<NetworkPartnerGroup$PartnerInterceptor$Companion$globalBystanderHandler$2.AnonymousClass1>() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$Companion$globalBystanderHandler$2
            /* JADX WARN: Can't rename method to resolve collision */
            /* JADX WARN: Type inference failed for: r1v1, types: [com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$Companion$globalBystanderHandler$2$1] */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final AnonymousClass1 invoke() {
                final HandlerThread handlerThread = new HandlerThread("PartnerBystanderThread");
                ThreadMethodProxy.start(handlerThread);
                return new Handler(handlerThread.getLooper()) { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$Companion$globalBystanderHandler$2.1
                    @Override // android.os.Handler
                    public void dispatchMessage(@NotNull Message msg) {
                        try {
                            super.dispatchMessage(msg);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                        }
                    }
                };
            }
        });

        public PartnerInterceptor(@NotNull NetworkPartnerGroup networkPartnerGroup) {
            this.mBlockers = new ArrayList(networkPartnerGroup.mBlockers);
            this.mRequestHandlers = new ArrayList(networkPartnerGroup.mRequestHandlers);
            this.mResponseHandlers = new ArrayList(networkPartnerGroup.mResponseHandlers);
            this.mExceptionHandlers = new ArrayList(networkPartnerGroup.mExceptionHandlers);
            this.mBystanders = new ArrayList(networkPartnerGroup.mBystanders);
        }

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\b¨\u0006\u000b"}, d2 = {"Lcom/bytedance/frameworks/baselib/netx/partner/NetworkPartnerGroup$PartnerInterceptor$Companion;", "", "()V", "MAX_RETRY_COUNT", "", "globalBystanderHandler", "Landroid/os/Handler;", "getGlobalBystanderHandler", "()Landroid/os/Handler;", "globalBystanderHandler$delegate", "Lkotlin/Lazy;", "netx_release"}, k = 1, mv = {1, 5, 1})
        public static final class Companion {
            @NotNull
            public final Handler getGlobalBystanderHandler() {
                return (Handler) PartnerInterceptor.globalBystanderHandler$delegate.getValue();
            }

            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.retrofit2.intercept.Interceptor
        @NotNull
        public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) {
            SsResponse<?> ssResponseBlockAfterRequestReady;
            Handler globalBystanderHandler;
            Runnable runnable;
            Object objM9522constructorimpl;
            long jUptimeMillis = SystemClock.uptimeMillis();
            Request request = chain.request();
            MutableRequest mutableRequest = new MutableRequest(request);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            String str = "";
            objectRef.element = "";
            NetworkChain networkChain = new NetworkChain(chain);
            final PartnerMetrics partnerMetrics = networkChain.getPartnerMetrics();
            int i11 = 0;
            Request requestHandlerRequest = request;
            MutableRequest mutableRequest2 = mutableRequest;
            while (true) {
                try {
                    SsResponse<?> ssResponseBlockBeforeHandleRequest = blockBeforeHandleRequest(mutableRequest2, networkChain);
                    if (ssResponseBlockBeforeHandleRequest != null) {
                        postComplete(requestHandlerRequest, ssResponseBlockBeforeHandleRequest, null);
                        final String path = requestHandlerRequest.getPath();
                        partnerMetrics.setPartnerInterceptorDuration(SystemClock.uptimeMillis() - jUptimeMillis);
                        INSTANCE.getGlobalBystanderHandler().post(new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$intercept$4
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                PartnerMonitor.INSTANCE.monitor(path, (String) objectRef.element, partnerMetrics);
                            }
                        });
                        return ssResponseBlockBeforeHandleRequest;
                    }
                    postHandleRequest(requestHandlerRequest);
                    requestHandlerRequest = handlerRequest(mutableRequest2, networkChain);
                    ssResponseBlockAfterRequestReady = blockAfterRequestReady(mutableRequest2, networkChain);
                    if (ssResponseBlockAfterRequestReady == null) {
                        postRequestReady(requestHandlerRequest);
                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                        try {
                            Result.Companion companion = Result.INSTANCE;
                            objM9522constructorimpl = Result.m9522constructorimpl(chain.proceed(requestHandlerRequest));
                        } catch (Throwable th2) {
                            Result.Companion companion2 = Result.INSTANCE;
                            objM9522constructorimpl = Result.m9522constructorimpl(ResultKt.createFailure(th2));
                        }
                        partnerMetrics.setChainProceedDuration(SystemClock.uptimeMillis() - jUptimeMillis2);
                        networkChain.getPartnerMetrics();
                        Throwable thM9525exceptionOrNullimpl = Result.m9525exceptionOrNullimpl(objM9522constructorimpl);
                        if (thM9525exceptionOrNullimpl == null) {
                            break;
                        }
                        postException(thM9525exceptionOrNullimpl);
                        MutableRequest mutableRequest3 = new MutableRequest(requestHandlerRequest);
                        if (!handlerException(mutableRequest3, networkChain, thM9525exceptionOrNullimpl, i11)) {
                            postComplete(requestHandlerRequest, null, thM9525exceptionOrNullimpl);
                            throw thM9525exceptionOrNullimpl;
                        }
                        i11++;
                        if (i11 >= 10) {
                            break;
                        }
                        mutableRequest2 = mutableRequest3;
                    } else {
                        postComplete(requestHandlerRequest, ssResponseBlockAfterRequestReady, null);
                        final String path2 = requestHandlerRequest.getPath();
                        partnerMetrics.setPartnerInterceptorDuration(SystemClock.uptimeMillis() - jUptimeMillis);
                        globalBystanderHandler = INSTANCE.getGlobalBystanderHandler();
                        runnable = new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$intercept$4
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                PartnerMonitor.INSTANCE.monitor(path2, (String) objectRef.element, partnerMetrics);
                            }
                        };
                    }
                    globalBystanderHandler.post(runnable);
                    return ssResponseBlockAfterRequestReady;
                } catch (Throwable th3) {
                    final String path3 = requestHandlerRequest.getPath();
                    partnerMetrics.setPartnerInterceptorDuration(SystemClock.uptimeMillis() - jUptimeMillis);
                    INSTANCE.getGlobalBystanderHandler().post(new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$intercept$4
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            PartnerMonitor.INSTANCE.monitor(path3, (String) objectRef.element, partnerMetrics);
                        }
                    });
                    throw th3;
                }
            }
            ResultKt.throwOnFailure(objM9522constructorimpl);
            SsResponse<?> ssResponse = (SsResponse) objM9522constructorimpl;
            postResponse(ssResponse);
            MutableResponse<?> mutableResponse = new MutableResponse<>(ssResponse);
            String str2 = mutableResponse.getMutableHeader().get("x-tt-logid");
            T t11 = str;
            if (str2 != null) {
                t11 = str2;
            }
            objectRef.element = t11;
            ssResponseBlockAfterRequestReady = handlerResponse(mutableResponse, networkChain);
            postComplete(requestHandlerRequest, ssResponseBlockAfterRequestReady, null);
            chain.request().getMetrics().bizExtraInfo.put("network_parter_requestduration", partnerMetrics.getRequestDurations());
            chain.request().getMetrics().bizExtraInfo.put("network_parter_responseduration", partnerMetrics.getResponseDurations());
            final String path4 = requestHandlerRequest.getPath();
            partnerMetrics.setPartnerInterceptorDuration(SystemClock.uptimeMillis() - jUptimeMillis);
            globalBystanderHandler = INSTANCE.getGlobalBystanderHandler();
            runnable = new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$intercept$4
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    PartnerMonitor.INSTANCE.monitor(path4, (String) objectRef.element, partnerMetrics);
                }
            };
            globalBystanderHandler.post(runnable);
            return ssResponseBlockAfterRequestReady;
        }

        private final SsResponse<?> blockBeforeHandleRequest(MutableRequest request, NetworkChain networkChain) throws Throwable {
            PartnerMetrics partnerMetrics = networkChain.getPartnerMetrics();
            try {
                Result.Companion companion = Result.INSTANCE;
                for (NetworkPartner.Blocker blocker : this.mBlockers) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    SsResponse<?> ssResponseBlockBeforeHandleRequest = blocker.blockBeforeHandleRequest(request, networkChain);
                    partnerMetrics.addBlockerDuration(blocker.getPartnerName(), SystemClock.uptimeMillis() - jUptimeMillis);
                    if (ssResponseBlockBeforeHandleRequest != null) {
                        return ssResponseBlockBeforeHandleRequest;
                    }
                }
                return null;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM9522constructorimpl = Result.m9522constructorimpl(ResultKt.createFailure(th2));
                Throwable thM9525exceptionOrNullimpl = Result.m9525exceptionOrNullimpl(objM9522constructorimpl);
                if (thM9525exceptionOrNullimpl != null) {
                    postException(thM9525exceptionOrNullimpl);
                    throw thM9525exceptionOrNullimpl;
                }
                return (SsResponse) objM9522constructorimpl;
            }
        }

        private final Request handlerRequest(MutableRequest request, NetworkChain networkChain) {
            PartnerMetrics partnerMetrics = networkChain.getPartnerMetrics();
            for (NetworkPartner.RequestHandler requestHandler : this.mRequestHandlers) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                requestHandler.handleRequest(request, networkChain);
                partnerMetrics.addRequestDuration(requestHandler.getPartnerName(), SystemClock.uptimeMillis() - jUptimeMillis);
            }
            return request.build();
        }

        private final SsResponse<?> blockAfterRequestReady(MutableRequest request, NetworkChain networkChain) throws Throwable {
            PartnerMetrics partnerMetrics = networkChain.getPartnerMetrics();
            try {
                Result.Companion companion = Result.INSTANCE;
                for (NetworkPartner.Blocker blocker : this.mBlockers) {
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    SsResponse<?> ssResponseBlockAfterRequestReady = blocker.blockAfterRequestReady(request, networkChain);
                    partnerMetrics.addBlockerDuration(blocker.getPartnerName(), SystemClock.uptimeMillis() - jUptimeMillis);
                    if (ssResponseBlockAfterRequestReady != null) {
                        return ssResponseBlockAfterRequestReady;
                    }
                }
                return null;
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Object objM9522constructorimpl = Result.m9522constructorimpl(ResultKt.createFailure(th2));
                Throwable thM9525exceptionOrNullimpl = Result.m9525exceptionOrNullimpl(objM9522constructorimpl);
                if (thM9525exceptionOrNullimpl != null) {
                    postException(thM9525exceptionOrNullimpl);
                    throw thM9525exceptionOrNullimpl;
                }
                return (SsResponse) objM9522constructorimpl;
            }
        }

        private final SsResponse<?> handlerResponse(MutableResponse<?> response, NetworkChain networkChain) {
            PartnerMetrics partnerMetrics = networkChain.getPartnerMetrics();
            for (NetworkPartner.ResponseHandler responseHandler : this.mResponseHandlers) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                responseHandler.handleResponse(response, networkChain);
                partnerMetrics.addResponseDuration(responseHandler.getPartnerName(), SystemClock.uptimeMillis() - jUptimeMillis);
            }
            return response.build();
        }

        private final boolean handlerException(MutableRequest request, NetworkChain networkChain, Throwable e11, int retryCount) {
            PartnerMetrics partnerMetrics = networkChain.getPartnerMetrics();
            boolean z11 = false;
            for (NetworkPartner.ExceptionHandler exceptionHandler : this.mExceptionHandlers) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                z11 = z11 || exceptionHandler.handleException(request, networkChain, e11, retryCount, z11);
                partnerMetrics.addExceptionDuration(exceptionHandler.getPartnerName(), SystemClock.uptimeMillis() - jUptimeMillis);
            }
            return z11;
        }

        private final void postHandleRequest(final Request request) {
            INSTANCE.getGlobalBystanderHandler().post(new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$postHandleRequest$1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = this.this$0.mBystanders.iterator();
                    while (it.hasNext()) {
                        ((NetworkPartner.Bystander) it.next()).onHandleRequest(request);
                    }
                }
            });
        }

        private final void postRequestReady(final Request request) {
            INSTANCE.getGlobalBystanderHandler().post(new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$postRequestReady$1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = this.this$0.mBystanders.iterator();
                    while (it.hasNext()) {
                        ((NetworkPartner.Bystander) it.next()).onRequestReady(request);
                    }
                }
            });
        }

        private final void postResponse(final SsResponse<?> response) {
            INSTANCE.getGlobalBystanderHandler().post(new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$postResponse$1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = this.this$0.mBystanders.iterator();
                    while (it.hasNext()) {
                        ((NetworkPartner.Bystander) it.next()).onHandleResponse(response);
                    }
                }
            });
        }

        private final void postException(final Throwable e11) {
            INSTANCE.getGlobalBystanderHandler().post(new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$postException$1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = this.this$0.mBystanders.iterator();
                    while (it.hasNext()) {
                        ((NetworkPartner.Bystander) it.next()).onException(e11);
                    }
                }
            });
        }

        private final void postComplete(final Request request, final SsResponse<?> response, final Throwable e11) {
            INSTANCE.getGlobalBystanderHandler().post(new Runnable() { // from class: com.bytedance.frameworks.baselib.netx.partner.NetworkPartnerGroup$PartnerInterceptor$postComplete$1
                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = this.this$0.mBystanders.iterator();
                    while (it.hasNext()) {
                        ((NetworkPartner.Bystander) it.next()).onComplete(request, response, e11);
                    }
                }
            });
        }
    }
}
