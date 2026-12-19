package com.kugou.android.app.player.domain.qualitysel;

import android.content.DialogInterface;
import android.os.AsyncTask;
import android.text.TextUtils;
import androidx.annotation.IntRange;
import com.kugou.android.app.FrameworkActivity;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.app.home.common.dialog.NeedCTVipDialog;
import com.kugou.android.common.activity.AbsBaseFragment;
import com.kugou.android.common.entity.KGMusic;
import com.kugou.android.common.entity.KGSong;
import com.kugou.android.common.entity.z;
import com.kugou.android.musiccloud.MusicCloudManager;
import com.kugou.android.musiccloud.bean.MusicCloudFile;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.base.AbsFrameworkFragment;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.f4;
import com.kugou.common.utils.r4;
import com.kugou.common.utils.t2;
import com.kugou.common.utils.w1;
import com.kugou.framework.musicfees.d0;
import com.kugou.framework.musicfees.entity.MusicTransParamEnenty;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.kugou.framework.scan.ScanUtil;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.SettingPrefs;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private FrameworkActivity f55766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f55767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f55768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f55769e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KGMusic f55770f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private ToneQualitySelDialog f55776l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private w f55778n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private d f55779o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    int f55765a = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f55771g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f55772h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f55773i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f55774j = false;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f55775k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private List<w> f55777m = new ArrayList(5);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ToneQualitySelDialog.OnItemClickListener f55780p = new b();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f55781q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f55782r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f55783s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f55784t = false;

    class a implements DialogInterface.OnDismissListener {
        a() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(dialogInterface, this, 300566107747868L).isSupported) {
                if (!y.this.f55775k) {
                    BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(KGCommonApplication.getContext(), mb0.b.Mw));
                }
                y.this.f55776l = null;
            }
        }
    }

    class b implements ToneQualitySelDialog.OnItemClickListener {
        b() {
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.ToneQualitySelDialog.OnItemClickListener
        public boolean onItemClick(int i11) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 300686366834200L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            w wVar = (w) y.this.f55777m.get(i11);
            y.this.f55775k = true;
            boolean zContains = wVar.f55754c.contains("云盘文件");
            if (y.this.f55771g == wVar.f55756e && zContains == PlaybackServiceUtil.j3()) {
                y.this.f55776l.dismiss();
                return false;
            }
            o90.a aVar = new o90.a();
            if (wVar.e() != null && wVar.e().y() != null) {
                aVar.b(wVar.e().y().getAllQualityFree());
                if ((wVar.f55756e == SongQuality.QUALITY_HIGHEST.getType() || wVar.f55756e == SongQuality.QUALITY_SUPER.getType()) && !MusicPkgFeeUtilsV3.b(wVar.e().y()) && !hx.a.E2() && (((wVar.e() != null && !f0.I0(wVar.e())) || wVar.f55756e == SongQuality.QUALITY_SUPER.getType()) && !f0.P(wVar.e()) && !hx.a.G2() && hx.a.I2())) {
                    new NeedCTVipDialog(y.this.f55766b, false).show();
                    y.this.f55776l.dismiss();
                    return false;
                }
            }
            if (com.kugou.framework.musicfees.ui.g.i(y.this.f55776l) && !y.this.f55766b.isFinishing()) {
                KGMusicWrapper kGMusicWrapperU0 = PlaybackServiceUtil.u0();
                if (da0.h.r(wVar.f55756e) && wVar.e() != null && f0.a0(wVar.e()) && !da0.h.n(wVar.f55756e)) {
                    PlaybackServiceUtil.t8(kGMusicWrapperU0, wVar.f55753b, wVar.f55756e, true, aVar, zContains, y.this.f55766b.getMusicFeesDelegate());
                    y.this.f55776l.dismiss();
                    return true;
                }
                PlaybackServiceUtil.t8(kGMusicWrapperU0, wVar.f55753b, wVar.f55756e, false, aVar, zContains, y.this.f55766b.getMusicFeesDelegate());
                y.this.f55776l.dismiss();
            }
            return true;
        }
    }

    static /* synthetic */ class c {
        static final /* synthetic */ int[] $SwitchMap$com$kugou$common$entity$SongQuality;

        static {
            int[] iArr = new int[SongQuality.values().length];
            $SwitchMap$com$kugou$common$entity$SongQuality = iArr;
            try {
                iArr[SongQuality.QUALITY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_STANDARD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_HIGHEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_SUPER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_HIFI_HIGH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$kugou$common$entity$SongQuality[SongQuality.QUALITY_VIPER_MASTERTAPE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private class d extends AsyncTask<KGMusicWrapper, Integer, com.kugou.common.musicfees.mediastore.entity.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f55785a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        KGMusicWrapper f55786b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        KGMusic f55787c;

        public d() {
        }

        private boolean a(com.kugou.common.musicfees.mediastore.entity.a aVar, @IntRange(from = -2147483648L) int i11) {
            List<com.kugou.common.musicfees.mediastore.entity.e> listC;
            boolean z11;
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(aVar, Integer.valueOf(i11), this, 300381424151577L);
                if (swordProxyResultProxy2Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
                }
            }
            if (aVar != null && aVar.f() != 0 && (listC = aVar.c()) != null && listC.size() == this.f55785a) {
                com.kugou.common.musicfees.mediastore.entity.e eVar = listC.get(0);
                if (!y.this.I(eVar) && eVar != null && eVar.L() != null) {
                    loop0: while (true) {
                        z11 = false;
                        for (com.kugou.common.musicfees.mediastore.entity.e eVar2 : eVar.L()) {
                            if (i11 == eVar2.w()) {
                                if (i11 == 101 && !da0.m.i()) {
                                    break loop0;
                                }
                                if (!MusicPkgFeeUtilsV3.b(eVar2.y()) && !f0.T(eVar2) && !f0.I(eVar2)) {
                                    if (f0.a0(eVar2) || f0.A0(eVar2) || (f0.e(eVar2) && (!MusicPkgFeeUtilsV3.m(eVar2) || hx.a.p2() || hx.a.g2()))) {
                                        z11 = true;
                                    }
                                }
                            }
                        }
                        break loop0;
                    }
                    return z11;
                }
            }
            return false;
        }

        private boolean b(com.kugou.common.musicfees.mediastore.entity.a aVar, @IntRange(from = -2147483648L) int i11) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(aVar, Integer.valueOf(i11), this, 300377129184280L);
                if (swordProxyResultProxy2Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
                }
            }
            if ((i11 == 100 || i11 == 101 || i11 == 10) && hx.a.A2()) {
                return false;
            }
            if (i11 == 6 && (hx.a.B2() || hx.a.A2())) {
                return false;
            }
            return a(aVar, i11);
        }

        private int e(List<w> list) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(list, this, 300372834216479L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Integer) swordProxyResultProxy1Arg.result).intValue();
                }
            }
            for (int i11 = 0; i11 < list.size(); i11++) {
                if (list.get(i11).f55754c.contains("云盘文件")) {
                    return i11;
                }
            }
            return -1;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public com.kugou.common.musicfees.mediastore.entity.a doInBackground(KGMusicWrapper... kGMusicWrapperArr) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGMusicWrapperArr, this, 300359949314588L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (com.kugou.common.musicfees.mediastore.entity.a) swordProxyResultProxy1Arg.result;
                }
            }
            w1.n(kGMusicWrapperArr != null && kGMusicWrapperArr.length == 1);
            KGMusicWrapper kGMusicWrapper = kGMusicWrapperArr[0];
            this.f55786b = kGMusicWrapper;
            KGMusic kGMusicB = com.kugou.android.app.player.utils.b.b(kGMusicWrapper, true);
            this.f55787c = kGMusicB;
            if (kGMusicB != null && kGMusicB.getIfCanDownload() == 0) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f55787c);
                com.kugou.framework.mymusic.cloudtool.f0.k(arrayList);
            }
            if (TextUtils.isEmpty(this.f55786b.getHashValue())) {
                if (a2.f106038e) {
                    a2.i("zlx_quality", "KGMusicWrapper HashValue is null or empty");
                }
                com.kugou.common.log.c.c("switch_quality", "KGMusicWrapper HashValue is null or empty");
                return null;
            }
            y.this.f55770f = com.kugou.framework.database.v.P(this.f55786b.getMixId(), this.f55786b.getHashValue());
            if (y.this.f55770f != null) {
                y yVar = y.this;
                yVar.f55773i = TextUtils.isEmpty(yVar.f55770f.getHash320());
                y yVar2 = y.this;
                yVar2.f55774j = TextUtils.isEmpty(yVar2.f55770f.getSqHash());
            }
            if (this.f55786b.Y1()) {
                if (a2.f106038e) {
                    a2.i("zlx_quality", "wrapper isConstructFromKGFile");
                }
            } else if (this.f55786b.Z1() && a2.f106038e) {
                a2.i("zlx_quality", "wrapper isConstructFromKGmusic");
            }
            if (this.f55786b != null && MusicCloudManager.c6().jr(this.f55786b, true) && this.f55786b.getMixId() <= 0) {
                com.kugou.common.musicfees.mediastore.entity.a aVar = new com.kugou.common.musicfees.mediastore.entity.a();
                aVar.l(2147483646);
                return aVar;
            }
            kGMusicWrapperArr[0] = this.f55786b;
            List<com.kugou.common.musicfees.mediastore.entity.j> listS0 = f0.S0(Arrays.asList(kGMusicWrapperArr));
            this.f55785a = listS0.size();
            com.kugou.common.musicfees.mediastore.entity.a aVarO = new d0().o(listS0, com.kugou.common.musicfees.d.i(this.f55786b.J1()), "download", 1, 0);
            if (da0.m.g() && b(aVarO, 6)) {
                com.kugou.framework.musicfees.dolby.e.m();
            }
            return aVarO;
        }

        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(com.kugou.common.musicfees.mediastore.entity.a aVar) throws Throwable {
            String str;
            int i11;
            String str2;
            MusicCloudFile musicCloudFileA7;
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(aVar, this, 300368539249182L).isSupported) {
                String str3 = "switch_quality";
                if (y.this.f55776l == null) {
                    com.kugou.common.log.c.c("switch_quality", "PlayerFragment的生命周期内可能已经调用dismissMayShowedDialog");
                    return;
                }
                y.this.L(false);
                y.this.f55782r = false;
                y.this.f55784t = false;
                y.this.f55777m.clear();
                MusicCloudFile musicCloudFile = null;
                y.this.f55778n = null;
                if (aVar != null && aVar.d() == 2147483646) {
                    r4.v(KGCommonApplication.getContext(), "云盘歌曲不能切换音质");
                    return;
                }
                if (aVar == null || aVar.f() == 0) {
                    str = "switch_quality";
                    i11 = 101;
                } else {
                    List<com.kugou.common.musicfees.mediastore.entity.e> listC = aVar.c();
                    if (listC == null || listC.size() != this.f55785a) {
                        com.kugou.common.log.c.c("switch_quality", "mGoods为空或资源数量不等");
                        return;
                    }
                    com.kugou.common.musicfees.mediastore.entity.e eVar = listC.get(0);
                    if (y.this.G(eVar) || y.this.I(eVar)) {
                        r4.v(KGCommonApplication.getContext(), "该歌曲暂不支持音质切换");
                        return;
                    }
                    List<com.kugou.common.musicfees.mediastore.entity.e> listL = listC.get(0).L();
                    if (a2.f106038e) {
                        a2.i("zlx_quality", "goods size: " + listL.size());
                    }
                    for (com.kugou.common.musicfees.mediastore.entity.e eVar2 : listL) {
                        if (eVar2 != null) {
                            if (MusicCloudManager.c6().jr(this.f55786b, true)) {
                                if (this.f55786b.Y1()) {
                                    str2 = str3;
                                    musicCloudFileA7 = MusicCloudManager.c6().f8(this.f55786b.getMixId(), this.f55786b.i1().X());
                                } else {
                                    str2 = str3;
                                    musicCloudFileA7 = this.f55786b.Z1() ? MusicCloudManager.c6().A7(this.f55786b.getMixId(), this.f55786b.n1().getSid()) : musicCloudFile;
                                }
                                if (musicCloudFileA7 != null) {
                                    w wVar = new w(musicCloudFileA7.getFileHash(), "云盘文件", SystemUtils.I2(musicCloudFileA7.getFileSize()), musicCloudFileA7.getQualityType());
                                    if (!y.this.f55777m.contains(wVar)) {
                                        y.this.f55777m.add(wVar);
                                    }
                                }
                            } else {
                                str2 = str3;
                            }
                            int iW = eVar2.w();
                            if (iW == 1 && !t2.D(KGCommonApplication.getContext()) && com.kugou.common.config.n.H().l(KGConfigKeys.f36303t) == 1) {
                                w wVar2 = new w(eVar2.q(), "流畅音质", y.this.D(eVar2), SongQuality.QUALITY_LOW.getType());
                                wVar2.j(eVar2);
                                if (!y.this.f55777m.contains(wVar2)) {
                                    y.this.f55777m.add(wVar2);
                                }
                            }
                            if (iW == 2) {
                                w wVar3 = new w(eVar2.q(), "标准音质", y.this.D(eVar2), SongQuality.QUALITY_STANDARD.getType());
                                y.this.C(wVar3, eVar2, 2);
                                wVar3.j(eVar2);
                                if (!y.this.f55777m.contains(wVar3)) {
                                    y.this.f55777m.add(wVar3);
                                }
                                y.this.f55778n = wVar3;
                            }
                            if (iW == 4) {
                                w wVar4 = new w(eVar2.q(), "高品音质", y.this.D(eVar2), SongQuality.QUALITY_HIGHEST.getType());
                                y.this.C(wVar4, eVar2, 4);
                                wVar4.j(eVar2);
                                if (y.this.f55773i && y.this.f55770f != null) {
                                    if (a2.f106038e) {
                                        a2.i("zlx_quality", "需要补全歌曲Hash320");
                                    }
                                    y.this.f55770f.setHash320(eVar2.q());
                                    if (eVar2.u() != null) {
                                        y.this.f55770f.setSize320(eVar2.u().d());
                                    }
                                    com.kugou.framework.database.v.S0(y.this.f55770f);
                                }
                                if (!y.this.f55777m.contains(wVar4)) {
                                    y.this.f55777m.add(wVar4);
                                }
                            }
                            if (iW == 5) {
                                boolean zH = y.this.H(eVar2);
                                if (a2.f106038e) {
                                    a2.m("zzm-dialog", "isBestPriority：" + zH);
                                }
                                w wVar5 = new w(eVar2.q(), "无损音质", y.this.D(eVar2), SongQuality.QUALITY_SUPER.getType());
                                wVar5.j(eVar2);
                                if ((y.this.f55774j || zH) && y.this.f55770f != null) {
                                    if (a2.f106038e) {
                                        a2.i("zzm", "需要补全歌曲sqHash:" + eVar2.q() + eVar2.u().d());
                                    }
                                    y.this.f55770f.setSqHash(eVar2.q());
                                    if (eVar2.u() != null) {
                                        y.this.f55770f.setSqSize(eVar2.u().d());
                                    }
                                    com.kugou.framework.database.v.S0(y.this.f55770f);
                                }
                                if (!y.this.f55777m.contains(wVar5) || zH) {
                                    y.this.f55777m.remove(wVar5);
                                    y.this.f55777m.add(wVar5);
                                }
                            }
                            if (iW == 6 && da0.m.g()) {
                                y.this.f55782r = true;
                                w wVar6 = new w(eVar2.q(), "Hi-Res音质", y.this.D(eVar2), SongQuality.QUALITY_HIFI_HIGH.getType());
                                wVar6.j(eVar2);
                                if (b(aVar, 6)) {
                                    wVar6.i(n90.f.r());
                                }
                                KGMusic kGMusic = this.f55787c;
                                if (kGMusic != null) {
                                    if (TextUtils.isEmpty(kGMusic.getHashHigh())) {
                                        this.f55787c.setHashHigh(eVar2.q());
                                    }
                                    if ((!y.this.f55777m.contains(wVar6) && !TextUtils.isEmpty(this.f55787c.getHashHigh())) || z.c(this.f55787c.getQualityMap())) {
                                        y.this.f55777m.add(wVar6);
                                    }
                                } else {
                                    KGSong kGSongW0 = PlaybackServiceUtil.w0();
                                    if (kGSongW0 != null && TextUtils.isEmpty(kGSongW0.getHashHigh())) {
                                        kGSongW0.setHashHigh(eVar2.q());
                                    }
                                    if (!y.this.f55777m.contains(wVar6) && kGSongW0 != null && (!TextUtils.isEmpty(kGSongW0.getHashHigh()) || z.c(kGSongW0.getQualityMap()))) {
                                        y.this.f55777m.add(wVar6);
                                    }
                                }
                            }
                            if (iW == 101) {
                                if (da0.m.i() && !k90.a.t(eVar2.D())) {
                                    y.this.f55784t = true;
                                    w wVar7 = new w(eVar2.q(), "蝰蛇母带音质", y.this.D(eVar2), SongQuality.QUALITY_VIPER_MASTERTAPE.getType());
                                    wVar7.j(eVar2);
                                    if (b(aVar, 101)) {
                                        wVar7.i(n90.f.t());
                                    }
                                    KGMusic kGMusic2 = this.f55787c;
                                    if (kGMusic2 != null) {
                                        if (TextUtils.isEmpty(kGMusic2.getHashViperMastertape())) {
                                            this.f55787c.setHashViperMastertape(eVar2.q());
                                        }
                                        if (!y.this.f55777m.contains(wVar7) && (!TextUtils.isEmpty(this.f55787c.getHashViperMastertape()) || z.f(this.f55787c.getQualityMap()))) {
                                            y.this.f55777m.add(wVar7);
                                        }
                                    } else {
                                        KGSong kGSongW1 = PlaybackServiceUtil.w0();
                                        if (kGSongW1 != null && TextUtils.isEmpty(kGSongW1.getHashViperMastertape())) {
                                            kGSongW1.setHashViperMastertape(eVar2.q());
                                        }
                                        if (!y.this.f55777m.contains(wVar7) && kGSongW1 != null && (!TextUtils.isEmpty(kGSongW1.getHashViperMastertape()) || z.f(kGSongW1.getQualityMap()))) {
                                            y.this.f55777m.add(wVar7);
                                        }
                                    }
                                }
                            }
                            str3 = str2;
                            musicCloudFile = null;
                        }
                    }
                    String str4 = str3;
                    i11 = 101;
                    str = str4;
                }
                y.this.K();
                if (!t2.D(KGCommonApplication.getContext()) && com.kugou.common.config.n.H().l(KGConfigKeys.f36303t) == 1) {
                    Iterator it = y.this.f55777m.iterator();
                    String str5 = "";
                    while (true) {
                        if (!it.hasNext()) {
                            if (!TextUtils.isEmpty(str5)) {
                                w wVar8 = new w(str5, "流畅音质", "约1M", SongQuality.QUALITY_LOW.getType());
                                if (!y.this.f55777m.contains(wVar8)) {
                                    y.this.f55777m.add(wVar8);
                                    break;
                                }
                                break;
                            }
                            break;
                        }
                        w wVar9 = (w) it.next();
                        if (wVar9.f55756e == SongQuality.QUALITY_LOW.getType()) {
                            break;
                        } else if (wVar9.f55756e == SongQuality.QUALITY_STANDARD.getType()) {
                            str5 = wVar9.f55753b;
                        }
                    }
                }
                Collections.sort(y.this.f55777m);
                if (y.this.f55777m.size() == 0) {
                    r4.v(KGCommonApplication.getContext(), "没有找到可切换的音质");
                    return;
                }
                y.this.f55776l.N0(y.this.f55780p);
                int i12 = -1;
                for (int i13 = 0; i13 < y.this.f55777m.size(); i13++) {
                    w wVar10 = (w) y.this.f55777m.get(i13);
                    com.kugou.common.musicfees.framework.utils.a.e("zlx_quality", "hashType ===> label: " + wVar10.f55754c + "，quality: " + wVar10.f55756e);
                    if (wVar10.f55756e == y.this.f55771g || (y.this.f55771g == SongQuality.QUALITY_VIPER_MASTERTAPE.getType() && wVar10.f55756e == SongQuality.QUALITY_SUPER.getType())) {
                        if (PlaybackServiceUtil.j3()) {
                            int iE = e(y.this.f55777m);
                            if (iE >= 0) {
                                i12 = iE;
                            }
                        } else if (!wVar10.f55754c.contains("云盘文件")) {
                            i12 = i13;
                        }
                    }
                }
                y.this.f55776l.g0((w[]) y.this.f55777m.toArray(new w[y.this.f55777m.size()]));
                y.this.f55776l.S0(y.this.f55778n);
                KGSong kGSongW2 = PlaybackServiceUtil.w0();
                if (kGSongW2 == null || kGSongW2.getId() != y.this.f55769e || y.this.f55766b.isFinishing()) {
                    return;
                }
                int i14 = y.this.f55765a;
                if (i14 == 4) {
                    i11 = 100;
                } else if (i14 == 7) {
                    i11 = 6;
                } else if (i14 == 6) {
                    i11 = 5;
                } else if (i14 != 8) {
                    i11 = -1;
                }
                if (i11 > 0 && a(aVar, i11) && y.this.f55776l.c0(y.this.f55765a)) {
                    com.kugou.common.log.c.c(str, "检验不通过");
                    return;
                }
                y.this.f55776l.W0(i12);
                y yVar = y.this;
                yVar.f55781q = yVar.f55776l.f55695l;
                y yVar2 = y.this;
                yVar2.f55783s = yVar2.f55776l.f55697n;
            }
        }

        @Override // android.os.AsyncTask
        public void onCancelled() {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300364244281885L).isSupported) {
                super.onCancelled();
                if (a2.f106038e) {
                    a2.i("zlx_quality", "RequestGoodsTask onCancelled");
                }
                y.this.L(false);
            }
        }
    }

    public y(FrameworkActivity frameworkActivity) {
        this.f55766b = frameworkActivity;
        EventBus.getDefault().register(getClass().getClassLoader(), getClass().getName(), this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C(w wVar, com.kugou.common.musicfees.mediastore.entity.e eVar, @IntRange(from = -2147483648L) int i11) {
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy3Arg(wVar, eVar, Integer.valueOf(i11), this, 300613352388639L).isSupported) && com.kugou.framework.service.ipc.util.a.INSTANCE.o() && eVar != null && eVar.y() != null) {
            MusicTransParamEnenty musicTransParamEnentyY = eVar.y();
            if (i11 == 2) {
                if (TextUtils.isEmpty(musicTransParamEnentyY.getOgg128Hash()) || musicTransParamEnentyY.getOgg128FileSize() <= 0) {
                    return;
                }
                wVar.k(f4.G(musicTransParamEnentyY.getOgg128FileSize()));
                return;
            }
            if (i11 != 4 || TextUtils.isEmpty(musicTransParamEnentyY.getOgg320Hash()) || musicTransParamEnentyY.getOgg320FileSize() <= 0) {
                return;
            }
            wVar.k(f4.G(musicTransParamEnentyY.getOgg320FileSize()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String D(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 300609057421342L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return (eVar == null || eVar.u() == null) ? "未知" : f4.G(eVar.u().d());
    }

    private void F(KGMusicWrapper kGMusicWrapper) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(kGMusicWrapper, this, 300587582584857L).isSupported) {
            L(true);
            d dVar = this.f55779o;
            if (dVar != null) {
                dVar.cancel(true);
            }
            d dVar2 = new d();
            this.f55779o = dVar2;
            dVar2.execute(kGMusicWrapper);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean G(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 300600467486748L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return (eVar == null || f0.k0(eVar) || !f0.I(eVar)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean H(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 300596172519451L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return eVar.u().c().equalsIgnoreCase("flac");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 300604762454045L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return eVar != null && f0.Y(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K() {
        List<KGFile> listF0;
        if ((SwordSwitches.switches3 != null && SwordProxy.proxy0Arg(this, 300617647356440L).isSupported) || TextUtils.isEmpty(this.f55767c) || (listF0 = com.kugou.common.filemanager.service.util.b.f0(this.f55767c, this.f55768d)) == null) {
            return;
        }
        for (KGFile kGFile : listF0) {
            if (kGFile != null && ScanUtil.K(kGFile)) {
                SongQuality songQualityIntToSongQuality = SongQuality.intToSongQuality(kGFile.l1());
                switch (c.$SwitchMap$com$kugou$common$entity$SongQuality[songQualityIntToSongQuality.ordinal()]) {
                    case 1:
                        w wVar = new w(kGFile.V0(), "流畅音质", kGFile.V(), songQualityIntToSongQuality.getType());
                        if (!this.f55777m.contains(wVar)) {
                            this.f55777m.add(wVar);
                        }
                        break;
                    case 2:
                        w wVar2 = new w(kGFile.V0(), "标准音质", kGFile.V(), songQualityIntToSongQuality.getType());
                        if (!this.f55777m.contains(wVar2)) {
                            this.f55777m.add(wVar2);
                        }
                        break;
                    case 3:
                        w wVar3 = new w(kGFile.V0(), "高品音质", kGFile.V(), songQualityIntToSongQuality.getType());
                        if (!this.f55777m.contains(wVar3)) {
                            this.f55777m.add(wVar3);
                        }
                        break;
                    case 4:
                        w wVar4 = new w(kGFile.V0(), "无损音质", kGFile.V(), songQualityIntToSongQuality.getType());
                        if (!this.f55777m.contains(wVar4)) {
                            this.f55777m.add(wVar4);
                        }
                        break;
                    case 5:
                        w wVar5 = new w(kGFile.V0(), "Hi-Res音质", kGFile.V(), songQualityIntToSongQuality.getType());
                        if (!this.f55777m.contains(wVar5) && da0.m.g()) {
                            this.f55777m.add(wVar5);
                        }
                        break;
                    case 6:
                        w wVar6 = new w(kGFile.V0(), "蝰蛇母带音质", kGFile.V(), songQualityIntToSongQuality.getType());
                        if (!this.f55777m.contains(wVar6) && da0.m.i()) {
                            this.f55777m.add(wVar6);
                        }
                        break;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L(boolean z11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 300583287617560L).isSupported) {
            AbsFrameworkFragment absFrameworkFragmentC = com.kugou.common.base.i.c();
            if (absFrameworkFragmentC instanceof AbsBaseFragment) {
                if (z11) {
                    ((AbsBaseFragment) absFrameworkFragmentC).showProgressDialog();
                } else {
                    ((AbsBaseFragment) absFrameworkFragmentC).dismissProgressDialog();
                }
            }
        }
    }

    private void M(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 300621942323737L).isSupported) {
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821098, "statistics").a("type", String.valueOf(this.f55781q)).a("mixsongid", String.valueOf(this.f55768d)).a("svar1", this.f55782r ? "1" : "0").o(this.f55783s ? "1" : "0").p(this.f55784t ? "1" : "0").a("ivar4", p00.a.b(i11)));
        }
    }

    public void E(KGMusicWrapper kGMusicWrapper, int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(kGMusicWrapper, Integer.valueOf(i11), this, 300578992649759L).isSupported) {
            this.f55765a = i11;
            this.f55775k = false;
            if (!t2.z(this.f55766b)) {
                r4.v(KGCommonApplication.getContext(), this.f55766b.getResources().getString(R.string.no_network));
                return;
            }
            if (ua0.b.j(kGMusicWrapper)) {
                r4.y(KGCommonApplication.getContext(), "AI歌曲不支持该功能");
                return;
            }
            if (ua0.b.o(kGMusicWrapper)) {
                r4.y(KGCommonApplication.getContext(), "AI音色暂不支持该功能");
                return;
            }
            if (!hx.a.m2()) {
                SystemUtils.e6(this.f55766b);
                return;
            }
            if (this.f55776l == null) {
                this.f55776l = new ToneQualitySelDialog(this.f55766b);
            }
            this.f55776l.setOnDismissListener(new a());
            KGSong kGSongW0 = PlaybackServiceUtil.w0();
            if (kGSongW0 == null || kGMusicWrapper == null) {
                if (a2.f106038e) {
                    a2.i("zlx_quality", "kgSong or wrapper is null");
                }
                com.kugou.common.log.c.c("switch_quality", "kgSong or wrapper is null.");
                return;
            }
            this.f55769e = kGSongW0.getId();
            this.f55767c = kGMusicWrapper.getHashValue();
            this.f55768d = kGMusicWrapper.getMixId();
            this.f55773i = false;
            this.f55774j = false;
            KGFile kGFileI1 = kGMusicWrapper.i1();
            if (a2.f106038e) {
                a2.i("zhpu_file", "hash:" + kGFileI1.X() + ", size:" + kGFileI1.getFilesize() + ",quality " + kGFileI1.l1());
            }
            this.f55771g = kGFileI1.l1();
            if (a2.f106038e) {
                a2.i("zlx_quality", "popDialogSongQuality: " + this.f55771g + ", getCurrentPlayQuality = " + PlaybackServiceUtil.I0());
            }
            if ((this.f55771g == SongQuality.QUALITY_HIFI_HIGH.getType() && !da0.m.g()) || (this.f55771g == SongQuality.QUALITY_VIPER_MASTERTAPE.getType() && !da0.m.i())) {
                this.f55771g = "wifi".equals(SystemUtils.N1(this.f55766b)) ? SettingPrefs.N0().L1() : SettingPrefs.N0().I1();
                if (a2.f106038e) {
                    a2.i("zlx_quality", "popDialogSongQuality getCurrentPlayQuality: " + this.f55771g);
                }
            }
            F(kGMusicWrapper);
        }
    }

    public void J() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300626237291034L).isSupported) {
            EventBus.getDefault().unregister(this);
        }
    }

    public void onEvent(s80.c cVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(cVar, this, 300591877552154L).isSupported) {
            PlaybackServiceUtil.Z6(cVar.d());
            M(cVar.a());
        }
    }
}
