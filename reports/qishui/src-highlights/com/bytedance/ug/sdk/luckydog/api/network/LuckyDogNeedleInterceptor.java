package com.bytedance.ug.sdk.luckydog.api.network;

import android.text.TextUtils;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ug.sdk.luckydog.api.ab.ABServiceManager;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.settings.ILuckyDogCommonSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.api.ILuckyDogSettingsService;
import com.bytedance.ug.sdk.luckydog.api.settings.commonsettings.impl.LuckyDogCommonSettingsManager;
import com.huawei.hms.framework.common.ContainerUtils;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\tB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"Lcom/bytedance/ug/sdk/luckydog/api/network/LuckyDogNeedleInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "chain", "Lcom/bytedance/retrofit2/SsResponse;", "intercept", "<init>", "()V", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "Companion", "luckydog-api_release"}, k = 1, mv = {1, 4, 0})
public final class LuckyDogNeedleInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @Nullable
    public SsResponse<?> intercept(@Nullable Interceptor.Chain chain) throws Exception {
        Request request;
        if (chain == null || (request = chain.request()) == null) {
            if (chain != null) {
                return chain.proceed(null);
            }
            return null;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        if (InterceptorUtil.b(request.getPath())) {
            try {
                List<Header> listHeaders = ssResponseProceed.headers();
                if (listHeaders != null) {
                    for (Header header : listHeaders) {
                        if (header != null && StringsKt__StringsJVMKt.equals("Tt_activity_settings_version", header.getName(), true) && !TextUtils.isEmpty(header.getValue())) {
                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) header.getValue(), new String[]{","}, false, 0, 6, (Object) null);
                            int size = listSplit$default.size();
                            for (int i11 = 0; i11 < size; i11++) {
                                if (StringsKt__StringsKt.contains$default((CharSequence) listSplit$default.get(i11), (CharSequence) "merged_settings_version", false, 2, (Object) null)) {
                                    String str = (String) listSplit$default.get(i11);
                                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) listSplit$default.get(i11), ContainerUtils.KEY_VALUE_DELIMITER, 0, false, 6, (Object) null) + 1;
                                    if (str == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                                    }
                                    String strSubstring = str.substring(iIndexOf$default);
                                    if (strSubstring == null) {
                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                                    }
                                    int i12 = Integer.parseInt(StringsKt__StringsKt.trim((CharSequence) strSubstring).toString());
                                    LuckyDogLogger.f("LuckyDogNeedleInterceptor", "path = " + request.getPath() + ", new version = " + i12);
                                    ILuckyDogSettingsService iLuckyDogSettingsService = (ILuckyDogSettingsService) ABServiceManager.b(ILuckyDogSettingsService.class);
                                    LuckyDogCommonSettingsManager luckyDogCommonSettingsManager = LuckyDogCommonSettingsManager.f94042i;
                                    ILuckyDogCommonSettingsService.Channel channel = ILuckyDogCommonSettingsService.Channel.DYNAMIC;
                                    int iJ = luckyDogCommonSettingsManager.j(channel);
                                    if (i12 > iJ) {
                                        LuckyDogLogger.f("LuckyDogNeedleInterceptor", "new version = " + i12 + " > local dynamic version = " + iJ);
                                        if (iLuckyDogSettingsService != null) {
                                            iLuckyDogSettingsService.updateSettingIfNeededFromScene(channel, "needle");
                                        }
                                    }
                                    ILuckyDogCommonSettingsService.Channel channel2 = ILuckyDogCommonSettingsService.Channel.STATIC;
                                    int iJ2 = luckyDogCommonSettingsManager.j(channel2);
                                    if (i12 <= iJ2) {
                                        break;
                                    }
                                    LuckyDogLogger.f("LuckyDogNeedleInterceptor", "new version = " + i12 + " > local static version = " + iJ2);
                                    if (iLuckyDogSettingsService == null) {
                                        break;
                                    }
                                    iLuckyDogSettingsService.updateSettingIfNeededFromScene(channel2, "needle");
                                    break;
                                }
                            }
                            break;
                        }
                    }
                }
            } catch (Exception e11) {
                LuckyDogLogger.d("LuckyDogNeedleInterceptor", "header parse error + " + e11 + ".toString()");
            }
        }
        return ssResponseProceed;
    }
}
