package com.luna.biz.comment.net;

import androidx.collection.b;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.coremedia.iso.boxes.apple.AppleWaveBox;
import com.google.gson.annotations.SerializedName;
import com.luna.biz.comment.model.LikeCommentResponse;
import com.luna.common.arch.db.entity.comment.Image;
import com.luna.common.arch.db.entity.comment.Sticker;
import com.luna.common.arch.db.entity.comment.TextExtra;
import com.luna.common.arch.net.entity.community.hashtag.HashtagBrief;
import com.luna.common.tea.GroupType;
import com.luna.common.tea.json.KeepElement;
import com.ss.android.excitingvideo.monitor.ExcitingAdMonitorConstants;
import com.ss.android.socialbase.appdownloader.util.parser.zip.UnixStat;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u0000 #2\u00020\u0001:\b#$%&'()*JX\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\u00062\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006H'J8\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\b\b\u0001\u0010\u0010\u001a\u00020\u00062\b\b\u0001\u0010\u0011\u001a\u00020\u00062\b\b\u0001\u0010\u000b\u001a\u00020\t2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0006H'J@\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u0006H'J]\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\u000b\u001a\u00020\t2\b\b\u0001\u0010\r\u001a\u00020\u00062\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0001\u0010\n\u001a\u0004\u0018\u00010\tH'¢\u0006\u0002\u0010\u0016J\u0018\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u001aH'J\u0018\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00032\b\b\u0001\u0010\u0019\u001a\u00020\u001dH'J\u0018\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u00032\b\b\u0001\u0010\u0019\u001a\u00020 H'J\u0018\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00032\b\b\u0001\u0010\u0014\u001a\u00020\u0006H'¨\u0006+"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi;", "", "getCommentList", "Lio/reactivex/Observable;", "Lcom/luna/biz/comment/net/CommentListResponse;", "groupId", "", "cursor", "count", "", "groupType", "imageStrategy", "sortType", "abParam", "getComment", "Lcom/luna/biz/comment/net/GetCommentResponse;", "parentId", "replyId", "getReplyList", "Lcom/luna/biz/comment/net/ReplyListResponse;", "commentId", "getReplyListV2", "(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lio/reactivex/Observable;", "createComment", "Lcom/luna/biz/comment/net/CreateCommentResponse;", "data", "Lcom/luna/biz/comment/net/CommentApi$CreateCommentRequest;", "deleteComment", "Lcom/luna/biz/comment/net/DeleteCommentResponse;", "Lcom/luna/biz/comment/net/CommentApi$DeleteParam;", "likeComment", "Lcom/luna/biz/comment/model/LikeCommentResponse;", "Lcom/luna/biz/comment/net/CommentApi$LikeParam;", "getCommentAudioAsr", "Lcom/luna/biz/comment/net/CommentAudioAsrResponse;", "Companion", "CreateCommentRequest", "AudioInput", "SpecialCommentType", "CommentGroupType", "CommentSortType", "DeleteParam", "LikeParam", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface CommentApi {

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    @Headers({"Content-Type:application/json;charset=UTF-8"})
    @POST("/luna/comments/create")
    @NotNull
    Observable<CreateCommentResponse> createComment(@Body @NotNull CreateCommentRequest data);

    @Headers({"Content-Type:application/json;charset=UTF-8"})
    @POST("/luna/comments/delete")
    @NotNull
    Observable<DeleteCommentResponse> deleteComment(@Body @NotNull DeleteParam data);

    @GET("/luna/comment")
    @NotNull
    Observable<GetCommentResponse> getComment(@Query("parent_id") @NotNull String parentId, @Query("reply_id") @NotNull String replyId, @Query("image_strategy") int imageStrategy, @Query("ab_param") @Nullable String abParam);

    @GET("/luna/comment/audio_asr")
    @NotNull
    Observable<CommentAudioAsrResponse> getCommentAudioAsr(@Query("comment_id") @NotNull String commentId);

    @GET("/luna/comments")
    @NotNull
    Observable<CommentListResponse> getCommentList(@Query("group_id") @Nullable String groupId, @Query("cursor") @NotNull String cursor, @Query("count") int count, @Query(GroupType.GROUP_TYPE_NAME) int groupType, @Query("image_strategy") int imageStrategy, @Query("sort_type") @NotNull String sortType, @Query("ab_param") @Nullable String abParam);

    @GET("/luna/comments/{comment_id}/replies")
    @NotNull
    Observable<ReplyListResponse> getReplyList(@Path("comment_id") @NotNull String commentId, @Query("cursor") @NotNull String cursor, @Query("count") int count, @Query("image_strategy") int imageStrategy, @Query("ab_param") @NotNull String abParam);

    @GET("/luna/comments/{comment_id}/replies")
    @NotNull
    Observable<ReplyListResponse> getReplyListV2(@Path("comment_id") @NotNull String commentId, @Query("cursor") @NotNull String cursor, @Query("count") int count, @Query("image_strategy") int imageStrategy, @Query("ab_param") @NotNull String abParam, @Query("group_id") @Nullable String groupId, @Query(GroupType.GROUP_TYPE_NAME) @Nullable Integer groupType);

    @Headers({"Content-Type:application/json;charset=UTF-8"})
    @POST("/luna/comments/action")
    @NotNull
    Observable<LikeCommentResponse> likeComment(@Body @NotNull LikeParam data);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$Companion;", "", "<init>", "()V", "PARA_COMMENT_ID", "", "API_COMMENT_LIST", "API_COMMENT", "API_REPLY_LIST", "API_COMMENT_CREATE", "API_COMMENT_DELETE", "API_COMMENT_LIKE", "API_COMMENT_AUDIO_ASR", "PARA_GROUP_ID", "PARA_COUNT", "PARA_CURSOR", "PARA_GROUP_TYPE", "PARA_IMAGE_STRATEGY", "PARA_ACTION_TYPE", "PARA_REPLY_ID", "PARA_SCENE_NAME", "PARENT_ID", "PARA_AB_PARAM", "PARA_SORT_TYPE", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ Companion f119278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static ChangeQuickRedirect f119279b;

        static {
            ChangeQuickRedirect changeQuickRedirect = f119279b;
            if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 30568).isSupported) {
                f119278a = new Companion();
            }
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f119279b;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 30569).isSupported;
            }
        }
    }

    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b4\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B±\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f\u0012\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0015\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010C\u001a\u00020\tHÆ\u0003J\t\u0010D\u001a\u00020\tHÆ\u0003J\u0011\u0010E\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0003J\u0011\u0010F\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\fHÆ\u0003J\u001d\u0010G\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u0013HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0015HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0017HÆ\u0003J³\u0001\u0010J\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÆ\u0001J\u0013\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0003J\t\u0010O\u001a\u00020\tHÖ\u0001J\t\u0010P\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001b\"\u0004\b\u001f\u0010\u001dR \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001b\"\u0004\b!\u0010\u001dR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001b\"\u0004\b#\u0010\u001dR \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001b\"\u0004\b%\u0010\u001dR\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001e\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010'\"\u0004\b+\u0010)R&\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R&\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010-\"\u0004\b1\u0010/R2\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011j\n\u0012\u0004\u0012\u00020\u0012\u0018\u0001`\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u0010\u0014\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R \u0010\u0016\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=¨\u0006Q"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$CreateCommentRequest;", "Lcom/luna/common/tea/json/KeepElement;", "groupID", "", "text", "replyID", "replyToReplyID", "replyToUserID", "commentType", "", "groupType", "hashtags", "", "Lcom/luna/common/arch/net/entity/community/hashtag/HashtagBrief;", "textExtra", "Lcom/luna/common/arch/db/entity/comment/TextExtra;", "imageList", "Ljava/util/ArrayList;", "Lcom/luna/common/arch/db/entity/comment/Image;", "Lkotlin/collections/ArrayList;", "audio", "Lcom/luna/biz/comment/net/CommentApi$AudioInput;", "sticker", "Lcom/luna/common/arch/db/entity/comment/Sticker;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IILjava/util/List;Ljava/util/List;Ljava/util/ArrayList;Lcom/luna/biz/comment/net/CommentApi$AudioInput;Lcom/luna/common/arch/db/entity/comment/Sticker;)V", "getGroupID", "()Ljava/lang/String;", "setGroupID", "(Ljava/lang/String;)V", "getText", "setText", "getReplyID", "setReplyID", "getReplyToReplyID", "setReplyToReplyID", "getReplyToUserID", "setReplyToUserID", "getCommentType", "()I", "setCommentType", "(I)V", "getGroupType", "setGroupType", "getHashtags", "()Ljava/util/List;", "setHashtags", "(Ljava/util/List;)V", "getTextExtra", "setTextExtra", "getImageList", "()Ljava/util/ArrayList;", "setImageList", "(Ljava/util/ArrayList;)V", "getAudio", "()Lcom/luna/biz/comment/net/CommentApi$AudioInput;", "setAudio", "(Lcom/luna/biz/comment/net/CommentApi$AudioInput;)V", "getSticker", "()Lcom/luna/common/arch/db/entity/comment/Sticker;", "setSticker", "(Lcom/luna/common/arch/db/entity/comment/Sticker;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class CreateCommentRequest implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("audio")
        @Nullable
        public AudioInput audio;

        @SerializedName("comment_type")
        public int commentType;

        @SerializedName("group_id")
        @Nullable
        public String groupID;

        @SerializedName(GroupType.GROUP_TYPE_NAME)
        public int groupType;

        @SerializedName("hashtags")
        @Nullable
        public List<HashtagBrief> hashtags;

        @SerializedName("image_list")
        @Nullable
        public ArrayList<Image> imageList;

        @SerializedName("reply_id")
        @Nullable
        public String replyID;

        @SerializedName("reply_to_reply_id")
        @Nullable
        public String replyToReplyID;

        @SerializedName("reply_to_user_id")
        @Nullable
        public String replyToUserID;
        public volatile transient Object robustFieldMap;

        @SerializedName("sticker")
        @Nullable
        public Sticker sticker;

        @SerializedName("text")
        @Nullable
        public String text;

        @SerializedName("text_extra")
        @Nullable
        public List<TextExtra> textExtra;

        public CreateCommentRequest() {
            this(null, null, null, null, null, 0, 0, null, null, null, null, null, UnixStat.PERM_MASK, null);
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 30574).isSupported;
            }
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getGroupID() {
            return this.groupID;
        }

        @Nullable
        public final ArrayList<Image> component10() {
            return this.imageList;
        }

        @Nullable
        /* JADX INFO: renamed from: component11, reason: from getter */
        public final AudioInput getAudio() {
            return this.audio;
        }

        @Nullable
        /* JADX INFO: renamed from: component12, reason: from getter */
        public final Sticker getSticker() {
            return this.sticker;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getReplyID() {
            return this.replyID;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getReplyToReplyID() {
            return this.replyToReplyID;
        }

        @Nullable
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getReplyToUserID() {
            return this.replyToUserID;
        }

        /* JADX INFO: renamed from: component6, reason: from getter */
        public final int getCommentType() {
            return this.commentType;
        }

        /* JADX INFO: renamed from: component7, reason: from getter */
        public final int getGroupType() {
            return this.groupType;
        }

        @Nullable
        public final List<HashtagBrief> component8() {
            return this.hashtags;
        }

        @Nullable
        public final List<TextExtra> component9() {
            return this.textExtra;
        }

        @NotNull
        public final CreateCommentRequest copy(@Nullable String groupID, @Nullable String text, @Nullable String replyID, @Nullable String replyToReplyID, @Nullable String replyToUserID, int commentType, int groupType, @Nullable List<HashtagBrief> hashtags, @Nullable List<TextExtra> textExtra, @Nullable ArrayList<Image> imageList, @Nullable AudioInput audio, @Nullable Sticker sticker) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{groupID, text, replyID, replyToReplyID, replyToUserID, new Integer(commentType), new Integer(groupType), hashtags, textExtra, imageList, audio, sticker}, (Object) this, changeQuickRedirect2, false, 30575);
                if (patchProxyResultProxy.isSupported) {
                    return (CreateCommentRequest) patchProxyResultProxy.result;
                }
            }
            return new CreateCommentRequest(groupID, text, replyID, replyToReplyID, replyToUserID, commentType, groupType, hashtags, textExtra, imageList, audio, sticker);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 30571);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof CreateCommentRequest)) {
                return false;
            }
            CreateCommentRequest createCommentRequest = (CreateCommentRequest) other;
            return Intrinsics.areEqual(this.groupID, createCommentRequest.groupID) && Intrinsics.areEqual(this.text, createCommentRequest.text) && Intrinsics.areEqual(this.replyID, createCommentRequest.replyID) && Intrinsics.areEqual(this.replyToReplyID, createCommentRequest.replyToReplyID) && Intrinsics.areEqual(this.replyToUserID, createCommentRequest.replyToUserID) && this.commentType == createCommentRequest.commentType && this.groupType == createCommentRequest.groupType && Intrinsics.areEqual(this.hashtags, createCommentRequest.hashtags) && Intrinsics.areEqual(this.textExtra, createCommentRequest.textExtra) && Intrinsics.areEqual(this.imageList, createCommentRequest.imageList) && Intrinsics.areEqual(this.audio, createCommentRequest.audio) && Intrinsics.areEqual(this.sticker, createCommentRequest.sticker);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30570);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            String str = this.groupID;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.replyID;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.replyToReplyID;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.replyToUserID;
            int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.commentType) * 31) + this.groupType) * 31;
            List<HashtagBrief> list = this.hashtags;
            int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
            List<TextExtra> list2 = this.textExtra;
            int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
            ArrayList<Image> arrayList = this.imageList;
            int iHashCode8 = (iHashCode7 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
            AudioInput audioInput = this.audio;
            int iHashCode9 = (iHashCode8 + (audioInput == null ? 0 : audioInput.hashCode())) * 31;
            Sticker sticker = this.sticker;
            return iHashCode9 + (sticker != null ? sticker.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30573);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "CreateCommentRequest(groupID=" + this.groupID + ", text=" + this.text + ", replyID=" + this.replyID + ", replyToReplyID=" + this.replyToReplyID + ", replyToUserID=" + this.replyToUserID + ", commentType=" + this.commentType + ", groupType=" + this.groupType + ", hashtags=" + this.hashtags + ", textExtra=" + this.textExtra + ", imageList=" + this.imageList + ", audio=" + this.audio + ", sticker=" + this.sticker + ')';
        }

        public CreateCommentRequest(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, int i11, int i12, @Nullable List<HashtagBrief> list, @Nullable List<TextExtra> list2, @Nullable ArrayList<Image> arrayList, @Nullable AudioInput audioInput, @Nullable Sticker sticker) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(new Object[]{str, str2, str3, str4, str5, new Integer(i11), new Integer(i12), list, list2, arrayList, audioInput, sticker}, (Object) this, changeQuickRedirect2, false, 30572).isSupported) {
                this.groupID = str;
                this.text = str2;
                this.replyID = str3;
                this.replyToReplyID = str4;
                this.replyToUserID = str5;
                this.commentType = i11;
                this.groupType = i12;
                this.hashtags = list;
                this.textExtra = list2;
                this.imageList = arrayList;
                this.audio = audioInput;
                this.sticker = sticker;
            }
        }

        @Nullable
        public final String getGroupID() {
            return this.groupID;
        }

        public final void setGroupID(@Nullable String str) {
            this.groupID = str;
        }

        @Nullable
        public final String getText() {
            return this.text;
        }

        public final void setText(@Nullable String str) {
            this.text = str;
        }

        @Nullable
        public final String getReplyID() {
            return this.replyID;
        }

        public final void setReplyID(@Nullable String str) {
            this.replyID = str;
        }

        @Nullable
        public final String getReplyToReplyID() {
            return this.replyToReplyID;
        }

        public final void setReplyToReplyID(@Nullable String str) {
            this.replyToReplyID = str;
        }

        @Nullable
        public final String getReplyToUserID() {
            return this.replyToUserID;
        }

        public final void setReplyToUserID(@Nullable String str) {
            this.replyToUserID = str;
        }

        public final int getCommentType() {
            return this.commentType;
        }

        public final void setCommentType(int i11) {
            this.commentType = i11;
        }

        public /* synthetic */ CreateCommentRequest(String str, String str2, String str3, String str4, String str5, int i11, int i12, List list, List list2, ArrayList arrayList, AudioInput audioInput, Sticker sticker, int i13, DefaultConstructorMarker defaultConstructorMarker) {
            this((i13 & 1) != 0 ? "" : str, (i13 & 2) != 0 ? "" : str2, (i13 & 4) != 0 ? null : str3, (i13 & 8) != 0 ? "" : str4, (i13 & 16) == 0 ? str5 : "", (i13 & 32) != 0 ? SpecialCommentType.NORMAL.getValue() : i11, (i13 & 64) != 0 ? CommentGroupType.TRACK.getValue() : i12, (i13 & 128) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list, (i13 & 256) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i13 & 512) != 0 ? null : arrayList, (i13 & 1024) != 0 ? null : audioInput, (i13 & 2048) == 0 ? sticker : null);
        }

        public final int getGroupType() {
            return this.groupType;
        }

        public final void setGroupType(int i11) {
            this.groupType = i11;
        }

        @Nullable
        public final List<HashtagBrief> getHashtags() {
            return this.hashtags;
        }

        public final void setHashtags(@Nullable List<HashtagBrief> list) {
            this.hashtags = list;
        }

        @Nullable
        public final List<TextExtra> getTextExtra() {
            return this.textExtra;
        }

        public final void setTextExtra(@Nullable List<TextExtra> list) {
            this.textExtra = list;
        }

        @Nullable
        public final ArrayList<Image> getImageList() {
            return this.imageList;
        }

        public final void setImageList(@Nullable ArrayList<Image> arrayList) {
            this.imageList = arrayList;
        }

        @Nullable
        public final AudioInput getAudio() {
            return this.audio;
        }

        public final void setAudio(@Nullable AudioInput audioInput) {
            this.audio = audioInput;
        }

        @Nullable
        public final Sticker getSticker() {
            return this.sticker;
        }

        public final void setSticker(@Nullable Sticker sticker) {
            this.sticker = sticker;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J'\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\f¨\u0006!"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$AudioInput;", "Lcom/luna/common/tea/json/KeepElement;", ExcitingAdMonitorConstants.Key.VID, "", AppleWaveBox.TYPE, "duration", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;J)V", "getVid", "()Ljava/lang/String;", "setVid", "(Ljava/lang/String;)V", "getWave", "setWave", "getDuration", "()J", "setDuration", "(J)V", "localPath", "getLocalPath", "setLocalPath", "component1", "component2", "component3", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class AudioInput implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("duration")
        public long duration;

        @Nullable
        private transient String localPath;
        public volatile transient Object robustFieldMap;

        @SerializedName(ExcitingAdMonitorConstants.Key.VID)
        @NotNull
        public String vid;

        @SerializedName(AppleWaveBox.TYPE)
        @NotNull
        public String wave;

        public AudioInput() {
            this(null, null, 0L, 7, null);
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 30551).isSupported;
            }
        }

        public static /* synthetic */ AudioInput copy$default(AudioInput audioInput, String str, String str2, long j11, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = audioInput.vid;
            }
            if ((i11 & 2) != 0) {
                str2 = audioInput.wave;
            }
            if ((i11 & 4) != 0) {
                j11 = audioInput.duration;
            }
            return audioInput.copy(str, str2, j11);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getVid() {
            return this.vid;
        }

        @NotNull
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getWave() {
            return this.wave;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getDuration() {
            return this.duration;
        }

        @NotNull
        public final AudioInput copy(@NotNull String vid, @NotNull String wave, long duration) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) vid, (Object) wave, duration, (Object) this, changeQuickRedirect2, false, 30545);
                if (patchProxyResultProxy.isSupported) {
                    return (AudioInput) patchProxyResultProxy.result;
                }
            }
            return new AudioInput(vid, wave, duration);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 30547);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof AudioInput)) {
                return false;
            }
            AudioInput audioInput = (AudioInput) other;
            return Intrinsics.areEqual(this.vid, audioInput.vid) && Intrinsics.areEqual(this.wave, audioInput.wave) && this.duration == audioInput.duration;
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30546);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (((this.vid.hashCode() * 31) + this.wave.hashCode()) * 31) + b.a(this.duration);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30548);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "AudioInput(vid=" + this.vid + ", wave=" + this.wave + ", duration=" + this.duration + ')';
        }

        public AudioInput(@NotNull String str, @NotNull String str2, long j11) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) str2, j11, (Object) this, changeQuickRedirect2, false, 30552).isSupported) {
                this.vid = str;
                this.wave = str2;
                this.duration = j11;
            }
        }

        public /* synthetic */ AudioInput(String str, String str2, long j11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? 0L : j11);
        }

        @NotNull
        public final String getVid() {
            return this.vid;
        }

        public final void setVid(@NotNull String str) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect2, false, 30549).isSupported) {
                this.vid = str;
            }
        }

        @NotNull
        public final String getWave() {
            return this.wave;
        }

        public final void setWave(@NotNull String str) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect2, false, 30550).isSupported) {
                this.wave = str;
            }
        }

        public final long getDuration() {
            return this.duration;
        }

        public final void setDuration(long j11) {
            this.duration = j11;
        }

        @Nullable
        public final String getLocalPath() {
            return this.localPath;
        }

        public final void setLocalPath(@Nullable String str) {
            this.localPath = str;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$SpecialCommentType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NORMAL", "FEATURED_COMMENT", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SpecialCommentType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SpecialCommentType[] $VALUES;
        public static final SpecialCommentType FEATURED_COMMENT;
        public static final SpecialCommentType NORMAL;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;
        private final int value;

        private static final /* synthetic */ SpecialCommentType[] $values() {
            return new SpecialCommentType[]{NORMAL, FEATURED_COMMENT};
        }

        @NotNull
        public static EnumEntries<SpecialCommentType> getEntries() {
            return $ENTRIES;
        }

        private SpecialCommentType(String str, int i11, int i12) {
            super(str, i11);
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, i12, (Object) this, changeQuickRedirect2, false, 30586).isSupported) {
                this.value = i12;
            }
        }

        public final int getValue() {
            return this.value;
        }

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 30589).isSupported) {
                NORMAL = new SpecialCommentType("NORMAL", 0, 0);
                FEATURED_COMMENT = new SpecialCommentType("FEATURED_COMMENT", 1, 1);
                SpecialCommentType[] specialCommentTypeArr$values = $values();
                $VALUES = specialCommentTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(specialCommentTypeArr$values);
            }
        }

        public static SpecialCommentType valueOf(String str) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) null, changeQuickRedirect2, true, 30588);
                if (patchProxyResultProxy.isSupported) {
                    return (SpecialCommentType) patchProxyResultProxy.result;
                }
            }
            return (SpecialCommentType) Enum.valueOf(SpecialCommentType.class, str);
        }

        public static SpecialCommentType[] values() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect2, true, 30587);
                if (patchProxyResultProxy.isSupported) {
                    return (SpecialCommentType[]) patchProxyResultProxy.result;
                }
            }
            return (SpecialCommentType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0081\u0002\u0018\u0000 \u00132\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0013B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0014"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$CommentGroupType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "TRACK", "UGC_VIDEO", "MV", "UGC_CLIP", "PLAYLIST", "FANDOM", "isRecommendAvailable", "", "isUgc", "toGroupType", "Lcom/luna/common/tea/GroupType;", "Companion", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CommentGroupType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CommentGroupType[] $VALUES;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE;
        public static final CommentGroupType FANDOM;
        public static final CommentGroupType MV;
        public static final CommentGroupType PLAYLIST;
        public static final CommentGroupType TRACK;
        public static final CommentGroupType UGC_CLIP;
        public static final CommentGroupType UGC_VIDEO;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;
        private final int value;

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;
            public static ChangeQuickRedirect changeQuickRedirect;
            public volatile transient Object robustFieldMap;

            static {
                ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
                if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 30556).isSupported) {
                    int[] iArr = new int[CommentGroupType.values().length];
                    try {
                        iArr[CommentGroupType.TRACK.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[CommentGroupType.UGC_VIDEO.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[CommentGroupType.MV.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[CommentGroupType.UGC_CLIP.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[CommentGroupType.PLAYLIST.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[CommentGroupType.FANDOM.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }
        }

        private static final /* synthetic */ CommentGroupType[] $values() {
            return new CommentGroupType[]{TRACK, UGC_VIDEO, MV, UGC_CLIP, PLAYLIST, FANDOM};
        }

        @NotNull
        public static EnumEntries<CommentGroupType> getEntries() {
            return $ENTRIES;
        }

        private CommentGroupType(String str, int i11, int i12) {
            super(str, i11);
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, i12, (Object) this, changeQuickRedirect2, false, 30557).isSupported) {
                this.value = i12;
            }
        }

        public final int getValue() {
            return this.value;
        }

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 30560).isSupported) {
                TRACK = new CommentGroupType("TRACK", 0, 0);
                UGC_VIDEO = new CommentGroupType("UGC_VIDEO", 1, 1);
                MV = new CommentGroupType("MV", 2, 2);
                UGC_CLIP = new CommentGroupType("UGC_CLIP", 3, 3);
                PLAYLIST = new CommentGroupType("PLAYLIST", 4, 4);
                FANDOM = new CommentGroupType("FANDOM", 5, 5);
                CommentGroupType[] commentGroupTypeArr$values = $values();
                $VALUES = commentGroupTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(commentGroupTypeArr$values);
                INSTANCE = new Companion(defaultConstructorMarker);
            }
        }

        public final boolean isRecommendAvailable() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30559);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return true;
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                    return false;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        public final boolean isUgc() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30562);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            int i11 = WhenMappings.$EnumSwitchMapping$0[ordinal()];
            return i11 == 2 || i11 == 4;
        }

        @NotNull
        public final GroupType toGroupType() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30563);
                if (patchProxyResultProxy.isSupported) {
                    return (GroupType) patchProxyResultProxy.result;
                }
            }
            switch (WhenMappings.$EnumSwitchMapping$0[ordinal()]) {
                case 1:
                    return GroupType.INSTANCE.getTRACK();
                case 2:
                case 3:
                    return GroupType.INSTANCE.getVIDEO();
                case 4:
                    return GroupType.INSTANCE.getUGC_CLIP();
                case 5:
                    return GroupType.INSTANCE.getPLAYLIST();
                case 6:
                    return GroupType.INSTANCE.getFANDOM();
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }

        @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\n\u0010\b\u001a\u00020\u0005*\u00020\t¨\u0006\n"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$CommentGroupType$Companion;", "", "<init>", "()V", "ofValue", "Lcom/luna/biz/comment/net/CommentApi$CommentGroupType;", "value", "", "toCommentGroupType", "Lcom/luna/common/tea/GroupType;", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nCommentApi.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommentApi.kt\ncom/luna/biz/comment/net/CommentApi$CommentGroupType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,332:1\n1#2:333\n*E\n"})
        public static final class Companion {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static ChangeQuickRedirect f119277a;

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
                ChangeQuickRedirect changeQuickRedirect = f119277a;
                if (changeQuickRedirect != null) {
                    boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 30554).isSupported;
                }
            }

            @Nullable
            public final CommentGroupType a(int i11) {
                ChangeQuickRedirect changeQuickRedirect = f119277a;
                if (changeQuickRedirect != null) {
                    PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) this, changeQuickRedirect, false, 30555);
                    if (patchProxyResultProxy.isSupported) {
                        return (CommentGroupType) patchProxyResultProxy.result;
                    }
                }
                for (CommentGroupType commentGroupType : CommentGroupType.values()) {
                    if (commentGroupType.getValue() == i11) {
                        return commentGroupType;
                    }
                }
                return null;
            }

            @NotNull
            public final CommentGroupType b(@NotNull GroupType groupType) {
                ChangeQuickRedirect changeQuickRedirect = f119277a;
                if (changeQuickRedirect != null) {
                    PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) groupType, (Object) this, changeQuickRedirect, false, 30553);
                    if (patchProxyResultProxy.isSupported) {
                        return (CommentGroupType) patchProxyResultProxy.result;
                    }
                }
                GroupType.Companion companion = GroupType.INSTANCE;
                if (Intrinsics.areEqual(groupType, companion.getTRACK())) {
                    return CommentGroupType.TRACK;
                }
                if (Intrinsics.areEqual(groupType, companion.getVIDEO())) {
                    return CommentGroupType.UGC_VIDEO;
                }
                if (Intrinsics.areEqual(groupType, companion.getMV())) {
                    return CommentGroupType.MV;
                }
                if (Intrinsics.areEqual(groupType, companion.getUGC_CLIP())) {
                    return CommentGroupType.UGC_CLIP;
                }
                return Intrinsics.areEqual(groupType, companion.getPLAYLIST()) ? CommentGroupType.PLAYLIST : CommentGroupType.TRACK;
            }
        }

        public static CommentGroupType valueOf(String str) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) null, changeQuickRedirect2, true, 30561);
                if (patchProxyResultProxy.isSupported) {
                    return (CommentGroupType) patchProxyResultProxy.result;
                }
            }
            return (CommentGroupType) Enum.valueOf(CommentGroupType.class, str);
        }

        public static CommentGroupType[] values() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect2, true, 30558);
                if (patchProxyResultProxy.isSupported) {
                    return (CommentGroupType[]) patchProxyResultProxy.result;
                }
            }
            return (CommentGroupType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$CommentSortType;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SMART_HOT", "TIME", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CommentSortType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CommentSortType[] $VALUES;
        public static final CommentSortType SMART_HOT;
        public static final CommentSortType TIME;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        @NotNull
        private final String value;

        private static final /* synthetic */ CommentSortType[] $values() {
            return new CommentSortType[]{SMART_HOT, TIME};
        }

        @NotNull
        public static EnumEntries<CommentSortType> getEntries() {
            return $ENTRIES;
        }

        private CommentSortType(String str, int i11, String str2) {
            super(str, i11);
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, i11, (Object) str2, (Object) this, changeQuickRedirect2, false, 30567).isSupported) {
                this.value = str2;
            }
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 30566).isSupported) {
                SMART_HOT = new CommentSortType("SMART_HOT", 0, "smart_hot");
                TIME = new CommentSortType("TIME", 1, "time");
                CommentSortType[] commentSortTypeArr$values = $values();
                $VALUES = commentSortTypeArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(commentSortTypeArr$values);
            }
        }

        public static CommentSortType valueOf(String str) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) null, changeQuickRedirect2, true, 30564);
                if (patchProxyResultProxy.isSupported) {
                    return (CommentSortType) patchProxyResultProxy.result;
                }
            }
            return (CommentSortType) Enum.valueOf(CommentSortType.class, str);
        }

        public static CommentSortType[] values() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect2, true, 30565);
                if (patchProxyResultProxy.isSupported) {
                    return (CommentSortType[]) patchProxyResultProxy.result;
                }
            }
            return (CommentSortType[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001f\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$DeleteParam;", "Lcom/luna/common/tea/json/KeepElement;", "commentId", "", "replyId", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getCommentId", "()Ljava/lang/String;", "getReplyId", "component1", "component2", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeleteParam implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("comment_id")
        @NotNull
        public String commentId;

        @SerializedName("reply_id")
        @Nullable
        public String replyId;
        public volatile transient Object robustFieldMap;

        public static /* synthetic */ DeleteParam copy$default(DeleteParam deleteParam, String str, String str2, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = deleteParam.commentId;
            }
            if ((i11 & 2) != 0) {
                str2 = deleteParam.replyId;
            }
            return deleteParam.copy(str, str2);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCommentId() {
            return this.commentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReplyId() {
            return this.replyId;
        }

        @NotNull
        public final DeleteParam copy(@NotNull String commentId, @Nullable String replyId) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) commentId, (Object) replyId, (Object) this, changeQuickRedirect2, false, 30580);
                if (patchProxyResultProxy.isSupported) {
                    return (DeleteParam) patchProxyResultProxy.result;
                }
            }
            return new DeleteParam(commentId, replyId);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 30577);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeleteParam)) {
                return false;
            }
            DeleteParam deleteParam = (DeleteParam) other;
            return Intrinsics.areEqual(this.commentId, deleteParam.commentId) && Intrinsics.areEqual(this.replyId, deleteParam.replyId);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30576);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            int iHashCode = this.commentId.hashCode() * 31;
            String str = this.replyId;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30578);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "DeleteParam(commentId=" + this.commentId + ", replyId=" + this.replyId + ')';
        }

        public DeleteParam(@NotNull String str, @Nullable String str2) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect2, false, 30579).isSupported) {
                this.commentId = str;
                this.replyId = str2;
            }
        }

        public /* synthetic */ DeleteParam(String str, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? "" : str2);
        }

        @NotNull
        public final String getCommentId() {
            return this.commentId;
        }

        @Nullable
        public final String getReplyId() {
            return this.replyId;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001f"}, d2 = {"Lcom/luna/biz/comment/net/CommentApi$LikeParam;", "Lcom/luna/common/tea/json/KeepElement;", "commentId", "", "replyId", "groupId", "type", "", "sceneName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLjava/lang/String;)V", "getCommentId", "()Ljava/lang/String;", "getReplyId", "getGroupId", "getType", "()J", "getSceneName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "", "toString", "biz-comment-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class LikeParam implements KeepElement {
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("comment_id")
        @NotNull
        public String commentId;

        @SerializedName("group_id")
        @NotNull
        public String groupId;

        @SerializedName("reply_id")
        @Nullable
        public String replyId;
        public volatile transient Object robustFieldMap;

        @SerializedName("scene_name")
        @NotNull
        public String sceneName;

        @SerializedName("type")
        public long type;

        public static /* synthetic */ LikeParam copy$default(LikeParam likeParam, String str, String str2, String str3, long j11, String str4, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = likeParam.commentId;
            }
            if ((i11 & 2) != 0) {
                str2 = likeParam.replyId;
            }
            String str5 = str2;
            if ((i11 & 4) != 0) {
                str3 = likeParam.groupId;
            }
            String str6 = str3;
            if ((i11 & 8) != 0) {
                j11 = likeParam.type;
            }
            long j12 = j11;
            if ((i11 & 16) != 0) {
                str4 = likeParam.sceneName;
            }
            return likeParam.copy(str, str5, str6, j12, str4);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCommentId() {
            return this.commentId;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getReplyId() {
            return this.replyId;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getGroupId() {
            return this.groupId;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final long getType() {
            return this.type;
        }

        @NotNull
        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getSceneName() {
            return this.sceneName;
        }

        @NotNull
        public final LikeParam copy(@NotNull String commentId, @Nullable String replyId, @NotNull String groupId, long type, @NotNull String sceneName) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{commentId, replyId, groupId, new Long(type), sceneName}, (Object) this, changeQuickRedirect2, false, 30585);
                if (patchProxyResultProxy.isSupported) {
                    return (LikeParam) patchProxyResultProxy.result;
                }
            }
            return new LikeParam(commentId, replyId, groupId, type, sceneName);
        }

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect2, false, 30583);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof LikeParam)) {
                return false;
            }
            LikeParam likeParam = (LikeParam) other;
            return Intrinsics.areEqual(this.commentId, likeParam.commentId) && Intrinsics.areEqual(this.replyId, likeParam.replyId) && Intrinsics.areEqual(this.groupId, likeParam.groupId) && this.type == likeParam.type && Intrinsics.areEqual(this.sceneName, likeParam.sceneName);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30582);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            int iHashCode = this.commentId.hashCode() * 31;
            String str = this.replyId;
            return ((((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.groupId.hashCode()) * 31) + b.a(this.type)) * 31) + this.sceneName.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 30584);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "LikeParam(commentId=" + this.commentId + ", replyId=" + this.replyId + ", groupId=" + this.groupId + ", type=" + this.type + ", sceneName=" + this.sceneName + ')';
        }

        public LikeParam(@NotNull String str, @Nullable String str2, @NotNull String str3, long j11, @NotNull String str4) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(new Object[]{str, str2, str3, new Long(j11), str4}, (Object) this, changeQuickRedirect2, false, 30581).isSupported) {
                this.commentId = str;
                this.replyId = str2;
                this.groupId = str3;
                this.type = j11;
                this.sceneName = str4;
            }
        }

        public /* synthetic */ LikeParam(String str, String str2, String str3, long j11, String str4, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? "" : str2, str3, j11, str4);
        }

        @NotNull
        public final String getCommentId() {
            return this.commentId;
        }

        @Nullable
        public final String getReplyId() {
            return this.replyId;
        }

        @NotNull
        public final String getGroupId() {
            return this.groupId;
        }

        public final long getType() {
            return this.type;
        }

        @NotNull
        public final String getSceneName() {
            return this.sceneName;
        }
    }
}
