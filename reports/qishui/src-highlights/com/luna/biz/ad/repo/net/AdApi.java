package com.luna.biz.ad.repo.net;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.AddCommonParam;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.luna.common.arch.net.BaseResponse;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\bf\u0018\u0000 !2\u00020\u0001:\u0001!J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H'J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H'J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u0013H'J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0016H'J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0019H'J<\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00130\u000b2\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u00132\n\b\u0001\u0010\u001c\u001a\u0004\u0018\u00010\u00132\b\b\u0003\u0010\u001d\u001a\u00020\u001e2\b\b\u0003\u0010\u001f\u001a\u00020 H'¨\u0006\""}, d2 = {"Lcom/luna/biz/ad/repo/net/AdApi;", "", "reportDSPShow", "Lio/reactivex/Observable;", "Lcom/luna/common/arch/net/BaseResponse;", "request", "Lcom/luna/biz/ad/repo/net/ReportDSPShowRequest;", "getAdsConfigObservable", "Lcom/luna/biz/ad/repo/net/AdsConfigResponse;", "Lcom/luna/biz/ad/repo/net/AdUnitConfigRequest;", "getAdsConfigCall", "Lcom/bytedance/retrofit2/Call;", "getAdIncentiveConfig", "Lcom/luna/biz/ad/repo/net/IncentiveConfigResponse;", "getAdIncentiveRetrieve", "Lcom/luna/biz/ad/repo/net/IncentiveRetrieveResponse;", "getFallbackAdvertDoneInfo", "Lcom/luna/biz/ad/repo/net/GetFallbackAdvertDoneInfoResponse;", "reqId", "", "adIncentiveDone", "Lcom/luna/biz/ad/repo/net/AdsIncentiveDoneResponse;", "Lcom/luna/biz/ad/repo/net/AdIncentiveDoneRequest;", "getAdFeedInfo", "Lcom/luna/biz/ad/repo/net/AdsInfoResponse;", "Lcom/luna/biz/ad/repo/net/AdsInfoRequest;", "doGet", TTDownloadField.TT_USERAGENT, "url", "addCommonParams", "", "maxLength", "", "Companion", "biz-ad-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AdApi {
    @POST("/luna/advert/incentive/done")
    @NotNull
    Observable<AdsIncentiveDoneResponse> adIncentiveDone(@Body @NotNull AdIncentiveDoneRequest request);

    @GET
    @NotNull
    Call<String> doGet(@Header("User-Agent") @Nullable String userAgent, @Url @Nullable String url, @AddCommonParam boolean addCommonParams, @MaxLength int maxLength);

    @POST("/luna/media_ads")
    @NotNull
    Observable<AdsInfoResponse> getAdFeedInfo(@Body @NotNull AdsInfoRequest request);

    @GET("/luna/advert/incentive/config")
    @NotNull
    Observable<IncentiveConfigResponse> getAdIncentiveConfig();

    @GET("/luna/advert/incentive/retrieve")
    @NotNull
    Observable<IncentiveRetrieveResponse> getAdIncentiveRetrieve();

    @POST("/luna/ads/config")
    @NotNull
    Call<AdsConfigResponse> getAdsConfigCall(@Body @NotNull AdUnitConfigRequest request);

    @POST("/luna/ads/config")
    @NotNull
    Observable<AdsConfigResponse> getAdsConfigObservable(@Body @NotNull AdUnitConfigRequest request);

    @GET("/luna/advert/fallback/done/info")
    @NotNull
    Observable<GetFallbackAdvertDoneInfoResponse> getFallbackAdvertDoneInfo(@Query("req_id") @NotNull String reqId);

    @POST("/luna/ads/report/dsp/show")
    @NotNull
    Observable<BaseResponse> reportDSPShow(@Body @NotNull ReportDSPShowRequest request);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/luna/biz/ad/repo/net/AdApi$Companion;", "", "<init>", "()V", "API_ADS_CONFIG", "", "API_AD_INCENTIVE_DONE", "API_AD_FEED_INFO", "API_REPORT_DSP_SHOW", "API_AD_INCENTIVE_CONFIG", "API_AD_INCENTIVE_RETRIEVE", "API_AD_FALLBACK_ADVERT_DONE_INFO", "biz-ad-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f106249a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f106250b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f106250b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, AVMDLDataLoader.KeyIsP2PCostTag).isSupported) {
                f106249a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f106250b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, AVMDLDataLoader.KeyIsPreloadTraceIdRecordMaxCntI32).isSupported;
            }
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Call a(AdApi adApi, String str, String str2, boolean z11, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: doGet");
            }
            if ((i12 & 4) != 0) {
                z11 = false;
            }
            if ((i12 & 8) != 0) {
                i11 = 20480;
            }
            return adApi.doGet(str, str2, z11, i11);
        }
    }
}
