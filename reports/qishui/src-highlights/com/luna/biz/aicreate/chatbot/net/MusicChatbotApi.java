package com.luna.biz.aicreate.chatbot.net;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.android.ttcjpaysdk.thirdparty.verify.view.VerifyPasswordFragment;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.luna.biz.aicreate.chatbot.MusicChatbotFeatureFlags;
import com.luna.biz.aicreate.chatbot.net.MusicChatbotApi;
import com.luna.biz.aicreate.chatbot.net.model.DeleteSessionRequest;
import com.luna.biz.aicreate.chatbot.net.model.DeleteSessionResponse;
import com.luna.biz.aicreate.chatbot.net.model.EditLyricsRequest;
import com.luna.biz.aicreate.chatbot.net.model.EditLyricsResponse;
import com.luna.biz.aicreate.chatbot.net.model.EditMVCreationRequest;
import com.luna.biz.aicreate.chatbot.net.model.EditMVCreationResponse;
import com.luna.biz.aicreate.chatbot.net.model.GetActionBarsResponse;
import com.luna.biz.aicreate.chatbot.net.model.GetLyricsDetailResponse;
import com.luna.biz.aicreate.chatbot.net.model.GetSessionAssetsResponse;
import com.luna.biz.aicreate.chatbot.net.model.GetSessionListResponse;
import com.luna.biz.aicreate.chatbot.net.model.GetSessionRecoveryResponse;
import com.luna.biz.aicreate.chatbot.net.model.GetVidPlayInfoRequest;
import com.luna.biz.aicreate.chatbot.net.model.GetVidPlayInfoResponse;
import com.luna.biz.aicreate.chatbot.net.model.MusicChatbotFeedbackRequest;
import com.luna.biz.aicreate.chatbot.net.model.MusicChatbotFeedbackResponse;
import com.luna.biz.aicreate.chatbot.net.model.RecommendPromptsResponse;
import com.luna.biz.aicreate.chatbot.net.model.RenameSessionRequest;
import com.luna.biz.aicreate.chatbot.net.model.RenameSessionResponse;
import com.luna.biz.aicreate.chatbot.net.model.SetVideoStatusRequest;
import com.luna.biz.aicreate.chatbot.net.model.SetVideoStatusResponse;
import com.luna.biz.aicreate.chatbot.net.model.UpdateLyricsRequest;
import com.luna.biz.aicreate.chatbot.net.model.UpdateLyricsResponse;
import com.luna.biz.aicreate.chatbot.net.model.UpdateMessageRequest;
import com.luna.biz.aicreate.chatbot.net.model.UpdateMessageResponse;
import com.luna.common.net.retrofit.RetrofitManager;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAbi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 92\u00020\u0001:\u00019J2\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0003\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\tH'J8\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u00032\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u000f\u001a\u00020\u0007H'J,\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\r\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\tH'J\u0018\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0015H'J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0018H'J\u0018\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u001bH'J\u0018\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u001eH'J\u0018\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020 0\u00032\b\b\u0001\u0010\u0014\u001a\u00020!H'J\"\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u00032\b\b\u0003\u0010$\u001a\u00020\u00072\b\b\u0003\u0010%\u001a\u00020\tH'J\u0018\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u00032\b\b\u0003\u0010$\u001a\u00020\u0007H'J\u0018\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00032\b\b\u0001\u0010\u0014\u001a\u00020*H'J\u0018\u0010+\u001a\b\u0012\u0004\u0012\u00020,0\u00032\b\b\u0001\u0010\u0014\u001a\u00020-H'J\u0018\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u00032\b\b\u0001\u0010\u0014\u001a\u000200H'J\"\u00101\u001a\b\u0012\u0004\u0012\u0002020\u00032\b\b\u0001\u00103\u001a\u00020\u00072\b\b\u0003\u00104\u001a\u000205H'J\u0018\u00106\u001a\b\u0012\u0004\u0012\u0002070\u00032\b\b\u0001\u0010\u0014\u001a\u000208H'¨\u0006:"}, d2 = {"Lcom/luna/biz/aicreate/chatbot/net/MusicChatbotApi;", "", "getSessionList", "Lio/reactivex/Observable;", "Lcom/luna/biz/aicreate/chatbot/net/model/GetSessionListResponse;", "agentTags", "", "", VerifyPasswordFragment.LYNX_OPEN_CREDIT_LIMIT, "", TypedValues.CycleType.S_WAVE_OFFSET, "getSessionRecovery", "Lcom/luna/biz/aicreate/chatbot/net/model/GetSessionRecoveryResponse;", "sessionId", "cursor", "capabilities", "getSessionAssets", "Lcom/luna/biz/aicreate/chatbot/net/model/GetSessionAssetsResponse;", "deleteSession", "Lcom/luna/biz/aicreate/chatbot/net/model/DeleteSessionResponse;", "request", "Lcom/luna/biz/aicreate/chatbot/net/model/DeleteSessionRequest;", "renameSession", "Lcom/luna/biz/aicreate/chatbot/net/model/RenameSessionResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/RenameSessionRequest;", "editLyrics", "Lcom/luna/biz/aicreate/chatbot/net/model/EditLyricsResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/EditLyricsRequest;", "updateMessage", "Lcom/luna/biz/aicreate/chatbot/net/model/UpdateMessageResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/UpdateMessageRequest;", "editMvCreation", "Lcom/luna/biz/aicreate/chatbot/net/model/EditMVCreationResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/EditMVCreationRequest;", "getRecommendPrompts", "Lcom/luna/biz/aicreate/chatbot/net/model/RecommendPromptsResponse;", "agentTag", "scene", "getActionBars", "Lcom/luna/biz/aicreate/chatbot/net/model/GetActionBarsResponse;", "submitFeedback", "Lcom/luna/biz/aicreate/chatbot/net/model/MusicChatbotFeedbackResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/MusicChatbotFeedbackRequest;", "getVidPlayInfo", "Lcom/luna/biz/aicreate/chatbot/net/model/GetVidPlayInfoResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/GetVidPlayInfoRequest;", "setVideoStatus", "Lcom/luna/biz/aicreate/chatbot/net/model/SetVideoStatusResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/SetVideoStatusRequest;", "getLyricsDetail", "Lcom/luna/biz/aicreate/chatbot/net/model/GetLyricsDetailResponse;", "lyricsId", "includeDeleted", "", "updateLyrics", "Lcom/luna/biz/aicreate/chatbot/net/model/UpdateLyricsResponse;", "Lcom/luna/biz/aicreate/chatbot/net/model/UpdateLyricsRequest;", "Companion", "biz-aicreate-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface MusicChatbotApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final Companion f113098a = Companion.f113099a;

    @POST("/music-agent/chat/session/delete")
    @NotNull
    Observable<DeleteSessionResponse> deleteSession(@Body @NotNull DeleteSessionRequest request);

    @POST("/music-agent/chat/message/edit-lyrics")
    @NotNull
    Observable<EditLyricsResponse> editLyrics(@Body @NotNull EditLyricsRequest request);

    @POST("/music-agent/chat/message/edit-mv-creation")
    @NotNull
    Observable<EditMVCreationResponse> editMvCreation(@Body @NotNull EditMVCreationRequest request);

    @GET("/music-agent/chat/action_bar/list")
    @NotNull
    Observable<GetActionBarsResponse> getActionBars(@Query("agent_tag") @NotNull String agentTag);

    @GET("/studio_api/lyrics/detail")
    @NotNull
    Observable<GetLyricsDetailResponse> getLyricsDetail(@Query("LyricsID") @NotNull String lyricsId, @Query("IncludeDeleted") boolean includeDeleted);

    @GET("/music-agent/chat/recommend-prompts")
    @NotNull
    Observable<RecommendPromptsResponse> getRecommendPrompts(@Query("agent_tag") @NotNull String agentTag, @Query("scene") int scene);

    @GET("/music-agent/chat/session/assets")
    @NotNull
    Observable<GetSessionAssetsResponse> getSessionAssets(@Query("session_id") @NotNull String sessionId, @Query(VerifyPasswordFragment.LYNX_OPEN_CREDIT_LIMIT) int limit, @Query(TypedValues.CycleType.S_WAVE_OFFSET) int offset);

    @GET("/music-agent/chat/session/list")
    @NotNull
    Observable<GetSessionListResponse> getSessionList(@Query("agent_tags") @NotNull List<String> agentTags, @Query(VerifyPasswordFragment.LYNX_OPEN_CREDIT_LIMIT) int limit, @Query(TypedValues.CycleType.S_WAVE_OFFSET) int offset);

    @GET("/music-agent/chat/session/recovery")
    @NotNull
    Observable<GetSessionRecoveryResponse> getSessionRecovery(@Query("session_id") @NotNull String sessionId, @Query(VerifyPasswordFragment.LYNX_OPEN_CREDIT_LIMIT) int limit, @Query("cursor") @Nullable String cursor, @Query("capabilities") @NotNull String capabilities);

    @POST("/studio_api/video/get-vid-play-info")
    @NotNull
    Observable<GetVidPlayInfoResponse> getVidPlayInfo(@Body @NotNull GetVidPlayInfoRequest request);

    @POST("/music-agent/chat/session/rename")
    @NotNull
    Observable<RenameSessionResponse> renameSession(@Body @NotNull RenameSessionRequest request);

    @POST("/studio_api/video/set-video-status")
    @NotNull
    Observable<SetVideoStatusResponse> setVideoStatus(@Body @NotNull SetVideoStatusRequest request);

    @POST("/music-agent/chat/feedback")
    @NotNull
    Observable<MusicChatbotFeedbackResponse> submitFeedback(@Body @NotNull MusicChatbotFeedbackRequest request);

    @POST("/studio_api/lyrics/update")
    @NotNull
    Observable<UpdateLyricsResponse> updateLyrics(@Body @NotNull UpdateLyricsRequest request);

    @POST("/music-agent/chat/message/update")
    @NotNull
    Observable<UpdateMessageResponse> updateMessage(@Body @NotNull UpdateMessageRequest request);

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001d\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001e\u0010\u001a¨\u0006 "}, d2 = {"Lcom/luna/biz/aicreate/chatbot/net/MusicChatbotApi$Companion;", "", "<init>", "()V", "PATH_PREFIX", "", "API_SESSION_LIST", "API_SESSION_RECOVERY", "API_SESSION_DELETE", "API_SESSION_RENAME", "API_SESSION_ASSETS", "API_EDIT_LYRICS", "API_EDIT_MV_CREATION", "API_UPDATE_MESSAGE", "API_RECOMMEND_PROMPTS", "API_ACTION_BAR_LIST", "API_FEEDBACK", "STUDIO_HOST", "API_GET_VID_PLAY_INFO", "API_SET_VIDEO_STATUS", "API_GET_LYRICS_DETAIL", "API_UPDATE_LYRICS", "CAPABILITY_COMPONENT_SURFACE_V1", JvmAbi.INSTANCE_FIELD, "Lcom/luna/biz/aicreate/chatbot/net/MusicChatbotApi;", "getINSTANCE", "()Lcom/luna/biz/aicreate/chatbot/net/MusicChatbotApi;", "INSTANCE$delegate", "Lkotlin/Lazy;", "STUDIO_INSTANCE", "getSTUDIO_INSTANCE", "STUDIO_INSTANCE$delegate", "biz-aicreate-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f113099a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private static final Lazy<MusicChatbotApi> f113100b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private static final Lazy<MusicChatbotApi> f113101c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static ChangeQuickRedirect f113102d;

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f113102d;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 19241).isSupported;
            }
        }

        static {
            ChangeQuickRedirect changeQuickRedirect = f113102d;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 19240).isSupported) {
                f113099a = new Companion();
                f113100b = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: z5.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MusicChatbotApi.Companion.c();
                    }
                });
                f113101c = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: z5.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MusicChatbotApi.Companion.d();
                    }
                });
            }
        }

        @NotNull
        public final MusicChatbotApi e() {
            ChangeQuickRedirect changeQuickRedirect = f113102d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 19238);
                if (patchProxyResultProxy.isSupported) {
                    return (MusicChatbotApi) patchProxyResultProxy.result;
                }
            }
            return f113100b.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MusicChatbotApi c() {
            ChangeQuickRedirect changeQuickRedirect = f113102d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 19239);
                if (patchProxyResultProxy.isSupported) {
                    return (MusicChatbotApi) patchProxyResultProxy.result;
                }
            }
            return (MusicChatbotApi) RetrofitManager.INSTANCE.create(MusicChatbotApi.class);
        }

        @NotNull
        public final MusicChatbotApi f() {
            ChangeQuickRedirect changeQuickRedirect = f113102d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 19236);
                if (patchProxyResultProxy.isSupported) {
                    return (MusicChatbotApi) patchProxyResultProxy.result;
                }
            }
            return f113101c.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MusicChatbotApi d() {
            ChangeQuickRedirect changeQuickRedirect = f113102d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 19237);
                if (patchProxyResultProxy.isSupported) {
                    return (MusicChatbotApi) patchProxyResultProxy.result;
                }
            }
            return (MusicChatbotApi) RetrofitManager.INSTANCE.createService("https://music.douyin.com", MusicChatbotApi.class);
        }
    }

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Observable d(MusicChatbotApi musicChatbotApi, List list, int i11, int i12, int i13, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSessionList");
            }
            if ((i13 & 1) != 0) {
                list = MusicChatbotFeatureFlags.f111268a.f();
            }
            if ((i13 & 2) != 0) {
                i11 = 20;
            }
            if ((i13 & 4) != 0) {
                i12 = 0;
            }
            return musicChatbotApi.getSessionList(list, i11, i12);
        }

        public static /* synthetic */ Observable e(MusicChatbotApi musicChatbotApi, String str, int i11, String str2, String str3, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSessionRecovery");
            }
            if ((i12 & 2) != 0) {
                i11 = 50;
            }
            if ((i12 & 4) != 0) {
                str2 = null;
            }
            if ((i12 & 8) != 0) {
                str3 = "component_surface_v1";
            }
            return musicChatbotApi.getSessionRecovery(str, i11, str2, str3);
        }

        public static /* synthetic */ Observable c(MusicChatbotApi musicChatbotApi, String str, int i11, int i12, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getRecommendPrompts");
            }
            if ((i12 & 1) != 0) {
                str = "luna_chatbot";
            }
            if ((i12 & 2) != 0) {
                i11 = 0;
            }
            return musicChatbotApi.getRecommendPrompts(str, i11);
        }

        public static /* synthetic */ Observable a(MusicChatbotApi musicChatbotApi, String str, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getActionBars");
            }
            if ((i11 & 1) != 0) {
                str = "luna_chatbot";
            }
            return musicChatbotApi.getActionBars(str);
        }

        public static /* synthetic */ Observable b(MusicChatbotApi musicChatbotApi, String str, boolean z11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLyricsDetail");
            }
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            return musicChatbotApi.getLyricsDetail(str, z11);
        }
    }
}
