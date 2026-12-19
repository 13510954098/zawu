package com.luna.biz.entitlement.abilities.benefit;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.ies.xelement.audiott.LynxAudioTTView;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.luna.biz.entitlement.IEntitlementService;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.buss.config.UserLastSetAudioEffectKeyConfig;
import com.luna.biz.entitlement.buss.download.BenefitDownloader;
import com.luna.biz.entitlement.buss.download.DownloadEntitlementPolicy;
import com.luna.biz.entitlement.buss.download.features.DownloadQuotaCheckInterceptor;
import com.luna.biz.entitlement.buss.download.features.LoginLimitInterceptor;
import com.luna.biz.entitlement.buss.download.features.NetworkCheckInterceptor;
import com.luna.biz.entitlement.buss.download.features.OnlyVipDownloadCheckInterceptor;
import com.luna.biz.entitlement.buss.download.features.deduplication.DownloadedInterceptor;
import com.luna.biz.entitlement.buss.download.features.last_quality.RecordUserSelectedQualityInterceptor;
import com.luna.biz.entitlement.buss.download.ui.DownloadDialogManager;
import com.luna.biz.entitlement.buss.effect.AudioEffectResourceCacheService;
import com.luna.biz.entitlement.buss.effect.AudioEffectSinglePanel;
import com.luna.biz.entitlement.buss.effect.AudioEffectUpgradeDotStore;
import com.luna.biz.entitlement.buss.effect.AudioEffectUpgradeResolver;
import com.luna.biz.entitlement.buss.effect.anim.AudioEffectOptimizeSettingsConfig;
import com.luna.biz.entitlement.buss.merge.MergePanelABConfigKt;
import com.luna.biz.entitlement.buss.ringtone.RingtoneSettingsFragment;
import com.luna.biz.entitlement.buss.ringtone.play.RingtonePlaySourceDataLoader;
import com.luna.biz.entitlement.core.commerceinfo.entity.AudioEffect;
import com.luna.biz.entitlement.core.commerceinfo.entity.AudioEffectDetail;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitBell;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitDownload;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitPlayTrack;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitQuality;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitQualityTimeRange;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitSource;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitSourceStarGuardian;
import com.luna.biz.entitlement.core.commerceinfo.entity.CommerceInfoBenefitEntity;
import com.luna.biz.entitlement.core.commerceinfo.entity.QualityDetail;
import com.luna.biz.entitlement.core.commerceinfo.entity.TimeRange;
import com.luna.biz.entitlement.core.commerceinfo.include.CommerceInfoBenefitBaseInclude;
import com.luna.biz.entitlement.entity.AudioEffectDisplayInfo;
import com.luna.biz.entitlement.entity.AudioEffectResourceReadyEvent;
import com.luna.biz.entitlement.entity.QuotaDownloadTrack;
import com.luna.biz.entitlement.entity.ReportQuotaResult;
import com.luna.biz.entitlement.ext.EntitlementExtensionKt;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelOpenParams;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelPanelType;
import com.luna.biz.entitlement.scene.panel.IEntitlementPanelScene;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IIncentiveCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.entitlement.spi.IUpsellCenter;
import com.luna.biz.entitlement.upsell.QualityLocalVariabels;
import com.luna.biz.entitlement.upsell.UpsellLocalVariabels;
import com.luna.common.account.AccountManager;
import com.luna.common.arch.commercial.HiResQualityConfigKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.download.TrackDownloadable;
import com.luna.common.arch.express.LunaEvaluator;
import com.luna.common.arch.navigation.FragmentMonitor;
import com.luna.common.arch.navigation.ILunaNavigator;
import com.luna.common.arch.net.ServerTimeSynchronizer;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.download.impl.IDownloadInterceptor;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.logger.exception.EnsureNotReachHereKt;
import com.luna.common.logger.exception.ILunaEnsureManager;
import com.luna.common.player.mediaplayer.processor.api.IDataPipeline;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.FromAction;
import com.luna.common.util.DateUtilKt;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001c\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0016J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0012\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010#\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010$\u001a\u00020\u001fH\u0016J\b\u0010%\u001a\u00020\u001fH\u0016J\b\u0010&\u001a\u00020\u001fH\u0016J\b\u0010'\u001a\u00020\u001fH\u0016J\b\u0010(\u001a\u00020\u0005H\u0016J\b\u0010)\u001a\u00020\u001fH\u0016J\b\u0010*\u001a\u00020\u001fH\u0016J\b\u0010+\u001a\u00020\u001fH\u0016JR\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\b\u00104\u001a\u0004\u0018\u0001052\b\u00106\u001a\u0004\u0018\u0001072\b\u00108\u001a\u0004\u0018\u0001092\b\u0010:\u001a\u0004\u0018\u00010\u00052\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\b\u0010=\u001a\u00020\u001fH\u0016J\u0010\u0010>\u001a\u00020\u001f2\u0006\u0010?\u001a\u00020\u001fH\u0016J\u000e\u0010@\u001a\b\u0012\u0004\u0012\u00020A0\u001aH\u0016J\u0010\u0010B\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020AH\u0016J\u001a\u0010D\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u001c\u0010G\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\u0012\u0010H\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u0012\u0010I\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J \u0010J\u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\"2\u0006\u0010K\u001a\u00020\u001f2\u0006\u0010E\u001a\u00020FH\u0016J\u001c\u0010L\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020N0M2\u0006\u0010!\u001a\u00020\"H\u0002J?\u0010O\u001a\u00020-2\u0006\u0010P\u001a\u00020/2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\"0\u001a2\b\u0010R\u001a\u0004\u0018\u00010\u001f2\b\u00104\u001a\u0004\u0018\u0001052\u0006\u0010S\u001a\u00020\u001fH\u0016¢\u0006\u0002\u0010TJ\u001e\u0010U\u001a\u00020-2\u0006\u0010P\u001a\u00020/2\f\u0010Q\u001a\b\u0012\u0004\u0012\u00020\"0\u001aH\u0016J\u0010\u0010V\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u0005H\u0016J\u001a\u0010V\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u00052\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\u001c\u0010X\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010W\u001a\u0004\u0018\u00010\u0005H\u0016J\u0012\u0010Y\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010Z\u001a\u00020\u001fH\u0016J\u0012\u0010[\u001a\u0004\u0018\u00010\u00052\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0012\u0010\\\u001a\u0004\u0018\u00010\u00052\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0016\u0010]\u001a\b\u0012\u0004\u0012\u00020\u00050\u00172\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0012\u0010^\u001a\u0004\u0018\u00010_2\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0018\u0010`\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u00052\u0006\u0010a\u001a\u00020\u0005H\u0016J\u000e\u0010b\u001a\b\u0012\u0004\u0012\u00020c0\u0017H\u0016J\u0010\u0010d\u001a\u00020-2\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0010\u0010e\u001a\u00020-2\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0010\u0010f\u001a\u00020-2\u0006\u0010W\u001a\u00020\u0005H\u0016J\u0010\u0010g\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u0005H\u0016J\u000e\u0010h\u001a\b\u0012\u0004\u0012\u00020i0\u001aH\u0016J\b\u0010j\u001a\u00020kH\u0016J&\u0010l\u001a\u00020-2\b\u0010m\u001a\u0004\u0018\u0001072\b\u0010n\u001a\u0004\u0018\u00010o2\b\u00104\u001a\u0004\u0018\u000105H\u0016J\b\u0010p\u001a\u00020qH\u0016J\b\u0010r\u001a\u00020\u001fH\u0016J\u0012\u0010r\u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016J\b\u0010s\u001a\u00020\u001fH\u0016J\b\u0010t\u001a\u00020\u001fH\u0016J\u0012\u0010u\u001a\u00020\u001f2\b\u0010W\u001a\u0004\u0018\u00010\u0005H\u0016J&\u0010v\u001a\u00020\u001f*\u00020\"2\u0006\u0010w\u001a\u00020\u00052\u0010\u0010x\u001a\f\u0012\u0004\u0012\u00020\u0005\u0012\u0002\b\u00030MH\u0002J\u0016\u0010y\u001a\u00020\u001f*\u0004\u0018\u00010N2\u0006\u0010z\u001a\u00020{H\u0002J\u0016\u0010|\u001a\u00020\u001f*\u0004\u0018\u00010}2\u0006\u0010z\u001a\u00020{H\u0002J\u0012\u0010~\u001a\b\u0012\u0004\u0012\u00020\u00050\u007f*\u00020\"H\u0002J\u0015\u0010\u0080\u0001\u001a\u0004\u0018\u00010{*\u00020}H\u0002¢\u0006\u0003\u0010\u0081\u0001J-\u0010\u0082\u0001\u001a\u00020\u001f2\t\u0010\u0083\u0001\u001a\u0004\u0018\u00010{2\t\u0010\u0084\u0001\u001a\u0004\u0018\u00010{2\u0006\u0010z\u001a\u00020{H\u0002¢\u0006\u0003\u0010\u0085\u0001R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0086\u0001"}, d2 = {"Lcom/luna/biz/entitlement/abilities/benefit/BenefitCenter;", "Lcom/luna/biz/entitlement/spi/IBenefitCenter;", "<init>", "()V", "STAR_GUARDIAN_LOG_TAG", "", "repo", "Lcom/luna/biz/entitlement/abilities/benefit/BenefitCenterRepo;", "mLogger", "Lcom/luna/common/logger/HostLogger;", "getMLogger", "()Lcom/luna/common/logger/HostLogger;", "mLogger$delegate", "Lkotlin/Lazy;", "mStarGuardianLogger", "getMStarGuardianLogger", "mStarGuardianLogger$delegate", "mQualityTrialCenter", "Lcom/luna/biz/entitlement/abilities/benefit/AudioTrialCenter;", "getMQualityTrialCenter", "()Lcom/luna/biz/entitlement/abilities/benefit/AudioTrialCenter;", "mQualityTrialCenter$delegate", "queryDownloadQuota", "Lio/reactivex/Observable;", "Lcom/luna/biz/entitlement/entity/QuotaDownloadTrack;", "trackDownloadableList", "", "Lcom/luna/common/arch/download/TrackDownloadable;", "downloadQuoteAction", "Lcom/luna/biz/entitlement/entity/ReportQuotaResult;", "canPlayCompleteSong", "", "hasArtistGuardianPlayBenefit", "track", "Lcom/luna/common/arch/db/entity/Track;", "isStarGuardianTrack", "canShowRewardAd", "audioEffectFunctionSupported", "audioEffectFunctionSupportedOptimize", "isAudioEffectSelectDialogShowing", "getUserSelectAudioEffectKey", "isAudioEffectFreeUse", "isAudioEffectEntryOptEnable", "isLossLessRenameEnable", "openEntitlementPanel", "", "mHostFragment", "Lcom/luna/common/arch/page/fragment/BaseFragment;", "panelType", "Lcom/luna/biz/entitlement/scene/panel/EntitlementPanelPanelType;", "scene", "Lcom/luna/biz/entitlement/scene/panel/IEntitlementPanelScene;", "eventContext", "Lcom/luna/common/tea/EventContext;", "curPlayable", "Lcom/luna/common/player/queue/api/IPlayable;", "fromAction", "Lcom/luna/common/tea/FromAction;", "benefitKey", "openParams", "Lcom/luna/biz/entitlement/scene/panel/EntitlementPanelOpenParams;", "isEnableMergePanel", "isEnableEffectEntranceInSongTab", "enableOptimize", "getUserAvailableQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "canSelectAudioQuality", "audioQuality", "canDownloadQuality", GearStrategyConsts.EV_QUALITY, "Lcom/luna/common/player/quality/Quality;", "hasArtistGuardianQualityBenefit", "hasArtistGuardianDownloadBenefit", "hasArtistGuardianRingtoneBenefit", "canPlayQuality", "isPreview", "getQualityVariables", "", "", "tryDownload", WidgetService.PARAM_FRAGMENT, "tracks", "afterLogin", "fromRightBottom", "(Lcom/luna/common/arch/page/fragment/BaseFragment;Ljava/util/List;Ljava/lang/Boolean;Lcom/luna/common/tea/EventContext;Z)V", "showDownloadQualityPanel", "audioEffectUserCanSelect", "effectKey", "hasArtistGuardianAudioEffectBenefit", "hasArtistGuardianAnyAudioEffectBenefit", "hasActiveArtistGuardianAudioEffectBenefit", "getAudioEffectConfigUrl", "getCachedAudioEffectConfig", "loadAudioEffectConfig", "getAudioEffectDisplayInfo", "Lcom/luna/biz/entitlement/entity/AudioEffectDisplayInfo;", "hasDownloadedAudioEffectConfig", "expectedVersion", "observeAudioEffectResourceReady", "Lcom/luna/biz/entitlement/entity/AudioEffectResourceReadyEvent;", "recordAudioEffectUpgradeDotShown", "markAudioEffectUpgradeClicked", "markAudioEffectUpgradeUsed", "isAudioEffectUpgradeAcknowledged", "getDownloadInterceptors", "Lcom/luna/common/download/impl/IDownloadInterceptor;", "getAudioTrialCenter", "Lcom/luna/biz/entitlement/spi/IAudioTrailCenter;", "openRingtoneSettingsPage", BaseAd.TYPE_PLAYABLE, "navigator", "Lcom/luna/common/arch/navigation/ILunaNavigator;", "getRingtonePlayableSourceLoader", "Lcom/luna/common/player/mediaplayer/processor/api/IDataPipeline;", "hasRingtoneEntitlement", "isInRingtoneSettingsPage", "newEffectDialogHeightRule", "supportAudioEffect", "hasValidArtistBenefit", "benefitType", "artistTimeRangeMap", "isValidAt", LynxAudioTTView.CALLBACK_PARAMS_KEY_CURRENT_TIME, "", "isValidTimeRangeAt", "Lcom/google/gson/JsonElement;", "getTrackArtistIds", "", "asLongOrNull", "(Lcom/google/gson/JsonElement;)Ljava/lang/Long;", "isValidTimeRange", "startTime", "endTime", "(Ljava/lang/Long;Ljava/lang/Long;J)Z", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBenefitCenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BenefitCenter.kt\ncom/luna/biz/entitlement/abilities/benefit/BenefitCenter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 4 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,620:1\n1193#2,2:621\n1267#2,4:623\n774#2:637\n865#2,2:638\n1617#2,9:640\n1869#2:649\n1870#2:651\n1626#2:652\n1761#2,3:716\n1761#2,2:729\n1761#2,3:731\n1763#2:734\n1761#2,3:745\n1563#2:782\n1634#2,3:783\n1761#2,3:786\n774#2:799\n865#2,2:800\n37#3:627\n38#3:636\n53#3:653\n54#3:666\n37#3:667\n38#3:676\n53#3:677\n54#3:690\n37#3:691\n38#3:700\n29#3:705\n30#3:714\n29#3:719\n30#3:728\n29#3:735\n30#3:744\n29#3:748\n30#3:757\n53#3:758\n54#3:771\n37#3:772\n38#3:781\n29#3:789\n30#3:798\n181#4,8:628\n232#4,12:654\n181#4,8:668\n232#4,12:678\n181#4,8:692\n181#4,8:706\n181#4,8:720\n181#4,8:736\n181#4,8:749\n232#4,12:759\n181#4,8:773\n181#4,8:790\n1#5:650\n1#5:715\n216#6,2:701\n216#6,2:703\n*S KotlinDebug\n*F\n+ 1 BenefitCenter.kt\ncom/luna/biz/entitlement/abilities/benefit/BenefitCenter\n*L\n87#1:621,2\n87#1:623,4\n195#1:637\n195#1:638,2\n198#1:640,9\n198#1:649\n198#1:651\n198#1:652\n408#1:716,3\n432#1:729,2\n437#1:731,3\n432#1:734\n454#1:745,3\n565#1:782\n565#1:783,3\n575#1:786,3\n608#1:799\n608#1:800,2\n100#1:627\n100#1:636\n269#1:653\n269#1:666\n272#1:667\n272#1:676\n324#1:677\n324#1:690\n327#1:691\n327#1:700\n346#1:705\n346#1:714\n415#1:719\n415#1:728\n439#1:735\n439#1:744\n457#1:748\n457#1:757\n535#1:758\n535#1:771\n538#1:772\n538#1:781\n578#1:789\n578#1:798\n100#1:628,8\n269#1:654,12\n272#1:668,8\n324#1:678,12\n327#1:692,8\n346#1:706,8\n415#1:720,8\n439#1:736,8\n457#1:749,8\n535#1:759,12\n538#1:773,8\n578#1:790,8\n198#1:650\n338#1:701,2\n342#1:703,2\n*E\n"})
public final class BenefitCenter implements IBenefitCenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final BenefitCenter f122545a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final BenefitCenterRepo f122546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final Lazy f122547c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final Lazy f122548d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final Lazy f122549e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ChangeQuickRedirect f122550f;

    private BenefitCenter() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 37011).isSupported;
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_STEREO_PLAYBACK_PARAMETER_UPDATED).isSupported) {
            f122545a = new BenefitCenter();
            f122546b = new BenefitCenterRepo();
            f122547c = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.abilities.benefit.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BenefitCenter.h0();
                }
            });
            f122548d = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.abilities.benefit.s
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BenefitCenter.j0();
                }
            });
            f122549e = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.abilities.benefit.t
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return BenefitCenter.i0();
                }
            });
        }
    }

    private final HostLogger X() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37027);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return (HostLogger) f122547c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HostLogger h0() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 37022);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return new HostLogger("entitlement_module", "BenefitCenterImpl");
    }

    private final HostLogger Z() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SOFT_GAIN);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return (HostLogger) f122548d.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HostLogger j0() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 37043);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return new HostLogger("StarGuardianBenefit", "BenefitCenter");
    }

    private final AudioTrialCenter Y() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37001);
            if (patchProxyResultProxy.isSupported) {
                return (AudioTrialCenter) patchProxyResultProxy.result;
            }
        }
        return (AudioTrialCenter) f122549e.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioTrialCenter i0() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 37009);
            if (patchProxyResultProxy.isSupported) {
                return (AudioTrialCenter) patchProxyResultProxy.result;
            }
        }
        return new AudioTrialCenter(f122546b);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public Observable<ReportQuotaResult> m(@NotNull List<TrackDownloadable> list) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect, false, 36995);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        return f122546b.n(list);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean b() {
        BenefitPlayTrack playTrack;
        Long expiredTime;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36984);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        long jLongValue = (commerceInfoBenefitEntityN == null || (playTrack = commerceInfoBenefitEntityN.getPlayTrack()) == null || (expiredTime = playTrack.getExpiredTime()) == null) ? 0L : expiredTime.longValue();
        long jConvert = TimeUnit.MILLISECONDS.convert(jLongValue, TimeUnit.SECONDS);
        HostLogger hostLoggerX = X();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("canPlayCompleteSong expired:");
        sb2.append(jLongValue);
        sb2.append(",server:");
        ServerTimeSynchronizer serverTimeSynchronizer = ServerTimeSynchronizer.INSTANCE;
        sb2.append(serverTimeSynchronizer.getServerUTCMillis());
        String string = sb2.toString();
        String tag = hostLoggerX.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLoggerX.getHostName() + "-> " + string));
            } else {
                ALog.i(lazyLogger.buildTag(tag), hostLoggerX.getHostName() + "-> " + string);
            }
        }
        return jLongValue > 0 && jConvert >= serverTimeSynchronizer.getServerUTCMillis();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean j(@Nullable Track track) {
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN;
        BenefitPlayTrack playTrack;
        Map<String, TimeRange> artistPlayTrackTimeRangeMap;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) this, changeQuickRedirect, false, 36994);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (track == null || (commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n()) == null || (playTrack = commerceInfoBenefitEntityN.getPlayTrack()) == null || (artistPlayTrackTimeRangeMap = playTrack.getArtistPlayTrackTimeRangeMap()) == null) {
            return false;
        }
        return d0(track, "play_track", artistPlayTrackTimeRangeMap);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean l(@Nullable Track track) {
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN;
        BenefitSource source;
        BenefitSourceStarGuardian starGuardian;
        Map<String, TimeRange> artistIdMap;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) this, changeQuickRedirect, false, 36997);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (track == null || (commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n()) == null || (source = commerceInfoBenefitEntityN.getSource()) == null || (starGuardian = source.getStarGuardian()) == null || (artistIdMap = starGuardian.getArtistIdMap()) == null) {
            return false;
        }
        return d0(track, "star_guardian_source", artistIdMap);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean J() {
        IIncentiveCenter iIncentiveCenterE;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36985);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
        return (iEntitlementServiceA == null || (iIncentiveCenterE = iEntitlementServiceA.E()) == null || !iIncentiveCenterE.h()) ? false : true;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean r() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CHANNEL_EXPAND_LEFT_RIGHT_DIFF);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return !CommerceInfoBenefitBaseInclude.f124088i.S().isEmpty();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean O() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37024);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return !CommerceInfoBenefitBaseInclude.f124088i.Y().isEmpty();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean a() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37034);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AudioEffectSinglePanel.f122960r.f();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public String M() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37012);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return UserLastSetAudioEffectKeyConfig.f122733b.value();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean z() {
        AudioEffectTrial audioEffectTrialA;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37028);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        return ((iAudioTrailCenterB == null || (audioEffectTrialA = iAudioTrailCenterB.a()) == null) ? 0L : audioEffectTrialA.getF124520c()) > 0;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean D() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36993);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AudioEffectOptimizeSettingsConfig.f123025a.E();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean d() {
        Map<String, String> mapT;
        String str;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_WATER_MARK_WORKING);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
        if (iUpsellCenterL == null || (mapT = iUpsellCenterL.t()) == null || (str = mapT.get("quality_lossless_rename")) == null) {
            return false;
        }
        return Boolean.parseBoolean(str);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public void C(@NotNull BaseFragment baseFragment, @NotNull EntitlementPanelPanelType entitlementPanelPanelType, @NotNull IEntitlementPanelScene iEntitlementPanelScene, @Nullable EventContext eventContext, @Nullable IPlayable iPlayable, @Nullable FromAction fromAction, @Nullable String str, @Nullable EntitlementPanelOpenParams entitlementPanelOpenParams) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseFragment, (Object) entitlementPanelPanelType, (Object) iEntitlementPanelScene, (Object) eventContext, (Object) iPlayable, (Object) fromAction, (Object) str, (Object) entitlementPanelOpenParams, (Object) this, changeQuickRedirect, false, 37037).isSupported) {
            EntitlementPanelDispatch.f122556a.a(baseFragment, entitlementPanelPanelType, iEntitlementPanelScene, eventContext, iPlayable, fromAction, str, entitlementPanelOpenParams);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean K() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37017);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return MergePanelABConfigKt.b();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean R(boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(z11, (Object) this, changeQuickRedirect, false, 36981);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (!AccountManager.INSTANCE.isLogin()) {
            return false;
        }
        if (z11) {
            return CommerceInfoBenefitBaseInclude.f124088i.d0();
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        return BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.r()) : null);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public List<AudioQuality> p() {
        BenefitQuality quality;
        List<QualityDetail> qualityList;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37036);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        if (commerceInfoBenefitEntityN == null || (quality = commerceInfoBenefitEntityN.getQuality()) == null || (qualityList = quality.getQualityList()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : qualityList) {
            Long f124075e = ((QualityDetail) obj).getF124075e();
            long jLongValue = f124075e != null ? f124075e.longValue() : 0L;
            if (jLongValue != 0 && jLongValue > DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Quality qualityC = Quality.Companion.c(Quality.INSTANCE, ((QualityDetail) it.next()).getF124071a(), null, 2, null);
            AudioQuality audioQualityH = qualityC != null ? QualityExtKt.h(qualityC) : null;
            AudioQuality audioQuality = (Intrinsics.areEqual(audioQualityH, AudioQuality.INSTANCE.c()) && HiResQualityConfigKt.a().getF177240b()) ? null : audioQualityH;
            if (audioQuality != null) {
                arrayList2.add(audioQuality);
            }
        }
        return arrayList2;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean S(@NotNull AudioQuality audioQuality) {
        IMemberShipCenter iMemberShipCenterN;
        IMemberShipCenter iMemberShipCenterN2;
        IMemberShipCenter iMemberShipCenterN3;
        IMemberShipCenter iMemberShipCenterN4;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 37010);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        List<AudioQuality> listP = p();
        if (listP.isEmpty()) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (!Intrinsics.areEqual(audioQuality, companion.a())) {
                Boolean boolValueOf = null;
                if (Intrinsics.areEqual(audioQuality, companion.d())) {
                    if (!HiResQualityConfigKt.a().getF177239a()) {
                        return false;
                    }
                    IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
                    if (iEntitlementServiceA != null && (iMemberShipCenterN4 = iEntitlementServiceA.N()) != null) {
                        boolValueOf = Boolean.valueOf(iMemberShipCenterN4.j());
                    }
                    if (!BooleanExtKt.isTrue(boolValueOf)) {
                        return false;
                    }
                } else if (Intrinsics.areEqual(audioQuality, companion.g())) {
                    if (!SpatialQualityConfig.f177253a.F()) {
                        return false;
                    }
                    IEntitlementService iEntitlementServiceA2 = IEntitlementServiceKt.a();
                    if (iEntitlementServiceA2 != null && (iMemberShipCenterN3 = iEntitlementServiceA2.N()) != null) {
                        boolValueOf = Boolean.valueOf(iMemberShipCenterN3.j());
                    }
                    if (!BooleanExtKt.isTrue(boolValueOf)) {
                        return false;
                    }
                } else if (Intrinsics.areEqual(audioQuality, companion.e())) {
                    IEntitlementService iEntitlementServiceA3 = IEntitlementServiceKt.a();
                    if (!BooleanExtKt.isTrue((iEntitlementServiceA3 == null || (iMemberShipCenterN2 = iEntitlementServiceA3.N()) == null) ? null : Boolean.valueOf(iMemberShipCenterN2.j()))) {
                        IEntitlementService iEntitlementServiceA4 = IEntitlementServiceKt.a();
                        if (iEntitlementServiceA4 != null && (iMemberShipCenterN = iEntitlementServiceA4.N()) != null) {
                            boolValueOf = Boolean.valueOf(iMemberShipCenterN.k());
                        }
                        if (!BooleanExtKt.isTrue(boolValueOf)) {
                            return false;
                        }
                    }
                } else if (!Intrinsics.areEqual(audioQuality, companion.b())) {
                    if (Intrinsics.areEqual(audioQuality, companion.c())) {
                        if (HiResQualityConfigKt.a().getF177240b()) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(audioQuality, companion.f())) {
                        EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalArgumentException("unknown audio quality"), (ILunaEnsureManager) null, 1, (Object) null);
                        return false;
                    }
                }
            }
            return true;
        }
        return listP.contains(audioQuality);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean n(@NotNull Track track, @Nullable Quality quality) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) quality, (Object) this, changeQuickRedirect, false, 37007);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        String strF = EntitlementExtensionKt.f(track, quality);
        Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(QualityLocalVariabels.f124588a.a());
        mutableMap.putAll(f122545a.a0(track));
        boolean z11 = false;
        try {
            Object objB = LunaEvaluator.f178942a.b(strF, mutableMap, false);
            if ((objB instanceof Boolean) && Intrinsics.areEqual(objB, Boolean.TRUE)) {
                z11 = true;
            }
        } catch (Exception e11) {
            HostLogger hostLoggerX = X();
            String tag = hostLoggerX.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, e11, hostLoggerX.getHostName() + "-> downloadPlayQuality error"));
                } else {
                    ALog.e(lazyLogger.buildTag(tag), hostLoggerX.getHostName() + "-> downloadPlayQuality error", e11);
                }
            }
        }
        HostLogger hostLoggerX2 = X();
        String str = "downloadPlayQuality expression:" + strF + ",result:" + z11;
        String tag2 = hostLoggerX2.getTag();
        LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
        if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger2.ensureLoggerInited()) {
                lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, hostLoggerX2.getHostName() + "-> " + str));
            } else {
                ALog.i(lazyLogger2.buildTag(tag2), hostLoggerX2.getHostName() + "-> " + str);
            }
        }
        return z11;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean F(@Nullable Track track, @Nullable Quality quality) {
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN;
        BenefitQuality quality2;
        Map<String, BenefitQualityTimeRange> artistQualityTimeRangeMap;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) quality, (Object) this, changeQuickRedirect, false, 36982);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (track == null || (commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n()) == null || (quality2 = commerceInfoBenefitEntityN.getQuality()) == null || (artistQualityTimeRangeMap = quality2.getArtistQualityTimeRangeMap()) == null) {
            return false;
        }
        return d0(track, GearStrategyConsts.EV_QUALITY, artistQualityTimeRangeMap);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean i(@Nullable Track track) {
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN;
        BenefitDownload download;
        Map<String, TimeRange> artistDownloadTimeRangeMap;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) this, changeQuickRedirect, false, 36999);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (track == null || (commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n()) == null || (download = commerceInfoBenefitEntityN.getDownload()) == null || (artistDownloadTimeRangeMap = download.getArtistDownloadTimeRangeMap()) == null) {
            return false;
        }
        return d0(track, "download", artistDownloadTimeRangeMap);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean c(@NotNull Track track, boolean z11, @NotNull Quality quality) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, (Object) quality, (Object) this, changeQuickRedirect, false, 37003);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (z11) {
            return true;
        }
        String strG = EntitlementExtensionKt.g(track, quality);
        Map<String, ? extends Object> mutableMap = MapsKt__MapsKt.toMutableMap(QualityLocalVariabels.f124588a.a());
        mutableMap.putAll(f122545a.a0(track));
        boolean z12 = false;
        try {
            Object objB = LunaEvaluator.f178942a.b(strG, mutableMap, false);
            z12 = (objB instanceof Boolean) && Intrinsics.areEqual(objB, Boolean.TRUE);
        } catch (Exception e11) {
            HostLogger hostLoggerX = X();
            String tag = hostLoggerX.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, e11, hostLoggerX.getHostName() + "-> canPlayQuality error"));
                } else {
                    ALog.e(lazyLogger.buildTag(tag), hostLoggerX.getHostName() + "-> canPlayQuality error", e11);
                }
            }
        }
        HostLogger hostLoggerX2 = X();
        String str = "canPlayQuality expression:" + strG + ",result:" + z12;
        String tag2 = hostLoggerX2.getTag();
        LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
        if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger2.ensureLoggerInited()) {
                lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, hostLoggerX2.getHostName() + "-> " + str));
            } else {
                ALog.i(lazyLogger2.buildTag(tag2), hostLoggerX2.getHostName() + "-> " + str);
            }
        }
        return z12;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0084  */
    private final Map<String, Object> a0(Track track) {
        Map<String, BenefitQualityTimeRange> mapEmptyMap;
        BenefitQuality quality;
        Map<String, BenefitQualityTimeRange> artistQualityTimeRangeMap;
        BenefitQuality quality2;
        Map<String, BenefitQualityTimeRange> artistQualityTimeRangeMap2;
        BenefitQuality quality3;
        Map<String, BenefitQualityTimeRange> artistQualityTimeRangeMap3;
        BenefitQuality quality4;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) this, changeQuickRedirect, false, 37013);
            if (patchProxyResultProxy.isSupported) {
                return (Map) patchProxyResultProxy.result;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        if (commerceInfoBenefitEntityN == null || (quality4 = commerceInfoBenefitEntityN.getQuality()) == null || (mapEmptyMap = quality4.getBenefitQualityMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
        Iterator<Map.Entry<String, BenefitQualityTimeRange>> it = mapEmptyMap.entrySet().iterator();
        while (true) {
            boolean z11 = true;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, BenefitQualityTimeRange> next = it.next();
            String key = next.getKey();
            Long f124066a = next.getValue().getF124066a();
            if ((f124066a != null ? f124066a.longValue() : 0L) >= jN) {
                z11 = false;
            } else {
                Long f124067b = next.getValue().getF124067b();
                if ((f124067b != null ? f124067b.longValue() : 0L) <= jN) {
                    z11 = false;
                }
            }
            linkedHashMap.put(key, Boolean.valueOf(z11));
        }
        Set<String> setB0 = b0(track);
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN2 = CommerceInfoBenefitBaseInclude.f124088i.n();
        if (commerceInfoBenefitEntityN2 != null && (quality3 = commerceInfoBenefitEntityN2.getQuality()) != null && (artistQualityTimeRangeMap3 = quality3.getArtistQualityTimeRangeMap()) != null) {
            for (Map.Entry<String, BenefitQualityTimeRange> entry : artistQualityTimeRangeMap3.entrySet()) {
                String key2 = entry.getKey();
                linkedHashMap.put("star_guardian_quality_artist_" + key2, Boolean.valueOf(setB0.contains(key2) && f122545a.e0(entry.getValue(), jN)));
            }
        }
        HostLogger hostLoggerZ = Z();
        String tag = hostLoggerZ.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            Set<String> setKeySet = null;
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLoggerZ.getHostName());
                sb2.append("-> ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("qualityVariables trackId=");
                sb3.append(track.getId());
                sb3.append(", artistIds=");
                sb3.append(setB0);
                sb3.append(", artistMapKeys=");
                CommerceInfoBenefitEntity commerceInfoBenefitEntityN3 = CommerceInfoBenefitBaseInclude.f124088i.n();
                if (commerceInfoBenefitEntityN3 != null && (quality = commerceInfoBenefitEntityN3.getQuality()) != null && (artistQualityTimeRangeMap = quality.getArtistQualityTimeRangeMap()) != null) {
                    setKeySet = artistQualityTimeRangeMap.keySet();
                }
                sb3.append(setKeySet);
                sb3.append(", currentTime=");
                sb3.append(jN);
                sb2.append(sb3.toString());
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLoggerZ.getHostName());
                sb4.append("-> ");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("qualityVariables trackId=");
                sb5.append(track.getId());
                sb5.append(", artistIds=");
                sb5.append(setB0);
                sb5.append(", artistMapKeys=");
                CommerceInfoBenefitEntity commerceInfoBenefitEntityN4 = CommerceInfoBenefitBaseInclude.f124088i.n();
                if (commerceInfoBenefitEntityN4 != null && (quality2 = commerceInfoBenefitEntityN4.getQuality()) != null && (artistQualityTimeRangeMap2 = quality2.getArtistQualityTimeRangeMap()) != null) {
                    setKeySet = artistQualityTimeRangeMap2.keySet();
                }
                sb5.append(setKeySet);
                sb5.append(", currentTime=");
                sb5.append(jN);
                sb4.append(sb5.toString());
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
            }
        }
        linkedHashMap.put("purchased_album", Boolean.valueOf(TrackExtKt.hasPurchased(track)));
        return linkedHashMap;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public void s(@NotNull BaseFragment baseFragment, @NotNull List<Track> list, @Nullable Boolean bool, @Nullable EventContext eventContext, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseFragment, (Object) list, (Object) bool, (Object) eventContext, z11, (Object) this, changeQuickRedirect, false, 37018).isSupported) {
            BenefitDownloader.f122735a.c(baseFragment, list, bool, eventContext, z11);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public void N(@NotNull BaseFragment baseFragment, @NotNull List<Track> list) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseFragment, (Object) list, (Object) this, changeQuickRedirect, false, 36989).isSupported) {
            DownloadDialogManager.f122767a.s(list, baseFragment, false, null, false, (96 & 32) != 0 ? false : false, (96 & 64) != 0 ? null : null);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean L(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 37035);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return CommerceInfoBenefitBaseInclude.f124088i.M(str);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean u(@NotNull String str, @Nullable Track track) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) track, (Object) this, changeQuickRedirect, false, 37038);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return CommerceInfoBenefitBaseInclude.f124088i.N(str, track);
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bc  */
    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean v(@Nullable Track track, @Nullable String str) {
        AudioEffect audioEffect;
        JsonElement artistAudioEffectMap;
        JsonObject asJsonObject;
        boolean z11;
        JsonElement jsonElement;
        JsonObject asJsonObject2;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) str, (Object) this, changeQuickRedirect, false, 37002);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        boolean z12 = false;
        if (track == null) {
            return false;
        }
        if (str == null || str.length() == 0) {
            return false;
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        if (commerceInfoBenefitEntityN != null && (audioEffect = commerceInfoBenefitEntityN.getAudioEffect()) != null && (artistAudioEffectMap = audioEffect.getArtistAudioEffectMap()) != null) {
            long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
            if (!artistAudioEffectMap.isJsonObject()) {
                artistAudioEffectMap = null;
            }
            if (artistAudioEffectMap != null && (asJsonObject = artistAudioEffectMap.getAsJsonObject()) != null) {
                Set<String> setB0 = b0(track);
                Set<String> set = setB0;
                if (!(set instanceof Collection) || !set.isEmpty()) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        JsonElement jsonElement2 = asJsonObject.get((String) it.next());
                        BenefitCenter benefitCenter = f122545a;
                        if (benefitCenter.g0(jsonElement2, jN)) {
                            z11 = true;
                        } else {
                            if (jsonElement2 == null) {
                                jsonElement = null;
                            } else {
                                if (!Boolean.valueOf(jsonElement2.isJsonObject()).booleanValue()) {
                                    jsonElement2 = null;
                                }
                                if (jsonElement2 == null || (asJsonObject2 = jsonElement2.getAsJsonObject()) == null) {
                                    jsonElement = null;
                                } else {
                                    jsonElement = asJsonObject2.get(str);
                                }
                            }
                            if (benefitCenter.g0(jsonElement, jN)) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                        }
                        if (z11) {
                            z12 = true;
                            break;
                        }
                    }
                }
                HostLogger hostLoggerZ = Z();
                String tag = hostLoggerZ.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLoggerZ.getHostName());
                        sb2.append("-> ");
                        sb2.append("audioEffect benefit trackId=" + track.getId() + ", effectKey=" + str + ", artistIds=" + setB0 + ", artistMapKeys=" + asJsonObject.keySet() + ", currentTime=" + jN + ", hit=" + z12);
                        ALog.i(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(hostLoggerZ.getHostName());
                        sb3.append("-> ");
                        sb3.append("audioEffect benefit trackId=" + track.getId() + ", effectKey=" + str + ", artistIds=" + setB0 + ", artistMapKeys=" + asJsonObject.keySet() + ", currentTime=" + jN + ", hit=" + z12);
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                    }
                }
            }
        }
        return z12;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean I() {
        AudioEffect audioEffect;
        JsonElement artistAudioEffectMap;
        JsonObject asJsonObject;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37015);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        if (commerceInfoBenefitEntityN != null && (audioEffect = commerceInfoBenefitEntityN.getAudioEffect()) != null && (artistAudioEffectMap = audioEffect.getArtistAudioEffectMap()) != null) {
            long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
            if (!artistAudioEffectMap.isJsonObject()) {
                artistAudioEffectMap = null;
            }
            if (artistAudioEffectMap != null && (asJsonObject = artistAudioEffectMap.getAsJsonObject()) != null) {
                Set<Map.Entry<String, JsonElement>> setEntrySet = asJsonObject.entrySet();
                if (!(setEntrySet instanceof Collection) || !setEntrySet.isEmpty()) {
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        if (f122545a.g0((JsonElement) ((Map.Entry) it.next()).getValue(), jN)) {
                            z11 = true;
                            break;
                        }
                    }
                }
                HostLogger hostLoggerZ = Z();
                String tag = hostLoggerZ.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLoggerZ.getHostName());
                        sb2.append("-> ");
                        sb2.append("active audioEffect benefit artistMapKeys=" + asJsonObject.keySet() + ", currentTime=" + jN + ", hit=" + z11);
                        ALog.i(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(hostLoggerZ.getHostName());
                        sb3.append("-> ");
                        sb3.append("active audioEffect benefit artistMapKeys=" + asJsonObject.keySet() + ", currentTime=" + jN + ", hit=" + z11);
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                    }
                }
            }
        }
        return z11;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @Nullable
    public String o(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 36983);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return AudioEffectResourceCacheService.f122927a.t(str);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public Observable<String> G(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_WATER_MARK_ERROR_CODE);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        return AudioEffectResourceCacheService.f122927a.A(str);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @Nullable
    public AudioEffectDisplayInfo x(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 36990);
            if (patchProxyResultProxy.isSupported) {
                return (AudioEffectDisplayInfo) patchProxyResultProxy.result;
            }
        }
        return AudioEffectUpgradeResolver.f122987a.a(str);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean B(@NotNull String str, @NotNull String str2) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 37023);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AudioEffectResourceCacheService.f122927a.y(str, str2);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public Observable<AudioEffectResourceReadyEvent> E() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37004);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        return AudioEffectResourceCacheService.f122927a.K();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public void A(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 37025).isSupported) {
            AudioEffectUpgradeDotStore.f122982a.i(str);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public void P(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 36996).isSupported) {
            AudioEffectUpgradeDotStore.f122982a.f(str);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public void w(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_WATER_MARK_INIT_OK).isSupported) {
            AudioEffectUpgradeDotStore.f122982a.g(str);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean h(@NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 37019);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AudioEffectUpgradeDotStore.f122982a.e(str);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public List<IDownloadInterceptor> q() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36992);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new IDownloadInterceptor[]{new LoginLimitInterceptor(), new DownloadedInterceptor(), new NetworkCheckInterceptor(), new OnlyVipDownloadCheckInterceptor(), new DownloadQuotaCheckInterceptor(), new RecordUserSelectedQualityInterceptor()});
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public IAudioTrailCenter H() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SOFT_GAIN_OPTIMIZE);
            if (patchProxyResultProxy.isSupported) {
                return (IAudioTrailCenter) patchProxyResultProxy.result;
            }
        }
        return Y();
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public void g(@Nullable IPlayable iPlayable, @Nullable ILunaNavigator iLunaNavigator, @Nullable EventContext eventContext) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) iLunaNavigator, (Object) eventContext, (Object) this, changeQuickRedirect, false, 37026).isSupported) {
            RingtoneSettingsFragment.f123574a.b(iPlayable, iLunaNavigator, eventContext);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public IDataPipeline y() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37016);
            if (patchProxyResultProxy.isSupported) {
                return (IDataPipeline) patchProxyResultProxy.result;
            }
        }
        return new RingtonePlaySourceDataLoader();
    }

    public boolean c0() {
        BenefitBell bell;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36980);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        String f124063a = (commerceInfoBenefitEntityN == null || (bell = commerceInfoBenefitEntityN.getBell()) == null) ? null : bell.getF124063a();
        try {
            Object objB = LunaEvaluator.f178942a.b(f124063a, UpsellLocalVariabels.f124630a.T(), false);
            if ((objB instanceof Boolean) && ((Boolean) objB).booleanValue()) {
                z11 = true;
            }
        } catch (Exception e11) {
            HostLogger hostLoggerX = X();
            String tag = hostLoggerX.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, e11, hostLoggerX.getHostName() + "-> canPlayQuality error"));
                } else {
                    ALog.e(lazyLogger.buildTag(tag), hostLoggerX.getHostName() + "-> canPlayQuality error", e11);
                }
            }
        }
        HostLogger hostLoggerX2 = X();
        String str = "hasRingtoneEntitlement expression:" + f124063a + ",result:" + z11;
        String tag2 = hostLoggerX2.getTag();
        LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
        if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger2.ensureLoggerInited()) {
                lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, hostLoggerX2.getHostName() + "-> " + str));
            } else {
                ALog.i(lazyLogger2.buildTag(tag2), hostLoggerX2.getHostName() + "-> " + str);
            }
        }
        return z11;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean Q(@Nullable Track track) {
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN;
        BenefitBell bell;
        Map<String, TimeRange> mapA;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) this, changeQuickRedirect, false, 36987);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (c0()) {
            return true;
        }
        if (track == null || (commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n()) == null || (bell = commerceInfoBenefitEntityN.getBell()) == null || (mapA = bell.a()) == null) {
            return false;
        }
        return d0(track, "bell", mapA);
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean t() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37005);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return FragmentMonitor.INSTANCE.getTopFragment() instanceof RingtoneSettingsFragment;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean k() {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 37000);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return CommerceInfoBenefitBaseInclude.f124088i.Y().size() > 8;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    public boolean f(@Nullable String str) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 37021);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (str == null) {
            return false;
        }
        List<AudioEffectDetail> listY = CommerceInfoBenefitBaseInclude.f124088i.Y();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listY, 10));
        Iterator<T> it = listY.iterator();
        while (it.hasNext()) {
            arrayList.add(((AudioEffectDetail) it.next()).getKey());
        }
        return arrayList.contains(str);
    }

    private final boolean d0(Track track, String str, Map<String, ?> map) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) str, (Object) map, (Object) this, changeQuickRedirect, false, 37039);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
        Set<String> setB0 = b0(track);
        Set<String> set = setB0;
        boolean z11 = false;
        if (!(set instanceof Collection) || !set.isEmpty()) {
            Iterator<T> it = set.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object obj = map.get((String) it.next());
                if (obj != null && f122545a.e0(obj, jN)) {
                    z11 = true;
                    break;
                }
            }
        } else {
            break;
            break;
        }
        HostLogger hostLoggerZ = Z();
        String tag = hostLoggerZ.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLoggerZ.getHostName());
                sb2.append("-> ");
                sb2.append(str + " benefit trackId=" + track.getId() + ", artistIds=" + setB0 + ", artistMapKeys=" + map.keySet() + ", currentTime=" + jN + ", hit=" + z11);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLoggerZ.getHostName());
                sb3.append("-> ");
                sb3.append(str + " benefit trackId=" + track.getId() + ", artistIds=" + setB0 + ", artistMapKeys=" + map.keySet() + ", currentTime=" + jN + ", hit=" + z11);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        return z11;
    }

    private final boolean e0(Object obj, long j11) {
        Long startTime;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(obj, j11, (Object) this, changeQuickRedirect, false, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CHANNEL_EXPAND_CALCULATE_TIME);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        boolean z11 = obj instanceof BenefitQualityTimeRange;
        Long endTime = null;
        if (z11) {
            startTime = ((BenefitQualityTimeRange) obj).getF124066a();
        } else {
            startTime = obj instanceof TimeRange ? ((TimeRange) obj).getStartTime() : null;
        }
        long jLongValue = startTime != null ? startTime.longValue() : 0L;
        if (z11) {
            endTime = ((BenefitQualityTimeRange) obj).getF124067b();
        } else if (obj instanceof TimeRange) {
            endTime = ((TimeRange) obj).getEndTime();
        }
        return f0(Long.valueOf(jLongValue), Long.valueOf(endTime != null ? endTime.longValue() : 0L), j11);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    private final boolean g0(JsonElement jsonElement, long j11) {
        JsonObject asJsonObject;
        long jLongValue;
        Long lW;
        Long lW2;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) jsonElement, j11, (Object) this, changeQuickRedirect, false, 37006);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (jsonElement == null) {
            return false;
        }
        if (!jsonElement.isJsonObject()) {
            jsonElement = null;
        }
        if (jsonElement == null || (asJsonObject = jsonElement.getAsJsonObject()) == null) {
            return false;
        }
        JsonElement jsonElement2 = asJsonObject.get("start_time");
        long jLongValue2 = 0;
        if (jsonElement2 == null) {
            jLongValue = 0;
        } else {
            if (!jsonElement2.isJsonPrimitive()) {
                jsonElement2 = null;
            }
            if (jsonElement2 == null || (lW2 = W(jsonElement2)) == null) {
                jLongValue = 0;
            } else {
                jLongValue = lW2.longValue();
            }
        }
        JsonElement jsonElement3 = asJsonObject.get("end_time");
        if (jsonElement3 != null) {
            JsonElement jsonElement4 = jsonElement3.isJsonPrimitive() ? jsonElement3 : null;
            if (jsonElement4 != null && (lW = W(jsonElement4)) != null) {
                jLongValue2 = lW.longValue();
            }
        }
        return f0(Long.valueOf(jLongValue), Long.valueOf(jLongValue2), j11);
    }

    private final Set<String> b0(Track track) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) this, changeQuickRedirect, false, 37020);
            if (patchProxyResultProxy.isSupported) {
                return (Set) patchProxyResultProxy.result;
            }
        }
        List<String> authorIdList = TrackExtKt.getAuthorIdList(track);
        ArrayList arrayList = new ArrayList();
        for (Object obj : authorIdList) {
            if (!StringsKt__StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt___CollectionsKt.toSet(arrayList);
    }

    private final Long W(JsonElement jsonElement) {
        Object objM9522constructorimpl;
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) jsonElement, (Object) this, changeQuickRedirect, false, 36988);
            if (patchProxyResultProxy.isSupported) {
                return (Long) patchProxyResultProxy.result;
            }
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM9522constructorimpl = Result.m9522constructorimpl(Long.valueOf(jsonElement.getAsLong()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9522constructorimpl = Result.m9522constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m9528isFailureimpl(objM9522constructorimpl)) {
            objM9522constructorimpl = null;
        }
        return (Long) objM9522constructorimpl;
    }

    private final boolean f0(Long l11, Long l12, long j11) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) l11, (Object) l12, j11, (Object) this, changeQuickRedirect, false, 37014);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if ((l11 != null ? l11.longValue() : 0L) < j11) {
            if ((l12 != null ? l12.longValue() : 0L) > j11) {
                return true;
            }
        }
        return false;
    }

    @Override // com.luna.biz.entitlement.spi.IBenefitCenter
    @NotNull
    public Observable<QuotaDownloadTrack> e(@NotNull List<TrackDownloadable> list) {
        ChangeQuickRedirect changeQuickRedirect = f122550f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect, false, 36991);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10)), 16));
        for (TrackDownloadable trackDownloadable : list) {
            Pair pair = TuplesKt.to(trackDownloadable.getId(), DownloadEntitlementPolicy.f122741a.e(trackDownloadable));
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return f122546b.x(list, linkedHashMap);
    }
}
