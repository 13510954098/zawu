package com.luna.biz.me.user.net;

import androidx.compose.runtime.internal.StabilityInferred;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.gson.annotations.SerializedName;
import com.luna.common.arch.ai.NetCommerceBlockPattern;
import com.luna.common.arch.ai.NetHarResult;
import com.luna.common.arch.entity.reco.RecoSessionInfo;
import com.luna.common.arch.entity.reco.RecoSessionMediaPlayInfo;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u0000 \u00172\u00020\u0001:\u0005\u0017\u0018\u0019\u001a\u001bJ$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'J\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\n\u001a\u00020\u000bH'J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u0003H'J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\n\u001a\u00020\u0010H'J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\n\u001a\u00020\u0013H'J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00032\b\b\u0001\u0010\n\u001a\u00020\u0016H'¨\u0006\u001c"}, d2 = {"Lcom/luna/biz/me/user/net/UserApi;", "", "getUserInfo", "Lio/reactivex/Observable;", "Lcom/luna/biz/me/user/net/GetUserResponse;", "userId", "", "secUid", "getMeMusicWall", "Lcom/luna/biz/me/user/net/NetGetMyMusicWallResponse;", "request", "Lcom/luna/biz/me/user/net/UserApi$GetMyMusicWallRequest;", "getMusicWallSettings", "Lcom/luna/biz/me/user/net/GetMusicWallSettingsResponse;", "getMeFriendRankings", "Lcom/luna/biz/me/user/net/NetMeFriendRankingResponse;", "Lcom/luna/biz/me/user/net/UserApi$GetMeFriendRankingsRequest;", "getUserMusicWall", "Lcom/luna/biz/me/user/net/NetGetUserMusicWallResponse;", "Lcom/luna/biz/me/user/net/UserApi$GetUserMusicWallRequest;", "getMeListenStats", "Lcom/luna/biz/me/user/net/ListenStatsResponse;", "Lcom/luna/biz/me/user/net/ListenStatsRequest;", "Companion", "GetMyMusicWallRequest", "GetUserMusicWallRequest", "FeedMusicWallExtra", "GetMeFriendRankingsRequest", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface UserApi {
    @POST("/luna/me/friend_rankings")
    @NotNull
    Observable<NetMeFriendRankingResponse> getMeFriendRankings(@Body @NotNull GetMeFriendRankingsRequest request);

    @POST("/luna/me/listen_stats")
    @NotNull
    Observable<ListenStatsResponse> getMeListenStats(@Body @NotNull ListenStatsRequest request);

    @POST("/luna/me/music_wall")
    @NotNull
    Observable<NetGetMyMusicWallResponse> getMeMusicWall(@Body @NotNull GetMyMusicWallRequest request);

    @GET("/luna/me/music_wall/settings")
    @NotNull
    Observable<GetMusicWallSettingsResponse> getMusicWallSettings();

    @GET("/luna/user/info")
    @NotNull
    Observable<GetUserResponse> getUserInfo(@Query("user_id") @NotNull String userId, @Query("sec_uid") @Nullable String secUid);

    @POST("/luna/user/music_wall")
    @NotNull
    Observable<NetGetUserMusicWallResponse> getUserMusicWall(@Body @NotNull GetUserMusicWallRequest request);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/luna/biz/me/user/net/UserApi$Companion;", "", "<init>", "()V", "PARA_USER_ID", "", "PARA_SEC_UID", "API_GET_USER_INFO", "API_MUSIC_WALL", "API_GET_ME_MUSIC_WALL", "API_GET_MUSIC_WALL_SETTINGS", "API_GET_ME_FRIEND_RANKING", "API_POST_ME_LISTEN_STATS", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f146172a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f146173b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f146173b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 81507).isSupported) {
                f146172a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f146173b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 81508).isSupported;
            }
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J5\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, d2 = {"Lcom/luna/biz/me/user/net/UserApi$GetMyMusicWallRequest;", "", "feedMusicWallExtra", "Lcom/luna/biz/me/user/net/UserApi$FeedMusicWallExtra;", "abParam", "", "recentRankingsVersion", "schemaExtra", "<init>", "(Lcom/luna/biz/me/user/net/UserApi$FeedMusicWallExtra;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFeedMusicWallExtra", "()Lcom/luna/biz/me/user/net/UserApi$FeedMusicWallExtra;", "getAbParam", "()Ljava/lang/String;", "getRecentRankingsVersion", "getSchemaExtra", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", TTDownloadField.TT_HASHCODE, "", "toString", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GetMyMusicWallRequest {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static ChangeQuickRedirect f146183e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("feed_music_wall_extra")
        @NotNull
        private final FeedMusicWallExtra f146184a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("ab_param")
        @NotNull
        private final String f146185b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("recent_rankings_version")
        @Nullable
        private final String f146186c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("schema_extra")
        @Nullable
        private final String f146187d;

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect = f146183e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 81520);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetMyMusicWallRequest)) {
                return false;
            }
            GetMyMusicWallRequest getMyMusicWallRequest = (GetMyMusicWallRequest) other;
            return Intrinsics.areEqual(this.f146184a, getMyMusicWallRequest.f146184a) && Intrinsics.areEqual(this.f146185b, getMyMusicWallRequest.f146185b) && Intrinsics.areEqual(this.f146186c, getMyMusicWallRequest.f146186c) && Intrinsics.areEqual(this.f146187d, getMyMusicWallRequest.f146187d);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect = f146183e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81519);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            int iHashCode = ((this.f146184a.hashCode() * 31) + this.f146185b.hashCode()) * 31;
            String str = this.f146186c;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f146187d;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect = f146183e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81522);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "GetMyMusicWallRequest(feedMusicWallExtra=" + this.f146184a + ", abParam=" + this.f146185b + ", recentRankingsVersion=" + this.f146186c + ", schemaExtra=" + this.f146187d + ')';
        }

        public GetMyMusicWallRequest(@NotNull FeedMusicWallExtra feedMusicWallExtra, @NotNull String str, @Nullable String str2, @Nullable String str3) {
            ChangeQuickRedirect changeQuickRedirect = f146183e;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) feedMusicWallExtra, (Object) str, (Object) str2, (Object) str3, (Object) this, changeQuickRedirect, false, 81521).isSupported) {
                this.f146184a = feedMusicWallExtra;
                this.f146185b = str;
                this.f146186c = str2;
                this.f146187d = str3;
            }
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0018"}, d2 = {"Lcom/luna/biz/me/user/net/UserApi$GetUserMusicWallRequest;", "", "userId", "", "feedMusicWallExtra", "Lcom/luna/biz/me/user/net/UserApi$FeedMusicWallExtra;", "abParam", "<init>", "(Ljava/lang/String;Lcom/luna/biz/me/user/net/UserApi$FeedMusicWallExtra;Ljava/lang/String;)V", "getUserId", "()Ljava/lang/String;", "getFeedMusicWallExtra", "()Lcom/luna/biz/me/user/net/UserApi$FeedMusicWallExtra;", "getAbParam", "component1", "component2", "component3", "copy", "equals", "", "other", TTDownloadField.TT_HASHCODE, "", "toString", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GetUserMusicWallRequest {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static ChangeQuickRedirect f146188d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("user_id")
        @NotNull
        private final String f146189a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("feed_music_wall_extra")
        @NotNull
        private final FeedMusicWallExtra f146190b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("ab_param")
        @NotNull
        private final String f146191c;

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect = f146188d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 81526);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetUserMusicWallRequest)) {
                return false;
            }
            GetUserMusicWallRequest getUserMusicWallRequest = (GetUserMusicWallRequest) other;
            return Intrinsics.areEqual(this.f146189a, getUserMusicWallRequest.f146189a) && Intrinsics.areEqual(this.f146190b, getUserMusicWallRequest.f146190b) && Intrinsics.areEqual(this.f146191c, getUserMusicWallRequest.f146191c);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect = f146188d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81525);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (((this.f146189a.hashCode() * 31) + this.f146190b.hashCode()) * 31) + this.f146191c.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect = f146188d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81528);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "GetUserMusicWallRequest(userId=" + this.f146189a + ", feedMusicWallExtra=" + this.f146190b + ", abParam=" + this.f146191c + ')';
        }

        public GetUserMusicWallRequest(@NotNull String str, @NotNull FeedMusicWallExtra feedMusicWallExtra, @NotNull String str2) {
            ChangeQuickRedirect changeQuickRedirect = f146188d;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) feedMusicWallExtra, (Object) str2, (Object) this, changeQuickRedirect, false, 81524).isSupported) {
                this.f146189a = str;
                this.f146190b = feedMusicWallExtra;
                this.f146191c = str2;
            }
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0017\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0016\b\u0002\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\tHÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R,\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006#"}, d2 = {"Lcom/luna/biz/me/user/net/UserApi$FeedMusicWallExtra;", "", "har", "Lcom/luna/common/arch/ai/NetHarResult;", "commerceBlockPattern", "Lcom/luna/common/arch/ai/NetCommerceBlockPattern;", "recoSessionInfo", "Lcom/luna/common/arch/entity/reco/RecoSessionInfo;", "recentPlayInfo", "", "", "Lcom/luna/common/arch/entity/reco/RecoSessionMediaPlayInfo;", "<init>", "(Lcom/luna/common/arch/ai/NetHarResult;Lcom/luna/common/arch/ai/NetCommerceBlockPattern;Lcom/luna/common/arch/entity/reco/RecoSessionInfo;Ljava/util/Map;)V", "getHar", "()Lcom/luna/common/arch/ai/NetHarResult;", "getCommerceBlockPattern", "()Lcom/luna/common/arch/ai/NetCommerceBlockPattern;", "getRecoSessionInfo", "()Lcom/luna/common/arch/entity/reco/RecoSessionInfo;", "getRecentPlayInfo", "()Ljava/util/Map;", "setRecentPlayInfo", "(Ljava/util/Map;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", TTDownloadField.TT_HASHCODE, "", "toString", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class FeedMusicWallExtra {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static ChangeQuickRedirect f146174e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("har")
        @Nullable
        private final NetHarResult f146175a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("commerce_block_pattern")
        @Nullable
        private final NetCommerceBlockPattern f146176b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("reco_session_info")
        @Nullable
        private final RecoSessionInfo f146177c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("recent_play_info")
        @Nullable
        private Map<String, RecoSessionMediaPlayInfo> f146178d;

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect = f146174e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 81510);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof FeedMusicWallExtra)) {
                return false;
            }
            FeedMusicWallExtra feedMusicWallExtra = (FeedMusicWallExtra) other;
            return Intrinsics.areEqual(this.f146175a, feedMusicWallExtra.f146175a) && Intrinsics.areEqual(this.f146176b, feedMusicWallExtra.f146176b) && Intrinsics.areEqual(this.f146177c, feedMusicWallExtra.f146177c) && Intrinsics.areEqual(this.f146178d, feedMusicWallExtra.f146178d);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect = f146174e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81509);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            NetHarResult netHarResult = this.f146175a;
            int iHashCode = (netHarResult == null ? 0 : netHarResult.hashCode()) * 31;
            NetCommerceBlockPattern netCommerceBlockPattern = this.f146176b;
            int iHashCode2 = (iHashCode + (netCommerceBlockPattern == null ? 0 : netCommerceBlockPattern.hashCode())) * 31;
            RecoSessionInfo recoSessionInfo = this.f146177c;
            int iHashCode3 = (iHashCode2 + (recoSessionInfo == null ? 0 : recoSessionInfo.hashCode())) * 31;
            Map<String, RecoSessionMediaPlayInfo> map = this.f146178d;
            return iHashCode3 + (map != null ? map.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect = f146174e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81513);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "FeedMusicWallExtra(har=" + this.f146175a + ", commerceBlockPattern=" + this.f146176b + ", recoSessionInfo=" + this.f146177c + ", recentPlayInfo=" + this.f146178d + ')';
        }

        public FeedMusicWallExtra(@Nullable NetHarResult netHarResult, @Nullable NetCommerceBlockPattern netCommerceBlockPattern, @Nullable RecoSessionInfo recoSessionInfo, @Nullable Map<String, RecoSessionMediaPlayInfo> map) {
            ChangeQuickRedirect changeQuickRedirect = f146174e;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) netHarResult, (Object) netCommerceBlockPattern, (Object) recoSessionInfo, (Object) map, (Object) this, changeQuickRedirect, false, 81511).isSupported) {
                this.f146175a = netHarResult;
                this.f146176b = netCommerceBlockPattern;
                this.f146177c = recoSessionInfo;
                this.f146178d = map;
            }
        }
    }

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/luna/biz/me/user/net/UserApi$GetMeFriendRankingsRequest;", "", "version", "", "cursor", "count", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getVersion", "()Ljava/lang/String;", "getCursor", "getCount", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", TTDownloadField.TT_HASHCODE, "toString", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class GetMeFriendRankingsRequest {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static ChangeQuickRedirect f146179d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("version")
        @NotNull
        private final String f146180a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("cursor")
        @Nullable
        private final String f146181b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("count")
        private final int f146182c;

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect = f146179d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 81515);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof GetMeFriendRankingsRequest)) {
                return false;
            }
            GetMeFriendRankingsRequest getMeFriendRankingsRequest = (GetMeFriendRankingsRequest) other;
            return Intrinsics.areEqual(this.f146180a, getMeFriendRankingsRequest.f146180a) && Intrinsics.areEqual(this.f146181b, getMeFriendRankingsRequest.f146181b) && this.f146182c == getMeFriendRankingsRequest.f146182c;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect = f146179d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81514);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            int iHashCode = this.f146180a.hashCode() * 31;
            String str = this.f146181b;
            return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.f146182c;
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect = f146179d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 81517);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "GetMeFriendRankingsRequest(version=" + this.f146180a + ", cursor=" + this.f146181b + ", count=" + this.f146182c + ')';
        }

        public GetMeFriendRankingsRequest(@NotNull String str, @Nullable String str2, int i11) {
            ChangeQuickRedirect changeQuickRedirect = f146179d;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, i11, (Object) this, changeQuickRedirect, false, 81518).isSupported) {
                this.f146180a = str;
                this.f146181b = str2;
                this.f146182c = i11;
            }
        }
    }
}
