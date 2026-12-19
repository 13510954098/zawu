package com.luna.biz.commercial.popup.normal;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.coremedia.iso.boxes.FreeBox;
import com.luna.biz.ad.stimulate.ICommercialDialogViewHost;
import com.luna.biz.commercial.datareport.CommercialEntryType;
import com.luna.biz.commercial.lifecycleplugin.CurrentPlayableMemStore;
import com.luna.biz.commercial.popup.CommercialDialogParams;
import com.luna.biz.commercial.popup.CommercialPopup;
import com.luna.biz.commercial.popup.CommonCommercialPopup;
import com.luna.biz.commercial.popup.PopupCondition;
import com.luna.biz.commercial.popup.PopupContext;
import com.luna.biz.commercial.popup.PopupStore;
import com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup;
import com.luna.biz.commercial.popup.condition.EmptyCondition;
import com.luna.biz.commercial.popup.condition.LoginPopupCondition;
import com.luna.biz.commercial.popup.condition.PopupShowingCondition;
import com.luna.biz.commercial.popup.condition.UpsellCounterPopupCondition;
import com.luna.biz.commercial.popup.condition.UpsellEmptyPopupCondition;
import com.luna.biz.commercial.popup.condition.UpsellNotNullPopupCondition;
import com.luna.biz.commercial.popup.ext.CommercialPopupKt;
import com.luna.biz.commercial.popup.normal.SwitcherAudioEffectQualityPopup;
import com.luna.biz.commercial.popup.runtimeinfo.CommercialPopupRuntimeInfo;
import com.luna.biz.entitlement.IEntitlementService;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.entity.BenefitActivityScene;
import com.luna.biz.entitlement.entity.SwitcherConfig;
import com.luna.biz.entitlement.spi.AudioActivityTrialStatus;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.ICommerceLibraParamsCenter;
import com.luna.biz.entitlement.spi.IUpsellCenter;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.net.entity.commerce.NetUpsellInfo;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.TrackPlayable;
import com.luna.common.arch.user_plugin.UserLifecyclePluginStore;
import com.luna.common.arch.util.json.JSONUtilKt;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.effect.EffectConfigData;
import com.luna.common.player.effect.EffectLoadContext;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.PlaySessionState;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.FromAction;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0003\u0018\u0019\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0013\u001a\u00020\u00148TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001b"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup;", "Lcom/luna/biz/commercial/popup/coldstart/BaseCommercialPopup;", "popupContext", "Lcom/luna/biz/commercial/popup/PopupContext;", "<init>", "(Lcom/luna/biz/commercial/popup/PopupContext;)V", "logger", "Lcom/luna/common/logger/HostLogger;", "popup", "Lcom/luna/biz/commercial/popup/CommercialPopup;", "getPopup", "()Lcom/luna/biz/commercial/popup/CommercialPopup;", "popup$delegate", "Lkotlin/Lazy;", "buildPopup", "maybePreloadAudioEffect", "", "isAudioEffectPopup", "", "rewardDialogViewHost", "Lcom/luna/biz/ad/stimulate/ICommercialDialogViewHost;", "getRewardDialogViewHost", "()Lcom/luna/biz/ad/stimulate/ICommercialDialogViewHost;", "rewardDialogViewHost$delegate", "Companion", "ActivityValidCheckCondition", "SettingsValidCheckCondition", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSwitcherAudioEffectQualityPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitcherAudioEffectQualityPopup.kt\ncom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,281:1\n29#2:282\n30#2:291\n29#2:292\n30#2:301\n29#2:302\n30#2:311\n29#2:312\n30#2:321\n29#2:322\n30#2:331\n29#2:332\n30#2:341\n29#2:342\n30#2:351\n29#2:352\n30#2:361\n181#3,8:283\n181#3,8:293\n181#3,8:303\n181#3,8:313\n181#3,8:323\n181#3,8:333\n181#3,8:343\n181#3,8:353\n*S KotlinDebug\n*F\n+ 1 SwitcherAudioEffectQualityPopup.kt\ncom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup\n*L\n72#1:282\n72#1:291\n82#1:292\n82#1:301\n87#1:302\n87#1:311\n89#1:312\n89#1:321\n172#1:322\n172#1:331\n177#1:332\n177#1:341\n159#1:342\n159#1:351\n164#1:352\n164#1:361\n72#1:283,8\n82#1:293,8\n87#1:303,8\n89#1:313,8\n172#1:323,8\n177#1:333,8\n159#1:343,8\n164#1:353,8\n*E\n"})
public final class SwitcherAudioEffectQualityPopup extends BaseCommercialPopup {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    public static final Companion f121392q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static ChangeQuickRedirect f121393r;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final HostLogger f121394n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final Lazy f121395o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f121396p;

    static {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 34477).isSupported) {
            f121392q = new Companion(defaultConstructorMarker);
        }
    }

    public SwitcherAudioEffectQualityPopup(@NotNull PopupContext popupContext) {
        super(popupContext, null, 2, null);
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) popupContext, (Object) this, changeQuickRedirect, false, 34471).isSupported) {
            this.f121394n = new HostLogger("luna_switcher_benefit", "SwitcherAudioEffectQualityPopup");
            this.f121395o = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: ba.u2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SwitcherAudioEffectQualityPopup.i0(this.f7372a);
                }
            });
            this.f121396p = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: ba.v2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SwitcherAudioEffectQualityPopup.j0(this.f7377a);
                }
            });
        }
    }

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup$Companion;", "", "<init>", "()V", "POPUP_TYPE_ARRIVAL", "", "POPUP_TYPE_FREE", "POPUP_TYPE_PREVIEW", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static ChangeQuickRedirect f121401a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f121401a;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 34467).isSupported;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommercialPopup i0(SwitcherAudioEffectQualityPopup switcherAudioEffectQualityPopup) {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) switcherAudioEffectQualityPopup, (Object) null, changeQuickRedirect, true, 34475);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        return switcherAudioEffectQualityPopup.e0();
    }

    @Override // com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup
    @NotNull
    public CommercialPopup D() {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34479);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        return (CommercialPopup) this.f121395o.getValue();
    }

    private final CommercialPopup e0() {
        JSONObject jSONObject;
        EventContext f114350a;
        PopupCondition playableHasSpatialCondition;
        Track track;
        PopupCondition emptyCondition;
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34470);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = this.f121394n;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        LazyLogger.LogLevel mLogLevel = lazyLogger.getMLogLevel();
        LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
        if (mLogLevel.compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> buildPopup");
            } else {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> buildPopup"));
            }
        }
        IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
        NetUpsellInfo netUpsellInfoF = iUpsellCenterL != null ? iUpsellCenterL.f(NetUpsellInfo.KEY_SWITCHER_AUDIO_EFFECT_QUALITY_POPUP, null) : null;
        String strN = netUpsellInfoF != null ? CommercialPopupKt.n(netUpsellInfoF, "sub_type") : null;
        HostLogger hostLogger2 = this.f121394n;
        String tag2 = hostLogger2.getTag();
        if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger2.getHostName());
                sb2.append("-> ");
                sb2.append("buildPopup, popupSubType: " + strN);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger2.getHostName());
                sb3.append("-> ");
                sb3.append("buildPopup, popupSubType: " + strN);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb3.toString()));
            }
        }
        CommercialDialogParams f120129o = getF120252a().getF120129o();
        SwitcherConfig f119970s = f120129o != null ? f120129o.getF119970s() : null;
        HostLogger hostLogger3 = this.f121394n;
        String tag3 = hostLogger3.getTag();
        if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag2 = lazyLogger.buildTag(tag3);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger3.getHostName());
                sb4.append("-> ");
                sb4.append("buildPopup, switcherConfig: " + f119970s);
                ALog.i(strBuildTag2, sb4.toString());
            } else {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(hostLogger3.getHostName());
                sb5.append("-> ");
                sb5.append("buildPopup, switcherConfig: " + f119970s);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag3, sb5.toString()));
            }
        }
        HostLogger hostLogger4 = this.f121394n;
        String tag4 = hostLogger4.getTag();
        if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag3 = lazyLogger.buildTag(tag4);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(hostLogger4.getHostName());
                sb6.append("-> ");
                sb6.append("buildPopup, playable: " + getF120252a().getF120119e());
                ALog.i(strBuildTag3, sb6.toString());
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(hostLogger4.getHostName());
                sb7.append("-> ");
                sb7.append("buildPopup, playable: " + getF120252a().getF120119e());
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag4, sb7.toString()));
            }
        }
        final boolean zAreEqual = Intrinsics.areEqual(f119970s != null ? f119970s.getBenefitType() : null, "audio_effect");
        String benefitKey = f119970s != null ? f119970s.getBenefitKey() : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        if (f119970s == null || (jSONObject = JSONUtilKt.toJSONObject(f119970s)) == null) {
            jSONObject = new JSONObject();
        }
        linkedHashMap2.put("switcher_config", jSONObject);
        CommercialPopupRuntimeInfo.f121502a.c(linkedHashMap, NetUpsellInfo.KEY_SWITCHER_AUDIO_EFFECT_QUALITY_POPUP, netUpsellInfoF, linkedHashMap2);
        CommercialDialogParams f120129o2 = getF120252a().getF120129o();
        if (f120129o2 == null || (f114350a = f120129o2.getF119954c()) == null) {
            BaseFragment f120116b = getF120252a().getF120116b();
            f114350a = f120116b != null ? f120116b.getF113881a() : null;
            if (f114350a == null) {
                f114350a = EventContext.INSTANCE.create();
            }
        }
        EventContext eventContextClone$default = EventContext.clone$default(f114350a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
        if (zAreEqual) {
            if (benefitKey != null) {
                eventContextClone$default.update("music_effect_type", benefitKey);
                if (Intrinsics.areEqual("intelligent", benefitKey)) {
                    eventContextClone$default.update("from_action", FromAction.INSTANCE.l0().getValue());
                }
            }
        } else if (benefitKey != null) {
            eventContextClone$default.update("music_quality_type", benefitKey);
            if (Intrinsics.areEqual(Quality.SPATIAL.getServerKey(), benefitKey)) {
                eventContextClone$default.update("from_action", FromAction.INSTANCE.m0().getValue());
            }
        }
        eventContextClone$default.update("entry_type", CommercialEntryType.VIP_ENTRY.getType());
        CommonCommercialPopup.Builder builder = new CommonCommercialPopup.Builder(NetUpsellInfo.KEY_SWITCHER_AUDIO_EFFECT_QUALITY_POPUP);
        PopupCondition[] popupConditionArr = new PopupCondition[8];
        popupConditionArr[0] = new LoginPopupCondition(null, 1, null);
        popupConditionArr[1] = new PopupShowingCondition(null, 1, null);
        popupConditionArr[2] = new UpsellEmptyPopupCondition(NetUpsellInfo.KEY_SWITCHER_AUDIO_EFFECT_QUALITY_POPUP);
        popupConditionArr[3] = new UpsellNotNullPopupCondition(NetUpsellInfo.KEY_SWITCHER_AUDIO_EFFECT_QUALITY_POPUP, false, netUpsellInfoF);
        popupConditionArr[4] = new SettingsValidCheckCondition(f119970s, getF120252a().getF120119e());
        popupConditionArr[5] = new UpsellCounterPopupCondition(NetUpsellInfo.KEY_SWITCHER_AUDIO_EFFECT_QUALITY_POPUP, netUpsellInfoF);
        if (zAreEqual) {
            playableHasSpatialCondition = new QualityCommonTrialPopup.PlayableHasTargetEffectCondition(benefitKey, getF120252a().getF120119e());
        } else {
            IPlayable f120119e = getF120252a().getF120119e();
            TrackPlayable trackPlayable = f120119e instanceof TrackPlayable ? (TrackPlayable) f120119e : null;
            playableHasSpatialCondition = new QualityCommonTrialPopup.PlayableHasSpatialCondition(benefitKey, (trackPlayable == null || (track = trackPlayable.getTrack()) == null) ? null : track.getBitRates());
        }
        popupConditionArr[6] = playableHasSpatialCondition;
        if (Intrinsics.areEqual(strN, FreeBox.TYPE)) {
            emptyCondition = new ActivityValidCheckCondition(f119970s != null ? f119970s.getActivityKey() : null, zAreEqual, BenefitActivityScene.SWITCHER);
        } else {
            emptyCondition = new EmptyCondition();
        }
        popupConditionArr[7] = emptyCondition;
        return builder.k(CollectionsKt__CollectionsKt.listOf((Object[]) popupConditionArr)).m(getF120252a().getF120119e()).i(linkedHashMap).q(netUpsellInfoF).c(eventContextClone$default).n(new Function0() { // from class: ba.w2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SwitcherAudioEffectQualityPopup.g0(this.f7382a, zAreEqual);
            }
        }).b(new Function0() { // from class: ba.x2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SwitcherAudioEffectQualityPopup.f0(this.f7387a);
            }
        }).g(netUpsellInfoF != null ? CommercialPopupKt.m(netUpsellInfoF) : null).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(SwitcherAudioEffectQualityPopup switcherAudioEffectQualityPopup, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) switcherAudioEffectQualityPopup, z11, (Object) null, changeQuickRedirect, true, 34476);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = switcherAudioEffectQualityPopup.f121394n;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> showCallback"));
            } else {
                ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> showCallback");
            }
        }
        switcherAudioEffectQualityPopup.h0(z11);
        PopupStore.f120137a.o(switcherAudioEffectQualityPopup.getF120252a().getF120119e());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(SwitcherAudioEffectQualityPopup switcherAudioEffectQualityPopup) {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) switcherAudioEffectQualityPopup, (Object) null, changeQuickRedirect, true, 34478);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = switcherAudioEffectQualityPopup.f121394n;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> dismissCallback"));
            } else {
                ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> dismissCallback");
            }
        }
        return Unit.INSTANCE;
    }

    private final void h0(boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) this, changeQuickRedirect, false, 34473).isSupported) {
            if (!z11) {
                HostLogger hostLogger = this.f121394n;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (!lazyLogger.ensureLoggerInited()) {
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> maybePreloadAudioEffect(), not audio effect popup"));
                        return;
                    }
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> maybePreloadAudioEffect(), not audio effect popup");
                    return;
                }
                return;
            }
            IPlayable f120119e = getF120252a().getF120119e();
            if (f120119e == null) {
                HostLogger hostLogger2 = this.f121394n;
                String tag2 = hostLogger2.getTag();
                LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
                if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (!lazyLogger2.ensureLoggerInited()) {
                        lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, hostLogger2.getHostName() + "-> maybePreloadAudioEffect(), playable is null"));
                        return;
                    }
                    ALog.i(lazyLogger2.buildTag(tag2), hostLogger2.getHostName() + "-> maybePreloadAudioEffect(), playable is null");
                    return;
                }
                return;
            }
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (playingService != null) {
                playingService.preloadAudioEffect(f120119e, new EffectLoadContext("preload", "QualityCommonTrialPopup"));
            }
        }
    }

    @Override // com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup
    @NotNull
    /* JADX INFO: renamed from: G */
    public ICommercialDialogViewHost getF120256e() {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34472);
            if (patchProxyResultProxy.isSupported) {
                return (ICommercialDialogViewHost) patchProxyResultProxy.result;
            }
        }
        return (ICommercialDialogViewHost) this.f121396p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ICommercialDialogViewHost j0(SwitcherAudioEffectQualityPopup switcherAudioEffectQualityPopup) {
        ChangeQuickRedirect changeQuickRedirect = f121393r;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) switcherAudioEffectQualityPopup, (Object) null, changeQuickRedirect, true, 34474);
            if (patchProxyResultProxy.isSupported) {
                return (ICommercialDialogViewHost) patchProxyResultProxy.result;
            }
        }
        ICommercialDialogViewHost f120118d = switcherAudioEffectQualityPopup.getF120252a().getF120118d();
        return f120118d == null ? super.getF120256e() : f120118d;
    }

    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0003H\u0016J\b\u0010\u000b\u001a\u00020\u0005H\u0016J\b\u0010\f\u001a\u00020\u0005H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup$ActivityValidCheckCondition;", "Lcom/luna/biz/commercial/popup/PopupCondition;", "activityKey", "", "isAudioEffectAct", "", "scene", "Lcom/luna/biz/entitlement/entity/BenefitActivityScene;", "<init>", "(Ljava/lang/String;ZLcom/luna/biz/entitlement/entity/BenefitActivityScene;)V", "description", "isAllow", "isReport", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSwitcherAudioEffectQualityPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitcherAudioEffectQualityPopup.kt\ncom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup$ActivityValidCheckCondition\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,281:1\n29#2:282\n30#2:291\n29#2:292\n30#2:301\n29#2:302\n30#2:311\n29#2:312\n30#2:321\n181#3,8:283\n181#3,8:293\n181#3,8:303\n181#3,8:313\n*S KotlinDebug\n*F\n+ 1 SwitcherAudioEffectQualityPopup.kt\ncom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup$ActivityValidCheckCondition\n*L\n211#1:282\n211#1:291\n212#1:292\n212#1:301\n218#1:302\n218#1:311\n219#1:312\n219#1:321\n211#1:283,8\n212#1:293,8\n218#1:303,8\n219#1:313,8\n*E\n"})
    public static final class ActivityValidCheckCondition extends PopupCondition {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static ChangeQuickRedirect f121397d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f121398a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f121399b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final BenefitActivityScene f121400c;

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isReport() {
            return true;
        }

        public ActivityValidCheckCondition(@Nullable String str, boolean z11, @NotNull BenefitActivityScene benefitActivityScene) {
            ChangeQuickRedirect changeQuickRedirect = f121397d;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, z11, (Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 34466).isSupported) {
                this.f121398a = str;
                this.f121399b = z11;
                this.f121400c = benefitActivityScene;
            }
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        @NotNull
        public String description() {
            ChangeQuickRedirect changeQuickRedirect = f121397d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34464);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "activity key(" + this.f121398a + ") not allow show";
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isAllow() {
            ChangeQuickRedirect changeQuickRedirect = f121397d;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34465);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            String str = this.f121398a;
            if (str == null || str.length() == 0) {
                return false;
            }
            if (this.f121399b) {
                IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
                AudioEffectTrial audioEffectTrialG = iAudioTrailCenterB != null ? iAudioTrailCenterB.g(this.f121400c) : null;
                HostLogger logger = getLogger();
                String tag = logger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                LazyLogger.LogLevel mLogLevel = lazyLogger.getMLogLevel();
                LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
                if (mLogLevel.compareTo(logLevel) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(logger.getHostName());
                        sb2.append("-> ");
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("params key is ");
                        sb3.append(this.f121398a);
                        sb3.append(", commerce key is ");
                        sb3.append(audioEffectTrialG != null ? audioEffectTrialG.getF124525h() : null);
                        sb2.append(sb3.toString());
                        ALog.i(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(logger.getHostName());
                        sb4.append("-> ");
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("params key is ");
                        sb5.append(this.f121398a);
                        sb5.append(", commerce key is ");
                        sb5.append(audioEffectTrialG != null ? audioEffectTrialG.getF124525h() : null);
                        sb4.append(sb5.toString());
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
                    }
                }
                HostLogger logger2 = getLogger();
                String tag2 = logger2.getTag();
                if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag2 = lazyLogger.buildTag(tag2);
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(logger2.getHostName());
                        sb6.append("-> ");
                        sb6.append("status = " + audioEffectTrialG);
                        ALog.i(strBuildTag2, sb6.toString());
                    } else {
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append(logger2.getHostName());
                        sb7.append("-> ");
                        sb7.append("status = " + audioEffectTrialG);
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb7.toString()));
                    }
                }
                return Intrinsics.areEqual(audioEffectTrialG != null ? audioEffectTrialG.getF124525h() : null, this.f121398a) && audioEffectTrialG.getF124519b() == AudioActivityTrialStatus.AVAILABLE;
            }
            IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
            AudioQualityTrial audioQualityTrialQ = iAudioTrailCenterB2 != null ? iAudioTrailCenterB2.q(this.f121400c) : null;
            HostLogger logger3 = getLogger();
            String tag3 = logger3.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            LazyLogger.LogLevel mLogLevel2 = lazyLogger2.getMLogLevel();
            LazyLogger.LogLevel logLevel2 = LazyLogger.LogLevel.INFO;
            if (mLogLevel2.compareTo(logLevel2) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag3 = lazyLogger2.buildTag(tag3);
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(logger3.getHostName());
                    sb8.append("-> ");
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append("params key is ");
                    sb9.append(this.f121398a);
                    sb9.append(", commerce key is ");
                    sb9.append(audioQualityTrialQ != null ? audioQualityTrialQ.getF124536i() : null);
                    sb9.append('}');
                    sb8.append(sb9.toString());
                    ALog.i(strBuildTag3, sb8.toString());
                } else {
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(logger3.getHostName());
                    sb10.append("-> ");
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append("params key is ");
                    sb11.append(this.f121398a);
                    sb11.append(", commerce key is ");
                    sb11.append(audioQualityTrialQ != null ? audioQualityTrialQ.getF124536i() : null);
                    sb11.append('}');
                    sb10.append(sb11.toString());
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag3, sb10.toString()));
                }
            }
            HostLogger logger4 = getLogger();
            String tag4 = logger4.getTag();
            if (lazyLogger2.getMLogLevel().compareTo(logLevel2) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag4 = lazyLogger2.buildTag(tag4);
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(logger4.getHostName());
                    sb12.append("-> ");
                    sb12.append("status = " + audioQualityTrialQ);
                    ALog.i(strBuildTag4, sb12.toString());
                } else {
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append(logger4.getHostName());
                    sb13.append("-> ");
                    sb13.append("status = " + audioQualityTrialQ);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag4, sb13.toString()));
                }
            }
            return Intrinsics.areEqual(audioQualityTrialQ != null ? audioQualityTrialQ.getF124536i() : null, this.f121398a) && audioQualityTrialQ.getF124529b() == AudioActivityTrialStatus.AVAILABLE;
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup$SettingsValidCheckCondition;", "Lcom/luna/biz/commercial/popup/PopupCondition;", "switcherConfig", "Lcom/luna/biz/entitlement/entity/SwitcherConfig;", BaseAd.TYPE_PLAYABLE, "Lcom/luna/common/player/queue/api/IPlayable;", "<init>", "(Lcom/luna/biz/entitlement/entity/SwitcherConfig;Lcom/luna/common/player/queue/api/IPlayable;)V", "description", "", "isAllow", "", "isReport", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSwitcherAudioEffectQualityPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SwitcherAudioEffectQualityPopup.kt\ncom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup$SettingsValidCheckCondition\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 UserPluginExt.kt\ncom/luna/common/arch/user_plugin/UserPluginExtKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,281:1\n29#2:282\n30#2:291\n29#2:292\n30#2:301\n29#2:302\n30#2:311\n29#2:312\n30#2:321\n29#2:324\n30#2:333\n29#2:334\n30#2:343\n29#2:344\n30#2:353\n181#3,8:283\n181#3,8:293\n181#3,8:303\n181#3,8:313\n181#3,8:325\n181#3,8:335\n181#3,8:345\n17#4:322\n1#5:323\n*S KotlinDebug\n*F\n+ 1 SwitcherAudioEffectQualityPopup.kt\ncom/luna/biz/commercial/popup/normal/SwitcherAudioEffectQualityPopup$SettingsValidCheckCondition\n*L\n245#1:282\n245#1:291\n249#1:292\n249#1:301\n251#1:302\n251#1:311\n256#1:312\n256#1:321\n266#1:324\n266#1:333\n268#1:334\n268#1:343\n272#1:344\n272#1:353\n245#1:283,8\n249#1:293,8\n251#1:303,8\n256#1:313,8\n266#1:325,8\n268#1:335,8\n272#1:345,8\n260#1:322\n*E\n"})
    public static final class SettingsValidCheckCondition extends PopupCondition {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static ChangeQuickRedirect f121402c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final SwitcherConfig f121403a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final IPlayable f121404b;

        @Override // com.luna.biz.commercial.popup.PopupCondition
        @NotNull
        public String description() {
            return "switcher audio effect/quality settings condition";
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isReport() {
            return true;
        }

        public SettingsValidCheckCondition(@Nullable SwitcherConfig switcherConfig, @Nullable IPlayable iPlayable) {
            ChangeQuickRedirect changeQuickRedirect = f121402c;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) switcherConfig, (Object) iPlayable, (Object) this, changeQuickRedirect, false, 34469).isSupported) {
                this.f121403a = switcherConfig;
                this.f121404b = iPlayable;
            }
        }

        /* JADX WARN: Code duplicated, block: B:87:0x025a A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:88:0x025c  */
        /* JADX WARN: Code duplicated, block: B:89:0x0261  */
        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isAllow() {
            Track track;
            IPlayable iPlayableP;
            AudioQuality storedAudioQuality;
            PlaySessionState playSessionSate;
            Quality f185890b;
            EffectConfigData userSelectAudioEffect;
            ICommerceLibraParamsCenter iCommerceLibraParamsCenterW;
            ChangeQuickRedirect changeQuickRedirect = f121402c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34468);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            SwitcherConfig switcherConfig = this.f121403a;
            String f184841a = null;
            if (Intrinsics.areEqual(switcherConfig != null ? switcherConfig.getBenefitType() : null, "audio_effect")) {
                IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
                if (!BooleanExtKt.isTrue((iEntitlementServiceA == null || (iCommerceLibraParamsCenterW = iEntitlementServiceA.w()) == null) ? null : Boolean.valueOf(iCommerceLibraParamsCenterW.a()))) {
                    HostLogger logger = getLogger();
                    String tag = logger.getTag();
                    LazyLogger lazyLogger = LazyLogger.INSTANCE;
                    if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                        if (lazyLogger.ensureLoggerInited()) {
                            ALog.i(lazyLogger.buildTag(tag), logger.getHostName() + "-> SettingsValidCheckCondition, needShowEffectActivityAnchor is false");
                        } else {
                            lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, logger.getHostName() + "-> SettingsValidCheckCondition, needShowEffectActivityAnchor is false"));
                        }
                    }
                    return false;
                }
                IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                if (playingService != null && (userSelectAudioEffect = playingService.getUserSelectAudioEffect()) != null) {
                    f184841a = userSelectAudioEffect.getF184841a();
                }
                HostLogger logger2 = getLogger();
                String tag2 = logger2.getTag();
                LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
                LazyLogger.LogLevel mLogLevel = lazyLogger2.getMLogLevel();
                LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
                if (mLogLevel.compareTo(logLevel) <= 0) {
                    if (lazyLogger2.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger2.buildTag(tag2);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(logger2.getHostName());
                        sb2.append("-> ");
                        sb2.append("SettingsValidCheckCondition, audio effect type is " + f184841a + ", target is " + this.f121403a.getBenefitKey());
                        ALog.i(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(logger2.getHostName());
                        sb3.append("-> ");
                        sb3.append("SettingsValidCheckCondition, audio effect type is " + f184841a + ", target is " + this.f121403a.getBenefitKey());
                        lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb3.toString()));
                    }
                }
                if (!(f184841a == null || f184841a.length() == 0) && Intrinsics.areEqual(f184841a, this.f121403a.getBenefitKey())) {
                    HostLogger logger3 = getLogger();
                    String tag3 = logger3.getTag();
                    if (lazyLogger2.getMLogLevel().compareTo(logLevel) <= 0) {
                        if (lazyLogger2.ensureLoggerInited()) {
                            ALog.i(lazyLogger2.buildTag(tag3), logger3.getHostName() + "-> SettingsValidCheckCondition, audio effect type is same as target effect");
                        } else {
                            lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag3, logger3.getHostName() + "-> SettingsValidCheckCondition, audio effect type is same as target effect"));
                        }
                    }
                    return false;
                }
            } else {
                SwitcherConfig switcherConfig2 = this.f121403a;
                if (Intrinsics.areEqual(switcherConfig2 != null ? switcherConfig2.getBenefitType() : null, GearStrategyConsts.EV_QUALITY)) {
                    if (!SpatialQualityConfig.f177253a.F()) {
                        HostLogger logger4 = getLogger();
                        String tag4 = logger4.getTag();
                        LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
                        if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                            if (lazyLogger3.ensureLoggerInited()) {
                                ALog.i(lazyLogger3.buildTag(tag4), logger4.getHostName() + "-> SettingsValidCheckCondition, spatial quality is not enabled");
                            } else {
                                lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag4, logger4.getHostName() + "-> SettingsValidCheckCondition, spatial quality is not enabled"));
                            }
                        }
                        return false;
                    }
                    IPlayable iPlayable = this.f121404b;
                    if (iPlayable == null || (track = PlayableExtKt.getTrack(iPlayable)) == null) {
                        CurrentPlayableMemStore currentPlayableMemStore = (CurrentPlayableMemStore) UserLifecyclePluginStore.INSTANCE.getPlugin(CurrentPlayableMemStore.class);
                        track = (currentPlayableMemStore == null || (iPlayableP = currentPlayableMemStore.P()) == null) ? null : PlayableExtKt.getTrack(iPlayableP);
                    }
                    IPlayingService playingService2 = IPlayingServiceKt.getPlayingService();
                    if (track != null) {
                        storedAudioQuality = playingService2 != null ? playingService2.getSelectAudioQuality(track) : null;
                        if (storedAudioQuality == null) {
                            if (playingService2 != null) {
                                storedAudioQuality = playingService2.getStoredAudioQuality();
                            } else {
                                storedAudioQuality = null;
                            }
                        }
                    } else if (playingService2 != null) {
                        storedAudioQuality = playingService2.getStoredAudioQuality();
                    } else {
                        storedAudioQuality = null;
                    }
                    IPlayable iPlayable2 = this.f121404b;
                    AudioQuality audioQualityH = (iPlayable2 == null || (playSessionSate = iPlayable2.getPlaySessionSate()) == null || (f185890b = playSessionSate.getF185890b()) == null) ? null : QualityExtKt.h(f185890b);
                    AudioQuality audioQuality = audioQualityH == null ? storedAudioQuality : audioQualityH;
                    HostLogger logger5 = getLogger();
                    String tag5 = logger5.getTag();
                    LazyLogger lazyLogger4 = LazyLogger.INSTANCE;
                    LazyLogger.LogLevel mLogLevel2 = lazyLogger4.getMLogLevel();
                    LazyLogger.LogLevel logLevel2 = LazyLogger.LogLevel.INFO;
                    if (mLogLevel2.compareTo(logLevel2) <= 0) {
                        if (lazyLogger4.ensureLoggerInited()) {
                            String strBuildTag2 = lazyLogger4.buildTag(tag5);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(logger5.getHostName());
                            sb4.append("-> ");
                            sb4.append("SettingsValidCheckCondition, user select quality is " + storedAudioQuality + ", current play quality is " + audioQualityH);
                            ALog.i(strBuildTag2, sb4.toString());
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(logger5.getHostName());
                            sb5.append("-> ");
                            sb5.append("SettingsValidCheckCondition, user select quality is " + storedAudioQuality + ", current play quality is " + audioQualityH);
                            lazyLogger4.addPendingLogCommand(new InfoLogCommand(tag5, sb5.toString()));
                        }
                    }
                    if (Intrinsics.areEqual(audioQuality != null ? audioQuality.getLabel() : null, this.f121403a.getBenefitKey())) {
                        HostLogger logger6 = getLogger();
                        String tag6 = logger6.getTag();
                        if (lazyLogger4.getMLogLevel().compareTo(logLevel2) <= 0) {
                            if (lazyLogger4.ensureLoggerInited()) {
                                ALog.i(lazyLogger4.buildTag(tag6), logger6.getHostName() + "-> SettingsValidCheckCondition, current quality is same as target quality");
                            } else {
                                lazyLogger4.addPendingLogCommand(new InfoLogCommand(tag6, logger6.getHostName() + "-> SettingsValidCheckCondition, current quality is same as target quality"));
                            }
                        }
                        return false;
                    }
                }
            }
            HostLogger logger7 = getLogger();
            String tag7 = logger7.getTag();
            LazyLogger lazyLogger5 = LazyLogger.INSTANCE;
            if (lazyLogger5.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger5.ensureLoggerInited()) {
                    ALog.i(lazyLogger5.buildTag(tag7), logger7.getHostName() + "-> SettingsValidCheckCondition, isAllow: true");
                } else {
                    lazyLogger5.addPendingLogCommand(new InfoLogCommand(tag7, logger7.getHostName() + "-> SettingsValidCheckCondition, isAllow: true"));
                }
            }
            return true;
        }
    }
}
