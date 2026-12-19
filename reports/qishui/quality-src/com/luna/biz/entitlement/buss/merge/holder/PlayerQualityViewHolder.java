package com.luna.biz.entitlement.buss.merge.holder;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.commercial.datareport.CreatorId;
import com.luna.biz.commercial.utils.CommercialExtKt;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.buss.effect.AudioEffectSinglePanel;
import com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController;
import com.luna.biz.entitlement.buss.merge.ext.MergePanelRouterExtKt;
import com.luna.biz.entitlement.buss.merge.ext.PanelEventExtKt;
import com.luna.biz.entitlement.buss.merge.ext.QualitySelectAnimExt;
import com.luna.biz.entitlement.buss.merge.holder.PlayerQualityViewHolder;
import com.luna.biz.entitlement.callback.AudioQualitySelectAnimCallback;
import com.luna.biz.entitlement.event.AudioQualityPanelViewShowEvent;
import com.luna.biz.entitlement.ext.BizEntitlementExtKt;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelQualityScene;
import com.luna.biz.entitlement.scene.panel.IEntitlementPanelScene;
import com.luna.biz.entitlement.scene.panel.IEntitlementPanelSceneKt;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.hybrid.HybridNavigator;
import com.luna.biz.hybrid.IHybridServices;
import com.luna.biz.hybrid.IHybridServicesKt;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.biz.playing.quality.SetAudioQualityResult;
import com.luna.common.account.AccountManager;
import com.luna.common.account.IAccountManager;
import com.luna.common.arch.commercial.AdvancedQualityConfig;
import com.luna.common.arch.commercial.HiResQualityConfigKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.commercial.SpatialV2UpgradeTagSession;
import com.luna.common.arch.config.audioquality.ActionType;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.InfoExtKt;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.navigation.ActivityMonitor;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.quality.QualityManager;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.arch.util.system.ViewZoomUtilKt;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.config.Option;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.PlaySource;
import com.luna.common.player.ext.PlayerControllerExtKt;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.IPlayerController;
import com.luna.common.player.queue.api.PlaySessionState;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.FromAction;
import com.luna.common.tea.logger.DefaultTeaLoggerKt;
import com.luna.common.tea.logger.ITeaLogger;
import com.luna.common.ui.actionsheet.ActionSheetStyle;
import com.luna.common.ui.actionsheet.ActionSheetStyleOwner;
import com.luna.common.ui.actionsheet.v2.ActionSheetContentScaleKt;
import com.luna.common.ui.e2v.recycler_view.BaseHolderData;
import com.luna.common.ui.e2v.recycler_view.BaseViewHolder;
import com.luna.common.ui.gradient.GradientTextView;
import com.luna.common.ui.photodraweeview.ExtensionsKt;
import com.luna.common.util.ext.BooleanExtKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.common.util.ext.view.ViewExtKt;
import com.luna.music.R;
import com.ss.android.agilelogger.ALog;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.tencent.connect.common.Constants;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 Y2\u00020\u0001:\u0001YBG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0016J\u0010\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020!H\u0002J\u0006\u00103\u001a\u00020,J\u0006\u00104\u001a\u00020,J\u0010\u00105\u001a\u00020,2\u0006\u00102\u001a\u00020!H\u0002J\u0012\u00106\u001a\u00020,2\b\u00107\u001a\u0004\u0018\u000108H\u0002J\b\u00109\u001a\u00020:H\u0002J\u0018\u0010;\u001a\u00020,2\u0006\u00102\u001a\u00020!2\u0006\u0010<\u001a\u00020:H\u0002J\u001e\u0010=\u001a\u00020,2\u0006\u00102\u001a\u00020!2\f\u0010>\u001a\b\u0012\u0004\u0012\u00020,0?H\u0002J\b\u0010@\u001a\u00020:H\u0002J\u0018\u0010A\u001a\u00020,2\u0006\u00102\u001a\u00020!2\u0006\u0010<\u001a\u00020:H\u0002J\f\u0010B\u001a\u00020C*\u00020!H\u0002J\u0010\u0010D\u001a\u00020,2\u0006\u00102\u001a\u00020!H\u0002J\u0016\u0010E\u001a\u00020,2\f\u0010F\u001a\b\u0012\u0004\u0012\u00020!0GH\u0002J\b\u0010H\u001a\u00020,H\u0002J\u0018\u0010I\u001a\u00020,2\u0006\u0010J\u001a\u00020!2\u0006\u0010K\u001a\u00020.H\u0002J \u0010L\u001a\u00020,2\u0006\u0010M\u001a\u00020\u00172\u0006\u0010N\u001a\u00020C2\u0006\u0010K\u001a\u00020.H\u0002J\u0010\u0010O\u001a\u00020:2\u0006\u0010J\u001a\u00020!H\u0002J\u0010\u0010P\u001a\u00020Q2\u0006\u00102\u001a\u00020!H\u0002J\u0010\u0010R\u001a\u00020,2\u0006\u00102\u001a\u00020!H\u0002J\u0012\u0010S\u001a\u00020,2\b\u0010T\u001a\u0004\u0018\u00010CH\u0002J&\u0010U\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\f\u0010V\u001a\b\u0012\u0004\u0012\u00020X0WH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0004\n\u0002\b\u0014R\u000e\u0010\u0015\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020#X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010&\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020(0'8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006Z"}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/holder/PlayerQualityViewHolder;", "Lcom/luna/common/ui/e2v/recycler_view/BaseViewHolder;", "itemView", "Landroid/view/View;", "fromAction", "Lcom/luna/common/tea/FromAction;", "hostEventContext", "Lcom/luna/common/tea/EventContext;", "iPlayable", "Lcom/luna/common/player/queue/api/IPlayable;", "track", "Lcom/luna/common/arch/db/entity/Track;", "qualityPanel", "Lcom/luna/biz/entitlement/buss/merge/abs/IPlayerQualityPanelController;", "spatialV2UpgradeTagSession", "Lcom/luna/common/arch/commercial/SpatialV2UpgradeTagSession;", "<init>", "(Landroid/view/View;Lcom/luna/common/tea/FromAction;Lcom/luna/common/tea/EventContext;Lcom/luna/common/player/queue/api/IPlayable;Lcom/luna/common/arch/db/entity/Track;Lcom/luna/biz/entitlement/buss/merge/abs/IPlayerQualityPanelController;Lcom/luna/common/arch/commercial/SpatialV2UpgradeTagSession;)V", "mLogger", "Lcom/luna/common/logger/HostLogger;", "mLogger$1", "root", "tvTitle", "Landroid/widget/TextView;", "tvTitleImgStyle", "Lcom/luna/common/ui/gradient/GradientTextView;", "titleRoot", "tvDesc", "tvDescIcon", "tvSpatialV2UpgradeTag", "ivSelect", "Landroid/widget/ImageView;", "prevQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "contentScale", "", "defaultDescTextSize", "boundQuality", "advQualityMap", "", "Lcom/luna/common/arch/commercial/AdvancedQualityConfig$Config;", "getAdvQualityMap", "()Ljava/util/Map;", "bindFullyData", "", "position", "", "holderData", "Lcom/luna/common/ui/e2v/recycler_view/BaseHolderData;", "bindSpatialV2UpgradeTag", GearStrategyConsts.EV_QUALITY, "recordSpatialV2UpgradeTagDisplay", "onViewAttachedToWindow", "bindItemClick", "increaseAudioQualityUseTimes", "scene", "Lcom/luna/biz/entitlement/scene/panel/IEntitlementPanelScene;", "shouldKeepPanelAfterSelect", "", "handleQualitySelect", "isUpgradedGreenLabelShown", "applyQualityWithResourceCheck", "onSuccess", "Lkotlin/Function0;", "showAudioQualitySelectionBlockIfNeeded", "logClick", "toPanelViewShowSubType", "", "bindTitleRootMargin", "bindTitle", "qualityOption", "Lcom/luna/common/config/Option;", "resetTitleStyle", "buildImageStyleTitle", "audioQuality", "color", "buildLosslessQualityTitleText", "titleView", "title", "hasArtistGuardianQualityBenefit", "buildQualitySubTitleText", "", "bindDesc", "openAdvancedQualityIntro", "url", "bindPartialData", "payloads", "", "", "Companion", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerQualityViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerQualityViewHolder.kt\ncom/luna/biz/entitlement/buss/merge/holder/PlayerQualityViewHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 4 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,668:1\n1#2:669\n29#3:670\n30#3:679\n29#3:680\n30#3:689\n49#3:690\n50#3:709\n49#3:710\n50#3:729\n29#3:730\n30#3:739\n181#4,8:671\n181#4,8:681\n247#4:691\n232#4,17:692\n247#4:711\n232#4,17:712\n181#4,8:731\n*S KotlinDebug\n*F\n+ 1 PlayerQualityViewHolder.kt\ncom/luna/biz/entitlement/buss/merge/holder/PlayerQualityViewHolder\n*L\n305#1:670\n305#1:679\n358#1:680\n358#1:689\n365#1:690\n365#1:709\n649#1:710\n649#1:729\n379#1:730\n379#1:739\n305#1:671,8\n358#1:681,8\n365#1:691\n365#1:692,17\n649#1:711\n649#1:712,17\n379#1:731,8\n*E\n"})
public final class PlayerQualityViewHolder extends BaseViewHolder {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    public static final Companion f123510u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private static final HostLogger f123511v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static ChangeQuickRedirect f123512w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final View f123513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final FromAction f123514b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final EventContext f123515c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private final IPlayable f123516d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Track f123517e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private final IPlayerQualityPanelController f123518f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @NotNull
    private final SpatialV2UpgradeTagSession f123519g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @NotNull
    private final HostLogger f123520h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @NotNull
    private final View f123521i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @NotNull
    private final TextView f123522j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final GradientTextView f123523k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final View f123524l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final TextView f123525m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final TextView f123526n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final TextView f123527o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final ImageView f123528p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private AudioQuality f123529q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final float f123530r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final float f123531s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private AudioQuality f123532t;

    public PlayerQualityViewHolder(@NotNull View view, @Nullable FromAction fromAction, @NotNull EventContext eventContext, @Nullable IPlayable iPlayable, @Nullable Track track, @Nullable IPlayerQualityPanelController iPlayerQualityPanelController, @NotNull SpatialV2UpgradeTagSession spatialV2UpgradeTagSession) {
        ActionSheetStyle f186370a;
        ActionSheetStyle f186370a2;
        super(view);
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) fromAction, (Object) eventContext, (Object) iPlayable, (Object) track, (Object) iPlayerQualityPanelController, (Object) spatialV2UpgradeTagSession, (Object) this, changeQuickRedirect, false, 39202).isSupported) {
            this.f123513a = view;
            this.f123514b = fromAction;
            this.f123515c = eventContext;
            this.f123516d = iPlayable;
            this.f123517e = track;
            this.f123518f = iPlayerQualityPanelController;
            this.f123519g = spatialV2UpgradeTagSession;
            this.f123520h = new HostLogger("PlayerQualityViewHolder", "PlayerQualityViewHolder");
            this.f123521i = view.findViewById(R.id.f190163n);
            TextView textView = (TextView) view.findViewById(R.id.f190707o9);
            this.f123522j = textView;
            this.f123523k = (GradientTextView) view.findViewById(R.id.tvTitleImgStyle);
            View viewFindViewById = view.findViewById(R.id.dxu);
            this.f123524l = viewFindViewById;
            TextView textView2 = (TextView) view.findViewById(R.id.f190697oz);
            this.f123525m = textView2;
            this.f123526n = (TextView) view.findViewById(R.id.dzv);
            this.f123527o = (TextView) view.findViewById(R.id.dz3);
            this.f123528p = (ImageView) view.findViewById(R.id.bv__res_0x7f0a12f6);
            ActionSheetStyleOwner actionSheetStyleOwner = iPlayerQualityPanelController instanceof ActionSheetStyleOwner ? (ActionSheetStyleOwner) iPlayerQualityPanelController : null;
            float fA = actionSheetStyleOwner != null && (f186370a2 = actionSheetStyleOwner.getF186370a()) != null && f186370a2.getRedesigned() ? ViewZoomUtilKt.a() : 1.0f;
            this.f123530r = fA;
            ActionSheetStyleOwner actionSheetStyleOwner2 = iPlayerQualityPanelController instanceof ActionSheetStyleOwner ? (ActionSheetStyleOwner) iPlayerQualityPanelController : null;
            if ((actionSheetStyleOwner2 == null || (f186370a = actionSheetStyleOwner2.getF186370a()) == null || !f186370a.getRedesigned()) ? false : true) {
                textView.setTextSize(1, textView.getTextSize() / textView.getResources().getDisplayMetrics().scaledDensity);
            }
            ActionSheetContentScaleKt.d(view, fA);
            if (!(fA == 1.0f)) {
                ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
                RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 != null) {
                    layoutParams2.addRule(20);
                    layoutParams2.addRule(16, R.id.bv__res_0x7f0a12f6);
                    layoutParams2.alignWithParent = true;
                    viewFindViewById.setLayoutParams(layoutParams2);
                }
            }
            this.f123531s = textView2.getTextSize();
        }
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/holder/PlayerQualityViewHolder$Companion;", "", "<init>", "()V", "TAG", "", "TITLE_PADDING_WITH_DESC", "", "TITLE_PADDING_WITHOUT_DESC", "", "UPGRADED_GREEN_LABEL_SHOWN", "mLogger", "Lcom/luna/common/logger/HostLogger;", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static ChangeQuickRedirect f123533a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f123533a;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 39179).isSupported;
            }
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 39209).isSupported) {
            f123510u = new Companion(defaultConstructorMarker);
            f123511v = new HostLogger("PlayerQualityViewHolder", "PlayerQualityViewHolder");
        }
    }

    private final Map<AudioQuality, AdvancedQualityConfig.Config> v0() {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39203);
            if (patchProxyResultProxy.isSupported) {
                return (Map) patchProxyResultProxy.result;
            }
        }
        if (HiResQualityConfigKt.a().getF177239a()) {
            return AdvancedQualityConfig.f177215a.e();
        }
        return AdvancedQualityConfig.f177215a.d();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x004f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    @Override // com.luna.common.ui.e2v.recycler_view.BaseViewHolder
    public void bindFullyData(int position, @NotNull BaseHolderData holderData) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy(position, (Object) holderData, (Object) this, changeQuickRedirect, false, 39205).isSupported) {
            super.bindFullyData(position, holderData);
            AudioQuality globalAudioQuality = null;
            final PlayerQualityHolderData playerQualityHolderData = holderData instanceof PlayerQualityHolderData ? (PlayerQualityHolderData) holderData : null;
            if (playerQualityHolderData != null) {
                this.f123532t = playerQualityHolderData.a().getValue();
                IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                Track track = this.f123517e;
                if (track == null) {
                    IPlayable iPlayable = this.f123516d;
                    track = iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null;
                }
                if (track != null) {
                    AudioQuality selectAudioQuality = playingService != null ? playingService.getSelectAudioQuality(track) : null;
                    if (selectAudioQuality != null) {
                        globalAudioQuality = selectAudioQuality;
                    } else if (playingService != null) {
                        globalAudioQuality = playingService.getGlobalAudioQuality();
                    }
                } else if (playingService != null) {
                    globalAudioQuality = playingService.getGlobalAudioQuality();
                }
                this.f123529q = globalAudioQuality;
                p0(playerQualityHolderData.a());
                h0(playerQualityHolderData.a().getValue());
                o0(playerQualityHolderData.a().getValue());
                ViewExtKt.showIf$default(this.f123528p, playerQualityHolderData.getF123509b(), 0, null, 6, null);
                q0(playerQualityHolderData.a().getValue());
                this.f123521i.setOnClickListener(new View.OnClickListener() { // from class: ob.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        PlayerQualityViewHolder.i0(this.f220918a, playerQualityHolderData, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(PlayerQualityViewHolder playerQualityViewHolder, PlayerQualityHolderData playerQualityHolderData, View view) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityViewHolder, (Object) playerQualityHolderData, (Object) view, (Object) null, changeQuickRedirect, true, 39187).isSupported) {
            playerQualityViewHolder.j0(playerQualityHolderData.a().getValue());
        }
    }

    private final void o0(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39204).isSupported) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            boolean z11 = Intrinsics.areEqual(audioQuality, companion.g()) && SpatialQualityConfig.f177253a.G();
            TextView textView = this.f123526n;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            int iD = z11 ? (int) (ExtensionsKt.d(14) * this.f123530r) : ExtensionsKt.d(4) + ((int) (ExtensionsKt.d(16) * this.f123530r));
            layoutParams.width = iD;
            layoutParams.height = iD;
            layoutParams.leftMargin = ExtensionsKt.d(z11 ? 4 : 2);
            textView.setLayoutParams(layoutParams);
            int iD2 = z11 ? 0 : ExtensionsKt.d(2);
            this.f123526n.setPadding(iD2, iD2, iD2, iD2);
            this.f123526n.setTextSize(1, (z11 ? 13.0f : 16.0f) * this.f123530r);
            ViewExtKt.showIf$default(this.f123527o, Intrinsics.areEqual(audioQuality, companion.g()) && this.f123519g.d(this.f123529q), 0, null, 6, null);
        }
    }

    public final void G0() {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39184).isSupported) {
            this.f123519g.f(this.f123527o);
        }
    }

    public final void E0() {
        EventContext f114350a;
        IEntitlementPanelScene iEntitlementPanelSceneH;
        BaseFragment hostFragment;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39214).isSupported) {
            G0();
            AudioQuality audioQuality = this.f123532t;
            if (audioQuality == null) {
                return;
            }
            IPlayerQualityPanelController iPlayerQualityPanelController = this.f123518f;
            if (iPlayerQualityPanelController == null || (hostFragment = iPlayerQualityPanelController.getHostFragment()) == null || (f114350a = hostFragment.getF114350a()) == null) {
                f114350a = this.f123515c;
            }
            ITeaLogger logger = DefaultTeaLoggerKt.getLogger(f114350a);
            AudioQualityPanelViewShowEvent audioQualityPanelViewShowEvent = new AudioQualityPanelViewShowEvent();
            audioQualityPanelViewShowEvent.setSubType(K0(audioQuality));
            IPlayerQualityPanelController iPlayerQualityPanelController2 = this.f123518f;
            audioQualityPanelViewShowEvent.setFromAction((iPlayerQualityPanelController2 == null || (iEntitlementPanelSceneH = iPlayerQualityPanelController2.h()) == null) ? null : IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH));
            audioQualityPanelViewShowEvent.setUpgradedGreenLabel((Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.g()) && this.f123519g.getF177267c() && this.f123527o.isShown()) ? "1" : "0");
            logger.logEvent(audioQualityPanelViewShowEvent);
        }
    }

    private final void j0(AudioQuality audioQuality) throws JSONException {
        final BaseFragment hostFragment;
        final BaseFragment hostFragment2;
        BaseFragment hostFragment3;
        IPlayerQualityPanelController iPlayerQualityPanelController;
        Track track;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        boolean z11 = false;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39191).isSupported) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            boolean z12 = Intrinsics.areEqual(audioQuality, companion.g()) && this.f123519g.getF177267c() && this.f123527o.isShown();
            if (z12) {
                this.f123519g.b();
                ViewExtKt.gone(this.f123527o);
            }
            IPlayable iPlayable = this.f123516d;
            if (BooleanExtKt.isTrue((iPlayable == null || (track = PlayableExtKt.getTrack(iPlayable)) == null) ? null : Boolean.valueOf(BizEntitlementExtKt.g(track, QualityExtKt.j(audioQuality, false))))) {
                EventContext eventContext = this.f123515c;
                IPlayerQualityPanelController iPlayerQualityPanelController2 = this.f123518f;
                PanelEventExtKt.g(eventContext, audioQuality, iPlayerQualityPanelController2 != null ? iPlayerQualityPanelController2.h() : null);
            }
            if (J0()) {
                IPlayerQualityPanelController iPlayerQualityPanelController3 = this.f123518f;
                A0(iPlayerQualityPanelController3 != null ? iPlayerQualityPanelController3.h() : null);
                return;
            }
            AccountManager accountManager = AccountManager.INSTANCE;
            if (!accountManager.isLogin()) {
                IAccountManager.DefaultImpls.login$default(accountManager, null, null, null, null, null, 31, null);
            }
            IPlayerQualityPanelController iPlayerQualityPanelController4 = this.f123518f;
            A0(iPlayerQualityPanelController4 != null ? iPlayerQualityPanelController4.h() : null);
            String strO = CreatorId.f119812a.o(new Function1() { // from class: ob.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityViewHolder.l0((CreatorId.Fixed) obj);
                }
            });
            Track track2 = this.f123517e;
            if (track2 != null && TrackExtKt.hasPurchased(track2)) {
                w0(audioQuality, z12);
                return;
            }
            if (z0(audioQuality)) {
                w0(audioQuality, z12);
                return;
            }
            IPlayable iPlayable2 = this.f123516d;
            if (iPlayable2 != null && com.luna.common.arch.db.entity.TrackExtKt.i(iPlayable2, audioQuality)) {
                if (!I0() && (iPlayerQualityPanelController = this.f123518f) != null) {
                    iPlayerQualityPanelController.F();
                }
                IPlayerQualityPanelController iPlayerQualityPanelController5 = this.f123518f;
                if (iPlayerQualityPanelController5 == null || (hostFragment3 = iPlayerQualityPanelController5.getHostFragment()) == null) {
                    return;
                }
                MergePanelRouterExtKt.f(this.f123515c, this.f123517e, hostFragment3);
                return;
            }
            if (Intrinsics.areEqual(audioQuality, companion.e())) {
                IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
                if (!(iMemberShipCenterI != null && iMemberShipCenterI.k())) {
                    IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
                    if (iMemberShipCenterI2 != null && iMemberShipCenterI2.j()) {
                        z11 = true;
                    }
                    if (!z11) {
                        IPlayerQualityPanelController iPlayerQualityPanelController6 = this.f123518f;
                        if (iPlayerQualityPanelController6 == null || (hostFragment2 = iPlayerQualityPanelController6.getHostFragment()) == null) {
                            return;
                        }
                        if (I0()) {
                            CommercialExtKt.u(hostFragment2, audioQuality, strO, null, null, 12, null);
                            return;
                        }
                        IPlayerQualityPanelController iPlayerQualityPanelController7 = this.f123518f;
                        if (iPlayerQualityPanelController7 != null) {
                            iPlayerQualityPanelController7.F();
                        }
                        CommercialExtKt.u(hostFragment2, audioQuality, strO, null, new Function0() { // from class: ob.e
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return PlayerQualityViewHolder.m0(this.f220922a, hostFragment2);
                            }
                        }, 4, null);
                        return;
                    }
                }
            }
            if (BizEntitlementExtKt.e(audioQuality, this.f123517e)) {
                IPlayerQualityPanelController iPlayerQualityPanelController8 = this.f123518f;
                if (iPlayerQualityPanelController8 == null || (hostFragment = iPlayerQualityPanelController8.getHostFragment()) == null) {
                    return;
                }
                if (I0()) {
                    CommercialExtKt.u(hostFragment, audioQuality, strO, null, null, 12, null);
                    return;
                }
                IPlayerQualityPanelController iPlayerQualityPanelController9 = this.f123518f;
                if (iPlayerQualityPanelController9 != null) {
                    iPlayerQualityPanelController9.F();
                }
                CommercialExtKt.u(hostFragment, audioQuality, strO, null, new Function0() { // from class: ob.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlayerQualityViewHolder.n0(this.f220924a, hostFragment);
                    }
                }, 4, null);
                return;
            }
            w0(audioQuality, z12);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String l0(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 39208);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_START_GROUP, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m0(PlayerQualityViewHolder playerQualityViewHolder, BaseFragment baseFragment) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityViewHolder, (Object) baseFragment, (Object) null, changeQuickRedirect, true, 39212);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IPlayerQualityPanelController iPlayerQualityPanelController = playerQualityViewHolder.f123518f;
        if (iPlayerQualityPanelController != null) {
            iPlayerQualityPanelController.W3(baseFragment, iPlayerQualityPanelController.h());
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit n0(PlayerQualityViewHolder playerQualityViewHolder, BaseFragment baseFragment) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityViewHolder, (Object) baseFragment, (Object) null, changeQuickRedirect, true, 39186);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IPlayerQualityPanelController iPlayerQualityPanelController = playerQualityViewHolder.f123518f;
        if (iPlayerQualityPanelController != null) {
            iPlayerQualityPanelController.W3(baseFragment, iPlayerQualityPanelController.h());
        }
        return Unit.INSTANCE;
    }

    private final void A0(IEntitlementPanelScene iEntitlementPanelScene) {
        IPlayingService playingService;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iEntitlementPanelScene, (Object) this, changeQuickRedirect, false, 39189).isSupported) {
            if (iEntitlementPanelScene == EntitlementPanelQualityScene.AudioPlayPage) {
                IPlayingService playingService2 = IPlayingServiceKt.getPlayingService();
                if (playingService2 != null) {
                    playingService2.increaseActionUseTimes(ActionType.AUDIO_QUALITY, true);
                    return;
                }
                return;
            }
            if (iEntitlementPanelScene != EntitlementPanelQualityScene.MorePanel || (playingService = IPlayingServiceKt.getPlayingService()) == null) {
                return;
            }
            playingService.increaseActionUseTimes(ActionType.AUDIO_QUALITY, false);
        }
    }

    private final boolean I0() {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39195);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IPlayerQualityPanelController iPlayerQualityPanelController = this.f123518f;
        return iPlayerQualityPanelController != null && iPlayerQualityPanelController.k();
    }

    private final void w0(final AudioQuality audioQuality, boolean z11) throws JSONException {
        PlaySessionState playSessionSate;
        Quality f185890b;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 39190).isSupported) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (Intrinsics.areEqual(audioQuality, companion.e())) {
                PanelEventExtKt.c(this.f123515c);
            }
            IPlayable iPlayable = this.f123516d;
            AudioQuality audioQualityH = (iPlayable == null || (playSessionSate = iPlayable.getPlaySessionSate()) == null || (f185890b = playSessionSate.getF185890b()) == null) ? null : QualityExtKt.h(f185890b);
            if (audioQualityH == null) {
                audioQualityH = this.f123529q;
            }
            HostLogger hostLogger = this.f123520h;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("handleQualitySelect(), curPlayQuality=" + audioQualityH + ",prevQuality=" + this.f123529q + ", selectQuality=" + audioQuality);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("handleQualitySelect(), curPlayQuality=" + audioQualityH + ",prevQuality=" + this.f123529q + ", selectQuality=" + audioQuality);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            final boolean z12 = !Intrinsics.areEqual(audioQualityH, audioQuality);
            Object obj = this.f123518f;
            BaseFragment baseFragment = obj instanceof BaseFragment ? (BaseFragment) obj : null;
            final Function0<Unit> function0 = new Function0() { // from class: ob.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityViewHolder.x0(z12, this, audioQuality);
                }
            };
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new AudioQuality[]{companion.g(), companion.d()}).contains(audioQuality) && z12 && baseFragment != null) {
                QualitySelectAnimExt qualitySelectAnimExt = QualitySelectAnimExt.f123141a;
                AudioQualitySelectAnimCallback audioQualitySelectAnimCallback = new AudioQualitySelectAnimCallback(audioQuality, function0) { // from class: com.luna.biz.entitlement.buss.merge.holder.PlayerQualityViewHolder$handleQualitySelect$2

                    /* JADX INFO: renamed from: d, reason: collision with root package name */
                    public static ChangeQuickRedirect f123534d;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ AudioQuality f123536b;

                    /* JADX INFO: renamed from: c, reason: collision with root package name */
                    final /* synthetic */ Function0<Unit> f123537c;

                    {
                        this.f123536b = audioQuality;
                        this.f123537c = function0;
                        ChangeQuickRedirect changeQuickRedirect2 = f123534d;
                        if (changeQuickRedirect2 != null) {
                            boolean z13 = PatchProxy.proxy((Object) this.f123535a, (Object) audioQuality, (Object) function0, (Object) this, changeQuickRedirect2, false, 39180).isSupported;
                        }
                    }

                    @Override // com.luna.biz.entitlement.callback.AudioQualitySelectAnimCallback
                    public void dismiss() {
                        ChangeQuickRedirect changeQuickRedirect2 = f123534d;
                        if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 39181).isSupported) {
                            this.f123535a.f0(this.f123536b, this.f123537c);
                        }
                    }
                };
                IPlayerQualityPanelController iPlayerQualityPanelController = this.f123518f;
                IEntitlementPanelScene iEntitlementPanelSceneH = iPlayerQualityPanelController != null ? iPlayerQualityPanelController.h() : null;
                qualitySelectAnimExt.i(baseFragment, audioQuality, audioQualitySelectAnimCallback, (32 & 8) != 0 ? false : false, iEntitlementPanelSceneH instanceof EntitlementPanelQualityScene ? (EntitlementPanelQualityScene) iEntitlementPanelSceneH : null, (32 & 32) != 0 ? false : z0(audioQuality));
            } else {
                f0(audioQuality, function0);
            }
            C0(audioQuality, z11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(boolean z11, final PlayerQualityViewHolder playerQualityViewHolder, final AudioQuality audioQuality) {
        IPlayingService playingService;
        IPlayerController playerController;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(z11, (Object) playerQualityViewHolder, (Object) audioQuality, (Object) null, changeQuickRedirect, true, 39183);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        if (z11 && (playingService = IPlayingServiceKt.getPlayingService()) != null && (playerController = playingService.getPlayerController()) != null) {
            PlayerControllerExtKt.runInPlayerThread(playerController, (Function1<? super IPlayerController, Unit>) new Function1() { // from class: ob.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityViewHolder.y0(audioQuality, playerQualityViewHolder, (IPlayerController) obj);
                }
            });
        }
        IPlayingService playingService2 = IPlayingServiceKt.getPlayingService();
        if (playingService2 != null) {
            playingService2.markPlayableQualityArrowConfigSelect(playerQualityViewHolder.f123514b);
        }
        if (playerQualityViewHolder.I0()) {
            IPlayerQualityPanelController iPlayerQualityPanelController = playerQualityViewHolder.f123518f;
            if (iPlayerQualityPanelController != null) {
                iPlayerQualityPanelController.Ra(audioQuality);
            }
        } else {
            IPlayerQualityPanelController iPlayerQualityPanelController2 = playerQualityViewHolder.f123518f;
            if (iPlayerQualityPanelController2 != null) {
                iPlayerQualityPanelController2.F();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y0(AudioQuality audioQuality, PlayerQualityViewHolder playerQualityViewHolder, IPlayerController iPlayerController) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) playerQualityViewHolder, (Object) iPlayerController, (Object) null, changeQuickRedirect, true, 39200);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        PlaySource f185953b = iPlayerController.getF185953b();
        if (Intrinsics.areEqual(f185953b != null ? f185953b.getSubType() : null, "scene_mode_spatial")) {
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (!Intrinsics.areEqual(audioQuality, companion.g()) && Intrinsics.areEqual(playerQualityViewHolder.f123529q, companion.g())) {
                ToastUtil.showToastOnWindow$default(ToastUtil.INSTANCE, ResourceExtKt.getString(R.string.__res_0x7f131114), null, null, 6, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f0(final AudioQuality audioQuality, final Function0<Unit> function0) {
        IEntitlementPanelScene iEntitlementPanelSceneH;
        FromAction fromActionA;
        IEntitlementPanelScene iEntitlementPanelSceneH2;
        FromAction fromActionA2;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) function0, (Object) this, changeQuickRedirect, false, 39196).isSupported) {
            HostLogger hostLogger = this.f123520h;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("applyQualityWithResourceCheck(), start, playable=");
                    IPlayable iPlayable = this.f123516d;
                    sb3.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb3.append(", quality=");
                    sb3.append(audioQuality);
                    sb3.append(", scene=");
                    IPlayerQualityPanelController iPlayerQualityPanelController = this.f123518f;
                    sb3.append((iPlayerQualityPanelController == null || (iEntitlementPanelSceneH = iPlayerQualityPanelController.h()) == null || (fromActionA = IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH)) == null) ? null : fromActionA.getValue());
                    sb3.append(", enterMethod=");
                    IPlayerQualityPanelController iPlayerQualityPanelController2 = this.f123518f;
                    sb3.append(iPlayerQualityPanelController2 != null ? iPlayerQualityPanelController2.getEnterMethod() : null);
                    sb2.append(sb3.toString());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger.getHostName());
                    sb4.append("-> ");
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("applyQualityWithResourceCheck(), start, playable=");
                    IPlayable iPlayable2 = this.f123516d;
                    sb5.append(iPlayable2 != null ? iPlayable2.getPlayableId() : null);
                    sb5.append(", quality=");
                    sb5.append(audioQuality);
                    sb5.append(", scene=");
                    IPlayerQualityPanelController iPlayerQualityPanelController3 = this.f123518f;
                    sb5.append((iPlayerQualityPanelController3 == null || (iEntitlementPanelSceneH2 = iPlayerQualityPanelController3.h()) == null || (fromActionA2 = IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH2)) == null) ? null : fromActionA2.getValue());
                    sb5.append(", enterMethod=");
                    IPlayerQualityPanelController iPlayerQualityPanelController4 = this.f123518f;
                    sb5.append(iPlayerQualityPanelController4 != null ? iPlayerQualityPanelController4.getEnterMethod() : null);
                    sb4.append(sb5.toString());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
                }
            }
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (playingService != null) {
                String audioQualitySelectionBlockMessage = playingService.getAudioQualitySelectionBlockMessage(this.f123516d);
                if (audioQualitySelectionBlockMessage != null) {
                    ToastUtil.showToast$default(ToastUtil.INSTANCE, audioQualitySelectionBlockMessage, false, null, null, 14, null);
                    return;
                } else {
                    playingService.setUserSelectAudioQualityConfig(this.f123516d, audioQuality, new Function1() { // from class: ob.a
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PlayerQualityViewHolder.g0(this.f220915a, function0, audioQuality, (SetAudioQualityResult) obj);
                        }
                    });
                    return;
                }
            }
            HostLogger hostLogger2 = this.f123520h;
            String tag2 = hostLogger2.getTag();
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger.buildTag(tag2);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger2.getHostName());
                    sb6.append("-> ");
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("applyQualityWithResourceCheck(), failed: playingService is null, playable=");
                    IPlayable iPlayable3 = this.f123516d;
                    sb7.append(iPlayable3 != null ? iPlayable3.getPlayableId() : null);
                    sb7.append(", quality=");
                    sb7.append(audioQuality);
                    sb6.append(sb7.toString());
                    ALog.e(strBuildTag2, sb6.toString());
                } else {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(hostLogger2.getHostName());
                    sb8.append("-> ");
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append("applyQualityWithResourceCheck(), failed: playingService is null, playable=");
                    IPlayable iPlayable4 = this.f123516d;
                    sb9.append(iPlayable4 != null ? iPlayable4.getPlayableId() : null);
                    sb9.append(", quality=");
                    sb9.append(audioQuality);
                    sb8.append(sb9.toString());
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag2, null, sb8.toString()));
                }
            }
            ToastUtil.showToast$default(ToastUtil.INSTANCE, "切换失败，请稍后再试", false, null, null, 14, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit g0(PlayerQualityViewHolder playerQualityViewHolder, Function0 function0, AudioQuality audioQuality, SetAudioQualityResult setAudioQualityResult) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityViewHolder, (Object) function0, (Object) audioQuality, (Object) setAudioQualityResult, (Object) null, changeQuickRedirect, true, 39188);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = playerQualityViewHolder.f123520h;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("applyQualityWithResourceCheck(), result=");
                sb3.append(setAudioQualityResult);
                sb3.append(", playable=");
                IPlayable iPlayable = playerQualityViewHolder.f123516d;
                sb3.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                sb3.append(", quality=");
                sb3.append(audioQuality);
                sb2.append(sb3.toString());
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger.getHostName());
                sb4.append("-> ");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("applyQualityWithResourceCheck(), result=");
                sb5.append(setAudioQualityResult);
                sb5.append(", playable=");
                IPlayable iPlayable2 = playerQualityViewHolder.f123516d;
                sb5.append(iPlayable2 != null ? iPlayable2.getPlayableId() : null);
                sb5.append(", quality=");
                sb5.append(audioQuality);
                sb4.append(sb5.toString());
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
            }
        }
        if (setAudioQualityResult.getF166580a()) {
            function0.invoke();
        } else {
            ToastUtil toastUtil = ToastUtil.INSTANCE;
            String f166581b = setAudioQualityResult.getF166581b();
            if (f166581b == null) {
                f166581b = "切换失败，请稍后再试";
            }
            ToastUtil.showToast$default(toastUtil, f166581b, false, null, null, 14, null);
        }
        return Unit.INSTANCE;
    }

    private final boolean J0() {
        String audioQualitySelectionBlockMessage;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39211);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        if (playingService == null || (audioQualitySelectionBlockMessage = playingService.getAudioQualitySelectionBlockMessage(this.f123516d)) == null) {
            return false;
        }
        ToastUtil.showToast$default(ToastUtil.INSTANCE, audioQualitySelectionBlockMessage, false, null, null, 14, null);
        return true;
    }

    private final void C0(AudioQuality audioQuality, boolean z11) throws JSONException {
        EventContext f114350a;
        IEntitlementPanelScene iEntitlementPanelSceneH;
        FromAction fromActionA;
        BaseFragment hostFragment;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 39197).isSupported) {
            IPlayerQualityPanelController iPlayerQualityPanelController = this.f123518f;
            if (iPlayerQualityPanelController == null || (hostFragment = iPlayerQualityPanelController.getHostFragment()) == null || (f114350a = hostFragment.getF114350a()) == null) {
                f114350a = this.f123515c;
            }
            Pair[] pairArr = new Pair[10];
            pairArr[0] = TuplesKt.to("action_sheet_name", "music_quality_effect_select");
            pairArr[1] = TuplesKt.to("is_music_effect_free_use", Integer.valueOf(BooleanExtKt.toInt$default(Boolean.valueOf(AudioEffectSinglePanel.f122960r.e()), 0, 1, null)));
            pairArr[2] = TuplesKt.to("type", "music_quality_tab");
            IPlayerQualityPanelController iPlayerQualityPanelController2 = this.f123518f;
            pairArr[3] = TuplesKt.to("from_action", (iPlayerQualityPanelController2 == null || (iEntitlementPanelSceneH = iPlayerQualityPanelController2.h()) == null || (fromActionA = IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH)) == null) ? null : fromActionA.getValue());
            IPlayerQualityPanelController iPlayerQualityPanelController3 = this.f123518f;
            pairArr[4] = TuplesKt.to("enter_method", iPlayerQualityPanelController3 != null ? iPlayerQualityPanelController3.getEnterMethod() : null);
            pairArr[5] = TuplesKt.to("click_type", QualityManager.f180902a.h(audioQuality));
            pairArr[6] = TuplesKt.to("is_star_guard", IEntitlementServiceKt.m(this.f123517e));
            pairArr[7] = TuplesKt.to("is_upgraded_green_label", z11 ? "1" : "0");
            pairArr[8] = TuplesKt.to("page", f114350a.getPage().getName());
            pairArr[9] = TuplesKt.to("scene_name", f114350a.getSceneName().getSceneName());
            InfoExtKt.simpleEventSend("action_sheet_select", f114350a, pairArr);
        }
    }

    private final String K0(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39192);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.g())) {
            return "spatial";
        }
        if (Intrinsics.areEqual(audioQuality, companion.a())) {
            return "auto_select";
        }
        if (Intrinsics.areEqual(audioQuality, companion.d())) {
            return "studio";
        }
        if (Intrinsics.areEqual(audioQuality, companion.e())) {
            return "lossless";
        }
        if (Intrinsics.areEqual(audioQuality, companion.b())) {
            return "highest";
        }
        if (Intrinsics.areEqual(audioQuality, companion.c())) {
            return "higher";
        }
        return Intrinsics.areEqual(audioQuality, companion.f()) ? "medium" : audioQuality.getLabel();
    }

    private final void q0(AudioQuality audioQuality) {
        Number numberValueOf;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39185).isSupported) {
            if (Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.g()) && SpatialQualityConfig.f177253a.G()) {
                numberValueOf = Double.valueOf(12.0d);
            } else if (this.f123525m.getVisibility() == 0) {
                numberValueOf = Double.valueOf(11.5d);
            } else {
                numberValueOf = 19;
            }
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f123524l.getLayoutParams();
            layoutParams.topMargin = ExtensionsKt.d(numberValueOf);
            layoutParams.bottomMargin = ExtensionsKt.d(numberValueOf);
            this.f123524l.setLayoutParams(layoutParams);
        }
    }

    private final void p0(Option<AudioQuality> option) {
        CharSequence name;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) option, (Object) this, changeQuickRedirect, false, 39199).isSupported) {
            H0();
            Track track = this.f123517e;
            boolean zHasPurchased = track != null ? TrackExtKt.hasPurchased(track) : false;
            AudioQuality value = option.getValue();
            boolean zZ0 = z0(value);
            IPlayable iPlayable = this.f123516d;
            if ((iPlayable != null && com.luna.common.arch.db.entity.TrackExtKt.i(iPlayable, value)) && !zZ0) {
                this.f123522j.setText(com.luna.common.arch.db.entity.TrackExtKt.c(option.getName(), ResourceExtKt.getString(R.string.__res_0x7f13132d), R.color.__res_0x7f0608b5, this.f123530r));
                return;
            }
            if (v0().keySet().contains(value)) {
                r0(value, R.color.__res_0x7f06080a);
                return;
            }
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (Intrinsics.areEqual(value, companion.e())) {
                t0(this.f123522j, option.getName(), R.color.__res_0x7f06080a);
                return;
            }
            if (Intrinsics.areEqual(value, companion.a()) || Intrinsics.areEqual(value, companion.f())) {
                this.f123522j.setText(option.getName());
                return;
            }
            Track track2 = this.f123517e;
            boolean zG = track2 != null ? BizEntitlementExtKt.g(track2, QualityExtKt.j(value, false)) : false;
            TextView textView = this.f123522j;
            if (zG && !zHasPurchased && !zZ0) {
                name = com.luna.common.arch.db.entity.TrackExtKt.c(option.getName(), ResourceExtKt.getString(R.string.__res_0x7f13132f), R.color.__res_0x7f0608b5, this.f123530r);
            } else {
                name = option.getName();
            }
            textView.setText(name);
        }
    }

    private final void H0() {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39206).isSupported) {
            this.f123522j.setVisibility(0);
            this.f123523k.setVisibility(8);
            this.f123523k.setText("");
            this.f123523k.setCompoundDrawablesRelativeWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
            this.f123526n.setOnClickListener(null);
            ViewExtKt.gone(this.f123526n);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    private final void r0(AudioQuality audioQuality, int i11) {
        Drawable drawable;
        int f177221a;
        Drawable drawableMutate;
        CharSequence f177222b;
        final String f177223c;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, i11, (Object) this, changeQuickRedirect, false, 39198).isSupported) {
            AdvancedQualityConfig.Config config = v0().get(audioQuality);
            boolean z11 = Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.g()) && SpatialQualityConfig.f177253a.G();
            if (!z11) {
                if (config != null) {
                    f177221a = config.getF177221a();
                } else {
                    drawable = null;
                }
                this.f123522j.setVisibility(8);
                this.f123523k.setVisibility(0);
                if (this.f123530r == 1.0f) {
                    this.f123523k.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                } else {
                    if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                        drawableMutate.setBounds(0, 0, (int) (drawableMutate.getIntrinsicWidth() * this.f123530r), (int) (drawableMutate.getIntrinsicHeight() * this.f123530r));
                    }
                    this.f123523k.setCompoundDrawablesRelative(drawable, null, null, null);
                }
                this.f123523k.setCompoundDrawablePadding(ExtensionsKt.d(4));
                if (config != null && (f177223c = config.getF177223c()) != null) {
                    TextView textView = this.f123526n;
                    ViewExtKt.setDeduplicateClickListener$default(textView, 0L, false, new Function1() { // from class: ob.c
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PlayerQualityViewHolder.s0(this.f220920a, f177223c, (View) obj);
                        }
                    }, 3, null);
                    ViewExtKt.show(textView);
                }
                if (config != null || (f177222b = config.getF177222b()) == null) {
                }
                GradientTextView gradientTextView = this.f123523k;
                if (!z11 && this.f123517e != null) {
                    if (BizEntitlementExtKt.g(this.f123517e, QualityExtKt.j(audioQuality, false)) && !z0(audioQuality)) {
                        f177222b = com.luna.common.arch.db.entity.TrackExtKt.c(f177222b, ResourceExtKt.getString(R.string.__res_0x7f13132e), i11, this.f123530r);
                    }
                } else {
                    f177222b = com.luna.common.arch.db.entity.TrackExtKt.c(f177222b, ResourceExtKt.getString(R.string.__res_0x7f13132e), i11, this.f123530r);
                }
                gradientTextView.setText(f177222b);
                return;
            }
            f177221a = R.drawable.__res_0x7f0801ff;
            drawable = ResourceExtKt.getDrawable(f177221a);
            this.f123522j.setVisibility(8);
            this.f123523k.setVisibility(0);
            if (this.f123530r == 1.0f) {
                this.f123523k.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
            } else {
                if (drawable != null) {
                    drawableMutate.setBounds(0, 0, (int) (drawableMutate.getIntrinsicWidth() * this.f123530r), (int) (drawableMutate.getIntrinsicHeight() * this.f123530r));
                }
                this.f123523k.setCompoundDrawablesRelative(drawable, null, null, null);
            }
            this.f123523k.setCompoundDrawablePadding(ExtensionsKt.d(4));
            if (config != null) {
                TextView textView2 = this.f123526n;
                ViewExtKt.setDeduplicateClickListener$default(textView2, 0L, false, new Function1() { // from class: ob.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityViewHolder.s0(this.f220920a, f177223c, (View) obj);
                    }
                }, 3, null);
                ViewExtKt.show(textView2);
            }
            if (config != null) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit s0(PlayerQualityViewHolder playerQualityViewHolder, String str, View view) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityViewHolder, (Object) str, (Object) view, (Object) null, changeQuickRedirect, true, 39201);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playerQualityViewHolder.F0(str);
        return Unit.INSTANCE;
    }

    private final void t0(TextView textView, String str, int i11) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) textView, (Object) str, i11, (Object) this, changeQuickRedirect, false, 39210).isSupported) {
            Track track = this.f123517e;
            boolean zHasPurchased = track != null ? TrackExtKt.hasPurchased(track) : false;
            boolean zZ0 = z0(AudioQuality.INSTANCE.e());
            CharSequence charSequenceC = str;
            charSequenceC = str;
            if (!zHasPurchased && !zZ0) {
                charSequenceC = com.luna.common.arch.db.entity.TrackExtKt.c(str, ResourceExtKt.getString(R.string.__res_0x7f13132e), i11, this.f123530r);
            }
            textView.setText(charSequenceC);
        }
    }

    private final boolean z0(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39193);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        return BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.F(this.f123517e, QualityExtKt.j(audioQuality, false))) : null);
    }

    private final CharSequence u0(AudioQuality audioQuality) {
        String string;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39194);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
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
            string = HiResQualityConfigKt.a().getF177241c();
            if (string == null) {
                string = ResourceExtKt.getString(R.string.__res_0x7f131102);
            }
        } else {
            if (!Intrinsics.areEqual(audioQuality, companion.e())) {
                return "";
            }
            if (HiResQualityConfigKt.a().getF177239a()) {
                string = ResourceExtKt.getString(R.string.__res_0x7f131105);
            } else {
                string = ResourceExtKt.getString(R.string.__res_0x7f131104);
            }
        }
        return string;
    }

    private final void h0(AudioQuality audioQuality) {
        float fD;
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39213).isSupported) {
            TextView textView = this.f123525m;
            AudioQuality.Companion companion = AudioQuality.INSTANCE;
            if (Intrinsics.areEqual(audioQuality, companion.g()) && SpatialQualityConfig.f177253a.G()) {
                fD = ExtensionsKt.d(13) * this.f123530r;
            } else {
                fD = this.f123531s;
            }
            textView.setTextSize(0, fD);
            if (Intrinsics.areEqual(audioQuality, companion.a())) {
                IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                String downgradedAutoPanelDesc = playingService != null ? playingService.getDowngradedAutoPanelDesc() : null;
                if (!(downgradedAutoPanelDesc == null || StringsKt__StringsKt.isBlank(downgradedAutoPanelDesc))) {
                    ViewExtKt.show(this.f123525m);
                    this.f123525m.setText(downgradedAutoPanelDesc);
                    return;
                } else {
                    ViewExtKt.gone(this.f123525m);
                    return;
                }
            }
            Quality qualityJ = QualityExtKt.j(audioQuality, false);
            if (qualityJ != Quality.LOSSLESS && qualityJ != Quality.SPATIAL && qualityJ != Quality.HIRES) {
                ViewExtKt.gone(this.f123525m);
                return;
            }
            Track track = this.f123517e;
            if (!(track != null ? TrackExtKt.hasPurchased(track) : false)) {
                ViewExtKt.show(this.f123525m);
                this.f123525m.setText(u0(audioQuality));
            } else if (v0().keySet().contains(audioQuality)) {
                ViewExtKt.show(this.f123525m);
                this.f123525m.setText(u0(audioQuality));
            } else {
                ViewExtKt.gone(this.f123525m);
            }
        }
    }

    private final void F0(String str) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 39182).isSupported) {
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
            HostLogger hostLogger = this.f123520h;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("openAdvancedQualityIntro(), error, url is empty: ");
                    sb3.append(str == null || str.length() == 0);
                    sb2.append(sb3.toString());
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger.getHostName());
                sb4.append("-> ");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("openAdvancedQualityIntro(), error, url is empty: ");
                sb5.append(str == null || str.length() == 0);
                sb4.append(sb5.toString());
                ALog.e(strBuildTag, sb4.toString());
            }
        }
    }

    @Override // com.luna.common.ui.e2v.recycler_view.BaseViewHolder
    public void bindPartialData(int position, @NotNull BaseHolderData holderData, @NotNull List<? extends Object> payloads) {
        ChangeQuickRedirect changeQuickRedirect = f123512w;
        if (changeQuickRedirect == null || !PatchProxy.proxy(position, (Object) holderData, (Object) payloads, (Object) this, changeQuickRedirect, false, 39207).isSupported) {
            super.bindPartialData(position, holderData, payloads);
        }
    }
}
