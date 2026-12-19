package com.luna.biz.commercial.popup.normal;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.commercial.datareport.CommercialActionType;
import com.luna.biz.commercial.datareport.CommercialEntryType;
import com.luna.biz.commercial.datareport.CommercialLogger;
import com.luna.biz.commercial.popup.CommercialDialogParams;
import com.luna.biz.commercial.popup.CommercialPopup;
import com.luna.biz.commercial.popup.CommonCommercialPopup;
import com.luna.biz.commercial.popup.PopupCondition;
import com.luna.biz.commercial.popup.PopupContext;
import com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup;
import com.luna.biz.commercial.popup.condition.AudioQualityExpirePopupShowCountConfig;
import com.luna.biz.commercial.popup.condition.LoginPopupCondition;
import com.luna.biz.commercial.popup.condition.PopupShowingCondition;
import com.luna.biz.commercial.popup.condition.QualityExpiredCondition;
import com.luna.biz.commercial.popup.condition.UpsellEmptyPopupCondition;
import com.luna.biz.commercial.popup.condition.UpsellNotNullPopupCondition;
import com.luna.biz.commercial.popup.ext.CommercialPopupKt;
import com.luna.biz.commercial.popup.factory.AudioEffectExpirePopShowCursorConfig;
import com.luna.biz.commercial.popup.normal.QualityIExpiredPopup;
import com.luna.biz.commercial.popup.runtimeinfo.CommercialPopupRuntimeInfo;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.entity.BenefitActivityScene;
import com.luna.biz.entitlement.ext.AudioActivityEventExtKt;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IUpsellCenter;
import com.luna.common.arch.net.entity.commerce.NetUpsellInfo;
import com.luna.common.arch.net.entity.commerce.UpsellItem;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.config.Config;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.quality.Quality;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.FromAction;
import com.ss.android.agilelogger.ALog;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u000f"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/QualityIExpiredPopup;", "Lcom/luna/biz/commercial/popup/coldstart/BaseCommercialPopup;", "mPopupContext", "Lcom/luna/biz/commercial/popup/PopupContext;", "<init>", "(Lcom/luna/biz/commercial/popup/PopupContext;)V", "logger", "Lcom/luna/common/logger/HostLogger;", "popup", "Lcom/luna/biz/commercial/popup/CommercialPopup;", "getPopup", "()Lcom/luna/biz/commercial/popup/CommercialPopup;", "popup$delegate", "Lkotlin/Lazy;", "buildPopup", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualityIExpiredPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityIExpiredPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityIExpiredPopup\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,116:1\n29#2:117\n30#2:126\n29#2:127\n30#2:136\n29#2:137\n30#2:146\n181#3,8:118\n181#3,8:128\n181#3,8:138\n*S KotlinDebug\n*F\n+ 1 QualityIExpiredPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityIExpiredPopup\n*L\n41#1:117\n41#1:126\n53#1:127\n53#1:136\n105#1:137\n105#1:146\n41#1:118,8\n53#1:128,8\n105#1:138,8\n*E\n"})
public final class QualityIExpiredPopup extends BaseCommercialPopup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static ChangeQuickRedirect f121352p;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final HostLogger f121353n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final Lazy f121354o;

    public QualityIExpiredPopup(@NotNull PopupContext popupContext) {
        super(popupContext, null, 2, null);
        ChangeQuickRedirect changeQuickRedirect = f121352p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) popupContext, (Object) this, changeQuickRedirect, false, 34404).isSupported) {
            this.f121353n = new HostLogger("CommercialPopup", "QualityIExpiredPopup");
            this.f121354o = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: ba.v1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QualityIExpiredPopup.g0(this.f7376a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommercialPopup g0(QualityIExpiredPopup qualityIExpiredPopup) {
        ChangeQuickRedirect changeQuickRedirect = f121352p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) qualityIExpiredPopup, (Object) null, changeQuickRedirect, true, 34402);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        return qualityIExpiredPopup.d0();
    }

    @Override // com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup
    @NotNull
    public CommercialPopup D() {
        ChangeQuickRedirect changeQuickRedirect = f121352p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34406);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        return (CommercialPopup) this.f121354o.getValue();
    }

    private final CommercialPopup d0() {
        String label;
        EventContext f114350a;
        AudioQuality f124534g;
        AudioQuality f124534g2;
        String label2;
        List<AudioQuality> listA;
        AudioQuality audioQuality;
        ChangeQuickRedirect changeQuickRedirect = f121352p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34401);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = this.f121353n;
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
        final NetUpsellInfo netUpsellInfoF = iUpsellCenterL != null ? iUpsellCenterL.f(NetUpsellInfo.KEY_QUALITY_EXPIRED_POPUP, null) : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
        final boolean zAreEqual = Intrinsics.areEqual(audioQualityTrialN != null ? audioQualityTrialN.getF124538k() : null, "quality_audio_effect");
        HostLogger hostLogger2 = this.f121353n;
        String tag2 = hostLogger2.getTag();
        if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag2);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger2.getHostName());
                sb2.append("-> ");
                sb2.append("buildPopup(), current quality trial=" + audioQualityTrialN + ", isMixedAudioTrialExpired=" + zAreEqual);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger2.getHostName());
                sb3.append("-> ");
                sb3.append("buildPopup(), current quality trial=" + audioQualityTrialN + ", isMixedAudioTrialExpired=" + zAreEqual);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb3.toString()));
            }
        }
        linkedHashMap2.put("common_quality_benefit_expired_time", Long.valueOf(audioQualityTrialN != null ? audioQualityTrialN.getF124531d() : 0L));
        String str = "";
        if (audioQualityTrialN == null || (listA = audioQualityTrialN.a()) == null || (audioQuality = (AudioQuality) CollectionsKt___CollectionsKt.firstOrNull((List) listA)) == null || (label = audioQuality.getLabel()) == null) {
            label = "";
        }
        linkedHashMap2.put("common_quality_type", label);
        CommercialPopupRuntimeInfo.f121502a.c(linkedHashMap, NetUpsellInfo.KEY_QUALITY_EXPIRED_POPUP, netUpsellInfoF, linkedHashMap2);
        CommercialLogger commercialLogger = CommercialLogger.f119754a;
        CommercialDialogParams f120129o = getF120252a().getF120129o();
        if (f120129o == null || (f114350a = f120129o.getF119954c()) == null) {
            BaseFragment f120116b = getF120252a().getF120116b();
            f114350a = f120116b != null ? f120116b.getF114350a() : null;
            if (f114350a == null) {
                f114350a = EventContext.INSTANCE.create();
            }
        }
        EventContext eventContextD = commercialLogger.d(EventContext.clone$default(f114350a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null), new Function1() { // from class: ba.w1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return QualityIExpiredPopup.e0(netUpsellInfoF, (EventContext) obj);
            }
        });
        eventContextD.update("action_type", CommercialActionType.TOP_LEVEL_ENTRANCE.getType());
        eventContextD.update("entry_type", CommercialEntryType.VIP_ENTRY.getType());
        if (audioQualityTrialN != null && (f124534g2 = audioQualityTrialN.getF124534g()) != null && (label2 = f124534g2.getLabel()) != null) {
            str = label2;
        }
        eventContextD.update("music_quality_type", str);
        if (Intrinsics.areEqual(audioQualityTrialN != null ? audioQualityTrialN.getF124537j() : null, BenefitActivityScene.SWITCHER.getValue())) {
            if (Intrinsics.areEqual(Quality.SPATIAL.getServerKey(), (audioQualityTrialN == null || (f124534g = audioQualityTrialN.getF124534g()) == null) ? null : f124534g.getLabel())) {
                eventContextD.update("from_action", FromAction.INSTANCE.m0().getValue());
            }
        }
        return new CommonCommercialPopup.Builder(NetUpsellInfo.KEY_QUALITY_EXPIRED_POPUP).k(CollectionsKt__CollectionsKt.listOf((Object[]) new PopupCondition[]{new LoginPopupCondition(null, 1, null), new PopupShowingCondition(null, 1, null), new UpsellEmptyPopupCondition(NetUpsellInfo.KEY_QUALITY_EXPIRED_POPUP), new UpsellNotNullPopupCondition(NetUpsellInfo.KEY_QUALITY_EXPIRED_POPUP, false, netUpsellInfoF), new QualityExpiredCondition()})).m(getF120252a().getF120119e()).i(linkedHashMap).q(netUpsellInfoF).c(AudioActivityEventExtKt.b(eventContextD, audioQualityTrialN != null ? audioQualityTrialN.getF124536i() : null, true)).n(new Function0() { // from class: ba.x1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QualityIExpiredPopup.f0(this.f7385a, zAreEqual);
            }
        }).g(netUpsellInfoF != null ? CommercialPopupKt.m(netUpsellInfoF) : null).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String e0(NetUpsellInfo netUpsellInfo, EventContext eventContext) {
        UpsellItem upsellItem;
        ChangeQuickRedirect changeQuickRedirect = f121352p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) netUpsellInfo, (Object) eventContext, (Object) null, changeQuickRedirect, true, 34405);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (netUpsellInfo == null || (upsellItem = netUpsellInfo.getUpsellItem()) == null) {
            return null;
        }
        return CommercialPopupKt.k(upsellItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(QualityIExpiredPopup qualityIExpiredPopup, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f121352p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) qualityIExpiredPopup, z11, (Object) null, changeQuickRedirect, true, 34403);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = qualityIExpiredPopup.f121353n;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> showCallback(), popup shown"));
            } else {
                ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> showCallback(), popup shown");
            }
        }
        AudioQualityExpirePopupShowCountConfig.f120670a.E();
        if (z11) {
            Config.DefaultImpls.b(AudioEffectExpirePopShowCursorConfig.f121000a, Boolean.FALSE, false, 2, null);
        }
        return Unit.INSTANCE;
    }
}
