package com.kugou.common.network.interceptor;

import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.network.KGHttpVariables;
import com.kugou.common.network.d;
import com.kugou.common.network.e;
import com.kugou.common.network.l;
import com.kugou.common.network.monitor.InterfaceMonitorUtil;
import com.kugou.common.network.y;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.t2;
import com.kugou.common.widget.loading.RedLoadingRequestQueueManager;
import com.kugou.shortvideo.media.player.codec.MediaDecoder;
import java.io.IOException;
import java.nio.charset.Charset;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import n10.f;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import okio.BufferedSource;
import okio.Source;
import okio.c;
import okio.k;
import okio.q;

/* JADX INFO: loaded from: classes10.dex */
public class RetrofitRequestInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Charset f101329b = Charset.forName("UTF-8");

    private interface RequestListener {
        void a(int i11, long j11, String str);
    }

    class a extends ResponseBody {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private BufferedSource f101330b;
        final /* synthetic */ RequestListener val$requestListener;
        final /* synthetic */ ResponseBody val$responseBody;
        final /* synthetic */ String val$stackHash;

        /* JADX INFO: renamed from: com.kugou.common.network.interceptor.RetrofitRequestInterceptor$a$a, reason: collision with other inner class name */
        class C1332a implements Source {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            long f101331b;
            final /* synthetic */ Source val$rawSource;

            C1332a(Source source) {
                this.val$rawSource = source;
            }

            @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.val$rawSource.close();
                a aVar = a.this;
                RetrofitRequestInterceptor.this.e(aVar.val$requestListener, aVar.val$stackHash, this.f101331b);
            }

            @Override // okio.Source
            public long read(@Nonnull c cVar, long j11) throws IOException {
                long j12 = this.val$rawSource.read(cVar, j11);
                if (j12 > 0) {
                    this.f101331b += j12;
                }
                return j12;
            }

            @Override // okio.Source
            public q timeout() {
                return this.val$rawSource.timeout();
            }
        }

        a(ResponseBody responseBody, RequestListener requestListener, String str) {
            this.val$responseBody = responseBody;
            this.val$requestListener = requestListener;
            this.val$stackHash = str;
        }

        private BufferedSource a(Source source) {
            if (this.f101330b == null) {
                this.f101330b = k.d(new C1332a(source));
            }
            return this.f101330b;
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            return this.val$responseBody.contentLength();
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            return this.val$responseBody.contentType();
        }

        @Override // okhttp3.ResponseBody
        @Nonnull
        public BufferedSource source() {
            return a(this.val$responseBody.source());
        }
    }

    class b implements RequestListener {
        final /* synthetic */ long val$startTime;
        final /* synthetic */ String val$url;

        b(long j11, String str) {
            this.val$startTime = j11;
            this.val$url = str;
        }

        @Override // com.kugou.common.network.interceptor.RetrofitRequestInterceptor.RequestListener
        public void a(int i11, long j11, String str) {
            com.kugou.common.network.monitor.a.c().b(this.val$url, i11, (int) (SystemClock.elapsedRealtime() - this.val$startTime), j11, "", "", str);
        }
    }

    private void b(ResponseBody responseBody, Response response) throws IOException {
        d dVar;
        if (l.d(response.request().url())) {
            BufferedSource bufferedSourceSource = responseBody.source();
            bufferedSourceSource.request(MediaDecoder.PTS_EOS);
            c cVarBuffer = bufferedSourceSource.buffer();
            Charset charset = f101329b;
            MediaType mediaTypeContentType = responseBody.contentType();
            if (mediaTypeContentType != null) {
                charset = mediaTypeContentType.charset(charset);
            }
            if (charset == null || responseBody.contentLength() == 0 || !y.w(cVarBuffer)) {
                return;
            }
            try {
                String string = cVarBuffer.clone().readString(charset);
                try {
                    dVar = (d) new Gson().fromJson(string, d.class);
                } catch (JsonSyntaxException e11) {
                    a2.l0(e11);
                    if (a2.f106038e) {
                        a2.D("checkYouthTokenValidity", String.format("checkYouthTokenValidity JsonSyntaxException content:%s", string));
                    }
                    dVar = null;
                }
                if (dVar == null || dVar.f101256a != 51002) {
                    return;
                }
                uv.b.sendBroadcast(new Intent("action_invalid_token_youth_request"));
            } catch (OutOfMemoryError e12) {
                a2.l0(e12);
                if (a2.f106038e) {
                    a2.D("checkYouthTokenValidity", "checkYouthTokenValidity OutOfMemoryError");
                }
            }
        }
    }

    private ResponseBody c(RequestListener requestListener, String str, ResponseBody responseBody) {
        return new a(responseBody, requestListener, str);
    }

    @androidx.annotation.Nullable
    private RequestListener d(String str) throws IOException {
        if (str == null) {
            return null;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strA = com.kugou.common.app.monitor.util.b.a(str);
        if (!e.a().d() || e.a().c(strA)) {
            return new b(jElapsedRealtime, strA);
        }
        throw new IOException("is not core request");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(RequestListener requestListener, String str, long j11) {
        if (requestListener != null) {
            try {
                requestListener.a(0, j11, str);
            } catch (Exception unused) {
            }
        }
    }

    @Override // okhttp3.Interceptor
    @Nonnull
    public Response intercept(Interceptor.Chain chain) throws Throwable {
        Request request = chain.request();
        String string = request.url().toString();
        boolean z11 = request.getRequestProxy() != null;
        RedLoadingRequestQueueManager.Item item = null;
        try {
            try {
                RequestListener requestListenerD = d(string);
                if (KGCommonApplication.isForeProcess()) {
                    RedLoadingRequestQueueManager.Item item2 = new RedLoadingRequestQueueManager.Item(string);
                    try {
                        RedLoadingRequestQueueManager.c().a(item2.b());
                        item = item2;
                    } catch (Exception e11) {
                        e = e11;
                        int iB = f.b(e);
                        if (z11) {
                            com.kugou.common.business.kingcard.a.d().b(iB);
                        }
                        throw e;
                    } catch (Throwable th2) {
                        th = th2;
                        item = item2;
                        if (item != null) {
                            item.a();
                        }
                        throw th;
                    }
                }
                if (!KGHttpVariables.M().A() && t2.z(KGCommonApplication.getContext())) {
                    throw new IOException("network is offline-mode");
                }
                String stackHash = chain.call().getStackHash();
                boolean zB = InterfaceMonitorUtil.b(string);
                request.url().setIgnoreUrl(zB);
                if (!zB && !TextUtils.isEmpty(stackHash)) {
                    Headers.Builder builderNewBuilder = request.headers().newBuilder();
                    if (KGHttpVariables.M().v()) {
                        builderNewBuilder.add("KG-THash", stackHash);
                    }
                    if (KGHttpVariables.M().i() < 3) {
                        builderNewBuilder.add("KG-Rec", String.valueOf(KGHttpVariables.M().i()));
                    }
                    if (l.c(request.url().host())) {
                        l.b(builderNewBuilder);
                    }
                    request = request.newBuilder().headers(builderNewBuilder.build()).setSupportSSA(true).build();
                }
                Response responseProceed = chain.proceed(request);
                ResponseBody responseBodyBody = responseProceed.body();
                if (responseBodyBody != null) {
                    responseProceed = responseProceed.newBuilder().body(c(requestListenerD, stackHash, responseBodyBody)).build();
                    b(responseBodyBody, responseProceed);
                } else {
                    e(requestListenerD, stackHash, 0L);
                }
                if (z11) {
                    com.kugou.common.business.kingcard.a.d().h();
                }
                if (item != null) {
                    item.a();
                }
                return responseProceed;
            } catch (Exception e12) {
                e = e12;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
