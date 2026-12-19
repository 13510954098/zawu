package com.luna.biz.pay.net;

import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.luna.biz.pay.net.bean.BuyProductRequest;
import com.luna.biz.pay.net.bean.OrderInfoResponse;
import com.luna.biz.pay.net.bean.OrderInfoResponseV2;
import com.luna.biz.pay.net.bean.OrderStatusResponse;
import com.luna.biz.pay.net.bean.ValidateResponse;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001Jc\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0003\u0010\u0007\u001a\u00020\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\b\u0003\u0010\f\u001a\u00020\r2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0006H'¢\u0006\u0002\u0010\u000fJ:\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0013\u001a\u00020\b2\b\b\u0001\u0010\u0014\u001a\u00020\r2\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0006H'J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0018\u001a\u00020\u0019H'J\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00032\b\b\u0001\u0010\u0018\u001a\u00020\u001cH'J\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u001e\u001a\u00020\u001fH'¨\u0006 "}, d2 = {"Lcom/luna/biz/pay/net/PayApi;", "", "createOrder", "Lio/reactivex/Observable;", "Lcom/luna/biz/pay/net/bean/OrderInfoResponse;", "offerId", "", "payment", "", "itemId", "itemType", "quantity", "oneStepOrder", "", "payParams", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;ZLjava/lang/String;)Lio/reactivex/Observable;", "queryOrderStatus", "Lcom/luna/biz/pay/net/bean/OrderStatusResponse;", "orderId", "payMethod", "success", "errorInfo", "createOrderV2NoForm", "Lcom/luna/biz/pay/net/bean/OrderInfoResponseV2;", HiAnalyticsConstant.Direction.REQUEST, "Lcom/luna/biz/pay/net/CreateOrderRequest;", "queryOrderStatusV2NoForm", "Lcom/luna/biz/pay/net/bean/ValidateResponse;", "Lcom/luna/biz/pay/net/QueryOrderStatusRequest;", "butProduct", "params", "Lcom/luna/biz/pay/net/bean/BuyProductRequest;", "biz-pay-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PayApi {
    @POST("/luna/commerce/v2/purchase_product")
    @NotNull
    Observable<OrderInfoResponseV2> butProduct(@Body @NotNull BuyProductRequest params);

    @FormUrlEncoded
    @POST("/luna/commerce/offers/purchase")
    @NotNull
    Observable<OrderInfoResponse> createOrder(@Field("offer_id") @Nullable String offerId, @Field("payment_method") int payment, @Field("item_id") @Nullable String itemId, @Field("item_type") @Nullable Integer itemType, @Field("quantity") @Nullable Integer quantity, @Field("one_step_order") boolean oneStepOrder, @Field("pay_params") @Nullable String payParams);

    @POST("/luna/commerce/v2/purchase")
    @NotNull
    Observable<OrderInfoResponseV2> createOrderV2NoForm(@Body @NotNull CreateOrderRequest req);

    @FormUrlEncoded
    @POST("/luna/commerce/offers/validate")
    @NotNull
    Observable<OrderStatusResponse> queryOrderStatus(@Field("order_id") @Nullable String orderId, @Field("payment_method") int payMethod, @Field("is_external_success") boolean success, @Field("external_error_info") @Nullable String errorInfo);

    @POST("/luna/commerce/v2/validate")
    @NotNull
    Observable<ValidateResponse> queryOrderStatusV2NoForm(@Body @NotNull QueryOrderStatusRequest req);

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ Observable a(PayApi payApi, String str, int i11, String str2, Integer num, Integer num2, boolean z11, String str3, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createOrder");
            }
            if ((i12 & 1) != 0) {
                str = null;
            }
            if ((i12 & 2) != 0) {
                i11 = 0;
            }
            if ((i12 & 4) != 0) {
                str2 = null;
            }
            if ((i12 & 8) != 0) {
                num = null;
            }
            if ((i12 & 16) != 0) {
                num2 = null;
            }
            if ((i12 & 32) != 0) {
                z11 = false;
            }
            if ((i12 & 64) != 0) {
                str3 = null;
            }
            return payApi.createOrder(str, i11, str2, num, num2, z11, str3);
        }
    }
}
