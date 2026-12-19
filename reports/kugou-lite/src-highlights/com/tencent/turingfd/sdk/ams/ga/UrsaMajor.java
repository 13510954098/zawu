package com.tencent.turingfd.sdk.ams.ga;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Debug;
import android.provider.Settings;
import android.support.annotation.NonNull;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.kugou.qmethod.pandoraex.monitor.DeviceInfoMonitor;
import com.kugou.qmethod.pandoraex.monitor.ReceiverMonitor;
import com.tencent.vectorlayout.vnutil.constant.VLConstants;
import com.tencentmusic.ad.core.constant.LoginType;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class UrsaMajor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Olive<String> f142763a = new Olive<>();

    public static String a() {
        for (Ccontinue ccontinue : (ArrayList) Hydra.a()) {
            if (ccontinue.f142788a.contains(Persimmon.f142586c)) {
                return ccontinue.f142789b;
            }
        }
        return "";
    }

    public static int b(Context context) {
        Intent intentRegisterReceiver = null;
        try {
            intentRegisterReceiver = ReceiverMonitor.registerReceiver(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Throwable unused) {
        }
        if (intentRegisterReceiver == null) {
            return 0;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        if (intExtra != 2 && intExtra != 5) {
            return 1;
        }
        int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", -1);
        if (intExtra2 == 2) {
            return 3;
        }
        return intExtra2 == 1 ? 2 : 0;
    }

    @NonNull
    public static String c(Context context) {
        String string;
        Olive<String> olive;
        Olive<String> olive2 = f142763a;
        synchronized (olive2) {
            try {
                String strA = olive2.a();
                if (strA != null) {
                    return strA;
                }
                StringBuilder sb2 = new StringBuilder();
                try {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService(LoginType.PHONE);
                    sb2.append(DeviceInfoMonitor.getSimState(telephonyManager));
                    int i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 23) {
                        int phoneCount = telephonyManager.getPhoneCount();
                        sb2.append(",");
                        sb2.append(phoneCount);
                        if (phoneCount > 1 && i11 >= 26) {
                            sb2.append(",");
                            for (int i12 = 0; i12 < phoneCount; i12++) {
                                if (i12 > 0) {
                                    sb2.append(";");
                                }
                                sb2.append(DeviceInfoMonitor.getSimState(telephonyManager, i12));
                            }
                        }
                    }
                    string = sb2.toString();
                    olive = f142763a;
                } catch (Throwable unused) {
                    string = sb2.toString();
                    olive = f142763a;
                }
                olive.a(string, 0L);
                return string;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static int d(Context context) {
        BufferedReader bufferedReader;
        String line;
        if (Build.VERSION.SDK_INT >= 24) {
            return 0;
        }
        File file = new File(Cinterface.a(Cinterface.f142881n0));
        HashMap<String, Ara.Cdo> map = Ara.f142320a;
        try {
            bufferedReader = new BufferedReader(new FileReader(file));
            try {
                line = bufferedReader.readLine();
                Ara.a(bufferedReader);
            } catch (Throwable unused) {
                if (bufferedReader != null) {
                    Ara.a(bufferedReader);
                }
                line = "";
            }
        } catch (Throwable unused2) {
            bufferedReader = null;
        }
        if (TextUtils.isEmpty(line)) {
            return 0;
        }
        if (!"CONFIGURED".equals(line)) {
            if ("DISCONNECTED".equals(line)) {
                return 2;
            }
            return "CONNECTED".equals(line) ? 3 : 0;
        }
        try {
            return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0 ? 1 : 3;
        } catch (Throwable unused3) {
        }
    }

    public static boolean e(Context context) {
        return Settings.Secure.getInt(context.getContentResolver(), "adb_enabled", 0) > 0;
    }

    public static String f(Context context) {
        Map<String, Set<String>> map = Casaba.f142359a;
        ArrayList arrayList = new ArrayList();
        String packageName = context.getPackageName();
        if (!TextUtils.isEmpty(packageName)) {
            String strA = Blackberry.a(context, packageName);
            Ccontinue ccontinue = new Ccontinue();
            ccontinue.f142788a = Persimmon.f142584a + Persimmon.f142585b;
            ccontinue.f142789b = packageName + "_" + strA;
            arrayList.add(ccontinue);
        }
        return arrayList.size() != 0 ? ((Ccontinue) arrayList.get(0)).f142789b : "";
    }

    public static String b() {
        for (Ccontinue ccontinue : (ArrayList) Hydra.a()) {
            if (ccontinue.f142788a.contains(Persimmon.f142587d)) {
                return ccontinue.f142789b;
            }
        }
        return "";
    }

    public static int a(Context context) {
        boolean z11 = false;
        int iA = Ccatch.a(Ccatch.a(0, e(context), 0), Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) > 0, 1);
        try {
            if ((context.getApplicationInfo().flags & 2) > 0) {
                z11 = true;
            }
        } catch (Throwable unused) {
        }
        return Ccatch.a(Ccatch.a(iA, z11, 2), Debug.isDebuggerConnected(), 3);
    }

    @NonNull
    public static String c() {
        Context context;
        StringBuilder sb2 = new StringBuilder();
        try {
            synchronized (Celse.class) {
                context = Celse.f142790a;
            }
            Pyxis pyxisA = Serpens.a(context);
            for (int i11 = 0; i11 < pyxisA.f142635a.a(); i11++) {
                if (sb2.length() > 0) {
                    sb2.append(",");
                }
                Locale localeA = pyxisA.f142635a.a(i11);
                if (localeA != null) {
                    sb2.append(localeA.getLanguage());
                    sb2.append(VLConstants.PROPERTY_KEY_DATA_DIVIDER);
                    sb2.append(localeA.getCountry());
                }
            }
        } catch (Throwable unused) {
        }
        return sb2.toString();
    }
}
