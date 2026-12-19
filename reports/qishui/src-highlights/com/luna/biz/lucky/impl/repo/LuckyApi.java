package com.luna.biz.lucky.impl.repo;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Url;
import com.luna.biz.lucky.api.CommercialTaskDoActionResponse;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aJ\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\fH'J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000fH'J\"\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u0005\u001a\u00020\u000fH'J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000fH'J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u0003H'J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0019H'¨\u0006\u001b"}, d2 = {"Lcom/luna/biz/lucky/impl/repo/LuckyApi;", "", "luckyTaskFlipCard", "Lio/reactivex/Observable;", "Lcom/luna/biz/lucky/impl/repo/FlipCardResponse;", "request", "Lcom/luna/biz/lucky/impl/repo/FlipCardRequest;", "luckyAckTime", "Lcom/luna/biz/lucky/impl/repo/AckTimeResponse;", "Lcom/luna/biz/lucky/impl/repo/AckTimeRequest;", "luckyAckCount", "Lcom/luna/biz/lucky/impl/repo/AckCountResponse;", "Lcom/luna/biz/lucky/impl/repo/AckCountRequest;", "luckyTaskGuide", "Lcom/luna/biz/lucky/impl/repo/GuideDoActionResponse;", "Lcom/luna/biz/lucky/impl/repo/GuideDoActionRequest;", "luckyTaskDoAction", "Lcom/luna/biz/lucky/api/CommercialTaskDoActionResponse;", "url", "", "luckyFallbackAdDoAction", "getWidget", "Lcom/luna/biz/lucky/impl/repo/GetWidgetResponse;", "rtaTransfer", "Lcom/luna/biz/lucky/impl/repo/RtaTransferResponse;", "Lcom/luna/biz/lucky/impl/repo/RtaTransferRequest;", "Companion", "biz-lucky-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface LuckyApi {
    @GET("/luna/treasure/task/widget")
    @NotNull
    Observable<GetWidgetResponse> getWidget();

    @POST("/luna/treasure/business/ack_count")
    @NotNull
    Observable<AckCountResponse> luckyAckCount(@Body @NotNull AckCountRequest request);

    @POST("/luna/treasure/business/ack_time")
    @NotNull
    Observable<AckTimeResponse> luckyAckTime(@Body @NotNull AckTimeRequest request);

    @POST("/luna/treasure/task/fallback/do_action")
    @NotNull
    Observable<GuideDoActionResponse> luckyFallbackAdDoAction(@Body @NotNull GuideDoActionRequest request);

    @POST
    @NotNull
    Observable<CommercialTaskDoActionResponse> luckyTaskDoAction(@Url @NotNull String url, @Body @NotNull GuideDoActionRequest request);

    @POST("/luna/treasure/task/flip_card/do_action")
    @NotNull
    Observable<FlipCardResponse> luckyTaskFlipCard(@Body @NotNull FlipCardRequest request);

    @POST("/luna/treasure/task/guide/do_action")
    @NotNull
    Observable<GuideDoActionResponse> luckyTaskGuide(@Body @NotNull GuideDoActionRequest request);

    @POST("/luna/treasure/rta/transfer")
    @NotNull
    Observable<RtaTransferResponse> rtaTransfer(@Body @NotNull RtaTransferRequest request);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/luna/biz/lucky/impl/repo/LuckyApi$Companion;", "", "<init>", "()V", "API_TREASURE_TASK_FLIP_CARD", "", "API_TREASURE_ACK_TIME", "API_TREASURE_ACK_COUNT", "API_TREASURE_TASK_GUIDE", "API_TREASURE_FALLBACK_AD_DO_ACTION", "API_TREASURE_GET_WIDGET", "API_TREASURE_RTA_TRANSFER", "biz-lucky-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f134340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f134341b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f134341b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 60707).isSupported) {
                f134340a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f134341b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 60708).isSupported;
            }
        }
    }
}
