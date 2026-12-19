package com.luna.biz.listentogether.repo;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\fH'J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000fH'J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0012H'J\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0015H'¨\u0006\u0017"}, d2 = {"Lcom/luna/biz/listentogether/repo/IListenTogetherApi;", "", "createRoom", "Lio/reactivex/Observable;", "Lcom/luna/biz/listentogether/repo/CreateLTRoomResponse;", "data", "Lcom/luna/biz/listentogether/repo/CreateLTRoomRequestParams;", "rejectJoinRoom", "Lcom/luna/biz/listentogether/repo/RejectJoinLTRoomResponse;", "Lcom/luna/biz/listentogether/repo/RejectJoinLTRoomRequestParams;", "getRecentRooms", "Lcom/luna/biz/listentogether/repo/GetUserRecentRoomsResponse;", "Lcom/luna/biz/listentogether/repo/GetUserRecentRoomsRequestParams;", "getRoomInfo", "Lcom/luna/biz/listentogether/repo/GetRoomInfoResponse;", "Lcom/luna/biz/listentogether/repo/GetRoomInfoRequestParams;", "sendInvite", "Lcom/luna/biz/listentogether/repo/SendInvitePushResponse;", "Lcom/luna/biz/listentogether/repo/SendInvitePushRequestParams;", "getGuidance", "Lcom/luna/biz/listentogether/repo/GetGuidanceResponse;", "Lcom/luna/biz/listentogether/repo/GetGuidanceRequestParams;", "Companion", "biz-listen-together-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IListenTogetherApi {
    @POST("/luna/social/mate/room/create")
    @NotNull
    Observable<CreateLTRoomResponse> createRoom(@Body @NotNull CreateLTRoomRequestParams data);

    @POST("/luna/social/mate/guidance")
    @NotNull
    Observable<GetGuidanceResponse> getGuidance(@Body @NotNull GetGuidanceRequestParams data);

    @POST("/luna/social/mate/room/user_recent")
    @NotNull
    Observable<GetUserRecentRoomsResponse> getRecentRooms(@Body @NotNull GetUserRecentRoomsRequestParams data);

    @POST("/luna/social/mate/room/info")
    @NotNull
    Observable<GetRoomInfoResponse> getRoomInfo(@Body @NotNull GetRoomInfoRequestParams data);

    @POST("/luna/social/mate/room/reject_join")
    @NotNull
    Observable<RejectJoinLTRoomResponse> rejectJoinRoom(@Body @NotNull RejectJoinLTRoomRequestParams data);

    @POST("/luna/social/mate/room/invite_push")
    @NotNull
    Observable<SendInvitePushResponse> sendInvite(@Body @NotNull SendInvitePushRequestParams data);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/luna/biz/listentogether/repo/IListenTogetherApi$Companion;", "", "<init>", "()V", "API_CREATE_ROOM", "", "API_REJECT_JOIN_ROOM", "API_GET_RECENT_ROOMS", "API_GET_ROOM_INFO", "API_SEND_INVITE", "API_GUIDANCE", "biz-listen-together-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f132590a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f132591b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f132591b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 56551).isSupported) {
                f132590a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f132591b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 56552).isSupported;
            }
        }
    }
}
