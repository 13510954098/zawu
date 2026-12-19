package com.luna.biz.entitlement.buss.merge.ext;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.entitlement.buss.effect.anim.AudioEffectAndQualityAnimDialogFragment;
import com.luna.biz.entitlement.buss.effect.anim.AudioEffectAnimationDelegate;
import com.luna.biz.entitlement.buss.effect.anim.AudioQualityAnimationConfig;
import com.luna.biz.entitlement.buss.merge.ext.QualitySelectAnimExt;
import com.luna.biz.entitlement.callback.AudioQualitySelectAnimCallback;
import com.luna.biz.entitlement.callback.IAudioAnimationDialogCallback;
import com.luna.biz.entitlement.event.AudioQualityToastShowEvent;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelQualityScene;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.thread.BachExecutors;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.logger.command.WarningLogCommand;
import com.luna.common.tea.ContentType;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.logger.DefaultTeaLoggerKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.music.R;
import com.ss.android.agilelogger.ALog;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J>\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u001aJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001aH\u0002J\u001c\u0010\u001f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0002J$\u0010 \u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010!\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/ext/QualitySelectAnimExt;", "", "<init>", "()V", "logger", "Lcom/luna/common/logger/HostLogger;", "getLogger", "()Lcom/luna/common/logger/HostLogger;", "logger$delegate", "Lkotlin/Lazy;", "QUALITY_SPATIAL_ANIM_LOTTIE", "", "QUALITY_SPATIAL_V2_ANIM_LOTTIE", "QUALITY_HIRES_ANIM_LOTTIE", "SVIP_QUALITY_TOAST_PREFIX", "ARTIST_GUARDIAN_QUALITY_TOAST_PREFIX", "HIRES_QUALITY_DISPLAY_NAME", "openAudioQualityAnimation", "", "hostFragment", "Lcom/luna/common/arch/page/fragment/BaseFragment;", GearStrategyConsts.EV_QUALITY, "Lcom/luna/common/arch/playable/AudioQuality;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/luna/biz/entitlement/callback/AudioQualitySelectAnimCallback;", "forceShow", "", "scene", "Lcom/luna/biz/entitlement/scene/panel/EntitlementPanelQualityScene;", "isArtistGuardianQuality", "getAudioQualitySelectToast", "getAnimationJsonStr", "logToastShowEvent", "styleType", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualitySelectAnimExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualitySelectAnimExt.kt\ncom/luna/biz/entitlement/buss/merge/ext/QualitySelectAnimExt\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,147:1\n41#2:148\n42#2:167\n29#2:168\n30#2:177\n227#3:149\n212#3,17:150\n181#3,8:169\n1#4:178\n*S KotlinDebug\n*F\n+ 1 QualitySelectAnimExt.kt\ncom/luna/biz/entitlement/buss/merge/ext/QualitySelectAnimExt\n*L\n130#1:148\n130#1:167\n54#1:168\n54#1:177\n130#1:149\n130#1:150,17\n54#1:169,8\n*E\n"})
public final class QualitySelectAnimExt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final QualitySelectAnimExt f123141a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final Lazy f123142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ChangeQuickRedirect f123143c;

    private QualitySelectAnimExt() {
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 38602).isSupported;
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 38598).isSupported) {
            f123141a = new QualitySelectAnimExt();
            f123142b = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: mb.i
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QualitySelectAnimExt.h();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HostLogger f() {
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38603);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return (HostLogger) f123142b.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HostLogger h() {
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 38604);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return new HostLogger("QualitySelectAnimExt", "QualitySelectAnimExt");
    }

    public final void i(@Nullable final BaseFragment baseFragment, @NotNull final AudioQuality audioQuality, @NotNull final AudioQualitySelectAnimCallback audioQualitySelectAnimCallback, boolean z11, @Nullable final EntitlementPanelQualityScene entitlementPanelQualityScene, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{baseFragment, audioQuality, audioQualitySelectAnimCallback, new Byte(z11 ? (byte) 1 : (byte) 0), entitlementPanelQualityScene, new Byte(z12 ? (byte) 1 : (byte) 0)}, (Object) this, changeQuickRedirect, false, 38597).isSupported) {
            final String strE = e(audioQuality, z12);
            final String strD = d(audioQuality, z11);
            BachExecutors.INSTANCE.getMainThreadExecutor().execute(new Runnable() { // from class: mb.j
                @Override // java.lang.Runnable
                public final void run() {
                    QualitySelectAnimExt.k(strD, strE, baseFragment, audioQuality, entitlementPanelQualityScene, audioQualitySelectAnimCallback);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(String str, String str2, BaseFragment baseFragment, final AudioQuality audioQuality, final EntitlementPanelQualityScene entitlementPanelQualityScene, final AudioQualitySelectAnimCallback audioQualitySelectAnimCallback) {
        String value;
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) baseFragment, (Object) audioQuality, (Object) entitlementPanelQualityScene, (Object) audioQualitySelectAnimCallback, (Object) null, changeQuickRedirect, true, 38605).isSupported) {
            if (!(str == null || str.length() == 0)) {
                if (baseFragment == null) {
                    audioQualitySelectAnimCallback.dismiss();
                    return;
                }
                AudioEffectAndQualityAnimDialogFragment.Companion companion = AudioEffectAndQualityAnimDialogFragment.f122992c;
                if (entitlementPanelQualityScene == null || (value = entitlementPanelQualityScene.getValue()) == null) {
                    value = "";
                }
                companion.a(baseFragment, new AudioEffectAndQualityAnimDialogFragment.EnterParams(value, str, audioQuality.getLabel(), ContentType.CONST_MUSIC_QUALITY_TURN_ON_POP), null, new IAudioAnimationDialogCallback(audioQuality, entitlementPanelQualityScene) { // from class: com.luna.biz.entitlement.buss.merge.ext.QualitySelectAnimExt$openAudioQualityAnimation$1$3$1

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public static ChangeQuickRedirect f123144d;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ AudioQuality f123146b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ EntitlementPanelQualityScene f123147c;

                    {
                        this.f123146b = audioQuality;
                        this.f123147c = entitlementPanelQualityScene;
                        ChangeQuickRedirect changeQuickRedirect2 = f123144d;
                        if (changeQuickRedirect2 != null) {
                            boolean z11 = PatchProxy.proxy((Object) this.f123145a, (Object) audioQuality, (Object) entitlementPanelQualityScene, (Object) this, changeQuickRedirect2, false, 38594).isSupported;
                        }
                    }

                    @Override // com.luna.biz.entitlement.callback.IAudioAnimationDialogCallback
                    public void b() {
                        ChangeQuickRedirect changeQuickRedirect2 = f123144d;
                        if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 38595).isSupported) {
                            HostLogger hostLoggerF = QualitySelectAnimExt.f123141a.f();
                            AudioQuality audioQuality2 = this.f123146b;
                            String tag = hostLoggerF.getTag();
                            LazyLogger lazyLogger = LazyLogger.INSTANCE;
                            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                                if (lazyLogger.ensureLoggerInited()) {
                                    String strBuildTag = lazyLogger.buildTag(tag);
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append(hostLoggerF.getHostName());
                                    sb2.append("-> ");
                                    sb2.append("openAudioQualityAnimation(), dismiss anim page, quality is " + audioQuality2.getLabel());
                                    ALog.i(strBuildTag, sb2.toString());
                                } else {
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(hostLoggerF.getHostName());
                                    sb3.append("-> ");
                                    sb3.append("openAudioQualityAnimation(), dismiss anim page, quality is " + audioQuality2.getLabel());
                                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                                }
                            }
                            this.f123145a.dismiss();
                        }
                    }

                    @Override // com.luna.biz.entitlement.callback.IAudioAnimationDialogCallback
                    public void a() {
                        ChangeQuickRedirect changeQuickRedirect2 = f123144d;
                        if ((changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 38596).isSupported) && this.f123147c != EntitlementPanelQualityScene.SwitcherSpatial) {
                            AudioQualityAnimationConfig.f123029d.K();
                        }
                    }
                });
                return;
            }
            QualitySelectAnimExt qualitySelectAnimExt = f123141a;
            HostLogger hostLoggerF = qualitySelectAnimExt.f();
            String tag = hostLoggerF.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLoggerF.getHostName());
                    sb2.append("-> ");
                    sb2.append("openAudioQualityAnimation(), lottie is null, quality is " + audioQuality.getLabel());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLoggerF.getHostName());
                    sb3.append("-> ");
                    sb3.append("openAudioQualityAnimation(), lottie is null, quality is " + audioQuality.getLabel());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            if (str2 != null) {
                ToastUtil.showToastOnWindow$default(ToastUtil.INSTANCE, str2, null, null, 6, null);
            }
            qualitySelectAnimExt.g(baseFragment, audioQuality.getLabel(), entitlementPanelQualityScene);
            audioQualitySelectAnimCallback.dismiss();
        }
    }

    private final String e(AudioQuality audioQuality, boolean z11) {
        String strM;
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 38600);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.g())) {
            strM = SpatialQualityConfig.f177253a.M();
        } else {
            strM = Intrinsics.areEqual(audioQuality, companion.d()) ? "录音室" : null;
        }
        if (strM == null) {
            return null;
        }
        return String.format(ResourceExtKt.getString(R.string.__res_0x7f130393), Arrays.copyOf(new Object[]{z11 ? "专属" : "SVIP专属", strM}, 2));
    }

    private final String d(AudioQuality audioQuality, boolean z11) {
        String str;
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 38599);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (AudioQualityAnimationConfig.f123029d.I() && !z11) {
            return null;
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.g())) {
            str = SpatialQualityConfig.f177253a.G() ? "spatial_quality_upgrade" : "spatial_quality";
        } else {
            if (!Intrinsics.areEqual(audioQuality, companion.d())) {
                return null;
            }
            str = "hi_res_quality";
        }
        AudioEffectAnimationDelegate.Companion companion2 = AudioEffectAnimationDelegate.f123007k;
        String strC = AudioEffectAnimationDelegate.Companion.c(companion2, str, null, 2, null);
        if (strC != null || !Intrinsics.areEqual(str, "spatial_quality_upgrade")) {
            return strC;
        }
        HostLogger hostLoggerF = f();
        String tag = hostLoggerF.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        String strBuildTag = lazyLogger.buildTag(tag);
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.WARN) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new WarningLogCommand(strBuildTag, null, hostLoggerF.getHostName() + "-> getAnimationJsonStr(), spatial v2 lottie is missing, fallback to v1"));
            } else {
                ALog.w(lazyLogger.buildTag(strBuildTag), hostLoggerF.getHostName() + "-> getAnimationJsonStr(), spatial v2 lottie is missing, fallback to v1");
            }
        }
        return AudioEffectAnimationDelegate.Companion.c(companion2, "spatial_quality", null, 2, null);
    }

    private final void g(BaseFragment baseFragment, String str, EntitlementPanelQualityScene entitlementPanelQualityScene) {
        String value;
        EventContext mEventContext;
        ChangeQuickRedirect changeQuickRedirect = f123143c;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseFragment, (Object) str, (Object) entitlementPanelQualityScene, (Object) this, changeQuickRedirect, false, 38601).isSupported) {
            AudioQualityToastShowEvent audioQualityToastShowEvent = new AudioQualityToastShowEvent();
            audioQualityToastShowEvent.setStyleType(str);
            if (entitlementPanelQualityScene == null || (value = entitlementPanelQualityScene.getValue()) == null) {
                value = "";
            }
            audioQualityToastShowEvent.setFromAction(value);
            if (baseFragment == null || (mEventContext = baseFragment.getF114350a()) == null) {
                return;
            }
            DefaultTeaLoggerKt.logEvent(mEventContext, audioQualityToastShowEvent);
        }
    }
}
