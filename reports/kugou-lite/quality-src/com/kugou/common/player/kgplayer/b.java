package com.kugou.common.player.kgplayer;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.SurfaceHolder;
import androidx.annotation.IntRange;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.player.kugouplayer.AudioInfo;
import com.kugou.common.player.kugouplayer.AudioTypeInfo;
import com.kugou.common.player.kugouplayer.KGVisualizer;
import com.kugou.common.player.kugouplayer.PlayController;
import com.kugou.common.player.kugouplayer.effect.AudioEffect;
import com.kugou.common.player.kugouplayer.extractor.SourceInfo;
import com.kugou.common.player.mv.IMVPlayView;
import com.kugou.common.utils.a2;
import com.kugou.framework.service.player.KGPlayerCacheUtil;
import com.kugou.framework.service.util.n;
import com.kugou.framework.statistics.easytrace.task.u;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes10.dex */
public class b extends KGPlayer {
    private String B;
    private long C;
    private long D;
    private long E;
    private long F;
    private AudioTypeInfo G;
    private final Context M;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private PlayController f101870r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private PlayController f101871s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private PlayController[] f101872t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f101874v;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private com.kugou.common.player.kgplayer.f f101877y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private com.kugou.common.player.kgplayer.f f101878z;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f101873u = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private boolean f101875w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f101876x = -1;
    private com.kugou.common.player.kgplayer.f A = null;
    private boolean H = false;
    private final Lock I = new ReentrantLock(true);
    KGVisualizer.OnDataCaptureListener J = null;
    boolean K = false;
    boolean L = false;
    private final PlayController.OnCompletionListener N = new C1343b();
    private final PlayController.OnErrorListener O = new c();
    private final PlayController.OnPreparedListener P = new d();
    private final PlayController.OnInfoListener Q = new e();
    private final PlayController.OnInfoListener R = new f();
    private final KGPlayer.OnBufferingUpdateListener S = new g();
    private final PlayController.OnSeekCompleteListener T = new h();
    private PlayController.OnFirstFrameRenderListener U = null;
    private final PlayController.OnFirstFrameRenderListener V = new i();
    private PlayController.OnFrameRenderFinishListener W = null;
    private final PlayController.OnFrameRenderFinishListener X = new j();
    private final PlayController.OnKGPlayerMessageListener Y = new a();

    class a implements PlayController.OnKGPlayerMessageListener {
        a() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnKGPlayerMessageListener
        public void onPlayerMessageReceived(PlayController playController, Message message) {
            b bVar;
            KGPlayer.OnKGPlayerMessageListener onKGPlayerMessageListener;
            if ((SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(playController, message, this, 590914486610486L).isSupported) && (onKGPlayerMessageListener = (bVar = b.this).f101859q) != null) {
                onKGPlayerMessageListener.a(bVar, message);
            }
        }
    }

    /* JADX INFO: renamed from: com.kugou.common.player.kgplayer.b$b, reason: collision with other inner class name */
    class C1343b implements PlayController.OnCompletionListener {
        C1343b() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnCompletionListener
        public void onCompletion(PlayController playController) {
            if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(playController, this, 591996818385458L).isSupported) && b.this.f101853k != null) {
                try {
                    if (a2.f106038e) {
                        a2.i("KGCorePlayer", "onCompletion: isListSeamless = false, isOpenNormalSeamless = false, mp = " + playController);
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                b bVar = b.this;
                bVar.f101853k.h(bVar);
            }
        }
    }

    class c implements PlayController.OnErrorListener {
        c() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnErrorListener
        public void onError(PlayController playController, int i11, int i12) {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy3Arg(playController, Integer.valueOf(i11), Integer.valueOf(i12), this, 590678263405623L).isSupported) {
                b bVar = b.this;
                bVar.f101848f = false;
                bVar.f101849g = false;
                KGPlayer.OnErrorListener onErrorListener = bVar.f101854l;
                if (onErrorListener != null) {
                    onErrorListener.onError(bVar, i11, i12);
                }
            }
        }
    }

    class d implements PlayController.OnPreparedListener {
        d() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnPreparedListener
        public void onPrepared(PlayController playController) {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(playController, this, 588882967049269L).isSupported) {
                b.this.f101847e = (int) playController.getDuration();
                if (a2.f106038e) {
                    a2.i("KGCorePlayer", "onBufferingUpdate: mDuration = " + b.this.f101847e + ", hasBufferedPercent = " + b.this.f101850h);
                }
                b bVar = b.this;
                bVar.f101849g = false;
                bVar.f101848f = true;
                if (bVar.n()) {
                    com.kugou.common.player.kgplayer.f fVar = b.this.f101877y;
                    if (fVar != null) {
                        fVar.m(b.this.f101850h);
                        b.this.f101850h = 0;
                    }
                } else {
                    b bVar2 = b.this;
                    bVar2.f101846d = bVar2.f101847e;
                    KGPlayer.OnBufferingUpdateListener onBufferingUpdateListener = bVar2.f101857o;
                    if (onBufferingUpdateListener != null) {
                        onBufferingUpdateListener.a(bVar2, 100);
                    }
                }
                b bVar3 = b.this;
                KGPlayer.OnPreparedListener onPreparedListener = bVar3.f101852j;
                if (onPreparedListener != null) {
                    onPreparedListener.c(bVar3);
                }
            }
        }
    }

    class f implements PlayController.OnInfoListener {
        f() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnInfoListener
        public void onInfo(PlayController playController, int i11, int i12, String str) {
            if (SwordSwitches.switches6 != null) {
                boolean z11 = SwordProxy.proxy4Arg(playController, Integer.valueOf(i11), Integer.valueOf(i12), str, this, 591653220996658L).isSupported;
            }
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnInfoListener
        public void onInfo(PlayController playController, int i11, int i12, byte[] bArr) {
            if (SwordSwitches.switches6 != null) {
                boolean z11 = SwordProxy.proxy4Arg(playController, Integer.valueOf(i11), Integer.valueOf(i12), bArr, this, 591657515963955L).isSupported;
            }
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnInfoListener
        public void onInfo(PlayController playController, int i11, int i12) {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy3Arg(playController, Integer.valueOf(i11), Integer.valueOf(i12), this, 591648926029361L).isSupported) {
                if (a2.f106038e) {
                    n.d("KGCorePlayer", "preloadInfoListener: status = " + i11 + ", extra = " + i12);
                }
                if (b.this.f101871s == null || playController != b.this.f101871s) {
                    return;
                }
                if (i11 == 4) {
                    b.this.F = SystemClock.elapsedRealtime();
                }
                b bVar = b.this;
                KGPlayer.OnInfoListener onInfoListener = bVar.f101855m;
                if (onInfoListener != null) {
                    onInfoListener.d(bVar, 101, i11);
                }
            }
        }
    }

    class g implements KGPlayer.OnBufferingUpdateListener {
        g() {
        }

        @Override // com.kugou.common.player.kgplayer.KGPlayer.OnBufferingUpdateListener
        public void a(KGPlayer kGPlayer, int i11) {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(kGPlayer, Integer.valueOf(i11), this, 592001113352755L).isSupported) {
                b bVar = b.this;
                bVar.f101850h = i11;
                bVar.f101846d = (int) (((((double) i11) * 1.0d) / 100.0d) * ((double) bVar.f101847e));
                if (a2.f106038e) {
                    a2.i("onBufferingUpdate", "onBufferingUpdate: percent = " + i11 + ", mBufferSize = " + b.this.f101846d + ", mDuration = " + b.this.f101847e);
                }
                b bVar2 = b.this;
                KGPlayer.OnBufferingUpdateListener onBufferingUpdateListener = bVar2.f101857o;
                if (onBufferingUpdateListener != null) {
                    onBufferingUpdateListener.a(bVar2, i11);
                }
            }
        }
    }

    class h implements PlayController.OnSeekCompleteListener {
        h() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnSeekCompleteListener
        public void onSeekComplete(PlayController playController) {
            if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(playController, this, 588801362669618L).isSupported) {
                b bVar = b.this;
                bVar.f101848f = true;
                KGPlayer.OnSeekComplectionListener onSeekComplectionListener = bVar.f101856n;
                if (onSeekComplectionListener != null) {
                    onSeekComplectionListener.e(bVar);
                }
            }
        }
    }

    class i implements PlayController.OnFirstFrameRenderListener {
        i() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnFirstFrameRenderListener
        public void onRendered(PlayController playController) {
            PlayController.OnFirstFrameRenderListener onFirstFrameRenderListener;
            if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(playController, this, 590923076545584L).isSupported) && (onFirstFrameRenderListener = b.this.U) != null) {
                onFirstFrameRenderListener.onRendered(playController);
            }
        }
    }

    class j implements PlayController.OnFrameRenderFinishListener {
        j() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnFrameRenderFinishListener
        public void onRenderFinish(PlayController playController) {
            if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(playController, this, 588835722408498L).isSupported) && b.this.W != null) {
                b.this.W.onRenderFinish(playController);
            }
        }
    }

    private b(Context context, Looper looper, boolean z11, boolean z12) {
        this.f101870r = null;
        this.f101871s = null;
        this.f101872t = null;
        this.f101874v = false;
        this.M = context;
        PlayController playControllerCreate = PlayController.create(looper, z11);
        this.f101870r = playControllerCreate;
        this.f101874v = z12;
        if (z12) {
            PlayController playControllerCreate2 = PlayController.create(looper, z11);
            this.f101871s = playControllerCreate2;
            this.f101872t = new PlayController[]{this.f101870r, playControllerCreate2};
        } else {
            this.f101872t = new PlayController[]{playControllerCreate};
            this.f101871s = null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("new KGCorePlayer:");
        sb2.append(hashCode());
        sb2.append(" useChildThread:");
        sb2.append(z11);
        sb2.append(",preloadPlay:");
        sb2.append(z12);
        sb2.append(",mPlayers:");
        PlayController[] playControllerArr = this.f101872t;
        sb2.append(playControllerArr != null ? playControllerArr.length : -1);
        n.d("KGCorePlayer", sb2.toString());
        s0();
        u0();
    }

    private void A0(com.kugou.common.player.kgplayer.f fVar) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(fVar, this, 591021860794423L).isSupported) {
            com.kugou.common.player.kgplayer.f fVar2 = this.f101877y;
            if (fVar2 != null && fVar2 != fVar) {
                fVar2.r(0L);
            }
            x();
            z0();
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006b  */
    private void P0(AudioTypeInfo audioTypeInfo, AudioTypeInfo audioTypeInfo2, String str) {
        int iMax;
        if ((SwordSwitches.switches6 != null && SwordProxy.proxy3Arg(audioTypeInfo, audioTypeInfo2, str, this, 591069105435698L).isSupported) || audioTypeInfo == null || audioTypeInfo2 == null) {
            return;
        }
        int i11 = audioTypeInfo.quality;
        int playFormat = audioTypeInfo2.getPlayFormat();
        int vnsSampleRate = audioTypeInfo2.getVnsSampleRate();
        SongQuality songQuality = SongQuality.QUALITY_VIPER_MASTERTAPE;
        if (i11 == songQuality.getType() || audioTypeInfo2.quality == songQuality.getType()) {
            audioTypeInfo2.setViperNaturalSoundEnable(audioTypeInfo.getVnsSampleRate() > 0 || audioTypeInfo2.getVnsSampleRate() > 0);
        }
        SongQuality songQuality2 = SongQuality.QUALITY_HIFI_SUPER;
        if (i11 == songQuality2.getType() || audioTypeInfo2.quality == songQuality2.getType()) {
            iMax = Math.max(audioTypeInfo.getPlayFormat(), audioTypeInfo2.getPlayFormat());
            audioTypeInfo2.setPlayFormat(iMax);
        } else {
            SongQuality songQuality3 = SongQuality.QUALITY_HIFI_HIGH;
            if (i11 == songQuality3.getType() || audioTypeInfo2.quality == songQuality3.getType()) {
                iMax = Math.max(audioTypeInfo.getPlayFormat(), audioTypeInfo2.getPlayFormat());
                audioTypeInfo2.setPlayFormat(iMax);
            } else {
                iMax = -1;
            }
        }
        n.d("KGCorePlayer", str + " updatePlayerAudioTypeInfoParam: isQuallitySeamlessPlay:" + audioTypeInfo.isQualitySeamlessPlay + "/" + audioTypeInfo2.isQualitySeamlessPlay + ",info sampleformat:" + vnsSampleRate + "->" + audioTypeInfo2.getVnsSampleRate() + ",info PlayFormat:" + playFormat + "->" + audioTypeInfo2.getPlayFormat() + ",play vnssamplerate:" + audioTypeInfo.getVnsSampleRate() + " PlayFormat" + audioTypeInfo.getPlayFormat() + ",quality:" + i11 + "->" + audioTypeInfo2.quality + ",maxSampleformat:" + iMax + ",maxSampleRate:-1");
    }

    public static b o0(Context context) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(context, null, 591000385957938L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (b) swordProxyResultProxy1Arg.result;
            }
        }
        return p0(context, null);
    }

    public static b p0(Context context, Looper looper) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(context, looper, null, 591004680925235L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (b) swordProxyResultProxy2Arg.result;
            }
        }
        return q0(context, looper, false);
    }

    public static b q0(Context context, Looper looper, boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(context, looper, Boolean.valueOf(z11), null, 591008975892532L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (b) swordProxyResultProxy3Arg.result;
            }
        }
        return r0(context, looper, z11, false);
    }

    public static b r0(Context context, Looper looper, boolean z11, boolean z12) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy4Arg = SwordProxy.proxy4Arg(context, looper, Boolean.valueOf(z11), Boolean.valueOf(z12), null, 591013270859829L);
            if (swordProxyResultProxy4Arg.isSupported) {
                return (b) swordProxyResultProxy4Arg.result;
            }
        }
        b bVar = new b(context, looper, z11, z12);
        if (bVar.f101870r == null) {
            return null;
        }
        return bVar;
    }

    private void t0(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 591421292759092L).isSupported) {
            PlayController playController = this.f101870r;
            if (playController != null) {
                playController.setOnErrorListener(null);
                this.f101870r.setOnInfoListener(null);
                this.f101870r.setOnPreparedListener(null);
                this.f101870r.setOnCompletionListener(null);
                this.f101870r.setOnSeekCompleteListener(null);
                this.f101870r.setOnFirstFrameRenderListener(null);
                this.f101870r.setOnFrameRenderFinishListener(null);
                this.f101870r.setPreloadOnInfoListener(null);
            }
            PlayController playController2 = this.f101871s;
            if (playController2 != null) {
                playController2.setOnErrorListener(null);
                this.f101871s.setOnInfoListener(null);
                this.f101871s.setOnPreparedListener(null);
                this.f101871s.setOnCompletionListener(null);
                this.f101871s.setOnSeekCompleteListener(null);
                this.f101871s.setOnFirstFrameRenderListener(null);
                this.f101871s.setOnFrameRenderFinishListener(null);
                this.f101871s.setPreloadOnInfoListener(null);
                this.f101870r.setKGVisualizerListener(null, false, false);
                if (z11) {
                    return;
                }
                this.f101871s.setKGVisualizerListener(null, false, false);
            }
        }
    }

    private void v0(PlayController playController) {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(playController, this, 591429882693686L).isSupported) && playController != null) {
            playController.setOnErrorListener(this.O);
            playController.setOnInfoListener(this.Q);
            playController.setOnPreparedListener(this.P);
            playController.setOnCompletionListener(this.N);
            playController.setOnSeekCompleteListener(this.T);
            playController.setOnFirstFrameRenderListener(this.V);
            playController.setOnFrameRenderFinishListener(this.X);
            playController.setOnKGPlayerMessageListener(this.Y);
            playController.setPreloadOnInfoListener(null);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void A(com.kugou.common.player.kgplayer.f fVar) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(fVar, this, 591206544391218L).isSupported) {
            F0(fVar, 0L);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void B(com.kugou.common.player.kgplayer.f fVar, long j11, long j12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy3Arg(fVar, Long.valueOf(j11), Long.valueOf(j12), this, 591236609162801L).isSupported) {
            A0(fVar);
            if (fVar == null) {
                return;
            }
            this.f101873u = true;
            this.f101877y = fVar;
            this.f101875w = false;
            this.f101870r.setDataSource(fVar.j(), j11, j12);
            com.kugou.common.player.kgplayer.f fVar2 = this.f101877y;
            if (fVar2 != null) {
                fVar2.p(this.S);
            }
        }
    }

    public void B0(com.kugou.common.player.kgplayer.f fVar) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(fVar, this, 591223724260406L).isSupported) {
            if (a2.f106038e) {
                a2.i("KGCorePlayer", "seamlessPlayAddProloadSongStreamBase:" + fVar);
            }
            this.f101870r.seamlessPlayAddProloadSongStreamBase(fVar);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void C(com.kugou.common.player.kgplayer.f fVar, long j11, long j12, AudioTypeInfo audioTypeInfo) {
        int i11;
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy4Arg(fVar, Long.valueOf(j11), Long.valueOf(j12), audioTypeInfo, this, 591215134325812L).isSupported) {
            if (this.f101874v && fVar != null && audioTypeInfo != null && ((fVar.h() > 0 || audioTypeInfo.enableNormalSeamlessPlay || (com.kugou.framework.service.ipc.util.a.INSTANCE.y("closePreload") && audioTypeInfo.enableNormalPreload)) && (((i11 = audioTypeInfo.audioType) == 0 || i11 == 17) && this.f101870r != null))) {
                G0(fVar, j11, j12, audioTypeInfo);
                return;
            }
            A0(fVar);
            if (fVar == null) {
                return;
            }
            this.f101873u = true;
            this.f101877y = fVar;
            n.d("KGCorePlayer", "setDataSource:,streamInfo:" + fVar + ",openNornalProloadPlayer:" + this.f101874v + ",audioType:" + audioTypeInfo);
            this.A = fVar.a();
            this.f101876x = fVar.g();
            if (audioTypeInfo != null) {
                audioTypeInfo.quality = fVar.g();
                if (audioTypeInfo.enableSeamlessPlay || !this.f101874v) {
                    audioTypeInfo.enableQuallitySeamlessPlay = false;
                } else {
                    audioTypeInfo.enableQuallitySeamlessPlay = KGPlayerCacheUtil.a().f();
                }
                va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
            }
            this.f101870r.setStandby(false);
            this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j11, j12);
            va0.a.k().J(2, false);
            com.kugou.common.player.kgplayer.f fVar2 = this.f101877y;
            if (fVar2 != null) {
                fVar2.p(this.S);
            }
        }
    }

    public boolean C0(com.kugou.common.player.kgplayer.f fVar) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(fVar, this, 591232314195504L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (a2.f106038e) {
            a2.i("KGCorePlayer", "seamlessPlayNextSongStreamBase:" + fVar);
        }
        return this.f101870r.seamlessPlayNextSongStreamBase(fVar);
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public synchronized void D(PlayController.PlayParam playParam) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(playParam, this, 591189364521526L).isSupported) {
            x();
            this.f101875w = false;
            z0();
            super.D(playParam);
            this.f101870r.setDataSource(playParam);
        }
    }

    public void D0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591532961910326L).isSupported) {
            PlayController playController = this.f101870r;
            if (playController != null) {
                playController.setAACCodeSwitch();
            }
            PlayController playController2 = this.f101871s;
            if (playController2 != null) {
                playController2.setAACCodeSwitch();
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void E(SourceInfo sourceInfo) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(sourceInfo, this, 591197954456624L).isSupported) {
            A0(null);
            super.E(sourceInfo);
            this.f101870r.setDataSource(sourceInfo);
        }
    }

    public void E0(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 591477127334961L).isSupported) {
            this.f101870r.setCanUseSeekByte(z11);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setCanUseSeekByte(z11);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void F(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 591172184652338L).isSupported) {
            A0(null);
            super.F(str);
            this.f101870r.setDataSource(str);
        }
    }

    public void F0(com.kugou.common.player.kgplayer.f fVar, long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(fVar, Long.valueOf(j11), this, 591210839358515L).isSupported) {
            A0(fVar);
            if (fVar == null) {
                return;
            }
            this.f101873u = true;
            this.f101877y = fVar;
            this.f101875w = false;
            this.f101870r.setDataSource(fVar.j(), j11);
            com.kugou.common.player.kgplayer.f fVar2 = this.f101877y;
            if (fVar2 != null) {
                fVar2.p(this.S);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void G(String str, long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, Long.valueOf(j11), this, 591185069554229L).isSupported) {
            A0(null);
            super.F(str);
            this.f101870r.setDataSource(str, j11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:117:0x029e  */
    /* JADX WARN: Code duplicated, block: B:125:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:170:0x033f A[Catch: all -> 0x02f9, Exception -> 0x0382, PHI: r14
      0x033f: PHI (r14v5 java.lang.String) = (r14v2 java.lang.String), (r14v2 java.lang.String), (r14v6 java.lang.String) binds: [B:158:0x031c, B:160:0x031f, B:169:0x033d] A[DONT_GENERATE, DONT_INLINE], TryCatch #15 {all -> 0x02f9, blocks: (B:119:0x02a5, B:126:0x02b2, B:130:0x02bc, B:132:0x02c0, B:134:0x02ca, B:136:0x02ce, B:138:0x02d2, B:140:0x02d6, B:142:0x02e0, B:144:0x02e7, B:151:0x0306, B:154:0x0312, B:170:0x033f, B:172:0x0343, B:174:0x0349, B:176:0x0357, B:178:0x035b, B:180:0x035f, B:182:0x0363, B:184:0x036b, B:186:0x0371, B:197:0x038d, B:200:0x0405, B:202:0x0409, B:204:0x0417, B:206:0x041e, B:208:0x0428, B:209:0x042c, B:218:0x0457, B:220:0x048b, B:222:0x049f, B:228:0x04ad, B:230:0x04c6, B:233:0x04cd, B:235:0x04e0, B:236:0x04e3, B:238:0x04eb, B:244:0x04fb, B:246:0x050b, B:250:0x0517, B:252:0x051b, B:254:0x052f, B:260:0x053b, B:262:0x0559, B:263:0x0581, B:265:0x0590, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af, B:304:0x0634, B:227:0x04a9, B:198:0x03e0, B:166:0x032e, B:168:0x0338), top: B:345:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:198:0x03e0 A[Catch: all -> 0x02f9, Exception -> 0x037e, PHI: r14
      0x03e0: PHI (r14v3 java.lang.String) = (r14v5 java.lang.String), (r14v5 java.lang.String), (r14v6 java.lang.String), (r14v6 java.lang.String) binds: [B:171:0x0341, B:173:0x0347, B:167:0x0336, B:169:0x033d] A[DONT_GENERATE, DONT_INLINE], TryCatch #12 {Exception -> 0x037e, blocks: (B:186:0x0371, B:197:0x038d, B:200:0x0405, B:202:0x0409, B:204:0x0417, B:206:0x041e, B:208:0x0428, B:198:0x03e0), top: B:358:0x0310 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0448  */
    /* JADX WARN: Code duplicated, block: B:217:0x044f  */
    /* JADX WARN: Code duplicated, block: B:226:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:230:0x04c6 A[Catch: all -> 0x02f9, Exception -> 0x04a6, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x02f9, blocks: (B:119:0x02a5, B:126:0x02b2, B:130:0x02bc, B:132:0x02c0, B:134:0x02ca, B:136:0x02ce, B:138:0x02d2, B:140:0x02d6, B:142:0x02e0, B:144:0x02e7, B:151:0x0306, B:154:0x0312, B:170:0x033f, B:172:0x0343, B:174:0x0349, B:176:0x0357, B:178:0x035b, B:180:0x035f, B:182:0x0363, B:184:0x036b, B:186:0x0371, B:197:0x038d, B:200:0x0405, B:202:0x0409, B:204:0x0417, B:206:0x041e, B:208:0x0428, B:209:0x042c, B:218:0x0457, B:220:0x048b, B:222:0x049f, B:228:0x04ad, B:230:0x04c6, B:233:0x04cd, B:235:0x04e0, B:236:0x04e3, B:238:0x04eb, B:244:0x04fb, B:246:0x050b, B:250:0x0517, B:252:0x051b, B:254:0x052f, B:260:0x053b, B:262:0x0559, B:263:0x0581, B:265:0x0590, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af, B:304:0x0634, B:227:0x04a9, B:198:0x03e0, B:166:0x032e, B:168:0x0338), top: B:345:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x04cb  */
    /* JADX WARN: Code duplicated, block: B:235:0x04e0 A[Catch: all -> 0x02f9, Exception -> 0x04a6, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x02f9, blocks: (B:119:0x02a5, B:126:0x02b2, B:130:0x02bc, B:132:0x02c0, B:134:0x02ca, B:136:0x02ce, B:138:0x02d2, B:140:0x02d6, B:142:0x02e0, B:144:0x02e7, B:151:0x0306, B:154:0x0312, B:170:0x033f, B:172:0x0343, B:174:0x0349, B:176:0x0357, B:178:0x035b, B:180:0x035f, B:182:0x0363, B:184:0x036b, B:186:0x0371, B:197:0x038d, B:200:0x0405, B:202:0x0409, B:204:0x0417, B:206:0x041e, B:208:0x0428, B:209:0x042c, B:218:0x0457, B:220:0x048b, B:222:0x049f, B:228:0x04ad, B:230:0x04c6, B:233:0x04cd, B:235:0x04e0, B:236:0x04e3, B:238:0x04eb, B:244:0x04fb, B:246:0x050b, B:250:0x0517, B:252:0x051b, B:254:0x052f, B:260:0x053b, B:262:0x0559, B:263:0x0581, B:265:0x0590, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af, B:304:0x0634, B:227:0x04a9, B:198:0x03e0, B:166:0x032e, B:168:0x0338), top: B:345:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x04eb A[Catch: all -> 0x02f9, Exception -> 0x04a6, TRY_ENTER, TryCatch #15 {all -> 0x02f9, blocks: (B:119:0x02a5, B:126:0x02b2, B:130:0x02bc, B:132:0x02c0, B:134:0x02ca, B:136:0x02ce, B:138:0x02d2, B:140:0x02d6, B:142:0x02e0, B:144:0x02e7, B:151:0x0306, B:154:0x0312, B:170:0x033f, B:172:0x0343, B:174:0x0349, B:176:0x0357, B:178:0x035b, B:180:0x035f, B:182:0x0363, B:184:0x036b, B:186:0x0371, B:197:0x038d, B:200:0x0405, B:202:0x0409, B:204:0x0417, B:206:0x041e, B:208:0x0428, B:209:0x042c, B:218:0x0457, B:220:0x048b, B:222:0x049f, B:228:0x04ad, B:230:0x04c6, B:233:0x04cd, B:235:0x04e0, B:236:0x04e3, B:238:0x04eb, B:244:0x04fb, B:246:0x050b, B:250:0x0517, B:252:0x051b, B:254:0x052f, B:260:0x053b, B:262:0x0559, B:263:0x0581, B:265:0x0590, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af, B:304:0x0634, B:227:0x04a9, B:198:0x03e0, B:166:0x032e, B:168:0x0338), top: B:345:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:262:0x0559 A[Catch: all -> 0x02f9, Exception -> 0x05b3, TRY_LEAVE, TryCatch #9 {Exception -> 0x05b3, blocks: (B:260:0x053b, B:262:0x0559, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af), top: B:352:0x053b }] */
    /* JADX WARN: Code duplicated, block: B:274:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:277:0x05bd A[Catch: all -> 0x02f9, Exception -> 0x05b3, TryCatch #9 {Exception -> 0x05b3, blocks: (B:260:0x053b, B:262:0x0559, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af), top: B:352:0x053b }] */
    /* JADX WARN: Code duplicated, block: B:278:0x05d1  */
    /* JADX WARN: Code duplicated, block: B:281:0x05d6 A[Catch: all -> 0x02f9, Exception -> 0x05b3, TryCatch #9 {Exception -> 0x05b3, blocks: (B:260:0x053b, B:262:0x0559, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af), top: B:352:0x053b }] */
    /* JADX WARN: Code duplicated, block: B:282:0x05db  */
    /* JADX WARN: Code duplicated, block: B:284:0x05de A[Catch: all -> 0x02f9, Exception -> 0x05b3, TryCatch #9 {Exception -> 0x05b3, blocks: (B:260:0x053b, B:262:0x0559, B:275:0x05b9, B:277:0x05bd, B:279:0x05d2, B:281:0x05d6, B:284:0x05de, B:286:0x05e2, B:290:0x05e9, B:293:0x05ef, B:271:0x05af), top: B:352:0x053b }] */
    /* JADX WARN: Code duplicated, block: B:289:0x05e8  */
    /* JADX WARN: Code duplicated, block: B:292:0x05ed A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:311:0x064e  */
    /* JADX WARN: Code duplicated, block: B:313:0x0659  */
    /* JADX WARN: Code duplicated, block: B:315:0x0663  */
    /* JADX WARN: Code duplicated, block: B:322:0x067c  */
    /* JADX WARN: Code duplicated, block: B:328:0x06f7  */
    /* JADX WARN: Code duplicated, block: B:333:0x0704  */
    /* JADX WARN: Code duplicated, block: B:365:0x049f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:374:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:198:0x03e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:262:0x0559, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v14, types: [com.kugou.common.player.kugouplayer.PlayController] */
    /* JADX WARN: Type inference failed for: r0v48, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v95, types: [va0.a] */
    /* JADX WARN: Type inference failed for: r0v96, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r0v99, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v11, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r19v1 */
    /* JADX WARN: Type inference failed for: r19v10 */
    /* JADX WARN: Type inference failed for: r19v11 */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v27 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v32 */
    /* JADX WARN: Type inference failed for: r19v33 */
    /* JADX WARN: Type inference failed for: r19v37 */
    /* JADX WARN: Type inference failed for: r19v38 */
    /* JADX WARN: Type inference failed for: r19v39 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v40 */
    /* JADX WARN: Type inference failed for: r19v41 */
    /* JADX WARN: Type inference failed for: r19v42 */
    /* JADX WARN: Type inference failed for: r19v43 */
    /* JADX WARN: Type inference failed for: r19v45 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v62 */
    /* JADX WARN: Type inference failed for: r1v63 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v53 */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v17, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v26, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public void G0(com.kugou.common.player.kgplayer.f fVar, long j11, long j12, AudioTypeInfo audioTypeInfo) {
        long j13;
        ?? r11;
        ?? r12;
        com.kugou.common.player.kgplayer.f fVar2;
        int i11;
        String str;
        long j14;
        ?? r13;
        ?? r19;
        ?? r110;
        ?? r14;
        boolean z11;
        long j15;
        ?? r111;
        String str2;
        long currentPosition;
        ?? r15;
        int status;
        com.kugou.common.player.kgplayer.f fVar3;
        long j16;
        ?? r16;
        PlayController.AutoMixInfo autoMixInfo;
        PlayController playController;
        PlayController.AutoMixInfo autoMixMode;
        boolean z12;
        int status2;
        boolean z13;
        AudioTypeInfo audioTypeInfo2;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        ?? r17;
        ?? C0;
        long j17;
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy4Arg(fVar, Long.valueOf(j11), Long.valueOf(j12), audioTypeInfo, this, 591219429293109L).isSupported) {
            com.kugou.common.player.kgplayer.f fVar4 = this.f101877y;
            if (fVar4 != null && fVar4 != fVar) {
                fVar4.r(0L);
            }
            if (!KGPlayerCacheUtil.a().e() || fVar == null || fVar.h() <= 0) {
                x();
            }
            if (fVar == null) {
                return;
            }
            int i12 = 1;
            this.f101873u = true;
            this.f101877y = fVar;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("setDataSource getQualitySeamlessWay:");
            sb2.append(fVar.h());
            sb2.append(",supportQualitySeamlessPlay:");
            sb2.append(N0(fVar.g()));
            sb2.append(",streamInfo:");
            sb2.append(fVar);
            sb2.append(",openNornalProloadPlayer:");
            sb2.append(this.f101874v);
            sb2.append(",audioType:");
            sb2.append(audioTypeInfo != null ? audioTypeInfo.audioType : -1);
            sb2.append("isOpenQualitySeamlessPlay:");
            sb2.append(KGPlayerCacheUtil.a().e());
            sb2.append(" user is open: todo");
            n.d("KGCorePlayer", sb2.toString());
            if (!this.f101874v || audioTypeInfo == null || (!(fVar.h() > 0 || audioTypeInfo.enableNormalSeamlessPlay || (com.kugou.framework.service.ipc.util.a.INSTANCE.y("closePreload") && audioTypeInfo.enableNormalPreload)) || (!((i11 = audioTypeInfo.audioType) == 0 || i11 == 17) || this.f101870r == null))) {
                j13 = j11;
                r11 = 0;
                r12 = 1;
            } else {
                audioTypeInfo.quality = fVar.g();
                int status3 = this.f101870r.getStatus();
                if (KGPlayerCacheUtil.a().f() && fVar.h() == 1 && audioTypeInfo.audioType != 17) {
                    PlayController playController2 = this.f101870r;
                    AudioTypeInfo audioTypeInfo3 = playController2 != null ? playController2.getAudioTypeInfo() : null;
                    if (audioTypeInfo3 != null && audioTypeInfo3.enableQuallitySeamlessPlay && status3 == 5) {
                        com.kugou.common.player.kgplayer.f fVar5 = this.A;
                        if (fVar5 != null) {
                            if (fVar5.g() == fVar.g()) {
                                i12 = 2;
                            } else {
                                long jF = this.A.f();
                                if (jF != fVar.f()) {
                                    i12 = 3;
                                    j17 = jF;
                                } else {
                                    long jD = this.A.d();
                                    if (jD == fVar.d()) {
                                        i12 = 4;
                                        j17 = jD;
                                    } else if (this.f101870r.seamlessPlayCheckSongStreamBase(fVar)) {
                                        i12 = 0;
                                        r17 = 1;
                                        r111 = jD;
                                    } else {
                                        i12 = 5;
                                        j17 = jD;
                                    }
                                }
                            }
                            r17 = 0;
                            r111 = j17;
                        } else {
                            r17 = 0;
                            r111 = j17;
                        }
                        if (r17 != 0) {
                            B0(fVar);
                            C0 = C0(fVar);
                        } else {
                            C0 = 0;
                        }
                        a2.P();
                        va0.a.k().O(va0.c.J, C0);
                        String str3 = "checkStream" + r17 + "_step_" + i12;
                        try {
                            str = "QualitySeamlessPlayer";
                            try {
                                u.INSTANCE.e("QualitySeamlessPlayer" + C0, String.valueOf(audioTypeInfo.quality), str3, String.valueOf(va0.c.J));
                            } catch (Exception e11) {
                                e = e11;
                                e.printStackTrace();
                            }
                        } catch (Exception e12) {
                            e = e12;
                            str = "QualitySeamlessPlayer";
                        }
                        ?? sb3 = new StringBuilder();
                        sb3.append("setDataSource: seamlessPlay QUALITY_SEAMLESS_WAY_CORE checkStream:");
                        sb3.append(r17);
                        sb3.append(",success:");
                        sb3.append(C0);
                        sb3.append(",");
                        sb3.append(str3);
                        sb3.append(" curStream:");
                        com.kugou.common.player.kgplayer.f fVar6 = this.A;
                        sb3.append(fVar6 != null ? fVar6.toString() : "null");
                        sb3.append(", newStream");
                        sb3.append(fVar);
                        n.d("KGCorePlayer", sb3.toString());
                        if (C0 == 0) {
                            StringBuilder sb4 = new StringBuilder();
                            sb4.append("setDataSource: seamlessPlay QUALITY_SEAMLESS_WAY_CORE failed curStream:");
                            com.kugou.common.player.kgplayer.f fVar7 = this.A;
                            sb4.append(fVar7 != null ? fVar7.toString() : "null");
                            sb4.append(", newStream");
                            sb4.append(fVar);
                            n.d("KGCorePlayer", sb4.toString());
                            KGPlayer.OnInfoListener onInfoListener = this.f101855m;
                            if (onInfoListener != null) {
                                onInfoListener.g(this, 102, 3, new byte[0]);
                                return;
                            }
                            return;
                        }
                        n.d("KGCorePlayer", "setDataSource: seamlessPlay QUALITY_SEAMLESS_WAY_CORE currenPlayerAudioTypeInfo quality:" + audioTypeInfo3.quality + "  new quality:" + audioTypeInfo.quality + "/" + fVar.g());
                        int i13 = audioTypeInfo3.quality;
                        SongQuality songQuality = SongQuality.QUALITY_VIPER_MASTERTAPE;
                        if (i13 == songQuality.getType() || audioTypeInfo3.getVnsSampleRate() > 4800) {
                            this.f101870r.SetVNSResample(fVar.g() != songQuality.getType());
                        }
                        this.I.lock();
                        this.A = fVar.a();
                        try {
                            try {
                                this.f101870r.sendStatusMessage();
                                this.I.unlock();
                                return;
                            } catch (Exception e13) {
                                a2.l0(e13);
                                this.I.unlock();
                                this.I.lock();
                                try {
                                    if (fVar.h() >= 1) {
                                        z11 = false;
                                    } else {
                                        z11 = false;
                                    }
                                    try {
                                        PlayController playController3 = this.f101871s;
                                        if (this.f101874v) {
                                            j15 = j11;
                                            r111 = z11;
                                            str2 = "/";
                                            currentPosition = j15;
                                            r15 = 0;
                                            status = 0;
                                            try {
                                                ?? sb5 = new StringBuilder();
                                                sb5.append(", seamlessPlay isPreload:");
                                                sb5.append(r15);
                                                sb5.append(",standby_status:");
                                                sb5.append(status);
                                                sb5.append(",mPreStartMs:[");
                                                sb5.append(this.C);
                                                sb5.append(",");
                                                sb5.append(this.D);
                                                sb5.append("],startMs:[");
                                                sb5.append(j15);
                                                sb5.append(",");
                                                try {
                                                    sb5.append(j12);
                                                    sb5.append("],laststartMs= ");
                                                    sb5.append(currentPosition);
                                                    sb5.append(",swapStream:");
                                                    AudioTypeInfo audioTypeInfo4 = this.G;
                                                    if (audioTypeInfo4 != null) {
                                                        try {
                                                        } catch (Exception e14) {
                                                            e = e14;
                                                            j14 = currentPosition;
                                                            r13 = 1;
                                                            r19 = r111;
                                                            a2.l0(e);
                                                            this.I.unlock();
                                                            r14 = r13;
                                                            r110 = r19;
                                                            r11 = r110;
                                                            j13 = j14;
                                                            r12 = r14;
                                                            this.A = fVar.a();
                                                            if (r12 != 0) {
                                                                this.f101875w = false;
                                                                this.f101876x = fVar.g();
                                                                if (audioTypeInfo != null) {
                                                                    audioTypeInfo.quality = fVar.g();
                                                                    if (audioTypeInfo.enableSeamlessPlay) {
                                                                        audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                                    } else {
                                                                        audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                                    }
                                                                    n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                                                    audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                                                    va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                                                    va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                                                }
                                                                this.f101870r.setStandby(false);
                                                                z0();
                                                                this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                                                va0.a.k().J(2, false);
                                                                if (audioTypeInfo != null) {
                                                                    this.f101870r.setQualityChangeAutoPlay(r11);
                                                                }
                                                            }
                                                            fVar2 = this.f101877y;
                                                            if (fVar2 != null) {
                                                                fVar2.p(this.S);
                                                            }
                                                        }
                                                    }
                                                    sb5.append(audioTypeInfo4 != null ? Boolean.valueOf(audioTypeInfo4.swapStream) : -1);
                                                    sb5.append(str2);
                                                    sb5.append(Boolean.valueOf(audioTypeInfo.swapStream));
                                                    sb5.append(",streamPtr:");
                                                    fVar3 = this.f101878z;
                                                    if (fVar3 != null) {
                                                        j16 = fVar3.j();
                                                    } else {
                                                        j16 = -1;
                                                    }
                                                    sb5.append(j16);
                                                    sb5.append("->");
                                                    sb5.append(fVar.j());
                                                    String string = sb5.toString();
                                                    if (r15 != 0) {
                                                        O0();
                                                    }
                                                    this.f101870r.setStandby(false);
                                                    if (r15 == 0) {
                                                        j14 = currentPosition;
                                                        r16 = 1;
                                                    } else {
                                                        j14 = currentPosition;
                                                        r16 = 1;
                                                    }
                                                    try {
                                                        n.d("KGCorePlayer", "setDataSource needLoad:" + r16 + string);
                                                        if (fVar.h() == 2) {
                                                            va0.a.k().O(va0.c.K, r16 ^ 1);
                                                            a2.P();
                                                            String str4 = "ispreload_" + r15 + "_status_" + status;
                                                            try {
                                                                u uVar = u.INSTANCE;
                                                                StringBuilder sb6 = new StringBuilder();
                                                                sb6.append(str);
                                                                try {
                                                                    sb6.append(r16 ^ 1);
                                                                    uVar.e(sb6.toString(), String.valueOf(audioTypeInfo.quality), str4, String.valueOf(fVar.h()));
                                                                } catch (Exception e15) {
                                                                    e = e15;
                                                                    e.printStackTrace();
                                                                }
                                                            } catch (Exception e16) {
                                                                e = e16;
                                                            }
                                                        }
                                                        this.D = 0L;
                                                        if (r16 != 0) {
                                                            va0.a.k().y(0L);
                                                            autoMixInfo = null;
                                                            this.f101870r.setPreloadOnInfoListener(null);
                                                            this.f101870r.setPlayFadeOutTime(0);
                                                        } else {
                                                            autoMixInfo = null;
                                                        }
                                                        playController = this.f101871s;
                                                        if (playController != null) {
                                                            autoMixMode = playController.getAutoMixMode();
                                                        } else {
                                                            autoMixMode = autoMixInfo;
                                                        }
                                                        if (autoMixMode != null) {
                                                            z12 = false;
                                                        } else {
                                                            z12 = false;
                                                        }
                                                        if (this.f101871s != null) {
                                                            n.d("KGCorePlayer", "setdatasource seamlessplayer stopStandby:" + this.f101871s);
                                                            this.f101871s.stop();
                                                        }
                                                        this.I.unlock();
                                                        r14 = r16;
                                                        r110 = r111;
                                                    } catch (Exception e17) {
                                                        e = e17;
                                                        r13 = r16;
                                                        r19 = r111;
                                                        a2.l0(e);
                                                        this.I.unlock();
                                                        r14 = r13;
                                                        r110 = r19;
                                                    }
                                                } catch (Exception e18) {
                                                    e = e18;
                                                    j14 = currentPosition;
                                                    r13 = 1;
                                                    r19 = r111;
                                                    a2.l0(e);
                                                    this.I.unlock();
                                                    r14 = r13;
                                                    r110 = r19;
                                                    r11 = r110;
                                                    j13 = j14;
                                                    r12 = r14;
                                                    this.A = fVar.a();
                                                    if (r12 != 0) {
                                                        this.f101875w = false;
                                                        this.f101876x = fVar.g();
                                                        if (audioTypeInfo != null) {
                                                            audioTypeInfo.quality = fVar.g();
                                                            if (audioTypeInfo.enableSeamlessPlay) {
                                                                audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                            } else {
                                                                audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                            }
                                                            n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                                            audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                                            va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                                            va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                                        }
                                                        this.f101870r.setStandby(false);
                                                        z0();
                                                        this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                                        va0.a.k().J(2, false);
                                                        if (audioTypeInfo != null) {
                                                            this.f101870r.setQualityChangeAutoPlay(r11);
                                                        }
                                                    }
                                                    fVar2 = this.f101877y;
                                                    if (fVar2 != null) {
                                                        fVar2.p(this.S);
                                                    }
                                                }
                                            } catch (Exception e19) {
                                                e = e19;
                                            }
                                            r11 = r110;
                                            j13 = j14;
                                            r12 = r14;
                                        } else {
                                            j15 = j11;
                                            r111 = z11;
                                            str2 = "/";
                                            currentPosition = j15;
                                            r15 = 0;
                                            status = 0;
                                            ?? sb7 = new StringBuilder();
                                            sb7.append(", seamlessPlay isPreload:");
                                            sb7.append(r15);
                                            sb7.append(",standby_status:");
                                            sb7.append(status);
                                            sb7.append(",mPreStartMs:[");
                                            sb7.append(this.C);
                                            sb7.append(",");
                                            sb7.append(this.D);
                                            sb7.append("],startMs:[");
                                            sb7.append(j15);
                                            sb7.append(",");
                                            sb7.append(j12);
                                            sb7.append("],laststartMs= ");
                                            sb7.append(currentPosition);
                                            sb7.append(",swapStream:");
                                            AudioTypeInfo audioTypeInfo5 = this.G;
                                            sb7.append(audioTypeInfo5 != null ? Boolean.valueOf(audioTypeInfo5.swapStream) : -1);
                                            sb7.append(str2);
                                            sb7.append(Boolean.valueOf(audioTypeInfo.swapStream));
                                            sb7.append(",streamPtr:");
                                            fVar3 = this.f101878z;
                                            if (fVar3 != null) {
                                                j16 = fVar3.j();
                                            } else {
                                                j16 = -1;
                                            }
                                            sb7.append(j16);
                                            sb7.append("->");
                                            sb7.append(fVar.j());
                                            String string2 = sb7.toString();
                                            if (r15 != 0) {
                                                O0();
                                            }
                                            this.f101870r.setStandby(false);
                                            if (r15 == 0) {
                                                j14 = currentPosition;
                                                r16 = 1;
                                            } else {
                                                j14 = currentPosition;
                                                r16 = 1;
                                            }
                                            n.d("KGCorePlayer", "setDataSource needLoad:" + r16 + string2);
                                            if (fVar.h() == 2) {
                                                va0.a.k().O(va0.c.K, r16 ^ 1);
                                                a2.P();
                                                String str5 = "ispreload_" + r15 + "_status_" + status;
                                                u uVar2 = u.INSTANCE;
                                                StringBuilder sb8 = new StringBuilder();
                                                sb8.append(str);
                                                sb8.append(r16 ^ 1);
                                                uVar2.e(sb8.toString(), String.valueOf(audioTypeInfo.quality), str5, String.valueOf(fVar.h()));
                                            }
                                            this.D = 0L;
                                            if (r16 != 0) {
                                                va0.a.k().y(0L);
                                                autoMixInfo = null;
                                                this.f101870r.setPreloadOnInfoListener(null);
                                                this.f101870r.setPlayFadeOutTime(0);
                                            } else {
                                                autoMixInfo = null;
                                            }
                                            playController = this.f101871s;
                                            if (playController != null) {
                                                autoMixMode = playController.getAutoMixMode();
                                            } else {
                                                autoMixMode = autoMixInfo;
                                            }
                                            if (autoMixMode != null) {
                                                z12 = false;
                                            } else {
                                                z12 = false;
                                            }
                                            if (this.f101871s != null) {
                                                n.d("KGCorePlayer", "setdatasource seamlessplayer stopStandby:" + this.f101871s);
                                                this.f101871s.stop();
                                            }
                                            this.I.unlock();
                                            r14 = r16;
                                            r110 = r111;
                                            r11 = r110;
                                            j13 = j14;
                                            r12 = r14;
                                        }
                                    } catch (Exception e21) {
                                        e = e21;
                                        j15 = j11;
                                        r111 = z11;
                                    }
                                } catch (Exception e22) {
                                    e = e22;
                                    j14 = j11;
                                    r13 = 1;
                                    r19 = 0;
                                }
                                this.A = fVar.a();
                                if (r12 != 0) {
                                    this.f101875w = false;
                                    this.f101876x = fVar.g();
                                    if (audioTypeInfo != null) {
                                        audioTypeInfo.quality = fVar.g();
                                        if (audioTypeInfo.enableSeamlessPlay) {
                                            audioTypeInfo.enableQuallitySeamlessPlay = false;
                                        } else {
                                            audioTypeInfo.enableQuallitySeamlessPlay = false;
                                        }
                                        n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                        audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                        va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                        va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                    }
                                    this.f101870r.setStandby(false);
                                    z0();
                                    this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                    va0.a.k().J(2, false);
                                    if (audioTypeInfo != null) {
                                        this.f101870r.setQualityChangeAutoPlay(r11);
                                    }
                                }
                                fVar2 = this.f101877y;
                                if (fVar2 != null) {
                                    fVar2.p(this.S);
                                }
                            }
                        } catch (Throwable th2) {
                            this.I.unlock();
                            throw th2;
                        }
                    }
                    str = "QualitySeamlessPlayer";
                } else {
                    str = "QualitySeamlessPlayer";
                }
                this.I.lock();
                try {
                    if (fVar.h() >= 1 || status3 != 5) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    PlayController playController4 = this.f101871s;
                    if (this.f101874v || playController4 == null) {
                        j15 = j11;
                        r111 = z11;
                        str2 = "/";
                        currentPosition = j15;
                        r15 = 0;
                        status = 0;
                        ?? sb9 = new StringBuilder();
                        sb9.append(", seamlessPlay isPreload:");
                        sb9.append(r15);
                        sb9.append(",standby_status:");
                        sb9.append(status);
                        sb9.append(",mPreStartMs:[");
                        sb9.append(this.C);
                        sb9.append(",");
                        sb9.append(this.D);
                        sb9.append("],startMs:[");
                        sb9.append(j15);
                        sb9.append(",");
                        sb9.append(j12);
                        sb9.append("],laststartMs= ");
                        sb9.append(currentPosition);
                        sb9.append(",swapStream:");
                        AudioTypeInfo audioTypeInfo6 = this.G;
                        sb9.append(audioTypeInfo6 != null ? Boolean.valueOf(audioTypeInfo6.swapStream) : -1);
                        sb9.append(str2);
                        sb9.append(Boolean.valueOf(audioTypeInfo.swapStream));
                        sb9.append(",streamPtr:");
                        fVar3 = this.f101878z;
                        if (fVar3 != null) {
                            j16 = fVar3.j();
                        } else {
                            j16 = -1;
                        }
                        sb9.append(j16);
                        sb9.append("->");
                        sb9.append(fVar.j());
                        String string3 = sb9.toString();
                        if (r15 != 0) {
                            O0();
                        }
                        this.f101870r.setStandby(false);
                        if (r15 == 0 && (4 == (status2 = this.f101870r.getStatus()) || status2 == 5)) {
                            this.f101870r.setAutoPlay(this.H);
                            this.f101870r.sendCoreMessage();
                            long j18 = this.F;
                            j14 = currentPosition;
                            try {
                                long j19 = this.E;
                                va0.a.k().y((j18 <= j19 || j19 <= 0) ? 1L : j18 - j19);
                                va0.a.k().J(2, true);
                                if (this.H) {
                                    this.f101870r.start();
                                }
                                r16 = 0;
                            } catch (Exception e23) {
                                e = e23;
                                r13 = 1;
                                r19 = r111;
                                a2.l0(e);
                                this.I.unlock();
                                r14 = r13;
                                r110 = r19;
                                r11 = r110;
                                j13 = j14;
                                r12 = r14;
                                this.A = fVar.a();
                                if (r12 != 0) {
                                    this.f101875w = false;
                                    this.f101876x = fVar.g();
                                    if (audioTypeInfo != null) {
                                        audioTypeInfo.quality = fVar.g();
                                        if (audioTypeInfo.enableSeamlessPlay) {
                                            audioTypeInfo.enableQuallitySeamlessPlay = false;
                                        } else {
                                            audioTypeInfo.enableQuallitySeamlessPlay = false;
                                        }
                                        n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                        audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                        va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                        va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                    }
                                    this.f101870r.setStandby(false);
                                    z0();
                                    this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                    va0.a.k().J(2, false);
                                    if (audioTypeInfo != null) {
                                        this.f101870r.setQualityChangeAutoPlay(r11);
                                    }
                                }
                                fVar2 = this.f101877y;
                                if (fVar2 != null) {
                                    fVar2.p(this.S);
                                }
                            }
                        } else {
                            j14 = currentPosition;
                            r16 = 1;
                        }
                        n.d("KGCorePlayer", "setDataSource needLoad:" + r16 + string3);
                        if (fVar.h() == 2) {
                            va0.a.k().O(va0.c.K, r16 ^ 1);
                            a2.P();
                            String str6 = "ispreload_" + r15 + "_status_" + status;
                            u uVar3 = u.INSTANCE;
                            StringBuilder sb10 = new StringBuilder();
                            sb10.append(str);
                            sb10.append(r16 ^ 1);
                            uVar3.e(sb10.toString(), String.valueOf(audioTypeInfo.quality), str6, String.valueOf(fVar.h()));
                        }
                        this.D = 0L;
                        if (r16 != 0) {
                            va0.a.k().y(0L);
                            autoMixInfo = null;
                            this.f101870r.setPreloadOnInfoListener(null);
                            this.f101870r.setPlayFadeOutTime(0);
                        } else {
                            autoMixInfo = null;
                        }
                        playController = this.f101871s;
                        if (playController != null) {
                            autoMixMode = playController.getAutoMixMode();
                        } else {
                            autoMixMode = autoMixInfo;
                        }
                        if (autoMixMode != null || autoMixMode.mode <= 0 || autoMixMode.curAdvanceCompleteMs <= 0) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (this.f101871s != null && !z12) {
                            n.d("KGCorePlayer", "setdatasource seamlessplayer stopStandby:" + this.f101871s);
                            this.f101871s.stop();
                        }
                        this.I.unlock();
                        r14 = r16;
                        r110 = r111;
                        r11 = r110;
                        j13 = j14;
                        r12 = r14;
                    } else {
                        try {
                            if (this.f101878z == null || fVar.j() == 0) {
                                j15 = j11;
                                r111 = z11;
                                str2 = "/";
                                currentPosition = j15;
                                r15 = 0;
                                status = 0;
                            } else {
                                if (this.f101870r != null) {
                                    try {
                                        AudioTypeInfo audioTypeInfo7 = this.G;
                                        if (audioTypeInfo7 != null && audioTypeInfo7.isQualitySeamlessPlay && KGPlayerCacheUtil.a().e() && fVar.h() == 2) {
                                            AudioTypeInfo audioTypeInfo8 = this.f101870r.getAudioTypeInfo();
                                            audioTypeInfo.quality = fVar.g();
                                            P0(audioTypeInfo8, audioTypeInfo, "setDataSource");
                                        }
                                    } catch (Exception e24) {
                                        e = e24;
                                        j14 = j11;
                                        r111 = z11;
                                        r13 = 1;
                                        r19 = r111;
                                        a2.l0(e);
                                        this.I.unlock();
                                        r14 = r13;
                                        r110 = r19;
                                        r11 = r110;
                                        j13 = j14;
                                        r12 = r14;
                                        this.A = fVar.a();
                                        if (r12 != 0) {
                                            this.f101875w = false;
                                            this.f101876x = fVar.g();
                                            if (audioTypeInfo != null) {
                                                audioTypeInfo.quality = fVar.g();
                                                if (audioTypeInfo.enableSeamlessPlay) {
                                                    audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                } else {
                                                    audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                }
                                                n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                                audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                                va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                                va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                            }
                                            this.f101870r.setStandby(false);
                                            z0();
                                            this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                            va0.a.k().J(2, false);
                                            if (audioTypeInfo != null) {
                                                this.f101870r.setQualityChangeAutoPlay(r11);
                                            }
                                        }
                                        fVar2 = this.f101877y;
                                        if (fVar2 != null) {
                                            fVar2.p(this.S);
                                        }
                                    }
                                }
                                status = playController4.getStatus();
                                j15 = j11;
                                try {
                                    try {
                                        if (this.C == j15) {
                                            try {
                                                str2 = "/";
                                                if (this.D == j12 && (status == 5 || 4 == status)) {
                                                    audioTypeInfo2 = this.G;
                                                    if (audioTypeInfo2 == null && audioTypeInfo.checkParaIsSample(audioTypeInfo2)) {
                                                        if (this.f101878z.j() != fVar.j()) {
                                                            AudioTypeInfo audioTypeInfo9 = this.G;
                                                            if (audioTypeInfo9 != null && audioTypeInfo9.swapStream && audioTypeInfo.swapStream && fVar.equals(this.f101878z)) {
                                                                boolean z18 = z11;
                                                                z17 = z18;
                                                                if (playController4.swapStream(fVar.j(), this.f101878z.j())) {
                                                                    z14 = z18;
                                                                }
                                                                n.d("KGCorePlayer", "setDataSource seamlessPlay fileId:" + fVar.d() + ", " + fVar.e() + " isPreload:" + z16 + ",StreamPtr:" + this.f101878z.j() + "->" + fVar.j() + " equals:" + fVar.equals(this.f101878z));
                                                                z13 = z16;
                                                                r111 = z15;
                                                            } else {
                                                                z17 = z11;
                                                            }
                                                            z16 = false;
                                                            z15 = z17;
                                                            n.d("KGCorePlayer", "setDataSource seamlessPlay fileId:" + fVar.d() + ", " + fVar.e() + " isPreload:" + z16 + ",StreamPtr:" + this.f101878z.j() + "->" + fVar.j() + " equals:" + fVar.equals(this.f101878z));
                                                            z13 = z16;
                                                            r111 = z15;
                                                        } else {
                                                            z14 = z11;
                                                        }
                                                        z16 = true;
                                                        z15 = z14;
                                                        n.d("KGCorePlayer", "setDataSource seamlessPlay fileId:" + fVar.d() + ", " + fVar.e() + " isPreload:" + z16 + ",StreamPtr:" + this.f101878z.j() + "->" + fVar.j() + " equals:" + fVar.equals(this.f101878z));
                                                        z13 = z16;
                                                        r111 = z15;
                                                    } else {
                                                        r111 = z11;
                                                        n.d("AudioTypeInfo", "isPreload false mPreAudioTypeInfo:" + this.G + ", info:" + audioTypeInfo);
                                                        z13 = false;
                                                    }
                                                    if (z13 && this.f101878z != null && fVar.f() == this.f101878z.f() && playController4.getStatus() == 5 && com.kugou.framework.service.ipc.util.a.INSTANCE.y("NotNewStartMs")) {
                                                        currentPosition = playController4.getCurrentPosition();
                                                        try {
                                                            n.d("KGCorePlayer", "setDataSource newstartMs:" + currentPosition);
                                                            r15 = z13;
                                                            r111 = r111;
                                                        } catch (Exception e25) {
                                                            e = e25;
                                                            j14 = currentPosition;
                                                            r13 = 1;
                                                            r19 = r111;
                                                            a2.l0(e);
                                                            this.I.unlock();
                                                            r14 = r13;
                                                            r110 = r19;
                                                            r11 = r110;
                                                            j13 = j14;
                                                            r12 = r14;
                                                            this.A = fVar.a();
                                                            if (r12 != 0) {
                                                                this.f101875w = false;
                                                                this.f101876x = fVar.g();
                                                                if (audioTypeInfo != null) {
                                                                    audioTypeInfo.quality = fVar.g();
                                                                    if (audioTypeInfo.enableSeamlessPlay) {
                                                                        audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                                    } else {
                                                                        audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                                    }
                                                                    n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                                                    audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                                                    va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                                                    va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                                                }
                                                                this.f101870r.setStandby(false);
                                                                z0();
                                                                this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                                                va0.a.k().J(2, false);
                                                                if (audioTypeInfo != null) {
                                                                    this.f101870r.setQualityChangeAutoPlay(r11);
                                                                }
                                                            }
                                                            fVar2 = this.f101877y;
                                                            if (fVar2 != null) {
                                                                fVar2.p(this.S);
                                                            }
                                                        }
                                                    } else {
                                                        currentPosition = j15;
                                                        r15 = z13;
                                                        r111 = r111;
                                                    }
                                                }
                                            } catch (Exception e26) {
                                                e = e26;
                                                r111 = z11;
                                                j14 = j15;
                                                r13 = 1;
                                                r19 = r111;
                                                a2.l0(e);
                                                this.I.unlock();
                                                r14 = r13;
                                                r110 = r19;
                                                r11 = r110;
                                                j13 = j14;
                                                r12 = r14;
                                                this.A = fVar.a();
                                                if (r12 != 0) {
                                                    this.f101875w = false;
                                                    this.f101876x = fVar.g();
                                                    if (audioTypeInfo != null) {
                                                        audioTypeInfo.quality = fVar.g();
                                                        if (audioTypeInfo.enableSeamlessPlay) {
                                                            audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                        } else {
                                                            audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                        }
                                                        n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                                        audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                                        va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                                        va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                                    }
                                                    this.f101870r.setStandby(false);
                                                    z0();
                                                    this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                                    va0.a.k().J(2, false);
                                                    if (audioTypeInfo != null) {
                                                        this.f101870r.setQualityChangeAutoPlay(r11);
                                                    }
                                                }
                                                fVar2 = this.f101877y;
                                                if (fVar2 != null) {
                                                    fVar2.p(this.S);
                                                }
                                            }
                                        } else {
                                            str2 = "/";
                                        }
                                        if (KGPlayerCacheUtil.a().e() && fVar.h() == 2) {
                                            audioTypeInfo2 = this.G;
                                            if (audioTypeInfo2 == null) {
                                                r111 = z11;
                                                n.d("AudioTypeInfo", "isPreload false mPreAudioTypeInfo:" + this.G + ", info:" + audioTypeInfo);
                                                z13 = false;
                                            } else {
                                                r111 = z11;
                                                n.d("AudioTypeInfo", "isPreload false mPreAudioTypeInfo:" + this.G + ", info:" + audioTypeInfo);
                                                z13 = false;
                                            }
                                        } else {
                                            r111 = z11;
                                            n.d("AudioTypeInfo", "isPreload false mPreAudioTypeInfo:" + this.G + ", info:" + audioTypeInfo);
                                            z13 = false;
                                        }
                                        if (z13) {
                                            currentPosition = j15;
                                            r15 = z13;
                                            r111 = r111;
                                        } else {
                                            currentPosition = j15;
                                            r15 = z13;
                                            r111 = r111;
                                        }
                                    } catch (Exception e27) {
                                        e = e27;
                                        r111 = z11;
                                        r111 = r111;
                                        j14 = j15;
                                        r13 = 1;
                                        r19 = r111;
                                        a2.l0(e);
                                        this.I.unlock();
                                        r14 = r13;
                                        r110 = r19;
                                        r11 = r110;
                                        j13 = j14;
                                        r12 = r14;
                                        this.A = fVar.a();
                                        if (r12 != 0) {
                                            this.f101875w = false;
                                            this.f101876x = fVar.g();
                                            if (audioTypeInfo != null) {
                                                audioTypeInfo.quality = fVar.g();
                                                if (audioTypeInfo.enableSeamlessPlay) {
                                                    audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                } else {
                                                    audioTypeInfo.enableQuallitySeamlessPlay = false;
                                                }
                                                n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                                audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                                va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                                va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                            }
                                            this.f101870r.setStandby(false);
                                            z0();
                                            this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                            va0.a.k().J(2, false);
                                            if (audioTypeInfo != null) {
                                                this.f101870r.setQualityChangeAutoPlay(r11);
                                            }
                                        }
                                        fVar2 = this.f101877y;
                                        if (fVar2 != null) {
                                            fVar2.p(this.S);
                                        }
                                    }
                                } catch (Exception e28) {
                                    e = e28;
                                    r111 = r111;
                                    j14 = j15;
                                    r13 = 1;
                                    r19 = r111;
                                    a2.l0(e);
                                    this.I.unlock();
                                    r14 = r13;
                                    r110 = r19;
                                    r11 = r110;
                                    j13 = j14;
                                    r12 = r14;
                                    this.A = fVar.a();
                                    if (r12 != 0) {
                                        this.f101875w = false;
                                        this.f101876x = fVar.g();
                                        if (audioTypeInfo != null) {
                                            audioTypeInfo.quality = fVar.g();
                                            if (audioTypeInfo.enableSeamlessPlay) {
                                                audioTypeInfo.enableQuallitySeamlessPlay = false;
                                            } else {
                                                audioTypeInfo.enableQuallitySeamlessPlay = false;
                                            }
                                            n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                                            audioTypeInfo.isNormalSeamlessPlayStandby = false;
                                            va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                                            va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                                        }
                                        this.f101870r.setStandby(false);
                                        z0();
                                        this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                                        va0.a.k().J(2, false);
                                        if (audioTypeInfo != null) {
                                            this.f101870r.setQualityChangeAutoPlay(r11);
                                        }
                                    }
                                    fVar2 = this.f101877y;
                                    if (fVar2 != null) {
                                        fVar2.p(this.S);
                                    }
                                }
                            }
                            ?? sb11 = new StringBuilder();
                            sb11.append(", seamlessPlay isPreload:");
                            sb11.append(r15);
                            sb11.append(",standby_status:");
                            sb11.append(status);
                            sb11.append(",mPreStartMs:[");
                            sb11.append(this.C);
                            sb11.append(",");
                            sb11.append(this.D);
                            sb11.append("],startMs:[");
                            sb11.append(j15);
                            sb11.append(",");
                            sb11.append(j12);
                            sb11.append("],laststartMs= ");
                            sb11.append(currentPosition);
                            sb11.append(",swapStream:");
                            AudioTypeInfo audioTypeInfo10 = this.G;
                            sb11.append(audioTypeInfo10 != null ? Boolean.valueOf(audioTypeInfo10.swapStream) : -1);
                            sb11.append(str2);
                            sb11.append(Boolean.valueOf(audioTypeInfo.swapStream));
                            sb11.append(",streamPtr:");
                            fVar3 = this.f101878z;
                            if (fVar3 != null) {
                                j16 = fVar3.j();
                            } else {
                                j16 = -1;
                            }
                            sb11.append(j16);
                            sb11.append("->");
                            sb11.append(fVar.j());
                            String string4 = sb11.toString();
                            if (r15 != 0) {
                                O0();
                            }
                            this.f101870r.setStandby(false);
                            if (r15 == 0) {
                                j14 = currentPosition;
                                r16 = 1;
                            } else {
                                j14 = currentPosition;
                                r16 = 1;
                            }
                            n.d("KGCorePlayer", "setDataSource needLoad:" + r16 + string4);
                            if (fVar.h() == 2) {
                                va0.a.k().O(va0.c.K, r16 ^ 1);
                                a2.P();
                                String str7 = "ispreload_" + r15 + "_status_" + status;
                                u uVar4 = u.INSTANCE;
                                StringBuilder sb12 = new StringBuilder();
                                sb12.append(str);
                                sb12.append(r16 ^ 1);
                                uVar4.e(sb12.toString(), String.valueOf(audioTypeInfo.quality), str7, String.valueOf(fVar.h()));
                            }
                            this.D = 0L;
                            if (r16 != 0) {
                                va0.a.k().y(0L);
                                autoMixInfo = null;
                                this.f101870r.setPreloadOnInfoListener(null);
                                this.f101870r.setPlayFadeOutTime(0);
                            } else {
                                autoMixInfo = null;
                            }
                            playController = this.f101871s;
                            if (playController != null) {
                                autoMixMode = playController.getAutoMixMode();
                            } else {
                                autoMixMode = autoMixInfo;
                            }
                            if (autoMixMode != null) {
                                z12 = false;
                            } else {
                                z12 = false;
                            }
                            if (this.f101871s != null) {
                                n.d("KGCorePlayer", "setdatasource seamlessplayer stopStandby:" + this.f101871s);
                                this.f101871s.stop();
                            }
                            this.I.unlock();
                            r14 = r16;
                            r110 = r111;
                        } catch (Exception e29) {
                            e = e29;
                            j15 = j11;
                        }
                        r11 = r110;
                        j13 = j14;
                        r12 = r14;
                    }
                } catch (Throwable th3) {
                    this.I.unlock();
                    throw th3;
                }
            }
            this.A = fVar.a();
            if (r12 != 0) {
                this.f101875w = false;
                this.f101876x = fVar.g();
                if (audioTypeInfo != null) {
                    audioTypeInfo.quality = fVar.g();
                    if (audioTypeInfo.enableSeamlessPlay || !this.f101874v || (!KGPlayerCacheUtil.a().e() && com.kugou.framework.service.ipc.util.a.INSTANCE.y("notUseQualitySeamlessSet"))) {
                        audioTypeInfo.enableQuallitySeamlessPlay = false;
                    } else {
                        audioTypeInfo.enableQuallitySeamlessPlay = KGPlayerCacheUtil.a().f();
                    }
                    n.d("KGCorePlayer", "setdatasource seamlessplayer enableSeamlessPlay:" + audioTypeInfo.enableSeamlessPlay + ",enableQuallitySeamlessPlay:" + audioTypeInfo.enableQuallitySeamlessPlay + ",mOpenNormalProloadPlayer:" + this.f101874v);
                    audioTypeInfo.isNormalSeamlessPlayStandby = false;
                    va0.a.k().O(va0.c.L, KGPlayerCacheUtil.a().e() ? 1 : 0);
                    va0.a.k().O(va0.c.M, audioTypeInfo.enableQuallitySeamlessPlay ? 1 : 0);
                }
                this.f101870r.setStandby(false);
                z0();
                this.f101870r.setDataSource(fVar.j(), audioTypeInfo, j13, j12);
                va0.a.k().J(2, false);
                if (audioTypeInfo != null && audioTypeInfo.enableQuallitySeamlessPlay) {
                    this.f101870r.setQualityChangeAutoPlay(r11);
                }
            }
            fVar2 = this.f101877y;
            if (fVar2 != null) {
                fVar2.p(this.S);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void H(String str, long j11, long j12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy3Arg(str, Long.valueOf(j11), Long.valueOf(j12), this, 591193659488823L).isSupported) {
            A0(null);
            super.F(str);
            this.f101870r.setDataSource(str, j11, j12);
        }
    }

    public void H0(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 591468537399863L).isSupported) {
            this.f101870r.setFadeIn(z11);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setFadeIn(z11);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public synchronized void I(String str, long j11, long j12, AudioTypeInfo audioTypeInfo) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy4Arg(str, Long.valueOf(j11), Long.valueOf(j12), audioTypeInfo, this, 591180774586932L).isSupported) {
            A0(null);
            super.I(str, j11, j12, audioTypeInfo);
            this.f101870r.setDataSource(str, audioTypeInfo, j11, j12);
        }
    }

    public void I0(KGVisualizer.OnDataCaptureListener onDataCaptureListener, boolean z11, boolean z12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy3Arg(onDataCaptureListener, Boolean.valueOf(z11), Boolean.valueOf(z12), this, 591571616616503L).isSupported) {
            if (a2.f106038e) {
                a2.i("KGCorePlayer", "setDataCaptureListener listener:" + onDataCaptureListener + " openWave:" + z11 + " openFft:" + z12 + " mPlayer:" + this.f101870r);
            }
            this.J = onDataCaptureListener;
            this.K = z11;
            this.L = z12;
            PlayController playController = this.f101870r;
            if (playController != null) {
                playController.setKGVisualizerListener(onDataCaptureListener, z11, z12);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void J(String str, AudioTypeInfo audioTypeInfo) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, audioTypeInfo, this, 591176479619635L).isSupported) {
            A0(null);
            super.J(str, audioTypeInfo);
            this.f101870r.setDataSource(str, audioTypeInfo);
        }
    }

    public void J0(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 591472832367664L).isSupported) {
            this.f101870r.setMVSourceFrom(i11);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void K(Object obj) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(obj, this, 591322508509749L).isSupported) {
            this.f101870r.setDisplay(obj);
        }
    }

    public void K0(PlayController.OnFirstFrameRenderListener onFirstFrameRenderListener) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(onFirstFrameRenderListener, this, 591391227987509L).isSupported) {
            this.U = onFirstFrameRenderListener;
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void L(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 591343983346738L).isSupported) {
            PlayController playController = this.f101870r;
            if (playController != null) {
                playController.setHardwareDecodeMode(z11);
            }
            PlayController playController2 = this.f101871s;
            if (playController2 != null) {
                playController2.setHardwareDecodeMode(z11);
            }
        }
    }

    public byte[] L0(byte[] bArr, byte[] bArr2) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(bArr, bArr2, this, 591545846812721L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (byte[]) swordProxyResultProxy2Arg.result;
            }
        }
        PlayController playController = this.f101871s;
        if (playController != null) {
            playController.setParam(bArr, bArr2);
        }
        PlayController playController2 = this.f101870r;
        if (playController2 != null) {
            return playController2.setParam(bArr, bArr2);
        }
        return null;
    }

    public void M0(int i11, int i12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), Integer.valueOf(i12), this, 591507192106544L).isSupported) {
            PlayController playController = this.f101870r;
            if (playController != null && i11 > 0 && i12 > 0) {
                playController.setPlaySpeed(i11, i12);
            }
            PlayController playController2 = this.f101871s;
            if (playController2 == null || i11 <= 0 || i12 <= 0) {
                return;
            }
            playController2.setPlaySpeed(i11, i12);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void N(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 591142119880755L).isSupported) {
            PlayController playController = this.f101870r;
            if (playController != null) {
                playController.setLoop(-1);
            }
            PlayController playController2 = this.f101871s;
            if (playController2 != null) {
                playController2.setLoop(-1);
            }
        }
    }

    public boolean N0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 591064810468401L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        PlayController playController = this.f101870r;
        AudioTypeInfo audioTypeInfo = playController != null ? playController.getAudioTypeInfo() : null;
        int type = audioTypeInfo != null ? audioTypeInfo.quality : SongQuality.QUALITY_NONE.getType();
        boolean z11 = audioTypeInfo != null ? audioTypeInfo.enableQuallitySeamlessPlay : false;
        if (a2.f106038e) {
            n.d("KGCorePlayer", "supportQualitySeamlessPlay playerQualityType: " + type + ",mFirstQualityType:" + this.f101876x + ",newQuality: " + i11 + ", enableQuallitySeamlessPlay: " + z11 + ", playAudioTypeInfo: " + audioTypeInfo);
        }
        if (audioTypeInfo != null && !z11) {
            return false;
        }
        if (type == i11) {
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay 1 return true  playerQualityType: " + type + ", newQuality: " + i11);
            }
            return true;
        }
        SongQuality songQuality = SongQuality.QUALITY_DOLBY;
        if (type == songQuality.getType() || i11 == songQuality.getType()) {
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay 2 return false playerQualityType: " + type + ", newQuality: " + i11);
            }
            return false;
        }
        SongQuality songQuality2 = SongQuality.QUALITY_VIPER_HIFI;
        if (type == songQuality2.getType() || i11 == songQuality2.getType()) {
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay VIPER_HIFI return false playerQualityType: " + type + ", newQuality: " + i11);
            }
            return false;
        }
        SongQuality songQuality3 = SongQuality.QUALITY_VIPER_CLEAR;
        if (type == songQuality3.getType() || i11 == songQuality3.getType()) {
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay QUALITY_VIPER_CLEAR return false playerQualityType: " + type + ", newQuality: " + i11);
            }
            return false;
        }
        SongQuality songQuality4 = SongQuality.QUALITY_MULTITRACK;
        if (type == songQuality4.getType() || i11 == songQuality4.getType()) {
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay 3 return false  playerQualityType: " + type + ", newQuality: " + i11);
            }
            return false;
        }
        com.kugou.framework.service.ipc.util.a aVar = com.kugou.framework.service.ipc.util.a.INSTANCE;
        if (aVar.y("viperQualitySeamless") && type == SongQuality.QUALITY_VIPER.getType()) {
            boolean z12 = i11 == SongQuality.QUALITY_STANDARD.getType() || i11 == SongQuality.QUALITY_HIGHEST.getType() || i11 == SongQuality.QUALITY_SUPER.getType() || i11 == songQuality3.getType();
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay viper 4 return " + z12 + " playerQualityType: " + type + ", newQuality: " + i11);
            }
            return z12;
        }
        SongQuality songQuality5 = SongQuality.QUALITY_VIPER;
        if (i11 == songQuality5.getType() && type != songQuality5.getType()) {
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay viper 4-1 return false playerQualityType: " + type + ", newQuality: " + i11);
            }
            return false;
        }
        if (aVar.y("masterQualitySeamless") && type == SongQuality.QUALITY_VIPER_MASTERTAPE.getType()) {
            if ((i11 == SongQuality.QUALITY_HIFI_SUPER.getType() || i11 == SongQuality.QUALITY_HIFI_HIGH.getType()) && audioTypeInfo != null && audioTypeInfo.getPlayFormat() == 1) {
                if (a2.f106038e) {
                    n.d("KGCorePlayer", "supportQualitySeamlessPlay 5 return true playerQualityType: " + type + ", newQuality: " + i11 + ", sampleformat: " + audioTypeInfo.getPlayFormat());
                }
                return true;
            }
            if (i11 == SongQuality.QUALITY_STANDARD.getType() || i11 == SongQuality.QUALITY_HIGHEST.getType() || i11 == SongQuality.QUALITY_SUPER.getType() || i11 == songQuality3.getType()) {
                if (a2.f106038e) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("supportQualitySeamlessPlay 5-1 return true playerQualityType: ");
                    sb2.append(type);
                    sb2.append(", newQuality: ");
                    sb2.append(i11);
                    sb2.append(", sampleformat: ");
                    sb2.append(audioTypeInfo != null ? audioTypeInfo.getPlayFormat() : -1);
                    n.d("KGCorePlayer", sb2.toString());
                }
                return true;
            }
            if (a2.f106038e) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("supportQualitySeamlessPlay 5-2 return false playerQualityType: ");
                sb3.append(type);
                sb3.append(", newQuality: ");
                sb3.append(i11);
                sb3.append(", sampleformat: ");
                sb3.append(audioTypeInfo != null ? audioTypeInfo.getPlayFormat() : -1);
                n.d("KGCorePlayer", sb3.toString());
            }
            return false;
        }
        if (!aVar.y("hiresQualitySeamless") || (type != SongQuality.QUALITY_HIFI_SUPER.getType() && type != SongQuality.QUALITY_HIFI_HIGH.getType())) {
            SongQuality songQuality6 = SongQuality.QUALITY_STANDARD;
            if ((type == songQuality6.getType() || type == SongQuality.QUALITY_HIGHEST.getType() || type == SongQuality.QUALITY_SUPER.getType() || type == songQuality3.getType() || type == songQuality5.getType() || type == SongQuality.QUALITY_HIFI_HIGH.getType()) && (i11 == songQuality6.getType() || i11 == SongQuality.QUALITY_HIGHEST.getType() || i11 == SongQuality.QUALITY_SUPER.getType() || i11 == songQuality3.getType())) {
                if (a2.f106038e) {
                    n.d("KGCorePlayer", "supportQualitySeamlessPlay 6 return true playerQualityType: " + type + ", newQuality: " + i11);
                }
                return true;
            }
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay end return false playerQualityType: " + type + ", newQuality: " + i11);
            }
            return false;
        }
        if (i11 == SongQuality.QUALITY_VIPER_MASTERTAPE.getType() && audioTypeInfo != null && audioTypeInfo.getVnsSampleRate() > 48000) {
            if (a2.f106038e) {
                n.d("KGCorePlayer", "supportQualitySeamlessPlay 6 hires return true playerQualityType: " + type + ", newQuality: " + i11 + ", sampleformat: " + audioTypeInfo.getPlayFormat());
            }
            return true;
        }
        if (i11 == SongQuality.QUALITY_STANDARD.getType() || i11 == SongQuality.QUALITY_HIGHEST.getType() || i11 == SongQuality.QUALITY_SUPER.getType() || i11 == songQuality3.getType()) {
            if (a2.f106038e) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("supportQualitySeamlessPlay 6-1 hires return true playerQualityType: ");
                sb4.append(type);
                sb4.append(", newQuality: ");
                sb4.append(i11);
                sb4.append(", sampleformat: ");
                sb4.append(audioTypeInfo != null ? audioTypeInfo.getPlayFormat() : -1);
                n.d("KGCorePlayer", sb4.toString());
            }
            return true;
        }
        if (a2.f106038e) {
            StringBuilder sb5 = new StringBuilder();
            sb5.append("supportQualitySeamlessPlay 6-2 hires return false playerQualityType: ");
            sb5.append(type);
            sb5.append(", newQuality: ");
            sb5.append(i11);
            sb5.append(", VnsSampleRate: ");
            sb5.append(audioTypeInfo == null ? -2 : audioTypeInfo.getVnsSampleRate());
            n.d("KGCorePlayer", sb5.toString());
        }
        return false;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void O(IMVPlayView iMVPlayView) {
        PlayController playController;
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(iMVPlayView, this, 591331098444343L).isSupported) && (playController = this.f101870r) != null) {
            playController.setMVPlayView(iMVPlayView);
        }
    }

    public synchronized void O0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591627451192372L).isSupported) {
            if (this.f101874v && this.f101870r != null && this.f101871s != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("switchPlayer: seamlessplay, player:");
                sb2.append(this.f101870r.hashCode());
                sb2.append(" -> ");
                sb2.append(this.f101871s.hashCode());
                sb2.append(",prePlayStreamptr:");
                com.kugou.common.player.kgplayer.f fVar = this.f101878z;
                sb2.append(fVar != null ? fVar.j() : 0L);
                sb2.append(",prePath:");
                sb2.append(this.B);
                n.d("KGCorePlayer", sb2.toString());
                long currentPosition = this.f101870r.getCurrentPosition();
                long currentPosition2 = this.f101871s.getCurrentPosition();
                n.d("KGCorePlayer", "switchPlayer: seamlessplay, player:" + this.f101870r.hashCode() + " -> " + this.f101871s.hashCode() + ",play_status:" + this.f101870r.getStatus() + ",standby_status:" + this.f101871s.getStatus() + ",play_pts:" + currentPosition + ",standby_pts:" + currentPosition2 + ",diff_pts:" + (currentPosition - currentPosition2));
                PlayController playController = this.f101870r;
                PlayController playController2 = this.f101871s;
                this.f101870r = playController2;
                playController2.setStandby(false);
                this.f101870r.setVolumeNew(this.f101851i);
                this.f101871s = playController;
                playController.setStandby(true);
                com.kugou.common.player.kgplayer.f fVar2 = this.f101878z;
                this.f101875w = fVar2 != null;
                this.f101876x = fVar2 != null ? fVar2.g() : -1;
                this.f101878z = null;
                this.B = null;
                this.G = null;
                t0(true);
                u0();
                PlayController playController3 = this.f101871s;
                if (playController3 != null) {
                    playController3.setPreloadOnInfoListener(this.R);
                }
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void P(String str, int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, Integer.valueOf(i11), this, 591352573281332L).isSupported) {
            this.f101870r.setMvFileIdAndBufferThreshold(str, i11);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void Y(String str, int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, Integer.valueOf(i11), this, 591408407857201L).isSupported) {
            this.f101870r.setProxyServer(str, i11);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setProxyServer(str, i11);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void Z(SurfaceHolder surfaceHolder) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(surfaceHolder, this, 591326803477046L).isSupported) {
            this.f101870r.setSurface(surfaceHolder);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int a(AudioInfo audioInfo) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(audioInfo, this, 591442767596081L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        return this.f101870r.getAudioInfo(audioInfo);
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void a0(boolean z11) {
        PlayController playController;
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 591335393412144L).isSupported) && (playController = this.f101870r) != null) {
            playController.setSurfaceInvalid(z11);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer, com.kugou.common.player.kgplayer.IKGPlayerEffect
    public boolean addEffect(@IntRange(from = 0) int i11, AudioEffect audioEffect, int i12) {
        PlayController playController;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(Integer.valueOf(i11), audioEffect, Integer.valueOf(i12), this, 591378343085618L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy3Arg.result).booleanValue();
            }
        }
        PlayController[] playControllerArr = this.f101872t;
        if (playControllerArr != null && i11 >= 0 && playControllerArr.length > i11 && (playController = playControllerArr[i11]) != null) {
            return playController.addEffectWithIndex(audioEffect, i12);
        }
        PlayController playController2 = this.f101870r;
        if (playController2 != null) {
            return playController2.addEffectWithIndex(audioEffect, i12);
        }
        return false;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int b() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591374048118321L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f101846d;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void b0(Map<String, String> map) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(map, this, 591399817922103L).isSupported) {
            this.f101870r.setUnicomProxy(map);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setUnicomProxy(map);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void c0(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 591348278314035L).isSupported) {
            PlayController playController = this.f101870r;
            if (playController != null) {
                playController.setVideoSourceType(z11);
            }
            PlayController playController2 = this.f101871s;
            if (playController2 != null) {
                playController2.setVideoSourceType(z11);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int d() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591099170207281L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return (int) this.f101870r.getCurrentPosition();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void d0(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 591288148770869L).isSupported) {
            this.f101870r.setVoiceMoveStep(i11);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setVoiceMoveStep(i11);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void e0(float f11, String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Float.valueOf(f11), str, this, 591270968901681L).isSupported) {
            if (com.kugou.framework.service.ipc.util.a.INSTANCE.y("setVolume_log")) {
                n.d("KGCorePlayer", "setVolume volume:" + f11 + ", from:" + str);
            }
            double d11 = f11;
            if (d11 < 0.001d || d11 > 0.999d) {
                n.d("KGCorePlayer", "setVolume:" + f11 + "main hash:" + this.f101870r.hashCode());
            }
            this.f101870r.setVolumeNew(f11);
            this.f101851i = f11;
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int f() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591129234978864L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f101870r.getStatus();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void f0(int i11, int i12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), Integer.valueOf(i12), this, 591283853803572L).isSupported) {
            a2.D("KGCorePlayer", "setVolume volumeLevel:" + i11 + " trackIndex:" + i12);
            this.f101870r.setVolume(i11, i12);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setVolume(i11, i12);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int g() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591103465174578L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f101870r.getRtmpAccompanyPts();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void g0(Context context, int i11) {
        if (SwordSwitches.switches6 != null) {
            boolean z11 = SwordProxy.proxy2Arg(context, Integer.valueOf(i11), this, 591361163215926L).isSupported;
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer, com.kugou.common.player.kgplayer.IKGPlayerEffect
    public int getActivePlayerIndex() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591159299749943L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        if (this.f101872t != null) {
            int i11 = 0;
            while (true) {
                PlayController[] playControllerArr = this.f101872t;
                if (i11 >= playControllerArr.length) {
                    break;
                }
                if (playControllerArr[i11] == this.f101870r) {
                    return i11;
                }
                i11++;
            }
        }
        return 0;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer, com.kugou.common.player.kgplayer.IKGPlayerEffect
    public int getPlayerCount() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591167889685041L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        PlayController[] playControllerArr = this.f101872t;
        if (playControllerArr != null) {
            return playControllerArr.length;
        }
        return 1;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int h() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591434177660983L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f101870r.getStreamErrorCode();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void h0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591047630598709L).isSupported) {
            this.f101870r.start();
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int i() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591438472628784L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f101870r.getStreamStatus();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void i0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591090580272183L).isSupported) {
            super.i0();
            this.f101870r.stop();
            this.f101873u = false;
            this.f101848f = false;
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int j() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591305328640561L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f101870r.GetVideoHeight();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public int k() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591309623607858L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.f101870r.GetVideoWidth();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public boolean m() {
        if (SwordSwitches.switches6 == null) {
            return true;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591365458183223L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return true;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public boolean n() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591369753151024L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (!this.f101873u) {
            return super.n();
        }
        com.kugou.common.player.kgplayer.f fVar = this.f101877y;
        return fVar == null || !fVar.l();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public boolean o() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591133529946161L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.f101870r.getStatus() == 5;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void q() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591086285304886L).isSupported) {
            super.q();
            this.f101870r.pause();
            if (!this.f101874v || this.f101871s == null) {
                return;
            }
            this.I.lock();
            try {
                try {
                    this.f101871s.pause();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } finally {
                this.I.unlock();
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void r(com.kugou.common.player.kgplayer.f fVar, long j11, long j12, AudioTypeInfo audioTypeInfo) {
        int i11;
        int i12;
        boolean z11;
        KGPlayer.OnInfoListener onInfoListener;
        int i13;
        PlayController playController;
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy4Arg(fVar, Long.valueOf(j11), Long.valueOf(j12), audioTypeInfo, this, 591636041126966L).isSupported) {
            if (this.f101874v && this.f101871s != null && audioTypeInfo != null) {
                if (fVar == null || fVar.j() == 0 || !((i13 = audioTypeInfo.audioType) == 0 || i13 == 17)) {
                    if (a2.P() || a2.O()) {
                        n.d("KGCorePlayer", "preDataSource: seamlessplay,stream (" + fVar + ") or ptr or info(" + audioTypeInfo + ")is null audioType(" + audioTypeInfo.audioType + ") not support preload");
                    }
                    this.f101878z = null;
                    this.B = null;
                    this.G = null;
                    this.f101875w = false;
                    if (this.f101871s != null) {
                        n.d("KGCorePlayer", "preDataSource stopStandby:" + this.f101871s);
                        this.f101871s.stop();
                    }
                    KGPlayer.OnInfoListener onInfoListener2 = this.f101855m;
                    if (onInfoListener2 != null) {
                        onInfoListener2.d(this, 101, 7);
                        return;
                    }
                    return;
                }
                this.I.lock();
                try {
                    try {
                        this.f101878z = fVar;
                        this.C = j11;
                        this.D = j12;
                        if (audioTypeInfo.enableSeamlessPlay || (!KGPlayerCacheUtil.a().e() && com.kugou.framework.service.ipc.util.a.INSTANCE.y("notUseQualitySeamlessSet"))) {
                            audioTypeInfo.enableQuallitySeamlessPlay = false;
                        } else {
                            audioTypeInfo.enableQuallitySeamlessPlay = KGPlayerCacheUtil.a().f();
                        }
                        audioTypeInfo.isNormalSeamlessPlayStandby = true;
                        if (audioTypeInfo.isQualitySeamlessPlay && (playController = this.f101870r) != null) {
                            AudioTypeInfo audioTypeInfo2 = playController.getAudioTypeInfo();
                            audioTypeInfo.quality = fVar.g();
                            if (audioTypeInfo2 != null) {
                                P0(audioTypeInfo2, audioTypeInfo, "preDataSource");
                            }
                        }
                        audioTypeInfo.swapStream = true;
                        this.E = 0L;
                        this.F = 0L;
                        com.kugou.common.player.kgplayer.f fVar2 = this.f101878z;
                        if (fVar2 != null) {
                            fVar2.p(null);
                        }
                        n.d("KGCorePlayer", "preDataSource: enableNormalSeamlessPlay:" + audioTypeInfo.enableNormalSeamlessPlay + ",isQuallitySeamlessPlay:" + audioTypeInfo.isQualitySeamlessPlay + ",enableNormalPreload:" + audioTypeInfo.enableNormalPreload + ",stream:" + fVar.j() + "quality:" + fVar.g() + ",startMs:[" + j11 + "," + j12 + "],swapStream:" + audioTypeInfo.swapStream);
                        if (audioTypeInfo.enableNormalPreload) {
                            this.E = SystemClock.elapsedRealtime();
                            this.f101871s.setKGVisualizerListener(null, false, false);
                            this.f101871s.setPreloadOnInfoListener(this.R);
                            this.f101871s.setStandby(true);
                            audioTypeInfo.quality = fVar.g();
                            this.G = audioTypeInfo;
                            if (com.kugou.framework.service.ipc.util.a.INSTANCE.y("noSetfirstCachBuffer") && !audioTypeInfo.enableHDcacheBufferSet && (audioTypeInfo.quality == SongQuality.QUALITY_HIGHEST.getType() || audioTypeInfo.quality == SongQuality.QUALITY_VIPER_MASTERTAPE.getType())) {
                                audioTypeInfo.enableHDcacheBufferSet = true;
                                audioTypeInfo.firstCacheSize = 3000;
                                audioTypeInfo.secondCacheSize = 8000;
                                audioTypeInfo.totalCacheSize = 8000;
                            }
                            try {
                                this.f101871s.setDataSource(fVar.j(), audioTypeInfo, j11, j12);
                                this.f101871s.setAutoPlay(false);
                                this.f101871s.setSecondBufferOptimize(false);
                                this.f101871s.prepareAsync();
                                z11 = true;
                            } catch (Exception e11) {
                                e = e11;
                                a2.l0(e);
                                this.I.unlock();
                                i11 = 7;
                                i12 = 101;
                                z11 = false;
                            }
                        } else {
                            z11 = false;
                        }
                        this.I.unlock();
                        i11 = 7;
                        i12 = 101;
                    } catch (Throwable th2) {
                        this.I.unlock();
                        throw th2;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
                if (!z11 || (onInfoListener = this.f101855m) == null) {
                }
                onInfoListener.d(this, i12, i11);
                return;
            }
            i11 = 7;
            i12 = 101;
            z11 = false;
            if (z11) {
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void s() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591026155762224L).isSupported) {
            n.d("KGCorePlayer", "prepare: mOpenNormalProloadPlayer, player:" + this.f101870r.hashCode() + ",mOpenNormalProloadPlayer:" + this.f101874v + ",mIgnorePrepare:" + this.f101875w);
            if (this.f101874v && this.f101875w) {
                va0.a.k().J(1, this.f101870r.isOpenSecondBuffer());
                return;
            }
            super.s();
            this.f101870r.prepareAsync();
            va0.a.k().J(1, this.f101870r.isOpenSecondBuffer());
        }
    }

    public void s0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591416997791795L).isSupported) {
            t0(false);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void setUnicomProxy(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 591404112889904L).isSupported) {
            this.f101870r.setUnicomProxy(str);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setUnicomProxy(str);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void setVolume(float f11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Float.valueOf(f11), this, 591266673934384L).isSupported) {
            e0(f11, "unknown");
        }
    }

    @Override // com.kugou.common.player.kgplayer.IKGPlayerEffect
    public void setVolumeBalance(float f11, float f12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Float.valueOf(f11), Float.valueOf(f12), this, 591275263868978L).isSupported) {
            if (a2.f106038e) {
                a2.D("KGCorePlayer", "setVolumeBalance leftRate:" + f11 + " rightRate:" + f12);
            }
            this.f101870r.setVolumeBalance(f11, f12);
            PlayController playController = this.f101871s;
            if (playController != null) {
                playController.setVolumeBalance(f11, f12);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void t() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591030450729521L).isSupported) {
            n.d("KGCorePlayer", "prepareAsync: mOpenNormalProloadPlayer, player:" + this.f101870r.hashCode() + ",mOpenNormalProloadPlayer:" + this.f101874v + ",mIgnorePrepare:" + this.f101875w);
            if (this.f101874v && this.f101875w) {
                va0.a.k().J(1, this.f101870r.isOpenSecondBuffer());
                return;
            }
            super.t();
            this.f101870r.prepareAsync();
            va0.a.k().J(1, this.f101870r.isOpenSecondBuffer());
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void u() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591120645043766L).isSupported) {
            this.f101870r.release();
            s0();
        }
    }

    public void u0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591425587726389L).isSupported) {
            v0(this.f101870r);
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void v() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591124940011063L).isSupported) {
            this.f101870r.releaseAsync();
            s0();
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void w() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591313918575155L).isSupported) {
            this.f101870r.render();
        }
    }

    public PlayController w0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591485717269555L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (PlayController) swordProxyResultProxy0Arg.result;
            }
        }
        return this.f101870r;
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void x() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591017565827126L).isSupported) {
            super.x();
            this.f101870r.stop();
            this.f101873u = false;
            com.kugou.common.player.kgplayer.f fVar = this.f101877y;
            if (fVar != null) {
                fVar.p(null);
                this.f101877y = null;
            }
        }
    }

    public int[] x0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591511487073841L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (int[]) swordProxyResultProxy0Arg.result;
            }
        }
        PlayController playController = this.f101870r;
        return playController != null ? playController.getPlaySpeed() : new int[]{1, 1};
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void y(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 591094875239984L).isSupported) {
            int i12 = this.f101847e;
            if (i12 - 1000 < i11) {
                i11 = i12 - 1000;
            }
            if (i11 < 0) {
                i11 = 0;
            }
            this.f101870r.seekTo(i11);
        }
    }

    public float y0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 591481422302258L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Float) swordProxyResultProxy0Arg.result).floatValue();
            }
        }
        return this.f101870r.getViper3DAngle();
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer
    public void z(int i11, int i12, int i13, int i14) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy4Arg(Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf(i14), this, 591318213542452L).isSupported) {
            this.f101870r.setArea(i11, i12, i13, i14);
        }
    }

    public void z0() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 591631746159669L).isSupported) {
            this.f101878z = null;
            this.B = null;
            this.G = null;
            this.f101875w = false;
            PlayController playController = this.f101871s;
            if (playController != null) {
                PlayController.AutoMixInfo autoMixMode = playController.getAutoMixMode();
                if (autoMixMode != null && autoMixMode.mode > 0 && autoMixMode.curAdvanceCompleteMs > 0) {
                    n.d("KGCorePlayer", "resetPreDatasoure ignore stopStandby:" + this.f101871s);
                    return;
                }
                n.d("KGCorePlayer", "resetPreDatasoure stopStandby:" + this.f101871s);
                this.f101871s.stop();
            }
        }
    }

    class e implements PlayController.OnInfoListener {
        e() {
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnInfoListener
        public void onInfo(PlayController playController, int i11, int i12) {
            b bVar;
            KGPlayer.OnInfoListener onInfoListener;
            if ((SwordSwitches.switches6 == null || !SwordProxy.proxy3Arg(playController, Integer.valueOf(i11), Integer.valueOf(i12), this, 590927371512881L).isSupported) && (onInfoListener = (bVar = b.this).f101855m) != null) {
                onInfoListener.d(bVar, i11, i12);
            }
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnInfoListener
        public void onInfo(PlayController playController, int i11, int i12, String str) {
            b bVar;
            KGPlayer.OnInfoListener onInfoListener;
            if ((SwordSwitches.switches6 == null || !SwordProxy.proxy4Arg(playController, Integer.valueOf(i11), Integer.valueOf(i12), str, this, 590931666480178L).isSupported) && (onInfoListener = (bVar = b.this).f101855m) != null) {
                onInfoListener.b(bVar, i11, i12, str);
            }
        }

        @Override // com.kugou.common.player.kugouplayer.PlayController.OnInfoListener
        public void onInfo(PlayController playController, int i11, int i12, byte[] bArr) {
            b bVar;
            KGPlayer.OnInfoListener onInfoListener;
            if ((SwordSwitches.switches6 == null || !SwordProxy.proxy4Arg(playController, Integer.valueOf(i11), Integer.valueOf(i12), bArr, this, 590935961447475L).isSupported) && (onInfoListener = (bVar = b.this).f101855m) != null) {
                onInfoListener.g(bVar, i11, i12, bArr);
            }
        }
    }

    @Override // com.kugou.common.player.kgplayer.KGPlayer, com.kugou.common.player.kgplayer.IKGPlayerEffect
    public boolean addEffect(@IntRange(from = 0) int i11, AudioEffect audioEffect) {
        PlayController playController;
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), audioEffect, this, 591382638052915L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        PlayController[] playControllerArr = this.f101872t;
        if (playControllerArr != null && i11 >= 0 && playControllerArr.length > i11 && (playController = playControllerArr[i11]) != null) {
            return playController.addEffect(audioEffect);
        }
        PlayController playController2 = this.f101870r;
        if (playController2 != null) {
            return playController2.addEffect(audioEffect);
        }
        return false;
    }
}
