package ue;

import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import com.byazt.edb.w;
import com.kugou.android.app.player.dark.DarkPlayerPalette;
import com.kugou.android.app.player.domain.qualitysel.QualityAndEffectDialog;
import com.kugou.android.app.player.song.base.ISProvider;
import com.kugou.android.app.player.song.base.y1;
import com.kugou.android.app.player.utils.y;
import com.kugou.android.app.virtualmodel.util.RetrofitHttpRequest;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.android.musiccloud.MusicCloudManager;
import com.kugou.android.musiccloud.bean.MusicCloudFile;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.network.protocol.H2QuicVersion;
import com.kugou.common.player.manager.PlayMode;
import com.kugou.common.utils.l3;
import com.kugou.common.utils.p5;
import com.kugou.common.utils.r4;
import com.kugou.common.utils.t2;
import com.kugou.common.utils.x;
import com.kugou.common.utils.y2;
import com.kugou.common.widget.KGTransImageView;
import com.kugou.common.widget.KGTransRelativeLayout;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.scan.ScanUtil;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.uilib.widget.imageview.KGUIImageView;
import com.tencent.qqmusic.sword.Constants;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import de.greenrobot.event.EventBus;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.Observable;
import rx.Subscription;
import rx.functions.Action1;
import rx.functions.Func1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u0012J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u0012J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\u0012J\u000f\u0010(\u001a\u00020\nH\u0014¢\u0006\u0004\b(\u0010\u0012J\u000f\u0010)\u001a\u00020\u0018H\u0014¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\nH\u0014¢\u0006\u0004\b+\u0010\u0012J\u000f\u0010,\u001a\u00020\nH\u0016¢\u0006\u0004\b,\u0010\u0012R\u001a\u00102\u001a\u00020-8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001a\u00108\u001a\u0002038\u0004X\u0084\u0004¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u001a\u0010>\u001a\u0002098\u0004X\u0084\u0004¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001a\u0010A\u001a\u0002098\u0004X\u0084\u0004¢\u0006\f\n\u0004\b?\u0010;\u001a\u0004\b@\u0010=R$\u0010I\u001a\u0004\u0018\u00010B8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\u0018\u0010M\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0014\u0010Q\u001a\u00020N8$X¤\u0004¢\u0006\u0006\u001a\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8$X¤\u0004¢\u0006\u0006\u001a\u0004\bS\u0010T¨\u0006V"}, d2 = {"Lue/m;", "Lcom/kugou/android/app/player/song/base/y1;", "Landroid/view/View;", "contentView", "Lcom/kugou/android/app/player/song/base/ISProvider;", "provider", "<init>", "(Landroid/view/View;Lcom/kugou/android/app/player/song/base/ISProvider;)V", "Lcom/kugou/android/common/delegate/DelegateFragment;", "base", "Lkotlin/i;", "l2", "(Lcom/kugou/android/common/delegate/DelegateFragment;)V", "", "songQuality", "j2", "(I)I", "initView", "()V", "y1", "K0", "P0", "L0", "x1", "", "fav", "Y1", "(Z)V", "S1", "count", "Q1", "(I)V", "P", "onDestroy", "Ls80/c;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "(Ls80/c;)V", "i", Constants.REFLECT_FIELD_FLAG, "v1", "I1", "()Z", "B1", "onSkinAllChanged", "Lcom/kugou/common/widget/KGTransImageView;", "B", "Lcom/kugou/common/widget/KGTransImageView;", H2QuicVersion.HTTP2, "()Lcom/kugou/common/widget/KGTransImageView;", "listenTogetherEntry", "Lcom/kugou/common/widget/KGTransRelativeLayout;", "C", "Lcom/kugou/common/widget/KGTransRelativeLayout;", "getQualityLayout", "()Lcom/kugou/common/widget/KGTransRelativeLayout;", "qualityLayout", "Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "D", "Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "i2", "()Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "qualityIconIv", ExifInterface.LONGITUDE_EAST, "k2", "qualityIv", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "F", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "getMQualityAndEffectDialog", "()Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "setMQualityAndEffectDialog", "(Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;)V", "mQualityAndEffectDialog", "Lrx/Subscription;", "G", "Lrx/Subscription;", "updateModeSub", "Lcom/kugou/android/app/player/dark/DarkPlayerPalette;", "f2", "()Lcom/kugou/android/app/player/dark/DarkPlayerPalette;", "darkPalette", "", "g2", "()Ljava/lang/String;", "eventBusDiscViewClassName", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class m extends y1 {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @NotNull
    private final KGTransImageView listenTogetherEntry;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final KGTransRelativeLayout qualityLayout;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @NotNull
    private final KGUIImageView qualityIconIv;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @NotNull
    private final KGUIImageView qualityIv;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    private QualityAndEffectDialog mQualityAndEffectDialog;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @Nullable
    private Subscription updateModeSub;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[PlayMode.values().length];
            try {
                iArr[PlayMode.REPEAT_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayMode.RANDOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayMode.REPEAT_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SongQuality.values().length];
            try {
                iArr2[SongQuality.QUALITY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SongQuality.QUALITY_HIGHEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SongQuality.QUALITY_SUPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[SongQuality.QUALITY_HIFI_HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[SongQuality.QUALITY_VIPER_MASTERTAPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(@NotNull View contentView, @NotNull ISProvider provider) {
        super(contentView, provider);
        kotlin.jvm.internal.k.g(contentView, "contentView");
        kotlin.jvm.internal.k.g(provider, "provider");
        View viewFindViewById = contentView.findViewById(nl.i.kg_player_song_listen_together_entry);
        kotlin.jvm.internal.k.f(viewFindViewById, "findViewById(...)");
        this.listenTogetherEntry = (KGTransImageView) viewFindViewById;
        View viewFindViewById2 = contentView.findViewById(nl.i.kg_player_more_menu_song_quality_layout);
        kotlin.jvm.internal.k.f(viewFindViewById2, "findViewById(...)");
        this.qualityLayout = (KGTransRelativeLayout) viewFindViewById2;
        View viewFindViewById3 = contentView.findViewById(nl.i.kg_player_more_menu_song_quality_icon);
        kotlin.jvm.internal.k.f(viewFindViewById3, "findViewById(...)");
        this.qualityIconIv = (KGUIImageView) viewFindViewById3;
        View viewFindViewById4 = contentView.findViewById(nl.i.kg_player_more_menu_song_quality);
        kotlin.jvm.internal.k.f(viewFindViewById4, "findViewById(...)");
        this.qualityIv = (KGUIImageView) viewFindViewById4;
        EventBus.getDefault().register(getContext().getClassLoader(), g2(), this);
    }

    private final int j2(int songQuality) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(songQuality), this, 53029961993738L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        KGMusicWrapper kGMusicWrapperJ0 = F().j0();
        if (MusicCloudManager.c6().jr(kGMusicWrapperJ0, true)) {
            if (PlaybackServiceUtil.j3()) {
                return nl.g.ic_lq_player_48cloud_five;
            }
            if (kGMusicWrapperJ0 != null && (kGMusicWrapperJ0.getMixId() <= 0 || f0.U(kGMusicWrapperJ0.E0()))) {
                PlaybackServiceUtil.Z6(true);
                return nl.g.ic_lq_player_48cloud_five;
            }
            KGFile kGFileC1 = PlaybackServiceUtil.c1();
            if (kGFileC1 != null) {
                MusicCloudFile musicCloudFileF8 = MusicCloudManager.c6().f8(kGMusicWrapperJ0 != null ? kGMusicWrapperJ0.getMixId() : 0L, kGFileC1.X());
                if (musicCloudFileF8 != null) {
                    String fileHash = musicCloudFileF8.getFileHash();
                    if (!TextUtils.isEmpty(fileHash) && kGMusicWrapperJ0 != null && kGMusicWrapperJ0.p2() && kotlin.jvm.internal.k.b(fileHash, kGFileC1.X()) && !ScanUtil.L(kGFileC1, false)) {
                        PlaybackServiceUtil.Z6(true);
                        return nl.g.ic_lq_player_48cloud_five;
                    }
                }
            }
        }
        com.kugou.common.log.c.c("quality", "getQualityIconRes: " + songQuality);
        if (songQuality == -1) {
            return nl.g.ic_lq_player_48regular_five;
        }
        SongQuality songQualityIntToSongQuality = SongQuality.intToSongQuality(songQuality);
        int i11 = songQualityIntToSongQuality != null ? a.$EnumSwitchMapping$1[songQualityIntToSongQuality.ordinal()] : -1;
        if (i11 == 1) {
            return nl.g.ic_lq_player_48fluent_five;
        }
        if (i11 == 2) {
            return nl.g.ic_lq_player_48hq_five;
        }
        if (i11 == 3) {
            return nl.g.ic_lq_player_48sq_five;
        }
        if (i11 != 4) {
            return i11 != 5 ? nl.g.ic_lq_player_48regular_five : nl.g.ic_lq_player_48kuishe_five;
        }
        return nl.g.ic_lq_player_48hires_five;
    }

    private final void l2(DelegateFragment base) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(base, this, 52974127417869L).isSupported) {
            if (!t2.z(getContext())) {
                r4.v(KGCommonApplication.getContext(), getContext().getResources().getString(R.string.no_network));
                return;
            }
            if (ua0.b.j(F().j0())) {
                r4.y(KGCommonApplication.getContext(), "AI歌曲暂不支持该功能");
                return;
            }
            if (ua0.b.o(F().j0())) {
                r4.y(KGCommonApplication.getContext(), "AI音色暂不支持该功能");
                return;
            }
            if (this.mQualityAndEffectDialog == null) {
                FragmentActivity activity = base.getActivity();
                kotlin.jvm.internal.k.d(activity);
                this.mQualityAndEffectDialog = new QualityAndEffectDialog(activity);
            }
            QualityAndEffectDialog qualityAndEffectDialog = this.mQualityAndEffectDialog;
            if (qualityAndEffectDialog != null) {
                QualityAndEffectDialog.loadAndShow$default(qualityAndEffectDialog, null, 1, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(m mVar, View view) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(mVar, view, null, 53055731798024L).isSupported) && !x.c()) {
            com.kugou.android.app.player.statistic.b.b(72, mVar.F().j0(), mVar.F().l0());
            DelegateFragment fragment = mVar.F().getFragment();
            kotlin.jvm.internal.k.f(fragment, "getFragment(...)");
            mVar.l2(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer n2(String str) {
        int i11;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 53060026765321L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (Integer) swordProxyResultProxy1Arg.result;
            }
        }
        PlayMode playModeN1 = PlaybackServiceUtil.N1();
        int i12 = playModeN1 == null ? -1 : a.$EnumSwitchMapping$0[playModeN1.ordinal()];
        if (i12 == 1) {
            i11 = nl.g.ic_lq_player_48playsingle_five;
        } else if (i12 != 2) {
            i11 = i12 != 3 ? nl.g.ic_lq_player_48playinorder_five : nl.g.ic_lq_player_48playinorder_five;
        } else {
            i11 = nl.g.ic_lq_player_48playshuffle_five;
        }
        return Integer.valueOf(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer o2(Function1 function1, Object obj) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(function1, obj, null, 53064321732618L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (Integer) swordProxyResultProxy2Arg.result;
            }
        }
        return (Integer) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i p2(m mVar, Integer num) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(mVar, num, null, 53068616699915L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy2Arg.result;
            }
        }
        KGTransImageView kGTransImageViewB1 = mVar.b1();
        kotlin.jvm.internal.k.d(num);
        kGTransImageViewB1.setImageResource(num.intValue());
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(Function1 function1, Object obj) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(function1, obj, null, 53072911667212L).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(Throwable th2) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(th2, null, 53077206634509L).isSupported) {
            th2.printStackTrace();
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void B1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 53051436830223L).isSupported) {
            int iF = f2().f();
            U0().c(iF, iF, iF).invalidate();
            l3.k().a(f2().g()).j(14).p(U0());
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public boolean I1() {
        if (SwordSwitches.switches1 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 53047141862926L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void K0() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 52982717352463L).isSupported;
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void L0() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 52991307287561L).isSupported;
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void P() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 53017077091343L).isSupported) {
            super.P();
            this.qualityIv.setImageResource(j2(PlaybackServiceUtil.I0()));
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void P0() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 52987012320264L).isSupported;
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void Q1(int count) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(count), this, 53012782124046L).isSupported) {
            if (count == 0) {
                X0().setText("抢首评");
            } else {
                X0().setText(y2.k(count, w.f7583pr));
            }
            X0().setVisibility(0);
            W0().setImageResource(nl.g.ic_lq_player_48commentdewithnumber_five);
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void S1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 53008487156749L).isSupported) {
            o6.d.a(this.updateModeSub);
            Observable observableP = Observable.P("");
            final Function1 function1 = new Function1() { // from class: ue.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return m.n2((String) obj);
                }
            };
            Observable observableI = observableP.T(new Func1() { // from class: ue.i
                @Override // rx.functions.Func1
                public final Object call(Object obj) {
                    return m.o2(function1, obj);
                }
            }).i(RetrofitHttpRequest.a());
            final Function1 function2 = new Function1() { // from class: ue.j
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return m.p2(this.f166968b, (Integer) obj);
                }
            };
            this.updateModeSub = observableI.H0(new Action1() { // from class: ue.k
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    m.q2(function2, obj);
                }
            }, new Action1() { // from class: ue.l
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    m.r2((Throwable) obj);
                }
            });
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void Y1(boolean fav) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(fav), this, 53004192189452L).isSupported) {
            if (fav && (yx.e.INSTANCE.h() || hx.a.b2())) {
                a1().setTag(nl.i.kg_player_song_like_button, Boolean.TRUE);
                a1().setImageResource(nl.g.ic_lq_player_48likefilled_five);
                a1().setColorFilter(Color.parseColor("#F56366"));
            } else {
                a1().setTag(nl.i.kg_player_song_like_button, Boolean.FALSE);
                a1().setImageResource(nl.g.ic_lq_player_48like_five);
                y1();
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerMode
    public void f() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 53038551928332L).isSupported;
        }
    }

    @NotNull
    public abstract DarkPlayerPalette f2();

    @NotNull
    public abstract String g2();

    @NotNull
    public final KGTransImageView h2() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 52948357613583L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (KGTransImageView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.listenTogetherEntry;
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerMode
    public void i() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 53034256961035L).isSupported) {
            N1();
            y.P(e1());
        }
    }

    @NotNull
    public final KGUIImageView i2() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 52956947548681L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (KGUIImageView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.qualityIconIv;
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void initView() {
        super.initView();
        b1().setNormalAlpha(1.0f);
        b1().setPressedAlpha(0.5f);
        a1().setNormalAlpha(1.0f);
        a1().setPressedAlpha(0.5f);
        Z0().setNormalAlpha(1.0f);
        Z0().setPressedAlpha(0.5f);
        d1().setImageResource(nl.g.ic_lq_player_48playlist_five);
        d1().setNormalAlpha(1.0f);
        d1().setPressedAlpha(0.5f);
        c1().setNormalAlpha(1.0f);
        c1().setPressedAlpha(0.5f);
        KGTransRelativeLayout kGTransRelativeLayout = this.qualityLayout;
        if (kGTransRelativeLayout != null) {
            kGTransRelativeLayout.setOnClickListener(new View.OnClickListener() { // from class: ue.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m.m2(this.f166966b, view);
                }
            });
        }
        TextView textViewX0 = X0();
        if (textViewX0 != null) {
            textViewX0.setTypeface(p5.INSTANCE.c());
        }
        if (Build.VERSION.SDK_INT <= 23) {
            ConstraintSet constraintSet = new ConstraintSet();
            ConstraintLayout constraintLayout = (ConstraintLayout) Y0().findViewById(nl.i.kg_player_content);
            if (constraintLayout != null) {
                constraintSet.clone(constraintLayout);
                constraintSet.setVerticalBias(nl.i.kg_player_free_vip_bottom_tip_text, 0.995f);
                constraintSet.applyTo(constraintLayout);
            }
        }
        P();
    }

    @NotNull
    public final KGUIImageView k2() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 52961242515978L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (KGUIImageView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.qualityIv;
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onDestroy() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 53021372059144L).isSupported) {
            super.onDestroy();
            EventBus.getDefault().unregister(this);
            QualityAndEffectDialog qualityAndEffectDialog = this.mQualityAndEffectDialog;
            if (qualityAndEffectDialog != null) {
                qualityAndEffectDialog.P0();
            }
        }
    }

    public final void onEventMainThread(@NotNull s80.c event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 53025667026441L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            int iJ2 = j2(event.a());
            KGUIImageView kGUIImageView = this.qualityIv;
            if (kGUIImageView != null) {
                kGUIImageView.setImageResource(iJ2);
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void onSkinAllChanged() {
        super.onSkinAllChanged();
        x1();
        B1();
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void v1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 53042846895629L).isSupported) {
            f();
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void x1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 52999897222155L).isSupported) {
            int iB = f2().b();
            this.listenTogetherEntry.setColorFilter(iB);
            b1().setColorFilter(iB);
            d1().setColorFilter(iB);
            c1().setColorFilter(iB);
            Z0().setColorFilter(iB);
            this.qualityIconIv.setColorFilter(iB);
            this.qualityIv.setColorFilter(iB);
            Object tag = a1().getTag(nl.i.kg_player_song_like_button);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null) {
                if (bool.booleanValue()) {
                    a1().setColorFilter(Color.parseColor("#F56366"));
                } else {
                    a1().setColorFilter(iB);
                }
            }
            W0().setColorFilter(iB);
            X0().setTextColor(iB);
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void y1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 52978422385166L).isSupported) {
            a1().setColorFilter(f2().b());
        }
    }
}
