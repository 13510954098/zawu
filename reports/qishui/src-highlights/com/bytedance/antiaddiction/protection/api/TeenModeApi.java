package com.bytedance.antiaddiction.protection.api;

import androidx.autofill.HintConstants;
import com.bytedance.antiaddiction.protection.model.BaseResponse;
import com.bytedance.antiaddiction.protection.model.ComplianceResponse;
import com.bytedance.antiaddiction.protection.model.PhoneNumberResponse;
import com.bytedance.antiaddiction.protection.model.RecordResult;
import com.bytedance.antiaddiction.protection.model.SmsCodeCheckResponse;
import com.bytedance.antiaddiction.protection.model.TicketResponse;
import com.bytedance.antiaddiction.protection.model.TimeSettings;
import com.bytedance.antiaddiction.protection.model.TimeSettingsResponse;
import com.bytedance.antiaddiction.protection.model.TokenResponse;
import com.bytedance.frameworks.baselib.network.http.retrofit.converter.gson.GsonConverterFactory;
import com.bytedance.retrofit2.CallAdapter;
import com.bytedance.retrofit2.Converter;
import com.bytedance.retrofit2.client.Client;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.rxjava2.adapter.RxJava2CallAdapterFactory;
import com.bytedance.sdk.account.platform.api.IGoogleService;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 +2\u00020\u0001:\u0001,J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0001\u0010\t\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H'J\"\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0001\u0010\f\u001a\u00020\u00052\b\b\u0001\u0010\n\u001a\u00020\u0005H'J\"\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\u0011\u001a\u00020\u0010H'J6\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00120\u00022\b\b\u0001\u0010\u0014\u001a\u00020\u000e2\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0015\u001a\u00020\u00052\b\b\u0001\u0010\u0016\u001a\u00020\u0005H'J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002H'J\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0001\u0010\u001a\u001a\u00020\u0005H'J\u001a\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00022\n\b\u0001\u0010\u001d\u001a\u0004\u0018\u00010\u001cH'J\u000e\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u0002H'J\u000e\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0002H'J\u0018\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u00022\b\b\u0001\u0010$\u001a\u00020\u0005H'J\"\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00022\b\b\u0001\u0010&\u001a\u00020\u00052\b\b\u0001\u0010(\u001a\u00020'H'¨\u0006-"}, d2 = {"Lcom/bytedance/antiaddiction/protection/api/TeenModeApi;", "", "Lio/reactivex/Observable;", "Lcom/bytedance/antiaddiction/protection/model/ComplianceResponse;", "getComplianceSettings", "", "password", "Lcom/bytedance/antiaddiction/protection/model/BaseResponse;", "passwordCheck", "oldPassword", HintConstants.AUTOFILL_HINT_NEW_PASSWORD, "passwordChange", "token", "passwordChangeV2", "", "scene", "", "duration", "Lcom/bytedance/antiaddiction/protection/model/RecordResult;", "updateServerRecord", "action", "phoneNumberRegion", "phoneNumber", "updateTeenStatus", "Lcom/bytedance/antiaddiction/protection/model/TicketResponse;", "getAuthTicket", "ticket", "teenModeReset", "Lcom/bytedance/antiaddiction/protection/model/TimeSettings;", "timeSettings", "Lcom/bytedance/antiaddiction/protection/model/TimeSettingsResponse;", "updateAntiAddiction", "Lcom/bytedance/antiaddiction/protection/model/TokenResponse;", "getVerifyToken", "Lcom/bytedance/antiaddiction/protection/model/PhoneNumberResponse;", "getPhoneNumber", "codeType", "sendSmsCode", "smsCode", "", "resetPwd", "Lcom/bytedance/antiaddiction/protection/model/SmsCodeCheckResponse;", "checkSmsCode", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "Companion", "protection_release"}, k = 1, mv = {1, 4, 0})
public interface TeenModeApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = Companion.f34103a;

    @FormUrlEncoded
    @POST("/ky/compliance/teen_mode/sms_code/check")
    @NotNull
    Observable<SmsCodeCheckResponse> checkSmsCode(@Field("sms_code") @NotNull String smsCode, @Field("reset_pwd") boolean resetPwd);

    @POST("/ky/compliance/v1/auth/ticket")
    @NotNull
    Observable<TicketResponse> getAuthTicket();

    @GET("/ky/compliance/v1/settings")
    @NotNull
    Observable<ComplianceResponse> getComplianceSettings();

    @GET("/ky/compliance/teen_mode/phone_number")
    @NotNull
    Observable<PhoneNumberResponse> getPhoneNumber();

    @POST("/ky/compliance/v1/verify_result/check")
    @NotNull
    Observable<TokenResponse> getVerifyToken();

    @FormUrlEncoded
    @POST("/ky/compliance/v1/password/change")
    @NotNull
    Observable<BaseResponse> passwordChange(@Field("password") @NotNull String oldPassword, @Field("new_password") @NotNull String newPassword);

    @FormUrlEncoded
    @POST("/ky/compliance/v1/password/update")
    @NotNull
    Observable<BaseResponse> passwordChangeV2(@Field("token") @NotNull String token, @Field("new_password") @NotNull String newPassword);

    @FormUrlEncoded
    @POST("/ky/compliance/v1/password/check")
    @NotNull
    Observable<BaseResponse> passwordCheck(@Field("password") @NotNull String password);

    @FormUrlEncoded
    @POST("/ky/compliance/teen_mode/sms_code/send")
    @NotNull
    Observable<BaseResponse> sendSmsCode(@Field("code_type") @NotNull String codeType);

    @FormUrlEncoded
    @POST("/ky/compliance/v1/teen_mode/reset")
    @NotNull
    Observable<BaseResponse> teenModeReset(@Field("ticket") @NotNull String ticket);

    @POST("/ky/compliance/v1/addictions/update")
    @NotNull
    Observable<TimeSettingsResponse> updateAntiAddiction(@Body @Nullable TimeSettings timeSettings);

    @FormUrlEncoded
    @POST("/ky/compliance/v1/screen_time/record")
    @NotNull
    Observable<RecordResult> updateServerRecord(@Field("scene") int scene, @Field("add_duration") long duration);

    @FormUrlEncoded
    @POST("/ky/compliance/v1/teen_mode/update")
    @NotNull
    Observable<RecordResult> updateTeenStatus(@Field("action") int action, @Field("password") @NotNull String password, @Query("phone_number_region") @NotNull String phoneNumberRegion, @Query(IGoogleService.ResponseKey.PHONE_NUMBER) @NotNull String phoneNumber);

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\t\u0010\nJ \u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¨\u0006\u000b"}, d2 = {"Lcom/bytedance/antiaddiction/protection/api/TeenModeApi$Companion;", "", "", "host", "", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "interceptors", "Lcom/bytedance/antiaddiction/protection/api/TeenModeApi;", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "<init>", "()V", "protection_release"}, k = 1, mv = {1, 4, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f34103a = new Companion();

        private Companion() {
        }

        @NotNull
        public final TeenModeApi a(@NotNull String host, @Nullable List<? extends Interceptor> interceptors) {
            return (TeenModeApi) RetrofitUtils.createRetrofit(host, (List<Interceptor>) interceptors, (Converter.Factory) GsonConverterFactory.create(), (CallAdapter.Factory) RxJava2CallAdapterFactory.create(), (Client.Provider) null).create(TeenModeApi.class);
        }
    }
}
