package com.bytedance.ug.sdk.luckydog.api.network;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.bytedance.badger.collect.impl.constants.Constants;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.LuckyDogLocalStorage;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.time.TimeMonitor;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class LuckyDogTimeInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        if (request == null) {
            return chain.proceed(null);
        }
        if (InterceptorUtil.a(request.getPath())) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Request requestBuild = request.newBuilder().headers(a(request)).build();
            SsResponse ssResponseProceed = chain.proceed(requestBuild);
            b(requestBuild, ssResponseProceed, jElapsedRealtime);
            return ssResponseProceed;
        }
        return chain.proceed(request);
    }

    private List<Header> a(Request request) {
        ArrayList arrayList = new ArrayList();
        if (request.getHeaders() != null) {
            arrayList.addAll(request.getHeaders());
        }
        arrayList.add(new Header("X-Bdn-Client-Timestamp", String.valueOf(System.currentTimeMillis())));
        return arrayList;
    }

    private void b(Request request, @NonNull SsResponse ssResponse, long j11) {
        try {
            List<Header> listHeaders = ssResponse.headers();
            if (listHeaders == null) {
                return;
            }
            String value = null;
            long j12 = 0;
            for (Header header : listHeaders) {
                if (header != null) {
                    if ("X-Bdn-Timestamp".equalsIgnoreCase(header.getName())) {
                        j12 = Long.parseLong(header.getValue());
                    } else if ("X-Bdn-Env".equalsIgnoreCase(header.getName())) {
                        LuckyDogLocalStorage.l(header.getValue());
                    } else if (Constants.Keys.KEY_X_TT_LOGID.equalsIgnoreCase(header.getName())) {
                        value = header.getValue();
                    }
                }
            }
            if (j12 != 0) {
                TimeManager.h().l(j12, j11);
            } else {
                TimeMonitor.b(request.getUrl(), LuckyDogLocalStorage.c(), value);
            }
        } catch (Throwable th2) {
            if (LuckyDogLogger.b()) {
                LuckyDogLogger.d("LuckyDogTimeInterceptor", "time manager:" + th2.getLocalizedMessage());
            }
        }
    }
}
