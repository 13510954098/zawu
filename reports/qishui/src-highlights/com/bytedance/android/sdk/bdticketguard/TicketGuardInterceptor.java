package com.bytedance.android.sdk.bdticketguard;

import android.util.Pair;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0012\u0010\u0013J$\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\u0002J$\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0002J\u001c\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0002J\u001c\u0010\u0010\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\u0014\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\r2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/sdk/bdticketguard/TicketGuardInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "", "Lcom/bytedance/retrofit2/client/Header;", "headers", "", "", "d", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "chain", "Lcom/bytedance/android/sdk/bdticketguard/TicketGuardRequestType;", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "type", "Lcom/bytedance/retrofit2/SsResponse;", "c", TypedValues.AttributesType.S_TARGET, JvmAnnotationNames.SERIALIZED_IR_BYTES_FIELD_NAME, "intercept", "<init>", "()V", "Companion", "bd_ticket_guard_ttnet_adapter_release"}, k = 1, mv = {1, 4, 0})
public final class TicketGuardInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @NotNull
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        TicketGuardRequestType ticketGuardRequestTypeA = a(chain, d(request.getHeaders()));
        boolean z11 = ticketGuardRequestTypeA instanceof TicketGuardRequestType.Ignore;
        if (!z11) {
            TGLog.f28429a.e("TicketGuardInterceptor", "intercept: req.path=" + request.getPath() + ",type=" + ticketGuardRequestTypeA);
        }
        if (z11) {
            return chain.proceed(request);
        }
        if (ticketGuardRequestTypeA instanceof TicketGuardRequestType.Provider) {
            return c(chain, ((TicketGuardRequestType.Provider) ticketGuardRequestTypeA).getType());
        }
        if (ticketGuardRequestTypeA instanceof TicketGuardRequestType.Consumer) {
            return b(chain, ((TicketGuardRequestType.Consumer) ticketGuardRequestTypeA).getTarget());
        }
        throw new NoWhenBranchMatchedException();
    }

    private final Map<String, Header> d(List<Header> headers) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!(headers == null || headers.isEmpty())) {
            for (Header header : headers) {
                linkedHashMap.put(header.getName(), header);
            }
        }
        return linkedHashMap;
    }

    private final TicketGuardRequestType a(Interceptor.Chain chain, Map<String, Header> headers) {
        Header header = headers.get("bd-ticket-guard-tag");
        String value = header != null ? header.getValue() : null;
        if (value == null || value.length() == 0) {
            Iterator<ProviderInjector> it = TicketGuardInjectManager.INSTANCE.getProviderInjectorSet().iterator();
            while (it.hasNext()) {
                value = it.next().a(chain);
                if (!(value == null || value.length() == 0)) {
                    break;
                }
            }
        }
        if (!(value == null || value.length() == 0)) {
            return new TicketGuardRequestType.Provider(value);
        }
        Header header2 = headers.get("bd-ticket-guard-target");
        String value2 = header2 != null ? header2.getValue() : null;
        if (value2 == null || value2.length() == 0) {
            Iterator<ConsumerInjector> it2 = TicketGuardInjectManager.INSTANCE.getConsumerInjectorSet().iterator();
            while (it2.hasNext()) {
                value2 = it2.next().a(chain);
                if (!(value2 == null || value2.length() == 0)) {
                    break;
                }
            }
        }
        if (!(value2 == null || value2.length() == 0)) {
            return new TicketGuardRequestType.Consumer(value2);
        }
        return TicketGuardRequestType.Ignore.f28508a;
    }

    private final SsResponse<?> c(Interceptor.Chain chain, String type) throws Exception {
        TGLog tGLog = TGLog.f28429a;
        tGLog.e("TicketGuardInterceptor", "handleProvider: start");
        Request request = chain.request();
        TicketGuardFramework ticketGuardFramework = TicketGuardFramework.f28466b;
        TicketGuardService ticketGuardServiceA = ticketGuardFramework.a();
        if (ticketGuardServiceA != null) {
            String host = request.getHost();
            String str = host != null ? host : "";
            String path = request.getPath();
            ProviderRequestContent providerRequestContentC = ticketGuardServiceA.c(new ProviderRequestParam(str, path != null ? path : "", false, false, false, null, 60, null));
            if (providerRequestContentC != null) {
                List<Pair<String, String>> headers = providerRequestContentC.getHeaders();
                List<Header> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) request.getHeaders());
                if (headers != null) {
                    mutableList.addAll(TicketGuardInterceptorHelper.f28472a.d(headers));
                    request = request.newBuilder().headers(mutableList).build();
                }
                System.currentTimeMillis();
                SsResponse<?> ssResponseProceed = chain.proceed(request);
                System.currentTimeMillis();
                tGLog.e("TicketGuardInterceptor", "handleProvider: provider request respond.");
                TicketGuardInterceptorHelper ticketGuardInterceptorHelper = TicketGuardInterceptorHelper.f28472a;
                List<Header> listHeaders = ssResponseProceed.headers();
                if (listHeaders == null) {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bytedance.retrofit2.client.Header>");
                }
                List<Pair<String, String>> listC = ticketGuardInterceptorHelper.c(listHeaders);
                TicketGuardService ticketGuardServiceA2 = ticketGuardFramework.a();
                if (ticketGuardServiceA2 != null) {
                    ticketGuardServiceA2.b(new HandleProviderResponseParam(type, true, providerRequestContentC, listC));
                }
                return ssResponseProceed;
            }
        }
        return chain.proceed(request);
    }

    private final SsResponse<?> b(Interceptor.Chain chain, String target) throws Exception {
        ConsumerRequestContent consumerRequestContentL;
        TGLog.f28429a.e("TicketGuardInterceptor", "handleConsumer: start");
        Request request = chain.request();
        List<Header> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) request.getHeaders());
        Iterator<Header> it = mutableList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getName(), "bd-ticket-guard-target")) {
                it.remove();
            }
        }
        TicketGuardFramework ticketGuardFramework = TicketGuardFramework.f28466b;
        TicketGuardService ticketGuardServiceA = ticketGuardFramework.a();
        if (ticketGuardServiceA != null) {
            String host = request.getHost();
            String path = request.getPath();
            if (path == null) {
                path = "";
            }
            consumerRequestContentL = ticketGuardServiceA.l(new ConsumerRequestParam(target, host, path, "interceptor", false, false, false, false, 0L, false, false, false, null, null, 16368, null));
        } else {
            consumerRequestContentL = null;
        }
        if (consumerRequestContentL == null) {
            return chain.proceed(request);
        }
        TicketGuardInterceptorHelper ticketGuardInterceptorHelper = TicketGuardInterceptorHelper.f28472a;
        mutableList.addAll(ticketGuardInterceptorHelper.d(consumerRequestContentL.getHeaders()));
        SsResponse<?> ssResponseProceed = chain.proceed(request.newBuilder().headers(mutableList).build());
        TicketGuardService ticketGuardServiceA2 = ticketGuardFramework.a();
        if (ticketGuardServiceA2 != null) {
            List<Header> listHeaders = ssResponseProceed.headers();
            if (listHeaders == null) {
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<com.bytedance.retrofit2.client.Header>");
            }
            ticketGuardServiceA2.k(new HandleConsumerResponseParam(consumerRequestContentL, ticketGuardInterceptorHelper.c(listHeaders)));
        }
        return ssResponseProceed;
    }
}
