package com.tencent.turingfd.sdk.ams.ga;

import android.content.Context;
import dualsim.common.DualErrCode;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class TuringIDService {

    /* JADX INFO: renamed from: com.tencent.turingfd.sdk.ams.ga.TuringIDService$do, reason: invalid class name */
    public class Cdo implements Cygnus {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ITuringDIDCallback f142735a;

        public Cdo(ITuringDIDCallback iTuringDIDCallback) {
            this.f142735a = iTuringDIDCallback;
        }
    }

    public static ITuringDID getTuringDID(Context context) {
        int iA = Sugarcane.a();
        return new Seedless(iA != 0 ? Pineapple.a(iA) : Pomelo.f142621l.a(context, true, 1));
    }

    public static void getTuringDIDAsync(Context context, ITuringDIDCallback iTuringDIDCallback) {
        if (iTuringDIDCallback == null) {
            return;
        }
        Cdo cdo = new Cdo(iTuringDIDCallback);
        AtomicBoolean atomicBoolean = Sugarcane.f142687b;
        if (context.getApplicationContext() == null) {
            iTuringDIDCallback.onResult(new Seedless(Pineapple.a(-10016)));
            return;
        }
        int iA = Sugarcane.a();
        if (iA != 0) {
            iTuringDIDCallback.onResult(new Seedless(Pineapple.a(iA)));
        }
        new Strawberry(cdo, context).start();
    }

    public static ITuringDID getTuringDIDCached(Context context) {
        Pineapple pineappleA;
        int iA = Sugarcane.a();
        if (iA != 0) {
            pineappleA = Pineapple.a(iA);
        } else {
            Pomelo pomelo = Pomelo.f142621l;
            pineappleA = pomelo.a(context);
            if (pomelo.f142624a == null) {
                pineappleA = Pineapple.a(-10002);
            } else {
                int iA2 = pomelo.a(pineappleA);
                if (iA2 != 1) {
                    if (iA2 == 2) {
                        pomelo.a();
                        pineappleA = Pineapple.a(DualErrCode.ORDER_ERROR_NOT_UNICOM);
                    } else if (iA2 == 3) {
                        pomelo.a();
                    }
                }
            }
        }
        return new Seedless(pineappleA);
    }
}
