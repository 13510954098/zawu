package com.luna.biz.entitlement.net.api;

import com.bytedance.bdp.app.live.BdpLiveService;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.luna.biz.entitlement.bean.CheckRedeemCodeRequest;
import com.luna.biz.entitlement.bean.CheckRedeemCodeResponse;
import com.luna.biz.entitlement.bean.GetMyDownloadEntitlementsResponse;
import com.luna.biz.entitlement.bean.RedeemVipCodeRequest;
import com.luna.biz.entitlement.bean.RedeemVipCodeResponse;
import com.luna.biz.entitlement.bean.ReportActionResponse;
import com.luna.biz.entitlement.bean.TrackBrief;
import com.luna.biz.entitlement.bean.UpsellResponseV2;
import com.luna.biz.entitlement.bean.UpsellSortDecisionRequest;
import com.luna.biz.entitlement.bean.UpsellSortDecisionResponse;
import com.luna.biz.entitlement.entity.PopupReportRequest;
import com.luna.biz.entitlement.entity.PopupReportResponse;
import com.luna.biz.entitlement.entity.PricingExposureRequest;
import com.luna.biz.entitlement.entity.PricingExposureResponse;
import com.luna.biz.entitlement.entity.ReportActionItem;
import com.luna.biz.entitlement.entity.SongPricingRequest;
import com.luna.biz.entitlement.entity.SongPricingResponse;
import com.luna.common.arch.db.entity.NetMediaType;
import com.luna.common.tea.json.KeepElement;
import io.reactivex.Observable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 #2\u00020\u0001:\u0005#$%&'J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u000e\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003H'J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000eH'J\u0018\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0011H'J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0015H'J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0018H'J\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001bH'J\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001eH'J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00032\b\b\u0001\u0010!\u001a\u00020\"H'¨\u0006("}, d2 = {"Lcom/luna/biz/entitlement/net/api/EntitlementApi;", "", "getSongPricing", "Lio/reactivex/Observable;", "Lcom/luna/biz/entitlement/entity/SongPricingResponse;", "request", "Lcom/luna/biz/entitlement/entity/SongPricingRequest;", "reportPricingExposure", "Lcom/luna/biz/entitlement/entity/PricingExposureResponse;", "Lcom/luna/biz/entitlement/entity/PricingExposureRequest;", "getUpsellV2", "Lcom/luna/biz/entitlement/bean/UpsellResponseV2;", "reportPopupV2", "Lcom/luna/biz/entitlement/entity/PopupReportResponse;", "Lcom/luna/biz/entitlement/entity/PopupReportRequest;", "getUpsellSortDecision", "Lcom/luna/biz/entitlement/bean/UpsellSortDecisionResponse;", "Lcom/luna/biz/entitlement/bean/UpsellSortDecisionRequest;", "getMyDownloadEntitlements", "Lcom/luna/biz/entitlement/bean/GetMyDownloadEntitlementsResponse;", "param", "Lcom/luna/biz/entitlement/net/api/EntitlementApi$TrackBriefsParam;", "commerceAction", "Lcom/luna/biz/entitlement/bean/ReportActionResponse;", "Lcom/luna/biz/entitlement/net/api/EntitlementApi$ActionParam;", "checkRedeemCode", "Lcom/luna/biz/entitlement/bean/CheckRedeemCodeResponse;", "Lcom/luna/biz/entitlement/bean/CheckRedeemCodeRequest;", "redeemVipCode", "Lcom/luna/biz/entitlement/bean/RedeemVipCodeResponse;", "Lcom/luna/biz/entitlement/bean/RedeemVipCodeRequest;", "getTrackRingtone", "Lcom/luna/biz/entitlement/net/api/GetTrackRingtoneResponse;", "data", "Lcom/luna/biz/entitlement/net/api/EntitlementApi$GetTrackRingtoneParam;", "Companion", "ActionParam", "TrackBriefsParam", "Scene", "GetTrackRingtoneParam", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EntitlementApi {

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, d2 = {"Lcom/luna/biz/entitlement/net/api/EntitlementApi$Scene;", "", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface Scene {
    }

    @POST("/luna/commerce/code/check")
    @NotNull
    Observable<CheckRedeemCodeResponse> checkRedeemCode(@Body @NotNull CheckRedeemCodeRequest request);

    @POST("/luna/commerce/action")
    @NotNull
    Observable<ReportActionResponse> commerceAction(@Body @NotNull ActionParam param);

    @POST("/luna/commerce/me/entitlements/download")
    @NotNull
    Observable<GetMyDownloadEntitlementsResponse> getMyDownloadEntitlements(@Body @NotNull TrackBriefsParam param);

    @POST("/luna/commerce/v2/gid_pricing")
    @NotNull
    Observable<SongPricingResponse> getSongPricing(@Body @NotNull SongPricingRequest request);

    @POST("/luna/track_for_bell")
    @NotNull
    Observable<GetTrackRingtoneResponse> getTrackRingtone(@Body @NotNull GetTrackRingtoneParam data);

    @POST("/luna/commerce/v2/upsell_sort_decision")
    @NotNull
    Observable<UpsellSortDecisionResponse> getUpsellSortDecision(@Body @NotNull UpsellSortDecisionRequest request);

    @GET("/luna/commerce/v2/upsell")
    @NotNull
    Observable<UpsellResponseV2> getUpsellV2();

    @POST("/luna/commerce/code/redeem")
    @NotNull
    Observable<RedeemVipCodeResponse> redeemVipCode(@Body @NotNull RedeemVipCodeRequest request);

    @POST("/luna/commerce/v2/report_action")
    @NotNull
    Observable<PopupReportResponse> reportPopupV2(@Body @NotNull PopupReportRequest request);

    @POST("/luna/commerce/v2/exposure_pricing")
    @NotNull
    Observable<PricingExposureResponse> reportPricingExposure(@Body @NotNull PricingExposureRequest request);

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/luna/biz/entitlement/net/api/EntitlementApi$Companion;", "", "<init>", "()V", "API_ENTITLEMENTS_TRACK", "", "API_COMMERCE_ACTION", "API_COMMERCE_ME_SUBSCRIPTION", "API_COMMERCE_UPSELL_V2", "API_COMMERCE_UPSELL_V2_REPORT", "API_COMMERCE_UPSELL_SORT_DECISION", "API_AD_STRATEGY", "API_CHECK_REDEEM_CODE", "API_AD_INCENTIVE_CONFIG", "API_REDEEM_VIP_CODE", "API_TRACK_RINGTONE", "PARA_TRACK_IDS", "PARA_SCENE", "SCENE_TRACK_DOWNLOAD", "", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f124363a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f124364b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f124364b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 41663).isSupported) {
                f124363a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f124364b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 41664).isSupported;
            }
        }
    }

    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/luna/biz/entitlement/net/api/EntitlementApi$ActionParam;", "Lcom/luna/common/tea/json/KeepElement;", "actionType", "", "itemType", "actionItems", "", "Lcom/luna/biz/entitlement/entity/ReportActionItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getActionType", "()Ljava/lang/String;", "getItemType", "getActionItems", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ActionParam implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @NotNull
        public List<ReportActionItem> actionItems;

        @NotNull
        public String actionType;

        @NotNull
        public String itemType;
        public volatile transient Object robustFieldMap;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ActionParam copy$default(ActionParam actionParam, String str, String str2, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = actionParam.actionType;
            }
            if ((i11 & 2) != 0) {
                str2 = actionParam.itemType;
            }
            if ((i11 & 4) != 0) {
                list = actionParam.actionItems;
            }
            return actionParam.copy(str, str2, list);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getActionType() {
            return this.actionType;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getItemType() {
            return this.itemType;
        }

        @NotNull
        public final List<ReportActionItem> component3() {
            return this.actionItems;
        }

        @NotNull
        public final ActionParam copy(@NotNull String actionType, @NotNull String itemType, @NotNull List<ReportActionItem> actionItems) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) actionType, (Object) itemType, (Object) actionItems, (Object) this, changeQuickRedirect2, false, 41658);
                if (patchProxyResultProxy.isSupported) {
                    return (ActionParam) patchProxyResultProxy.result;
                }
            }
            return new ActionParam(actionType, itemType, actionItems);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 41660);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActionParam)) {
                return false;
            }
            ActionParam actionParam = (ActionParam) other;
            return Intrinsics.areEqual(this.actionType, actionParam.actionType) && Intrinsics.areEqual(this.itemType, actionParam.itemType) && Intrinsics.areEqual(this.actionItems, actionParam.actionItems);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 41659);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (((this.actionType.hashCode() * 31) + this.itemType.hashCode()) * 31) + this.actionItems.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 41661);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "ActionParam(actionType=" + this.actionType + ", itemType=" + this.itemType + ", actionItems=" + this.actionItems + ')';
        }

        public ActionParam(@NotNull String str, @NotNull String str2, @NotNull List<ReportActionItem> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) list, (Object) this, changeQuickRedirect2, false, 41662).isSupported) {
                this.actionType = str;
                this.itemType = str2;
                this.actionItems = list;
            }
        }

        @NotNull
        public final String getActionType() {
            return this.actionType;
        }

        @NotNull
        public final String getItemType() {
            return this.itemType;
        }

        @NotNull
        public final List<ReportActionItem> getActionItems() {
            return this.actionItems;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/luna/biz/entitlement/net/api/EntitlementApi$TrackBriefsParam;", "Lcom/luna/common/tea/json/KeepElement;", "tracks", "", "Lcom/luna/biz/entitlement/bean/TrackBrief;", "<init>", "(Ljava/util/List;)V", "getTracks", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TrackBriefsParam implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        @NotNull
        public List<TrackBrief> tracks;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TrackBriefsParam copy$default(TrackBriefsParam trackBriefsParam, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = trackBriefsParam.tracks;
            }
            return trackBriefsParam.copy(list);
        }

        @NotNull
        public final List<TrackBrief> component1() {
            return this.tracks;
        }

        @NotNull
        public final TrackBriefsParam copy(@NotNull List<TrackBrief> tracks) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) tracks, (Object) this, changeQuickRedirect2, false, 41671);
                if (patchProxyResultProxy.isSupported) {
                    return (TrackBriefsParam) patchProxyResultProxy.result;
                }
            }
            return new TrackBriefsParam(tracks);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 41672);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            return (other instanceof TrackBriefsParam) && Intrinsics.areEqual(this.tracks, ((TrackBriefsParam) other).tracks);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 41670);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return this.tracks.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 41673);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "TrackBriefsParam(tracks=" + this.tracks + ')';
        }

        public TrackBriefsParam(@NotNull List<TrackBrief> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect2, false, 41674).isSupported) {
                this.tracks = list;
            }
        }

        @NotNull
        public final List<TrackBrief> getTracks() {
            return this.tracks;
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/luna/biz/entitlement/net/api/EntitlementApi$GetTrackRingtoneParam;", "Lcom/luna/common/tea/json/KeepElement;", "trackId", "", BdpLiveService.KEY_MEDIA_TYPE, "Lcom/luna/common/arch/db/entity/NetMediaType;", "<init>", "(Ljava/lang/String;Lcom/luna/common/arch/db/entity/NetMediaType;)V", "getTrackId", "()Ljava/lang/String;", "getMediaType", "()Lcom/luna/common/arch/db/entity/NetMediaType;", "component1", "component2", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GetTrackRingtoneParam implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @NotNull
        public NetMediaType mediaType;
        public volatile transient Object robustFieldMap;

        @NotNull
        public String trackId;

        public static /* synthetic */ GetTrackRingtoneParam copy$default(GetTrackRingtoneParam getTrackRingtoneParam, String str, NetMediaType netMediaType, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = getTrackRingtoneParam.trackId;
            }
            if ((i11 & 2) != 0) {
                netMediaType = getTrackRingtoneParam.mediaType;
            }
            return getTrackRingtoneParam.copy(str, netMediaType);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTrackId() {
            return this.trackId;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final NetMediaType getMediaType() {
            return this.mediaType;
        }

        @NotNull
        public final GetTrackRingtoneParam copy(@NotNull String trackId, @NotNull NetMediaType mediaType) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackId, (Object) mediaType, (Object) this, changeQuickRedirect2, false, 41669);
                if (patchProxyResultProxy.isSupported) {
                    return (GetTrackRingtoneParam) patchProxyResultProxy.result;
                }
            }
            return new GetTrackRingtoneParam(trackId, mediaType);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 41666);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetTrackRingtoneParam)) {
                return false;
            }
            GetTrackRingtoneParam getTrackRingtoneParam = (GetTrackRingtoneParam) other;
            return Intrinsics.areEqual(this.trackId, getTrackRingtoneParam.trackId) && this.mediaType == getTrackRingtoneParam.mediaType;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 41665);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (this.trackId.hashCode() * 31) + this.mediaType.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 41667);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "GetTrackRingtoneParam(trackId=" + this.trackId + ", mediaType=" + this.mediaType + ')';
        }

        public GetTrackRingtoneParam(@NotNull String str, @NotNull NetMediaType netMediaType) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) netMediaType, (Object) this, changeQuickRedirect2, false, 41668).isSupported) {
                this.trackId = str;
                this.mediaType = netMediaType;
            }
        }

        @NotNull
        public final String getTrackId() {
            return this.trackId;
        }

        @NotNull
        public final NetMediaType getMediaType() {
            return this.mediaType;
        }
    }
}
