package com.luna.biz.entitlement.ext;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.spi.AudioActivityTrialStatus;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.entitlement.spi.QualityLevelEnum;
import com.luna.common.arch.commercial.AdvancedQualityConfig;
import com.luna.common.arch.commercial.HiResQualityConfigKt;
import com.luna.common.arch.db.entity.QualityBenefitInfo;
import com.luna.common.arch.db.entity.QualityProperty;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.download.TrackDownloadable;
import com.luna.common.arch.download.TrackDownloadableKt;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.PlaySessionState;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0002\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\u0014\u0010\u0007\u001a\u00020\u0003*\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u001a\n\u0010\b\u001a\u00020\u0003*\u00020\t\u001a\u0014\u0010\n\u001a\u00020\u0003*\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u001a\n\u0010\r\u001a\u00020\u0003*\u00020\u000e\u001a\n\u0010\r\u001a\u00020\u0003*\u00020\u000f\u001a\f\u0010\u0010\u001a\u0004\u0018\u00010\u0011*\u00020\u0012\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"starGuardianLogger", "Lcom/luna/common/logger/HostLogger;", "canPlay", "", "Lcom/luna/common/arch/db/entity/Track;", GearStrategyConsts.EV_QUALITY, "Lcom/luna/common/player/quality/Quality;", "showPlayVipIcon", "needVipDownload", "Lcom/luna/common/arch/download/TrackDownloadable;", "needInterceptAdvancedQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "track", "isInUse", "Lcom/luna/biz/entitlement/spi/AudioQualityTrial;", "Lcom/luna/biz/entitlement/spi/AudioEffectTrial;", "getTrialQuality", "", "Lcom/luna/common/player/queue/api/IPlayable;", "biz-entitlement-api_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBizEntitlementExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BizEntitlementExt.kt\ncom/luna/biz/entitlement/ext/BizEntitlementExtKt\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,125:1\n29#2:126\n30#2:135\n181#3,8:127\n181#3,8:136\n*S KotlinDebug\n*F\n+ 1 BizEntitlementExt.kt\ncom/luna/biz/entitlement/ext/BizEntitlementExtKt\n*L\n67#1:126\n67#1:135\n67#1:127,8\n101#1:136,8\n*E\n"})
public final class BizEntitlementExtKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private static final HostLogger f124349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static ChangeQuickRedirect f124350b;

    static {
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 41600).isSupported) {
            f124349a = new HostLogger("StarGuardianBenefit", "BizEntitlementExt");
        }
    }

    public static final boolean a(@NotNull Track track, @Nullable Quality quality) {
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) quality, (Object) null, changeQuickRedirect, true, 41603);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (quality == null) {
            return false;
        }
        if (!track.qualityPlayMapNotEmpty()) {
            return !TrackExtKt.getQualityChargeCanPlay(track).contains(quality);
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (iBenefitCenterC != null) {
            return iBenefitCenterC.c(track, false, quality);
        }
        return false;
    }

    public static final boolean g(@NotNull Track track, @Nullable Quality quality) {
        QualityBenefitInfo qualityBenefitInfo;
        QualityProperty playDetail;
        QualityBenefitInfo qualityBenefitInfo2;
        QualityProperty playDetail2;
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) quality, (Object) null, changeQuickRedirect, true, 41598);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (quality == null) {
            return false;
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        Boolean needPurchase = null;
        if (BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.F(track, quality)) : null)) {
            return false;
        }
        if (track.qualityPlayMapNotEmpty()) {
            Map<String, QualityBenefitInfo> qualityMap = track.getQualityMap();
            if (!BooleanExtKt.isTrue((qualityMap == null || (qualityBenefitInfo2 = qualityMap.get(quality.getServerKey())) == null || (playDetail2 = qualityBenefitInfo2.getPlayDetail()) == null) ? null : playDetail2.getNeedVip())) {
                Map<String, QualityBenefitInfo> qualityMap2 = track.getQualityMap();
                if (qualityMap2 != null && (qualityBenefitInfo = qualityMap2.get(quality.getServerKey())) != null && (playDetail = qualityBenefitInfo.getPlayDetail()) != null) {
                    needPurchase = playDetail.getNeedPurchase();
                }
                if (!BooleanExtKt.isTrue(needPurchase)) {
                    return false;
                }
            }
            return !TrackExtKt.hasPurchased(track);
        }
        return TrackExtKt.getQualityChargeCanPlay(track).contains(quality);
    }

    public static final boolean f(@NotNull TrackDownloadable trackDownloadable) {
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackDownloadable, (Object) null, changeQuickRedirect, true, 41604);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        boolean zC = TrackDownloadableKt.c(trackDownloadable);
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        boolean z11 = iBenefitCenterC != null && iBenefitCenterC.i(trackDownloadable.getF178843i());
        boolean z12 = zC && !z11;
        HostLogger hostLogger = f124349a;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("needVipDownload trackId=" + trackDownloadable.getF178843i().getId() + ", quality=" + trackDownloadable.getF178844j() + ", originNeedVip=" + zC + ", artistBenefit=" + z11 + ", result=" + z12);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("needVipDownload trackId=" + trackDownloadable.getF178843i().getId() + ", quality=" + trackDownloadable.getF178844j() + ", originNeedVip=" + zC + ", artistBenefit=" + z11 + ", result=" + z12);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        return z12;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003a  */
    public static final boolean e(@NotNull AudioQuality audioQuality, @Nullable Track track) {
        Map<AudioQuality, AdvancedQualityConfig.Config> mapD;
        QualityLevelEnum qualityLevelEnumA;
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) track, (Object) null, changeQuickRedirect, true, 41601);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (HiResQualityConfigKt.a().getF177239a()) {
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if ((iMemberShipCenterI == null || iMemberShipCenterI.k()) ? false : true) {
                mapD = AdvancedQualityConfig.f177215a.e();
            } else {
                mapD = AdvancedQualityConfig.f177215a.d();
            }
        } else {
            mapD = AdvancedQualityConfig.f177215a.d();
        }
        if (!mapD.keySet().contains(audioQuality)) {
            return false;
        }
        if (track != null) {
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            return BooleanExtKt.isNotTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.c(track, false, QualityExtKt.j(audioQuality, false))) : null);
        }
        IBenefitCenter iBenefitCenterC2 = IEntitlementServiceKt.c();
        List<AudioQuality> listP = iBenefitCenterC2 != null ? iBenefitCenterC2.p() : null;
        if (listP == null || listP.isEmpty()) {
            IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
            int value = (iMemberShipCenterI2 == null || (qualityLevelEnumA = iMemberShipCenterI2.a()) == null) ? 0 : qualityLevelEnumA.getValue();
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(companion.d(), Integer.valueOf(QualityLevelEnum.QUALITY_HIRES.getValue())), TuplesKt.to(companion.g(), Integer.valueOf(QualityLevelEnum.QUALITY_SPATIAL.getValue())));
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand("needInterceptSpatial", "user max level = " + value));
                } else {
                    ALog.i(lazyLogger.buildTag("needInterceptSpatial"), "user max level = " + value);
                }
            }
            Integer num = (Integer) mapMapOf.get(audioQuality);
            return value < (num != null ? num.intValue() : Integer.MAX_VALUE);
        }
        return BooleanExtKt.isNotTrue(Boolean.valueOf(listP.contains(audioQuality)));
    }

    public static final boolean d(@NotNull AudioQualityTrial audioQualityTrial) {
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityTrial, (Object) null, changeQuickRedirect, true, 41602);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return audioQualityTrial.getF124529b() == AudioActivityTrialStatus.IN_USE && audioQualityTrial.getF124530c() > 0;
    }

    public static final boolean c(@NotNull AudioEffectTrial audioEffectTrial) {
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioEffectTrial, (Object) null, changeQuickRedirect, true, 41599);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return audioEffectTrial.getF124519b() == AudioActivityTrialStatus.IN_USE && audioEffectTrial.getF124520c() > 0;
    }

    @Nullable
    public static final String b(@NotNull IPlayable iPlayable) {
        PlaySessionState playSessionSate;
        Quality f185890b;
        AudioQualityTrial audioQualityTrialN;
        ChangeQuickRedirect changeQuickRedirect = f124350b;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) null, changeQuickRedirect, true, 41605);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        if (!BooleanExtKt.isTrue((iAudioTrailCenterB == null || (audioQualityTrialN = iAudioTrailCenterB.n()) == null) ? null : Boolean.valueOf(d(audioQualityTrialN))) || (playSessionSate = iPlayable.getPlaySessionSate()) == null || (f185890b = playSessionSate.getF185890b()) == null) {
            return null;
        }
        return f185890b.getServerKey();
    }
}
