package com.facebook.net;

import com.bytedance.android.livesdk.rank.model.CurrentRankItem;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.ok3.impl.OkHttp3CookieInterceptor;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.IOException;
import java.net.InetSocketAddress;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.Route;

/* JADX INFO: loaded from: classes3.dex */
public class FrescoOkHttpClient {
    public static final String PNAME_REMOTE_ADDRESS = "x-snssdk.remoteaddr";
    public static final String TAG = "FrescoOkHttpClient";
    private static OkHttpClient sOkClient;

    public static OkHttpClient getIns() {
        synchronized (FrescoOkHttpClient.class) {
            OkHttpClient okHttpClient = sOkClient;
            if (okHttpClient != null) {
                return okHttpClient;
            }
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            builder.addInterceptor(new OkHttp3CookieInterceptor());
            builder.networkInterceptors().add(new Interceptor() { // from class: com.facebook.net.FrescoOkHttpClient.1
                @Override // okhttp3.Interceptor
                public Response intercept(Interceptor.Chain chain) throws IOException {
                    Request request = chain.request();
                    InetSocketAddress inetSocketAddressSocketAddress = null;
                    try {
                        Connection connection = chain.connection();
                        Route route = connection != null ? connection.route() : null;
                        inetSocketAddressSocketAddress = route != null ? route.socketAddress() : null;
                        if (Logger.debug()) {
                            Logger.d(FrescoOkHttpClient.TAG, "-call- get res -  req: " + request.hashCode() + " conn: " + connection + " route: " + route + " addr: " + inetSocketAddressSocketAddress);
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
                            builderNewBuilder.addHeader("x-snssdk.remoteaddr", inetSocketAddressSocketAddress.getAddress().getHostAddress());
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
            OkHttpClient okHttpClientBuild = builder.build();
            sOkClient = okHttpClientBuild;
            return okHttpClientBuild;
        }
    }
}
