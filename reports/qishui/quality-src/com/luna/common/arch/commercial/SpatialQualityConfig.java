package com.luna.common.arch.commercial;

import androidx.compose.runtime.internal.StabilityInferred;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.sdk.account.platform.api.IGoogleService;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.luna.common.arch.config.OptJsonConfig;
import com.luna.common.arch.launch.ILaunchOptConfigCenterKt;
import com.luna.common.arch.launch.util.LaunchOptUtilKt;
import com.luna.common.arch.net.entity.commerce.NetUpsellInfo;
import com.luna.common.arch.util.json.JSONUtil;
import com.luna.common.config.Option;
import com.luna.common.tea.json.KeepElement;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u001cB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0014\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f0\u000bH\u0016J\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0013\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0007J\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00050\u000bJ\u0006\u0010\u0019\u001a\u00020\u0007J\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u001b\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/luna/common/arch/commercial/SpatialQualityConfig;", "Lcom/luna/common/arch/config/OptJsonConfig;", "<init>", "()V", "SPATIAL_V2_ENCODE_USER_TAG", "", "DEFAULT_ANIMATION_COUNT", "", "getConfig", "Lcom/luna/common/arch/commercial/SpatialQualityConfig$SpatialQualitySettings;", "candidates", "", "Lcom/luna/common/config/Option;", "Lcom/google/gson/JsonObject;", "enableSpatialQuality", "", "enableSpatialV2", "enableSceneMusic", "getSpatialSubTitle", "getDisplayName", "getRenameMode", "getColdStartList", "getDeviceConnectList", "getB2FList", "getQueueItemChangeList", "getAudioQualityAnimCount", "getSpatialIntroPageUrl", "getSpatialSort", "SpatialQualitySettings", "common-arch_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpatialQualityConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpatialQualityConfig.kt\ncom/luna/common/arch/commercial/SpatialQualityConfig\n+ 2 OptJsonConfig.kt\ncom/luna/common/arch/config/OptJsonConfig\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,191:1\n61#2,3:192\n64#2,14:196\n1#3:195\n*S KotlinDebug\n*F\n+ 1 SpatialQualityConfig.kt\ncom/luna/common/arch/commercial/SpatialQualityConfig\n*L\n28#1:192,3\n28#1:196,14\n28#1:195\n*E\n"})
public final class SpatialQualityConfig extends OptJsonConfig {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    public static final SpatialQualityConfig f177253a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f177254b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static ChangeQuickRedirect f177255c;

    static {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 155516).isSupported) {
            f177253a = new SpatialQualityConfig();
            f177254b = 8;
        }
    }

    private SpatialQualityConfig() {
        super("spatial_quality_config", new JsonObject(), true, LaunchOptUtilKt.b());
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 155519).isSupported;
        }
    }

    @Override // com.luna.common.arch.config.OptJsonConfig, com.luna.common.config.Config
    @NotNull
    public List<Option<JsonObject>> candidates() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155512);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final boolean F() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155511);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        if (spatialQualitySettingsK != null) {
            return Intrinsics.areEqual(spatialQualitySettingsK.getEnableSpatialQuality(), Boolean.TRUE);
        }
        return false;
    }

    public final boolean G() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155517);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        return (spatialQualitySettingsK != null ? Intrinsics.areEqual(spatialQualitySettingsK.getEnableSpatialQuality(), Boolean.TRUE) : false) && Intrinsics.areEqual(spatialQualitySettingsK.getEnableSpatialV2(), Boolean.TRUE);
    }

    public final boolean E() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155513);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        if (spatialQualitySettingsK != null) {
            return Intrinsics.areEqual(spatialQualitySettingsK.getEnableSpatialQuality(), Boolean.TRUE);
        }
        return false;
    }

    @Nullable
    public final String R() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155518);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        if (spatialQualitySettingsK != null) {
            return spatialQualitySettingsK.getDescTitle();
        }
        return null;
    }

    @NotNull
    public final String M() {
        String displayName;
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155521);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        return (spatialQualitySettingsK == null || (displayName = spatialQualitySettingsK.getDisplayName()) == null) ? "全景声" : displayName;
    }

    public final int O() {
        Integer enableRename;
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155509);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        if (spatialQualitySettingsK == null || (enableRename = spatialQualitySettingsK.getEnableRename()) == null) {
            return 2;
        }
        return enableRename.intValue();
    }

    @NotNull
    public final List<String> J() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155514);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CommercialPopupShowList.f177224a.c());
        if (HiResQualityConfigKt.a().getF177239a()) {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_COMMON_POPUP);
        } else {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_SPATIAL_POPUP);
        }
        arrayList.add(NetUpsellInfo.KEY_BENEFIT_SPATIAL_POPUP);
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @NotNull
    public final List<String> L() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155515);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (HiResQualityConfigKt.a().getF177239a()) {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_COMMON_POPUP);
        } else {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_SPATIAL_POPUP);
        }
        arrayList.add(NetUpsellInfo.KEY_CAR_BLUETOOTH_FIRST_CONNECT_POPUP);
        arrayList.add(NetUpsellInfo.KEY_BLUETOOTH_CONNECT_POPUP);
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @NotNull
    public final List<String> I() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155510);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CommercialPopupShowList.f177224a.b());
        if (HiResQualityConfigKt.a().getF177239a()) {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_COMMON_POPUP);
        } else {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_SPATIAL_POPUP);
        }
        arrayList.add(NetUpsellInfo.KEY_BENEFIT_SPATIAL_POPUP);
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @NotNull
    public final List<String> N() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155505);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(CommercialPopupShowList.f177224a.i());
        if (HiResQualityConfigKt.a().getF177239a()) {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_COMMON_POPUP);
        } else {
            arrayList.add(NetUpsellInfo.KEY_EARPHONE_CONNECT_SPATIAL_POPUP);
        }
        arrayList.add(NetUpsellInfo.KEY_BENEFIT_SPATIAL_POPUP);
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    public final int H() {
        Integer animationCount;
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155506);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        if (spatialQualitySettingsK == null || (animationCount = spatialQualitySettingsK.getAnimationCount()) == null) {
            return 3;
        }
        return animationCount.intValue();
    }

    @Nullable
    public final String P() {
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155520);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        if (spatialQualitySettingsK != null) {
            return spatialQualitySettingsK.getIntroducePageUrl();
        }
        return null;
    }

    public final int Q() {
        Integer qualitySpatialSort;
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155507);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        SpatialQualitySettings spatialQualitySettingsK = K();
        if (spatialQualitySettingsK == null || (qualitySpatialSort = spatialQualitySettingsK.getQualitySpatialSort()) == null) {
            return 0;
        }
        return qualitySpatialSort.intValue();
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\"\u0010\u000b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR \u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\u0014\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0011\"\u0004\b\u0016\u0010\u0013R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\"\u0010\u001e\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR \u0010!\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010\u0013R\"\u0010$\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b%\u0010\u001a\"\u0004\b&\u0010\u001c¨\u0006'"}, d2 = {"Lcom/luna/common/arch/commercial/SpatialQualityConfig$SpatialQualitySettings;", "Lcom/luna/common/tea/json/KeepElement;", "<init>", "()V", "enableSpatialQuality", "", "getEnableSpatialQuality", "()Ljava/lang/Boolean;", "setEnableSpatialQuality", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "enableSpatialV2", "getEnableSpatialV2", "setEnableSpatialV2", "displayName", "", "getDisplayName", "()Ljava/lang/String;", "setDisplayName", "(Ljava/lang/String;)V", "descTitle", "getDescTitle", "setDescTitle", "enableRename", "", "getEnableRename", "()Ljava/lang/Integer;", "setEnableRename", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "animationCount", "getAnimationCount", "setAnimationCount", "introducePageUrl", "getIntroducePageUrl", "setIntroducePageUrl", "qualitySpatialSort", "getQualitySpatialSort", "setQualitySpatialSort", "common-arch_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SpatialQualitySettings implements KeepElement {
        public static final int $stable = 8;
        public static ChangeQuickRedirect changeQuickRedirect;

        @SerializedName("animation_count")
        @Nullable
        public Integer animationCount;

        @SerializedName("desc_title")
        @Nullable
        public String descTitle;

        @SerializedName(IGoogleService.ResponseKey.DISPLAY_NAME)
        @Nullable
        public String displayName;

        @SerializedName("name_style")
        @Nullable
        public Integer enableRename;

        @SerializedName("enable")
        @Nullable
        public Boolean enableSpatialQuality;

        @SerializedName("enable_v2")
        @Nullable
        public Boolean enableSpatialV2;

        @SerializedName("introduce_page_url")
        @Nullable
        public String introducePageUrl;

        @SerializedName("quality_spatial_sort")
        @Nullable
        public Integer qualitySpatialSort;
        public volatile transient Object robustFieldMap;

        public SpatialQualitySettings() {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 155502).isSupported) {
                this.enableSpatialQuality = Boolean.TRUE;
                this.enableSpatialV2 = Boolean.FALSE;
            }
        }

        @Nullable
        public final Boolean getEnableSpatialQuality() {
            return this.enableSpatialQuality;
        }

        public final void setEnableSpatialQuality(@Nullable Boolean bool) {
            this.enableSpatialQuality = bool;
        }

        @Nullable
        public final Boolean getEnableSpatialV2() {
            return this.enableSpatialV2;
        }

        public final void setEnableSpatialV2(@Nullable Boolean bool) {
            this.enableSpatialV2 = bool;
        }

        @Nullable
        public final String getDisplayName() {
            return this.displayName;
        }

        public final void setDisplayName(@Nullable String str) {
            this.displayName = str;
        }

        @Nullable
        public final String getDescTitle() {
            return this.descTitle;
        }

        public final void setDescTitle(@Nullable String str) {
            this.descTitle = str;
        }

        @Nullable
        public final Integer getEnableRename() {
            return this.enableRename;
        }

        public final void setEnableRename(@Nullable Integer num) {
            this.enableRename = num;
        }

        @Nullable
        public final Integer getAnimationCount() {
            return this.animationCount;
        }

        public final void setAnimationCount(@Nullable Integer num) {
            this.animationCount = num;
        }

        @Nullable
        public final String getIntroducePageUrl() {
            return this.introducePageUrl;
        }

        public final void setIntroducePageUrl(@Nullable String str) {
            this.introducePageUrl = str;
        }

        @Nullable
        public final Integer getQualitySpatialSort() {
            return this.qualitySpatialSort;
        }

        public final void setQualitySpatialSort(@Nullable Integer num) {
            this.qualitySpatialSort = num;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:22:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0063 A[PHI: r0
      0x0063: PHI (r0v13 com.luna.common.arch.commercial.SpatialQualityConfig$SpatialQualitySettings) = 
      (r0v11 com.luna.common.arch.commercial.SpatialQualityConfig$SpatialQualitySettings)
      (r0v14 com.luna.common.arch.commercial.SpatialQualityConfig$SpatialQualitySettings)
     binds: [B:24:0x0060, B:19:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    private final SpatialQualitySettings K() {
        Object objFromJson;
        Object cacheObj;
        ChangeQuickRedirect changeQuickRedirect = f177255c;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 155508);
            if (patchProxyResultProxy.isSupported) {
                return (SpatialQualitySettings) patchProxyResultProxy.result;
            }
        }
        System.currentTimeMillis();
        if (ILaunchOptConfigCenterKt.b().U()) {
            Object cacheObj2 = getCacheObj();
            objFromJson = null;
            if (!(cacheObj2 instanceof SpatialQualitySettings)) {
                cacheObj2 = null;
            }
            SpatialQualitySettings spatialQualitySettings = (SpatialQualitySettings) cacheObj2;
            if (spatialQualitySettings == null) {
                setCacheObjOutDated(false);
                setCacheObj(JSONUtil.INSTANCE.fromJson(value(), new TypeToken<SpatialQualitySettings>() { // from class: com.luna.common.arch.commercial.SpatialQualityConfig$getConfig$$inlined$getRealObj$1

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    public static ChangeQuickRedirect f177256b;

                    {
                        ChangeQuickRedirect changeQuickRedirect2 = f177256b;
                        if (changeQuickRedirect2 != null) {
                            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 155503).isSupported;
                        }
                    }
                }.getType()));
                cacheObj = getCacheObj();
                if (!(cacheObj instanceof SpatialQualitySettings)) {
                    cacheObj = null;
                }
                spatialQualitySettings = (SpatialQualitySettings) cacheObj;
                if (spatialQualitySettings != null) {
                    objFromJson = spatialQualitySettings;
                }
            } else {
                if (!(!getIsCacheObjOutDated())) {
                    spatialQualitySettings = null;
                }
                if (spatialQualitySettings == null) {
                    setCacheObjOutDated(false);
                    setCacheObj(JSONUtil.INSTANCE.fromJson(value(), new TypeToken<SpatialQualitySettings>() { // from class: com.luna.common.arch.commercial.SpatialQualityConfig$getConfig$$inlined$getRealObj$1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public static ChangeQuickRedirect f177256b;

                        {
                            ChangeQuickRedirect changeQuickRedirect2 = f177256b;
                            if (changeQuickRedirect2 != null) {
                                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 155503).isSupported;
                            }
                        }
                    }.getType()));
                    cacheObj = getCacheObj();
                    if (!(cacheObj instanceof SpatialQualitySettings)) {
                        cacheObj = null;
                    }
                    spatialQualitySettings = (SpatialQualitySettings) cacheObj;
                    if (spatialQualitySettings != null) {
                        objFromJson = spatialQualitySettings;
                    }
                } else {
                    objFromJson = spatialQualitySettings;
                }
            }
        } else {
            objFromJson = JSONUtil.INSTANCE.fromJson(value(), new TypeToken<SpatialQualitySettings>() { // from class: com.luna.common.arch.commercial.SpatialQualityConfig$getConfig$$inlined$getRealObj$2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f177257b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f177257b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 155504).isSupported;
                    }
                }
            }.getType());
        }
        return (SpatialQualitySettings) objFromJson;
    }
}
