package com.kugou.framework.download;

import android.content.Intent;
import android.os.Looper;
import android.os.Parcelable;
import android.text.TextUtils;
import com.kugou.android.common.entity.DownloadTask;
import com.kugou.android.common.entity.KGMusic;
import com.kugou.android.common.entity.KGSong;
import com.kugou.android.common.entity.LocalMusic;
import com.kugou.android.common.entity.MusicCloudInfo;
import com.kugou.android.common.utils.g0;
import com.kugou.android.download.DownloadManagerProgressListener;
import com.kugou.android.download.e;
import com.kugou.android.kuqun.KuqunUtilsCommon;
import com.kugou.android.musiccloud.MusicCloudManager;
import com.kugou.android.musiccloud.bean.MusicCloudFile;
import com.kugou.android.mymusic.GuessYouLikeHelper;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.constant.KGIntent;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.exceptionreport.ERM;
import com.kugou.common.filemanager.entity.FileHolder;
import com.kugou.common.filemanager.entity.FileHolderType;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.filemanager.entity.SimpleKGDownloadingInfo;
import com.kugou.common.filemanager.service.util.b;
import com.kugou.common.musicfees.mediastore.entity.j;
import com.kugou.common.musicfees.mediastore.protocl.f;
import com.kugou.common.player.manager.Initiator;
import com.kugou.common.statistics.easytrace.DownloadedBehaviorUtil;
import com.kugou.common.utils.FileUtil;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.i4;
import com.kugou.common.utils.k2;
import com.kugou.framework.common.utils.stacktrace.d;
import com.kugou.framework.database.DownloadTaskDao;
import com.kugou.framework.database.LocalMusicDao;
import com.kugou.framework.database.v;
import com.kugou.framework.musicfees.d0;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.scan.ScanUtil;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.DownBehaviorUitl;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.vectorlayout.vnutil.constant.VLConstants;
import com.tme.lib_webcontain_hippy.core.report.HippyReporter;
import da0.g;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import r80.MusicQuery;

/* JADX INFO: loaded from: classes4.dex */
public class DownloadStartUtil {

    @Retention(RetentionPolicy.SOURCE)
    public @interface DownToast {
        public static final int INVALID = 0;
        public static final int WIFI_AUTO_DOWNLOAD = 1;
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, "开始下载歌单歌曲", 0).show();
        }
    }

    public static void a(KGFile[] kGFileArr) {
        ArrayList<DownloadTask> arrayListW;
        ArrayList<DownloadTask> arrayListY;
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(kGFileArr, null, 501905584578090L).isSupported) && kGFileArr != null && kGFileArr.length > 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (KGFile kGFile : kGFileArr) {
                if (kGFile != null) {
                    if (kGFile.getMixId() > 0) {
                        arrayList.add(kGFile);
                    } else {
                        arrayList2.add(kGFile);
                    }
                }
            }
            ArrayList<DownloadTask> arrayList3 = new ArrayList();
            if (arrayList.size() > 0 && (arrayListY = DownloadTaskDao.y(arrayList)) != null) {
                arrayList3.addAll(arrayListY);
            }
            if (arrayList2.size() > 0 && (arrayListW = DownloadTaskDao.w(arrayList2)) != null) {
                arrayList3.addAll(arrayListW);
            }
            HashMap map = new HashMap();
            for (KGFile kGFile2 : kGFileArr) {
                if (kGFile2.getMixId() > 0) {
                    map.put(String.valueOf(kGFile2.getMixId()), kGFile2);
                } else {
                    map.put(kGFile2.V0(), kGFile2);
                }
            }
            if (arrayList3.isEmpty()) {
                return;
            }
            List<SimpleKGDownloadingInfo> listL = b.L(d(arrayList3));
            ArrayList arrayList4 = new ArrayList();
            for (DownloadTask downloadTask : arrayList3) {
                if (downloadTask != null) {
                    if (SongQuality.compareQualityType(downloadTask.W(), ((KGFile) map.get(downloadTask.getMixId() > 0 ? String.valueOf(downloadTask.getMixId()) : downloadTask.T())).l1()) < 0) {
                        arrayList4.add(downloadTask.E());
                        if (listL != null && !listL.isEmpty()) {
                            for (SimpleKGDownloadingInfo simpleKGDownloadingInfo : listL) {
                                if (simpleKGDownloadingInfo.b() == downloadTask.N()) {
                                    b.p(simpleKGDownloadingInfo.e());
                                }
                            }
                        }
                    }
                }
            }
            DownloadTaskDao.h(arrayList4);
        }
    }

    public static Collection<KGSong> b(Collection<KGSong> collection, boolean z11) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(collection, Boolean.valueOf(z11), null, 501918469479981L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (Collection) swordProxyResultProxy2Arg.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (collection != null && collection.size() >= 1) {
            for (KGSong kGSong : collection) {
                if (kGSong != null) {
                    int songQuality = kGSong.getSongQuality();
                    List<FileHolder> listM = z11 ? mx.b.m(kGSong.getMixId(), kGSong.getHashValue()) : mx.b.n(kGSong.getMixId(), kGSong.getHashValue(), songQuality);
                    if (listM != null) {
                        Iterator<FileHolder> it = listM.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                FileHolder next = it.next();
                                if (next.h() == FileHolderType.FILE_HOLDER_TYPE_LOCAL.getType()) {
                                    KGFile kGFileT = b.T(next.e());
                                    if (kGFileT != null && FileUtil.O(kGFileT.Z())) {
                                        if (a2.f106038e) {
                                            a2.i("DownloadStartUtil", "已下载完成，且已下载音质高于目标音质，不添加下载当前任务 song: " + kGSong.getDisplayName() + ", quality: " + songQuality + ", ignoreQuality: " + z11);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    DownloadTask downloadTaskE = DownloadTaskDao.E(kGSong.getMixId(), kGSong.getHashValue());
                    if (downloadTaskE != null && downloadTaskE.I() != 3 && downloadTaskE.I() != 2) {
                        if (songQuality >= downloadTaskE.W()) {
                            if (a2.f106038e) {
                                a2.i("DownloadStartUtil", "已存在未下载完成，且不处于下载状态的低音质任务，删除低音质任务 song: " + kGSong.getDisplayName() + ", quality: " + downloadTaskE.W() + ", downQuality: " + songQuality);
                            }
                            DownloadTaskDao.g(downloadTaskE.E());
                            b.B(downloadTaskE.N(), sx.a.f166336a, true);
                        } else if (a2.f106038e) {
                            a2.i("DownloadStartUtil", "已存在未下载完成，且不处于下载状态的高同音质任务，不添加下载当前任务 song: " + kGSong.getDisplayName() + ", quality: " + downloadTaskE.W() + ", downQuality: " + songQuality);
                        }
                    }
                    arrayList.add(kGSong);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x020d A[PHI: r7
      0x020d: PHI (r7v3 boolean) = (r7v1 boolean), (r7v5 boolean) binds: [B:65:0x01c6, B:72:0x01e2] A[DONT_GENERATE, DONT_INLINE]] */
    public static Collection<KGSong> c(Collection<KGSong> collection, boolean z11, boolean z12) {
        boolean zH0;
        boolean z13;
        int i11 = 0;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(collection, Boolean.valueOf(z11), Boolean.valueOf(z12), null, 501914174512684L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (Collection) swordProxyResultProxy3Arg.result;
            }
        }
        g0 g0Var = new g0("zedl.filterExist");
        g0Var.e();
        ArrayList arrayList = new ArrayList();
        if (collection != null && !collection.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (KGSong kGSong : collection) {
                arrayList2.add(new MusicQuery(kGSong.getMixId(), kGSong.getHashValue()));
            }
            g0Var.d("queueList");
            List<FileHolder> listP = mx.b.p(arrayList2, false);
            HashMap map = new HashMap();
            if (listP != null) {
                ArrayList arrayList3 = new ArrayList();
                for (FileHolder fileHolder : listP) {
                    if (fileHolder.h() == FileHolderType.FILE_HOLDER_TYPE_LOCAL.getType()) {
                        arrayList3.add(Long.valueOf(fileHolder.e()));
                    }
                }
                long[] jArr = new long[arrayList3.size()];
                for (int i12 = 0; i12 < arrayList3.size(); i12++) {
                    jArr[i12] = ((Long) arrayList3.get(i12)).longValue();
                }
                List<KGFile> listB0 = b.b0(jArr);
                if (listB0 != null) {
                    for (KGFile kGFile : listB0) {
                        for (KGSong kGSong2 : collection) {
                            if ((kGSong2.getMixId() > 0 && kGSong2.getMixId() == kGFile.getMixId()) || kGSong2.getHashValue().equals(kGFile.V0())) {
                                if (kGSong2.getSongQuality() == kGFile.l1()) {
                                    map.put(kGFile.getMixId() + kGFile.V0(), kGFile);
                                }
                            }
                        }
                    }
                }
            }
            List<DownloadTask> listF = DownloadTaskDao.F(arrayList2);
            HashMap map2 = new HashMap();
            if (listF != null) {
                for (DownloadTask downloadTask : listF) {
                    map2.put(downloadTask.getMixId() + downloadTask.T(), downloadTask);
                }
            }
            g0Var.d("taskMap");
            boolean z14 = false;
            for (KGSong kGSong3 : collection) {
                if (kGSong3 != null) {
                    int songQuality = kGSong3.getSongQuality();
                    KGFile kGFile2 = (KGFile) map.get(kGSong3.getMixId() + kGSong3.getHashValue());
                    if (kGFile2 != null) {
                        if (a2.f106038e) {
                            a2.i("cwf_download_start_util", "file.getFilepath() :" + kGFile2.Z());
                        }
                        zH0 = FileUtil.H0(kGFile2.Z());
                    } else {
                        zH0 = false;
                    }
                    if (zH0) {
                        LocalMusic localMusicM = LocalMusicDao.M(kGFile2.Y());
                        if (localMusicM != null && localMusicM.getDeleteType() == 1) {
                            LocalMusic[] localMusicArr = new LocalMusic[1];
                            localMusicArr[i11] = localMusicM;
                            LocalMusicDao.q1(localMusicArr, i11);
                            z14 = true;
                        }
                        if (a2.f106038e) {
                            a2.i("DownloadStartUtil", "已下载完成，且已下载音质高于目标音质，不添加下载当前任务 song: " + kGSong3.getDisplayName() + ", quality: " + songQuality + ", ignoreQuality: " + z11);
                        }
                    }
                    DownloadTask downloadTask2 = (DownloadTask) map2.get(kGSong3.getMixId() + kGSong3.getHashValue());
                    if (downloadTask2 == null || downloadTask2.I() == 3 || downloadTask2.I() == 2) {
                        z13 = true;
                    } else if (SongQuality.compareQualityType(songQuality, downloadTask2.W()) < 0) {
                        if (a2.f106038e) {
                            a2.i("DownloadStartUtil", "已存在未下载完成，且不处于下载状态的高同音质任务，不添加下载当前任务 song: " + kGSong3.getDisplayName() + ", quality: " + downloadTask2.W() + ", downQuality: " + songQuality);
                        }
                        z13 = false;
                    } else {
                        if (a2.f106038e) {
                            a2.i("DownloadStartUtil", "已存在未下载完成，且不处于下载状态的低音质任务，删除低音质任务 song: " + kGSong3.getDisplayName() + ", quality: " + downloadTask2.W() + ", downQuality: " + songQuality);
                        }
                        DownloadTaskDao.g(downloadTask2.E());
                        b.B(downloadTask2.N(), sx.a.f166336a, true);
                        z13 = true;
                    }
                    if (z13) {
                        arrayList.add(kGSong3);
                    }
                }
                i11 = 0;
            }
            if (z14) {
                uv.b.sendBroadcast(new KGIntent("com.kugou.android.action.download_list_refresh"));
                g0Var.d("hasUpdateLogicDelete");
            }
            g0Var.a();
        }
        return arrayList;
    }

    public static long[] d(List<DownloadTask> list) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(list, null, 501892699675695L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (long[]) swordProxyResultProxy1Arg.result;
            }
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        long[] jArr = new long[list.size()];
        for (int i11 = 0; i11 < list.size(); i11++) {
            jArr[i11] = list.get(i11).N();
        }
        return jArr;
    }

    private static boolean e(int i11) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 501901289610793L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return i11 == 9;
    }

    public static void f(int i11, Collection<KGSong> collection) {
        boolean z11;
        LocalMusic localMusicM;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), collection, null, 501888404708398L).isSupported) {
            long jE = hx.b.c().e(HippyReporter.HIPPY_DATA_READY, -1L);
            KGSong[] kGSongArr = (KGSong[]) collection.toArray(new KGSong[collection.size()]);
            int length = kGSongArr.length;
            int i12 = 0;
            while (true) {
                if (i12 < length) {
                    KGSong kGSong = kGSongArr[i12];
                    if (kGSong != null && kGSong.getFileId() != -1 && kGSong.getFileId() == jE) {
                        z11 = true;
                        break;
                    }
                    i12++;
                } else {
                    z11 = false;
                    break;
                }
            }
            hx.b.c().p(HippyReporter.HIPPY_DATA_READY, -1L);
            if (!z11 || (localMusicM = LocalMusicDao.M(jE)) == null) {
                return;
            }
            b.w(localMusicM.getFileid(), 7, true, localMusicM.getFilePath());
            DownloadTaskDao.l(localMusicM.getSid(), localMusicM.getFileid(), 0);
            ab0.a.e().g(localMusicM.getId());
            LocalMusicDao.s(new LocalMusic[]{localMusicM});
            PlaybackServiceUtil.x5(new long[]{localMusicM.getFileid()});
            uv.b.sendBroadcast(new Intent("com.kugou.android.delete_audio_over"));
            uv.b.sendBroadcast(new Intent("com.kugou.android.remove_audio"));
            if (PlaybackServiceUtil.X1() == 0) {
                uv.b.sendBroadcast(new Intent("com.kugou.android.music.playbackend"));
            }
        }
    }

    public static void g(Collection<KGSong> collection) {
        boolean z11;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(collection, null, 501896994643496L).isSupported) {
            Parcelable[] parcelableArrH = hx.b.c().h(10085);
            KGSong[] kGSongArr = (KGSong[]) collection.toArray(new KGSong[collection.size()]);
            if (parcelableArrH == null || kGSongArr == null) {
                return;
            }
            boolean z12 = false;
            for (Parcelable parcelable : parcelableArrH) {
                if (parcelable != null) {
                    LocalMusic localMusic = (LocalMusic) parcelable;
                    int length = kGSongArr.length;
                    int i11 = 0;
                    while (true) {
                        if (i11 >= length) {
                            z11 = false;
                            break;
                        }
                        KGSong kGSong = kGSongArr[i11];
                        if (kGSong != null && kGSong.getFileId() != -1 && kGSong.getFileId() == localMusic.getFileid()) {
                            z12 = true;
                            z11 = true;
                            break;
                        }
                        i11++;
                    }
                    if (z11) {
                        b.w(localMusic.getFileid(), 7, true, localMusic.getFilePath());
                        DownloadTaskDao.l(localMusic.getSid(), localMusic.getFileid(), 0);
                        ab0.a.e().g(localMusic.getId());
                        LocalMusicDao.s(new LocalMusic[]{localMusic});
                        PlaybackServiceUtil.x5(new long[]{localMusic.getFileid()});
                    }
                }
            }
            hx.b.c().r(10085, null);
            if (z12) {
                uv.b.sendBroadcast(new Intent("com.kugou.android.delete_audio_over"));
                uv.b.sendBroadcast(new Intent("com.kugou.android.remove_audio"));
                if (PlaybackServiceUtil.X1() == 0) {
                    uv.b.sendBroadcast(new Intent("com.kugou.android.music.playbackend"));
                }
            }
        }
    }

    private static void h(int i11) {
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 501922764447278L).isSupported) && i11 == 1) {
            new d(Looper.getMainLooper()).post(new a());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.util.Collection] */
    public static void i(Collection<KGSong> collection, List<com.kugou.common.musicfees.framework.a<KGSong>> list, HashMap<Long, com.kugou.common.musicfees.framework.a<KGSong>> map, boolean z11, boolean z12, Initiator initiator, int i11, boolean z13, int i12, int i13) throws Throwable {
        ?? S;
        KGSong kGSong;
        boolean z14;
        KGSong kGSong2;
        MusicCloudInfo musicCloudInfo = null;
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxyALotArgs(new Object[]{collection, list, map, Boolean.valueOf(z11), Boolean.valueOf(z12), initiator, Integer.valueOf(i11), Boolean.valueOf(z13), Integer.valueOf(i12), Integer.valueOf(i13)}, null, 501884109741101L).isSupported) && collection != null && collection.size() >= 1 && list != null && list.size() >= 1 && map != null && map.size() >= 1) {
            Collection<KGSong> collectionB = b(collection, true);
            if (collectionB.size() < 1) {
                return;
            }
            f(0, collectionB);
            g(collectionB);
            if (z11) {
                S = new ArrayList();
                for (KGSong kGSong3 : collectionB) {
                    if (kGSong3.getMusicCloudInfo() != null && !TextUtils.isEmpty(kGSong3.getMusicCloudInfo().d())) {
                        int iH = kGSong3.getMusicCloudInfo().h();
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(kGSong3);
                        Collection<KGSong> collectionS = f0.s(arrayList, iH, list, z12);
                        if (collectionS != null && !collectionS.isEmpty()) {
                            S.addAll(collectionS);
                        }
                    }
                }
            } else {
                S = f0.s(collectionB, i11, list, z12);
            }
            if (S == 0 || S.size() == 0) {
                return;
            }
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            for (com.kugou.common.musicfees.framework.a<KGSong> aVar : list) {
                if (aVar != null && aVar.b() != null) {
                    if (f0.p(aVar.b())) {
                        map2.put(aVar.a().getHashValue(), Boolean.TRUE);
                    }
                    if (g.k() && g.p(aVar.b())) {
                        map3.put(aVar.a().getHashValue(), Boolean.TRUE);
                    }
                }
            }
            KGSong[] kGSongArr = (KGSong[]) S.toArray(new KGSong[S.size()]);
            Intent intent = new Intent("com.kugou.android.netsong_read_to_add");
            boolean z15 = kGSongArr.length > 0 && (kGSong2 = kGSongArr[0]) != null && 18 == kGSong2.getSongSource();
            if ((GuessYouLikeHelper.I() || z15) && kGSongArr.length == 1 && (kGSong = kGSongArr[0]) != null) {
                intent.putExtra("songHash", kGSong.getHashValue());
                intent.putExtra("songIsLocal", ScanUtil.T(kGSongArr[0]));
            }
            uv.b.sendBroadcast(intent);
            int length = kGSongArr.length;
            KGMusic[] kGMusicArr = new KGMusic[length];
            for (int i14 = 0; i14 < length; i14++) {
                kGMusicArr[i14] = kGSongArr[i14].toMusic();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iF = v.f(kGMusicArr);
            if (a2.f106038e) {
                a2.D("czfdownload", "KGMusicDao.bulkInsert time:" + (System.currentTimeMillis() - jCurrentTimeMillis) + ", KGMusicDao.bulkInsert value: " + iF);
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (a2.f106038e) {
                a2.D("czfdownload", "KGMusicDao.updateMusicMv time:" + (System.currentTimeMillis() - jCurrentTimeMillis2));
            }
            KGFile[] kGFileArr = new KGFile[kGSongArr.length];
            int i15 = 0;
            while (i15 < length) {
                int songQuality = (!z11 || kGSongArr[i15].getMusicCloudInfo() == null) ? (!z12 || kGSongArr[i15].getMusicCloudInfo() == null) ? kGSongArr[i15].getSongQuality() : kGSongArr[i15].getMusicCloudInfo().h() : kGSongArr[i15].getMusicCloudInfo().h();
                if (!z11 && kGMusicArr[i15].getIsMusicCloud() && !z12) {
                    kGMusicArr[i15].setMusicCloudInfo(musicCloudInfo);
                }
                kGFileArr[i15] = kGMusicArr[i15].toKGFile(SongQuality.intToSongQuality(songQuality), true);
                if ((z11 || z12) && kGSongArr[i15].getMusicCloudInfo() != null && !TextUtils.isEmpty(kGSongArr[i15].getMusicCloudInfo().d())) {
                    kGFileArr[i15].P2(kGSongArr[i15].getMusicCloudInfo().d());
                    kGFileArr[i15].U3(songQuality);
                    kGFileArr[i15].S2(kGSongArr[i15].getMusicCloudInfo().e());
                    MusicCloudFile musicCloudFileHa = MusicCloudManager.c6().ha(kGFileArr[i15].getMixId(), kGFileArr[i15].X());
                    if (musicCloudFileHa != null && musicCloudFileHa.getMusicCloudInfo() != null) {
                        kGFileArr[i15].k2(musicCloudFileHa.getAudioId());
                        kGFileArr[i15].L2(musicCloudFileHa.getMusicCloudInfo().b());
                        kGFileArr[i15].q3(musicCloudFileHa.getMusicCloudInfo().getMixId());
                        kGFileArr[i15].U3(musicCloudFileHa.getMusicCloudInfo().h());
                        kGFileArr[i15].S2(musicCloudFileHa.getMusicCloudInfo().e());
                        kGFileArr[i15].r3("musicCloudFile");
                        String fileName = musicCloudFileHa.getFileName();
                        if (!TextUtils.isEmpty(fileName)) {
                            kGFileArr[i15].y3(fileName.replace(VLConstants.THIS_STRING + musicCloudFileHa.getMusicCloudInfo().b(), ""));
                        }
                    }
                    KGFile kGFile = kGFileArr[i15];
                    kGFile.T2(KGMusic.makeDownFileKey(kGFile.P(), kGSongArr[i15].getHashValue(), SongQuality.intToSongQuality(songQuality), kGSongArr[i15].getMixId()));
                }
                if (map2.containsKey(kGFileArr[i15].V0())) {
                    kGFileArr[i15].b3(true);
                }
                if (map3.containsKey(kGFileArr[i15].V0())) {
                    kGFileArr[i15].I2(true);
                }
                if (e(((KGSong) S.iterator().next()).getSongSource())) {
                    kGFileArr[i15].g3(true);
                }
                if (kGMusicArr[i15].getSongSource() == 11) {
                    kGFileArr[i15].x2(13);
                    kGFileArr[i15].r3("kUgcLocalFile");
                }
                if (kGFileArr[i15].u() == 0) {
                    kGFileArr[i15].x2(1);
                }
                i15++;
                musicCloudInfo = null;
            }
            KuqunUtilsCommon.c("DownloadStartUtil");
            long[] jArrC = b.c(kGFileArr, sx.a.a(initiator), false);
            KuqunUtilsCommon.o("DownloadStartUtil");
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            DownloadTask[] downloadTaskArrL = e.l(initiator, kGFileArr, jArrC, false, null, map);
            DownloadTaskDao.c(downloadTaskArrL);
            if (jArrC != null && jArrC.length > 0) {
                a(kGFileArr);
            }
            KuqunUtilsCommon.c("zhpu_download_s4");
            if (jArrC == null || jArrC.length <= 0) {
                z14 = false;
            } else {
                h(i13);
                boolean z16 = false;
                for (int i16 = 0; i16 < jArrC.length; i16++) {
                    DownloadTask downloadTask = downloadTaskArrL[i16];
                    if (downloadTask != null) {
                        long j11 = jArrC[i16];
                        if (j11 > 0) {
                            DownBehaviorUitl.b bVar = new DownBehaviorUitl.b();
                            bVar.f117540a = i12;
                            bVar.f117541b = kGFileArr[i16].U0();
                            bVar.f117542c = kGFileArr[i16].x0();
                            DownBehaviorUitl.Q().T(bVar);
                            DownloadedBehaviorUtil.O().P(kGFileArr[i16].x0(), DownloadedBehaviorUtil.O().N());
                            if (z13) {
                                b.P0(jArrC[i16]);
                                z16 = true;
                            }
                        } else if (j11 >= 0 && downloadTask != null) {
                            DownloadManagerProgressListener.addHistroy(kGFileArr[i16]);
                            DownloadManagerProgressListener.deleteLocalSameMusic(kGMusicArr[i16], kGFileArr[i16].Y(), kGFileArr[i16].getMixId(), 2);
                            DownloadTaskDao.p(downloadTaskArrL[i16].Z(), downloadTaskArrL[i16].W(), downloadTaskArrL[i16].M(), downloadTaskArrL[i16].getMixId());
                            long jK = kGMusicArr[i16].getSid() != -1 ? com.kugou.framework.service.ipc.iservice.scan.a.k(b.T(downloadTaskArrL[i16].N()), kGMusicArr[i16]) : com.kugou.framework.service.ipc.iservice.scan.a.k(b.T(downloadTaskArrL[i16].N()), v.B(downloadTaskArrL[i16].Z()));
                            if (jK > 0) {
                                ab0.a.e().a(jK);
                            }
                            uv.b.sendBroadcast(DownloadManagerProgressListener.newIntentOfDownloadFinishBroadcast(kGFileArr[i16]));
                            z16 = true;
                        }
                    }
                }
                z14 = z16;
            }
            long jCurrentTimeMillis4 = System.currentTimeMillis();
            if (a2.f106038e) {
                a2.i("DownloadStartUtil", "startDownload time:" + (jCurrentTimeMillis4 - jCurrentTimeMillis3));
            }
            Intent intent2 = new Intent("com.kugou.android.add_to_download_manager");
            if (!z14) {
                intent2.putExtra("is_have_can_down", false);
            }
            uv.b.sendBroadcast(intent2);
        }
    }

    public static void j(List<KGMusic> list, int i11, Initiator initiator, boolean z11, int i12) throws Throwable {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int iD1;
        Iterator<com.kugou.common.musicfees.mediastore.entity.e> it;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy5Arg(list, Integer.valueOf(i11), initiator, Boolean.valueOf(z11), Integer.valueOf(i12), null, 501879814773804L).isSupported) {
            if (!SystemUtils.U4() || !hx.a.b2() || list == null || list.size() < 1) {
                a2.i("DownloadStartUtil", "有问题返回");
                return;
            }
            ArrayList arrayList5 = new ArrayList();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            HashMap map4 = new HashMap();
            ArrayList<KGMusic> arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = null;
            ArrayList arrayList10 = null;
            for (KGMusic kGMusic : list) {
                if (kGMusic != null) {
                    kGMusic.setMusicSource(hj.b.f153101c);
                    if (!map.containsKey(Long.valueOf(kGMusic.getMixId()))) {
                        arrayList5.add(kGMusic);
                        map.put(Long.valueOf(kGMusic.getMixId()), kGMusic);
                        map4.put(Long.valueOf(kGMusic.getMixId()), new com.kugou.common.musicfees.framework.a(kGMusic));
                        j jVarQ0 = f0.Q0(kGMusic, i11);
                        map2.put(Long.valueOf(kGMusic.getMixId()), jVarQ0);
                        if (arrayList9 == null) {
                            arrayList9 = new ArrayList();
                            arrayList10 = new ArrayList();
                            arrayList8.add(arrayList9);
                            arrayList7.add(arrayList10);
                        }
                        arrayList9.add(kGMusic);
                        arrayList10.add(jVarQ0);
                        if (arrayList9.size() > 100) {
                            arrayList9 = null;
                            arrayList10 = null;
                        }
                    }
                }
            }
            if (arrayList5.size() < 1) {
                return;
            }
            if (!SystemUtils.F3()) {
                if (a2.f106038e) {
                    a2.i("DownloadStartUtil", "网络不可用：" + arrayList6.size());
                }
                arrayList6.addAll(arrayList5);
            } else if (arrayList5.size() > 0) {
                ArrayList arrayList11 = new ArrayList();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = arrayList9;
                int i13 = 0;
                while (i13 < arrayList7.size()) {
                    ArrayList arrayList16 = (ArrayList) arrayList7.get(i13);
                    com.kugou.common.musicfees.mediastore.entity.a aVarO = new d0().o(arrayList16, "", "download", 0, k2.a());
                    if (aVarO != null) {
                        arrayList = arrayList7;
                        arrayList2 = arrayList8;
                        if (aVarO.f() == 1) {
                            if (a2.f106038e) {
                                a2.i("DownloadStartUtil", "鉴权成功：" + arrayList16.size());
                            }
                            if (aVarO.c() == null || aVarO.c().size() <= 0) {
                                arrayList11 = arrayList11;
                                map = map;
                            } else {
                                Iterator<com.kugou.common.musicfees.mediastore.entity.e> it2 = aVarO.c().iterator();
                                while (it2.hasNext()) {
                                    com.kugou.common.musicfees.mediastore.entity.e next = it2.next();
                                    map3.put(Long.valueOf(next.x()), next);
                                    if (f0.b0(next)) {
                                        arrayList11.add((KGMusic) map.get(Long.valueOf(next.x())));
                                        com.kugou.common.musicfees.framework.a aVar = (com.kugou.common.musicfees.framework.a) map4.get(Long.valueOf(next.x()));
                                        if (aVar != null) {
                                            aVar.f(next);
                                            it = it2;
                                        } else {
                                            StringBuilder sb2 = new StringBuilder();
                                            it = it2;
                                            sb2.append("0-");
                                            sb2.append(String.valueOf(next.x()));
                                            sb2.append(VLConstants.PROPERTY_KEY_DATA_DIVIDER);
                                            sb2.append(next.q());
                                            sb2.append(VLConstants.PROPERTY_KEY_DATA_DIVIDER);
                                            sb2.append(next.A());
                                            ERM.a().e(11111665, sb2.toString());
                                        }
                                    } else {
                                        it = it2;
                                        if (!f0.e(next) || f0.I(next)) {
                                            arrayList12.add((KGMusic) map.get(Long.valueOf(next.x())));
                                        } else {
                                            arrayList13.add((KGMusic) map.get(Long.valueOf(next.x())));
                                            arrayList14.add((j) map2.get(Long.valueOf(next.x())));
                                        }
                                    }
                                    it2 = it;
                                }
                                arrayList6.addAll(arrayList11);
                                if (z11 != 0) {
                                    new f().j();
                                    iD1 = hx.a.d1();
                                } else {
                                    iD1 = 0;
                                }
                                if (a2.f106038e) {
                                    a2.i("DownloadStartUtil", "鉴权之后， 音乐包还可以扣点的数量：" + iD1 + ", 需要买的数量：" + arrayList13.size() + ", musicPackageAutoCost: " + z11);
                                }
                                ArrayList<KGMusic> arrayList17 = new ArrayList();
                                ArrayList arrayList18 = new ArrayList();
                                if (arrayList13.size() > 0 && iD1 > 0) {
                                    if (iD1 >= arrayList13.size()) {
                                        arrayList17.addAll(arrayList13);
                                        arrayList18.addAll(arrayList14);
                                    } else {
                                        int i14 = 0;
                                        while (i14 < iD1) {
                                            arrayList17.add((KGMusic) arrayList13.get(i14));
                                            arrayList18.add((j) arrayList14.get(i14));
                                            i14++;
                                            map = map;
                                        }
                                    }
                                }
                                map = map;
                                if (a2.f106038e) {
                                    a2.i("DownloadStartUtil", "鉴权之后， 免费：" + arrayList11.size() + ", 收费：" + arrayList17.size() + ", 去除：" + arrayList12.size());
                                }
                                if (arrayList18.size() > 0) {
                                    arrayList11 = arrayList11;
                                    com.kugou.common.musicfees.mediastore.entity.a aVarD = new d0().d(arrayList18, "Download", KGSong.COLLECTION, "");
                                    if (aVarD == null || aVarD.f() != 1) {
                                        arrayList17.clear();
                                        arrayList18.clear();
                                        if (a2.f106038e) {
                                            a2.i("DownloadStartUtil", "购买失败：" + arrayList17.size());
                                        }
                                    } else {
                                        if (a2.f106038e) {
                                            a2.i("DownloadStartUtil", "购买成功：" + arrayList18.size());
                                        }
                                        arrayList6.addAll(arrayList17);
                                        for (KGMusic kGMusic2 : arrayList17) {
                                            if (kGMusic2 != null) {
                                                com.kugou.common.musicfees.framework.a aVar2 = (com.kugou.common.musicfees.framework.a) map4.get(Long.valueOf(kGMusic2.getMixId()));
                                                if (aVar2 != null) {
                                                    aVar2.f((com.kugou.common.musicfees.mediastore.entity.e) map3.get(Long.valueOf(kGMusic2.getMixId())));
                                                    aVar2.h(1);
                                                } else {
                                                    ERM.a().e(11111665, "1-" + String.valueOf(kGMusic2.getMixId()) + VLConstants.PROPERTY_KEY_DATA_DIVIDER + kGMusic2.getHashValue() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + kGMusic2.getDisplayName());
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    arrayList11 = arrayList11;
                                }
                            }
                            arrayList4 = arrayList15;
                            arrayList3 = arrayList2;
                        }
                        i13++;
                        arrayList8 = arrayList3;
                        arrayList15 = arrayList4;
                        arrayList11 = arrayList11;
                        arrayList7 = arrayList;
                        map = map;
                    } else {
                        arrayList = arrayList7;
                        arrayList2 = arrayList8;
                    }
                    if (a2.f106038e) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("鉴权失败,只添加到下载管理：");
                        arrayList3 = arrayList2;
                        sb3.append(((ArrayList) arrayList3.get(i13)).size());
                        a2.i("DownloadStartUtil", sb3.toString());
                    } else {
                        arrayList3 = arrayList2;
                    }
                    arrayList4 = arrayList15;
                    arrayList6.addAll(arrayList4);
                    i13++;
                    arrayList8 = arrayList3;
                    arrayList15 = arrayList4;
                    arrayList11 = arrayList11;
                    arrayList7 = arrayList;
                    map = map;
                }
            }
            if (arrayList6.size() > 0) {
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                HashMap map5 = new HashMap();
                boolean z12 = true;
                boolean z13 = true;
                boolean z14 = true;
                boolean z15 = true;
                boolean z16 = false;
                for (KGMusic kGMusic3 : arrayList6) {
                    if (kGMusic3 != null) {
                        if (z14) {
                            if (MusicCloudManager.c6().ar(kGMusic3, true) && z12 && MusicCloudManager.c6().Er(kGMusic3.getSongSource()) && !(kGMusic3 instanceof LocalMusic)) {
                                z12 = false;
                                z16 = true;
                            }
                            if (z13 && (!MusicCloudManager.c6().Er(kGMusic3.getSongSource()) || !MusicCloudManager.c6().ar(kGMusic3, false) || (kGMusic3 instanceof LocalMusic))) {
                                z13 = false;
                                z15 = false;
                            }
                            if (!z12 && !z13) {
                                z14 = false;
                            }
                        }
                        KGSong kGSongFromKGMusic = KGSong.fromKGMusic(kGMusic3);
                        kGSongFromKGMusic.setSongQuality(kGSongFromKGMusic.getNearestSongQuality(SongQuality.intToSongQuality(i11)).getType());
                        arrayList19.add(kGSongFromKGMusic);
                        com.kugou.common.musicfees.framework.a aVar3 = (com.kugou.common.musicfees.framework.a) map4.get(Long.valueOf(kGMusic3.getMixId()));
                        com.kugou.common.musicfees.framework.a aVar4 = new com.kugou.common.musicfees.framework.a(kGSongFromKGMusic);
                        if (aVar3 != null) {
                            aVar4.f(aVar3.b());
                            aVar4.h(aVar3.d());
                        } else {
                            ERM.a().e(11111665, "2-" + String.valueOf(kGMusic3.getMixId()) + VLConstants.PROPERTY_KEY_DATA_DIVIDER + kGMusic3.getHashValue() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + kGMusic3.getDisplayName());
                        }
                        arrayList20.add(aVar4);
                        map5.put(Long.valueOf(kGSongFromKGMusic.getMixId()), aVar4);
                    }
                }
                i(arrayList19, arrayList20, map5, z15, z16, initiator, i11, i4.g0(KGCommonApplication.getContext()), 4, i12);
            }
        }
    }
}
