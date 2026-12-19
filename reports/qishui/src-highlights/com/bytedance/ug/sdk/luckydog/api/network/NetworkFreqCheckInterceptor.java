package com.bytedance.ug.sdk.luckydog.api.network;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.HostAppConfig;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class NetworkFreqCheckInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final HandlerThread f93910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Handler f93911c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<String, Long> f93909a = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static long f93912d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f93913e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f93914f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final MutableLiveData<Long> f93915g = new MutableLiveData<>();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final MutableLiveData<Long> f93916h = new MutableLiveData<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final MutableLiveData<Map<String, Long>> f93917i = new MutableLiveData<>();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final ArrayList<String> f93918j = new ArrayList<>();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final MutableLiveData<ArrayList<String>> f93919k = new MutableLiveData<>();

    static /* synthetic */ long d() {
        long j11 = f93912d;
        f93912d = 1 + j11;
        return j11;
    }

    static {
        HandlerThread handlerThread = new HandlerThread("luckydog-network");
        f93910b = handlerThread;
        ThreadMethodProxy.start(handlerThread);
        f93911c = new Handler(handlerThread.getLooper()) { // from class: com.bytedance.ug.sdk.luckydog.api.network.NetworkFreqCheckInterceptor.1

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final Random f93920a = new Random(System.currentTimeMillis());

            @Override // android.os.Handler
            public void handleMessage(@NonNull Message message) {
                int i11 = message.what;
                if (i11 == 101) {
                    StringBuilder sb2 = new StringBuilder();
                    Obj obj = (Obj) message.obj;
                    Long l11 = (Long) NetworkFreqCheckInterceptor.f93909a.get(obj.f93921a);
                    if (l11 != null) {
                        long jLongValue = obj.f93922b - l11.longValue();
                        HostAppConfig.CycleIntercepter cycleIntercepter = obj.f93923c;
                        if (jLongValue < cycleIntercepter.f93969b) {
                            sb2.append(" tooFreq(");
                            sb2.append(jLongValue);
                            sb2.append("<");
                            sb2.append(cycleIntercepter.f93969b);
                            sb2.append(")");
                            if (NetworkFreqCheckInterceptor.f93912d >= cycleIntercepter.f93970c) {
                                sb2.append(" tooMuchReport(");
                                sb2.append(NetworkFreqCheckInterceptor.f93912d);
                                sb2.append(",");
                                sb2.append(cycleIntercepter.f93970c);
                                sb2.append(")");
                                boolean zHasMessages = NetworkFreqCheckInterceptor.f93911c.hasMessages(102);
                                sb2.append(" hasMessages=");
                                sb2.append(zHasMessages);
                                if (!zHasMessages) {
                                    int iNextInt = this.f93920a.nextInt(Math.max(10, cycleIntercepter.f93972e - cycleIntercepter.f93971d)) + Math.max(cycleIntercepter.f93971d, 10);
                                    long millis = TimeUnit.SECONDS.toMillis(iNextInt);
                                    NetworkFreqCheckInterceptor.f93911c.sendEmptyMessageDelayed(102, millis);
                                    sb2.append(" setTimeoutMsgDelay=");
                                    sb2.append(iNextInt);
                                    long unused = NetworkFreqCheckInterceptor.f93914f = millis;
                                }
                            } else {
                                NetworkFreqCheckInterceptor.d();
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("duration", jLongValue);
                                    jSONObject.put("path", obj.f93921a);
                                } catch (JSONException unused2) {
                                }
                                LuckyDogAppLog.a("ug_sdk_luckydog_network_freq_warning", jSONObject);
                                sb2.append(" onAppLogEvent");
                                sb2.append(" reportCount=");
                                sb2.append(NetworkFreqCheckInterceptor.f93912d);
                            }
                        }
                    }
                    NetworkFreqCheckInterceptor.f93909a.put(obj.f93921a, Long.valueOf(obj.f93922b));
                    sb2.append(" lastReqMillis=");
                    sb2.append(l11);
                    sb2.append(", path=");
                    sb2.append(obj.f93921a);
                    a(sb2.toString());
                } else if (i11 == 102) {
                    a("reset reportCount=" + NetworkFreqCheckInterceptor.f93912d);
                    long unused3 = NetworkFreqCheckInterceptor.f93912d = 0L;
                    long unused4 = NetworkFreqCheckInterceptor.f93914f = 0L;
                }
                NetworkFreqCheckInterceptor.i();
            }

            private void a(String str) {
                LuckyDogLogger.a("NetworkFreqCheckInterceptor", str);
                if (NetworkFreqCheckInterceptor.f93913e) {
                    ArrayList<String> arrayList = NetworkFreqCheckInterceptor.f93918j;
                    arrayList.add(str);
                    NetworkFreqCheckInterceptor.f93919k.postValue(arrayList);
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void i() {
        if (f93913e) {
            Long lValueOf = 0L;
            if (f93911c.hasMessages(102)) {
                lValueOf = Long.valueOf(f93914f);
            }
            MutableLiveData<Long> mutableLiveData = f93916h;
            if (!lValueOf.equals(mutableLiveData.getValue())) {
                mutableLiveData.postValue(lValueOf);
            }
            MutableLiveData<Map<String, Long>> mutableLiveData2 = f93917i;
            Map<String, Long> value = mutableLiveData2.getValue();
            Map<String, Long> map = f93909a;
            if (!map.equals(value)) {
                mutableLiveData2.postValue(new HashMap(map));
            }
            MutableLiveData<Long> mutableLiveData3 = f93915g;
            Long value2 = mutableLiveData3.getValue();
            if (value2 == null || f93912d != value2.longValue()) {
                mutableLiveData3.postValue(Long.valueOf(f93912d));
            }
        }
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        if (request == null) {
            return chain.proceed(null);
        }
        HostAppConfig.CycleIntercepter cycleIntercepterH = HostAppConfig.h();
        if (cycleIntercepterH == null || !cycleIntercepterH.f93968a) {
            return chain.proceed(request);
        }
        String path = request.getPath();
        if (InterceptorUtil.a(path)) {
            Obj obj = new Obj(path, SystemClock.elapsedRealtime(), cycleIntercepterH);
            Handler handler = f93911c;
            Message messageObtainMessage = handler.obtainMessage(101);
            messageObtainMessage.obj = obj;
            handler.sendMessage(messageObtainMessage);
        }
        return chain.proceed(request);
    }

    static final class Obj {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f93921a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f93922b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final HostAppConfig.CycleIntercepter f93923c;

        public Obj(String str, long j11, HostAppConfig.CycleIntercepter cycleIntercepter) {
            this.f93921a = str;
            this.f93922b = j11;
            this.f93923c = cycleIntercepter;
        }
    }
}
