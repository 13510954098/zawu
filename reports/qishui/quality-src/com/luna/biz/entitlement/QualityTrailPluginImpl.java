package com.luna.biz.entitlement;

import android.os.Bundle;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.lynx.service.monitor.LynxMonitorService;
import com.luna.biz.commercial.ICommercialService;
import com.luna.biz.commercial.ICommercialServiceKt;
import com.luna.biz.entitlement.QualityTrailPluginImpl;
import com.luna.biz.entitlement.config.SwitcherBenefitRecordKt;
import com.luna.biz.entitlement.ext.BizEntitlementExtKt;
import com.luna.biz.entitlement.scene.CommerceInfoUpdateScene;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioActivityListener;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.playing.IAudioQualityConfig;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.util.countdown.AdvancedCountdownTimer;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.IShadowPlayerController;
import com.luna.common.player.PlaySource;
import com.luna.common.player.controller.BasePlayerControllerService;
import com.luna.common.player.ext.PlayerControllerExtKt;
import com.luna.common.player.queue.api.IPlayerController;
import com.luna.common.player.queue.api.IQueueItem;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0002\u0013\u0016\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\n\u0010\u001f\u001a\u0004\u0018\u00010\u001aH\u0002J\u0010\u0010 \u001a\u00020\u001b2\u0006\u0010!\u001a\u00020\u001aH\u0002J\b\u0010\"\u001a\u00020\u001bH\u0002J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001eH\u0016J\b\u0010%\u001a\u00020\u001bH\u0016J\b\u0010&\u001a\u00020\u001bH\u0002J\u000e\u0010'\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010(J\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010(R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R2\u0010\f\u001a&\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e \u000f*\u0012\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000e0\u000e\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0010\u001a&\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00110\u0011 \u000f*\u0012\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u00110\u0011\u0018\u00010\r0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0014R\u0010\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0017R\u001a\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u001b0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/luna/biz/entitlement/QualityTrailPluginImpl;", "Lcom/luna/common/player/controller/BasePlayerControllerService;", "Lcom/luna/biz/entitlement/IQualityTrailPlugin;", "<init>", "()V", "logger", "Lcom/luna/common/logger/HostLogger;", "qualityFreeTimer", "Lcom/luna/common/arch/util/countdown/AdvancedCountdownTimer;", "qualityFreeTimerDisposable", "Lio/reactivex/disposables/Disposable;", "qualityFreeTimerStateDisposable", "countdownSubject", "Lio/reactivex/subjects/PublishSubject;", "", JvmProtoBufUtil.PLATFORM_TYPE_ID, "countdownStateSubject", "Lcom/luna/common/arch/util/countdown/AdvancedCountdownTimer$TimerState;", "mCommerceInfoListener", "com/luna/biz/entitlement/QualityTrailPluginImpl$mCommerceInfoListener$1", "Lcom/luna/biz/entitlement/QualityTrailPluginImpl$mCommerceInfoListener$1;", "mAudioTrialListener", "com/luna/biz/entitlement/QualityTrailPluginImpl$mAudioTrialListener$1", "Lcom/luna/biz/entitlement/QualityTrailPluginImpl$mAudioTrialListener$1;", "mAudioConfigListener", "Lkotlin/Function1;", "Lcom/luna/common/arch/playable/AudioQuality;", "", "tryCountDown", "type", "", "getCurrentSelectedQuality", "setAudioQuality", "audioQuality", "changePlaySourceToDefault", "onRegister", LynxMonitorService.KEY_BID, "onUnRegister", "disposeTimer", "getCountdownObservable", "Lio/reactivex/Observable;", "getCountdownStateObservable", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualityTrailPluginImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityTrailPluginImpl.kt\ncom/luna/biz/entitlement/QualityTrailPluginImpl\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,282:1\n29#2:283\n30#2:292\n29#2:293\n30#2:302\n29#2:303\n30#2:312\n29#2:313\n30#2:322\n29#2:323\n30#2:332\n29#2:334\n30#2:343\n29#2:344\n30#2:353\n29#2:354\n30#2:363\n29#2:364\n30#2:373\n29#2:374\n30#2:383\n29#2:384\n30#2:393\n29#2:394\n30#2:403\n29#2:404\n30#2:413\n29#2:414\n30#2:423\n181#3,8:284\n181#3,8:294\n181#3,8:304\n181#3,8:314\n181#3,8:324\n181#3,8:335\n181#3,8:345\n181#3,8:355\n181#3,8:365\n181#3,8:375\n181#3,8:385\n181#3,8:395\n181#3,8:405\n181#3,8:415\n1#4:333\n*S KotlinDebug\n*F\n+ 1 QualityTrailPluginImpl.kt\ncom/luna/biz/entitlement/QualityTrailPluginImpl\n*L\n104#1:283\n104#1:292\n114#1:293\n114#1:302\n115#1:303\n115#1:312\n116#1:313\n116#1:322\n124#1:323\n124#1:332\n170#1:334\n170#1:343\n218#1:344\n218#1:353\n226#1:354\n226#1:363\n96#1:364\n96#1:373\n137#1:374\n137#1:383\n144#1:384\n144#1:393\n151#1:394\n151#1:403\n155#1:404\n155#1:413\n200#1:414\n200#1:423\n104#1:284,8\n114#1:294,8\n115#1:304,8\n116#1:314,8\n124#1:324,8\n170#1:335,8\n218#1:345,8\n226#1:355,8\n96#1:365,8\n137#1:375,8\n144#1:385,8\n151#1:395,8\n155#1:405,8\n200#1:415,8\n*E\n"})
public final class QualityTrailPluginImpl extends BasePlayerControllerService implements IQualityTrailPlugin {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final QualityTrailPluginImpl f122489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final HostLogger f122490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private static AdvancedCountdownTimer f122491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private static Disposable f122492d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static Disposable f122493e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final PublishSubject<Long> f122494f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final PublishSubject<AdvancedCountdownTimer.TimerState> f122495g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final QualityTrailPluginImpl$mCommerceInfoListener$1 f122496h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private static final QualityTrailPluginImpl$mAudioTrialListener$1 f122497i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final Function1<AudioQuality, Unit> f122498j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static ChangeQuickRedirect f122499k;

    private QualityTrailPluginImpl() {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 36673).isSupported;
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [com.luna.biz.entitlement.QualityTrailPluginImpl$mCommerceInfoListener$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.luna.biz.entitlement.QualityTrailPluginImpl$mAudioTrialListener$1] */
    static {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 36670).isSupported) {
            f122489a = new QualityTrailPluginImpl();
            f122490b = new HostLogger("audio_trial", "QualityTrailPluginImpl");
            f122494f = PublishSubject.create();
            f122495g = PublishSubject.create();
            f122496h = new AbsCommerceInfoListener() { // from class: com.luna.biz.entitlement.QualityTrailPluginImpl$mCommerceInfoListener$1

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public static ChangeQuickRedirect f122501d;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f122501d;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 36660).isSupported;
                    }
                }

                @Override // com.luna.biz.entitlement.AbsCommerceInfoListener
                public void h(CommerceInfoUpdateScene commerceInfoUpdateScene, Bundle bundle) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122501d;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) commerceInfoUpdateScene, (Object) bundle, (Object) this, changeQuickRedirect2, false, 36661).isSupported) {
                        super.h(commerceInfoUpdateScene, bundle);
                        IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
                        if (BooleanExtKt.isTrue(iMemberShipCenterI != null ? Boolean.valueOf(iMemberShipCenterI.j()) : null)) {
                            HostLogger hostLogger = QualityTrailPluginImpl.f122490b;
                            String tag = hostLogger.getTag();
                            LazyLogger lazyLogger = LazyLogger.INSTANCE;
                            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                                if (!lazyLogger.ensureLoggerInited()) {
                                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> is svip"));
                                } else {
                                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> is svip");
                                }
                            }
                            ICommercialService iCommercialServiceA = ICommercialServiceKt.a();
                            if (iCommercialServiceA != null) {
                                iCommercialServiceA.P();
                            }
                        }
                        QualityTrailPluginImpl.f122489a.I2("onIncludesRefreshSuccess");
                    }
                }

                @Override // com.luna.biz.entitlement.AbsCommerceInfoListener
                public void f(CommerceInfoUpdateScene commerceInfoUpdateScene, int i11, String str) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122501d;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) commerceInfoUpdateScene, i11, (Object) str, (Object) this, changeQuickRedirect2, false, 36659).isSupported) {
                        super.f(commerceInfoUpdateScene, i11, str);
                        QualityTrailPluginImpl.f122489a.I2("onCommerceInfoRefreshFail");
                    }
                }
            };
            f122497i = new IAudioActivityListener() { // from class: com.luna.biz.entitlement.QualityTrailPluginImpl$mAudioTrialListener$1

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static ChangeQuickRedirect f122500a;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f122500a;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 36657).isSupported;
                    }
                }

                @Override // com.luna.biz.entitlement.spi.IAudioActivityListener
                public void a(int i11) {
                    IAudioQualityConfig audioQualityConfig;
                    ChangeQuickRedirect changeQuickRedirect2 = f122500a;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy(i11, (Object) this, changeQuickRedirect2, false, 36658).isSupported) && i11 == 1) {
                        AudioQuality audioQualityF2 = QualityTrailPluginImpl.f122489a.F2();
                        HostLogger hostLogger = QualityTrailPluginImpl.f122490b;
                        String tag = hostLogger.getTag();
                        LazyLogger lazyLogger = LazyLogger.INSTANCE;
                        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                            if (lazyLogger.ensureLoggerInited()) {
                                String strBuildTag = lazyLogger.buildTag(tag);
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append(hostLogger.getHostName());
                                sb2.append("-> ");
                                sb2.append("onBeforeActivityStart, cur quality=" + audioQualityF2);
                                ALog.i(strBuildTag, sb2.toString());
                            } else {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append(hostLogger.getHostName());
                                sb3.append("-> ");
                                sb3.append("onBeforeActivityStart, cur quality=" + audioQualityF2);
                                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                            }
                        }
                        QualityTrailBeforeConfig.f122487b.G(audioQualityF2);
                        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                        if (playingService == null || (audioQualityConfig = playingService.getAudioQualityConfig()) == null) {
                            return;
                        }
                        audioQualityConfig.addOnValueChangeListener(false, QualityTrailPluginImpl.f122498j);
                    }
                }

                @Override // com.luna.biz.entitlement.spi.IAudioActivityListener
                public void b(int i11) {
                    ICommercialService iCommercialServiceA;
                    ChangeQuickRedirect changeQuickRedirect2 = f122500a;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy(i11, (Object) this, changeQuickRedirect2, false, 36656).isSupported) && i11 == 1 && (iCommercialServiceA = ICommercialServiceKt.a()) != null) {
                        iCommercialServiceA.g();
                    }
                }
            };
            f122498j = new Function1() { // from class: va.s
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return QualityTrailPluginImpl.G2((AudioQuality) obj);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G2(AudioQuality audioQuality) {
        AudioQualityTrial audioQualityTrialN;
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        List<AudioQuality> listEmptyList = null;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) null, changeQuickRedirect, true, 36665);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        if (iAudioTrailCenterB != null && (audioQualityTrialN = iAudioTrailCenterB.n()) != null) {
            listEmptyList = audioQualityTrialN.a();
        }
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        HostLogger hostLogger = f122490b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("mAudioConfigListener(), audioQuality=" + audioQuality + ", activeTrialQualities=" + listEmptyList);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("mAudioConfigListener(), audioQuality=" + audioQuality + ", activeTrialQualities=" + listEmptyList);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (!listEmptyList.contains(audioQuality)) {
            QualityTrailBeforeConfig.f122487b.G(audioQuality);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I2(String str) {
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Observable<AdvancedCountdownTimer.TimerState> observableI;
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 36663).isSupported) {
            if (MixedAudioTrialPluginImpl.f122467a.R2()) {
                HostLogger hostLogger = f122490b;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> tryCountDown(), mixed audio trial owns countdown and restore");
                    } else {
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> tryCountDown(), mixed audio trial owns countdown and restore"));
                    }
                }
                C2();
                return;
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            final AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
            Long lValueOf = audioQualityTrialN != null ? Long.valueOf(audioQualityTrialN.getF124530c()) : null;
            AudioQuality audioQualityF2 = F2();
            QualityTrailBeforeConfig qualityTrailBeforeConfig = QualityTrailBeforeConfig.f122487b;
            String strValue = qualityTrailBeforeConfig.value();
            AudioQuality f124534g = audioQualityTrialN != null ? audioQualityTrialN.getF124534g() : null;
            HostLogger hostLogger2 = f122490b;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            LazyLogger.LogLevel mLogLevel = lazyLogger2.getMLogLevel();
            LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
            if (mLogLevel.compareTo(logLevel) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger2.buildTag(tag2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger2.getHostName());
                    sb2.append("-> ");
                    sb2.append("try count down type=" + str + ", curQuality=" + audioQualityF2);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger2.getHostName());
                    sb3.append("-> ");
                    sb3.append("try count down type=" + str + ", curQuality=" + audioQualityF2);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb3.toString()));
                }
            }
            String tag3 = hostLogger2.getTag();
            if (lazyLogger2.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger2.buildTag(tag3);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("try count down type=" + str + ", prevQuality=" + strValue);
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger2.getHostName());
                    sb5.append("-> ");
                    sb5.append("try count down type=" + str + ", prevQuality=" + strValue);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag3, sb5.toString()));
                }
            }
            String tag4 = hostLogger2.getTag();
            if (lazyLogger2.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag3 = lazyLogger2.buildTag(tag4);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger2.getHostName());
                    sb6.append("-> ");
                    sb6.append("try count down type=" + str + ", trialQuality=" + f124534g);
                    ALog.i(strBuildTag3, sb6.toString());
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(hostLogger2.getHostName());
                    sb7.append("-> ");
                    sb7.append("try count down type=" + str + ", trialQuality=" + f124534g);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag4, sb7.toString()));
                }
            }
            if (BooleanExtKt.isNotTrue(audioQualityTrialN != null ? Boolean.valueOf(BizEntitlementExtKt.d(audioQualityTrialN)) : null) && (!StringsKt__StringsKt.isBlank(strValue)) && f124534g != null) {
                IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
                if (BooleanExtKt.isNotTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.S(f124534g)) : null)) {
                    AudioQuality.Companion companion = AudioQuality.INSTANCE;
                    AudioQuality audioQualityH = companion.h(strValue);
                    if (audioQualityH == null) {
                        audioQualityH = companion.a();
                    }
                    H2(audioQualityH);
                    qualityTrailBeforeConfig.H();
                    SwitcherBenefitRecordKt.c(GearStrategyConsts.EV_QUALITY);
                }
            }
            String tag5 = hostLogger2.getTag();
            if (lazyLogger2.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag4 = lazyLogger2.buildTag(tag5);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(hostLogger2.getHostName());
                    sb8.append("-> ");
                    sb8.append("try count down type=" + str + ", qualityFree=" + audioQualityTrialN);
                    ALog.i(strBuildTag4, sb8.toString());
                } else {
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(hostLogger2.getHostName());
                    sb9.append("-> ");
                    sb9.append("try count down type=" + str + ", qualityFree=" + audioQualityTrialN);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag5, sb9.toString()));
                }
            }
            if (lValueOf == 0 || lValueOf.longValue() == 0) {
                Disposable disposable = f122492d;
                if (disposable != null) {
                    disposable.dispose();
                }
                f122492d = null;
                Disposable disposable2 = f122493e;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                f122493e = null;
                return;
            }
            if (f122491c == null && BizEntitlementExtKt.d(audioQualityTrialN)) {
                AdvancedCountdownTimer advancedCountdownTimer = new AdvancedCountdownTimer(lValueOf.longValue(), 0L, 0L, null, 14, null);
                advancedCountdownTimer.k();
                f122491c = advancedCountdownTimer;
                Observable<Long> observableF = advancedCountdownTimer.f();
                if (observableF != null) {
                    final Function1 function1 = new Function1() { // from class: va.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QualityTrailPluginImpl.M2((Long) obj);
                        }
                    };
                    disposableSubscribe = observableF.subscribe(new Consumer() { // from class: va.u
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            QualityTrailPluginImpl.J2(function1, obj);
                        }
                    });
                } else {
                    disposableSubscribe = null;
                }
                f122492d = disposableSubscribe;
                AdvancedCountdownTimer advancedCountdownTimer2 = f122491c;
                if (advancedCountdownTimer2 == null || (observableI = advancedCountdownTimer2.i()) == null) {
                    disposableSubscribe2 = null;
                } else {
                    final Function1 function2 = new Function1() { // from class: va.v
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QualityTrailPluginImpl.K2(audioQualityTrialN, (AdvancedCountdownTimer.TimerState) obj);
                        }
                    };
                    disposableSubscribe2 = observableI.subscribe(new Consumer() { // from class: va.w
                        @Override // io.reactivex.functions.Consumer
                        public final void accept(Object obj) {
                            QualityTrailPluginImpl.L2(function2, obj);
                        }
                    });
                }
                f122493e = disposableSubscribe2;
                return;
            }
            String tag6 = hostLogger2.getTag();
            if (lazyLogger2.getMLogLevel().compareTo(logLevel) <= 0) {
                if (!lazyLogger2.ensureLoggerInited()) {
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(hostLogger2.getHostName());
                    sb10.append("-> ");
                    sb10.append("qualityFreeTimer already start, type=" + str);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag6, sb10.toString()));
                    return;
                }
                String strBuildTag5 = lazyLogger2.buildTag(tag6);
                StringBuilder sb11 = new StringBuilder();
                sb11.append(hostLogger2.getHostName());
                sb11.append("-> ");
                sb11.append("qualityFreeTimer already start, type=" + str);
                ALog.i(strBuildTag5, sb11.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J2(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 36668).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M2(Long l11) {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) l11, (Object) null, changeQuickRedirect, true, 36671);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f122490b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append(" qualityFreeTimer countdownObservable time " + l11);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append(" qualityFreeTimer countdownObservable time " + l11);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        f122494f.onNext(l11);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L2(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 36662).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K2(AudioQualityTrial audioQualityTrial, AdvancedCountdownTimer.TimerState timerState) {
        IAudioQualityConfig audioQualityConfig;
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityTrial, (Object) timerState, (Object) null, changeQuickRedirect, true, 36672);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f122490b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        LazyLogger.LogLevel mLogLevel = lazyLogger.getMLogLevel();
        LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
        if (mLogLevel.compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("qualityFreeTimer stateObservable " + timerState);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("qualityFreeTimer stateObservable " + timerState);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        f122495g.onNext(timerState);
        if (timerState == AdvancedCountdownTimer.TimerState.FINISH) {
            QualityTrailPluginImpl qualityTrailPluginImpl = f122489a;
            AudioQuality audioQualityF2 = qualityTrailPluginImpl.F2();
            AudioQuality f124534g = audioQualityTrial.getF124534g();
            QualityTrailBeforeConfig qualityTrailBeforeConfig = QualityTrailBeforeConfig.f122487b;
            String strValue = qualityTrailBeforeConfig.value();
            String tag2 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger.buildTag(tag2);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger.getHostName());
                    sb4.append("-> ");
                    sb4.append("qualityFreeTimer stateObservable finish, curQuality=" + audioQualityF2 + ", preQuality=" + strValue + ", trailQuality=" + f124534g);
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger.getHostName());
                    sb5.append("-> ");
                    sb5.append("qualityFreeTimer stateObservable finish, curQuality=" + audioQualityF2 + ", preQuality=" + strValue + ", trailQuality=" + f124534g);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
                }
            }
            if (f124534g != null) {
                IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
                if (BooleanExtKt.isNotTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.S(f124534g)) : null)) {
                    String tag3 = hostLogger.getTag();
                    if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                        if (lazyLogger.ensureLoggerInited()) {
                            String strBuildTag3 = lazyLogger.buildTag(tag3);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(hostLogger.getHostName());
                            sb6.append("-> ");
                            sb6.append("qualityFreeTimer finish, reset preQuality=" + strValue);
                            ALog.i(strBuildTag3, sb6.toString());
                        } else {
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(hostLogger.getHostName());
                            sb7.append("-> ");
                            sb7.append("qualityFreeTimer finish, reset preQuality=" + strValue);
                            lazyLogger.addPendingLogCommand(new InfoLogCommand(tag3, sb7.toString()));
                        }
                    }
                    AudioQuality.Companion companion = AudioQuality.INSTANCE;
                    AudioQuality audioQualityH = companion.h(strValue);
                    if (audioQualityH == null) {
                        audioQualityH = companion.a();
                    }
                    qualityTrailPluginImpl.H2(audioQualityH);
                    qualityTrailBeforeConfig.H();
                }
            }
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (playingService != null && (audioQualityConfig = playingService.getAudioQualityConfig()) != null) {
                audioQualityConfig.removeListener(f122498j);
            }
            AdvancedCountdownTimer advancedCountdownTimer = f122491c;
            if (advancedCountdownTimer != null) {
                advancedCountdownTimer.e();
            }
            f122491c = null;
            f122492d = null;
            f122493e = null;
            SwitcherBenefitRecordKt.c(GearStrategyConsts.EV_QUALITY);
            qualityTrailPluginImpl.A2();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioQuality F2() {
        AudioQuality selectAudioQuality;
        IQueueItem currentQueueItem;
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36676);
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

    private final void H2(AudioQuality audioQuality) {
        IPlayingService playingService;
        IQueueItem currentQueueItem;
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 36664).isSupported) && (playingService = IPlayingServiceKt.getPlayingService()) != null) {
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

    private final void A2() {
        IPlayerController playerController;
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 36666).isSupported) && (playerController = getPlayerController()) != null) {
            PlayerControllerExtKt.runInPlayerThread(playerController, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: va.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return QualityTrailPluginImpl.B2((IPlayerController) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B2(IPlayerController iPlayerController) {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayerController, (Object) null, changeQuickRedirect, true, 36674);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        PlaySource f185953b = iPlayerController.getF156350b();
        String subType = f185953b != null ? f185953b.getSubType() : null;
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        boolean zIsTrue = BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.S(AudioQuality.INSTANCE.g())) : null);
        HostLogger hostLogger = f122490b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("changePlaySourceToDefault, playSourceType=" + subType + ", canSelectSpatial=" + zIsTrue);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("changePlaySourceToDefault, playSourceType=" + subType + ", canSelectSpatial=" + zIsTrue);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (Intrinsics.areEqual(subType, "scene_mode_spatial") && !zIsTrue) {
            boolean zIsPlaying = iPlayerController.isPlaying();
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            BooleanExtKt.isTrue(playingService != null ? Boolean.valueOf(playingService.changeMainPlayerSourceToDefault(zIsPlaying)) : null);
        }
        return Unit.INSTANCE;
    }

    @Override // com.luna.common.service.base.impl.BaseService, com.luna.common.service.base.api.IBaseService
    public void onRegister(@NotNull String bid) {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) bid, (Object) this, changeQuickRedirect, false, 36669).isSupported) {
            super.onRegister(bid);
            HostLogger hostLogger = f122490b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> onRegister"));
                } else {
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> onRegister");
                }
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB != null) {
                iAudioTrailCenterB.k(f122497i);
            }
            IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
            if (iEntitlementServiceA != null) {
                iEntitlementServiceA.L(f122496h);
            }
        }
    }

    @Override // com.luna.common.service.base.impl.BaseService, com.luna.common.service.base.api.IBaseService
    public void onUnRegister() {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 36675).isSupported) {
            super.onUnRegister();
            HostLogger hostLogger = f122490b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> onUnRegister"));
                } else {
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> onUnRegister");
                }
            }
            AdvancedCountdownTimer advancedCountdownTimer = f122491c;
            if (advancedCountdownTimer != null) {
                advancedCountdownTimer.e();
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB != null) {
                iAudioTrailCenterB.c(f122497i);
            }
            IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
            if (iEntitlementServiceA != null) {
                iEntitlementServiceA.D(f122496h);
            }
        }
    }

    private final void C2() {
        ChangeQuickRedirect changeQuickRedirect = f122499k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 36667).isSupported) {
            Disposable disposable = f122492d;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = f122493e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            AdvancedCountdownTimer advancedCountdownTimer = f122491c;
            if (advancedCountdownTimer != null) {
                advancedCountdownTimer.e();
            }
            f122492d = null;
            f122493e = null;
            f122491c = null;
        }
    }

    @Nullable
    public final Observable<Long> D2() {
        return f122494f;
    }

    @Nullable
    public final Observable<AdvancedCountdownTimer.TimerState> E2() {
        return f122495g;
    }
}
