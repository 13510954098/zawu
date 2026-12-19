package com.bytedance.frameworks.baselib.network.http.ok3.impl;

import android.os.Build;
import android.util.Log;
import com.bytedance.android.livesdk.rank.model.CurrentRankItem;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.security.KeyStore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Connection;
import okhttp3.ConnectionPool;
import okhttp3.ConnectionSpec;
import okhttp3.CookieJar;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;
import okhttp3.TlsVersion;

/* JADX INFO: loaded from: classes19.dex */
public class OkHttp3Builder {
    private static final int FRAMED_APPLYED = 4;
    private static final int FRAMED_NO_ALL = 3;
    private static final int FRAMED_NO_H2 = 2;
    private static final int FRAMED_NO_SPDY = 1;
    public static final String TAG = "OkHttp3Builder";
    private static int sDisableFramedTransport;
    private static IOkHttpClientBuilderHook sOkHttpClientBuilderHook;
    private Ok3TncBridge mOk3TncBridge;
    private OkHttpClient mOkClient;

    public interface IOkHttpClientBuilderHook {
        void addBuilderConfig(OkHttpClient.Builder builder);
    }

    public static void setOkHttpClientBuilderHook(IOkHttpClientBuilderHook iOkHttpClientBuilderHook) {
        sOkHttpClientBuilderHook = iOkHttpClientBuilderHook;
    }

    public void setOk3TncBridge(Ok3TncBridge ok3TncBridge) {
        this.mOk3TncBridge = ok3TncBridge;
    }

    public static void disableFramedTransport(int i11) {
        if (i11 <= 0 || sDisableFramedTransport != 0) {
            return;
        }
        sDisableFramedTransport = i11;
    }

    private static OkHttpClient checkDisableFramedTransport(OkHttpClient okHttpClient) {
        int i11 = sDisableFramedTransport;
        if (i11 <= 0 || i11 >= 4 || okHttpClient == null) {
            return okHttpClient;
        }
        OkHttpClient.Builder builderNewBuilder = okHttpClient.newBuilder();
        setProtocols(builderNewBuilder);
        return builderNewBuilder.build();
    }

    private static void setProtocols(OkHttpClient.Builder builder) {
        if (builder == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i11 = sDisableFramedTransport;
        if (i11 == 1) {
            arrayList.add(Protocol.HTTP_2);
        } else if (i11 == 2) {
            arrayList.add(Protocol.SPDY_3);
        } else if (i11 != 3) {
            arrayList.add(Protocol.HTTP_2);
            arrayList.add(Protocol.SPDY_3);
        }
        sDisableFramedTransport = 4;
        arrayList.add(Protocol.HTTP_1_1);
        builder.protocols(Collections.unmodifiableList(arrayList));
    }

    public OkHttpClient build() {
        return build(true);
    }

    public OkHttpClient build(boolean z11) {
        if (z11) {
            NetworkParams.tryNecessaryInit();
        }
        synchronized (NetworkParams.class) {
            OkHttpClient okHttpClient = this.mOkClient;
            if (okHttpClient != null) {
                checkDisableFramedTransport(okHttpClient);
                return this.mOkClient;
            }
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            int i11 = sDisableFramedTransport;
            if (i11 > 0 && i11 < 4) {
                setProtocols(builder);
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            builder.connectionPool(new ConnectionPool(15, 180000L, timeUnit));
            builder.connectTimeout(NetworkParams.getConnectTimeout(), timeUnit);
            builder.readTimeout(NetworkParams.getIoTimeout(), timeUnit);
            builder.writeTimeout(NetworkParams.getIoTimeout(), timeUnit);
            builder.addNetworkInterceptor(new Interceptor() { // from class: com.bytedance.frameworks.baselib.network.http.ok3.impl.OkHttp3Builder.1
                @Override // okhttp3.Interceptor
                public Response intercept(Interceptor.Chain chain) throws IOException {
                    Request request = chain.request();
                    InetSocketAddress inetSocketAddressSocketAddress = null;
                    try {
                        Connection connection = chain.connection();
                        Route route = connection != null ? connection.route() : null;
                        inetSocketAddressSocketAddress = route != null ? route.socketAddress() : null;
                        if (Logger.debug()) {
                            Logger.d(OkHttp3Builder.TAG, "-call- get res -  req: " + request.hashCode() + " conn: " + connection + " route: " + route + " addr: " + inetSocketAddressSocketAddress);
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        Response responseProceed = chain.proceed(request);
                        if (inetSocketAddressSocketAddress == null) {
                            return responseProceed;
                        }
                        try {
                            Response.Builder builderNewBuilder = responseProceed.newBuilder();
                            builderNewBuilder.addHeader("x-net-info.remoteaddr", inetSocketAddressSocketAddress.getAddress().getHostAddress());
                            return builderNewBuilder.build();
                        } catch (Throwable unused2) {
                            return responseProceed;
                        }
                    } catch (IOException e11) {
                        if (inetSocketAddressSocketAddress != null) {
                            try {
                                String message = e11.getMessage();
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(inetSocketAddressSocketAddress.getAddress().getHostAddress());
                                sb2.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                                if (message == null) {
                                    message = CurrentRankItem.SHOW_TAG_VALUE_NULL;
                                }
                                sb2.append(message);
                                Reflect.on(e11).set("detailMessage", sb2.toString());
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                        }
                        throw e11;
                    }
                }
            });
            builder.ttnetDns(OkHttp3DnsParserInterceptor.inst());
            builder.cookieJar(CookieJar.NO_COOKIES);
            builder.addNetworkInterceptor(new OkHttp3CookieInterceptor());
            builder.addInterceptor(new OkHttp3SecurityFactorInterceptor());
            builder.addInterceptor(new OkHttp3TTPSandBoxInterceptor());
            builder.addNetworkInterceptor(new OkHttp3PureControlInterceptor());
            OkHttpClient.Builder builderEnableTls12OnPreLollipop = enableTls12OnPreLollipop(builder);
            builderEnableTls12OnPreLollipop.followRedirects(true);
            IOkHttpClientBuilderHook iOkHttpClientBuilderHook = sOkHttpClientBuilderHook;
            if (iOkHttpClientBuilderHook != null) {
                iOkHttpClientBuilderHook.addBuilderConfig(builderEnableTls12OnPreLollipop);
            }
            OkHttpClient okHttpClientBuild = builderEnableTls12OnPreLollipop.build();
            this.mOkClient = okHttpClientBuild;
            return okHttpClientBuild;
        }
    }

    private static OkHttpClient.Builder enableTls12OnPreLollipop(OkHttpClient.Builder builder) {
        if (Build.VERSION.SDK_INT < 22) {
            try {
                SSLContext sSLContext = SSLContext.getInstance("TLSv1.2");
                sSLContext.init(null, null, null);
                try {
                    builder.sslSocketFactory(new Tls12SocketFactory(sSLContext.getSocketFactory()));
                } catch (Exception e11) {
                    Log.e("OkHttpTLSCompat", "Error while setting TLS 1.2", e11);
                    builder = enableTls12WithTwoParamsMethod(builder, sSLContext);
                }
                ConnectionSpec connectionSpecBuild = new ConnectionSpec.Builder(ConnectionSpec.MODERN_TLS).tlsVersions(TlsVersion.TLS_1_2).build();
                ArrayList arrayList = new ArrayList();
                arrayList.add(connectionSpecBuild);
                arrayList.add(ConnectionSpec.COMPATIBLE_TLS);
                arrayList.add(ConnectionSpec.CLEARTEXT);
                builder.connectionSpecs(arrayList);
            } catch (Exception e12) {
                Log.e("OkHttpTLSCompat", "Error while setting TLS 1.2", e12);
            }
        }
        return builder;
    }

    private static OkHttpClient.Builder enableTls12WithTwoParamsMethod(OkHttpClient.Builder builder, SSLContext sSLContext) throws Exception {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                builder.sslSocketFactory(new Tls12SocketFactory(sSLContext.getSocketFactory()), (X509TrustManager) trustManager);
                return builder;
            }
        }
        throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
    }
}
