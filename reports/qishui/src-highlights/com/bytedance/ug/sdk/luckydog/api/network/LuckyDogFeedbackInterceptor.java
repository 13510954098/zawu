package com.bytedance.ug.sdk.luckydog.api.network;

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
import com.bytedance.retrofit2.mime.TypedOutput;
import com.bytedance.ug.sdk.luckydog.api.ILuckyDogSDKApi;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.DependManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogSDKApiManager;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.nio.charset.Charset;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.zip.GZIPInputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0015\u0010\u0016J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\u000b\u001a\u00020\u00022\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0002J\u0018\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010\u0013¨\u0006\u0019"}, d2 = {"Lcom/bytedance/ug/sdk/luckydog/api/network/LuckyDogFeedbackInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "", "c", "Lcom/bytedance/retrofit2/client/Request;", "request", "", JvmAnnotationNames.SERIALIZED_IR_BYTES_FIELD_NAME, "Lcom/bytedance/retrofit2/SsResponse;", "", "resp", "e", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "chain", "intercept", "Lorg/json/JSONObject;", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "Lorg/json/JSONObject;", "body", "Ljava/lang/String;", "token", "<init>", "()V", "d", "Companion", "luckydog-api_release"}, k = 1, mv = {1, 4, 0})
public final class LuckyDogFeedbackInterceptor implements Interceptor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static CopyOnWriteArrayList<String> f93898c;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private JSONObject body;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private String token;

    @MatchScope(type = Scope.ALL)
    @ExcludeScope({"com.bytedance.platform.godzilla.bytecode.opt.instrument.StringHelper"})
    @Proxy(type = ProxyType.NEW, value = "java.lang.String")
    public static String d(Context context, byte[] bArr, Charset charset) {
        return StringHelper.h(bArr, charset);
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u001e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\u000e"}, d2 = {"Lcom/bytedance/ug/sdk/luckydog/api/network/LuckyDogFeedbackInterceptor$Companion;", "", "Lorg/json/JSONObject;", "appSettings", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "", "TAG", "Ljava/lang/String;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "pathList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "<init>", "()V", "luckydog-api_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void a(@Nullable JSONObject appSettings) {
            if (appSettings != null) {
                LuckyDogLogger.f("LuckyDogFeedbackInterceptor", "updateSettings onCall");
                JSONObject jSONObjectOptJSONObject = appSettings.optJSONObject("sdk_key_LuckyDog");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("complete_feedback_path_config");
                if (jSONArrayOptJSONArray != null) {
                    try {
                        LuckyDogFeedbackInterceptor.f93898c = (CopyOnWriteArrayList) new Gson().fromJson(jSONArrayOptJSONArray.toString(), new TypeToken<CopyOnWriteArrayList<String>>() { // from class: com.bytedance.ug.sdk.luckydog.api.network.LuckyDogFeedbackInterceptor$Companion$updateSettings$1
                        }.getType());
                    } catch (Throwable th2) {
                        LuckyDogLogger.e("LuckyDogFeedbackInterceptor", ExtsKt.a("updateSettings", th2.getLocalizedMessage()), th2);
                    }
                }
            }
        }
    }

    private final boolean c() {
        int iL = LuckyDogApiConfigManager.A.l();
        return iL == 1128 || iL == 8663 || iL == 2329;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @Nullable
    public SsResponse<?> intercept(@Nullable Interceptor.Chain chain) throws Exception {
        Request request;
        CopyOnWriteArrayList<String> copyOnWriteArrayList;
        if (chain == null || (request = chain.request()) == null) {
            if (chain != null) {
                return chain.proceed(null);
            }
            return null;
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = f93898c;
        if (copyOnWriteArrayList2 == null || (copyOnWriteArrayList2 != null && copyOnWriteArrayList2.size() == 0)) {
            CopyOnWriteArrayList<String> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
            f93898c = copyOnWriteArrayList3;
            copyOnWriteArrayList3.add("/polaris/task/do_action");
            if (c() && (copyOnWriteArrayList = f93898c) != null) {
                copyOnWriteArrayList.add("/aweme/ug/task/do_action");
            }
        }
        CopyOnWriteArrayList<String> copyOnWriteArrayList4 = f93898c;
        if (copyOnWriteArrayList4 != null && !copyOnWriteArrayList4.contains(request.getPath())) {
            LuckyDogLogger.a("LuckyDogFeedbackInterceptor", "path = " + request.getPath() + " , pathList = " + f93898c);
            return chain.proceed(request);
        }
        this.token = b(request);
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        try {
            if (!e(ssResponseProceed)) {
                return ssResponseProceed;
            }
            LuckyDogLogger.f("LuckyDogFeedbackInterceptor", "data = " + this.body);
            if (!LuckyDogSDKApiManager.z().H()) {
                LuckyDogLogger.f("LuckyDogFeedbackInterceptor", "plugin is not ready");
                return ssResponseProceed;
            }
            String str = this.token;
            if (str != null && !str.equals(b(request))) {
                LuckyDogLogger.f("LuckyDogFeedbackInterceptor", "token changed");
                return ssResponseProceed;
            }
            ILuckyDogSDKApi iLuckyDogSDKApiB = DependManager.b();
            if (iLuckyDogSDKApiB != null) {
                JSONObject jSONObject = this.body;
                iLuckyDogSDKApiB.handleFeedbackData(jSONObject != null ? jSONObject.optJSONObject("data") : null);
            }
            return ssResponseProceed;
        } catch (Exception e11) {
            LuckyDogLogger.d("LuckyDogFeedbackInterceptor", "header parse error + " + e11);
        }
    }

    private final String b(Request request) {
        String string;
        try {
            String strC = LuckyDogCookieInterceptor.c(request.getHeaders());
            TypedOutput body = request.getBody();
            if (body instanceof TypedByteArray) {
                string = d(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/api/network/LuckyDogFeedbackInterceptor", "getRequestToken", "", "LuckyDogFeedbackInterceptor"), ((TypedByteArray) body).getBytes(), Charsets.UTF_8);
            } else if (StringsKt__StringsJVMKt.equals(DownloadHelper.GZIP, strC, true)) {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                if (body == null) {
                    Intrinsics.throwNpe();
                }
                body.writeTo(byteArrayOutputStream);
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                byte[] bArr = new byte[1024];
                while (true) {
                    int i11 = gZIPInputStream.read(bArr);
                    if (i11 == -1) {
                        break;
                    }
                    byteArrayOutputStream2.write(bArr, 0, i11);
                }
                string = d(Context.c(null, this, "com/bytedance/ug/sdk/luckydog/api/network/LuckyDogFeedbackInterceptor", "getRequestToken", "", "LuckyDogFeedbackInterceptor"), byteArrayOutputStream2.toByteArray(), Charsets.UTF_8);
            } else {
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                if (body != null) {
                    body.writeTo(byteArrayOutputStream3);
                }
                string = byteArrayOutputStream3.toString();
            }
            LuckyDogLogger.a("LuckyDogFeedbackInterceptor", "originBody = " + string);
            String strOptString = new JSONObject(string).optString("token", "");
            return strOptString != null ? strOptString : "";
        } catch (Exception e11) {
            LuckyDogLogger.d("LuckyDogFeedbackInterceptor", "error e = " + e11);
            return "";
        }
    }

    private final boolean e(SsResponse<Object> resp) {
        if (resp == null || !resp.isSuccessful() || resp.body() == null) {
            LuckyDogLogger.f("LuckyDogFeedbackInterceptor", "request is not success");
            return false;
        }
        if (resp.body() instanceof String) {
            this.body = new JSONObject(resp.body().toString());
        } else {
            this.body = new JSONObject(new Gson().toJson(resp.body()));
        }
        JSONObject jSONObject = this.body;
        int iOptInt = jSONObject != null ? jSONObject.optInt("status_code", -1) : -1;
        if (iOptInt == 0) {
            return true;
        }
        LuckyDogLogger.f("LuckyDogFeedbackInterceptor", "request not success status code = " + iOptInt);
        return false;
    }
}
