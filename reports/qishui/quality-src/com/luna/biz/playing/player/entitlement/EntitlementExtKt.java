package com.luna.biz.playing.player.entitlement;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.services.apm.api.EnsureManager;
import com.luna.biz.ad.IAdService;
import com.luna.biz.ad.IAdServiceKt;
import com.luna.biz.ad.commercial.ShowVipGuideDialogData;
import com.luna.biz.ad.commercial.VipDialogType;
import com.luna.biz.ad.controller.IRewardController;
import com.luna.biz.entitlement.IEntitlementService;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.me.IMeService;
import com.luna.biz.me.IMeServiceKt;
import com.luna.biz.playing.common.config.AudioQualityConfig;
import com.luna.biz.playing.common.entitlement.PlayableEntitlementExtKt;
import com.luna.biz.playing.common.tea.ProgressBarMoveEvent;
import com.luna.biz.playing.common.tea.ProgressBarMoveFromAction;
import com.luna.biz.playing.common.video.ShouldSkipVideoWhenBackgroundKt;
import com.luna.biz.playing.player.chorus.ChorusModeAB;
import com.luna.biz.playing.player.entitlement.EntitlementExtKt;
import com.luna.biz.playing.player.queue.source.DailyMixSource;
import com.luna.biz.playing.playpage.track.seek.bar.SeekBarSettingsConfig;
import com.luna.biz.playing.playpage.track.seek.bar.ShowChorusDotConfig;
import com.luna.biz.playing.quality.QualityManagerImplKt;
import com.luna.biz.privacy.IPrivacyServiceKt;
import com.luna.common.arch.ab.player.WeakNetOptConfigKt;
import com.luna.common.arch.ab.player.WeakNetOptSettingsConfig;
import com.luna.common.arch.config.player.VideoQualityConfigV2Exp;
import com.luna.common.arch.db.entity.NetMediaType;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.db.entity.Video;
import com.luna.common.arch.db.entity.WarnInfo;
import com.luna.common.arch.download.TrackDownloadable;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.ext.QueueItemExtKt;
import com.luna.common.arch.navigation.ActivityMonitor;
import com.luna.common.arch.net.entity.BitRateInfo;
import com.luna.common.arch.net.entity.track.LimitedFreeInfoConfig;
import com.luna.common.arch.net.entity.track.NetChorus;
import com.luna.common.arch.net.entity.track.NetLimitedFreeInfo;
import com.luna.common.arch.net.entity.track.NetTrackHighlight;
import com.luna.common.arch.net.entity.track.PreviewContext;
import com.luna.common.arch.play.LunaPlaySource;
import com.luna.common.arch.play.PlaySourceExtKt;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.ILunaPlayable;
import com.luna.common.arch.playable.ILunaQueueItem;
import com.luna.common.arch.playable.ILunaQueueItemExtKt;
import com.luna.common.arch.playable.LiveRoomPlayable;
import com.luna.common.arch.playable.PlayQuality;
import com.luna.common.arch.playable.PreloadQualityDisableType;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.TrackPlayable;
import com.luna.common.arch.playable.VideoPlayable;
import com.luna.common.arch.playable.quality.QualityManager;
import com.luna.common.arch.playable.quality.QualitySettingsConfig;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.download.DownloadManager;
import com.luna.common.download.IDownloadable;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.logger.exception.EnsureNotReachHereKt;
import com.luna.common.logger.exception.ILunaEnsureManager;
import com.luna.common.player.ext.PlayerControllerExtKt;
import com.luna.common.player.kit.api.AVInfo;
import com.luna.common.player.mediaplayer.MediaResType;
import com.luna.common.player.mediaplayer.PauseReason;
import com.luna.common.player.mediaplayer.PlayModeType;
import com.luna.common.player.mediaplayer.PlayReason;
import com.luna.common.player.mediaplayer.api.IMetaMediaPlayer;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.quality.VideoQuality;
import com.luna.common.player.quality.VideoQualityKt;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.IPlayerController;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.logger.DefaultTeaLoggerKt;
import com.luna.common.tea.logger.ITeaLogger;
import com.luna.common.util.ReasonAwareBoolean;
import com.luna.common.util.ReasonAwareBooleanKt;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000´\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u001a\f\u0010\b\u001a\u00020\t*\u0004\u0018\u00010\n\u001a\u0016\u0010\u000b\u001a\u00020\f*\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u001a\n\u0010\u0010\u001a\u00020\t*\u00020\r\u001a\n\u0010\u0011\u001a\u00020\t*\u00020\r\u001a\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u001a\n\u0010\u0015\u001a\u00020\f*\u00020\r\u001a\n\u0010\u0016\u001a\u00020\t*\u00020\r\u001a\n\u0010\u0017\u001a\u00020\u0018*\u00020\u0019\u001a\u0012\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b\u001a%\u0010\u001c\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001b2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0000¢\u0006\u0002\u0010\u001f\u001a\n\u0010 \u001a\u00020!*\u00020\u0019\u001a\u0012\u0010 \u001a\u00020!*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b\u001a\u001e\u0010\"\u001a\u00020!*\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001b2\b\b\u0002\u0010#\u001a\u00020\u0018H\u0000\u001a\n\u0010$\u001a\u00020\t*\u00020\u0019\u001a\u001a\u0010 \u001a\u00020!*\u00020\r2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\t\u001a\"\u0010 \u001a\u00020!*\u00020\r2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001b\u001a\u001a\u0010 \u001a\u00020!*\u00020(2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\t\u001a\"\u0010 \u001a\u00020!*\u00020(2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u001b\u001a\u001a\u0010\u0017\u001a\u00020\u0018*\u00020\r2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\t\u001a+\u0010\u0017\u001a\u00020\u0018*\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010,\u001a\u001c\u0010\u0017\u001a\u00020\u0018*\u00020(2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\tH\u0002\u001a\"\u0010-\u001a\u00020\u0018*\u00020)2\u0006\u0010.\u001a\u00020\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0002\u001a\"\u0010-\u001a\u00020\u0018*\u0002022\u0006\u0010.\u001a\u00020\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020100H\u0002\u001a\u001e\u00103\u001a\u00020\u00182\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u0018002\u0006\u0010.\u001a\u00020\u0018H\u0002\u001a(\u00105\u001a\u000206*\u00020)2\u0006\u0010\b\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u00010\u00182\b\b\u0002\u00108\u001a\u00020\tH\u0002\u001a+\u00109\u001a\u00020\u0018*\u00020)2\u0006\u0010:\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010,\u001a+\u0010;\u001a\u00020\u0018*\u00020)2\u0006\u0010:\u001a\u00020+2\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010,\u001a#\u0010<\u001a\u00020\u0018*\u00020\u001b2\u0006\u0010=\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0002\u0010>\u001a\n\u0010?\u001a\u00020\t*\u00020(\u001a\n\u0010?\u001a\u00020\t*\u00020\u0019\u001a\n\u0010@\u001a\u000206*\u00020\u0019\u001a\u001c\u0010A\u001a\u000206*\u00020)2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0018H\u0002\u001a\u001a\u0010C\u001a\u000206*\u00020\r2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0018\u001a\u001c\u0010D\u001a\u00020\f*\u00020\r2\u0006\u0010E\u001a\u00020\t2\b\b\u0002\u0010F\u001a\u00020\t\u001a\u0011\u0010G\u001a\u0004\u0018\u00010\f*\u00020\r¢\u0006\u0002\u0010H\u001a\u0011\u0010I\u001a\u0004\u0018\u00010\f*\u00020\r¢\u0006\u0002\u0010H\u001a\u0011\u0010J\u001a\u0004\u0018\u00010\f*\u00020\r¢\u0006\u0002\u0010H\u001a\u0014\u0010K\u001a\u00020L*\u00020\r2\u0006\u0010M\u001a\u00020LH\u0000\u001aY\u0010N\u001a\u00020O*\u00020\n2\u0006\u0010P\u001a\u00020L2\u0006\u0010Q\u001a\u00020\t2\b\u0010R\u001a\u0004\u0018\u00010S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u00132#\u0010W\u001a\u001f\u0012\u0013\u0012\u00110Y¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020O\u0018\u00010X\u001ar\u0010]\u001a\u00020O*\u00020\n2\u0006\u0010P\u001a\u00020L2\u0006\u0010Q\u001a\u00020\t2\u0006\u0010^\u001a\u00020_2\b\u0010R\u001a\u0004\u0018\u00010S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u00132\n\b\u0002\u0010`\u001a\u0004\u0018\u00010L2#\u0010W\u001a\u001f\u0012\u0013\u0012\u00110Y¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020O\u0018\u00010X¢\u0006\u0002\u0010a\u001a.\u0010b\u001a\u00020O*\u00020\n2\u0006\u0010c\u001a\u00020L2\b\u0010R\u001a\u0004\u0018\u00010S2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u0013H\u0002\u001a_\u0010d\u001a\u00020O2\u0006\u0010e\u001a\u00020\n2\u0006\u0010b\u001a\u00020L2\u0006\u0010f\u001a\u00020\r2\b\u0010R\u001a\u0004\u0018\u00010S2#\u0010W\u001a\u001f\u0012\u0013\u0012\u00110Y¢\u0006\f\bZ\u0012\b\b[\u0012\u0004\b\b(\\\u0012\u0004\u0012\u00020O\u0018\u00010X2\u0006\u0010T\u001a\u00020U2\u0006\u0010V\u001a\u00020\u0013H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u001b\u0010\u0002\u001a\u00020\u00038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0004\u0010\u0005¨\u0006g"}, d2 = {"mLogger", "Lcom/luna/common/logger/HostLogger;", "mWeakNetOptConfig", "Lcom/luna/common/arch/ab/player/WeakNetOptSettingsConfig;", "getMWeakNetOptConfig", "()Lcom/luna/common/arch/ab/player/WeakNetOptSettingsConfig;", "mWeakNetOptConfig$delegate", "Lkotlin/Lazy;", "isPreview", "", "Lcom/luna/common/player/queue/api/IPlayerController;", "isPreviewForLog", "", "Lcom/luna/common/player/queue/api/IPlayable;", "playerMediaResType", "Lcom/luna/common/player/mediaplayer/MediaResType;", "canShowChorus", "hasNodes", "getUpsellConfigKey", "", "type", "getIsLimitForLog", "isHighlight", "getCandidatePlayQuality", "Lcom/luna/common/player/quality/Quality;", "Lcom/luna/common/arch/playable/TrackPlayable;", "userSelectedAudioQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "getCandidatePlayQualityWithResolvedAudioQuality", "resolvedAudioQuality", "speedKiB", "(Lcom/luna/common/arch/playable/TrackPlayable;Lcom/luna/common/arch/playable/AudioQuality;Ljava/lang/Integer;)Lcom/luna/common/player/quality/Quality;", "getPlayQuality", "Lcom/luna/common/arch/playable/PlayQuality;", "getPlayQualityWithResolvedAudioQuality", "candidatePlayQuality", "isPreloadQualityDisableByEntitlement", "playModeType", "Lcom/luna/common/player/mediaplayer/PlayModeType;", "isDashSource", "Lcom/luna/common/arch/playable/VideoPlayable;", "Lcom/luna/common/arch/db/entity/Track;", "previewContext", "Lcom/luna/common/arch/net/entity/track/PreviewContext;", "(Lcom/luna/common/arch/db/entity/Track;Lcom/luna/common/arch/net/entity/track/PreviewContext;Lcom/luna/common/arch/playable/AudioQuality;Ljava/lang/Integer;)Lcom/luna/common/player/quality/Quality;", "getPlayQualityFromAvailableQuality", TypedValues.AttributesType.S_TARGET, "availableBitRates", "", "Lcom/luna/common/arch/net/entity/BitRateInfo;", "Lcom/luna/common/arch/db/entity/Video;", "internalGetPlayQualityFromAvailableQuality", "availableQuality", "canPlayQualityV2", "Lcom/luna/common/util/ReasonAwareBoolean;", "playQuality", "checkOnlyVipPlayable", "getPlayQualityIgnoreAvailableQualityV2", "context", "getPlayQualityIgnoreAvailableQuality", "toQuality", "isVip", "(Lcom/luna/common/arch/playable/AudioQuality;ZLjava/lang/Integer;)Lcom/luna/common/player/quality/Quality;", "canPlayDownload", "canPlayDownloadWithReason", "canPlayQuality", GearStrategyConsts.EV_QUALITY, "canPlayWithReason", "getPlayStartTime", "isChorusMode", "isPlayerPlay", "getPreviewStartTime", "(Lcom/luna/common/player/queue/api/IPlayable;)Ljava/lang/Integer;", "getPreviewDuration", "getPreviewEndTime", "normalizePreviewResumeTime", "", "resumeTime", "seekToPreviewStartOrEndTimeAndPause", "", "time", "playWhenSeekSuccess", "pageEventContext", "Lcom/luna/common/tea/EventContext;", "fromAction", "Lcom/luna/biz/playing/common/tea/ProgressBarMoveFromAction;", "movePosition", "showVipGuideDialog", "Lkotlin/Function1;", "Lcom/luna/biz/ad/commercial/ShowVipGuideDialogData;", "Lkotlin/ParameterName;", "name", "data", "seekToTimeAndJudgeVip", "playReason", "Lcom/luna/common/player/mediaplayer/PlayReason;", "sentenceStartTime", "(Lcom/luna/common/player/queue/api/IPlayerController;JZLcom/luna/common/player/mediaplayer/PlayReason;Lcom/luna/common/tea/EventContext;Lcom/luna/biz/playing/common/tea/ProgressBarMoveFromAction;Ljava/lang/String;Ljava/lang/Long;Lkotlin/jvm/functions/Function1;)V", "seekToTime", "seekTime", "handleSeekOutOfPreviewArea", "playerController", BaseAd.TYPE_PLAYABLE, "biz-playing-impl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEntitlementExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EntitlementExt.kt\ncom/luna/biz/playing/player/entitlement/EntitlementExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 5 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,1073:1\n1617#2,9:1074\n1869#2:1083\n1870#2:1085\n1626#2:1086\n1617#2,9:1107\n1869#2:1116\n1870#2:1118\n1626#2:1119\n1761#2,3:1140\n543#2,6:1143\n1617#2,9:1149\n1869#2:1158\n1870#2:1160\n1626#2:1161\n1617#2,9:1162\n1869#2:1171\n1870#2:1173\n1626#2:1174\n1#3:1084\n1#3:1117\n1#3:1159\n1#3:1172\n49#4:1087\n50#4:1106\n49#4:1120\n50#4:1139\n247#5:1088\n232#5,17:1089\n247#5:1121\n232#5,17:1122\n*S KotlinDebug\n*F\n+ 1 EntitlementExt.kt\ncom/luna/biz/playing/player/entitlement/EntitlementExtKt\n*L\n479#1:1074,9\n479#1:1083\n479#1:1085\n479#1:1086\n497#1:1107,9\n497#1:1116\n497#1:1118\n497#1:1119\n512#1:1140,3\n517#1:1143,6\n552#1:1149,9\n552#1:1158\n552#1:1160\n552#1:1161\n554#1:1162,9\n554#1:1171\n554#1:1173\n554#1:1174\n479#1:1084\n497#1:1117\n552#1:1159\n554#1:1172\n481#1:1087\n481#1:1106\n499#1:1120\n499#1:1139\n481#1:1088\n481#1:1089,17\n499#1:1121\n499#1:1122,17\n*E\n"})
public final class EntitlementExtKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final HostLogger f155255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Lazy f155256b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ChangeQuickRedirect f155257c;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 104793).isSupported) {
                int[] iArr = new int[MediaResType.values().length];
                try {
                    iArr[MediaResType.VIDEO_CLIP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[MediaResType.KARAOKE_FULL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[MediaResType.FULL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[MediaResType.PREVIEW.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[NetMediaType.values().length];
                try {
                    iArr2[NetMediaType.MV.ordinal()] = 1;
                } catch (NoSuchFieldError unused5) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }
    }

    public static final boolean d(@NotNull VideoPlayable videoPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect == null) {
            return false;
        }
        PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) videoPlayable, (Object) null, changeQuickRedirect, true, 104804);
        if (patchProxyResultProxy.isSupported) {
            return patchProxyResultProxy.resultZ;
        }
        return false;
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 104835).isSupported) {
            f155255a = new HostLogger("playerMusicPlay", "EntitlementExt");
            f155256b = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: mv.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return EntitlementExtKt.R();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WeakNetOptSettingsConfig R() {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 104827);
            if (patchProxyResultProxy.isSupported) {
                return (WeakNetOptSettingsConfig) patchProxyResultProxy.result;
            }
        }
        return WeakNetOptConfigKt.a();
    }

    private static final WeakNetOptSettingsConfig r() {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 104822);
            if (patchProxyResultProxy.isSupported) {
                return (WeakNetOptSettingsConfig) patchProxyResultProxy.result;
            }
        }
        return (WeakNetOptSettingsConfig) f155256b.getValue();
    }

    public static final boolean P(@Nullable IPlayerController iPlayerController) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayerController, (Object) null, changeQuickRedirect, true, 104810);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (iPlayerController == null) {
            return false;
        }
        AVInfo aVInfoA = IMetaMediaPlayer.DefaultImpls.a(iPlayerController, null, 1, null);
        if ((aVInfoA != null ? aVInfoA.getMediaResType() : null) == MediaResType.PREVIEW) {
            return true;
        }
        IPlayable currentPlayable = PlayerControllerExtKt.getCurrentPlayable(iPlayerController);
        if (currentPlayable == null) {
            return false;
        }
        return PlayableEntitlementExtKt.w(currentPlayable);
    }

    public static final int Q(@Nullable IPlayable iPlayable, @Nullable MediaResType mediaResType) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) mediaResType, (Object) null, changeQuickRedirect, true, 104798);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (iPlayable == null || mediaResType == null) {
            return -1;
        }
        int i11 = WhenMappings.$EnumSwitchMapping$0[mediaResType.ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            return PlayableEntitlementExtKt.w(iPlayable) ? 2 : 0;
        }
        if (i11 == 4) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean j(@NotNull IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 104820);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (!ShowChorusDotConfig.f166232a.E() || IPrivacyServiceKt.isBasicMode() || PlayableEntitlementExtKt.w(iPlayable)) {
            return false;
        }
        ILunaPlayable iLunaPlayableAsLunaPlayable = PlayableExtKt.asLunaPlayable(iPlayable);
        return BooleanExtKt.isTrue(iLunaPlayableAsLunaPlayable != null ? Boolean.valueOf(iLunaPlayableAsLunaPlayable.hasChorusData()) : null);
    }

    public static final boolean L(@NotNull IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 104833);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        ILunaPlayable iLunaPlayableAsLunaPlayable = PlayableExtKt.asLunaPlayable(iPlayable);
        return BooleanExtKt.isTrue(iLunaPlayableAsLunaPlayable != null ? Boolean.valueOf(iLunaPlayableAsLunaPlayable.hasNodes()) : null);
    }

    @Nullable
    public static final String J(@NotNull IPlayable iPlayable, @Nullable String str) {
        NetLimitedFreeInfo limitedFreeInfo;
        Map<String, LimitedFreeInfoConfig> config;
        LimitedFreeInfoConfig limitedFreeInfoConfig;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) str, (Object) null, changeQuickRedirect, true, 104801);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (!(iPlayable instanceof TrackPlayable) || (limitedFreeInfo = ((TrackPlayable) iPlayable).getLimitedFreeInfo()) == null || (config = limitedFreeInfo.getConfig()) == null || (limitedFreeInfoConfig = config.get(str)) == null) {
            return null;
        }
        return limitedFreeInfoConfig.getFrequencyControlKey();
    }

    public static final int q(@NotNull IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 104823);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        return BooleanExtKt.toInt$default(Boolean.valueOf(PlayableEntitlementExtKt.s(iPlayable)), 0, 1, null);
    }

    public static final boolean N(@NotNull IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 104817);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (iPlayable instanceof TrackPlayable) {
            TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
            if (trackPlayable.isHighlightOnly() && (trackPlayable.getMPlaySource() instanceof DailyMixSource)) {
                return true;
            }
        }
        return false;
    }

    @NotNull
    public static final Quality l(@NotNull TrackPlayable trackPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 104807);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        return p(trackPlayable, AudioQualityConfig.f149372a.S(trackPlayable.getTrack()), null, 2, null);
    }

    public static /* synthetic */ Quality p(TrackPlayable trackPlayable, AudioQuality audioQuality, Integer num, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            num = null;
        }
        return o(trackPlayable, audioQuality, num);
    }

    @NotNull
    public static final Quality o(@NotNull TrackPlayable trackPlayable, @NotNull AudioQuality audioQuality, @Nullable Integer num) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) audioQuality, (Object) num, (Object) null, changeQuickRedirect, true, 104809);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        return k(trackPlayable.getTrack(), new PreviewContext(PlayableExtKt.getQueueType(trackPlayable), Boolean.valueOf(QueueItemExtKt.d(trackPlayable)), trackPlayable.getLimitedFreeInfo(), Boolean.valueOf(trackPlayable.getHasEffectivelyConsumed()), null, 16, null), audioQuality, num);
    }

    @NotNull
    public static final PlayQuality s(@NotNull TrackPlayable trackPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 104821);
            if (patchProxyResultProxy.isSupported) {
                return (PlayQuality) patchProxyResultProxy.result;
            }
        }
        return D(trackPlayable, AudioQualityConfig.f149372a.S(trackPlayable.getTrack()), null, 2, null);
    }

    @NotNull
    public static final PlayQuality t(@NotNull TrackPlayable trackPlayable, @NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) audioQuality, (Object) null, changeQuickRedirect, true, 104818);
            if (patchProxyResultProxy.isSupported) {
                return (PlayQuality) patchProxyResultProxy.result;
            }
        }
        return D(trackPlayable, AudioQualityConfig.f149372a.J(audioQuality, TrackExtKt.hasPurchased(trackPlayable.getTrack())), null, 2, null);
    }

    public static /* synthetic */ PlayQuality D(TrackPlayable trackPlayable, AudioQuality audioQuality, Quality quality, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            quality = p(trackPlayable, audioQuality, null, 2, null);
        }
        return C(trackPlayable, audioQuality, quality);
    }

    @NotNull
    public static final PlayQuality C(@NotNull TrackPlayable trackPlayable, @NotNull AudioQuality audioQuality, @NotNull Quality quality) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) audioQuality, (Object) quality, (Object) null, changeQuickRedirect, true, 104814);
            if (patchProxyResultProxy.isSupported) {
                return (PlayQuality) patchProxyResultProxy.result;
            }
        }
        QualitySettingsConfig qualitySettingsConfig = QualitySettingsConfig.f180906a;
        if (!qualitySettingsConfig.I()) {
            return new PlayQuality(quality, null);
        }
        if (O(trackPlayable)) {
            return new PlayQuality(quality, PreloadQualityDisableType.ENTITLEMENT);
        }
        PlayModeType playModeType = PlayModeType.DEFAULT;
        Quality preloadQuality = trackPlayable.getPreloadQuality(playModeType);
        if (preloadQuality == null || quality == preloadQuality) {
            return new PlayQuality(quality, null);
        }
        if (!Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.a())) {
            return new PlayQuality(quality, PreloadQualityDisableType.NOT_USER_SELECTED_QUALITY);
        }
        if (ILunaQueueItemExtKt.b(trackPlayable, preloadQuality, playModeType) < qualitySettingsConfig.J()) {
            return new PlayQuality(quality, PreloadQualityDisableType.INSUFFICIENT_CACHE_SIZE);
        }
        return new PlayQuality(preloadQuality, null);
    }

    public static final boolean O(@NotNull TrackPlayable trackPlayable) {
        IMemberShipCenter iMemberShipCenterN;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 104828);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        Quality preloadQuality = trackPlayable.getPreloadQuality(PlayModeType.DEFAULT);
        if (trackPlayable.getTrack().qualityPlayMapNotEmpty()) {
            return !h(trackPlayable.getTrack(), PlayableEntitlementExtKt.w(trackPlayable), preloadQuality, false, 4, null).getF189226a();
        }
        if (PlayableEntitlementExtKt.w(trackPlayable)) {
            return false;
        }
        IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
        if ((iEntitlementServiceA == null || (iMemberShipCenterN = iEntitlementServiceA.N()) == null) ? false : iMemberShipCenterN.isVip()) {
            return false;
        }
        return preloadQuality != null && TrackExtKt.getQualityChargeCanPlay(trackPlayable.getTrack()).contains(preloadQuality);
    }

    @NotNull
    public static final PlayQuality w(@NotNull IPlayable iPlayable, @NotNull PlayModeType playModeType, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) playModeType, z11, (Object) null, changeQuickRedirect, true, 104830);
            if (patchProxyResultProxy.isSupported) {
                return (PlayQuality) patchProxyResultProxy.result;
            }
        }
        if (iPlayable instanceof TrackPlayable) {
            return s((TrackPlayable) iPlayable);
        }
        if (iPlayable instanceof VideoPlayable) {
            return u((VideoPlayable) iPlayable, playModeType, z11);
        }
        if (iPlayable instanceof ILunaQueueItem) {
            return ((ILunaQueueItem) iPlayable).getTempPlayQuality(playModeType);
        }
        return new PlayQuality(Quality.UNKNOWN, null);
    }

    @NotNull
    public static final PlayQuality x(@NotNull IPlayable iPlayable, @NotNull PlayModeType playModeType, boolean z11, @NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) playModeType, z11, (Object) audioQuality, (Object) null, changeQuickRedirect, true, 104819);
            if (patchProxyResultProxy.isSupported) {
                return (PlayQuality) patchProxyResultProxy.result;
            }
        }
        if (iPlayable instanceof TrackPlayable) {
            return t((TrackPlayable) iPlayable, audioQuality);
        }
        if (iPlayable instanceof VideoPlayable) {
            return v((VideoPlayable) iPlayable, playModeType, z11, audioQuality);
        }
        if (iPlayable instanceof ILunaQueueItem) {
            return ((ILunaQueueItem) iPlayable).getTempPlayQuality(playModeType);
        }
        return new PlayQuality(Quality.UNKNOWN, null);
    }

    @NotNull
    public static final PlayQuality u(@NotNull VideoPlayable videoPlayable, @NotNull PlayModeType playModeType, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) videoPlayable, (Object) playModeType, z11, (Object) null, changeQuickRedirect, true, 104815);
            if (patchProxyResultProxy.isSupported) {
                return (PlayQuality) patchProxyResultProxy.result;
            }
        }
        return v(videoPlayable, playModeType, z11, AudioQualityConfig.f149372a.G());
    }

    @NotNull
    public static final PlayQuality v(@NotNull VideoPlayable videoPlayable, @NotNull PlayModeType playModeType, boolean z11, @NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) videoPlayable, (Object) playModeType, z11, (Object) audioQuality, (Object) null, changeQuickRedirect, true, 104796);
            if (patchProxyResultProxy.isSupported) {
                return (PlayQuality) patchProxyResultProxy.result;
            }
        }
        Quality qualityM = m(videoPlayable, playModeType, z11);
        Quality preloadQuality = videoPlayable.getPreloadQuality(playModeType);
        AudioQuality audioQualityK = AudioQualityConfig.K(AudioQualityConfig.f149372a, audioQuality, false, 2, null);
        if (preloadQuality == null || qualityM == preloadQuality) {
            return new PlayQuality(qualityM, null);
        }
        if (!Intrinsics.areEqual(audioQualityK, AudioQuality.INSTANCE.a())) {
            return new PlayQuality(qualityM, PreloadQualityDisableType.NOT_USER_SELECTED_QUALITY);
        }
        if (ILunaQueueItemExtKt.b(videoPlayable, preloadQuality, playModeType) < ILunaQueueItemExtKt.b(videoPlayable, qualityM, playModeType)) {
            return new PlayQuality(qualityM, PreloadQualityDisableType.INSUFFICIENT_CACHE_SIZE);
        }
        return new PlayQuality(preloadQuality, null);
    }

    @NotNull
    public static final Quality n(@NotNull IPlayable iPlayable, @NotNull PlayModeType playModeType, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) playModeType, z11, (Object) null, changeQuickRedirect, true, 104802);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        if (iPlayable instanceof TrackPlayable) {
            return l((TrackPlayable) iPlayable);
        }
        if (iPlayable instanceof VideoPlayable) {
            return m((VideoPlayable) iPlayable, playModeType, z11);
        }
        if (iPlayable instanceof LiveRoomPlayable) {
            EnsureNotReachHereKt.ensureNotReachHere$default("live not support getCandidatePlayQuality", (ILunaEnsureManager) null, 1, (Object) null);
            return Quality.UNKNOWN;
        }
        if (iPlayable instanceof ILunaQueueItem) {
            return ((ILunaQueueItem) iPlayable).getTempCandidatePlayQuality(playModeType);
        }
        return Quality.UNKNOWN;
    }

    private static final Quality k(Track track, PreviewContext previewContext, AudioQuality audioQuality, Integer num) {
        Quality qualityA;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) previewContext, (Object) audioQuality, (Object) num, (Object) null, changeQuickRedirect, true, 104838);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        if (track.qualityPlayMapNotEmpty()) {
            qualityA = B(track, previewContext, audioQuality, num);
        } else {
            qualityA = A(track, previewContext, audioQuality, num);
        }
        if (PlayableEntitlementExtKt.v(track, previewContext)) {
            List<BitRateInfo> bitRates = track.getPreview().getBitRates();
            if (bitRates == null) {
                bitRates = CollectionsKt__CollectionsKt.emptyList();
            }
            return y(track, qualityA, bitRates);
        }
        return y(track, qualityA, track.getBitRates());
    }

    private static final Quality m(VideoPlayable videoPlayable, PlayModeType playModeType, boolean z11) {
        VideoQuality videoQualityD;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) videoPlayable, (Object) playModeType, z11, (Object) null, changeQuickRedirect, true, 104836);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        if (playModeType == PlayModeType.DEFAULT || z11) {
            boolean zIsInBg = ActivityMonitor.INSTANCE.isInBg();
            NetMediaType type = videoPlayable.getVideo().getType();
            if ((type == null ? -1 : WhenMappings.$EnumSwitchMapping$1[type.ordinal()]) == 1) {
                videoQualityD = VideoQualityConfigV2Exp.f178222a.a(zIsInBg, ShouldSkipVideoWhenBackgroundKt.a(videoPlayable));
            } else {
                videoQualityD = VideoQualityConfigV2Exp.f178222a.d(zIsInBg, ShouldSkipVideoWhenBackgroundKt.a(videoPlayable));
            }
            return VideoQualityKt.a(videoQualityD);
        }
        if (playModeType == PlayModeType.ONLY_AUDIO) {
            return z(videoPlayable.getVideo(), Quality.ORIGINAL, videoPlayable.getVideo().getClip().getBitRates());
        }
        return Quality.UNKNOWN;
    }

    static /* synthetic */ ReasonAwareBoolean h(Track track, boolean z11, Quality quality, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return g(track, z11, quality, z12);
    }

    private static final ReasonAwareBoolean g(Track track, boolean z11, Quality quality, boolean z12) {
        List arrayList;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{track, new Byte(z11 ? (byte) 1 : (byte) 0), quality, new Byte(z12 ? (byte) 1 : (byte) 0)}, (Object) null, changeQuickRedirect, true, 104824);
            if (patchProxyResultProxy.isSupported) {
                return (ReasonAwareBoolean) patchProxyResultProxy.result;
            }
        }
        if (!CollectionsKt___CollectionsKt.contains(QualityManager.f180902a.b(), quality)) {
            return ReasonAwareBooleanKt.d(false, "playQuality: " + quality + " not in validQuality");
        }
        if (z11) {
            List<BitRateInfo> bitRates = track.getPreview().getBitRates();
            if (bitRates == null) {
                arrayList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                arrayList = new ArrayList();
                Iterator<T> it = bitRates.iterator();
                while (it.hasNext()) {
                    Quality qualityC = Quality.Companion.c(Quality.INSTANCE, ((BitRateInfo) it.next()).getQuality(), null, 2, null);
                    if (qualityC != null) {
                        arrayList.add(qualityC);
                    }
                }
            }
        } else {
            List<BitRateInfo> bitRates2 = track.getBitRates();
            arrayList = new ArrayList();
            Iterator<T> it2 = bitRates2.iterator();
            while (it2.hasNext()) {
                Quality qualityC2 = Quality.Companion.c(Quality.INSTANCE, ((BitRateInfo) it2.next()).getQuality(), null, 2, null);
                if (qualityC2 != null) {
                    arrayList.add(qualityC2);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return ReasonAwareBooleanKt.d(false, "availableQuality empty, bitRates: " + track.getBitRates());
        }
        if (!CollectionsKt___CollectionsKt.contains(arrayList, quality)) {
            return ReasonAwareBooleanKt.d(false, "playQuality: " + quality + " not in availableQuality: " + arrayList);
        }
        if (quality == null) {
            return ReasonAwareBooleanKt.d(false, "playQuality is null");
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (!BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.c(track, z11, quality)) : null)) {
            return ReasonAwareBooleanKt.d(false, "not canPlayQuality, playQuality: " + quality);
        }
        if (z12 && !z11 && BooleanExtKt.isTrue(track.getOnlyVipPlayable())) {
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if (BooleanExtKt.isNotTrue(iMemberShipCenterI != null ? Boolean.valueOf(iMemberShipCenterI.isVip()) : null)) {
                IBenefitCenter iBenefitCenterC2 = IEntitlementServiceKt.c();
                if (BooleanExtKt.isNotTrue(iBenefitCenterC2 != null ? Boolean.valueOf(iBenefitCenterC2.j(track)) : null) && !TrackExtKt.hasPurchased(track)) {
                    return ReasonAwareBooleanKt.d(false, "not vip");
                }
            }
        }
        return ReasonAwareBooleanKt.d(true, "canPlayQualityV2 pass");
    }

    private static final Quality B(Track track, PreviewContext previewContext, AudioQuality audioQuality, Integer num) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) previewContext, (Object) audioQuality, (Object) num, (Object) null, changeQuickRedirect, true, 104813);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
        boolean zIsVip = iMemberShipCenterI != null ? iMemberShipCenterI.isVip() : false;
        Quality qualityX = X(audioQuality, zIsVip, num);
        boolean zV = PlayableEntitlementExtKt.v(track, previewContext);
        AudioQuality audioQualityH = QualityExtKt.h(qualityX);
        Map<AudioQuality, AudioQuality> mapF = QualityManager.f180902a.f();
        while (true) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (Intrinsics.areEqual(audioQualityH, companion.f())) {
                return QualityExtKt.j(audioQualityH, zIsVip);
            }
            Quality qualityJ = audioQualityH != null ? QualityExtKt.j(audioQualityH, zIsVip) : null;
            if (h(track, zV, qualityJ, false, 4, null).getF189226a() && qualityJ != null) {
                return qualityJ;
            }
            AudioQuality audioQuality2 = mapF.get(audioQualityH);
            if (audioQuality2 == null) {
                EnsureNotReachHereKt.ensureNotReachHere$default(audioQualityH + " can not downgraded", (ILunaEnsureManager) null, 1, (Object) null);
                audioQualityH = companion.f();
            } else {
                audioQualityH = audioQuality2;
            }
        }
    }

    private static final Quality A(Track track, PreviewContext previewContext, AudioQuality audioQuality, Integer num) {
        Quality qualityJ;
        IMemberShipCenter iMemberShipCenterN;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) previewContext, (Object) audioQuality, (Object) num, (Object) null, changeQuickRedirect, true, 104800);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
        boolean zIsVip = (iEntitlementServiceA == null || (iMemberShipCenterN = iEntitlementServiceA.N()) == null) ? false : iMemberShipCenterN.isVip();
        Quality qualityX = X(audioQuality, zIsVip, num);
        List<Quality> qualityChargeCanPlay = TrackExtKt.getQualityChargeCanPlay(track);
        QualityManager qualityManager = QualityManager.f180902a;
        List<AudioQuality> listE = qualityManager.e();
        boolean zContains = listE.contains(audioQuality);
        if (PlayableEntitlementExtKt.v(track, previewContext) && zContains) {
            return qualityX;
        }
        if (zIsVip && zContains) {
            return qualityX;
        }
        if (qualityChargeCanPlay.isEmpty() && zContains) {
            return qualityX;
        }
        if (!qualityChargeCanPlay.contains(qualityX) && zContains) {
            return qualityX;
        }
        AudioQuality audioQualityH = QualityExtKt.h(qualityX);
        Map<AudioQuality, AudioQuality> mapF = qualityManager.f();
        while (true) {
            if (CollectionsKt___CollectionsKt.contains(listE, audioQualityH)) {
                if (!CollectionsKt___CollectionsKt.contains(qualityChargeCanPlay, audioQualityH != null ? QualityExtKt.j(audioQualityH, zIsVip) : null) && audioQualityH != null && (qualityJ = QualityExtKt.j(audioQualityH, zIsVip)) != null) {
                    return qualityJ;
                }
            }
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (Intrinsics.areEqual(audioQualityH, companion.f())) {
                return QualityExtKt.j(audioQualityH, zIsVip);
            }
            AudioQuality audioQuality2 = mapF.get(audioQualityH);
            if (audioQuality2 == null) {
                EnsureNotReachHereKt.ensureNotReachHere$default(audioQualityH + " can not downgraded", (ILunaEnsureManager) null, 1, (Object) null);
                audioQualityH = companion.f();
            } else {
                audioQualityH = audioQuality2;
            }
        }
    }

    private static final Quality X(AudioQuality audioQuality, boolean z11, Integer num) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, z11, (Object) num, (Object) null, changeQuickRedirect, true, 104829);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        return (!Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.a()) || num == null) ? QualityExtKt.j(audioQuality, z11) : QualityManagerImplKt.a(z11, num);
    }

    public static final boolean c(@NotNull TrackPlayable trackPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 104799);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return e(trackPlayable).getF189226a();
    }

    @NotNull
    public static final ReasonAwareBoolean e(@NotNull TrackPlayable trackPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 104834);
            if (patchProxyResultProxy.isSupported) {
                return (ReasonAwareBoolean) patchProxyResultProxy.result;
            }
        }
        IDownloadable iDownloadableI = DownloadManager.f184250a.i(trackPlayable.getPlayableId());
        TrackDownloadable trackDownloadable = iDownloadableI instanceof TrackDownloadable ? (TrackDownloadable) iDownloadableI : null;
        if (trackDownloadable == null) {
            return ReasonAwareBooleanKt.d(false, "downloadable is null");
        }
        Quality f178844j = trackDownloadable.getF178844j();
        PlayQuality playQualityS = s(trackPlayable);
        LunaPlaySource lunaPlaySourceAsLunaPlaySource = PlaySourceExtKt.asLunaPlaySource(trackPlayable.getMPlaySource());
        ReasonAwareBoolean reasonAwareBooleanI = i(trackPlayable, false, f178844j);
        if (!reasonAwareBooleanI.getF189226a()) {
            return ReasonAwareBooleanKt.b("entitlement not match", reasonAwareBooleanI);
        }
        if (!(r().isDownloadCandidateEnabled() && PlayableExtKt.isFromWeakNetQueue(trackPlayable))) {
            if (BooleanExtKt.isNotTrue(lunaPlaySourceAsLunaPlaySource != null ? Boolean.valueOf(lunaPlaySourceAsLunaPlaySource.canPlayDownload(trackDownloadable, playQualityS)) : null)) {
                return ReasonAwareBooleanKt.d(false, "playSource not match");
            }
        }
        return ReasonAwareBooleanKt.d(true, "success");
    }

    private static final ReasonAwareBoolean f(Track track, boolean z11, Quality quality) {
        IRewardController rewardController;
        IMemberShipCenter iMemberShipCenterN;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, (Object) quality, (Object) null, changeQuickRedirect, true, 104795);
            if (patchProxyResultProxy.isSupported) {
                return (ReasonAwareBoolean) patchProxyResultProxy.result;
            }
        }
        if (!QualityManager.f180902a.b().contains(quality)) {
            return ReasonAwareBooleanKt.d(false, "not valid quality: " + quality);
        }
        if (z11) {
            return ReasonAwareBooleanKt.d(true, "isPreview");
        }
        if (TrackExtKt.isDigitalAssetEver(track) && TrackExtKt.hasPurchased(track)) {
            return ReasonAwareBooleanKt.d(true, "hasPurchased");
        }
        if (com.luna.common.arch.db.entity.TrackExtKt.j(track, QualityExtKt.h(quality))) {
            return ReasonAwareBooleanKt.d(false, "albumPlayBlock");
        }
        IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
        if (BooleanExtKt.isTrue((iEntitlementServiceA == null || (iMemberShipCenterN = iEntitlementServiceA.N()) == null) ? null : Boolean.valueOf(iMemberShipCenterN.isVip()))) {
            return ReasonAwareBooleanKt.d(true, "isVip");
        }
        IMeService meService = IMeServiceKt.getMeService();
        if ((meService == null || meService.enableFilterDownloadQueue()) ? false : true) {
            return ReasonAwareBooleanKt.d(!TrackExtKt.onlyVipCanPlay(track, quality), "download onlyVipCanPlay");
        }
        if (!TrackExtKt.onlyVipCanPlay(track, quality)) {
            return ReasonAwareBooleanKt.d(true, "onlyVipCanPlay");
        }
        IAdService adService = IAdServiceKt.getAdService();
        if (((adService == null || (rewardController = adService.getRewardController()) == null) ? 0L : rewardController.v()) > 0) {
            BitRateInfo bitRateInfo = (BitRateInfo) CollectionsKt___CollectionsKt.firstOrNull((List) track.getBitRates());
            return ReasonAwareBooleanKt.d(Intrinsics.areEqual(bitRateInfo != null ? bitRateInfo.getQuality() : null, quality.getServerKey()), "reward");
        }
        return ReasonAwareBooleanKt.d(false, "default");
    }

    @NotNull
    public static final ReasonAwareBoolean i(@NotNull IPlayable iPlayable, boolean z11, @NotNull Quality quality) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, z11, (Object) quality, (Object) null, changeQuickRedirect, true, 104832);
            if (patchProxyResultProxy.isSupported) {
                return (ReasonAwareBoolean) patchProxyResultProxy.result;
            }
        }
        if (iPlayable instanceof TrackPlayable) {
            TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
            if (trackPlayable.getTrack().qualityPlayMapNotEmpty()) {
                return ReasonAwareBooleanKt.b("canPlayQualityV2", g(trackPlayable.getTrack(), z11, quality, true));
            }
            return ReasonAwareBooleanKt.b("canPlayQuality", f(trackPlayable.getTrack(), z11, quality));
        }
        ILunaPlayable iLunaPlayableAsLunaPlayable = PlayableExtKt.asLunaPlayable(iPlayable);
        return ReasonAwareBooleanKt.d(BooleanExtKt.isTrue(iLunaPlayableAsLunaPlayable != null ? Boolean.valueOf(iLunaPlayableAsLunaPlayable.canPlayQuality(quality)) : null), "no reason");
    }

    public static /* synthetic */ int F(IPlayable iPlayable, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        return E(iPlayable, z11, z12);
    }

    public static final int E(@NotNull IPlayable iPlayable, boolean z11, boolean z12) {
        long start;
        Long start2;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, z11, z12, (Object) null, changeQuickRedirect, true, 104825);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        Integer mStartPlaybackTime = iPlayable.getMStartPlaybackTime();
        if (mStartPlaybackTime != null && mStartPlaybackTime.intValue() > 0) {
            return mStartPlaybackTime.intValue();
        }
        if (!(iPlayable instanceof TrackPlayable)) {
            int headMuteEndTimeByAB = PlayableExtKt.getHeadMuteEndTimeByAB(iPlayable);
            if (headMuteEndTimeByAB <= 0 || !z12) {
                return headMuteEndTimeByAB;
            }
            iPlayable.setHasSkippedHeadMute(true);
            return headMuteEndTimeByAB;
        }
        if (z12 && PlayableEntitlementExtKt.y(iPlayable)) {
            return 0;
        }
        if (PlayableEntitlementExtKt.w(iPlayable)) {
            start = ((TrackPlayable) iPlayable).getTrack().getPreview().getStart();
        } else if (!z11) {
            TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
            if (!trackPlayable.isHighlightOnly()) {
                int headMuteEndTimeByAB2 = PlayableExtKt.getHeadMuteEndTimeByAB(iPlayable);
                if (headMuteEndTimeByAB2 <= 0 || !z12) {
                    return headMuteEndTimeByAB2;
                }
                trackPlayable.setHasSkippedHeadMute(true);
                return headMuteEndTimeByAB2;
            }
            NetTrackHighlight highlight = trackPlayable.getTrack().getHighlight();
            if (highlight == null) {
                return 0;
            }
            start = highlight.getStart();
        } else if (ChorusModeAB.f154555a.g()) {
            TrackPlayable trackPlayable2 = (TrackPlayable) iPlayable;
            NetChorus firstVocal = trackPlayable2.getTrack().getFirstVocal();
            start = (firstVocal == null || (start2 = firstVocal.getStart()) == null) ? trackPlayable2.getTrack().getPreview().getStart() : start2.longValue();
        } else {
            start = ((TrackPlayable) iPlayable).getTrack().getPreview().getStart();
        }
        return (int) start;
    }

    @Nullable
    public static final Integer I(@NotNull IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 104826);
            if (patchProxyResultProxy.isSupported) {
                return (Integer) patchProxyResultProxy.result;
            }
        }
        ILunaQueueItem iLunaQueueItemAsLunaQueueItem = PlayableExtKt.asLunaQueueItem(iPlayable);
        Integer previewStartTime = iLunaQueueItemAsLunaQueueItem != null ? iLunaQueueItemAsLunaQueueItem.getPreviewStartTime() : null;
        if (PlayableEntitlementExtKt.w(iPlayable) && previewStartTime == null) {
            EnsureNotReachHereKt.ensureNotReachHere$default(iPlayable + ", preview start time is null", (ILunaEnsureManager) null, 1, (Object) null);
        }
        return previewStartTime;
    }

    @Nullable
    public static final Integer G(@NotNull IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 104816);
            if (patchProxyResultProxy.isSupported) {
                return (Integer) patchProxyResultProxy.result;
            }
        }
        ILunaQueueItem iLunaQueueItemAsLunaQueueItem = PlayableExtKt.asLunaQueueItem(iPlayable);
        Integer previewDuration = iLunaQueueItemAsLunaQueueItem != null ? iLunaQueueItemAsLunaQueueItem.getPreviewDuration() : null;
        if (PlayableEntitlementExtKt.w(iPlayable) && previewDuration == null) {
            EnsureNotReachHereKt.ensureNotReachHere$default(iPlayable + ", preview duration is null", (ILunaEnsureManager) null, 1, (Object) null);
        }
        return previewDuration;
    }

    @Nullable
    public static final Integer H(@NotNull IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 104803);
            if (patchProxyResultProxy.isSupported) {
                return (Integer) patchProxyResultProxy.result;
            }
        }
        ILunaQueueItem iLunaQueueItemAsLunaQueueItem = PlayableExtKt.asLunaQueueItem(iPlayable);
        Integer previewEndTime = iLunaQueueItemAsLunaQueueItem != null ? iLunaQueueItemAsLunaQueueItem.getPreviewEndTime() : null;
        if (PlayableEntitlementExtKt.w(iPlayable) && previewEndTime == null) {
            EnsureNotReachHereKt.ensureNotReachHere$default(iPlayable + ", preview end time is null", (ILunaEnsureManager) null, 1, (Object) null);
        }
        return previewEndTime;
    }

    public static final long S(@NotNull IPlayable iPlayable, long j11) {
        Integer numI;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, j11, (Object) null, changeQuickRedirect, true, 104837);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultJ;
            }
        }
        if (!PlayableEntitlementExtKt.w(iPlayable) || (numI = I(iPlayable)) == null) {
            return j11;
        }
        long jIntValue = numI.intValue();
        Integer numH = H(iPlayable);
        if (numH == null) {
            return j11;
        }
        long jIntValue2 = numH.intValue();
        boolean z11 = false;
        if (jIntValue <= j11 && j11 < jIntValue2) {
            z11 = true;
        }
        return z11 ? j11 : jIntValue;
    }

    public static final void U(@NotNull final IPlayerController iPlayerController, final long j11, final boolean z11, @NotNull final PlayReason playReason, @Nullable final EventContext eventContext, @NotNull final ProgressBarMoveFromAction progressBarMoveFromAction, @NotNull final String str, @Nullable final Long l11, @Nullable final Function1<? super ShowVipGuideDialogData, Unit> function1) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null && PatchProxy.proxy(new Object[]{iPlayerController, new Long(j11), new Byte(z11 ? (byte) 1 : (byte) 0), playReason, eventContext, progressBarMoveFromAction, str, l11, function1}, (Object) null, changeQuickRedirect, true, 104794).isSupported) {
            return;
        }
        PlayerControllerExtKt.runInPlayerThread(iPlayerController, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: mv.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return EntitlementExtKt.W(l11, eventContext, progressBarMoveFromAction, str, j11, z11, playReason, iPlayerController, function1, (IPlayerController) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(Long l11, EventContext eventContext, ProgressBarMoveFromAction progressBarMoveFromAction, String str, long j11, boolean z11, PlayReason playReason, IPlayerController iPlayerController, Function1 function1, IPlayerController iPlayerController2) {
        Integer numH;
        Integer numI;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        Long lValueOf = null;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{l11, eventContext, progressBarMoveFromAction, str, new Long(j11), new Byte(z11 ? (byte) 1 : (byte) 0), playReason, iPlayerController, function1, iPlayerController2}, (Object) null, changeQuickRedirect, true, 104811);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IPlayable currentPlayable = PlayerControllerExtKt.getCurrentPlayable(iPlayerController2);
        if (!P(iPlayerController2)) {
            if (SeekBarSettingsConfig.f166204a.L() && l11 != null) {
                T(iPlayerController2, l11.longValue(), eventContext, progressBarMoveFromAction, str);
            } else {
                T(iPlayerController2, j11, eventContext, progressBarMoveFromAction, str);
            }
            if (z11 && iPlayerController2.isPaused()) {
                iPlayerController2.play(playReason);
            }
            return Unit.INSTANCE;
        }
        Long lValueOf2 = (currentPlayable == null || (numI = I(currentPlayable)) == null) ? null : Long.valueOf(numI.intValue());
        if (currentPlayable != null && (numH = H(currentPlayable)) != null) {
            lValueOf = Long.valueOf(numH.intValue());
        }
        if (lValueOf2 == null || lValueOf == null) {
            if (SeekBarSettingsConfig.f166204a.L() && l11 != null) {
                T(iPlayerController2, l11.longValue(), eventContext, progressBarMoveFromAction, str);
            } else {
                T(iPlayerController2, j11, eventContext, progressBarMoveFromAction, str);
            }
            if (z11 && iPlayerController2.isPaused()) {
                iPlayerController2.play(playReason);
            }
        } else if (j11 < lValueOf2.longValue()) {
            K(iPlayerController, lValueOf2.longValue(), currentPlayable, eventContext, function1, progressBarMoveFromAction, str);
        } else if (j11 > lValueOf.longValue()) {
            K(iPlayerController, lValueOf.longValue(), currentPlayable, eventContext, function1, progressBarMoveFromAction, str);
        } else {
            if (SeekBarSettingsConfig.f166204a.L() && l11 != null) {
                T(iPlayerController2, l11.longValue(), eventContext, progressBarMoveFromAction, str);
            } else {
                T(iPlayerController2, j11, eventContext, progressBarMoveFromAction, str);
            }
            if (z11 && iPlayerController2.isPaused()) {
                iPlayerController2.play(playReason);
            }
        }
        return Unit.INSTANCE;
    }

    private static final void T(IPlayerController iPlayerController, long j11, EventContext eventContext, ProgressBarMoveFromAction progressBarMoveFromAction, String str) {
        EventContext eventContextWithHost;
        ITeaLogger logger;
        ILunaPlayable iLunaPlayableAsLunaPlayable;
        WarnInfo warnInfo;
        Long subType;
        ILunaPlayable iLunaPlayableAsLunaPlayable2;
        WarnInfo warnInfo2;
        ILunaPlayable iLunaPlayableAsLunaPlayable3;
        WarnInfo warnInfo3;
        Integer type;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        String string = null;
        if (changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{iPlayerController, new Long(j11), eventContext, progressBarMoveFromAction, str}, (Object) null, changeQuickRedirect, true, 104812).isSupported) {
            IPlayable currentPlayable = PlayerControllerExtKt.getCurrentPlayable(iPlayerController);
            int playbackTime = iPlayerController.getPlaybackTime();
            int duration = iPlayerController.getDuration();
            IMetaMediaPlayer.DefaultImpls.d(iPlayerController, j11, null, 2, null);
            boolean zIsChorusMode = iPlayerController.isChorusMode();
            ProgressBarMoveEvent progressBarMoveEvent = new ProgressBarMoveEvent(playbackTime, duration == 0 ? 0.0f : playbackTime / duration, (int) j11, duration == 0 ? 0.0f : j11 / duration, progressBarMoveFromAction, str);
            progressBarMoveEvent.setNewUserChorus(Integer.valueOf(BooleanExtKt.toInt$default(Boolean.valueOf(zIsChorusMode), 0, 1, null)));
            progressBarMoveEvent.setWarnType((currentPlayable == null || (iLunaPlayableAsLunaPlayable3 = PlayableExtKt.asLunaPlayable(currentPlayable)) == null || (warnInfo3 = iLunaPlayableAsLunaPlayable3.getWarnInfo()) == null || (type = warnInfo3.getType()) == null) ? null : type.toString());
            progressBarMoveEvent.setWarnContent((currentPlayable == null || (iLunaPlayableAsLunaPlayable2 = PlayableExtKt.asLunaPlayable(currentPlayable)) == null || (warnInfo2 = iLunaPlayableAsLunaPlayable2.getWarnInfo()) == null) ? null : warnInfo2.getContent());
            if (currentPlayable != null && (iLunaPlayableAsLunaPlayable = PlayableExtKt.asLunaPlayable(currentPlayable)) != null && (warnInfo = iLunaPlayableAsLunaPlayable.getWarnInfo()) != null && (subType = warnInfo.getSubType()) != null) {
                string = subType.toString();
            }
            progressBarMoveEvent.setWarnSubType(string);
            if (currentPlayable == null || (eventContextWithHost = PlayableExtKt.getEventContextWithHost(currentPlayable, eventContext)) == null || (logger = DefaultTeaLoggerKt.getLogger(eventContextWithHost)) == null) {
                return;
            }
            logger.logEvent(progressBarMoveEvent);
        }
    }

    private static final void K(IPlayerController iPlayerController, long j11, IPlayable iPlayable, EventContext eventContext, Function1<? super ShowVipGuideDialogData, Unit> function1, ProgressBarMoveFromAction progressBarMoveFromAction, String str) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{iPlayerController, new Long(j11), iPlayable, eventContext, function1, progressBarMoveFromAction, str}, (Object) null, changeQuickRedirect, true, 104840).isSupported) {
            boolean zIsPlaying = iPlayerController.isPlaying();
            if (zIsPlaying) {
                iPlayerController.pause(PauseReason.BeyondAuditionRange.f185129a);
            }
            T(iPlayerController, j11, eventContext, progressBarMoveFromAction, str);
            if (function1 != null) {
                function1.invoke(new ShowVipGuideDialogData(iPlayable, Boolean.valueOf(zIsPlaying), VipDialogType.SeekOutOfPreview.f104816c));
            }
        }
    }

    private static final Quality y(Track track, Quality quality, List<BitRateInfo> list) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) quality, (Object) list, (Object) null, changeQuickRedirect, true, 104797);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Quality qualityC = Quality.Companion.c(Quality.INSTANCE, ((BitRateInfo) it.next()).getQuality(), null, 2, null);
            if (qualityC != null) {
                arrayList.add(qualityC);
            }
        }
        if (!arrayList.isEmpty()) {
            return M(arrayList, quality);
        }
        HostLogger hostLogger = f155255a;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("bitRates contains no valid quality, track: " + track + ", isPreviewResOnly: " + PlayableEntitlementExtKt.x(track));
                ALog.e(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("bitRates contains no valid quality, track: " + track + ", isPreviewResOnly: " + PlayableEntitlementExtKt.x(track));
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb3.toString()));
            }
        }
        EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalStateException("bitRates contains no valid quality"), (ILunaEnsureManager) null, 1, (Object) null);
        return quality;
    }

    private static final Quality z(Video video, Quality quality, List<BitRateInfo> list) {
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) video, (Object) quality, (Object) list, (Object) null, changeQuickRedirect, true, 104805);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Quality qualityC = Quality.Companion.c(Quality.INSTANCE, ((BitRateInfo) it.next()).getQuality(), null, 2, null);
            if (qualityC != null) {
                arrayList.add(qualityC);
            }
        }
        if (!arrayList.isEmpty()) {
            return M(arrayList, quality);
        }
        HostLogger hostLogger = f155255a;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("bitRates contains no valid quality, video: " + video);
                ALog.e(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("bitRates contains no valid quality, video: " + video);
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb3.toString()));
            }
        }
        EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalStateException("bitRates contains no valid quality"), (ILunaEnsureManager) null, 1, (Object) null);
        return quality;
    }

    private static final Quality M(List<? extends Quality> list, Quality quality) {
        boolean z11;
        Quality qualityPrevious;
        boolean z12;
        ChangeQuickRedirect changeQuickRedirect = f155257c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) list, (Object) quality, (Object) null, changeQuickRedirect, true, 104806);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    z11 = false;
                    break;
                }
                if (((Quality) it.next()) == quality) {
                    z11 = true;
                    break;
                }
            }
        } else {
            z11 = false;
            break;
        }
        if (z11) {
            return quality;
        }
        ListIterator<? extends Quality> listIterator = list.listIterator(list.size());
        do {
            if (!listIterator.hasPrevious()) {
                qualityPrevious = null;
                break;
            }
            qualityPrevious = listIterator.previous();
            Quality quality2 = qualityPrevious;
            if (quality2 == null || quality == null) {
                EnsureManager.ensureNotReachHere("internalGetPlayQualityFromAvailableQuality, availableQuality: " + list + ", target: " + quality + ",currentQuality: " + quality2);
            } else {
                z12 = quality2.getValue() <= quality.getValue();
            }
        } while (!z12);
        Quality quality3 = qualityPrevious;
        return quality3 != null ? quality3 : (Quality) CollectionsKt___CollectionsKt.first((List) list);
    }
}
