package com.luna.biz.playing.common.config;

import com.bytedance.crash.dumper.Scraps;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.playing.IAudioQualityConfig;
import com.luna.common.arch.commercial.HiResQualityConfigKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.quality.QualityManager;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.config.BaseConfig;
import com.luna.common.config.DefaultConfigManager;
import com.luna.common.config.Option;
import com.luna.common.config.storage.IConfigStorage;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.logger.exception.EnsureNotReachHereKt;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\t\b\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00130\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\"\u0010\u0016\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001a\u001a\u00020\u0002H\u0014J \u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0002H\u0014J \u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\tH\u0016J\u0018\u0010\"\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\tH\u0016J\u0018\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\tH\u0017J&\u0010#\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\t2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020%H\u0002J\u0006\u0010&\u001a\u00020\u0002J\u0006\u0010'\u001a\u00020\u0002J\u000e\u0010\u001d\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020 J\u0018\u0010(\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u00022\b\b\u0002\u0010)\u001a\u00020\tJ\u0010\u0010*\u001a\u00020\u001c2\b\u0010+\u001a\u0004\u0018\u00010\u0002J\b\u0010\u001d\u001a\u00020\u0002H\u0017J\b\u0010,\u001a\u00020\u0002H\u0002J\b\u0010-\u001a\u00020\u0002H\u0002J\b\u0010.\u001a\u00020\u0002H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0002X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/luna/biz/playing/common/config/AudioQualityConfig;", "Lcom/luna/common/config/BaseConfig;", "Lcom/luna/common/arch/playable/AudioQuality;", "Lcom/luna/biz/playing/IAudioQualityConfig;", "<init>", "()V", "starGuardianLogger", "Lcom/luna/common/logger/HostLogger;", "isUserChooseChange", "", "()Z", "setUserChooseChange", "(Z)V", "hasReadDiskCache", "getHasReadDiskCache", "setHasReadDiskCache", "mTmpAudioQuality", "candidates", "", "Lcom/luna/common/config/Option;", "description", "", "readValueFromStorage", Scraps.STORAGE, "Lcom/luna/common/config/storage/IConfigStorage;", "key", "default", "writeValueToStorage", "", "value", "setValue", "track", "Lcom/luna/common/arch/db/entity/Track;", "needNotifyChange", "setStoredValue", "updateValue", "currentValue", "Lkotlin/Function0;", "storedValue", "globalValue", "resolveValueForEntitlement", "hasPurchased", "updateTmpAudioQuality", "tmpAudioQuality", "valueWithoutTrackContext", "rawValue", "storedConfigValue", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAudioQualityConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioQualityConfig.kt\ncom/luna/biz/playing/common/config/AudioQualityConfig\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 4 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,217:1\n1563#2:218\n1634#2,3:219\n29#3:222\n30#3:231\n29#3:232\n30#3:241\n29#3:242\n30#3:251\n181#4,8:223\n181#4,8:233\n181#4,8:243\n*S KotlinDebug\n*F\n+ 1 AudioQualityConfig.kt\ncom/luna/biz/playing/common/config/AudioQualityConfig\n*L\n65#1:218\n65#1:219,3\n130#1:222\n130#1:231\n142#1:232\n142#1:241\n148#1:242\n148#1:251\n130#1:223,8\n142#1:233,8\n148#1:243,8\n*E\n"})
public final class AudioQualityConfig extends BaseConfig<AudioQuality> implements IAudioQualityConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final AudioQualityConfig f149372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private static final HostLogger f149373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f149374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static boolean f149375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private static volatile AudioQuality f149376e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ChangeQuickRedirect f149377f;

    @Override // com.luna.common.config.BaseConfig, com.luna.common.config.Config
    @NotNull
    public String description() {
        return "音频音质";
    }

    private AudioQualityConfig() {
        super("audio_quality", AudioQuality.INSTANCE.a(), true, DefaultConfigManager.INSTANCE);
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 88220).isSupported;
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 88217).isSupported) {
            f149372a = new AudioQualityConfig();
            f149373b = new HostLogger("StarGuardianBenefit", "AudioQualityConfig");
        }
    }

    @Override // com.luna.common.config.Config
    @NotNull
    public List<Option<AudioQuality>> candidates() {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 88216);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        Map<AudioQuality, String> mapC = QualityManager.f180902a.c();
        AudioQuality[] audioQualityArr = new AudioQuality[7];
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        audioQualityArr[0] = companion.a();
        audioQualityArr[1] = companion.f();
        audioQualityArr[2] = !HiResQualityConfigKt.a().getF177240b() ? companion.c() : null;
        audioQualityArr[3] = companion.b();
        audioQualityArr[4] = companion.e();
        audioQualityArr[5] = SpatialQualityConfig.f177253a.F() ? companion.g() : null;
        audioQualityArr[6] = HiResQualityConfigKt.a().getF177239a() ? companion.d() : null;
        List<AudioQuality> listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) audioQualityArr);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOfNotNull, 10));
        for (AudioQuality audioQuality : listListOfNotNull) {
            String str = (String) EnsureNotReachHereKt.ensureNotNull(mapC.get(audioQuality), audioQuality + " has no title mapped");
            if (str == null) {
                str = "";
            }
            arrayList.add(new Option(str, audioQuality));
        }
        return arrayList;
    }

    @Override // com.luna.common.config.BaseConfig
    @Nullable
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public AudioQuality readValueFromStorage(@NotNull IConfigStorage iConfigStorage, @NotNull String str, @NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iConfigStorage, (Object) str, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 88212);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        return AudioQuality.INSTANCE.h(iConfigStorage.getString(str, audioQuality.getLabel()));
    }

    @Override // com.luna.common.config.BaseConfig
    /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
    public void writeValueToStorage(@NotNull IConfigStorage iConfigStorage, @NotNull String str, @NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iConfigStorage, (Object) str, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 88215).isSupported) {
            iConfigStorage.putString(str, audioQuality.getLabel());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioQuality M(Track track) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect, true, 88210);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        return f149372a.S(track);
    }

    @Override // com.luna.biz.playing.IAudioQualityConfig
    public void s(@NotNull final Track track, @NotNull AudioQuality audioQuality, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) track, (Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 88211).isSupported) {
            Q(audioQuality, z11, new Function0() { // from class: com.luna.biz.playing.common.config.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AudioQualityConfig.M(track);
                }
            });
        }
    }

    @Override // com.luna.biz.playing.IAudioQualityConfig
    public void o(@NotNull AudioQuality audioQuality, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 88204).isSupported) {
            Q(audioQuality, z11, new AudioQualityConfig$setStoredValue$1(this));
        }
    }

    @Override // com.luna.common.config.BaseConfig, com.luna.common.config.Config
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use setValue(track, value, needNotifyChange) for playback, or setStoredValue(value, needNotifyChange) for storage.")
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public void setValue(@NotNull AudioQuality audioQuality, boolean z11) {
        o(audioQuality, z11);
    }

    private final void Q(AudioQuality audioQuality, boolean z11, Function0<AudioQuality> function0) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, z11, (Object) function0, (Object) this, changeQuickRedirect, false, 88209).isSupported) {
            AudioQuality audioQualityInvoke = function0.invoke();
            super.setValue(audioQuality, false);
            f149374c = true;
            f149376e = null;
            AudioQuality audioQualityInvoke2 = function0.invoke();
            if (z11) {
                maybeNotifyListener(audioQualityInvoke, audioQualityInvoke2);
            }
        }
    }

    @NotNull
    public final AudioQuality O() {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 88208);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        return N();
    }

    @NotNull
    public final AudioQuality G() {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 88206);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        return T();
    }

    @NotNull
    public final AudioQuality S(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) this, changeQuickRedirect, false, 88205);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        if (TrackExtKt.hasPurchased(track)) {
            AudioQuality audioQualityO = O();
            HostLogger hostLogger = f149373b;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("value(track) keep stored quality by purchase, trackId=" + track.getId() + ", result=" + audioQualityO);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("value(track) keep stored quality by purchase, trackId=" + track.getId() + ", result=" + audioQualityO);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            return audioQualityO;
        }
        AudioQuality audioQualityH = H();
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.F(track, QualityExtKt.j(audioQualityH, false))) : null)) {
            HostLogger hostLogger2 = f149373b;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger2.buildTag(tag2);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("value(track) keep raw quality by artist guardian, trackId=" + track.getId() + ", rawValue=" + audioQualityH);
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger2.getHostName());
                    sb5.append("-> ");
                    sb5.append("value(track) keep raw quality by artist guardian, trackId=" + track.getId() + ", rawValue=" + audioQualityH);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
                }
            }
            return audioQualityH;
        }
        AudioQuality audioQualityT = T();
        HostLogger hostLogger3 = f149373b;
        String tag3 = hostLogger3.getTag();
        LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
        if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger3.ensureLoggerInited()) {
                String strBuildTag3 = lazyLogger3.buildTag(tag3);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(hostLogger3.getHostName());
                sb6.append("-> ");
                sb6.append("value(track) fallback global quality, trackId=" + track.getId() + ", rawValue=" + audioQualityH + ", result=" + audioQualityT);
                ALog.i(strBuildTag3, sb6.toString());
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(hostLogger3.getHostName());
                sb7.append("-> ");
                sb7.append("value(track) fallback global quality, trackId=" + track.getId() + ", rawValue=" + audioQualityH + ", result=" + audioQualityT);
                lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag3, sb7.toString()));
            }
        }
        return audioQualityT;
    }

    public static /* synthetic */ AudioQuality K(AudioQualityConfig audioQualityConfig, AudioQuality audioQuality, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return audioQualityConfig.J(audioQuality, z11);
    }

    @NotNull
    public final AudioQuality J(@NotNull AudioQuality audioQuality, boolean z11) {
        boolean zContains;
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 88218);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        if (z11) {
            return audioQuality;
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        List<AudioQuality> listP = iBenefitCenterC != null ? iBenefitCenterC.p() : null;
        if (listP == null || listP.isEmpty()) {
            IBenefitCenter iBenefitCenterC2 = IEntitlementServiceKt.c();
            zContains = BooleanExtKt.isTrue(iBenefitCenterC2 != null ? Boolean.valueOf(iBenefitCenterC2.S(audioQuality)) : null);
        } else {
            zContains = listP.contains(audioQuality);
        }
        return !zContains ? AudioQuality.INSTANCE.a() : audioQuality;
    }

    public final void P(@Nullable AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 88214).isSupported) && !Intrinsics.areEqual(audioQuality, f149376e)) {
            AudioQuality audioQualityT = T();
            f149376e = audioQuality;
            maybeNotifyListener(audioQualityT, T());
        }
    }

    @Override // com.luna.common.config.BaseConfig, com.luna.common.config.Config
    @Deprecated(level = DeprecationLevel.ERROR, message = "Use value(track) for playback, globalValue() for global entitlement, or storedValue() for raw user selection.")
    @NotNull
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public AudioQuality value() {
        return T();
    }

    private final AudioQuality T() {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 88213);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        return K(this, H(), false, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioQuality H() {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 88207);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        AudioQuality audioQuality = f149376e;
        return audioQuality != null ? audioQuality : N();
    }

    private final AudioQuality N() {
        ChangeQuickRedirect changeQuickRedirect = f149377f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 88219);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        AudioQuality audioQuality = (AudioQuality) super.value();
        if (!f149375d) {
            f149375d = true;
            f149374c = getStorageValue() != null;
        }
        return audioQuality;
    }
}
