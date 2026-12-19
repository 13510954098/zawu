package com.luna.biz.playing.common.config.quality;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.playing.ab.SvipBenefitSecurityConfigKt;
import com.luna.biz.playing.common.config.AudioQualityConfig;
import com.luna.biz.playing.common.config.karaoke.KaraokeManager;
import com.luna.biz.playing.common.config.quality.AudioQualitySwitchManager;
import com.luna.biz.playing.common.entitlement.PlayableEntitlementExtKt;
import com.luna.biz.playing.common.repo.player.PlayerInfoRepo;
import com.luna.biz.playing.common.repo.player.PlayerInfoWrapper;
import com.luna.biz.playing.player.PlayerController;
import com.luna.biz.playing.quality.SetAudioQualityResult;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.commercial.SpatialV2UpgradeGuideEligibility;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.InfoExtKt;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.net.media.NetMediaScene;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.TrackPlayable;
import com.luna.common.arch.thread.BachExecutors;
import com.luna.common.arch.user_plugin.UserLifecyclePluginStore;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.logger.command.WarningLogCommand;
import com.luna.common.player.cache.AVCacheType;
import com.luna.common.player.ext.PlayerControllerExtKt;
import com.luna.common.player.kit.api.AVInfo;
import com.luna.common.player.mediaplayer.PlayModeType;
import com.luna.common.player.mediaplayer.api.IMetaMediaPlayer;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.IPlayerController;
import com.luna.common.player.queue.api.IQueueItemExtKt;
import com.luna.common.player.queue.api.PlaySessionState;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001)B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tJ;\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000fJ1\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000fJM\u0010\n\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002J[\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0017\u001a\u00020\u00182!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u001f\u001a\u00020\u0016H\u0002JC\u0010 \u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00182!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000fH\u0002J?\u0010!\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000f2\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0012\u0010\"\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001a\u0010#\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH\u0002J\u0016\u0010$\u001a\u00020\u0016*\u00020\t2\b\u0010%\u001a\u0004\u0018\u00010\tH\u0002J3\u0010&\u001a\u00020\u000b2!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\u0010¢\u0006\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00020\u000b0\u000f2\u0006\u0010\u0013\u001a\u00020\u0010H\u0002J\u001c\u0010'\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u00162\n\b\u0002\u0010(\u001a\u0004\u0018\u00010\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/luna/biz/playing/common/config/quality/AudioQualitySwitchManager;", "", "<init>", "()V", "logger", "Lcom/luna/common/logger/HostLogger;", "getAudioQualitySelectionBlockMessage", "", BaseAd.TYPE_PLAYABLE, "Lcom/luna/common/player/queue/api/IPlayable;", "setUserSelectAudioQualityConfig", "", "audioQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "resultCallback", "Lkotlin/Function1;", "Lcom/luna/biz/playing/quality/SetAudioQualityResult;", "Lkotlin/ParameterName;", "name", "result", "setCurrentPlayableAudioQualityConfig", "resolveCurrentPlayable", "", "cacheMissFailureAction", "Lcom/luna/biz/playing/common/config/quality/AudioQualitySwitchManager$CacheMissFailureAction;", "loadAndValidateTargetQuality", "targetPlayable", "playModeType", "Lcom/luna/common/player/mediaplayer/PlayModeType;", "targetQuality", "Lcom/luna/common/player/quality/Quality;", "preferSpatialV2", "handleCacheMissFailure", "commitAudioQuality", "getCurrentAudioQuality", "setAudioQualityConfig", "isSamePlayable", "currentPlayable", "notifyResult", "logRefreshPlayerInfoTechEvent", "extra", "CacheMissFailureAction", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAudioQualitySwitchManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioQualitySwitchManager.kt\ncom/luna/biz/playing/common/config/quality/AudioQualitySwitchManager\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 UserPluginExt.kt\ncom/luna/common/arch/user_plugin/UserPluginExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,371:1\n29#2:372\n30#2:381\n49#2:383\n50#2:402\n41#2:403\n42#2:422\n41#2:423\n42#2:442\n29#2:444\n30#2:453\n41#2:454\n42#2:473\n29#2:474\n30#2:483\n41#2:484\n42#2:503\n29#2:504\n30#2:513\n29#2:514\n30#2:523\n29#2:524\n30#2:533\n29#2:534\n30#2:543\n41#2:544\n42#2:563\n41#2:564\n42#2:583\n29#2:584\n30#2:593\n53#2:594\n54#2:607\n29#2:608\n30#2:617\n181#3,8:373\n247#3:384\n232#3,17:385\n227#3:404\n212#3,17:405\n227#3:424\n212#3,17:425\n181#3,8:445\n227#3:455\n212#3,17:456\n181#3,8:475\n227#3:485\n212#3,17:486\n181#3,8:505\n181#3,8:515\n181#3,8:525\n181#3,8:535\n227#3:545\n212#3,17:546\n227#3:565\n212#3,17:566\n181#3,8:585\n232#3,12:595\n181#3,8:609\n13#4:382\n1#5:443\n*S KotlinDebug\n*F\n+ 1 AudioQualitySwitchManager.kt\ncom/luna/biz/playing/common/config/quality/AudioQualitySwitchManager\n*L\n80#1:372\n80#1:381\n200#1:383\n200#1:402\n299#1:403\n299#1:422\n306#1:423\n306#1:442\n103#1:444\n103#1:453\n112#1:454\n112#1:473\n120#1:474\n120#1:483\n139#1:484\n139#1:503\n149#1:504\n149#1:513\n161#1:514\n161#1:523\n171#1:524\n171#1:533\n222#1:534\n222#1:543\n232#1:544\n232#1:563\n253#1:564\n253#1:583\n267#1:584\n267#1:593\n275#1:594\n275#1:607\n325#1:608\n325#1:617\n80#1:373,8\n200#1:384\n200#1:385,17\n299#1:404\n299#1:405,17\n306#1:424\n306#1:425,17\n103#1:445,8\n112#1:455\n112#1:456,17\n120#1:475,8\n139#1:485\n139#1:486,17\n149#1:505,8\n161#1:515,8\n171#1:525,8\n222#1:535,8\n232#1:545\n232#1:546,17\n253#1:565\n253#1:566,17\n267#1:585,8\n275#1:595,12\n325#1:609,8\n198#1:382\n*E\n"})
public final class AudioQualitySwitchManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AudioQualitySwitchManager f149632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final HostLogger f149633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ChangeQuickRedirect f149634c;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 88954).isSupported) {
                int[] iArr = new int[CacheMissFailureAction.values().length];
                try {
                    iArr[CacheMissFailureAction.CONTINUE_SWITCHING.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[CacheMissFailureAction.ABORT_SWITCHING.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }
    }

    private AudioQualitySwitchManager() {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 88973).isSupported;
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 88972).isSupported) {
            f149632a = new AudioQualitySwitchManager();
            f149633b = new HostLogger("playerMusicPlay", "AudioQualitySwitchManager");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/luna/biz/playing/common/config/quality/AudioQualitySwitchManager$CacheMissFailureAction;", "", "<init>", "(Ljava/lang/String;I)V", "CONTINUE_SWITCHING", "ABORT_SWITCHING", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CacheMissFailureAction {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ CacheMissFailureAction[] $VALUES;
        public static final CacheMissFailureAction ABORT_SWITCHING;
        public static final CacheMissFailureAction CONTINUE_SWITCHING;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        private static final /* synthetic */ CacheMissFailureAction[] $values() {
            return new CacheMissFailureAction[]{CONTINUE_SWITCHING, ABORT_SWITCHING};
        }

        @NotNull
        public static EnumEntries<CacheMissFailureAction> getEntries() {
            return $ENTRIES;
        }

        private CacheMissFailureAction(String str, int i11) {
            super(str, i11);
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                boolean z11 = PatchProxy.proxy((Object) str, i11, (Object) this, changeQuickRedirect2, false, 88953).isSupported;
            }
        }

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 88951).isSupported) {
                CONTINUE_SWITCHING = new CacheMissFailureAction("CONTINUE_SWITCHING", 0);
                ABORT_SWITCHING = new CacheMissFailureAction("ABORT_SWITCHING", 1);
                CacheMissFailureAction[] cacheMissFailureActionArr$values = $values();
                $VALUES = cacheMissFailureActionArr$values;
                $ENTRIES = EnumEntriesKt.enumEntries(cacheMissFailureActionArr$values);
            }
        }

        public static CacheMissFailureAction valueOf(String str) {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) null, changeQuickRedirect2, true, 88952);
                if (patchProxyResultProxy.isSupported) {
                    return (CacheMissFailureAction) patchProxyResultProxy.result;
                }
            }
            return (CacheMissFailureAction) Enum.valueOf(CacheMissFailureAction.class, str);
        }

        public static CacheMissFailureAction[] values() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect2, true, 88950);
                if (patchProxyResultProxy.isSupported) {
                    return (CacheMissFailureAction[]) patchProxyResultProxy.result;
                }
            }
            return (CacheMissFailureAction[]) $VALUES.clone();
        }
    }

    @Nullable
    public final String k(@Nullable IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) this, changeQuickRedirect, false, 88974);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (KaraokeManager.s0(KaraokeManager.f149533a, iPlayable, null, 2, null)) {
            return "伴唱开启时不支持切换音质";
        }
        return null;
    }

    public final void z(@Nullable IPlayable iPlayable, @NotNull AudioQuality audioQuality, @NotNull Function1<? super SetAudioQualityResult, Unit> function1) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) function1, (Object) this, changeQuickRedirect, false, 88971).isSupported) {
            A(iPlayable, audioQuality, false, CacheMissFailureAction.ABORT_SWITCHING, function1);
        }
    }

    public final void y(@NotNull AudioQuality audioQuality, @NotNull Function1<? super SetAudioQualityResult, Unit> function1) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) function1, (Object) this, changeQuickRedirect, false, 88960).isSupported) {
            A(null, audioQuality, true, CacheMissFailureAction.CONTINUE_SWITCHING, function1);
        }
    }

    private final void A(final IPlayable iPlayable, final AudioQuality audioQuality, boolean z11, final CacheMissFailureAction cacheMissFailureAction, final Function1<? super SetAudioQualityResult, Unit> function1) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, z11, (Object) cacheMissFailureAction, (Object) function1, (Object) this, changeQuickRedirect, false, 88957).isSupported) {
            final boolean zD = SvipBenefitSecurityConfigKt.d();
            final boolean z12 = Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.g()) && SpatialQualityConfig.f177253a.G();
            if (zD || z11 || z12) {
                PlayerControllerExtKt.runInPlayerThread(PlayerController.f153719h, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: hr.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AudioQualitySwitchManager.B(iPlayable, z12, zD, audioQuality, function1, cacheMissFailureAction, (IPlayerController) obj);
                    }
                });
                return;
            }
            HostLogger hostLogger = f149633b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("setUserSelectAudioQualityConfig(), use legacy path, svip benefit security ab disabled, audioQuality=" + audioQuality);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("setUserSelectAudioQualityConfig(), use legacy path, svip benefit security ab disabled, audioQuality=" + audioQuality);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            i(audioQuality, function1, iPlayable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:43:0x00a0  */
    public static final Unit B(IPlayable iPlayable, boolean z11, boolean z12, AudioQuality audioQuality, Function1 function1, CacheMissFailureAction cacheMissFailureAction, IPlayerController iPlayerController) throws JSONException {
        boolean z13;
        LazyLogger.LogLevel logLevel;
        boolean z14;
        PlayModeType playModeType;
        AudioQuality audioQuality2;
        AVInfo aVInfoA;
        PlaySessionState playSessionSate;
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{iPlayable, new Byte(z11 ? (byte) 1 : (byte) 0), new Byte(z12 ? (byte) 1 : (byte) 0), audioQuality, function1, cacheMissFailureAction, iPlayerController}, (Object) null, changeQuickRedirect, true, 88959);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IPlayable iPlayableAsPlayable = IQueueItemExtKt.asPlayable(iPlayerController.getCurrentQueueItem());
        IPlayable iPlayable2 = iPlayable == null ? iPlayableAsPlayable : iPlayable;
        Quality f185890b = (!z11 || iPlayableAsPlayable == null || (playSessionSate = iPlayableAsPlayable.getPlaySessionSate()) == null) ? null : playSessionSate.getF185890b();
        AVCacheType cacheType = (!z11 || (aVInfoA = IMetaMediaPlayer.DefaultImpls.a(iPlayerController, null, 1, null)) == null) ? null : aVInfoA.getCacheType();
        if (z11 && iPlayable2 != null && f149632a.n(iPlayable2, iPlayableAsPlayable)) {
            String f185885a = iPlayable2.getMediaVid().getF185885a();
            if ((f185885a == null || f185885a.length() == 0) || f185890b == null || f185890b == Quality.SPATIAL || !(cacheType == AVCacheType.ONLINE || cacheType == AVCacheType.CACHE)) {
                z13 = false;
            } else {
                z13 = true;
            }
        } else {
            z13 = false;
        }
        if (!z12 && !z13) {
            HostLogger hostLogger = f149633b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("setUserSelectAudioQualityConfig(), use legacy path with current playable, audioQuality=");
                    sb3.append(audioQuality);
                    sb3.append(", playable=");
                    sb3.append(iPlayable2 != null ? iPlayable2.getPlayableId() : null);
                    sb2.append(sb3.toString());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger.getHostName());
                    sb4.append("-> ");
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("setUserSelectAudioQualityConfig(), use legacy path with current playable, audioQuality=");
                    sb5.append(audioQuality);
                    sb5.append(", playable=");
                    sb5.append(iPlayable2 != null ? iPlayable2.getPlayableId() : null);
                    sb4.append(sb5.toString());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
                }
            }
            f149632a.i(audioQuality, function1, iPlayable2);
            return Unit.INSTANCE;
        }
        if (iPlayable2 == null) {
            HostLogger hostLogger2 = f149633b;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            String strBuildTag2 = lazyLogger2.buildTag(tag2);
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.WARN) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag3 = lazyLogger2.buildTag(strBuildTag2);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger2.getHostName());
                    sb6.append("-> ");
                    sb6.append("setUserSelectAudioQualityConfig(), fallback to legacy because playable is null, audioQuality=" + audioQuality);
                    ALog.w(strBuildTag3, sb6.toString());
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(hostLogger2.getHostName());
                    sb7.append("-> ");
                    sb7.append("setUserSelectAudioQualityConfig(), fallback to legacy because playable is null, audioQuality=" + audioQuality);
                    lazyLogger2.addPendingLogCommand(new WarningLogCommand(strBuildTag2, null, sb7.toString()));
                }
            }
            f149632a.i(audioQuality, function1, iPlayable2);
            return Unit.INSTANCE;
        }
        HostLogger hostLogger3 = f149633b;
        String tag3 = hostLogger3.getTag();
        LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
        LazyLogger.LogLevel mLogLevel = lazyLogger3.getMLogLevel();
        LazyLogger.LogLevel logLevel2 = LazyLogger.LogLevel.INFO;
        if (mLogLevel.compareTo(logLevel2) <= 0) {
            z14 = z13;
            logLevel = logLevel2;
            if (lazyLogger3.ensureLoggerInited()) {
                String strBuildTag4 = lazyLogger3.buildTag(tag3);
                StringBuilder sb8 = new StringBuilder();
                sb8.append(hostLogger3.getHostName());
                sb8.append("-> ");
                StringBuilder sb9 = new StringBuilder();
                sb9.append("setUserSelectAudioQualityConfig(), playable snapshot, requestId=");
                sb9.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                sb9.append(", requestIdentity=");
                sb9.append(iPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayable)) : null);
                sb9.append(", currentId=");
                sb9.append(iPlayableAsPlayable != null ? iPlayableAsPlayable.getPlayableId() : null);
                sb9.append(", currentIdentity=");
                sb9.append(iPlayableAsPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayableAsPlayable)) : null);
                sb9.append(", targetIdentity=");
                sb9.append(System.identityHashCode(iPlayable2));
                sb9.append(", requestSameAsCurrent=");
                sb9.append(iPlayable == iPlayableAsPlayable);
                sb9.append(", thread=");
                sb9.append(ThreadMethodProxy.currentThread().getName());
                sb8.append(sb9.toString());
                ALog.i(strBuildTag4, sb8.toString());
            } else {
                StringBuilder sb10 = new StringBuilder();
                sb10.append(hostLogger3.getHostName());
                sb10.append("-> ");
                StringBuilder sb11 = new StringBuilder();
                sb11.append("setUserSelectAudioQualityConfig(), playable snapshot, requestId=");
                sb11.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                sb11.append(", requestIdentity=");
                sb11.append(iPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayable)) : null);
                sb11.append(", currentId=");
                sb11.append(iPlayableAsPlayable != null ? iPlayableAsPlayable.getPlayableId() : null);
                sb11.append(", currentIdentity=");
                sb11.append(iPlayableAsPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayableAsPlayable)) : null);
                sb11.append(", targetIdentity=");
                sb11.append(System.identityHashCode(iPlayable2));
                sb11.append(", requestSameAsCurrent=");
                sb11.append(iPlayable == iPlayableAsPlayable);
                sb11.append(", thread=");
                sb11.append(ThreadMethodProxy.currentThread().getName());
                sb10.append(sb11.toString());
                lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag3, sb10.toString()));
            }
        } else {
            logLevel = logLevel2;
            z14 = z13;
        }
        AVInfo aVInfoA2 = IMetaMediaPlayer.DefaultImpls.a(iPlayerController, null, 1, null);
        if (aVInfoA2 == null || (playModeType = aVInfoA2.getPlayModeType()) == null) {
            playModeType = PlayModeType.DEFAULT;
        }
        PlayModeType playModeType2 = playModeType;
        AudioQualityCacheCheckResolver.CacheCheckResult cacheCheckResultB = AudioQualityCacheCheckResolver.b(AudioQualityCacheCheckResolver.f149626a, iPlayable2, audioQuality, playModeType2, null, 8, null);
        Quality f149630a = cacheCheckResultB.getF149630a();
        if (f149630a == Quality.UNKNOWN) {
            String strBuildTag5 = lazyLogger3.buildTag(hostLogger3.getTag());
            if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.WARN) > 0) {
                audioQuality2 = audioQuality;
            } else if (lazyLogger3.ensureLoggerInited()) {
                audioQuality2 = audioQuality;
                String strBuildTag6 = lazyLogger3.buildTag(strBuildTag5);
                StringBuilder sb12 = new StringBuilder();
                sb12.append(hostLogger3.getHostName());
                sb12.append("-> ");
                sb12.append("setUserSelectAudioQualityConfig(), fallback to legacy because target quality is unknown, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality2 + ", playModeType=" + playModeType2);
                ALog.w(strBuildTag6, sb12.toString());
            } else {
                StringBuilder sb13 = new StringBuilder();
                sb13.append(hostLogger3.getHostName());
                sb13.append("-> ");
                StringBuilder sb14 = new StringBuilder();
                sb14.append("setUserSelectAudioQualityConfig(), fallback to legacy because target quality is unknown, playable=");
                sb14.append(iPlayable2.getPlayableId());
                sb14.append(", audioQuality=");
                audioQuality2 = audioQuality;
                sb14.append(audioQuality2);
                sb14.append(", playModeType=");
                sb14.append(playModeType2);
                sb13.append(sb14.toString());
                lazyLogger3.addPendingLogCommand(new WarningLogCommand(strBuildTag5, null, sb13.toString()));
            }
            f149632a.i(audioQuality2, function1, iPlayable2);
            return Unit.INSTANCE;
        }
        if (!cacheCheckResultB.getF149631b()) {
            String tag4 = hostLogger3.getTag();
            if (lazyLogger3.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger3.ensureLoggerInited()) {
                    String strBuildTag7 = lazyLogger3.buildTag(tag4);
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(hostLogger3.getHostName());
                    sb15.append("-> ");
                    sb15.append("setUserSelectAudioQualityConfig(), use legacy path, target does not need playerInfo refresh, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", targetQuality=" + f149630a + ", playModeType=" + playModeType2);
                    ALog.i(strBuildTag7, sb15.toString());
                } else {
                    StringBuilder sb16 = new StringBuilder();
                    sb16.append(hostLogger3.getHostName());
                    sb16.append("-> ");
                    sb16.append("setUserSelectAudioQualityConfig(), use legacy path, target does not need playerInfo refresh, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", targetQuality=" + f149630a + ", playModeType=" + playModeType2);
                    lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag4, sb16.toString()));
                }
            }
            f149632a.i(audioQuality, function1, iPlayable2);
            return Unit.INSTANCE;
        }
        LazyLogger.LogLevel logLevel3 = logLevel;
        PlaySessionState playSessionSate2 = iPlayable2.getPlaySessionSate();
        Quality f185890b2 = playSessionSate2 != null ? playSessionSate2.getF185890b() : null;
        AudioQualitySwitchManager audioQualitySwitchManager = f149632a;
        if (!Intrinsics.areEqual(audioQualitySwitchManager.l(iPlayable2), audioQuality) || f185890b2 != f149630a) {
            String tag5 = hostLogger3.getTag();
            if (lazyLogger3.getMLogLevel().compareTo(logLevel3) <= 0) {
                if (lazyLogger3.ensureLoggerInited()) {
                    String strBuildTag8 = lazyLogger3.buildTag(tag5);
                    StringBuilder sb17 = new StringBuilder();
                    sb17.append(hostLogger3.getHostName());
                    sb17.append("-> ");
                    sb17.append("setUserSelectAudioQualityConfig(), start, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", cacheCheckTargetQuality=" + f149630a + ", playModeType=" + playModeType2);
                    ALog.i(strBuildTag8, sb17.toString());
                } else {
                    StringBuilder sb18 = new StringBuilder();
                    sb18.append(hostLogger3.getHostName());
                    sb18.append("-> ");
                    sb18.append("setUserSelectAudioQualityConfig(), start, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", cacheCheckTargetQuality=" + f149630a + ", playModeType=" + playModeType2);
                    lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag5, sb18.toString()));
                }
            }
            f149632a.o(iPlayable2, audioQuality, playModeType2, f149630a, cacheMissFailureAction, function1, z14);
            return Unit.INSTANCE;
        }
        String tag6 = hostLogger3.getTag();
        if (lazyLogger3.getMLogLevel().compareTo(logLevel3) <= 0) {
            if (lazyLogger3.ensureLoggerInited()) {
                String strBuildTag9 = lazyLogger3.buildTag(tag6);
                StringBuilder sb19 = new StringBuilder();
                sb19.append(hostLogger3.getHostName());
                sb19.append("-> ");
                sb19.append("setUserSelectAudioQualityConfig(), skip precheck, target already active, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", targetQuality=" + f149630a + ", playModeType=" + playModeType2);
                ALog.i(strBuildTag9, sb19.toString());
            } else {
                StringBuilder sb20 = new StringBuilder();
                sb20.append(hostLogger3.getHostName());
                sb20.append("-> ");
                sb20.append("setUserSelectAudioQualityConfig(), skip precheck, target already active, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", targetQuality=" + f149630a + ", playModeType=" + playModeType2);
                lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag6, sb20.toString()));
            }
        }
        SpatialV2UpgradeGuideEligibility.f177258a.e(audioQuality);
        audioQualitySwitchManager.v(function1, new SetAudioQualityResult(true, null, 2, null));
        return Unit.INSTANCE;
    }

    private final void o(final IPlayable iPlayable, final AudioQuality audioQuality, final PlayModeType playModeType, final Quality quality, final CacheMissFailureAction cacheMissFailureAction, final Function1<? super SetAudioQualityResult, Unit> function1, boolean z11) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{iPlayable, audioQuality, playModeType, quality, cacheMissFailureAction, function1, new Byte(z11 ? (byte) 1 : (byte) 0)}, (Object) this, changeQuickRedirect, false, 88969).isSupported) {
            PlayerInfoRepo playerInfoRepo = (PlayerInfoRepo) UserLifecyclePluginStore.INSTANCE.getPlugin(PlayerInfoRepo.class);
            if (playerInfoRepo != null) {
                Observable<PlayerInfoWrapper> observableY0 = playerInfoRepo.y0(iPlayable, quality, NetMediaScene.LOAD_PLAYER_INFO_WHEN_PLAYER_PLAY_ADN_ENTITY_VALID, z11);
                final Function1 function2 = new Function1() { // from class: hr.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AudioQualitySwitchManager.p(iPlayable, audioQuality, function1, playModeType, quality, (PlayerInfoWrapper) obj);
                    }
                };
                Consumer<? super PlayerInfoWrapper> consumer = new Consumer() { // from class: hr.c
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        AudioQualitySwitchManager.r(function2, obj);
                    }
                };
                final Function1 function3 = new Function1() { // from class: hr.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AudioQualitySwitchManager.s(iPlayable, audioQuality, cacheMissFailureAction, function1, quality, playModeType, (Throwable) obj);
                    }
                };
                observableY0.subscribe(consumer, new Consumer() { // from class: hr.e
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        AudioQualitySwitchManager.t(function3, obj);
                    }
                });
                return;
            }
            HostLogger hostLogger = f149633b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("loadAndValidateTargetQuality(), PlayerInfoRepo is null, cacheMissFailureAction=" + cacheMissFailureAction);
                    ALog.e(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("loadAndValidateTargetQuality(), PlayerInfoRepo is null, cacheMissFailureAction=" + cacheMissFailureAction);
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb3.toString()));
                }
            }
            u(false, "player_info_repo_null");
            m(iPlayable, audioQuality, cacheMissFailureAction, function1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 88967).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(final IPlayable iPlayable, final AudioQuality audioQuality, final Function1 function1, final PlayModeType playModeType, final Quality quality, final PlayerInfoWrapper playerInfoWrapper) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) function1, (Object) playModeType, (Object) quality, (Object) playerInfoWrapper, (Object) null, changeQuickRedirect, true, 88976);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        PlayerControllerExtKt.runInPlayerThread(PlayerController.f153719h, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: hr.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AudioQualitySwitchManager.q(iPlayable, audioQuality, function1, playerInfoWrapper, playModeType, quality, (IPlayerController) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit q(IPlayable iPlayable, AudioQuality audioQuality, Function1 function1, PlayerInfoWrapper playerInfoWrapper, PlayModeType playModeType, Quality quality, IPlayerController iPlayerController) throws JSONException {
        LazyLogger.LogLevel logLevel;
        IPlayable iPlayable2 = iPlayable;
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) function1, (Object) playerInfoWrapper, (Object) playModeType, (Object) quality, (Object) iPlayerController, (Object) null, changeQuickRedirect, true, 88961);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IPlayable iPlayableAsPlayable = IQueueItemExtKt.asPlayable(iPlayerController.getCurrentQueueItem());
        HostLogger hostLogger = f149633b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        LazyLogger.LogLevel mLogLevel = lazyLogger.getMLogLevel();
        LazyLogger.LogLevel logLevel2 = LazyLogger.LogLevel.INFO;
        if (mLogLevel.compareTo(logLevel2) <= 0) {
            logLevel = logLevel2;
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("loadAndValidateTargetQuality(), playable snapshot after loading, targetId=");
                sb3.append(iPlayable.getPlayableId());
                sb3.append(", targetIdentity=");
                sb3.append(System.identityHashCode(iPlayable));
                sb3.append(", currentId=");
                sb3.append(iPlayableAsPlayable != null ? iPlayableAsPlayable.getPlayableId() : null);
                sb3.append(", currentIdentity=");
                sb3.append(iPlayableAsPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayableAsPlayable)) : null);
                sb3.append(", sameInstance=");
                sb3.append(iPlayable2 == iPlayableAsPlayable);
                sb3.append(", thread=");
                sb3.append(ThreadMethodProxy.currentThread().getName());
                sb2.append(sb3.toString());
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger.getHostName());
                sb4.append("-> ");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("loadAndValidateTargetQuality(), playable snapshot after loading, targetId=");
                sb5.append(iPlayable.getPlayableId());
                sb5.append(", targetIdentity=");
                sb5.append(System.identityHashCode(iPlayable));
                sb5.append(", currentId=");
                sb5.append(iPlayableAsPlayable != null ? iPlayableAsPlayable.getPlayableId() : null);
                sb5.append(", currentIdentity=");
                sb5.append(iPlayableAsPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayableAsPlayable)) : null);
                sb5.append(", sameInstance=");
                sb5.append(iPlayable2 == iPlayableAsPlayable);
                sb5.append(", thread=");
                sb5.append(ThreadMethodProxy.currentThread().getName());
                sb4.append(sb5.toString());
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
            }
        } else {
            logLevel = logLevel2;
        }
        AudioQualitySwitchManager audioQualitySwitchManager = f149632a;
        if (!audioQualitySwitchManager.n(iPlayable2, iPlayableAsPlayable)) {
            String strBuildTag2 = lazyLogger.buildTag(hostLogger.getTag());
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.WARN) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag3 = lazyLogger.buildTag(strBuildTag2);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger.getHostName());
                    sb6.append("-> ");
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("loadAndValidateTargetQuality(), fallback to legacy because current playable changed, targetId=");
                    sb7.append(iPlayable.getPlayableId());
                    sb7.append(", currentId=");
                    sb7.append(iPlayableAsPlayable != null ? iPlayableAsPlayable.getPlayableId() : null);
                    sb6.append(sb7.toString());
                    ALog.w(strBuildTag3, sb6.toString());
                } else {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(hostLogger.getHostName());
                    sb8.append("-> ");
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append("loadAndValidateTargetQuality(), fallback to legacy because current playable changed, targetId=");
                    sb9.append(iPlayable.getPlayableId());
                    sb9.append(", currentId=");
                    sb9.append(iPlayableAsPlayable != null ? iPlayableAsPlayable.getPlayableId() : null);
                    sb8.append(sb9.toString());
                    lazyLogger.addPendingLogCommand(new WarningLogCommand(strBuildTag2, null, sb8.toString()));
                }
            }
            audioQualitySwitchManager.u(false, "current_playable_changed");
            f149632a.i(audioQuality, function1, iPlayable2);
            return Unit.INSTANCE;
        }
        if (iPlayableAsPlayable != null) {
            iPlayable2 = iPlayableAsPlayable;
        }
        PlayableEntitlementExtKt.z(iPlayable2, playerInfoWrapper.b());
        Quality qualityE = AudioQualityCacheCheckResolver.f149626a.e(iPlayable2, audioQuality, playModeType);
        if (qualityE == quality) {
            AudioQualitySwitchManager audioQualitySwitchManager2 = f149632a;
            audioQualitySwitchManager2.x(iPlayable2, audioQuality);
            iPlayerController.updateResolutionImmediately();
            audioQualitySwitchManager2.u(true, quality.getServerKey());
            String tag2 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag4 = lazyLogger.buildTag(tag2);
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(hostLogger.getHostName());
                    sb10.append("-> ");
                    sb10.append("loadAndValidateTargetQuality(), success, committed audioQuality=" + audioQuality + ", targetQuality=" + quality + ", playModeType=" + playModeType + ", playable=" + iPlayable2.getPlayableId());
                    ALog.i(strBuildTag4, sb10.toString());
                } else {
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append(hostLogger.getHostName());
                    sb11.append("-> ");
                    sb11.append("loadAndValidateTargetQuality(), success, committed audioQuality=" + audioQuality + ", targetQuality=" + quality + ", playModeType=" + playModeType + ", playable=" + iPlayable2.getPlayableId());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb11.toString()));
                }
            }
            audioQualitySwitchManager2.v(function1, new SetAudioQualityResult(true, null, 2, null));
            return Unit.INSTANCE;
        }
        String strBuildTag5 = lazyLogger.buildTag(hostLogger.getTag());
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.WARN) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag6 = lazyLogger.buildTag(strBuildTag5);
                StringBuilder sb12 = new StringBuilder();
                sb12.append(hostLogger.getHostName());
                sb12.append("-> ");
                sb12.append("loadAndValidateTargetQuality(), fallback to legacy because target changed after loading playerInfo, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", oldTargetQuality=" + quality + ", realTargetQuality=" + qualityE + ", playModeType=" + playModeType);
                ALog.w(strBuildTag6, sb12.toString());
            } else {
                StringBuilder sb13 = new StringBuilder();
                sb13.append(hostLogger.getHostName());
                sb13.append("-> ");
                sb13.append("loadAndValidateTargetQuality(), fallback to legacy because target changed after loading playerInfo, playable=" + iPlayable2.getPlayableId() + ", audioQuality=" + audioQuality + ", oldTargetQuality=" + quality + ", realTargetQuality=" + qualityE + ", playModeType=" + playModeType);
                lazyLogger.addPendingLogCommand(new WarningLogCommand(strBuildTag5, null, sb13.toString()));
            }
        }
        audioQualitySwitchManager.u(false, "target_quality_changed_after_loading");
        f149632a.i(audioQuality, function1, iPlayable2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 88962).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s(IPlayable iPlayable, AudioQuality audioQuality, CacheMissFailureAction cacheMissFailureAction, Function1 function1, Quality quality, PlayModeType playModeType, Throwable th2) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) cacheMissFailureAction, (Object) function1, (Object) quality, (Object) playModeType, (Object) th2, (Object) null, changeQuickRedirect, true, 88964);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f149633b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("loadAndValidateTargetQuality(), refresh failed, playable=" + iPlayable.getPlayableId() + ", audioQuality=" + audioQuality + ", targetQuality=" + quality + ", playModeType=" + playModeType + ", cacheMissFailureAction=" + cacheMissFailureAction);
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, th2, sb2.toString()));
            } else if (th2 == null) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("loadAndValidateTargetQuality(), refresh failed, playable=" + iPlayable.getPlayableId() + ", audioQuality=" + audioQuality + ", targetQuality=" + quality + ", playModeType=" + playModeType + ", cacheMissFailureAction=" + cacheMissFailureAction);
                ALog.e(strBuildTag, sb3.toString());
            } else {
                String strBuildTag2 = lazyLogger.buildTag(tag);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger.getHostName());
                sb4.append("-> ");
                sb4.append("loadAndValidateTargetQuality(), refresh failed, playable=" + iPlayable.getPlayableId() + ", audioQuality=" + audioQuality + ", targetQuality=" + quality + ", playModeType=" + playModeType + ", cacheMissFailureAction=" + cacheMissFailureAction);
                ALog.e(strBuildTag2, sb4.toString(), th2);
            }
        }
        f149632a.u(false, th2.getClass().getSimpleName());
        f149632a.m(iPlayable, audioQuality, cacheMissFailureAction, function1);
        return Unit.INSTANCE;
    }

    private final void m(IPlayable iPlayable, AudioQuality audioQuality, CacheMissFailureAction cacheMissFailureAction, Function1<? super SetAudioQualityResult, Unit> function1) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) cacheMissFailureAction, (Object) function1, (Object) this, changeQuickRedirect, false, 88955).isSupported) {
            int i11 = WhenMappings.$EnumSwitchMapping$0[cacheMissFailureAction.ordinal()];
            if (i11 == 1) {
                HostLogger hostLogger = f149633b;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                String strBuildTag = lazyLogger.buildTag(tag);
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.WARN) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag2 = lazyLogger.buildTag(strBuildTag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLogger.getHostName());
                        sb2.append("-> ");
                        sb2.append("handleCacheMissFailure(), continue switching with legacy downgrade, playable=" + iPlayable.getPlayableId() + ", audioQuality=" + audioQuality);
                        ALog.w(strBuildTag2, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(hostLogger.getHostName());
                        sb3.append("-> ");
                        sb3.append("handleCacheMissFailure(), continue switching with legacy downgrade, playable=" + iPlayable.getPlayableId() + ", audioQuality=" + audioQuality);
                        lazyLogger.addPendingLogCommand(new WarningLogCommand(strBuildTag, null, sb3.toString()));
                    }
                }
                i(audioQuality, function1, iPlayable);
                return;
            }
            if (i11 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            HostLogger hostLogger2 = f149633b;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            String strBuildTag3 = lazyLogger2.buildTag(tag2);
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.WARN) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag4 = lazyLogger2.buildTag(strBuildTag3);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("handleCacheMissFailure(), abort switching and keep current playback, playable=" + iPlayable.getPlayableId() + ", audioQuality=" + audioQuality);
                    ALog.w(strBuildTag4, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger2.getHostName());
                    sb5.append("-> ");
                    sb5.append("handleCacheMissFailure(), abort switching and keep current playback, playable=" + iPlayable.getPlayableId() + ", audioQuality=" + audioQuality);
                    lazyLogger2.addPendingLogCommand(new WarningLogCommand(strBuildTag3, null, sb5.toString()));
                }
            }
            v(function1, new SetAudioQualityResult(false, "切换失败，请稍后再试"));
        }
    }

    private final void i(final AudioQuality audioQuality, final Function1<? super SetAudioQualityResult, Unit> function1, IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) function1, (Object) iPlayable, (Object) this, changeQuickRedirect, false, 88956).isSupported) {
            x(iPlayable, audioQuality);
            PlayerControllerExtKt.runInPlayerThread(PlayerController.f153719h, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: hr.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AudioQualitySwitchManager.j(function1, audioQuality, (IPlayerController) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j(Function1 function1, AudioQuality audioQuality, IPlayerController iPlayerController) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) function1, (Object) audioQuality, (Object) iPlayerController, (Object) null, changeQuickRedirect, true, 88968);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f149633b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("commitAudioQuality(), success, audioQuality=" + audioQuality);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("commitAudioQuality(), success, audioQuality=" + audioQuality);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        iPlayerController.updateResolutionImmediately();
        f149632a.v(function1, new SetAudioQualityResult(true, null, 2, null));
        return Unit.INSTANCE;
    }

    private final AudioQuality l(IPlayable iPlayable) {
        TrackPlayable trackPlayableAsTrackPlayable;
        Track track;
        AudioQuality audioQualityS;
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) this, changeQuickRedirect, false, 88975);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        return (iPlayable == null || (trackPlayableAsTrackPlayable = PlayableExtKt.asTrackPlayable(iPlayable)) == null || (track = trackPlayableAsTrackPlayable.getTrack()) == null || (audioQualityS = AudioQualityConfig.f149372a.S(track)) == null) ? AudioQualityConfig.f149372a.G() : audioQualityS;
    }

    private final void x(IPlayable iPlayable, AudioQuality audioQuality) {
        AudioQuality audioQualityG;
        TrackPlayable trackPlayableAsTrackPlayable;
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 88963).isSupported) {
            Track track = (iPlayable == null || (trackPlayableAsTrackPlayable = PlayableExtKt.asTrackPlayable(iPlayable)) == null) ? null : trackPlayableAsTrackPlayable.getTrack();
            if (track == null || (audioQualityG = AudioQualityConfig.f149372a.S(track)) == null) {
                audioQualityG = AudioQualityConfig.f149372a.G();
            }
            if (track != null) {
                AudioQualityConfig.f149372a.s(track, audioQuality, true);
            } else {
                AudioQualityConfig.f149372a.o(audioQuality, true);
            }
            SpatialV2UpgradeGuideEligibility spatialV2UpgradeGuideEligibility = SpatialV2UpgradeGuideEligibility.f177258a;
            spatialV2UpgradeGuideEligibility.e(audioQualityG);
            spatialV2UpgradeGuideEligibility.e(audioQuality);
        }
    }

    private final boolean n(IPlayable iPlayable, IPlayable iPlayable2) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) iPlayable2, (Object) this, changeQuickRedirect, false, 88970);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return Intrinsics.areEqual(iPlayable.getPlayableId(), iPlayable2 != null ? iPlayable2.getPlayableId() : null);
    }

    private final void v(final Function1<? super SetAudioQualityResult, Unit> function1, final SetAudioQualityResult setAudioQualityResult) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, (Object) setAudioQualityResult, (Object) this, changeQuickRedirect, false, 88965).isSupported) {
            BachExecutors.INSTANCE.getMainThreadExecutor().execute(new Runnable() { // from class: hr.f
                @Override // java.lang.Runnable
                public final void run() {
                    AudioQualitySwitchManager.w(function1, setAudioQualityResult);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void w(Function1 function1, SetAudioQualityResult setAudioQualityResult) {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, (Object) setAudioQualityResult, (Object) null, changeQuickRedirect, true, 88966).isSupported) {
            function1.invoke(setAudioQualityResult);
        }
    }

    private final void u(boolean z11, String str) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f149634c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) str, (Object) this, changeQuickRedirect, false, 88958).isSupported) {
            InfoExtKt.simpleTechEventSend("audio_quality_action", "refresh_player_info", Boolean.valueOf(z11), str);
        }
    }
}
