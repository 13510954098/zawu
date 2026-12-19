package com.luna.biz.commercial.popup.normal;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.prioguide.api.popup.PopupResult;
import com.bytedance.prioguide.api.popup.PrioGuidePopupContext;
import com.luna.biz.commercial.datareport.CommercialEntryType;
import com.luna.biz.commercial.popup.CommercialDialogParams;
import com.luna.biz.commercial.popup.CommercialPopup;
import com.luna.biz.commercial.popup.CommonCommercialPopup;
import com.luna.biz.commercial.popup.PopupCondition;
import com.luna.biz.commercial.popup.PopupContext;
import com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup;
import com.luna.biz.commercial.popup.condition.EmptyCondition;
import com.luna.biz.commercial.popup.condition.LoginPopupCondition;
import com.luna.biz.commercial.popup.condition.PlayableSinglePopupCondition;
import com.luna.biz.commercial.popup.condition.PopupShowingCondition;
import com.luna.biz.commercial.popup.condition.QualityAlreadySelectCondition;
import com.luna.biz.commercial.popup.condition.UpsellCounterPopupCondition;
import com.luna.biz.commercial.popup.condition.UpsellEmptyPopupCondition;
import com.luna.biz.commercial.popup.condition.UpsellNotNullPopupCondition;
import com.luna.biz.commercial.popup.ext.CommercialPopupKt;
import com.luna.biz.commercial.popup.normal.QualityCommonTrialPopup;
import com.luna.biz.commercial.popup.runtimeinfo.CommercialPopupRuntimeInfo;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.spi.AudioActivityTrialStatus;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IUpsellCenter;
import com.luna.biz.entitlement.spi.MixedAudioTrial;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.common.arch.ext.InfoExtKt;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.net.entity.BitRateInfo;
import com.luna.common.arch.net.entity.commerce.NetUpsellInfo;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.prioguide.utils.PrioGuideExtKt;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.effect.EffectLoadContext;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.tea.EventContext;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import io.reactivex.Single;
import java.util.Iterator;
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
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0018\u0019\u001aB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\tH\u0002J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001b"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup;", "Lcom/luna/biz/commercial/popup/coldstart/BaseCommercialPopup;", "mPopupContext", "Lcom/luna/biz/commercial/popup/PopupContext;", "<init>", "(Lcom/luna/biz/commercial/popup/PopupContext;)V", "logger", "Lcom/luna/common/logger/HostLogger;", "popup", "Lcom/luna/biz/commercial/popup/CommercialPopup;", "getPopup", "()Lcom/luna/biz/commercial/popup/CommercialPopup;", "popup$delegate", "Lkotlin/Lazy;", "getCustomCheckTasks", "Lio/reactivex/Single;", "Lcom/bytedance/prioguide/api/popup/PopupResult;", "context", "Lcom/bytedance/prioguide/api/popup/PrioGuidePopupContext;", "buildPopup", "maybePreloadAudioEffect", "", "isAudioEffectPopup", "", "PlayableHasSpatialCondition", "PlayableHasTargetEffectCondition", "QualityKeyCheckCondition", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualityCommonTrialPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityCommonTrialPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n29#2:262\n30#2:271\n29#2:273\n30#2:282\n29#2:283\n30#2:292\n181#3,8:263\n181#3,8:274\n181#3,8:284\n1#4:272\n*S KotlinDebug\n*F\n+ 1 QualityCommonTrialPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup\n*L\n81#1:262\n81#1:271\n150#1:273\n150#1:282\n155#1:283\n155#1:292\n81#1:263,8\n150#1:274,8\n155#1:284,8\n*E\n"})
public final class QualityCommonTrialPopup extends BaseCommercialPopup {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static ChangeQuickRedirect f121337p;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final HostLogger f121338n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final Lazy f121339o;

    public QualityCommonTrialPopup(@NotNull PopupContext popupContext) {
        super(popupContext, null, 2, null);
        ChangeQuickRedirect changeQuickRedirect = f121337p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) popupContext, (Object) this, changeQuickRedirect, false, 34389).isSupported) {
            this.f121338n = new HostLogger("CommercialPopup", "QualityCommonTrialPopup");
            this.f121339o = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: ba.o1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return QualityCommonTrialPopup.f0(this.f7339a);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CommercialPopup f0(QualityCommonTrialPopup qualityCommonTrialPopup) {
        ChangeQuickRedirect changeQuickRedirect = f121337p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) qualityCommonTrialPopup, (Object) null, changeQuickRedirect, true, 34391);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        return qualityCommonTrialPopup.c0();
    }

    @Override // com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup
    @NotNull
    public CommercialPopup D() {
        ChangeQuickRedirect changeQuickRedirect = f121337p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34394);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        return (CommercialPopup) this.f121339o.getValue();
    }

    @Override // com.luna.biz.commercial.popup.coldstart.BaseCommercialPopup
    @NotNull
    public Single<PopupResult> v(@NotNull PrioGuidePopupContext prioGuidePopupContext) {
        ChangeQuickRedirect changeQuickRedirect = f121337p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) prioGuidePopupContext, (Object) this, changeQuickRedirect, false, 34393);
            if (patchProxyResultProxy.isSupported) {
                return (Single) patchProxyResultProxy.result;
            }
        }
        if (PrioGuideExtKt.x(prioGuidePopupContext)) {
            return Single.fromObservable(BenefitSpatialPopup.InsertPopupCondition.f121263a.c(NetUpsellInfo.KEY_QUALITY_BENEFIT_TRIAL_POPUP));
        }
        return Single.just(PopupResult.SUCCESS.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    private final CommercialPopup c0() {
        boolean z11;
        AudioQualityTrial audioQualityTrialD;
        Long lValueOf;
        EventContext f113881a;
        ChangeQuickRedirect changeQuickRedirect = f121337p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34388);
            if (patchProxyResultProxy.isSupported) {
                return (CommercialPopup) patchProxyResultProxy.result;
            }
        }
        IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
        NetUpsellInfo netUpsellInfoF = iUpsellCenterL != null ? iUpsellCenterL.f(NetUpsellInfo.KEY_QUALITY_BENEFIT_TRIAL_POPUP, null) : null;
        final boolean zAreEqual = Intrinsics.areEqual(netUpsellInfoF != null ? CommercialPopupKt.n(netUpsellInfoF, "incr_benefit_type") : null, "audio_effect");
        String strN = netUpsellInfoF != null ? CommercialPopupKt.n(netUpsellInfoF, "incr_benefit_key") : null;
        String strN2 = netUpsellInfoF != null ? CommercialPopupKt.n(netUpsellInfoF, "activity_key") : null;
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        MixedAudioTrial mixedAudioTrialF = iAudioTrailCenterB != null ? IAudioTrailCenter.DefaultImpls.f(iAudioTrailCenterB, null, 1, null) : null;
        if (strN2 == null || strN2.length() == 0) {
            z11 = false;
        } else {
            if (Intrinsics.areEqual(mixedAudioTrialF != null ? mixedAudioTrialF.getF124552i() : null, strN2)) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        if (!z11) {
            IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB2 == null || (audioQualityTrialD = IAudioTrailCenter.DefaultImpls.d(iAudioTrailCenterB2, null, 1, null)) == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(audioQualityTrialD.getF124531d());
            }
        } else if (mixedAudioTrialF != null) {
            lValueOf = Long.valueOf(mixedAudioTrialF.getF124547d());
        } else {
            lValueOf = null;
        }
        HostLogger hostLogger = this.f121338n;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("buildPopup(), trialActTargetKey=" + strN + ", activityKey=" + strN2 + ", trialExpiredTime=" + lValueOf);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("buildPopup(), trialActTargetKey=" + strN + ", activityKey=" + strN2 + ", trialExpiredTime=" + lValueOf);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("common_quality_benefit_expired_time", Long.valueOf(lValueOf != null ? lValueOf.longValue() : 0L));
        linkedHashMap2.put("common_quality_type", strN == null ? "" : strN);
        CommercialPopupRuntimeInfo.f121502a.c(linkedHashMap, NetUpsellInfo.KEY_QUALITY_BENEFIT_TRIAL_POPUP, netUpsellInfoF, linkedHashMap2);
        CommercialDialogParams f120129o = getF120252a().getF120129o();
        if (f120129o == null || (f113881a = f120129o.getF119954c()) == null) {
            BaseFragment f120116b = getF120252a().getF120116b();
            f113881a = f120116b != null ? f120116b.getF113881a() : null;
            if (f113881a == null) {
                f113881a = EventContext.INSTANCE.create();
            }
        }
        EventContext eventContextClone$default = EventContext.clone$default(f113881a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
        if (strN2 != null) {
            String str = StringsKt__StringsKt.isBlank(strN2) ^ true ? strN2 : null;
            if (str != null) {
                eventContextClone$default.update("activity_key", str);
            }
        }
        eventContextClone$default.update("music_quality_type", strN != null ? strN : "");
        eventContextClone$default.update("entry_type", CommercialEntryType.VIP_ENTRY.getType());
        CommonCommercialPopup.Builder builder = new CommonCommercialPopup.Builder(NetUpsellInfo.KEY_QUALITY_BENEFIT_TRIAL_POPUP);
        PopupCondition[] popupConditionArr = new PopupCondition[9];
        popupConditionArr[0] = new LoginPopupCondition(null, 1, null);
        popupConditionArr[1] = new PopupShowingCondition(null, 1, null);
        popupConditionArr[2] = new UpsellEmptyPopupCondition(NetUpsellInfo.KEY_QUALITY_BENEFIT_TRIAL_POPUP);
        popupConditionArr[3] = new UpsellNotNullPopupCondition(NetUpsellInfo.KEY_QUALITY_BENEFIT_TRIAL_POPUP, false, netUpsellInfoF);
        popupConditionArr[4] = zAreEqual ? new PlayableHasTargetEffectCondition(strN, getF120252a().getF120119e()) : new PlayableHasSpatialCondition(strN, getF120252a().c());
        popupConditionArr[5] = new QualityKeyCheckCondition(strN2, zAreEqual);
        popupConditionArr[6] = new PlayableSinglePopupCondition(getF120252a().getF120119e());
        popupConditionArr[7] = BooleanExtKt.isTrue(getF120252a().getF120130p()) ? new EmptyCondition() : new UpsellCounterPopupCondition(NetUpsellInfo.KEY_QUALITY_BENEFIT_TRIAL_POPUP, netUpsellInfoF);
        popupConditionArr[8] = new PopupShowingCondition(null, 1, null);
        List<? extends PopupCondition> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(popupConditionArr);
        if (!zAreEqual) {
            listMutableListOf.add(new QualityAlreadySelectCondition(AudioQuality.INSTANCE.h(strN), getF120252a().getF120119e()));
        }
        return builder.k(listMutableListOf).m(getF120252a().getF120119e()).i(linkedHashMap).q(netUpsellInfoF).c(eventContextClone$default).n(new Function0() { // from class: ba.p1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QualityCommonTrialPopup.d0(this.f7347a, zAreEqual);
            }
        }).g(netUpsellInfoF != null ? CommercialPopupKt.m(netUpsellInfoF) : null).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(QualityCommonTrialPopup qualityCommonTrialPopup, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f121337p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) qualityCommonTrialPopup, z11, (Object) null, changeQuickRedirect, true, 34392);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        qualityCommonTrialPopup.e0(z11);
        return Unit.INSTANCE;
    }

    private final void e0(boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f121337p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) this, changeQuickRedirect, false, 34390).isSupported) {
            if (!z11) {
                HostLogger hostLogger = this.f121338n;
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
                HostLogger hostLogger2 = this.f121338n;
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

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010\t\u001a\u00020\u0003H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$PlayableHasSpatialCondition;", "Lcom/luna/biz/commercial/popup/PopupCondition;", "activityQuality", "", "biteRates", "", "Lcom/luna/common/arch/net/entity/BitRateInfo;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "description", "isAllow", "", "isReport", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQualityCommonTrialPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityCommonTrialPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$PlayableHasSpatialCondition\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,261:1\n29#2:262\n30#2:271\n181#3,8:263\n1761#4,3:272\n*S KotlinDebug\n*F\n+ 1 QualityCommonTrialPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$PlayableHasSpatialCondition\n*L\n173#1:262\n173#1:271\n173#1:263,8\n174#1:272,3\n*E\n"})
    public static final class PlayableHasSpatialCondition extends PopupCondition {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static ChangeQuickRedirect f121340c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f121341a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final List<BitRateInfo> f121342b;

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isReport() {
            return true;
        }

        public PlayableHasSpatialCondition(@Nullable String str, @Nullable List<BitRateInfo> list) {
            ChangeQuickRedirect changeQuickRedirect = f121340c;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) list, (Object) this, changeQuickRedirect, false, 34379).isSupported) {
                this.f121341a = str;
                this.f121342b = list;
            }
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        @NotNull
        public String description() {
            ChangeQuickRedirect changeQuickRedirect = f121340c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34376);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "playable must have target quality(" + this.f121341a + ')';
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final CharSequence c(BitRateInfo bitRateInfo) {
            ChangeQuickRedirect changeQuickRedirect = f121340c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) bitRateInfo, (Object) null, changeQuickRedirect, true, 34377);
                if (patchProxyResultProxy.isSupported) {
                    return (CharSequence) patchProxyResultProxy.result;
                }
            }
            return String.valueOf(bitRateInfo.getQuality());
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isAllow() {
            boolean z11;
            ChangeQuickRedirect changeQuickRedirect = f121340c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34378);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            HostLogger logger = getLogger();
            String tag = logger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(logger.getHostName());
                    sb2.append("-> ");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("biteRates = ");
                    List<BitRateInfo> list = this.f121342b;
                    sb3.append(list != null ? CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: ba.q1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QualityCommonTrialPopup.PlayableHasSpatialCondition.c((BitRateInfo) obj);
                        }
                    }, 31, null) : null);
                    sb2.append(sb3.toString());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(logger.getHostName());
                    sb4.append("-> ");
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("biteRates = ");
                    List<BitRateInfo> list2 = this.f121342b;
                    sb5.append(list2 != null ? CollectionsKt___CollectionsKt.joinToString$default(list2, null, null, null, 0, null, new Function1() { // from class: ba.q1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return QualityCommonTrialPopup.PlayableHasSpatialCondition.c((BitRateInfo) obj);
                        }
                    }, 31, null) : null);
                    sb4.append(sb5.toString());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
                }
            }
            List<BitRateInfo> list3 = this.f121342b;
            if (list3 == null) {
                return false;
            }
            if (list3.isEmpty()) {
                z11 = false;
            } else {
                Iterator<T> it = list3.iterator();
                while (it.hasNext()) {
                    if (this.f121341a != null && Intrinsics.areEqual(((BitRateInfo) it.next()).getQuality(), this.f121341a)) {
                        z11 = true;
                    }
                }
                z11 = false;
            }
            return z11;
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$PlayableHasTargetEffectCondition;", "Lcom/luna/biz/commercial/popup/PopupCondition;", "activityEffect", "", BaseAd.TYPE_PLAYABLE, "Lcom/luna/common/player/queue/api/IPlayable;", "<init>", "(Ljava/lang/String;Lcom/luna/common/player/queue/api/IPlayable;)V", "description", "isAllow", "", "isReport", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQualityCommonTrialPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityCommonTrialPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$PlayableHasTargetEffectCondition\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,261:1\n1#2:262\n*E\n"})
    public static final class PlayableHasTargetEffectCondition extends PopupCondition {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static ChangeQuickRedirect f121343c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f121344a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final IPlayable f121345b;

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isReport() {
            return true;
        }

        public PlayableHasTargetEffectCondition(@Nullable String str, @Nullable IPlayable iPlayable) {
            ChangeQuickRedirect changeQuickRedirect = f121343c;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) iPlayable, (Object) this, changeQuickRedirect, false, 34384).isSupported) {
                this.f121344a = str;
                this.f121345b = iPlayable;
            }
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        @NotNull
        public String description() {
            ChangeQuickRedirect changeQuickRedirect = f121343c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34381);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "PlayableHasTargetEffectCondition, playable must have target quality(" + this.f121344a + ')';
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isAllow() {
            ChangeQuickRedirect changeQuickRedirect = f121343c;
            final boolean z11 = false;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34382);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            boolean zIsTrue = BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.f(this.f121344a)) : null);
            IPlayable iPlayable = this.f121345b;
            if (BooleanExtKt.isTrue(iPlayable != null ? Boolean.valueOf(PlayableExtKt.isTrackPlayable(iPlayable)) : null) && zIsTrue) {
                InfoExtKt.lazyI("PlayableHasTargetEffectCondition", new Function0() { // from class: ba.r1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QualityCommonTrialPopup.PlayableHasTargetEffectCondition.d(this.f7355a);
                    }
                });
                if (!Intrinsics.areEqual(this.f121344a, "intelligent")) {
                    return true;
                }
                IPlayable iPlayable2 = this.f121345b;
                if (iPlayable2 != null && PlayableExtKt.hasIntelligentEffect(iPlayable2)) {
                    z11 = true;
                }
                InfoExtKt.lazyI("PlayableHasTargetEffectCondition", new Function0() { // from class: ba.s1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return QualityCommonTrialPopup.PlayableHasTargetEffectCondition.e(z11);
                    }
                });
            }
            return z11;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String d(PlayableHasTargetEffectCondition playableHasTargetEffectCondition) {
            ChangeQuickRedirect changeQuickRedirect = f121343c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playableHasTargetEffectCondition, (Object) null, changeQuickRedirect, true, 34380);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "is track, activityEffect:" + playableHasTargetEffectCondition.f121344a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final String e(boolean z11) {
            ChangeQuickRedirect changeQuickRedirect = f121343c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(z11, (Object) null, changeQuickRedirect, true, 34383);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "has intelligent effect = " + z11;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\b\u001a\u00020\u0003H\u0016J\b\u0010\t\u001a\u00020\u0005H\u0016J\b\u0010\n\u001a\u00020\u0005H\u0016R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$QualityKeyCheckCondition;", "Lcom/luna/biz/commercial/popup/PopupCondition;", "activityKey", "", "isAudioEffectAct", "", "<init>", "(Ljava/lang/String;Z)V", "description", "isAllow", "isReport", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQualityCommonTrialPopup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityCommonTrialPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$QualityKeyCheckCondition\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,261:1\n29#2:262\n30#2:271\n29#2:272\n30#2:281\n29#2:282\n30#2:291\n29#2:292\n30#2:301\n29#2:302\n30#2:311\n181#3,8:263\n181#3,8:273\n181#3,8:283\n181#3,8:293\n181#3,8:303\n*S KotlinDebug\n*F\n+ 1 QualityCommonTrialPopup.kt\ncom/luna/biz/commercial/popup/normal/QualityCommonTrialPopup$QualityKeyCheckCondition\n*L\n234#1:262\n234#1:271\n243#1:272\n243#1:281\n244#1:282\n244#1:291\n250#1:292\n250#1:301\n251#1:302\n251#1:311\n234#1:263,8\n243#1:273,8\n244#1:283,8\n250#1:293,8\n251#1:303,8\n*E\n"})
    public static final class QualityKeyCheckCondition extends PopupCondition {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static ChangeQuickRedirect f121346c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final String f121347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f121348b;

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isReport() {
            return true;
        }

        public QualityKeyCheckCondition(@Nullable String str, boolean z11) {
            ChangeQuickRedirect changeQuickRedirect = f121346c;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, z11, (Object) this, changeQuickRedirect, false, 34387).isSupported) {
                this.f121347a = str;
                this.f121348b = z11;
            }
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        @NotNull
        public String description() {
            ChangeQuickRedirect changeQuickRedirect = f121346c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34385);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "activity key(" + this.f121347a + ") not allow show";
        }

        @Override // com.luna.biz.commercial.popup.PopupCondition
        public boolean isAllow() {
            ChangeQuickRedirect changeQuickRedirect = f121346c;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 34386);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            String str = this.f121347a;
            if (str == null || str.length() == 0) {
                return true;
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            MixedAudioTrial mixedAudioTrialF = iAudioTrailCenterB != null ? IAudioTrailCenter.DefaultImpls.f(iAudioTrailCenterB, null, 1, null) : null;
            if (Intrinsics.areEqual(mixedAudioTrialF != null ? mixedAudioTrialF.getF124552i() : null, this.f121347a)) {
                HostLogger logger = getLogger();
                String tag = logger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(logger.getHostName());
                        sb2.append("-> ");
                        sb2.append("isAllow(), mixed activity matched, paramsKey=" + this.f121347a + ", commerceKey=" + mixedAudioTrialF.getF124552i() + ", status=" + mixedAudioTrialF);
                        ALog.i(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(logger.getHostName());
                        sb3.append("-> ");
                        sb3.append("isAllow(), mixed activity matched, paramsKey=" + this.f121347a + ", commerceKey=" + mixedAudioTrialF.getF124552i() + ", status=" + mixedAudioTrialF);
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                    }
                }
                return mixedAudioTrialF.getF124545b() == AudioActivityTrialStatus.AVAILABLE;
            }
            if (this.f121348b) {
                IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
                AudioEffectTrial audioEffectTrialB = iAudioTrailCenterB2 != null ? IAudioTrailCenter.DefaultImpls.b(iAudioTrailCenterB2, null, 1, null) : null;
                HostLogger logger2 = getLogger();
                String tag2 = logger2.getTag();
                LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
                LazyLogger.LogLevel mLogLevel = lazyLogger2.getMLogLevel();
                LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
                if (mLogLevel.compareTo(logLevel) <= 0) {
                    if (lazyLogger2.ensureLoggerInited()) {
                        String strBuildTag2 = lazyLogger2.buildTag(tag2);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(logger2.getHostName());
                        sb4.append("-> ");
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append("params key is ");
                        sb5.append(this.f121347a);
                        sb5.append(", commerce key is ");
                        sb5.append(audioEffectTrialB != null ? audioEffectTrialB.getF124525h() : null);
                        sb5.append('}');
                        sb4.append(sb5.toString());
                        ALog.i(strBuildTag2, sb4.toString());
                    } else {
                        StringBuilder sb6 = new StringBuilder();
                        sb6.append(logger2.getHostName());
                        sb6.append("-> ");
                        StringBuilder sb7 = new StringBuilder();
                        sb7.append("params key is ");
                        sb7.append(this.f121347a);
                        sb7.append(", commerce key is ");
                        sb7.append(audioEffectTrialB != null ? audioEffectTrialB.getF124525h() : null);
                        sb7.append('}');
                        sb6.append(sb7.toString());
                        lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb6.toString()));
                    }
                }
                HostLogger logger3 = getLogger();
                String tag3 = logger3.getTag();
                if (lazyLogger2.getMLogLevel().compareTo(logLevel) <= 0) {
                    if (lazyLogger2.ensureLoggerInited()) {
                        String strBuildTag3 = lazyLogger2.buildTag(tag3);
                        StringBuilder sb8 = new StringBuilder();
                        sb8.append(logger3.getHostName());
                        sb8.append("-> ");
                        sb8.append("status = " + audioEffectTrialB);
                        ALog.i(strBuildTag3, sb8.toString());
                    } else {
                        StringBuilder sb9 = new StringBuilder();
                        sb9.append(logger3.getHostName());
                        sb9.append("-> ");
                        sb9.append("status = " + audioEffectTrialB);
                        lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag3, sb9.toString()));
                    }
                }
                return Intrinsics.areEqual(audioEffectTrialB != null ? audioEffectTrialB.getF124525h() : null, this.f121347a) && audioEffectTrialB.getF124519b() == AudioActivityTrialStatus.AVAILABLE;
            }
            IAudioTrailCenter iAudioTrailCenterB3 = IEntitlementServiceKt.b();
            AudioQualityTrial audioQualityTrialD = iAudioTrailCenterB3 != null ? IAudioTrailCenter.DefaultImpls.d(iAudioTrailCenterB3, null, 1, null) : null;
            HostLogger logger4 = getLogger();
            String tag4 = logger4.getTag();
            LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
            LazyLogger.LogLevel mLogLevel2 = lazyLogger3.getMLogLevel();
            LazyLogger.LogLevel logLevel2 = LazyLogger.LogLevel.INFO;
            if (mLogLevel2.compareTo(logLevel2) <= 0) {
                if (lazyLogger3.ensureLoggerInited()) {
                    String strBuildTag4 = lazyLogger3.buildTag(tag4);
                    StringBuilder sb10 = new StringBuilder();
                    sb10.append(logger4.getHostName());
                    sb10.append("-> ");
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append("params key is ");
                    sb11.append(this.f121347a);
                    sb11.append(", commerce key is ");
                    sb11.append(audioQualityTrialD != null ? audioQualityTrialD.getF124536i() : null);
                    sb11.append('}');
                    sb10.append(sb11.toString());
                    ALog.i(strBuildTag4, sb10.toString());
                } else {
                    StringBuilder sb12 = new StringBuilder();
                    sb12.append(logger4.getHostName());
                    sb12.append("-> ");
                    StringBuilder sb13 = new StringBuilder();
                    sb13.append("params key is ");
                    sb13.append(this.f121347a);
                    sb13.append(", commerce key is ");
                    sb13.append(audioQualityTrialD != null ? audioQualityTrialD.getF124536i() : null);
                    sb13.append('}');
                    sb12.append(sb13.toString());
                    lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag4, sb12.toString()));
                }
            }
            HostLogger logger5 = getLogger();
            String tag5 = logger5.getTag();
            if (lazyLogger3.getMLogLevel().compareTo(logLevel2) <= 0) {
                if (lazyLogger3.ensureLoggerInited()) {
                    String strBuildTag5 = lazyLogger3.buildTag(tag5);
                    StringBuilder sb14 = new StringBuilder();
                    sb14.append(logger5.getHostName());
                    sb14.append("-> ");
                    sb14.append("status = " + audioQualityTrialD);
                    ALog.i(strBuildTag5, sb14.toString());
                } else {
                    StringBuilder sb15 = new StringBuilder();
                    sb15.append(logger5.getHostName());
                    sb15.append("-> ");
                    sb15.append("status = " + audioQualityTrialD);
                    lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag5, sb15.toString()));
                }
            }
            return Intrinsics.areEqual(audioQualityTrialD != null ? audioQualityTrialD.getF124536i() : null, this.f121347a) && audioQualityTrialD.getF124529b() == AudioActivityTrialStatus.AVAILABLE;
        }
    }
}
