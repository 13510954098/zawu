package com.luna.biz.entitlement.buss.download.ui.select_quality;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.luna.biz.commercial.datareport.CommercialActionType;
import com.luna.biz.commercial.datareport.CommercialEntryType;
import com.luna.biz.commercial.datareport.CommercialLogger;
import com.luna.biz.commercial.datareport.CreatorId;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.buss.download.ui.DownloadDialogManager;
import com.luna.biz.entitlement.buss.download.ui.ExitDelegate;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.entitlement.spi.IUpsellCenter;
import com.luna.biz.hybrid.DefaultUrlToVipCenterConfig;
import com.luna.biz.hybrid.HybridNavigator;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.db.entity.VipStatus;
import com.luna.common.arch.download.TrackDownloadable;
import com.luna.common.arch.ext.InfoExtKt;
import com.luna.common.arch.load.LoadState;
import com.luna.common.arch.load.view.FragmentExtKt;
import com.luna.common.arch.navigation.ILunaNavigator;
import com.luna.common.arch.navigation.NavigationExtKt;
import com.luna.common.arch.net.ServerTimeSynchronizer;
import com.luna.common.arch.net.entity.commerce.NetUpsellInfo;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.page.fragment.dialog.actionsheet.BaseSwitchableActionSheetDialogFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.quality.QualityManager;
import com.luna.common.arch.tea.event.actionsheet.ActionSheetCloseEvent;
import com.luna.common.arch.tea.event.actionsheet.ActionSheetShowEvent;
import com.luna.common.arch.tea.event.actionsheet.ActionSheetType;
import com.luna.common.arch.util.system.ViewZoomUtilKt;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.player.quality.Quality;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.FromAction;
import com.luna.common.tea.logger.DefaultTeaLoggerKt;
import com.luna.common.tea.logger.ITeaLogger;
import com.luna.common.ui.actionsheet.CommonBottomSheetDialog;
import com.luna.common.ui.actionsheet.v2.ActionSheetContentScaleKt;
import com.luna.common.ui.actionsheet.v2.ActionSheetVisualConfiguration;
import com.luna.common.ui.actionsheet.v2.DesignLabActionSheetDialog;
import com.luna.common.ui.overlap.ConflictStrategy;
import com.luna.common.ui.overlap.OverlapViewType;
import com.luna.common.util.ext.BooleanExtKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.common.util.ext.view.ViewExtKt;
import com.luna.music.R;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 J2\u00020\u0001:\u0003JKLB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0011H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u001dH\u0002J\u0012\u0010\u001e\u001a\u00020\u001c2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\b\u0010#\u001a\u00020$H\u0016J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010)\u001a\u00020*H\u0016J\u001a\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010.\u001a\u00020\u001cH\u0002J\u0010\u0010/\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0002J\b\u00100\u001a\u00020\u001cH\u0002J\u0010\u00101\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0002J\b\u00102\u001a\u00020\u000eH\u0002J\b\u00103\u001a\u00020\u001cH\u0002J\b\u00104\u001a\u00020\u001cH\u0002J\u0010\u00105\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020-H\u0002J\b\u00106\u001a\u00020\u001cH\u0002J\b\u00107\u001a\u00020\u001cH\u0014J\b\u00108\u001a\u000209H\u0016J\u0010\u0010:\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020<H\u0002J\u0018\u0010=\u001a\u00020\u001c2\u000e\u0010>\u001a\n\u0012\u0004\u0012\u00020<\u0018\u00010\u0007H\u0002J\u0010\u0010?\u001a\u00020\u001c2\u0006\u0010;\u001a\u00020<H\u0002J\u0010\u0010@\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u0011H\u0002J\u0010\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020\u000eH\u0002J\u0010\u0010E\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020GH\u0002J\b\u0010H\u001a\u00020IH\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u000e\u0010\u001f\u001a\u00020 X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010C\u001a\u0004\u0018\u00010DX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006M"}, d2 = {"Lcom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog;", "Lcom/luna/common/arch/page/fragment/dialog/actionsheet/BaseSwitchableActionSheetDialogFragment;", "<init>", "()V", "mHostFragment", "Lcom/luna/common/arch/page/fragment/BaseFragment;", "mTracks", "", "Lcom/luna/common/arch/db/entity/Track;", "mAdapter", "Lcom/luna/biz/entitlement/buss/download/ui/select_quality/QualityAdapter;", "mViewModel", "Lcom/luna/biz/entitlement/buss/download/ui/select_quality/QualityViewModel;", "fromRightBottom", "", "mFromSwitchQuality", "mCurrentQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "mActionListener", "Lcom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog$ActionListener;", "getMActionListener", "()Lcom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog$ActionListener;", "mActionListener$delegate", "Lkotlin/Lazy;", "canDownloadQualityByNormalBenefit", "track", GearStrategyConsts.EV_QUALITY, "openVipInterceptDialog", "", "Lcom/luna/common/player/quality/Quality;", "doSelectAudioQuality", "headerClickListener", "Landroid/view/View$OnClickListener;", "openVipCenterPage", "mAfterLogin", "getOverlapViewType", "Lcom/luna/common/ui/overlap/OverlapViewType;", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "getLayoutId", "", "onViewCreated", "view", "Landroid/view/View;", "initViewModel", "initView", "initDismissListener", "initHeaderView", "shouldShowStarGuardianDownloadBanner", "logDownloadHeaderShow", "logDownloadHeaderClick", "initRecyclerView", "observeLiveData", "onInitDelegates", "getConflictStrategy", "Lcom/luna/common/ui/overlap/ConflictStrategy;", "mayLogEntitlementUsagePanelClick", "data", "Lcom/luna/biz/entitlement/buss/download/ui/select_quality/QualityHolderData;", "mayLogEntitlementUsagePanelShow", "it", "mayLogEntitlementUsageDownloadRightUse", "logClick", "logAudioQualityDialogShow", "hasSpaitalQuality", "selectAudioQuality", "", "logAudioQualityDialogDismiss", "startTime", "", "getEventFromAction", "Lcom/luna/common/tea/FromAction;", "Companion", "ActionListener", "Builder", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadQualityChooseDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadQualityChooseDialog.kt\ncom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ViewModelExt.kt\ncom/luna/common/arch/util/ViewModelExtKt\n+ 5 LiveDataExt.kt\ncom/luna/common/arch/util/LiveDataExtKt\n*L\n1#1,477:1\n1563#2:478\n1634#2,3:479\n1740#2,3:491\n1761#2,3:502\n1563#2:505\n1634#2,3:506\n329#3,4:482\n38#4,5:486\n21#5,4:494\n21#5,4:498\n*S KotlinDebug\n*F\n+ 1 DownloadQualityChooseDialog.kt\ncom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog\n*L\n141#1:478\n141#1:479,3\n312#1:491,3\n377#1:502,3\n165#1:505\n165#1:506,3\n232#1:482,4\n246#1:486,5\n347#1:494,4\n353#1:498,4\n*E\n"})
public final class DownloadQualityChooseDialog extends BaseSwitchableActionSheetDialogFragment {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    public static final Companion f122816o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static ChangeQuickRedirect f122817p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private BaseFragment f122818d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private List<Track> f122819e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private QualityAdapter f122820f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private QualityViewModel f122821g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f122822h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f122823i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private AudioQuality f122824j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final Lazy f122825k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final View.OnClickListener f122826l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f122827m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private String f122828n;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog$ActionListener;", "Lcom/luna/biz/entitlement/buss/download/ui/select_quality/QualityAdapter$ActionListener;", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface ActionListener extends QualityAdapter.ActionListener {
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 38152).isSupported) {
            f122816o = new Companion(defaultConstructorMarker);
        }
    }

    @Override // com.luna.common.arch.page.fragment.dialog.BaseDialogFragment
    public int getLayoutId() {
        return R.layout.__res_0x7f0d0327;
    }

    public DownloadQualityChooseDialog() {
        super(null, 1, null);
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38155).isSupported) {
            this.f122825k = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DownloadQualityChooseDialog.Hc(this.f122878a);
                }
            });
            this.f122826l = new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    DownloadQualityChooseDialog.sc(this.f122880a, view);
                }
            };
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog$Companion;", "", "<init>", "()V", "OVERLAP_VIEW_TYPE", "", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static ChangeQuickRedirect f122836a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f122836a;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 38113).isSupported;
            }
        }
    }

    private final ActionListener rc() {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38141);
            if (patchProxyResultProxy.isSupported) {
                return (ActionListener) patchProxyResultProxy.result;
            }
        }
        return (ActionListener) this.f122825k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DownloadQualityChooseDialog$mActionListener$2$1 Hc(DownloadQualityChooseDialog downloadQualityChooseDialog) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) downloadQualityChooseDialog, (Object) null, changeQuickRedirect, true, 38123);
            if (patchProxyResultProxy.isSupported) {
                return (DownloadQualityChooseDialog$mActionListener$2$1) patchProxyResultProxy.result;
            }
        }
        return new DownloadQualityChooseDialog$mActionListener$2$1(downloadQualityChooseDialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean oc(Track track, AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 38157);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (TrackExtKt.hasPurchased(track)) {
            return true;
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        return iBenefitCenterC != null && iBenefitCenterC.n(track, QualityExtKt.j(audioQuality, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Rc(Quality quality) {
        ArrayList arrayList;
        BaseFragment baseFragment;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) quality, (Object) this, changeQuickRedirect, false, 38135).isSupported) {
            List<Track> list = this.f122819e;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Track track : list) {
                    EventContext mEventContext = getMEventContext();
                    if (mEventContext == null) {
                        mEventContext = EventContext.INSTANCE.create();
                    }
                    arrayList.add(new TrackDownloadable(track, quality, mEventContext));
                }
            } else {
                arrayList = null;
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2 == null || (baseFragment = this.f122818d) == null) {
                return;
            }
            DownloadDialogManager.f122767a.v(baseFragment, (96 & 2) != 0 ? null : getMEventContext(), quality, arrayList2, new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.l
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.Sc((Map) obj);
                }
            }, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? null : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Sc(Map map) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void pc(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 38121).isSupported) {
            this.f122828n = QualityManager.f180902a.h(audioQuality);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sc(final DownloadQualityChooseDialog downloadQualityChooseDialog, View view) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) downloadQualityChooseDialog, (Object) view, (Object) null, changeQuickRedirect, true, 38126).isSupported) {
            downloadQualityChooseDialog.Dc();
            downloadQualityChooseDialog.dismissDialog(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.tc(this.f122883a, (DialogInterface) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit tc(DownloadQualityChooseDialog downloadQualityChooseDialog, DialogInterface dialogInterface) {
        ArrayList arrayList;
        BaseFragment baseFragment;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) downloadQualityChooseDialog, (Object) dialogInterface, (Object) null, changeQuickRedirect, true, 38144);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
        boolean z11 = false;
        if (iMemberShipCenterI != null && iMemberShipCenterI.isVip()) {
            z11 = true;
        }
        if (z11) {
            downloadQualityChooseDialog.Pc();
        } else {
            List<Track> list = downloadQualityChooseDialog.f122819e;
            if (list != null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Track track : list) {
                    Quality quality = Quality.LOSSLESS;
                    EventContext mEventContext = downloadQualityChooseDialog.getMEventContext();
                    if (mEventContext == null) {
                        mEventContext = EventContext.INSTANCE.create();
                    }
                    arrayList.add(new TrackDownloadable(track, quality, mEventContext));
                }
            } else {
                arrayList = null;
            }
            ArrayList arrayList2 = arrayList;
            if (arrayList2 != null && (baseFragment = downloadQualityChooseDialog.f122818d) != null) {
                DownloadDialogManager.f122767a.v(baseFragment, (96 & 2) != 0 ? null : downloadQualityChooseDialog.getMEventContext(), null, arrayList2, new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DownloadQualityChooseDialog.uc((Map) obj);
                    }
                }, (96 & 32) != 0 ? null : null, (96 & 64) != 0 ? null : null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit uc(Map map) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00fa  */
    private final void Pc() {
        String value;
        ILunaNavigator navigator;
        boolean z11;
        VipStatus vipStatusE;
        EventContext eventContextClone$default;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38150).isSupported) {
            EventContext mEventContext = getMEventContext();
            EventContext eventContext = null;
            eventContext = null;
            if (mEventContext != null && (eventContextClone$default = EventContext.clone$default(mEventContext, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null)) != null) {
                IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
                eventContextClone$default.setSellVipType(iUpsellCenterL != null ? iUpsellCenterL.C() : null);
                eventContextClone$default.setCreatorId(CreatorId.f119812a.v(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return DownloadQualityChooseDialog.Qc((CreatorId.NonSongInterceptDialog) obj);
                    }
                }));
                eventContext = eventContextClone$default;
            }
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if (iMemberShipCenterI == null || (vipStatusE = iMemberShipCenterI.e()) == null || (value = vipStatusE.getValue()) == null) {
                value = VipStatus.FREE_VIP.getValue();
            }
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vip_stage", value));
            IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
            if (iMemberShipCenterI2 != null && iMemberShipCenterI2.k()) {
                mapMutableMapOf.put("guest_vip_stage", VipStatus.VIP.getValue());
            } else {
                mapMutableMapOf.put("guest_vip_stage", VipStatus.SVIP.getValue());
            }
            BaseFragment baseFragment = this.f122818d;
            if (baseFragment == null || (navigator = NavigationExtKt.getNavigator(baseFragment, eventContext)) == null) {
                return;
            }
            IMemberShipCenter iMemberShipCenterI3 = IEntitlementServiceKt.i();
            if (!(iMemberShipCenterI3 != null && iMemberShipCenterI3.j())) {
                IMemberShipCenter iMemberShipCenterI4 = IEntitlementServiceKt.i();
                z11 = iMemberShipCenterI4 != null && iMemberShipCenterI4.k();
            }
            DefaultUrlToVipCenterConfig defaultUrlToVipCenterConfig = DefaultUrlToVipCenterConfig.f129389b;
            if (defaultUrlToVipCenterConfig.H() && z11) {
                DefaultUrlToVipCenterConfig.K(defaultUrlToVipCenterConfig, navigator, null, null, 6, null);
            } else {
                HybridNavigator.t(HybridNavigator.f129401a, navigator, null, mapMutableMapOf, null, false, 26, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Qc(CreatorId.NonSongInterceptDialog nonSongInterceptDialog) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) nonSongInterceptDialog, (Object) null, changeQuickRedirect, true, 38156);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return CreatorId.AbsEntranceType.b(nonSongInterceptDialog, nonSongInterceptDialog.getF119821a(), nonSongInterceptDialog.i().j(), null, 4, null);
    }

    @Override // com.luna.common.ui.overlap.IOverlapView
    @NotNull
    /* JADX INFO: renamed from: getOverlapViewType */
    public OverlapViewType getF115534k() {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38133);
            if (patchProxyResultProxy.isSupported) {
                return (OverlapViewType) patchProxyResultProxy.result;
            }
        }
        return new OverlapViewType("quality_choose_dialog");
    }

    @Override // com.luna.common.arch.page.fragment.dialog.BaseDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    @NotNull
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) savedInstanceState, (Object) this, changeQuickRedirect, false, 38153);
            if (patchProxyResultProxy.isSupported) {
                return (Dialog) patchProxyResultProxy.result;
            }
        }
        if (!Hb()) {
            return new CommonBottomSheetDialog(requireContext());
        }
        return new DesignLabActionSheetDialog(requireContext(), new ActionSheetVisualConfiguration(null, null, false, null, false, false, false, null, null, ViewZoomUtilKt.a(), 511, null), null, 4, null);
    }

    @Override // com.luna.common.arch.page.fragment.dialog.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) savedInstanceState, (Object) this, changeQuickRedirect, false, 38145).isSupported) {
            if (Hb()) {
                view.setBackground(null);
                view.findViewById(R.id.a98).setVisibility(8);
                View viewFindViewById = view.findViewById(R.id.a97);
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                if (layoutParams != null) {
                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                    layoutParams2.topToBottom = -1;
                    layoutParams2.topToTop = 0;
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = ResourceExtKt.dip2px$default(10, null, 1, null);
                    viewFindViewById.setLayoutParams(layoutParams2);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
            }
            super.onViewCreated(view, savedInstanceState);
            zc();
            initView(view);
            Oc();
            vc();
        }
    }

    private final void zc() {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38127).isSupported) {
            QualityViewModel qualityViewModel = (QualityViewModel) ViewModelProviders.of(this, (ViewModelProvider.Factory) null).get(QualityViewModel.class);
            qualityViewModel.u5(this.f122819e, this.f122827m, getF114350a());
            this.f122821g = qualityViewModel;
        }
    }

    private final void initView(View view) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 38130).isSupported) {
            xc(view);
            yc(view);
        }
    }

    private final void vc() {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38125).isSupported) {
            final long serverUTCMillis = ServerTimeSynchronizer.INSTANCE.getServerUTCMillis();
            addOnDismissListener(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.wc(this.f122881a, serverUTCMillis, (DialogInterface) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wc(DownloadQualityChooseDialog downloadQualityChooseDialog, long j11, DialogInterface dialogInterface) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) downloadQualityChooseDialog, j11, (Object) dialogInterface, (Object) null, changeQuickRedirect, true, 38151);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        downloadQualityChooseDialog.Ac(j11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00e2  */
    private final void xc(View view) {
        Track track;
        View viewFindViewById;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 38128).isSupported) {
            if (Hb() && (viewFindViewById = view.findViewById(R.id.a97)) != null) {
                ActionSheetContentScaleKt.d(viewFindViewById, ViewZoomUtilKt.a());
            }
            View viewFindViewById2 = view.findViewById(R.id.a97);
            IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
            NetUpsellInfo netUpsellInfoF = iUpsellCenterL != null ? iUpsellCenterL.f(NetUpsellInfo.KEY_QUALITY_DOWNLOAD_BANNER, null) : null;
            TextView textView = (TextView) view.findViewById(R.id.a93);
            TextView textView2 = (TextView) view.findViewById(R.id.a95);
            TextView textView3 = (TextView) view.findViewById(R.id.a94);
            boolean zTc = Tc();
            if (!zTc) {
                String content = netUpsellInfoF != null ? netUpsellInfoF.getContent() : null;
                if (content == null || content.length() == 0) {
                    IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
                    if (iMemberShipCenterI != null && iMemberShipCenterI.isVip()) {
                        if (textView != null) {
                            textView.setText(getString(R.string.__res_0x7f1308c3));
                        }
                    } else if (textView != null) {
                        textView.setText(getString(R.string.__res_0x7f1308c2));
                    }
                } else if (textView != null) {
                    textView.setText(netUpsellInfoF != null ? netUpsellInfoF.getContent() : null);
                }
            } else if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f131715));
            }
            if (!zTc) {
                String btnText = netUpsellInfoF != null ? netUpsellInfoF.getBtnText() : null;
                if (btnText == null || btnText.length() == 0) {
                    ViewExtKt.hide$default(textView2, 0, 1, null);
                    ViewExtKt.hide$default(textView3, 0, 1, null);
                } else {
                    ViewExtKt.show(textView2);
                    ViewExtKt.show(textView3);
                    textView2.setText(netUpsellInfoF != null ? netUpsellInfoF.getBtnText() : null);
                }
            } else {
                ViewExtKt.hide$default(textView2, 0, 1, null);
                ViewExtKt.hide$default(textView3, 0, 1, null);
            }
            if (zTc) {
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setOnClickListener(null);
                }
            } else if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(this.f122826l);
            }
            List<Track> list = this.f122819e;
            if ((list == null || (track = (Track) CollectionsKt___CollectionsKt.firstOrNull((List) list)) == null || !TrackExtKt.hasPurchased(track)) ? false : true) {
                if (viewFindViewById2 != null) {
                    ViewExtKt.hide$default(viewFindViewById2, 0, 1, null);
                }
            } else {
                if (viewFindViewById2 != null) {
                    ViewExtKt.show(viewFindViewById2);
                }
                if (zTc) {
                    return;
                }
                Fc();
            }
        }
    }

    private final boolean Tc() {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38143);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        List<Track> listEmptyList = this.f122819e;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        if (listEmptyList.isEmpty()) {
            return false;
        }
        if (!listEmptyList.isEmpty()) {
            for (Track track : listEmptyList) {
                IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
                if (!(iBenefitCenterC != null && iBenefitCenterC.i(track))) {
                    return false;
                }
            }
        }
        return true;
    }

    private final void Fc() {
        EventContext f114350a;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38146).isSupported) {
            BaseFragment baseFragment = this.f122818d;
            CommercialLogger.f119754a.i((baseFragment == null || (f114350a = baseFragment.getF114350a()) == null) ? null : EventContext.clone$default(f114350a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null), CreatorId.f119812a.v(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.Gc((CreatorId.NonSongInterceptDialog) obj);
                }
            }), (1048572 & 4) != 0 ? CommercialActionType.TOP_LEVEL_ENTRANCE : CommercialActionType.TOP_LEVEL_ENTRANCE, (1048572 & 8) != 0 ? null : null, (1048572 & 16) != 0 ? null : null, (1048572 & 32) != 0 ? null : null, (1048572 & 64) != 0 ? null : null, (1048572 & 128) != 0 ? null : null, (1048572 & 256) != 0 ? null : null, (1048572 & 512) != 0 ? null : null, (1048572 & 1024) != 0 ? null : null, (1048572 & 2048) != 0 ? null : null, (1048572 & 4096) != 0 ? null : null, (1048572 & 8192) != 0 ? null : null, (1048572 & 16384) != 0 ? null : null, (32768 & 1048572) != 0 ? null : null, (65536 & 1048572) != 0 ? null : null, (131072 & 1048572) != 0 ? null : null, (262144 & 1048572) != 0 ? null : null, (1048572 & 524288) != 0 ? null : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Gc(CreatorId.NonSongInterceptDialog nonSongInterceptDialog) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) nonSongInterceptDialog, (Object) null, changeQuickRedirect, true, 38154);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return CreatorId.AbsEntranceType.b(nonSongInterceptDialog, nonSongInterceptDialog.getF119821a(), nonSongInterceptDialog.i().j(), null, 4, null);
    }

    private final void Dc() {
        EventContext f114350a;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38142).isSupported) {
            BaseFragment baseFragment = this.f122818d;
            CommercialLogger.f119754a.f((baseFragment == null || (f114350a = baseFragment.getF114350a()) == null) ? null : EventContext.clone$default(f114350a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null), CreatorId.f119812a.v(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.Ec((CreatorId.NonSongInterceptDialog) obj);
                }
            }), (4194292 & 4) != 0 ? CommercialActionType.TOP_LEVEL_ENTRANCE : CommercialActionType.TOP_LEVEL_ENTRANCE, CommercialEntryType.VIP_ENTRY, (4194292 & 16) != 0 ? null : null, (4194292 & 32) != 0 ? null : null, (4194292 & 64) != 0 ? null : null, (4194292 & 128) != 0 ? null : null, (4194292 & 256) != 0 ? null : null, (4194292 & 512) != 0 ? null : null, (4194292 & 1024) != 0 ? null : null, (4194292 & 2048) != 0 ? null : null, (4194292 & 4096) != 0 ? null : null, (4194292 & 8192) != 0 ? null : null, (4194292 & 16384) != 0 ? null : null, (32768 & 4194292) != 0 ? null : null, (65536 & 4194292) != 0 ? null : null, (131072 & 4194292) != 0 ? null : null, (262144 & 4194292) != 0 ? Boolean.FALSE : null, (524288 & 4194292) != 0 ? null : null, (1048576 & 4194292) != 0 ? null : null, (4194292 & 2097152) != 0 ? null : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Ec(CreatorId.NonSongInterceptDialog nonSongInterceptDialog) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) nonSongInterceptDialog, (Object) null, changeQuickRedirect, true, 38140);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return CreatorId.AbsEntranceType.b(nonSongInterceptDialog, nonSongInterceptDialog.getF119821a(), nonSongInterceptDialog.i().j(), null, 4, null);
    }

    private final void yc(View view) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 38134).isSupported) {
            RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.a_h_res_0x7f0a0ee8);
            QualityAdapter qualityAdapter = new QualityAdapter(rc(), Hb() ? ViewZoomUtilKt.a() : 1.0f);
            this.f122820f = qualityAdapter;
            recyclerView.setAdapter(qualityAdapter);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setOverScrollMode(2);
        }
    }

    private final void Oc() {
        QualityViewModel qualityViewModel;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38122).isSupported) && (qualityViewModel = this.f122821g) != null) {
            qualityViewModel.l5().observe(this, new Observer() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.DownloadQualityChooseDialog$observeLiveData$$inlined$observeNotNul$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f122839b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f122839b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f122840a, (Object) this, changeQuickRedirect2, false, 38117).isSupported;
                    }
                }

                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122839b;
                    boolean z11 = false;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 38118).isSupported) && t11 != null) {
                        List list = (List) t11;
                        QualityAdapter qualityAdapter = this.f122840a.f122820f;
                        if (qualityAdapter != null) {
                            qualityAdapter.setData(list);
                        }
                        DownloadQualityChooseDialog downloadQualityChooseDialog = this.f122840a;
                        if (!list.isEmpty()) {
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((QualityHolderData) it.next()).getF122847a(), AudioQuality.INSTANCE.g())) {
                                    z11 = true;
                                    break;
                                }
                            }
                        }
                        downloadQualityChooseDialog.Bc(z11);
                        this.f122840a.Mc(list);
                    }
                }
            });
            qualityViewModel.m5().observe(this, new Observer() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.DownloadQualityChooseDialog$observeLiveData$$inlined$observeNotNul$2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f122841b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f122841b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f122842a, (Object) this, changeQuickRedirect2, false, 38119).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122841b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 38120).isSupported) && t11 != 0) {
                        FragmentExtKt.setLoadState$default(this.f122842a, (LoadState) t11, false, 2, null);
                    }
                }
            });
        }
    }

    @Override // com.luna.common.arch.page.fragment.dialog.BaseDialogFragment
    public void onInitDelegates() {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38149).isSupported) {
            super.onInitDelegates();
            addDelegate(new ExitDelegate(this));
        }
    }

    @Override // com.luna.common.arch.page.fragment.dialog.BaseDialogFragment, com.luna.common.ui.overlap.IOverlapView
    @NotNull
    public ConflictStrategy getConflictStrategy() {
        return ConflictStrategy.WAIT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Kc(QualityHolderData qualityHolderData) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null && PatchProxy.proxy((Object) qualityHolderData, (Object) this, changeQuickRedirect, false, 38147).isSupported) {
            return;
        }
        if (qualityHolderData.getF122850d()) {
            CommercialLogger.f119754a.f(getMEventContext(), CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.Lc((CreatorId.Fixed) obj);
                }
            }), (4194292 & 4) != 0 ? CommercialActionType.TOP_LEVEL_ENTRANCE : CommercialActionType.SELECT_PANEL, CommercialEntryType.VIP_ENTRY, (4194292 & 16) != 0 ? null : null, (4194292 & 32) != 0 ? null : null, (4194292 & 64) != 0 ? null : null, (4194292 & 128) != 0 ? null : null, (4194292 & 256) != 0 ? null : null, (4194292 & 512) != 0 ? null : null, (4194292 & 1024) != 0 ? null : null, (4194292 & 2048) != 0 ? null : null, (4194292 & 4096) != 0 ? null : null, (4194292 & 8192) != 0 ? null : null, (4194292 & 16384) != 0 ? null : null, (32768 & 4194292) != 0 ? null : null, (65536 & 4194292) != 0 ? null : null, (131072 & 4194292) != 0 ? null : null, (262144 & 4194292) != 0 ? Boolean.FALSE : null, (524288 & 4194292) != 0 ? null : null, (1048576 & 4194292) != 0 ? null : null, (4194292 & 2097152) != 0 ? null : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Lc(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 38124);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, "18", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Nc(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 38138);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, "18", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Ic(QualityHolderData qualityHolderData) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityHolderData, (Object) this, changeQuickRedirect, false, 38148).isSupported) && qualityHolderData.getF122850d()) {
            CommercialLogger.f119754a.l(getMEventContext(), CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.Jc((CreatorId.Fixed) obj);
                }
            }));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Jc(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 38139);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, "18", null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Cc(AudioQuality audioQuality) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 38131).isSupported) {
            BaseFragment baseFragment = this.f122818d;
            InfoExtKt.simpleEventSend("action_sheet_select", baseFragment != null ? baseFragment.getF114350a() : null, TuplesKt.to("action_sheet_name", "music_download_select"), TuplesKt.to("type", "music_quality_tab"), TuplesKt.to("from_action", qc().getValue()), TuplesKt.to("enter_method", "enter_music_quality"), TuplesKt.to("entry_type", "vip_entry"), TuplesKt.to("click_type", QualityManager.f180902a.h(audioQuality)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Bc(boolean z11) {
        ITeaLogger logger;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) this, changeQuickRedirect, false, 38129).isSupported) {
            ActionSheetShowEvent actionSheetShowEvent = new ActionSheetShowEvent(ActionSheetType.MUSIC_DOWNLOAD_SELECT);
            actionSheetShowEvent.setFromAction(qc());
            AudioQuality audioQuality = this.f122824j;
            actionSheetShowEvent.setCurrentTrackQuality(audioQuality != null ? QualityExtKt.j(audioQuality, false) : null);
            actionSheetShowEvent.setSpatialShow(Integer.valueOf(BooleanExtKt.toInt$default(Boolean.valueOf(z11), 0, 1, null)));
            EventContext mEventContext = getMEventContext();
            if (mEventContext == null || (logger = DefaultTeaLoggerKt.getLogger(mEventContext)) == null) {
                return;
            }
            logger.logEvent(actionSheetShowEvent);
        }
    }

    private final void Ac(long j11) {
        ITeaLogger logger;
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect == null || !PatchProxy.proxy(j11, (Object) this, changeQuickRedirect, false, 38137).isSupported) {
            ActionSheetCloseEvent actionSheetCloseEvent = new ActionSheetCloseEvent(ActionSheetType.MUSIC_DOWNLOAD_SELECT);
            actionSheetCloseEvent.setStayTime(System.currentTimeMillis() - j11);
            String str = this.f122828n;
            actionSheetCloseEvent.setCloseMethod(str == null || str.length() == 0 ? "close" : "click");
            actionSheetCloseEvent.setClickRank(this.f122828n);
            actionSheetCloseEvent.setFromAction(qc());
            AudioQuality audioQuality = this.f122824j;
            actionSheetCloseEvent.setCurrentTrackQuality(audioQuality != null ? QualityExtKt.j(audioQuality, false) : null);
            EventContext mEventContext = getMEventContext();
            if (mEventContext == null || (logger = DefaultTeaLoggerKt.getLogger(mEventContext)) == null) {
                return;
            }
            logger.logEvent(actionSheetCloseEvent);
        }
    }

    private final FromAction qc() {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38132);
            if (patchProxyResultProxy.isSupported) {
                return (FromAction) patchProxyResultProxy.result;
            }
        }
        return this.f122823i ? new FromAction("go_change") : FromAction.INSTANCE.L();
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u000f\u001a\u00020\u00002\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\bJ\u000e\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bJ\u0010\u0010\u0015\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\nJ\u000e\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\bR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog$Builder;", "", "<init>", "()V", "mData", "", "Lcom/luna/common/arch/db/entity/Track;", "mAfterLoginInner", "", "mEventContext", "Lcom/luna/common/tea/EventContext;", "mFromRightBottom", "mFromSwitchQuality", "mCurrentQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "data", "track", "setAfterLogin", "afterLogin", "setFromSwitchQuality", "fromSwitchQuality", "setCurrentQuality", "currentQuality", "build", "Lcom/luna/biz/entitlement/buss/download/ui/select_quality/DownloadQualityChooseDialog;", WidgetService.PARAM_FRAGMENT, "Lcom/luna/common/arch/page/fragment/BaseFragment;", "setEventContext", "eventContext", "setFromRightBottom", "fromRightBottom", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static ChangeQuickRedirect f122829g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private List<Track> f122830a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f122831b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private EventContext f122832c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f122833d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f122834e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @Nullable
        private AudioQuality f122835f;

        public Builder() {
            ChangeQuickRedirect changeQuickRedirect = f122829g;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 38111).isSupported;
            }
        }

        @NotNull
        public final Builder b(@NotNull List<Track> list) {
            ChangeQuickRedirect changeQuickRedirect = f122829g;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect, false, 38110);
                if (patchProxyResultProxy.isSupported) {
                    return (Builder) patchProxyResultProxy.result;
                }
            }
            this.f122830a = list;
            return this;
        }

        @NotNull
        public final Builder c(boolean z11) {
            this.f122831b = z11;
            return this;
        }

        @NotNull
        public final Builder g(boolean z11) {
            this.f122834e = z11;
            return this;
        }

        @NotNull
        public final Builder d(@Nullable AudioQuality audioQuality) {
            this.f122835f = audioQuality;
            return this;
        }

        @NotNull
        public final DownloadQualityChooseDialog a(@NotNull BaseFragment baseFragment) {
            ChangeQuickRedirect changeQuickRedirect = f122829g;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) baseFragment, (Object) this, changeQuickRedirect, false, 38112);
                if (patchProxyResultProxy.isSupported) {
                    return (DownloadQualityChooseDialog) patchProxyResultProxy.result;
                }
            }
            DownloadQualityChooseDialog downloadQualityChooseDialog = new DownloadQualityChooseDialog();
            downloadQualityChooseDialog.f122818d = baseFragment;
            downloadQualityChooseDialog.f122819e = this.f122830a;
            downloadQualityChooseDialog.f122827m = this.f122831b;
            downloadQualityChooseDialog.f122822h = this.f122833d;
            downloadQualityChooseDialog.f122823i = this.f122834e;
            downloadQualityChooseDialog.f122824j = this.f122835f;
            com.luna.common.arch.tea.FragmentExtKt.b(downloadQualityChooseDialog, this.f122832c);
            return downloadQualityChooseDialog;
        }

        @NotNull
        public final Builder e(@Nullable EventContext eventContext) {
            this.f122832c = eventContext;
            return this;
        }

        @NotNull
        public final Builder f(boolean z11) {
            this.f122833d = z11;
            return this;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Mc(List<QualityHolderData> list) {
        ChangeQuickRedirect changeQuickRedirect = f122817p;
        boolean z11 = false;
        if (changeQuickRedirect != null && PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect, false, 38136).isSupported) {
            return;
        }
        if (list == null) {
            return;
        }
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((QualityHolderData) it.next()).getF122850d()) {
                    z11 = true;
                    break;
                }
            }
        }
        if (z11) {
            CommercialLogger.f119754a.i(getMEventContext(), CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.download.ui.select_quality.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DownloadQualityChooseDialog.Nc((CreatorId.Fixed) obj);
                }
            }), (1048572 & 4) != 0 ? CommercialActionType.TOP_LEVEL_ENTRANCE : CommercialActionType.SELECT_PANEL, (1048572 & 8) != 0 ? null : null, (1048572 & 16) != 0 ? null : null, (1048572 & 32) != 0 ? null : null, (1048572 & 64) != 0 ? null : null, (1048572 & 128) != 0 ? null : null, (1048572 & 256) != 0 ? null : null, (1048572 & 512) != 0 ? null : null, (1048572 & 1024) != 0 ? null : null, (1048572 & 2048) != 0 ? null : null, (1048572 & 4096) != 0 ? null : null, (1048572 & 8192) != 0 ? null : null, (1048572 & 16384) != 0 ? null : null, (32768 & 1048572) != 0 ? null : null, (65536 & 1048572) != 0 ? null : null, (131072 & 1048572) != 0 ? null : null, (262144 & 1048572) != 0 ? null : null, (1048572 & 524288) != 0 ? null : null);
        }
    }
}
