package com.luna.biz.entitlement.ext;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelEffectScene;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelQualityScene;
import com.luna.biz.entitlement.scene.panel.IEntitlementPanelScene;
import com.luna.biz.entitlement.spi.AudioActivityTrialStatus;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.common.tea.EventContext;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u001c\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u001e\u0010\b\u001a\u00020\u0003*\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\u0012\u0010\n\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005\u001a\u001e\u0010\u0002\u001a\u00020\u0003*\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u001a\f\u0010\r\u001a\u00020\u0007*\u00020\u000eH\u0002\u001a\f\u0010\r\u001a\u00020\u0007*\u00020\u000fH\u0002\u001a\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"AUDIO_ACTIVITY_KEY_EVENT_PARAM", "", "appendAudioActivityKeyIfNeeded", "Lcom/luna/common/tea/EventContext;", "activityType", "", "useAsFromAction", "", "appendAudioActivityKey", "activityKey", "appendActiveAudioTrialAttribution", "panelScene", "Lcom/luna/biz/entitlement/scene/panel/IEntitlementPanelScene;", "isAttributable", "Lcom/luna/biz/entitlement/spi/AudioQualityTrial;", "Lcom/luna/biz/entitlement/spi/AudioEffectTrial;", "isAudioActivityAttributable", "status", "Lcom/luna/biz/entitlement/spi/AudioActivityTrialStatus;", "leftTime", "", "biz-entitlement-api_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAudioActivityEventExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioActivityEventExt.kt\ncom/luna/biz/entitlement/ext/AudioActivityEventExtKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,108:1\n1#2:109\n*E\n"})
public final class AudioActivityEventExtKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ChangeQuickRedirect f124348a;

    public static /* synthetic */ EventContext e(EventContext eventContext, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = false;
        }
        return c(eventContext, i11, z11);
    }

    @NotNull
    public static final EventContext c(@NotNull EventContext eventContext, int i11, boolean z11) {
        AudioQualityTrial audioQualityTrialN;
        IAudioTrailCenter iAudioTrailCenterB;
        AudioEffectTrial audioEffectTrialA;
        ChangeQuickRedirect changeQuickRedirect = f124348a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) eventContext, i11, z11, (Object) null, changeQuickRedirect, true, 41596);
            if (patchProxyResultProxy.isSupported) {
                return (EventContext) patchProxyResultProxy.result;
            }
        }
        String f124536i = null;
        if (i11 == 1) {
            IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB2 != null && (audioQualityTrialN = iAudioTrailCenterB2.n()) != null) {
                if (!h(audioQualityTrialN)) {
                    audioQualityTrialN = null;
                }
                if (audioQualityTrialN != null) {
                    f124536i = audioQualityTrialN.getF124536i();
                }
            }
        } else if (i11 == 2 && (iAudioTrailCenterB = IEntitlementServiceKt.b()) != null && (audioEffectTrialA = iAudioTrailCenterB.a()) != null) {
            if (!g(audioEffectTrialA)) {
                audioEffectTrialA = null;
            }
            if (audioEffectTrialA != null) {
                f124536i = audioEffectTrialA.getF124525h();
            }
        }
        b(eventContext, f124536i, z11);
        return eventContext;
    }

    @NotNull
    public static final EventContext b(@NotNull EventContext eventContext, @Nullable String str, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f124348a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) eventContext, (Object) str, z11, (Object) null, changeQuickRedirect, true, 41594);
            if (patchProxyResultProxy.isSupported) {
                return (EventContext) patchProxyResultProxy.result;
            }
        }
        if (!(str == null || StringsKt__StringsKt.isBlank(str))) {
            eventContext.update("activity_key", str);
            if (z11) {
                eventContext.update("from_action", str);
            }
        }
        return eventContext;
    }

    @NotNull
    public static final EventContext a(@NotNull EventContext eventContext, int i11) {
        AudioQualityTrial audioQualityTrialN;
        IAudioTrailCenter iAudioTrailCenterB;
        AudioEffectTrial audioEffectTrialA;
        ChangeQuickRedirect changeQuickRedirect = f124348a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) eventContext, i11, (Object) null, changeQuickRedirect, true, 41597);
            if (patchProxyResultProxy.isSupported) {
                return (EventContext) patchProxyResultProxy.result;
            }
        }
        boolean z11 = false;
        String f124536i = null;
        if (i11 == 1) {
            IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB2 != null && (audioQualityTrialN = iAudioTrailCenterB2.n()) != null) {
                if (audioQualityTrialN.getF124529b() == AudioActivityTrialStatus.IN_USE && audioQualityTrialN.getF124530c() > 0) {
                    z11 = true;
                }
                if (!z11) {
                    audioQualityTrialN = null;
                }
                if (audioQualityTrialN != null) {
                    f124536i = audioQualityTrialN.getF124536i();
                }
            }
        } else if (i11 == 2 && (iAudioTrailCenterB = IEntitlementServiceKt.b()) != null && (audioEffectTrialA = iAudioTrailCenterB.a()) != null) {
            if (audioEffectTrialA.getF124519b() == AudioActivityTrialStatus.IN_USE && audioEffectTrialA.getF124520c() > 0) {
                z11 = true;
            }
            if (!z11) {
                audioEffectTrialA = null;
            }
            if (audioEffectTrialA != null) {
                f124536i = audioEffectTrialA.getF124525h();
            }
        }
        b(eventContext, f124536i, true);
        return eventContext;
    }

    public static /* synthetic */ EventContext f(EventContext eventContext, IEntitlementPanelScene iEntitlementPanelScene, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return d(eventContext, iEntitlementPanelScene, z11);
    }

    @NotNull
    public static final EventContext d(@NotNull EventContext eventContext, @Nullable IEntitlementPanelScene iEntitlementPanelScene, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f124348a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) eventContext, (Object) iEntitlementPanelScene, z11, (Object) null, changeQuickRedirect, true, 41592);
            if (patchProxyResultProxy.isSupported) {
                return (EventContext) patchProxyResultProxy.result;
            }
        }
        if (iEntitlementPanelScene instanceof EntitlementPanelQualityScene) {
            c(eventContext, 1, z11);
        } else if (iEntitlementPanelScene instanceof EntitlementPanelEffectScene) {
            c(eventContext, 2, z11);
        }
        return eventContext;
    }

    private static final boolean h(AudioQualityTrial audioQualityTrial) {
        ChangeQuickRedirect changeQuickRedirect = f124348a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityTrial, (Object) null, changeQuickRedirect, true, 41595);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return i(audioQualityTrial.getF124529b(), audioQualityTrial.getF124530c());
    }

    private static final boolean g(AudioEffectTrial audioEffectTrial) {
        ChangeQuickRedirect changeQuickRedirect = f124348a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioEffectTrial, (Object) null, changeQuickRedirect, true, 41593);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return i(audioEffectTrial.getF124519b(), audioEffectTrial.getF124520c());
    }

    private static final boolean i(AudioActivityTrialStatus audioActivityTrialStatus, long j11) {
        return audioActivityTrialStatus == AudioActivityTrialStatus.AVAILABLE || (audioActivityTrialStatus == AudioActivityTrialStatus.IN_USE && j11 > 0);
    }
}
