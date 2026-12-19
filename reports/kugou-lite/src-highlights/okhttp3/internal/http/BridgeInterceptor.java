package okhttp3.internal.http;

import com.tencent.mtt.hippy.adapter.http.HttpHeader;
import java.io.IOException;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.Version;
import okio.i;
import okio.k;

/* JADX INFO: loaded from: classes7.dex */
public final class BridgeInterceptor implements Interceptor {
    private final CookieJar cookieJar;

    public BridgeInterceptor(CookieJar cookieJar) {
        this.cookieJar = cookieJar;
    }

    public static String cookieHeader(List<Cookie> list) {
        StringBuilder sb2 = new StringBuilder();
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                sb2.append("; ");
            }
            Cookie cookie = list.get(i11);
            sb2.append(cookie.name());
            sb2.append('=');
            sb2.append(cookie.value());
        }
        return sb2.toString();
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        RequestBody requestBodyBody = request.body();
        if (requestBodyBody != null) {
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                builderNewBuilder.header("Content-Type", mediaTypeContentType.toString());
            }
            long jContentLength = requestBodyBody.contentLength();
            if (jContentLength != -1) {
                builderNewBuilder.header("Content-Length", Long.toString(jContentLength));
                builderNewBuilder.removeHeader(HttpHeader.RSP.TRANSFER_ENCODING);
            } else {
                builderNewBuilder.header(HttpHeader.RSP.TRANSFER_ENCODING, "chunked");
                builderNewBuilder.removeHeader("Content-Length");
            }
        }
        boolean z11 = false;
        if (request.header(HttpHeader.REQ.HOST) == null) {
            builderNewBuilder.header(HttpHeader.REQ.HOST, Util.hostHeader(request.url(), false));
        }
        if (request.header("Connection") == null) {
            builderNewBuilder.header("Connection", "Keep-Alive");
        }
        if (request.header(HttpHeader.REQ.RANGE) == null) {
            if (request.header(HttpHeader.REQ.ACCEPT_ENCODING) == null) {
                builderNewBuilder.header(HttpHeader.REQ.ACCEPT_ENCODING, "gzip");
            }
            z11 = true;
        }
        List<Cookie> listLoadForRequest = this.cookieJar.loadForRequest(request.url());
        if (!listLoadForRequest.isEmpty()) {
            builderNewBuilder.header("Cookie", cookieHeader(listLoadForRequest));
        }
        if (request.header("User-Agent") == null) {
            builderNewBuilder.header("User-Agent", Version.userAgent());
        }
        Response responseProceed = chain.proceed(builderNewBuilder.build());
        HttpHeaders.receiveHeaders(this.cookieJar, request.url(), responseProceed.headers());
        Response.Builder builderRequest = responseProceed.newBuilder().request(request);
        if (z11 && "gzip".equalsIgnoreCase(responseProceed.header(HttpHeader.RSP.CONTENT_ENCODING)) && HttpHeaders.hasBody(responseProceed)) {
            i iVar = new i(responseProceed.body().source());
            builderRequest.headers(responseProceed.headers().newBuilder().removeAll(HttpHeader.RSP.CONTENT_ENCODING).removeAll("Content-Length").build());
            builderRequest.body(new RealResponseBody(responseProceed.header("Content-Type"), -1L, k.d(iVar)));
        }
        return builderRequest.build();
    }
}
