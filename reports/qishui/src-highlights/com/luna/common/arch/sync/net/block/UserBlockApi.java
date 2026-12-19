package com.luna.common.arch.sync.net.block;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.DELETE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.luna.common.arch.sync.net.BlockUserResponse;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\fH'J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u0010H'J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u000f\u001a\u00020\u0010H'¨\u0006\u0013"}, d2 = {"Lcom/luna/common/arch/sync/net/block/UserBlockApi;", "", "addBlock", "Lio/reactivex/Observable;", "Lcom/luna/common/arch/sync/net/BlockUserResponse;", "toUserId", "", "cancelBlock", "getBlockUserList", "Lcom/luna/common/arch/sync/net/block/UserBlockListResponse;", "cursor", "count", "", "addBlockV2", "Lcom/luna/common/arch/sync/net/block/BlockOrCancelBlockResponse;", "blockItems", "Lcom/luna/common/arch/sync/net/block/BlockRequest;", "cancelBlockV2", "Companion", "common-arch_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UserBlockApi {
    @FormUrlEncoded
    @POST("/luna/me/block")
    @NotNull
    Observable<BlockUserResponse> addBlock(@Field("to_user_id") @NotNull String toUserId);

    @POST("/luna/me/block_v2")
    @NotNull
    Observable<BlockOrCancelBlockResponse> addBlockV2(@Body @NotNull BlockRequest blockItems);

    @DELETE("/luna/me/block")
    @NotNull
    Observable<BlockUserResponse> cancelBlock(@Query("to_user_id") @NotNull String toUserId);

    @POST("/luna/me/block_v2/cancel")
    @NotNull
    Observable<BlockOrCancelBlockResponse> cancelBlockV2(@Body @NotNull BlockRequest blockItems);

    @GET("/luna/me/block/list")
    @NotNull
    Observable<UserBlockListResponse> getBlockUserList(@Query("cursor") @NotNull String cursor, @Query("count") int count);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/luna/common/arch/sync/net/block/UserBlockApi$Companion;", "", "<init>", "()V", "API_BLOCK_USER", "", "API_GET_BLOCK_USERS", "API_BLOCK_USER_V2", "API_CANCEL_BLOCK_V2", "common-arch_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f181635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f181636b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f181636b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 168108).isSupported) {
                f181635a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f181636b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 168109).isSupported;
            }
        }
    }
}
