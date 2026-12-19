package com.kugou.android.voicehelper.network;

import com.kugou.shortvideo.media.player.codec.MediaDecoder;
import com.tencent.mtt.hippy.adapter.http.HttpHeader;
import java.io.EOFException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.nio.charset.Charset;
import java.util.concurrent.TimeUnit;
import okhttp3.Connection;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okhttp3.internal.http.HttpHeaders;
import okio.BufferedSource;
import okio.c;
import okio.i;

/* JADX INFO: loaded from: classes10.dex */
public final class HttpLoggingInterceptor implements Interceptor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Charset f96067d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Logger f96068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile int f96069c = 0;

    @Retention(RetentionPolicy.SOURCE)
    public @interface Level {
        public static final int BASIC = 1;
        public static final int BODY = 3;
        public static final int HEADERS = 2;
        public static final int NONE = 0;
    }

    public interface Logger {
        void log(String str);
    }

    public HttpLoggingInterceptor(Logger logger) {
        this.f96068b = logger;
    }

    private boolean a(Headers headers) {
        String str = headers.get(HttpHeader.RSP.CONTENT_ENCODING);
        return (str == null || str.equalsIgnoreCase("identity") || str.equalsIgnoreCase("gzip")) ? false : true;
    }

    static boolean b(c cVar) {
        try {
            c cVar2 = new c();
            cVar.h(cVar2, 0L, cVar.C() < 64 ? cVar.C() : 64L);
            for (int i11 = 0; i11 < 16 && !cVar2.exhausted(); i11++) {
                int utf8CodePoint = cVar2.readUtf8CodePoint();
                if (Character.isISOControl(utf8CodePoint) && !Character.isWhitespace(utf8CodePoint)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }

    public HttpLoggingInterceptor c(int i11) {
        this.f96069c = i11;
        return this;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws Exception {
        boolean z11;
        char c11;
        String string;
        int i11 = this.f96069c;
        Request request = chain.request();
        if (i11 == 0) {
            return chain.proceed(request);
        }
        boolean z12 = i11 == 3;
        boolean z13 = z12 || i11 == 2;
        RequestBody requestBodyBody = request.body();
        boolean z14 = requestBodyBody != null;
        Connection connection = chain.connection();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("--> ");
        sb2.append(request.method());
        sb2.append(' ');
        sb2.append(request.url());
        sb2.append(connection != null ? " " + connection.protocol() : "");
        String string2 = sb2.toString();
        if (!z13 && z14) {
            string2 = string2 + " (" + requestBodyBody.contentLength() + "-byte body)";
        }
        this.f96068b.log(string2);
        if (z13) {
            if (z14) {
                if (requestBodyBody.contentType() != null) {
                    this.f96068b.log("Content-Type: " + requestBodyBody.contentType());
                }
                if (requestBodyBody.contentLength() != -1) {
                    this.f96068b.log("Content-Length: " + requestBodyBody.contentLength());
                }
            }
            Headers headers = request.headers();
            int size = headers.size();
            int i12 = 0;
            while (i12 < size) {
                String strName = headers.name(i12);
                int i13 = size;
                if (!"Content-Type".equalsIgnoreCase(strName) && !"Content-Length".equalsIgnoreCase(strName)) {
                    this.f96068b.log(strName + ": " + headers.value(i12));
                }
                i12++;
                size = i13;
                z13 = z13;
            }
            z11 = z13;
            if (!z12 || !z14) {
                this.f96068b.log("--> END " + request.method());
            } else if (a(request.headers())) {
                this.f96068b.log("--> END " + request.method() + " (encoded body omitted)");
            } else {
                c cVar = new c();
                requestBodyBody.writeTo(cVar);
                Charset charset = f96067d;
                MediaType mediaTypeContentType = requestBodyBody.contentType();
                if (mediaTypeContentType != null) {
                    charset = mediaTypeContentType.charset(charset);
                }
                this.f96068b.log("");
                if (b(cVar)) {
                    this.f96068b.log(cVar.readString(charset));
                    this.f96068b.log("--> END " + request.method() + " (" + requestBodyBody.contentLength() + "-byte body)");
                } else {
                    this.f96068b.log("--> END " + request.method() + " (binary " + requestBodyBody.contentLength() + "-byte body omitted)");
                }
            }
        } else {
            z11 = z13;
        }
        long jNanoTime = System.nanoTime();
        try {
            Response responseProceed = chain.proceed(request);
            long millis = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - jNanoTime);
            ResponseBody responseBodyBody = responseProceed.body();
            long jContentLength = responseBodyBody.contentLength();
            String str = jContentLength != -1 ? jContentLength + "-byte" : "unknown-length";
            Logger logger = this.f96068b;
            StringBuilder sb3 = new StringBuilder();
            sb3.append("<-- ");
            sb3.append(responseProceed.code());
            if (responseProceed.message().isEmpty()) {
                string = "";
                c11 = ' ';
            } else {
                StringBuilder sb4 = new StringBuilder();
                c11 = ' ';
                sb4.append(' ');
                sb4.append(responseProceed.message());
                string = sb4.toString();
            }
            sb3.append(string);
            sb3.append(c11);
            sb3.append(responseProceed.request().url());
            sb3.append(" (");
            sb3.append(millis);
            sb3.append("ms");
            sb3.append(z11 ? "" : ", " + str + " body");
            sb3.append(')');
            logger.log(sb3.toString());
            if (z11) {
                Headers headers2 = responseProceed.headers();
                int size2 = headers2.size();
                for (int i14 = 0; i14 < size2; i14++) {
                    this.f96068b.log(headers2.name(i14) + ": " + headers2.value(i14));
                }
                if (!z12 || !HttpHeaders.hasBody(responseProceed)) {
                    this.f96068b.log("<-- END HTTP");
                } else if (a(responseProceed.headers())) {
                    this.f96068b.log("<-- END HTTP (encoded body omitted)");
                } else {
                    BufferedSource bufferedSourceSource = responseBodyBody.source();
                    bufferedSourceSource.request(MediaDecoder.PTS_EOS);
                    c cVarBuffer = bufferedSourceSource.buffer();
                    Long l11 = null;
                    i iVar = null;
                    if ("gzip".equalsIgnoreCase(headers2.get(HttpHeader.RSP.CONTENT_ENCODING))) {
                        Long lValueOf = Long.valueOf(cVarBuffer.C());
                        try {
                            i iVar2 = new i(cVarBuffer.clone());
                            try {
                                cVarBuffer = new c();
                                cVarBuffer.r(iVar2);
                                iVar2.close();
                                l11 = lValueOf;
                            } catch (Throwable th2) {
                                th = th2;
                                iVar = iVar2;
                                if (iVar != null) {
                                    iVar.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    }
                    Charset charset2 = f96067d;
                    MediaType mediaTypeContentType2 = responseBodyBody.contentType();
                    if (mediaTypeContentType2 != null) {
                        charset2 = mediaTypeContentType2.charset(charset2);
                    }
                    if (!b(cVarBuffer)) {
                        this.f96068b.log("");
                        this.f96068b.log("<-- END HTTP (binary " + cVarBuffer.C() + "-byte body omitted)");
                        return responseProceed;
                    }
                    if (jContentLength != 0) {
                        this.f96068b.log("");
                        this.f96068b.log(cVarBuffer.clone().readString(charset2));
                    }
                    if (l11 != null) {
                        this.f96068b.log("<-- END HTTP (" + cVarBuffer.C() + "-byte, " + l11 + "-gzipped-byte body)");
                    } else {
                        this.f96068b.log("<-- END HTTP (" + cVarBuffer.C() + "-byte body)");
                    }
                }
            }
            return responseProceed;
        } catch (Exception e11) {
            this.f96068b.log("<-- HTTP FAILED: " + e11);
            throw e11;
        }
    }
}
