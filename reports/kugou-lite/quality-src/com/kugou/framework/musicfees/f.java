package com.kugou.framework.musicfees;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kugou.android.common.entity.DownloadTask;
import com.kugou.android.common.entity.KGMusic;
import com.kugou.android.common.entity.KGSong;
import com.kugou.android.download.DownloadManagerProgressListener;
import com.kugou.android.download.stat.DownloadTraceModel;
import com.kugou.android.kuqun.KuqunUtilsCommon;
import com.kugou.android.musiccloud.MusicCloudManager;
import com.kugou.android.musiccloud.bean.MusicCloudFile;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.base.AbsFrameworkActivity;
import com.kugou.common.constant.KGIntent;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.exit.ActivityHolder;
import com.kugou.common.filemanager.entity.DownloadTaskFile;
import com.kugou.common.musicfees.MusicFeesInterface;
import com.kugou.common.musicfees.framework.FeeTaskInfo;
import com.kugou.common.musicfees.framework.IShoppingCart;
import com.kugou.common.network.checkip.RoamUtils;
import com.kugou.common.player.manager.Initiator;
import com.kugou.common.setting.DefaultPrefs;
import com.kugou.common.statistics.easytrace.DownloadedBehaviorUtil;
import com.kugou.common.utils.ListUtil;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.r4;
import com.kugou.crash.KGUncaughtHandler;
import com.kugou.framework.database.DownloadTaskDao;
import com.kugou.framework.database.j1;
import com.kugou.framework.download.DownloadStartUtil;
import com.kugou.framework.musicfees.entity.MusicTransParamEnenty;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.kugou.framework.setting.operator.DownBehaviorUitl;
import com.kugou.framework.setting.operator.DownExtraInfoBiManager;
import com.kugou.framework.setting.operator.LMFileLog;
import com.tencent.mtt.hippy.bridge.HippyBridge;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.vectorlayout.vnutil.constant.VLConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import rx.Observable;
import rx.Subscription;
import rx.functions.Action1;
import rx.functions.Func1;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.kugou.framework.musicfees.b {

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private static String f113847a0 = "f";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static volatile boolean f113848b0 = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static volatile boolean f113849c0 = false;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final AtomicInteger f113850d0 = new AtomicInteger(0);

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private static final ReentrantReadWriteLock f113851e0 = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static int f113852f0 = 1001;
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private int E;
    private boolean F;
    private SongQuality G;
    private pb0.b H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    protected boolean Q;
    private DownloadTraceModel R;
    private boolean S;
    private boolean T;
    private int U;
    private boolean V;
    private Subscription W;
    private Subscription X;
    private boolean Y;
    private boolean Z;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f113853z;

    class a extends rx.c<List<DownloadTaskFile>> {
        final /* synthetic */ int val$nextNum;
        final /* synthetic */ int[] val$offset;
        final /* synthetic */ HashMap val$payResultMap;
        final /* synthetic */ DownloadTaskFile[] val$pendingDownloadFiles;
        final /* synthetic */ com.kugou.android.common.utils.g0 val$timeMonitor;

        a(com.kugou.android.common.utils.g0 g0Var, DownloadTaskFile[] downloadTaskFileArr, int i11, HashMap map, int[] iArr) {
            this.val$timeMonitor = g0Var;
            this.val$pendingDownloadFiles = downloadTaskFileArr;
            this.val$nextNum = i11;
            this.val$payResultMap = map;
            this.val$offset = iArr;
        }

        @Override // rx.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(List<DownloadTaskFile> list) {
            if ((SwordSwitches.switches6 != null && SwordProxy.proxy1Arg(list, this, 537373423500852L).isSupported) || f.f113849c0 || com.kugou.common.utils.i0.a(list)) {
                return;
            }
            f.this.n0(true, (DownloadTaskFile[]) list.toArray(new DownloadTaskFile[0]), this.val$payResultMap, this.val$offset[0], null);
            int[] iArr = this.val$offset;
            iArr[0] = iArr[0] + list.size();
            this.val$timeMonitor.d("pending-actualDownloadFile:size+" + list.size());
        }

        @Override // rx.Observer
        public void onCompleted() {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 537369128533555L).isSupported) {
                this.val$timeMonitor.b("onCompleted-end:--");
                h.e(f.this);
                if (this.val$pendingDownloadFiles.length % this.val$nextNum != 0 || com.kugou.common.utils.e1.g()) {
                    return;
                }
                f.this.n1(true);
            }
        }

        @Override // rx.Observer
        public void onError(Throwable th2) {
            h.e(f.this);
            KGUncaughtHandler.B(th2);
            th2.printStackTrace();
            if (a2.f106038e) {
                r4.j(KGCommonApplication.getContext(), "Download onError:" + th2.getMessage());
            }
        }
    }

    class b implements Func1<String, Observable<DownloadTaskFile>> {
        final /* synthetic */ HashMap val$allQalityFreeMap;
        final /* synthetic */ HashMap val$chargeMap;
        final /* synthetic */ HashMap val$loadEncryptMap;
        final /* synthetic */ HashMap val$musicInfoFeeResourceDataHashMap;
        final /* synthetic */ HashMap val$payResultMap;
        final /* synthetic */ DownloadTaskFile[] val$pendingDownloadFiles;
        final /* synthetic */ KGSong[] val$pendingKGSongs;
        final /* synthetic */ com.kugou.android.common.utils.g0 val$timeMonitor;

        class a implements Action1<Integer> {
            a() {
            }

            @Override // rx.functions.Action1
            public void call(Integer num) {
                int iIntValue;
                if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(num, this, 533658276734515L).isSupported) {
                    ReentrantReadWriteLock.WriteLock writeLock = f.f113851e0.writeLock();
                    writeLock.lock();
                    if (num == null) {
                        iIntValue = 0;
                    } else {
                        try {
                            iIntValue = num.intValue();
                        } finally {
                            writeLock.unlock();
                        }
                    }
                    AtomicInteger atomicInteger = f.f113850d0;
                    atomicInteger.getAndAdd(-iIntValue);
                    atomicInteger.get();
                    if (atomicInteger.get() < 0) {
                        atomicInteger.set(0);
                    }
                    if (f.f113849c0) {
                        atomicInteger.set(0);
                    }
                }
            }
        }

        b(KGSong[] kGSongArr, com.kugou.android.common.utils.g0 g0Var, HashMap map, HashMap map2, HashMap map3, HashMap map4, DownloadTaskFile[] downloadTaskFileArr, HashMap map5) {
            this.val$pendingKGSongs = kGSongArr;
            this.val$timeMonitor = g0Var;
            this.val$chargeMap = map;
            this.val$loadEncryptMap = map2;
            this.val$allQalityFreeMap = map3;
            this.val$musicInfoFeeResourceDataHashMap = map4;
            this.val$pendingDownloadFiles = downloadTaskFileArr;
            this.val$payResultMap = map5;
        }

        @Override // rx.functions.Func1
        public Observable<DownloadTaskFile> call(String str) {
            DownloadTask downloadTask;
            if (SwordSwitches.switches6 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 528448481326646L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (Observable) swordProxyResultProxy1Arg.result;
                }
            }
            if (f.f113849c0) {
                return null;
            }
            KGMusic[] kGMusicArrE = i.e(this.val$pendingKGSongs);
            this.val$timeMonitor.d("pending-toKGMusicAndInsertMusicDao");
            f.this.O0(this.val$chargeMap, this.val$loadEncryptMap, this.val$allQalityFreeMap, this.val$musicInfoFeeResourceDataHashMap, this.val$pendingKGSongs, kGMusicArrE, this.val$pendingDownloadFiles);
            this.val$timeMonitor.d("pending-initDownloadFiles");
            DownloadTask[] downloadTaskArrK = com.kugou.android.download.e.k(f.this.i(), this.val$pendingDownloadFiles, f.this.f113763x, this.val$payResultMap, null);
            if (f.f113849c0) {
                return null;
            }
            this.val$timeMonitor.d("pending-initiateCanStartDownload");
            j1.a(downloadTaskArrK);
            this.val$timeMonitor.d("pending-bulkAddFile");
            if (f.f113849c0) {
                j1.b();
                return null;
            }
            DownloadTaskDao.d(downloadTaskArrK, new a(), true);
            uv.b.sendBroadcast(new KGIntent("com.kugou.android.add_to_download_task"));
            if (f.f113849c0) {
                DownloadTaskDao.k();
                j1.b();
                return null;
            }
            int length = this.val$pendingDownloadFiles.length;
            for (int i11 = 0; i11 < length; i11++) {
                DownloadTaskFile downloadTaskFile = this.val$pendingDownloadFiles[i11];
                if (downloadTaskFile != null && downloadTaskArrK.length > i11 && (downloadTask = downloadTaskArrK[i11]) != null) {
                    f fVar = f.this;
                    downloadTaskFile.t2(i.c(fVar, downloadTask, fVar.f113757r));
                }
            }
            this.val$timeMonitor.d("pending-bulkAddDownloadTask");
            return Observable.I(this.val$pendingDownloadFiles).f0(Schedulers.io()).J0(Schedulers.io());
        }
    }

    class c extends rx.c<List<DownloadTaskFile>> {
        final /* synthetic */ KGMusic[] val$musics;
        final /* synthetic */ int[] val$offset;
        final /* synthetic */ HashMap val$payResultMap;

        c(HashMap map, int[] iArr, KGMusic[] kGMusicArr) {
            this.val$payResultMap = map;
            this.val$offset = iArr;
            this.val$musics = kGMusicArr;
        }

        @Override // rx.Observer
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onNext(List<DownloadTaskFile> list) {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(list, this, 537558107097143L).isSupported) {
                f.this.n0(true, (DownloadTaskFile[]) list.toArray(new DownloadTaskFile[0]), this.val$payResultMap, this.val$offset[0], this.val$musics);
                int[] iArr = this.val$offset;
                iArr[0] = iArr[0] + list.size();
            }
        }

        @Override // rx.Observer
        public void onCompleted() {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 537553812129846L).isSupported) {
                h.e(f.this);
            }
        }

        @Override // rx.Observer
        public void onError(Throwable th2) {
            h.e(f.this);
        }
    }

    public f() {
        this.f113853z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = -1;
        this.F = false;
        this.G = SongQuality.QUALITY_STANDARD;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.S = false;
        this.T = false;
        this.Z = false;
        m1();
    }

    private com.kugou.common.musicfees.framework.a<KGSong> A0(KGSong kGSong) {
        KGSong kGSongA;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGSong, this, 535548062372915L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (com.kugou.common.musicfees.framework.a) swordProxyResultProxy1Arg.result;
            }
        }
        List<com.kugou.common.musicfees.framework.a<KGSong>> listO = O();
        if (kGSong != null && listO != null && !listO.isEmpty()) {
            for (com.kugou.common.musicfees.framework.a<KGSong> aVar : listO) {
                if (aVar != null && aVar.a() != null && ((kGSongA = aVar.a()) == kGSong || ((kGSong.getMixId() > 0 && kGSong.getMixId() == kGSongA.getMixId()) || (!TextUtils.isEmpty(kGSong.getHashValue()) && kGSong.getHashValue().equalsIgnoreCase(kGSongA.getHashValue()))))) {
                    return aVar;
                }
            }
        }
        return null;
    }

    private com.kugou.common.musicfees.mediastore.entity.e B0(KGSong kGSong) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGSong, this, 535556652307509L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (com.kugou.common.musicfees.mediastore.entity.e) swordProxyResultProxy1Arg.result;
            }
        }
        com.kugou.common.musicfees.framework.a<KGSong> aVarA0 = A0(kGSong);
        if (aVarA0 == null || aVarA0.b() == null) {
            return null;
        }
        return da0.j.b(aVarA0.b(), this.G);
    }

    public static void E1(List<Long> list) throws Throwable {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(list, null, 535771400675383L).isSupported) {
            List<KGMusic> listJ = com.kugou.framework.database.v.J(list);
            DownloadTaskDao.r(listJ);
            if (ListUtil.l(listJ)) {
                return;
            }
            boolean zN = da0.a.N();
            Bundle bundleM = da0.a.M();
            Initiator initiatorO = da0.a.O();
            ArrayList arrayList = new ArrayList();
            Iterator<KGMusic> it = listJ.iterator();
            while (it.hasNext()) {
                arrayList.add(KGSong.fromKGMusic(it.next()));
            }
            f fVar = new f(arrayList, bundleM, zN);
            fVar.r1(true);
            fVar.c(initiatorO);
            MusicFeesInterface musicFeesInterface = (MusicFeesInterface) oa0.a.b().a(MusicFeesInterface.class);
            Activity activityD = ActivityHolder.e().d();
            if (activityD instanceof AbsFrameworkActivity) {
                musicFeesInterface.g((AbsFrameworkActivity) activityD);
            }
            fVar.T(musicFeesInterface);
            fVar.C1(listJ);
        }
    }

    private boolean L0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535792875512372L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<KGSong>> listF = f();
        if (listF != null && listF.size() != 0) {
            Iterator<com.kugou.common.musicfees.framework.a<KGSong>> it = listF.iterator();
            while (it.hasNext()) {
                if (f0.t(it.next(), this.G, e1())) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean N0() {
        com.kugou.common.musicfees.framework.a<KGSong> next;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535827235251252L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<KGSong>> listF = f();
        if (listF != null && !listF.isEmpty()) {
            Iterator<com.kugou.common.musicfees.framework.a<KGSong>> it = listF.iterator();
            while (it.hasNext() && (next = it.next()) != null && next.b() != null) {
                com.kugou.common.musicfees.mediastore.entity.e eVarO = o(next.b());
                if (eVarO != null && MusicPkgFeeUtilsV3.u(eVarO.S())) {
                    if (!a2.f106038e) {
                        return true;
                    }
                    com.kugou.common.musicfees.framework.utils.a.d(f113847a0, "hasServerDownloadPrivilege song: " + eVarO.A());
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O0(HashMap<String, Boolean> map, HashMap<String, Boolean> map2, HashMap<String, Boolean> map3, HashMap<KGSong, Boolean> map4, @Nullable KGSong[] kGSongArr, KGMusic[] kGMusicArr, DownloadTaskFile[] downloadTaskFileArr) {
        boolean z11;
        boolean z12;
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy7Arg(map, map2, map3, map4, kGSongArr, kGMusicArr, downloadTaskFileArr, this, 535745630871601L).isSupported) {
            String strN = DownloadedBehaviorUtil.O().N();
            for (int i11 = 0; i11 < kGMusicArr.length; i11++) {
                int quality = kGMusicArr[i11].getQuality();
                if (kGSongArr == null) {
                    z11 = false;
                } else if (this.M && kGSongArr[i11].getMusicCloudInfo() != null && this.O) {
                    quality = kGSongArr[i11].getMusicCloudInfo().h();
                    z11 = false;
                } else {
                    boolean zContainsKey = map4.containsKey(kGSongArr[i11]);
                    if (this.O && this.Q && kGSongArr[i11].getMusicCloudInfo() != null && (zContainsKey || kGSongArr[i11].getMusicCloudInfo().getMixId() <= 0 || f0.U(kGSongArr[i11].getCharge()))) {
                        quality = kGSongArr[i11].getMusicCloudInfo().h();
                        z11 = true;
                    } else {
                        quality = kGSongArr[i11].getSongQuality();
                        kGMusicArr[i11].setMusicCloudInfo(null);
                        z11 = false;
                    }
                }
                if (!this.M && kGMusicArr[i11].getIsMusicCloud() && !this.Q) {
                    kGMusicArr[i11].setMusicCloudInfo(null);
                }
                DownloadTaskFile downloadTaskFileT4 = DownloadTaskFile.t4(new DownloadTaskFile(), kGMusicArr[i11].toKGFile(SongQuality.intToSongQuality(quality), true));
                downloadTaskFileArr[i11] = downloadTaskFileT4;
                downloadTaskFileT4.s4(kGMusicArr[i11].getAlbumID());
                if (d1() && !this.O) {
                    downloadTaskFileArr[i11].x2(1);
                }
                if (MusicCloudManager.c6().Wl(kGMusicArr[i11].getMixId(), kGMusicArr[i11].getHashValue()) && kGMusicArr[i11].getMixId() <= 0) {
                    downloadTaskFileArr[i11].x2(20);
                }
                if (kGSongArr != null) {
                    DownBehaviorUitl.b bVar = new DownBehaviorUitl.b();
                    bVar.f117540a = this.U;
                    bVar.f117541b = downloadTaskFileArr[i11].U0();
                    bVar.f117542c = downloadTaskFileArr[i11].x0();
                    DownBehaviorUitl.Q().U(bVar, false);
                    DownloadedBehaviorUtil.O().Q(downloadTaskFileArr[i11].x0(), strN, false);
                    if ((this.O || z11) && ((this.M || this.Q) && kGSongArr[i11].getMusicCloudInfo() != null && !TextUtils.isEmpty(kGSongArr[i11].getMusicCloudInfo().d()))) {
                        downloadTaskFileArr[i11].P2(kGSongArr[i11].getMusicCloudInfo().d());
                        downloadTaskFileArr[i11].U3(quality);
                        downloadTaskFileArr[i11].S2(kGSongArr[i11].getMusicCloudInfo().e());
                        MusicCloudFile musicCloudFileHa = MusicCloudManager.c6().ha(downloadTaskFileArr[i11].getMixId(), downloadTaskFileArr[i11].X());
                        if (musicCloudFileHa != null && musicCloudFileHa.getMusicCloudInfo() != null) {
                            downloadTaskFileArr[i11].k2(musicCloudFileHa.getAudioId());
                            downloadTaskFileArr[i11].L2(musicCloudFileHa.getMusicCloudInfo().b());
                            downloadTaskFileArr[i11].q3(musicCloudFileHa.getMusicCloudInfo().getMixId());
                            downloadTaskFileArr[i11].U3(musicCloudFileHa.getMusicCloudInfo().h());
                            downloadTaskFileArr[i11].S2(musicCloudFileHa.getMusicCloudInfo().e());
                            downloadTaskFileArr[i11].r3("musicCloudFile");
                            String fileName = musicCloudFileHa.getFileName();
                            if (!TextUtils.isEmpty(fileName)) {
                                downloadTaskFileArr[i11].y3(fileName.replace(VLConstants.THIS_STRING + musicCloudFileHa.getMusicCloudInfo().b(), ""));
                            }
                        }
                        DownloadTaskFile downloadTaskFile = downloadTaskFileArr[i11];
                        downloadTaskFile.T2(KGMusic.makeDownFileKey(downloadTaskFile.P(), kGSongArr[i11].getHashValue(), SongQuality.intToSongQuality(quality), kGSongArr[i11].getMixId()));
                    }
                } else {
                    MusicCloudFile musicCloudFileHa2 = MusicCloudManager.c6().ha(downloadTaskFileArr[i11].getMixId(), downloadTaskFileArr[i11].X());
                    if (musicCloudFileHa2 != null && musicCloudFileHa2.getMusicCloudInfo() != null) {
                        downloadTaskFileArr[i11].k2(musicCloudFileHa2.getAudioId());
                        downloadTaskFileArr[i11].L2(musicCloudFileHa2.getMusicCloudInfo().b());
                        downloadTaskFileArr[i11].q3(musicCloudFileHa2.getMusicCloudInfo().getMixId());
                        downloadTaskFileArr[i11].U3(musicCloudFileHa2.getMusicCloudInfo().h());
                        downloadTaskFileArr[i11].S2(musicCloudFileHa2.getMusicCloudInfo().e());
                        downloadTaskFileArr[i11].r3("musicCloudFile");
                        String fileName2 = musicCloudFileHa2.getFileName();
                        if (!TextUtils.isEmpty(fileName2)) {
                            downloadTaskFileArr[i11].y3(fileName2.replace(VLConstants.THIS_STRING + musicCloudFileHa2.getMusicCloudInfo().b(), ""));
                        }
                    }
                }
                if (map != null && map.containsKey(downloadTaskFileArr[i11].V0())) {
                    downloadTaskFileArr[i11].b3(true);
                }
                if (this.O || map2 == null || !map2.containsKey(downloadTaskFileArr[i11].V0())) {
                    z12 = true;
                } else {
                    z12 = true;
                    downloadTaskFileArr[i11].I2(true);
                }
                if (G()) {
                    downloadTaskFileArr[i11].g3(z12);
                }
                if (kGMusicArr[i11].getSongSource() == 11) {
                    downloadTaskFileArr[i11].x2(13);
                    downloadTaskFileArr[i11].r3("kUgcLocalFile");
                }
                if (downloadTaskFileArr[i11].u() == 0) {
                    downloadTaskFileArr[i11].x2(1);
                }
                if (B() || com.kugou.framework.musicfees.limited.c.c(downloadTaskFileArr[i11])) {
                    downloadTaskFileArr[i11].r3("my_asset_down");
                } else if (map3.containsKey(downloadTaskFileArr[i11].V0())) {
                    downloadTaskFileArr[i11].r3("all_qality_free_down");
                }
                if (k90.a.v(downloadTaskFileArr[i11].getAudioType())) {
                    k90.a.b(downloadTaskFileArr[i11]);
                } else {
                    this.Y = false;
                }
            }
            Map<String, Long> mapD0 = com.kugou.framework.database.v.d0(downloadTaskFileArr);
            for (int i12 = 0; i12 < downloadTaskFileArr.length; i12++) {
                DownloadTaskFile downloadTaskFile2 = downloadTaskFileArr[i12];
                Long l11 = mapD0.get(downloadTaskFile2.getMixId() + downloadTaskFile2.V0());
                downloadTaskFile2.r4(l11 == null ? -1L : l11.longValue());
                if (kGMusicArr.length > i12 && downloadTaskFile2.p4() > -1) {
                    kGMusicArr[i12].setSid(downloadTaskFile2.p4());
                }
            }
        }
    }

    private void P0(HashMap<String, com.kugou.common.musicfees.framework.a<KGSong>> map, DownloadTaskFile[] downloadTaskFileArr) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(map, downloadTaskFileArr, this, 535741335904304L).isSupported) {
            for (DownloadTaskFile downloadTaskFile : downloadTaskFileArr) {
                if (com.kugou.common.utils.e1.j()) {
                    downloadTaskFile.t2(true);
                } else {
                    DownloadTask downloadTask = new DownloadTask();
                    downloadTask.H0(downloadTaskFile.x0());
                    downloadTask.I0(1);
                    downloadTask.c1(downloadTaskFile.l1());
                    downloadTask.L0(1);
                    downloadTask.R0(downloadTaskFile.Y());
                    downloadTask.F0(this.f113763x);
                    if (downloadTaskFile.getFilesize() == 0 && a2.O()) {
                        a2.m("zedl", "addDownloadFIlesize = 0:trackname" + downloadTaskFile.getTrackName() + downloadTaskFile.x0());
                    }
                    downloadTask.S0(downloadTaskFile.getFilesize());
                    downloadTask.X0(downloadTaskFile.Q0() == null ? "" : downloadTaskFile.Q0());
                    downloadTask.P0(downloadTaskFile.h());
                    downloadTask.W0(downloadTaskFile.getMixId());
                    downloadTask.f1(downloadTaskFile.v1() != null ? downloadTaskFile.v1() : "");
                    downloadTask.G0(downloadTaskFile.L1() ? 1 : 0);
                    downloadTask.Y0(downloadTaskFile.V0());
                    com.kugou.common.musicfees.framework.a<KGSong> aVar = map != null ? map.get(downloadTaskFile.V0()) : null;
                    if (aVar != null) {
                        downloadTask.g1(com.kugou.android.download.e.f(aVar, SongQuality.intToSongQuality(downloadTask.W())));
                    }
                    downloadTaskFile.t2(i.c(this, downloadTask, this.f113757r));
                }
            }
        }
    }

    private boolean S0() {
        int i11;
        com.kugou.common.musicfees.mediastore.entity.e eVarO;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535702681197623L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<T>> list = this.f100907k;
        if (list == 0 || list.size() <= 0) {
            i11 = 0;
        } else {
            i11 = 0;
            for (int i12 = 0; i12 < this.f100907k.size(); i12++) {
                com.kugou.common.musicfees.framework.a aVar = (com.kugou.common.musicfees.framework.a) this.f100907k.get(i12);
                if (aVar != null && (eVarO = o(aVar.b())) != null && !f0.F0(eVarO)) {
                    i11++;
                }
            }
        }
        return i11 > 1 && i11 == this.f113762w;
    }

    private boolean X0(KGSong kGSong, SongQuality songQuality) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(kGSong, songQuality, this, 535642551654961L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (kGSong != null && songQuality != null) {
            return (kGSong.getCharge() & 1092) > 0;
        }
        if (a2.O()) {
            throw null;
        }
        return false;
    }

    private boolean Z0() {
        com.kugou.common.musicfees.mediastore.entity.e eVarO;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535689796295732L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<T>> list = this.f100907k;
        if (list == 0 || list.size() <= 0 || this.f100907k.get(0) == null || (eVarO = o(((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).b())) == null) {
            return true;
        }
        return (f0.v0(eVarO.i()) || f0.k0(eVarO)) ? false : true;
    }

    private boolean a1() {
        com.kugou.common.musicfees.mediastore.entity.e eVarO;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535685501328435L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<T>> list = this.f100907k;
        if (list == 0 || list.size() <= 0 || this.f100907k.get(0) == null || (eVarO = o(((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).b())) == null) {
            return true;
        }
        return !f0.v0(eVarO.i()) && f0.k0(eVarO);
    }

    public static boolean c1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 535535177471024L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return com.kugou.android.useraccount.vippage.i.k() && !hx.a.g2();
    }

    public static boolean f1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 535530882503223L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return com.kugou.android.useraccount.vippage.i.m() && hx.a.g2();
    }

    private void j1() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535840120153143L).isSupported) {
            this.S = true;
            this.f100908l.Q(true, null);
        }
    }

    private boolean k1(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 535835825185846L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<T>> list = this.f100909m;
        com.kugou.common.musicfees.mediastore.entity.e eVarB = (list == 0 || list.size() <= 0) ? null : ((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b();
        if (hx.a.d1() < i11 && hx.a.z2()) {
            if (eVarB == null || f0.d(o(eVarB))) {
                r4.j(KGCommonApplication.getContext(), "本月付费下载数量已用完");
            } else {
                r4.j(KGCommonApplication.getContext(), "本月付费下载数量已用完");
            }
            return true;
        }
        if (hx.a.d1() < i11 && hx.a.i2()) {
            this.f100906j.f(true);
            r4.j(KGCommonApplication.getContext(), "本月付费下载数量已用完");
            return true;
        }
        if (hx.a.d1() >= i11 || !hx.a.n2()) {
            return false;
        }
        this.f100906j.f(true);
        r4.j(KGCommonApplication.getContext(), "付费下载数量已用完");
        this.f100908l.A("付费下载数量已用完", "download_music_dialog", null);
        return true;
    }

    private void l1() {
        List<com.kugou.common.musicfees.framework.a<T>> list;
        if ((SwordSwitches.switches6 != null && SwordProxy.proxy0Arg(this, 535848710088241L).isSupported) || (list = this.f100907k) == 0 || list.size() == 0) {
            return;
        }
        ArrayList<com.kugou.common.musicfees.framework.a> arrayList = new ArrayList();
        arrayList.addAll(this.f100907k);
        for (com.kugou.common.musicfees.framework.a aVar : arrayList) {
            if (aVar != null && aVar.a() != null && aVar.b() != null) {
                ((KGSong) aVar.a()).setBehavior("download");
                ((KGSong) aVar.a()).setSongQuality(((KGSong) aVar.a()).getNearestSongQuality(this.f113757r).getType());
                if (f0.m0(aVar.b().i())) {
                    this.f113756q.remove(aVar.a());
                }
            }
        }
    }

    public static void m1() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(null, 535900249696309L).isSupported) {
            f113849c0 = false;
            f113848b0 = false;
            com.kugou.framework.service.ipc.iservice.globalvalue.g.m(2731, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:111:0x01be A[PHI: r1 r9 r17
      0x01be: PHI (r1v17 long) = (r1v18 long), (r1v18 long), (r1v19 long) binds: [B:137:0x021b, B:140:0x0220, B:110:0x01bc] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r9v4 com.kugou.common.filemanager.entity.DownloadTaskFile[]) = 
      (r9v5 com.kugou.common.filemanager.entity.DownloadTaskFile[])
      (r9v5 com.kugou.common.filemanager.entity.DownloadTaskFile[])
      (r28v0 com.kugou.common.filemanager.entity.DownloadTaskFile[] A[IMMUTABLE_TYPE, METHOD_ARGUMENT])
     binds: [B:137:0x021b, B:140:0x0220, B:110:0x01bc] A[DONT_GENERATE, DONT_INLINE]
      0x01be: PHI (r17v6 long) = (r17v7 long), (r17v7 long), (r17v9 long) binds: [B:137:0x021b, B:140:0x0220, B:110:0x01bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:71:0x0107  */
    public void n0(boolean z11, DownloadTaskFile[] downloadTaskFileArr, HashMap<String, com.kugou.common.musicfees.framework.a<KGSong>> map, int i11, KGMusic[] kGMusicArr) {
        long j11;
        boolean z12;
        KGMusic[] kGMusicArr2;
        long j12;
        KGMusic kGMusic;
        int i12;
        com.kugou.common.musicfees.framework.a<KGSong> aVar;
        DownExtraInfoBiManager.DownExtraInfo downExtraInfoM;
        downloadTaskFileArr = downloadTaskFileArr;
        KGMusic[] kGMusicArr3 = kGMusicArr;
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy5Arg(Boolean.valueOf(z11), downloadTaskFileArr, map, Integer.valueOf(i11), kGMusicArr, this, 535737040936503L).isSupported) && !f113849c0) {
            String[] strArr = new String[downloadTaskFileArr.length];
            for (int i13 = 0; i13 < downloadTaskFileArr.length; i13++) {
                DownloadTaskFile downloadTaskFile = downloadTaskFileArr[i13];
                if (downloadTaskFile != null) {
                    strArr[i13] = downloadTaskFile.x0();
                }
            }
            KuqunUtilsCommon.c("zhpu_down_add");
            long[] jArrD = com.kugou.common.filemanager.service.util.b.d(downloadTaskFileArr, sx.a.a(i()), (!com.kugou.common.utils.e1.j() || this.F || f113848b0) ? false : true, false, true);
            KuqunUtilsCommon.o("zhpu_down_add");
            for (int i14 = 0; i14 < downloadTaskFileArr.length; i14++) {
                if (downloadTaskFileArr[i14] != null && !TextUtils.isEmpty(strArr[i14]) && !TextUtils.equals(strArr[i14], downloadTaskFileArr[i14].x0()) && (downExtraInfoM = DownExtraInfoBiManager.N().M(strArr[i14])) != null) {
                    DownExtraInfoBiManager.f117544d.remove(strArr[i14]);
                    downExtraInfoM.hasPutSp = false;
                    DownExtraInfoBiManager.N().O(downloadTaskFileArr[i14].x0(), downExtraInfoM, false);
                }
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            DownloadTask[] downloadTaskArrL = com.kugou.android.download.e.l(i(), downloadTaskFileArr, jArrD, this.f113763x, map, null);
            if (downloadTaskArrL == null || f113849c0) {
                return;
            }
            if (!z11) {
                DownloadTaskDao.d(downloadTaskArrL, null, true);
            } else if (f113849c0) {
                return;
            } else {
                DownloadTaskDao.p0(downloadTaskArrL, strArr);
            }
            j1.d(downloadTaskFileArr, strArr);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (jArrD != null && jArrD.length > 0) {
                DownloadStartUtil.a(downloadTaskFileArr);
            }
            KuqunUtilsCommon.c("zhpu_download_s4");
            if (jArrD == null || jArrD.length <= 0) {
                j11 = jCurrentTimeMillis;
                z12 = false;
            } else {
                long jCurrentTimeMillis3 = jCurrentTimeMillis2;
                int i15 = 0;
                boolean z13 = false;
                while (i15 < jArrD.length) {
                    if (downloadTaskArrL[i15] == null) {
                        kGMusicArr2 = kGMusicArr3;
                        j12 = jCurrentTimeMillis;
                    } else {
                        if (f113849c0) {
                            return;
                        }
                        if (this.F) {
                            kGMusicArr2 = kGMusicArr3;
                            j12 = jCurrentTimeMillis;
                        } else {
                            if (a2.f106038e) {
                                jCurrentTimeMillis3 = System.currentTimeMillis();
                            }
                            boolean zJ1 = downloadTaskFileArr[i15].J1();
                            if (this.M) {
                                j12 = jCurrentTimeMillis;
                            } else {
                                if (this.Q) {
                                    j12 = jCurrentTimeMillis;
                                    if (downloadTaskFileArr[i15].u() != 20) {
                                    }
                                } else {
                                    j12 = jCurrentTimeMillis;
                                }
                                if (!z11 && (aVar = g0().get(downloadTaskArrL[i15].T())) != null && aVar.b() != null) {
                                    com.kugou.common.musicfees.mediastore.entity.e eVarO = o(aVar.b());
                                    boolean z14 = (f0.n0(eVarO.i()) || f0.b0(eVarO)) ? false : true;
                                    if (z14) {
                                        u90.b.e().a(jArrD[i15]);
                                    }
                                    if (a2.f106038e) {
                                        a2.D("DownFeeSongPromptMgr", "name = " + eVarO.A() + ", isfee = " + z14);
                                    }
                                }
                                if (a2.f106038e) {
                                    jCurrentTimeMillis2 += System.currentTimeMillis() - jCurrentTimeMillis3;
                                }
                                boolean z15 = com.kugou.common.utils.e1.j() || i.c(this, downloadTaskArrL[i15], this.f113757r);
                                downloadTaskFileArr[i15].t2(z15);
                                if (!z15) {
                                    kGMusicArr2 = kGMusicArr;
                                }
                            }
                            long j13 = jArrD[i15];
                            if (j13 > 0 && downloadTaskArrL[i15] != null) {
                                if (!this.F && !f113848b0 && !f113849c0 && (!zJ1 || !com.kugou.common.utils.e1.j())) {
                                    if (a2.f106038e) {
                                        a2.i("FileStartDownload", HippyBridge.URI_SCHEME_FILE + downloadTaskFileArr[i15].getTrackName());
                                    }
                                    if (downloadTaskFileArr[i15].J1()) {
                                        com.kugou.common.filemanager.service.util.b.P0(jArrD[i15]);
                                    }
                                }
                                kGMusicArr2 = kGMusicArr;
                            } else if (j13 >= 0 && downloadTaskArrL[i15] != null) {
                                DownloadManagerProgressListener.addHistroy(downloadTaskFileArr[i15]);
                                kGMusicArr2 = kGMusicArr;
                                if (kGMusicArr2 == null || kGMusicArr2.length <= (i12 = i15 + i11)) {
                                    kGMusic = new KGMusic();
                                    kGMusic.setHashValue(downloadTaskFileArr[i15].V0());
                                    kGMusic.setSid(downloadTaskArrL[i15].Z());
                                    kGMusic.setFeeAlbumId(downloadTaskArrL[i15].K());
                                    kGMusic.setAlbumID(downloadTaskFileArr[i15].q4());
                                } else {
                                    kGMusic = kGMusicArr2[i12];
                                }
                                DownloadManagerProgressListener.deleteLocalSameMusic(kGMusic, downloadTaskFileArr[i15].Y(), downloadTaskFileArr[i15].getMixId(), 2);
                                DownloadTaskDao.p(downloadTaskArrL[i15].Z(), downloadTaskArrL[i15].W(), downloadTaskArrL[i15].M(), downloadTaskArrL[i15].getMixId());
                                long jK = kGMusic.getSid() != -1 ? com.kugou.framework.service.ipc.iservice.scan.a.k(com.kugou.common.filemanager.service.util.b.T(downloadTaskArrL[i15].N()), kGMusic) : com.kugou.framework.service.ipc.iservice.scan.a.k(com.kugou.common.filemanager.service.util.b.T(downloadTaskArrL[i15].N()), com.kugou.framework.database.v.B(downloadTaskArrL[i15].Z()));
                                if (jK > 0) {
                                    ab0.a.e().a(jK);
                                }
                                uv.b.sendBroadcast(DownloadManagerProgressListener.newIntentOfDownloadFinishBroadcast(downloadTaskFileArr[i15]));
                            } else {
                                kGMusicArr2 = kGMusicArr;
                            }
                            z13 = true;
                        }
                    }
                    i15++;
                    kGMusicArr3 = kGMusicArr2;
                    jCurrentTimeMillis = j12;
                }
                j11 = jCurrentTimeMillis;
                z12 = z13;
            }
            KuqunUtilsCommon.o("zhpu_download_s4");
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            if (a2.f106038e) {
                a2.i("DownFeeSongPromptMgr", "add Download prompt time:" + (jCurrentTimeMillis4 - jCurrentTimeMillis2));
            }
            if (a2.f106038e) {
                a2.i("czfdownload", "startDownload time:" + (jCurrentTimeMillis4 - j11));
            }
            boolean z16 = com.kugou.common.utils.e1.e() > downloadTaskFileArr.length ? true : !z11;
            if (a2.f106038e) {
                a2.i("zedl", "allDownloadAdd:" + z16);
            }
            if (!z11 || z16 || com.kugou.common.utils.e1.g()) {
                n1(z12);
            }
            DownBehaviorUitl.Q().S();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n1(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 535732745969206L).isSupported) {
            KGIntent kGIntent = new KGIntent("com.kugou.android.add_to_download_manager");
            if (!z11) {
                kGIntent.putExtra("is_have_can_down", false);
            }
            DownloadTraceModel downloadTraceModel = this.R;
            if (downloadTraceModel != null && downloadTraceModel.j() > 0) {
                kGIntent.putExtra("download_trace_source", this.R.j());
            }
            uv.b.sendBroadcast(kGIntent);
        }
    }

    private void o0(List<com.kugou.common.musicfees.framework.a<?>> list, com.kugou.common.musicfees.framework.a<KGSong> aVar) {
        com.kugou.common.musicfees.mediastore.entity.e eVarO;
        if ((SwordSwitches.switches6 != null && SwordProxy.proxy2Arg(list, aVar, this, 535668321458743L).isSupported) || aVar == null || (eVarO = o(aVar.b())) == null || f0.v0(eVarO.i()) || f0.k0(eVarO)) {
            return;
        }
        list.add(aVar);
    }

    public static void o1(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), null, 535767105708086L).isSupported) {
            f113848b0 = z11;
            com.kugou.framework.service.ipc.iservice.globalvalue.g.m(2731, z11);
        }
    }

    public static void p1() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(null, 535762810740789L).isSupported) {
            f113849c0 = true;
            f113848b0 = true;
            f113850d0.set(0);
            com.kugou.framework.service.ipc.iservice.globalvalue.g.m(2731, true);
        }
    }

    private void s0(KGSong kGSong) {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(kGSong, this, 535853005055538L).isSupported) && !this.K) {
            this.K = !f0.v0(kGSong.getCharge());
        }
    }

    private boolean t0() {
        long mixId;
        String qualityHash;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535831530218549L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (!da0.h.r(this.G.getType()) || B() || q0() || p0() || N0()) {
            return false;
        }
        ArrayList<KGSong> arrayListC0 = C0();
        int qualityFeeSource = (arrayListC0 == null || arrayListC0.size() <= 0) ? -1 : arrayListC0.get(0).getQualityFeeSource();
        if (arrayListC0 == null || arrayListC0.size() < 1) {
            mixId = 0;
            qualityHash = null;
        } else {
            qualityHash = arrayListC0.get(0).getQualityHash(this.G.getType());
            mixId = arrayListC0.get(0).getMixId();
        }
        boolean zL0 = L0();
        if (!da0.h.s(this.G.getType(), false) && (!zL0 || da0.h.m(this.G.getType()))) {
            return false;
        }
        w1(qualityFeeSource);
        if (!hx.a.b2() && da0.h.p(this.G.getType())) {
            u1(true);
            A1();
            return true;
        }
        f1.a aVar = new f1.a();
        aVar.c(2);
        aVar.d(pb0.b.h(qualityHash, mixId));
        int type = this.G.getType();
        SongQuality songQuality = SongQuality.QUALITY_HIGHEST;
        aVar.f(type == songQuality.getType() ? TXLiveConstants.PLAY_EVT_GET_PLAYINFO_SUCC : TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION);
        if (this.G.getType() == songQuality.getType()) {
            int iE = da0.h.e();
            if (((hx.a.b2() || iE != 1) ? iE : 0) == 0) {
                aVar.a("开通会员即享高品音质下载特权，享受优质音乐");
                aVar.e(f1.f113855a);
            } else {
                aVar.e(f1.f113856b);
                aVar.a("开通豪华VIP即享高品音质下载特权，享受优质音乐");
            }
        } else if (da0.h.i() == 0) {
            aVar.a("开通会员即享无损音质下载特权，步入高保真世界");
            aVar.e(f1.f113855a);
        } else {
            aVar.e(f1.f113856b);
            aVar.a("开通豪华VIP即享无损音质下载特权，步入高保真世界");
        }
        if (!f1.a(this.f100908l, null, aVar)) {
            this.f100908l.J(this.G.getType(), 2, qualityFeeSource, pb0.b.h(qualityHash, mixId));
        }
        u1(true);
        return true;
    }

    private boolean w0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 535814350349361L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if ((D0() & 2) <= 0 && (D0() & 1) <= 0 && 14 == i11) {
            if (!hx.a.E2() && hx.a.H2()) {
                o90.c cVarH = a0.g().h(new ArrayList(this.f100909m), this, H0());
                if (!hx.a.G2() || cVarH.f162546d <= hx.a.d1()) {
                    return false;
                }
                this.f100906j.f(true);
                r4.s(KGCommonApplication.getContext(), hx.a.d1() > 0 ? "下载数量不足，开通概念版VIP升级数量" : "付费下载数量已用完");
                this.f100908l.A(null, "mulity_download_music_dialog", null);
                return true;
            }
            if (!hx.a.g2()) {
                this.f100908l.A(null, "mulity_download_music_dialog", null);
                return true;
            }
            if (!hx.a.z2()) {
                o90.c cVarH2 = a0.g().h(new ArrayList(this.f100909m), this, H0());
                if (cVarH2.f162546d > hx.a.d1()) {
                    if (a2.f106038e) {
                        a2.D("zzm-log", "份额不够--" + cVarH2.f162546d + "--剩下：" + hx.a.d1());
                    }
                    this.f100908l.A("multi_no_remain", "mulity_download_music_dialog", null);
                    return true;
                }
            }
        }
        return false;
    }

    public void A1() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535801465446966L).isSupported) {
            IShoppingCart iShoppingCart = this.f100908l;
            if (iShoppingCart != null) {
                iShoppingCart.Z();
            }
            if (a2.f106038e) {
                a2.D("musicfees", "showLoginDialog...");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v47, types: [java.util.ArrayList] */
    public void B1(Collection<KGSong> collection) {
        ?? R;
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(collection, this, 535728451001909L).isSupported) {
            com.kugou.android.common.utils.g0 g0Var = new com.kugou.android.common.utils.g0("zedl.startMusicDownload");
            g0Var.e();
            this.J = true;
            DownloadStartUtil.f(0, collection);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("removeFileWhileNoExist1:size+");
            sb2.append(collection == null ? 0 : collection.size());
            g0Var.d(sb2.toString());
            DownloadStartUtil.g(collection);
            StringBuilder sb3 = new StringBuilder();
            sb3.append("removeFileWhileNoExist2:size+");
            sb3.append(collection == null ? 0 : collection.size());
            g0Var.d(sb3.toString());
            Collection<KGSong> collectionC = DownloadStartUtil.c(collection, false, true);
            StringBuilder sb4 = new StringBuilder();
            sb4.append("removeFileWhileNoExist3:size+");
            sb4.append(collectionC == null ? 0 : collectionC.size());
            g0Var.d(sb4.toString());
            if (this.M && this.O) {
                R = new ArrayList();
                for (KGSong kGSong : collectionC) {
                    if (kGSong.getMusicCloudInfo() != null && !TextUtils.isEmpty(kGSong.getMusicCloudInfo().d())) {
                        int iH = kGSong.getMusicCloudInfo().h();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(kGSong);
                        Collection<KGSong> collectionR = f0.r(arrayList, iH, f(), this);
                        if (collectionR != null && !collectionR.isEmpty()) {
                            R.addAll(collectionR);
                        }
                    }
                }
            } else {
                R = f0.r(collectionC, DefaultPrefs.R0().a0(), f(), this);
            }
            StringBuilder sb5 = new StringBuilder();
            sb5.append("checkAndDeleteRepeatQualityCheck:size+");
            sb5.append(R == 0 ? 0 : R.size());
            g0Var.d(sb5.toString());
            if (R == 0 || R.size() == 0) {
                return;
            }
            HashMap<String, Boolean> map = new HashMap<>();
            HashMap<String, Boolean> map2 = new HashMap<>();
            HashMap<String, Boolean> map3 = new HashMap<>();
            HashMap<KGSong, Boolean> map4 = new HashMap<>();
            i.d(this, map, map2, map3, map4);
            g0Var.d("filterSpecialStatusMps");
            if (i.a(this)) {
                LMFileLog.l(LMFileLog.LFType.DownloadMusic, "startMusicDownload  feeTaskDelegate.checkBulkIntercept 中断返回");
                return;
            }
            KGSong[] kGSongArr = (KGSong[]) R.toArray(new KGSong[R.size()]);
            int length = kGSongArr.length;
            DownloadTaskFile[] downloadTaskFileArr = new DownloadTaskFile[length];
            i.b(kGSongArr);
            g0Var.d("checkNetSongReadyToAddIntent:songsNoDuplicateSize+" + kGSongArr.length);
            try {
                HashMap<String, com.kugou.common.musicfees.framework.a<KGSong>> mapG0 = g0();
                if (length <= 0 || !com.kugou.common.utils.e1.j() || com.kugou.common.utils.e1.b() <= 0) {
                    KGMusic[] kGMusicArrE = i.e(kGSongArr);
                    O0(map, map2, map3, map4, kGSongArr, kGMusicArrE, downloadTaskFileArr);
                    P0(mapG0, downloadTaskFileArr);
                    n0(false, downloadTaskFileArr, mapG0, 0, kGMusicArrE);
                } else {
                    int iMin = Math.min(length, com.kugou.common.utils.e1.b());
                    int iE = com.kugou.common.utils.e1.e() <= 0 ? iMin : com.kugou.common.utils.e1.e();
                    KGSong[] kGSongArr2 = new KGSong[iMin];
                    DownloadTaskFile[] downloadTaskFileArr2 = new DownloadTaskFile[iMin];
                    int i11 = length - iMin;
                    DownloadTaskFile[] downloadTaskFileArr3 = new DownloadTaskFile[i11];
                    System.arraycopy(kGSongArr, 0, kGSongArr2, 0, iMin);
                    KGMusic[] kGMusicArrE2 = i.e(kGSongArr2);
                    g0Var.d("toKGMusicAndInsertMusicDao:firstKGSongSize+" + iMin);
                    int i12 = iE;
                    O0(map, map2, map3, map4, kGSongArr2, kGMusicArrE2, downloadTaskFileArr2);
                    g0Var.d("initDownloadFiles：musics.lenth:--" + kGMusicArrE2.length);
                    P0(mapG0, downloadTaskFileArr2);
                    com.kugou.common.utils.e1.f106137c = (System.currentTimeMillis() - com.kugou.common.utils.e1.f106135a) - com.kugou.common.utils.e1.f106136b;
                    n0(false, downloadTaskFileArr2, mapG0, 0, kGMusicArrE2);
                    ReentrantReadWriteLock.WriteLock writeLock = f113851e0.writeLock();
                    writeLock.lock();
                    try {
                        f113850d0.getAndAdd(i11);
                        writeLock.unlock();
                        if (iMin > 0 && i11 > 0) {
                            g0Var.d("pendingDownloadFiles：lenth:--" + i11);
                            int length2 = kGSongArr.length - iMin;
                            KGSong[] kGSongArr3 = new KGSong[length2];
                            System.arraycopy(kGSongArr, iMin, kGSongArr3, 0, length2);
                            da0.a.Q(this.f100910n);
                            da0.a.P(this.f113758s);
                            da0.a.R(i());
                            h.b(this);
                            com.kugou.common.useraccount.utils.o.b(this.W, this.X);
                            this.W = Observable.P("").E(new b(kGSongArr3, g0Var, map, map2, map3, map4, downloadTaskFileArr3, mapG0)).b(i12).J0(Schedulers.io()).f0(Schedulers.io()).E0(new a(g0Var, downloadTaskFileArr3, i12, mapG0, new int[]{0}));
                        }
                    } catch (Throwable th2) {
                        writeLock.unlock();
                        throw th2;
                    }
                }
            } catch (Exception e11) {
                KGUncaughtHandler.B(e11);
                e11.printStackTrace();
                if (a2.f106038e) {
                    r4.j(KGCommonApplication.getContext(), "Download Exception:" + e11.getMessage());
                }
            }
            g0Var.b("first-end:--");
        }
    }

    public ArrayList<KGSong> C0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535788580545075L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (ArrayList) swordProxyResultProxy0Arg.result;
            }
        }
        return this.f113756q;
    }

    public void C1(List<KGMusic> list) {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(list, this, 535749925838898L).isSupported) && !ListUtil.l(list)) {
            D1((KGMusic[]) list.toArray(new KGMusic[0]));
        }
    }

    public int D0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535509407666738L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f100899c;
    }

    public void D1(KGMusic[] kGMusicArr) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(kGMusicArr, this, 535754220806195L).isSupported) {
            HashMap<String, Boolean> map = new HashMap<>();
            HashMap<String, Boolean> map2 = new HashMap<>();
            HashMap<String, Boolean> map3 = new HashMap<>();
            HashMap<KGSong, Boolean> map4 = new HashMap<>();
            int length = kGMusicArr.length;
            DownloadTaskFile[] downloadTaskFileArr = new DownloadTaskFile[length];
            O0(map, map2, map3, map4, null, kGMusicArr, downloadTaskFileArr);
            KuqunUtilsCommon.c("zhpu_down_add");
            try {
                HashMap<String, com.kugou.common.musicfees.framework.a<KGSong>> mapG0 = g0();
                if (length <= 0 || !com.kugou.common.utils.e1.j()) {
                    n0(true, downloadTaskFileArr, mapG0, 0, kGMusicArr);
                } else {
                    int iE = com.kugou.common.utils.e1.e();
                    int[] iArr = {0};
                    h.b(this);
                    com.kugou.common.useraccount.utils.o.b(this.W, this.X);
                    Observable observableI = Observable.I(downloadTaskFileArr);
                    if (iE <= 0) {
                        iE = 100;
                    }
                    this.X = observableI.b(iE).J0(Schedulers.io()).f0(Schedulers.io()).E0(new c(mapG0, iArr, kGMusicArr));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                if (a2.f106038e) {
                    r4.j(KGCommonApplication.getContext(), "Download Exception:" + e11.getMessage());
                }
            }
        }
    }

    public String E0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535870184924726L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        if ((this.f100899c & 1) <= 0 || this.f113762w <= 0) {
            return null;
        }
        return "所选歌曲有" + this.f113762w + "首无版权，不支持升级";
    }

    public pb0.b F0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535582422111795L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (pb0.b) swordProxyResultProxy0Arg.result;
            }
        }
        return this.H;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public void F1() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535664026491446L).isSupported) {
            if (this.f100907k.size() == 1 && ((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).b() != null) {
                com.kugou.common.musicfees.mediastore.entity.e eVarO = o(((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).b());
                if (f0.I(eVarO)) {
                    com.kugou.framework.statistics.apm.d.d(3);
                } else if (!f0.a0(eVarO)) {
                    this.B = true;
                    com.kugou.framework.statistics.apm.d.d(1);
                } else if (f0.n0(eVarO.H())) {
                    com.kugou.framework.statistics.apm.d.d(2);
                    this.B = false;
                } else {
                    com.kugou.framework.statistics.apm.d.d(1);
                }
            }
            List<com.kugou.common.musicfees.framework.a<T>> list = this.f100909m;
            if (list != 0) {
                list.clear();
            } else {
                this.f100909m = new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            List<com.kugou.common.musicfees.framework.a<T>> list2 = this.f100907k;
            if (list2 == 0 && list2.size() == 0) {
                return;
            }
            if (u() && this.f100907k.size() > 0 && L((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)) && o(((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).b()) != null && !f0.b0(o(((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).b())) && f0.I(o(((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).b()))) {
                this.f100909m.add((com.kugou.common.musicfees.framework.a<T>) ((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)));
                return;
            }
            ArrayList<com.kugou.common.musicfees.framework.a> arrayList2 = new ArrayList();
            this.f113762w = 0;
            Iterator it = this.f100907k.iterator();
            while (it.hasNext()) {
                com.kugou.common.musicfees.framework.a aVar = (com.kugou.common.musicfees.framework.a) it.next();
                if (aVar != null && aVar.b() != null) {
                    if (f0.m0(o(aVar.b()).i())) {
                        o0(arrayList, aVar);
                        s0((KGSong) aVar.a());
                    }
                    if (f0.Y(o(aVar.b()))) {
                        arrayList2.add(aVar);
                        this.f113762w++;
                    } else if (L(aVar) && !f0.b0(o(aVar.b()))) {
                        this.f100909m.add((com.kugou.common.musicfees.framework.a<T>) aVar);
                    }
                }
            }
            if (arrayList2.size() > 0) {
                for (com.kugou.common.musicfees.framework.a aVar2 : arrayList2) {
                    if (!this.Q || aVar2.a() == null || ((KGSong) aVar2.a()).getMusicCloudInfo() == null) {
                        this.f113756q.remove(aVar2.a());
                    }
                    if (a2.f106038e) {
                        a2.i("suntest", "remove forbiden song" + ((KGSong) aVar2.a()).getDisplayName());
                    }
                }
            }
        }
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    /* JADX INFO: renamed from: G0 */
    public com.kugou.common.musicfees.mediastore.entity.j getResource(KGSong kGSong) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGSong, this, 535779990610481L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (com.kugou.common.musicfees.mediastore.entity.j) swordProxyResultProxy1Arg.result;
            }
        }
        return f0.P0(kGSong.toMusic());
    }

    public SongQuality H0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535573832177201L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy0Arg.result;
            }
        }
        return this.G;
    }

    public Bundle I0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535861594990132L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (Bundle) swordProxyResultProxy0Arg.result;
            }
        }
        return this.f113758s;
    }

    public DownloadTraceModel J0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535591012046389L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (DownloadTraceModel) swordProxyResultProxy0Arg.result;
            }
        }
        return this.R;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public boolean K() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535694091263029L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return super.K();
    }

    public boolean K0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535857300022835L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.K;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public boolean L(com.kugou.common.musicfees.framework.a<KGSong> aVar) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(aVar, this, 535676911393841L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        Parcelable parcelableA = aVar.a();
        if (parcelableA instanceof KGMusicWrapper) {
            KGMusicWrapper kGMusicWrapper = (KGMusicWrapper) parcelableA;
            if (SystemUtils.X3() || a2.f106038e) {
                throw new ClassCastException(String.format("参数类型出错，source:%s dName:%s mLinkSource:%s", Integer.valueOf(this.f100912p), kGMusicWrapper.getDisplayName(), Integer.valueOf(kGMusicWrapper.getMusicLinkSource())));
            }
            aVar.e(KGSong.fromKGMusic(kGMusicWrapper.n1()));
        }
        KGSong kGSongA = aVar.a();
        if (this.A || e1()) {
            return false;
        }
        return C() || y() || w() || x() || v() || E() || com.kugou.android.common.entity.z.j(kGSongA) || kGSongA == null || RoamUtils.d() || (kGSongA.getCharge() & 3276) > 0;
    }

    public boolean M0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535797170479669L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<KGSong>> listF = f();
        if (listF != null && listF.size() != 0) {
            for (com.kugou.common.musicfees.framework.a<KGSong> aVar : listF) {
                if (aVar == null || aVar.b() == null || f0.a0(o(aVar.b()))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public int N(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 535672616426544L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        if (this.L) {
            return 0;
        }
        if (V0()) {
            u1(false);
            if (!da0.h.m(this.f113757r.getType())) {
                return 0;
            }
        }
        if (i11 == f113852f0) {
            ArrayList arrayList = new ArrayList();
            Iterator it = this.f100907k.iterator();
            while (it.hasNext()) {
                com.kugou.common.musicfees.framework.a<KGSong> aVar = (com.kugou.common.musicfees.framework.a) it.next();
                if (!L(aVar) || (aVar.b() != null && f0.b0(o(aVar.b())))) {
                    arrayList.add(aVar.a());
                }
            }
            B1(arrayList);
        } else {
            ArrayList<KGSong> arrayList2 = this.f113756q;
            if (arrayList2 != null && arrayList2.size() > 0) {
                B1(this.f113756q);
            }
        }
        return 0;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public void P() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535646846622258L).isSupported) {
            hx.a.N4(0);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (KGSong kGSong : this.f113756q) {
                linkedHashMap.put(kGSong.getHashValue(), kGSong);
            }
            B1(linkedHashMap.values());
        }
    }

    public boolean Q0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535638256687664L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        int i11 = this.f113761v;
        return i11 > 0 && this.f113762w == i11;
    }

    public boolean R0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535565242242103L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.Z;
    }

    public boolean T0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535887364794418L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.I;
    }

    public boolean U0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535844415120944L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.S;
    }

    public boolean V0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535625371785269L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.C;
    }

    public boolean W0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535878774859824L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.F;
    }

    public boolean Y0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535681206361138L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (Q0()) {
            return true;
        }
        List<com.kugou.common.musicfees.framework.a<T>> list = this.f100907k;
        if (list == 0 || list.size() <= 0 || this.f100907k.get(0) == null) {
            return false;
        }
        for (int i11 = 0; i11 < this.f100907k.size(); i11++) {
            com.kugou.common.musicfees.framework.a aVar = (com.kugou.common.musicfees.framework.a) this.f100907k.get(i11);
            int charge = ((KGSong) aVar.a()).getCharge();
            if (aVar.b() != null) {
                charge = aVar.b().i();
            }
            if (!f0.m0(charge)) {
                return false;
            }
        }
        return true;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public void Z() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535603896948784L).isSupported) {
            com.kugou.common.network.checkip.g.b(1002);
        }
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public void a() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535659731524149L).isSupported) {
            super.a();
            List<com.kugou.common.musicfees.framework.a<T>> list = this.f100907k;
            if (list != 0 && list.size() > 0) {
                Iterator it = this.f100907k.iterator();
                while (it.hasNext()) {
                    com.kugou.common.musicfees.framework.a aVar = (com.kugou.common.musicfees.framework.a) it.next();
                    if (aVar != null && aVar.b() != null) {
                        if (d1() && f0.Y(aVar.b()) && ((KGSong) aVar.a()).getMusicCloudInfo() != null) {
                            ((KGSong) aVar.a()).setCharge(aVar.b().i());
                            if (!this.T || this.G == null || ((KGSong) aVar.a()).getMusicCloudInfo().h() > this.G.getType()) {
                                aVar.f(null);
                            }
                        }
                        if (f0.h0(aVar.b())) {
                            MusicTransParamEnenty musicTransParamEnenty = ((KGSong) aVar.a()).getMusicTransParamEnenty();
                            if (musicTransParamEnenty == null) {
                                musicTransParamEnenty = new MusicTransParamEnenty();
                                ((KGSong) aVar.a()).setMusicTransParamEnenty(musicTransParamEnenty);
                            }
                            musicTransParamEnenty.setDisplay(aVar.b().m());
                        }
                        List<com.kugou.common.musicfees.mediastore.entity.e> listL = aVar.b().L();
                        KGSong kGSong = (KGSong) aVar.a();
                        if (aVar.b().y() != null) {
                            kGSong.setQualityMap(aVar.b().y().getQualityMapField());
                        }
                        if (listL != null) {
                            for (com.kugou.common.musicfees.mediastore.entity.e eVar : listL) {
                                int iW = eVar.w();
                                com.kugou.common.musicfees.mediastore.entity.f fVarU = eVar.u();
                                if (com.kugou.android.common.entity.z.b(iW)) {
                                    if (iW == 6) {
                                        kGSong.setHashHigh(eVar.q());
                                        kGSong.setSizeHigh(fVarU.d());
                                    } else if (iW == 101) {
                                        kGSong.setHashViperMastertape(eVar.q());
                                        kGSong.setSizeViperMastertape(fVarU.d());
                                    }
                                }
                            }
                        }
                        MusicTransParamEnenty musicTransParamEnenty2 = ((KGSong) aVar.a()).getMusicTransParamEnenty();
                        if (musicTransParamEnenty2 != null) {
                            ((KGSong) aVar.a()).setQualityMap(musicTransParamEnenty2.getQualityMapField());
                        }
                        if (!d1() && this.f113756q.size() > 1 && this.Q && !f0.Y(aVar.b()) && (((KGSong) aVar.a()).getMusicCloudInfo() == null || ((KGSong) aVar.a()).getMixId() > 0)) {
                            this.Q = false;
                            this.M = false;
                        }
                        if (!k90.a.v(((KGSong) aVar.a()).getAudioType())) {
                            ((KGSong) aVar.a()).setAudioType(k90.a.e(aVar.b()));
                        }
                        ((KGSong) aVar.a()).setOldCpy(aVar.b().B());
                    }
                }
            }
            F1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:199:0x044a  */
    /* JADX WARN: Code duplicated, block: B:206:0x045e  */
    /* JADX WARN: Instruction removed from duplicated block: B:206:0x045e, please report this as an issue */
    @Override // com.kugou.common.musicfees.framework.FeeTask
    public boolean a0() {
        List<com.kugou.common.musicfees.framework.a<T>> list;
        List<com.kugou.common.musicfees.framework.a<T>> list2;
        String string;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535810055382064L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        this.S = false;
        if ((this.M || this.Q) && this.f100908l != null) {
            if (!hx.a.b2()) {
                this.f100908l.Z();
                return true;
            }
            if (!this.I) {
                this.f100908l.N();
                return true;
            }
            if (this.O) {
                this.f100908l.Q(false, F0());
                return true;
            }
        }
        if (this.f100908l != null) {
            hx.b.c().n(45, false);
            String str = "music";
            if (Y0()) {
                if (S0()) {
                    string = KGCommonApplication.getContext().getResources().getString(R.string.fees_dialog_message_copyright_forbidden_multiple_unpublished);
                    BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(KGCommonApplication.getContext(), mb0.b.Ww).setSource(n()));
                } else if (!K()) {
                    string = KGCommonApplication.getContext().getResources().getString(R.string.fees_dialog_message_copyright_forbidden_unpublished);
                    BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(KGCommonApplication.getContext(), mb0.b.Ww).setSource(n()));
                } else if (a1()) {
                    string = KGCommonApplication.getContext().getResources().getString(R.string.fees_dialog_message_listenfree_download_forbidden);
                } else {
                    if (Z0()) {
                        this.L = true;
                        v vVar = new v((KGSong) ((com.kugou.common.musicfees.framework.a) this.f100907k.get(0)).a());
                        vVar.T(j());
                        com.kugou.common.musicfees.framework.e.c().d(vVar);
                        return false;
                    }
                    if (this.f113762w > 1) {
                        c1.a aVarD = c1.d();
                        str = aVarD.f113777b ? "music" : "forbidden";
                        string = aVarD.f113776a;
                    } else {
                        c1.a aVarE = c1.e();
                        str = aVarE.f113777b ? "music" : "forbidden";
                        string = aVarE.f113776a;
                    }
                }
                this.f100908l.A(string, str, null);
                return true;
            }
            l1();
            ArrayList<KGSong> arrayList = this.f113756q;
            boolean z11 = arrayList != null && arrayList.size() == 1;
            String str2 = (!z11 || (list2 = this.f100909m) == 0 || list2.size() <= 0 || this.f100909m.get(0) == null || ((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b() == null || TextUtils.isEmpty(((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b().A())) ? "本歌曲" : "\"" + ((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b().A() + "\"";
            int iD = a0.g().d(this.f100909m, this, z11, H0());
            if (iD != 9 && iD != 13 && (list = this.f100909m) != 0 && !list.isEmpty() && this.f100909m.get(0) != null && ((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b() != null) {
                if (k90.a.s(((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b())) {
                    if (hx.a.b2()) {
                        k90.a.j(this, (com.kugou.common.musicfees.framework.a) this.f100909m.get(0), iD, k90.a.f155963d);
                    } else {
                        this.f100908l.Z();
                    }
                    return true;
                }
                if (k90.a.A(((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b())) {
                    r4.j(KGCommonApplication.getContext(), "该内容来自酷狗音乐App专属，完整版请前往酷狗音乐播放");
                    return true;
                }
                if (d1() && da0.b.e(((com.kugou.common.musicfees.framework.a) this.f100909m.get(0)).b()) && da0.b.b(this, (com.kugou.common.musicfees.framework.a) this.f100909m.get(0))) {
                    return true;
                }
            }
            if (a2.f106038e) {
                a2.D(f113847a0, "[" + iD + ";" + z11 + "]");
            }
            switch (iD) {
                case 1:
                    j1();
                    if (!this.f113853z && this.B && hx.a.g2()) {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (a2.f106038e) {
                        a2.i("statueCode", iD + "");
                    }
                    break;
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 15:
                case 16:
                    this.f100906j.f(true);
                    f1.a aVar = new f1.a();
                    aVar.c(iD);
                    aVar.f(this.f100908l.i());
                    com.kugou.common.musicfees.framework.a aVar2 = (com.kugou.common.musicfees.framework.a) this.f100909m.get(0);
                    if (aVar2 != null && aVar2.a() != null && ((KGSong) aVar2.a()).isFromMyAsset()) {
                        aVar.a("您的音乐包会员已过期，可续费后下载");
                    } else if (!da0.g.k() || aVar2 == null || aVar2.b() == null || !da0.e.m(aVar2.b())) {
                        aVar.a(KGCommonApplication.getContext().getString(R.string.kg_music_pkg_download_msg_v1));
                    } else if (hx.a.b2()) {
                        aVar.a(KGCommonApplication.getContext().getString(R.string.kg_music_pkg_download_msg_logined_v2));
                    } else {
                        aVar.a(KGCommonApplication.getContext().getString(R.string.kg_music_pkg_download_msg_no_login_v2));
                    }
                    if ((iD == 15 || iD == 16) && !hx.a.A1()) {
                        aVar.a(KGCommonApplication.getContext().getString(R.string.fees_dialog_message_copyright_download_forbidden3));
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("应版权方要求，下载");
                    sb2.append(str2);
                    sb2.append("需");
                    sb2.append(hx.a.b2() ? "要" : "登录后");
                    sb2.append("要开通音乐包");
                    this.f100908l.A(sb2.toString(), "download_music_dialog", null);
                    com.kugou.framework.musicfees.feestrengthen.d.c("5", false);
                    pb0.c cVarH = h();
                    if (cVarH != null && cVarH.c() >= 0) {
                        aVar.b(String.valueOf(cVarH.c()) + ",");
                    }
                    this.f113853z = true;
                    com.kugou.framework.statistics.apm.d.d(1);
                    if (hx.a.g2()) {
                        com.kugou.framework.statistics.apm.d.c(com.kugou.framework.statistics.apm.b.c());
                        com.kugou.framework.statistics.apm.d.f(false);
                        com.kugou.framework.statistics.apm.d.a();
                    } else {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (!this.f113853z) {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (a2.f106038e) {
                        a2.i("statueCode", iD + "");
                    }
                    break;
                case 6:
                case 8:
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("应版权方要求，下载");
                    sb3.append(str2);
                    sb3.append("需");
                    sb3.append(hx.a.b2() ? "要" : "登录后");
                    sb3.append("开通VIP");
                    this.f100908l.A(sb3.toString(), "vip", null);
                    if (!this.f113853z) {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (a2.f106038e) {
                        a2.i("statueCode", iD + "");
                    }
                    break;
                case 10:
                    if (!k1(1)) {
                    }
                    if (!this.f113853z) {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (a2.f106038e) {
                        a2.i("statueCode", iD + "");
                        break;
                    }
                case 9:
                case 13:
                case 14:
                default:
                    if (w0(iD)) {
                        return true;
                    }
                    if (!hx.a.b2() && M0()) {
                        this.f100908l.Z();
                        return true;
                    }
                    if ((D0() & 2) > 0) {
                        if (a2.f106038e) {
                            a2.D(f113847a0, "showFeesDialog after donload select dialog");
                        }
                        if (!t0()) {
                            y0();
                            return false;
                        }
                        if (a2.f106038e) {
                            a2.D(f113847a0, "checkFreeQualityFeesDialog return true");
                        }
                        return true;
                    }
                    if ((D0() & 1) > 0) {
                        Bundle bundle = this.f113758s;
                        if (bundle != null) {
                            y1(bundle.getInt("download_action_source", 6));
                        }
                        z0();
                        if (!this.f113853z && this.B && hx.a.g2()) {
                            com.kugou.framework.statistics.apm.d.f(true);
                            com.kugou.framework.statistics.apm.d.a();
                        }
                        return false;
                    }
                    this.f100906j.f(false);
                    this.f100908l.N();
                    if (!this.f113853z) {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (a2.f106038e) {
                        a2.i("statueCode", iD + "");
                    }
                    break;
                    break;
                case 11:
                    this.f100908l.C();
                    com.kugou.framework.statistics.apm.d.d(3);
                    com.kugou.framework.statistics.apm.d.f(true);
                    com.kugou.framework.statistics.apm.d.a();
                    if (!this.f113853z) {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (a2.f106038e) {
                        a2.i("statueCode", iD + "");
                    }
                    break;
                case 12:
                    c1.a aVarE2 = c1.e();
                    this.f100908l.A(aVarE2.f113776a, aVarE2.f113777b ? "music" : "forbidden", null);
                    if (!this.f113853z) {
                        com.kugou.framework.statistics.apm.d.f(true);
                        com.kugou.framework.statistics.apm.d.a();
                    }
                    if (a2.f106038e) {
                        a2.i("statueCode", iD + "");
                    }
                    break;
            }
        }
        return true;
    }

    public boolean b1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535526587535926L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.Q;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public boolean d() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535599601980983L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return com.kugou.common.network.checkip.g.a();
    }

    public boolean d1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535569537209904L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.f113759t == 0 || this.f113756q.size() == 1;
    }

    public boolean e1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535560947274806L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.V;
    }

    public boolean g1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535891659761715L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.J;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public pb0.c h() {
        pb0.c cVar;
        int gif_id;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535805760414263L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (pb0.c) swordProxyResultProxy0Arg.result;
            }
        }
        ArrayList<KGSong> arrayList = this.f113756q;
        if (arrayList == null || arrayList.size() != 1 || ((gif_id = this.f113756q.get(0).getGif_id()) < 0 && gif_id != -2)) {
            cVar = null;
        } else {
            cVar = new pb0.c();
            cVar.f(gif_id);
        }
        DownloadTraceModel downloadTraceModel = this.R;
        if (downloadTraceModel != null && downloadTraceModel.f() > 0) {
            if (cVar == null) {
                cVar = new pb0.c();
            }
            cVar.e(this.R.f());
        }
        return cVar;
    }

    public boolean h1(KGSong kGSong) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(kGSong, this, 535552357340212L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (kGSong == null) {
            return false;
        }
        if ((f0.n0(kGSong.getCharge()) || !f0.q0(kGSong.getFailProcess(), kGSong.getPayType())) && !MusicPkgFeeUtilsV3.n(kGSong.getMusicTransParamEnenty())) {
            return false;
        }
        boolean zJ = com.kugou.framework.musicfees.limited.a.n().j(hx.a.V0(), kGSong.getMixId(), kGSong.getHashValue());
        boolean zI = com.kugou.framework.musicfees.limited.a.n().i(hx.a.V0(), kGSong.getAlbumId());
        com.kugou.common.musicfees.mediastore.entity.e eVarB0 = B0(kGSong);
        boolean z11 = eVarB0 != null && MusicPkgFeeUtilsV3.u(eVarB0.S());
        if (a2.f106038e) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("needBuySong: ");
            sb2.append(kGSong.getDisplayName());
            sb2.append(", mixid = ");
            sb2.append(kGSong.getMixId());
            sb2.append(", getAlbumId = ");
            sb2.append(kGSong.getAlbumId());
            sb2.append(",hasBuySong = ");
            sb2.append(zJ);
            sb2.append(",hasBuyAlbum = ");
            sb2.append(zI);
            sb2.append(", isAdvertFree: ");
            sb2.append(z11);
            sb2.append(", needBuySong = ");
            sb2.append((zJ || zI || z11) ? false : true);
            com.kugou.common.musicfees.framework.utils.a.d("FeeLimitedFreeDataMgr", sb2.toString());
        }
        return (zJ || zI || z11) ? false : true;
    }

    public void i1(SongQuality songQuality) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(songQuality, this, 535706976165424L).isSupported) {
            this.f113757r = songQuality;
            if (this.f113756q == null) {
                return;
            }
            for (int i11 = 0; i11 < this.f113756q.size(); i11++) {
                KGSong kGSong = this.f113756q.get(i11);
                kGSong.setSongQuality(kGSong.getNearestSongQuality(songQuality).getType());
            }
        }
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public com.kugou.common.musicfees.mediastore.entity.e o(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 535698386230326L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (com.kugou.common.musicfees.mediastore.entity.e) swordProxyResultProxy1Arg.result;
            }
        }
        return da0.j.f(eVar, this.G);
    }

    public boolean p0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535822940283955L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (!hx.a.b2()) {
            return false;
        }
        ArrayList<com.kugou.common.musicfees.framework.a> arrayList = new ArrayList(this.f100907k);
        if (arrayList.size() == 0) {
            return false;
        }
        for (com.kugou.common.musicfees.framework.a aVar : arrayList) {
            if (aVar == null || aVar.a() == null || !com.kugou.framework.musicfees.limited.c.b((KGSong) aVar.a())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public boolean q() {
        if (SwordSwitches.switches6 == null) {
            return true;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535608191916081L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return true;
    }

    public boolean q0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535818645316658L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        ArrayList arrayList = new ArrayList(this.f100907k);
        if (arrayList.size() == 0) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!f0.b((com.kugou.common.musicfees.framework.a) it.next())) {
                return false;
            }
        }
        return true;
    }

    public void q1(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 535883069827121L).isSupported) {
            this.I = z11;
        }
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public boolean r() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535651141589555L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.P || this.O;
    }

    public int r0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535543767405618L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        int i11 = 0;
        for (KGSong kGSong : C0()) {
            if (kGSong != null && h1(kGSong)) {
                i11++;
            }
        }
        return i11;
    }

    public void r1(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 535874479892023L).isSupported) {
            this.F = z11;
        }
    }

    @Override // com.kugou.common.musicfees.framework.FeeTask
    public List<com.kugou.common.musicfees.framework.a<KGSong>> s() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535775695643184L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (List) swordProxyResultProxy0Arg.result;
            }
        }
        ArrayList<KGSong> arrayList = this.f113756q;
        if (arrayList == null) {
            return new ArrayList(0);
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (KGSong kGSong : this.f113756q) {
            if (!TextUtils.isEmpty(kGSong.getHashValue()) || !TextUtils.isEmpty(kGSong.getHash_320()) || !TextUtils.isEmpty(kGSong.getSqHash()) || !TextUtils.isEmpty(kGSong.getM4aHash())) {
                arrayList2.add(new com.kugou.common.musicfees.framework.a(kGSong));
            }
        }
        return arrayList2;
    }

    public void s1(boolean z11, boolean z12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Boolean.valueOf(z11), Boolean.valueOf(z12), this, 535895954729012L).isSupported) {
            this.O = z11;
            this.P = z12;
        }
    }

    public void t1(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 535513702634035L).isSupported) {
            this.f100899c = i11;
        }
    }

    public boolean u0() {
        IShoppingCart iShoppingCart;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 535539472438321L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (!c1() || hx.a.n2() || r0() <= 0 || (iShoppingCart = this.f100908l) == null) {
            return false;
        }
        iShoppingCart.A(null, "mulity_download_music_dialog", null);
        return true;
    }

    public void u1(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 535629666752566L).isSupported) {
            this.C = z11;
        }
    }

    public void v0() {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535621076817972L).isSupported) && com.kugou.framework.statistics.apm.d.b()) {
            com.kugou.framework.statistics.apm.d.g();
            com.kugou.framework.statistics.apm.d.d(com.kugou.framework.statistics.apm.d.f118053a);
            com.kugou.framework.statistics.apm.d.e(hx.a.p0());
        }
    }

    public void v1(pb0.b bVar) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(bVar, this, 535586717079092L).isSupported) {
            this.H = bVar;
        }
    }

    public void w1(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 535633961719863L).isSupported) {
            this.E = i11;
        }
    }

    public void x0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535758515773492L).isSupported) {
            f113849c0 = true;
            f113848b0 = true;
            f113850d0.set(0);
            com.kugou.common.useraccount.utils.o.b(this.W, this.X);
        }
    }

    public void x1(SongQuality songQuality) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(songQuality, this, 535578127144498L).isSupported) {
            this.G = songQuality;
        }
    }

    public void y0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535719861067315L).isSupported) {
            this.f100908l.Q(false, F0());
        }
    }

    public void y1(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 535522292568629L).isSupported) {
            this.U = i11;
        }
    }

    public void z0() {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 535724156034612L).isSupported) && (this.f100899c & 1) > 0) {
            int type = this.G.getType();
            SongQuality songQuality = this.G;
            if (songQuality == SongQuality.QUALITY_NONE) {
                throw new RuntimeException("mBundle MusicSelectDialog.DOWNLOAD_QUELITY_TYPE is empty");
            }
            DefaultPrefs.R0().e4(type);
            i1(songQuality);
            this.f100908l.M(type);
            this.f100908l.Q(false, F0());
        }
    }

    public void z1(Bundle bundle) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(bundle, this, 535865889957429L).isSupported) {
            this.f113758s = bundle;
        }
    }

    public f(ArrayList<KGSong> arrayList, Bundle bundle, boolean z11) {
        this.f113853z = false;
        this.A = false;
        this.B = false;
        this.C = false;
        this.D = false;
        this.E = -1;
        this.F = false;
        SongQuality songQuality = SongQuality.QUALITY_STANDARD;
        this.G = songQuality;
        this.K = false;
        this.L = false;
        this.M = false;
        this.N = false;
        this.O = false;
        this.P = false;
        this.Q = false;
        this.S = false;
        this.T = false;
        this.Z = false;
        m1();
        this.f113756q = arrayList;
        this.f100910n = z11;
        z1(bundle);
        bundle.setClassLoader(KGCommonApplication.getContext().getClassLoader());
        Bundle bundle2 = this.f113758s;
        if (bundle2 != null) {
            this.M = bundle2.getBoolean("is_download_all_cloudmusic", false);
            this.N = this.f113758s.getBoolean("is_download_all_thirdsong", false);
            this.Q = this.f113758s.getBoolean("is_download_need_cloud_tracker", false);
            if (!this.f113758s.getBoolean("is_show_select_dlg", true)) {
                this.f100899c |= 1;
            }
            this.A = this.f113758s.getBoolean("is_need_skip_authentication", false);
            this.R = (DownloadTraceModel) bundle.getParcelable("download_trace_model");
        }
        this.G = SongQuality.intToSongQuality(this.f113758s.getInt("download_quelity_type", songQuality.getType()));
        this.T = bundle.getInt("download_action_source") == 3;
        this.f113759t = bundle.getInt("download_type", 0);
        if (arrayList.size() >= 1) {
            V(arrayList.get(0).getSongSource());
            i0(arrayList.get(0).getSourceType());
            W(arrayList.get(0).getSource());
        }
        this.f113761v = this.f113756q.size();
        this.f113762w = 0;
        if (arrayList.size() > 0) {
            R(true);
        }
        for (KGSong kGSong : arrayList) {
            kGSong.setBehavior("download");
            kGSong.setSongQuality(kGSong.getNearestSongQuality(this.f113757r).getType());
            if (X0(kGSong, this.f113757r)) {
                this.f113762w++;
            }
            if (!f0.c0(kGSong.getSongSource())) {
                R(false);
            }
        }
        if (this.f113761v == 1 && arrayList.size() > 0) {
            com.kugou.framework.statistics.apm.d.g();
            com.kugou.framework.statistics.apm.d.e(hx.a.p0());
            if (!f0.n0(arrayList.get(0).getCharge())) {
                com.kugou.framework.statistics.apm.d.d(1);
                this.B = true;
            } else {
                com.kugou.framework.statistics.apm.d.d(2);
            }
        }
        FeeTaskInfo feeTaskInfo = new FeeTaskInfo();
        feeTaskInfo.e("download");
        feeTaskInfo.i(1);
        feeTaskInfo.j("Download");
        feeTaskInfo.g(f0.O0(this.f113757r));
        feeTaskInfo.h(com.kugou.common.musicfees.d.i(this.f100912p));
        X(feeTaskInfo);
        f();
        boolean zF1 = f1();
        if (this.f113761v <= 1 || !zF1 || R0()) {
            return;
        }
        this.V = true;
    }
}
