package com.luna.biz.me.setting.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.ies.sdk.widgets.perf.WidgetCostModule;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.ext.BizEntitlementExtKt;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.entitlement.spi.IUpsellCenter;
import com.luna.biz.hybrid.HybridNavigator;
import com.luna.biz.hybrid.IHybridServices;
import com.luna.biz.hybrid.IHybridServicesKt;
import com.luna.biz.main.lancet.RenderD128OOMLancet;
import com.luna.biz.me.MenuItem;
import com.luna.biz.me.setting.dialog.PlayQualityChooseDialog;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.common.account.AccountManager;
import com.luna.common.account.IAccountManager;
import com.luna.common.arch.bugfix.RenderD128CausedOOM;
import com.luna.common.arch.commercial.AdvancedQualityConfig;
import com.luna.common.arch.commercial.HiResQualityConfigKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.commercial.SpatialV2UpgradeTagSession;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.navigation.ActivityMonitor;
import com.luna.common.arch.net.entity.commerce.NetUpsellInfo;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.config.Option;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.ui.actionsheet.ActionSheet;
import com.luna.common.ui.actionsheet.ActionSheetTheme;
import com.luna.common.ui.actionsheet.menu.BaseBottomMenu;
import com.luna.common.ui.iconfont.IconFontView;
import com.luna.common.ui.photodraweeview.ExtensionsKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.common.util.ext.view.ViewExtKt;
import com.luna.music.R;
import com.ss.android.agilelogger.ALog;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import me.ele.lancet.base.annotations.Proxy;
import me.ele.lancet.base.annotations.TargetClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000s\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0006\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f*\u0001\u001d\b\u0007\u0018\u0000 62\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00016BG\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u001f\u001a\u00020\u000bH\u0002J\u0014\u0010 \u001a\u00020\u0013*\u00020\u00132\u0006\u0010!\u001a\u00020\u0002H\u0002J\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0018H\u0002J\u0018\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0018H\u0002J\u0010\u0010)\u001a\u00020%2\u0006\u0010&\u001a\u00020\u0018H\u0002J\b\u0010.\u001a\u00020\u000bH\u0016J\n\u0010/\u001a\u0004\u0018\u00010\u0018H\u0002J\u0018\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u0002H\u0016J\u0010\u00102\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0002H\u0016J\u000e\u00103\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u0002J\u0012\u00104\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u00010%H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R \u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u00190\u00178BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u001eR\u0014\u0010*\u001a\u00020+X\u0094\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-¨\u00067"}, d2 = {"Lcom/luna/biz/me/setting/dialog/PlayQualityChooseDialog;", "Lcom/luna/common/ui/actionsheet/menu/BaseBottomMenu;", "Lcom/luna/biz/me/MenuItem;", "curPlayable", "Lcom/luna/common/player/queue/api/IPlayable;", "mContext", "Landroid/content/Context;", "mMenuItems", "", "mOnMenuSelectedListener", "Lkotlin/Function1;", "", "dismissListener", "Landroid/content/DialogInterface$OnDismissListener;", "<init>", "(Lcom/luna/common/player/queue/api/IPlayable;Landroid/content/Context;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroid/content/DialogInterface$OnDismissListener;)V", "mViewHolder", "", "", "Landroid/view/View;", "spatialV2UpgradeTagSession", "Lcom/luna/common/arch/commercial/SpatialV2UpgradeTagSession;", "advQualityMap", "", "Lcom/luna/common/arch/playable/AudioQuality;", "Lcom/luna/common/arch/commercial/AdvancedQualityConfig$Config;", "getAdvQualityMap", "()Ljava/util/Map;", "mActionListener", "com/luna/biz/me/setting/dialog/PlayQualityChooseDialog$mActionListener$1", "Lcom/luna/biz/me/setting/dialog/PlayQualityChooseDialog$mActionListener$1;", "refreshView", "bindItemView", "menu", "sVipSuffix", "", "name", "", GearStrategyConsts.EV_QUALITY, "buildLosslessQualityTitleText", "title", "buildQualitySubTitleText", "option", "Lcom/luna/common/ui/actionsheet/ActionSheet$Options;", "getOption", "()Lcom/luna/common/ui/actionsheet/ActionSheet$Options;", "show", "resolveSelectedAudioQuality", "onCreateItemView", "index", "doMenuAction", "chooseQuality", "openAdvancedQualityIntro", "url", "Companion", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayQualityChooseDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayQualityChooseDialog.kt\ncom/luna/biz/me/setting/dialog/PlayQualityChooseDialog\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,383:1\n216#2,2:384\n1#3:386\n295#4,2:387\n1869#4,2:389\n247#5:391\n232#5,17:392\n*S KotlinDebug\n*F\n+ 1 PlayQualityChooseDialog.kt\ncom/luna/biz/me/setting/dialog/PlayQualityChooseDialog\n*L\n86#1:384,2\n317#1:387,2\n353#1:389,2\n369#1:391\n369#1:392,17\n*E\n"})
public final class PlayQualityChooseDialog extends BaseBottomMenu<MenuItem> {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    public static final Companion f140861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f140862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static ChangeQuickRedirect f140863n;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private final IPlayable f140864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private Map<Integer, View> f140865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SpatialV2UpgradeTagSession f140866i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final PlayQualityChooseDialog$mActionListener$1 f140867j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final ActionSheet.Options f140868k;

    static {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 73166).isSupported) {
            f140861l = new Companion(defaultConstructorMarker);
            f140862m = 8;
        }
    }

    @Proxy(WidgetCostModule.TYPE_INFLATE)
    @TargetClass("android.view.LayoutInflater")
    public static View p(LayoutInflater layoutInflater, int i11, ViewGroup viewGroup) {
        ChangeQuickRedirect changeQuickRedirect = RenderD128OOMLancet.changeQuickRedirect;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) viewGroup, (Object) layoutInflater, changeQuickRedirect, false, 64552);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View viewInflate = layoutInflater.inflate(i11, viewGroup);
        RenderD128CausedOOM.INSTANCE.tryFixViewHierarchy(viewInflate);
        return viewInflate;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.luna.biz.me.setting.dialog.PlayQualityChooseDialog$mActionListener$1] */
    public PlayQualityChooseDialog(@Nullable IPlayable iPlayable, @NotNull Context context, @NotNull List<MenuItem> list, @NotNull Function1<? super MenuItem, Unit> function1, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        super(context, list, function1);
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) context, (Object) list, (Object) function1, (Object) onDismissListener, (Object) this, changeQuickRedirect, false, 73152).isSupported) {
            this.f140864g = iPlayable;
            this.f140865h = new LinkedHashMap();
            this.f140867j = new ActionSheet.Listener() { // from class: com.luna.biz.me.setting.dialog.PlayQualityChooseDialog$mActionListener$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f140870b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f140870b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f140871a, (Object) this, changeQuickRedirect2, false, 73147).isSupported;
                    }
                }

                @Override // com.luna.common.ui.actionsheet.ActionSheet.Listener
                public void a() {
                    ChangeQuickRedirect changeQuickRedirect2 = f140870b;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 73148).isSupported) {
                        this.f140871a.b();
                    }
                }
            };
            this.f140868k = new ActionSheet.Options(null, false, true, new ActionSheetTheme(ResourceExtKt.getColor$default(R.color.__res_0x7f0600c6, null, 0, 3, null), R.drawable.__res_0x7f080b7f, ResourceExtKt.getColor$default(R.color.__res_0x7f06089c, null, 0, 3, null), ResourceExtKt.getColor$default(R.color.__res_0x7f0600c7, null, 0, 3, null), 0, 0, 48, null), null, R.string.__res_0x7f130b41, 0.0f, onDismissListener, 80, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/luna/biz/me/setting/dialog/PlayQualityChooseDialog$Companion;", "", "<init>", "()V", "TAG", "", "biz-me-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static ChangeQuickRedirect f140869a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f140869a;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 73145).isSupported;
            }
        }
    }

    private final Map<AudioQuality, AdvancedQualityConfig.Config> w() {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 73163);
            if (patchProxyResultProxy.isSupported) {
                return (Map) patchProxyResultProxy.result;
            }
        }
        if (HiResQualityConfigKt.a().getF177239a()) {
            return AdvancedQualityConfig.f177215a.e();
        }
        return AdvancedQualityConfig.f177215a.d();
    }

    private final void B() {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 73155).isSupported) {
            for (Map.Entry<Integer, View> entry : this.f140865h.entrySet()) {
                q(entry.getValue(), h().get(entry.getKey().intValue()));
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x0280  */
    /* JADX WARN: Code duplicated, block: B:178:0x0330  */
    private final View q(View view, MenuItem menuItem) {
        CharSequence name;
        Track track;
        Drawable drawable;
        int f177221a;
        final String f177223c;
        String f177222b;
        boolean z11;
        Track track2;
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) view, (Object) menuItem, (Object) this, changeQuickRedirect, false, 73158);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        IPlayable iPlayable = this.f140864g;
        boolean z12 = (iPlayable == null || (track2 = PlayableExtKt.getTrack(iPlayable)) == null || !TrackExtKt.hasPurchased(track2)) ? false : true;
        if (menuItem.getF137774c()) {
            IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
            NetUpsellInfo netUpsellInfoF = iUpsellCenterL != null ? iUpsellCenterL.f(NetUpsellInfo.KEY_QUALITY_CHANGE_BANNER, null) : null;
            TextView textView = (TextView) view.findViewById(R.id.cen);
            textView.setText(getF186274a().getString(R.string.__res_0x7f131115));
            TextView textView2 = (TextView) view.findViewById(R.id.cep);
            IconFontView iconFontView = (IconFontView) view.findViewById(R.id.ceo);
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if (!(iMemberShipCenterI != null && iMemberShipCenterI.j())) {
                String content = netUpsellInfoF != null ? netUpsellInfoF.getContent() : null;
                if (content == null || content.length() == 0) {
                    if (textView != null) {
                        textView.setText(getF186274a().getString(R.string.__res_0x7f131115));
                    }
                } else if (textView != null) {
                    textView.setText(netUpsellInfoF != null ? netUpsellInfoF.getContent() : null);
                }
            } else if (textView != null) {
                textView.setText(getF186274a().getString(R.string.__res_0x7f131118));
            }
            if (z12) {
                ViewExtKt.hide$default(view, 0, 1, null);
            } else {
                IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
                if (iMemberShipCenterI2 != null && iMemberShipCenterI2.j()) {
                    if (textView2 != null) {
                        ViewExtKt.hide$default(textView2, 0, 1, null);
                    }
                    if (iconFontView != null) {
                        ViewExtKt.hide$default(iconFontView, 0, 1, null);
                    }
                } else {
                    String btnText = netUpsellInfoF != null ? netUpsellInfoF.getBtnText() : null;
                    if (btnText == null || btnText.length() == 0) {
                        if (textView2 != null) {
                            ViewExtKt.hide$default(textView2, 0, 1, null);
                        }
                        if (iconFontView != null) {
                            ViewExtKt.hide$default(iconFontView, 0, 1, null);
                        }
                    } else {
                        if (textView2 != null) {
                            ViewExtKt.show(textView2);
                        }
                        if (iconFontView != null) {
                            ViewExtKt.show(iconFontView);
                        }
                        if (textView2 != null) {
                            textView2.setText(netUpsellInfoF != null ? netUpsellInfoF.getBtnText() : null);
                        }
                    }
                }
            }
            return view;
        }
        TextView textView3 = (TextView) view.findViewById(R.id.me_tv_quality_title);
        TextView textView4 = (TextView) view.findViewById(R.id.tvTitleImgStyle);
        TextView textView5 = (TextView) view.findViewById(R.id.cg7);
        IconFontView iconFontView2 = (IconFontView) view.findViewById(R.id.cg8);
        TextView textView6 = (TextView) view.findViewById(R.id.chk);
        AudioQuality value = menuItem.a().getValue();
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        boolean z13 = Intrinsics.areEqual(value, companion.g()) && SpatialQualityConfig.f177253a.G();
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) textView5.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = ExtensionsKt.d(z13 ? 2 : 4);
        textView5.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) iconFontView2.getLayoutParams();
        ((ViewGroup.MarginLayoutParams) layoutParams2).width = ExtensionsKt.d(z13 ? 14 : 32);
        ((ViewGroup.MarginLayoutParams) layoutParams2).height = ExtensionsKt.d(z13 ? 14 : 16);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = z13 ? 0 : ExtensionsKt.d(4);
        iconFontView2.setLayoutParams(layoutParams2);
        iconFontView2.setPaddingRelative(0, 0, z13 ? 0 : ExtensionsKt.d(16), 0);
        IPlayable iPlayable2 = this.f140864g;
        String str = "";
        if (iPlayable2 != null && com.luna.common.arch.db.entity.TrackExtKt.i(iPlayable2, value)) {
            textView3.setText(com.luna.common.arch.db.entity.TrackExtKt.b(w().keySet().contains(value) ? "" : menuItem.a().getName()));
            ViewExtKt.gone(textView5);
            value = value;
            textView6 = textView6;
        } else if (w().keySet().contains(value)) {
            AdvancedQualityConfig.Config config = w().get(value);
            if (z13) {
                f177221a = R.drawable.__res_0x7f0801ff;
            } else {
                if (config != null) {
                    f177221a = config.getF177221a();
                } else {
                    drawable = null;
                }
                ViewExtKt.hide$default(textView3, 0, 1, null);
                ViewExtKt.show(textView4);
                textView4.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                textView4.setCompoundDrawablePadding(ExtensionsKt.d(4));
                if (config != null && (f177222b = config.getF177222b()) != null) {
                    str = f177222b;
                }
                textView4.setText(D(str, value));
                if (config == null && (f177223c = config.getF177223c()) != null) {
                    ViewExtKt.setDeduplicateClickListener$default(iconFontView2, 0L, false, new Function1() { // from class: dn.o
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PlayQualityChooseDialog.r(this.f205154a, f177223c, (View) obj);
                        }
                    }, 3, null);
                    ViewExtKt.show(iconFontView2);
                }
                textView5.setText(t(value));
                ViewExtKt.show(textView5);
            }
            drawable = ResourceExtKt.getDrawable(f177221a);
            ViewExtKt.hide$default(textView3, 0, 1, null);
            ViewExtKt.show(textView4);
            textView4.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            textView4.setCompoundDrawablePadding(ExtensionsKt.d(4));
            if (config != null) {
                str = f177222b;
            }
            textView4.setText(D(str, value));
            if (config == null) {
            }
            textView5.setText(t(value));
            ViewExtKt.show(textView5);
        } else {
            value = value;
            textView6 = textView6;
            if (Intrinsics.areEqual(value, companion.e())) {
                textView3.setText(s(menuItem.a().getName(), value));
                if (!z12) {
                    textView5.setText(t(value));
                    ViewExtKt.showIf$default(textView5, true, 0, null, 6, null);
                }
            } else if (Intrinsics.areEqual(value, companion.a()) || Intrinsics.areEqual(value, companion.f())) {
                textView3.setText(menuItem.a().getName());
                ViewExtKt.gone(textView5);
            } else {
                IPlayable iPlayable3 = this.f140864g;
                if (((iPlayable3 == null || (track = PlayableExtKt.getTrack(iPlayable3)) == null) ? false : BizEntitlementExtKt.g(track, QualityExtKt.j(value, false))) && !z12) {
                    name = TrackExtKt.appendVipIcon(menuItem.a().getName());
                } else {
                    name = menuItem.a().getName();
                }
                textView3.setText(name);
                ViewExtKt.gone(textView5);
            }
        }
        if (Intrinsics.areEqual(value, companion.g()) && textView5.getVisibility() == 0) {
            SpatialV2UpgradeTagSession spatialV2UpgradeTagSession = this.f140866i;
            if (spatialV2UpgradeTagSession == null) {
                spatialV2UpgradeTagSession = null;
            }
            if (spatialV2UpgradeTagSession.getF177267c()) {
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        ViewExtKt.showIf$default(textView6, z11, 0, null, 6, null);
        SpatialV2UpgradeTagSession spatialV2UpgradeTagSession2 = this.f140866i;
        if (spatialV2UpgradeTagSession2 == null) {
            spatialV2UpgradeTagSession2 = null;
        }
        spatialV2UpgradeTagSession2.f(textView6);
        IconFontView iconFontView3 = (IconFontView) view.findViewById(R.id.cbe);
        if (iconFontView3 != null) {
            if (menuItem.getF137773b()) {
                iconFontView3.setText(R.string.__res_0x7f130d10);
            } else {
                iconFontView3.setText((CharSequence) null);
            }
        }
        return view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(PlayQualityChooseDialog playQualityChooseDialog, String str, View view) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playQualityChooseDialog, (Object) str, (Object) view, (Object) null, changeQuickRedirect, true, 73160);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playQualityChooseDialog.A(str);
        return Unit.INSTANCE;
    }

    private final CharSequence D(String str, AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 73167);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        IPlayable iPlayable = this.f140864g;
        Track track = iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null;
        if (Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.g()) && SpatialQualityConfig.f177253a.G()) {
            return TrackExtKt.appendSvipIcon(str);
        }
        if (track != null) {
            return BizEntitlementExtKt.g(track, QualityExtKt.j(audioQuality, false)) ? TrackExtKt.appendSvipIcon(str) : str;
        }
        return TrackExtKt.appendSvipIcon(str);
    }

    private final CharSequence s(String str, AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 73164);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        IPlayable iPlayable = this.f140864g;
        Track track = iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null;
        boolean z11 = track != null && TrackExtKt.hasPurchased(track);
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        return (z11 || (iBenefitCenterC != null && iBenefitCenterC.F(track, QualityExtKt.j(audioQuality, false)))) ? str : TrackExtKt.appendSvipIcon(str);
    }

    private final String t(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 73153);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.g())) {
            SpatialQualityConfig spatialQualityConfig = SpatialQualityConfig.f177253a;
            String strR = spatialQualityConfig.R();
            if (strR != null) {
                return strR;
            }
            if (spatialQualityConfig.G()) {
                return ResourceExtKt.getString(R.string.__res_0x7f131122);
            }
            return ResourceExtKt.getString(R.string.__res_0x7f131121);
        }
        if (Intrinsics.areEqual(audioQuality, companion.d())) {
            String f177241c = HiResQualityConfigKt.a().getF177241c();
            return f177241c == null ? ResourceExtKt.getString(R.string.__res_0x7f131102) : f177241c;
        }
        if (!Intrinsics.areEqual(audioQuality, companion.e())) {
            return "";
        }
        if (HiResQualityConfigKt.a().getF177239a()) {
            return ResourceExtKt.getString(R.string.__res_0x7f131105);
        }
        return ResourceExtKt.getString(R.string.__res_0x7f131104);
    }

    @Override // com.luna.common.ui.actionsheet.menu.BaseBottomMenu
    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    public ActionSheet.Options getF140868k() {
        return this.f140868k;
    }

    @Override // com.luna.common.ui.actionsheet.menu.BaseBottomMenu
    public void l() {
        Window window;
        View decorView;
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 73162).isSupported) {
            SpatialV2UpgradeTagSession spatialV2UpgradeTagSession = new SpatialV2UpgradeTagSession(null, false, 3, null);
            this.f140866i = spatialV2UpgradeTagSession;
            spatialV2UpgradeTagSession.d(C());
            super.l();
            ActionSheet f186277d = getF186277d();
            if (f186277d != null) {
                f186277d.l(this.f140867j);
            }
            SpatialV2UpgradeTagSession spatialV2UpgradeTagSession2 = this.f140866i;
            final SpatialV2UpgradeTagSession spatialV2UpgradeTagSession3 = spatialV2UpgradeTagSession2 != null ? spatialV2UpgradeTagSession2 : null;
            ActionSheet f186277d2 = getF186277d();
            if (f186277d2 == null || (window = f186277d2.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                return;
            }
            decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.luna.biz.me.setting.dialog.PlayQualityChooseDialog$show$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f140872b;

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    ChangeQuickRedirect changeQuickRedirect2 = f140872b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect2, false, 73149).isSupported;
                    }
                }

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f140872b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f140873a, (Object) this, changeQuickRedirect2, false, 73151).isSupported;
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                    ChangeQuickRedirect changeQuickRedirect2 = f140872b;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect2, false, 73150).isSupported) {
                        this.f140873a.c();
                        view.removeOnAttachStateChangeListener(this);
                    }
                }
            });
        }
    }

    private final AudioQuality C() {
        Object next;
        Option<AudioQuality> optionA;
        MenuItem menuItem;
        Track track;
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 73161);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        IPlayable iPlayable = this.f140864g;
        if (iPlayable != null && (track = PlayableExtKt.getTrack(iPlayable)) != null) {
            AudioQuality selectAudioQuality = playingService != null ? playingService.getSelectAudioQuality(track) : null;
            if (selectAudioQuality != null) {
                return selectAudioQuality;
            }
        }
        if (playingService != null) {
            return playingService.getGlobalAudioQuality();
        }
        Iterator<T> it = h().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            menuItem = (MenuItem) next;
        } while (!(!menuItem.getF137774c() && menuItem.getF137773b()));
        MenuItem menuItem2 = (MenuItem) next;
        if (menuItem2 == null || (optionA = menuItem2.a()) == null) {
            return null;
        }
        return optionA.getValue();
    }

    @Override // com.luna.common.ui.actionsheet.menu.BaseBottomMenu
    @NotNull
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public View k(int i11, @NotNull final MenuItem menuItem) {
        int iDip2px$default;
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) menuItem, (Object) this, changeQuickRedirect, false, 73156);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        if (!menuItem.getF137774c()) {
            final View viewP = p(LayoutInflater.from(getF186274a()), R.layout.__res_0x7f0d05ae, null);
            q(viewP, menuItem);
            viewP.setOnClickListener(new View.OnClickListener() { // from class: dn.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayQualityChooseDialog.y(viewP, this, menuItem, view);
                }
            });
            if (Intrinsics.areEqual(menuItem.a().getValue(), AudioQuality.INSTANCE.g()) && SpatialQualityConfig.f177253a.G()) {
                iDip2px$default = ResourceExtKt.dip2px$default(12, null, 1, null);
            } else {
                iDip2px$default = ResourceExtKt.dip2px$default(15, null, 1, null);
            }
            viewP.setPadding(0, iDip2px$default, 0, iDip2px$default);
            this.f140865h.put(Integer.valueOf(i11), viewP);
            return viewP;
        }
        View viewP2 = p(LayoutInflater.from(getF186274a()), R.layout.__res_0x7f0d05ad, null);
        q(viewP2, menuItem);
        viewP2.setOnClickListener(new View.OnClickListener() { // from class: dn.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PlayQualityChooseDialog.z(this.f205152a, menuItem, view);
            }
        });
        this.f140865h.put(Integer.valueOf(i11), viewP2);
        return viewP2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(View view, PlayQualityChooseDialog playQualityChooseDialog, MenuItem menuItem, View view2) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) playQualityChooseDialog, (Object) menuItem, (Object) view2, (Object) null, changeQuickRedirect, true, 73157).isSupported) {
            View viewFindViewById = view.findViewById(R.id.chk);
            if (viewFindViewById.isShown()) {
                SpatialV2UpgradeTagSession spatialV2UpgradeTagSession = playQualityChooseDialog.f140866i;
                if (spatialV2UpgradeTagSession == null) {
                    spatialV2UpgradeTagSession = null;
                }
                spatialV2UpgradeTagSession.b();
                ViewExtKt.gone(viewFindViewById);
            }
            playQualityChooseDialog.i().invoke(menuItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(PlayQualityChooseDialog playQualityChooseDialog, MenuItem menuItem, View view) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playQualityChooseDialog, (Object) menuItem, (Object) view, (Object) null, changeQuickRedirect, true, 73159).isSupported) {
            playQualityChooseDialog.i().invoke(menuItem);
        }
    }

    @Override // com.luna.common.ui.actionsheet.menu.BaseBottomMenu
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public void e(@NotNull MenuItem menuItem) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) menuItem, (Object) this, changeQuickRedirect, false, 73168).isSupported) {
            u(menuItem);
        }
    }

    public final void u(@NotNull MenuItem menuItem) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) menuItem, (Object) this, changeQuickRedirect, false, 73165).isSupported) {
            Iterator<T> it = h().iterator();
            while (it.hasNext()) {
                ((MenuItem) it.next()).d(false);
            }
            menuItem.d(true);
            B();
        }
    }

    private final void A(String str) {
        ChangeQuickRedirect changeQuickRedirect = f140863n;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 73154).isSupported) {
            AccountManager accountManager = AccountManager.INSTANCE;
            if (!accountManager.isLogin()) {
                IAccountManager.DefaultImpls.login$default(accountManager, null, null, null, null, null, 31, null);
                return;
            }
            WeakReference<Activity> topActivity = ActivityMonitor.INSTANCE.getTopActivity();
            Activity activity = topActivity != null ? topActivity.get() : null;
            if (activity != null) {
                if (!(str == null || str.length() == 0)) {
                    Pair<String, Bundle> pairV = HybridNavigator.f129401a.v(str);
                    String strComponent1 = pairV.component1();
                    Bundle bundleComponent2 = pairV.component2();
                    if (bundleComponent2 != null) {
                        bundleComponent2.putString("show_nav_bar", "0");
                    }
                    if (strComponent1 == null || strComponent1.length() == 0) {
                        return;
                    }
                    Map<String, ? extends Object> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", "music_quality_select"));
                    IHybridServices hybridService = IHybridServicesKt.getHybridService();
                    if (hybridService != null) {
                        hybridService.openHybridActivity(activity, strComponent1, bundleComponent2, mapMutableMapOf);
                        return;
                    }
                    return;
                }
            }
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("openAdvancedQualityIntro() -> error, url is empty: ");
                    sb2.append(str == null || str.length() == 0);
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand("PlayQualityChooseDialog", null, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag("PlayQualityChooseDialog");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("openAdvancedQualityIntro() -> error, url is empty: ");
                sb3.append(str == null || str.length() == 0);
                ALog.e(strBuildTag, sb3.toString());
            }
        }
    }
}
