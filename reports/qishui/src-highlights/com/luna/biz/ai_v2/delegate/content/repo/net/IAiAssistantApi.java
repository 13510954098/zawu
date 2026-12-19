package com.luna.biz.ai_v2.delegate.content.repo.net;

import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.luna.biz.ai_v2.delegate.content.repo.net.req.NetAiChatAdjustRequest;
import com.luna.biz.ai_v2.delegate.content.repo.net.req.NetAiChatConfigRequest;
import com.luna.biz.ai_v2.delegate.content.repo.net.req.NetAiChatFeedbackRequest;
import com.luna.biz.ai_v2.delegate.content.repo.net.req.NetAiChatGuideRequest;
import com.luna.biz.ai_v2.delegate.content.repo.net.req.NetAiChatHintRequest;
import com.luna.biz.ai_v2.delegate.content.repo.net.req.NetAiChatWelcomeRequest;
import com.luna.biz.ai_v2.delegate.content.repo.net.req.NetGetActionBarRequest;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetAiChatAdjustResponse;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetAiChatFeedbackResponse;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetAiChatGuideResponse;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetAiChatHintResponse;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetAiWelcomeResponse;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetGetActionBarResponse;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetGetAiChatConfigResponse;
import com.luna.biz.ai_v2.delegate.content.repo.net.response.NetPostAiChatConfigResponse;
import io.reactivex.Observable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bJ\u0018\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H'J\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH'J\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\fH'J\u0018\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u000fH'J\u0018\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0012H'J\u0018\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00140\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0015H'J\u000e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0003H'J\u0018\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u001aH'¨\u0006\u001c"}, d2 = {"Lcom/luna/biz/ai_v2/delegate/content/repo/net/IAiAssistantApi;", "", "feedback", "Lio/reactivex/Observable;", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetAiChatFeedbackResponse;", "body", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/req/NetAiChatFeedbackRequest;", "welcome", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetAiWelcomeResponse;", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/req/NetAiChatWelcomeRequest;", "hint", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetAiChatHintResponse;", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/req/NetAiChatHintRequest;", "adjust", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetAiChatAdjustResponse;", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/req/NetAiChatAdjustRequest;", MiddlewareLoginParams.LOGIN_ENTER_FROM_GUIDE, "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetAiChatGuideResponse;", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/req/NetAiChatGuideRequest;", "getActionBar", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetGetActionBarResponse;", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/req/NetGetActionBarRequest;", "getConfig", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetGetAiChatConfigResponse;", "updateConfig", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/response/NetPostAiChatConfigResponse;", "Lcom/luna/biz/ai_v2/delegate/content/repo/net/req/NetAiChatConfigRequest;", "Companion", "biz-ai-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IAiAssistantApi {
    @POST("/luna/assistant/ai_chat/adjust")
    @NotNull
    Observable<NetAiChatAdjustResponse> adjust(@Body @NotNull NetAiChatAdjustRequest body);

    @POST("/luna/assistant/ai_chat/feedback")
    @NotNull
    Observable<NetAiChatFeedbackResponse> feedback(@Body @NotNull NetAiChatFeedbackRequest body);

    @POST("/luna/assistant/ai_chat/action_bar")
    @NotNull
    Observable<NetGetActionBarResponse> getActionBar(@Body @NotNull NetGetActionBarRequest body);

    @GET("/luna/assistant/ai_chat/config")
    @NotNull
    Observable<NetGetAiChatConfigResponse> getConfig();

    @POST("/luna/assistant/ai_chat/guide")
    @NotNull
    Observable<NetAiChatGuideResponse> guide(@Body @NotNull NetAiChatGuideRequest body);

    @POST("/luna/assistant/ai_chat/hint")
    @NotNull
    Observable<NetAiChatHintResponse> hint(@Body @NotNull NetAiChatHintRequest body);

    @POST("/luna/assistant/ai_chat/config")
    @NotNull
    Observable<NetPostAiChatConfigResponse> updateConfig(@Body @NotNull NetAiChatConfigRequest body);

    @POST("/luna/assistant/ai_chat/welcome")
    @NotNull
    Observable<NetAiWelcomeResponse> welcome(@Body @NotNull NetAiChatWelcomeRequest body);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/luna/biz/ai_v2/delegate/content/repo/net/IAiAssistantApi$Companion;", "", "<init>", "()V", "PATH_AI_CHAT", "", "PATH_AI_CHAT_FEEDBACK", "PATH_AI_CHAT_WELCOME", "PATH_AI_CHAT_HINT", "PATH_AI_CHAT_ADJUST", "PATH_AI_CHAT_GUIDE", "PATH_GET_ACTION_BAR", "PATH_AI_CHAT_CONFIG", "biz-ai-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f108427a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f108428b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f108428b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 11355).isSupported) {
                f108427a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f108428b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 11356).isSupported;
            }
        }
    }
}
