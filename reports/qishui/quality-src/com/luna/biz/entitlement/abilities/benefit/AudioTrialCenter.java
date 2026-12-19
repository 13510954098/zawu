package com.luna.biz.entitlement.abilities.benefit;

import android.os.Bundle;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.android.livesdkapi.vr.LiveVrEffectInfo;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.luna.biz.entitlement.AbsCommerceInfoListener;
import com.luna.biz.entitlement.EffectTrailPluginImpl;
import com.luna.biz.entitlement.MixedAudioTrialPluginImpl;
import com.luna.biz.entitlement.QualityTrailPluginImpl;
import com.luna.biz.entitlement.buss.config.UserLastSetAudioEffectKeyConfig;
import com.luna.biz.entitlement.buss.effect.anim.AudioEffectAndQualityAnimDialogFragment;
import com.luna.biz.entitlement.buss.effect.anim.AudioEffectAnimationConfig;
import com.luna.biz.entitlement.buss.effect.anim.AudioEffectAnimationDelegate;
import com.luna.biz.entitlement.buss.merge.ext.QualitySelectAnimExt;
import com.luna.biz.entitlement.callback.AudioQualitySelectAnimCallback;
import com.luna.biz.entitlement.callback.IAudioPromptCallback;
import com.luna.biz.entitlement.core.commerceinfo.core.CommerceInfoManager;
import com.luna.biz.entitlement.core.commerceinfo.entity.AudioEffect;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitActivityConfig;
import com.luna.biz.entitlement.core.commerceinfo.entity.BenefitQuality;
import com.luna.biz.entitlement.core.commerceinfo.entity.CommerceInfoBenefitEntity;
import com.luna.biz.entitlement.core.commerceinfo.entity.QualityEffectActivityV2;
import com.luna.biz.entitlement.core.commerceinfo.include.CommerceInfoBenefitBaseInclude;
import com.luna.biz.entitlement.entity.BenefitActivityScene;
import com.luna.biz.entitlement.entity.SwitcherConfig;
import com.luna.biz.entitlement.scene.CommerceInfoUpdateScene;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelQualityScene;
import com.luna.biz.entitlement.spi.AudioActivityTrial;
import com.luna.biz.entitlement.spi.AudioActivityTrialStatus;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioActivityListener;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.MixedAudioTrial;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.common.arch.ab.popup.PopupPerformanceOptConfig;
import com.luna.common.arch.net.BaseResponse;
import com.luna.common.arch.net.ServerTimeSynchronizer;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.thread.BachExecutors;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.arch.util.countdown.AdvancedCountdownTimer;
import com.luna.common.config.Config;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.logger.exception.EnsureNotReachHereKt;
import com.luna.common.player.effect.EffectConfigData;
import com.luna.common.service.base.api.ServiceWrapper;
import com.luna.common.tea.ContentType;
import com.luna.common.tea.FromAction;
import com.luna.common.util.DateUtilKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.music.R;
import com.ss.android.agilelogger.ALog;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.ObservableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001oB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0014\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0013\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0014\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0085\u0001\u0010\u001c\u001a\u0002H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00102b\u0010 \u001a^\u0012\u0013\u0012\u00110\"¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(%\u0012\u0013\u0012\u00110&¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b('\u0012\u0013\u0012\u00110&¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b((\u0012\u0015\u0012\u0013\u0018\u00010\u0010¢\u0006\f\b#\u0012\b\b$\u0012\u0004\b\b(\u001f\u0012\u0004\u0012\u0002H\u001d0!H\u0002¢\u0006\u0002\u0010)J\u0010\u0010*\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0016\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u0010/\u001a\n\u0012\u0004\u0012\u000200\u0018\u00010-2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0018\u00101\u001a\u0002022\u0006\u00103\u001a\u00020+2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J8\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020.2\u0006\u0010\u0011\u001a\u0002092\u0006\u0010:\u001a\u0002022\u000e\u0010;\u001a\n\u0012\u0004\u0012\u000205\u0018\u00010<H\u0016JF\u0010=\u001a\u0002052\u0006\u0010>\u001a\u0002022\b\u00106\u001a\u0004\u0018\u0001072\b\u0010?\u001a\u0004\u0018\u0001002\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u0001002\u0006\u0010C\u001a\u00020D2\u0006\u0010:\u001a\u000202H\u0016J(\u0010E\u001a\u0004\u0018\u0001002\b\u0010?\u001a\u0004\u0018\u0001002\b\u0010F\u001a\u0004\u0018\u0001002\b\b\u0002\u0010:\u001a\u000202H\u0002J \u0010G\u001a\b\u0012\u0004\u0012\u00020I0H2\u0006\u00103\u001a\u00020+2\b\u0010J\u001a\u0004\u0018\u000100H\u0016J\u0016\u0010K\u001a\b\u0012\u0004\u0012\u0002050H2\u0006\u00103\u001a\u00020+H\u0002J\u0010\u0010L\u001a\u0002052\u0006\u0010M\u001a\u00020\bH\u0016J\u0010\u0010N\u001a\u0002052\u0006\u0010M\u001a\u00020\bH\u0016J\u0018\u0010O\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010H2\u0006\u00103\u001a\u00020+H\u0016J\u0018\u0010P\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u00010H2\u0006\u00103\u001a\u00020+H\u0016J\u000e\u0010R\u001a\b\u0012\u0002\b\u0003\u0018\u00010SH\u0016J\b\u0010T\u001a\u00020.H\u0016J\n\u0010U\u001a\u0004\u0018\u00010.H\u0016J\n\u0010V\u001a\u0004\u0018\u000100H\u0016J#\u0010W\u001a\u0004\u0018\u00010X2\b\u0010Y\u001a\u0004\u0018\u0001002\b\u0010Z\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0002\u0010[J\n\u0010\\\u001a\u0004\u0018\u00010\u0019H\u0016J\n\u0010]\u001a\u0004\u0018\u00010\u0017H\u0016Jc\u0010^\u001a\u0004\u0018\u0001H\u001d\"\b\b\u0000\u0010\u001d*\u00020\u001e2\u0018\u0010_\u001a\u0014\u0012\u0004\u0012\u000200\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100-0`2\u0006\u0010a\u001a\u0002002\u0012\u0010b\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u0002H\u001d0c2\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u0002H\u001d\u0012\u0004\u0012\u0002020cH\u0002¢\u0006\u0002\u0010eJ\n\u0010f\u001a\u0004\u0018\u00010\u001bH\u0016J\u0010\u0010g\u001a\u0002052\u0006\u00108\u001a\u00020.H\u0016J\u0017\u0010h\u001a\u0004\u0018\u0001022\u0006\u00108\u001a\u00020.H\u0016¢\u0006\u0002\u0010iJ\b\u0010j\u001a\u000205H\u0016J\u0012\u0010k\u001a\u00020\u00192\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0012\u0010l\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0010\u0010m\u001a\u00020\u001b2\u0006\u0010n\u001a\u00020\u0015H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006p"}, d2 = {"Lcom/luna/biz/entitlement/abilities/benefit/AudioTrialCenter;", "Lcom/luna/biz/entitlement/spi/IAudioTrailCenter;", "repo", "Lcom/luna/biz/entitlement/abilities/benefit/BenefitCenterRepo;", "<init>", "(Lcom/luna/biz/entitlement/abilities/benefit/BenefitCenterRepo;)V", "qualityActivityListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/luna/biz/entitlement/spi/IAudioActivityListener;", "mLogger", "Lcom/luna/common/logger/HostLogger;", "getMLogger", "()Lcom/luna/common/logger/HostLogger;", "mLogger$delegate", "Lkotlin/Lazy;", "qualityActivity", "Lcom/luna/biz/entitlement/core/commerceinfo/entity/QualityEffectActivityV2;", "scene", "Lcom/luna/biz/entitlement/entity/BenefitActivityScene;", "effectActivity", "mixedActivity", "Lcom/luna/biz/entitlement/abilities/benefit/AudioTrialCenter$MixedActivityData;", "getAudioEffectTrialBean", "Lcom/luna/biz/entitlement/spi/AudioEffectTrial;", "getAudioQualityTrialBean", "Lcom/luna/biz/entitlement/spi/AudioQualityTrial;", "getMixedAudioTrialBean", "Lcom/luna/biz/entitlement/spi/MixedAudioTrial;", "checkAudioQualityTrialInner", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/luna/biz/entitlement/spi/AudioActivityTrial;", TTDownloadField.TT_ACTIVITY, "func", "Lkotlin/Function4;", "Lcom/luna/biz/entitlement/spi/AudioActivityTrialStatus;", "Lkotlin/ParameterName;", "name", "status", "", "leftTime", "expireTime", "(Lcom/luna/biz/entitlement/core/commerceinfo/entity/QualityEffectActivityV2;Lkotlin/jvm/functions/Function4;)Lcom/luna/biz/entitlement/spi/AudioActivityTrial;", "getJsonAudioQualityJoinTimes", "", "getAudioQualityActivityList", "", "Lcom/luna/common/arch/playable/AudioQuality;", "getAudioEffectActivityList", "", "canJoinAudioActivity", "", "type", "openQualityChangeAnim", "", "hostFragment", "Lcom/luna/common/arch/page/fragment/BaseFragment;", "audioQuality", "Lcom/luna/biz/entitlement/scene/panel/EntitlementPanelQualityScene;", "forceShow", "endAction", "Lkotlin/Function0;", "openEffectChangeAnim", "set", "effectKey", "fromAction", "Lcom/luna/common/tea/FromAction;", "setEffectSuccessToastMsg", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/luna/biz/entitlement/callback/IAudioPromptCallback;", "getAnimationJsonStr", "displayName", "joinAudioActivity", "Lio/reactivex/Observable;", "Lcom/luna/common/arch/net/BaseResponse;", "activityKey", "refreshCommerceInfoAfterJoinActivity", "removeIAudioActivityListener", "listener", "addIAudioActivityListener", "getActivityCountDownObservable", "getActivityCountDownStateObservable", "Lcom/luna/common/arch/util/countdown/AdvancedCountdownTimer$TimerState;", "getQualityPlayPlugin", "Lcom/luna/common/service/base/api/ServiceWrapper;", "getMusicQualityType", "getQualityBeforeTrial", "getEffectBeforeTrial", "findSwitcherConfig", "Lcom/luna/biz/entitlement/entity/SwitcherConfig;", "preferenceName", "sceneModeId", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/luna/biz/entitlement/entity/SwitcherConfig;", "getCurrentActiveQualityTrial", "getCurrentActiveEffectTrial", "findCurrentAudioTrial", "activityMap", "", "ordinaryBenefitType", "converter", "Lkotlin/Function1;", "isInUse", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lcom/luna/biz/entitlement/spi/AudioActivityTrial;", "getCurrentMixedAudioTrial", "clearQualityPlayRecord", "getQualityPlayRecord", "(Lcom/luna/common/arch/playable/AudioQuality;)Ljava/lang/Boolean;", "clearIntelligentEffectPlayRecord", "getAudioQualityTrialBeanInner", "getAudioEffectTrialBeanInner", "getMixedAudioTrialBeanInner", LiveVrEffectInfo.STREAM_FORMAT_LITE_MODE_6DOF_OFF_MIXED, "MixedActivityData", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAudioTrialCenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioTrialCenter.kt\ncom/luna/biz/entitlement/abilities/benefit/AudioTrialCenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 5 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 6 CompositePlayerListener.kt\ncom/luna/common/player/CompositePlayerListenerKt\n*L\n1#1,651:1\n1#2:652\n1#2:663\n1#2:699\n1#2:812\n1#2:831\n1#2:880\n1#2:893\n1617#3,9:653\n1869#3:662\n1870#3:664\n1626#3:665\n774#3:666\n865#3,2:667\n1617#3,9:689\n1869#3:698\n1870#3:700\n1626#3:701\n295#3,2:742\n295#3,2:754\n774#3:788\n865#3,2:789\n1563#3:791\n1634#3,3:792\n295#3,2:795\n295#3,2:797\n295#3,2:799\n1617#3,9:802\n1869#3:811\n1870#3:813\n1626#3:814\n1193#3,2:815\n1267#3,4:817\n1617#3,9:821\n1869#3:830\n1870#3:832\n1626#3:833\n1617#3,9:870\n1869#3:879\n1870#3:881\n1626#3:882\n1617#3,9:883\n1869#3:892\n1870#3:894\n1626#3:895\n1193#3,2:896\n1267#3,4:898\n1285#3,2:902\n1299#3,4:904\n49#4:669\n50#4:688\n29#4:702\n30#4:711\n29#4:712\n30#4:721\n49#4:722\n50#4:741\n29#4:744\n30#4:753\n29#4:756\n30#4:765\n29#4:766\n30#4:775\n20#4:776\n29#4:777\n30#4:786\n20#4:787\n20#4:801\n29#4:834\n30#4:843\n29#4:852\n30#4:861\n247#5:670\n232#5,17:671\n181#5,8:703\n181#5,8:713\n247#5:723\n232#5,17:724\n181#5,8:745\n181#5,8:757\n181#5,8:767\n181#5,8:778\n181#5,8:835\n181#5,8:853\n311#6,8:844\n311#6,8:862\n*S KotlinDebug\n*F\n+ 1 AudioTrialCenter.kt\ncom/luna/biz/entitlement/abilities/benefit/AudioTrialCenter\n*L\n89#1:663\n224#1:699\n110#1:812\n140#1:831\n580#1:880\n601#1:893\n89#1:653,9\n89#1:662\n89#1:664\n89#1:665\n90#1:666\n90#1:667,2\n224#1:689,9\n224#1:698\n224#1:700\n224#1:701\n465#1:742,2\n471#1:754,2\n517#1:788\n517#1:789,2\n521#1:791\n521#1:792,3\n525#1:795,2\n526#1:797,2\n527#1:799,2\n110#1:802,9\n110#1:811\n110#1:813\n110#1:814\n117#1:815,2\n117#1:817,4\n140#1:821,9\n140#1:830\n140#1:832\n140#1:833\n580#1:870,9\n580#1:879\n580#1:881\n580#1:882\n601#1:883,9\n601#1:892\n601#1:894\n601#1:895\n608#1:896,2\n608#1:898,4\n627#1:902,2\n627#1:904,4\n92#1:669\n92#1:688\n244#1:702\n244#1:711\n344#1:712\n344#1:721\n460#1:722\n460#1:741\n466#1:744\n466#1:753\n472#1:756\n472#1:765\n481#1:766\n481#1:775\n490#1:776\n496#1:777\n496#1:786\n505#1:787\n552#1:801\n356#1:834\n356#1:843\n363#1:852\n363#1:861\n92#1:670\n92#1:671,17\n244#1:703,8\n344#1:713,8\n460#1:723\n460#1:724,17\n466#1:745,8\n472#1:757,8\n481#1:767,8\n496#1:778,8\n356#1:835,8\n363#1:853,8\n357#1:844,8\n364#1:862,8\n*E\n"})
public final class AudioTrialCenter implements IAudioTrailCenter {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static ChangeQuickRedirect f122532d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final BenefitCenterRepo f122533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final CopyOnWriteArrayList<IAudioActivityListener> f122534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    private final Lazy f122535c;

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseResponse c0(BaseResponse baseResponse, Unit unit) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null) {
            return baseResponse;
        }
        PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) baseResponse, (Object) unit, (Object) null, changeQuickRedirect, true, 36953);
        return patchProxyResultProxy.isSupported ? (BaseResponse) patchProxyResultProxy.result : baseResponse;
    }

    public AudioTrialCenter(@NotNull BenefitCenterRepo benefitCenterRepo) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) benefitCenterRepo, (Object) this, changeQuickRedirect, false, 36945).isSupported) {
            this.f122533a = benefitCenterRepo;
            this.f122534b = new CopyOnWriteArrayList<>();
            this.f122535c = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: com.luna.biz.entitlement.abilities.benefit.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AudioTrialCenter.i0();
                }
            });
        }
    }

    private final HostLogger Y() {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36968);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return (HostLogger) this.f122535c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HostLogger i0() {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect, true, 36958);
            if (patchProxyResultProxy.isSupported) {
                return (HostLogger) patchProxyResultProxy.result;
            }
        }
        return new HostLogger("audio_trial", "BenefitCenterImpl");
    }

    private final QualityEffectActivityV2 m0(BenefitActivityScene benefitActivityScene) {
        List<QualityEffectActivityV2> list;
        BenefitQuality quality;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36929);
            if (patchProxyResultProxy.isSupported) {
                return (QualityEffectActivityV2) patchProxyResultProxy.result;
            }
        }
        CommerceInfoBenefitBaseInclude commerceInfoBenefitBaseInclude = CommerceInfoBenefitBaseInclude.f124088i;
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = commerceInfoBenefitBaseInclude.n();
        Object obj = null;
        BenefitActivityConfig activityConfig = commerceInfoBenefitEntityN != null ? commerceInfoBenefitEntityN.getActivityConfig() : null;
        if (activityConfig == null) {
            CommerceInfoBenefitEntity commerceInfoBenefitEntityN2 = commerceInfoBenefitBaseInclude.n();
            if (commerceInfoBenefitEntityN2 == null || (quality = commerceInfoBenefitEntityN2.getQuality()) == null) {
                return null;
            }
            return quality.getActivity();
        }
        Map<String, List<QualityEffectActivityV2>> activities = activityConfig.getActivities();
        if (activities == null || (list = activities.get(benefitActivityScene.getValue())) == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((QualityEffectActivityV2) obj2).getF124084h(), GearStrategyConsts.EV_QUALITY)) {
                obj = obj2;
                break;
            }
        }
        return (QualityEffectActivityV2) obj;
    }

    private final QualityEffectActivityV2 N(BenefitActivityScene benefitActivityScene) {
        List<QualityEffectActivityV2> list;
        AudioEffect audioEffect;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36960);
            if (patchProxyResultProxy.isSupported) {
                return (QualityEffectActivityV2) patchProxyResultProxy.result;
            }
        }
        CommerceInfoBenefitBaseInclude commerceInfoBenefitBaseInclude = CommerceInfoBenefitBaseInclude.f124088i;
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = commerceInfoBenefitBaseInclude.n();
        Object obj = null;
        BenefitActivityConfig activityConfig = commerceInfoBenefitEntityN != null ? commerceInfoBenefitEntityN.getActivityConfig() : null;
        if (activityConfig == null) {
            CommerceInfoBenefitEntity commerceInfoBenefitEntityN2 = commerceInfoBenefitBaseInclude.n();
            if (commerceInfoBenefitEntityN2 == null || (audioEffect = commerceInfoBenefitEntityN2.getAudioEffect()) == null) {
                return null;
            }
            return audioEffect.getActivityV2();
        }
        Map<String, List<QualityEffectActivityV2>> activities = activityConfig.getActivities();
        if (activities == null || (list = activities.get(benefitActivityScene.getValue())) == null) {
            return null;
        }
        for (Object obj2 : list) {
            if (Intrinsics.areEqual(((QualityEffectActivityV2) obj2).getF124084h(), "audio_effect")) {
                obj = obj2;
                break;
            }
        }
        return (QualityEffectActivityV2) obj;
    }

    static /* synthetic */ MixedActivityData k0(AudioTrialCenter audioTrialCenter, BenefitActivityScene benefitActivityScene, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            benefitActivityScene = BenefitActivityScene.GLOBAL;
        }
        return audioTrialCenter.j0(benefitActivityScene);
    }

    private final MixedActivityData j0(BenefitActivityScene benefitActivityScene) {
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN;
        BenefitActivityConfig activityConfig;
        Map<String, List<QualityEffectActivityV2>> activities;
        List<QualityEffectActivityV2> list;
        Object next;
        List listEmptyList;
        List listEmptyList2;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36973);
            if (patchProxyResultProxy.isSupported) {
                return (MixedActivityData) patchProxyResultProxy.result;
            }
        }
        if (benefitActivityScene == BenefitActivityScene.GLOBAL && (commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n()) != null && (activityConfig = commerceInfoBenefitEntityN.getActivityConfig()) != null && (activities = activityConfig.getActivities()) != null && (list = activities.get(benefitActivityScene.getValue())) != null) {
            Iterator<T> it = list.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.areEqual(((QualityEffectActivityV2) next).getF124084h(), "quality_audio_effect"));
            QualityEffectActivityV2 qualityEffectActivityV2 = (QualityEffectActivityV2) next;
            if (qualityEffectActivityV2 != null) {
                String f124077a = qualityEffectActivityV2.getF124077a();
                List<String> listG = qualityEffectActivityV2.g();
                if (listG != null) {
                    listEmptyList = new ArrayList();
                    Iterator<T> it2 = listG.iterator();
                    while (it2.hasNext()) {
                        AudioQuality audioQualityH = AudioQuality.INSTANCE.h((String) it2.next());
                        if (audioQualityH != null) {
                            listEmptyList.add(audioQualityH);
                        }
                    }
                } else {
                    listEmptyList = null;
                }
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                List<String> listA = qualityEffectActivityV2.a();
                if (listA != null) {
                    listEmptyList2 = new ArrayList();
                    for (Object obj : listA) {
                        if (!StringsKt__StringsKt.isBlank((String) obj)) {
                            listEmptyList2.add(obj);
                        }
                    }
                } else {
                    listEmptyList2 = null;
                }
                if (listEmptyList2 == null) {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                if (!(f124077a == null || StringsKt__StringsKt.isBlank(f124077a)) && !listEmptyList.isEmpty() && !listEmptyList2.isEmpty()) {
                    return new MixedActivityData(qualityEffectActivityV2, f124077a, listEmptyList, listEmptyList2);
                }
                HostLogger hostLoggerY = Y();
                String tag = hostLoggerY.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLoggerY.getHostName());
                        sb2.append("-> ");
                        sb2.append("mixedActivity(), invalid mixed audio activity key=" + f124077a + ", qualityKeys=" + qualityEffectActivityV2.g() + ", audioEffectKeys=" + qualityEffectActivityV2.a());
                        ALog.e(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(hostLoggerY.getHostName());
                        sb3.append("-> ");
                        sb3.append("mixedActivity(), invalid mixed audio activity key=" + f124077a + ", qualityKeys=" + qualityEffectActivityV2.g() + ", audioEffectKeys=" + qualityEffectActivityV2.a());
                        lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb3.toString()));
                    }
                }
            }
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @NotNull
    public AudioEffectTrial g(@NotNull BenefitActivityScene benefitActivityScene) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36962);
            if (patchProxyResultProxy.isSupported) {
                return (AudioEffectTrial) patchProxyResultProxy.result;
            }
        }
        return (AudioEffectTrial) M(N(benefitActivityScene), new Function4() { // from class: com.luna.biz.entitlement.abilities.benefit.a
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return AudioTrialCenter.Q((AudioActivityTrialStatus) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue(), (QualityEffectActivityV2) obj4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioEffectTrial Q(AudioActivityTrialStatus audioActivityTrialStatus, long j11, long j12, QualityEffectActivityV2 qualityEffectActivityV2) {
        LinkedHashMap linkedHashMap;
        List<String> listA;
        Integer f124078b;
        Integer f124079c;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioActivityTrialStatus, j11, j12, (Object) qualityEffectActivityV2, (Object) null, changeQuickRedirect, true, 36971);
            if (patchProxyResultProxy.isSupported) {
                return (AudioEffectTrial) patchProxyResultProxy.result;
            }
        }
        int iIntValue = (qualityEffectActivityV2 == null || (f124079c = qualityEffectActivityV2.getF124079c()) == null) ? 0 : f124079c.intValue();
        int iIntValue2 = (qualityEffectActivityV2 == null || (f124078b = qualityEffectActivityV2.getF124078b()) == null) ? 0 : f124078b.intValue();
        if (qualityEffectActivityV2 == null || (listA = qualityEffectActivityV2.a()) == null) {
            linkedHashMap = null;
        } else {
            ArrayList<Pair> arrayList = new ArrayList();
            for (String str : listA) {
                String strK = CommerceInfoBenefitBaseInclude.f124088i.K(str);
                Pair pair = strK == null || strK.length() == 0 ? null : TuplesKt.to(str, strK);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Pair pair2 : arrayList) {
                Pair pair3 = TuplesKt.to(pair2.getFirst(), pair2.getSecond());
                linkedHashMap2.put(pair3.getFirst(), pair3.getSecond());
            }
            linkedHashMap = linkedHashMap2;
        }
        return new AudioEffectTrial(audioActivityTrialStatus, j11, j12, iIntValue, iIntValue2, linkedHashMap, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124077a() : null, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124087k() : null, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124084h() : null);
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @NotNull
    public AudioQualityTrial q(@NotNull BenefitActivityScene benefitActivityScene) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36957);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQualityTrial) patchProxyResultProxy.result;
            }
        }
        return (AudioQualityTrial) M(m0(benefitActivityScene), new Function4() { // from class: com.luna.biz.entitlement.abilities.benefit.l
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return AudioTrialCenter.T((AudioActivityTrialStatus) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue(), (QualityEffectActivityV2) obj4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioQualityTrial T(AudioActivityTrialStatus audioActivityTrialStatus, long j11, long j12, QualityEffectActivityV2 qualityEffectActivityV2) {
        AudioQuality audioQuality;
        ArrayList arrayList;
        List<String> listG;
        List<String> listG2;
        Integer f124078b;
        Integer f124079c;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioActivityTrialStatus, j11, j12, (Object) qualityEffectActivityV2, (Object) null, changeQuickRedirect, true, 36977);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQualityTrial) patchProxyResultProxy.result;
            }
        }
        int iIntValue = (qualityEffectActivityV2 == null || (f124079c = qualityEffectActivityV2.getF124079c()) == null) ? 0 : f124079c.intValue();
        int iIntValue2 = (qualityEffectActivityV2 == null || (f124078b = qualityEffectActivityV2.getF124078b()) == null) ? 0 : f124078b.intValue();
        if (qualityEffectActivityV2 != null && (listG2 = qualityEffectActivityV2.g()) != null) {
            Iterator<T> it = listG2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    audioQuality = null;
                    break;
                }
                AudioQuality audioQualityH = AudioQuality.INSTANCE.h((String) it.next());
                if (audioQualityH != null) {
                    audioQuality = audioQualityH;
                    break;
                }
            }
        } else {
            audioQuality = null;
            break;
        }
        String f124077a = qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124077a() : null;
        if (qualityEffectActivityV2 == null || (listG = qualityEffectActivityV2.g()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = listG.iterator();
            while (it2.hasNext()) {
                AudioQuality audioQualityH2 = AudioQuality.INSTANCE.h((String) it2.next());
                if (audioQualityH2 != null) {
                    arrayList2.add(audioQualityH2);
                }
            }
            arrayList = arrayList2;
        }
        return new AudioQualityTrial(audioActivityTrialStatus, j11, j12, iIntValue, iIntValue2, audioQuality, arrayList, f124077a, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124087k() : null, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124084h() : null);
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public MixedAudioTrial m(@NotNull BenefitActivityScene benefitActivityScene) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36938);
            if (patchProxyResultProxy.isSupported) {
                return (MixedAudioTrial) patchProxyResultProxy.result;
            }
        }
        MixedActivityData mixedActivityDataJ0 = j0(benefitActivityScene);
        if (mixedActivityDataJ0 == null) {
            return null;
        }
        return Z(mixedActivityDataJ0);
    }

    private final <T extends AudioActivityTrial> T M(QualityEffectActivityV2 qualityEffectActivityV2, Function4<? super AudioActivityTrialStatus, ? super Long, ? super Long, ? super QualityEffectActivityV2, ? extends T> function4) {
        T tInvoke;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) qualityEffectActivityV2, (Object) function4, (Object) this, changeQuickRedirect, false, 36941);
            if (patchProxyResultProxy.isSupported) {
                return (T) patchProxyResultProxy.result;
            }
        }
        if (qualityEffectActivityV2 != null) {
            long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
            Integer f124079c = qualityEffectActivityV2.getF124079c();
            boolean z11 = false;
            int iIntValue = f124079c != null ? f124079c.intValue() : 0;
            Integer f124078b = qualityEffectActivityV2.getF124078b();
            int iIntValue2 = f124078b != null ? f124078b.intValue() : 0;
            Long f124082f = qualityEffectActivityV2.getF124082f();
            long jLongValue = f124082f != null ? f124082f.longValue() : 0L;
            Long f124083g = qualityEffectActivityV2.getF124083g();
            long jLongValue2 = f124083g != null ? f124083g.longValue() : 0L;
            Long f124081e = qualityEffectActivityV2.getF124081e();
            long jLongValue3 = f124081e != null ? f124081e.longValue() : 0L;
            if (jLongValue <= jN && jN <= jLongValue2) {
                z11 = true;
            }
            if (z11) {
                tInvoke = function4.invoke(AudioActivityTrialStatus.IN_USE, Long.valueOf(jLongValue2 - jN), Long.valueOf(jLongValue2), qualityEffectActivityV2);
            } else if (jN <= jLongValue2) {
                tInvoke = function4.invoke(AudioActivityTrialStatus.UNAVAILABLE, 0L, 0L, qualityEffectActivityV2);
            } else if (iIntValue < iIntValue2 && jN > jLongValue3) {
                tInvoke = function4.invoke(AudioActivityTrialStatus.AVAILABLE, 0L, Long.valueOf(jLongValue2), qualityEffectActivityV2);
            } else {
                tInvoke = function4.invoke(AudioActivityTrialStatus.EXPIRED, 0L, Long.valueOf(jLongValue2), qualityEffectActivityV2);
            }
            if (tInvoke != null) {
                return tInvoke;
            }
        }
        return function4.invoke(AudioActivityTrialStatus.EXPIRED, 0L, 0L, null);
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    public int s(@NotNull BenefitActivityScene benefitActivityScene) {
        Integer f124079c;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36936);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        QualityEffectActivityV2 qualityEffectActivityV2M0 = m0(benefitActivityScene);
        if (qualityEffectActivityV2M0 == null || (f124079c = qualityEffectActivityV2M0.getF124079c()) == null) {
            return 0;
        }
        return f124079c.intValue();
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @NotNull
    public List<AudioQuality> d(@NotNull BenefitActivityScene benefitActivityScene) {
        List<String> listG;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36964);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        QualityEffectActivityV2 qualityEffectActivityV2M0 = m0(benefitActivityScene);
        if (qualityEffectActivityV2M0 == null || (listG = qualityEffectActivityV2M0.g()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listG.iterator();
        while (it.hasNext()) {
            AudioQuality audioQualityH = AudioQuality.INSTANCE.h((String) it.next());
            if (audioQualityH != null) {
                arrayList.add(audioQualityH);
            }
        }
        return arrayList;
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    public boolean h(int i11, @NotNull BenefitActivityScene benefitActivityScene) {
        QualityEffectActivityV2 qualityEffectActivityV2M0;
        Long f124081e;
        Integer f124079c;
        Integer f124078b;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) benefitActivityScene, (Object) this, changeQuickRedirect, false, 36969);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (i11 == 1) {
            qualityEffectActivityV2M0 = m0(benefitActivityScene);
        } else if (i11 == 2) {
            qualityEffectActivityV2M0 = N(benefitActivityScene);
        } else {
            if (i11 != 3) {
                return false;
            }
            MixedActivityData mixedActivityDataJ0 = j0(benefitActivityScene);
            qualityEffectActivityV2M0 = mixedActivityDataJ0 != null ? mixedActivityDataJ0.getF122537a() : null;
        }
        int iIntValue = (qualityEffectActivityV2M0 == null || (f124078b = qualityEffectActivityV2M0.getF124078b()) == null) ? 0 : f124078b.intValue();
        int iIntValue2 = (qualityEffectActivityV2M0 == null || (f124079c = qualityEffectActivityV2M0.getF124079c()) == null) ? 0 : f124079c.intValue();
        long jLongValue = (qualityEffectActivityV2M0 == null || (f124081e = qualityEffectActivityV2M0.getF124081e()) == null) ? 0L : f124081e.longValue();
        long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
        HostLogger hostLoggerY = Y();
        String tag = hostLoggerY.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLoggerY.getHostName());
                sb2.append("-> ");
                sb2.append("canJoinAudioActivity(), type=" + i11 + ", quota=" + iIntValue + ", used=" + iIntValue2 + ", nextTime=" + jLongValue + ", now=" + jN);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLoggerY.getHostName());
                sb3.append("-> ");
                sb3.append("canJoinAudioActivity(), type=" + i11 + ", quota=" + iIntValue + ", used=" + iIntValue2 + ", nextTime=" + jLongValue + ", now=" + jN);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        return iIntValue > iIntValue2 && jN >= jLongValue;
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    public void f(@NotNull BaseFragment baseFragment, @NotNull AudioQuality audioQuality, @NotNull EntitlementPanelQualityScene entitlementPanelQualityScene, boolean z11, @Nullable final Function0<Unit> function0) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) baseFragment, (Object) audioQuality, (Object) entitlementPanelQualityScene, z11, (Object) function0, (Object) this, changeQuickRedirect, false, 36963).isSupported) {
            QualitySelectAnimExt.f123141a.i(baseFragment, audioQuality, new AudioQualitySelectAnimCallback(function0) { // from class: com.luna.biz.entitlement.abilities.benefit.AudioTrialCenter$openQualityChangeAnim$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f122541b;

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Function0<Unit> f122542a;

                {
                    this.f122542a = function0;
                    ChangeQuickRedirect changeQuickRedirect2 = f122541b;
                    if (changeQuickRedirect2 != null) {
                        boolean z12 = PatchProxy.proxy((Object) function0, (Object) this, changeQuickRedirect2, false, 36921).isSupported;
                    }
                }

                @Override // com.luna.biz.entitlement.callback.AudioQualitySelectAnimCallback
                public void dismiss() {
                    Function0<Unit> function1;
                    ChangeQuickRedirect changeQuickRedirect2 = f122541b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 36922).isSupported) && (function1 = this.f122542a) != null) {
                        function1.invoke();
                    }
                }
            }, (32 & 8) != 0 ? false : z11, entitlementPanelQualityScene, (32 & 32) != 0 ? false : false);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    public void o(final boolean z11, @Nullable final BaseFragment baseFragment, @Nullable final String str, @NotNull final FromAction fromAction, @Nullable final String str2, @NotNull final IAudioPromptCallback iAudioPromptCallback, final boolean z12) {
        String str3;
        String string;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null && PatchProxy.proxy(new Object[]{new Byte(z11 ? (byte) 1 : (byte) 0), baseFragment, str, fromAction, str2, iAudioPromptCallback, new Byte(z12 ? (byte) 1 : (byte) 0)}, (Object) this, changeQuickRedirect, false, 36965).isSupported) {
            return;
        }
        if (str == null) {
            return;
        }
        final String strK = CommerceInfoBenefitBaseInclude.f124088i.K(str);
        if (!z11) {
            Config.DefaultImpls.b(UserLastSetAudioEffectKeyConfig.f122733b, "", false, 2, null);
            string = ResourceExtKt.getString(R.string.__res_0x7f13038a, strK);
        } else {
            Config.DefaultImpls.b(UserLastSetAudioEffectKeyConfig.f122733b, str, false, 2, null);
            if (str2 == null) {
                string = ResourceExtKt.getString(R.string.__res_0x7f13038b, strK);
            } else {
                str3 = str2;
            }
            final String str4 = str3;
            BachExecutors.INSTANCE.getMainThreadExecutor().execute(new Runnable() { // from class: com.luna.biz.entitlement.abilities.benefit.m
                @Override // java.lang.Runnable
                public final void run() {
                    AudioTrialCenter.l0(this.f122582a, str, strK, z12, z11, str4, iAudioPromptCallback, baseFragment, fromAction, str2);
                }
            });
        }
        str3 = string;
        final String str5 = str3;
        BachExecutors.INSTANCE.getMainThreadExecutor().execute(new Runnable() { // from class: com.luna.biz.entitlement.abilities.benefit.m
            @Override // java.lang.Runnable
            public final void run() {
                AudioTrialCenter.l0(this.f122582a, str, strK, z12, z11, str5, iAudioPromptCallback, baseFragment, fromAction, str2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(AudioTrialCenter audioTrialCenter, String str, String str2, boolean z11, boolean z12, String str3, IAudioPromptCallback iAudioPromptCallback, BaseFragment baseFragment, FromAction fromAction, String str4) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{audioTrialCenter, str, str2, new Byte(z11 ? (byte) 1 : (byte) 0), new Byte(z12 ? (byte) 1 : (byte) 0), str3, iAudioPromptCallback, baseFragment, fromAction, str4}, (Object) null, changeQuickRedirect, true, 36942).isSupported) {
            String strP = audioTrialCenter.P(str, str2, z11);
            if ((strP == null || StringsKt__StringsKt.isBlank(strP)) || !z12) {
                if (!StringsKt__StringsKt.isBlank(str3)) {
                    ToastUtil.showToastOnWindow$default(ToastUtil.INSTANCE, str3, null, null, 6, null);
                }
                iAudioPromptCallback.c();
            } else if (baseFragment != null) {
                AudioEffectAndQualityAnimDialogFragment.f122992c.a(baseFragment, new AudioEffectAndQualityAnimDialogFragment.EnterParams(fromAction.getValue(), strP, str, ContentType.CONST_MUSIC_EFFECT_TURN_ON_POP), str4, iAudioPromptCallback);
            }
        }
    }

    private final String P(String str, String str2, boolean z11) {
        EffectConfigData userSelectAudioEffect;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) str2, z11, (Object) this, changeQuickRedirect, false, 36959);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (str == null) {
            return null;
        }
        IPlayingService playingService = IPlayingServiceKt.getPlayingService();
        String f184841a = (playingService == null || (userSelectAudioEffect = playingService.getUserSelectAudioEffect()) == null) ? null : userSelectAudioEffect.getF184841a();
        if (f184841a == null || f184841a.length() == 0) {
            return null;
        }
        if (!AudioEffectAnimationConfig.f123003d.I() || z11) {
            return AudioEffectAnimationDelegate.f123007k.b(str, str2);
        }
        return null;
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @NotNull
    public Observable<BaseResponse> p(int i11, @Nullable String str) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) str, (Object) this, changeQuickRedirect, false, 36966);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        MixedActivityData mixedActivityDataK0 = k0(this, null, 1, null);
        final int i12 = Intrinsics.areEqual(mixedActivityDataK0 != null ? mixedActivityDataK0.getF122538b() : null, str) ? 3 : i11;
        HostLogger hostLoggerY = Y();
        String tag = hostLoggerY.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLoggerY.getHostName());
                sb2.append("-> ");
                sb2.append("joinAudioActivity(), activityKey=" + str + ", requestType=" + i11 + ", effectiveType=" + i12);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLoggerY.getHostName());
                sb3.append("-> ");
                sb3.append("joinAudioActivity(), activityKey=" + str + ", requestType=" + i11 + ", effectiveType=" + i12);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (str == null) {
            return Observable.error(new InvalidParameterException("activityKey is null"));
        }
        Observable<BaseResponse> observableT = this.f122533a.t(str);
        final Function1 function1 = new Function1() { // from class: com.luna.biz.entitlement.abilities.benefit.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AudioTrialCenter.b0(this.f122592a, i12, (BaseResponse) obj);
            }
        };
        return observableT.flatMap(new Function() { // from class: com.luna.biz.entitlement.abilities.benefit.q
            @Override // io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return AudioTrialCenter.h0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource h0(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 36956);
            if (patchProxyResultProxy.isSupported) {
                return (ObservableSource) patchProxyResultProxy.result;
            }
        }
        return (ObservableSource) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ObservableSource b0(final AudioTrialCenter audioTrialCenter, final int i11, final BaseResponse baseResponse) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioTrialCenter, i11, (Object) baseResponse, (Object) null, changeQuickRedirect, true, 36978);
            if (patchProxyResultProxy.isSupported) {
                return (ObservableSource) patchProxyResultProxy.result;
            }
        }
        if (baseResponse.isSuccess()) {
            Observable<Unit> observableN0 = audioTrialCenter.n0(i11);
            final Function1 function1 = new Function1() { // from class: com.luna.biz.entitlement.abilities.benefit.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AudioTrialCenter.c0(baseResponse, (Unit) obj);
                }
            };
            Observable<R> map = observableN0.map(new Function() { // from class: com.luna.biz.entitlement.abilities.benefit.d
                @Override // io.reactivex.functions.Function
                public final Object apply(Object obj) {
                    return AudioTrialCenter.d0(function1, obj);
                }
            });
            final Function1 function2 = new Function1() { // from class: com.luna.biz.entitlement.abilities.benefit.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AudioTrialCenter.e0(this.f122575a, i11, (Disposable) obj);
                }
            };
            return map.doOnSubscribe(new Consumer() { // from class: com.luna.biz.entitlement.abilities.benefit.f
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AudioTrialCenter.f0(function2, obj);
                }
            }).doOnComplete(new Action() { // from class: com.luna.biz.entitlement.abilities.benefit.g
                @Override // io.reactivex.functions.Action
                public final void run() {
                    AudioTrialCenter.g0(this.f122578a, i11);
                }
            });
        }
        return Observable.just(baseResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BaseResponse d0(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 36927);
            if (patchProxyResultProxy.isSupported) {
                return (BaseResponse) patchProxyResultProxy.result;
            }
        }
        return (BaseResponse) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f0(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 36976).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit e0(AudioTrialCenter audioTrialCenter, int i11, Disposable disposable) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioTrialCenter, i11, (Object) disposable, (Object) null, changeQuickRedirect, true, 36979);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLoggerY = audioTrialCenter.Y();
        String tag = hostLoggerY.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLoggerY.getHostName() + "-> joinAudioQualityActivity before"));
            } else {
                ALog.i(lazyLogger.buildTag(tag), hostLoggerY.getHostName() + "-> joinAudioQualityActivity before");
            }
        }
        Iterator<T> it = audioTrialCenter.f122534b.iterator();
        while (it.hasNext()) {
            try {
                ((IAudioActivityListener) it.next()).a(i11);
            } catch (Exception e11) {
                EnsureNotReachHereKt.ensureNotReachHere$default(e11, "CompositePlayerListener", null, 2, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g0(AudioTrialCenter audioTrialCenter, int i11) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) audioTrialCenter, i11, (Object) null, changeQuickRedirect, true, 36939).isSupported) {
            HostLogger hostLoggerY = audioTrialCenter.Y();
            String tag = hostLoggerY.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLoggerY.getHostName() + "-> joinAudioQualityActivity success"));
                } else {
                    ALog.i(lazyLogger.buildTag(tag), hostLoggerY.getHostName() + "-> joinAudioQualityActivity success");
                }
            }
            Iterator<T> it = audioTrialCenter.f122534b.iterator();
            while (it.hasNext()) {
                try {
                    ((IAudioActivityListener) it.next()).b(i11);
                } catch (Exception e11) {
                    EnsureNotReachHereKt.ensureNotReachHere$default(e11, "CompositePlayerListener", null, 2, null);
                }
            }
        }
    }

    private final Observable<Unit> n0(final int i11) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) this, changeQuickRedirect, false, 36940);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        return Observable.create(new ObservableOnSubscribe() { // from class: com.luna.biz.entitlement.abilities.benefit.h
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                AudioTrialCenter.o0(i11, observableEmitter);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o0(int i11, final ObservableEmitter observableEmitter) {
        CommerceInfoUpdateScene commerceInfoUpdateScene;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy(i11, (Object) observableEmitter, (Object) null, changeQuickRedirect, true, 36934).isSupported) {
            if (i11 == 2) {
                commerceInfoUpdateScene = CommerceInfoUpdateScene.SceneRedeemAudioEffectLimitFree;
            } else if (i11 == 3) {
                commerceInfoUpdateScene = CommerceInfoUpdateScene.JoinMixedAudioActivity;
            } else {
                commerceInfoUpdateScene = CommerceInfoUpdateScene.JoinAudioQualityActivity;
            }
            CommerceInfoManager.f124019a.D(commerceInfoUpdateScene, new AbsCommerceInfoListener(observableEmitter) { // from class: com.luna.biz.entitlement.abilities.benefit.AudioTrialCenter$refreshCommerceInfoAfterJoinActivity$1$1

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public static ChangeQuickRedirect f122543e;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                final /* synthetic */ ObservableEmitter<Unit> f122544d;

                {
                    this.f122544d = observableEmitter;
                    ChangeQuickRedirect changeQuickRedirect2 = f122543e;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) observableEmitter, (Object) this, changeQuickRedirect2, false, 36923).isSupported;
                    }
                }

                @Override // com.luna.biz.entitlement.AbsCommerceInfoListener
                public void h(CommerceInfoUpdateScene commerceInfoUpdateScene2, Bundle bundle) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122543e;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) commerceInfoUpdateScene2, (Object) bundle, (Object) this, changeQuickRedirect2, false, 36925).isSupported) {
                        super.h(commerceInfoUpdateScene2, bundle);
                        this.f122544d.onNext(Unit.INSTANCE);
                        this.f122544d.onComplete();
                    }
                }

                @Override // com.luna.biz.entitlement.AbsCommerceInfoListener
                public void f(CommerceInfoUpdateScene commerceInfoUpdateScene2, int i12, String str) {
                    ChangeQuickRedirect changeQuickRedirect2 = f122543e;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) commerceInfoUpdateScene2, i12, (Object) str, (Object) this, changeQuickRedirect2, false, 36924).isSupported) {
                        super.f(commerceInfoUpdateScene2, i12, str);
                        this.f122544d.onError(new RuntimeException("commerce info failed: " + i12 + ' ' + str));
                    }
                }
            }, null);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    public void c(@NotNull IAudioActivityListener iAudioActivityListener) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iAudioActivityListener, (Object) this, changeQuickRedirect, false, 36970).isSupported) {
            this.f122534b.remove(iAudioActivityListener);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    public void k(@NotNull IAudioActivityListener iAudioActivityListener) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iAudioActivityListener, (Object) this, changeQuickRedirect, false, 36975).isSupported) {
            this.f122534b.add(iAudioActivityListener);
        }
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public Observable<Long> j(int i11) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) this, changeQuickRedirect, false, 36974);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        if (i11 == 1) {
            return QualityTrailPluginImpl.f122489a.D2();
        }
        if (i11 == 2) {
            return EffectTrailPluginImpl.f122419a.C2();
        }
        if (i11 != 3) {
            return null;
        }
        return MixedAudioTrialPluginImpl.f122467a.G2();
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public Observable<AdvancedCountdownTimer.TimerState> e(int i11) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) this, changeQuickRedirect, false, 36972);
            if (patchProxyResultProxy.isSupported) {
                return (Observable) patchProxyResultProxy.result;
            }
        }
        if (i11 == 1) {
            return QualityTrailPluginImpl.f122489a.E2();
        }
        if (i11 == 2) {
            return EffectTrailPluginImpl.f122419a.D2();
        }
        if (i11 != 3) {
            return null;
        }
        return MixedAudioTrialPluginImpl.f122467a.H2();
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public ServiceWrapper<?> l() {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36946);
            if (patchProxyResultProxy.isSupported) {
                return (ServiceWrapper) patchProxyResultProxy.result;
            }
        }
        return new ServiceWrapper<>(QualityTrialPlayerPlugin.class, new QualityTrialPlayerPlugin());
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @NotNull
    public AudioQuality b() {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36944);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        boolean zBooleanValue = SpatialQualityUseConfig.f122566a.value().booleanValue();
        boolean zBooleanValue2 = HiResQualityUseConfig.f122558a.value().booleanValue();
        if (zBooleanValue && zBooleanValue2) {
            return AudioQuality.INSTANCE.d();
        }
        if (zBooleanValue) {
            return AudioQuality.INSTANCE.g();
        }
        if (zBooleanValue2) {
            return AudioQuality.INSTANCE.d();
        }
        return AudioQuality.INSTANCE.d();
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public SwitcherConfig r(@Nullable String str, @Nullable Long l11) {
        Object next;
        Object next2;
        BenefitActivityConfig activityConfig;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) l11, (Object) this, changeQuickRedirect, false, 36951);
            if (patchProxyResultProxy.isSupported) {
                return (SwitcherConfig) patchProxyResultProxy.result;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        List<SwitcherConfig> switcherConfigs = (commerceInfoBenefitEntityN == null || (activityConfig = commerceInfoBenefitEntityN.getActivityConfig()) == null) ? null : activityConfig.getSwitcherConfigs();
        if (switcherConfigs == null || switcherConfigs.isEmpty()) {
            HostLogger hostLoggerY = Y();
            String tag = hostLoggerY.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.e(lazyLogger.buildTag(tag), hostLoggerY.getHostName() + "-> findSwitcherConfig(), switcherConfigs is null");
                } else {
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, hostLoggerY.getHostName() + "-> findSwitcherConfig(), switcherConfigs is null"));
                }
            }
            return null;
        }
        if (!(str == null || str.length() == 0)) {
            Iterator<T> it = switcherConfigs.iterator();
            do {
                if (!it.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it.next();
            } while (!Intrinsics.areEqual(((SwitcherConfig) next2).getPreferenceMode(), str));
            SwitcherConfig switcherConfig = (SwitcherConfig) next2;
            if (switcherConfig == null) {
                return null;
            }
            HostLogger hostLoggerY2 = Y();
            String tag2 = hostLoggerY2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger2.buildTag(tag2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLoggerY2.getHostName());
                    sb2.append("-> ");
                    sb2.append("findSwitcherConfig(), by preferenceName: " + switcherConfig);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLoggerY2.getHostName());
                    sb3.append("-> ");
                    sb3.append("findSwitcherConfig(), by preferenceName: " + switcherConfig);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb3.toString()));
                }
            }
            return switcherConfig;
        }
        if (l11 == null) {
            return null;
        }
        Iterator<T> it2 = switcherConfigs.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!Intrinsics.areEqual(((SwitcherConfig) next).getSceneModeId(), l11));
        SwitcherConfig switcherConfig2 = (SwitcherConfig) next;
        if (switcherConfig2 == null) {
            return null;
        }
        HostLogger hostLoggerY3 = Y();
        String tag3 = hostLoggerY3.getTag();
        LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
        if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger3.ensureLoggerInited()) {
                String strBuildTag2 = lazyLogger3.buildTag(tag3);
                StringBuilder sb4 = new StringBuilder();
                sb4.append(hostLoggerY3.getHostName());
                sb4.append("-> ");
                sb4.append("findSwitcherConfig(), by sceneModeId: " + switcherConfig2);
                ALog.i(strBuildTag2, sb4.toString());
            } else {
                StringBuilder sb5 = new StringBuilder();
                sb5.append(hostLoggerY3.getHostName());
                sb5.append("-> ");
                sb5.append("findSwitcherConfig(), by sceneModeId: " + switcherConfig2);
                lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag3, sb5.toString()));
            }
        }
        return switcherConfig2;
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public AudioQualityTrial n() {
        BenefitActivityConfig activityConfig;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36952);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQualityTrial) patchProxyResultProxy.result;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        Map<String, List<QualityEffectActivityV2>> activities = (commerceInfoBenefitEntityN == null || (activityConfig = commerceInfoBenefitEntityN.getActivityConfig()) == null) ? null : activityConfig.getActivities();
        if (activities == null || activities.isEmpty()) {
            HostLogger hostLoggerY = Y();
            String tag = hostLoggerY.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLoggerY.getHostName() + "-> getCurrentActiveQualityTrial(), activities is null"));
                } else {
                    ALog.i(lazyLogger.buildTag(tag), hostLoggerY.getHostName() + "-> getCurrentActiveQualityTrial(), activities is null");
                }
            }
            return null;
        }
        AudioQualityTrial audioQualityTrial = (AudioQualityTrial) O(activities, GearStrategyConsts.EV_QUALITY, new AudioTrialCenter$getCurrentActiveQualityTrial$2(this), new Function1() { // from class: com.luna.biz.entitlement.abilities.benefit.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AudioTrialCenter.X((AudioQualityTrial) obj));
            }
        });
        if (audioQualityTrial == null) {
            return null;
        }
        Y();
        return audioQualityTrial;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(AudioQualityTrial audioQualityTrial) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQualityTrial, (Object) null, changeQuickRedirect, true, 36948);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return audioQualityTrial.getF124529b() == AudioActivityTrialStatus.IN_USE;
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public AudioEffectTrial a() {
        BenefitActivityConfig activityConfig;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36947);
            if (patchProxyResultProxy.isSupported) {
                return (AudioEffectTrial) patchProxyResultProxy.result;
            }
        }
        CommerceInfoBenefitEntity commerceInfoBenefitEntityN = CommerceInfoBenefitBaseInclude.f124088i.n();
        Map<String, List<QualityEffectActivityV2>> activities = (commerceInfoBenefitEntityN == null || (activityConfig = commerceInfoBenefitEntityN.getActivityConfig()) == null) ? null : activityConfig.getActivities();
        if (activities == null || activities.isEmpty()) {
            HostLogger hostLoggerY = Y();
            String tag = hostLoggerY.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLoggerY.getHostName() + "-> getCurrentActiveEffectTrial(), activities is null"));
                } else {
                    ALog.i(lazyLogger.buildTag(tag), hostLoggerY.getHostName() + "-> getCurrentActiveEffectTrial(), activities is null");
                }
            }
            return null;
        }
        AudioEffectTrial audioEffectTrial = (AudioEffectTrial) O(activities, "audio_effect", new AudioTrialCenter$getCurrentActiveEffectTrial$2(this), new Function1() { // from class: com.luna.biz.entitlement.abilities.benefit.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(AudioTrialCenter.W((AudioEffectTrial) obj));
            }
        });
        if (audioEffectTrial == null) {
            return null;
        }
        Y();
        return audioEffectTrial;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(AudioEffectTrial audioEffectTrial) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioEffectTrial, (Object) null, changeQuickRedirect, true, 36931);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return audioEffectTrial.getF124519b() == AudioActivityTrialStatus.IN_USE;
    }

    private final <T extends AudioActivityTrial> T O(Map<String, ? extends List<QualityEffectActivityV2>> map, String str, Function1<? super QualityEffectActivityV2, ? extends T> function1, Function1<? super T, Boolean> function2) {
        Object next;
        Object next2;
        Object next3;
        T t11;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) map, (Object) str, (Object) function1, (Object) function2, (Object) this, changeQuickRedirect, false, 36930);
            if (patchProxyResultProxy.isSupported) {
                return (T) patchProxyResultProxy.result;
            }
        }
        T t12 = null;
        if (!PopupPerformanceOptConfig.f176693a.b()) {
            List listFlatten = CollectionsKt__IterablesKt.flatten(map.values());
            ArrayList<QualityEffectActivityV2> arrayList = new ArrayList();
            for (Object obj : listFlatten) {
                QualityEffectActivityV2 qualityEffectActivityV2 = (QualityEffectActivityV2) obj;
                if (Intrinsics.areEqual(qualityEffectActivityV2.getF124084h(), str) || Intrinsics.areEqual(qualityEffectActivityV2.getF124084h(), "quality_audio_effect")) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            for (QualityEffectActivityV2 qualityEffectActivityV3 : arrayList) {
                arrayList2.add(TuplesKt.to(qualityEffectActivityV3.getF124084h(), function1.invoke(qualityEffectActivityV3)));
            }
            Iterator it = arrayList2.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!function2.invoke((Object) ((Pair) next).getSecond()).booleanValue());
            Pair pair = (Pair) next;
            if (pair != null && (t11 = (T) pair.getSecond()) != null) {
                return t11;
            }
            Iterator it2 = arrayList2.iterator();
            do {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
            } while (!Intrinsics.areEqual(((Pair) next2).getFirst(), "quality_audio_effect"));
            Pair pair2 = (Pair) next2;
            if (pair2 != null) {
                return (T) pair2.getSecond();
            }
            Iterator it3 = arrayList2.iterator();
            do {
                if (!it3.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it3.next();
            } while (!Intrinsics.areEqual(((Pair) next3).getFirst(), str));
            Pair pair3 = (Pair) next3;
            if (pair3 != null) {
                return (T) pair3.getSecond();
            }
            return null;
        }
        Iterator<? extends List<QualityEffectActivityV2>> it4 = map.values().iterator();
        Object obj2 = null;
        while (it4.hasNext()) {
            for (QualityEffectActivityV2 qualityEffectActivityV4 : it4.next()) {
                String f124084h = qualityEffectActivityV4.getF124084h();
                if (Intrinsics.areEqual(f124084h, str) || Intrinsics.areEqual(f124084h, "quality_audio_effect")) {
                    T tInvoke = function1.invoke(qualityEffectActivityV4);
                    if (function2.invoke(tInvoke).booleanValue()) {
                        return tInvoke;
                    }
                    if (Intrinsics.areEqual(f124084h, "quality_audio_effect")) {
                        if (t12 == null) {
                            t12 = tInvoke;
                        }
                    } else if (obj2 == null) {
                        obj2 = tInvoke;
                    }
                }
            }
        }
        return t12 == null ? (T) obj2 : t12;
    }

    @Override // com.luna.biz.entitlement.spi.IAudioTrailCenter
    @Nullable
    public MixedAudioTrial i() {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36933);
            if (patchProxyResultProxy.isSupported) {
                return (MixedAudioTrial) patchProxyResultProxy.result;
            }
        }
        MixedAudioTrial mixedAudioTrialM = m(BenefitActivityScene.GLOBAL);
        if (mixedAudioTrialM == null) {
            return null;
        }
        Y();
        return mixedAudioTrialM;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioQualityTrial U(QualityEffectActivityV2 qualityEffectActivityV2) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) qualityEffectActivityV2, (Object) this, changeQuickRedirect, false, 36949);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQualityTrial) patchProxyResultProxy.result;
            }
        }
        return (AudioQualityTrial) M(qualityEffectActivityV2, new Function4() { // from class: com.luna.biz.entitlement.abilities.benefit.n
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return AudioTrialCenter.V((AudioActivityTrialStatus) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue(), (QualityEffectActivityV2) obj4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioQualityTrial V(AudioActivityTrialStatus audioActivityTrialStatus, long j11, long j12, QualityEffectActivityV2 qualityEffectActivityV2) {
        AudioQuality audioQuality;
        ArrayList arrayList;
        List<String> listG;
        List<String> listG2;
        Integer f124078b;
        Integer f124079c;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioActivityTrialStatus, j11, j12, (Object) qualityEffectActivityV2, (Object) null, changeQuickRedirect, true, 36954);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQualityTrial) patchProxyResultProxy.result;
            }
        }
        int iIntValue = (qualityEffectActivityV2 == null || (f124079c = qualityEffectActivityV2.getF124079c()) == null) ? 0 : f124079c.intValue();
        int iIntValue2 = (qualityEffectActivityV2 == null || (f124078b = qualityEffectActivityV2.getF124078b()) == null) ? 0 : f124078b.intValue();
        if (qualityEffectActivityV2 != null && (listG2 = qualityEffectActivityV2.g()) != null) {
            Iterator<T> it = listG2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    audioQuality = null;
                    break;
                }
                AudioQuality audioQualityH = AudioQuality.INSTANCE.h((String) it.next());
                if (audioQualityH != null) {
                    audioQuality = audioQualityH;
                    break;
                }
            }
        } else {
            audioQuality = null;
            break;
        }
        String f124077a = qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124077a() : null;
        if (qualityEffectActivityV2 == null || (listG = qualityEffectActivityV2.g()) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = listG.iterator();
            while (it2.hasNext()) {
                AudioQuality audioQualityH2 = AudioQuality.INSTANCE.h((String) it2.next());
                if (audioQualityH2 != null) {
                    arrayList2.add(audioQualityH2);
                }
            }
            arrayList = arrayList2;
        }
        return new AudioQualityTrial(audioActivityTrialStatus, j11, j12, iIntValue, iIntValue2, audioQuality, arrayList, f124077a, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124087k() : null, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124084h() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final AudioEffectTrial R(QualityEffectActivityV2 qualityEffectActivityV2) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) qualityEffectActivityV2, (Object) this, changeQuickRedirect, false, 36926);
            if (patchProxyResultProxy.isSupported) {
                return (AudioEffectTrial) patchProxyResultProxy.result;
            }
        }
        return (AudioEffectTrial) M(qualityEffectActivityV2, new Function4() { // from class: com.luna.biz.entitlement.abilities.benefit.j
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return AudioTrialCenter.S((AudioActivityTrialStatus) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue(), (QualityEffectActivityV2) obj4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AudioEffectTrial S(AudioActivityTrialStatus audioActivityTrialStatus, long j11, long j12, QualityEffectActivityV2 qualityEffectActivityV2) {
        LinkedHashMap linkedHashMap;
        List<String> listA;
        Integer f124078b;
        Integer f124079c;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioActivityTrialStatus, j11, j12, (Object) qualityEffectActivityV2, (Object) null, changeQuickRedirect, true, 36928);
            if (patchProxyResultProxy.isSupported) {
                return (AudioEffectTrial) patchProxyResultProxy.result;
            }
        }
        int iIntValue = (qualityEffectActivityV2 == null || (f124079c = qualityEffectActivityV2.getF124079c()) == null) ? 0 : f124079c.intValue();
        int iIntValue2 = (qualityEffectActivityV2 == null || (f124078b = qualityEffectActivityV2.getF124078b()) == null) ? 0 : f124078b.intValue();
        if (qualityEffectActivityV2 == null || (listA = qualityEffectActivityV2.a()) == null) {
            linkedHashMap = null;
        } else {
            ArrayList<Pair> arrayList = new ArrayList();
            for (String str : listA) {
                String strK = CommerceInfoBenefitBaseInclude.f124088i.K(str);
                Pair pair = strK == null || strK.length() == 0 ? null : TuplesKt.to(str, strK);
                if (pair != null) {
                    arrayList.add(pair);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (Pair pair2 : arrayList) {
                Pair pair3 = TuplesKt.to(pair2.getFirst(), pair2.getSecond());
                linkedHashMap2.put(pair3.getFirst(), pair3.getSecond());
            }
            linkedHashMap = linkedHashMap2;
        }
        return new AudioEffectTrial(audioActivityTrialStatus, j11, j12, iIntValue, iIntValue2, linkedHashMap, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124077a() : null, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124087k() : null, qualityEffectActivityV2 != null ? qualityEffectActivityV2.getF124084h() : null);
    }

    private final MixedAudioTrial Z(final MixedActivityData mixedActivityData) {
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) mixedActivityData, (Object) this, changeQuickRedirect, false, 36961);
            if (patchProxyResultProxy.isSupported) {
                return (MixedAudioTrial) patchProxyResultProxy.result;
            }
        }
        return (MixedAudioTrial) M(mixedActivityData.getF122537a(), new Function4() { // from class: com.luna.biz.entitlement.abilities.benefit.i
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                return AudioTrialCenter.a0(mixedActivityData, (AudioActivityTrialStatus) obj, ((Long) obj2).longValue(), ((Long) obj3).longValue(), (QualityEffectActivityV2) obj4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MixedAudioTrial a0(MixedActivityData mixedActivityData, AudioActivityTrialStatus audioActivityTrialStatus, long j11, long j12, QualityEffectActivityV2 qualityEffectActivityV2) {
        String value;
        Integer f124078b;
        Integer f124079c;
        ChangeQuickRedirect changeQuickRedirect = f122532d;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{mixedActivityData, audioActivityTrialStatus, new Long(j11), new Long(j12), qualityEffectActivityV2}, (Object) null, changeQuickRedirect, true, 36943);
            if (patchProxyResultProxy.isSupported) {
                return (MixedAudioTrial) patchProxyResultProxy.result;
            }
        }
        List<String> listA = mixedActivityData.a();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listA, 10)), 16));
        for (Object obj : listA) {
            String strK = CommerceInfoBenefitBaseInclude.f124088i.K((String) obj);
            if (strK == null) {
                strK = "";
            }
            linkedHashMap.put(obj, strK);
        }
        int iIntValue = (qualityEffectActivityV2 == null || (f124079c = qualityEffectActivityV2.getF124079c()) == null) ? 0 : f124079c.intValue();
        int iIntValue2 = (qualityEffectActivityV2 == null || (f124078b = qualityEffectActivityV2.getF124078b()) == null) ? 0 : f124078b.intValue();
        List<AudioQuality> listC = mixedActivityData.c();
        String f122538b = mixedActivityData.getF122538b();
        if (qualityEffectActivityV2 == null || (value = qualityEffectActivityV2.getF124087k()) == null) {
            value = BenefitActivityScene.GLOBAL.getValue();
        }
        return new MixedAudioTrial(audioActivityTrialStatus, j11, j12, iIntValue, iIntValue2, listC, linkedHashMap, f122538b, value);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\u000f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J=\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u001e"}, d2 = {"Lcom/luna/biz/entitlement/abilities/benefit/AudioTrialCenter$MixedActivityData;", "", TTDownloadField.TT_ACTIVITY, "Lcom/luna/biz/entitlement/core/commerceinfo/entity/QualityEffectActivityV2;", "key", "", "qualities", "", "Lcom/luna/common/arch/playable/AudioQuality;", "effectKeys", "<init>", "(Lcom/luna/biz/entitlement/core/commerceinfo/entity/QualityEffectActivityV2;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getActivity", "()Lcom/luna/biz/entitlement/core/commerceinfo/entity/QualityEffectActivityV2;", "getKey", "()Ljava/lang/String;", "getQualities", "()Ljava/util/List;", "getEffectKeys", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", TTDownloadField.TT_HASHCODE, "", "toString", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    static final /* data */ class MixedActivityData {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static ChangeQuickRedirect f122536e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NotNull
        private final QualityEffectActivityV2 f122537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NotNull
        private final String f122538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @NotNull
        private final List<AudioQuality> f122539c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @NotNull
        private final List<String> f122540d;

        public boolean equals(@Nullable Object other) {
            ChangeQuickRedirect changeQuickRedirect = f122536e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(other, (Object) this, changeQuickRedirect, false, 36913);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultZ;
                }
            }
            if (this == other) {
                return true;
            }
            if (!(other instanceof MixedActivityData)) {
                return false;
            }
            MixedActivityData mixedActivityData = (MixedActivityData) other;
            return Intrinsics.areEqual(this.f122537a, mixedActivityData.f122537a) && Intrinsics.areEqual(this.f122538b, mixedActivityData.f122538b) && Intrinsics.areEqual(this.f122539c, mixedActivityData.f122539c) && Intrinsics.areEqual(this.f122540d, mixedActivityData.f122540d);
        }

        public int hashCode() {
            ChangeQuickRedirect changeQuickRedirect = f122536e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36912);
                if (patchProxyResultProxy.isSupported) {
                    return patchProxyResultProxy.resultI;
                }
            }
            return (((((this.f122537a.hashCode() * 31) + this.f122538b.hashCode()) * 31) + this.f122539c.hashCode()) * 31) + this.f122540d.hashCode();
        }

        @NotNull
        public String toString() {
            ChangeQuickRedirect changeQuickRedirect = f122536e;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 36916);
                if (patchProxyResultProxy.isSupported) {
                    return (String) patchProxyResultProxy.result;
                }
            }
            return "MixedActivityData(activity=" + this.f122537a + ", key=" + this.f122538b + ", qualities=" + this.f122539c + ", effectKeys=" + this.f122540d + ')';
        }

        public MixedActivityData(@NotNull QualityEffectActivityV2 qualityEffectActivityV2, @NotNull String str, @NotNull List<AudioQuality> list, @NotNull List<String> list2) {
            ChangeQuickRedirect changeQuickRedirect = f122536e;
            if (changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityEffectActivityV2, (Object) str, (Object) list, (Object) list2, (Object) this, changeQuickRedirect, false, 36914).isSupported) {
                this.f122537a = qualityEffectActivityV2;
                this.f122538b = str;
                this.f122539c = list;
                this.f122540d = list2;
            }
        }

        @NotNull
        /* JADX INFO: renamed from: getActivity, reason: from getter */
        public final QualityEffectActivityV2 getF122537a() {
            return this.f122537a;
        }

        @NotNull
        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getF122538b() {
            return this.f122538b;
        }

        @NotNull
        public final List<AudioQuality> c() {
            return this.f122539c;
        }

        @NotNull
        public final List<String> a() {
            return this.f122540d;
        }
    }
}
