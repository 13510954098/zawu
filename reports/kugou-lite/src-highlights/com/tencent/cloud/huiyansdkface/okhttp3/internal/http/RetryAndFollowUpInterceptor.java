package com.tencent.cloud.huiyansdkface.okhttp3.internal.http;

import com.tencent.cloud.huiyansdkface.okhttp3.Address;
import com.tencent.cloud.huiyansdkface.okhttp3.Call;
import com.tencent.cloud.huiyansdkface.okhttp3.CertificatePinner;
import com.tencent.cloud.huiyansdkface.okhttp3.EventListener;
import com.tencent.cloud.huiyansdkface.okhttp3.HttpUrl;
import com.tencent.cloud.huiyansdkface.okhttp3.Interceptor;
import com.tencent.cloud.huiyansdkface.okhttp3.OkHttpClient;
import com.tencent.cloud.huiyansdkface.okhttp3.Request;
import com.tencent.cloud.huiyansdkface.okhttp3.Response;
import com.tencent.cloud.huiyansdkface.okhttp3.Route;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.Util;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.RouteException;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.connection.StreamAllocation;
import com.tencent.cloud.huiyansdkface.okhttp3.internal.http2.ConnectionShutdownException;
import com.tencent.mtt.hippy.adapter.http.HttpHeader;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes6.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OkHttpClient f136185a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f136186b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile StreamAllocation f136187c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Object f136188d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile boolean f136189e;

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient, boolean z11) {
        this.f136185a = okHttpClient;
        this.f136186b = z11;
    }

    private int a(Response response, int i11) {
        String strHeader = response.header(HttpHeader.RSP.RETRY_AFTER);
        if (strHeader == null) {
            return i11;
        }
        if (strHeader.matches("\\d+")) {
            return Integer.valueOf(strHeader).intValue();
        }
        return Integer.MAX_VALUE;
    }

    public void cancel() {
        this.f136189e = true;
        StreamAllocation streamAllocation = this.f136187c;
        if (streamAllocation != null) {
            streamAllocation.cancel();
        }
    }

    @Override // com.tencent.cloud.huiyansdkface.okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Call call = realInterceptorChain.call();
        EventListener eventListener = realInterceptorChain.eventListener();
        StreamAllocation streamAllocation = new StreamAllocation(this.f136185a.connectionPool(), a(request.url()), call, eventListener, this.f136188d);
        this.f136187c = streamAllocation;
        Response response = null;
        int i11 = 0;
        while (!this.f136189e) {
            try {
                try {
                    Response responseProceed = realInterceptorChain.proceed(request, streamAllocation, null, null);
                    if (response != null) {
                        responseProceed = responseProceed.newBuilder().priorResponse(response.newBuilder().body(null).build()).build();
                    }
                    try {
                        Request requestA = a(responseProceed, streamAllocation.route());
                        if (requestA == null) {
                            streamAllocation.release();
                            return responseProceed;
                        }
                        Util.closeQuietly(responseProceed.body());
                        int i12 = i11 + 1;
                        if (i12 > 20) {
                            streamAllocation.release();
                            throw new ProtocolException("Too many follow-up requests: " + i12);
                        }
                        if (requestA.body() instanceof UnrepeatableRequestBody) {
                            streamAllocation.release();
                            throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                        }
                        if (!a(responseProceed, requestA.url())) {
                            streamAllocation.release();
                            streamAllocation = new StreamAllocation(this.f136185a.connectionPool(), a(requestA.url()), call, eventListener, this.f136188d);
                            this.f136187c = streamAllocation;
                        } else if (streamAllocation.codec() != null) {
                            throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                        }
                        response = responseProceed;
                        request = requestA;
                        i11 = i12;
                    } catch (IOException e11) {
                        streamAllocation.release();
                        throw e11;
                    }
                } catch (RouteException e12) {
                    if (!a(e12.getLastConnectException(), streamAllocation, false, request)) {
                        throw e12.getFirstConnectException();
                    }
                } catch (IOException e13) {
                    if (!a(e13, streamAllocation, !(e13 instanceof ConnectionShutdownException), request)) {
                        throw e13;
                    }
                }
            } catch (Throwable th2) {
                streamAllocation.streamFailed(null);
                streamAllocation.release();
                throw th2;
            }
        }
        streamAllocation.release();
        throw new IOException("Canceled");
    }

    public boolean isCanceled() {
        return this.f136189e;
    }

    public void setCallStackTrace(Object obj) {
        this.f136188d = obj;
    }

    public StreamAllocation streamAllocation() {
        return this.f136187c;
    }

    private Address a(HttpUrl httpUrl) {
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        if (httpUrl.isHttps()) {
            sslSocketFactory = this.f136185a.sslSocketFactory();
            hostnameVerifier = this.f136185a.hostnameVerifier();
            certificatePinner = this.f136185a.certificatePinner();
        } else {
            sslSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new Address(httpUrl.host(), httpUrl.port(), this.f136185a.dns(), this.f136185a.socketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, this.f136185a.proxyAuthenticator(), this.f136185a.proxy(), this.f136185a.protocols(), this.f136185a.connectionSpecs(), this.f136185a.proxySelector());
    }

    private Request a(Response response, Route route) throws IOException {
        String strHeader;
        HttpUrl httpUrlResolve;
        if (response == null) {
            throw new IllegalStateException();
        }
        int iCode = response.code();
        String strMethod = response.request().method();
        if (iCode == 307 || iCode == 308) {
            if (!strMethod.equals("GET") && !strMethod.equals("HEAD")) {
                return null;
            }
        } else {
            if (iCode == 401) {
                return this.f136185a.authenticator().authenticate(route, response);
            }
            if (iCode == 503) {
                if ((response.priorResponse() == null || response.priorResponse().code() != 503) && a(response, Integer.MAX_VALUE) == 0) {
                    return response.request();
                }
                return null;
            }
            if (iCode == 407) {
                if ((route != null ? route.proxy() : this.f136185a.proxy()).type() == Proxy.Type.HTTP) {
                    return this.f136185a.proxyAuthenticator().authenticate(route, response);
                }
                throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
            }
            if (iCode == 408) {
                if (!this.f136185a.retryOnConnectionFailure() || (response.request().body() instanceof UnrepeatableRequestBody)) {
                    return null;
                }
                if ((response.priorResponse() == null || response.priorResponse().code() != 408) && a(response, 0) <= 0) {
                    return response.request();
                }
                return null;
            }
            switch (iCode) {
                case 300:
                case 301:
                case 302:
                case 303:
                    break;
                default:
                    return null;
            }
        }
        if (!this.f136185a.followRedirects() || (strHeader = response.header(HttpHeader.RSP.LOCATION)) == null || (httpUrlResolve = response.request().url().resolve(strHeader)) == null) {
            return null;
        }
        if (!httpUrlResolve.scheme().equals(response.request().url().scheme()) && !this.f136185a.followSslRedirects()) {
            return null;
        }
        Request.Builder builderNewBuilder = response.request().newBuilder();
        if (HttpMethod.permitsRequestBody(strMethod)) {
            boolean zRedirectsWithBody = HttpMethod.redirectsWithBody(strMethod);
            if (HttpMethod.redirectsToGet(strMethod)) {
                builderNewBuilder.method("GET", null);
            } else {
                builderNewBuilder.method(strMethod, zRedirectsWithBody ? response.request().body() : null);
            }
            if (!zRedirectsWithBody) {
                builderNewBuilder.removeHeader(HttpHeader.RSP.TRANSFER_ENCODING);
                builderNewBuilder.removeHeader("Content-Length");
                builderNewBuilder.removeHeader("Content-Type");
            }
        }
        if (!a(response, httpUrlResolve)) {
            builderNewBuilder.removeHeader("Authorization");
        }
        return builderNewBuilder.url(httpUrlResolve).build();
    }

    private boolean a(Response response, HttpUrl httpUrl) {
        HttpUrl httpUrlUrl = response.request().url();
        return httpUrlUrl.host().equals(httpUrl.host()) && httpUrlUrl.port() == httpUrl.port() && httpUrlUrl.scheme().equals(httpUrl.scheme());
    }

    private boolean a(IOException iOException, StreamAllocation streamAllocation, boolean z11, Request request) {
        streamAllocation.streamFailed(iOException);
        if (this.f136185a.retryOnConnectionFailure()) {
            return !(z11 && (request.body() instanceof UnrepeatableRequestBody)) && a(iOException, z11) && streamAllocation.hasMoreRoutes();
        }
        return false;
    }

    private boolean a(IOException iOException, boolean z11) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z11;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }
}
