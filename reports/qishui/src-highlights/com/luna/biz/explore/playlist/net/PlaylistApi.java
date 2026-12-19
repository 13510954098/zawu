package com.luna.biz.explore.playlist.net;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.ies.sdk.widgets.priority.PriorityModule;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.MaxLength;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.gson.annotations.SerializedName;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.luna.biz.playing.entity.NetFeedExtra;
import com.luna.common.arch.ai.NetCommerceBlockPattern;
import com.luna.common.arch.ai.NetHarResult;
import com.luna.common.arch.net.entity.track.NetMediaPlayed;
import com.luna.common.arch.net.feedparams.NetFeedPlayerInfoParam;
import com.luna.common.arch.sync.net.NetMedia;
import com.luna.common.tea.json.KeepElement;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\bf\u0018\u0000 02\u00020\u0001:\n0123456789J\"\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH'J\u0018\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000bH'J\u0018\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u000fH'J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u0012H'JM\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u00162\n\b\u0001\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\b\u0001\u0010\u0018\u001a\u0004\u0018\u00010\u00162\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0016H'¢\u0006\u0002\u0010\u001cJ\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00032\b\b\u0001\u0010\u000e\u001a\u00020\u001fH'J\u001e\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u00032\u000e\b\u0001\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00160#H'J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00032\b\b\u0001\u0010\u000e\u001a\u00020&H'J\u0018\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00032\b\b\u0001\u0010\u0005\u001a\u00020)H'J\u0018\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00032\b\b\u0001\u0010\u0005\u001a\u00020,H'J\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00032\b\b\u0001\u0010\u0005\u001a\u00020/H'¨\u0006:"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi;", "", "getPlaylistDetail", "Lio/reactivex/Observable;", "Lcom/luna/biz/explore/playlist/net/PlaylistDetailResponse;", "request", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistDetailRequest;", "maxLength", "", "getPlaylistRelatedMedia", "Lcom/luna/biz/explore/playlist/net/PlaylistRelatedMediaResponse;", "Lcom/luna/biz/explore/playlist/net/PlaylistRelatedMediaRequest;", "addMediaToPlaylist", "Lcom/luna/biz/explore/playlist/net/AppendPlaylistMediaResponse;", HiAnalyticsConstant.Direction.REQUEST, "Lcom/luna/biz/explore/playlist/net/PlaylistApi$AppMediaToPlaylistRequest;", "deleteMediaFromPlaylist", "Lcom/luna/biz/explore/playlist/net/DeletePlaylistMediaResponse;", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$DeleteMediaFromPlaylistRequest;", "updatePlaylistInfo", "Lcom/luna/biz/explore/playlist/net/UpdatePlaylistResponse;", "playlistId", "", "name", "description", "isPrivate", "", "coverUri", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lio/reactivex/Observable;", "createPlaylist", "Lcom/luna/biz/explore/playlist/net/CreatePlaylistResponse;", "Lcom/luna/biz/explore/playlist/net/CreatePlaylistRequest;", "deletePlaylist", "Lcom/luna/biz/explore/playlist/net/DeletePlaylistResponse;", "playlistIdList", "", "updatePlaylistSort", "Lcom/luna/biz/explore/playlist/net/SortPlaylistTracksResponse;", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$UpdatePlaylistSortRequest;", "updatePlaylistSortType", "Lcom/luna/biz/explore/playlist/net/UpdatePlaylistSortTypeResponse;", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$UpdatePlaylistSortTypeRequest;", "getPlaylistFeedMedia", "Lcom/luna/biz/explore/playlist/net/GetPlaylistFeedMediaV2Response;", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$GetPlaylistFeedMediaRequest;", "searchInPlaylist", "Lcom/luna/biz/explore/playlist/net/PlaylistSearchResponse;", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistSearchRequest;", "Companion", "PlaylistMediaTabQuery", "PlaylistDetailRequest", "FeedPlaylistExtra", "AppMediaToPlaylistRequest", "DeleteMediaFromPlaylistRequest", "UpdatePlaylistSortRequest", "UpdatePlaylistSortTypeRequest", "GetPlaylistFeedMediaRequest", "PlaylistSearchRequest", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface PlaylistApi {
    @POST("/luna/me/playlist/media/append")
    @NotNull
    Observable<AppendPlaylistMediaResponse> addMediaToPlaylist(@Body @NotNull AppMediaToPlaylistRequest req);

    @POST("/luna/me/playlist")
    @NotNull
    Observable<CreatePlaylistResponse> createPlaylist(@Body @NotNull CreatePlaylistRequest req);

    @POST("/luna/me/playlist/media/delete")
    @NotNull
    Observable<DeletePlaylistMediaResponse> deleteMediaFromPlaylist(@Body @NotNull DeleteMediaFromPlaylistRequest req);

    @FormUrlEncoded
    @POST("/luna/me/playlist/delete")
    @NotNull
    Observable<DeletePlaylistResponse> deletePlaylist(@Field("playlist_ids") @NotNull Collection<String> playlistIdList);

    @POST("/luna/playlist/detail")
    @NotNull
    Observable<PlaylistDetailResponse> getPlaylistDetail(@Body @NotNull PlaylistDetailRequest request, @MaxLength int maxLength);

    @POST("/luna/feed/playlist-media")
    @NotNull
    Observable<GetPlaylistFeedMediaV2Response> getPlaylistFeedMedia(@Body @NotNull GetPlaylistFeedMediaRequest request);

    @POST("/luna/playlist/related_media")
    @NotNull
    Observable<PlaylistRelatedMediaResponse> getPlaylistRelatedMedia(@Body @NotNull PlaylistRelatedMediaRequest request);

    @POST("/luna/playlist/search")
    @NotNull
    Observable<PlaylistSearchResponse> searchInPlaylist(@Body @NotNull PlaylistSearchRequest request);

    @FormUrlEncoded
    @POST("/luna/me/playlist/update")
    @NotNull
    Observable<UpdatePlaylistResponse> updatePlaylistInfo(@Field("playlist_id") @NotNull String playlistId, @Field("name") @Nullable String name, @Field("description") @Nullable String description, @Field("is_private") @Nullable Boolean isPrivate, @Field("cover_uri") @Nullable String coverUri);

    @POST("/luna/me/playlist/media/sort")
    @NotNull
    Observable<SortPlaylistTracksResponse> updatePlaylistSort(@Body @NotNull UpdatePlaylistSortRequest req);

    @POST("/luna/me/playlist/update_sort")
    @NotNull
    Observable<UpdatePlaylistSortTypeResponse> updatePlaylistSortType(@Body @NotNull UpdatePlaylistSortTypeRequest request);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$Companion;", "", "<init>", "()V", "API_POST_PLAYLIST_DETAIL", "", "API_POST_PLAYLIST_RELATED_MEDIA", "API_POST_APPEND_MEDIA_TO_PLAYLIST", "API_POST_DELETE_MEDIA_FROM_PLAYLIST", "API_POST_UPDATE_PLAYLIST_INFO", "API_POST_CREATE_PLAYLIST", "API_POST_DELETE_PLAYLIST", "API_POST_PLAYLIST_SORT", "API_POST_UPDATE_PLAYLIST_SORT_TYPE", "API_POST_FEED_PLAYLIST", "API_POST_PLAYLIST_SEARCH", "SENSITIVE_WORD_TYPE_NAME", "SENSITIVE_WORD_TYPE_DESC", "PLAYLIST_START_CURSOR", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f126768a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f126769b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f126769b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 46398).isSupported) {
                f126768a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f126769b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 46399).isSupported;
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÆ\u0003J<\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006\u001e"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistMediaTabQuery;", "Lcom/luna/common/tea/json/KeepElement;", "tabType", "", "cursor", "", "count", "sessionId", "<init>", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "getTabType", "()I", "getCursor", "()Ljava/lang/String;", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSessionId", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistMediaTabQuery;", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PlaylistMediaTabQuery implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("count")
        @Nullable
        public Integer count;

        @SerializedName("cursor")
        @Nullable
        public String cursor;
        public volatile transient Object robustFieldMap;

        @SerializedName("session_id")
        @Nullable
        public String sessionId;

        @SerializedName("tab_type")
        public int tabType;

        public static /* synthetic */ PlaylistMediaTabQuery copy$default(PlaylistMediaTabQuery playlistMediaTabQuery, int i11, String str, Integer num, String str2, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                i11 = playlistMediaTabQuery.tabType;
            }
            if ((i12 & 2) != 0) {
                str = playlistMediaTabQuery.cursor;
            }
            if ((i12 & 4) != 0) {
                num = playlistMediaTabQuery.count;
            }
            if ((i12 & 8) != 0) {
                str2 = playlistMediaTabQuery.sessionId;
            }
            return playlistMediaTabQuery.copy(i11, str, num, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getTabType() {
            return this.tabType;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getCursor() {
            return this.cursor;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getCount() {
            return this.count;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getSessionId() {
            return this.sessionId;
        }

        @NotNull
        public final PlaylistMediaTabQuery copy(int tabType, @Nullable String cursor, @Nullable Integer count, @Nullable String sessionId) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(tabType, (Object) cursor, (Object) count, (Object) sessionId, (Object) this, changeQuickRedirect2, false, 46404);
                if (patchProxyResultProxy.isSupported) {
                    return (PlaylistMediaTabQuery) patchProxyResultProxy.result;
                }
            }
            return new PlaylistMediaTabQuery(tabType, cursor, count, sessionId);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 46406);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaylistMediaTabQuery)) {
                return false;
            }
            PlaylistMediaTabQuery playlistMediaTabQuery = (PlaylistMediaTabQuery) other;
            return this.tabType == playlistMediaTabQuery.tabType && Intrinsics.areEqual(this.cursor, playlistMediaTabQuery.cursor) && Intrinsics.areEqual(this.count, playlistMediaTabQuery.count) && Intrinsics.areEqual(this.sessionId, playlistMediaTabQuery.sessionId);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 46405);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            int i11 = this.tabType * 31;
            String str = this.cursor;
            int iHashCode = (i11 + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.count;
            int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
            String str2 = this.sessionId;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 46408);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "PlaylistMediaTabQuery(tabType=" + this.tabType + ", cursor=" + this.cursor + ", count=" + this.count + ", sessionId=" + this.sessionId + ')';
        }

        public PlaylistMediaTabQuery(int i11, @Nullable String str, @Nullable Integer num, @Nullable String str2) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(i11, (Object) str, (Object) num, (Object) str2, (Object) this, changeQuickRedirect2, false, 46407).isSupported) {
                this.tabType = i11;
                this.cursor = str;
                this.count = num;
                this.sessionId = str2;
            }
        }

        public /* synthetic */ PlaylistMediaTabQuery(int i11, String str, Integer num, String str2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(i11, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? null : num, (i12 & 8) != 0 ? null : str2);
        }

        public final int getTabType() {
            return this.tabType;
        }

        @Nullable
        public final String getCursor() {
            return this.cursor;
        }

        @Nullable
        public final Integer getCount() {
            return this.count;
        }

        @Nullable
        public final String getSessionId() {
            return this.sessionId;
        }
    }

    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001By\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001e\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0016R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0016R\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u0006¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b#\u0010\u0019R\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%¨\u0006&"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistDetailRequest;", "Lcom/luna/common/tea/json/KeepElement;", "playlistId", "", "cursor", "count", "", "type", "feedPlaylistExtra", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$FeedPlaylistExtra;", "sortType", "sessionId", "reverse", "", "abParam", "limitedFreeScene", "tabQueries", "", "Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistMediaTabQuery;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lcom/luna/biz/explore/playlist/net/PlaylistApi$FeedPlaylistExtra;Ljava/lang/Integer;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/util/List;)V", "getPlaylistId", "()Ljava/lang/String;", "getCursor", "getCount", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "getFeedPlaylistExtra", "()Lcom/luna/biz/explore/playlist/net/PlaylistApi$FeedPlaylistExtra;", "getSortType", "getSessionId", "getReverse", "()Z", "getAbParam", "getLimitedFreeScene", "getTabQueries", "()Ljava/util/List;", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class PlaylistDetailRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @Nullable
        public String abParam;

        @Nullable
        public Integer count;

        @Nullable
        public String cursor;

        @NotNull
        public FeedPlaylistExtra feedPlaylistExtra;

        @Nullable
        public Integer limitedFreeScene;

        @NotNull
        public String playlistId;
        public boolean reverse;
        public volatile transient Object robustFieldMap;

        @Nullable
        public String sessionId;

        @Nullable
        public Integer sortType;

        @SerializedName("tab_queries")
        @Nullable
        public List<PlaylistMediaTabQuery> tabQueries;

        @Nullable
        public Integer type;

        public PlaylistDetailRequest(@NotNull String str, @Nullable String str2, @Nullable Integer num, @Nullable Integer num2, @NotNull FeedPlaylistExtra feedPlaylistExtra, @Nullable Integer num3, @Nullable String str3, boolean z11, @Nullable String str4, @Nullable Integer num4, @Nullable List<PlaylistMediaTabQuery> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(new Object[]{str, str2, num, num2, feedPlaylistExtra, num3, str3, new Byte(z11 ? (byte) 1 : (byte) 0), str4, num4, list}, (Object) this, changeQuickRedirect2, false, 46403).isSupported) {
                this.playlistId = str;
                this.cursor = str2;
                this.count = num;
                this.type = num2;
                this.feedPlaylistExtra = feedPlaylistExtra;
                this.sortType = num3;
                this.sessionId = str3;
                this.reverse = z11;
                this.abParam = str4;
                this.limitedFreeScene = num4;
                this.tabQueries = list;
            }
        }

        public /* synthetic */ PlaylistDetailRequest(String str, String str2, Integer num, Integer num2, FeedPlaylistExtra feedPlaylistExtra, Integer num3, String str3, boolean z11, String str4, Integer num4, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, num, num2, feedPlaylistExtra, num3, str3, z11, (i11 & 256) != 0 ? null : str4, num4, (i11 & 1024) != 0 ? null : list);
        }

        @NotNull
        public final String getPlaylistId() {
            return this.playlistId;
        }

        @Nullable
        public final String getCursor() {
            return this.cursor;
        }

        @Nullable
        public final Integer getCount() {
            return this.count;
        }

        @Nullable
        public final Integer getType() {
            return this.type;
        }

        @NotNull
        public final FeedPlaylistExtra getFeedPlaylistExtra() {
            return this.feedPlaylistExtra;
        }

        @Nullable
        public final Integer getSortType() {
            return this.sortType;
        }

        @Nullable
        public final String getSessionId() {
            return this.sessionId;
        }

        public final boolean getReverse() {
            return this.reverse;
        }

        @Nullable
        public final String getAbParam() {
            return this.abParam;
        }

        @Nullable
        public final Integer getLimitedFreeScene() {
            return this.limitedFreeScene;
        }

        @Nullable
        public final List<PlaylistMediaTabQuery> getTabQueries() {
            return this.tabQueries;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$FeedPlaylistExtra;", "Lcom/luna/common/tea/json/KeepElement;", "har", "Lcom/luna/common/arch/ai/NetHarResult;", "commerceBlockPattern", "Lcom/luna/common/arch/ai/NetCommerceBlockPattern;", "<init>", "(Lcom/luna/common/arch/ai/NetHarResult;Lcom/luna/common/arch/ai/NetCommerceBlockPattern;)V", "getHar", "()Lcom/luna/common/arch/ai/NetHarResult;", "getCommerceBlockPattern", "()Lcom/luna/common/arch/ai/NetCommerceBlockPattern;", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class FeedPlaylistExtra implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @Nullable
        public NetCommerceBlockPattern commerceBlockPattern;

        @Nullable
        public NetHarResult har;
        public volatile transient Object robustFieldMap;

        public FeedPlaylistExtra(@Nullable NetHarResult netHarResult, @Nullable NetCommerceBlockPattern netCommerceBlockPattern) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) netHarResult, (Object) netCommerceBlockPattern, (Object) this, changeQuickRedirect2, false, 46401).isSupported) {
                this.har = netHarResult;
                this.commerceBlockPattern = netCommerceBlockPattern;
            }
        }

        @Nullable
        public final NetHarResult getHar() {
            return this.har;
        }

        @Nullable
        public final NetCommerceBlockPattern getCommerceBlockPattern() {
            return this.commerceBlockPattern;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$AppMediaToPlaylistRequest;", "Lcom/luna/common/tea/json/KeepElement;", "playlistId", "", PriorityModule.SCENE_MEDIA, "", "Lcom/luna/common/arch/sync/net/NetMedia;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPlaylistId", "()Ljava/lang/String;", "getMedia", "()Ljava/util/List;", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class AppMediaToPlaylistRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @NotNull
        public List<NetMedia> media;

        @NotNull
        public String playlistId;
        public volatile transient Object robustFieldMap;

        public AppMediaToPlaylistRequest(@NotNull String str, @NotNull List<NetMedia> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) list, (Object) this, changeQuickRedirect2, false, 46397).isSupported) {
                this.playlistId = str;
                this.media = list;
            }
        }

        @NotNull
        public final String getPlaylistId() {
            return this.playlistId;
        }

        @NotNull
        public final List<NetMedia> getMedia() {
            return this.media;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$DeleteMediaFromPlaylistRequest;", "Lcom/luna/common/tea/json/KeepElement;", "playlistId", "", PriorityModule.SCENE_MEDIA, "", "Lcom/luna/common/arch/sync/net/NetMedia;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPlaylistId", "()Ljava/lang/String;", "getMedia", "()Ljava/util/List;", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeleteMediaFromPlaylistRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @NotNull
        public List<NetMedia> media;

        @NotNull
        public String playlistId;
        public volatile transient Object robustFieldMap;

        public DeleteMediaFromPlaylistRequest(@NotNull String str, @NotNull List<NetMedia> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) list, (Object) this, changeQuickRedirect2, false, 46400).isSupported) {
                this.playlistId = str;
                this.media = list;
            }
        }

        @NotNull
        public final String getPlaylistId() {
            return this.playlistId;
        }

        @NotNull
        public final List<NetMedia> getMedia() {
            return this.media;
        }
    }

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$UpdatePlaylistSortRequest;", "Lcom/luna/common/tea/json/KeepElement;", "playlistId", "", PriorityModule.SCENE_MEDIA, "", "Lcom/luna/common/arch/sync/net/NetMedia;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getPlaylistId", "()Ljava/lang/String;", "getMedia", "()Ljava/util/List;", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UpdatePlaylistSortRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @NotNull
        public List<NetMedia> media;

        @NotNull
        public String playlistId;
        public volatile transient Object robustFieldMap;

        public UpdatePlaylistSortRequest(@NotNull String str, @NotNull List<NetMedia> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) list, (Object) this, changeQuickRedirect2, false, 46414).isSupported) {
                this.playlistId = str;
                this.media = list;
            }
        }

        @NotNull
        public final String getPlaylistId() {
            return this.playlistId;
        }

        @NotNull
        public final List<NetMedia> getMedia() {
            return this.media;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$UpdatePlaylistSortTypeRequest;", "Lcom/luna/common/tea/json/KeepElement;", "playlistId", "", "sortType", "", "<init>", "(Ljava/lang/String;I)V", "getPlaylistId", "()Ljava/lang/String;", "getSortType", "()I", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class UpdatePlaylistSortTypeRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @NotNull
        public String playlistId;
        public volatile transient Object robustFieldMap;
        public int sortType;

        public UpdatePlaylistSortTypeRequest(@NotNull String str, int i11) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, (Object) this, changeQuickRedirect2, false, 46415).isSupported) {
                this.playlistId = str;
                this.sortType = i11;
            }
        }

        @NotNull
        public final String getPlaylistId() {
            return this.playlistId;
        }

        public final int getSortType() {
            return this.sortType;
        }
    }

    @Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u001a\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\"\u001a\u0004\b \u0010!R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0012\u001a\u00020\u00138\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$GetPlaylistFeedMediaRequest;", "Lcom/luna/common/tea/json/KeepElement;", "type", "", "count", "", "serverSessionId", "feedSessionId", "playedMedia", "", "Lcom/luna/common/arch/net/entity/track/NetMediaPlayed;", "clickMedia", "Lcom/luna/common/arch/sync/net/NetMedia;", "tabType", "feedExtra", "Lcom/luna/biz/playing/entity/NetFeedExtra;", "playerInfoParam", "Lcom/luna/common/arch/net/feedparams/NetFeedPlayerInfoParam;", "fullMedia", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/luna/common/arch/sync/net/NetMedia;Ljava/lang/Integer;Lcom/luna/biz/playing/entity/NetFeedExtra;Lcom/luna/common/arch/net/feedparams/NetFeedPlayerInfoParam;Z)V", "getType", "()Ljava/lang/String;", "getCount", "()I", "getServerSessionId", "getFeedSessionId", "getPlayedMedia", "()Ljava/util/List;", "getClickMedia", "()Lcom/luna/common/arch/sync/net/NetMedia;", "getTabType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getFeedExtra", "()Lcom/luna/biz/playing/entity/NetFeedExtra;", "getPlayerInfoParam", "()Lcom/luna/common/arch/net/feedparams/NetFeedPlayerInfoParam;", "getFullMedia", "()Z", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class GetPlaylistFeedMediaRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @Nullable
        public NetMedia clickMedia;
        public int count;

        @Nullable
        public NetFeedExtra feedExtra;

        @Nullable
        public String feedSessionId;

        @SerializedName("full_media")
        public boolean fullMedia;

        @NotNull
        public List<NetMediaPlayed> playedMedia;

        @SerializedName("player_info_param")
        @Nullable
        public NetFeedPlayerInfoParam playerInfoParam;
        public volatile transient Object robustFieldMap;

        @Nullable
        public String serverSessionId;

        @SerializedName("tab_type")
        @Nullable
        public Integer tabType;

        @NotNull
        public String type;

        public GetPlaylistFeedMediaRequest(@NotNull String str, int i11, @Nullable String str2, @Nullable String str3, @NotNull List<NetMediaPlayed> list, @Nullable NetMedia netMedia, @Nullable Integer num, @Nullable NetFeedExtra netFeedExtra, @Nullable NetFeedPlayerInfoParam netFeedPlayerInfoParam, boolean z11) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(new Object[]{str, new Integer(i11), str2, str3, list, netMedia, num, netFeedExtra, netFeedPlayerInfoParam, new Byte(z11 ? (byte) 1 : (byte) 0)}, (Object) this, changeQuickRedirect2, false, 46402).isSupported) {
                this.type = str;
                this.count = i11;
                this.serverSessionId = str2;
                this.feedSessionId = str3;
                this.playedMedia = list;
                this.clickMedia = netMedia;
                this.tabType = num;
                this.feedExtra = netFeedExtra;
                this.playerInfoParam = netFeedPlayerInfoParam;
                this.fullMedia = z11;
            }
        }

        @NotNull
        public final String getType() {
            return this.type;
        }

        public final int getCount() {
            return this.count;
        }

        @Nullable
        public final String getServerSessionId() {
            return this.serverSessionId;
        }

        @Nullable
        public final String getFeedSessionId() {
            return this.feedSessionId;
        }

        @NotNull
        public final List<NetMediaPlayed> getPlayedMedia() {
            return this.playedMedia;
        }

        @Nullable
        public final NetMedia getClickMedia() {
            return this.clickMedia;
        }

        @Nullable
        public final Integer getTabType() {
            return this.tabType;
        }

        @Nullable
        public final NetFeedExtra getFeedExtra() {
            return this.feedExtra;
        }

        @Nullable
        public final NetFeedPlayerInfoParam getPlayerInfoParam() {
            return this.playerInfoParam;
        }

        public final boolean getFullMedia() {
            return this.fullMedia;
        }
    }

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0010JF\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0012\u0010\u0010¨\u0006\u001f"}, d2 = {"Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistSearchRequest;", "", "playlistId", "", "query", "sessionId", "sortType", "", "limitedFreeScene", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getPlaylistId", "()Ljava/lang/String;", "getQuery", "getSessionId", "getSortType", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLimitedFreeScene", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/luna/biz/explore/playlist/net/PlaylistApi$PlaylistSearchRequest;", "equals", "", "other", TTDownloadField.TT_HASHCODE, "toString", "biz-explore-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class PlaylistSearchRequest {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static ChangeQuickRedirect f126770f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @SerializedName("playlist_id")
        @NotNull
        private final String f126771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("query")
        @NotNull
        private final String f126772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @SerializedName("session_id")
        @Nullable
        private final String f126773c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @SerializedName("sort_type")
        @Nullable
        private final Integer f126774d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("limited_free_scene")
        @Nullable
        private final Integer f126775e;

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect = f126770f;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 46411);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaylistSearchRequest)) {
                return false;
            }
            PlaylistSearchRequest playlistSearchRequest = (PlaylistSearchRequest) other;
            return Intrinsics.areEqual(this.f126771a, playlistSearchRequest.f126771a) && Intrinsics.areEqual(this.f126772b, playlistSearchRequest.f126772b) && Intrinsics.areEqual(this.f126773c, playlistSearchRequest.f126773c) && Intrinsics.areEqual(this.f126774d, playlistSearchRequest.f126774d) && Intrinsics.areEqual(this.f126775e, playlistSearchRequest.f126775e);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect = f126770f;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 46409);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            int iHashCode = ((this.f126771a.hashCode() * 31) + this.f126772b.hashCode()) * 31;
            String str = this.f126773c;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            Integer num = this.f126774d;
            int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
            Integer num2 = this.f126775e;
            return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect = f126770f;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 46412);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "PlaylistSearchRequest(playlistId=" + this.f126771a + ", query=" + this.f126772b + ", sessionId=" + this.f126773c + ", sortType=" + this.f126774d + ", limitedFreeScene=" + this.f126775e + ')';
        }

        public PlaylistSearchRequest(@NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable Integer num, @Nullable Integer num2) {
            ChangeQuickRedirect changeQuickRedirect = f126770f;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) str3, (Object) num, (Object) num2, (Object) this, changeQuickRedirect, false, 46410).isSupported) {
                this.f126771a = str;
                this.f126772b = str2;
                this.f126773c = str3;
                this.f126774d = num;
                this.f126775e = num2;
            }
        }
    }
}
