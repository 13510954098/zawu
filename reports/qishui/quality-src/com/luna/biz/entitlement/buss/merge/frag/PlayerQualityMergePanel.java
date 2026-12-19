package com.luna.biz.entitlement.buss.merge.frag;

import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.content.res.ResourcesCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.luna.biz.ad.IAdService;
import com.luna.biz.ad.IAdServiceKt;
import com.luna.biz.ad.data.AdTaskData;
import com.luna.biz.ad.data.AdType;
import com.luna.biz.ad.data.reward.AdRewardTaskInfo;
import com.luna.biz.ad.data.reward.RewardDialogEnterType;
import com.luna.biz.ad.data.reward.RewardEnterMethod;
import com.luna.biz.ad.data.reward.RewardTaskType;
import com.luna.biz.commercial.datareport.CommercialActionType;
import com.luna.biz.commercial.datareport.CommercialEntryType;
import com.luna.biz.commercial.datareport.CommercialLogger;
import com.luna.biz.commercial.datareport.CommercialStyleType;
import com.luna.biz.commercial.datareport.CommercialToolsExt;
import com.luna.biz.commercial.datareport.CreatorId;
import com.luna.biz.commercial.utils.CommercialExtKt;
import com.luna.biz.entitlement.AbsCommerceInfoListener;
import com.luna.biz.entitlement.IEntitlementService;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.MixedAudioTrialPluginImpl;
import com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController;
import com.luna.biz.entitlement.buss.merge.abs.IMergePanelParentController;
import com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController;
import com.luna.biz.entitlement.buss.merge.adapter.PlayerQualityAdapter;
import com.luna.biz.entitlement.buss.merge.ext.BannerEventExtKt;
import com.luna.biz.entitlement.buss.merge.ext.MergePanelExtKt;
import com.luna.biz.entitlement.buss.merge.ext.MergePanelRouterExtKt;
import com.luna.biz.entitlement.buss.merge.frag.vm.PlayerQualityVM;
import com.luna.biz.entitlement.buss.merge.holder.PlayerQualityHolderData;
import com.luna.biz.entitlement.buss.merge.view.CustomSwitch;
import com.luna.biz.entitlement.config.QEDecoupleStyleExp;
import com.luna.biz.entitlement.config.SwitcherBenefitRecordKt;
import com.luna.biz.entitlement.core.commerceinfo.CommerceInfoSceneOffersInclude;
import com.luna.biz.entitlement.core.commerceinfo.entity.CommerceInfoSceneOfferEntity;
import com.luna.biz.entitlement.core.commerceinfo.include.CommerceInfoBenefitBaseInclude;
import com.luna.biz.entitlement.entity.VipEntrance;
import com.luna.biz.entitlement.ext.AudioActivityEventExtKt;
import com.luna.biz.entitlement.ext.BizEntitlementExtKt;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelOpenParams;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelPanelType;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelQualityScene;
import com.luna.biz.entitlement.scene.panel.IEntitlementPanelScene;
import com.luna.biz.entitlement.scene.panel.IEntitlementPanelSceneKt;
import com.luna.biz.entitlement.spi.AudioActivityTrialStatus;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.entitlement.spi.IDeviceEnhanceCenter;
import com.luna.biz.entitlement.spi.IDeviceEnhanceCenterKt;
import com.luna.biz.entitlement.spi.IIncentiveCenter;
import com.luna.biz.entitlement.spi.IMemberShipCenter;
import com.luna.biz.entitlement.spi.MixedAudioTrial;
import com.luna.biz.playing.IPlayableExtKt;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.biz.playing.quality.SetAudioQualityResult;
import com.luna.common.account.AccountManager;
import com.luna.common.account.IAccountManager;
import com.luna.common.arch.commercial.HiResQualityConfigKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.commercial.SpatialV2UpgradeTagSession;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.db.entity.VipStatus;
import com.luna.common.arch.device.DeviceEnhanceInfo;
import com.luna.common.arch.device.IOutputDeviceStatusListener;
import com.luna.common.arch.device.OutputDevice;
import com.luna.common.arch.device.OutputDeviceManager;
import com.luna.common.arch.device.OutputDeviceType;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.navigation.FragmentMonitor;
import com.luna.common.arch.net.BaseResponse;
import com.luna.common.arch.net.entity.commerce.FixEntranceStyle;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.TrackPlayable;
import com.luna.common.arch.tea.event.ViewClickEvent;
import com.luna.common.arch.tea.event.ViewShowEvent;
import com.luna.common.arch.thread.BachExecutors;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.arch.util.countdown.AdvancedCountdownTimer;
import com.luna.common.arch.util.system.ViewZoomUtilKt;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.IShadowPlayerController;
import com.luna.common.player.effect.EffectLoadContext;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.IQueueItem;
import com.luna.common.player.queue.api.PlaySessionState;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.FromAction;
import com.luna.common.tea.Page;
import com.luna.common.tea.event.BaseEvent;
import com.luna.common.ui.actionsheet.ActionSheetStyle;
import com.luna.common.ui.actionsheet.ActionSheetStyleOwner;
import com.luna.common.ui.gradient.GradientTextView;
import com.luna.common.ui.iconfont.IconFontView;
import com.luna.common.util.ContextUtil;
import com.luna.common.util.DateUtilKt;
import com.luna.common.util.ext.BooleanExtKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.common.util.ext.RxExtKt;
import com.luna.common.util.ext.view.ViewExtKt;
import com.luna.music.R;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import com.tencent.connect.common.Constants;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000¤\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b:\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012*\u0004¨\u0001«\u0001\u0018\u0000 ¥\u00022\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0004¥\u0002¦\u0002B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\n\u0010¥\u0001\u001a\u00030¦\u0001H\u0016J\u001f\u0010\u00ad\u0001\u001a\u00030®\u00012\u0007\u0010¯\u0001\u001a\u00020*2\n\u0010°\u0001\u001a\u0005\u0018\u00010±\u0001H\u0016J\n\u0010²\u0001\u001a\u00030®\u0001H\u0016J\n\u0010³\u0001\u001a\u00030®\u0001H\u0002J\n\u0010´\u0001\u001a\u00030®\u0001H\u0002J\n\u0010µ\u0001\u001a\u00030¶\u0001H\u0002J\n\u0010·\u0001\u001a\u00030¶\u0001H\u0002J\n\u0010¸\u0001\u001a\u00030®\u0001H\u0002J\n\u0010¹\u0001\u001a\u00030®\u0001H\u0002J\u0014\u0010º\u0001\u001a\u00030®\u00012\b\u0010»\u0001\u001a\u00030¼\u0001H\u0002J\u0014\u0010½\u0001\u001a\u00030®\u00012\b\u0010¾\u0001\u001a\u00030¿\u0001H\u0002J\n\u0010À\u0001\u001a\u00030®\u0001H\u0002J\n\u0010Á\u0001\u001a\u00030®\u0001H\u0002J\u0014\u0010Â\u0001\u001a\u00030®\u00012\b\u0010Ã\u0001\u001a\u00030¼\u0001H\u0002J\u0014\u0010Ä\u0001\u001a\u00030®\u00012\b\u0010Å\u0001\u001a\u00030¶\u0001H\u0002J\n\u0010Æ\u0001\u001a\u00030®\u0001H\u0002J\u0016\u0010Ç\u0001\u001a\u00030®\u00012\n\u0010È\u0001\u001a\u0005\u0018\u00010¼\u0001H\u0002J\n\u0010É\u0001\u001a\u00030®\u0001H\u0002J\u0014\u0010Ê\u0001\u001a\u00030®\u00012\b\u0010È\u0001\u001a\u00030¼\u0001H\u0002J\b\u0010Ë\u0001\u001a\u00030®\u0001J\b\u0010Ì\u0001\u001a\u00030®\u0001J\u0014\u0010Í\u0001\u001a\u00030®\u00012\b\u0010Î\u0001\u001a\u00030Ï\u0001H\u0002J\n\u0010Ð\u0001\u001a\u00030¶\u0001H\u0002J\n\u0010Ñ\u0001\u001a\u00030¶\u0001H\u0002J\n\u0010Ò\u0001\u001a\u00030¶\u0001H\u0002J\u001e\u0010Ó\u0001\u001a\u00030®\u00012\b\u0010Ô\u0001\u001a\u00030¼\u00012\b\u0010Õ\u0001\u001a\u00030¼\u0001H\u0002J\n\u0010Ö\u0001\u001a\u00030¶\u0001H\u0002J\u001e\u0010×\u0001\u001a\u00030®\u00012\b\u0010Ø\u0001\u001a\u00030¼\u00012\b\u0010Ù\u0001\u001a\u00030¼\u0001H\u0002J\u001e\u0010Ú\u0001\u001a\u00030®\u00012\b\u0010Û\u0001\u001a\u00030Ü\u00012\b\u0010Ý\u0001\u001a\u00030¶\u0001H\u0002J2\u0010Þ\u0001\u001a\u00030®\u00012\b\u0010Ý\u0001\u001a\u00030¶\u00012\b\u0010Ø\u0001\u001a\u00030¼\u00012\b\u0010Ù\u0001\u001a\u00030¼\u00012\b\u0010ß\u0001\u001a\u00030¼\u0001H\u0002J\u001e\u0010à\u0001\u001a\u00030®\u00012\b\u0010Ø\u0001\u001a\u00030¼\u00012\b\u0010Ù\u0001\u001a\u00030¼\u0001H\u0002J2\u0010á\u0001\u001a\u00030®\u00012\b\u0010Û\u0001\u001a\u00030Ü\u00012\b\u0010Ý\u0001\u001a\u00030¶\u00012\b\u0010Ø\u0001\u001a\u00030¼\u00012\b\u0010Ù\u0001\u001a\u00030¼\u0001H\u0002J(\u0010â\u0001\u001a\u00030®\u00012\b\u0010Û\u0001\u001a\u00030Ü\u00012\b\u0010Ø\u0001\u001a\u00030¼\u00012\b\u0010Ù\u0001\u001a\u00030¼\u0001H\u0002J\u001e\u0010ã\u0001\u001a\u00030®\u00012\b\u0010ä\u0001\u001a\u00030¶\u00012\b\u0010ß\u0001\u001a\u00030¼\u0001H\u0002J\u001e\u0010å\u0001\u001a\u00030®\u00012\b\u0010ä\u0001\u001a\u00030¶\u00012\b\u0010ß\u0001\u001a\u00030¼\u0001H\u0002J\u0014\u0010æ\u0001\u001a\u00030®\u00012\b\u0010ç\u0001\u001a\u00030è\u0001H\u0002J\u001e\u0010é\u0001\u001a\u00030¼\u00012\b\u0010ä\u0001\u001a\u00030¶\u00012\b\u0010ß\u0001\u001a\u00030¼\u0001H\u0002J\n\u0010ê\u0001\u001a\u00030¶\u0001H\u0002J\u001e\u0010ë\u0001\u001a\u00030®\u00012\b\u0010Ø\u0001\u001a\u00030¼\u00012\b\u0010ß\u0001\u001a\u00030¼\u0001H\u0002J\u0016\u0010ì\u0001\u001a\u00030®\u00012\n\b\u0002\u0010í\u0001\u001a\u00030¶\u0001H\u0002J\n\u0010î\u0001\u001a\u00030®\u0001H\u0002J\n\u0010ï\u0001\u001a\u00030®\u0001H\u0002J\u0014\u0010ð\u0001\u001a\u00030®\u00012\b\u0010ñ\u0001\u001a\u00030¶\u0001H\u0002J\n\u0010ò\u0001\u001a\u00030®\u0001H\u0002J\u0016\u0010ó\u0001\u001a\u00030®\u00012\n\b\u0002\u0010È\u0001\u001a\u00030¼\u0001H\u0002J\n\u0010ô\u0001\u001a\u00030®\u0001H\u0002J\u0018\u0010õ\u0001\u001a\u00030®\u00012\f\b\u0002\u0010ö\u0001\u001a\u0005\u0018\u00010\u0099\u0001H\u0002J\b\u0010÷\u0001\u001a\u00030®\u0001J0\u0010ø\u0001\u001a\u00030®\u00012\t\u0010ù\u0001\u001a\u0004\u0018\u00010\u000e2\b\u0010ú\u0001\u001a\u00030\u0099\u00012\u000f\u0010û\u0001\u001a\n\u0012\u0005\u0012\u00030®\u00010ü\u0001H\u0002J\u0016\u0010ý\u0001\u001a\u0005\u0018\u00010þ\u00012\b\u0010ÿ\u0001\u001a\u00030\u0080\u0002H\u0002J\n\u0010\u0081\u0002\u001a\u00030®\u0001H\u0002J\n\u0010\u0082\u0002\u001a\u00030®\u0001H\u0002J\n\u0010\u0083\u0002\u001a\u00030®\u0001H\u0002J\f\u0010\u0084\u0002\u001a\u0005\u0018\u00010\u0085\u0002H\u0002J\n\u0010\u0086\u0002\u001a\u00030®\u0001H\u0002J\u0014\u0010\u0087\u0002\u001a\u00030®\u00012\b\u0010\u0088\u0002\u001a\u00030¼\u0001H\u0002J\n\u0010\u0089\u0002\u001a\u00030®\u0001H\u0002J'\u0010\u008a\u0002\u001a\u00030®\u00012\b\u0010\u008b\u0002\u001a\u00030¿\u00012\u0011\u0010\u008c\u0002\u001a\f\u0012\u0005\u0012\u00030\u0099\u0001\u0018\u00010\u008d\u0002H\u0002J*\u0010\u008e\u0002\u001a\u0005\u0018\u00010\u0099\u00012\u0011\u0010\u008c\u0002\u001a\f\u0012\u0005\u0012\u00030\u0099\u0001\u0018\u00010\u008d\u00022\t\u0010\u008f\u0002\u001a\u0004\u0018\u00010\u000eH\u0002J\n\u0010\u0090\u0002\u001a\u00030®\u0001H\u0002J \u0010\u0091\u0002\u001a\u00030®\u00012\b\u0010\u0092\u0002\u001a\u00030¼\u00012\n\u0010\u0093\u0002\u001a\u0005\u0018\u00010¼\u0001H\u0002J\n\u0010\u009e\u0002\u001a\u00030¶\u0001H\u0016J\u0014\u0010\u009f\u0002\u001a\u00030®\u00012\b\u0010ö\u0001\u001a\u00030\u0099\u0001H\u0016J\n\u0010 \u0002\u001a\u00030®\u0001H\u0016J\u001f\u0010¡\u0002\u001a\u00030®\u00012\u0007\u0010¢\u0002\u001a\u00020\u00012\n\u0010£\u0002\u001a\u0005\u0018\u00010\u0095\u0002H\u0016J\n\u0010¤\u0002\u001a\u00030®\u0001H\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010#\u001a\u0004\u0018\u00010$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b%\u0010&R\u001d\u0010)\u001a\u0004\u0018\u00010*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010(\u001a\u0004\b+\u0010,R\u001d\u0010.\u001a\u0004\u0018\u00010*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010(\u001a\u0004\b/\u0010,R\u001d\u00101\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010(\u001a\u0004\b3\u00104R\u001d\u00106\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b7\u00104R\u001d\u00109\u001a\u0004\u0018\u00010*8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b;\u0010(\u001a\u0004\b:\u0010,R\u001d\u0010<\u001a\u0004\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b>\u0010(\u001a\u0004\b=\u00104R\u001d\u0010?\u001a\u0004\u0018\u00010@8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bC\u0010(\u001a\u0004\bA\u0010BR\u001d\u0010D\u001a\u0004\u0018\u00010*8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bF\u0010(\u001a\u0004\bE\u0010,R\u001d\u0010G\u001a\u0004\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bI\u0010(\u001a\u0004\bH\u00104R\u001d\u0010J\u001a\u0004\u0018\u00010@8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bL\u0010(\u001a\u0004\bK\u0010BR\u001d\u0010M\u001a\u0004\u0018\u00010N8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010(\u001a\u0004\bO\u0010PR\u001d\u0010R\u001a\u0004\u0018\u00010*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010(\u001a\u0004\bS\u0010,R\u001d\u0010U\u001a\u0004\u0018\u00010*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010(\u001a\u0004\bV\u0010,R\u001d\u0010X\u001a\u0004\u0018\u00010Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010(\u001a\u0004\bZ\u0010[R\u001d\u0010]\u001a\u0004\u0018\u00010@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010(\u001a\u0004\b^\u0010BR\u001d\u0010`\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010(\u001a\u0004\ba\u00104R\u001d\u0010c\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010(\u001a\u0004\bd\u00104R\u001d\u0010f\u001a\u0004\u0018\u00010*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010(\u001a\u0004\bg\u0010,R\u001d\u0010i\u001a\u0004\u0018\u00010Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010(\u001a\u0004\bj\u0010[R\u001d\u0010l\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010(\u001a\u0004\bm\u00104R\u001d\u0010o\u001a\u0004\u0018\u0001028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010(\u001a\u0004\bp\u00104R\u001d\u0010r\u001a\u0004\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bt\u0010(\u001a\u0004\bs\u00104R\u001d\u0010u\u001a\u0004\u0018\u00010@8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bw\u0010(\u001a\u0004\bv\u0010BR\u001d\u0010x\u001a\u0004\u0018\u00010*8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\bz\u0010(\u001a\u0004\by\u0010,R\u001d\u0010{\u001a\u0004\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b}\u0010(\u001a\u0004\b|\u00104R\u001e\u0010~\u001a\u0004\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\r\n\u0005\b\u0080\u0001\u0010(\u001a\u0004\b\u007f\u00104R \u0010\u0081\u0001\u001a\u0004\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\u000e\n\u0005\b\u0083\u0001\u0010(\u001a\u0005\b\u0082\u0001\u00104R \u0010\u0084\u0001\u001a\u0004\u0018\u00010@8VX\u0096\u0084\u0002¢\u0006\u000e\n\u0005\b\u0086\u0001\u0010(\u001a\u0005\b\u0085\u0001\u0010BR \u0010\u0087\u0001\u001a\u0004\u0018\u00010*8VX\u0096\u0084\u0002¢\u0006\u000e\n\u0005\b\u0089\u0001\u0010(\u001a\u0005\b\u0088\u0001\u0010,R \u0010\u008a\u0001\u001a\u0004\u0018\u0001028VX\u0096\u0084\u0002¢\u0006\u000e\n\u0005\b\u008c\u0001\u0010(\u001a\u0005\b\u008b\u0001\u00104R \u0010\u008d\u0001\u001a\u0004\u0018\u00010@8VX\u0096\u0084\u0002¢\u0006\u000e\n\u0005\b\u008f\u0001\u0010(\u001a\u0005\b\u008e\u0001\u0010BR \u0010\u0090\u0001\u001a\u0004\u0018\u00010N8VX\u0096\u0084\u0002¢\u0006\u000e\n\u0005\b\u0092\u0001\u0010(\u001a\u0005\b\u0091\u0001\u0010PR\"\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b\u0097\u0001\u0010(\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0012\u0010\u0098\u0001\u001a\u0005\u0018\u00010\u0099\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u009a\u0001\u001a\u00030\u009b\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u009c\u0001\u001a\u00030\u009b\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010(\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R \u0010 \u0001\u001a\u00030¡\u00018VX\u0096\u0084\u0002¢\u0006\u000f\n\u0005\b¤\u0001\u0010(\u001a\u0006\b¢\u0001\u0010£\u0001R\u0013\u0010§\u0001\u001a\u00030¨\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010©\u0001R\u0013\u0010ª\u0001\u001a\u00030«\u0001X\u0082\u0004¢\u0006\u0005\n\u0003\u0010¬\u0001R\u001a\u0010\u0094\u0002\u001a\u0005\u0018\u00010\u0095\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0096\u0002\u0010\u0097\u0002R\u0018\u0010\u0098\u0002\u001a\u00030¼\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0099\u0002\u0010\u009a\u0002R\u0019\u0010\u009b\u0002\u001a\u0004\u0018\u00010\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u009c\u0002\u0010\u009d\u0002¨\u0006§\u0002"}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel;", "Lcom/luna/common/arch/page/fragment/BaseFragment;", "Lcom/luna/biz/entitlement/buss/merge/abs/IMergePanelChildController;", "Lcom/luna/biz/entitlement/buss/merge/abs/IPlayerQualityPanelController;", "Lcom/luna/common/ui/actionsheet/ActionSheetStyleOwner;", "<init>", "()V", "mAdapter", "Lcom/luna/biz/entitlement/buss/merge/adapter/PlayerQualityAdapter;", "spatialV2UpgradeTagSession", "Lcom/luna/common/arch/commercial/SpatialV2UpgradeTagSession;", "viewModel", "Lcom/luna/biz/entitlement/buss/merge/frag/vm/PlayerQualityVM;", "mCurPlayable", "Lcom/luna/common/player/queue/api/IPlayable;", "getMCurPlayable", "()Lcom/luna/common/player/queue/api/IPlayable;", "setMCurPlayable", "(Lcom/luna/common/player/queue/api/IPlayable;)V", "mergePanel", "Lcom/luna/biz/entitlement/buss/merge/abs/IMergePanelParentController;", "getMergePanel", "()Lcom/luna/biz/entitlement/buss/merge/abs/IMergePanelParentController;", "setMergePanel", "(Lcom/luna/biz/entitlement/buss/merge/abs/IMergePanelParentController;)V", "countDownDisposable", "Lio/reactivex/disposables/Disposable;", "qeCountDownDisposable", "qeCountDownTimer", "Lcom/luna/common/arch/util/countdown/AdvancedCountdownTimer;", "joinQualityActivityDisposable", "currentIncentiveQEBannerState", "Lcom/luna/biz/entitlement/buss/merge/frag/IncentiveQEBannerHelper$BannerState;", "deviceEnhanceBannerShowLogged", "Ljava/util/concurrent/atomic/AtomicBoolean;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "recyclerView$delegate", "Lkotlin/Lazy;", "root", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "root$delegate", "freeLl", "getFreeLl", "freeLl$delegate", "freeDescTv", "Landroid/widget/TextView;", "getFreeDescTv", "()Landroid/widget/TextView;", "freeDescTv$delegate", "freeCountDownTv", "getFreeCountDownTv", "freeCountDownTv$delegate", "bannerRoot", "getBannerRoot", "bannerRoot$delegate", "tvTitle", "getTvTitle", "tvTitle$delegate", "ivTitleVIP", "Landroid/widget/ImageView;", "getIvTitleVIP", "()Landroid/widget/ImageView;", "ivTitleVIP$delegate", "descRoot", "getDescRoot", "descRoot$delegate", "tvDescHead", "getTvDescHead", "tvDescHead$delegate", "ivSVIP", "getIvSVIP", "ivSVIP$delegate", "ivEnter", "Lcom/luna/common/ui/iconfont/IconFontView;", "getIvEnter", "()Lcom/luna/common/ui/iconfont/IconFontView;", "ivEnter$delegate", "qeDecoupleBannerRoot", "getQeDecoupleBannerRoot", "qeDecoupleBannerRoot$delegate", "qeDecoupleVipBanner", "getQeDecoupleVipBanner", "qeDecoupleVipBanner$delegate", "qeDecoupleVipTitle", "Lcom/luna/common/ui/gradient/GradientTextView;", "getQeDecoupleVipTitle", "()Lcom/luna/common/ui/gradient/GradientTextView;", "qeDecoupleVipTitle$delegate", "qeDecoupleVipTitleIcon", "getQeDecoupleVipTitleIcon", "qeDecoupleVipTitleIcon$delegate", "qeDecoupleVipSubtitle", "getQeDecoupleVipSubtitle", "qeDecoupleVipSubtitle$delegate", "qeDecoupleVipSubtitleAction", "getQeDecoupleVipSubtitleAction", "qeDecoupleVipSubtitleAction$delegate", "qeDecoupleIncentiveBanner", "getQeDecoupleIncentiveBanner", "qeDecoupleIncentiveBanner$delegate", "qeDecoupleIncentiveTitle", "getQeDecoupleIncentiveTitle", "qeDecoupleIncentiveTitle$delegate", "qeDecoupleIncentiveSubtitle", "getQeDecoupleIncentiveSubtitle", "qeDecoupleIncentiveSubtitle$delegate", "qeDecoupleIncentiveSubtitleAction", "getQeDecoupleIncentiveSubtitleAction", "qeDecoupleIncentiveSubtitleAction$delegate", "tvLimitFree", "getTvLimitFree", "tvLimitFree$delegate", "ivLimitFreeArrow", "getIvLimitFreeArrow", "ivLimitFreeArrow$delegate", "deviceEnhanceBannerRoot", "getDeviceEnhanceBannerRoot", "deviceEnhanceBannerRoot$delegate", "deviceEnhanceBannerDevicePrefix", "getDeviceEnhanceBannerDevicePrefix", "deviceEnhanceBannerDevicePrefix$delegate", "deviceEnhanceBannerDeviceName", "getDeviceEnhanceBannerDeviceName", "deviceEnhanceBannerDeviceName$delegate", "deviceEnhanceBannerTitle", "getDeviceEnhanceBannerTitle", "deviceEnhanceBannerTitle$delegate", "deviceEnhanceBannerSvipSuffix", "getDeviceEnhanceBannerSvipSuffix", "deviceEnhanceBannerSvipSuffix$delegate", "deviceEnhanceDescRoot", "getDeviceEnhanceDescRoot", "deviceEnhanceDescRoot$delegate", "deviceEnhanceTvDescHead", "getDeviceEnhanceTvDescHead", "deviceEnhanceTvDescHead$delegate", "deviceEnhanceIvSVIP", "getDeviceEnhanceIvSVIP", "deviceEnhanceIvSVIP$delegate", "deviceEnhanceIvEnter", "getDeviceEnhanceIvEnter", "deviceEnhanceIvEnter$delegate", "deviceEnhanceSwitch", "Lcom/luna/biz/entitlement/buss/merge/view/CustomSwitch;", "getDeviceEnhanceSwitch", "()Lcom/luna/biz/entitlement/buss/merge/view/CustomSwitch;", "deviceEnhanceSwitch$delegate", "currentLimitFreeQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "qeDecoupleSubtitleTextSize", "", "contentScale", "getContentScale", "()F", "contentScale$delegate", "actionSheetStyle", "Lcom/luna/common/ui/actionsheet/ActionSheetStyle;", "getActionSheetStyle", "()Lcom/luna/common/ui/actionsheet/ActionSheetStyle;", "actionSheetStyle$delegate", "getContentViewLayoutId", "", "mCommerceListener", "com/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel$mCommerceListener$1", "Lcom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel$mCommerceListener$1;", "outputDeviceListener", "com/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel$outputDeviceListener$1", "Lcom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel$outputDeviceListener$1;", "onViewCreated", "", "view", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "refreshData", "initBanner", "tryApplyIncentiveQEBanner", "", "applyQEDecoupleDualBanner", "bindQEDecoupleVipCard", "applyIncentiveQEGrantBanner", "applyIncentiveQELeftTimeBanner", "subtitle", "", "updateIncentiveQECountDown", "leftTimeMs", "", "stopIncentiveQECountDown", "applyIncentiveQEVipButton", "applyIncentiveQEAdButton", "button", "applyIncentiveQEButtonStyle", "showSvipIcon", "resetBannerButtonStyle", "logBannerShow", "styleType", "openIncentiveQERewardAd", "logIncentiveQEBannerClick", "refreshDeviceEnhanceBanner", "refreshQEBanner", "refreshDeviceEnhanceBannerOnOutputDeviceChanged", "outputDevice", "Lcom/luna/common/arch/device/OutputDevice;", "hasActiveQualityLimitFree", "showArtistGuardianQualityBannerIfNeeded", "hasArtistGuardianQualityBenefit", "showArtistGuardianQualityBanner", "titleText", "statusText", "applyDeviceEnhanceBannerIfNeeded", "logDeviceEnhanceBannerShow", "cid", "reportEffectKey", "showDeviceEnhanceBanner", "deviceInfo", "Lcom/luna/common/arch/device/DeviceEnhanceInfo;", "hasDeviceEnhanceBenefit", "bindDeviceEnhanceBannerClick", "deviceType", "logDeviceEnhanceBannerClick", "updateDeviceEnhanceDesc", "showDeviceEnhanceBenefitControl", "logDeviceEnhanceSwitchShow", "enabled", "logDeviceEnhanceSwitchClick", "logDeviceEnhanceSwitchEvent", "event", "Lcom/luna/common/tea/event/BaseEvent;", "getDeviceEnhanceSwitchEventType", "isCurrentPanel", "openDeviceEnhanceBenefitPopup", "resetDeviceEnhanceBanner", "shouldHideFreeInfo", "showDeviceEnhancePurchaseEntrance", "hideDeviceEnhanceSwitch", "updateDeviceEnhanceEnabled", "targetEnabled", "updateDescStyle", "onBannerClick", "initData", "selectQuality", "audioQuality", "updateQualityListAfterDataChange", "switchQualityWithResourceCheck", BaseAd.TYPE_PLAYABLE, GearStrategyConsts.EV_QUALITY, "onSuccess", "Lkotlin/Function0;", "getQualityContextTrack", "Lcom/luna/common/arch/db/entity/Track;", "playingService", "Lcom/luna/biz/playing/IPlayingService;", "initView", "removeDialogBackgroundIfNeeded", "joinAudioQualityActivity", "resolveJoinQualityActivityContext", "Lcom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel$JoinQualityActivityContext;", "resetRootTopMargin", "refreshQualityFreeStatus", "type", "observeQualityLimitFreeCountDown", "updateQualityLimitFreeBanner", "freeLeftTime", "trialQualities", "", "useCanSelectHighestQuailtyInActivity", "currentPlayable", "autoSetQualityByBenefitKey", "saveSwitcherBenefitRecord", "benefitKey", "preBenefitKey", "panelScene", "Lcom/luna/biz/entitlement/scene/panel/IEntitlementPanelScene;", "getPanelScene", "()Lcom/luna/biz/entitlement/scene/panel/IEntitlementPanelScene;", "enterMethod", "getEnterMethod", "()Ljava/lang/String;", "hostFragment", "getHostFragment", "()Lcom/luna/common/arch/page/fragment/BaseFragment;", "shouldKeepPanelAfterSelect", "onQualitySelected", "dismissEntitlementRootPanel", "reOpenQualityPanel", "baseFragment", "scene", "onDestroyView", "Companion", "JoinQualityActivityContext", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerQualityMergePanel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerQualityMergePanel.kt\ncom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Color.kt\nandroidx/core/graphics/ColorKt\n+ 6 BachExecutors.kt\ncom/luna/common/arch/thread/BachExecutors$Companion\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1648:1\n29#2:1649\n30#2:1658\n29#2:1659\n30#2:1668\n29#2:1669\n30#2:1678\n29#2:1690\n30#2:1699\n29#2:1702\n30#2:1711\n49#2:1712\n50#2:1731\n29#2:1732\n30#2:1741\n29#2:1742\n30#2:1751\n29#2:1752\n30#2:1761\n29#2:1762\n30#2:1771\n29#2:1772\n30#2:1781\n29#2:1782\n30#2:1791\n29#2:1792\n30#2:1801\n29#2:1816\n30#2:1825\n29#2:1826\n30#2:1835\n53#2:1836\n54#2:1849\n29#2:1850\n30#2:1859\n29#2:1860\n30#2:1869\n29#2:1870\n30#2:1879\n29#2:1880\n30#2:1889\n29#2:1890\n30#2:1899\n29#2:1900\n30#2:1909\n29#2:1910\n30#2:1919\n29#2:1920\n30#2:1929\n53#2:1930\n54#2:1943\n29#2:1944\n30#2:1953\n53#2:1954\n54#2:1967\n181#3,8:1650\n181#3,8:1660\n181#3,8:1670\n181#3,8:1691\n181#3,8:1703\n247#3:1713\n232#3,17:1714\n181#3,8:1733\n181#3,8:1743\n181#3,8:1753\n181#3,8:1763\n181#3,8:1773\n181#3,8:1783\n181#3,8:1793\n181#3,8:1817\n181#3,8:1827\n232#3,12:1837\n181#3,8:1851\n181#3,8:1861\n181#3,8:1871\n181#3,8:1881\n181#3,8:1891\n181#3,8:1901\n181#3,8:1911\n181#3,8:1921\n232#3,12:1931\n181#3,8:1945\n232#3,12:1955\n1#4:1679\n470#5:1680\n470#5:1681\n470#5:1700\n470#5:1701\n102#6,8:1682\n1999#7,14:1802\n*S KotlinDebug\n*F\n+ 1 PlayerQualityMergePanel.kt\ncom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel\n*L\n299#1:1649\n299#1:1658\n304#1:1659\n304#1:1668\n567#1:1669\n567#1:1678\n730#1:1690\n730#1:1699\n1259#1:1702\n1259#1:1711\n1265#1:1712\n1265#1:1731\n1329#1:1732\n1329#1:1741\n1385#1:1742\n1385#1:1751\n1393#1:1752\n1393#1:1761\n1411#1:1762\n1411#1:1771\n1445#1:1772\n1445#1:1781\n1452#1:1782\n1452#1:1791\n1468#1:1792\n1468#1:1801\n1595#1:1816\n1595#1:1825\n521#1:1826\n521#1:1835\n560#1:1836\n560#1:1849\n1202#1:1850\n1202#1:1859\n1205#1:1860\n1205#1:1869\n1213#1:1870\n1213#1:1879\n1215#1:1880\n1215#1:1889\n1274#1:1890\n1274#1:1899\n1336#1:1900\n1336#1:1909\n1347#1:1910\n1347#1:1919\n1371#1:1920\n1371#1:1929\n1377#1:1930\n1377#1:1943\n1479#1:1944\n1479#1:1953\n1489#1:1954\n1489#1:1967\n299#1:1650,8\n304#1:1660,8\n567#1:1670,8\n730#1:1691,8\n1259#1:1703,8\n1265#1:1713\n1265#1:1714,17\n1329#1:1733,8\n1385#1:1743,8\n1393#1:1753,8\n1411#1:1763,8\n1445#1:1773,8\n1452#1:1783,8\n1468#1:1793,8\n1595#1:1817,8\n521#1:1827,8\n560#1:1837,12\n1202#1:1851,8\n1205#1:1861,8\n1213#1:1871,8\n1215#1:1881,8\n1274#1:1891,8\n1336#1:1901,8\n1347#1:1911,8\n1371#1:1921,8\n1377#1:1931,12\n1479#1:1945,8\n1489#1:1955,12\n608#1:1680\n612#1:1681\n1043#1:1700\n1059#1:1701\n716#1:1682,8\n1525#1:1802,14\n*E\n"})
public final class PlayerQualityMergePanel extends BaseFragment implements IMergePanelChildController, IPlayerQualityPanelController, ActionSheetStyleOwner {

    @NotNull
    public static final Companion Z;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @NotNull
    private static final HostLogger f123247c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static ChangeQuickRedirect f123248d0;

    @NotNull
    private final Lazy A;

    @NotNull
    private final Lazy B;

    @NotNull
    private final Lazy C;

    @NotNull
    private final Lazy D;

    @NotNull
    private final Lazy E;

    @NotNull
    private final Lazy F;

    @NotNull
    private final Lazy G;

    @NotNull
    private final Lazy H;

    @NotNull
    private final Lazy I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    @NotNull
    private final Lazy f123249J;

    @NotNull
    private final Lazy K;

    @NotNull
    private final Lazy L;

    @NotNull
    private final Lazy M;

    @NotNull
    private final Lazy N;

    @NotNull
    private final Lazy O;

    @NotNull
    private final Lazy P;

    @NotNull
    private final Lazy Q;

    @NotNull
    private final Lazy R;

    @NotNull
    private final Lazy S;

    @Nullable
    private AudioQuality T;
    private float U;

    @NotNull
    private final Lazy V;

    @NotNull
    private final Lazy W;

    @NotNull
    private final PlayerQualityMergePanel$mCommerceListener$1 X;

    @NotNull
    private final PlayerQualityMergePanel$outputDeviceListener$1 Y;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private PlayerQualityAdapter f123250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SpatialV2UpgradeTagSession f123251b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final PlayerQualityVM f123252c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private IPlayable f123253d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private IMergePanelParentController f123254e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private Disposable f123255f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private Disposable f123256g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private AdvancedCountdownTimer f123257h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private Disposable f123258i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private IncentiveQEBannerHelper.BannerState f123259j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @NotNull
    private final AtomicBoolean f123260k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @NotNull
    private final Lazy f123261l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @NotNull
    private final Lazy f123262m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @NotNull
    private final Lazy f123263n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @NotNull
    private final Lazy f123264o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @NotNull
    private final Lazy f123265p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @NotNull
    private final Lazy f123266q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @NotNull
    private final Lazy f123267r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private final Lazy f123268s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @NotNull
    private final Lazy f123269t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @NotNull
    private final Lazy f123270u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @NotNull
    private final Lazy f123271v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @NotNull
    private final Lazy f123272w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @NotNull
    private final Lazy f123273x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @NotNull
    private final Lazy f123274y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @NotNull
    private final Lazy f123275z;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static ChangeQuickRedirect changeQuickRedirect;
        public volatile transient Object robustFieldMap;

        static {
            ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
            if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 38946).isSupported) {
                int[] iArr = new int[VipStatus.values().length];
                try {
                    iArr[VipStatus.SVIP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[VipStatus.VIP.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
                int[] iArr2 = new int[FixEntranceStyle.values().length];
                try {
                    iArr2[FixEntranceStyle.NEW_NO_SUFFIX_STYLE.ordinal()] = 1;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr2[FixEntranceStyle.NEW_VIP_LABEL_STYLE.ordinal()] = 2;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr2[FixEntranceStyle.NEW_SVIP_LABEL_STYLE.ordinal()] = 3;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr2[FixEntranceStyle.OLD_STYLE.ordinal()] = 4;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$1 = iArr2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String jf(EventContext eventContext) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) eventContext, (Object) null, changeQuickRedirect, true, 38992);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return null;
    }

    @Override // com.luna.common.arch.page.fragment.BaseFragment
    public int getContentViewLayoutId() {
        return R.layout.__res_0x7f0d05d0;
    }

    public void Ne() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39024).isSupported) {
            IMergePanelChildController.DefaultImpls.b(this);
        }
    }

    /* JADX WARN: Type inference failed for: r0v78, types: [com.luna.biz.entitlement.buss.merge.frag.PlayerQualityMergePanel$mCommerceListener$1] */
    /* JADX WARN: Type inference failed for: r0v79, types: [com.luna.biz.entitlement.buss.merge.frag.PlayerQualityMergePanel$outputDeviceListener$1] */
    public PlayerQualityMergePanel() {
        super(new Page("PlayerQualityMergePanel"), null, null, 6, null);
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39020).isSupported) {
            this.f123252c = new PlayerQualityVM();
            this.f123260k = new AtomicBoolean(false);
            this.f123261l = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.q3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Lf(this.f123428a);
                }
            });
            this.f123262m = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.o2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Wf(this.f123410a);
                }
            });
            this.f123263n = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.a3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.ee(this.f123301a);
                }
            });
            this.f123264o = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.i3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.de(this.f123365a);
                }
            });
            this.f123265p = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.j3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.ce(this.f123375a);
                }
            });
            this.f123266q = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.k3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Jd(this.f123386a);
                }
            });
            this.f123267r = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.l3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.sg(this.f123390a);
                }
            });
            this.f123268s = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.m3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Ve(this.f123396a);
                }
            });
            this.f123269t = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.n3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Rd(this.f123404a);
                }
            });
            this.f123270u = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.o3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.qg(this.f123411a);
                }
            });
            this.f123271v = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.b4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Ue(this.f123310a);
                }
            });
            this.f123272w = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.m4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Se(this.f123397a);
                }
            });
            this.f123273x = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.x4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Bf(this.f123492a);
                }
            });
            this.f123274y = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.i5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Gf(this.f123368a);
                }
            });
            this.f123275z = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.n5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Kf(this.f123407a);
                }
            });
            this.A = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.o5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Jf(this.f123414a);
                }
            });
            this.B = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.k2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.If(this.f123385a);
                }
            });
            this.C = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.l2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Hf(this.f123389a);
                }
            });
            this.D = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.m2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Cf(this.f123395a);
                }
            });
            this.E = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.n2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Ff(this.f123403a);
                }
            });
            this.F = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.p2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Ef(this.f123418a);
                }
            });
            this.G = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.q2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Df(this.f123427a);
                }
            });
            this.H = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.r2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.rg(this.f123438a);
                }
            });
            this.I = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.s2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Te(this.f123444a);
                }
            });
            this.f123249J = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.t2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Ud(this.f123451a);
                }
            });
            this.K = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.v2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Td(this.f123467a);
                }
            });
            this.L = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.w2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Sd(this.f123481a);
                }
            });
            this.M = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.x2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Wd(this.f123490a);
                }
            });
            this.N = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.y2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Vd(this.f123495a);
                }
            });
            this.O = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.z2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Xd(this.f123500a);
                }
            });
            this.P = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.b3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.be(this.f123309a);
                }
            });
            this.Q = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.c3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Zd(this.f123315a);
                }
            });
            this.R = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.d3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.Yd(this.f123321a);
                }
            });
            this.S = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.e3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.ae(this.f123327a);
                }
            });
            this.U = 11.0f;
            this.V = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.g3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Float.valueOf(PlayerQualityMergePanel.Qd(this.f123344a));
                }
            });
            this.W = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.h3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.ud(this.f123350a);
                }
            });
            this.X = new AbsCommerceInfoListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.PlayerQualityMergePanel$mCommerceListener$1

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public static ChangeQuickRedirect f123288e;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f123288e;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f123289d, (Object) this, changeQuickRedirect2, false, 38958).isSupported;
                    }
                }

                @Override // com.luna.biz.entitlement.AbsCommerceInfoChangeListener
                public void e(Bundle bundle) {
                    ChangeQuickRedirect changeQuickRedirect2 = f123288e;
                    boolean z11 = false;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) bundle, (Object) this, changeQuickRedirect2, false, 38957).isSupported) {
                        super.e(bundle);
                        IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
                        if (iMemberShipCenterI != null && iMemberShipCenterI.j()) {
                            z11 = true;
                        }
                        if (z11) {
                            Disposable disposable = this.f123289d.f123255f;
                            if (disposable != null) {
                                disposable.dispose();
                            }
                            this.f123289d.f123255f = null;
                        }
                        BachExecutors.Companion companion = BachExecutors.INSTANCE;
                        final PlayerQualityMergePanel playerQualityMergePanel = this.f123289d;
                        if (companion.isInMainThread()) {
                            playerQualityMergePanel.refreshData();
                        } else {
                            new BachExecutors.MainThreadExecutor().execute(new Runnable() { // from class: com.luna.biz.entitlement.buss.merge.frag.PlayerQualityMergePanel$mCommerceListener$1$onVipStageChange$$inlined$runInMainThread$1

                                /* JADX INFO: renamed from: b, reason: collision with root package name */
                                public static ChangeQuickRedirect f123290b;

                                {
                                    ChangeQuickRedirect changeQuickRedirect3 = f123290b;
                                    if (changeQuickRedirect3 != null) {
                                        boolean z12 = PatchProxy.proxy((Object) this.f123291a, (Object) this, changeQuickRedirect3, false, 38956).isSupported;
                                    }
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ChangeQuickRedirect changeQuickRedirect3 = f123290b;
                                    if (changeQuickRedirect3 == null || !PatchProxy.proxy(this, changeQuickRedirect3, false, 38955).isSupported) {
                                        this.f123291a.refreshData();
                                    }
                                }
                            });
                        }
                    }
                }
            };
            this.Y = new IOutputDeviceStatusListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.PlayerQualityMergePanel$outputDeviceListener$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f123292b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f123292b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f123293a, (Object) this, changeQuickRedirect2, false, 38960).isSupported;
                    }
                }

                @Override // com.luna.common.arch.device.IOutputDeviceStatusListener
                public void o1(OutputDevice outputDevice) {
                    ChangeQuickRedirect changeQuickRedirect2 = f123292b;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) outputDevice, (Object) this, changeQuickRedirect2, false, 38961).isSupported) {
                        this.f123293a.Nf(outputDevice);
                    }
                }

                @Override // com.luna.common.arch.device.IOutputDeviceStatusListener
                public void K0(OutputDevice outputDevice) {
                    ChangeQuickRedirect changeQuickRedirect2 = f123292b;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) outputDevice, (Object) this, changeQuickRedirect2, false, 38959).isSupported) {
                        this.f123293a.Nf(outputDevice);
                    }
                }
            };
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel$Companion;", "", "<init>", "()V", "AMOUNT_BASE_100", "", "DEVICE_ENHANCE_SWITCH_TYPE_ON", "", "DEVICE_ENHANCE_SWITCH_TYPE_OFF", "SPEAKER_ENHANCE_SWITCH_TYPE_ON", "SPEAKER_ENHANCE_SWITCH_TYPE_OFF", "OUTPUT_DEVICE_NAME", "hostLogger", "Lcom/luna/common/logger/HostLogger;", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static ChangeQuickRedirect f123276a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f123276a;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 38940).isSupported;
            }
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 39156).isSupported) {
            Z = new Companion(defaultConstructorMarker);
            f123247c0 = new HostLogger("PlayerQualityMergePanel", "PlayerQualityMergePanel");
        }
    }

    public final void Zf(@Nullable IPlayable iPlayable) {
        this.f123253d = iPlayable;
    }

    @Nullable
    /* JADX INFO: renamed from: pe, reason: from getter */
    public final IPlayable getF123253d() {
        return this.f123253d;
    }

    public final void ag(@Nullable IMergePanelParentController iMergePanelParentController) {
        this.f123254e = iMergePanelParentController;
    }

    @Nullable
    /* JADX INFO: renamed from: qe, reason: from getter */
    public final IMergePanelParentController getF123254e() {
        return this.f123254e;
    }

    private final RecyclerView Ce() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38967);
            if (patchProxyResultProxy.isSupported) {
                return (RecyclerView) patchProxyResultProxy.result;
            }
        }
        return (RecyclerView) this.f123261l.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RecyclerView Lf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 38982);
            if (patchProxyResultProxy.isSupported) {
                return (RecyclerView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (RecyclerView) view.findViewById(R.id.dhq);
        }
        return null;
    }

    private final View De() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39025);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.f123262m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Wf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39138);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id.f190163n);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View ee(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39109);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id._77_res_0x7f0a0843);
        }
        return null;
    }

    private final View oe() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39111);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.f123263n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView de(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39110);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id._79_res_0x7f0a0845);
        }
        return null;
    }

    private final TextView ne() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39117);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.f123264o.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView ce(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39066);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id._78_res_0x7f0a0844);
        }
        return null;
    }

    private final TextView me() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39044);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.f123265p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Jd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39148);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id._74_res_0x7f0a0840);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public View g9() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39015);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.f123266q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView sg(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39019);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.f190707o9);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public TextView Ja() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39133);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.f123267r.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView Ve(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39132);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (ImageView) view.findViewById(R.id.bwb);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public ImageView A5() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39126);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        return (ImageView) this.f123268s.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Rd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39099);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id.a8e);
        }
        return null;
    }

    @Nullable
    public View ge() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39157);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.f123269t.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView qg(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39128);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.dzu);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public TextView s1() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39045);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.f123270u.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView Ue(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39142);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (ImageView) view.findViewById(R.id.bv_);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public ImageView O0() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38995);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        return (ImageView) this.f123271v.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IconFontView Se(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39001);
            if (patchProxyResultProxy.isSupported) {
                return (IconFontView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (IconFontView) view.findViewById(R.id.bv3);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public IconFontView c4() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39053);
            if (patchProxyResultProxy.isSupported) {
                return (IconFontView) patchProxyResultProxy.result;
            }
        }
        return (IconFontView) this.f123272w.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Bf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39040);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id.dbm);
        }
        return null;
    }

    private final View re() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39030);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.f123273x.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Gf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39073);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id.dbt);
        }
        return null;
    }

    private final View we() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38983);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.f123274y.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GradientTextView Kf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39153);
            if (patchProxyResultProxy.isSupported) {
                return (GradientTextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (GradientTextView) view.findViewById(R.id.dbw);
        }
        return null;
    }

    private final GradientTextView ze() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39145);
            if (patchProxyResultProxy.isSupported) {
                return (GradientTextView) patchProxyResultProxy.result;
            }
        }
        return (GradientTextView) this.f123275z.getValue();
    }

    private final ImageView Ae() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39154);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        return (ImageView) this.A.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView Jf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39104);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (ImageView) view.findViewById(R.id.dbx);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView If(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39058);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.dbu);
        }
        return null;
    }

    private final TextView xe() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38968);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.B.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Hf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 38991);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.dbv);
        }
        return null;
    }

    private final TextView ye() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39085);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.C.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Cf(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39082);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id.dbo);
        }
        return null;
    }

    private final View se() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39002);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.D.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final GradientTextView Ff(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39068);
            if (patchProxyResultProxy.isSupported) {
                return (GradientTextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (GradientTextView) view.findViewById(R.id.dbr);
        }
        return null;
    }

    private final GradientTextView ve() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39037);
            if (patchProxyResultProxy.isSupported) {
                return (GradientTextView) patchProxyResultProxy.result;
            }
        }
        return (GradientTextView) this.E.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Ef(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39139);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.dbp);
        }
        return null;
    }

    private final TextView te() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39039);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.F.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Df(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39017);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.dbq);
        }
        return null;
    }

    private final TextView ue() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39103);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.G.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView rg(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39031);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.dzy);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public TextView c7() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39106);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.H.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView Te(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39075);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (ImageView) view.findViewById(R.id.bv9);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public ImageView Za() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39095);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        return (ImageView) this.I.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Ud(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39065);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id.a8o);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public View U2() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39047);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.f123249J.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Td(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 38998);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.a8m);
        }
        return null;
    }

    @Nullable
    public TextView ie() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39100);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.K.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Sd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39003);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.a8l);
        }
        return null;
    }

    @Nullable
    public TextView he() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39151);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.L.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView Wd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39152);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.a8r);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public TextView Z1() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39012);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.M.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView Vd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 38979);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (ImageView) view.findViewById(R.id.a8p);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View Xd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 38971);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return view.findViewById(R.id.a8s);
        }
        return null;
    }

    @Nullable
    public View je() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38974);
            if (patchProxyResultProxy.isSupported) {
                return (View) patchProxyResultProxy.result;
            }
        }
        return (View) this.O.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView be(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39120);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (TextView) view.findViewById(R.id.a8w);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public TextView f0() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39079);
            if (patchProxyResultProxy.isSupported) {
                return (TextView) patchProxyResultProxy.result;
            }
        }
        return (TextView) this.P.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ImageView Zd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39064);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (ImageView) view.findViewById(R.id.a8u);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public ImageView m5() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39147);
            if (patchProxyResultProxy.isSupported) {
                return (ImageView) patchProxyResultProxy.result;
            }
        }
        return (ImageView) this.Q.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final IconFontView Yd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39035);
            if (patchProxyResultProxy.isSupported) {
                return (IconFontView) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (IconFontView) view.findViewById(R.id.a8t);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IMergePanelChildController
    @Nullable
    public IconFontView k2() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38993);
            if (patchProxyResultProxy.isSupported) {
                return (IconFontView) patchProxyResultProxy.result;
            }
        }
        return (IconFontView) this.R.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CustomSwitch ae(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39008);
            if (patchProxyResultProxy.isSupported) {
                return (CustomSwitch) patchProxyResultProxy.result;
            }
        }
        View view = playerQualityMergePanel.getView();
        if (view != null) {
            return (CustomSwitch) view.findViewById(R.id.a8v);
        }
        return null;
    }

    @Nullable
    public CustomSwitch ke() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38996);
            if (patchProxyResultProxy.isSupported) {
                return (CustomSwitch) patchProxyResultProxy.result;
            }
        }
        return (CustomSwitch) this.S.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float Qd(PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39140);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultF;
            }
        }
        if (playerQualityMergePanel.getF186370a().getRedesigned()) {
            return ViewZoomUtilKt.a();
        }
        return 1.0f;
    }

    private final float fe() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39083);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultF;
            }
        }
        return ((Number) this.V.getValue()).floatValue();
    }

    @Override // com.luna.common.ui.actionsheet.ActionSheetStyleOwner
    @NotNull
    /* JADX INFO: renamed from: C7 */
    public ActionSheetStyle getF186370a() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39135);
            if (patchProxyResultProxy.isSupported) {
                return (ActionSheetStyle) patchProxyResultProxy.result;
            }
        }
        return (ActionSheetStyle) this.W.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ActionSheetStyle ud(PlayerQualityMergePanel playerQualityMergePanel) {
        ActionSheetStyle f186370a;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39056);
            if (patchProxyResultProxy.isSupported) {
                return (ActionSheetStyle) patchProxyResultProxy.result;
            }
        }
        ActivityResultCaller parentFragment = playerQualityMergePanel.getParentFragment();
        ActionSheetStyleOwner actionSheetStyleOwner = parentFragment instanceof ActionSheetStyleOwner ? (ActionSheetStyleOwner) parentFragment : null;
        return (actionSheetStyleOwner == null || (f186370a = actionSheetStyleOwner.getF186370a()) == null) ? ActionSheetStyle.Legacy : f186370a;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) savedInstanceState, (Object) this, changeQuickRedirect, false, 39105).isSupported) {
            if (getF186370a().getRedesigned()) {
                EntitlementMergePanelKt.a(view.findViewById(R.id.f190163n), 12);
            }
            super.onViewCreated(view, savedInstanceState);
            initView();
            nf();
            refreshData();
            IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
            if (iEntitlementServiceA != null) {
                iEntitlementServiceA.L(this.X);
            }
            OutputDeviceManager.INSTANCE.addOutputDeviceStatusListener(this.Y);
        }
    }

    @Override // com.luna.common.arch.page.fragment.BaseFragment, androidx.navigation.BaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39114).isSupported) {
            super.onResume();
            RecyclerView recyclerViewCe = Ce();
            if (recyclerViewCe != null) {
                int childCount = recyclerViewCe.getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View viewFindViewById = recyclerViewCe.getChildAt(i11).findViewById(R.id.dz3);
                    if (viewFindViewById != null && viewFindViewById.getVisibility() == 0) {
                        SpatialV2UpgradeTagSession spatialV2UpgradeTagSession = this.f123251b;
                        if (spatialV2UpgradeTagSession == null) {
                            spatialV2UpgradeTagSession = null;
                        }
                        spatialV2UpgradeTagSession.f(viewFindViewById);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void refreshData() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39113).isSupported) {
            initData();
            He();
            Id();
        }
    }

    private final void He() {
        String string;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        boolean z11 = false;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38988).isSupported) {
            Ne();
            Rf();
            hg();
            View viewDe = De();
            if (viewDe != null) {
                viewDe.post(new Runnable() { // from class: com.luna.biz.entitlement.buss.merge.frag.u3
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayerQualityMergePanel.Ie(this.f123460a);
                    }
                });
            }
            if (cg()) {
                HostLogger hostLogger = f123247c0;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (!lazyLogger.ensureLoggerInited()) {
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> initBanner(), skip because artist guardian quality banner is showing"));
                        return;
                    }
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> initBanner(), skip because artist guardian quality banner is showing");
                    return;
                }
                return;
            }
            if (kg()) {
                HostLogger hostLogger2 = f123247c0;
                String tag2 = hostLogger2.getTag();
                LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
                if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (!lazyLogger2.ensureLoggerInited()) {
                        lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, hostLogger2.getHostName() + "-> initBanner(), skip because incentive QE banner is showing"));
                        return;
                    }
                    ALog.i(lazyLogger2.buildTag(tag2), hostLogger2.getHostName() + "-> initBanner(), skip because incentive QE banner is showing");
                    return;
                }
                return;
            }
            View viewG9 = g9();
            if (viewG9 != null) {
                viewG9.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.v3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        PlayerQualityMergePanel.Ke(this.f123468a, view);
                    }
                });
            }
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if (iMemberShipCenterI != null && iMemberShipCenterI.j()) {
                z11 = true;
            }
            if (z11) {
                ImageView imageViewA5 = A5();
                if (imageViewA5 != null) {
                    ViewExtKt.show(imageViewA5);
                }
                string = ResourceExtKt.getString(R.string.__res_0x7f130383);
            } else {
                ImageView imageViewA6 = A5();
                if (imageViewA6 != null) {
                    ViewExtKt.gone(imageViewA6);
                }
                IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
                if ((iMemberShipCenterI2 != null ? iMemberShipCenterI2.e() : null) == VipStatus.VIP) {
                    string = ResourceExtKt.getString(R.string.__res_0x7f131731);
                } else {
                    string = ResourceExtKt.getString(R.string.__res_0x7f131730);
                }
            }
            TextView textViewJa = Ja();
            if (textViewJa != null) {
                textViewJa.setText(string);
            }
            tg();
            final boolean zVd = vd();
            View viewG10 = g9();
            if (viewG10 != null) {
                viewG10.post(new Runnable() { // from class: com.luna.biz.entitlement.buss.merge.frag.w3
                    @Override // java.lang.Runnable
                    public final void run() {
                        PlayerQualityMergePanel.Le(this.f123482a, zVd);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ie(PlayerQualityMergePanel playerQualityMergePanel) {
        EventContext eventContextCreate;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39029).isSupported) {
            IMergePanelParentController iMergePanelParentController = playerQualityMergePanel.f123254e;
            EventContext eventContextE6 = iMergePanelParentController != null ? iMergePanelParentController.e6() : null;
            if (eventContextE6 == null || (eventContextCreate = EventContext.clone$default(eventContextE6, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null)) == null) {
                eventContextCreate = EventContext.INSTANCE.create();
            }
            EventContext eventContextE = AudioActivityEventExtKt.e(eventContextCreate, 1, false, 2, null);
            CommercialLogger commercialLogger = CommercialLogger.f119754a;
            String strO = CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.r4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.Je((CreatorId.Fixed) obj);
                }
            });
            CommercialActionType commercialActionType = CommercialActionType.SELECT_PANEL;
            IEntitlementPanelScene iEntitlementPanelSceneH = playerQualityMergePanel.h();
            FromAction fromActionA = iEntitlementPanelSceneH != null ? IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH) : null;
            AudioQuality audioQuality = playerQualityMergePanel.T;
            commercialLogger.i(eventContextE, strO, (1048572 & 4) != 0 ? CommercialActionType.TOP_LEVEL_ENTRANCE : commercialActionType, (1048572 & 8) != 0 ? null : null, (1048572 & 16) != 0 ? null : null, (1048572 & 32) != 0 ? null : null, (1048572 & 64) != 0 ? null : null, (1048572 & 128) != 0 ? null : fromActionA, (1048572 & 256) != 0 ? null : null, (1048572 & 512) != 0 ? null : null, (1048572 & 1024) != 0 ? null : null, (1048572 & 2048) != 0 ? null : null, (1048572 & 4096) != 0 ? null : null, (1048572 & 8192) != 0 ? null : null, (1048572 & 16384) != 0 ? null : audioQuality != null ? audioQuality.getLabel() : null, (32768 & 1048572) != 0 ? null : null, (65536 & 1048572) != 0 ? null : null, (131072 & 1048572) != 0 ? null : null, (262144 & 1048572) != 0 ? null : null, (1048572 & 524288) != 0 ? null : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Je(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 39013);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_START_GROUP, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ke(PlayerQualityMergePanel playerQualityMergePanel, View view) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 39123).isSupported) {
            tf(playerQualityMergePanel, null, 1, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Le(PlayerQualityMergePanel playerQualityMergePanel, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, z11, (Object) null, changeQuickRedirect, true, 38977).isSupported) {
            IMergePanelParentController iMergePanelParentController = playerQualityMergePanel.f123254e;
            EventContext eventContextE6 = iMergePanelParentController != null ? iMergePanelParentController.e6() : null;
            if (z11) {
                return;
            }
            View viewG9 = playerQualityMergePanel.g9();
            if (viewG9 != null && ViewExtKt.isShowing(viewG9)) {
                String strO = CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.p4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityMergePanel.Me((CreatorId.Fixed) obj);
                    }
                });
                IEntitlementPanelScene iEntitlementPanelSceneH = playerQualityMergePanel.h();
                AudioQuality audioQuality = playerQualityMergePanel.T;
                String label = audioQuality != null ? audioQuality.getLabel() : null;
                String type = CommercialStyleType.MusicQualityVipBanner.getType();
                View viewRe = playerQualityMergePanel.re();
                BannerEventExtKt.e((24 & 1) != 0 ? null : eventContextE6, strO, iEntitlementPanelSceneH, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : label, (24 & 32) != 0 ? null : type, (24 & 64) != 0 ? null : Boolean.valueOf(viewRe != null && ViewExtKt.isShowing(viewRe)));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Me(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 39009);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    private final boolean kg() {
        AudioQualityTrial audioQualityTrialN;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38990);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IncentiveQEBannerHelper incentiveQEBannerHelper = IncentiveQEBannerHelper.f123227a;
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        IncentiveQEBannerHelper.BannerState bannerStateG = IncentiveQEBannerHelper.g(incentiveQEBannerHelper, (iAudioTrailCenterB == null || (audioQualityTrialN = iAudioTrailCenterB.n()) == null) ? 0L : audioQualityTrialN.getF124530c(), null, 2, null);
        if (bannerStateG == null) {
            this.f123259j = null;
            return false;
        }
        if (incentiveQEBannerHelper.q(bannerStateG)) {
            this.f123259j = null;
            return false;
        }
        this.f123259j = bannerStateG;
        ImageView imageViewA5 = A5();
        if (imageViewA5 != null) {
            ViewExtKt.gone(imageViewA5);
        }
        View viewRe = re();
        if (viewRe != null) {
            ViewExtKt.gone(viewRe);
        }
        View viewG9 = g9();
        if (viewG9 != null) {
            ViewExtKt.show(viewG9);
        }
        View viewGe = ge();
        if (viewGe != null) {
            ViewExtKt.show(viewGe);
        }
        if (bannerStateG instanceof IncentiveQEBannerHelper.BannerState.Grant) {
            zd();
            Cd();
            View viewG10 = g9();
            if (viewG10 != null) {
                viewG10.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.y3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        PlayerQualityMergePanel.lg(this.f123496a, view);
                    }
                });
            }
            cf(CommercialStyleType.MusicQualityVipBanner.getType());
        } else if (bannerStateG instanceof IncentiveQEBannerHelper.BannerState.Unlock) {
            if (QEDecoupleStyleExp.f123876a.c() && Dd()) {
                return true;
            }
            View viewOe = oe();
            if (viewOe != null) {
                ViewExtKt.gone(viewOe);
            }
            TextView textViewJa = Ja();
            if (textViewJa != null) {
                textViewJa.setText(((IncentiveQEBannerHelper.BannerState.Unlock) bannerStateG).getF123242b());
            }
            xd(((IncentiveQEBannerHelper.BannerState.Unlock) bannerStateG).getF123243c());
            View viewG11 = g9();
            if (viewG11 != null) {
                viewG11.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.z3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PlayerQualityMergePanel.mg(this.f123501a, view);
                    }
                });
            }
            cf(CommercialStyleType.MusicQualityAdBanner.getType());
        } else if (bannerStateG instanceof IncentiveQEBannerHelper.BannerState.Renew) {
            IncentiveQEBannerHelper.BannerState.Renew renew = (IncentiveQEBannerHelper.BannerState.Renew) bannerStateG;
            Ad(renew.getF123237b());
            xd(renew.getF123238c());
            View viewG12 = g9();
            if (viewG12 != null) {
                viewG12.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.a4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PlayerQualityMergePanel.ng(this.f123302a, view);
                    }
                });
            }
            cf(CommercialStyleType.MusicQualityAdBanner.getType());
        } else if (bannerStateG instanceof IncentiveQEBannerHelper.BannerState.RenewWithLimitFree) {
            TextView textViewJa2 = Ja();
            if (textViewJa2 != null) {
                textViewJa2.setText(((IncentiveQEBannerHelper.BannerState.RenewWithLimitFree) bannerStateG).getF123240b());
            }
            Cd();
            View viewG13 = g9();
            if (viewG13 != null) {
                viewG13.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.c4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        PlayerQualityMergePanel.og(this.f123316a, view);
                    }
                });
            }
            cf(CommercialStyleType.MusicQualityVipBanner.getType());
        } else {
            if (!(bannerStateG instanceof IncentiveQEBannerHelper.BannerState.MaxReached)) {
                throw new NoWhenBranchMatchedException();
            }
            Ad(((IncentiveQEBannerHelper.BannerState.MaxReached) bannerStateG).getF123235b());
            Cd();
            View viewG14 = g9();
            if (viewG14 != null) {
                viewG14.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.d4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        PlayerQualityMergePanel.pg(this.f123322a, view);
                    }
                });
            }
            cf(CommercialStyleType.MusicQualityVipBanner.getType());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lg(PlayerQualityMergePanel playerQualityMergePanel, View view) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 39060).isSupported) {
            playerQualityMergePanel.sf(CommercialStyleType.MusicQualityVipBanner.getType());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mg(PlayerQualityMergePanel playerQualityMergePanel, View view) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 39057).isSupported) {
            playerQualityMergePanel.Af();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ng(PlayerQualityMergePanel playerQualityMergePanel, View view) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 39050).isSupported) {
            playerQualityMergePanel.Af();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void og(PlayerQualityMergePanel playerQualityMergePanel, View view) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 38999).isSupported) {
            playerQualityMergePanel.sf(CommercialStyleType.MusicQualityVipBanner.getType());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pg(PlayerQualityMergePanel playerQualityMergePanel, View view) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 39010).isSupported) {
            playerQualityMergePanel.sf(CommercialStyleType.MusicQualityVipBanner.getType());
        }
    }

    private final boolean Dd() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39062);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        final View viewRe = re();
        if (viewRe == null) {
            return false;
        }
        View viewG9 = g9();
        if (viewG9 != null) {
            ViewExtKt.gone(viewG9);
        }
        View viewOe = oe();
        if (viewOe != null) {
            ViewExtKt.gone(viewOe);
        }
        ViewExtKt.show(viewRe);
        Md();
        GradientTextView gradientTextViewVe = ve();
        if (gradientTextViewVe != null) {
            gradientTextViewVe.setText(ResourceExtKt.getString(R.string.__res_0x7f13158c));
        }
        TextView textViewTe = te();
        if (textViewTe != null) {
            textViewTe.setTextSize(1, this.U * fe());
        }
        TextView textViewUe = ue();
        if (textViewUe != null) {
            textViewUe.setTextSize(1, this.U * fe());
        }
        IIncentiveCenter iIncentiveCenterH = IEntitlementServiceKt.h();
        int iW = iIncentiveCenterH != null ? iIncentiveCenterH.w() : 0;
        TextView textViewTe2 = te();
        if (textViewTe2 != null) {
            textViewTe2.setText(ResourceExtKt.getString(R.string.__res_0x7f131589, Integer.valueOf(iW)));
        }
        TextView textViewUe2 = ue();
        if (textViewUe2 != null) {
            textViewUe2.setText(ResourceExtKt.getString(R.string.__res_0x7f13158a));
        }
        View viewSe = se();
        if (viewSe != null) {
            viewSe.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.h4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerQualityMergePanel.Ed(this.f123351a, view);
                }
            });
        }
        viewRe.post(new Runnable() { // from class: com.luna.biz.entitlement.buss.merge.frag.i4
            @Override // java.lang.Runnable
            public final void run() {
                PlayerQualityMergePanel.Fd(viewRe, this);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ed(PlayerQualityMergePanel playerQualityMergePanel, View view) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 39088).isSupported) {
            playerQualityMergePanel.Af();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Fd(View view, PlayerQualityMergePanel playerQualityMergePanel) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) playerQualityMergePanel, (Object) null, changeQuickRedirect, true, 39097).isSupported) && ViewExtKt.isShowing(view)) {
            IMergePanelParentController iMergePanelParentController = playerQualityMergePanel.f123254e;
            EventContext eventContextE6 = iMergePanelParentController != null ? iMergePanelParentController.e6() : null;
            BannerEventExtKt.e((24 & 1) != 0 ? null : eventContextE6, CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.k5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.Gd((CreatorId.Fixed) obj);
                }
            }), playerQualityMergePanel.h(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : CommercialStyleType.MusicQualityVipBanner.getType(), (24 & 64) != 0 ? null : Boolean.TRUE);
            BannerEventExtKt.e((24 & 1) != 0 ? null : eventContextE6, CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.l5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.Hd((CreatorId.Fixed) obj);
                }
            }), playerQualityMergePanel.h(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : CommercialStyleType.MusicQualityAdBanner.getType(), (24 & 64) != 0 ? null : Boolean.TRUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Gd(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 38972);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Hd(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 39021);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    private final void Md() {
        String string;
        String string2;
        VipEntrance vipEntranceL;
        String string3;
        Integer defaultSvipPurchasePrice;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39005).isSupported) {
            TextView textViewXe = xe();
            if (textViewXe != null) {
                textViewXe.setTextSize(1, this.U * fe());
            }
            TextView textViewYe = ye();
            if (textViewYe != null) {
                textViewYe.setTextSize(1, this.U * fe());
            }
            CommerceInfoSceneOfferEntity commerceInfoSceneOfferEntityN = CommerceInfoSceneOffersInclude.f123984i.n();
            int iIntValue = (commerceInfoSceneOfferEntityN == null || (defaultSvipPurchasePrice = commerceInfoSceneOfferEntityN.getDefaultSvipPurchasePrice()) == null) ? 1 : defaultSvipPurchasePrice.intValue();
            DecimalFormat decimalFormat = new DecimalFormat("0.##");
            decimalFormat.setRoundingMode(RoundingMode.HALF_EVEN);
            String str = decimalFormat.format(Float.valueOf(iIntValue / 100.0f));
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            boolean z11 = (iMemberShipCenterI != null ? iMemberShipCenterI.e() : null) == VipStatus.VIP;
            IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
            final DeviceEnhanceInfo deviceEnhanceInfoB = iEntitlementServiceA != null ? iEntitlementServiceA.b() : null;
            if (deviceEnhanceInfoB != null) {
                ImageView imageViewAe = Ae();
                if (imageViewAe != null) {
                    ViewExtKt.gone(imageViewAe);
                }
                GradientTextView gradientTextViewZe = ze();
                if (gradientTextViewZe != null) {
                    gradientTextViewZe.setText(Intrinsics.areEqual(deviceEnhanceInfoB.getDeviceType(), "speaker") ? ResourceExtKt.getString(R.string.__res_0x7f13089c) : ResourceExtKt.getString(R.string.__res_0x7f131588, deviceEnhanceInfoB.getDeviceName()));
                }
                TextView textViewXe2 = xe();
                if (textViewXe2 != null) {
                    textViewXe2.setText(ResourceExtKt.getString(R.string.__res_0x7f131585));
                }
                TextView textViewYe2 = ye();
                if (textViewYe2 != null) {
                    if (z11) {
                        string3 = ResourceExtKt.getString(R.string.__res_0x7f131587, str);
                    } else {
                        string3 = ResourceExtKt.getString(R.string.__res_0x7f131586, str);
                    }
                    textViewYe2.setText(string3);
                }
                TextView textViewYe3 = ye();
                if (textViewYe3 != null) {
                    ViewExtKt.show(textViewYe3);
                }
                View viewWe = we();
                if (viewWe != null) {
                    viewWe.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.u2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PlayerQualityMergePanel.Nd(this.f123458a, deviceEnhanceInfoB, view);
                        }
                    });
                    return;
                }
                return;
            }
            ImageView imageViewAe2 = Ae();
            if (imageViewAe2 != null) {
                ViewExtKt.show(imageViewAe2);
            }
            GradientTextView gradientTextViewZe2 = ze();
            if (gradientTextViewZe2 != null) {
                IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
                if (iMemberShipCenterI2 == null || (vipEntranceL = iMemberShipCenterI2.l()) == null || (string2 = vipEntranceL.getTitle()) == null) {
                    string2 = ResourceExtKt.getString(R.string.__res_0x7f131591, str);
                }
                gradientTextViewZe2.setText(string2);
            }
            TextView textViewXe3 = xe();
            if (textViewXe3 != null) {
                textViewXe3.setText(ResourceExtKt.getString(R.string.__res_0x7f13158d));
            }
            TextView textViewYe4 = ye();
            if (textViewYe4 != null) {
                IMemberShipCenter iMemberShipCenterI3 = IEntitlementServiceKt.i();
                VipStatus vipStatusE = iMemberShipCenterI3 != null ? iMemberShipCenterI3.e() : null;
                int i11 = vipStatusE == null ? -1 : WhenMappings.$EnumSwitchMapping$0[vipStatusE.ordinal()];
                if (i11 == 1) {
                    string = ResourceExtKt.getString(R.string.__res_0x7f13158f);
                } else if (i11 == 2) {
                    string = ResourceExtKt.getString(R.string.__res_0x7f131590);
                } else {
                    string = ResourceExtKt.getString(R.string.__res_0x7f13158e);
                }
                textViewYe4.setText(string);
            }
            TextView textViewYe5 = ye();
            if (textViewYe5 != null) {
                ViewExtKt.show(textViewYe5);
            }
            View viewWe2 = we();
            if (viewWe2 != null) {
                viewWe2.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.f3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) throws JSONException {
                        PlayerQualityMergePanel.Pd(this.f123336a, view);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Nd(PlayerQualityMergePanel playerQualityMergePanel, DeviceEnhanceInfo deviceEnhanceInfo, View view) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) deviceEnhanceInfo, (Object) view, (Object) null, changeQuickRedirect, true, 39032).isSupported) {
            String strO = CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.s4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.Od((CreatorId.Fixed) obj);
                }
            });
            IMergePanelParentController iMergePanelParentController = playerQualityMergePanel.f123254e;
            BannerEventExtKt.b((88 & 1) != 0 ? null : iMergePanelParentController != null ? iMergePanelParentController.e6() : null, strO, playerQualityMergePanel.h(), (88 & 8) != 0 ? null : null, (88 & 16) != 0 ? null : null, (88 & 32) != 0 ? null : CommercialStyleType.MusicQualityVipBanner.getType(), (88 & 64) != 0 ? CommercialEntryType.VIP_ENTRY : null, (88 & 128) != 0 ? null : Boolean.TRUE);
            playerQualityMergePanel.yf(strO, deviceEnhanceInfo.getDeviceType());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String Od(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 39084);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Pd(PlayerQualityMergePanel playerQualityMergePanel, View view) throws JSONException {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) view, (Object) null, changeQuickRedirect, true, 38981).isSupported) {
            playerQualityMergePanel.sf(CommercialStyleType.MusicQualityVipBanner.getType());
        }
    }

    private final void zd() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39055).isSupported) {
            Ad(ResourceExtKt.getString(R.string.__res_0x7f130e07));
        }
    }

    private final void Ad(String str) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 39026).isSupported) {
            IncentiveQEBannerHelper incentiveQEBannerHelper = IncentiveQEBannerHelper.f123227a;
            long jC = incentiveQEBannerHelper.c();
            final IncentiveQEBannerHelper.LeftTimeText leftTimeTextE = IncentiveQEBannerHelper.e(incentiveQEBannerHelper, jC, null, 2, null);
            if (leftTimeTextE == null) {
                View viewOe = oe();
                if (viewOe != null) {
                    ViewExtKt.gone(viewOe);
                }
            } else {
                View viewOe2 = oe();
                if (viewOe2 != null) {
                    ViewExtKt.show(viewOe2);
                }
                TextView textViewNe = ne();
                if (textViewNe != null) {
                    textViewNe.setText(leftTimeTextE.getF123245a());
                }
                TextView textViewMe = me();
                if (textViewMe != null) {
                    textViewMe.setText(leftTimeTextE.getF123246b());
                }
                TextView textViewNe2 = ne();
                if (textViewNe2 != null) {
                    textViewNe2.post(new Runnable() { // from class: com.luna.biz.entitlement.buss.merge.frag.q4
                        @Override // java.lang.Runnable
                        public final void run() {
                            PlayerQualityMergePanel.Bd(this.f123429a, leftTimeTextE);
                        }
                    });
                }
            }
            xg(jC);
            TextView textViewJa = Ja();
            if (textViewJa != null) {
                textViewJa.setText(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bd(PlayerQualityMergePanel playerQualityMergePanel, IncentiveQEBannerHelper.LeftTimeText leftTimeText) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) leftTimeText, (Object) null, changeQuickRedirect, true, 39125).isSupported) {
            HostLogger hostLogger = f123247c0;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("applyIncentiveQELeftTimeBanner(), QE banner width(quality): bannerRoot=");
                    View viewG9 = playerQualityMergePanel.g9();
                    sb3.append(viewG9 != null ? Integer.valueOf(viewG9.getWidth()) : null);
                    sb3.append(", freeLl=");
                    View viewOe = playerQualityMergePanel.oe();
                    sb3.append(viewOe != null ? Integer.valueOf(viewOe.getWidth()) : null);
                    sb3.append(", freeDescTv=");
                    TextView textViewNe = playerQualityMergePanel.ne();
                    sb3.append(textViewNe != null ? Integer.valueOf(textViewNe.getWidth()) : null);
                    sb3.append(", freeCountDownTv=");
                    TextView textViewMe = playerQualityMergePanel.me();
                    sb3.append(textViewMe != null ? Integer.valueOf(textViewMe.getWidth()) : null);
                    sb3.append(", prefix=");
                    sb3.append(leftTimeText.getF123245a());
                    sb3.append(", value=");
                    sb3.append(leftTimeText.getF123246b());
                    sb2.append(sb3.toString());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger.getHostName());
                sb4.append("-> ");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("applyIncentiveQELeftTimeBanner(), QE banner width(quality): bannerRoot=");
                View viewG10 = playerQualityMergePanel.g9();
                sb5.append(viewG10 != null ? Integer.valueOf(viewG10.getWidth()) : null);
                sb5.append(", freeLl=");
                View viewOe2 = playerQualityMergePanel.oe();
                sb5.append(viewOe2 != null ? Integer.valueOf(viewOe2.getWidth()) : null);
                sb5.append(", freeDescTv=");
                TextView textViewNe2 = playerQualityMergePanel.ne();
                sb5.append(textViewNe2 != null ? Integer.valueOf(textViewNe2.getWidth()) : null);
                sb5.append(", freeCountDownTv=");
                TextView textViewMe2 = playerQualityMergePanel.me();
                sb5.append(textViewMe2 != null ? Integer.valueOf(textViewMe2.getWidth()) : null);
                sb5.append(", prefix=");
                sb5.append(leftTimeText.getF123245a());
                sb5.append(", value=");
                sb5.append(leftTimeText.getF123246b());
                sb4.append(sb5.toString());
                ALog.i(strBuildTag, sb4.toString());
            }
        }
    }

    private final void xg(long j11) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(j11, (Object) this, changeQuickRedirect, false, 39043).isSupported) && IncentiveQEBannerHelper.f123227a.n(j11)) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            AdvancedCountdownTimer advancedCountdownTimer = new AdvancedCountdownTimer(j11, timeUnit.toMillis(1L), 1L, timeUnit);
            this.f123257h = advancedCountdownTimer;
            Observable observableIo2Main = RxExtKt.io2Main(advancedCountdownTimer.f());
            final Function1 function1 = new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.a5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.yg(this.f123303a, (Long) obj);
                }
            };
            Consumer consumer = new Consumer() { // from class: com.luna.biz.entitlement.buss.merge.frag.b5
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    PlayerQualityMergePanel.zg(function1, obj);
                }
            };
            final Function1 function2 = new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.c5
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.Ag((Throwable) obj);
                }
            };
            this.f123256g = observableIo2Main.subscribe(consumer, new Consumer() { // from class: com.luna.biz.entitlement.buss.merge.frag.d5
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    PlayerQualityMergePanel.Bg(function2, obj);
                }
            });
            advancedCountdownTimer.k();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zg(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 39155).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit yg(PlayerQualityMergePanel playerQualityMergePanel, Long l11) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) l11, (Object) null, changeQuickRedirect, true, 38985);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        if (l11.longValue() <= 0) {
            playerQualityMergePanel.hg();
            playerQualityMergePanel.refreshData();
            return Unit.INSTANCE;
        }
        IncentiveQEBannerHelper incentiveQEBannerHelper = IncentiveQEBannerHelper.f123227a;
        if (!incentiveQEBannerHelper.p(l11.longValue())) {
            return Unit.INSTANCE;
        }
        IncentiveQEBannerHelper.LeftTimeText leftTimeTextE = IncentiveQEBannerHelper.e(incentiveQEBannerHelper, l11.longValue(), null, 2, null);
        if (leftTimeTextE == null) {
            View viewOe = playerQualityMergePanel.oe();
            if (viewOe != null) {
                ViewExtKt.gone(viewOe);
            }
        } else {
            View viewOe2 = playerQualityMergePanel.oe();
            if (viewOe2 != null) {
                ViewExtKt.show(viewOe2);
            }
            TextView textViewNe = playerQualityMergePanel.ne();
            if (textViewNe != null) {
                textViewNe.setText(leftTimeTextE.getF123245a());
            }
            TextView textViewMe = playerQualityMergePanel.me();
            if (textViewMe != null) {
                textViewMe.setText(leftTimeTextE.getF123246b());
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Bg(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 39016).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ag(Throwable th2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) th2, (Object) null, changeQuickRedirect, true, 39107);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, th2, hostLogger.getHostName() + "-> updateIncentiveQECountDown(), incentive QE countdown error"));
            } else if (th2 == null) {
                ALog.e(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> updateIncentiveQECountDown(), incentive QE countdown error");
            } else {
                ALog.e(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> updateIncentiveQECountDown(), incentive QE countdown error", th2);
            }
        }
        return Unit.INSTANCE;
    }

    private final void hg() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39143).isSupported) {
            if (this.f123257h == null && this.f123256g == null) {
                return;
            }
            HostLogger hostLogger = f123247c0;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> stopIncentiveQECountDown(), stop"));
                } else {
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> stopIncentiveQECountDown(), stop");
                }
            }
            AdvancedCountdownTimer advancedCountdownTimer = this.f123257h;
            if (advancedCountdownTimer != null) {
                advancedCountdownTimer.e();
            }
            this.f123257h = null;
            Disposable disposable = this.f123256g;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f123256g = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0037  */
    /* JADX WARN: Code duplicated, block: B:26:0x004c  */
    /* JADX WARN: Code duplicated, block: B:29:0x006b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    private final void Cd() {
        CommerceInfoSceneOfferEntity commerceInfoSceneOfferEntityN;
        int iIntValue;
        String str;
        IMemberShipCenter iMemberShipCenterI;
        String string;
        String title;
        Integer defaultSvipPurchasePrice;
        VipEntrance vipEntranceL;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38973).isSupported) {
            TextView textViewS1 = s1();
            if (textViewS1 != null) {
                IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
                if (iMemberShipCenterI2 != null && (vipEntranceL = iMemberShipCenterI2.l()) != null && (title = vipEntranceL.getTitle()) != null) {
                    if (!(!StringsKt__StringsKt.isBlank(title))) {
                        title = null;
                    }
                    if (title == null) {
                        commerceInfoSceneOfferEntityN = CommerceInfoSceneOffersInclude.f123984i.n();
                        if (commerceInfoSceneOfferEntityN != null) {
                            iIntValue = 1;
                        } else {
                            iIntValue = 1;
                        }
                        DecimalFormat decimalFormat = new DecimalFormat("0.##");
                        decimalFormat.setRoundingMode(RoundingMode.HALF_EVEN);
                        str = decimalFormat.format(Float.valueOf(iIntValue / 100.0f));
                        iMemberShipCenterI = IEntitlementServiceKt.i();
                        if ((iMemberShipCenterI != null ? iMemberShipCenterI.e() : null) == VipStatus.VIP) {
                            string = ResourceExtKt.getString(R.string.__res_0x7f13172e, str);
                        } else {
                            string = ResourceExtKt.getString(R.string.__res_0x7f13172d, str);
                        }
                        title = string;
                    }
                } else {
                    commerceInfoSceneOfferEntityN = CommerceInfoSceneOffersInclude.f123984i.n();
                    if (commerceInfoSceneOfferEntityN != null || (defaultSvipPurchasePrice = commerceInfoSceneOfferEntityN.getDefaultSvipPurchasePrice()) == null) {
                        iIntValue = 1;
                    } else {
                        iIntValue = defaultSvipPurchasePrice.intValue();
                    }
                    DecimalFormat decimalFormat2 = new DecimalFormat("0.##");
                    decimalFormat2.setRoundingMode(RoundingMode.HALF_EVEN);
                    str = decimalFormat2.format(Float.valueOf(iIntValue / 100.0f));
                    iMemberShipCenterI = IEntitlementServiceKt.i();
                    if ((iMemberShipCenterI != null ? iMemberShipCenterI.e() : null) == VipStatus.VIP) {
                        string = ResourceExtKt.getString(R.string.__res_0x7f13172e, str);
                    } else {
                        string = ResourceExtKt.getString(R.string.__res_0x7f13172d, str);
                    }
                    title = string;
                }
                textViewS1.setText(title);
            }
            yd(true);
        }
    }

    private final void xd(String str) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 39146).isSupported) {
            TextView textViewS1 = s1();
            if (textViewS1 != null) {
                textViewS1.setText(str);
            }
            yd(false);
        }
    }

    private final void yd(boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) this, changeQuickRedirect, false, 39080).isSupported) {
            IconFontView iconFontViewC4 = c4();
            if (iconFontViewC4 != null) {
                ViewExtKt.gone(iconFontViewC4);
            }
            if (z11) {
                ImageView imageViewO0 = O0();
                if (imageViewO0 != null) {
                    ViewExtKt.show(imageViewO0);
                }
            } else {
                ImageView imageViewO1 = O0();
                if (imageViewO1 != null) {
                    ViewExtKt.gone(imageViewO1);
                }
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(ResourceExtKt.dip2px$default(35, null, 1, null));
            gradientDrawable.setShape(0);
            gradientDrawable.setColor(Color.parseColor("#29FFE8BD"));
            View viewGe = ge();
            if (viewGe != null) {
                viewGe.setBackground(gradientDrawable);
            }
            View viewGe2 = ge();
            if (viewGe2 != null) {
                viewGe2.setPadding(ResourceExtKt.dip2px$default(10, null, 1, null), ResourceExtKt.dip2px$default(6, null, 1, null), ResourceExtKt.dip2px$default(10, null, 1, null), ResourceExtKt.dip2px$default(6, null, 1, null));
            }
            TextView textViewS1 = s1();
            if (textViewS1 != null) {
                textViewS1.setTextColor(Color.parseColor("#FFE8BD"));
            }
        }
    }

    private final void Rf() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39122).isSupported) {
            View viewGe = ge();
            if (viewGe != null) {
                viewGe.setBackground(null);
            }
            View viewGe2 = ge();
            if (viewGe2 != null) {
                viewGe2.setPadding(0, 0, 0, 0);
            }
            IconFontView iconFontViewC4 = c4();
            if (iconFontViewC4 != null) {
                ViewExtKt.show(iconFontViewC4);
            }
            ImageView imageViewO0 = O0();
            if (imageViewO0 != null) {
                ViewExtKt.show(imageViewO0);
            }
            View viewRe = re();
            if (viewRe != null) {
                ViewExtKt.gone(viewRe);
            }
        }
    }

    private final void cf(final String str) {
        View viewG9;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 38978).isSupported) && (viewG9 = g9()) != null) {
            viewG9.post(new Runnable() { // from class: com.luna.biz.entitlement.buss.merge.frag.j2
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerQualityMergePanel.df(this.f123373a, str);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void df(PlayerQualityMergePanel playerQualityMergePanel, String str) {
        EventContext eventContextE6;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) playerQualityMergePanel, (Object) str, (Object) null, changeQuickRedirect, true, 39074).isSupported) {
            View viewG9 = playerQualityMergePanel.g9();
            if (viewG9 != null && ViewExtKt.isShowing(viewG9)) {
                IMergePanelParentController iMergePanelParentController = playerQualityMergePanel.f123254e;
                EventContext eventContextE = null;
                if (iMergePanelParentController != null && (eventContextE6 = iMergePanelParentController.e6()) != null) {
                    eventContextE = AudioActivityEventExtKt.e(eventContextE6, 1, false, 2, null);
                }
                BannerEventExtKt.e((24 & 1) != 0 ? null : eventContextE, CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.w4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityMergePanel.ef((CreatorId.Fixed) obj);
                    }
                }), playerQualityMergePanel.h(), (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : str, (24 & 64) != 0 ? null : Boolean.FALSE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String ef(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 39112);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    private final void Af() {
        BaseFragment hostFragment;
        EventContext f114350a;
        EventContext f114350a2;
        IMergePanelParentController iMergePanelParentController;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39092).isSupported) {
            lf(CommercialStyleType.MusicQualityAdBanner.getType());
            IMergePanelParentController iMergePanelParentController2 = this.f123254e;
            if (iMergePanelParentController2 == null || (hostFragment = iMergePanelParentController2.getF123188e()) == null) {
                hostFragment = getHostFragment();
            }
            IMergePanelParentController iMergePanelParentController3 = this.f123254e;
            if (iMergePanelParentController3 == null || (f114350a = iMergePanelParentController3.e6()) == null) {
                if (hostFragment == null || (f114350a2 = hostFragment.getF114350a()) == null) {
                    f114350a = getF114350a();
                    if (f114350a == null) {
                        f114350a = EventContext.INSTANCE.create();
                    }
                } else {
                    f114350a = EventContext.clone$default(f114350a2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
                }
            }
            EventContext eventContext = f114350a;
            IncentiveQEAfterAdPopupHelper incentiveQEAfterAdPopupHelper = IncentiveQEAfterAdPopupHelper.f123216a;
            IMergePanelParentController iMergePanelParentController4 = this.f123254e;
            IPlayable iPlayableR9 = iMergePanelParentController4 != null ? iMergePanelParentController4.getF123195l() : null;
            RewardEnterMethod rewardEnterMethod = RewardEnterMethod.QE_BANNER;
            incentiveQEAfterAdPopupHelper.e(hostFragment, iPlayableR9, eventContext, rewardEnterMethod);
            if (!k() && (iMergePanelParentController = this.f123254e) != null) {
                iMergePanelParentController.d0();
            }
            IAdService adService = IAdServiceKt.getAdService();
            if (adService != null) {
                adService.tryShowAd(new AdTaskData(AdType.REWARDED_AD, eventContext, null, null, new AdRewardTaskInfo(RewardDialogEnterType.QE_BANNER, rewardEnterMethod, RewardTaskType.QE_BANNER, false, false, 0, 1, GearStrategyConsts.EV_QUALITY, null, null, null, 1848, null), null, null, null, null, TTVideoEngineInterface.PLAYER_OPTION_USE_FALLBACK_API, null));
            }
        }
    }

    private final void lf(String str) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        boolean z11 = false;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 39072).isSupported) {
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            EventContext eventContextE6 = iMergePanelParentController != null ? iMergePanelParentController.e6() : null;
            String strO = CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.v4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.mf((CreatorId.Fixed) obj);
                }
            });
            IEntitlementPanelScene iEntitlementPanelSceneH = h();
            CommercialEntryType commercialEntryType = CommercialEntryType.AD_REWARD_ENTRY;
            View viewRe = re();
            if (viewRe != null && ViewExtKt.isShowing(viewRe)) {
                z11 = true;
            }
            BannerEventExtKt.b((88 & 1) != 0 ? null : eventContextE6, strO, iEntitlementPanelSceneH, (88 & 8) != 0 ? null : null, (88 & 16) != 0 ? null : null, (88 & 32) != 0 ? null : str, (88 & 64) != 0 ? CommercialEntryType.VIP_ENTRY : commercialEntryType, (88 & 128) != 0 ? null : Boolean.valueOf(z11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String mf(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 38989);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public final void Mf() {
        boolean z11;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39101).isSupported) && isAdded() && getView() != null) {
            View viewRe = re();
            if (viewRe != null) {
                z11 = ViewExtKt.isShowing(viewRe);
            }
            if (z11) {
                Md();
            } else {
                this.f123260k.set(false);
                vd();
            }
        }
    }

    public final void Of() {
        View viewU2;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39069).isSupported) && isAdded() && getView() != null) {
            hg();
            if (cg()) {
                View viewU3 = U2();
                if (viewU3 != null) {
                    ViewExtKt.gone(viewU3);
                    return;
                }
                return;
            }
            if (!kg() || (viewU2 = U2()) == null) {
                return;
            }
            ViewExtKt.gone(viewU2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Nf(OutputDevice outputDevice) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) outputDevice, (Object) this, changeQuickRedirect, false, 39076).isSupported) {
            if (outputDevice.getF178769a() == OutputDeviceType.BLUETOOTH || outputDevice.getF178769a() == OutputDeviceType.WIRED_HEADSET) {
                if (BachExecutors.INSTANCE.isInMainThread()) {
                    Mf();
                } else {
                    new BachExecutors.MainThreadExecutor().execute(new Runnable() { // from class: com.luna.biz.entitlement.buss.merge.frag.PlayerQualityMergePanel$refreshDeviceEnhanceBannerOnOutputDeviceChanged$$inlined$runInMainThread$1

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public static ChangeQuickRedirect f123294b;

                        {
                            ChangeQuickRedirect changeQuickRedirect2 = f123294b;
                            if (changeQuickRedirect2 != null) {
                                boolean z11 = PatchProxy.proxy((Object) this.f123295a, (Object) this, changeQuickRedirect2, false, 38963).isSupported;
                            }
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            ChangeQuickRedirect changeQuickRedirect2 = f123294b;
                            if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 38962).isSupported) {
                                this.f123295a.Mf();
                            }
                        }
                    });
                }
            }
        }
    }

    private final boolean Ee() {
        AudioQualityTrial audioQualityTrialN;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39034);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        return ((iAudioTrailCenterB == null || (audioQualityTrialN = iAudioTrailCenterB.n()) == null) ? 0L : audioQualityTrialN.getF124530c()) > 0;
    }

    private final boolean cg() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39131);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IPlayable iPlayable = this.f123253d;
        Track track = iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null;
        if (!Fe()) {
            return false;
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("showArtistGuardianQualityBannerIfNeeded(), trackId=");
                sb3.append(track != null ? track.getId() : null);
                sb3.append(", artistIds=");
                sb3.append(track != null ? TrackExtKt.getAuthorIdList(track) : null);
                sb2.append(sb3.toString());
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger.getHostName());
                sb4.append("-> ");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("showArtistGuardianQualityBannerIfNeeded(), trackId=");
                sb5.append(track != null ? track.getId() : null);
                sb5.append(", artistIds=");
                sb5.append(track != null ? TrackExtKt.getAuthorIdList(track) : null);
                sb4.append(sb5.toString());
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
            }
        }
        View viewOe = oe();
        if (viewOe != null) {
            ViewExtKt.gone(viewOe);
        }
        bg(ResourceExtKt.getString(R.string.__res_0x7f131716), ResourceExtKt.getString(R.string.__res_0x7f131714));
        return true;
    }

    private final boolean Fe() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39014);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
        Boolean boolValueOf = null;
        if (iBenefitCenterC != null) {
            IPlayable iPlayable = this.f123253d;
            boolValueOf = Boolean.valueOf(IBenefitCenter.DefaultImpls.a(iBenefitCenterC, iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null, null, 2, null));
        }
        return BooleanExtKt.isTrue(boolValueOf);
    }

    private final void bg(String str, String str2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 39077).isSupported) {
            View viewG9 = g9();
            if (viewG9 != null) {
                ViewExtKt.show(viewG9);
            }
            View viewG10 = g9();
            if (viewG10 != null) {
                viewG10.setOnClickListener(null);
            }
            View viewG11 = g9();
            if (viewG11 != null) {
                viewG11.setClickable(false);
            }
            View viewU2 = U2();
            if (viewU2 != null) {
                viewU2.setOnClickListener(null);
            }
            View viewU3 = U2();
            if (viewU3 != null) {
                ViewExtKt.gone(viewU3);
            }
            TextView textViewC7 = c7();
            if (textViewC7 != null) {
                textViewC7.setVisibility(4);
            }
            ImageView imageViewZa = Za();
            if (imageViewZa != null) {
                imageViewZa.setVisibility(4);
            }
            ImageView imageViewA5 = A5();
            if (imageViewA5 != null) {
                ViewExtKt.gone(imageViewA5);
            }
            TextView textViewJa = Ja();
            if (textViewJa != null) {
                textViewJa.setText(str);
            }
            View viewGe = ge();
            if (viewGe != null) {
                ViewExtKt.show(viewGe);
            }
            View viewGe2 = ge();
            if (viewGe2 != null) {
                viewGe2.setBackground(null);
            }
            View viewGe3 = ge();
            if (viewGe3 != null) {
                viewGe3.setPadding(0, 0, 0, 0);
            }
            TextView textViewS1 = s1();
            if (textViewS1 != null) {
                ViewExtKt.show(textViewS1);
            }
            TextView textViewS2 = s1();
            if (textViewS2 != null) {
                textViewS2.setText(str2);
            }
            ImageView imageViewO0 = O0();
            if (imageViewO0 != null) {
                ViewExtKt.gone(imageViewO0);
            }
            IconFontView iconFontViewC4 = c4();
            if (iconFontViewC4 != null) {
                ViewExtKt.gone(iconFontViewC4);
            }
            cf(null);
        }
    }

    private final boolean vd() {
        final DeviceEnhanceInfo deviceEnhanceInfoB;
        boolean zB0;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38969);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (cg()) {
            return false;
        }
        if (Ee()) {
            Sf(false);
            return false;
        }
        IncentiveQEBannerHelper incentiveQEBannerHelper = IncentiveQEBannerHelper.f123227a;
        IncentiveQEBannerHelper.BannerState bannerStateG = IncentiveQEBannerHelper.g(incentiveQEBannerHelper, 0L, null, 2, null);
        if (bannerStateG != null && !incentiveQEBannerHelper.q(bannerStateG)) {
            View viewU2 = U2();
            if (viewU2 != null) {
                ViewExtKt.gone(viewU2);
            }
            return false;
        }
        IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
        if (iEntitlementServiceA == null || (deviceEnhanceInfoB = iEntitlementServiceA.b()) == null) {
            Tf(this, false, 1, null);
            return false;
        }
        if (Intrinsics.areEqual(deviceEnhanceInfoB.getDeviceType(), "speaker")) {
            zB0 = CommerceInfoBenefitBaseInclude.f124088i.c0();
        } else {
            zB0 = CommerceInfoBenefitBaseInclude.f124088i.b0();
        }
        String strO = CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.x3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayerQualityMergePanel.wd(deviceEnhanceInfoB, (CreatorId.Fixed) obj);
            }
        });
        String patchKey = deviceEnhanceInfoB.getPatchKey();
        if (patchKey == null) {
            patchKey = "device_enhance";
        }
        dg(deviceEnhanceInfoB, zB0);
        gf(strO, patchKey);
        Kd(zB0, strO, patchKey, deviceEnhanceInfoB.getDeviceType());
        ug(deviceEnhanceInfoB, zB0, strO, patchKey);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String wd(DeviceEnhanceInfo deviceEnhanceInfo, CreatorId.Fixed fixed) {
        String str;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) deviceEnhanceInfo, (Object) fixed, (Object) null, changeQuickRedirect, true, 39118);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (Intrinsics.areEqual(deviceEnhanceInfo.getDeviceType(), "speaker")) {
            fixed.i();
            str = "59";
        } else {
            fixed.i();
            str = BDLocationException.ERROR_SHAKE_BPEA_CERT_CHECK;
        }
        return CreatorId.AbsEntranceType.b(fixed, fixed.getF119821a(), str, null, 4, null);
    }

    private final void gf(String str, String str2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 39134).isSupported) && Re() && this.f123260k.compareAndSet(false, true)) {
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            BannerEventExtKt.e((24 & 1) != 0 ? null : iMergePanelParentController != null ? iMergePanelParentController.e6() : null, str, h(), (24 & 8) != 0 ? null : str2, (24 & 16) != 0 ? null : null, (24 & 32) != 0 ? null : null, (24 & 64) != 0 ? null : null);
        }
    }

    private final void dg(DeviceEnhanceInfo deviceEnhanceInfo, boolean z11) {
        String string;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) deviceEnhanceInfo, z11, (Object) this, changeQuickRedirect, false, 39041).isSupported) {
            View viewG9 = g9();
            if (viewG9 != null) {
                ViewExtKt.gone(viewG9);
            }
            View viewU2 = U2();
            if (viewU2 != null) {
                ViewExtKt.show(viewU2);
            }
            if (Intrinsics.areEqual(deviceEnhanceInfo.getDeviceType(), "speaker")) {
                TextView textViewIe = ie();
                if (textViewIe != null) {
                    textViewIe.setText(ResourceExtKt.getString(R.string.__res_0x7f13089c));
                }
                TextView textViewHe = he();
                if (textViewHe != null) {
                    textViewHe.setText("");
                }
            } else {
                TextView textViewIe2 = ie();
                if (textViewIe2 != null) {
                    textViewIe2.setText(ResourceExtKt.getString(R.string.__res_0x7f13089b));
                }
                TextView textViewHe2 = he();
                if (textViewHe2 != null) {
                    textViewHe2.setText(deviceEnhanceInfo.getDeviceName());
                }
            }
            TextView textViewZ1 = Z1();
            if (textViewZ1 != null) {
                if (Intrinsics.areEqual(deviceEnhanceInfo.getDeviceType(), "speaker")) {
                    if (z11 && deviceEnhanceInfo.isDeviceEnhanceOn()) {
                        string = ResourceExtKt.getString(R.string.__res_0x7f130897);
                    } else if (z11) {
                        string = ResourceExtKt.getString(R.string.__res_0x7f130898);
                    } else {
                        string = ResourceExtKt.getString(R.string.__res_0x7f130896);
                    }
                } else if (deviceEnhanceInfo.isDeviceEnhanceOn() && z11) {
                    string = ResourceExtKt.getString(R.string.__res_0x7f130895);
                } else {
                    string = ResourceExtKt.getString(R.string.__res_0x7f130894);
                }
                textViewZ1.setText(string);
            }
        }
    }

    private final void Kd(final boolean z11, final String str, final String str2, final String str3) {
        View viewU2;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) str, (Object) str2, (Object) str3, (Object) this, changeQuickRedirect, false, 39108).isSupported) && (viewU2 = U2()) != null) {
            viewU2.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.entitlement.buss.merge.frag.j4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PlayerQualityMergePanel.Ld(z11, this, str, str2, str3, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ld(boolean z11, PlayerQualityMergePanel playerQualityMergePanel, String str, String str2, String str3, View view) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{new Byte(z11 ? (byte) 1 : (byte) 0), playerQualityMergePanel, str, str2, str3, view}, (Object) null, changeQuickRedirect, true, 39130).isSupported) && !z11) {
            playerQualityMergePanel.ff(str, str2);
            playerQualityMergePanel.yf(str, str3);
        }
    }

    private final void ff(String str, String str2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 39078).isSupported) {
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            BannerEventExtKt.b((88 & 1) != 0 ? null : iMergePanelParentController != null ? iMergePanelParentController.e6() : null, str, h(), (88 & 8) != 0 ? null : str2, (88 & 16) != 0 ? null : null, (88 & 32) != 0 ? null : null, (88 & 64) != 0 ? CommercialEntryType.VIP_ENTRY : null, (88 & 128) != 0 ? null : null);
        }
    }

    private final void ug(DeviceEnhanceInfo deviceEnhanceInfo, boolean z11, String str, String str2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) deviceEnhanceInfo, z11, (Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 39049).isSupported) {
            if (z11) {
                eg(deviceEnhanceInfo, str, str2);
            } else {
                gg();
                Ge();
            }
        }
    }

    private final void eg(final DeviceEnhanceInfo deviceEnhanceInfo, String str, String str2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) deviceEnhanceInfo, (Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 39052).isSupported) {
            View viewJe = je();
            if (viewJe != null) {
                ViewExtKt.show(viewJe);
            }
            TextView textViewF0 = f0();
            if (textViewF0 != null) {
                ViewExtKt.gone(textViewF0);
            }
            ImageView imageViewM5 = m5();
            if (imageViewM5 != null) {
                ViewExtKt.gone(imageViewM5);
            }
            IconFontView iconFontViewK2 = k2();
            if (iconFontViewK2 != null) {
                ViewExtKt.gone(iconFontViewK2);
            }
            CustomSwitch customSwitchKe = ke();
            if (customSwitchKe != null) {
                ViewExtKt.show(customSwitchKe);
            }
            CustomSwitch customSwitchKe2 = ke();
            if (customSwitchKe2 != null) {
                customSwitchKe2.setOnCheckedChangeListener(null);
            }
            CustomSwitch customSwitchKe3 = ke();
            if (customSwitchKe3 != null) {
                customSwitchKe3.setClickable(true);
            }
            CustomSwitch customSwitchKe4 = ke();
            if (customSwitchKe4 != null) {
                CustomSwitch.p(customSwitchKe4, deviceEnhanceInfo.isDeviceEnhanceOn(), false, false, 4, null);
            }
            kf(deviceEnhanceInfo.isDeviceEnhanceOn(), deviceEnhanceInfo.getDeviceType());
            CustomSwitch customSwitchKe5 = ke();
            if (customSwitchKe5 != null) {
                customSwitchKe5.setOnCheckedChangeListener(new Function2() { // from class: com.luna.biz.entitlement.buss.merge.frag.t4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PlayerQualityMergePanel.fg(this.f123453a, deviceEnhanceInfo, (CustomSwitch) obj, ((Boolean) obj2).booleanValue());
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fg(PlayerQualityMergePanel playerQualityMergePanel, DeviceEnhanceInfo deviceEnhanceInfo, CustomSwitch customSwitch, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) deviceEnhanceInfo, (Object) customSwitch, z11, (Object) null, changeQuickRedirect, true, 39150);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playerQualityMergePanel.hf(z11, deviceEnhanceInfo.getDeviceType());
        playerQualityMergePanel.vg(z11);
        return Unit.INSTANCE;
    }

    private final void kf(boolean z11, String str) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) str, (Object) this, changeQuickRedirect, false, 38994).isSupported) && Re()) {
            String strLe = le(z11, str);
            ViewShowEvent viewShowEvent = new ViewShowEvent(new ViewShowEvent.Type(strLe), null, null, 6, null);
            viewShowEvent.setType(strLe);
            Map<String, Object> extras = viewShowEvent.getExtras();
            IDeviceEnhanceCenter iDeviceEnhanceCenterA = IDeviceEnhanceCenterKt.a();
            String strD = iDeviceEnhanceCenterA != null ? iDeviceEnhanceCenterA.d() : null;
            if (strD == null) {
                strD = "";
            }
            extras.put("output_device_name", strD);
            m8431if(viewShowEvent);
        }
    }

    private final void hf(boolean z11, String str) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) str, (Object) this, changeQuickRedirect, false, 39093).isSupported) {
            String strLe = le(z11, str);
            ViewClickEvent viewClickEvent = new ViewClickEvent(new ViewClickEvent.Type(strLe), null, null, null, null, 30, null);
            viewClickEvent.setType(strLe);
            Map<String, Object> extras = viewClickEvent.getExtras();
            IDeviceEnhanceCenter iDeviceEnhanceCenterA = IDeviceEnhanceCenterKt.a();
            String strD = iDeviceEnhanceCenterA != null ? iDeviceEnhanceCenterA.d() : null;
            if (strD == null) {
                strD = "";
            }
            extras.put("output_device_name", strD);
            m8431if(viewClickEvent);
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    private final void m8431if(BaseEvent baseEvent) {
        EventContext f114350a;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseEvent, (Object) this, changeQuickRedirect, false, 38986).isSupported) {
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            if ((iMergePanelParentController == null || (f114350a = iMergePanelParentController.e6()) == null) && (f114350a = getF114350a()) == null) {
                f114350a = EventContext.clone$default(EventContext.INSTANCE.create(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null);
            }
            CommercialToolsExt.f119804a.c(CommercialLogger.f119754a.d(f114350a, new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.y4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.jf((EventContext) obj);
                }
            })).logEvent(baseEvent);
        }
    }

    private final String le(boolean z11, String str) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(z11, (Object) str, (Object) this, changeQuickRedirect, false, 39102);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        boolean zAreEqual = Intrinsics.areEqual(str, "speaker");
        if (zAreEqual && z11) {
            return "speaker_sound_enhancer_on";
        }
        if (zAreEqual) {
            return "speaker_sound_enhancer_off";
        }
        return z11 ? "bluetooth_sound_enhancer_on" : "bluetooth_sound_enhancer_off";
    }

    private final boolean Re() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39033);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IMergePanelParentController iMergePanelParentController = this.f123254e;
        return iMergePanelParentController != null && iMergePanelParentController.G5(EntitlementPanelPanelType.Quality);
    }

    private final void yf(String str, String str2) {
        final BaseFragment hostFragment;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 39018).isSupported) && (hostFragment = getHostFragment()) != null) {
            if (k()) {
                MergePanelRouterExtKt.m(hostFragment, h(), str, str2, null, 16, null);
                return;
            }
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            if (iMergePanelParentController != null) {
                iMergePanelParentController.d0();
            }
            MergePanelRouterExtKt.l(hostFragment, h(), str, str2, new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.j5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerQualityMergePanel.zf(this.f123381a, hostFragment);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit zf(PlayerQualityMergePanel playerQualityMergePanel, BaseFragment baseFragment) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) baseFragment, (Object) null, changeQuickRedirect, true, 39059);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playerQualityMergePanel.W3(baseFragment, playerQualityMergePanel.h());
        return Unit.INSTANCE;
    }

    static /* synthetic */ void Tf(PlayerQualityMergePanel playerQualityMergePanel, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = playerQualityMergePanel.T == null;
        }
        playerQualityMergePanel.Sf(z11);
    }

    private final void Sf(boolean z11) {
        View viewOe;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) this, changeQuickRedirect, false, 39094).isSupported) {
            if (z11 && (viewOe = oe()) != null) {
                ViewExtKt.gone(viewOe);
            }
            View viewG9 = g9();
            if (viewG9 != null) {
                ViewExtKt.show(viewG9);
            }
            View viewU2 = U2();
            if (viewU2 != null) {
                viewU2.setOnClickListener(null);
            }
            View viewU3 = U2();
            if (viewU3 != null) {
                ViewExtKt.gone(viewU3);
            }
            this.f123260k.set(false);
        }
    }

    private final void gg() {
        Drawable background;
        Drawable.ConstantState constantState;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39063).isSupported) {
            tg();
            View viewJe = je();
            if (viewJe != null) {
                ViewExtKt.show(viewJe);
            }
            View viewJe2 = je();
            if (viewJe2 != null) {
                View viewGe = ge();
                viewJe2.setBackground((viewGe == null || (background = viewGe.getBackground()) == null || (constantState = background.getConstantState()) == null) ? null : constantState.newDrawable());
            }
            View viewJe3 = je();
            if (viewJe3 != null) {
                View viewGe2 = ge();
                int paddingLeft = viewGe2 != null ? viewGe2.getPaddingLeft() : 0;
                View viewGe3 = ge();
                int paddingTop = viewGe3 != null ? viewGe3.getPaddingTop() : 0;
                View viewGe4 = ge();
                int paddingRight = viewGe4 != null ? viewGe4.getPaddingRight() : 0;
                View viewGe5 = ge();
                viewJe3.setPadding(paddingLeft, paddingTop, paddingRight, viewGe5 != null ? viewGe5.getPaddingBottom() : 0);
            }
            TextView textViewF0 = f0();
            if (textViewF0 != null) {
                TextView textViewS1 = s1();
                textViewF0.setTypeface(textViewS1 != null ? textViewS1.getTypeface() : null);
            }
            TextView textViewF1 = f0();
            if (textViewF1 != null) {
                TextView textViewS2 = s1();
                textViewF1.setTextColor(textViewS2 != null ? textViewS2.getCurrentTextColor() : 0);
            }
            TextView textViewF2 = f0();
            if (textViewF2 != null) {
                TextView textViewS3 = s1();
                textViewF2.setText(textViewS3 != null ? textViewS3.getText() : null);
            }
            ImageView imageViewM5 = m5();
            if (imageViewM5 != null) {
                ImageView imageViewO0 = O0();
                imageViewM5.setVisibility(imageViewO0 != null ? imageViewO0.getVisibility() : 0);
            }
            IconFontView iconFontViewK2 = k2();
            if (iconFontViewK2 != null) {
                IconFontView iconFontViewC4 = c4();
                iconFontViewK2.setVisibility(iconFontViewC4 != null ? iconFontViewC4.getVisibility() : 0);
            }
        }
    }

    private final void Ge() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38975).isSupported) {
            CustomSwitch customSwitchKe = ke();
            if (customSwitchKe != null) {
                customSwitchKe.setOnCheckedChangeListener(null);
            }
            CustomSwitch customSwitchKe2 = ke();
            if (customSwitchKe2 != null) {
                ViewExtKt.gone(customSwitchKe2);
            }
            TextView textViewF0 = f0();
            if (textViewF0 != null) {
                ViewExtKt.show(textViewF0);
            }
        }
    }

    private final void vg(final boolean z11) {
        IEntitlementService iEntitlementServiceA;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(z11, (Object) this, changeQuickRedirect, false, 38970).isSupported) && (iEntitlementServiceA = IEntitlementServiceKt.a()) != null) {
            iEntitlementServiceA.k(z11, new EffectLoadContext(EffectLoadContext.LOAD_REASON_DEVICE_ENHANCE_TOGGLE, "PlayerQualityMergePanel"), new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.z4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.wg(z11, this, ((Boolean) obj).booleanValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wg(boolean z11, PlayerQualityMergePanel playerQualityMergePanel, boolean z12) {
        String string;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{new Byte(z11 ? (byte) 1 : (byte) 0), playerQualityMergePanel, new Byte(z12 ? (byte) 1 : (byte) 0)}, (Object) null, changeQuickRedirect, true, 39004);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        if (z12) {
            ToastUtil toastUtil = ToastUtil.INSTANCE;
            if (z11) {
                string = ResourceExtKt.getString(R.string.__res_0x7f130893);
            } else {
                string = ResourceExtKt.getString(R.string.__res_0x7f130892);
            }
            ToastUtil.showToast$default(toastUtil, string, false, null, null, 14, null);
            playerQualityMergePanel.refreshData();
        }
        return Unit.INSTANCE;
    }

    private final void tg() {
        String string;
        Integer defaultSvipPurchasePrice;
        TextView textViewS1;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38997).isSupported) {
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if (iMemberShipCenterI != null && iMemberShipCenterI.j()) {
                View viewGe = ge();
                if (viewGe != null) {
                    ViewExtKt.gone(viewGe);
                    return;
                }
                return;
            }
            IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
            VipEntrance vipEntranceL = iMemberShipCenterI2 != null ? iMemberShipCenterI2.l() : null;
            FixEntranceStyle fixEntranceStyleA = FixEntranceStyle.INSTANCE.a(vipEntranceL != null ? vipEntranceL.getStyle() : null);
            int i11 = fixEntranceStyleA == null ? -1 : WhenMappings.$EnumSwitchMapping$1[fixEntranceStyleA.ordinal()];
            if (i11 != -1) {
                if (i11 == 1 || i11 == 2 || i11 == 3) {
                    IconFontView iconFontViewC4 = c4();
                    if (iconFontViewC4 != null) {
                        ViewExtKt.hide$default(iconFontViewC4, 0, 1, null);
                    }
                    View viewGe2 = ge();
                    if (viewGe2 != null) {
                        ViewExtKt.show(viewGe2);
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(ResourceExtKt.dip2px$default(80, null, 1, null));
                    gradientDrawable.setShape(0);
                    gradientDrawable.setColor(Color.parseColor("#1AFFE8BD"));
                    View viewGe3 = ge();
                    if (viewGe3 != null) {
                        viewGe3.setBackground(gradientDrawable);
                    }
                    int iDip2px$default = ResourceExtKt.dip2px$default(10, null, 1, null);
                    View viewGe4 = ge();
                    if (viewGe4 != null) {
                        viewGe4.setPadding(iDip2px$default, iDip2px$default, iDip2px$default, iDip2px$default);
                    }
                    Typeface font = ResourcesCompat.getFont(ContextUtil.INSTANCE.getContext(), R.font.__res_0x7f090004);
                    TextView textViewS2 = s1();
                    if (textViewS2 != null) {
                        textViewS2.setTypeface(font);
                    }
                    String title = vipEntranceL != null ? vipEntranceL.getTitle() : null;
                    if (title != null && (textViewS1 = s1()) != null) {
                        textViewS1.setText(title);
                    }
                    TextView textViewS3 = s1();
                    if (textViewS3 != null) {
                        textViewS3.setTextColor(Color.parseColor("#FFE8BD"));
                        return;
                    }
                    return;
                }
                if (i11 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            IMemberShipCenter iMemberShipCenterI3 = IEntitlementServiceKt.i();
            if (iMemberShipCenterI3 != null && iMemberShipCenterI3.j()) {
                View viewGe5 = ge();
                if (viewGe5 != null) {
                    ViewExtKt.gone(viewGe5);
                    return;
                }
                return;
            }
            View viewGe6 = ge();
            if (viewGe6 != null) {
                ViewExtKt.show(viewGe6);
            }
            View viewGe7 = ge();
            if (viewGe7 != null) {
                viewGe7.setBackground(null);
            }
            View viewGe8 = ge();
            if (viewGe8 != null) {
                viewGe8.setPadding(0, 0, 0, 0);
            }
            ImageView imageViewO0 = O0();
            if (imageViewO0 != null) {
                ViewExtKt.show(imageViewO0);
            }
            IconFontView iconFontViewC5 = c4();
            if (iconFontViewC5 != null) {
                ViewExtKt.show(iconFontViewC5);
            }
            CommerceInfoSceneOfferEntity commerceInfoSceneOfferEntityN = CommerceInfoSceneOffersInclude.f123984i.n();
            int iIntValue = (commerceInfoSceneOfferEntityN == null || (defaultSvipPurchasePrice = commerceInfoSceneOfferEntityN.getDefaultSvipPurchasePrice()) == null) ? 1 : defaultSvipPurchasePrice.intValue();
            DecimalFormat decimalFormat = new DecimalFormat("0.##");
            decimalFormat.setRoundingMode(RoundingMode.HALF_EVEN);
            String str = decimalFormat.format(Float.valueOf(iIntValue / 100.0f));
            TextView textViewS4 = s1();
            if (textViewS4 != null) {
                IMemberShipCenter iMemberShipCenterI4 = IEntitlementServiceKt.i();
                if ((iMemberShipCenterI4 != null ? iMemberShipCenterI4.e() : null) == VipStatus.VIP) {
                    string = ResourceExtKt.getString(R.string.__res_0x7f13172e, str);
                } else {
                    string = ResourceExtKt.getString(R.string.__res_0x7f13172d, str);
                }
                textViewS4.setText(string);
            }
        }
    }

    static /* synthetic */ void tf(PlayerQualityMergePanel playerQualityMergePanel, String str, int i11, Object obj) throws JSONException {
        if ((i11 & 1) != 0) {
            str = CommercialStyleType.MusicQualityVipBanner.getType();
        }
        playerQualityMergePanel.sf(str);
    }

    private final void sf(String str) throws JSONException {
        EventContext eventContextClone$default;
        IMergePanelParentController iMergePanelParentController;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        boolean z11 = false;
        if (changeQuickRedirect != null && PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 39124).isSupported) {
            return;
        }
        String strO = CreatorId.f119812a.o(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.k4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PlayerQualityMergePanel.uf((CreatorId.Fixed) obj);
            }
        });
        IMergePanelParentController iMergePanelParentController2 = this.f123254e;
        if (iMergePanelParentController2 == null || (eventContextClone$default = iMergePanelParentController2.e6()) == null) {
            EventContext f114350a = getF114350a();
            eventContextClone$default = f114350a != null ? EventContext.clone$default(f114350a, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -1, 31, null) : EventContext.INSTANCE.create();
        }
        EventContext eventContextA = AudioActivityEventExtKt.a(eventContextClone$default, 1);
        IEntitlementPanelScene iEntitlementPanelSceneH = h();
        View viewRe = re();
        BannerEventExtKt.b((88 & 1) != 0 ? null : eventContextA, strO, iEntitlementPanelSceneH, (88 & 8) != 0 ? null : null, (88 & 16) != 0 ? null : null, (88 & 32) != 0 ? null : str, (88 & 64) != 0 ? CommercialEntryType.VIP_ENTRY : null, (88 & 128) != 0 ? null : Boolean.valueOf(viewRe != null && ViewExtKt.isShowing(viewRe)));
        AccountManager accountManager = AccountManager.INSTANCE;
        if (!accountManager.isLogin()) {
            IAccountManager.DefaultImpls.login$default(accountManager, null, null, null, null, null, 31, null);
            return;
        }
        if (!k() && (iMergePanelParentController = this.f123254e) != null) {
            iMergePanelParentController.d0();
        }
        final BaseFragment hostFragment = getHostFragment();
        if (hostFragment == null) {
            return;
        }
        if (HiResQualityConfigKt.a().getF177239a()) {
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if (iMemberShipCenterI != null && iMemberShipCenterI.j()) {
                z11 = true;
            }
            if (z11) {
                IEntitlementPanelScene iEntitlementPanelSceneH2 = h();
                MergePanelRouterExtKt.t(hostFragment, eventContextA, iEntitlementPanelSceneH2 != null ? IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH2) : null, strO, 1);
                return;
            } else if (k()) {
                CommercialExtKt.u(hostFragment, this.T, strO, eventContextA, null, 8, null);
                return;
            } else {
                CommercialExtKt.t(hostFragment, this.T, strO, eventContextA, new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.l4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlayerQualityMergePanel.vf(this.f123391a, hostFragment);
                    }
                });
                return;
            }
        }
        if (SpatialQualityConfig.f177253a.F()) {
            IMemberShipCenter iMemberShipCenterI2 = IEntitlementServiceKt.i();
            if (iMemberShipCenterI2 != null && iMemberShipCenterI2.j()) {
                z11 = true;
            }
            if (z11) {
                IEntitlementPanelScene iEntitlementPanelSceneH3 = h();
                MergePanelRouterExtKt.t(hostFragment, eventContextA, iEntitlementPanelSceneH3 != null ? IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH3) : null, strO, 1);
                return;
            } else if (k()) {
                CommercialExtKt.u(hostFragment, AudioQuality.INSTANCE.g(), strO, eventContextA, null, 8, null);
                return;
            } else {
                CommercialExtKt.t(hostFragment, AudioQuality.INSTANCE.g(), strO, eventContextA, new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.n4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlayerQualityMergePanel.wf(this.f123405a, hostFragment);
                    }
                });
                return;
            }
        }
        IMemberShipCenter iMemberShipCenterI3 = IEntitlementServiceKt.i();
        if (!(iMemberShipCenterI3 != null && iMemberShipCenterI3.j())) {
            IMemberShipCenter iMemberShipCenterI4 = IEntitlementServiceKt.i();
            if (iMemberShipCenterI4 != null && iMemberShipCenterI4.k()) {
                z11 = true;
            }
            if (!z11) {
                if (k()) {
                    IEntitlementPanelScene iEntitlementPanelSceneH4 = h();
                    MergePanelRouterExtKt.o(hostFragment, eventContextA, iEntitlementPanelSceneH4 != null ? IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH4) : null, strO, null, 16, null);
                    return;
                } else {
                    IEntitlementPanelScene iEntitlementPanelSceneH5 = h();
                    MergePanelRouterExtKt.n(hostFragment, eventContextA, iEntitlementPanelSceneH5 != null ? IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH5) : null, strO, new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.o4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PlayerQualityMergePanel.xf(this.f123412a, hostFragment);
                        }
                    });
                    return;
                }
            }
        }
        IEntitlementPanelScene iEntitlementPanelSceneH6 = h();
        MergePanelRouterExtKt.t(hostFragment, eventContextA, iEntitlementPanelSceneH6 != null ? IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH6) : null, strO, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String uf(CreatorId.Fixed fixed) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) fixed, (Object) null, changeQuickRedirect, true, 39048);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        CreatorId.AbsEntranceType.CommercialType f119821a = fixed.getF119821a();
        fixed.i();
        return CreatorId.AbsEntranceType.b(fixed, f119821a, Constants.VIA_REPORT_TYPE_WPA_STATE, null, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit vf(PlayerQualityMergePanel playerQualityMergePanel, BaseFragment baseFragment) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) baseFragment, (Object) null, changeQuickRedirect, true, 39144);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playerQualityMergePanel.W3(baseFragment, playerQualityMergePanel.h());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit wf(PlayerQualityMergePanel playerQualityMergePanel, BaseFragment baseFragment) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) baseFragment, (Object) null, changeQuickRedirect, true, 39051);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playerQualityMergePanel.W3(baseFragment, playerQualityMergePanel.h());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit xf(PlayerQualityMergePanel playerQualityMergePanel, BaseFragment baseFragment) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) baseFragment, (Object) null, changeQuickRedirect, true, 39089);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playerQualityMergePanel.W3(baseFragment, playerQualityMergePanel.h());
        return Unit.INSTANCE;
    }

    private final void initData() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39149).isSupported) {
            this.f123252c.b().observeOnResumed(getViewLifecycleOwner(), new PlayerQualityMergePanel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.e4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.Oe(this.f123328a, (List) obj);
                }
            }));
            this.f123252c.e().observe(getViewLifecycleOwner(), new PlayerQualityMergePanel$sam$androidx_lifecycle_Observer$0(new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.f4
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.Qe(this.f123337a, (List) obj);
                }
            }));
            this.f123252c.g(this.f123253d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Oe(PlayerQualityMergePanel playerQualityMergePanel, List list) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) list, (Object) null, changeQuickRedirect, true, 39000);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        LazyLogger.LogLevel mLogLevel = lazyLogger.getMLogLevel();
        LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
        if (mLogLevel.compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("initData(), join activity quality: " + CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.g4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityMergePanel.Pe((AudioQuality) obj);
                    }
                }, 31, null));
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("initData(), join activity quality: " + CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.g4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityMergePanel.Pe((AudioQuality) obj);
                    }
                }, 31, null));
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (playerQualityMergePanel.Fe()) {
            playerQualityMergePanel.cg();
            String tag2 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.i(lazyLogger.buildTag(tag2), hostLogger.getHostName() + "-> initData(), skip join quality activity because artist guardian benefit is active");
                } else {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, hostLogger.getHostName() + "-> initData(), skip join quality activity because artist guardian benefit is active"));
                }
            }
            return Unit.INSTANCE;
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
        if (!list.isEmpty()) {
            if (BooleanExtKt.isTrue(audioQualityTrialN != null ? Boolean.valueOf(BizEntitlementExtKt.d(audioQualityTrialN)) : null)) {
                playerQualityMergePanel.Pf("in use");
            } else {
                IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                if (BooleanExtKt.isTrue(playingService != null ? Boolean.valueOf(playingService.isPreviewResOnly(playerQualityMergePanel.f123253d)) : null)) {
                    String tag3 = hostLogger.getTag();
                    if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                        if (lazyLogger.ensureLoggerInited()) {
                            String strBuildTag2 = lazyLogger.buildTag(tag3);
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append(hostLogger.getHostName());
                            sb4.append("-> ");
                            sb4.append("initData(), preview not join activity playable(" + playerQualityMergePanel.f123253d + ')');
                            ALog.i(strBuildTag2, sb4.toString());
                        } else {
                            StringBuilder sb5 = new StringBuilder();
                            sb5.append(hostLogger.getHostName());
                            sb5.append("-> ");
                            sb5.append("initData(), preview not join activity playable(" + playerQualityMergePanel.f123253d + ')');
                            lazyLogger.addPendingLogCommand(new InfoLogCommand(tag3, sb5.toString()));
                        }
                    }
                } else if (IPlayableExtKt.n(playerQualityMergePanel.f123253d)) {
                    String tag4 = hostLogger.getTag();
                    if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                        if (lazyLogger.ensureLoggerInited()) {
                            String strBuildTag3 = lazyLogger.buildTag(tag4);
                            StringBuilder sb6 = new StringBuilder();
                            sb6.append(hostLogger.getHostName());
                            sb6.append("-> ");
                            sb6.append("initData(), rewind free not join activity playable(" + playerQualityMergePanel.f123253d + ')');
                            ALog.i(strBuildTag3, sb6.toString());
                        } else {
                            StringBuilder sb7 = new StringBuilder();
                            sb7.append(hostLogger.getHostName());
                            sb7.append("-> ");
                            sb7.append("initData(), rewind free not join activity playable(" + playerQualityMergePanel.f123253d + ')');
                            lazyLogger.addPendingLogCommand(new InfoLogCommand(tag4, sb7.toString()));
                        }
                    }
                } else {
                    playerQualityMergePanel.We();
                }
            }
        } else {
            if (BooleanExtKt.isTrue(audioQualityTrialN != null ? Boolean.valueOf(BizEntitlementExtKt.d(audioQualityTrialN)) : null)) {
                playerQualityMergePanel.Pf("no activity quality but in use");
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence Pe(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) null, changeQuickRedirect, true, 39022);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return audioQuality.getLabel();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Qe(PlayerQualityMergePanel playerQualityMergePanel, List list) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) list, (Object) null, changeQuickRedirect, true, 39028);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        PlayerQualityAdapter playerQualityAdapter = playerQualityMergePanel.f123250a;
        if (playerQualityAdapter != null) {
            playerQualityAdapter.setData(list);
        }
        BachExecutors.INSTANCE.getIoScheduler();
        playerQualityMergePanel.f123252c.c(list);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Yf(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        boolean z11 = false;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39006).isSupported) {
            PlayerQualityAdapter playerQualityAdapter = this.f123250a;
            List<PlayerQualityHolderData> data = playerQualityAdapter != null ? playerQualityAdapter.getData() : null;
            if (k() && Intrinsics.areEqual(audioQuality, AudioQuality.INSTANCE.a())) {
                z11 = true;
            }
            if (data == null || audioQuality == null) {
                return;
            }
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            if (BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.S(audioQuality)) : null) || z11) {
                this.f123252c.h(data, audioQuality);
            }
        }
    }

    public final void Dg() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38987).isSupported) {
            this.f123252c.g(this.f123253d);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ig(final IPlayable iPlayable, final AudioQuality audioQuality, final Function0<Unit> function0) {
        FromAction fromActionA;
        FromAction fromActionA2;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) audioQuality, (Object) function0, (Object) this, changeQuickRedirect, false, 39042).isSupported) {
            HostLogger hostLogger = f123247c0;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("switchQualityWithResourceCheck(), start, playable=");
                    sb3.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb3.append(", quality=");
                    sb3.append(audioQuality);
                    sb3.append(", scene=");
                    IEntitlementPanelScene iEntitlementPanelSceneH = h();
                    sb3.append((iEntitlementPanelSceneH == null || (fromActionA = IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH)) == null) ? null : fromActionA.getValue());
                    sb3.append(", enterMethod=");
                    sb3.append(getEnterMethod());
                    sb2.append(sb3.toString());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger.getHostName());
                    sb4.append("-> ");
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("switchQualityWithResourceCheck(), start, playable=");
                    sb5.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb5.append(", quality=");
                    sb5.append(audioQuality);
                    sb5.append(", scene=");
                    IEntitlementPanelScene iEntitlementPanelSceneH2 = h();
                    sb5.append((iEntitlementPanelSceneH2 == null || (fromActionA2 = IEntitlementPanelSceneKt.a(iEntitlementPanelSceneH2)) == null) ? null : fromActionA2.getValue());
                    sb5.append(", enterMethod=");
                    sb5.append(getEnterMethod());
                    sb4.append(sb5.toString());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb4.toString()));
                }
            }
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (playingService != null) {
                playingService.setUserSelectAudioQualityConfig(iPlayable, audioQuality, new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.u4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityMergePanel.jg(function0, iPlayable, audioQuality, (SetAudioQualityResult) obj);
                    }
                });
                return;
            }
            String tag2 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger.buildTag(tag2);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger.getHostName());
                    sb6.append("-> ");
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("switchQualityWithResourceCheck(), failed: playingService is null, playable=");
                    sb7.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb7.append(", quality=");
                    sb7.append(audioQuality);
                    sb6.append(sb7.toString());
                    ALog.e(strBuildTag2, sb6.toString());
                } else {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(hostLogger.getHostName());
                    sb8.append("-> ");
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append("switchQualityWithResourceCheck(), failed: playingService is null, playable=");
                    sb9.append(iPlayable != null ? iPlayable.getPlayableId() : null);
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
    public static final Unit jg(Function0 function0, IPlayable iPlayable, AudioQuality audioQuality, SetAudioQualityResult setAudioQualityResult) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) function0, (Object) iPlayable, (Object) audioQuality, (Object) setAudioQualityResult, (Object) null, changeQuickRedirect, true, 39036);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("switchQualityWithResourceCheck(), result=");
                sb3.append(setAudioQualityResult);
                sb3.append(", playable=");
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
                sb5.append("switchQualityWithResourceCheck(), result=");
                sb5.append(setAudioQualityResult);
                sb5.append(", playable=");
                sb5.append(iPlayable != null ? iPlayable.getPlayableId() : null);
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

    /* JADX INFO: Access modifiers changed from: private */
    public final Track Be(IPlayingService iPlayingService) {
        IShadowPlayerController shadowPlayerController;
        IQueueItem currentQueueItem;
        Track track;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) iPlayingService, (Object) this, changeQuickRedirect, false, 39098);
            if (patchProxyResultProxy.isSupported) {
                return (Track) patchProxyResultProxy.result;
            }
        }
        IPlayable iPlayable = this.f123253d;
        if (iPlayable != null && (track = PlayableExtKt.getTrack(iPlayable)) != null) {
            return track;
        }
        if (h() == EntitlementPanelQualityScene.Settings || (shadowPlayerController = iPlayingService.getShadowPlayerController()) == null || (currentQueueItem = shadowPlayerController.getF153768b()) == null) {
            return null;
        }
        return PlayableExtKt.getTrack(currentQueueItem);
    }

    private final void initView() {
        EventContext eventContextCreate;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39023).isSupported) {
            Uf();
            Qf();
            this.U = IncentiveQEBannerHelper.f123227a.h() ? 10.0f : 11.0f;
            this.f123251b = new SpatialV2UpgradeTagSession(null, false, 3, null);
            FromAction fromActionA = FromAction.INSTANCE.a();
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            if (iMergePanelParentController == null || (eventContextCreate = iMergePanelParentController.e6()) == null) {
                eventContextCreate = EventContext.INSTANCE.create();
            }
            EventContext eventContext = eventContextCreate;
            IPlayable iPlayable = this.f123253d;
            Track track = iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null;
            SpatialV2UpgradeTagSession spatialV2UpgradeTagSession = this.f123251b;
            this.f123250a = new PlayerQualityAdapter(fromActionA, eventContext, iPlayable, track, this, spatialV2UpgradeTagSession == null ? null : spatialV2UpgradeTagSession);
            RecyclerView recyclerViewCe = Ce();
            if (recyclerViewCe != null) {
                recyclerViewCe.setLayoutManager(new LinearLayoutManager(recyclerViewCe.getContext(), 1, false));
                recyclerViewCe.setAdapter(this.f123250a);
            }
        }
    }

    private final void Qf() {
        View viewDe;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        boolean z11 = false;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39116).isSupported) {
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            if (iMergePanelParentController != null && iMergePanelParentController.getF123198o()) {
                z11 = true;
            }
            if (!z11 || (viewDe = De()) == null) {
                return;
            }
            viewDe.setBackground(null);
        }
    }

    private final void We() {
        final JoinQualityActivityContext joinQualityActivityContextVf;
        Disposable disposableSubscribe;
        Observable<BaseResponse> observableP;
        Observable observableIo2Main;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39137).isSupported) && (joinQualityActivityContextVf = Vf()) != null) {
            HostLogger hostLogger = f123247c0;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("joinAudioQualityActivity(), activityType=" + joinQualityActivityContextVf.getF123278a() + ", activityKey=" + joinQualityActivityContextVf.getF123279b() + ", trialQualities=" + joinQualityActivityContextVf.d());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("joinAudioQualityActivity(), activityType=" + joinQualityActivityContextVf.getF123278a() + ", activityKey=" + joinQualityActivityContextVf.getF123279b() + ", trialQualities=" + joinQualityActivityContextVf.d());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB == null || (observableP = iAudioTrailCenterB.p(joinQualityActivityContextVf.getF123278a(), joinQualityActivityContextVf.getF123279b())) == null || (observableIo2Main = RxExtKt.io2Main(observableP)) == null) {
                disposableSubscribe = null;
            } else {
                final Function1 function1 = new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.e5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityMergePanel.Xe(joinQualityActivityContextVf, this, (BaseResponse) obj);
                    }
                };
                Consumer consumer = new Consumer() { // from class: com.luna.biz.entitlement.buss.merge.frag.f5
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        PlayerQualityMergePanel.Ze(function1, obj);
                    }
                };
                final Function1 function2 = new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.g5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PlayerQualityMergePanel.af((Throwable) obj);
                    }
                };
                disposableSubscribe = observableIo2Main.subscribe(consumer, new Consumer() { // from class: com.luna.biz.entitlement.buss.merge.frag.h5
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        PlayerQualityMergePanel.bf(function2, obj);
                    }
                });
            }
            this.f123258i = disposableSubscribe;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Ze(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 39121).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Xe(final JoinQualityActivityContext joinQualityActivityContext, final PlayerQualityMergePanel playerQualityMergePanel, BaseResponse baseResponse) {
        Track track;
        IShadowPlayerController shadowPlayerController;
        IQueueItem currentQueueItem;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) joinQualityActivityContext, (Object) playerQualityMergePanel, (Object) baseResponse, (Object) null, changeQuickRedirect, true, 39070);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        LazyLogger.LogLevel mLogLevel = lazyLogger.getMLogLevel();
        LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
        if (mLogLevel.compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> joinAudioQualityActivity(), success");
            } else {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> joinAudioQualityActivity(), success"));
            }
        }
        if (baseResponse.isSuccess()) {
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            List<AudioQuality> listC = null;
            TrackPlayable trackPlayableAsTrackPlayable = (playingService == null || (shadowPlayerController = playingService.getShadowPlayerController()) == null || (currentQueueItem = shadowPlayerController.getF153768b()) == null) ? null : PlayableExtKt.asTrackPlayable(currentQueueItem);
            MixedAudioTrialPluginImpl mixedAudioTrialPluginImpl = MixedAudioTrialPluginImpl.f122467a;
            List<AudioQuality> listD = joinQualityActivityContext.d();
            if (trackPlayableAsTrackPlayable != null && (track = trackPlayableAsTrackPlayable.getTrack()) != null) {
                listC = QualityExtKt.c(track);
            }
            final AudioQuality audioQualityK2 = mixedAudioTrialPluginImpl.K2(listD, listC);
            String tag2 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("joinAudioQualityActivity(), success trialQualities = " + joinQualityActivityContext.d());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("joinAudioQualityActivity(), success trialQualities = " + joinQualityActivityContext.d());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb3.toString()));
                }
            }
            if (audioQualityK2 != null) {
                playerQualityMergePanel.ig(trackPlayableAsTrackPlayable, audioQualityK2, new Function0() { // from class: com.luna.biz.entitlement.buss.merge.frag.m5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PlayerQualityMergePanel.Ye(this.f123398a, audioQualityK2, joinQualityActivityContext);
                    }
                });
            } else {
                playerQualityMergePanel.Pf("join activity");
            }
        } else {
            String tag3 = hostLogger.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger.buildTag(tag3);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger.getHostName());
                    sb4.append("-> ");
                    sb4.append("joinAudioQualityActivity(), response error code = " + baseResponse.getStatusCode() + ", msg = " + baseResponse.getStatusMessage());
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger.getHostName());
                    sb5.append("-> ");
                    sb5.append("joinAudioQualityActivity(), response error code = " + baseResponse.getStatusCode() + ", msg = " + baseResponse.getStatusMessage());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag3, sb5.toString()));
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:22:0x0053  */
    public static final Unit Ye(PlayerQualityMergePanel playerQualityMergePanel, AudioQuality audioQuality, JoinQualityActivityContext joinQualityActivityContext) {
        int iE;
        MixedAudioTrial mixedAudioTrialF;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) audioQuality, (Object) joinQualityActivityContext, (Object) null, changeQuickRedirect, true, 39090);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        playerQualityMergePanel.Yf(audioQuality);
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        String qualityShortName = playingService != null ? playingService.getQualityShortName(audioQuality) : null;
        if (joinQualityActivityContext.getF123278a() == 3) {
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB == null || (mixedAudioTrialF = IAudioTrailCenter.DefaultImpls.f(iAudioTrailCenterB, null, 1, null)) == null) {
                iE = 0;
            } else {
                iE = mixedAudioTrialF.getF124548e();
            }
        } else {
            IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB2 != null) {
                iE = IAudioTrailCenter.DefaultImpls.e(iAudioTrailCenterB2, null, 1, null);
            } else {
                iE = 0;
            }
        }
        if (joinQualityActivityContext.getF123280c() != iE) {
            if (!(qualityShortName == null || qualityShortName.length() == 0)) {
                ToastUtil.showToast$default(ToastUtil.INSTANCE, ResourceExtKt.getString(R.string.__res_0x7f130398, qualityShortName), false, null, null, 14, null);
            } else {
                ToastUtil.showToast$default(ToastUtil.INSTANCE, ResourceExtKt.getString(R.string.__res_0x7f130399), false, null, null, 14, null);
            }
        }
        playerQualityMergePanel.Pf("join activity");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bf(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 39038).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit af(Throwable th2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) th2, (Object) null, changeQuickRedirect, true, 39091);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, th2, hostLogger.getHostName() + "-> joinAudioQualityActivity(), error"));
            } else if (th2 == null) {
                ALog.e(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> joinAudioQualityActivity(), error");
            } else {
                ALog.e(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> joinAudioQualityActivity(), error", th2);
            }
        }
        return Unit.INSTANCE;
    }

    private final JoinQualityActivityContext Vf() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38976);
            if (patchProxyResultProxy.isSupported) {
                return (JoinQualityActivityContext) patchProxyResultProxy.result;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        if (iAudioTrailCenterB == null) {
            HostLogger hostLogger = f123247c0;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> joinAudioQualityActivity(), cannot join because audio trial center is null");
                } else {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> joinAudioQualityActivity(), cannot join because audio trial center is null"));
                }
            }
            return null;
        }
        MixedAudioTrial mixedAudioTrialF = IAudioTrailCenter.DefaultImpls.f(iAudioTrailCenterB, null, 1, null);
        if ((mixedAudioTrialF != null ? mixedAudioTrialF.getF124545b() : null) == AudioActivityTrialStatus.IN_USE) {
            HostLogger hostLogger2 = f123247c0;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    ALog.i(lazyLogger2.buildTag(tag2), hostLogger2.getHostName() + "-> joinAudioQualityActivity(), skip because mixed activity is in use");
                } else {
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, hostLogger2.getHostName() + "-> joinAudioQualityActivity(), skip because mixed activity is in use"));
                }
            }
            return null;
        }
        if (IAudioTrailCenter.DefaultImpls.a(iAudioTrailCenterB, 3, null, 2, null)) {
            return new JoinQualityActivityContext(3, mixedAudioTrialF != null ? mixedAudioTrialF.getF124552i() : null, mixedAudioTrialF != null ? mixedAudioTrialF.getF124548e() : 0, mixedAudioTrialF != null ? mixedAudioTrialF.d() : null);
        }
        if (IAudioTrailCenter.DefaultImpls.a(iAudioTrailCenterB, 1, null, 2, null)) {
            AudioQualityTrial audioQualityTrialD = IAudioTrailCenter.DefaultImpls.d(iAudioTrailCenterB, null, 1, null);
            return new JoinQualityActivityContext(1, audioQualityTrialD.getF124536i(), IAudioTrailCenter.DefaultImpls.e(iAudioTrailCenterB, null, 1, null), audioQualityTrialD.a());
        }
        AudioQualityTrial audioQualityTrialD2 = IAudioTrailCenter.DefaultImpls.d(iAudioTrailCenterB, null, 1, null);
        HostLogger hostLogger3 = f123247c0;
        String tag3 = hostLogger3.getTag();
        LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
        if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger3.ensureLoggerInited()) {
                String strBuildTag = lazyLogger3.buildTag(tag3);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger3.getHostName());
                sb2.append("-> ");
                StringBuilder sb3 = new StringBuilder();
                sb3.append("joinAudioQualityActivity(), cannot join because no activity is available, mixedStatus=");
                sb3.append(mixedAudioTrialF != null ? mixedAudioTrialF.getF124545b() : null);
                sb3.append(", mixedKey=");
                sb3.append(mixedAudioTrialF != null ? mixedAudioTrialF.getF124552i() : null);
                sb3.append(", qualityStatus=");
                sb3.append(audioQualityTrialD2.getF124529b());
                sb3.append(", qualityKey=");
                sb3.append(audioQualityTrialD2.getF124536i());
                sb2.append(sb3.toString());
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLogger3.getHostName());
                sb4.append("-> ");
                StringBuilder sb5 = new StringBuilder();
                sb5.append("joinAudioQualityActivity(), cannot join because no activity is available, mixedStatus=");
                sb5.append(mixedAudioTrialF != null ? mixedAudioTrialF.getF124545b() : null);
                sb5.append(", mixedKey=");
                sb5.append(mixedAudioTrialF != null ? mixedAudioTrialF.getF124552i() : null);
                sb5.append(", qualityStatus=");
                sb5.append(audioQualityTrialD2.getF124529b());
                sb5.append(", qualityKey=");
                sb5.append(audioQualityTrialD2.getF124536i());
                sb4.append(sb5.toString());
                lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag3, sb4.toString()));
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J;\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/frag/PlayerQualityMergePanel$JoinQualityActivityContext;", "", "activityType", "", "activityKey", "", "beforeUsed", "trialQualities", "", "Lcom/luna/common/arch/playable/AudioQuality;", "<init>", "(ILjava/lang/String;ILjava/util/List;)V", "getActivityType", "()I", "getActivityKey", "()Ljava/lang/String;", "getBeforeUsed", "getTrialQualities", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", TTDownloadField.TT_HASHCODE, "toString", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class JoinQualityActivityContext {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static ChangeQuickRedirect f123277e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f123278a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private final String f123279b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f123280c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        private final List<AudioQuality> f123281d;

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect = f123277e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 38942);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof JoinQualityActivityContext)) {
                return false;
            }
            JoinQualityActivityContext joinQualityActivityContext = (JoinQualityActivityContext) other;
            return this.f123278a == joinQualityActivityContext.f123278a && Intrinsics.areEqual(this.f123279b, joinQualityActivityContext.f123279b) && this.f123280c == joinQualityActivityContext.f123280c && Intrinsics.areEqual(this.f123281d, joinQualityActivityContext.f123281d);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect = f123277e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38941);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            int i11 = this.f123278a * 31;
            String str = this.f123279b;
            int iHashCode = (((i11 + (str == null ? 0 : str.hashCode())) * 31) + this.f123280c) * 31;
            List<AudioQuality> list = this.f123281d;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect = f123277e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 38944);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "JoinQualityActivityContext(activityType=" + this.f123278a + ", activityKey=" + this.f123279b + ", beforeUsed=" + this.f123280c + ", trialQualities=" + this.f123281d + ')';
        }

        public JoinQualityActivityContext(int i11, @Nullable String str, int i12, @Nullable List<AudioQuality> list) {
            ChangeQuickRedirect changeQuickRedirect = f123277e;
            if (changeQuickRedirect == null || !PatchProxy.proxy(i11, (Object) str, i12, (Object) list, (Object) this, changeQuickRedirect, false, 38945).isSupported) {
                this.f123278a = i11;
                this.f123279b = str;
                this.f123280c = i12;
                this.f123281d = list;
            }
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getF123278a() {
            return this.f123278a;
        }

        @Nullable
        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getF123279b() {
            return this.f123279b;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getF123280c() {
            return this.f123280c;
        }

        @Nullable
        public final List<AudioQuality> d() {
            return this.f123281d;
        }
    }

    private final void Uf() {
        View viewDe;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39081).isSupported) {
            View viewDe2 = De();
            ViewGroup.LayoutParams layoutParams = viewDe2 != null ? viewDe2.getLayoutParams() : null;
            FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
            if (layoutParams2 != null) {
                layoutParams2.topMargin = 0;
            }
            if (layoutParams2 == null || (viewDe = De()) == null) {
                return;
            }
            viewDe.setLayoutParams(layoutParams2);
        }
    }

    private final void Pf(String str) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 39027).isSupported) {
            if (cg()) {
                HostLogger hostLogger = f123247c0;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (!lazyLogger.ensureLoggerInited()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLogger.getHostName());
                        sb2.append("-> ");
                        sb2.append("refreshQualityFreeStatus(), " + str + " skip quality free banner because artist guardian banner is showing");
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb2.toString()));
                        return;
                    }
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("refreshQualityFreeStatus(), " + str + " skip quality free banner because artist guardian banner is showing");
                    ALog.i(strBuildTag, sb3.toString());
                    return;
                }
                return;
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
            Long lValueOf = audioQualityTrialN != null ? Long.valueOf(audioQualityTrialN.getF124530c()) : null;
            HostLogger hostLogger2 = f123247c0;
            String tag2 = hostLogger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger2.buildTag(tag2);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("refreshQualityFreeStatus(), " + str + " freeLeftTime=" + lValueOf);
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger2.getHostName());
                    sb5.append("-> ");
                    sb5.append("refreshQualityFreeStatus(), " + str + " freeLeftTime=" + lValueOf);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
                }
            }
            if (lValueOf == null || lValueOf.longValue() <= 0) {
                return;
            }
            if (IncentiveQEBannerHelper.f123227a.o(this.f123259j)) {
                kg();
            }
            Cg(lValueOf.longValue(), audioQualityTrialN.a());
        }
    }

    private final void nf() {
        Observable<Long> observableEmpty;
        Observable<Long> observableEmpty2;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        boolean z11 = false;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39087).isSupported) {
            IMemberShipCenter iMemberShipCenterI = IEntitlementServiceKt.i();
            if (iMemberShipCenterI != null && iMemberShipCenterI.j()) {
                z11 = true;
            }
            if (z11) {
                HostLogger hostLogger = f123247c0;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (!lazyLogger.ensureLoggerInited()) {
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> observeQualityLimitFreeCountDown(), skip because user is SVIP"));
                        return;
                    }
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> observeQualityLimitFreeCountDown(), skip because user is SVIP");
                    return;
                }
                return;
            }
            Disposable disposable = this.f123255f;
            if (disposable != null) {
                disposable.dispose();
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB == null || (observableEmpty = iAudioTrailCenterB.j(1)) == null) {
                observableEmpty = Observable.empty();
            }
            IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB2 == null || (observableEmpty2 = iAudioTrailCenterB2.j(3)) == null) {
                observableEmpty2 = Observable.empty();
            }
            Observable observableMainThread = RxExtKt.mainThread(Observable.merge(observableEmpty, observableEmpty2));
            final Function1 function1 = new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.p3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.of(this.f123419a, (Long) obj);
                }
            };
            Consumer consumer = new Consumer() { // from class: com.luna.biz.entitlement.buss.merge.frag.r3
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    PlayerQualityMergePanel.pf(function1, obj);
                }
            };
            final Function1 function2 = new Function1() { // from class: com.luna.biz.entitlement.buss.merge.frag.s3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PlayerQualityMergePanel.qf((Throwable) obj);
                }
            };
            this.f123255f = observableMainThread.subscribe(consumer, new Consumer() { // from class: com.luna.biz.entitlement.buss.merge.frag.t3
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    PlayerQualityMergePanel.rf(function2, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pf(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 39067).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit of(PlayerQualityMergePanel playerQualityMergePanel, Long l11) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) playerQualityMergePanel, (Object) l11, (Object) null, changeQuickRedirect, true, 39071);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("observeQualityLimitFreeCountDown(), quality free shared countDown=" + l11);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("observeQualityLimitFreeCountDown(), quality free shared countDown=" + l11);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (l11.longValue() > 0) {
            playerQualityMergePanel.Pf("shared countdown");
        } else {
            playerQualityMergePanel.T = null;
            View viewOe = playerQualityMergePanel.oe();
            if (viewOe != null) {
                ViewExtKt.gone(viewOe);
            }
            playerQualityMergePanel.refreshData();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rf(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 39011).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit qf(Throwable th2) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) th2, (Object) null, changeQuickRedirect, true, 38984);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = f123247c0;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, th2, hostLogger.getHostName() + "-> observeQualityLimitFreeCountDown(), error"));
            } else if (th2 == null) {
                ALog.e(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> observeQualityLimitFreeCountDown(), error");
            } else {
                ALog.e(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> observeQualityLimitFreeCountDown(), error", th2);
            }
        }
        return Unit.INSTANCE;
    }

    private final void Cg(long j11, List<AudioQuality> list) {
        IPlayingService playingService;
        PlaySessionState playSessionSate;
        Quality f185890b;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(j11, (Object) list, (Object) this, changeQuickRedirect, false, 39054).isSupported) && j11 > 0) {
            View viewOe = oe();
            if (viewOe != null) {
                viewOe.setVisibility(0);
            }
            hg();
            IPlayable iPlayable = this.f123253d;
            String qualityShortName = null;
            AudioQuality audioQualityH = (iPlayable == null || (playSessionSate = iPlayable.getPlaySessionSate()) == null || (f185890b = playSessionSate.getF185890b()) == null) ? null : QualityExtKt.h(f185890b);
            if (!BooleanExtKt.isTrue(list != null ? Boolean.valueOf(CollectionsKt___CollectionsKt.contains(list, audioQualityH)) : null)) {
                audioQualityH = Eg(list, iPlayable);
            }
            if (audioQualityH != null && (playingService = IPlayingServiceKt.getPlayingService()) != null) {
                qualityShortName = playingService.getQualityShortName(audioQualityH);
            }
            if (qualityShortName == null || qualityShortName.length() == 0) {
                TextView textViewNe = ne();
                if (textViewNe != null) {
                    textViewNe.setText(ResourceExtKt.getString(R.string.__res_0x7f130397));
                }
            } else {
                TextView textViewNe2 = ne();
                if (textViewNe2 != null) {
                    textViewNe2.setText(ResourceExtKt.getString(R.string.__res_0x7f130396, qualityShortName));
                }
            }
            TextView textViewMe = me();
            if (textViewMe != null) {
                textViewMe.setText(DateUtilKt.l(j11));
            }
            this.T = audioQualityH;
            Sf(false);
        }
    }

    private final void Id() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39129).isSupported) {
            BuildersKt__Builders_commonKt.e(LifecycleOwnerKt.getLifecycleScope(getViewLifecycleOwner()), null, null, new PlayerQualityMergePanel$autoSetQualityByBenefitKey$1(this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Xf(String str, String str2) {
        FromAction fromAction;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 39046).isSupported) {
            IEntitlementPanelScene iEntitlementPanelSceneH = h();
            if (Intrinsics.areEqual((iEntitlementPanelSceneH == null || (fromAction = iEntitlementPanelSceneH.fromAction()) == null) ? null : fromAction.getValue(), EntitlementPanelQualityScene.SwitcherSpatial.getValue())) {
                String strA = MergePanelExtKt.a();
                HostLogger hostLogger = f123247c0;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLogger.getHostName());
                        sb2.append("-> ");
                        sb2.append("saveSwitcherBenefitRecord(), benefitKey = " + str + ", switcherKey = " + strA + ", preBenefitKey = " + str2);
                        ALog.i(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(hostLogger.getHostName());
                        sb3.append("-> ");
                        sb3.append("saveSwitcherBenefitRecord(), benefitKey = " + str + ", switcherKey = " + strA + ", preBenefitKey = " + str2);
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                    }
                }
                SwitcherBenefitRecordKt.f(GearStrategyConsts.EV_QUALITY, str, strA, str2);
            }
        }
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController
    @Nullable
    public IEntitlementPanelScene h() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39127);
            if (patchProxyResultProxy.isSupported) {
                return (IEntitlementPanelScene) patchProxyResultProxy.result;
            }
        }
        IMergePanelParentController iMergePanelParentController = this.f123254e;
        if (iMergePanelParentController != null) {
            return iMergePanelParentController.getF123190g();
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController
    @NotNull
    public String getEnterMethod() {
        String enterMethod;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39096);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        IMergePanelParentController iMergePanelParentController = this.f123254e;
        return (iMergePanelParentController == null || (enterMethod = iMergePanelParentController.getF123204u()) == null) ? "" : enterMethod;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController
    @Nullable
    public BaseFragment getHostFragment() {
        BaseFragment baseFragmentU5;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39061);
            if (patchProxyResultProxy.isSupported) {
                return (BaseFragment) patchProxyResultProxy.result;
            }
        }
        IMergePanelParentController iMergePanelParentController = this.f123254e;
        if (iMergePanelParentController != null && (baseFragmentU5 = iMergePanelParentController.getF123188e()) != null) {
            return baseFragmentU5;
        }
        androidx.navigation.BaseFragment topNavFragment = FragmentMonitor.INSTANCE.getTopNavFragment();
        if (topNavFragment instanceof BaseFragment) {
            return (BaseFragment) topNavFragment;
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController
    public boolean k() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 39141);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IMergePanelParentController iMergePanelParentController = this.f123254e;
        return iMergePanelParentController != null && iMergePanelParentController.getF123198o();
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController
    public void Ra(@NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39136).isSupported) {
            Yf(audioQuality);
        }
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController
    public void F() {
        IMergePanelParentController iMergePanelParentController;
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 38980).isSupported) && (iMergePanelParentController = this.f123254e) != null) {
            iMergePanelParentController.d0();
        }
    }

    @Override // com.luna.biz.entitlement.buss.merge.abs.IPlayerQualityPanelController
    public void W3(@NotNull BaseFragment baseFragment, @Nullable IEntitlementPanelScene iEntitlementPanelScene) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseFragment, (Object) iEntitlementPanelScene, (Object) this, changeQuickRedirect, false, 39086).isSupported) {
            EntitlementMergePanel.Companion companion = EntitlementMergePanel.f123187z;
            IEntitlementPanelScene iEntitlementPanelSceneH = h();
            if (iEntitlementPanelSceneH == null) {
                iEntitlementPanelSceneH = EntitlementPanelQualityScene.UnKnown;
            }
            IEntitlementPanelScene iEntitlementPanelScene2 = iEntitlementPanelSceneH;
            EntitlementPanelPanelType entitlementPanelPanelType = EntitlementPanelPanelType.Quality;
            IMergePanelParentController iMergePanelParentController = this.f123254e;
            IPlayable iPlayableR9 = iMergePanelParentController != null ? iMergePanelParentController.getF123195l() : null;
            IMergePanelParentController iMergePanelParentController2 = this.f123254e;
            String strV9 = iMergePanelParentController2 != null ? iMergePanelParentController2.getF123196m() : null;
            IMergePanelParentController iMergePanelParentController3 = this.f123254e;
            EntitlementPanelOpenParams entitlementPanelOpenParamsA9 = iMergePanelParentController3 != null ? iMergePanelParentController3.getF123197n() : null;
            IMergePanelParentController iMergePanelParentController4 = this.f123254e;
            boolean z11 = false;
            if (iMergePanelParentController4 != null && iMergePanelParentController4.getF123198o()) {
                z11 = true;
            }
            IMergePanelParentController iMergePanelParentController5 = this.f123254e;
            companion.b(baseFragment, iEntitlementPanelScene2, entitlementPanelPanelType, iPlayableR9, strV9, entitlementPanelOpenParamsA9, z11, iMergePanelParentController5 != null ? iMergePanelParentController5.e6() : null);
        }
    }

    @Override // com.luna.common.arch.page.fragment.BaseFragment, androidx.navigation.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39119).isSupported) {
            SpatialV2UpgradeTagSession spatialV2UpgradeTagSession = this.f123251b;
            if (spatialV2UpgradeTagSession == null) {
                spatialV2UpgradeTagSession = null;
            }
            spatialV2UpgradeTagSession.c();
            super.onDestroyView();
            OutputDeviceManager.INSTANCE.removeOutputDeviceStatusListener(this.Y);
            Disposable disposable = this.f123255f;
            if (disposable != null) {
                disposable.dispose();
            }
            hg();
            IEntitlementService iEntitlementServiceA = IEntitlementServiceKt.a();
            if (iEntitlementServiceA != null) {
                iEntitlementServiceA.D(this.X);
            }
        }
    }

    private final AudioQuality Eg(List<AudioQuality> list, IPlayable iPlayable) {
        ChangeQuickRedirect changeQuickRedirect = f123248d0;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) list, (Object) iPlayable, (Object) this, changeQuickRedirect, false, 39007);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        Object next = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int value = QualityExtKt.j((AudioQuality) next, false).getValue();
                do {
                    Object next2 = it.next();
                    int value2 = QualityExtKt.j((AudioQuality) next2, false).getValue();
                    if (value < value2) {
                        next = next2;
                        value = value2;
                    }
                } while (it.hasNext());
            }
        }
        return (AudioQuality) next;
    }
}
