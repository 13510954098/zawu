package com.luna.biz.hybrid.method;

import androidx.fragment.app.Fragment;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.lynx.hybrid.resource.loader.LoaderUtil;
import com.bytedance.sdk.xbridge.annotations.XBridgeMethod;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.callback.IAudioPromptCallback;
import com.luna.biz.entitlement.config.SwitcherBenefitRecordKt;
import com.luna.biz.entitlement.entity.BenefitActivityScene;
import com.luna.biz.entitlement.scene.panel.EntitlementPanelQualityScene;
import com.luna.biz.entitlement.spi.AudioEffectTrial;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.IBenefitCenter;
import com.luna.biz.hybrid.bullet.bridge.depend.XHostRouterDependImpl;
import com.luna.biz.hybrid.ext.HybridSdkExtKt;
import com.luna.biz.hybrid.interfaces.IHybridHost;
import com.luna.biz.hybrid.method.AppTryAudioQualityMethod;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.biz.playing.common.preference.PreferenceConfigData;
import com.luna.biz.playing.effect.SetAudioEffectResult;
import com.luna.biz.playing.quality.SetAudioQualityResult;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.net.BaseResponse;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.page.fragment.dialog.BaseDialogFragment;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.thread.BachExecutors;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.IShadowPlayerController;
import com.luna.common.player.effect.EffectConfigData;
import com.luna.common.player.effect.EffectLoadContext;
import com.luna.common.player.queue.api.IQueueItem;
import com.luna.common.tea.FromAction;
import com.luna.common.util.ext.BooleanExtKt;
import com.luna.common.util.ext.RxExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@XBridgeMethod(name = "app.tryAudioQuality")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J&\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J&\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002J&\u0010\u001c\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002JL\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001f2\b\b\u0002\u0010$\u001a\u00020%H\u0002J\u0018\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001fH\u0002J\"\u0010)\u001a\u00020\t2\u0006\u0010*\u001a\u00020\u001f2\u0006\u0010(\u001a\u00020\u001f2\b\u0010+\u001a\u0004\u0018\u00010\u001fH\u0002J\b\u0010,\u001a\u00020\tH\u0016J(\u0010-\u001a\u00020\t2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010.\u001a\u00020/2\b\b\u0002\u00100\u001a\u00020\u001fH\u0002J\u001e\u00101\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u0007\u001a&\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t \n*\u0012\u0012\f\u0012\n \n*\u0004\u0018\u00010\t0\t\u0018\u00010\b0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u00062"}, d2 = {"Lcom/luna/biz/hybrid/method/AppTryAudioQualityMethod;", "Lcom/luna/biz/hybrid/method/AbsAppTryAudioQualityMethodIDL;", "Lcom/bytedance/sdk/xbridge/cn/protocol/StatefulMethod;", "<init>", "()V", "mLogger", "Lcom/luna/common/logger/HostLogger;", "endActionSubject", "Lio/reactivex/subjects/PublishSubject;", "", JvmProtoBufUtil.PLATFORM_TYPE_ID, "endActionDispose", "Lio/reactivex/disposables/Disposable;", "action", "Lkotlin/Function0;", "getAction", "()Lkotlin/jvm/functions/Function0;", "setAction", "(Lkotlin/jvm/functions/Function0;)V", "handle", "bridgeContext", "Lcom/bytedance/sdk/xbridge/cn/registry/core/IBDXBridgeContext;", "params", "Lcom/luna/biz/hybrid/method/AbsAppTryAudioQualityMethodIDL$AppTryAudioQualityParamModel;", TextureRenderKeys.KEY_IS_CALLBACK, "Lcom/bytedance/sdk/xbridge/cn/registry/core/model/idl/CompletionBlock;", "Lcom/luna/biz/hybrid/method/AbsAppTryAudioQualityMethodIDL$AppTryAudioQualityResultModel;", "handleEffectType", "handleQualityType", "doAnimAndJump", "type", "", "jumpUrl", "showAnimation", "", "targetKey", "forceShow", "", "isSwitcherMode", "activityKey", "benefitType", "saveSwitcherBenefitRecord", "benefitKey", "preBenefitKey", "release", "onFailure", "code", "", "msg", "onSuccess", "biz-hybrid-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppTryAudioQualityMethod.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppTryAudioQualityMethod.kt\ncom/luna/biz/hybrid/method/AppTryAudioQualityMethod\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,413:1\n29#2:414\n30#2:423\n29#2:424\n30#2:433\n29#2:434\n30#2:443\n49#2:444\n50#2:463\n49#2:464\n50#2:483\n49#2:484\n50#2:503\n29#2:504\n30#2:513\n29#2:514\n30#2:523\n29#2:524\n30#2:533\n29#2:534\n30#2:543\n29#2:544\n30#2:553\n29#2:554\n30#2:563\n29#2:564\n30#2:573\n29#2:574\n30#2:583\n29#2:584\n30#2:593\n29#2:594\n30#2:603\n49#2:604\n50#2:623\n49#2:624\n50#2:643\n49#2:644\n50#2:663\n29#2:664\n30#2:673\n29#2:674\n30#2:683\n29#2:685\n30#2:694\n49#2:695\n50#2:714\n29#2:715\n30#2:724\n29#2:725\n30#2:734\n49#2:735\n50#2:754\n29#2:755\n30#2:764\n181#3,8:415\n181#3,8:425\n181#3,8:435\n247#3:445\n232#3,17:446\n247#3:465\n232#3,17:466\n247#3:485\n232#3,17:486\n181#3,8:505\n181#3,8:515\n181#3,8:525\n181#3,8:535\n181#3,8:545\n181#3,8:555\n181#3,8:565\n181#3,8:575\n181#3,8:585\n181#3,8:595\n247#3:605\n232#3,17:606\n247#3:625\n232#3,17:626\n247#3:645\n232#3,17:646\n181#3,8:665\n181#3,8:675\n181#3,8:686\n247#3:696\n232#3,17:697\n181#3,8:716\n181#3,8:726\n247#3:736\n232#3,17:737\n181#3,8:756\n1#4:684\n*S KotlinDebug\n*F\n+ 1 AppTryAudioQualityMethod.kt\ncom/luna/biz/hybrid/method/AppTryAudioQualityMethod\n*L\n70#1:414\n70#1:423\n87#1:424\n87#1:433\n172#1:434\n172#1:443\n174#1:444\n174#1:463\n180#1:464\n180#1:483\n185#1:484\n185#1:503\n345#1:504\n345#1:513\n348#1:514\n348#1:523\n352#1:524\n352#1:533\n357#1:534\n357#1:543\n360#1:544\n360#1:553\n379#1:554\n379#1:563\n389#1:564\n389#1:573\n56#1:574\n56#1:583\n113#1:584\n113#1:593\n91#1:594\n91#1:603\n142#1:604\n142#1:623\n150#1:624\n150#1:643\n158#1:644\n158#1:663\n218#1:664\n218#1:673\n194#1:674\n194#1:683\n247#1:685\n247#1:694\n264#1:695\n264#1:714\n281#1:715\n281#1:724\n289#1:725\n289#1:734\n292#1:735\n292#1:754\n308#1:755\n308#1:764\n70#1:415,8\n87#1:425,8\n172#1:435,8\n174#1:445\n174#1:446,17\n180#1:465\n180#1:466,17\n185#1:485\n185#1:486,17\n345#1:505,8\n348#1:515,8\n352#1:525,8\n357#1:535,8\n360#1:545,8\n379#1:555,8\n389#1:565,8\n56#1:575,8\n113#1:585,8\n91#1:595,8\n142#1:605\n142#1:606,17\n150#1:625\n150#1:626,17\n158#1:645\n158#1:646,17\n218#1:665,8\n194#1:675,8\n247#1:686,8\n264#1:696\n264#1:697,17\n281#1:716,8\n289#1:726,8\n292#1:736\n292#1:737,17\n308#1:756,8\n*E\n"})
public final class AppTryAudioQualityMethod extends AbsAppTryAudioQualityMethodIDL implements StatefulMethod {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static ChangeQuickRedirect f131246j;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @NotNull
    private final HostLogger f131247f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final PublishSubject<Unit> f131248g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private Disposable f131249h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private Function0<Unit> f131250i;

    public AppTryAudioQualityMethod() {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 53937).isSupported) {
            this.f131247f = new HostLogger("tryAudioQuality", "app.tryAudioQuality");
            PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
            this.f131248g = publishSubjectCreate;
            Observable<Unit> observableTake = publishSubjectCreate.take(1L);
            final Function1 function1 = new Function1() { // from class: zg.o0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppTryAudioQualityMethod.p(this.f230159a, (Unit) obj);
                }
            };
            this.f131249h = observableTake.subscribe(new Consumer() { // from class: zg.u0
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AppTryAudioQualityMethod.q(function1, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 53925).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p(AppTryAudioQualityMethod appTryAudioQualityMethod, Unit unit) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) appTryAudioQualityMethod, (Object) unit, (Object) null, changeQuickRedirect, true, 53920);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> subject start action"));
            } else {
                ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> subject start action");
            }
        }
        Function0<Unit> function0 = appTryAudioQualityMethod.f131250i;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public void handle(@NotNull IBDXBridgeContext iBDXBridgeContext, @NotNull AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityParamModel appTryAudioQualityParamModel, @NotNull CompletionBlock<AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityResultModel> completionBlock) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iBDXBridgeContext, (Object) appTryAudioQualityParamModel, (Object) completionBlock, (Object) this, changeQuickRedirect, false, 53915).isSupported) {
            String type = appTryAudioQualityParamModel.getType();
            HostLogger hostLogger = this.f131247f;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("start, type:" + type);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("start, type:" + type);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            if (!Intrinsics.areEqual(type, GearStrategyConsts.EV_QUALITY)) {
                if (!(type == null || type.length() == 0)) {
                    if (Intrinsics.areEqual(type, "effect")) {
                        x(iBDXBridgeContext, appTryAudioQualityParamModel, completionBlock);
                        return;
                    }
                    return;
                }
            }
            E(iBDXBridgeContext, appTryAudioQualityParamModel, completionBlock);
        }
    }

    private final void x(final IBDXBridgeContext iBDXBridgeContext, AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityParamModel appTryAudioQualityParamModel, final CompletionBlock<AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityResultModel> completionBlock) {
        Observable<BaseResponse> observableP;
        Observable observableIo2Main;
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iBDXBridgeContext, (Object) appTryAudioQualityParamModel, (Object) completionBlock, (Object) this, changeQuickRedirect, false, 53927).isSupported) {
            final String activityKey = appTryAudioQualityParamModel.getActivityKey();
            final Number showAnimation = appTryAudioQualityParamModel.getShowAnimation();
            final String jumpUrl = appTryAudioQualityParamModel.getJumpUrl();
            final String qualityName = appTryAudioQualityParamModel.getQualityName();
            HostLogger hostLogger = this.f131247f;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("handleEffectType start activityKey(" + activityKey + ") showAnimation(" + showAnimation + ") jumpUrl(" + jumpUrl + ')');
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("handleEffectType start activityKey(" + activityKey + ") showAnimation(" + showAnimation + ") jumpUrl(" + jumpUrl + ')');
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            if (iAudioTrailCenterB == null || (observableP = iAudioTrailCenterB.p(2, activityKey)) == null || (observableIo2Main = RxExtKt.io2Main(observableP)) == null) {
                return;
            }
            final Function1 function1 = new Function1() { // from class: zg.v0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppTryAudioQualityMethod.y(this.f230221a, qualityName, activityKey, completionBlock, jumpUrl, iBDXBridgeContext, showAnimation, (BaseResponse) obj);
                }
            };
            Consumer consumer = new Consumer() { // from class: zg.w0
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AppTryAudioQualityMethod.B(function1, obj);
                }
            };
            final Function1 function2 = new Function1() { // from class: zg.x0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return AppTryAudioQualityMethod.C(this.f230235a, completionBlock, activityKey, (Throwable) obj);
                }
            };
            observableIo2Main.subscribe(consumer, new Consumer() { // from class: zg.y0
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    AppTryAudioQualityMethod.D(function2, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void B(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 53921).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit y(final AppTryAudioQualityMethod appTryAudioQualityMethod, final String str, String str2, final CompletionBlock completionBlock, final String str3, final IBDXBridgeContext iBDXBridgeContext, final Number number, BaseResponse baseResponse) {
        String f184841a;
        EffectConfigData userSelectAudioEffect;
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) appTryAudioQualityMethod, (Object) str, (Object) str2, (Object) completionBlock, (Object) str3, (Object) iBDXBridgeContext, (Object) number, (Object) baseResponse, (Object) null, changeQuickRedirect, true, 53929);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("key(" + str2 + ") join quality activity result = " + baseResponse.isSuccess());
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("key(" + str2 + ") join quality activity result = " + baseResponse.isSuccess());
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (baseResponse.isSuccess()) {
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            if (BooleanExtKt.isTrue(iBenefitCenterC != null ? Boolean.valueOf(iBenefitCenterC.L(str)) : null)) {
                final boolean zK = appTryAudioQualityMethod.K(str2, "audio_effect");
                IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                if (playingService == null || (userSelectAudioEffect = playingService.getUserSelectAudioEffect()) == null || (f184841a = userSelectAudioEffect.getF184841a()) == null) {
                    f184841a = "";
                }
                final String str4 = f184841a;
                IPlayingService playingService2 = IPlayingServiceKt.getPlayingService();
                if (playingService2 == null) {
                    appTryAudioQualityMethod.L(completionBlock, 0, "playing service is null");
                    return Unit.INSTANCE;
                }
                playingService2.setUserSelectAudioEffectConfig(null, str, new EffectLoadContext("jsb_update_effect", "AppTryAudioQualityMethod"), new Function1() { // from class: zg.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppTryAudioQualityMethod.z(this.f230165a, zK, str, str4, str3, iBDXBridgeContext, completionBlock, number, (SetAudioEffectResult) obj);
                    }
                });
            } else {
                HostLogger hostLogger2 = appTryAudioQualityMethod.f131247f;
                String tag2 = hostLogger2.getTag();
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag2 = lazyLogger.buildTag(tag2);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(hostLogger2.getHostName());
                        sb4.append("-> ");
                        sb4.append("user can not listen this effect(" + str + ')');
                        ALog.e(strBuildTag2, sb4.toString());
                    } else {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(hostLogger2.getHostName());
                        sb5.append("-> ");
                        sb5.append("user can not listen this effect(" + str + ')');
                        lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag2, null, sb5.toString()));
                    }
                }
                appTryAudioQualityMethod.L(completionBlock, 0, "user can not listen this effect(" + str + ')');
            }
        } else {
            HostLogger hostLogger3 = appTryAudioQualityMethod.f131247f;
            String tag3 = hostLogger3.getTag();
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag3 = lazyLogger.buildTag(tag3);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger3.getHostName());
                    sb6.append("-> ");
                    sb6.append("consume benefit fail, activityKey=" + str2);
                    ALog.e(strBuildTag3, sb6.toString());
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(hostLogger3.getHostName());
                    sb7.append("-> ");
                    sb7.append("consume benefit fail, activityKey=" + str2);
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag3, null, sb7.toString()));
                }
            }
            appTryAudioQualityMethod.L(completionBlock, 0, "consume benefit fail, activityKey=" + str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit z(final AppTryAudioQualityMethod appTryAudioQualityMethod, final boolean z11, final String str, final String str2, final String str3, final IBDXBridgeContext iBDXBridgeContext, final CompletionBlock completionBlock, final Number number, final SetAudioEffectResult setAudioEffectResult) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{appTryAudioQualityMethod, new Byte(z11 ? (byte) 1 : (byte) 0), str, str2, str3, iBDXBridgeContext, completionBlock, number, setAudioEffectResult}, (Object) null, changeQuickRedirect, true, 53917);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        BachExecutors.INSTANCE.getMainThreadExecutor().execute(new Runnable() { // from class: zg.r0
            @Override // java.lang.Runnable
            public final void run() {
                AppTryAudioQualityMethod.A(this.f230189a, setAudioEffectResult, z11, str, str2, str3, iBDXBridgeContext, completionBlock, number);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A(AppTryAudioQualityMethod appTryAudioQualityMethod, SetAudioEffectResult setAudioEffectResult, boolean z11, String str, String str2, String str3, IBDXBridgeContext iBDXBridgeContext, CompletionBlock completionBlock, Number number) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy(new Object[]{appTryAudioQualityMethod, setAudioEffectResult, new Byte(z11 ? (byte) 1 : (byte) 0), str, str2, str3, iBDXBridgeContext, completionBlock, number}, (Object) null, changeQuickRedirect, true, 53936).isSupported) {
            HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("handleEffectType(), set target effect result=" + setAudioEffectResult);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("handleEffectType(), set target effect result=" + setAudioEffectResult);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            if (setAudioEffectResult.getF150906a()) {
                if (z11) {
                    appTryAudioQualityMethod.N(str, "audio_effect", str2);
                }
                appTryAudioQualityMethod.t("effect", str3, iBDXBridgeContext, completionBlock, number, str, z11);
            } else {
                String f150907b = setAudioEffectResult.getF150907b();
                if (f150907b == null) {
                    f150907b = "切换失败，请稍后再试";
                }
                appTryAudioQualityMethod.L(completionBlock, 0, f150907b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void D(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 53914).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C(AppTryAudioQualityMethod appTryAudioQualityMethod, CompletionBlock completionBlock, String str, Throwable th2) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) appTryAudioQualityMethod, (Object) completionBlock, (Object) str, (Object) th2, (Object) null, changeQuickRedirect, true, 53918);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("key(" + str + ") join quality activity error = " + th2.getMessage());
                ALog.e(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("key(" + str + ") join quality activity error = " + th2.getMessage());
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb3.toString()));
            }
        }
        appTryAudioQualityMethod.L(completionBlock, 0, "join quality activity error");
        return Unit.INSTANCE;
    }

    private final void E(final IBDXBridgeContext iBDXBridgeContext, AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityParamModel appTryAudioQualityParamModel, final CompletionBlock<AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityResultModel> completionBlock) {
        Observable<BaseResponse> observableP;
        Observable observableIo2Main;
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iBDXBridgeContext, (Object) appTryAudioQualityParamModel, (Object) completionBlock, (Object) this, changeQuickRedirect, false, 53919).isSupported) {
            final String qualityName = appTryAudioQualityParamModel.getQualityName();
            final String activityKey = appTryAudioQualityParamModel.getActivityKey();
            final Number showAnimation = appTryAudioQualityParamModel.getShowAnimation();
            final String jumpUrl = appTryAudioQualityParamModel.getJumpUrl();
            HostLogger hostLogger = this.f131247f;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("handleQualityType start qualityName(" + qualityName + ") activityKey(" + activityKey + ") showAnimation(" + showAnimation + ") jumpUrl(" + jumpUrl + ')');
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("handleQualityType start qualityName(" + qualityName + ") activityKey(" + activityKey + ") showAnimation(" + showAnimation + ") jumpUrl(" + jumpUrl + ')');
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            if (qualityName.length() == 0) {
                HostLogger hostLogger2 = this.f131247f;
                String tag2 = hostLogger2.getTag();
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        ALog.e(lazyLogger.buildTag(tag2), hostLogger2.getHostName() + "-> qualityName is empty");
                    } else {
                        lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag2, null, hostLogger2.getHostName() + "-> qualityName is empty"));
                    }
                }
                L(completionBlock, -3, "qualityName is empty");
                return;
            }
            final AudioQuality audioQualityH = AudioQuality.INSTANCE.h(qualityName);
            if (audioQualityH == null) {
                HostLogger hostLogger3 = this.f131247f;
                String tag3 = hostLogger3.getTag();
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag2 = lazyLogger.buildTag(tag3);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(hostLogger3.getHostName());
                        sb4.append("-> ");
                        sb4.append("qualityName(" + qualityName + ") is invalid");
                        ALog.e(strBuildTag2, sb4.toString());
                    } else {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(hostLogger3.getHostName());
                        sb5.append("-> ");
                        sb5.append("qualityName(" + qualityName + ") is invalid");
                        lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag3, null, sb5.toString()));
                    }
                }
                L(completionBlock, -3, "qualityName is invalid");
                return;
            }
            if (!(activityKey.length() == 0)) {
                IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
                if (iAudioTrailCenterB == null || (observableP = iAudioTrailCenterB.p(1, activityKey)) == null || (observableIo2Main = RxExtKt.io2Main(observableP)) == null) {
                    return;
                }
                final Function1 function1 = new Function1() { // from class: zg.z0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppTryAudioQualityMethod.F(this.f230246a, audioQualityH, activityKey, completionBlock, qualityName, jumpUrl, iBDXBridgeContext, showAnimation, (BaseResponse) obj);
                    }
                };
                Consumer consumer = new Consumer() { // from class: zg.a1
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        AppTryAudioQualityMethod.H(function1, obj);
                    }
                };
                final Function1 function2 = new Function1() { // from class: zg.b1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppTryAudioQualityMethod.I(this.f230061a, completionBlock, activityKey, (Throwable) obj);
                    }
                };
                observableIo2Main.subscribe(consumer, new Consumer() { // from class: zg.c1
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        AppTryAudioQualityMethod.J(function2, obj);
                    }
                });
                return;
            }
            HostLogger hostLogger4 = this.f131247f;
            String tag4 = hostLogger4.getTag();
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.e(lazyLogger.buildTag(tag4), hostLogger4.getHostName() + "-> activityKey is empty");
                } else {
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag4, null, hostLogger4.getHostName() + "-> activityKey is empty"));
                }
            }
            L(completionBlock, -3, "activityKey is empty");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 53934).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(final AppTryAudioQualityMethod appTryAudioQualityMethod, final AudioQuality audioQuality, String str, final CompletionBlock completionBlock, final String str2, final String str3, final IBDXBridgeContext iBDXBridgeContext, final Number number, BaseResponse baseResponse) {
        String label;
        AudioQuality selectAudioQuality;
        IQueueItem currentQueueItem;
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) appTryAudioQualityMethod, (Object) audioQuality, (Object) str, (Object) completionBlock, (Object) str2, (Object) str3, (Object) iBDXBridgeContext, (Object) number, (Object) baseResponse, (Object) null, changeQuickRedirect, true, 53926);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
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
                sb2.append("key(" + str + ") join quality activity result = " + baseResponse.isSuccess());
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("key(" + str + ") join quality activity result = " + baseResponse.isSuccess());
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (baseResponse.isSuccess()) {
            IBenefitCenter iBenefitCenterC = IEntitlementServiceKt.c();
            Track track = null;
            List<AudioQuality> listP = iBenefitCenterC != null ? iBenefitCenterC.p() : null;
            if (BooleanExtKt.isTrue(listP != null ? Boolean.valueOf(listP.contains(audioQuality)) : null)) {
                final boolean zK = appTryAudioQualityMethod.K(str, GearStrategyConsts.EV_QUALITY);
                IPlayingService playingService = IPlayingServiceKt.getPlayingService();
                if (playingService == null) {
                    appTryAudioQualityMethod.L(completionBlock, 0, "playing service is null");
                    return Unit.INSTANCE;
                }
                IShadowPlayerController shadowPlayerController = playingService.getShadowPlayerController();
                if (shadowPlayerController != null && (currentQueueItem = shadowPlayerController.getCurrentQueueItem()) != null) {
                    track = PlayableExtKt.getTrack(currentQueueItem);
                }
                if (track == null || (selectAudioQuality = playingService.getSelectAudioQuality(track)) == null || (label = selectAudioQuality.getLabel()) == null) {
                    label = playingService.getStoredAudioQuality().getLabel();
                }
                final String str4 = label;
                playingService.setCurrentPlayableAudioQualityConfig(audioQuality, new Function1() { // from class: zg.q0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AppTryAudioQualityMethod.G(this.f230176a, zK, str2, str4, str3, iBDXBridgeContext, completionBlock, number, audioQuality, (SetAudioQualityResult) obj);
                    }
                });
            } else {
                HostLogger hostLogger2 = appTryAudioQualityMethod.f131247f;
                String tag2 = hostLogger2.getTag();
                if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag2 = lazyLogger.buildTag(tag2);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(hostLogger2.getHostName());
                        sb4.append("-> ");
                        sb4.append("user can not listen this quality(" + audioQuality + ')');
                        ALog.i(strBuildTag2, sb4.toString());
                    } else {
                        StringBuilder sb5 = new StringBuilder();
                        sb5.append(hostLogger2.getHostName());
                        sb5.append("-> ");
                        sb5.append("user can not listen this quality(" + audioQuality + ')');
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
                    }
                }
                appTryAudioQualityMethod.L(completionBlock, 0, "user can not listen this quality");
            }
        } else {
            appTryAudioQualityMethod.L(completionBlock, 0, "consume benefit fail, activityKey=" + str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(AppTryAudioQualityMethod appTryAudioQualityMethod, boolean z11, String str, String str2, String str3, IBDXBridgeContext iBDXBridgeContext, CompletionBlock completionBlock, Number number, AudioQuality audioQuality, SetAudioQualityResult setAudioQualityResult) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{appTryAudioQualityMethod, new Byte(z11 ? (byte) 1 : (byte) 0), str, str2, str3, iBDXBridgeContext, completionBlock, number, audioQuality, setAudioQualityResult}, (Object) null, changeQuickRedirect, true, 53916);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("handleQualityType(), set target quality result=" + setAudioQualityResult);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("handleQualityType(), set target quality result=" + setAudioQualityResult);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (setAudioQualityResult.getF166580a()) {
            if (z11) {
                appTryAudioQualityMethod.N(str, GearStrategyConsts.EV_QUALITY, str2);
            }
            appTryAudioQualityMethod.t(GearStrategyConsts.EV_QUALITY, str3, iBDXBridgeContext, completionBlock, number, audioQuality.getLabel(), z11);
        } else {
            String f166581b = setAudioQualityResult.getF166581b();
            if (f166581b == null) {
                f166581b = "切换失败，请稍后再试";
            }
            appTryAudioQualityMethod.L(completionBlock, 0, f166581b);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J(Function1 function1, Object obj) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) function1, obj, (Object) null, changeQuickRedirect, true, 53930).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(AppTryAudioQualityMethod appTryAudioQualityMethod, CompletionBlock completionBlock, String str, Throwable th2) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) appTryAudioQualityMethod, (Object) completionBlock, (Object) str, (Object) th2, (Object) null, changeQuickRedirect, true, 53922);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(hostLogger.getHostName());
                sb2.append("-> ");
                sb2.append("key(" + str + ") join quality activity error = " + th2.getMessage());
                ALog.e(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("key(" + str + ") join quality activity error = " + th2.getMessage());
                lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb3.toString()));
            }
        }
        appTryAudioQualityMethod.L(completionBlock, 0, "join quality activity error");
        return Unit.INSTANCE;
    }

    private final void t(String str, final String str2, final IBDXBridgeContext iBDXBridgeContext, final CompletionBlock<AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityResultModel> completionBlock, Number number, String str3, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null && PatchProxy.proxy(new Object[]{str, str2, iBDXBridgeContext, completionBlock, number, str3, new Byte(z11 ? (byte) 1 : (byte) 0)}, (Object) this, changeQuickRedirect, false, 53924).isSupported) {
            return;
        }
        this.f131250i = new Function0() { // from class: zg.s0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AppTryAudioQualityMethod.u(str2, this, iBDXBridgeContext, completionBlock);
            }
        };
        IHybridHost iHybridHostD = HybridSdkExtKt.d(iBDXBridgeContext);
        Fragment hostParentFragment = iHybridHostD != null ? iHybridHostD.getHostParentFragment() : null;
        BaseFragment baseFragment = hostParentFragment instanceof BaseFragment ? (BaseFragment) hostParentFragment : null;
        if (Intrinsics.areEqual((Object) number, (Object) 1) && baseFragment != null) {
            AudioQuality audioQualityH = AudioQuality.INSTANCE.h(str3);
            if (Intrinsics.areEqual(str, GearStrategyConsts.EV_QUALITY) && audioQualityH != null) {
                IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
                if (iAudioTrailCenterB != null) {
                    iAudioTrailCenterB.f(baseFragment, audioQualityH, EntitlementPanelQualityScene.FE, z11, new Function0() { // from class: zg.t0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AppTryAudioQualityMethod.v(this.f230208a);
                        }
                    });
                    return;
                }
                return;
            }
            if (Intrinsics.areEqual(str, "effect") && LoaderUtil.f61783a.e(str3)) {
                IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
                if (iAudioTrailCenterB2 != null) {
                    iAudioTrailCenterB2.o(true, baseFragment, str3, FromAction.INSTANCE.s(), null, new IAudioPromptCallback() { // from class: com.luna.biz.hybrid.method.AppTryAudioQualityMethod$doAnimAndJump$3

                        /* JADX INFO: renamed from: b, reason: collision with root package name */
                        public static ChangeQuickRedirect f131251b;

                        {
                            ChangeQuickRedirect changeQuickRedirect2 = f131251b;
                            if (changeQuickRedirect2 != null) {
                                boolean z12 = PatchProxy.proxy((Object) this.f131252a, (Object) this, changeQuickRedirect2, false, 53912).isSupported;
                            }
                        }

                        @Override // com.luna.biz.entitlement.callback.IAudioPromptCallback
                        public void c() {
                            ChangeQuickRedirect changeQuickRedirect2 = f131251b;
                            if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 53910).isSupported) {
                                this.f131252a.f131248g.onNext(Unit.INSTANCE);
                            }
                        }

                        @Override // com.luna.biz.entitlement.callback.IAudioAnimationDialogCallback
                        public void b() {
                            ChangeQuickRedirect changeQuickRedirect2 = f131251b;
                            if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 53911).isSupported) {
                                HostLogger hostLogger = this.f131252a.f131247f;
                                String tag = hostLogger.getTag();
                                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                                    if (!lazyLogger.ensureLoggerInited()) {
                                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> end anim"));
                                    } else {
                                        ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> end anim");
                                    }
                                }
                                this.f131252a.f131248g.onNext(Unit.INSTANCE);
                            }
                        }

                        @Override // com.luna.biz.entitlement.callback.IAudioAnimationDialogCallback
                        public void a() {
                            ChangeQuickRedirect changeQuickRedirect2 = f131251b;
                            if (changeQuickRedirect2 == null || !PatchProxy.proxy(this, changeQuickRedirect2, false, 53913).isSupported) {
                                HostLogger hostLogger = this.f131252a.f131247f;
                                String tag = hostLogger.getTag();
                                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                                    if (!lazyLogger.ensureLoggerInited()) {
                                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> end toast"));
                                    } else {
                                        ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> end toast");
                                    }
                                }
                                this.f131252a.f131248g.onNext(Unit.INSTANCE);
                            }
                        }
                    }, z11);
                    return;
                }
                return;
            }
        }
        this.f131248g.onNext(Unit.INSTANCE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Unit u(String str, AppTryAudioQualityMethod appTryAudioQualityMethod, IBDXBridgeContext iBDXBridgeContext, CompletionBlock completionBlock) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) appTryAudioQualityMethod, (Object) iBDXBridgeContext, (Object) completionBlock, (Object) null, changeQuickRedirect, true, 53938);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        Fragment fragment = null;
        Object[] objArr = 0;
        if (str != null) {
            HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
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
                    sb2.append("start jump url(" + str + ')');
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("start jump url(" + str + ')');
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            boolean zOpenSchema = new XHostRouterDependImpl.RouteOpenHandler(iBDXBridgeContext, fragment, 2, objArr == true ? 1 : 0).openSchema(str, MapsKt__MapsKt.emptyMap(), iBDXBridgeContext.getOwnerActivity());
            HostLogger hostLogger2 = appTryAudioQualityMethod.f131247f;
            String tag2 = hostLogger2.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger.buildTag(tag2);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("end jump url result = " + zOpenSchema);
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger2.getHostName());
                    sb5.append("-> ");
                    sb5.append("end jump url result = " + zOpenSchema);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
                }
            }
            appTryAudioQualityMethod.M(iBDXBridgeContext, completionBlock);
        } else {
            HostLogger hostLogger3 = appTryAudioQualityMethod.f131247f;
            String tag3 = hostLogger3.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag3 = lazyLogger2.buildTag(tag3);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger3.getHostName());
                    sb6.append("-> ");
                    sb6.append("start jump url(" + str + ')');
                    ALog.e(strBuildTag3, sb6.toString());
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(hostLogger3.getHostName());
                    sb7.append("-> ");
                    sb7.append("start jump url(" + str + ')');
                    lazyLogger2.addPendingLogCommand(new ErrorLogCommand(tag3, null, sb7.toString()));
                }
            }
            appTryAudioQualityMethod.M(iBDXBridgeContext, completionBlock);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(AppTryAudioQualityMethod appTryAudioQualityMethod) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) appTryAudioQualityMethod, (Object) null, changeQuickRedirect, true, 53933);
            if (patchProxyResultProxy.isSupported) {
                return (Unit) patchProxyResultProxy.result;
            }
        }
        HostLogger hostLogger = appTryAudioQualityMethod.f131247f;
        String tag = hostLogger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (!lazyLogger.ensureLoggerInited()) {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> end anim"));
            } else {
                ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> end anim");
            }
        }
        PublishSubject<Unit> publishSubject = appTryAudioQualityMethod.f131248g;
        Unit unit = Unit.INSTANCE;
        publishSubject.onNext(unit);
        return unit;
    }

    private final boolean K(String str, String str2) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) str2, (Object) this, changeQuickRedirect, false, 53931);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        HostLogger hostLogger = this.f131247f;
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
                sb2.append("isSwitcherMode activityKey = " + str + ", benefitType = " + str2);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("isSwitcherMode activityKey = " + str + ", benefitType = " + str2);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        if (Intrinsics.areEqual(str2, GearStrategyConsts.EV_QUALITY)) {
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
            HostLogger hostLogger2 = this.f131247f;
            String tag2 = hostLogger2.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger.buildTag(tag2);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger2.getHostName());
                    sb4.append("-> ");
                    sb4.append("isSwitcherMode qualityTrial = " + audioQualityTrialN);
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(hostLogger2.getHostName());
                    sb5.append("-> ");
                    sb5.append("isSwitcherMode qualityTrial = " + audioQualityTrialN);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, sb5.toString()));
                }
            }
            if (!Intrinsics.areEqual(audioQualityTrialN != null ? audioQualityTrialN.getF124537j() : null, BenefitActivityScene.SWITCHER.getValue()) || !Intrinsics.areEqual(audioQualityTrialN.getF124536i(), str)) {
                return false;
            }
            HostLogger hostLogger3 = this.f131247f;
            String tag3 = hostLogger3.getTag();
            if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.i(lazyLogger.buildTag(tag3), hostLogger3.getHostName() + "-> isSwitcherMode true");
                } else {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag3, hostLogger3.getHostName() + "-> isSwitcherMode true"));
                }
            }
            return true;
        }
        if (!Intrinsics.areEqual(str2, "audio_effect")) {
            return false;
        }
        IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
        AudioEffectTrial audioEffectTrialA = iAudioTrailCenterB2 != null ? iAudioTrailCenterB2.a() : null;
        HostLogger hostLogger4 = this.f131247f;
        String tag4 = hostLogger4.getTag();
        if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag3 = lazyLogger.buildTag(tag4);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(hostLogger4.getHostName());
                sb6.append("-> ");
                sb6.append("isSwitcherMode effectTrial = " + audioEffectTrialA);
                ALog.i(strBuildTag3, sb6.toString());
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(hostLogger4.getHostName());
                sb7.append("-> ");
                sb7.append("isSwitcherMode effectTrial = " + audioEffectTrialA);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag4, sb7.toString()));
            }
        }
        if (!Intrinsics.areEqual(audioEffectTrialA != null ? audioEffectTrialA.getF124526i() : null, BenefitActivityScene.SWITCHER.getValue()) || !Intrinsics.areEqual(audioEffectTrialA.getF124525h(), str)) {
            return false;
        }
        HostLogger hostLogger5 = this.f131247f;
        String tag5 = hostLogger5.getTag();
        if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                ALog.i(lazyLogger.buildTag(tag5), hostLogger5.getHostName() + "-> isSwitcherMode true");
            } else {
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag5, hostLogger5.getHostName() + "-> isSwitcherMode true"));
            }
        }
        return true;
    }

    private final void N(String str, String str2, String str3) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) str, (Object) str2, (Object) str3, (Object) this, changeQuickRedirect, false, 53928).isSupported) {
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            String string = null;
            PreferenceConfigData preferenceData = playingService != null ? playingService.getPreferenceData() : null;
            Integer sceneModeId = preferenceData != null ? preferenceData.getSceneModeId() : null;
            String preference = preferenceData != null ? preferenceData.getPreference() : null;
            if (LoaderUtil.f61783a.e(preference)) {
                string = preference;
            } else if (sceneModeId != null) {
                string = sceneModeId.toString();
            }
            HostLogger hostLogger = this.f131247f;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("saveSwitcherBenefitRecord benefitKey = " + str + ", benefitType = " + str2 + " switcherKey = " + string + ", preBenefitKey = " + str3);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("saveSwitcherBenefitRecord benefitKey = " + str + ", benefitType = " + str2 + " switcherKey = " + string + ", preBenefitKey = " + str3);
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
                }
            }
            SwitcherBenefitRecordKt.f(str2, str, string, str3);
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public void release() {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 53923).isSupported) {
            HostLogger hostLogger = this.f131247f;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> release"));
                } else {
                    ALog.i(lazyLogger.buildTag(tag), hostLogger.getHostName() + "-> release");
                }
            }
            PublishSubject<Unit> publishSubject = this.f131248g;
            if (publishSubject != null) {
                publishSubject.onComplete();
            }
            Disposable disposable = this.f131249h;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f131249h = null;
        }
    }

    private final void L(CompletionBlock<AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityResultModel> completionBlock, int i11, String str) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) completionBlock, i11, (Object) str, (Object) this, changeQuickRedirect, false, 53932).isSupported) {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, i11, str, null, 4, null);
            ToastUtil.showToast$default(ToastUtil.INSTANCE, Intrinsics.areEqual(str, "切换失败，请稍后再试") ? "切换失败，请稍后再试" : "限免领取失败，请稍后再试～", false, null, null, 14, null);
        }
    }

    private final void M(IBDXBridgeContext iBDXBridgeContext, CompletionBlock<AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityResultModel> completionBlock) {
        ChangeQuickRedirect changeQuickRedirect = f131246j;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iBDXBridgeContext, (Object) completionBlock, (Object) this, changeQuickRedirect, false, 53935).isSupported) {
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(AbsAppTryAudioQualityMethodIDL.AppTryAudioQualityResultModel.class)), null, 2, null);
            IHybridHost iHybridHostD = HybridSdkExtKt.d(iBDXBridgeContext);
            Fragment hostFragment = iHybridHostD != null ? iHybridHostD.getHostFragment() : null;
            BaseDialogFragment baseDialogFragment = hostFragment instanceof BaseDialogFragment ? (BaseDialogFragment) hostFragment : null;
            if (baseDialogFragment != null) {
                baseDialogFragment.dismiss();
            }
        }
    }
}
