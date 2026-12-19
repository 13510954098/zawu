package com.kugou.android.ai.make;

import android.os.RemoteException;
import androidx.exifinterface.media.ExifInterface;
import com.kugou.android.ai.entity.AIMaterielSongEntity;
import com.kugou.android.ai.entity.IPlayable;
import com.kugou.android.ai.entity.ISeekTryListen;
import com.kugou.android.ai.entity.ITryListen;
import com.kugou.android.app.crossplatform.bean.Type;
import com.kugou.android.app.virtualmodel.util.RetrofitHttpRequest;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.common.utils.d2;
import com.kugou.common.utils.f4;
import com.kugou.common.utils.q4;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.tencent.qqmusic.sword.Constants;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.tdf.TDFCSSConstants;
import com.tme.fireeye.lib.base.db.table.KeyValueTable;
import com.tme.qqmusic.qmkuikly.base.KKModuleConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.Observable;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.functions.Action1;
import rx.functions.Func1;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0006\n\u0002\b\u0006*\u0002BH\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\r\u0010\fJ\u001f\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010\u0003J\r\u0010$\u001a\u00020\u0006¢\u0006\u0004\b$\u0010\u0003R0\u0010)\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004`&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00109\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R$\u0010>\u001a\u0012\u0012\u0004\u0012\u00020\t0:j\b\u0012\u0004\u0012\u00020\t`;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010/R\u0016\u0010A\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u00108R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010K¨\u0006M"}, d2 = {"Lcom/kugou/android/ai/make/c0;", "", "<init>", "()V", "", "url", "Lkotlin/i;", "u", "(Ljava/lang/String;)V", "Lcom/kugou/android/ai/make/IPlayStateChanged;", "listener", "i", "(Lcom/kugou/android/ai/make/IPlayStateChanged;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "", Type.state, "", "isSecondPlayer", "q", "(IZ)V", "Lcom/kugou/android/ai/entity/ITryListen;", "tryListen", "p", "(Lcom/kugou/android/ai/entity/ITryListen;)Z", "Lcom/kugou/android/ai/entity/IPlayable;", "playable", "Lcom/kugou/android/common/delegate/DelegateFragment;", "fragment", TDFCSSConstants.TDF_CSS_S, "(Lcom/kugou/android/ai/entity/IPlayable;Lcom/kugou/android/common/delegate/DelegateFragment;)V", "t", "(Lcom/kugou/android/ai/entity/ITryListen;Lcom/kugou/android/common/delegate/DelegateFragment;)V", "id", KeyValueTable.COLUMN_KEY, "(Ljava/lang/String;)Ljava/lang/String;", "B", "j", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "a", "Ljava/util/HashMap;", "cache", "Lrx/Subscription;", "b", "Lrx/Subscription;", "sub", com.byazt.qam.c.f18382pr, "Z", "pauseByTryListen", "d", "Ljava/lang/String;", "curPlayFileName", "e", "Lcom/kugou/android/ai/entity/ITryListen;", "curITryListen", Constants.REFLECT_FIELD_FLAG, "I", "curTryListenDuration", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "g", "Ljava/util/ArrayList;", "listenerList", "h", "isRegistered", "corePlayState", "com/kugou/android/ai/make/c0$b", "innerPlayStateListener2$delegate", "Lkotlin/Lazy;", "m", "()Lcom/kugou/android/ai/make/c0$b;", "innerPlayStateListener2", "com/kugou/android/ai/make/c0$a", "innerPlayStateListener$delegate", "l", "()Lcom/kugou/android/ai/make/c0$a;", "innerPlayStateListener", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAITryListenHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AITryListenHelper.kt\ncom/kugou/android/ai/make/AITryListenHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,288:1\n1869#2,2:289\n*S KotlinDebug\n*F\n+ 1 AITryListenHelper.kt\ncom/kugou/android/ai/make/AITryListenHelper\n*L\n170#1:289,2\n*E\n"})
public final class c0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private static Subscription sub;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private static boolean pauseByTryListen;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private static ITryListen curITryListen;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private static int curTryListenDuration;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private static boolean isRegistered;

    @NotNull
    public static final c0 INSTANCE = new c0();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final HashMap<String, String> cache = new HashMap<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static String curPlayFileName = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final ArrayList<IPlayStateChanged> listenerList = new ArrayList<>();

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private static int corePlayState = -1;

    /* JADX INFO: renamed from: innerPlayStateListener2$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy innerPlayStateListener2 = LazyKt.lazy(new Function0() { // from class: com.kugou.android.ai.make.t
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return c0.n();
        }
    });

    /* JADX INFO: renamed from: innerPlayStateListener$delegate, reason: from kotlin metadata */
    @NotNull
    private static final Lazy innerPlayStateListener = LazyKt.lazy(new Function0() { // from class: com.kugou.android.ai.make.u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return c0.o();
        }
    });

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"com/kugou/android/ai/make/c0$a", "Lcom/kugou/common/player/manager/w;", "Lkotlin/i;", KKModuleConstants.BWPlayer.CALLBACK_PLAYER_ON_PREPARED, "()V", "", "what", "extra", "onError", "(II)V", "onCompletion", "onPause", "onPlay", "onInfo", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends com.kugou.common.player.manager.w {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Er(int i11) {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 192822558090774L).isSupported) {
                PlaybackServiceUtil.U5(i11);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onCompletion() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 192805378221586L).isSupported) {
                super.onCompletion();
                c0.notifyPlayStateChanged$default(c0.INSTANCE, 4, false, 2, null);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onError(int what, int extra) throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(Integer.valueOf(what), Integer.valueOf(extra), this, 192801083254289L).isSupported) {
                super.onError(what, extra);
                c0.notifyPlayStateChanged$default(c0.INSTANCE, 5, false, 2, null);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onInfo(int what, int extra) throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(Integer.valueOf(what), Integer.valueOf(extra), this, 192818263123477L).isSupported) {
                super.onInfo(what, extra);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onPause() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 192809673188883L).isSupported) {
                super.onPause();
                c0.notifyPlayStateChanged$default(c0.INSTANCE, 3, false, 2, null);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onPlay() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 192813968156180L).isSupported) {
                super.onPlay();
                c0 c0Var = c0.INSTANCE;
                c0.curTryListenDuration = PlaybackServiceUtil.i1();
                c0.notifyPlayStateChanged$default(c0.INSTANCE, 2, false, 2, null);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onPrepared() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 192796788286992L).isSupported) {
                super.onPrepared();
                c0 c0Var = c0.INSTANCE;
                c0.curTryListenDuration = PlaybackServiceUtil.i1();
                c0.notifyPlayStateChanged$default(c0.INSTANCE, 1, false, 2, null);
                if (c0.curITryListen instanceof ISeekTryListen) {
                    ITryListen iTryListen = c0.curITryListen;
                    kotlin.jvm.internal.k.e(iTryListen, "null cannot be cast to non-null type com.kugou.android.ai.entity.ISeekTryListen");
                    final int seekTime = ((ISeekTryListen) iTryListen).getSeekTime();
                    if (seekTime > 0) {
                        q4.h(new Runnable() { // from class: com.kugou.android.ai.make.b0
                            @Override // java.lang.Runnable
                            public final void run() {
                                c0.a.Er(seekTime);
                            }
                        }, 100L);
                    }
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\u0004J\u000f\u0010\f\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\u0004J\u001f\u0010\r\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\t¨\u0006\u000e"}, d2 = {"com/kugou/android/ai/make/c0$b", "Lcom/kugou/common/player/manager/w;", "Lkotlin/i;", KKModuleConstants.BWPlayer.CALLBACK_PLAYER_ON_PREPARED, "()V", "", "what", "extra", "onError", "(II)V", "onCompletion", "onPause", "onPlay", "onInfo", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends com.kugou.common.player.manager.w {

        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        static final class a implements Function1 {
            public static final a INSTANCE = new a();

            a() {
            }

            public final void a(Void r11) {
                if (SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(r11, this, 194952861901334L).isSupported) {
                    ri.a.INSTANCE.a("AIListenInPlayer", "isPlaying:" + PlaybackServiceUtil.k3());
                    c0.INSTANCE.q(2, false);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                a((Void) obj);
                return kotlin.i.INSTANCE;
            }
        }

        b() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Fr(Function1 function1, Object obj) {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(function1, obj, null, 193698731432466L).isSupported) {
                function1.invoke(obj);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void Gr(Throwable th2) {
            if (SwordSwitches.switches2 != null) {
                boolean z11 = SwordProxy.proxy1Arg(th2, null, 193703026399763L).isSupported;
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onCompletion() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 193681551562774L).isSupported) {
                super.onCompletion();
                c0.INSTANCE.q(4, false);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onError(int what, int extra) throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(Integer.valueOf(what), Integer.valueOf(extra), this, 193677256595477L).isSupported) {
                super.onError(what, extra);
                c0.INSTANCE.q(5, false);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onInfo(int what, int extra) throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(Integer.valueOf(what), Integer.valueOf(extra), this, 193694436465169L).isSupported) {
                super.onInfo(what, extra);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onPause() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 193685846530071L).isSupported) {
                super.onPause();
                c0.INSTANCE.q(3, false);
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onPlay() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 193690141497872L).isSupported) {
                super.onPlay();
                Observable observableI = Observable.P(null).p(200L, TimeUnit.MILLISECONDS).i(RetrofitHttpRequest.a());
                final a aVar = a.INSTANCE;
                observableI.H0(new Action1() { // from class: com.kugou.android.ai.make.d0
                    @Override // rx.functions.Action1
                    public final void call(Object obj) {
                        c0.b.Fr(aVar, obj);
                    }
                }, new Action1() { // from class: com.kugou.android.ai.make.e0
                    @Override // rx.functions.Action1
                    public final void call(Object obj) {
                        c0.b.Gr((Throwable) obj);
                    }
                });
            }
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onPrepared() throws RemoteException {
            if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 193672961628180L).isSupported) {
                super.onPrepared();
                c0.INSTANCE.q(1, false);
            }
        }
    }

    private c0() {
    }

    private final a l() {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 193582767313431L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (a) swordProxyResultProxy0Arg.result;
            }
        }
        return (a) innerPlayStateListener.getValue();
    }

    private final b m() {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 193578472346134L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (b) swordProxyResultProxy0Arg.result;
            }
        }
        return (b) innerPlayStateListener2.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final b n() {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 193638601889300L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (b) swordProxyResultProxy0Arg.result;
            }
        }
        return new b();
    }

    public static /* synthetic */ void notifyPlayStateChanged$default(c0 c0Var, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        c0Var.q(i11, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a o() {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 193642896856597L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (a) swordProxyResultProxy0Arg.result;
            }
        }
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(int i11) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 193647191823894L).isSupported) {
            Iterator<T> it = listenerList.iterator();
            while (it.hasNext()) {
                ((IPlayStateChanged) it.next()).v7(i11);
            }
        }
    }

    private final void u(String url) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(url, this, 193617127052311L).isSupported) {
            isRegistered = true;
            PlaybackServiceUtil.H6(url);
            PlaybackServiceUtil.I6(l());
            PlaybackServiceUtil.Q7();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.kugou.common.entity.a v(ITryListen iTryListen, ITryListen iTryListen2) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(iTryListen, iTryListen2, null, 193651486791191L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (com.kugou.common.entity.a) swordProxyResultProxy2Arg.result;
            }
        }
        if (iTryListen.getFetchType() == 1) {
            AIMaterielSongEntity aIMaterielSongEntity = iTryListen instanceof AIMaterielSongEntity ? (AIMaterielSongEntity) iTryListen : null;
            return new com.kugou.common.filemanager.protocol.a(0L, aIMaterielSongEntity != null ? aIMaterielSongEntity.o() : 0L, false, 4, null).get();
        }
        if (iTryListen.getFetchType() != 2) {
            return new com.kugou.common.filemanager.protocol.f(null, null, 0L, null, 15, null).a("youthvideo", iTryListen2.getFileName(), 21088L, "1615db8af1c11772dda80df4e70af6fe77c550d9");
        }
        try {
            return new com.kugou.common.filemanager.protocol.a(Long.parseLong(iTryListen.getKey()), 0L, false, 4, null).get();
        } catch (Exception unused) {
            throw new IllegalArgumentException("歌曲ID异常");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final com.kugou.common.entity.a w(Function1 function1, Object obj) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(function1, obj, null, 193655781758992L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (com.kugou.common.entity.a) swordProxyResultProxy2Arg.result;
            }
        }
        return (com.kugou.common.entity.a) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i x(WeakReference weakReference, ITryListen iTryListen, com.kugou.common.entity.a aVar) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(weakReference, iTryListen, aVar, null, 193660076726289L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy3Arg.result;
            }
        }
        DelegateFragment delegateFragment = (DelegateFragment) weakReference.get();
        if (delegateFragment != null) {
            delegateFragment.dismissProgressDialog();
        }
        if (aVar.h()) {
            iTryListen.setUrl(kotlin.text.o.replace$default(((com.kugou.common.filemanager.protocol.q) aVar.b()).d(), "https", "http", false, 4, (Object) null));
            if (kotlin.jvm.internal.k.b(curPlayFileName, iTryListen.getFileName())) {
                INSTANCE.u(iTryListen.getUrl());
                cache.put(iTryListen.getKey(), iTryListen.getUrl());
            }
        } else {
            String strJ0 = f4.j0(aVar.d(), "网络异常，请稍后再试");
            DelegateFragment delegateFragment2 = (DelegateFragment) weakReference.get();
            if (delegateFragment2 != null) {
                delegateFragment2.showToast(strJ0);
            }
        }
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(Function1 function1, Object obj) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(function1, obj, null, 193664371693586L).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void z(WeakReference weakReference, Throwable th2) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(weakReference, th2, null, 193668666660883L).isSupported) {
            DelegateFragment delegateFragment = (DelegateFragment) weakReference.get();
            if (delegateFragment != null) {
                delegateFragment.dismissProgressDialog();
            }
            DelegateFragment delegateFragment2 = (DelegateFragment) weakReference.get();
            if (delegateFragment2 != null) {
                delegateFragment2.showToast("网络异常，请稍后再试");
            }
        }
    }

    public final void A(@Nullable IPlayStateChanged listener) {
        if ((SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(listener, this, 193591357248529L).isSupported) && listener != null) {
            listenerList.remove(listener);
        }
    }

    public final void B() {
        if ((SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 193625716987409L).isSupported) && isRegistered) {
            isRegistered = false;
            PlaybackServiceUtil.m8();
            PlaybackServiceUtil.I6(null);
            curPlayFileName = "";
            notifyPlayStateChanged$default(this, 7, false, 2, null);
        }
    }

    public final void i(@Nullable IPlayStateChanged listener) {
        if ((SwordSwitches.switches2 == null || !SwordProxy.proxy1Arg(listener, this, 193587062281232L).isSupported) && listener != null) {
            ArrayList<IPlayStateChanged> arrayList = listenerList;
            if (arrayList.contains(listener)) {
                return;
            }
            arrayList.add(listener);
        }
    }

    public final void j() {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy0Arg(this, 193630011954706L).isSupported) {
            o6.d.a(sub);
            sub = null;
        }
    }

    @Nullable
    public final String k(@NotNull String id2) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(id2, this, 193621422020112L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(id2, "id");
        return cache.get(id2);
    }

    public final boolean p(@NotNull ITryListen tryListen) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(tryListen, this, 193599947183123L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        kotlin.jvm.internal.k.g(tryListen, "tryListen");
        String strJ1 = PlaybackServiceUtil.j1();
        return PlaybackServiceUtil.v3() && strJ1 != null && kotlin.jvm.internal.k.b(strJ1, tryListen.getUrl());
    }

    public final void q(final int state, boolean isSecondPlayer) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(Integer.valueOf(state), Boolean.valueOf(isSecondPlayer), this, 193595652215826L).isSupported) {
            if (isSecondPlayer) {
                if (state != 2) {
                    if ((state == 3 || state == 4 || state == 5 || state == 7) && pauseByTryListen) {
                        PlaybackServiceUtil.i4(34);
                    }
                } else if (PlaybackServiceUtil.k3()) {
                    PlaybackServiceUtil.pause(8);
                    pauseByTryListen = true;
                } else {
                    pauseByTryListen = false;
                }
                corePlayState = 3;
            } else {
                corePlayState = state;
            }
            ri.a.INSTANCE.a("AITryListenHelper", "onPlayStateChanged:" + state);
            d2.l(new Runnable() { // from class: com.kugou.android.ai.make.a0
                @Override // java.lang.Runnable
                public final void run() {
                    c0.r(state);
                }
            });
        }
    }

    public final void s(@NotNull IPlayable playable, @Nullable DelegateFragment fragment) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(playable, fragment, this, 193604242150420L).isSupported) {
            kotlin.jvm.internal.k.g(playable, "playable");
            if (fragment == null) {
                return;
            }
            PlaybackServiceUtil.k(m());
            d.INSTANCE.h(fragment, kotlin.collections.p.h(playable), 0);
        }
    }

    public final void t(@NotNull final ITryListen tryListen, @Nullable DelegateFragment fragment) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(tryListen, fragment, this, 193612832085014L).isSupported) {
            kotlin.jvm.internal.k.g(tryListen, "tryListen");
            final WeakReference weakReference = new WeakReference(fragment);
            curPlayFileName = tryListen.getFileName();
            String strJ1 = PlaybackServiceUtil.j1();
            if (PlaybackServiceUtil.v3() && strJ1 != null && kotlin.jvm.internal.k.b(strJ1, tryListen.getUrl())) {
                PlaybackServiceUtil.X3();
                return;
            }
            if (kotlin.jvm.internal.k.b(strJ1, tryListen.getUrl()) && !PlaybackServiceUtil.v3()) {
                PlaybackServiceUtil.Q7();
                notifyPlayStateChanged$default(this, 6, false, 2, null);
                return;
            }
            curITryListen = tryListen;
            curTryListenDuration = 0;
            if (tryListen.getUrl().length() != 0) {
                cache.put(tryListen.getKey(), tryListen.getUrl());
                u(tryListen.getUrl());
                return;
            }
            DelegateFragment delegateFragment = (DelegateFragment) weakReference.get();
            if (delegateFragment != null) {
                delegateFragment.showProgressDialog();
            }
            Observable observableP = Observable.P(tryListen);
            final Function1 function1 = new Function1() { // from class: com.kugou.android.ai.make.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c0.v(tryListen, (ITryListen) obj);
                }
            };
            Observable observableF0 = observableP.T(new Func1() { // from class: com.kugou.android.ai.make.w
                @Override // rx.functions.Func1
                public final Object call(Object obj) {
                    return c0.w(function1, obj);
                }
            }).J0(Schedulers.io()).f0(AndroidSchedulers.mainThread());
            final Function1 function2 = new Function1() { // from class: com.kugou.android.ai.make.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return c0.x(weakReference, tryListen, (com.kugou.common.entity.a) obj);
                }
            };
            sub = observableF0.H0(new Action1() { // from class: com.kugou.android.ai.make.y
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    c0.y(function2, obj);
                }
            }, new Action1() { // from class: com.kugou.android.ai.make.z
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    c0.z(weakReference, (Throwable) obj);
                }
            });
        }
    }
}
