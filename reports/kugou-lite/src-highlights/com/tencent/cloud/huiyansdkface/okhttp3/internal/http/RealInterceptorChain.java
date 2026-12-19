package com.tencent.cloud.huiyansdkface.okhttp3.internal.http;

import com.tencent.cloud.huiyansdkface.okhttp3.Call;
import com.tencent.cloud.huiyansdkface.okhttp3.Connection;
import com.tencent.cloud.huiyansdkface.okhttp3.EventListener;
import com.tencent.cloud.huiyansdkface.okhttp3.Interceptor;
import com.tencent.cloud.huiyansdkface.okhttp3.Request;
import com.tencent.cloud.huiyansdkface.okhttp3.Response;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.Util;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.RealConnection;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.StreamAllocation;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public final class RealInterceptorChain implements Interceptor.Chain {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<Interceptor> f136170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StreamAllocation f136171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HttpCodec f136172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final RealConnection f136173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f136174e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Request f136175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Call f136176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final EventListener f136177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final int f136178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f136179j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f136180k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f136181l;

    public RealInterceptorChain(List<Interceptor> list, StreamAllocation streamAllocation, HttpCodec httpCodec, RealConnection realConnection, int i11, Request request, Call call, EventListener eventListener, int i12, int i13, int i14) {
        this.f136170a = list;
        this.f136173d = realConnection;
        this.f136171b = streamAllocation;
        this.f136172c = httpCodec;
        this.f136174e = i11;
        this.f136175f = request;
        this.f136176g = call;
        this.f136177h = eventListener;
        this.f136178i = i12;
        this.f136179j = i13;
        this.f136180k = i14;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public Call call() {
        return this.f136176g;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public int connectTimeoutMillis() {
        return this.f136178i;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public Connection connection() {
        return this.f136173d;
    }

    public EventListener eventListener() {
        return this.f136177h;
    }

    public HttpCodec httpStream() {
        return this.f136172c;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public Response proceed(Request request) throws IOException {
        return proceed(request, this.f136171b, this.f136172c, this.f136173d);
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public int readTimeoutMillis() {
        return this.f136179j;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public Request request() {
        return this.f136175f;
    }

    public StreamAllocation streamAllocation() {
        return this.f136171b;
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public Interceptor.Chain withConnectTimeout(int i11, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f136170a, this.f136171b, this.f136172c, this.f136173d, this.f136174e, this.f136175f, this.f136176g, this.f136177h, Util.checkDuration("timeout", i11, timeUnit), this.f136179j, this.f136180k);
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public Interceptor.Chain withReadTimeout(int i11, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f136170a, this.f136171b, this.f136172c, this.f136173d, this.f136174e, this.f136175f, this.f136176g, this.f136177h, this.f136178i, Util.checkDuration("timeout", i11, timeUnit), this.f136180k);
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public Interceptor.Chain withWriteTimeout(int i11, TimeUnit timeUnit) {
        return new RealInterceptorChain(this.f136170a, this.f136171b, this.f136172c, this.f136173d, this.f136174e, this.f136175f, this.f136176g, this.f136177h, this.f136178i, this.f136179j, Util.checkDuration("timeout", i11, timeUnit));
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor.Chain
    public int writeTimeoutMillis() {
        return this.f136180k;
    }

    public Response proceed(Request request, StreamAllocation streamAllocation, HttpCodec httpCodec, RealConnection realConnection) throws IOException {
        if (this.f136174e >= this.f136170a.size()) {
            throw new AssertionError();
        }
        this.f136181l++;
        if (this.f136172c != null && !this.f136173d.supportsUrl(request.url())) {
            throw new IllegalStateException("network interceptor " + this.f136170a.get(this.f136174e - 1) + " must retain the same host and port");
        }
        if (this.f136172c != null && this.f136181l > 1) {
            throw new IllegalStateException("network interceptor " + this.f136170a.get(this.f136174e - 1) + " must call proceed() exactly once");
        }
        RealInterceptorChain realInterceptorChain = new RealInterceptorChain(this.f136170a, streamAllocation, httpCodec, realConnection, this.f136174e + 1, request, this.f136176g, this.f136177h, this.f136178i, this.f136179j, this.f136180k);
        Interceptor interceptor = this.f136170a.get(this.f136174e);
        Response responseIntercept = interceptor.intercept(realInterceptorChain);
        if (httpCodec != null && this.f136174e + 1 < this.f136170a.size() && realInterceptorChain.f136181l != 1) {
            throw new IllegalStateException("network interceptor " + interceptor + " must call proceed() exactly once");
        }
        if (responseIntercept == null) {
            throw new NullPointerException("interceptor " + interceptor + " returned null");
        }
        if (responseIntercept.body() != null) {
            return responseIntercept;
        }
        throw new IllegalStateException("interceptor " + interceptor + " returned a response with no body");
    }
}
