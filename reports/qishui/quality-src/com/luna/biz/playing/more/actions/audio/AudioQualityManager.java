package com.luna.biz.playing.more.actions.audio;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.commercial.ICommercialService;
import com.luna.biz.commercial.ICommercialServiceKt;
import com.luna.biz.commercial.datareport.CommercialActionType;
import com.luna.biz.commercial.datareport.CommercialEntryType;
import com.luna.biz.commercial.datareport.CommercialLogger;
import com.luna.biz.commercial.datareport.CreatorId;
import com.luna.biz.commercial.utils.CommercialExtKt;
import com.luna.biz.entitlement.IEntitlementService;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.ext.BizEntitlementExtKt;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelQualityScene;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.entitlement.spi.IOfferCenter;
import com.luna.biz.entitlement.spi.IUpsellCenter;
import com.luna.biz.entitlement.spi.UpsellRequestBean;
import com.luna.biz.hybrid.DefaultUrlToVipCenterConfig;
import com.luna.biz.hybrid.HybridNavigator;
import com.luna.biz.hybrid.IHybridServices;
import com.luna.biz.hybrid.IHybridServicesKt;
import com.luna.biz.me.IMeService;
import com.luna.biz.me.IMeServiceKt;
import com.luna.biz.me.MenuItem;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.biz.playing.common.config.AudioQualityConfig;
import com.luna.biz.playing.more.actions.PlayActionEntitlementUsageHelper;
import com.luna.biz.playing.more.actions.audio.AudioQualityManager;
import com.luna.biz.playing.more.actions.data.ActionsStrategyManager;
import com.luna.biz.playing.playpage.track.name.quality.PlayableQualityArrowConfig;
import com.luna.biz.playing.quality.SetAudioQualityResult;
import com.luna.biz.privacy.IPrivacyService;
import com.luna.biz.privacy.IPrivacyServiceKt;
import com.luna.common.account.AccountManager;
import com.luna.common.account.IAccountManager;
import com.luna.common.arch.config.audioquality.ActionType;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.db.entity.VipStatus;
import com.luna.common.arch.ext.LoadedQueueExtKt;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.navigation.ILunaNavigator;
import com.luna.common.arch.navigation.NavigationExtKt;
import com.luna.common.arch.net.ServerTimeSynchronizer;
import com.luna.common.arch.net.entity.DigitalAssetInfo;
import com.luna.common.arch.net.entity.commerce.NetUpsellInfo;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.TrackPlayable;
import com.luna.common.arch.playable.quality.QualityManager;
import com.luna.common.arch.tea.event.ViewClickEvent;
import com.luna.common.arch.tea.event.actionsheet.ActionSheetCloseEvent;
import com.luna.common.arch.tea.event.actionsheet.ActionSheetShowEvent;
import com.luna.common.arch.tea.event.actionsheet.ActionSheetType;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.arch.util.json.JSONUtilKt;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.config.Config;
import com.luna.common.config.Option;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.QueueItemRequestInfo;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.FromAction;
import com.luna.common.tea.GroupType;
import com.luna.common.tea.logger.DefaultTeaLoggerKt;
import com.luna.common.ui.actionsheet.menu.BaseBottomMenu;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.tencent.connect.common.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated(message = "使用sBenefitCenter?.openEntitlementPanel代替，后续删除这个类, 暂时删不掉，未登录的情况下没有下发音效，还需要展示老的单面板")
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J,\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0010JR\u0010\u0019\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000eH\u0002J(\u0010$\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010%\u001a\u00020&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120(H\u0002J\u0012\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u0014H\u0002J\"\u0010+\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010-\u001a\u00020\u001cH\u0002J\u0018\u0010.\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020/2\u0006\u0010,\u001a\u00020&H\u0002J\u001a\u00100\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010&H\u0002JJ\u00101\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\u0006\u00103\u001a\u0002042\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010(H\u0002J8\u00106\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#2\u0010\b\u0002\u00105\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010(H\u0002J \u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020\f2\u0006\u00102\u001a\u00020\u00162\u0006\u00109\u001a\u00020\tH\u0002J\b\u0010:\u001a\u00020\u000eH\u0002J&\u0010;\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020/2\u0006\u00102\u001a\u00020\u00162\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#H\u0002J&\u0010<\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u00162\u0006\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0#H\u0002J\u001a\u0010=\u001a\u00020\u00122\u0006\u00102\u001a\u00020\u00162\b\u00109\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u0010=\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020/2\u0006\u00102\u001a\u00020\u0016H\u0002J\u001a\u0010>\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u00020\u0016H\u0002J\u001a\u0010?\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u00102\u001a\u00020\u0016H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/luna/biz/playing/more/actions/audio/AudioQualityManager;", "", "hostFragment", "Lcom/luna/common/arch/page/fragment/BaseFragment;", "<init>", "(Lcom/luna/common/arch/page/fragment/BaseFragment;)V", "getHostFragment", "()Lcom/luna/common/arch/page/fragment/BaseFragment;", "selectAudioQuality", "", "mChooseQualityDialog", "Lcom/luna/common/ui/actionsheet/menu/BaseBottomMenu;", "Lcom/luna/biz/me/MenuItem;", "mFromAction", "Lcom/luna/common/tea/FromAction;", NativeDownloadModel.JsonKey.SCENE, "Lcom/luna/biz/entitlement/scene/panel/EntitlementPanelQualityScene;", "handleAudioQuality", "", "curPlayable", "Lcom/luna/common/player/queue/api/IPlayable;", "eventContext", "Lcom/luna/common/tea/EventContext;", "fromAction", "scene", "handleQualityClick", "menu", "isChange", "", "track", "Lcom/luna/common/arch/db/entity/Track;", "context", "startTime", "", LayoutItem.ITEMS, "", "applyQualityWithResourceCheck", GearStrategyConsts.EV_QUALITY, "Lcom/luna/common/arch/playable/AudioQuality;", "onSuccess", "Lkotlin/Function0;", "showAudioQualitySelectionBlockIfNeeded", BaseAd.TYPE_PLAYABLE, "needPlayPurchaseBlock", "audioQuality", "hasPurchased", "isSelectWhenLimitFree", "Lcom/luna/common/arch/playable/TrackPlayable;", "hasArtistGuardianQualityBenefit", "openVipHybridDialog", "hostEventContext", "actionType", "Lcom/luna/biz/commercial/datareport/CommercialActionType;", "dismissCallback", "openVipCenterPage", "doSelectAudioQuality", "menuItem", "cid", "getFromAction", "logAudioQualityDialogShow", "logAudioQualityDialogDismiss", "logClickAudioQuality", "mayLogEntitlementUsageAudioQualityClick", "mayLogEntitlementUsageAudioQualityDialogShow", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAudioQualityManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioQualityManager.kt\ncom/luna/biz/playing/more/actions/audio/AudioQualityManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,557:1\n1563#2:558\n1634#2,3:559\n774#2:562\n865#2,2:563\n1563#2:565\n1634#2,2:566\n230#2,2:568\n1636#2:570\n295#2,2:571\n774#2:573\n865#2,2:574\n1869#2,2:576\n295#2,2:578\n295#2,2:580\n2746#2,3:582\n774#2:585\n865#2,2:586\n1761#2,3:588\n295#2,2:591\n1761#2,3:593\n295#2,2:596\n181#3,8:598\n1#4:606\n*S KotlinDebug\n*F\n+ 1 AudioQualityManager.kt\ncom/luna/biz/playing/more/actions/audio/AudioQualityManager\n*L\n103#1:558\n103#1:559,3\n106#1:562\n106#1:563,2\n109#1:565\n109#1:566,2\n111#1:568,2\n109#1:570\n118#1:571,2\n125#1:573\n125#1:574,2\n127#1:576,2\n131#1:578,2\n139#1:580,2\n140#1:582,3\n478#1:585\n478#1:586,2\n487#1:588,3\n488#1:591,2\n495#1:593,3\n514#1:596,2\n225#1:598,8\n*E\n"})
public final class AudioQualityManager {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static ChangeQuickRedirect f153157f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final BaseFragment f153158a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private String f153159b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private BaseBottomMenu<MenuItem> f153160c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private FromAction f153161d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private EntitlementPanelQualityScene f153162e;

    public AudioQualityManager(@NotNull BaseFragment baseFragment) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseFragment, (Object) this, changeQuickRedirect, false, 97622).isSupported) {
            this.f153158a = baseFragment;
        }
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ca  */
    public final void x(@Nullable final IPlayable iPlayable, @NotNull final EventContext eventContext, @Nullable final FromAction fromAction, @Nullable EntitlementPanelQualityScene entitlementPanelQualityScene) {
        BaseBottomMenu<MenuItem> baseBottomMenuOpenPlayQualityChooseDialog;
        Object next;
        Object next2;
        boolean z11;
        boolean z12;
        IMemberShipCenter iMemberShipCenterN;
        ArrayList arrayList;
        IOfferCenter iOfferCenterE;
        Object next3;
        Option<AudioQuality> optionA;
        Option<AudioQuality> optionA2;
        Option option;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) eventContext, (Object) fromAction, (Object) entitlementPanelQualityScene, (Object) this, changeQuickRedirect, false, 97616).isSupported) {
            final AudioQualityConfig audioQualityConfig = AudioQualityConfig.f149372a;
            if (iPlayable instanceof TrackPlayable) {
                TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
                boolean zHasPurchased = TrackExtKt.hasPurchased(trackPlayable.getTrack());
                IPrivacyService privacyService = IPrivacyServiceKt.getPrivacyService();
                if (privacyService != null && privacyService.checkBasicMode(true)) {
                    return;
                }
                this.f153161d = fromAction;
                this.f153162e = entitlementPanelQualityScene;
                List<Option<AudioQuality>> listCandidates = audioQualityConfig.candidates();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listCandidates, 10));
                Iterator<T> it = listCandidates.iterator();
                while (it.hasNext()) {
                    arrayList2.add((AudioQuality) ((Option) it.next()).getValue());
                }
                AudioQuality audioQualityS = audioQualityConfig.S(trackPlayable.getTrack());
                List<AudioQuality> listC = QualityExtKt.c(trackPlayable.getTrack());
                ArrayList<AudioQuality> arrayList3 = new ArrayList();
                for (Object obj : listC) {
                    if (arrayList2.contains((AudioQuality) obj)) {
                        arrayList3.add(obj);
                    }
                }
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                for (AudioQuality audioQuality : arrayList3) {
                    Iterator<T> it2 = listCandidates.iterator();
                    do {
                        if (!it2.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        option = (Option) it2.next();
                    } while (!Intrinsics.areEqual(option.getValue(), audioQuality));
                    arrayList4.add(new MenuItem(option, Intrinsics.areEqual(audioQuality, audioQualityS), false, 0, 12, null));
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4);
                final ArrayList arrayList5 = new ArrayList();
                Iterator it3 = mutableList.iterator();
                do {
                    baseBottomMenuOpenPlayQualityChooseDialog = null;
                    if (!it3.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it3.next();
                } while (!Intrinsics.areEqual(((MenuItem) next).a().getValue(), AudioQuality.INSTANCE.a()));
                MenuItem menuItem = (MenuItem) next;
                if (menuItem != null) {
                    arrayList5.add(menuItem);
                }
                ArrayList arrayList6 = new ArrayList();
                for (Object obj2 : mutableList) {
                    if (!Intrinsics.areEqual(((MenuItem) obj2).a().getValue(), AudioQuality.INSTANCE.a())) {
                        arrayList6.add(obj2);
                    }
                }
                Iterator it4 = CollectionsKt___CollectionsKt.reversed(arrayList6).iterator();
                while (it4.hasNext()) {
                    arrayList5.add((MenuItem) it4.next());
                }
                Iterator it5 = arrayList5.iterator();
                do {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                } while (!((MenuItem) next2).getF137773b());
                MenuItem menuItem2 = (MenuItem) next2;
                if (!S(trackPlayable.getTrack(), (menuItem2 == null || (optionA2 = menuItem2.a()) == null) ? null : optionA2.getValue(), zHasPurchased)) {
                    z11 = false;
                } else if (J(trackPlayable.getTrack(), (menuItem2 == null || (optionA = menuItem2.a()) == null) ? null : optionA.getValue())) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    if (menuItem2 != null) {
                        menuItem2.d(false);
                    }
                    Iterator it6 = arrayList5.iterator();
                    do {
                        if (!it6.hasNext()) {
                            next3 = null;
                            break;
                        }
                        next3 = it6.next();
                    } while (!Intrinsics.areEqual(((MenuItem) next3).a().getValue(), AudioQuality.INSTANCE.a()));
                    MenuItem menuItem3 = (MenuItem) next3;
                    if (menuItem3 != null) {
                        menuItem3.d(true);
                    }
                } else {
                    if (arrayList5.isEmpty()) {
                        z12 = true;
                        break;
                    }
                    Iterator it7 = arrayList5.iterator();
                    while (true) {
                        if (it7.hasNext()) {
                            if (((MenuItem) it7.next()).getF137773b()) {
                                z12 = false;
                                break;
                            }
                        } else {
                            z12 = true;
                            break;
                        }
                    }
                    if (z12) {
                        ((MenuItem) CollectionsKt___CollectionsKt.last((List) arrayList5)).d(true);
                    }
                }
                IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
                Integer numE = (iEntitlementServiceA == null || (iOfferCenterE = iEntitlementServiceA.e()) == null) ? null : iOfferCenterE.e();
                IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
                if (!(iMemberShipCenterI != null && iMemberShipCenterI.k()) && TrackExtKt.hasLossLessQuality(trackPlayable.getTrack()) && AccountManager.INSTANCE.isLogin()) {
                    arrayList5.add(0, new MenuItem(new Option("header", AudioQuality.INSTANCE.a()), false, true, 0, 10, null));
                } else {
                    IEntitlementService iEntitlementServiceA2 = IEntitlementServiceKt.a();
                    if (!((iEntitlementServiceA2 == null || (iMemberShipCenterN = iEntitlementServiceA2.N()) == null || !iMemberShipCenterN.isVip()) ? false : true) && TrackExtKt.hasLossLessQuality(trackPlayable.getTrack()) && numE != null && AccountManager.INSTANCE.isLogin()) {
                        arrayList5.add(0, new MenuItem(new Option("header", AudioQuality.INSTANCE.a()), false, true, numE.intValue(), 2, null));
                    }
                }
                Context context = this.f153158a.get$context();
                if (context == null) {
                    return;
                }
                EventContext eventContextWithHost = PlayableExtKt.getEventContextWithHost(iPlayable, eventContext);
                EventContext eventContext2 = eventContextWithHost == null ? eventContext : eventContextWithHost;
                final long serverUTCMillis = ServerTimeSynchronizer.INSTANCE.getServerUTCMillis();
                final EventContext eventContext3 = eventContext2;
                Function1<? super MenuItem, Unit> function1 = new Function1() { // from class: cu.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return AudioQualityManager.y(this.f204681a, eventContext3, fromAction, iPlayable, audioQualityConfig, serverUTCMillis, arrayList5, eventContext, (MenuItem) obj3);
                    }
                };
                DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: cu.j
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        AudioQualityManager.E(this.f204697a, eventContext3, serverUTCMillis, arrayList5, dialogInterface);
                    }
                };
                IMeService meService = IMeServiceKt.getMeService();
                if (meService != null) {
                    arrayList = arrayList5;
                    baseBottomMenuOpenPlayQualityChooseDialog = meService.openPlayQualityChooseDialog(trackPlayable, context, arrayList, onDismissListener, function1);
                } else {
                    arrayList = arrayList5;
                }
                this.f153160c = baseBottomMenuOpenPlayQualityChooseDialog;
                if (baseBottomMenuOpenPlayQualityChooseDialog != null) {
                    baseBottomMenuOpenPlayQualityChooseDialog.l();
                }
                M(trackPlayable, eventContext2, arrayList);
                R(iPlayable, eventContext2);
                O(trackPlayable, eventContext2);
                Q(iPlayable, eventContext2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:72:0x0272  */
    /* JADX WARN: Code duplicated, block: B:74:0x0284  */
    public static final Unit y(final AudioQualityManager audioQualityManager, EventContext eventContext, final FromAction fromAction, final IPlayable iPlayable, AudioQualityConfig audioQualityConfig, long j11, List list, EventContext eventContext2, final MenuItem menuItem) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        boolean z11 = false;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{audioQualityManager, eventContext, fromAction, iPlayable, audioQualityConfig, new Long(j11), list, eventContext2, menuItem}, (Object) null, changeQuickRedirect, true, 97613);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        final String strO = CreatorId.f119812a.o(new Function1() { // from class: cu.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AudioQualityManager.z(menuItem, (CreatorId.Fixed) obj);
            }
        });
        audioQualityManager.v(menuItem, eventContext, strO);
        ActionsStrategyManager actionsStrategyManager = ActionsStrategyManager.f153185a;
        ActionType actionType = ActionType.AUDIO_QUALITY;
        FromAction.Companion companion = FromAction.INSTANCE;
        actionsStrategyManager.Y(actionType, Intrinsics.areEqual(fromAction, companion.V()));
        if (!menuItem.getF137774c() && audioQualityManager.d0(iPlayable)) {
            return Unit.INSTANCE;
        }
        TrackPlayable trackPlayable = (TrackPlayable) iPlayable;
        if (TrackExtKt.hasPurchased(trackPlayable.getTrack())) {
            if (Intrinsics.areEqual(menuItem.a().getValue(), AudioQuality.INSTANCE.e())) {
                PlayActionEntitlementUsageHelper.f153150a.w(eventContext);
                PlayActionEntitlementUsageHelper.f153150a.o(eventContext);
            }
            audioQualityManager.F(iPlayable, menuItem, !Intrinsics.areEqual(audioQualityConfig.S(trackPlayable.getTrack()), menuItem.a().getValue()), trackPlayable.getTrack(), eventContext, j11, list, fromAction);
        } else if (audioQualityManager.J(trackPlayable.getTrack(), menuItem.a().getValue())) {
            if (Intrinsics.areEqual(menuItem.a().getValue(), AudioQuality.INSTANCE.e())) {
                PlayActionEntitlementUsageHelper.f153150a.w(eventContext);
                PlayActionEntitlementUsageHelper.f153150a.o(eventContext);
            }
            audioQualityManager.F(iPlayable, menuItem, !Intrinsics.areEqual(audioQualityConfig.S(trackPlayable.getTrack()), menuItem.a().getValue()), trackPlayable.getTrack(), eventContext, j11, list, fromAction);
        } else if (com.luna.common.arch.db.entity.TrackExtKt.i(iPlayable, menuItem.a().getValue())) {
            eventContext2.setFromAction(companion.b());
            Track track = trackPlayable.getTrack();
            String json = JSONUtilKt.toJson(track.getAlbum());
            DigitalAssetInfo digitalTrackInfo = track.getDigitalTrackInfo();
            HybridNavigator.f129401a.h(audioQualityManager.f153158a, json, (4 & 4) != 0 ? null : digitalTrackInfo != null ? JSONUtilKt.toJson(digitalTrackInfo) : null, (4 & 8) != 0 ? null : null, (4 & 16) != 0 ? null : eventContext2, (4 & 32) != 0 ? null : null);
        } else if (BizEntitlementExtKt.e(menuItem.a().getValue(), PlayableExtKt.getTrack(iPlayable))) {
            AccountManager accountManager = AccountManager.INSTANCE;
            if (!accountManager.isLogin()) {
                IAccountManager.DefaultImpls.login$default(accountManager, null, null, null, null, null, 31, null);
            } else {
                BaseBottomMenu<MenuItem> baseBottomMenu = audioQualityManager.f153160c;
                if (baseBottomMenu != null) {
                    baseBottomMenu.c(new Function0() { // from class: cu.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AudioQualityManager.A(this.f204702a, menuItem, strO);
                        }
                    });
                }
            }
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand("AudioQualityManager", "deal click"));
                } else {
                    ALog.i(lazyLogger.buildTag("AudioQualityManager"), "deal click");
                }
            }
        } else if (menuItem.getF137774c() || audioQualityManager.K(trackPlayable, menuItem.a().getValue())) {
            AccountManager accountManager2 = AccountManager.INSTANCE;
            if (!accountManager2.isLogin()) {
                IAccountManager.DefaultImpls.login$default(accountManager2, null, null, null, null, null, 31, null);
            } else {
                IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
                if (iMemberShipCenterI != null && iMemberShipCenterI.j()) {
                    z11 = true;
                }
                if (z11) {
                    U(audioQualityManager, eventContext, j11, list, null, 8, null);
                } else {
                    Y(audioQualityManager, iPlayable, eventContext, j11, CommercialActionType.VIP_SKU_POP, list, null, 32, null);
                }
            }
        } else {
            AudioQuality value = menuItem.a().getValue();
            AudioQuality.Companion companion2 = AudioQuality.INSTANCE;
            if (Intrinsics.areEqual(value, companion2.e())) {
                IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
                if (!(iMemberShipCenterI2 != null && iMemberShipCenterI2.k())) {
                    IMemberShipCenter iMemberShipCenterI3 = IEntitlementServiceKt.i();
                    if (iMemberShipCenterI3 != null && iMemberShipCenterI3.j()) {
                        z11 = true;
                    }
                    if (!z11) {
                        AccountManager accountManager3 = AccountManager.INSTANCE;
                        if (!accountManager3.isLogin()) {
                            IAccountManager.DefaultImpls.login$default(accountManager3, null, null, null, null, null, 31, null);
                        } else {
                            audioQualityManager.X(iPlayable, eventContext, j11, CommercialActionType.TOP_LEVEL_ENTRANCE, list, new Function0() { // from class: cu.m
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AudioQualityManager.C(this.f204705a, iPlayable, fromAction);
                                }
                            });
                        }
                    } else {
                        if (Intrinsics.areEqual(menuItem.a().getValue(), companion2.e())) {
                            PlayActionEntitlementUsageHelper.f153150a.w(eventContext);
                            PlayActionEntitlementUsageHelper.f153150a.o(eventContext);
                        }
                        audioQualityManager.F(iPlayable, menuItem, !Intrinsics.areEqual(audioQualityConfig.S(trackPlayable.getTrack()), menuItem.a().getValue()), trackPlayable.getTrack(), eventContext, j11, list, fromAction);
                    }
                } else {
                    if (Intrinsics.areEqual(menuItem.a().getValue(), companion2.e())) {
                        PlayActionEntitlementUsageHelper.f153150a.w(eventContext);
                        PlayActionEntitlementUsageHelper.f153150a.o(eventContext);
                    }
                    audioQualityManager.F(iPlayable, menuItem, !Intrinsics.areEqual(audioQualityConfig.S(trackPlayable.getTrack()), menuItem.a().getValue()), trackPlayable.getTrack(), eventContext, j11, list, fromAction);
                }
            } else {
                if (Intrinsics.areEqual(menuItem.a().getValue(), companion2.e())) {
                    PlayActionEntitlementUsageHelper.f153150a.w(eventContext);
                    PlayActionEntitlementUsageHelper.f153150a.o(eventContext);
                }
                audioQualityManager.F(iPlayable, menuItem, !Intrinsics.areEqual(audioQualityConfig.S(trackPlayable.getTrack()), menuItem.a().getValue()), trackPlayable.getTrack(), eventContext, j11, list, fromAction);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String z(MenuItem menuItem, CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) menuItem, (Object) fixed, (Object) null, changeQuickRedirect, true, 97619);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        boolean f137774c = menuItem.getF137774c();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, f137774c ? Constants.VIA_REPORT_TYPE_WPA_STATE : Constants.VIA_REPORT_TYPE_START_GROUP, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit A(final AudioQualityManager audioQualityManager, MenuItem menuItem, String str) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityManager, (Object) menuItem, (Object) str, (Object) null, changeQuickRedirect, true, 97612);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        CommercialExtKt.u(audioQualityManager.f153158a, menuItem.a().getValue(), str, null, new Function0() { // from class: cu.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AudioQualityManager.B(this.f204690a);
            }
        }, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit B(AudioQualityManager audioQualityManager) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityManager, (Object) null, changeQuickRedirect, true, 97601);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        BaseBottomMenu<MenuItem> baseBottomMenu = audioQualityManager.f153160c;
        if (baseBottomMenu != null) {
            baseBottomMenu.l();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(AudioQualityManager audioQualityManager, IPlayable iPlayable, final FromAction fromAction) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityManager, (Object) iPlayable, (Object) fromAction, (Object) null, changeQuickRedirect, true, 97614);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
        boolean z11 = false;
        if (iMemberShipCenterI != null && iMemberShipCenterI.k()) {
            z11 = true;
        }
        if (z11) {
            audioQualityManager.t(iPlayable, AudioQuality.INSTANCE.e(), new Function0() { // from class: cu.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AudioQualityManager.D(fromAction);
                }
            });
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(FromAction fromAction) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fromAction, (Object) null, changeQuickRedirect, true, 97599);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        PlayableQualityArrowConfig playableQualityArrowConfig = PlayableQualityArrowConfig.f165501a;
        if (!playableQualityArrowConfig.value().booleanValue() && Intrinsics.areEqual(fromAction, FromAction.INSTANCE.Y())) {
            Config.DefaultImpls.b(playableQualityArrowConfig, Boolean.TRUE, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E(AudioQualityManager audioQualityManager, EventContext eventContext, long j11, List list, DialogInterface dialogInterface) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQualityManager, (Object) eventContext, j11, (Object) list, (Object) dialogInterface, (Object) null, changeQuickRedirect, true, 97626).isSupported) {
            audioQualityManager.L(eventContext, j11, list);
        }
    }

    private final void F(final IPlayable iPlayable, final MenuItem menuItem, boolean z11, Track track, final EventContext eventContext, final long j11, final List<MenuItem> list, final FromAction fromAction) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null && PatchProxy.proxy(new Object[]{iPlayable, menuItem, new Byte(z11 ? (byte) 1 : (byte) 0), track, eventContext, new Long(j11), list, fromAction}, (Object) this, changeQuickRedirect, false, 97596).isSupported) {
            return;
        }
        final AudioQuality value = menuItem.a().getValue();
        IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
        final Function0 function0 = new Function0() { // from class: cu.p
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AudioQualityManager.G(this.f204712a, eventContext, j11, list, iPlayable, value, menuItem, fromAction);
            }
        };
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (CollectionsKt__CollectionsKt.listOf((Object[]) new AudioQuality[]{companion.g(), companion.d()}).contains(value) && z11 && iEntitlementServiceA != null) {
            iEntitlementServiceA.A(value, this.f153158a, new AudioQualityManager$handleQualityClick$1(this, function0), this.f153162e);
            return;
        }
        BaseBottomMenu<MenuItem> baseBottomMenu = this.f153160c;
        if (baseBottomMenu != null) {
            baseBottomMenu.c(new Function0() { // from class: cu.q
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AudioQualityManager.I(function0);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(final AudioQualityManager audioQualityManager, EventContext eventContext, long j11, List list, IPlayable iPlayable, AudioQuality audioQuality, final MenuItem menuItem, final FromAction fromAction) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{audioQualityManager, eventContext, new Long(j11), list, iPlayable, audioQuality, menuItem, fromAction}, (Object) null, changeQuickRedirect, true, 97603);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        audioQualityManager.L(eventContext, j11, list);
        audioQualityManager.t(iPlayable, audioQuality, new Function0() { // from class: cu.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AudioQualityManager.H(this.f204694a, menuItem, fromAction);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H(AudioQualityManager audioQualityManager, MenuItem menuItem, FromAction fromAction) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityManager, (Object) menuItem, (Object) fromAction, (Object) null, changeQuickRedirect, true, 97621);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        BaseBottomMenu<MenuItem> baseBottomMenu = audioQualityManager.f153160c;
        if (baseBottomMenu != null) {
            baseBottomMenu.e(menuItem);
        }
        PlayableQualityArrowConfig playableQualityArrowConfig = PlayableQualityArrowConfig.f165501a;
        if (!playableQualityArrowConfig.value().booleanValue() && Intrinsics.areEqual(fromAction, FromAction.INSTANCE.Y())) {
            Config.DefaultImpls.b(playableQualityArrowConfig, Boolean.TRUE, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(Function0 function0) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) function0, (Object) null, changeQuickRedirect, true, 97630);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        function0.invoke();
        return Unit.INSTANCE;
    }

    private final void t(IPlayable iPlayable, AudioQuality audioQuality, final Function0<Unit> function0) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) function0, (Object) this, changeQuickRedirect, false, 97607).isSupported) {
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (playingService == null) {
                ToastUtil.showToast$default(ToastUtil.INSTANCE, "切换失败，请稍后再试", false, null, null, 14, null);
                return;
            }
            String audioQualitySelectionBlockMessage = playingService.getAudioQualitySelectionBlockMessage(iPlayable);
            if (audioQualitySelectionBlockMessage != null) {
                ToastUtil.showToast$default(ToastUtil.INSTANCE, audioQualitySelectionBlockMessage, false, null, null, 14, null);
            } else {
                playingService.setUserSelectAudioQualityConfig(iPlayable, audioQuality, new Function1() { // from class: cu.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AudioQualityManager.u(function0, (SetAudioQualityResult) obj);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(Function0 function0, SetAudioQualityResult setAudioQualityResult) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) function0, (Object) setAudioQualityResult, (Object) null, changeQuickRedirect, true, 97597);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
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

    private final boolean d0(IPlayable iPlayable) {
        String audioQualitySelectionBlockMessage;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayable, (Object) this, changeQuickRedirect, false, 97611);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        if (playingService == null || (audioQualitySelectionBlockMessage = playingService.getAudioQualitySelectionBlockMessage(iPlayable)) == null) {
            return false;
        }
        ToastUtil.showToast$default(ToastUtil.INSTANCE, audioQualitySelectionBlockMessage, false, null, null, 14, null);
        return true;
    }

    private final boolean S(Track track, AudioQuality audioQuality, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) audioQuality, z11, (Object) this, changeQuickRedirect, false, 97602);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (audioQuality == null) {
            return false;
        }
        if (track.qualityPlayMapNotEmpty()) {
            return com.luna.common.arch.db.entity.TrackExtKt.i(LoadedQueueExtKt.toPlayable$default(track, new QueueItemRequestInfo(null, null, null, false, false, null, 60, null), null, null, 6, null), audioQuality);
        }
        List<String> qualityOnlyPurchasedCanPlay = track.getQualityOnlyPurchasedCanPlay();
        if (qualityOnlyPurchasedCanPlay == null) {
            qualityOnlyPurchasedCanPlay = CollectionsKt__CollectionsKt.emptyList();
        }
        return qualityOnlyPurchasedCanPlay.contains(QualityExtKt.j(audioQuality, false).getServerKey()) && !z11;
    }

    private final boolean K(TrackPlayable trackPlayable, AudioQuality audioQuality) {
        IMemberShipCenter iMemberShipCenterN;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackPlayable, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 97600);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
        if ((iEntitlementServiceA == null || (iMemberShipCenterN = iEntitlementServiceA.N()) == null || !iMemberShipCenterN.isVip()) ? false : true) {
            return false;
        }
        AudioQuality.Companion companion = AudioQuality.INSTANCE;
        if (Intrinsics.areEqual(audioQuality, companion.a()) || Intrinsics.areEqual(audioQuality, companion.f())) {
            return false;
        }
        return !BizEntitlementExtKt.a(trackPlayable.getTrack(), QualityExtKt.j(audioQuality, false));
    }

    private final boolean J(Track track, AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 97608);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        if (iBenefitCenterC != null) {
            return iBenefitCenterC.F(track, audioQuality != null ? QualityExtKt.j(audioQuality, false) : null);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void Y(AudioQualityManager audioQualityManager, IPlayable iPlayable, EventContext eventContext, long j11, CommercialActionType commercialActionType, List list, Function0 function0, int i11, Object obj) {
        audioQualityManager.X(iPlayable, eventContext, j11, commercialActionType, list, (i11 & 32) != 0 ? null : function0);
    }

    private final void X(IPlayable iPlayable, final EventContext eventContext, final long j11, final CommercialActionType commercialActionType, final List<MenuItem> list, final Function0<Unit> function0) {
        BaseBottomMenu<MenuItem> baseBottomMenu;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null && PatchProxy.proxy(new Object[]{iPlayable, eventContext, new Long(j11), commercialActionType, list, function0}, (Object) this, changeQuickRedirect, false, 97625).isSupported) {
            return;
        }
        if (iPlayable == null || (baseBottomMenu = this.f153160c) == null) {
            return;
        }
        baseBottomMenu.c(new Function0() { // from class: cu.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AudioQualityManager.Z(this.f204721a, eventContext, j11, list, commercialActionType, function0);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(final AudioQualityManager audioQualityManager, EventContext eventContext, long j11, List list, CommercialActionType commercialActionType, final Function0 function0) {
        IHybridServices hybridService;
        Map mapB;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{audioQualityManager, eventContext, new Long(j11), list, commercialActionType, function0}, (Object) null, changeQuickRedirect, true, 97605);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        audioQualityManager.L(eventContext, j11, list);
        eventContext.setEnterMethod("music_quality");
        eventContext.setFromAction(audioQualityManager.w());
        IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
        eventContext.setSellVipType(iUpsellCenterL != null ? iUpsellCenterL.C() : null);
        CommercialLogger.f119754a.d(eventContext, new Function1() { // from class: cu.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AudioQualityManager.a0((EventContext) obj);
            }
        });
        eventContext.update("action_type", commercialActionType.getType());
        IUpsellCenter iUpsellCenterL2 = IEntitlementServiceKt.l();
        NetUpsellInfo netUpsellInfoF = iUpsellCenterL2 != null ? iUpsellCenterL2.f(NetUpsellInfo.QUALITY_CHANGE_POPUP, new UpsellRequestBean(null, Boolean.TRUE, null, 4, null)) : null;
        String upsellUrl = netUpsellInfoF != null ? netUpsellInfoF.getUpsellUrl() : null;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ICommercialService iCommercialServiceA = ICommercialServiceKt.a();
        if (iCommercialServiceA != null && (mapB = ICommercialService.DefaultImpls.b(iCommercialServiceA, NetUpsellInfo.QUALITY_CHANGE_POPUP, netUpsellInfoF, null, 4, null)) != null) {
            linkedHashMap.putAll(mapB);
        }
        if (!(upsellUrl == null || upsellUrl.length() == 0) && (hybridService = IHybridServicesKt.getHybridService()) != null) {
            IHybridServices.DefaultImpls.openHybridDialog$default(hybridService, audioQualityManager.f153158a, Uri.parse(upsellUrl), linkedHashMap, null, eventContext, null, null, null, null, new Function0() { // from class: cu.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AudioQualityManager.c0(function0, audioQualityManager);
                }
            }, null, null, null, 7616, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String a0(EventContext eventContext) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) eventContext, (Object) null, changeQuickRedirect, true, 97629);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return CreatorId.f119812a.o(new Function1() { // from class: cu.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AudioQualityManager.b0((CreatorId.Fixed) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String b0(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 97606);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit c0(Function0 function0, AudioQualityManager audioQualityManager) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) function0, (Object) audioQualityManager, (Object) null, changeQuickRedirect, true, 97631);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
        BaseBottomMenu<MenuItem> baseBottomMenu = audioQualityManager.f153160c;
        if (baseBottomMenu != null) {
            baseBottomMenu.l();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void U(AudioQualityManager audioQualityManager, EventContext eventContext, long j11, List list, Function0 function0, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            function0 = null;
        }
        audioQualityManager.T(eventContext, j11, list, function0);
    }

    private final void T(final EventContext eventContext, final long j11, final List<MenuItem> list, Function0<Unit> function0) {
        BaseBottomMenu<MenuItem> baseBottomMenu;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) eventContext, j11, (Object) list, (Object) function0, (Object) this, changeQuickRedirect, false, 97617).isSupported) && (baseBottomMenu = this.f153160c) != null) {
            baseBottomMenu.c(new Function0() { // from class: cu.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AudioQualityManager.V(this.f204708a, eventContext, j11, list);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(AudioQualityManager audioQualityManager, EventContext eventContext, long j11, List list) {
        String value;
        VipStatus vipStatusE;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityManager, (Object) eventContext, j11, (Object) list, (Object) null, changeQuickRedirect, true, 97623);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        audioQualityManager.L(eventContext, j11, list);
        eventContext.setEnterMethod("music_quality");
        eventContext.setFromAction(audioQualityManager.w());
        IUpsellCenter iUpsellCenterL = IEntitlementServiceKt.l();
        eventContext.setSellVipType(iUpsellCenterL != null ? iUpsellCenterL.C() : null);
        eventContext.setCreatorId(CreatorId.f119812a.o(new Function1() { // from class: cu.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AudioQualityManager.W((CreatorId.Fixed) obj);
            }
        }));
        IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
        if (iMemberShipCenterI == null || (vipStatusE = iMemberShipCenterI.e()) == null || (value = vipStatusE.getValue()) == null) {
            value = VipStatus.FREE_VIP.getValue();
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("vip_stage", value));
        mapMutableMapOf.put("guest_vip_stage", VipStatus.SVIP.getValue());
        ILunaNavigator navigator = NavigationExtKt.getNavigator(audioQualityManager.f153158a, eventContext);
        if (navigator != null) {
            IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
            boolean z11 = iMemberShipCenterI2 != null && iMemberShipCenterI2.j();
            DefaultUrlToVipCenterConfig defaultUrlToVipCenterConfig = DefaultUrlToVipCenterConfig.f129389b;
            if (defaultUrlToVipCenterConfig.H() && z11) {
                DefaultUrlToVipCenterConfig.K(defaultUrlToVipCenterConfig, navigator, null, null, 6, null);
            } else {
                HybridNavigator.t(HybridNavigator.f129401a, navigator, null, mapMutableMapOf, null, false, 26, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String W(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 97624);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    private final void v(MenuItem menuItem, EventContext eventContext, String str) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) menuItem, (Object) eventContext, (Object) str, (Object) this, changeQuickRedirect, false, 97604).isSupported) {
            if (!menuItem.getF137774c()) {
                this.f153159b = QualityManager.f180902a.h(menuItem.a().getValue());
            }
            P(eventContext, str);
        }
    }

    private final FromAction w() {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 97610);
            if (patchProxyResultProxy.isSupported) {
                return (FromAction) patchProxyResultProxy.result;
            }
        }
        FromAction fromAction = this.f153161d;
        return fromAction == null ? FromAction.INSTANCE.X() : fromAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String N(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 97598);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    private final void L(EventContext eventContext, long j11, List<MenuItem> list) {
        String label;
        Object next;
        Option<AudioQuality> optionA;
        AudioQuality value;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) eventContext, j11, (Object) list, (Object) this, changeQuickRedirect, false, 97620).isSupported) {
            ActionSheetCloseEvent actionSheetCloseEvent = new ActionSheetCloseEvent(ActionSheetType.MUSIC_QUALITY_SELECT);
            actionSheetCloseEvent.setStayTime(System.currentTimeMillis() - j11);
            String str = this.f153159b;
            actionSheetCloseEvent.setCloseMethod(str == null || str.length() == 0 ? "close" : "click");
            actionSheetCloseEvent.setClickRank(this.f153159b);
            Iterator<T> it = list.iterator();
            do {
                label = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((MenuItem) next).getF137773b());
            MenuItem menuItem = (MenuItem) next;
            if (menuItem != null && (optionA = menuItem.a()) != null && (value = optionA.getValue()) != null) {
                label = value.getLabel();
            }
            actionSheetCloseEvent.setCurrentMusicQuality(label);
            EventContext eventContextClone$default = EventContext.clone$default(eventContext, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
            eventContextClone$default.setFromAction(w());
            DefaultTeaLoggerKt.getLogger(eventContextClone$default).logEvent(actionSheetCloseEvent);
        }
    }

    private final void P(EventContext eventContext, String str) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) eventContext, (Object) str, (Object) this, changeQuickRedirect, false, 97609).isSupported) {
            EventContext eventContextClone$default = EventContext.clone$default(eventContext, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
            eventContextClone$default.setFromAction(w());
            CommercialLogger.f119754a.f(eventContextClone$default, str, (4194292 & 4) != 0 ? CommercialActionType.TOP_LEVEL_ENTRANCE : CommercialActionType.TOP_LEVEL_ENTRANCE, CommercialEntryType.VIP_ENTRY, (4194292 & 16) != 0 ? null : null, (4194292 & 32) != 0 ? null : null, (4194292 & 64) != 0 ? null : null, (4194292 & 128) != 0 ? null : null, (4194292 & 256) != 0 ? null : null, (4194292 & 512) != 0 ? null : null, (4194292 & 1024) != 0 ? null : null, (4194292 & 2048) != 0 ? null : null, (4194292 & 4096) != 0 ? null : null, (4194292 & 8192) != 0 ? null : null, (4194292 & 16384) != 0 ? null : null, (32768 & 4194292) != 0 ? null : null, (65536 & 4194292) != 0 ? null : null, (131072 & 4194292) != 0 ? null : null, (262144 & 4194292) != 0 ? Boolean.FALSE : null, (524288 & 4194292) != 0 ? null : null, (1048576 & 4194292) != 0 ? null : null, (4194292 & 2097152) != 0 ? null : null);
        }
    }

    private final void O(TrackPlayable trackPlayable, EventContext eventContext) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) trackPlayable, (Object) eventContext, (Object) this, changeQuickRedirect, false, 97627).isSupported) {
            ViewClickEvent viewClickEvent = new ViewClickEvent(ViewClickEvent.Type.f181876a2.w0(), null, null, null, null, 30, null);
            viewClickEvent.setGroupType(GroupType.INSTANCE.getTRACK());
            viewClickEvent.getExtras().put("is_star_guard", IEntitlementServiceKt.m(trackPlayable.getTrack()));
            DefaultTeaLoggerKt.getLogger(eventContext).logEvent(viewClickEvent);
        }
    }

    private final void Q(IPlayable iPlayable, EventContext eventContext) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) eventContext, (Object) this, changeQuickRedirect, false, 97618).isSupported) {
            PlayActionEntitlementUsageHelper.f153150a.q(iPlayable, eventContext);
        }
    }

    private final void R(IPlayable iPlayable, EventContext eventContext) {
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) eventContext, (Object) this, changeQuickRedirect, false, 97628).isSupported) {
            PlayActionEntitlementUsageHelper.f153150a.y(iPlayable, eventContext);
        }
    }

    private final void M(TrackPlayable trackPlayable, EventContext eventContext, List<MenuItem> list) {
        boolean z11;
        Object next;
        Option<AudioQuality> optionA;
        AudioQuality value;
        ChangeQuickRedirect changeQuickRedirect = f153157f;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) trackPlayable, (Object) eventContext, (Object) list, (Object) this, changeQuickRedirect, false, 97615).isSupported) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (Intrinsics.areEqual(((MenuItem) obj).a().getValue().getLabel(), AudioQuality.INSTANCE.e().getLabel())) {
                    arrayList.add(obj);
                }
            }
            boolean z12 = true;
            boolean z13 = !arrayList.isEmpty();
            ActionSheetShowEvent actionSheetShowEvent = new ActionSheetShowEvent(ActionSheetType.MUSIC_QUALITY_SELECT);
            actionSheetShowEvent.setType(z13 ? "1" : "0");
            boolean z14 = list instanceof Collection;
            if (!z14 || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((MenuItem) it.next()).a().getValue(), AudioQuality.INSTANCE.g())) {
                            z11 = true;
                            break;
                        }
                    } else {
                        z11 = false;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
            String label = null;
            actionSheetShowEvent.setSpatialShow(Integer.valueOf(BooleanExtKt.toInt$default(Boolean.valueOf(z11), 0, 1, null)));
            Iterator<T> it2 = list.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!((MenuItem) next).getF137773b());
            MenuItem menuItem = (MenuItem) next;
            if (menuItem != null && (optionA = menuItem.a()) != null && (value = optionA.getValue()) != null) {
                label = value.getLabel();
            }
            actionSheetShowEvent.setCurrentMusicQuality(label);
            actionSheetShowEvent.getExtras().put("is_star_guard", IEntitlementServiceKt.m(trackPlayable.getTrack()));
            EventContext eventContextClone$default = EventContext.clone$default(eventContext, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
            eventContextClone$default.setFromAction(w());
            DefaultTeaLoggerKt.getLogger(eventContextClone$default).logEvent(actionSheetShowEvent);
            if (!z14 || !list.isEmpty()) {
                Iterator<T> it3 = list.iterator();
                do {
                    if (!it3.hasNext()) {
                        z12 = false;
                        break;
                    }
                } while (!((MenuItem) it3.next()).getF137774c());
            } else {
                z12 = false;
                break;
            }
            if (z12) {
                CommercialLogger.f119754a.i(eventContextClone$default, CreatorId.f119812a.o(new Function1() { // from class: cu.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AudioQualityManager.N((CreatorId.Fixed) obj2);
                    }
                }), (1048572 & 4) != 0 ? CommercialActionType.TOP_LEVEL_ENTRANCE : CommercialActionType.TOP_LEVEL_ENTRANCE, (1048572 & 8) != 0 ? null : null, (1048572 & 16) != 0 ? null : null, (1048572 & 32) != 0 ? null : null, (1048572 & 64) != 0 ? null : null, (1048572 & 128) != 0 ? null : null, (1048572 & 256) != 0 ? null : null, (1048572 & 512) != 0 ? null : null, (1048572 & 1024) != 0 ? null : null, (1048572 & 2048) != 0 ? null : null, (1048572 & 4096) != 0 ? null : null, (1048572 & 8192) != 0 ? null : null, (1048572 & 16384) != 0 ? null : null, (32768 & 1048572) != 0 ? null : null, (65536 & 1048572) != 0 ? null : null, (131072 & 1048572) != 0 ? null : null, (262144 & 1048572) != 0 ? null : null, (1048572 & 524288) != 0 ? null : null);
            }
        }
    }
}
