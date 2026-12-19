package com.kugou.android.kuqun.player;

import android.os.RemoteException;
import android.text.TextUtils;
import com.kugou.android.common.entity.KGMusic;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.filemanager.entity.KGFileDownloadInfo;
import com.kugou.common.player.manager.w;
import com.kugou.common.utils.DelFile;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.w1;
import com.kugou.framework.common.utils.d;
import com.kugou.framework.scan.ScanUtil;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.service.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public class TryListenManager {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static volatile TryListenManager f67088i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<IKuqunVoicePlayCallback> f67093e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private List<OnTryListenStateChanged> f67094f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f67089a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f67090b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private KGMusicWrapper f67091c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f67092d = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final byte[] f67095g = new byte[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private w f67096h = new a();

    interface OnTryListenStateChanged {
        void a(int i11, int i12);
    }

    class a extends w {
        a() {
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onCompletion() throws RemoteException {
            if (a2.f106038e) {
                a2.m("xinshen", "TryListenManager onCompletion");
            }
            TryListenManager.this.i(2);
            TryListenManager.this.w(2, 2);
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onError(int i11, int i12) throws RemoteException {
            if (a2.f106038e) {
                a2.m("xinshen", "TryListenManager onError : what = " + i11 + ", extra = " + i12);
            }
            TryListenManager.this.i(4);
            TryListenManager.this.w(2, 4);
        }

        @Override // com.kugou.common.player.manager.w, com.kugou.common.player.manager.IPlayStateListener
        public void onPrepared() throws RemoteException {
            if (a2.f106038e) {
                a2.m("xinshen", "TryListenManager onPrepared");
            }
            TryListenManager.this.i(1);
        }
    }

    private TryListenManager() {
    }

    private void I(boolean z11) {
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager stopSecondPlayer");
        }
        if (l()) {
            PlaybackServiceUtil.m8();
            i(3);
        }
        if (z11) {
            w(2, 3);
        }
    }

    private void c(int i11, String str, boolean z11) {
        r(i11, str, z11);
        if (i11 != 1) {
            v(i11);
        }
    }

    private boolean d(String str) {
        KGFileDownloadInfo kGFileDownloadInfoX;
        try {
            kGFileDownloadInfoX = com.kugou.common.filemanager.service.util.b.X(str);
        } catch (Exception e11) {
            a2.l0(e11);
            kGFileDownloadInfoX = null;
        }
        if (kGFileDownloadInfoX == null || kGFileDownloadInfoX.o() == null || TextUtils.isEmpty(kGFileDownloadInfoX.o()) || kGFileDownloadInfoX.e() != 1) {
            i(4);
            return false;
        }
        if (new DelFile(kGFileDownloadInfoX.o()).exists()) {
            return true;
        }
        i(4);
        return false;
    }

    public static TryListenManager f() {
        w1.a();
        if (f67088i == null) {
            f67088i = new TryListenManager();
        }
        return f67088i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(int i11) {
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager identifyPlayVoice : callType = " + i11 + ", playStatus = " + this.f67092d);
        }
        if (this.f67092d != 2) {
            String str = this.f67089a;
            if (str != null) {
                c(i11, str, false);
                if (i11 == 1 || i11 == 5) {
                    return;
                }
                this.f67089a = null;
                return;
            }
            return;
        }
        String str2 = this.f67090b;
        if (str2 == null && this.f67091c == null) {
            return;
        }
        c(i11, str2, true);
        if (i11 == 1 || i11 == 5) {
            return;
        }
        this.f67090b = null;
        this.f67091c = null;
    }

    private void r(int i11, String str, boolean z11) {
        List<IKuqunVoicePlayCallback> list = this.f67093e;
        if (list == null || list.size() <= 0) {
            return;
        }
        ArrayList<IKuqunVoicePlayCallback> arrayList = new ArrayList();
        arrayList.addAll(this.f67093e);
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager callSecondPlayerCallback: callType = " + i11);
        }
        for (IKuqunVoicePlayCallback iKuqunVoicePlayCallback : arrayList) {
            if (iKuqunVoicePlayCallback != null) {
                if (i11 == 1) {
                    try {
                        iKuqunVoicePlayCallback.J2(str, z11);
                    } catch (RemoteException e11) {
                        a2.l0(e11);
                    }
                } else {
                    iKuqunVoicePlayCallback.ze(str, i11, z11, 0);
                }
            }
        }
    }

    private void v(int i11) {
        if (this.f67092d != 2) {
            this.f67092d = 0;
        } else if (i11 != 5) {
            this.f67092d = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w(int i11, int i12) {
        synchronized (this.f67095g) {
            try {
                List<OnTryListenStateChanged> list = this.f67094f;
                if (list != null && list.size() > 0) {
                    Iterator<OnTryListenStateChanged> it = this.f67094f.iterator();
                    while (it.hasNext()) {
                        it.next().a(i11, i12);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void A(String str, IKuqunVoicePlayCallback iKuqunVoicePlayCallback) throws RemoteException {
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager startSecondPlayerPlayYuxin：" + str);
        }
        w(1, 0);
        I(false);
        PlaybackServiceUtil.I6(this.f67096h);
        this.f67092d = 1;
        this.f67089a = str;
        if (str == null || TextUtils.isEmpty(str)) {
            return;
        }
        u(iKuqunVoicePlayCallback);
        if (SystemUtils.G3(KGCommonApplication.getContext()) && !yg.a.O() && str.startsWith("http://")) {
            if (!d(str + "_" + SongQuality.QUALITY_STANDARD.getType())) {
                if (a2.f106038e) {
                    a2.m("TryListenManager xinshen", "仅wifi联网检查语音是否可播");
                    return;
                }
                return;
            }
        }
        PlaybackServiceUtil.H6(str);
        if (PlaybackServiceUtil.T2()) {
            PlaybackServiceUtil.Q7();
        } else {
            i(3);
        }
    }

    public void B(KGFile kGFile, IKuqunVoicePlayCallback iKuqunVoicePlayCallback) throws RemoteException {
        if (kGFile != null) {
            w(1, 0);
            I(false);
            PlaybackServiceUtil.I6(this.f67096h);
            this.f67092d = 2;
            this.f67090b = kGFile.X();
            this.f67091c = new KGMusicWrapper(kGFile, "");
            u(iKuqunVoicePlayCallback);
            PlaybackServiceUtil.E6(kGFile);
            if (PlaybackServiceUtil.T2()) {
                PlaybackServiceUtil.Q7();
            } else {
                i(3);
            }
        }
    }

    public void C(KGMusic kGMusic, IKuqunVoicePlayCallback iKuqunVoicePlayCallback) throws RemoteException {
        if (kGMusic == null || kGMusic.getHashValue() == null || TextUtils.isEmpty(kGMusic.getHashValue())) {
            return;
        }
        w(1, 0);
        I(false);
        PlaybackServiceUtil.I6(this.f67096h);
        this.f67092d = 2;
        this.f67090b = kGMusic.getHashValue();
        this.f67091c = new KGMusicWrapper(kGMusic, "");
        u(iKuqunVoicePlayCallback);
        PlaybackServiceUtil.D6(kGMusic);
        if (PlaybackServiceUtil.T2()) {
            PlaybackServiceUtil.Q7();
        } else {
            i(3);
        }
    }

    public void D(KGFile kGFile, IKuqunVoicePlayCallback iKuqunVoicePlayCallback) throws RemoteException {
        if (kGFile != null) {
            w(1, 0);
            I(false);
            PlaybackServiceUtil.I6(this.f67096h);
            this.f67092d = 2;
            this.f67090b = kGFile.X();
            this.f67091c = new KGMusicWrapper(kGFile, "");
            u(iKuqunVoicePlayCallback);
            PlaybackServiceUtil.E6(kGFile);
            if (PlaybackServiceUtil.T2()) {
                PlaybackServiceUtil.Q7();
            } else {
                i(4);
            }
        }
    }

    public void E(KGMusic kGMusic, IKuqunVoicePlayCallback iKuqunVoicePlayCallback) throws RemoteException {
        if (kGMusic == null || kGMusic.getHashValue() == null || TextUtils.isEmpty(kGMusic.getHashValue())) {
            return;
        }
        w(1, 0);
        I(false);
        PlaybackServiceUtil.I6(this.f67096h);
        this.f67092d = 2;
        this.f67090b = kGMusic.getHashValue();
        this.f67091c = new KGMusicWrapper(kGMusic, "");
        u(iKuqunVoicePlayCallback);
        if ((SystemUtils.G3(KGCommonApplication.getContext()) && yg.a.O()) || ScanUtil.U(kGMusic)) {
            PlaybackServiceUtil.D6(kGMusic);
            if (PlaybackServiceUtil.T2()) {
                PlaybackServiceUtil.Q7();
            } else {
                i(4);
            }
        }
    }

    public void F(KGMusicWrapper kGMusicWrapper, IKuqunVoicePlayCallback iKuqunVoicePlayCallback) {
        if (kGMusicWrapper != null) {
            w(1, 0);
            I(false);
            PlaybackServiceUtil.I6(this.f67096h);
            this.f67092d = 2;
            this.f67090b = kGMusicWrapper.g1();
            if (a2.S()) {
                a2.D("torahlog TryListenManager", "startTryListenPlayKGMusicWrapper - mCurHash:" + this.f67090b);
            }
            this.f67091c = kGMusicWrapper;
            u(iKuqunVoicePlayCallback);
            PlaybackServiceUtil.G6(kGMusicWrapper);
            if (PlaybackServiceUtil.T2()) {
                PlaybackServiceUtil.Q7();
            } else {
                i(3);
            }
        }
    }

    public void G() {
        I(true);
    }

    public void H(int i11) {
        if (l() && i11 == this.f67092d) {
            PlaybackServiceUtil.m8();
            i(3);
            w(2, 3);
        }
    }

    public void J(boolean z11) {
        if (q()) {
            PlaybackServiceUtil.m8();
            i(3);
        }
        if (z11) {
            w(2, 3);
        }
    }

    public void K(IKuqunVoicePlayCallback iKuqunVoicePlayCallback) {
        List<IKuqunVoicePlayCallback> list;
        if (iKuqunVoicePlayCallback == null || (list = this.f67093e) == null || list.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<IKuqunVoicePlayCallback> it = this.f67093e.iterator();
        while (it.hasNext()) {
            IKuqunVoicePlayCallback next = it.next();
            if (next != null) {
                try {
                    if (next.M() == iKuqunVoicePlayCallback.M()) {
                        it.remove();
                    }
                } catch (RemoteException e11) {
                    arrayList.add(next);
                    a2.l0(e11);
                }
            }
        }
        if (d.c(arrayList)) {
            this.f67093e.removeAll(arrayList);
        }
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager 语音播放回调取消注册后：" + this.f67093e.size());
        }
    }

    public void e(boolean z11) {
        if (p()) {
            PlaybackServiceUtil.m8();
            i(3);
        }
        if (z11) {
            w(2, 3);
        }
    }

    public KGMusicWrapper g() {
        return this.f67091c;
    }

    public String h() {
        return this.f67089a;
    }

    public boolean j(long j11) {
        KGMusicWrapper kGMusicWrapper = this.f67091c;
        return kGMusicWrapper != null && kGMusicWrapper.Z0() > 0 && j11 > 0 && this.f67091c.Z0() == j11;
    }

    public boolean k(String str) {
        String str2;
        return (str == null || TextUtils.isEmpty(str) || (str2 = this.f67090b) == null || TextUtils.isEmpty(str2) || this.f67092d != 2 || !this.f67090b.equalsIgnoreCase(str)) ? false : true;
    }

    public boolean l() {
        int iK1 = PlaybackServiceUtil.k1();
        return iK1 >= 4 && iK1 <= 6;
    }

    public boolean m() {
        return PlaybackServiceUtil.k1() == 5;
    }

    public boolean n() {
        return this.f67092d == 2 && m();
    }

    public boolean o() {
        return this.f67092d == 1 && m();
    }

    public boolean p() {
        int iO = z.S0().o();
        if (a2.f106038e) {
            a2.i("TryListenManager", "isSecondPlayerWork status = " + iO);
        }
        return iO >= 2 && iO <= 6;
    }

    public boolean q() {
        return this.f67092d == 2 && l();
    }

    public void s() {
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager pauseSecondPlayer");
        }
        PlaybackServiceUtil.X3();
        i(5);
    }

    public void t(boolean z11) {
        PlaybackServiceUtil.X3();
        i(5);
    }

    public void u(IKuqunVoicePlayCallback iKuqunVoicePlayCallback) {
        if (iKuqunVoicePlayCallback == null) {
            return;
        }
        if (this.f67093e == null) {
            this.f67093e = new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        boolean z11 = false;
        for (IKuqunVoicePlayCallback iKuqunVoicePlayCallback2 : this.f67093e) {
            if (iKuqunVoicePlayCallback2 != null) {
                try {
                    if (iKuqunVoicePlayCallback2.M() == iKuqunVoicePlayCallback.M()) {
                        z11 = true;
                    }
                } catch (RemoteException e11) {
                    arrayList.add(iKuqunVoicePlayCallback2);
                    a2.l0(e11);
                }
            }
        }
        if (!z11) {
            this.f67093e.add(iKuqunVoicePlayCallback);
        }
        if (d.c(arrayList)) {
            this.f67093e.removeAll(arrayList);
        }
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager 语音播放回调注册后：" + this.f67093e.size());
        }
    }

    public void x() throws RemoteException {
        PlaybackServiceUtil.I6(this.f67096h);
        String str = this.f67090b;
        if ((str == null || TextUtils.isEmpty(str)) && this.f67091c == null) {
            return;
        }
        PlaybackServiceUtil.Q7();
        i(1);
    }

    public void y(String str, long j11) {
        w(1, 1);
        PlaybackServiceUtil.O7(str, j11);
        I(false);
    }

    public void z() throws RemoteException {
        if (a2.f106038e) {
            a2.m("xinshen", "TryListenManager startSecondPlayerPlayYuxin");
        }
        PlaybackServiceUtil.I6(this.f67096h);
        if (d.b(this.f67090b) || d.b(this.f67089a) || this.f67091c != null) {
            PlaybackServiceUtil.Q7();
            i(1);
        }
    }
}
