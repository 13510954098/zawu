package com.luna.biz.playing.quality;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.common.arch.commercial.HiResQualityConfigKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.preload.PreloadQualityExponent;
import com.luna.common.arch.playable.quality.IQualityManager;
import com.luna.common.arch.playable.quality.MsgType;
import com.luna.common.logger.exception.EnsureNotReachHereKt;
import com.luna.common.logger.exception.ILunaEnsureManager;
import com.luna.common.player.quality.Quality;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.music.R;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0016J\u000e\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u0016J\u0014\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\nH\u0016J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\bH\u0016J\u0014\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\nH\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\nH\u0016J\u0014\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\f0\nH\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0011\u001a\u0004\u0018\u00010\bH\u0016J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\b2\u0006\u0010\r\u001a\u00020\u0006H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\bH\u0016J\u001a\u0010\u0018\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0018\u0010\u001b\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0010H\u0016J\b\u0010\u001d\u001a\u00020\fH\u0002J\u000e\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u0005H\u0016¨\u0006 "}, d2 = {"Lcom/luna/biz/playing/quality/QualityManagerImpl;", "Lcom/luna/common/arch/playable/quality/IQualityManager;", "<init>", "()V", "getValidQuality", "", "Lcom/luna/common/player/quality/Quality;", "getValidAudioQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "getAudioQualityDowngradeMap", "", "getAudioQualityLogLevel", "", GearStrategyConsts.EV_QUALITY, "getDownloadQuality2TitleMap", "canShowInDownloadDialog", "", "audioQuality", "getPlayQuality2TitleMap", "getPlayQuality2AbbrTitleMap", "getAudioQualityIconResId", "", "convertToAudioQuality", "canPlayWithAudioEffect", "getPlayWithAudioEffectToastMsg", "msgType", "Lcom/luna/common/arch/playable/quality/MsgType;", "convertToQuality", "isVip", "getSpatialQualityText", "getPreloadQualityExponent", "Lcom/luna/common/arch/playable/preload/PreloadQualityExponent;", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class QualityManagerImpl implements IQualityManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ChangeQuickRedirect f166577a;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 132976).isSupported) {
                int[] iArr = new int[Quality.values().length];
                try {
                    iArr[Quality.HIRES.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[Quality.SPATIAL.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[Quality.LOSSLESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[Quality.HIGHEST.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[Quality.HIGHER.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[Quality.MEDIUM.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[Quality.ORIGINAL.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[Quality.HIGHERER.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[Quality.LOW.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[Quality.LOWER.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[Quality.LOWEST.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[Quality.UNKNOWN.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[MsgType.values().length];
                try {
                    iArr2[MsgType.QUALITY_TO_EFFECT.ordinal()] = 1;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr2[MsgType.EFFECT_TO_QUALITY.ordinal()] = 2;
                } catch (NoSuchFieldError unused14) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }
    }

    public QualityManagerImpl() {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 132991).isSupported;
        }
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public List<Quality> b() {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132985);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        Quality[] qualityArr = new Quality[6];
        qualityArr[0] = HiResQualityConfigKt.a().getF177239a() ? Quality.HIRES : null;
        qualityArr[1] = SpatialQualityConfig.f177253a.F() ? Quality.SPATIAL : null;
        qualityArr[2] = Quality.LOSSLESS;
        qualityArr[3] = Quality.HIGHEST;
        qualityArr[4] = Quality.HIGHER;
        qualityArr[5] = Quality.MEDIUM;
        return CollectionsKt__CollectionsKt.listOfNotNull((Object[]) qualityArr);
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public List<AudioQuality> e() {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132980);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        AudioQuality[] audioQualityArr = new AudioQuality[7];
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        audioQualityArr[0] = companion.a();
        audioQualityArr[1] = HiResQualityConfigKt.a().getF177239a() ? companion.d() : null;
        audioQualityArr[2] = SpatialQualityConfig.f177253a.F() ? companion.g() : null;
        audioQualityArr[3] = companion.e();
        audioQualityArr[4] = companion.b();
        audioQualityArr[5] = companion.c();
        audioQualityArr[6] = companion.f();
        return CollectionsKt__CollectionsKt.listOfNotNull((Object[]) audioQualityArr);
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public Map<AudioQuality, AudioQuality> f() {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132987);
            if (patchProxyResultProxy.isSupported) {
                return (Map) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        return MapsKt__MapsKt.mapOf(TuplesKt.to(companion.d(), companion.g()), TuplesKt.to(companion.g(), companion.e()), TuplesKt.to(companion.e(), companion.b()), TuplesKt.to(companion.b(), companion.c()), TuplesKt.to(companion.c(), companion.f()), TuplesKt.to(companion.f(), companion.f()));
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @Nullable
    public String h(@Nullable AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 132977);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        return (String) MapsKt__MapsKt.mapOf(TuplesKt.to(companion.d(), "7"), TuplesKt.to(companion.g(), "6"), TuplesKt.to(companion.e(), "5"), TuplesKt.to(companion.b(), "4"), TuplesKt.to(companion.c(), "3"), TuplesKt.to(companion.f(), "2"), TuplesKt.to(companion.a(), "1")).get(audioQuality);
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public Map<AudioQuality, String> l() {
        String string;
        String string2;
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132981);
            if (patchProxyResultProxy.isSupported) {
                return (Map) patchProxyResultProxy.result;
            }
        }
        Pair[] pairArr = new Pair[6];
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        pairArr[0] = TuplesKt.to(companion.f(), ResourceExtKt.getString(R.string.__res_0x7f131110));
        AudioQuality audioQualityC = companion.c();
        if (HiResQualityConfigKt.a().getF177240b()) {
            string = ResourceExtKt.getString(R.string.__res_0x7f131110);
        } else {
            string = ResourceExtKt.getString(R.string.__res_0x7f13110b);
        }
        pairArr[1] = TuplesKt.to(audioQualityC, string);
        pairArr[2] = TuplesKt.to(companion.b(), ResourceExtKt.getString(R.string.__res_0x7f13110a));
        AudioQuality audioQualityE = companion.e();
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (iBenefitCenterC != null && iBenefitCenterC.d()) {
            z11 = true;
        }
        if (z11) {
            string2 = ResourceExtKt.getString(R.string.__res_0x7f13110e);
        } else {
            string2 = ResourceExtKt.getString(R.string.__res_0x7f13110d);
        }
        pairArr[3] = TuplesKt.to(audioQualityE, string2);
        pairArr[4] = TuplesKt.to(companion.g(), o());
        pairArr[5] = TuplesKt.to(companion.d(), ResourceExtKt.getString(R.string.__res_0x7f13110c));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    public boolean m(@NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 132988);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.d())) {
            return false;
        }
        if (Intrinsics.areEqual(audioQuality, companion.g())) {
            return SpatialQualityConfig.f177253a.F();
        }
        if (!Intrinsics.areEqual(audioQuality, companion.e()) && !Intrinsics.areEqual(audioQuality, companion.b())) {
            if (Intrinsics.areEqual(audioQuality, companion.c())) {
                if (HiResQualityConfigKt.a().getF177240b()) {
                    return false;
                }
            } else if (!Intrinsics.areEqual(audioQuality, companion.f())) {
                EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalArgumentException("not support audio quality: " + audioQuality), (ILunaEnsureManager) null, 1, (Object) null);
            }
        }
        return true;
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public Map<AudioQuality, String> c() {
        String string;
        String string2;
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132990);
            if (patchProxyResultProxy.isSupported) {
                return (Map) patchProxyResultProxy.result;
            }
        }
        Pair[] pairArr = new Pair[7];
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        pairArr[0] = TuplesKt.to(companion.a(), ResourceExtKt.getString(R.string.__res_0x7f131109));
        AudioQuality audioQualityE = companion.e();
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (iBenefitCenterC != null && iBenefitCenterC.d()) {
            z11 = true;
        }
        if (z11) {
            string = ResourceExtKt.getString(R.string.__res_0x7f13110e);
        } else {
            string = ResourceExtKt.getString(R.string.__res_0x7f13110d);
        }
        pairArr[1] = TuplesKt.to(audioQualityE, string);
        pairArr[2] = TuplesKt.to(companion.b(), ResourceExtKt.getString(R.string.__res_0x7f13110a));
        AudioQuality audioQualityC = companion.c();
        if (HiResQualityConfigKt.a().getF177240b()) {
            string2 = ResourceExtKt.getString(R.string.__res_0x7f131110);
        } else {
            string2 = ResourceExtKt.getString(R.string.__res_0x7f13110b);
        }
        pairArr[3] = TuplesKt.to(audioQualityC, string2);
        pairArr[4] = TuplesKt.to(companion.f(), ResourceExtKt.getString(R.string.__res_0x7f131110));
        pairArr[5] = TuplesKt.to(companion.g(), o());
        pairArr[6] = TuplesKt.to(companion.d(), ResourceExtKt.getString(R.string.__res_0x7f13110c));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public Map<AudioQuality, String> a() {
        String string;
        String string2;
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132978);
            if (patchProxyResultProxy.isSupported) {
                return (Map) patchProxyResultProxy.result;
            }
        }
        Pair[] pairArr = new Pair[6];
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        pairArr[0] = TuplesKt.to(companion.f(), ResourceExtKt.getString(R.string.__res_0x7f131345));
        AudioQuality audioQualityC = companion.c();
        if (HiResQualityConfigKt.a().getF177240b()) {
            string = ResourceExtKt.getString(R.string.__res_0x7f131345);
        } else {
            string = ResourceExtKt.getString(R.string.__res_0x7f131340);
        }
        pairArr[1] = TuplesKt.to(audioQualityC, string);
        pairArr[2] = TuplesKt.to(companion.b(), ResourceExtKt.getString(R.string.__res_0x7f131341));
        AudioQuality audioQualityE = companion.e();
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (iBenefitCenterC != null && iBenefitCenterC.d()) {
            z11 = true;
        }
        if (z11) {
            string2 = ResourceExtKt.getString(R.string.__res_0x7f131344);
        } else {
            string2 = ResourceExtKt.getString(R.string.__res_0x7f131343);
        }
        pairArr[3] = TuplesKt.to(audioQualityE, string2);
        pairArr[4] = TuplesKt.to(companion.g(), ResourceExtKt.getString(R.string.__res_0x7f131346));
        pairArr[5] = TuplesKt.to(companion.d(), ResourceExtKt.getString(R.string.__res_0x7f131342));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    public int d(@Nullable AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 132984);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        AudioQuality audioQualityI = audioQuality != null ? QualityExtKt.i(audioQuality) : null;
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQualityI, companion.e())) {
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            if (iBenefitCenterC != null && iBenefitCenterC.d()) {
                z11 = true;
            }
            return z11 ? R.string.__res_0x7f130ca0 : R.string.__res_0x7f130c14;
        }
        if (Intrinsics.areEqual(audioQualityI, companion.b())) {
            return R.string.__res_0x7f130c93;
        }
        if (Intrinsics.areEqual(audioQualityI, companion.c())) {
            return R.string.__res_0x7f130c5c;
        }
        if (Intrinsics.areEqual(audioQualityI, companion.f())) {
            return R.string.__res_0x7f130c9e;
        }
        if (Intrinsics.areEqual(audioQualityI, companion.a())) {
            return R.string.__res_0x7f130c1d;
        }
        if (Intrinsics.areEqual(audioQualityI, companion.g())) {
            return R.string.__res_0x7f130c9d;
        }
        return Intrinsics.areEqual(audioQualityI, companion.d()) ? R.string.__res_0x7f130c5b : R.string.__res_0x7f130bdd;
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @Nullable
    public AudioQuality g(@NotNull Quality quality) {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) quality, (Object) this, changeQuickRedirect, false, 132992);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        switch (WhenMappings.$EnumSwitchMapping$0[quality.ordinal()]) {
            case 1:
                return AudioQuality.INSTANCE.d();
            case 2:
                return AudioQuality.INSTANCE.g();
            case 3:
                return AudioQuality.INSTANCE.e();
            case 4:
                return AudioQuality.INSTANCE.b();
            case 5:
                return AudioQuality.INSTANCE.c();
            case 6:
                return AudioQuality.INSTANCE.f();
            case 7:
            case 8:
                return null;
            case 9:
            case 10:
            case 11:
            case 12:
                EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalArgumentException(quality + " is invalid"), (ILunaEnsureManager) null, 1, (Object) null);
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    public boolean k(@NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 132983);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.a()) || Intrinsics.areEqual(audioQuality, companion.e()) || Intrinsics.areEqual(audioQuality, companion.b()) || Intrinsics.areEqual(audioQuality, companion.c()) || Intrinsics.areEqual(audioQuality, companion.f())) {
            return true;
        }
        if (Intrinsics.areEqual(audioQuality, companion.d()) || Intrinsics.areEqual(audioQuality, companion.g())) {
            return false;
        }
        EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalArgumentException("quality is invalid"), (ILunaEnsureManager) null, 1, (Object) null);
        return false;
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @Nullable
    public String i(@NotNull AudioQuality audioQuality, @NotNull MsgType msgType) {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) msgType, (Object) this, changeQuickRedirect, false, 132982);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.a()) || Intrinsics.areEqual(audioQuality, companion.e()) || Intrinsics.areEqual(audioQuality, companion.b()) || Intrinsics.areEqual(audioQuality, companion.c()) || Intrinsics.areEqual(audioQuality, companion.f())) {
            return null;
        }
        if (Intrinsics.areEqual(audioQuality, companion.g())) {
            int i11 = WhenMappings.$EnumSwitchMapping$1[msgType.ordinal()];
            if (i11 == 1) {
                return "为保证听歌体验，音效暂不支持全景声叠加播放";
            }
            if (i11 == 2) {
                return "为保证听歌体验，全景声暂不支持叠加音效播放";
            }
            throw new NoWhenBranchMatchedException();
        }
        if (!Intrinsics.areEqual(audioQuality, companion.d())) {
            EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalArgumentException("quality is invalid"), (ILunaEnsureManager) null, 1, (Object) null);
            return null;
        }
        int i12 = WhenMappings.$EnumSwitchMapping$1[msgType.ordinal()];
        if (i12 == 1) {
            return "为保证听歌体验，音效暂不支持录音室叠加播放";
        }
        if (i12 == 2) {
            return "为保证听歌体验，录音室暂不支持叠加音效播放";
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public Quality j(@NotNull AudioQuality audioQuality, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 132986);
            if (patchProxyResultProxy.isSupported) {
                return (Quality) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.a())) {
            return QualityManagerImplKt.b(z11, null, 2, null);
        }
        if (Intrinsics.areEqual(audioQuality, companion.b())) {
            return Quality.HIGHEST;
        }
        if (Intrinsics.areEqual(audioQuality, companion.c())) {
            return Quality.HIGHER;
        }
        if (Intrinsics.areEqual(audioQuality, companion.f())) {
            return Quality.MEDIUM;
        }
        if (Intrinsics.areEqual(audioQuality, companion.e())) {
            return Quality.LOSSLESS;
        }
        if (Intrinsics.areEqual(audioQuality, companion.g())) {
            return Quality.SPATIAL;
        }
        if (Intrinsics.areEqual(audioQuality, companion.d())) {
            return Quality.HIRES;
        }
        EnsureNotReachHereKt.ensureNotReachHere$default(new IllegalArgumentException(audioQuality + " is invalid"), (ILunaEnsureManager) null, 1, (Object) null);
        return Quality.MEDIUM;
    }

    private final String o() {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132979);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return SpatialQualityConfig.f177253a.M();
    }

    @Override // com.luna.common.arch.playable.quality.IQualityManager
    @NotNull
    public List<PreloadQualityExponent> n() {
        ChangeQuickRedirect changeQuickRedirect = f166577a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 132989);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new PreloadQualityExponent[]{new PreloadQualityExponent(CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{companion.e().getLabel(), companion.g().getLabel(), companion.d().getLabel()}), 4), new PreloadQualityExponent(CollectionsKt__CollectionsJVMKt.listOf(companion.b().getLabel()), 2), new PreloadQualityExponent(CollectionsKt__CollectionsJVMKt.listOf(companion.c().getLabel()), 1), new PreloadQualityExponent(CollectionsKt__CollectionsJVMKt.listOf(companion.f().getLabel()), 0)});
    }
}
