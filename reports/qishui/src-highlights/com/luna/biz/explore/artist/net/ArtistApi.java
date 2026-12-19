package com.luna.biz.explore.artist.net;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.luna.biz.explore.net.ArtistDetailResponse;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017J$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\u0006H'J\"\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\n\u001a\u00020\u000bH'J\"\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000e2\b\b\u0001\u0010\n\u001a\u00020\u000fH'J.\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u00062\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0013\u001a\u00020\u0014H'J\u0018\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'¨\u0006\u0018"}, d2 = {"Lcom/luna/biz/explore/artist/net/ArtistApi;", "", "getArtistDetail", "Lio/reactivex/Observable;", "Lcom/luna/biz/explore/net/ArtistDetailResponse;", "artistId", "", "userId", "getArtistTracks", "Lcom/luna/biz/explore/artist/net/ArtistTrackResponse;", "request", "Lcom/luna/biz/explore/artist/net/ArtistTrackRequest;", "searchArtistTracks", "Lcom/luna/biz/explore/artist/net/ArtistTrackSearchResponse;", "", "Lcom/luna/biz/explore/artist/net/ArtistTrackSearchRequest;", "getArtistAlbums", "Lcom/luna/biz/explore/artist/net/ArtistAlbumResponse;", "cursor", "count", "", "getArtistProfile", "Lcom/luna/biz/explore/artist/net/ArtistProfileResponse;", "Companion", "biz-explore-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface ArtistApi {
    @GET("/luna/artists/{artist_id}/albums")
    @NotNull
    Observable<ArtistAlbumResponse> getArtistAlbums(@Path("artist_id") @NotNull String artistId, @Query("cursor") @Nullable String cursor, @Query("count") int count);

    @GET("/luna/artists/{artist_id}")
    @NotNull
    Observable<ArtistDetailResponse> getArtistDetail(@Path("artist_id") @NotNull String artistId, @Query("user_id") @Nullable String userId);

    @GET("/luna/artist/profile")
    @NotNull
    Observable<ArtistProfileResponse> getArtistProfile(@Query("artist_id") @NotNull String artistId);

    @POST("/luna/artists/{artist_id}/tracks")
    @NotNull
    Observable<ArtistTrackResponse> getArtistTracks(@Path("artist_id") @NotNull String artistId, @Body @NotNull ArtistTrackRequest request);

    @POST("/luna/artists/{artist_id}/tracks/search")
    @NotNull
    Observable<ArtistTrackSearchResponse> searchArtistTracks(@Path("artist_id") long artistId, @Body @NotNull ArtistTrackSearchRequest request);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/luna/biz/explore/artist/net/ArtistApi$Companion;", "", "<init>", "()V", "PATH_ARTIST_ID", "", "API_ARTIST_DETAIL", "API_ARTIST_PROFILE", "API_ARTIST_TRACKS", "API_ARTIST_ALBUM", "PARA_ARTIST_ID", "PARA_USER_ID", "biz-explore-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f125002a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f125003b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f125003b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 42936).isSupported) {
                f125002a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f125003b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 42937).isSupported;
            }
        }
    }
}
