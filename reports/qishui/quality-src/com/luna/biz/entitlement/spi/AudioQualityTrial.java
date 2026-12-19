package com.luna.biz.entitlement.spi;

import androidx.collection.b;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.luna.common.arch.playable.AudioQuality;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b \n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0005HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\t\u0010'\u001a\u00020\bHÆ\u0003J\t\u0010(\u001a\u00020\bHÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u0011\u0010*\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\rHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u000fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u000fHÆ\u0003J}\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000fHÆ\u0001J\u0013\u0010/\u001a\u0002002\b\u00101\u001a\u0004\u0018\u000102HÖ\u0003J\t\u00103\u001a\u00020\bHÖ\u0001J\t\u00104\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010!R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!¨\u00065"}, d2 = {"Lcom/luna/biz/entitlement/spi/AudioQualityTrial;", "Lcom/luna/biz/entitlement/spi/AudioActivityTrial;", "status", "Lcom/luna/biz/entitlement/spi/AudioActivityTrialStatus;", "leftTime", "", "expireTime", "used", "", "quota", GearStrategyConsts.EV_QUALITY, "Lcom/luna/common/arch/playable/AudioQuality;", "allQualities", "", "key", "", "scene", "benefitType", "<init>", "(Lcom/luna/biz/entitlement/spi/AudioActivityTrialStatus;JJIILcom/luna/common/arch/playable/AudioQuality;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getStatus", "()Lcom/luna/biz/entitlement/spi/AudioActivityTrialStatus;", "getLeftTime", "()J", "getExpireTime", "getUsed", "()I", "getQuota", "getQuality", "()Lcom/luna/common/arch/playable/AudioQuality;", "getAllQualities", "()Ljava/util/List;", "getKey", "()Ljava/lang/String;", "getScene", "getBenefitType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "", TTDownloadField.TT_HASHCODE, "toString", "biz-entitlement-api_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class AudioQualityTrial extends AudioActivityTrial {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static ChangeQuickRedirect f124528l;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final AudioActivityTrialStatus f124529b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f124530c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f124531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f124532e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f124533f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final AudioQuality f124534g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private final List<AudioQuality> f124535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final String f124536i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final String f124537j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private final String f124538k;

    public boolean equals(@Nullable Object other) {
        ChangeQuickRedirect changeQuickRedirect = f124528l;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 42085);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudioQualityTrial)) {
            return false;
        }
        AudioQualityTrial audioQualityTrial = (AudioQualityTrial) other;
        return this.f124529b == audioQualityTrial.f124529b && this.f124530c == audioQualityTrial.f124530c && this.f124531d == audioQualityTrial.f124531d && this.f124532e == audioQualityTrial.f124532e && this.f124533f == audioQualityTrial.f124533f && Intrinsics.areEqual(this.f124534g, audioQualityTrial.f124534g) && Intrinsics.areEqual(this.f124535h, audioQualityTrial.f124535h) && Intrinsics.areEqual(this.f124536i, audioQualityTrial.f124536i) && Intrinsics.areEqual(this.f124537j, audioQualityTrial.f124537j) && Intrinsics.areEqual(this.f124538k, audioQualityTrial.f124538k);
    }

    public int hashCode() {
        ChangeQuickRedirect changeQuickRedirect = f124528l;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, TTVideoEngineInterface.PLAYER_OPTION_IGNORE_WAVE_LENGTH);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        int iHashCode = ((((((((this.f124529b.hashCode() * 31) + b.a(this.f124530c)) * 31) + b.a(this.f124531d)) * 31) + this.f124532e) * 31) + this.f124533f) * 31;
        AudioQuality audioQuality = this.f124534g;
        int iHashCode2 = (iHashCode + (audioQuality == null ? 0 : audioQuality.hashCode())) * 31;
        List<AudioQuality> list = this.f124535h;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.f124536i;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f124537j;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f124538k;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        ChangeQuickRedirect changeQuickRedirect = f124528l;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 42087);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return "AudioQualityTrial(status=" + this.f124529b + ", leftTime=" + this.f124530c + ", expireTime=" + this.f124531d + ", used=" + this.f124532e + ", quota=" + this.f124533f + ", quality=" + this.f124534g + ", allQualities=" + this.f124535h + ", key=" + this.f124536i + ", scene=" + this.f124537j + ", benefitType=" + this.f124538k + ')';
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    public final AudioActivityTrialStatus getF124529b() {
        return this.f124529b;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final long getF124530c() {
        return this.f124530c;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final long getF124531d() {
        return this.f124531d;
    }

    @Nullable
    /* JADX INFO: renamed from: f, reason: from getter */
    public final AudioQuality getF124534g() {
        return this.f124534g;
    }

    @Nullable
    public final List<AudioQuality> a() {
        return this.f124535h;
    }

    @Nullable
    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getF124536i() {
        return this.f124536i;
    }

    @Nullable
    /* JADX INFO: renamed from: g, reason: from getter */
    public final String getF124537j() {
        return this.f124537j;
    }

    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getF124538k() {
        return this.f124538k;
    }

    public AudioQualityTrial(@NotNull AudioActivityTrialStatus audioActivityTrialStatus, long j11, long j12, int i11, int i12, @Nullable AudioQuality audioQuality, @Nullable List<AudioQuality> list, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        super(null);
        ChangeQuickRedirect changeQuickRedirect = f124528l;
        if (changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{audioActivityTrialStatus, new Long(j11), new Long(j12), new Integer(i11), new Integer(i12), audioQuality, list, str, str2, str3}, (Object) this, changeQuickRedirect, false, 42086).isSupported) {
            this.f124529b = audioActivityTrialStatus;
            this.f124530c = j11;
            this.f124531d = j12;
            this.f124532e = i11;
            this.f124533f = i12;
            this.f124534g = audioQuality;
            this.f124535h = list;
            this.f124536i = str;
            this.f124537j = str2;
            this.f124538k = str3;
        }
    }
}
