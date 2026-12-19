package okhttp3.internal.http;

import android.text.TextUtils;
import com.lynx.tasm.LynxError;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.HttpRetryException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.Address;
import okhttp3.Call;
import okhttp3.CertificatePinner;
import okhttp3.EventListener;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.internal.Util;
import okhttp3.internal.connection.RouteException;
import okhttp3.internal.connection.StreamAllocation;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.ttnet.TTConfigManager;
import okhttp3.ttnet.TTNetDnsRetryHelper;
import okhttp3.ttnet.TTNetUtils;
import okhttp3.ttnet.TTOkHttpConstants;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public final class RetryAndFollowUpInterceptor implements Interceptor {
    public static final String BYPASS_DOWNGRADE_COOKIE_HEADER = "x-metasec-ok-bypass-downgrade-cookie";
    private static final String COOKIE2_HEADER = "Cookie2";
    private static final String COOKIE_HEADER = "Cookie";
    private static final int MAX_FOLLOW_UPS = 20;
    private static final List<String> SAFE_STANDARD_REQUEST_HEADERS = Util.immutableList("Accept", com.google.common.net.HttpHeaders.ACCEPT_CHARSET, "Accept-Encoding", com.google.common.net.HttpHeaders.ACCEPT_LANGUAGE, com.google.common.net.HttpHeaders.AUTHORIZATION, "Cache-Control", "Connection", "Content-Length", "Content-Type", "Host", "If-Match", "If-Modified-Since", "If-None-Match", com.google.common.net.HttpHeaders.IF_RANGE, com.google.common.net.HttpHeaders.IF_UNMODIFIED_SINCE, com.google.common.net.HttpHeaders.ORIGIN, com.google.common.net.HttpHeaders.PRAGMA, com.google.common.net.HttpHeaders.PROXY_AUTHORIZATION, "Proxy-Connection", com.google.common.net.HttpHeaders.RANGE, com.google.common.net.HttpHeaders.REFERER, "Transfer-Encoding", "User-Agent");
    private static final String TT_TOKEN_HEADER = "x-tt-token";
    private static final String X_SS_COOKIE_HEADER = "X-SS-Cookie";
    private Object callStackTrace;
    private volatile boolean canceled;
    private final OkHttpClient client;
    private final boolean forWebSocket;
    private volatile StreamAllocation streamAllocation;
    private volatile int canceledReason = TTOkHttpConstants.ERR_TTNET_UNKNOWN;
    private volatile boolean hasTriedForceHttpDns = false;

    private boolean needRedirectToPost(int i11) {
        return i11 == 308 || i11 == 307;
    }

    public RetryAndFollowUpInterceptor(OkHttpClient okHttpClient, boolean z11) {
        this.client = okHttpClient;
        this.forWebSocket = z11;
    }

    public void cancel(int i11) {
        this.canceledReason = i11;
        this.canceled = true;
        StreamAllocation streamAllocation = this.streamAllocation;
        if (streamAllocation != null) {
            streamAllocation.cancel(i11);
        }
    }

    public boolean isCanceled() {
        return this.canceled;
    }

    public boolean canceledReason() {
        return this.canceled;
    }

    public void setCallStackTrace(Object obj) {
        this.callStackTrace = obj;
    }

    public StreamAllocation streamAllocation() {
        return this.streamAllocation;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        RealInterceptorChain realInterceptorChain = (RealInterceptorChain) chain;
        Call call = realInterceptorChain.call();
        EventListener eventListener = realInterceptorChain.eventListener();
        StreamAllocation streamAllocation = new StreamAllocation(this.client.connectionPool(), createAddress(request.url()), call, eventListener, this.callStackTrace);
        this.streamAllocation = streamAllocation;
        Response response = null;
        int i11 = 0;
        while (!this.canceled) {
            try {
                try {
                    Response responseProceed = realInterceptorChain.proceed(request, streamAllocation, null, null);
                    if (response != null) {
                        responseProceed = responseProceed.newBuilder().priorResponse(response.newBuilder().body(null).build()).build();
                    }
                    try {
                        Request requestFollowUpRequest = followUpRequest(responseProceed, streamAllocation.route(), call, eventListener);
                        if (requestFollowUpRequest == null) {
                            streamAllocation.release();
                            return responseProceed;
                        }
                        Util.closeQuietly(responseProceed.body());
                        int i12 = i11 + 1;
                        if (i12 > 20) {
                            streamAllocation.release();
                            throw new ProtocolException("Too many follow-up requests: " + i12);
                        }
                        if (requestFollowUpRequest.body() instanceof UnrepeatableRequestBody) {
                            streamAllocation.release();
                            throw new HttpRetryException("Cannot retry streamed HTTP body", responseProceed.code());
                        }
                        if (!sameConnection(responseProceed, requestFollowUpRequest.url())) {
                            streamAllocation.release();
                            streamAllocation = new StreamAllocation(this.client.connectionPool(), createAddress(requestFollowUpRequest.url()), call, eventListener, this.callStackTrace);
                            this.streamAllocation = streamAllocation;
                        } else if (streamAllocation.codec() != null) {
                            throw new IllegalStateException("Closing the body of " + responseProceed + " didn't close its backing stream. Bad interceptor?");
                        }
                        response = responseProceed;
                        request = requestFollowUpRequest;
                        i11 = i12;
                    } catch (IOException e11) {
                        streamAllocation.release();
                        throw e11;
                    }
                } catch (IOException e12) {
                    if (!recover(e12, streamAllocation, !(e12 instanceof ConnectionShutdownException), request)) {
                        throw e12;
                    }
                } catch (RouteException e13) {
                    if (!recover(e13.getLastConnectException(), streamAllocation, false, request)) {
                        throw e13.getFirstConnectException();
                    }
                }
            } catch (Throwable th2) {
                streamAllocation.streamFailed(null);
                streamAllocation.release();
                throw th2;
            }
        }
        streamAllocation.release();
        throw new IOException("Canceled#Reason=" + this.canceledReason);
    }

    private Address createAddress(HttpUrl httpUrl) {
        SSLSocketFactory sslSocketFactory;
        HostnameVerifier hostnameVerifier;
        CertificatePinner certificatePinner;
        if (httpUrl.isHttps()) {
            sslSocketFactory = this.client.sslSocketFactory();
            hostnameVerifier = this.client.hostnameVerifier();
            certificatePinner = this.client.certificatePinner();
        } else {
            sslSocketFactory = null;
            hostnameVerifier = null;
            certificatePinner = null;
        }
        return new Address(httpUrl.host(), httpUrl.port(), this.client.dns(), this.client.socketFactory(), sslSocketFactory, hostnameVerifier, certificatePinner, this.client.proxyAuthenticator(), this.client.proxy(), this.client.protocols(), this.client.connectionSpecs(), this.client.proxySelector(), this.client.ttnetDns());
    }

    private boolean recover(IOException iOException, StreamAllocation streamAllocation, boolean z11, Request request) {
        streamAllocation.streamFailed(iOException);
        if (!this.client.retryOnConnectionFailure()) {
            return false;
        }
        if (z11 && requestIsUnrepeatable(iOException, request)) {
            return false;
        }
        if (!isRecoverable(iOException, z11)) {
            return shouldRetryForceHttpDnsOnError(iOException, request);
        }
        if (streamAllocation().hasMoreRoutes()) {
            return true;
        }
        return shouldRetryForceHttpDnsOnError(iOException, request);
    }

    private boolean shouldRetryForceHttpDnsOnError(IOException iOException, Request request) {
        if (this.hasTriedForceHttpDns) {
            return false;
        }
        this.hasTriedForceHttpDns = true;
        int iConvertExceptionToErrorCode = TTNetUtils.convertExceptionToErrorCode(iOException);
        if (!TTConfigManager.inst().shouldRetryForceHttpdnsOnError(iOException, request, iConvertExceptionToErrorCode)) {
            return false;
        }
        this.streamAllocation.resetRouteSelector(iConvertExceptionToErrorCode);
        TTNetDnsRetryHelper.inst().setForceHttpDns(request, true);
        return true;
    }

    private boolean requestIsUnrepeatable(IOException iOException, Request request) {
        return (request.body() instanceof UnrepeatableRequestBody) || (iOException instanceof FileNotFoundException);
    }

    private boolean isRecoverable(IOException iOException, boolean z11) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            return (iOException instanceof SocketTimeoutException) && !z11;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException)) ? false : true;
    }

    private Request followUpRequest(Response response, Route route, Call call, EventListener eventListener) throws IOException {
        String strHeader;
        HttpUrl httpUrlResolve;
        if (response == null) {
            throw new IllegalStateException();
        }
        int iCode = response.code();
        String strMethod = response.request().method();
        if (iCode != 307 && iCode != 308) {
            if (iCode == 401) {
                return this.client.authenticator().authenticate(route, response);
            }
            if (iCode == 503) {
                if ((response.priorResponse() == null || response.priorResponse().code() != 503) && retryAfter(response, Integer.MAX_VALUE) == 0) {
                    return response.request();
                }
                return null;
            }
            if (iCode == 407) {
                if (route.proxy().type() != Proxy.Type.HTTP) {
                    throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                }
                return this.client.proxyAuthenticator().authenticate(route, response);
            }
            if (iCode == 408) {
                if (!this.client.retryOnConnectionFailure() || (response.request().body() instanceof UnrepeatableRequestBody)) {
                    return null;
                }
                if ((response.priorResponse() == null || response.priorResponse().code() != 408) && retryAfter(response, 0) <= 0) {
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
        if (!this.client.followRedirects() || (strHeader = response.header(com.google.common.net.HttpHeaders.LOCATION)) == null || (httpUrlResolve = response.request().url().resolve(strHeader)) == null) {
            return null;
        }
        if (!httpUrlResolve.scheme().equals(response.request().url().scheme()) && !this.client.followSslRedirects()) {
            return null;
        }
        Request.Builder builderNewBuilder = response.request().newBuilder();
        if (HttpMethod.permitsRequestBody(strMethod)) {
            boolean z11 = HttpMethod.redirectsWithBody(strMethod) || needRedirectToPost(iCode);
            if (!needRedirectToPost(iCode) && HttpMethod.redirectsToGet(strMethod)) {
                builderNewBuilder.method("GET", null);
            } else {
                builderNewBuilder.method(strMethod, z11 ? response.request().body() : null);
            }
            if (!z11) {
                builderNewBuilder.removeHeader("Transfer-Encoding");
                builderNewBuilder.removeHeader("Content-Length");
                builderNewBuilder.removeHeader("Content-Type");
            }
        }
        if (!sameConnection(response, httpUrlResolve)) {
            builderNewBuilder.removeHeader(com.google.common.net.HttpHeaders.AUTHORIZATION);
        }
        handleRedirectHeaders(call, response.request(), httpUrlResolve, builderNewBuilder, eventListener);
        return builderNewBuilder.url(httpUrlResolve).build();
    }

    private int retryAfter(Response response, int i11) {
        String strHeader = response.header(com.google.common.net.HttpHeaders.RETRY_AFTER);
        if (strHeader == null) {
            return i11;
        }
        if (strHeader.matches("\\d+")) {
            return Integer.valueOf(strHeader).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean sameConnection(Response response, HttpUrl httpUrl) {
        HttpUrl httpUrlUrl = response.request().url();
        return httpUrlUrl.host().equals(httpUrl.host()) && httpUrlUrl.port() == httpUrl.port() && httpUrlUrl.scheme().equals(httpUrl.scheme());
    }

    private void handleRedirectHeaders(Call call, Request request, HttpUrl httpUrl, Request.Builder builder, EventListener eventListener) {
        if (request == null || httpUrl == null || TextUtils.isEmpty(httpUrl.host()) || this.client.enableBoe()) {
            return;
        }
        if ((request.isHttps() || (request.originUrl() != null && request.originUrl().isHttps())) && !httpUrl.isHttps()) {
            tryRemoveInsecureRequestHeader(call, request, httpUrl, true, builder, eventListener);
            if (TTConfigManager.inCookieHostList(httpUrl.host())) {
                builder.addHeader(BYPASS_DOWNGRADE_COOKIE_HEADER, "1");
                return;
            }
            return;
        }
        if (TTConfigManager.inst().getRedirectRequestControlConfig().mOnlyControlWebview.get() || request.url().host().equals(httpUrl.host())) {
            return;
        }
        if ((request.originUrl() == null || !httpUrl.host().equals(request.originUrl().host())) && !isInSecureRedirectWhiteList(httpUrl.host())) {
            tryRemoveInsecureRequestHeader(call, request, httpUrl, false, builder, eventListener);
        }
    }

    private void tryRemoveInsecureRequestHeader(Call call, Request request, HttpUrl httpUrl, boolean z11, Request.Builder builder, EventListener eventListener) {
        TTConfigManager.RedirectRequestControlConfig redirectRequestControlConfig = TTConfigManager.inst().getRedirectRequestControlConfig();
        ArrayList arrayList = new ArrayList();
        boolean z12 = true;
        if (!redirectRequestControlConfig.mV2On.get()) {
            if (!redirectRequestControlConfig.mRmInsecureRedirectHeadersOutWhiteList.get() && !isInSecureRedirectBlackList(httpUrl.host())) {
                z12 = false;
            }
            if (!TextUtils.isEmpty(request.header("x-tt-token"))) {
                arrayList.add("x-tt-token");
            }
            if (!TextUtils.isEmpty(request.header("Cookie"))) {
                arrayList.add("Cookie");
            }
            if (!TextUtils.isEmpty(request.header("Cookie2"))) {
                arrayList.add("Cookie2");
            }
            if (!TextUtils.isEmpty(request.header("X-SS-Cookie"))) {
                arrayList.add("X-SS-Cookie");
            }
            for (String str : redirectRequestControlConfig.mSecureHeaders) {
                if (!TextUtils.isEmpty(request.header(str))) {
                    arrayList.add(str);
                }
            }
        } else {
            Iterator<Map.Entry<String, List<String>>> it = request.headers().toMultimap().entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (!shouldSkipRemoveHeader(key, redirectRequestControlConfig.mKeepHeadersV2, redirectRequestControlConfig.mRmStdKeepHeadersV2)) {
                    arrayList.add(key);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        boolean z13 = z12 | z11;
        if (z13) {
            Iterator<String> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                builder.removeHeader(it2.next());
            }
        }
        if (redirectRequestControlConfig.mDisableReportInsecureRedirect.get()) {
            return;
        }
        reportInsecureRequestHeader(call, request, httpUrl, eventListener, z13, z11, arrayList, redirectRequestControlConfig);
    }

    boolean shouldSkipRemoveHeader(String str, List<String> list, List<String> list2) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (str.equalsIgnoreCase(it.next())) {
                return true;
            }
        }
        Iterator<String> it2 = list2.iterator();
        while (it2.hasNext()) {
            if (str.equalsIgnoreCase(it2.next())) {
                return false;
            }
        }
        Iterator<String> it3 = SAFE_STANDARD_REQUEST_HEADERS.iterator();
        while (it3.hasNext()) {
            if (str.equalsIgnoreCase(it3.next())) {
                return true;
            }
        }
        return false;
    }

    private void reportInsecureRequestHeader(Call call, Request request, HttpUrl httpUrl, EventListener eventListener, boolean z11, boolean z12, List<String> list, TTConfigManager.RedirectRequestControlConfig redirectRequestControlConfig) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(LynxError.LYNX_ERROR_KEY_RESOURCE_URL, "ttok");
            if (redirectRequestControlConfig.mReportFullUrl.get()) {
                jSONObject.put("origin_url", request.url());
                jSONObject.put("rect_url", httpUrl.url());
            }
            jSONObject.put("origin_host", request.url().scheme() + "://" + request.url().host());
            jSONObject.put("rect_host", httpUrl.scheme() + "://" + httpUrl.host());
            jSONObject.put("origin_path", request.url().encodedPath());
            jSONObject.put("rect_path", httpUrl.encodedPath());
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONObject.put("scy_headers", jSONArray);
            jSONObject.put("remove_scy_header", z11);
            jSONObject.put("downgrade", z12);
            if (redirectRequestControlConfig.mV2On.get()) {
                jSONObject.put("ctl_ver", "v2");
            }
            if (eventListener != null) {
                eventListener.callInSecureRedirect(call, jSONObject);
            }
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    private boolean isInSecureRedirectBlackList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = TTConfigManager.inst().getRedirectRequestControlConfig().mSecureRedirectBlackList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (str.equals(next)) {
                return true;
            }
            if (!next.startsWith(".")) {
                next = "." + next;
            }
            if (str.toLowerCase().endsWith(next.toLowerCase())) {
                return true;
            }
        }
        return false;
    }

    private boolean isInSecureRedirectWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator<String> it = TTConfigManager.inst().getRedirectRequestControlConfig().mSecureRedirectWhiteList.iterator();
        while (it.hasNext()) {
            String next = it.next();
            if (str.equals(next)) {
                return true;
            }
            if (!next.startsWith(".")) {
                next = "." + next;
            }
            if (str.toLowerCase().endsWith(next.toLowerCase())) {
                return true;
            }
        }
        TTConfigManager.inst();
        return TTConfigManager.inCookieHostList(str);
    }

    private void removeCookieHeader(Request.Builder builder) {
        builder.removeHeader("Cookie");
        builder.removeHeader("Cookie2");
        builder.removeHeader("X-SS-Cookie");
    }
}
