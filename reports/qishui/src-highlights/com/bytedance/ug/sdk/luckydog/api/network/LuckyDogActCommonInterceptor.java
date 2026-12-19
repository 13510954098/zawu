package com.bytedance.ug.sdk.luckydog.api.network;

import android.text.TextUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.util.LuckyDogEventHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class LuckyDogActCommonInterceptor implements Interceptor {
    private static final String KEY_ACTIVITY_INFOS = "activity_infos";
    private static final String KEY_IS_APP_LOGIN = "is_app_login";
    private static final String KEY_LUCKY_DYNAMIC_SETTINGS_VERSION = "luckydog_dynamic_settings_version";
    private static final String KEY_LUCKY_STATIC_SETTINGS_VERSION = "luckydog_static_settings_version";
    private static final String KEY_SETTING_LUCKYDOG_INTERCEPT_HEADER_PROBE = "luckydog_intercept_header_probe";
    private static final String KEY_SETTING_PATH_PREFIX_LIST = "path_prefix_list";
    private static final String TAG = "LuckyDogActCommonInterceptor";
    private static CopyOnWriteArrayList<String> paths = new CopyOnWriteArrayList<>();

    static void updateSetting(JSONObject jSONObject) {
        LuckyDogLogger.f(TAG, "updateSetting invoke");
        try {
            JSONArray jSONArray = jSONObject.optJSONObject("sdk_key_LuckyDog").getJSONObject(KEY_SETTING_LUCKYDOG_INTERCEPT_HEADER_PROBE).getJSONArray(KEY_SETTING_PATH_PREFIX_LIST);
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                Object obj = jSONArray.get(i11);
                if (obj instanceof String) {
                    arrayList.add((String) obj);
                }
            }
            setPaths(arrayList);
        } catch (Exception e11) {
            LuckyDogLogger.f(TAG, "updateSetting error:" + e11.getLocalizedMessage());
        }
    }

    private static void setPaths(List<String> list) {
        paths.clear();
        paths.addAll(list);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        if (request == null) {
            return chain.proceed(null);
        }
        String path = request.getPath();
        if (!checkIsPathInWhiteList(path)) {
            return chain.proceed(request);
        }
        SsResponse ssResponseProceed = chain.proceed(request);
        parseActCommonInHeader(path, ssResponseProceed);
        return ssResponseProceed;
    }

    private void parseActCommonInHeader(String str, SsResponse ssResponse) {
        JSONObject jSONObject;
        try {
            List<Header> listHeaders = ssResponse.headers();
            String value = "";
            long j11 = -1;
            long j12 = -1;
            String value2 = "";
            for (int i11 = 0; i11 < listHeaders.size(); i11++) {
                Header header = listHeaders.get(i11);
                if (KEY_LUCKY_STATIC_SETTINGS_VERSION.equals(header.getName())) {
                    j11 = Integer.parseInt(header.getValue());
                } else if (KEY_LUCKY_DYNAMIC_SETTINGS_VERSION.equals(header.getName())) {
                    j12 = Integer.parseInt(header.getValue());
                } else if ("luckydog_base".equals(header.getName())) {
                    value = header.getValue();
                } else if ("luckydog_data".equals(header.getName())) {
                    value2 = header.getValue();
                }
            }
            parseSettingsVersion(j11, j12, str);
            String strH = TokenUnionHelper.i().h();
            if (TextUtils.isEmpty(strH)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(strH);
            }
            jSONObject.put("act_base", value);
            jSONObject.put("act_data", value2);
            if (LuckyDogApiConfigManager.A.V()) {
                LuckyDogLogger.f(TAG, "parseActCommonInHeader, jsonObject=" + jSONObject.toString());
            }
            TokenUnionHelper.i().k(jSONObject);
        } catch (Exception e11) {
            LuckyDogLogger.f(TAG, e11.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005a  */
    private boolean parseSettingsVersion(long j11, long j12, String str) {
        boolean z11;
        long jH = NetworkManager.e().h();
        long jC = NetworkManager.e().c();
        if (jH >= j11 || "/luckycat/activity/settings/get_static_settings/".equals(str)) {
            z11 = false;
        } else {
            LuckyDogLogger.f(TAG, "handleSettingsVersion() 触发static 静态settings探针，localStaticVersion = " + jH + ", staticVersion = " + j11);
            ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.b(ILuckyDogSettingsService.class);
            if (iLuckyDogSettingsService != null) {
                iLuckyDogSettingsService.updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel.STATIC, "needle");
                LuckyDogEventHelper.x(0, str, jH, j11);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        if (jC < j12 && !"/luckycat/activity/settings/get_dynamic_settings/".equals(str)) {
            LuckyDogLogger.f(TAG, "handleSettingsVersion() 触发dynamic 动态settings探针，localDynamicVersion = " + jC + ", dynamicVersion = " + j12);
            ILuckyDogSettingsService iLuckyDogSettingsService2 = (ILuckyDogSettingsService) ABServiceManager.b(ILuckyDogSettingsService.class);
            if (iLuckyDogSettingsService2 != null) {
                iLuckyDogSettingsService2.updateSettingIfNeededFromScene(ILuckyDogCommonSettingsService.Channel.DYNAMIC, "needle");
                LuckyDogEventHelper.x(1, str, jC, j12);
                return true;
            }
        }
        return z11;
    }

    private static boolean checkIsPathInWhiteList(String str) {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = paths;
        if (copyOnWriteArrayList != null) {
            boolean zContains = copyOnWriteArrayList.contains(str);
            if (zContains) {
                LuckyDogLogger.f(TAG, "checkIsPathInWhiteList called, path is " + str + " , result is " + zContains);
            }
            return zContains;
        }
        LuckyDogLogger.f(TAG, "checkIsPathInWhiteList called, path is " + str + " , result is  false");
        return false;
    }
}
