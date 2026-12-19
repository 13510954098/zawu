package com.kugou.android.ai.dialog;

import android.content.DialogInterface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.kugou.android.ai.entity.ToneInfo;
import com.kugou.android.ai.make.IPlayStateChanged;
import com.kugou.android.ai.make.c0;
import com.kugou.android.ai.view.ReadAIMainFragment;
import com.kugou.android.app.crossplatform.bean.Type;
import com.kugou.android.common.activity.AbsBaseActivity;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.l3;
import com.kugou.common.utils.r4;
import com.qq.e.tg.playable.TADPlayableActionName;
import com.tencent.qqmusic.sword.Constants;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.tdf.script.TDFScriptConstantsKt;
import com.tencentmusic.ad.adapter.common.stat.MadReportEvent;
import com.tme.qqmusic.qmkuikly.base.KKModuleConstants;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000_\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u00018\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001a\u001a\u00020\u000b2\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00152\u0014\u0010\u0019\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00002\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000bH\u0016¢\u0006\u0004\b \u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010&\u001a\u0004\b*\u0010(R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0018\u00101\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u0010&R\u0014\u00107\u001a\u0002048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u0014\u0010;\u001a\u0002088\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R$\u0010C\u001a\u0004\u0018\u00010<8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010B¨\u0006D"}, d2 = {"Lcom/kugou/android/ai/dialog/v;", "Lcom/kugou/common/dialog/control/g;", "Lcom/kugou/android/common/delegate/DelegateFragment;", "fragment", "", "cover", "toneName", "", "toneId", "<init>", "(Lcom/kugou/android/common/delegate/DelegateFragment;Ljava/lang/String;Ljava/lang/String;I)V", "Lkotlin/i;", "X", "()V", "svar2", "M", "(Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", TDFScriptConstantsKt.SCRIPT_FUNCTION_onCreate, "(Landroid/os/Bundle;)V", "Lkotlin/Function1;", "Lcom/kugou/android/ai/entity/ToneInfo;", KKModuleConstants.HealthKitModule.KEY_SUCCESS, "", "fail", "N", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View$OnClickListener;", "listener", "Y", "(Landroid/view/View$OnClickListener;)Lcom/kugou/android/ai/dialog/v;", MadReportEvent.ACTION_SHOW, "b", "Lcom/kugou/android/common/delegate/DelegateFragment;", "getFragment", "()Lcom/kugou/android/common/delegate/DelegateFragment;", com.byazt.qam.c.f18382pr, "Ljava/lang/String;", "getCover", "()Ljava/lang/String;", "d", "getToneName", "e", "I", "getToneId", "()I", Constants.REFLECT_FIELD_FLAG, "Landroid/view/View$OnClickListener;", "onButtonClickListener", "g", "auditionHash", "Lcom/kugou/android/ai/entity/b;", "h", "Lcom/kugou/android/ai/entity/b;", "tryListen", "com/kugou/android/ai/dialog/v$a", "i", "Lcom/kugou/android/ai/dialog/v$a;", "tryListenStateChanged", "Landroid/widget/ImageView;", "j", "Landroid/widget/ImageView;", "Q", "()Landroid/widget/ImageView;", "setPlayIv", "(Landroid/widget/ImageView;)V", "playIv", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class v extends com.kugou.common.dialog.control.g {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final DelegateFragment fragment;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String cover;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final String toneName;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final int toneId;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private View.OnClickListener onButtonClickListener;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String auditionHash;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final com.kugou.android.ai.entity.b tryListen;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final a tryListenStateChanged;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ImageView playIv;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/kugou/android/ai/dialog/v$a", "Lcom/kugou/android/ai/make/IPlayStateChanged;", "", Type.state, "Lkotlin/i;", "v7", "(I)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements IPlayStateChanged {
        a() {
        }

        @Override // com.kugou.android.ai.make.IPlayStateChanged
        public void v7(int state) {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(Integer.valueOf(state), this, 195274984453649L).isSupported) {
                if (state == 1 || state == 2 || state == 6) {
                    ImageView imageViewQ = v.this.Q();
                    if (imageViewQ != null) {
                        imageViewQ.setTag(R.id.tag_bind_data, Integer.valueOf(nl.g.kg_ai_try_listen_pause));
                    }
                    ImageView imageViewQ2 = v.this.Q();
                    if (imageViewQ2 != null) {
                        imageViewQ2.setImageResource(nl.g.kg_ai_try_listen_pause);
                        return;
                    }
                    return;
                }
                ImageView imageViewQ3 = v.this.Q();
                if (imageViewQ3 != null) {
                    imageViewQ3.setTag(R.id.tag_bind_data, Integer.valueOf(nl.g.kg_ai_try_listen_play));
                }
                ImageView imageViewQ4 = v.this.Q();
                if (imageViewQ4 != null) {
                    imageViewQ4.setImageResource(nl.g.kg_ai_try_listen_play);
                }
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public v(@NotNull DelegateFragment fragment, @NotNull String cover, @NotNull String toneName, int i11) {
        kotlin.jvm.internal.k.g(fragment, "fragment");
        kotlin.jvm.internal.k.g(cover, "cover");
        kotlin.jvm.internal.k.g(toneName, "toneName");
        AbsBaseActivity context = fragment.getContext();
        kotlin.jvm.internal.k.d(context);
        super(context, R.style.PopDialogTheme);
        this.fragment = fragment;
        this.cover = cover;
        this.toneName = toneName;
        this.toneId = i11;
        this.auditionHash = "";
        com.kugou.android.ai.entity.b bVar = new com.kugou.android.ai.entity.b();
        bVar.g(i11);
        bVar.f(cover);
        bVar.h(toneName);
        this.tryListen = bVar;
        this.tryListenStateChanged = new a();
    }

    private final void M(String svar2) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(svar2, this, 195094595824151L).isSupported) {
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821044, "click").a("type", "1").a("svar1", String.valueOf(this.toneId)).a("svar2", svar2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i O(v vVar, Function1 function1, ToneInfo it) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(vVar, function1, it, null, 195124660595734L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy3Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(it, "it");
        String audition_hash = it.getAudition_hash();
        vVar.auditionHash = audition_hash;
        vVar.tryListen.c(audition_hash);
        if (function1 != null) {
            function1.invoke(it);
        }
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i P(Function1 function1, Throwable it) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(function1, it, null, 195128955563031L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy2Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(it, "it");
        if (function1 != null) {
            function1.invoke(it);
        }
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R(v vVar, DialogInterface dialogInterface) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(vVar, dialogInterface, null, 195098890791952L).isSupported) {
            c0 c0Var = c0.INSTANCE;
            c0Var.A(vVar.tryListenStateChanged);
            c0Var.B();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void S(final v vVar, View view) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(vVar, view, null, 195111775693843L).isSupported) {
            if (TextUtils.isEmpty(vVar.auditionHash)) {
                vVar.N(new Function1() { // from class: com.kugou.android.ai.dialog.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return v.T(this.f32189b, (ToneInfo) obj);
                    }
                }, new Function1() { // from class: com.kugou.android.ai.dialog.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return v.U(this.f32190b, (Throwable) obj);
                    }
                });
            } else {
                vVar.X();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i T(v vVar, ToneInfo it) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(vVar, it, null, 195103185759249L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy2Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(it, "it");
        vVar.auditionHash = it.getAudition_hash();
        vVar.X();
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i U(v vVar, Throwable it) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(vVar, it, null, 195107480726546L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy2Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(it, "it");
        r4.j(vVar.getContext(), "网络异常，请稍后再试");
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void V(v vVar, View view) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(vVar, view, null, 195116070661140L).isSupported) {
            Bundle bundle = new Bundle();
            bundle.putInt("KEY_PAGE_ID", 3);
            bundle.putInt("KEY_TONE_ID", vVar.toneId);
            bundle.putInt("KEY_SOURCE", 2);
            com.kugou.common.base.i.n(ReadAIMainFragment.class, bundle);
            View.OnClickListener onClickListener = vVar.onButtonClickListener;
            if (onClickListener != null) {
                onClickListener.onClick(view);
            }
            vVar.M("1");
            vVar.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(v vVar, View view) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(vVar, view, null, 195120365628437L).isSupported) {
            vVar.M("2");
            vVar.dismiss();
        }
    }

    private final void X() {
        if ((SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 195081710922260L).isSupported) && SystemUtils.D(KGCommonApplication.getContext())) {
            ImageView imageView = this.playIv;
            if (imageView != null ? kotlin.jvm.internal.k.b(imageView.getTag(R.id.tag_bind_data), Integer.valueOf(nl.g.kg_ai_try_listen_pause)) : false) {
                M("4");
            } else {
                M("3");
            }
            c0 c0Var = c0.INSTANCE;
            c0Var.i(this.tryListenStateChanged);
            c0Var.s(this.tryListen, this.fragment);
        }
    }

    public final void N(@Nullable final Function1<? super ToneInfo, kotlin.i> success, @Nullable final Function1<? super Throwable, kotlin.i> fail) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(success, fail, this, 195086005889557L).isSupported) {
            com.kugou.android.app.home.channel.detailpage.ai.n.INSTANCE.g(this.toneId, new Function1() { // from class: com.kugou.android.ai.dialog.t
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return v.O(this.f32191b, success, (ToneInfo) obj);
                }
            }, new Function1() { // from class: com.kugou.android.ai.dialog.u
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return v.P(fail, (Throwable) obj);
                }
            });
        }
    }

    @Nullable
    public final ImageView Q() {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 195068826020369L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (ImageView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.playIv;
    }

    @NotNull
    public final v Y(@Nullable View.OnClickListener listener) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(listener, this, 195090300856854L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (v) swordProxyResultProxy1Arg.result;
            }
        }
        this.onButtonClickListener = listener;
        return this;
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(savedInstanceState, this, 195077415954963L).isSupported) {
            super.onCreate(savedInstanceState);
            setContentView(nl.l.dialog_ai_timbre_made);
            N(null, null);
            setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.kugou.android.ai.dialog.n
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    v.R(this.f32185b, dialogInterface);
                }
            });
            ImageView imageView = (ImageView) findViewById(nl.i.cover);
            this.playIv = (ImageView) findViewById(nl.i.play);
            com.bumptech.glide.k.z(getContext()).q(this.cover).j(imageView);
            l3.k().j(25).a(Color.parseColor("#FFEFF5FC")).p(findViewById(nl.i.background_layout));
            l3.k().j(55).a(Color.parseColor("#4C000000")).p(this.playIv);
            l3.k().j(25).b(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{Color.parseColor("#FFB4C3DF"), Color.parseColor("#00AABCD8")}).p(findViewById(nl.i.background_mask));
            ImageView imageView2 = this.playIv;
            if (imageView2 != null) {
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.ai.dialog.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        v.S(this.f32186b, view);
                    }
                });
            }
            findViewById(nl.i.button).setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.ai.dialog.p
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    v.V(this.f32187b, view);
                }
            });
            findViewById(nl.i.close).setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.ai.dialog.q
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    v.W(this.f32188b, view);
                }
            });
        }
    }

    @Override // com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, android.app.Dialog
    public void show() {
        super.show();
        com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821043, TADPlayableActionName.EXPOSURE).a("type", "1").a("svar1", String.valueOf(this.toneId)));
    }
}
