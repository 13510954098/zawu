package com.bytedance.android.ad.sdk.impl.network.auth;

import com.bytedance.android.ad.sdk.api.user.IAdUserDepend;
import com.bytedance.android.ad.sdk.model.UserInfo;
import com.bytedance.android.ad.sdk.utils.ALogUtils;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.luna.biz.main.lancet.RetrofitLancet;
import com.luna.common.net.retrofit.RetrofitManager;
import com.ss.android.adlpwebview.jsb.JsbFrontendFuncHandler;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import me.ele.lancet.base.annotations.Proxy;
import me.ele.lancet.base.annotations.TargetClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes16.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \r2\u00020\u0001:\u0001\u000eB\u0019\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0014\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000f"}, d2 = {"Lcom/bytedance/android/ad/sdk/impl/network/auth/AdDouyinAuthHeaderInterceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor;", "Lcom/bytedance/retrofit2/intercept/Interceptor$Chain;", "chain", "Lcom/bytedance/retrofit2/SsResponse;", "intercept", "Lkotlin/Function0;", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "Lkotlin/jvm/functions/Function0;", "tokenReader", "<init>", "(Lkotlin/jvm/functions/Function0;)V", JvmAnnotationNames.SERIALIZED_IR_BYTES_FIELD_NAME, "Companion", "runtime-impl_release"}, k = 1, mv = {1, 7, 1})
public final class AdDouyinAuthHeaderInterceptor implements Interceptor {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static volatile AdDouyinAuthHeaderRules f17470c = new AdDouyinAuthHeaderRules(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Function0<String> tokenReader;

    /* JADX WARN: Multi-variable type inference failed */
    public AdDouyinAuthHeaderInterceptor() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public AdDouyinAuthHeaderInterceptor(@NotNull Function0<String> function0) {
        this.tokenReader = function0;
    }

    public /* synthetic */ AdDouyinAuthHeaderInterceptor(Function0 function0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new Function0<String>() { // from class: com.bytedance.android.ad.sdk.impl.network.auth.AdDouyinAuthHeaderInterceptor.1
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final String invoke() {
                UserInfo userInfoA;
                IAdUserDepend iAdUserDepend = (IAdUserDepend) ExtensionsKt.getAdSdkService(Reflection.getOrCreateKotlinClass(IAdUserDepend.class));
                if (iAdUserDepend == null || (userInfoA = iAdUserDepend.a()) == null) {
                    return null;
                }
                return userInfoA.getDouyinAccessToken();
            }
        } : function0);
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    @NotNull
    public SsResponse<?> intercept(@NotNull Interceptor.Chain chain) {
        AdDouyinAuthDecision adDouyinAuthDecisionB;
        Request request = chain.request();
        try {
            adDouyinAuthDecisionB = AdDouyinAuthHeaderInjector.f17468a.b(request.getUrl(), request.getHeaders(), f17470c, this.tokenReader);
        } catch (Throwable th2) {
            ALogUtils.INSTANCE.w("AdDouyinAuthHeader", "resolve failed, pass through", th2);
            adDouyinAuthDecisionB = null;
        }
        if (adDouyinAuthDecisionB == null) {
            return chain.proceed(request);
        }
        ALogUtils.INSTANCE.i("AdDouyinAuthHeader", "injected, path=" + adDouyinAuthDecisionB.getPath() + ", domain=" + adDouyinAuthDecisionB.getCom.ss.videoarch.strategy.dataCenter.strategyData.HistoryTableOperate.HISTORY_DOMAIN java.lang.String());
        return chain.proceed(request.newBuilder().headers(adDouyinAuthDecisionB.b()).build());
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0006\u0010\u0003\u001a\u00020\u0002J\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004R\"\u0010\b\u001a\u00020\u00078\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/ad/sdk/impl/network/auth/AdDouyinAuthHeaderInterceptor$Companion;", "", "", "d", "Lcom/google/gson/JsonElement;", JsbFrontendFuncHandler.FRONTEND_FUNC_CONFIG, "c", "Lcom/bytedance/android/ad/sdk/impl/network/auth/AdDouyinAuthHeaderRules;", "rules", "Lcom/bytedance/android/ad/sdk/impl/network/auth/AdDouyinAuthHeaderRules;", "getRules$runtime_impl_release", "()Lcom/bytedance/android/ad/sdk/impl/network/auth/AdDouyinAuthHeaderRules;", "e", "(Lcom/bytedance/android/ad/sdk/impl/network/auth/AdDouyinAuthHeaderRules;)V", "", "TAG", "Ljava/lang/String;", "<init>", "()V", "runtime-impl_release"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        @Proxy("addInterceptor")
        @TargetClass("com.bytedance.ttnet.utils.RetrofitUtils")
        public static void a(Interceptor interceptor) {
            ChangeQuickRedirect changeQuickRedirect = RetrofitLancet.changeQuickRedirect;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) interceptor, (Object) null, changeQuickRedirect, true, 64561).isSupported) {
                RetrofitManager.INSTANCE.compensateInterceptorToCache(interceptor);
                RetrofitUtils.addInterceptor(interceptor);
            }
        }

        public final void e(@NotNull AdDouyinAuthHeaderRules adDouyinAuthHeaderRules) {
            AdDouyinAuthHeaderInterceptor.f17470c = adDouyinAuthHeaderRules;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void d() {
            a(new AdDouyinAuthHeaderInterceptor(null, 1, 0 == true ? 1 : 0));
        }

        public final void c(@Nullable JsonElement config) {
            Object objM9522constructorimpl;
            if (config == null || config.isJsonNull()) {
                e(new AdDouyinAuthHeaderRules(null));
                return;
            }
            try {
                Result.Companion companion = Result.INSTANCE;
                objM9522constructorimpl = Result.m9522constructorimpl((AdDouyinAuthHeaderConfig) new Gson().fromJson(config, AdDouyinAuthHeaderConfig.class));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9522constructorimpl = Result.m9522constructorimpl(ResultKt.createFailure(th2));
            }
            if (Result.m9529isSuccessimpl(objM9522constructorimpl) && config.isJsonObject()) {
                e(new AdDouyinAuthHeaderRules((AdDouyinAuthHeaderConfig) (Result.m9528isFailureimpl(objM9522constructorimpl) ? null : objM9522constructorimpl)));
            } else {
                ALogUtils.INSTANCE.w("AdDouyinAuthHeader", "invalid douyin_auth_header_config, keep current rules", Result.m9525exceptionOrNullimpl(objM9522constructorimpl));
            }
        }
    }
}
