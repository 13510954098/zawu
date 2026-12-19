package com.luna.biz.playing.player.quality.downgrade;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.playing.common.config.AudioQualityConfig;
import com.luna.biz.playing.player.PlayerController;
import com.luna.biz.playing.player.quality.downgrade.tea.DowngradeUpdateQualityByUserEvent;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.net.ServerTimeSynchronizer;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.config.Config;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.ext.PlayerControllerExtKt;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.IPlayerController;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.logger.DefaultTeaLoggerKt;
import com.luna.common.tea.logger.ITeaLogger;
import com.luna.common.ui.toast.CommonTopToastPriority;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.mannor.api.constants.MannorComponentLifecycle;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0018\u001a\u00020\u0017J\u0006\u0010\u0019\u001a\u00020\u0017J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0014J\u0006\u0010\u001e\u001a\u00020\u0017J\u0006\u0010\u001f\u001a\u00020\u0017J\u0018\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010$\u001a\u00020\u0014J\u0010\u0010%\u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#J*\u0010&\u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0014H\u0002J\u0012\u0010*\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0002J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020\bH\u0002J\b\u0010-\u001a\u00020\u0017H\u0002J\n\u0010.\u001a\u0004\u0018\u00010(H\u0002J\u0018\u0010/\u001a\u00020\u00142\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u000201H\u0002J\u0010\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020\bH\u0002J\b\u00105\u001a\u000206H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00067"}, d2 = {"Lcom/luna/biz/playing/player/quality/downgrade/QualityDowngradeManager;", "", "<init>", "()V", "mLogger", "Lcom/luna/common/logger/HostLogger;", "MANUAL_HIGH_QUALITIES", "", "Lcom/luna/common/arch/playable/AudioQuality;", "mInitialized", "Ljava/util/concurrent/atomic/AtomicBoolean;", "mBootRestoreChecked", "mToastShownCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "mPendingDowngrade", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/luna/biz/playing/player/quality/downgrade/PendingDowngrade;", "mMainHandler", "Landroid/os/Handler;", "mIgnoreNextAudioQualityChange", "", "mAudioQualityListener", "Lkotlin/Function1;", "", MannorComponentLifecycle.INIT, "maybeRestoreOnBoot", "getAutoMaxQuality", "Lcom/luna/common/player/quality/Quality;", "isCurrentlyInDowngradedAuto", "hasPendingDowngrade", "resetForDebug", "resetExitStateForDebug", "attemptDowngrade", "Lcom/luna/biz/playing/player/quality/downgrade/DowngradeResult;", BaseAd.TYPE_PLAYABLE, "Lcom/luna/common/player/queue/api/IPlayable;", "isShortStall", "onNextTrackStart", "applyDowngrade", "reason", "", "fromQuality", "getEffectiveAudioQuality", "onAudioQualityChanged", "newQuality", "maybeRecordRecovery", "skipReasonByExitState", "isSameDay", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "", JvmAnnotationNames.SERIALIZED_IR_BYTES_FIELD_NAME, "syncAutoMaxQualityWith", "audioQuality", "scheduleDowngradeToast", "Lcom/luna/biz/playing/player/quality/downgrade/ToastResult;", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualityDowngradeManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityDowngradeManager.kt\ncom/luna/biz/playing/player/quality/downgrade/QualityDowngradeManager\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,392:1\n29#2:393\n30#2:402\n29#2:403\n30#2:412\n29#2:416\n30#2:425\n29#2:426\n30#2:435\n29#2:436\n30#2:445\n29#2:446\n30#2:455\n29#2:456\n30#2:465\n29#2:466\n30#2:475\n29#2:476\n30#2:485\n29#2:486\n30#2:495\n29#2:496\n30#2:505\n29#2:506\n30#2:515\n29#2:517\n30#2:526\n29#2:527\n30#2:536\n29#2:537\n30#2:546\n29#2:553\n30#2:562\n29#2:566\n30#2:575\n29#2:576\n30#2:585\n29#2:586\n30#2:595\n29#2:596\n30#2:605\n181#3,8:394\n181#3,8:404\n181#3,8:417\n181#3,8:427\n181#3,8:437\n181#3,8:447\n181#3,8:457\n181#3,8:467\n181#3,8:477\n181#3,8:487\n181#3,8:497\n181#3,8:507\n181#3,8:518\n181#3,8:528\n181#3,8:538\n181#3,8:554\n181#3,8:567\n181#3,8:577\n181#3,8:587\n181#3,8:597\n2746#4,3:413\n1761#4,3:547\n774#4:550\n865#4,2:551\n1761#4,3:563\n1#5:516\n*S KotlinDebug\n*F\n+ 1 QualityDowngradeManager.kt\ncom/luna/biz/playing/player/quality/downgrade/QualityDowngradeManager\n*L\n63#1:393\n63#1:402\n74#1:403\n74#1:412\n104#1:416\n104#1:425\n112#1:426\n112#1:435\n125#1:436\n125#1:445\n130#1:446\n130#1:455\n134#1:456\n134#1:465\n139#1:466\n139#1:475\n150#1:476\n150#1:485\n169#1:486\n169#1:495\n172#1:496\n172#1:505\n207#1:506\n207#1:515\n228#1:517\n228#1:526\n231#1:527\n231#1:536\n251#1:537\n251#1:546\n285#1:553\n285#1:562\n321#1:566\n321#1:575\n323#1:576\n323#1:585\n333#1:586\n333#1:595\n338#1:596\n338#1:605\n63#1:394,8\n74#1:404,8\n104#1:417,8\n112#1:427,8\n125#1:437,8\n130#1:447,8\n134#1:457,8\n139#1:467,8\n150#1:477,8\n169#1:487,8\n172#1:497,8\n207#1:507,8\n228#1:518,8\n231#1:528,8\n251#1:538,8\n285#1:554,8\n321#1:567,8\n323#1:577,8\n333#1:587,8\n338#1:597,8\n88#1:413,3\n268#1:547,3\n273#1:550\n273#1:551,2\n300#1:563,3\n*E\n"})
public final class QualityDowngradeManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final QualityDowngradeManager f156316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final HostLogger f156317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private static final Set<AudioQuality> f156318c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final AtomicBoolean f156319d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NotNull
    private static final AtomicBoolean f156320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private static final AtomicInteger f156321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private static final AtomicReference<PendingDowngrade> f156322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private static final Handler f156323h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile boolean f156324i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private static final Function1<AudioQuality, Unit> f156325j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static ChangeQuickRedirect f156326k;

    private QualityDowngradeManager() {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 107934).isSupported;
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 107932).isSupported) {
            QualityDowngradeManager qualityDowngradeManager = new QualityDowngradeManager();
            f156316a = qualityDowngradeManager;
            f156317b = new HostLogger("QualityDowngrade", "QualityDowngradeManager");
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            f156318c = SetsKt__SetsKt.setOf((Object[]) new AudioQuality[]{companion.e(), companion.g(), companion.d()});
            f156319d = new AtomicBoolean(false);
            f156320e = new AtomicBoolean(false);
            f156321f = new AtomicInteger(0);
            f156322g = new AtomicReference<>(null);
            f156323h = new Handler(Looper.getMainLooper());
            f156325j = new QualityDowngradeManager$mAudioQualityListener$1(qualityDowngradeManager);
        }
    }

    public final void i() {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 107919).isSupported) && f156319d.compareAndSet(false, true)) {
            s(AudioQualityConfig.f149372a.O());
            AudioQualityConfig.f149372a.addOnValueChangeListener(false, f156325j);
            HostLogger hostLogger = f156317b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("init(), autoMaxQuality=" + AutoMaxQualityConfig.f156293a.value());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("init(), autoMaxQuality=" + AutoMaxQualityConfig.f156293a.value());
                ALog.i(strBuildTag, sb3.toString());
            }
        }
    }

    public final void m() {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 107926).isSupported) && f156320e.compareAndSet(false, true) && j()) {
            AudioQuality audioQualityH = AudioQuality.INSTANCE.h(QualityDowngradeStateConfigKt.a().value().getPreDowngradeQuality());
            if (audioQualityH != null && f156318c.contains(audioQualityH)) {
                AudioQualityConfig.f149372a.o(audioQualityH, true);
                Config.DefaultImpls.b(QualityDowngradeStateConfigKt.a(), new QualityDowngradeStateData(0L, null, false, false, null, 31, null), false, 2, null);
                HostLogger hostLogger = f156317b;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (!lazyLogger.ensureLoggerInited()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLogger.getHostName());
                        sb2.append("-> ");
                        sb2.append("maybeRestoreOnBoot(), restore AudioQuality: AUTO -> " + audioQualityH);
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                        return;
                    }
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("maybeRestoreOnBoot(), restore AudioQuality: AUTO -> " + audioQualityH);
                    ALog.i(strBuildTag, sb3.toString());
                }
            }
        }
    }

    @NotNull
    public final Quality g() {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 107937);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        return AutoMaxQualityConfig.f156293a.value();
    }

    public final boolean j() {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 107931);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (!Intrinsics.areEqual(AudioQualityConfig.f149372a.O(), AudioQuality.INSTANCE.a())) {
            return false;
        }
        QualityDowngradeStateData qualityDowngradeStateDataValue = QualityDowngradeStateConfigKt.a().value();
        if (qualityDowngradeStateDataValue.getLastDowngradeAt() <= 0) {
            return false;
        }
        List<Long> recoveryTimestamps = qualityDowngradeStateDataValue.getRecoveryTimestamps();
        if (!(recoveryTimestamps instanceof Collection) || !recoveryTimestamps.isEmpty()) {
            Iterator<T> it = recoveryTimestamps.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() >= qualityDowngradeStateDataValue.getLastDowngradeAt()) {
                    return false;
                }
            }
        }
        return true;
    }

    @NotNull
    public final DowngradeResult f(@Nullable IPlayable iPlayable, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, z11, (Object) this, changeQuickRedirect, false, 107920);
            if (patchProxyResultProxy.isSupported) {
                return (DowngradeResult) patchProxyResultProxy.result;
            }
        }
        String str = z11 ? "short_stall" : "long_stall";
        if (!QualityDowngradeOptConfigKt.a().getEnable()) {
            HostLogger hostLogger = f156317b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("attemptDowngrade(" + str + "), skip: config disabled");
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("attemptDowngrade(" + str + "), skip: config disabled");
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            return DowngradeResult.f156295f.a();
        }
        AudioQuality audioQualityH = h(iPlayable);
        if (!f156318c.contains(audioQualityH)) {
            HostLogger hostLogger2 = f156317b;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger2.buildTag(tag2);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("attemptDowngrade(" + str + "), skip: audioQuality=" + audioQualityH + " not in manual high");
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger2.getHostName());
                    sb5.append("-> ");
                    sb5.append("attemptDowngrade(" + str + "), skip: audioQuality=" + audioQualityH + " not in manual high");
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
                }
            }
            return DowngradeResult.f156295f.a();
        }
        AtomicReference<PendingDowngrade> atomicReference = f156322g;
        if (atomicReference.get() != null) {
            HostLogger hostLogger3 = f156317b;
            String tag3 = hostLogger3.getTag();
            LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
            if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger3.ensureLoggerInited()) {
                    String strBuildTag3 = lazyLogger3.buildTag(tag3);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger3.getHostName());
                    sb6.append("-> ");
                    sb6.append("attemptDowngrade(" + str + "), skip: pending downgrade already set");
                    ALog.i(strBuildTag3, sb6.toString());
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(hostLogger3.getHostName());
                    sb7.append("-> ");
                    sb7.append("attemptDowngrade(" + str + "), skip: pending downgrade already set");
                    lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag3, sb7.toString()));
                }
            }
            return DowngradeResult.f156295f.a();
        }
        String strR = r();
        if (strR != null) {
            HostLogger hostLogger4 = f156317b;
            String tag4 = hostLogger4.getTag();
            LazyLogger lazyLogger4 = LazyLogger.INSTANCE;
            if (lazyLogger4.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger4.ensureLoggerInited()) {
                    String strBuildTag4 = lazyLogger4.buildTag(tag4);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(hostLogger4.getHostName());
                    sb8.append("-> ");
                    sb8.append("attemptDowngrade(" + str + "), skip: " + strR);
                    ALog.i(strBuildTag4, sb8.toString());
                } else {
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(hostLogger4.getHostName());
                    sb9.append("-> ");
                    sb9.append("attemptDowngrade(" + str + "), skip: " + strR);
                    lazyLogger4.addPendingLogCommand(new InfoLogCommand(tag4, sb9.toString()));
                }
            }
            return DowngradeResult.f156295f.a();
        }
        if (QualityDowngradeOptConfigKt.a().getAudioPlayInstantDowngrade()) {
            return d(iPlayable, str, audioQualityH, z11);
        }
        atomicReference.set(new PendingDowngrade(audioQualityH, z11));
        HostLogger hostLogger5 = f156317b;
        String tag5 = hostLogger5.getTag();
        LazyLogger lazyLogger5 = LazyLogger.INSTANCE;
        if (lazyLogger5.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger5.ensureLoggerInited()) {
                String strBuildTag5 = lazyLogger5.buildTag(tag5);
                StringBuilder sb10 = new StringBuilder();
                sb10.append(hostLogger5.getHostName());
                sb10.append("-> ");
                sb10.append("attemptDowngrade(" + str + "), defer to next track, fromQuality=" + audioQualityH);
                ALog.i(strBuildTag5, sb10.toString());
            } else {
                StringBuilder sb11 = new StringBuilder();
                sb11.append(hostLogger5.getHostName());
                sb11.append("-> ");
                sb11.append("attemptDowngrade(" + str + "), defer to next track, fromQuality=" + audioQualityH);
                lazyLogger5.addPendingLogCommand(new InfoLogCommand(tag5, sb11.toString()));
            }
        }
        return new DowngradeResult(true, audioQualityH, ToastResult.NOT_NEEDED, z11, true);
    }

    @NotNull
    public final DowngradeResult o(@Nullable IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) this, changeQuickRedirect, false, 107921);
            if (patchProxyResultProxy.isSupported) {
                return (DowngradeResult) patchProxyResultProxy.result;
            }
        }
        PendingDowngrade andSet = f156322g.getAndSet(null);
        if (andSet == null) {
            return DowngradeResult.f156295f.a();
        }
        AudioQuality audioQualityH = h(iPlayable);
        if (f156318c.contains(audioQualityH)) {
            HostLogger hostLogger = f156317b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("onNextTrackStart(), apply pending downgrade, fromQuality=" + andSet.getF156305a());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("onNextTrackStart(), apply pending downgrade, fromQuality=" + andSet.getF156305a());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            return d(iPlayable, "pending_applied_on_next_track", audioQualityH, andSet.getF156306b());
        }
        HostLogger hostLogger2 = f156317b;
        String tag2 = hostLogger2.getTag();
        LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
        if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger2.ensureLoggerInited()) {
                String strBuildTag2 = lazyLogger2.buildTag(tag2);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger2.getHostName());
                sb4.append("-> ");
                sb4.append("onNextTrackStart(), skip applying pending: audioQuality=" + audioQualityH + " not in manual high");
                ALog.i(strBuildTag2, sb4.toString());
            } else {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(hostLogger2.getHostName());
                sb5.append("-> ");
                sb5.append("onNextTrackStart(), skip applying pending: audioQuality=" + audioQualityH + " not in manual high");
                lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
            }
        }
        return DowngradeResult.f156295f.a();
    }

    private final DowngradeResult d(IPlayable iPlayable, String str, AudioQuality audioQuality, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) str, (Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 107922);
            if (patchProxyResultProxy.isSupported) {
                return (DowngradeResult) patchProxyResultProxy.result;
            }
        }
        f156324i = true;
        Track track = iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null;
        if (track != null) {
            AudioQualityConfig.f149372a.s(track, AudioQuality.INSTANCE.a(), true);
        } else {
            AudioQualityConfig.f149372a.o(AudioQuality.INSTANCE.a(), true);
        }
        QualityDowngradeStateData qualityDowngradeStateDataValue = QualityDowngradeStateConfigKt.a().value();
        Config.DefaultImpls.b(QualityDowngradeStateConfigKt.a(), new QualityDowngradeStateData(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis(), qualityDowngradeStateDataValue.getRecoveryTimestamps(), qualityDowngradeStateDataValue.getPermanentExit(), false, audioQuality.getLabel()), false, 2, null);
        HostLogger hostLogger = f156317b;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("applyDowngrade(" + str + "), AudioQuality: " + audioQuality + " -> AUTO");
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("applyDowngrade(" + str + "), AudioQuality: " + audioQuality + " -> AUTO");
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        PlayerControllerExtKt.runInPlayerThread(PlayerController.f153719h, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: com.luna.biz.playing.player.quality.downgrade.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QualityDowngradeManager.e((IPlayerController) obj);
            }
        });
        return new DowngradeResult(true, audioQuality, p(), z11, false, 16, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e(IPlayerController iPlayerController) {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayerController, (Object) null, changeQuickRedirect, true, 107917);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        iPlayerController.updateResolutionImmediately();
        return Unit.INSTANCE;
    }

    private final AudioQuality h(IPlayable iPlayable) {
        Track track;
        AudioQuality audioQualityS;
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) this, changeQuickRedirect, false, 107929);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        return (iPlayable == null || (track = PlayableExtKt.getTrack(iPlayable)) == null || (audioQualityS = AudioQualityConfig.f149372a.S(track)) == null) ? AudioQualityConfig.f149372a.O() : audioQualityS;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null && PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 107928).isSupported) {
            return;
        }
        if (f156324i) {
            f156324i = false;
            return;
        }
        HostLogger hostLogger = f156317b;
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
                sb2.append("onAudioQualityChanged(), newQuality=" + audioQuality);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("onAudioQualityChanged(), newQuality=" + audioQuality);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (f156322g.getAndSet(null) != null) {
            String tag2 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.i(lazyLogger.buildTag(tag2), hostLogger.getHostName() + "-> onAudioQualityChanged(), clear pending downgrade due to user change");
                } else {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, hostLogger.getHostName() + "-> onAudioQualityChanged(), clear pending downgrade due to user change"));
                }
            }
        }
        QualityDowngradeStateData qualityDowngradeStateDataValue = QualityDowngradeStateConfigKt.a().value();
        if (qualityDowngradeStateDataValue.getLastDowngradeAt() > 0 && !qualityDowngradeStateDataValue.getUserChangeReported()) {
            ITeaLogger logger = DefaultTeaLoggerKt.getLogger(EventContext.INSTANCE.getROOT());
            DowngradeUpdateQualityByUserEvent downgradeUpdateQualityByUserEvent = new DowngradeUpdateQualityByUserEvent();
            downgradeUpdateQualityByUserEvent.setPlayQuality(audioQuality.getLabel());
            logger.logEvent(downgradeUpdateQualityByUserEvent);
            Config.DefaultImpls.b(QualityDowngradeStateConfigKt.a(), new QualityDowngradeStateData(qualityDowngradeStateDataValue.getLastDowngradeAt(), qualityDowngradeStateDataValue.getRecoveryTimestamps(), qualityDowngradeStateDataValue.getPermanentExit(), true, qualityDowngradeStateDataValue.getPreDowngradeQuality()), false, 2, null);
            String tag3 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.i(lazyLogger.buildTag(tag3), hostLogger.getHostName() + "-> onAudioQualityChanged(), reported DowngradeUpdateQualityByUserEvent once");
                } else {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag3, hostLogger.getHostName() + "-> onAudioQualityChanged(), reported DowngradeUpdateQualityByUserEvent once"));
                }
            }
        }
        s(audioQuality);
        if (f156318c.contains(audioQuality)) {
            l();
        }
    }

    private final void l() {
        boolean z11;
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 107923).isSupported) {
            QualityDowngradeStateData qualityDowngradeStateDataValue = QualityDowngradeStateConfigKt.a().value();
            long lastDowngradeAt = qualityDowngradeStateDataValue.getLastDowngradeAt();
            if (lastDowngradeAt <= 0) {
                return;
            }
            List<Long> recoveryTimestamps = qualityDowngradeStateDataValue.getRecoveryTimestamps();
            if (!(recoveryTimestamps instanceof Collection) || !recoveryTimestamps.isEmpty()) {
                Iterator<T> it = recoveryTimestamps.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((Number) it.next()).longValue() >= lastDowngradeAt) {
                            z11 = true;
                            break;
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
            if (z11) {
                return;
            }
            long serverUTCMillis = ServerTimeSynchronizer.INSTANCE.getServerUTCMillis();
            long permanentExitWindowMs = serverUTCMillis - QualityDowngradeOptConfigKt.a().getPermanentExitWindowMs();
            List listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends Long>) qualityDowngradeStateDataValue.getRecoveryTimestamps(), Long.valueOf(serverUTCMillis));
            ArrayList arrayList = new ArrayList();
            for (Object obj : listPlus) {
                if (((Number) obj).longValue() >= permanentExitWindowMs) {
                    arrayList.add(obj);
                }
            }
            int permanentExitRecoveryThreshold = QualityDowngradeOptConfigKt.a().getPermanentExitRecoveryThreshold();
            boolean z12 = qualityDowngradeStateDataValue.getPermanentExit() || arrayList.size() >= permanentExitRecoveryThreshold;
            Config.DefaultImpls.b(QualityDowngradeStateConfigKt.a(), new QualityDowngradeStateData(lastDowngradeAt, arrayList, z12, qualityDowngradeStateDataValue.getUserChangeReported(), qualityDowngradeStateDataValue.getPreDowngradeQuality()), false, 2, null);
            HostLogger hostLogger = f156317b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("maybeRecordRecovery(), count=" + arrayList.size() + ", threshold=" + permanentExitRecoveryThreshold + ", permanentExit=" + z12);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("maybeRecordRecovery(), count=" + arrayList.size() + ", threshold=" + permanentExitRecoveryThreshold + ", permanentExit=" + z12);
                ALog.i(strBuildTag, sb3.toString());
            }
        }
    }

    private final String r() {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 107918);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        QualityDowngradeStateData qualityDowngradeStateDataValue = QualityDowngradeStateConfigKt.a().value();
        if (qualityDowngradeStateDataValue.getPermanentExit()) {
            return "permanent_exit";
        }
        long lastDowngradeAt = qualityDowngradeStateDataValue.getLastDowngradeAt();
        if (lastDowngradeAt <= 0 || !k(lastDowngradeAt, ServerTimeSynchronizer.INSTANCE.getServerUTCMillis())) {
            return null;
        }
        List<Long> recoveryTimestamps = qualityDowngradeStateDataValue.getRecoveryTimestamps();
        if (!(recoveryTimestamps instanceof Collection) || !recoveryTimestamps.isEmpty()) {
            Iterator<T> it = recoveryTimestamps.iterator();
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() >= lastDowngradeAt) {
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            return "recovered_today";
        }
        return null;
    }

    private final boolean k(long j11, long j12) {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(j11, j12, (Object) this, changeQuickRedirect, false, 107933);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(j12);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    private final void s(AudioQuality audioQuality) {
        Quality quality;
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 107925).isSupported) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (Intrinsics.areEqual(audioQuality, companion.d())) {
                quality = Quality.HIRES;
            } else if (Intrinsics.areEqual(audioQuality, companion.g())) {
                quality = Quality.SPATIAL;
            } else {
                quality = Intrinsics.areEqual(audioQuality, companion.e()) ? Quality.LOSSLESS : Quality.HIGHEST;
            }
            AutoMaxQualityConfig autoMaxQualityConfig = AutoMaxQualityConfig.f156293a;
            Quality qualityValue = autoMaxQualityConfig.value();
            if (qualityValue != quality) {
                Config.DefaultImpls.b(autoMaxQualityConfig, quality, false, 2, null);
                HostLogger hostLogger = f156317b;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLogger.getHostName());
                        sb2.append("-> ");
                        sb2.append("syncAutoMaxQualityWith(" + audioQuality + "), autoMaxQuality: " + qualityValue + " -> " + quality);
                        ALog.i(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(hostLogger.getHostName());
                        sb3.append("-> ");
                        sb3.append("syncAutoMaxQualityWith(" + audioQuality + "), autoMaxQuality: " + qualityValue + " -> " + quality);
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                    }
                }
            }
            HostLogger hostLogger2 = f156317b;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger2.ensureLoggerInited()) {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("syncAutoMaxQualityWith(" + audioQuality + "), current autoMaxQuality already is " + quality);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb4.toString()));
                    return;
                }
                String strBuildTag2 = lazyLogger2.buildTag(tag2);
                StringBuilder sb5 = new StringBuilder();
                sb5.append(hostLogger2.getHostName());
                sb5.append("-> ");
                sb5.append("syncAutoMaxQualityWith(" + audioQuality + "), current autoMaxQuality already is " + quality);
                ALog.i(strBuildTag2, sb5.toString());
            }
        }
    }

    private final ToastResult p() {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 107936);
            if (patchProxyResultProxy.isSupported) {
                return (ToastResult) patchProxyResultProxy.result;
            }
        }
        final String toastContent = QualityDowngradeOptConfigKt.a().getToastContent();
        if (toastContent == null || StringsKt__StringsKt.isBlank(toastContent)) {
            return ToastResult.NOT_NEEDED;
        }
        int toastCapPerSession = QualityDowngradeOptConfigKt.a().getToastCapPerSession();
        AtomicInteger atomicInteger = f156321f;
        if (atomicInteger.incrementAndGet() > toastCapPerSession) {
            atomicInteger.decrementAndGet();
            HostLogger hostLogger = f156317b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("scheduleDowngradeToast(), cap reached: " + toastCapPerSession);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("scheduleDowngradeToast(), cap reached: " + toastCapPerSession);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            return ToastResult.FREQUENCY_LIMITED;
        }
        long toastDelayShowMs = QualityDowngradeOptConfigKt.a().getToastDelayShowMs();
        HostLogger hostLogger2 = f156317b;
        String tag2 = hostLogger2.getTag();
        LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
        if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger2.ensureLoggerInited()) {
                String strBuildTag2 = lazyLogger2.buildTag(tag2);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger2.getHostName());
                sb4.append("-> ");
                sb4.append("scheduleDowngradeToast(), will show in " + toastDelayShowMs + "ms");
                ALog.i(strBuildTag2, sb4.toString());
            } else {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(hostLogger2.getHostName());
                sb5.append("-> ");
                sb5.append("scheduleDowngradeToast(), will show in " + toastDelayShowMs + "ms");
                lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
            }
        }
        f156323h.postDelayed(new Runnable() { // from class: com.luna.biz.playing.player.quality.downgrade.h
            @Override // java.lang.Runnable
            public final void run() {
                QualityDowngradeManager.q(toastContent);
            }
        }, toastDelayShowMs);
        return ToastResult.SHOWN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(String str) {
        ChangeQuickRedirect changeQuickRedirect = f156326k;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) null, changeQuickRedirect, true, 107924).isSupported) {
            ToastUtil.showToastOnWindow$default(ToastUtil.INSTANCE, str, CommonTopToastPriority.ACTIVITY, null, 4, null);
        }
    }
}
