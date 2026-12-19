package com.luna.biz.entitlement.abilities.redeem.api;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.luna.biz.entitlement.bean.CheckRedeemCodeRequest;
import com.luna.biz.entitlement.bean.CheckRedeemCodeRequestV2;
import com.luna.biz.entitlement.bean.CheckRedeemCodeResponse;
import com.luna.biz.entitlement.bean.RedeemVipCodeRequest;
import com.luna.biz.entitlement.bean.RedeemVipCodeRequestV2;
import com.luna.biz.entitlement.bean.RedeemVipCodeResponse;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\bH'J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000bH'J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\rH'J\u000e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0003H'¨\u0006\u0010"}, d2 = {"Lcom/luna/biz/entitlement/abilities/redeem/api/RedeemApi;", "", "checkRedeemCode", "Lio/reactivex/Observable;", "Lcom/luna/biz/entitlement/bean/CheckRedeemCodeResponse;", "request", "Lcom/luna/biz/entitlement/bean/CheckRedeemCodeRequest;", "checkRedeemCodeV2", "Lcom/luna/biz/entitlement/bean/CheckRedeemCodeRequestV2;", "redeemVipCode", "Lcom/luna/biz/entitlement/bean/RedeemVipCodeResponse;", "Lcom/luna/biz/entitlement/bean/RedeemVipCodeRequest;", "redeemVipCodeV2", "Lcom/luna/biz/entitlement/bean/RedeemVipCodeRequestV2;", "applyFreeVip", "Lcom/luna/biz/entitlement/abilities/redeem/api/ApplyFreeVipResponse;", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RedeemApi {
    @POST("/luna/commerce/v2/apply_free_vip")
    @NotNull
    Observable<ApplyFreeVipResponse> applyFreeVip();

    @POST("/luna/commerce/code/check")
    @NotNull
    Observable<CheckRedeemCodeResponse> checkRedeemCode(@Body @NotNull CheckRedeemCodeRequest request);

    @POST("/luna/commerce/v2/code/check")
    @NotNull
    Observable<CheckRedeemCodeResponse> checkRedeemCodeV2(@Body @NotNull CheckRedeemCodeRequestV2 request);

    @POST("/luna/commerce/code/redeem")
    @NotNull
    Observable<RedeemVipCodeResponse> redeemVipCode(@Body @NotNull RedeemVipCodeRequest request);

    @POST("/luna/commerce/v2/code/redeem")
    @NotNull
    Observable<RedeemVipCodeResponse> redeemVipCodeV2(@Body @NotNull RedeemVipCodeRequestV2 request);
}
