package com.luna.biz.entitlement;

import android.os.Bundle;
import com.bytedance.apm.constant.UploadTypeInf;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.lynx.service.monitor.LynxMonitorService;
import com.luna.biz.commercial.ICommercialService;
import com.luna.biz.commercial.ICommercialServiceKt;
import com.luna.biz.entitlement.MixedAudioTrialPluginImpl;
import com.luna.biz.entitlement.config.SwitcherBenefitRecordKt;
import com.luna.biz.entitlement.core.commerceinfo.include.CommerceInfoBenefitBaseInclude;
import com.luna.biz.entitlement.scene.CommerceInfoUpdateScene;
import com.luna.biz.entitlement.spi.AudioActivityTrialStatus;
import com.luna.biz.entitlement.spi.IAudioActivityListener;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.MixedAudioTrial;
import com.luna.biz.playing.IAudioQualityConfig;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.biz.playing.effect.SetAudioEffectResult;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.util.countdown.AdvancedCountdownTimer;
import com.luna.common.config.Config;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.IShadowPlayerController;
import com.luna.common.player.PlaySource;
import com.luna.common.player.controller.BasePlayerControllerService;
import com.luna.common.player.effect.EffectLoadContext;
import com.luna.common.player.ext.PlayerControllerExtKt;
import com.luna.common.player.queue.api.IPlayerController;
import com.luna.common.player.queue.api.IQueueItem;
import com.luna.common.player.queue.api.IQueueItemExtKt;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.token.blocker.StandardTokenBlockerMonitor;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u0013\u0016\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016J\u0018\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0002J\u0018\u0010$\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H\u0002J\b\u0010'\u001a\u00020\u001bH\u0002J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010\"\u001a\u00020#H\u0002J\u0010\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001eH\u0002J\n\u0010,\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010-\u001a\u00020\u001b2\u0006\u0010.\u001a\u00020\u001aH\u0002J\b\u0010/\u001a\u00020\u001bH\u0002J\b\u00100\u001a\u00020\u001bH\u0002J\u0006\u00101\u001a\u00020*J1\u00102\u001a\u0004\u0018\u00010\u001a2\u000e\u00103\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u0001042\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u000106H\u0000¢\u0006\u0002\b7J\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u000e09J\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u001109R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\f\u001a&\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e \u000f*\u0012\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0010\u001a&\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00110\u0011 \u000f*\u0012\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00110\u0011\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/luna/biz/entitlement/MixedAudioTrialPluginImpl;", "Lcom/luna/common/player/controller/BasePlayerControllerService;", "Lcom/luna/biz/entitlement/IMixedAudioTrialPlugin;", "<init>", "()V", "logger", "Lcom/luna/common/logger/HostLogger;", UploadTypeInf.TIMER, "Lcom/luna/common/arch/util/countdown/AdvancedCountdownTimer;", "countdownDisposable", "Lio/reactivex/disposables/Disposable;", "stateDisposable", "countdownSubject", "Lio/reactivex/subjects/PublishSubject;", "", JvmProtoBufUtil.PLATFORM_TYPE_ID, "countdownStateSubject", "Lcom/luna/common/arch/util/countdown/AdvancedCountdownTimer$TimerState;", "commerceInfoListener", "com/luna/biz/entitlement/MixedAudioTrialPluginImpl$commerceInfoListener$1", "Lcom/luna/biz/entitlement/MixedAudioTrialPluginImpl$commerceInfoListener$1;", "activityListener", "com/luna/biz/entitlement/MixedAudioTrialPluginImpl$activityListener$1", "Lcom/luna/biz/entitlement/MixedAudioTrialPluginImpl$activityListener$1;", "audioQualityChangeListener", "Lkotlin/Function1;", "Lcom/luna/common/arch/playable/AudioQuality;", "", "onRegister", LynxMonitorService.KEY_BID, "", "onUnRegister", "reconcile", "reason", "refreshScene", "Lcom/luna/biz/entitlement/scene/CommerceInfoUpdateScene;", "startTimerIfNeeded", "leftTime", "restoreAfterMixedTrial", "restoreQuality", "restoreEffect", "userCanSelectEffect", "", "effectKey", "getCurrentSelectedQuality", "setAudioQuality", "audioQuality", "changePlaySourceToDefault", "disposeTimer", "shouldOwnTransition", "resolvePanelInitialQuality", "trialQualities", "", "supportedQualities", "", "resolvePanelInitialQuality$biz_entitlement_impl_release", "getCountdownObservable", "Lio/reactivex/Observable;", "getCountdownStateObservable", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMixedAudioTrialPluginImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MixedAudioTrialPluginImpl.kt\ncom/luna/biz/entitlement/MixedAudioTrialPluginImpl\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,271:1\n29#2:272\n30#2:281\n29#2:282\n30#2:291\n29#2:293\n30#2:302\n29#2:305\n30#2:314\n181#3,8:273\n181#3,8:283\n181#3,8:294\n181#3,8:306\n1#4:292\n295#5,2:303\n*S KotlinDebug\n*F\n+ 1 MixedAudioTrialPluginImpl.kt\ncom/luna/biz/entitlement/MixedAudioTrialPluginImpl\n*L\n114#1:272\n114#1:281\n127#1:282\n127#1:291\n152#1:293\n152#1:302\n184#1:305\n184#1:314\n114#1:273,8\n127#1:283,8\n152#1:294,8\n184#1:306,8\n248#1:303,2\n*E\n"})
public final class MixedAudioTrialPluginImpl extends BasePlayerControllerService implements IMixedAudioTrialPlugin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final MixedAudioTrialPluginImpl f122467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final HostLogger f122468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static AdvancedCountdownTimer f122469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private static Disposable f122470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static Disposable f122471e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final PublishSubject<Long> f122472f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final PublishSubject<AdvancedCountdownTimer.TimerState> f122473g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final MixedAudioTrialPluginImpl$commerceInfoListener$1 f122474h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final MixedAudioTrialPluginImpl$activityListener$1 f122475i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final Function1<AudioQuality, Unit> f122476j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static ChangeQuickRedirect f122477k;

    private MixedAudioTrialPluginImpl() {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 36639).isSupported;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.luna.biz.entitlement.MixedAudioTrialPluginImpl$commerceInfoListener$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.luna.biz.entitlement.MixedAudioTrialPluginImpl$activityListener$1] */
    static {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 36636).isSupported) {
            f122467a = new MixedAudioTrialPluginImpl();
            f122468b = new HostLogger("audio_trial", "MixedAudioTrialPlugin");
            f122472f = PublishSubject.create();
            f122473g = PublishSubject.create();
            f122474h = new AbsCommerceInfoListener() { // from class: com.luna.biz.entitlement.MixedAudioTrialPluginImpl$commerceInfoListener$1

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public static ChangeQuickRedirect f122479d;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f122479d;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 36613).isSupported;
                    }
                }

                @Override // com.luna.biz.entitlement.AbsCommerceInfoListener
                public void h(CommerceInfoUpdateScene commerceInfoUpdateScene, Bundle bundle) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122479d;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) commerceInfoUpdateScene, (Object) bundle, (Object) this, changeQuickRedirect2, false, 36614).isSupported) {
                        super.h(commerceInfoUpdateScene, bundle);
                        MixedAudioTrialPluginImpl.f122467a.J2(StandardTokenBlockerMonitor.RELEASE_REFRESH_SUCCESS, commerceInfoUpdateScene);
                    }
                }

                @Override // com.luna.biz.entitlement.AbsCommerceInfoListener
                public void f(CommerceInfoUpdateScene commerceInfoUpdateScene, int i11, String str) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122479d;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) commerceInfoUpdateScene, i11, (Object) str, (Object) this, changeQuickRedirect2, false, 36612).isSupported) {
                        super.f(commerceInfoUpdateScene, i11, str);
                        MixedAudioTrialPluginImpl.f122467a.J2("refresh_failed", commerceInfoUpdateScene);
                    }
                }
            };
            f122475i = new IAudioActivityListener() { // from class: com.luna.biz.entitlement.MixedAudioTrialPluginImpl$activityListener$1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static ChangeQuickRedirect f122478a;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f122478a;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 36610).isSupported;
                    }
                }

                @Override // com.luna.biz.entitlement.spi.IAudioActivityListener
                public void a(int i11) {
                    IAudioQualityConfig audioQualityConfig;
                    MixedAudioTrial mixedAudioTrialF;
                    ChangeQuickRedirect changeQuickRedirect2 = f122478a;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy(i11, (Object) this, changeQuickRedirect2, false, 36611).isSupported) {
                        if (i11 != 3) {
                            HostLogger unused = MixedAudioTrialPluginImpl.f122468b;
                            return;
                        }
                        QualityTrailBeforeConfig qualityTrailBeforeConfig = QualityTrailBeforeConfig.f122487b;
                        qualityTrailBeforeConfig.H();
                        EffectTrailBeforeConfig effectTrailBeforeConfig = EffectTrailBeforeConfig.f122417b;
                        effectTrailBeforeConfig.H();
                        MixedAudioTrialOwnershipConfig mixedAudioTrialOwnershipConfig = MixedAudioTrialOwnershipConfig.f122465b;
                        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
                        String f124552i = (iAudioTrailCenterB == null || (mixedAudioTrialF = IAudioTrailCenter.DefaultImpls.f(iAudioTrailCenterB, null, 1, null)) == null) ? null : mixedAudioTrialF.getF124552i();
                        if (f124552i == null) {
                            f124552i = "";
                        }
                        Config.DefaultImpls.b(mixedAudioTrialOwnershipConfig, f124552i, false, 2, null);
                        qualityTrailBeforeConfig.G(MixedAudioTrialPluginImpl.f122467a.I2());
                        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                        effectTrailBeforeConfig.G(playingService != null ? playingService.getUserSelectAudioEffect() : null);
                        IPlayingService playingService2 = IPlayingServiceKt.getPlayingService();
                        if (playingService2 != null && (audioQualityConfig = playingService2.getAudioQualityConfig()) != null) {
                            audioQualityConfig.addOnValueChangeListener(false, MixedAudioTrialPluginImpl.f122476j);
                        }
                        HostLogger hostLogger = MixedAudioTrialPluginImpl.f122468b;
                        String tag = hostLogger.getTag();
                        LazyLogger lazyLogger = LazyLogger.INSTANCE;
                        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                            if (!lazyLogger.ensureLoggerInited()) {
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(hostLogger.getHostName());
                                sb2.append("-> ");
                                sb2.append("onBeforeActivityStart(), record quality=" + qualityTrailBeforeConfig.value() + ", effect=" + effectTrailBeforeConfig.value());
                                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                                return;
                            }
                            String strBuildTag = lazyLogger.buildTag(tag);
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(hostLogger.getHostName());
                            sb3.append("-> ");
                            sb3.append("onBeforeActivityStart(), record quality=" + qualityTrailBeforeConfig.value() + ", effect=" + effectTrailBeforeConfig.value());
                            ALog.i(strBuildTag, sb3.toString());
                        }
                    }
                }

                @Override // com.luna.biz.entitlement.spi.IAudioActivityListener
                public void b(int i11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122478a;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy(i11, (Object) this, changeQuickRedirect2, false, 36609).isSupported) {
                        if (i11 != 3) {
                            HostLogger unused = MixedAudioTrialPluginImpl.f122468b;
                            return;
                        }
                        ICommercialService iCommercialServiceA = ICommercialServiceKt.a();
                        if (iCommercialServiceA != null) {
                            iCommercialServiceA.g();
                        }
                        ICommercialService iCommercialServiceA2 = ICommercialServiceKt.a();
                        if (iCommercialServiceA2 != null) {
                            iCommercialServiceA2.T();
                        }
                    }
                }
            };
            f122476j = new Function1() { // from class: va.k
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MixedAudioTrialPluginImpl.C2((AudioQuality) obj);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C2(AudioQuality audioQuality) {
        MixedAudioTrial mixedAudioTrialI;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        List<AudioQuality> listEmptyList = null;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) null, changeQuickRedirect, true, 36637);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        if (iAudioTrailCenterB != null && (mixedAudioTrialI = iAudioTrailCenterB.i()) != null) {
            listEmptyList = mixedAudioTrialI.d();
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!listEmptyList.contains(audioQuality)) {
            QualityTrailBeforeConfig.f122487b.G(audioQuality);
        }
        return Unit.INSTANCE;
    }

    @Override // com.luna.common.service.base.impl.BaseService, com.luna.common.service.base.api.IBaseService
    public void onRegister(@NotNull String bid) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) bid, (Object) this, changeQuickRedirect, false, 36619).isSupported) {
            super.onRegister(bid);
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB != null) {
                iAudioTrailCenterB.k(f122475i);
            }
            IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
            if (iEntitlementServiceA != null) {
                iEntitlementServiceA.L(f122474h);
            }
            IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
            MixedAudioTrial mixedAudioTrialI = iAudioTrailCenterB2 != null ? iAudioTrailCenterB2.i() : null;
            if ((mixedAudioTrialI != null ? mixedAudioTrialI.getF124545b() : null) != AudioActivityTrialStatus.IN_USE || mixedAudioTrialI.getF124546c() <= 0) {
                return;
            }
            T2(mixedAudioTrialI.getF124546c(), CommerceInfoUpdateScene.SceneLoadFromDisk);
        }
    }

    @Override // com.luna.common.service.base.impl.BaseService, com.luna.common.service.base.api.IBaseService
    public void onUnRegister() {
        IAudioQualityConfig audioQualityConfig;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 36640).isSupported) {
            F2();
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (playingService != null && (audioQualityConfig = playingService.getAudioQualityConfig()) != null) {
                audioQualityConfig.removeListener(f122476j);
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB != null) {
                iAudioTrailCenterB.c(f122475i);
            }
            IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
            if (iEntitlementServiceA != null) {
                iEntitlementServiceA.D(f122474h);
            }
            super.onUnRegister();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J2(String str, CommerceInfoUpdateScene commerceInfoUpdateScene) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) commerceInfoUpdateScene, (Object) this, changeQuickRedirect, false, 36624).isSupported) {
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            MixedAudioTrial mixedAudioTrialI = iAudioTrailCenterB != null ? iAudioTrailCenterB.i() : null;
            HostLogger hostLogger = f122468b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("reconcile(), reason=" + str + ", trial=" + mixedAudioTrialI);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("reconcile(), reason=" + str + ", trial=" + mixedAudioTrialI);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            if ((mixedAudioTrialI != null ? mixedAudioTrialI.getF124545b() : null) == AudioActivityTrialStatus.IN_USE && mixedAudioTrialI.getF124546c() > 0) {
                T2(mixedAudioTrialI.getF124546c(), commerceInfoUpdateScene);
                return;
            }
            if (R2()) {
                L2(commerceInfoUpdateScene);
            }
            F2();
        }
    }

    private final void T2(long j11, final CommerceInfoUpdateScene commerceInfoUpdateScene) {
        Disposable disposableSubscribe;
        Observable<AdvancedCountdownTimer.TimerState> observableI;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(j11, (Object) commerceInfoUpdateScene, (Object) this, changeQuickRedirect, false, 36629).isSupported) {
            if (f122469c == null) {
                AdvancedCountdownTimer advancedCountdownTimer = new AdvancedCountdownTimer(j11, 0L, 0L, null, 14, null);
                advancedCountdownTimer.k();
                f122469c = advancedCountdownTimer;
                Observable<Long> observableF = advancedCountdownTimer.f();
                Disposable disposableSubscribe2 = null;
                if (observableF != null) {
                    final Function1 function1 = new Function1() { // from class: va.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MixedAudioTrialPluginImpl.U2((Long) obj);
                        }
                    };
                    disposableSubscribe = observableF.subscribe(new Consumer() { // from class: va.m
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            MixedAudioTrialPluginImpl.V2(function1, obj);
                        }
                    });
                } else {
                    disposableSubscribe = null;
                }
                f122470d = disposableSubscribe;
                AdvancedCountdownTimer advancedCountdownTimer2 = f122469c;
                if (advancedCountdownTimer2 != null && (observableI = advancedCountdownTimer2.i()) != null) {
                    final Function1 function2 = new Function1() { // from class: va.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MixedAudioTrialPluginImpl.W2(commerceInfoUpdateScene, (AdvancedCountdownTimer.TimerState) obj);
                        }
                    };
                    disposableSubscribe2 = observableI.subscribe(new Consumer() { // from class: va.o
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            MixedAudioTrialPluginImpl.X2(function2, obj);
                        }
                    });
                }
                f122471e = disposableSubscribe2;
                return;
            }
            HostLogger hostLogger = f122468b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("startTimerIfNeeded(), timer already active, leftTime=" + j11);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("startTimerIfNeeded(), timer already active, leftTime=" + j11);
                ALog.i(strBuildTag, sb3.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V2(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 36622).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U2(Long l11) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) l11, (Object) null, changeQuickRedirect, true, 36632);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        f122472f.onNext(l11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void X2(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 36616).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W2(CommerceInfoUpdateScene commerceInfoUpdateScene, AdvancedCountdownTimer.TimerState timerState) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) commerceInfoUpdateScene, (Object) timerState, (Object) null, changeQuickRedirect, true, 36618);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        f122473g.onNext(timerState);
        if (timerState == AdvancedCountdownTimer.TimerState.FINISH) {
            MixedAudioTrialPluginImpl mixedAudioTrialPluginImpl = f122467a;
            mixedAudioTrialPluginImpl.L2(commerceInfoUpdateScene);
            mixedAudioTrialPluginImpl.F2();
        }
        return Unit.INSTANCE;
    }

    private final void L2(CommerceInfoUpdateScene commerceInfoUpdateScene) {
        IAudioQualityConfig audioQualityConfig;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) commerceInfoUpdateScene, (Object) this, changeQuickRedirect, false, 36620).isSupported) {
            P2();
            M2(commerceInfoUpdateScene);
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (playingService != null && (audioQualityConfig = playingService.getAudioQualityConfig()) != null) {
                audioQualityConfig.removeListener(f122476j);
            }
            SwitcherBenefitRecordKt.b();
            QualityTrailBeforeConfig.f122487b.H();
            EffectTrailBeforeConfig.f122417b.H();
            MixedAudioTrialOwnershipConfig.f122465b.G();
            D2();
            HostLogger hostLogger = f122468b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("restoreAfterMixedTrial(), scene=" + commerceInfoUpdateScene.getValue());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("restoreAfterMixedTrial(), scene=" + commerceInfoUpdateScene.getValue());
                ALog.i(strBuildTag, sb3.toString());
            }
        }
    }

    private final void P2() {
        AudioQuality audioQualityI2;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 36625).isSupported) && (audioQualityI2 = I2()) != null) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            AudioQuality audioQualityH = companion.h(QualityTrailBeforeConfig.f122487b.value());
            if (audioQualityH == null) {
                audioQualityH = companion.a();
            }
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            if (BooleanExtKt.isNotTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.S(audioQualityI2)) : null)) {
                Q2(audioQualityH);
            }
        }
    }

    private final void M2(CommerceInfoUpdateScene commerceInfoUpdateScene) {
        IPlayingService playingService;
        final String storedUserSelectAudioEffectKey;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if ((changeQuickRedirect != null && PatchProxy.proxy((Object) commerceInfoUpdateScene, (Object) this, changeQuickRedirect, false, 36635).isSupported) || (playingService = IPlayingServiceKt.getPlayingService()) == null || (storedUserSelectAudioEffectKey = playingService.getStoredUserSelectAudioEffectKey()) == null || Y2(storedUserSelectAudioEffectKey)) {
            return;
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.I()) : null) && commerceInfoUpdateScene != CommerceInfoUpdateScene.SceneLogout) {
            playingService.setUserSelectAudioEffectConfig(null, storedUserSelectAudioEffectKey, new EffectLoadContext(commerceInfoUpdateScene.getValue(), "MixedAudioTrialPlugin"), new Function1() { // from class: va.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MixedAudioTrialPluginImpl.O2((SetAudioEffectResult) obj);
                }
            });
        } else {
            playingService.setUserSelectAudioEffectConfig(null, null, new EffectLoadContext(commerceInfoUpdateScene.getValue(), "MixedAudioTrialPlugin"), new Function1() { // from class: va.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MixedAudioTrialPluginImpl.N2(storedUserSelectAudioEffectKey, (SetAudioEffectResult) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O2(SetAudioEffectResult setAudioEffectResult) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) setAudioEffectResult, (Object) null, changeQuickRedirect, true, 36630);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N2(String str, SetAudioEffectResult setAudioEffectResult) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) setAudioEffectResult, (Object) null, changeQuickRedirect, true, 36638);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f122468b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("restoreEffect(), current=" + str + ", clear selection, result=" + setAudioEffectResult);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("restoreEffect(), current=" + str + ", clear selection, result=" + setAudioEffectResult);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        return Unit.INSTANCE;
    }

    private final boolean Y2(String str) {
        IShadowPlayerController shadowPlayerController;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 36627);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        return CommerceInfoBenefitBaseInclude.f124088i.O(str, IQueueItemExtKt.asPlayable((playingService == null || (shadowPlayerController = playingService.getShadowPlayerController()) == null) ? null : shadowPlayerController.getF153768b()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioQuality I2() {
        AudioQuality selectAudioQuality;
        IQueueItem currentQueueItem;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36623);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        Track track = null;
        if (playingService == null) {
            return null;
        }
        IShadowPlayerController shadowPlayerController = playingService.getShadowPlayerController();
        if (shadowPlayerController != null && (currentQueueItem = shadowPlayerController.getF153768b()) != null) {
            track = PlayableExtKt.getTrack(currentQueueItem);
        }
        return (track == null || (selectAudioQuality = playingService.getSelectAudioQuality(track)) == null) ? playingService.getStoredAudioQuality() : selectAudioQuality;
    }

    private final void Q2(AudioQuality audioQuality) {
        IPlayingService playingService;
        IQueueItem currentQueueItem;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 36628).isSupported) && (playingService = IPlayingServiceKt.getPlayingService()) != null) {
            IShadowPlayerController shadowPlayerController = playingService.getShadowPlayerController();
            Track track = (shadowPlayerController == null || (currentQueueItem = shadowPlayerController.getF153768b()) == null) ? null : PlayableExtKt.getTrack(currentQueueItem);
            IAudioQualityConfig audioQualityConfig = playingService.getAudioQualityConfig();
            if (track != null) {
                audioQualityConfig.s(track, audioQuality, true);
            } else {
                audioQualityConfig.o(audioQuality, true);
            }
        }
    }

    private final void D2() {
        IPlayerController playerController;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 36631).isSupported) && (playerController = getPlayerController()) != null) {
            PlayerControllerExtKt.runInPlayerThread(playerController, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: va.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MixedAudioTrialPluginImpl.E2((IPlayerController) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E2(IPlayerController iPlayerController) {
        IPlayingService playingService;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayerController, (Object) null, changeQuickRedirect, true, 36617);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        PlaySource f185953b = iPlayerController.getF156350b();
        if (Intrinsics.areEqual(f185953b != null ? f185953b.getSubType() : null, "scene_mode_spatial")) {
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            if (BooleanExtKt.isNotTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.S(AudioQuality.INSTANCE.g())) : null) && (playingService = IPlayingServiceKt.getPlayingService()) != null) {
                playingService.changeMainPlayerSourceToDefault(iPlayerController.isPlaying());
            }
        }
        return Unit.INSTANCE;
    }

    private final void F2() {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 36633).isSupported) {
            Disposable disposable = f122470d;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = f122471e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            AdvancedCountdownTimer advancedCountdownTimer = f122469c;
            if (advancedCountdownTimer != null) {
                advancedCountdownTimer.e();
            }
            f122470d = null;
            f122471e = null;
            f122469c = null;
        }
    }

    public final boolean R2() {
        MixedAudioTrial mixedAudioTrialI;
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36621);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        return (((iAudioTrailCenterB == null || (mixedAudioTrialI = iAudioTrailCenterB.i()) == null) ? null : mixedAudioTrialI.getF124545b()) == AudioActivityTrialStatus.IN_USE) || (StringsKt__StringsKt.isBlank(MixedAudioTrialOwnershipConfig.f122465b.value()) ^ true);
    }

    @Nullable
    public final AudioQuality K2(@Nullable List<AudioQuality> list, @Nullable Collection<AudioQuality> collection) {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) list, (Object) collection, (Object) this, changeQuickRedirect, false, 36634);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        Object obj = null;
        if (collection == null) {
            if (list != null) {
                return (AudioQuality) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            }
            return null;
        }
        if (list == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (collection.contains((AudioQuality) obj2)) {
                obj = obj2;
                break;
            }
        }
        return (AudioQuality) obj;
    }

    @NotNull
    public final Observable<Long> G2() {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36615);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        return f122472f;
    }

    @NotNull
    public final Observable<AdvancedCountdownTimer.TimerState> H2() {
        ChangeQuickRedirect changeQuickRedirect = f122477k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36626);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        return f122473g;
    }
}
