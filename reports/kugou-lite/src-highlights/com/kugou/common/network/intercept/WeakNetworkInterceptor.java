package com.kugou.common.network.intercept;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.kugou.common.network.netgate.AckManager;
import com.kugou.common.network.networkutils.NetLog;
import com.kugou.shortvideo.media.player.codec.MediaDecoder;
import java.io.IOException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.Interceptor;
import okhttp3.KGOKHttpClientExt;
import okhttp3.Request;
import okhttp3.Response;
import org.apache.http.conn.ConnectTimeoutException;

/* JADX INFO: loaded from: classes10.dex */
public class WeakNetworkInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f101272b = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static WeakNetStateCallback f101275e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final FixedSizeQueue<b> f101273c = new FixedSizeQueue<>(200);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final AtomicBoolean f101274d = new AtomicBoolean(true);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final CopyOnWriteArrayList<String> f101276f = new CopyOnWriteArrayList<String>() { // from class: com.kugou.common.network.intercept.WeakNetworkInterceptor.1
        {
            add("127.0.0.1");
        }
    };

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Handler f101277g = new a(AckManager.f().j());

    private static class FixedSizeQueue<E> extends LinkedBlockingQueue<E> {
        private final int maxSize;

        public FixedSizeQueue(int i11) {
            super(i11);
            this.maxSize = i11;
        }

        @Override // java.util.AbstractQueue, java.util.AbstractCollection, java.util.Collection, java.util.Queue, java.util.concurrent.BlockingQueue
        public synchronized boolean add(E e11) {
            try {
                if (size() >= this.maxSize) {
                    poll();
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return super.add(e11);
        }

        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.concurrent.BlockingQueue
        public synchronized void put(E e11) {
            if (size() >= this.maxSize) {
                poll();
            }
            try {
                super.put(e11);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public interface WeakNetStateCallback {
        void a(int i11, boolean z11);
    }

    static class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        private int a(int i11, int i12) {
            if (i11 >= 1) {
                return i11 >= i12 / 2 ? 4 : 3;
            }
            return i11 == 0 ? 1 : 2;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                return;
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long jC = Long.MIN_VALUE;
            b bVar = null;
            int i11 = 0;
            int i12 = 0;
            for (b bVar2 : WeakNetworkInterceptor.f101273c) {
                if (!bVar2.d()) {
                    if (bVar2.c() > jC) {
                        jC = bVar2.c();
                        bVar = bVar2;
                    }
                    long jC2 = jElapsedRealtime - bVar2.c();
                    if (jC2 < 10000 && jC2 >= 2000) {
                        i11++;
                        if (bVar2.b() > 2000) {
                            i12++;
                        }
                    }
                }
            }
            if (bVar != null && bVar.f101280c && bVar.b() < 2000) {
                WeakNetworkInterceptor.f101273c.clear();
                if (NetLog.g()) {
                    Log.d("zlx_net", "weakCheck last request is OK, clear all record");
                }
                i11 = 0;
                i12 = 0;
            }
            if (NetLog.g()) {
                Log.d("zlx_net", "weakCheck checkReqNum size: " + i11 + " weakReqNum: " + i12);
            }
            int iA = a(i12, i11);
            if (WeakNetworkInterceptor.f101275e != null) {
                WeakNetworkInterceptor.f101275e.a(iA, iA >= 3);
            }
            KGOKHttpClientExt.isWeakNetState = iA >= 3;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f101280c = false;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f101278a = SystemClock.elapsedRealtime();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f101279b = MediaDecoder.PTS_EOS;

        public void a() {
            this.f101279b = SystemClock.elapsedRealtime() - this.f101278a;
        }

        public long b() {
            long j11 = this.f101279b;
            return j11 == MediaDecoder.PTS_EOS ? SystemClock.elapsedRealtime() - this.f101278a : j11;
        }

        public long c() {
            return this.f101278a;
        }

        public boolean d() {
            return this.f101279b < 5;
        }

        public void e() {
            this.f101279b = 9223372036854775806L;
        }

        public void f() {
            this.f101280c = true;
        }

        public String toString() {
            return "TrackedRequest{ NowToStartTime=" + (SystemClock.elapsedRealtime() - this.f101278a) + " reqDone: " + this.f101280c + " duration: " + b();
        }
    }

    public WeakNetworkInterceptor() {
        Context context;
        com.kugou.common.network.b bVarD = AckManager.d();
        if (bVarD == null || (context = bVarD.getContext()) == null) {
            return;
        }
        KGOKHttpClientExt.appContext = context.getApplicationContext();
    }

    private void a() {
        AtomicBoolean atomicBoolean = f101274d;
        if (atomicBoolean.getAndSet(false)) {
            Handler handler = f101277g;
            if (!handler.hasMessages(1)) {
                if (NetLog.g()) {
                    Log.d("zlx_net", "weakCheck start check SEND.... ");
                }
                handler.sendEmptyMessageDelayed(1, 2000L);
            }
            atomicBoolean.set(true);
        }
    }

    public static void b(WeakNetStateCallback weakNetStateCallback) {
        f101275e = weakNetStateCallback;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        if (!f101272b) {
            return chain.proceed(request);
        }
        String string = request.url().toString();
        if (TextUtils.isEmpty(string)) {
            return chain.proceed(request);
        }
        Iterator<String> it = f101276f.iterator();
        while (it.hasNext()) {
            if (string.contains(it.next())) {
                return chain.proceed(request);
            }
        }
        b bVar = new b();
        f101273c.add(bVar);
        try {
            try {
                if (NetLog.g()) {
                    Log.d("zlx_net", "start----> " + string);
                }
                a();
                Response responseProceed = chain.proceed(request);
                bVar.a();
                bVar.f();
                a();
                return responseProceed;
            } catch (Throwable th2) {
                a();
                throw th2;
            }
        } catch (SocketException e11) {
            e = e11;
            bVar.e();
            throw e;
        } catch (SocketTimeoutException e12) {
            e = e12;
            bVar.e();
            throw e;
        } catch (UnknownHostException e13) {
            e = e13;
            bVar.e();
            throw e;
        } catch (ConnectTimeoutException e14) {
            e = e14;
            bVar.e();
            throw e;
        }
    }
}
