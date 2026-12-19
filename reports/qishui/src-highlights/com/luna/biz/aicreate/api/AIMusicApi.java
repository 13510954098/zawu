package com.luna.biz.aicreate.api;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.luna.biz.aicreate.model.req.ApplyTrackRestoreRequest;
import com.luna.biz.aicreate.model.req.ApplyTrackTakeDownRequest;
import com.luna.biz.aicreate.model.req.CheckCreationPermRequest;
import com.luna.biz.aicreate.model.req.DeleteCreationRequest;
import com.luna.biz.aicreate.model.req.GenCreationRequest;
import com.luna.biz.aicreate.model.req.GetClipFragmentsRequest;
import com.luna.biz.aicreate.model.req.GetCreationCenterRequest;
import com.luna.biz.aicreate.model.req.GetCreationListRequest;
import com.luna.biz.aicreate.model.req.GetCreationProgressBySongRequest;
import com.luna.biz.aicreate.model.req.GetCreationProgressRequest;
import com.luna.biz.aicreate.model.req.GetCreationSpecRequest;
import com.luna.biz.aicreate.model.req.GetDyPublishSyncRequest;
import com.luna.biz.aicreate.model.req.GetMvPublishInfoRequest;
import com.luna.biz.aicreate.model.req.GetTakenDownCreationListRequest;
import com.luna.biz.aicreate.model.req.GetWorkProgressRequest;
import com.luna.biz.aicreate.model.req.PrepareSongEditRequest;
import com.luna.biz.aicreate.model.req.PublishCreationRequest;
import com.luna.biz.aicreate.model.req.UpdateCreationRequest;
import com.luna.biz.aicreate.model.resp.ApplyTrackRestoreResponse;
import com.luna.biz.aicreate.model.resp.ApplyTrackTakeDownResponse;
import com.luna.biz.aicreate.model.resp.CheckCreationPermResponse;
import com.luna.biz.aicreate.model.resp.DeleteCreationResponse;
import com.luna.biz.aicreate.model.resp.GenCreationResponse;
import com.luna.biz.aicreate.model.resp.GetClipFragmentsResponse;
import com.luna.biz.aicreate.model.resp.GetCreationCenterResponse;
import com.luna.biz.aicreate.model.resp.GetCreationConfigResponse;
import com.luna.biz.aicreate.model.resp.GetCreationListResponse;
import com.luna.biz.aicreate.model.resp.GetCreationProgressResponse;
import com.luna.biz.aicreate.model.resp.GetCreationSpecResponse;
import com.luna.biz.aicreate.model.resp.GetCreationsBySpecResponse;
import com.luna.biz.aicreate.model.resp.GetDyPublishSyncResponse;
import com.luna.biz.aicreate.model.resp.GetMvPublishInfoResponse;
import com.luna.biz.aicreate.model.resp.GetTakenDownCreationListResponse;
import com.luna.biz.aicreate.model.resp.PrepareSongEditResponse;
import com.luna.biz.aicreate.model.resp.PublishCreationResponse;
import com.luna.biz.aicreate.model.resp.UpdateCreationResponse;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u0000 @2\u00020\u0001:\u0001@J\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0003\u0010\t\u001a\u00020\nH'J\u0018\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\rH'J\u0018\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0010H'J\u0018\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0013H'J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0016H'J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0019H'J\u0018\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001cH'J\u0018\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001eH'J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0005\u001a\u00020 H'J\u0018\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\b\b\u0001\u0010\u0005\u001a\u00020#H'J\u0018\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00032\b\b\u0001\u0010\u0005\u001a\u00020&H'J\u0018\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00032\b\b\u0001\u0010\u0005\u001a\u00020)H'J\u0018\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00032\b\b\u0001\u0010\u0005\u001a\u00020,H'J\u0018\u0010-\u001a\b\u0012\u0004\u0012\u00020.0\u00032\b\b\u0001\u0010\u0005\u001a\u00020/H'J\u0018\u00100\u001a\b\u0012\u0004\u0012\u0002010\u00032\b\b\u0001\u0010\u0005\u001a\u000202H'J\u0018\u00103\u001a\b\u0012\u0004\u0012\u0002040\u00032\b\b\u0001\u0010\u0005\u001a\u000205H'J\u0018\u00106\u001a\b\u0012\u0004\u0012\u0002070\u00032\b\b\u0001\u0010\u0005\u001a\u000208H'J\u0018\u00109\u001a\b\u0012\u0004\u0012\u00020:0\u00032\b\b\u0001\u0010\u0005\u001a\u00020;H'J\u0018\u0010<\u001a\b\u0012\u0004\u0012\u00020=0\u00032\b\b\u0001\u0010>\u001a\u00020?H'¨\u0006A"}, d2 = {"Lcom/luna/biz/aicreate/api/AIMusicApi;", "", "checkCreationPerm", "Lio/reactivex/Observable;", "Lcom/luna/biz/aicreate/model/resp/CheckCreationPermResponse;", "request", "Lcom/luna/biz/aicreate/model/req/CheckCreationPermRequest;", "getCreationConfig", "Lcom/luna/biz/aicreate/model/resp/GetCreationConfigResponse;", "scene", "", "genCreation", "Lcom/luna/biz/aicreate/model/resp/GenCreationResponse;", "Lcom/luna/biz/aicreate/model/req/GenCreationRequest;", "deleteCreation", "Lcom/luna/biz/aicreate/model/resp/DeleteCreationResponse;", "Lcom/luna/biz/aicreate/model/req/DeleteCreationRequest;", "updateCreation", "Lcom/luna/biz/aicreate/model/resp/UpdateCreationResponse;", "Lcom/luna/biz/aicreate/model/req/UpdateCreationRequest;", "getCreationSpec", "Lcom/luna/biz/aicreate/model/resp/GetCreationSpecResponse;", "Lcom/luna/biz/aicreate/model/req/GetCreationSpecRequest;", "getCreationProgress", "Lcom/luna/biz/aicreate/model/resp/GetCreationProgressResponse;", "Lcom/luna/biz/aicreate/model/req/GetCreationProgressRequest;", "prepareSongEdit", "Lcom/luna/biz/aicreate/model/resp/PrepareSongEditResponse;", "Lcom/luna/biz/aicreate/model/req/PrepareSongEditRequest;", "getCreationProgressBySong", "Lcom/luna/biz/aicreate/model/req/GetCreationProgressBySongRequest;", "getWorkProgress", "Lcom/luna/biz/aicreate/model/req/GetWorkProgressRequest;", "getMvPublishInfo", "Lcom/luna/biz/aicreate/model/resp/GetMvPublishInfoResponse;", "Lcom/luna/biz/aicreate/model/req/GetMvPublishInfoRequest;", "getDyPublishSync", "Lcom/luna/biz/aicreate/model/resp/GetDyPublishSyncResponse;", "Lcom/luna/biz/aicreate/model/req/GetDyPublishSyncRequest;", "getClipFragments", "Lcom/luna/biz/aicreate/model/resp/GetClipFragmentsResponse;", "Lcom/luna/biz/aicreate/model/req/GetClipFragmentsRequest;", "publishCreation", "Lcom/luna/biz/aicreate/model/resp/PublishCreationResponse;", "Lcom/luna/biz/aicreate/model/req/PublishCreationRequest;", "getCreationList", "Lcom/luna/biz/aicreate/model/resp/GetCreationListResponse;", "Lcom/luna/biz/aicreate/model/req/GetCreationListRequest;", "getCreationCenter", "Lcom/luna/biz/aicreate/model/resp/GetCreationCenterResponse;", "Lcom/luna/biz/aicreate/model/req/GetCreationCenterRequest;", "getTakenDownCreationList", "Lcom/luna/biz/aicreate/model/resp/GetTakenDownCreationListResponse;", "Lcom/luna/biz/aicreate/model/req/GetTakenDownCreationListRequest;", "applyTrackTakeDown", "Lcom/luna/biz/aicreate/model/resp/ApplyTrackTakeDownResponse;", "Lcom/luna/biz/aicreate/model/req/ApplyTrackTakeDownRequest;", "applyTrackRestore", "Lcom/luna/biz/aicreate/model/resp/ApplyTrackRestoreResponse;", "Lcom/luna/biz/aicreate/model/req/ApplyTrackRestoreRequest;", "getCreationsBySpec", "Lcom/luna/biz/aicreate/model/resp/GetCreationsBySpecResponse;", "creationSpecId", "", "Companion", "biz-aicreate-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AIMusicApi {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @POST("/luna/ai/creation/track/restore")
    @NotNull
    Observable<ApplyTrackRestoreResponse> applyTrackRestore(@Body @NotNull ApplyTrackRestoreRequest request);

    @POST("/luna/ai/creation/track/take_down")
    @NotNull
    Observable<ApplyTrackTakeDownResponse> applyTrackTakeDown(@Body @NotNull ApplyTrackTakeDownRequest request);

    @POST("/luna/ai/creation/check_perm")
    @NotNull
    Observable<CheckCreationPermResponse> checkCreationPerm(@Body @NotNull CheckCreationPermRequest request);

    @POST("/luna/ai/creation/delete")
    @NotNull
    Observable<DeleteCreationResponse> deleteCreation(@Body @NotNull DeleteCreationRequest request);

    @POST("/luna/ai/creation/gen")
    @NotNull
    Observable<GenCreationResponse> genCreation(@Body @NotNull GenCreationRequest request);

    @POST("/luna/ai/creation/mv/clip_fragments")
    @NotNull
    Observable<GetClipFragmentsResponse> getClipFragments(@Body @NotNull GetClipFragmentsRequest request);

    @POST("/luna/ai/creation/center")
    @NotNull
    Observable<GetCreationCenterResponse> getCreationCenter(@Body @NotNull GetCreationCenterRequest request);

    @GET("/luna/ai/creation/config")
    @NotNull
    Observable<GetCreationConfigResponse> getCreationConfig(@Query("scene") int scene);

    @POST("/luna/ai/creation/list")
    @NotNull
    Observable<GetCreationListResponse> getCreationList(@Body @NotNull GetCreationListRequest request);

    @POST("/luna/ai/creation/progress")
    @NotNull
    Observable<GetCreationProgressResponse> getCreationProgress(@Body @NotNull GetCreationProgressRequest request);

    @POST("/luna/ai/creation/song/progress")
    @NotNull
    Observable<GetCreationProgressResponse> getCreationProgressBySong(@Body @NotNull GetCreationProgressBySongRequest request);

    @POST("/luna/ai/creation/get_spec")
    @NotNull
    Observable<GetCreationSpecResponse> getCreationSpec(@Body @NotNull GetCreationSpecRequest request);

    @GET("/luna/ai/creation/by_spec")
    @NotNull
    Observable<GetCreationsBySpecResponse> getCreationsBySpec(@Query("creation_spec_id") long creationSpecId);

    @POST("/luna/ai/creation/dy_publish/sync")
    @NotNull
    Observable<GetDyPublishSyncResponse> getDyPublishSync(@Body @NotNull GetDyPublishSyncRequest request);

    @POST("/luna/ai/creation/mv/publish_info")
    @NotNull
    Observable<GetMvPublishInfoResponse> getMvPublishInfo(@Body @NotNull GetMvPublishInfoRequest request);

    @POST("/luna/ai/creation/taken_down_list")
    @NotNull
    Observable<GetTakenDownCreationListResponse> getTakenDownCreationList(@Body @NotNull GetTakenDownCreationListRequest request);

    @POST("/luna/ai/creation/work/progress")
    @NotNull
    Observable<GetCreationProgressResponse> getWorkProgress(@Body @NotNull GetWorkProgressRequest request);

    @POST("/luna/ai/creation/song/prepare_edit")
    @NotNull
    Observable<PrepareSongEditResponse> prepareSongEdit(@Body @NotNull PrepareSongEditRequest request);

    @POST("/luna/ai/creation/publish")
    @NotNull
    Observable<PublishCreationResponse> publishCreation(@Body @NotNull PublishCreationRequest request);

    @POST("/luna/ai/creation/update")
    @NotNull
    Observable<UpdateCreationResponse> updateCreation(@Body @NotNull UpdateCreationRequest request);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/luna/biz/aicreate/api/AIMusicApi$Companion;", "", "<init>", "()V", "API_CHECK_CREATION_PERM", "", "API_GET_CREATION_CONFIG", "API_GEN_CREATION", "API_DELETE_CREATION", "API_UPDATE_CREATION", "API_GET_CREATION_SPEC", "API_GET_CREATION_PROGRESS", "API_GET_CREATION_PROGRESS_BY_SONG", "API_GET_WORK_PROGRESS", "API_GET_MV_PUBLISH_INFO", "API_GET_DY_PUBLISH_SYNC", "API_GET_CLIP_FRAGMENTS", "API_MV_STYLE_SUGGESTION", "API_PUBLISH_CREATION", "API_GET_CREATION_LIST", "API_GET_CREATION_CENTER", "API_GET_TAKEN_DOWN_CREATION_LIST", "API_APPLY_TRACK_TAKE_DOWN", "API_APPLY_TRACK_RESTORE", "API_GET_CREATIONS_BY_SPEC", "API_LYRICS_ENRICH", "biz-aicreate-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f111191a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f111192b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f111192b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 16464).isSupported) {
                f111191a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f111192b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 16465).isSupported;
            }
        }
    }
}
