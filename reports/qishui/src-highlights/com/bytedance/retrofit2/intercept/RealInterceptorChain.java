package com.bytedance.retrofit2.intercept;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.CallServerInterceptor;
import com.bytedance.retrofit2.RetrofitLogger;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.ttnet.TTInternalInterceptor;
import java.util.List;

/* JADX INFO: loaded from: classes21.dex */
public class RealInterceptorChain implements Interceptor.Chain {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static volatile boolean f71694f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f71695g = false;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Interceptor> f71696a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f71697b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Request f71698c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Call f71699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f71700e;

    public RealInterceptorChain(List<Interceptor> list, int i11, Request request, Call call) {
        this.f71696a = list;
        this.f71697b = i11;
        this.f71698c = request;
        this.f71699d = call;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public Request request() {
        return this.f71698c;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public SsResponse proceed(Request request) throws Exception {
        request.setMetrics(this.f71698c.getMetrics());
        if (request.getMetrics() != null) {
            request.getMetrics().recordInterceptorRequestEnd();
        }
        if (this.f71697b >= this.f71696a.size()) {
            throw new AssertionError();
        }
        int i11 = this.f71700e + 1;
        this.f71700e = i11;
        if (i11 > 1) {
            for (Interceptor interceptor : this.f71696a) {
                if (interceptor instanceof CallServerInterceptor) {
                    ((CallServerInterceptor) interceptor).resetExecuted();
                }
            }
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.f71696a, this.f71697b + 1, request, this.f71699d);
        Interceptor interceptor2 = this.f71696a.get(this.f71697b);
        if (!f71695g) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("interceptor = ");
            sb2.append(interceptor2 != null ? interceptor2.toString() : "");
            sb2.append(" url = ");
            sb2.append(request.getUrl());
            RetrofitLogger.a("RealInterceptorChain", sb2.toString());
        }
        if (interceptor2 == null) {
            throw new NullPointerException("interceptor " + this.f71697b + " is null");
        }
        if (request.getMetrics() != null) {
            request.getMetrics().recordInterceptorRequestStart(interceptor2);
            request.getMetrics().beforeInterceptorExecute(interceptor2.getClass().getName(), interceptor2 instanceof TTInternalInterceptor);
        }
        try {
            try {
                SsResponse ssResponseIntercept = interceptor2.intercept(realInterceptorChain);
                if (ssResponseIntercept == null) {
                    throw new NullPointerException("interceptor " + interceptor2 + " returned null");
                }
                if (ssResponseIntercept.raw() == null) {
                    throw new IllegalStateException("interceptor " + interceptor2 + " returned a ssResponse with no body");
                }
                if (request.getMetrics() != null) {
                    request.getMetrics().recordInterceptorResponseEnd(null);
                    if (this.f71697b > 0) {
                        request.getMetrics().recordInterceptorResponseStart(this.f71696a.get(this.f71697b - 1));
                    }
                    request().getMetrics().afterInterceptorExecute(null);
                }
                return ssResponseIntercept;
            } catch (Exception e11) {
                throw e11;
            }
        } catch (Throwable th2) {
            if (request.getMetrics() != null) {
                request.getMetrics().recordInterceptorResponseEnd(null);
                if (this.f71697b > 0) {
                    request.getMetrics().recordInterceptorResponseStart(this.f71696a.get(this.f71697b - 1));
                }
                request().getMetrics().afterInterceptorExecute(null);
            }
            throw th2;
        }
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public SsResponse proceedWithoutHook(Request request) throws Exception {
        request.setMetrics(this.f71698c.getMetrics());
        if (request.getMetrics() != null) {
            request.getMetrics().recordInterceptorRequestEnd();
        }
        if (this.f71697b >= this.f71696a.size()) {
            throw new AssertionError();
        }
        int i11 = this.f71700e + 1;
        this.f71700e = i11;
        if (i11 > 1) {
            for (Interceptor interceptor : this.f71696a) {
                if (interceptor instanceof CallServerInterceptor) {
                    ((CallServerInterceptor) interceptor).resetExecuted();
                }
            }
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.f71696a, this.f71697b + 1, request, this.f71699d);
        Interceptor interceptor2 = this.f71696a.get(this.f71697b);
        if (!f71695g) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("interceptor = ");
            sb2.append(interceptor2 != null ? interceptor2.toString() : "");
            sb2.append(" url = ");
            sb2.append(request.getUrl());
            RetrofitLogger.a("RealInterceptorChain", sb2.toString());
        }
        if (interceptor2 == null) {
            throw new NullPointerException("interceptor " + this.f71697b + " is null");
        }
        if (request.getMetrics() != null) {
            request.getMetrics().recordInterceptorRequestStart(interceptor2);
            request.getMetrics().beforeInterceptorExecute(interceptor2.getClass().getName(), interceptor2 instanceof TTInternalInterceptor);
        }
        try {
            try {
                SsResponse ssResponseIntercept = interceptor2.intercept(realInterceptorChain);
                if (ssResponseIntercept == null) {
                    throw new NullPointerException("interceptor " + interceptor2 + " returned null");
                }
                if (ssResponseIntercept.raw() == null) {
                    throw new IllegalStateException("interceptor " + interceptor2 + " returned a ssResponse with no body");
                }
                if (request.getMetrics() != null) {
                    request.getMetrics().recordInterceptorResponseEnd(null);
                    if (this.f71697b > 0) {
                        request.getMetrics().recordInterceptorResponseStart(this.f71696a.get(this.f71697b - 1));
                    }
                    request().getMetrics().afterInterceptorExecute(null);
                }
                return ssResponseIntercept;
            } catch (Exception e11) {
                throw e11;
            }
        } catch (Throwable th2) {
            if (request.getMetrics() != null) {
                request.getMetrics().recordInterceptorResponseEnd(null);
                if (this.f71697b > 0) {
                    request.getMetrics().recordInterceptorResponseStart(this.f71696a.get(this.f71697b - 1));
                }
                request().getMetrics().afterInterceptorExecute(null);
            }
            throw th2;
        }
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public Call call() {
        return this.f71699d;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor.Chain
    public RetrofitMetrics metrics() {
        return this.f71698c.getMetrics();
    }

    public static void b(boolean z11) {
        f71694f = z11;
    }

    public static boolean a() {
        return f71694f;
    }
}
