package com.kugou.android.app.player.liquid.subview;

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
import com.kugou.android.app.player.domain.qualitysel.QualityAndEffectDialog;
import com.kugou.android.app.player.song.base.ISProvider;
import com.kugou.android.app.player.song.base.y1;
import com.kugou.android.app.virtualmodel.util.RetrofitHttpRequest;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.android.common.entity.KGSong;
import com.kugou.android.musiccloud.MusicCloudManager;
import com.kugou.android.musiccloud.bean.MusicCloudFile;
import com.kugou.android.ringtone.abconfig.LingShengABConfigHandler;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.network.protocol.H2QuicVersion;
import com.kugou.common.player.manager.PlayMode;
import com.kugou.common.utils.l3;
import com.kugou.common.utils.p5;
import com.kugou.common.utils.r4;
import com.kugou.common.utils.y2;
import com.kugou.common.widget.KGTransImageView;
import com.kugou.common.widget.KGTransRelativeLayout;
import com.kugou.framework.scan.ScanUtil;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.YoungSettingPrefs;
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
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0012J\u000f\u0010\u0017\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001c\u0010\u0012J\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\nH\u0016¢\u0006\u0004\b \u0010\u0012J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\u0012J\u0015\u0010$\u001a\u00020\n2\u0006\u0010#\u001a\u00020\"¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b&\u0010\u0012J\u000f\u0010'\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\u0012J\u000f\u0010(\u001a\u00020\nH\u0014¢\u0006\u0004\b(\u0010\u0012J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020\u0018H\u0004¢\u0006\u0004\b*\u0010\u001bJ\u000f\u0010+\u001a\u00020\u0018H\u0014¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\nH\u0014¢\u0006\u0004\b-\u0010\u0012J\u000f\u0010.\u001a\u00020\nH\u0016¢\u0006\u0004\b.\u0010\u0012R\u001a\u00104\u001a\u00020/8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u0010:\u001a\u0002058\u0004X\u0084\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001a\u0010@\u001a\u00020;8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010C\u001a\u00020;8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bA\u0010=\u001a\u0004\bB\u0010?R\u001a\u0010F\u001a\u00020/8\u0004X\u0084\u0004¢\u0006\f\n\u0004\bD\u00101\u001a\u0004\bE\u00103R$\u0010N\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010K\"\u0004\bL\u0010MR\u0018\u0010R\u001a\u0004\u0018\u00010O8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010Q¨\u0006S"}, d2 = {"Lcom/kugou/android/app/player/liquid/subview/x0;", "Lcom/kugou/android/app/player/song/base/y1;", "Landroid/view/View;", "contentView", "Lcom/kugou/android/app/player/song/base/ISProvider;", "provider", "<init>", "(Landroid/view/View;Lcom/kugou/android/app/player/song/base/ISProvider;)V", "Lcom/kugou/android/common/delegate/DelegateFragment;", "base", "Lkotlin/i;", "k2", "(Lcom/kugou/android/common/delegate/DelegateFragment;)V", "", "songQuality", H2QuicVersion.HTTP2, "(I)I", "initView", "()V", "y1", "K0", "P0", "L0", "x1", "", "fav", "Y1", "(Z)V", "S1", "count", "Q1", "(I)V", "P", "onDestroy", "Ls80/c;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "(Ls80/c;)V", "i", Constants.REFLECT_FIELD_FLAG, "v1", "fullLyric", "s2", "I1", "()Z", "B1", "onSkinAllChanged", "Lcom/kugou/common/widget/KGTransImageView;", "B", "Lcom/kugou/common/widget/KGTransImageView;", "getListenTogetherEntry", "()Lcom/kugou/common/widget/KGTransImageView;", "listenTogetherEntry", "Lcom/kugou/common/widget/KGTransRelativeLayout;", "C", "Lcom/kugou/common/widget/KGTransRelativeLayout;", "getQualityLayout", "()Lcom/kugou/common/widget/KGTransRelativeLayout;", "qualityLayout", "Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "D", "Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "g2", "()Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "qualityIconIv", ExifInterface.LONGITUDE_EAST, "i2", "qualityIv", "F", "j2", "ringtoneIv", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "G", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "getMQualityAndEffectDialog", "()Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "setMQualityAndEffectDialog", "(Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;)V", "mQualityAndEffectDialog", "Lrx/Subscription;", "H", "Lrx/Subscription;", "updateModeSub", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class x0 extends y1 {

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
    @NotNull
    private final KGTransImageView ringtoneIv;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @Nullable
    private QualityAndEffectDialog mQualityAndEffectDialog;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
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
    public x0(@NotNull View contentView, @NotNull ISProvider provider) {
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
        View viewFindViewById5 = contentView.findViewById(nl.i.kg_player_song_ringtone_button);
        kotlin.jvm.internal.k.f(viewFindViewById5, "findViewById(...)");
        this.ringtoneIv = (KGTransImageView) viewFindViewById5;
        EventBus.getDefault().register(getContext().getClassLoader(), k0.class.getName(), this);
    }

    private final int h2(int songQuality) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(songQuality), this, 70192651564046L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        KGMusicWrapper kGMusicWrapperJ0 = F().j0();
        if (MusicCloudManager.c6().jr(kGMusicWrapperJ0, true)) {
            if (PlaybackServiceUtil.j3()) {
                return nl.g.ic_lq_player_48cloud_five;
            }
            if (kGMusicWrapperJ0 != null && (kGMusicWrapperJ0.getMixId() <= 0 || com.kugou.framework.musicfees.f0.U(kGMusicWrapperJ0.E0()))) {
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

    private final void k2(DelegateFragment base) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(base, this, 70136816988681L).isSupported) {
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
    public static final void l2(x0 x0Var, View view) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(x0Var, view, null, 70222716335629L).isSupported) && !com.kugou.common.utils.x.c()) {
            com.kugou.android.app.player.statistic.b.b(72, x0Var.F().j0(), x0Var.F().l0());
            if (ua0.b.i(x0Var.F().j0())) {
                r4.y(KGCommonApplication.getContext(), "AI歌曲不支持该功能");
                return;
            }
            DelegateFragment fragment = x0Var.F().getFragment();
            kotlin.jvm.internal.k.f(fragment, "getFragment(...)");
            x0Var.k2(fragment);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m2(x0 x0Var, View view) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(x0Var, view, null, 70227011302926L).isSupported) && !com.kugou.common.utils.x.c()) {
            DelegateFragment fragment = x0Var.F().getFragment();
            kotlin.jvm.internal.k.f(fragment, "getFragment(...)");
            com.kugou.android.ringtone.e0.p(fragment, PlaybackServiceUtil.w0(), com.kugou.android.ringtone.e0.k(x0Var.F().getHostType()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Integer n2(String str) {
        int i11;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 70231306270223L);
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
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(function1, obj, null, 70235601238024L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (Integer) swordProxyResultProxy2Arg.result;
            }
        }
        return (Integer) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i p2(x0 x0Var, Integer num) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(x0Var, num, null, 70239896205321L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy2Arg.result;
            }
        }
        KGTransImageView kGTransImageViewB1 = x0Var.b1();
        kotlin.jvm.internal.k.d(num);
        kGTransImageViewB1.setImageResource(num.intValue());
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q2(Function1 function1, Object obj) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(function1, obj, null, 70244191172618L).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r2(Throwable th2) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(th2, null, 70248486139915L).isSupported) {
            th2.printStackTrace();
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void B1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70218421368332L).isSupported) {
            com.kugou.android.app.player.liquid.m mVar = com.kugou.android.app.player.liquid.m.INSTANCE;
            int iK = mVar.k();
            U0().c(iK, iK, iK).invalidate();
            l3.k().a(mVar.d()).j(14).p(U0());
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public boolean I1() {
        if (SwordSwitches.switches1 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 70214126401035L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void K0() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 70145406923275L).isSupported;
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void L0() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 70153996857869L).isSupported;
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void P() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70179766662155L).isSupported) {
            super.P();
            this.qualityIv.setImageResource(h2(PlaybackServiceUtil.I0()));
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void P0() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 70149701890572L).isSupported;
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void Q1(int count) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(count), this, 70175471694858L).isSupported) {
            if (count == 0) {
                X0().setText("抢首评");
            } else {
                X0().setText(y2.k(count, com.byazt.edb.w.f7583pr));
            }
            X0().setVisibility(0);
            W0().setImageResource(nl.g.ic_lq_player_48commentdewithnumber_five);
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void S1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70171176727561L).isSupported) {
            o6.d.a(this.updateModeSub);
            Observable observableP = Observable.P("");
            final Function1 function1 = new Function1() { // from class: com.kugou.android.app.player.liquid.subview.q0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return x0.n2((String) obj);
                }
            };
            Observable observableI = observableP.T(new Func1() { // from class: com.kugou.android.app.player.liquid.subview.r0
                @Override // rx.functions.Func1
                public final Object call(Object obj) {
                    return x0.o2(function1, obj);
                }
            }).i(RetrofitHttpRequest.a());
            final Function1 function2 = new Function1() { // from class: com.kugou.android.app.player.liquid.subview.s0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return x0.p2(this.f57213b, (Integer) obj);
                }
            };
            this.updateModeSub = observableI.H0(new Action1() { // from class: com.kugou.android.app.player.liquid.subview.t0
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    x0.q2(function2, obj);
                }
            }, new Action1() { // from class: com.kugou.android.app.player.liquid.subview.u0
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    x0.r2((Throwable) obj);
                }
            });
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void Y1(boolean fav) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(fav), this, 70166881760264L).isSupported) {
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
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70201241499144L).isSupported) {
            s2(true);
            if (YoungSettingPrefs.C0().W0()) {
                com.kugou.android.app.player.utils.y.P(e1());
            } else {
                com.kugou.android.app.player.utils.y.u(e1(), U0());
            }
        }
    }

    @NotNull
    public final KGUIImageView g2() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 70115342151692L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (KGUIImageView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.qualityIconIv;
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerMode
    public void i() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70196946531343L).isSupported) {
            s2(false);
            N1();
            com.kugou.android.app.player.utils.y.P(e1());
        }
    }

    @NotNull
    public final KGUIImageView i2() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 70119637118989L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (KGUIImageView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.qualityIv;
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
            kGTransRelativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liquid.subview.v0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    x0.l2(this.f57219b, view);
                }
            });
        }
        this.ringtoneIv.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liquid.subview.w0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                x0.m2(this.f57221b, view);
            }
        });
        s2(F().getCurMode() == 2);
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
    public final KGTransImageView j2() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 70123932086286L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (KGTransImageView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.ringtoneIv;
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onDestroy() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70184061629452L).isSupported) {
            super.onDestroy();
            EventBus.getDefault().unregister(this);
            this.mQualityAndEffectDialog = null;
        }
    }

    public final void onEventMainThread(@NotNull s80.c event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 70188356596749L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            int iH2 = h2(event.a());
            KGUIImageView kGUIImageView = this.qualityIv;
            if (kGUIImageView != null) {
                kGUIImageView.setImageResource(iH2);
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void onSkinAllChanged() {
        super.onSkinAllChanged();
        x1();
        B1();
    }

    public final void s2(boolean fullLyric) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(fullLyric), this, 70209831433738L).isSupported) {
            boolean z11 = fullLyric && F().getCurMode() == 2 && LingShengABConfigHandler.INSTANCE.isChudianOpen();
            this.ringtoneIv.setVisibility(z11 ? 0 : 8);
            if (z11 && this.ringtoneIv.isShown()) {
                KGSong kGSongW0 = PlaybackServiceUtil.w0();
                com.kugou.android.ringtone.e0.B(kGSongW0 != null ? Long.valueOf(kGSongW0.getMixId()).toString() : null, com.kugou.android.ringtone.e0.k(F().getHostType()));
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void v1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70205536466441L).isSupported) {
            f();
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void x1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70162586792463L).isSupported) {
            int iH = com.kugou.android.app.player.liquid.m.INSTANCE.h();
            this.listenTogetherEntry.setColorFilter(iH);
            b1().setColorFilter(iH);
            d1().setColorFilter(iH);
            c1().setColorFilter(iH);
            Z0().setColorFilter(iH);
            this.qualityIconIv.setColorFilter(iH);
            this.qualityIv.setColorFilter(iH);
            this.ringtoneIv.setColorFilter(iH);
            Object tag = a1().getTag(nl.i.kg_player_song_like_button);
            Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
            if (bool != null) {
                if (bool.booleanValue()) {
                    a1().setColorFilter(Color.parseColor("#F56366"));
                } else {
                    a1().setColorFilter(iH);
                }
            }
            W0().setColorFilter(iH);
            X0().setTextColor(iH);
        }
    }

    @Override // com.kugou.android.app.player.song.base.y1
    public void y1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 70141111955978L).isSupported) {
            a1().setColorFilter(com.kugou.android.app.player.liquid.m.INSTANCE.h());
        }
    }
}
