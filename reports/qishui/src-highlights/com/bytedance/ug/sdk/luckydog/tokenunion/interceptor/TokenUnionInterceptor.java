package com.bytedance.ug.sdk.luckydog.tokenunion.interceptor;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.android.jsonopt.JsonOptUtil;
import com.bytedance.knot.base.Context;
import com.bytedance.knot.base.annotation.ExcludeScope;
import com.bytedance.knot.base.annotation.MatchScope;
import com.bytedance.knot.base.annotation.Proxy;
import com.bytedance.knot.base.annotation.ProxyType;
import com.bytedance.knot.base.annotation.Scope;
import com.bytedance.platform.godzilla.bytecode.opt.instrument.StringHelper;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ug.sdk.luckydog.tokenunion.helper.TokenUnionHelper;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionConfigManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.manager.TokenUnionManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.model.TokenUnionConfig;
import com.bytedance.ug.sdk.luckydog.tokenunion.network.CommonResp;
import com.bytedance.ug.sdk.luckydog.tokenunion.network.NetworkManager;
import com.bytedance.ug.sdk.luckydog.tokenunion.network.NetworkUtil;
import com.bytedance.ug.sdk.luckydog.tokenunion.utils.TokenUnionLogger;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class TokenUnionInterceptor implements Interceptor {
    private static final String KEY_ACT_COMMON = "act_common";
    private static final String KEY_DURATION = "duration";
    private static final String KEY_LUCKYDOG_ACT_COMMON_PARSE_DURATION = "luckydog_act_common_parse_duration";
    private static final String KEY_LUCKYDOG_ACT_COMMON_PARSE_RESULT = "luckydog_act_common_parse_result";
    private static final String KEY_PARSE_TYPE = "parse_type";
    private static final String KEY_RESULT = "result";
    private static final String KEY_STR_LENGTH = "str_length";
    private static final String PERMANENT_ACTIVITY_ID = "90000";
    private static final String TAG = "TokenUnionInterceptor";

    @MatchScope(type = Scope.ALL)
    @ExcludeScope({"com.bytedance.platform.godzilla.bytecode.opt.instrument.StringHelper"})
    @Proxy(type = ProxyType.NEW, value = "java.lang.String")
    public static String java_lang_String__com_bytedance_platform_godzilla_bytecode_opt_aop_StringAop_newString_new_knot(Context context, byte[] bArr) {
        return StringHelper.c(bArr);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public SsResponse intercept(Interceptor.Chain chain) throws Exception {
        Request request = chain.request();
        if (request == null) {
            return chain.proceed(request);
        }
        if (!TokenUnionConfigManager.l().t()) {
            return chain.proceed(request);
        }
        if (!NetworkUtil.a(request)) {
            return chain.proceed(request);
        }
        String strB = NetworkManager.b(request.getUrl());
        TokenUnionLogger.c(TAG, "intercept() called； 拦截成功；添加公参后url = " + strB);
        Request requestBuild = request.newBuilder().url(strB).build();
        SsResponse ssResponseProceed = chain.proceed(requestBuild);
        String strJava_lang_String__com_bytedance_platform_godzilla_bytecode_opt_aop_StringAop_newString_new_knot = "";
        if (ssResponseProceed != null && ssResponseProceed.raw() != null && ssResponseProceed.isSuccessful()) {
            try {
                TypedInput body = ssResponseProceed.raw().getBody();
                if (body instanceof TypedByteArray) {
                    TypedByteArray typedByteArray = (TypedByteArray) body;
                    if (typedByteArray != null) {
                        strJava_lang_String__com_bytedance_platform_godzilla_bytecode_opt_aop_StringAop_newString_new_knot = java_lang_String__com_bytedance_platform_godzilla_bytecode_opt_aop_StringAop_newString_new_knot(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/tokenunion/interceptor/TokenUnionInterceptor", "intercept", "", TAG), typedByteArray.getBytes());
                    }
                } else {
                    TokenUnionLogger.b(TAG, "intercept() 不是TypedByteArray类型，没发解析 name = " + body.getClass().getName() + " url = " + requestBuild.getPath());
                }
            } catch (Throwable th2) {
                TokenUnionLogger.b(TAG, "intercept() body转化成string异常了: body类型为：" + ssResponseProceed.body().getClass().getName() + " url = " + requestBuild.getPath() + ", e: " + th2.getLocalizedMessage());
            }
        }
        handleResponse(strJava_lang_String__com_bytedance_platform_godzilla_bytecode_opt_aop_StringAop_newString_new_knot);
        return ssResponseProceed;
    }

    private synchronized void handleResponse(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TokenUnionConfigManager.l().s() || str.contains(KEY_ACT_COMMON)) {
            JSONObject actCommonFromResponse = getActCommonFromResponse(str);
            if (actCommonFromResponse == null) {
                return;
            }
            TokenUnionHelper.i().k(actCommonFromResponse);
        }
    }

    private JSONObject getActCommonFromResponse(String str) {
        JSONObject actCommonFromResponseByJSONObject;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_typeG = TokenUnionConfigManager.l().g();
        if (act_common_parse_typeG == null) {
            act_common_parse_typeG = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i11 = AnonymousClass1.$SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE[act_common_parse_typeG.ordinal()];
        if (i11 == 1) {
            actCommonFromResponseByJSONObject = getActCommonFromResponseByJSONObject(str);
            reportActCommonParseTypeDuration(act_common_parse_typeG, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (i11 == 2) {
            actCommonFromResponseByJSONObject = getActCommonFromResponseByGson(str);
            reportActCommonParseTypeDuration(act_common_parse_typeG, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
            checkParseResult(act_common_parse_typeG, str, actCommonFromResponseByJSONObject);
        } else if (i11 == 3) {
            actCommonFromResponseByJSONObject = getActCommonFromResponseByJsonUtils(str);
            reportActCommonParseTypeDuration(act_common_parse_typeG, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
        } else {
            TokenUnionLogger.c(TAG, "fallback to default type");
            actCommonFromResponseByJSONObject = getActCommonFromResponseByJSONObject(str);
            reportActCommonParseTypeDuration(act_common_parse_typeG, str.length(), System.currentTimeMillis() - jCurrentTimeMillis);
        }
        if (TokenUnionConfigManager.l().r()) {
            TokenUnionLogger.c(TAG, "type : " + act_common_parse_typeG.getTypeStr() + "  result : " + actCommonFromResponseByJSONObject);
        }
        return actCommonFromResponseByJSONObject;
    }

    /* JADX INFO: renamed from: com.bytedance.ug.sdk.luckydog.tokenunion.interceptor.TokenUnionInterceptor$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE;

        static {
            int[] iArr = new int[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.values().length];
            $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE = iArr;
            try {
                iArr[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.GSON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$bytedance$ug$sdk$luckydog$tokenunion$model$TokenUnionConfig$ACT_COMMON_PARSE_TYPE[TokenUnionConfig.ACT_COMMON_PARSE_TYPE.GET_JSON_FROM_STR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private JSONObject getActCommonFromResponseByJSONObject(String str) {
        try {
            return new JSONObject(str).optJSONObject(KEY_ACT_COMMON);
        } catch (Exception e11) {
            TokenUnionLogger.c(TAG, e11.getLocalizedMessage());
            return null;
        }
    }

    private JSONObject getActCommonFromResponseByGson(String str) {
        try {
            TokenUnionLogger.c(TAG, "getActCommonFromResponseByGson");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            Gson gson = new Gson();
            Response response = (Response) gson.fromJson(str, Response.class);
            if (response == null) {
                TokenUnionLogger.c(TAG, "response is null");
                return null;
            }
            CommonResp commonResp = response.actCommon;
            if (commonResp == null) {
                TokenUnionLogger.c(TAG, "response is not null, act common is null");
                return null;
            }
            return new JSONObject(gson.toJson(commonResp));
        } catch (Throwable th2) {
            TokenUnionLogger.c(TAG, Log.getStackTraceString(th2));
            return null;
        }
    }

    private JSONObject getActCommonFromResponseByJsonUtils(String str) {
        try {
            TokenUnionLogger.c(TAG, "getActCommonFromResponseByJsonUtils");
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            String strA = JsonOptUtil.a(KEY_ACT_COMMON, str);
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            return new JSONObject(strA);
        } catch (Throwable th2) {
            TokenUnionLogger.c(TAG, Log.getStackTraceString(th2));
            return null;
        }
    }

    private void checkParseResult(TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type, String str, JSONObject jSONObject) {
        TokenUnionLogger.c(TAG, "checkParseResult");
        if (!TokenUnionManager.j().r()) {
            TokenUnionLogger.c(TAG, "feed load not finish");
            return;
        }
        if (act_common_parse_type == null || str == null) {
            TokenUnionLogger.c(TAG, "type is null or response is null");
            return;
        }
        if (act_common_parse_type == TokenUnionConfig.ACT_COMMON_PARSE_TYPE.DEFAULT) {
            TokenUnionLogger.c(TAG, "type is default");
            return;
        }
        try {
            reportCheckParseResult(act_common_parse_type, compareJSONObject(jSONObject, getActCommonFromResponseByJSONObject(str)));
        } catch (Throwable th2) {
            TokenUnionLogger.c(TAG, Log.getStackTraceString(th2));
        }
    }

    private boolean compareJSONObject(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null && jSONObject2 == null) {
            return true;
        }
        if (jSONObject == null && jSONObject2 != null) {
            return false;
        }
        if (jSONObject != null && jSONObject2 == null) {
            return false;
        }
        if (TokenUnionConfigManager.l().r()) {
            TokenUnionLogger.c(TAG, "object1 : " + jSONObject);
            TokenUnionLogger.c(TAG, "object2 : " + jSONObject2);
        }
        try {
            Gson gson = new Gson();
            return compareCommonResp((CommonResp) gson.fromJson(jSONObject.toString(), CommonResp.class), (CommonResp) gson.fromJson(jSONObject2.toString(), CommonResp.class));
        } catch (Throwable th2) {
            TokenUnionLogger.c(TAG, Log.getStackTraceString(th2));
            return false;
        }
    }

    private boolean compareCommonResp(CommonResp commonResp, CommonResp commonResp2) {
        if (commonResp == null && commonResp2 == null) {
            return true;
        }
        if (commonResp == null && commonResp2 != null) {
            return false;
        }
        if ((commonResp != null && commonResp2 == null) || !TextUtils.equals(commonResp.f95962a, commonResp2.f95962a) || !TextUtils.equals(commonResp.f95963b, commonResp2.f95963b) || commonResp.f95965d != commonResp2.f95965d) {
            return false;
        }
        CommonResp.ActivityInfo activityInfoFindActivityInfo = findActivityInfo(commonResp.f95964c, PERMANENT_ACTIVITY_ID);
        CommonResp.ActivityInfo activityInfoFindActivityInfo2 = findActivityInfo(commonResp2.f95964c, PERMANENT_ACTIVITY_ID);
        if (activityInfoFindActivityInfo == null) {
            return activityInfoFindActivityInfo2 == null;
        }
        return activityInfoFindActivityInfo.equals(activityInfoFindActivityInfo2);
    }

    private CommonResp.ActivityInfo findActivityInfo(List<CommonResp.ActivityInfo> list, String str) {
        if (list != null && !TextUtils.isEmpty(str)) {
            for (CommonResp.ActivityInfo activityInfo : list) {
                if (activityInfo != null && str.equals(activityInfo.f95966a)) {
                    return activityInfo;
                }
            }
        }
        return null;
    }

    private void reportActCommonParseTypeDuration(TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type, long j11, long j12) {
        if (!TokenUnionManager.j().r()) {
            TokenUnionLogger.c(TAG, "feed load not finish");
            return;
        }
        if (act_common_parse_type == null || j11 < 0 || j12 < 0) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(KEY_PARSE_TYPE, act_common_parse_type.getTypeStr());
            jSONObject.put(KEY_STR_LENGTH, j11);
            jSONObject.put("duration", j12);
            TokenUnionConfigManager.l().v(KEY_LUCKYDOG_ACT_COMMON_PARSE_DURATION, jSONObject);
        } catch (Throwable th2) {
            TokenUnionLogger.c(TAG, Log.getStackTraceString(th2));
        }
    }

    private void reportCheckParseResult(TokenUnionConfig.ACT_COMMON_PARSE_TYPE act_common_parse_type, boolean z11) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(KEY_PARSE_TYPE, act_common_parse_type.getTypeStr());
            jSONObject.put("result", z11);
            TokenUnionConfigManager.l().v(KEY_LUCKYDOG_ACT_COMMON_PARSE_RESULT, jSONObject);
        } catch (Throwable th2) {
            TokenUnionLogger.c(TAG, Log.getStackTraceString(th2));
        }
    }

    static class Response {

        @SerializedName(TokenUnionInterceptor.KEY_ACT_COMMON)
        CommonResp actCommon;

        Response() {
        }

        public String toString() {
            return "Response{actCommon=" + this.actCommon + '}';
        }
    }
}
