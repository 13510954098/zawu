package com.kugou.android.app.player.liyintrial;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import com.kugou.android.app.ads.PlayerAdsManager;
import com.kugou.android.app.crossplatform.bean.Type;
import com.kugou.android.app.eq.entity.ViperCurrAttribute;
import com.kugou.android.app.player.song.base.BaseSPlayerView;
import com.kugou.android.app.player.song.base.ISProvider;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.common.base.AbsFrameworkActivity;
import com.kugou.common.base.ViewPagerFrameworkDelegate;
import com.kugou.common.useraccount.entity.p0;
import com.kugou.common.useraccount.protocol.t1;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.widget.base.NavigationBarCompat;
import com.kugou.framework.musicfees.d1;
import com.kugou.framework.musicfees.feefront.FeeFrontInterceptDialogUtils;
import com.kugou.hippy.controller.pag.KSHippyPAGConst;
import com.tencent.ams.dsdk.core.hippy.DKHippyEvent;
import com.tencent.mtt.hippy.dom.node.NodeProps;
import com.tencent.qqmusic.sword.Constants;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tme.fireeye.lib.base.db.table.KeyValueTable;
import de.greenrobot.event.EventBus;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\nJ%\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\b0\u001eH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u000f\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b#\u0010\nJ\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\bH\u0016¢\u0006\u0004\b&\u0010\nJ\u000f\u0010'\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010\nJ\u000f\u0010(\u001a\u00020\bH\u0016¢\u0006\u0004\b(\u0010\nJ\u0017\u0010*\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u001cH\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\bH\u0016¢\u0006\u0004\b,\u0010\nJ\u000f\u0010-\u001a\u00020\bH\u0016¢\u0006\u0004\b-\u0010\nJ\u0019\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J\u0015\u00104\u001a\u00020\b2\u0006\u00103\u001a\u000202¢\u0006\u0004\b4\u00105J\u0015\u00104\u001a\u00020\b2\u0006\u00103\u001a\u000206¢\u0006\u0004\b4\u00107J\u0015\u00104\u001a\u00020\b2\u0006\u00103\u001a\u000208¢\u0006\u0004\b4\u00109J#\u0010=\u001a\u00020\b2\u0006\u0010;\u001a\u00020:2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020\b0\u001e¢\u0006\u0004\b=\u0010>J\u0015\u0010?\u001a\u00020\b2\u0006\u0010;\u001a\u00020:¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010\nJ\u000f\u0010B\u001a\u00020\bH\u0016¢\u0006\u0004\bB\u0010\nJ\u0017\u0010D\u001a\u00020\b2\u0006\u0010C\u001a\u00020\u001cH\u0016¢\u0006\u0004\bD\u0010+J\u0019\u00104\u001a\u00020\b2\n\u00103\u001a\u0006\u0012\u0002\b\u00030E¢\u0006\u0004\b4\u0010FJ\u000f\u0010G\u001a\u00020\bH\u0016¢\u0006\u0004\bG\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010J\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010IR\u0018\u0010N\u001a\u0004\u0018\u00010K8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0016\u0010Q\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0016\u0010R\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010PR\u0016\u0010T\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010PR,\u0010[\u001a\u001a\u0012\u0004\u0012\u00020V\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020X\u0012\u0004\u0012\u00020\u001c0W0U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0016\u0010]\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010\\R\u0016\u0010_\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010\\R\u0016\u0010c\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0014\u0010g\u001a\u00020d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\be\u0010f¨\u0006h"}, d2 = {"Lcom/kugou/android/app/player/liyintrial/f0;", "Lcom/kugou/android/app/player/song/base/BaseSPlayerView;", "Landroid/view/ViewGroup;", "contentView", "Lcom/kugou/android/app/player/song/base/ISProvider;", "provider", "<init>", "(Landroid/view/ViewGroup;Lcom/kugou/android/app/player/song/base/ISProvider;)V", "Lkotlin/i;", "m0", "()V", "Lcom/kugou/android/app/player/liyintrial/b;", Type.state, "K0", "(Lcom/kugou/android/app/player/liyintrial/b;)V", "", "seconds", "", "B0", "(I)Ljava/lang/String;", "C0", "U0", "O0", "()I", "root", "j0", "(Landroid/view/ViewGroup;)V", "f0", "", "expanding", "Lkotlin/Function0;", "onEnd", "d0", "(ZLkotlin/jvm/functions/Function0;)V", "i0", "g0", "h0", "initView", DKHippyEvent.EVENT_RESUME, "onPause", "R", "isVisibleToUser", "setUserVisibleHint", "(Z)V", "i", Constants.REFLECT_FIELD_FLAG, "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Let/k;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "(Let/k;)V", "Lcom/kugou/common/useraccount/entity/z;", "(Lcom/kugou/common/useraccount/entity/z;)V", "Lcom/kugou/common/useraccount/entity/p0;", "(Lcom/kugou/common/useraccount/entity/p0;)V", "", "text", NodeProps.ON_CLICK, "D0", "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function0;)V", "S0", "(Ljava/lang/CharSequence;)V", "onSkinAllChanged", "l", "whenQueueChanged", "b", "Lp8/o;", "(Lp8/o;)V", "onDestroy", "e", "Landroid/view/ViewGroup;", "bubble", "Landroid/animation/ValueAnimator;", "g", "Landroid/animation/ValueAnimator;", "animator", "h", "Z", "initialized", "destroyed", "j", "closing", "", "Landroid/view/View;", "Lkotlin/Pair;", "", KeyValueTable.COLUMN_KEY, "Ljava/util/Map;", "coveredViews", "Ljava/lang/String;", "displayedSessionKey", "m", "buyPrice", "", "n", "J", "priceRequestedUserId", "Ljava/lang/Runnable;", "o", "Ljava/lang/Runnable;", "trialUiAction", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerLiyinTrialTouchpointView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerLiyinTrialTouchpointView.kt\ncom/kugou/android/app/player/liyintrial/PlayerLiyinTrialTouchpointView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,449:1\n1#2:450\n13493#3,2:451\n216#4,2:453\n*S KotlinDebug\n*F\n+ 1 PlayerLiyinTrialTouchpointView.kt\ncom/kugou/android/app/player/liyintrial/PlayerLiyinTrialTouchpointView\n*L\n385#1:451,2\n412#1:453,2\n*E\n"})
public final class f0 extends BaseSPlayerView {

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ViewGroup contentView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ViewGroup bubble;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ValueAnimator animator;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private boolean destroyed;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean closing;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Map<View, Pair<Float, Boolean>> coveredViews;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String displayedSessionKey;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String buyPrice;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long priceRequestedUserId;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Runnable trialUiAction;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kugou/android/app/player/liyintrial/f0$a", "Landroid/animation/AnimatorListenerAdapter;", "Landroid/animation/Animator;", "animation", "Lkotlin/i;", KSHippyPAGConst.Callback.Event.ON_ANIMATION_END, "(Landroid/animation/Animator;)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends AnimatorListenerAdapter {
        final /* synthetic */ Function0<kotlin.i> $onEnd;
        final /* synthetic */ ViewGroup $root;

        a(ViewGroup viewGroup, Function0<kotlin.i> function0) {
            this.$root = viewGroup;
            this.$onEnd = function0;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animation) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(animation, this, 30644592113166L).isSupported) {
                kotlin.jvm.internal.k.g(animation, "animation");
                if (f0.this.bubble == this.$root) {
                    this.$onEnd.invoke();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(@NotNull ViewGroup contentView, @NotNull ISProvider provider) {
        super(provider);
        kotlin.jvm.internal.k.g(contentView, "contentView");
        kotlin.jvm.internal.k.g(provider, "provider");
        this.contentView = contentView;
        this.coveredViews = new LinkedHashMap();
        this.displayedSessionKey = "";
        this.buyPrice = "";
        this.priceRequestedUserId = -1L;
        this.trialUiAction = new Runnable() { // from class: com.kugou.android.app.player.liyintrial.a0
            @Override // java.lang.Runnable
            public final void run() {
                f0.P0(this.f57250b);
            }
        };
    }

    private final String B0(int seconds) {
        String str;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(seconds), this, 30017526878732L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        Resources resources = getContext().getResources();
        kotlin.jvm.internal.k.f(resources, "getResources(...)");
        String strB = e.b(resources, seconds);
        if (kotlin.text.o.n0(this.buyPrice) || this.priceRequestedUserId != hx.a.V0()) {
            str = "";
        } else {
            str = "¥" + this.buyPrice;
        }
        String string = getContext().getString(nl.n.liyin_touchpoint_remaining, strB, str);
        kotlin.jvm.internal.k.f(string, "getString(...)");
        return string;
    }

    private final void C0() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30021821846029L).isSupported) && this.initialized && !this.destroyed && F().k0() && e.a().f()) {
            long jV0 = hx.a.V0();
            String strE = d1.E();
            if (strE == null) {
                strE = "";
            }
            this.buyPrice = strE;
            if (this.priceRequestedUserId == jV0) {
                return;
            }
            this.priceRequestedUserId = jV0;
            new t1().c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsets F0(f0 f0Var, View view, WindowInsets insets) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(f0Var, view, insets, null, 30116311128075L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (WindowInsets) swordProxyResultProxy3Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(view, "view");
        kotlin.jvm.internal.k.g(insets, "insets");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.k.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int iO0 = f0Var.O0();
        if (layoutParams2.bottomMargin != iO0) {
            layoutParams2.bottomMargin = iO0;
            view.setLayoutParams(layoutParams2);
        }
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G0(Function0 function0, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(function0, view, null, 30120606095372L).isSupported) {
            function0.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i J0(ViewGroup viewGroup) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(viewGroup, null, 30124901062669L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy1Arg.result;
            }
        }
        viewGroup.setEnabled(true);
        return kotlin.i.INSTANCE;
    }

    private final void K0(final LiyinTrialItemState state) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(state, this, 30013231911435L).isSupported) {
            D0(B0(state.b()), new Function0() { // from class: com.kugou.android.app.player.liyintrial.y
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f0.L0(state, this);
                }
            });
            ViewGroup viewGroup = this.bubble;
            if (viewGroup == null) {
                return;
            }
            this.displayedSessionKey = state.c();
            viewGroup.findViewById(nl.i.liyin_touchpoint_close).setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liyintrial.z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f0.N0(state, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i L0(LiyinTrialItemState liyinTrialItemState, f0 f0Var) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(liyinTrialItemState, f0Var, null, 30107721193481L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy2Arg.result;
            }
        }
        LiyinTrialItemState liyinTrialItemStateA = e.a();
        if (liyinTrialItemStateA.f() && kotlin.jvm.internal.k.b(liyinTrialItemStateA.c(), liyinTrialItemState.c()) && !com.kugou.android.app.eq.utils.a.d()) {
            int iD = d.INSTANCE.d(liyinTrialItemState.c());
            a2.D("LiyinTrialH5", "拉起试听中H5 sourceId=" + iD + " url=https://activity.kugou.com/prepay/v-bb9de25f/privilege.html?action=effect");
            FeeFrontInterceptDialogUtils.h(f0Var.getContext(), "https://activity.kugou.com/prepay/v-bb9de25f/privilege.html?action=effect", iD, 1);
        }
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void N0(LiyinTrialItemState liyinTrialItemState, f0 f0Var, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(liyinTrialItemState, f0Var, view, null, 30112016160778L).isSupported) {
            if (kotlin.jvm.internal.k.b(e.a().c(), liyinTrialItemState.c())) {
                d.INSTANCE.q(liyinTrialItemState.c());
            }
            f0Var.h0();
        }
    }

    private final int O0() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30047591650315L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        int iE = NavigationBarCompat.e(this.contentView);
        int[] iArr = new int[2];
        this.contentView.getLocationInWindow(iArr);
        return SystemUtils.R(8.0f) + kotlin.ranges.a.j(((iArr[1] + this.contentView.getHeight()) - this.contentView.getPaddingBottom()) - (this.contentView.getRootView().getHeight() - iE), 0, iE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P0(f0 f0Var) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(f0Var, null, 30103426226184L).isSupported) {
            f0Var.m0();
        }
    }

    private final void U0() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30026116813326L).isSupported) && !this.destroyed && this.priceRequestedUserId == hx.a.V0()) {
            String strE = d1.E();
            if (strE == null) {
                strE = "";
            }
            this.buyPrice = strE;
            m0();
        }
    }

    private final void d0(boolean expanding, Function0<kotlin.i> onEnd) {
        ViewGroup viewGroup;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(Boolean.valueOf(expanding), onEnd, this, 30064771519503L).isSupported) && (viewGroup = this.bubble) != null) {
            g0();
            viewGroup.setEnabled(false);
            final View viewFindViewById = viewGroup.findViewById(nl.i.liyin_touchpoint_background);
            final View viewFindViewById2 = viewGroup.findViewById(nl.i.liyin_touchpoint_content);
            final int measuredWidth = viewGroup.getMeasuredWidth();
            final int iMin = Math.min(viewFindViewById.getLayoutParams().height, measuredWidth);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(expanding ? 0.0f : 1.0f, expanding ? 1.0f : 0.0f);
            valueAnimatorOfFloat.setDuration(expanding ? 450L : 250L);
            valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
            valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kugou.android.app.player.liyintrial.e0
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    f0.e0(viewFindViewById, viewFindViewById2, iMin, measuredWidth, valueAnimator);
                }
            });
            valueAnimatorOfFloat.addListener(new a(viewGroup, onEnd));
            valueAnimatorOfFloat.start();
            this.animator = valueAnimatorOfFloat;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e0(View view, View view2, int i11, int i12, ValueAnimator animation) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy5Arg(view, view2, Integer.valueOf(i11), Integer.valueOf(i12), animation, null, 30129196029966L).isSupported) {
            kotlin.jvm.internal.k.g(animation, "animation");
            Object animatedValue = animation.getAnimatedValue();
            kotlin.jvm.internal.k.e(animatedValue, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) animatedValue).floatValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = (int) (i11 + ((i12 - i11) * fFloatValue));
            view.setLayoutParams(layoutParams);
            view.setAlpha(fFloatValue);
            view2.setAlpha(kotlin.ranges.a.i((fFloatValue - 0.25f) / 0.75f, 0.0f, 1.0f));
        }
    }

    private final void f0() {
        ViewGroup viewGroup;
        Drawable drawableMutate;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30060476552206L).isSupported) && (viewGroup = this.bubble) != null) {
            boolean z11 = F().getHostType() == 11 || com.kugou.android.app.player.liquid.q.j();
            int i11 = z11 ? -855638017 : -9340798;
            View viewFindViewById = viewGroup.findViewById(nl.i.liyin_touchpoint_background);
            Drawable drawable = getContext().getDrawable(nl.g.lq_player_tip_bg);
            Drawable drawable2 = null;
            Drawable drawableMutate2 = drawable != null ? drawable.mutate() : null;
            GradientDrawable gradientDrawable = drawableMutate2 instanceof GradientDrawable ? (GradientDrawable) drawableMutate2 : null;
            if (gradientDrawable != null) {
                gradientDrawable.setColor(z11 ? 872415231 : -1);
            } else {
                gradientDrawable = null;
            }
            viewFindViewById.setBackground(gradientDrawable);
            Drawable drawable3 = getContext().getDrawable(nl.g.ic_title_22arrowright_five);
            if (drawable3 != null && (drawableMutate = drawable3.mutate()) != null) {
                drawableMutate.setTint(i11);
                drawable2 = drawableMutate;
            }
            ((ImageView) viewGroup.findViewById(nl.i.liyin_touchpoint_arrow)).setImageDrawable(drawable2);
            ((ImageView) viewGroup.findViewById(nl.i.liyin_touchpoint_close)).setColorFilter(i11);
            ((TextView) viewGroup.findViewById(nl.i.liyin_touchpoint_text)).setTextColor(i11);
        }
    }

    private final void g0() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30077656421898L).isSupported) {
            ValueAnimator valueAnimator = this.animator;
            if (valueAnimator != null) {
                valueAnimator.removeAllListeners();
            }
            ValueAnimator valueAnimator2 = this.animator;
            if (valueAnimator2 != null) {
                valueAnimator2.removeAllUpdateListeners();
            }
            ValueAnimator valueAnimator3 = this.animator;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            this.animator = null;
        }
    }

    private final void h0() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30081951389195L).isSupported) {
            g0();
            ViewGroup viewGroup = this.bubble;
            if (viewGroup != null) {
                viewGroup.setOnClickListener(null);
                ViewParent parent = viewGroup.getParent();
                ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup2 != null) {
                    viewGroup2.removeView(viewGroup);
                }
            }
            this.bubble = null;
            this.displayedSessionKey = "";
            for (Map.Entry<View, Pair<Float, Boolean>> entry : this.coveredViews.entrySet()) {
                View key = entry.getKey();
                Pair<Float, Boolean> value = entry.getValue();
                key.setEnabled(value.getSecond().booleanValue());
                key.setAlpha(value.getFirst().floatValue());
            }
            this.coveredViews.clear();
            this.closing = false;
        }
    }

    private final void i0() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30073361454601L).isSupported) {
            for (int i11 : F().getHostType() == 1 ? new int[]{nl.i.kg_player_song_comment_layout, nl.i.kg_player_free_vip_bottom_tip_text, nl.i.kg_player_bottom_vip_tip_after_fav_layout} : new int[]{nl.i.kg_player_free_vip_bottom_tip_text, nl.i.kg_player_bottom_vip_tip_after_fav_layout}) {
                View viewFindViewById = this.contentView.findViewById(i11);
                if (viewFindViewById != null) {
                    this.coveredViews.put(viewFindViewById, kotlin.f.a(Float.valueOf(viewFindViewById.getAlpha()), Boolean.valueOf(viewFindViewById.isEnabled())));
                    viewFindViewById.setEnabled(false);
                    viewFindViewById.setAlpha(0.0f);
                }
            }
        }
    }

    private final void j0(ViewGroup root) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(root, this, 30056181584909L).isSupported) {
            TextView textView = (TextView) root.findViewById(nl.i.liyin_touchpoint_text);
            textView.setSingleLine(true);
            textView.setEllipsize(null);
            textView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            int iMax = Math.max(((int) Math.ceil(Layout.getDesiredWidth(textView.getText(), textView.getPaint()))) + textView.getCompoundPaddingLeft() + textView.getCompoundPaddingRight(), textView.getMeasuredWidth()) + SystemUtils.R(2.0f);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = iMax;
            textView.setLayoutParams(layoutParams);
            textView.measure(View.MeasureSpec.makeMeasureSpec(iMax, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            View viewFindViewById = root.findViewById(nl.i.liyin_touchpoint_background);
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            int iMax2 = Math.max(SystemUtils.R(27.0f), textView.getMeasuredHeight() + SystemUtils.R(3.0f));
            layoutParams2.height = iMax2;
            layoutParams2.width = iMax2;
            viewFindViewById.setLayoutParams(layoutParams2);
            int iMax3 = Math.max(SystemUtils.R(40.0f), viewFindViewById.getLayoutParams().height + SystemUtils.R(8.0f));
            root.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(iMax3, 1073741824));
            root.measure(View.MeasureSpec.makeMeasureSpec(root.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iMax3, 1073741824));
        }
    }

    private final void m0() {
        DelegateFragment fragment;
        AbsFrameworkActivity activity;
        ViewPagerFrameworkDelegate delegate;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30008936944138L).isSupported) {
            this.contentView.removeCallbacks(this.trialUiAction);
            if (this.initialized && !this.destroyed && F().k0()) {
                LiyinTrialItemState liyinTrialItemStateA = e.a();
                boolean z11 = false;
                boolean z12 = this.contentView.isShown() && this.contentView.hasWindowFocus() && this.contentView.isLaidOut() && this.contentView.getWidth() > 0 && (fragment = F().getFragment()) != null && fragment.isOnStackTop() && !(((activity = F().getActivity()) != null && (delegate = activity.getDelegate()) != null && delegate.H0()) || F().a() || PlayerLiyinTrialGuideView.INSTANCE.isShowing(F()) || PlayerAdsManager.INSTANCE.G());
                if (liyinTrialItemStateA.f() && !kotlin.jvm.internal.k.b(liyinTrialItemStateA.c(), d.INSTANCE.h())) {
                    z11 = true;
                }
                if (z12 && z11 && !com.kugou.android.app.eq.utils.a.d()) {
                    if (this.bubble != null && !kotlin.jvm.internal.k.b(this.displayedSessionKey, liyinTrialItemStateA.c())) {
                        h0();
                    }
                    if (!this.closing) {
                        if (this.bubble == null) {
                            K0(liyinTrialItemStateA);
                        } else {
                            S0(B0(liyinTrialItemStateA.b()));
                        }
                    }
                } else {
                    h0();
                }
                this.contentView.postDelayed(this.trialUiAction, z11 ? 250L : 1000L);
            }
        }
    }

    public final void D0(@NotNull CharSequence text, @NotNull final Function0<kotlin.i> onClick) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(text, onClick, this, 30043296683018L).isSupported) {
            kotlin.jvm.internal.k.g(text, "text");
            kotlin.jvm.internal.k.g(onClick, "onClick");
            if (!this.initialized || this.destroyed || !F().k0() || !this.contentView.isShown() || F().a() || PlayerLiyinTrialGuideView.INSTANCE.isShowing(F()) || PlayerAdsManager.INSTANCE.G() || this.contentView.getWidth() <= 0) {
                return;
            }
            h0();
            View viewInflate = LayoutInflater.from(getContext()).inflate(nl.l.kg_player_liyin_trial_touchpoint, this.contentView, false);
            kotlin.jvm.internal.k.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            final ViewGroup viewGroup = (ViewGroup) viewInflate;
            View viewFindViewById = this.contentView.findViewById(nl.i.player_full_ad_view);
            viewGroup.setTranslationZ((Math.max(viewGroup.getZ(), viewFindViewById != null ? viewFindViewById.getZ() : 0.0f) + 1.0f) - viewGroup.getElevation());
            this.bubble = viewGroup;
            ((TextView) viewGroup.findViewById(nl.i.liyin_touchpoint_text)).setText(text);
            f0();
            j0(viewGroup);
            ViewGroup viewGroup2 = this.contentView;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight(), 81);
            layoutParams.bottomMargin = O0();
            kotlin.i iVar = kotlin.i.INSTANCE;
            viewGroup2.addView(viewGroup, layoutParams);
            viewGroup.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: com.kugou.android.app.player.liyintrial.b0
                @Override // android.view.View.OnApplyWindowInsetsListener
                public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                    return f0.F0(this.f57256a, view, windowInsets);
                }
            });
            viewGroup.requestApplyInsets();
            i0();
            viewGroup.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liyintrial.c0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    f0.G0(onClick, view);
                }
            });
            d0(true, new Function0() { // from class: com.kugou.android.app.player.liyintrial.d0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return f0.J0(viewGroup);
                }
            });
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void R() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 29987462107149L).isSupported) {
            onPause();
        }
    }

    public final void S0(@NotNull CharSequence text) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(text, this, 30051886617612L).isSupported) {
            kotlin.jvm.internal.k.g(text, "text");
            ViewGroup viewGroup = this.bubble;
            if (viewGroup == null || this.closing || kotlin.jvm.internal.k.b(((TextView) viewGroup.findViewById(nl.i.liyin_touchpoint_text)).getText().toString(), text.toString())) {
                return;
            }
            g0();
            ((TextView) viewGroup.findViewById(nl.i.liyin_touchpoint_text)).setText(text);
            j0(viewGroup);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = viewGroup.getMeasuredWidth();
            layoutParams.height = viewGroup.getMeasuredHeight();
            viewGroup.setLayoutParams(layoutParams);
            View viewFindViewById = viewGroup.findViewById(nl.i.liyin_touchpoint_background);
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById.getLayoutParams();
            layoutParams2.width = viewGroup.getMeasuredWidth();
            viewFindViewById.setLayoutParams(layoutParams2);
            viewFindViewById.setAlpha(1.0f);
            viewGroup.findViewById(nl.i.liyin_touchpoint_content).setAlpha(1.0f);
            viewGroup.setEnabled(true);
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void b(boolean whenQueueChanged) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(whenQueueChanged), this, 30090541323789L).isSupported) {
            i();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerMode
    public void f() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30000347009544L).isSupported) {
            i();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerMode
    public void i() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 29996052041743L).isSupported) {
            h0();
            m0();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void initView() {
        if (this.initialized || this.destroyed) {
            return;
        }
        this.initialized = true;
        EventBus.getDefault().register(this);
        onResume();
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void l() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30086246356492L).isSupported) {
            onPause();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void onConfigurationChanged(@Nullable Configuration newConfig) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(newConfig, this, 30004641976841L).isSupported) {
            i();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onDestroy() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30099131258383L).isSupported) {
            this.destroyed = true;
            onPause();
            if (this.initialized) {
                EventBus.getDefault().unregister(this);
            }
            this.initialized = false;
        }
    }

    public final void onEventMainThread(@NotNull et.k event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 30030411780623L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            U0();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onPause() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 29983167139852L).isSupported) {
            this.contentView.removeCallbacks(this.trialUiAction);
            h0();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onResume() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 29978872172555L).isSupported) {
            C0();
            m0();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void onSkinAllChanged() {
        f0();
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void setUserVisibleHint(boolean isVisibleToUser) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(isVisibleToUser), this, 29991757074446L).isSupported) && !isVisibleToUser) {
            onPause();
        }
    }

    public final void onEventMainThread(@NotNull com.kugou.common.useraccount.entity.z event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 30034706748424L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            U0();
        }
    }

    public final void onEventMainThread(@NotNull p0 event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 30039001715721L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            U0();
        }
    }

    public final void onEventMainThread(@NotNull p8.o<?> event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 30094836291086L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            T t11 = event.f163971c;
            ViperCurrAttribute viperCurrAttribute = t11 instanceof ViperCurrAttribute ? (ViperCurrAttribute) t11 : null;
            if (event.f163970b && viperCurrAttribute != null && viperCurrAttribute.h0() == -16) {
                C0();
                m0();
            }
        }
    }
}
