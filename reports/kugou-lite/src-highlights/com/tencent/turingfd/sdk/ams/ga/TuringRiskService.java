package com.tencent.turingfd.sdk.ams.ga;

import android.app.Activity;
import android.content.Context;
import android.location.LocationListener;
import android.os.Looper;
import android.util.Log;
import android.view.Window;
import dualsim.common.DualErrCode;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class TuringRiskService {

    /* JADX INFO: renamed from: com.tencent.turingfd.sdk.ams.ga.TuringRiskService$do, reason: invalid class name */
    public class Cdo implements RiskDetectResp {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Date f142736a;

        public Cdo(Date date) {
            this.f142736a = date;
        }

        @Override // com.tencent.turingfd.sdk.ams.ga.RiskDetectResp
        public String getDeviceToken() {
            return this.f142736a.f142414b;
        }

        @Override // com.tencent.turingfd.sdk.ams.ga.RiskDetectResp
        public long getErrorCode() {
            return this.f142736a.f142413a;
        }

        @Override // com.tencent.turingfd.sdk.ams.ga.RiskDetectResp
        public long getStagePackTimeMillis() {
            this.f142736a.getClass();
            return 0L;
        }

        @Override // com.tencent.turingfd.sdk.ams.ga.RiskDetectResp
        public long getStageReqTimeMillis() {
            this.f142736a.getClass();
            return 0L;
        }

        @Override // com.tencent.turingfd.sdk.ams.ga.RiskDetectResp
        public boolean isDowngrade() {
            this.f142736a.getClass();
            return false;
        }
    }

    public static LocationListener getLocationListener() {
        return Solar.f142671c.b();
    }

    public static RiskDetectResp reqRiskDetectV2(Context context) {
        return reqRiskDetectV2(context, true, null);
    }

    public static boolean screenProtect(Activity activity) {
        try {
            activity.getWindow().addFlags(8192);
            return true;
        } catch (Throwable th2) {
            Log.e("", "screenProtect fail", th2);
            return false;
        }
    }

    public static boolean screenUnProtect(Activity activity) {
        try {
            activity.getWindow().clearFlags(8192);
            return true;
        } catch (Throwable th2) {
            Log.e("", "screenUnProtect fail", th2);
            return false;
        }
    }

    public static void setRemoteControlProtectionEnabled(boolean z11) {
        Bootes.f142345b.set(z11);
        Bootes.f142347d.set(z11);
    }

    public static boolean setScreenProtectionEnabled(boolean z11) {
        Window window;
        Grapefruit.f142461b.set(z11);
        WeakReference<Window> weakReference = Grapefruit.f142462c;
        if (weakReference == null || (window = weakReference.get()) == null) {
            return true;
        }
        return z11 ? Grapefruit.b(window) : Grapefruit.a(window);
    }

    public static void setScreenViewingProtectionEnabled(boolean z11) {
        if (z11) {
            AtomicInteger atomicInteger = Bootes.f142344a;
            synchronized (atomicInteger) {
                atomicInteger.get();
                atomicInteger.set(-1);
            }
        } else {
            AtomicInteger atomicInteger2 = Bootes.f142344a;
            synchronized (atomicInteger2) {
                atomicInteger2.get();
                atomicInteger2.set(0);
            }
        }
        Bootes.f142346c.set(z11);
    }

    public static RiskDetectResp reqRiskDetectV2(Context context, boolean z11) {
        return reqRiskDetectV2(context, z11, null);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Multi-variable type inference failed */
    public static RiskDetectResp reqRiskDetectV2(Context context, boolean z11, Map<Integer, String> map) {
        Date date;
        Pear pear;
        int iA = Sugarcane.a();
        if (iA != 0) {
            Log.i("TuringDebug", "init error : " + iA);
            date = new Date(iA);
        } else {
            String str = Cumquat.f142406a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                date = new Date(DualErrCode.ORDER_ERROR_SYN_IN_MAIN_THREAD);
            } else {
                Date dateA = Cumquat.a(context);
                boolean z12 = z11;
                if (dateA != null) {
                    z12 = z11;
                    if ((dateA.f142417e & 1) != 0) {
                        z12 = 1;
                    }
                }
                if (map != null && !map.isEmpty()) {
                    z12 = ((z12 ? 1 : 0) & (-2)) | 2;
                }
                boolean z13 = (z12 & 1) != 0;
                boolean z14 = (z12 & 2) == 0;
                if (z13 && dateA != null) {
                    if (Arbutus.b(context) && Math.abs(System.currentTimeMillis() - dateA.f142415c) >= dateA.f142416d) {
                        new Cumquat.Cdo(null, true).a();
                    }
                } else if (Arbutus.b(context)) {
                    FutureTask<Date> futureTaskA = new Cumquat.Cdo(map, false).a();
                    try {
                        synchronized (Pear.class) {
                            pear = Pear.I;
                        }
                        date = futureTaskA.get(pear.f142574x, TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        if (!z14 || dateA == null) {
                            date = new Date(-10004);
                        } else {
                            date = dateA;
                        }
                    } catch (Exception unused2) {
                        if (!z14 || dateA == null) {
                            date = new Date(-10015);
                        } else {
                            date = dateA;
                        }
                    }
                } else if (!z14 || dateA == null) {
                    date = new Date(DualErrCode.ORDER_DATA_USAGE_REQUIRED);
                }
                date = dateA;
            }
        }
        return new Cdo(date);
    }
}
