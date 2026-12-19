package com.luna.biz.comment.comment.publisher.data.sticker.net;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.google.gson.annotations.SerializedName;
import com.luna.common.tea.json.KeepElement;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b`\u0018\u0000 \u00192\u00020\u0001:\b\u0019\u001a\u001b\u001c\u001d\u001e\u001f J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\fH'J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000fH'J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0012H'J\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0015H'J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0018H'¨\u0006!"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi;", "", "getCollectionList", "Lio/reactivex/Observable;", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerCollectionListResponse;", "request", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$CollectionListRequest;", "getResources", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerResourcesResponse;", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$ResourcesRequest;", "createStickers", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerCreateResponse;", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$CreateStickerRequest;", "collectSticker", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerCollectResponse;", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$CollectStickerRequest;", "topStickers", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerTopResponse;", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$TopStickerRequest;", "getSimilarStickers", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerSimilarResponse;", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$SimilarStickerRequest;", "getSubscribeDetail", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerSubscribeDetailResponse;", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$SubscribeDetailRequest;", "Companion", "SubscribeDetailRequest", "SimilarStickerRequest", "CollectStickerRequest", "TopStickerRequest", "CreateStickerRequest", "CollectionListRequest", "ResourcesRequest", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface StickerApi {
    @POST("/luna/sticker/collect")
    @NotNull
    Observable<StickerCollectResponse> collectSticker(@Body @NotNull CollectStickerRequest request);

    @POST("/luna/sticker/create")
    @NotNull
    Observable<StickerCreateResponse> createStickers(@Body @NotNull CreateStickerRequest request);

    @POST("/luna/sticker/collection_list")
    @NotNull
    Observable<StickerCollectionListResponse> getCollectionList(@Body @NotNull CollectionListRequest request);

    @POST("/luna/sticker/resources")
    @NotNull
    Observable<StickerResourcesResponse> getResources(@Body @NotNull ResourcesRequest request);

    @POST("/luna/sticker/similar")
    @NotNull
    Observable<StickerSimilarResponse> getSimilarStickers(@Body @NotNull SimilarStickerRequest request);

    @POST("/luna/sticker/subscribe_detail")
    @NotNull
    Observable<StickerSubscribeDetailResponse> getSubscribeDetail(@Body @NotNull SubscribeDetailRequest request);

    @POST("/luna/sticker/top")
    @NotNull
    Observable<StickerTopResponse> topStickers(@Body @NotNull TopStickerRequest request);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$Companion;", "", "<init>", "()V", "GET_COLLECTION_LIST", "", "GET_RESOURCES", "CREATE_STICKER", "COLLECT_STICKER", "TOP_STICKER", "SIMILAR_STICKER", "SUBSCRIBE_DETAIL", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f117660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f117661b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f117661b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 27917).isSupported) {
                f117660a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f117661b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 27918).isSupported;
            }
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$SubscribeDetailRequest;", "Lcom/luna/common/tea/json/KeepElement;", "id", "", "type", "", "<init>", "(Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getType", "()I", "component1", "component2", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SubscribeDetailRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("id")
        @NotNull
        public String id;
        public volatile transient Object robustFieldMap;

        @SerializedName("type")
        public int type;

        public static /* synthetic */ SubscribeDetailRequest copy$default(SubscribeDetailRequest subscribeDetailRequest, String str, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = subscribeDetailRequest.id;
            }
            if ((i12 & 2) != 0) {
                i11 = subscribeDetailRequest.type;
            }
            return subscribeDetailRequest.copy(str, i11);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getType() {
            return this.type;
        }

        @NotNull
        public final SubscribeDetailRequest copy(@NotNull String id2, int type) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) id2, type, (Object) this, changeQuickRedirect2, false, 27937);
                if (patchProxyResultProxy.isSupported) {
                    return (SubscribeDetailRequest) patchProxyResultProxy.result;
                }
            }
            return new SubscribeDetailRequest(id2, type);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 27935);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof SubscribeDetailRequest)) {
                return false;
            }
            SubscribeDetailRequest subscribeDetailRequest = (SubscribeDetailRequest) other;
            return Intrinsics.areEqual(this.id, subscribeDetailRequest.id) && this.type == subscribeDetailRequest.type;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27934);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (this.id.hashCode() * 31) + this.type;
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27936);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "SubscribeDetailRequest(id=" + this.id + ", type=" + this.type + ')';
        }

        public SubscribeDetailRequest(@NotNull String str, int i11) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, (Object) this, changeQuickRedirect2, false, 27938).isSupported) {
                this.id = str;
                this.type = i11;
            }
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final int getType() {
            return this.type;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$SimilarStickerRequest;", "Lcom/luna/common/tea/json/KeepElement;", "id", "", "uri", "type", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getUri", "getType", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class SimilarStickerRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("id")
        @NotNull
        public String id;
        public volatile transient Object robustFieldMap;

        @SerializedName("type")
        public int type;

        @SerializedName("uri")
        @NotNull
        public String uri;

        public static /* synthetic */ SimilarStickerRequest copy$default(SimilarStickerRequest similarStickerRequest, String str, String str2, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = similarStickerRequest.id;
            }
            if ((i12 & 2) != 0) {
                str2 = similarStickerRequest.uri;
            }
            if ((i12 & 4) != 0) {
                i11 = similarStickerRequest.type;
            }
            return similarStickerRequest.copy(str, str2, i11);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUri() {
            return this.uri;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getType() {
            return this.type;
        }

        @NotNull
        public final SimilarStickerRequest copy(@NotNull String id2, @NotNull String uri, int type) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) id2, (Object) uri, type, (Object) this, changeQuickRedirect2, false, 27932);
                if (patchProxyResultProxy.isSupported) {
                    return (SimilarStickerRequest) patchProxyResultProxy.result;
                }
            }
            return new SimilarStickerRequest(id2, uri, type);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 27930);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof SimilarStickerRequest)) {
                return false;
            }
            SimilarStickerRequest similarStickerRequest = (SimilarStickerRequest) other;
            return Intrinsics.areEqual(this.id, similarStickerRequest.id) && Intrinsics.areEqual(this.uri, similarStickerRequest.uri) && this.type == similarStickerRequest.type;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27929);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (((this.id.hashCode() * 31) + this.uri.hashCode()) * 31) + this.type;
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27931);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "SimilarStickerRequest(id=" + this.id + ", uri=" + this.uri + ", type=" + this.type + ')';
        }

        public SimilarStickerRequest(@NotNull String str, @NotNull String str2, int i11) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) str2, i11, (Object) this, changeQuickRedirect2, false, 27933).isSupported) {
                this.id = str;
                this.uri = str2;
                this.type = i11;
            }
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        @NotNull
        public final String getUri() {
            return this.uri;
        }

        public final int getType() {
            return this.type;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$CollectStickerRequest;", "Lcom/luna/common/tea/json/KeepElement;", "id", "", "type", "", "action", "<init>", "(Ljava/lang/String;II)V", "getId", "()Ljava/lang/String;", "getType", "()I", "getAction", "component1", "component2", "component3", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CollectStickerRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("action")
        public int action;

        @SerializedName("id")
        @NotNull
        public String id;
        public volatile transient Object robustFieldMap;

        @SerializedName("type")
        public int type;

        public static /* synthetic */ CollectStickerRequest copy$default(CollectStickerRequest collectStickerRequest, String str, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                str = collectStickerRequest.id;
            }
            if ((i13 & 2) != 0) {
                i11 = collectStickerRequest.type;
            }
            if ((i13 & 4) != 0) {
                i12 = collectStickerRequest.action;
            }
            return collectStickerRequest.copy(str, i11, i12);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getAction() {
            return this.action;
        }

        @NotNull
        public final CollectStickerRequest copy(@NotNull String id2, int type, int action) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) id2, type, action, (Object) this, changeQuickRedirect2, false, 27911);
                if (patchProxyResultProxy.isSupported) {
                    return (CollectStickerRequest) patchProxyResultProxy.result;
                }
            }
            return new CollectStickerRequest(id2, type, action);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 27909);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectStickerRequest)) {
                return false;
            }
            CollectStickerRequest collectStickerRequest = (CollectStickerRequest) other;
            return Intrinsics.areEqual(this.id, collectStickerRequest.id) && this.type == collectStickerRequest.type && this.action == collectStickerRequest.action;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27907);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (((this.id.hashCode() * 31) + this.type) * 31) + this.action;
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27910);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "CollectStickerRequest(id=" + this.id + ", type=" + this.type + ", action=" + this.action + ')';
        }

        public CollectStickerRequest(@NotNull String str, int i11, int i12) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, i12, (Object) this, changeQuickRedirect2, false, 27908).isSupported) {
                this.id = str;
                this.type = i11;
                this.action = i12;
            }
        }

        @NotNull
        public final String getId() {
            return this.id;
        }

        public final int getType() {
            return this.type;
        }

        public final int getAction() {
            return this.action;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$TopStickerRequest;", "Lcom/luna/common/tea/json/KeepElement;", "ids", "", "", "<init>", "(Ljava/util/List;)V", "getIds", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class TopStickerRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("ids")
        @NotNull
        public List<Long> ids;
        public volatile transient Object robustFieldMap;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TopStickerRequest copy$default(TopStickerRequest topStickerRequest, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = topStickerRequest.ids;
            }
            return topStickerRequest.copy(list);
        }

        @NotNull
        public final List<Long> component1() {
            return this.ids;
        }

        @NotNull
        public final TopStickerRequest copy(@NotNull List<Long> ids) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) ids, (Object) this, changeQuickRedirect2, false, 27941);
                if (patchProxyResultProxy.isSupported) {
                    return (TopStickerRequest) patchProxyResultProxy.result;
                }
            }
            return new TopStickerRequest(ids);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 27940);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            return (other instanceof TopStickerRequest) && Intrinsics.areEqual(this.ids, ((TopStickerRequest) other).ids);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27939);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return this.ids.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27942);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "TopStickerRequest(ids=" + this.ids + ')';
        }

        public TopStickerRequest(@NotNull List<Long> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect2, false, 27943).isSupported) {
                this.ids = list;
            }
        }

        @NotNull
        public final List<Long> getIds() {
            return this.ids;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$CreateStickerRequest;", "Lcom/luna/common/tea/json/KeepElement;", "stickers", "", "Lcom/luna/biz/comment/comment/publisher/data/sticker/net/UploadSticker;", "<init>", "(Ljava/util/List;)V", "getStickers", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CreateStickerRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        @SerializedName("stickers")
        @NotNull
        public List<UploadSticker> stickers;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ CreateStickerRequest copy$default(CreateStickerRequest createStickerRequest, List list, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                list = createStickerRequest.stickers;
            }
            return createStickerRequest.copy(list);
        }

        @NotNull
        public final List<UploadSticker> component1() {
            return this.stickers;
        }

        @NotNull
        public final CreateStickerRequest copy(@NotNull List<UploadSticker> stickers) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) stickers, (Object) this, changeQuickRedirect2, false, 27919);
                if (patchProxyResultProxy.isSupported) {
                    return (CreateStickerRequest) patchProxyResultProxy.result;
                }
            }
            return new CreateStickerRequest(stickers);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 27921);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            return (other instanceof CreateStickerRequest) && Intrinsics.areEqual(this.stickers, ((CreateStickerRequest) other).stickers);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27920);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return this.stickers.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27922);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "CreateStickerRequest(stickers=" + this.stickers + ')';
        }

        public CreateStickerRequest(@NotNull List<UploadSticker> list) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect2, false, 27923).isSupported) {
                this.stickers = list;
            }
        }

        @NotNull
        public final List<UploadSticker> getStickers() {
            return this.stickers;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$CollectionListRequest;", "Lcom/luna/common/tea/json/KeepElement;", "cursor", "", "count", "", "<init>", "(Ljava/lang/String;I)V", "getCursor", "()Ljava/lang/String;", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CollectionListRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("count")
        public int count;

        @SerializedName("cursor")
        @NotNull
        public String cursor;
        public volatile transient Object robustFieldMap;

        public static /* synthetic */ CollectionListRequest copy$default(CollectionListRequest collectionListRequest, String str, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = collectionListRequest.cursor;
            }
            if ((i12 & 2) != 0) {
                i11 = collectionListRequest.count;
            }
            return collectionListRequest.copy(str, i11);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCursor() {
            return this.cursor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        @NotNull
        public final CollectionListRequest copy(@NotNull String cursor, int count) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) cursor, count, (Object) this, changeQuickRedirect2, false, 27912);
                if (patchProxyResultProxy.isSupported) {
                    return (CollectionListRequest) patchProxyResultProxy.result;
                }
            }
            return new CollectionListRequest(cursor, count);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 27914);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionListRequest)) {
                return false;
            }
            CollectionListRequest collectionListRequest = (CollectionListRequest) other;
            return Intrinsics.areEqual(this.cursor, collectionListRequest.cursor) && this.count == collectionListRequest.count;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27913);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (this.cursor.hashCode() * 31) + this.count;
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27915);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "CollectionListRequest(cursor=" + this.cursor + ", count=" + this.count + ')';
        }

        public CollectionListRequest(@NotNull String str, int i11) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, (Object) this, changeQuickRedirect2, false, 27916).isSupported) {
                this.cursor = str;
                this.count = i11;
            }
        }

        @NotNull
        public final String getCursor() {
            return this.cursor;
        }

        public final int getCount() {
            return this.count;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/luna/biz/comment/comment/publisher/data/sticker/net/StickerApi$ResourcesRequest;", "Lcom/luna/common/tea/json/KeepElement;", "cursor", "", "count", "", "<init>", "(Ljava/lang/String;I)V", "getCursor", "()Ljava/lang/String;", "getCount", "()I", "component1", "component2", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-comment-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class ResourcesRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("count")
        public int count;

        @SerializedName("cursor")
        @NotNull
        public String cursor;
        public volatile transient Object robustFieldMap;

        public static /* synthetic */ ResourcesRequest copy$default(ResourcesRequest resourcesRequest, String str, int i11, int i12, Object obj) {
            if ((i12 & 1) != 0) {
                str = resourcesRequest.cursor;
            }
            if ((i12 & 2) != 0) {
                i11 = resourcesRequest.count;
            }
            return resourcesRequest.copy(str, i11);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCursor() {
            return this.cursor;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        @NotNull
        public final ResourcesRequest copy(@NotNull String cursor, int count) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) cursor, count, (Object) this, changeQuickRedirect2, false, 27924);
                if (patchProxyResultProxy.isSupported) {
                    return (ResourcesRequest) patchProxyResultProxy.result;
                }
            }
            return new ResourcesRequest(cursor, count);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 27926);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof ResourcesRequest)) {
                return false;
            }
            ResourcesRequest resourcesRequest = (ResourcesRequest) other;
            return Intrinsics.areEqual(this.cursor, resourcesRequest.cursor) && this.count == resourcesRequest.count;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27925);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (this.cursor.hashCode() * 31) + this.count;
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 27927);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "ResourcesRequest(cursor=" + this.cursor + ", count=" + this.count + ')';
        }

        public ResourcesRequest(@NotNull String str, int i11) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, (Object) this, changeQuickRedirect2, false, 27928).isSupported) {
                this.cursor = str;
                this.count = i11;
            }
        }

        @NotNull
        public final String getCursor() {
            return this.cursor;
        }

        public final int getCount() {
            return this.count;
        }
    }
}
