package com.luna.biz.playing.playpage.track.cover;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.config.QualityTrialConfig;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.biz.playing.common.config.effect.AudioEffectManager;
import com.luna.biz.playing.ext.PlayingTrackExtKt;
import com.luna.common.arch.anchor.AnchorViewData;
import com.luna.common.arch.anchor.NetTruncatedText;
import com.luna.common.arch.anchor.VideoAnchorType;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.TrackPlayable;
import com.luna.common.logger.exception.EnsureNotReachHereKt;
import com.luna.common.player.effect.EffectConfigData;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.PlaySessionState;
import com.luna.common.util.DateUtilKt;
import com.luna.common.util.ext.BooleanExtKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.music.R;
import com.ss.android.excitingvideo.model.BaseAd;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0007\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0007\u001a\u0014\u0010\b\u001a\u00020\u0002*\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0014\u0010\u000b\u001a\u00020\u0002*\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\n\u001a(\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\r*\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u0002\u001a\u001c\u0010\u000f\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0001H\u0002\u001a\u000e\u0010\u0012\u001a\u00020\u0001*\u0004\u0018\u00010\nH\u0002\u001a\u000e\u0010\u0013\u001a\u00020\u0001*\u0004\u0018\u00010\nH\u0002\u001a\u0010\u0010\u0014\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0010\u0010\u0015\u001a\u00020\u00072\b\u0010\t\u001a\u0004\u0018\u00010\n\u001a\u0012\u0010\u0016\u001a\u00020\u0017*\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019¨\u0006\u001a"}, d2 = {"isQualityTrialAnchor", "", "Lcom/luna/biz/playing/playpage/track/cover/CoverData;", "isEffectTrialAnchor", "isLessThanQualityTrialAnchor", "getAnchorType", "", "Lcom/luna/common/arch/anchor/AnchorViewData;", "updateAnchor2QualityTrial", BaseAd.TYPE_PLAYABLE, "Lcom/luna/common/arch/playable/TrackPlayable;", "updateAnchor2EffectTrial", "maybeUpdateAnchor2QualityEffectTrial", "Lkotlin/Pair;", "coverData", "removeQualityEffectTrialAnchor", "removeQuality", "removeEffect", "hasArtistGuardianQualityBenefit", "hasArtistGuardianAudioEffectBenefit", "buildQualityTrialViewData", "buildEffectTrialViewData", "withIncreasedTransparency", "", "percent", "", "biz-playing-impl_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCoverDataExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoverDataExt.kt\ncom/luna/biz/playing/playpage/track/cover/CoverDataExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 CompositePlayerListener.kt\ncom/luna/common/player/CompositePlayerListenerKt\n*L\n1#1,256:1\n1761#2,3:257\n1761#2,3:260\n1563#2:280\n1634#2,3:281\n1#3:263\n311#4,8:264\n311#4,8:272\n*S KotlinDebug\n*F\n+ 1 CoverDataExt.kt\ncom/luna/biz/playing/playpage/track/cover/CoverDataExtKt\n*L\n34#1:257,3\n41#1:260,3\n142#1:280\n142#1:281,3\n70#1:264,8\n89#1:272,8\n*E\n"})
public final class CoverDataExtKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ChangeQuickRedirect f164307a;

    public static final boolean i(@NotNull CoverData coverData) {
        AnchorViewData f164436e;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, (Object) null, changeQuickRedirect, true, 127789);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        List<BaseCoverPageViewData> listC = coverData.c();
        if (!(listC instanceof Collection) || !listC.isEmpty()) {
            for (BaseCoverPageViewData baseCoverPageViewData : listC) {
                CoverPageViewData coverPageViewData = baseCoverPageViewData instanceof CoverPageViewData ? (CoverPageViewData) baseCoverPageViewData : null;
                if (Intrinsics.areEqual((coverPageViewData == null || (f164436e = coverPageViewData.getF164436e()) == null) ? null : f164436e.getF176943d(), VideoAnchorType.QUALITY_TRIAL_ANCHOR.getType())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean f(@NotNull CoverData coverData) {
        AnchorViewData f164436e;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, (Object) null, changeQuickRedirect, true, 127781);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        List<BaseCoverPageViewData> listC = coverData.c();
        if (!(listC instanceof Collection) || !listC.isEmpty()) {
            for (BaseCoverPageViewData baseCoverPageViewData : listC) {
                CoverPageViewData coverPageViewData = baseCoverPageViewData instanceof CoverPageViewData ? (CoverPageViewData) baseCoverPageViewData : null;
                if (Intrinsics.areEqual((coverPageViewData == null || (f164436e = coverPageViewData.getF164436e()) == null) ? null : f164436e.getF176943d(), VideoAnchorType.EFFECT_TRIAL_ANCHOR.getType())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean h(@NotNull CoverData coverData) {
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, (Object) null, changeQuickRedirect, true, 127778);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return BooleanExtKt.isNotTrue(Boolean.valueOf(CollectionsKt___CollectionsKt.contains(QualityTrialConfig.f123879a.E(), c(coverData))));
    }

    @Nullable
    public static final String c(@NotNull CoverData coverData) {
        Object next;
        AnchorViewData f164436e;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, (Object) null, changeQuickRedirect, true, 127792);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        Iterator<T> it = coverData.c().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((BaseCoverPageViewData) next) instanceof CoverPageViewData));
        CoverPageViewData coverPageViewData = next instanceof CoverPageViewData ? (CoverPageViewData) next : null;
        if (coverPageViewData == null || (f164436e = coverPageViewData.getF164436e()) == null) {
            return null;
        }
        return f164436e.getF176943d();
    }

    public static final boolean j(@NotNull AnchorViewData anchorViewData) {
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) anchorViewData, (Object) null, changeQuickRedirect, true, 127779);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return Intrinsics.areEqual(anchorViewData.getF176943d(), VideoAnchorType.QUALITY_TRIAL_ANCHOR.getType());
    }

    public static final boolean g(@NotNull AnchorViewData anchorViewData) {
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) anchorViewData, (Object) null, changeQuickRedirect, true, 127790);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return Intrinsics.areEqual(anchorViewData.getF176943d(), VideoAnchorType.EFFECT_TRIAL_ANCHOR.getType());
    }

    @NotNull
    public static final CoverData n(@NotNull CoverData coverData, @Nullable TrackPlayable trackPlayable) {
        BaseCoverPageViewData baseCoverPageViewData;
        Object next;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, (Object) trackPlayable, (Object) null, changeQuickRedirect, true, 127782);
            if (patchProxyResultProxy.isSupported) {
                return (CoverData) patchProxyResultProxy.result;
            }
        }
        List<BaseCoverPageViewData> listC = coverData.c();
        if (listC != null) {
            Iterator<T> it = listC.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((BaseCoverPageViewData) next) instanceof CoverPageViewData));
            baseCoverPageViewData = (BaseCoverPageViewData) next;
        } else {
            baseCoverPageViewData = null;
        }
        if (!(baseCoverPageViewData instanceof CoverPageViewData)) {
            return coverData;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseCoverPageViewData baseCoverPageViewData2 : coverData.c()) {
            try {
                if (baseCoverPageViewData2 instanceof CoverPageViewData) {
                    arrayList.add(new CoverPageViewData(((CoverPageViewData) baseCoverPageViewData2).getF164435d(), b(trackPlayable)));
                } else {
                    arrayList.add(baseCoverPageViewData2);
                }
            } catch (Exception e11) {
                EnsureNotReachHereKt.ensureNotReachHere$default(e11, "CompositePlayerListener", null, 2, null);
            }
        }
        return new CoverData(arrayList, coverData.getF164305b(), false, 4, null);
    }

    @NotNull
    public static final CoverData m(@NotNull CoverData coverData, @Nullable TrackPlayable trackPlayable) {
        BaseCoverPageViewData baseCoverPageViewData;
        Object next;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, (Object) trackPlayable, (Object) null, changeQuickRedirect, true, 127785);
            if (patchProxyResultProxy.isSupported) {
                return (CoverData) patchProxyResultProxy.result;
            }
        }
        List<BaseCoverPageViewData> listC = coverData.c();
        if (listC != null) {
            Iterator<T> it = listC.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!(((BaseCoverPageViewData) next) instanceof CoverPageViewData));
            baseCoverPageViewData = (BaseCoverPageViewData) next;
        } else {
            baseCoverPageViewData = null;
        }
        if (!(baseCoverPageViewData instanceof CoverPageViewData)) {
            return coverData;
        }
        ArrayList arrayList = new ArrayList();
        for (BaseCoverPageViewData baseCoverPageViewData2 : coverData.c()) {
            try {
                if (baseCoverPageViewData2 instanceof CoverPageViewData) {
                    arrayList.add(new CoverPageViewData(((CoverPageViewData) baseCoverPageViewData2).getF164435d(), a(trackPlayable)));
                } else {
                    arrayList.add(baseCoverPageViewData2);
                }
            } catch (Exception e11) {
                EnsureNotReachHereKt.ensureNotReachHere$default(e11, "CompositePlayerListener", null, 2, null);
            }
        }
        return new CoverData(arrayList, coverData.getF164305b(), false, 4, null);
    }

    @NotNull
    public static final Pair<Boolean, CoverData> k(@NotNull CoverData coverData, @Nullable TrackPlayable trackPlayable, @NotNull CoverData coverData2) {
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, (Object) trackPlayable, (Object) coverData2, (Object) null, changeQuickRedirect, true, 127787);
            if (patchProxyResultProxy.isSupported) {
                return (Pair) patchProxyResultProxy.result;
            }
        }
        boolean zD = d(trackPlayable);
        boolean zE = e(trackPlayable);
        if ((zD && f(coverData)) || (zE && i(coverData))) {
            return TuplesKt.to(Boolean.TRUE, l(coverData, zE, zD));
        }
        if (h(coverData2)) {
            if (BooleanExtKt.isTrue(trackPlayable != null ? Boolean.valueOf(PlayingTrackExtKt.a(trackPlayable)) : null) && !zD && !f(coverData)) {
                return TuplesKt.to(Boolean.TRUE, m(coverData, trackPlayable));
            }
        }
        if (h(coverData2)) {
            if (BooleanExtKt.isTrue(trackPlayable != null ? Boolean.valueOf(PlayingTrackExtKt.b(trackPlayable, trackPlayable)) : null) && !zE && !i(coverData)) {
                return TuplesKt.to(Boolean.TRUE, n(coverData, trackPlayable));
            }
        }
        return TuplesKt.to(Boolean.FALSE, coverData);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.luna.biz.playing.playpage.track.cover.BaseCoverPageViewData] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7, types: [com.luna.biz.playing.playpage.track.cover.CoverPageViewData] */
    /* JADX WARN: Type inference failed for: r1v8, types: [com.luna.biz.playing.playpage.track.cover.CoverPageViewData] */
    private static final CoverData l(CoverData coverData, boolean z11, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) coverData, z11, z12, (Object) null, changeQuickRedirect, true, 127786);
            if (patchProxyResultProxy.isSupported) {
                return (CoverData) patchProxyResultProxy.result;
            }
        }
        List<BaseCoverPageViewData> listC = coverData.c();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listC, 10));
        Iterator it = listC.iterator();
        while (it.hasNext()) {
            ?? E = (BaseCoverPageViewData) it.next();
            if (E instanceof CoverPageViewData) {
                E = (CoverPageViewData) E;
                AnchorViewData f164436e = E.getF164436e();
                String f176943d = f164436e != null ? f164436e.getF176943d() : null;
                if ((z11 && Intrinsics.areEqual(f176943d, VideoAnchorType.QUALITY_TRIAL_ANCHOR.getType())) || (z12 && Intrinsics.areEqual(f176943d, VideoAnchorType.EFFECT_TRIAL_ANCHOR.getType()))) {
                    E = CoverPageViewData.e(E, null, null, 1, null);
                }
            }
            arrayList.add(E);
        }
        return CoverData.b(coverData, arrayList, null, false, 6, null);
    }

    private static final boolean e(TrackPlayable trackPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        Boolean boolValueOf = null;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 127780);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (iBenefitCenterC != null) {
            boolValueOf = Boolean.valueOf(IBenefitCenter.DefaultImpls.a(iBenefitCenterC, trackPlayable != null ? trackPlayable.getTrack() : null, null, 2, null));
        }
        return BooleanExtKt.isTrue(boolValueOf);
    }

    private static final boolean d(TrackPlayable trackPlayable) {
        EffectConfigData userSelectAudioEffect;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        Boolean boolValueOf = null;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 127791);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        String f184841a = (playingService == null || (userSelectAudioEffect = playingService.getUserSelectAudioEffect()) == null) ? null : userSelectAudioEffect.getF184841a();
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (iBenefitCenterC != null) {
            boolValueOf = Boolean.valueOf(iBenefitCenterC.v(trackPlayable != null ? trackPlayable.getTrack() : null, f184841a));
        }
        return BooleanExtKt.isTrue(boolValueOf);
    }

    @NotNull
    public static final AnchorViewData b(@Nullable TrackPlayable trackPlayable) {
        String string;
        Integer weakNetAnchorBackgroundColor;
        IPlayingService playingService;
        PlaySessionState playSessionSate;
        Quality f185890b;
        AudioQualityTrial audioQualityTrialN;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 127784);
            if (patchProxyResultProxy.isSupported) {
                return (AnchorViewData) patchProxyResultProxy.result;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        String strL = (iAudioTrailCenterB == null || (audioQualityTrialN = iAudioTrailCenterB.n()) == null) ? null : DateUtilKt.l(audioQualityTrialN.getF124530c());
        AudioQuality audioQualityH = (trackPlayable == null || (playSessionSate = trackPlayable.getPlaySessionSate()) == null || (f185890b = playSessionSate.getF185890b()) == null) ? null : QualityExtKt.h(f185890b);
        String qualityShortName = (audioQualityH == null || (playingService = IPlayingServiceKt.getPlayingService()) == null) ? null : playingService.getQualityShortName(audioQualityH);
        if (qualityShortName == null || qualityShortName.length() == 0) {
            string = ResourceExtKt.getString(R.string.__res_0x7f131348);
        } else {
            string = ResourceExtKt.getString(R.string.__res_0x7f131347, qualityShortName);
        }
        NetTruncatedText netTruncatedText = new NetTruncatedText(CollectionsKt__CollectionsJVMKt.listOf(string));
        int iO = o((trackPlayable == null || (weakNetAnchorBackgroundColor = trackPlayable.getWeakNetAnchorBackgroundColor()) == null) ? com.luna.common.arch.util.ResourceExtKt.b("#4D4D4D4D", 0, 1, null) : weakNetAnchorBackgroundColor.intValue(), 0.2f);
        String playableId = trackPlayable != null ? trackPlayable.getPlayableId() : null;
        Integer numValueOf = Integer.valueOf(iO);
        String type = VideoAnchorType.QUALITY_TRIAL_ANCHOR.getType();
        Boolean bool = Boolean.FALSE;
        return new AnchorViewData(playableId, netTruncatedText, numValueOf, type, null, bool, null, bool, bool, null, null, null, 1, Boolean.TRUE, Integer.valueOf(ResourceExtKt.getColor$default(R.color.__res_0x7f0608dc, null, 0, 3, null)), null, null, true, null, null, strL, null, audioQualityH != null ? audioQualityH.getLabel() : null, 20, null, null, null, 119537664, null);
    }

    @NotNull
    public static final AnchorViewData a(@Nullable TrackPlayable trackPlayable) {
        String string;
        Integer weakNetAnchorBackgroundColor;
        AudioEffectTrial audioEffectTrialA;
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) null, changeQuickRedirect, true, 127783);
            if (patchProxyResultProxy.isSupported) {
                return (AnchorViewData) patchProxyResultProxy.result;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        String strL = (iAudioTrailCenterB == null || (audioEffectTrialA = iAudioTrailCenterB.a()) == null) ? null : DateUtilKt.l(audioEffectTrialA.getF124520c());
        EffectConfigData effectConfigDataV = AudioEffectManager.f149421a.V(trackPlayable);
        String f184843c = effectConfigDataV != null ? effectConfigDataV.getF184843c() : null;
        if (f184843c == null || f184843c.length() == 0) {
            string = ResourceExtKt.getString(R.string.__res_0x7f131348);
        } else {
            string = ResourceExtKt.getString(R.string.__res_0x7f131347, f184843c);
        }
        NetTruncatedText netTruncatedText = new NetTruncatedText(CollectionsKt__CollectionsJVMKt.listOf(string));
        int iO = o((trackPlayable == null || (weakNetAnchorBackgroundColor = trackPlayable.getWeakNetAnchorBackgroundColor()) == null) ? com.luna.common.arch.util.ResourceExtKt.b("#4D4D4D4D", 0, 1, null) : weakNetAnchorBackgroundColor.intValue(), 0.2f);
        String playableId = trackPlayable != null ? trackPlayable.getPlayableId() : null;
        Integer numValueOf = Integer.valueOf(iO);
        String type = VideoAnchorType.EFFECT_TRIAL_ANCHOR.getType();
        Boolean bool = Boolean.FALSE;
        return new AnchorViewData(playableId, netTruncatedText, numValueOf, type, null, bool, null, bool, bool, null, null, null, 1, Boolean.TRUE, Integer.valueOf(ResourceExtKt.getColor$default(R.color.__res_0x7f0608dc, null, 0, 3, null)), null, null, true, null, null, strL, effectConfigDataV != null ? effectConfigDataV.getF184841a() : null, null, 20, null, null, null, 121634816, null);
    }

    public static final int o(int i11, float f11) {
        ChangeQuickRedirect changeQuickRedirect = f164307a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, f11, (Object) null, changeQuickRedirect, true, 127788);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        return (i11 & 16777215) | (RangesKt___RangesKt.coerceIn((int) (((i11 >> 24) & 255) * (1 - f11)), 0, 255) << 24);
    }
}
