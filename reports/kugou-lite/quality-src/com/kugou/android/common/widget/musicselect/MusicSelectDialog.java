package com.kugou.android.common.widget.musicselect;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.kugou.android.ads.AdUserStateChangeListener;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.app.dialog.playlist.PlayListFunctionItem;
import com.kugou.android.app.flexowebview.KGFelxoWebActivity;
import com.kugou.android.app.flexowebview.KugouWebUtils;
import com.kugou.android.app.home.common.dialog.NeedCTVipDialog;
import com.kugou.android.app.k0;
import com.kugou.android.app.player.widget.AdcloseDialog;
import com.kugou.android.common.entity.KGSong;
import com.kugou.android.common.entity.LocalMusic;
import com.kugou.android.common.entity.Playlist;
import com.kugou.android.common.entity.z;
import com.kugou.android.download.dialog.MusicSelectActivity;
import com.kugou.android.download.stat.DownloadTraceModel;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.base.AbsFrameworkActivity;
import com.kugou.common.config.n;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.permission.Action;
import com.kugou.common.permission.GrantAction;
import com.kugou.common.permission.KGCommonRational;
import com.kugou.common.permission.KGPermission;
import com.kugou.common.permission.PermissionCode;
import com.kugou.common.permission.PermissionHandler;
import com.kugou.common.setting.CommonSettingPrefs;
import com.kugou.common.setting.DefaultPrefs;
import com.kugou.common.skinpro.event.SkinChangedEvent;
import com.kugou.common.statistics.easytrace.task.p;
import com.kugou.common.statistics.tool.m;
import com.kugou.common.utils.FileUtil;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.f4;
import com.kugou.common.utils.i4;
import com.kugou.common.utils.j2;
import com.kugou.common.utils.o4;
import com.kugou.common.utils.q4;
import com.kugou.common.utils.r4;
import com.kugou.common.widget.KGBottomDialog;
import com.kugou.framework.database.LocalMusicDao;
import com.kugou.framework.musicfees.a0;
import com.kugou.framework.musicfees.entity.MusicTransParamEnenty;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.musicfees.feefront.FeeFrontInterceptDialogUtils;
import com.kugou.framework.musicfees.ui.delegatetask.delegate.callback.ILoadTaskAction;
import com.kugou.framework.musicfees.ui.delegatetask.delegate.callback.IShopAction;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.qq.e.tg.playable.TADPlayableActionName;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import de.greenrobot.event.EventBus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nl.l;
import ob0.o0;

/* JADX INFO: loaded from: classes8.dex */
public class MusicSelectDialog extends KGBottomDialog implements AdapterView.OnItemClickListener, View.OnClickListener {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private static final String f65747x0 = "com.kugou.android.common.widget.musicselect.MusicSelectDialog";
    private boolean A;
    protected ArrayList<com.kugou.android.common.widget.musicselect.c> B;
    protected ArrayList<KGSong> C;
    private int D;
    protected ILoadTaskAction E;
    private final ILoadTaskAction F;
    private com.kugou.android.ads.entity.a G;
    private final AbsFrameworkActivity H;
    private boolean I;
    pb0.b J;
    private int K;
    protected boolean L;
    protected boolean M;
    protected int N;
    protected int O;
    protected long P;
    protected long Q;
    protected long R;
    protected long S;
    protected long T;
    protected long U;
    protected long V;
    private SongQuality W;
    protected int X;
    private Bundle Y;
    private final int Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    protected IShopAction f65748a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f65749b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private long f65750c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    int f65751d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f65752e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f65753f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    protected boolean f65754g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    protected boolean f65755h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    protected boolean f65756i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    protected volatile ArrayList<Playlist> f65757j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private ListView f65758k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    protected volatile ArrayList<PlayListFunctionItem> f65759k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private View f65760l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private final View.OnClickListener f65761l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f65762m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private j f65763m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private View f65764n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private OnMusicReadyDownloadListener f65765n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final com.kugou.android.common.widget.musicselect.b f65766o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    boolean f65767o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f65768p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    int f65769p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f65770q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    int f65771q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f65772r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    boolean f65773r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f65774s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    boolean f65775s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f65776t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final View.OnClickListener f65777t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected String[] f65778u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private List<com.kugou.common.musicfees.framework.a<?>> f65779u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected int[] f65780v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    boolean f65781v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected int[] f65782w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private final com.kugou.framework.musicfees.f f65783w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f65784x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f65785y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private boolean f65786z;

    public interface DownloadTipCallback {
    }

    public interface OnMusicReadyDownloadListener {
        void a(SongQuality songQuality, boolean z11, int i11);
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (a2.f106038e) {
                a2.i("david", "mMusicAdapter.isDVipLimit3 :" + MusicSelectDialog.this.f65766o.f65791c);
            }
            m.g(new p(12821342, TADPlayableActionName.EXPOSURE).i("" + MusicSelectDialog.this.g0()).n(MusicSelectDialog.this.f65771q0 <= 0 ? "1" : "2").o(MusicSelectDialog.this.f65766o.f65791c ? "1" : "0"));
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("com.kugou.android.action_unicom_go_to_buy");
            intent.putExtra("unicom_source_key", 3);
            uv.b.sendBroadcast(intent);
            MusicSelectDialog.this.dismissToBottom();
            com.kugou.common.statistics.h.a(new com.kugou.common.business.unicom.d(KGCommonApplication.getContext(), 23));
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(KGCommonApplication.getContext(), mb0.b.f160764hv));
            MusicSelectDialog musicSelectDialog = MusicSelectDialog.this;
            if (musicSelectDialog.E != null) {
                musicSelectDialog.dismissToBottom();
                MusicSelectDialog.this.E.a();
            }
        }
    }

    class c implements AdcloseDialog.AdcloseDialogListener {

        class a implements AdUserStateChangeListener.OpenVipAction {
            a() {
            }

            @Override // com.kugou.android.ads.AdUserStateChangeListener.OpenVipAction
            public void a() {
                if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458281601102381L).isSupported) {
                    CommonSettingPrefs.Q0().H6(com.kugou.android.ads.e.a());
                }
            }
        }

        c() {
        }

        @Override // com.kugou.android.app.player.widget.AdcloseDialog.AdcloseDialogListener
        public void a(AdcloseDialog adcloseDialog) {
            if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(adcloseDialog, this, 458221471559215L).isSupported) {
                adcloseDialog.dismiss();
                CommonSettingPrefs.Q0().H6(com.kugou.android.ads.e.a());
            }
        }

        @Override // com.kugou.android.app.player.widget.AdcloseDialog.AdcloseDialogListener
        public void b(AdcloseDialog adcloseDialog) {
            if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(adcloseDialog, this, 458225766527016L).isSupported) {
                adcloseDialog.dismiss();
                MusicSelectDialog.this.dismiss();
                MusicSelectDialog musicSelectDialog = MusicSelectDialog.this;
                if (musicSelectDialog.f65748a0 != null) {
                    musicSelectDialog.E.a();
                }
                k0.G(MusicSelectDialog.this.getContext(), -1, null, 2020);
                new AdUserStateChangeListener().b(new a());
            }
        }
    }

    class d implements GrantAction<List<String>> {
        final /* synthetic */ Runnable val$downAction;

        d(Runnable runnable) {
            this.val$downAction = runnable;
        }

        @Override // com.kugou.common.permission.GrantAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onTokenAction(String str, List<String> list) {
            if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(str, list, this, 458277306135084L).isSupported) {
                this.val$downAction.run();
            }
        }
    }

    class e implements Action<List<String>> {
        final /* synthetic */ Activity val$activity;

        e(Activity activity) {
            this.val$activity = activity;
        }

        @Override // com.kugou.common.permission.Action
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onAction(List<String> list) {
            if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(list, this, 458268716200490L).isSupported) {
                PermissionHandler.onStorageDenied(this.val$activity);
            }
        }
    }

    class f implements KGCommonRational.OnPermissionListener {
        final /* synthetic */ Activity val$activity;

        f(Activity activity) {
            this.val$activity = activity;
        }

        @Override // com.kugou.common.permission.KGCommonRational.OnPermissionListener
        public void callback() {
            if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458273011167787L).isSupported) {
                PermissionHandler.onStorageDenied(this.val$activity);
            }
        }
    }

    class g implements Runnable {
        final /* synthetic */ int val$position;
        final /* synthetic */ View val$view;

        g(int i11, View view) {
            this.val$position = i11;
            this.val$view = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            mb0.b bVar;
            com.kugou.android.common.widget.musicselect.c cVar = MusicSelectDialog.this.B.get(this.val$position);
            int i11 = i.$SwitchMap$com$kugou$common$entity$SongQuality[cVar.f65808d.ordinal()];
            if (i11 == 1) {
                bVar = mb0.b.eI;
            } else if (i11 == 2) {
                bVar = mb0.b.fI;
            } else if (i11 != 3) {
                bVar = i11 != 4 ? null : mb0.b.iI;
            } else {
                bVar = mb0.b.hI;
            }
            if (bVar != null) {
                BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(MusicSelectDialog.this.getContext(), bVar));
            }
            if (cVar.f65809e) {
                return;
            }
            FileUtil.h();
            ILoadTaskAction iLoadTaskAction = MusicSelectDialog.this.F;
            MusicSelectDialog musicSelectDialog = MusicSelectDialog.this;
            iLoadTaskAction.e(musicSelectDialog.B.get(musicSelectDialog.f65768p).f65808d, cVar.f65808d);
            MusicSelectDialog.this.F.B(cVar.f65811g, MusicSelectDialog.this.L);
            MusicSelectDialog musicSelectDialog2 = MusicSelectDialog.this;
            musicSelectDialog2.M = cVar.f65811g;
            musicSelectDialog2.f65768p = this.val$position;
            MusicSelectDialog musicSelectDialog3 = MusicSelectDialog.this;
            musicSelectDialog3.v1(musicSelectDialog3.Y);
            MusicSelectDialog.this.f65766o.notifyDataSetChanged();
            MusicSelectDialog.this.a1(this.val$view);
            com.kugou.android.setting.util.c.a(((KGBottomDialog) MusicSelectDialog.this).f106859g);
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Bundle bundle = new Bundle();
            bundle.putString("web_url", "http://m.kugou.com/html/music_rights.html");
            bundle.putBoolean("kg_felxo_web_fragment_is_waitfor_fragmentfirststart", false);
            bundle.putString("web_title", "音乐包下载权益");
            Intent intent = new Intent();
            intent.setClass(MusicSelectDialog.this.getContext(), KGFelxoWebActivity.class);
            intent.putExtras(bundle);
            MusicSelectDialog.this.getContext().startActivity(intent);
        }
    }

    static /* synthetic */ class i {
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
        }
    }

    private static class j extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final WeakReference<AbsFrameworkActivity> f65787a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final WeakReference<MusicSelectDialog> f65788b;

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (hx.a.D2()) {
                    CommonSettingPrefs.Q0().H6(com.kugou.android.ads.e.a());
                }
            }
        }

        public j(AbsFrameworkActivity absFrameworkActivity, MusicSelectDialog musicSelectDialog) {
            this.f65787a = new WeakReference<>(absFrameworkActivity);
            this.f65788b = new WeakReference<>(musicSelectDialog);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            AbsFrameworkActivity absFrameworkActivity;
            MusicSelectDialog musicSelectDialog;
            if ((SwordSwitches.switches5 != null && SwordProxy.proxy2Arg(context, intent, this, 458238651428907L).isSupported) || (absFrameworkActivity = this.f65787a.get()) == null || absFrameworkActivity.isFinishing() || (musicSelectDialog = this.f65788b.get()) == null || musicSelectDialog.f65753f0) {
                return;
            }
            String action = intent.getAction();
            if ("com.kugou.android.action.music_package_state_change".equals(action) || "com.kugou.android.action.vip_state_change".equals(action) || "com.kugou.android.action.buy_music_success".equals(action)) {
                absFrameworkActivity.runOnUiThread(new a());
            }
        }
    }

    public MusicSelectDialog(AbsFrameworkActivity absFrameworkActivity, Bundle bundle, int i11, ILoadTaskAction iLoadTaskAction, IShopAction iShopAction, com.kugou.framework.musicfees.f fVar) {
        super(absFrameworkActivity, null);
        this.f65778u = new String[6];
        this.f65780v = new int[6];
        this.f65782w = new int[6];
        this.f65786z = true;
        this.D = 0;
        this.I = true;
        this.f65749b0 = false;
        this.f65752e0 = 0;
        this.f65753f0 = false;
        this.f65754g0 = false;
        this.f65755h0 = false;
        this.f65756i0 = false;
        this.f65757j0 = new ArrayList<>();
        this.f65761l0 = new b();
        this.f65767o0 = false;
        this.f65773r0 = false;
        this.f65775s0 = false;
        this.f65777t0 = new h();
        this.f65751d0 = getContext().getResources().getColor(R.color.white);
        setCanceledOnTouchOutside(true);
        this.Z = i11;
        this.E = iLoadTaskAction;
        this.F = iLoadTaskAction;
        this.H = absFrameworkActivity;
        bundle.setClassLoader(absFrameworkActivity.getClassLoader());
        this.Y = bundle;
        this.f65748a0 = iShopAction;
        this.f65783w0 = fVar;
        setContentView(l.kg_music_down_select_layout);
        absFrameworkActivity.getWindow().setSoftInputMode(18);
        if (getWindow() != null) {
            getWindow().setSoftInputMode(50);
        }
        initViews();
        h0();
        J0();
        K0(bundle);
        j0();
        u1(this.C.size() == 1);
        C0();
        b1();
        F0(absFrameworkActivity);
        G0(b0());
        e1();
        com.kugou.android.common.widget.musicselect.b bVar = new com.kugou.android.common.widget.musicselect.b(absFrameworkActivity, this.B, this);
        this.f65766o = bVar;
        this.f65758k.setAdapter((ListAdapter) bVar);
        this.f65758k.setOnItemClickListener(this);
        d1();
        f1();
        m0();
        if (a2.O()) {
            a2.i("mhs_download_vip_cp", "MusicSelectDialog, 弹窗展示");
        }
    }

    private void B0() {
        boolean z11;
        List<com.kugou.common.musicfees.framework.a<?>> list;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458517824307244L).isSupported) {
            o1(true);
            int size = this.Y.getInt("music_package_count", 0);
            int size2 = this.Y.getInt("forbidden_count", 0);
            int size3 = this.Y.getInt("alum_need_count", 0);
            if (size == 0) {
                size = this.E.b(1).size();
            }
            if (size2 == 0) {
                size2 = this.E.b(3).size();
            }
            if (size3 == 0) {
                size3 = this.E.b(4).size();
            }
            List<com.kugou.common.musicfees.framework.a<?>> list2 = this.f65779u0;
            this.f65769p0 = list2 != null ? list2.size() : 0;
            List<com.kugou.common.musicfees.framework.a<?>> listB = this.E.b(9);
            IShopAction iShopAction = this.f65748a0;
            if (iShopAction != null) {
                List<com.kugou.common.musicfees.framework.a<?>> listB0 = iShopAction.b0();
                this.f65771q0 = 0;
                if (listB0 != null && !listB0.isEmpty()) {
                    for (com.kugou.common.musicfees.framework.a<?> aVar : listB0) {
                        if (aVar != null && aVar.b() != null && !f0.I0(aVar.b())) {
                            this.f65771q0++;
                        }
                    }
                }
            }
            int iI1 = hx.a.d1() == 0 ? CommonSettingPrefs.Q0().i1() : hx.a.d1();
            if (hx.a.p0() == 0) {
                CommonSettingPrefs.Q0().S1();
            } else {
                hx.a.p0();
            }
            int size4 = this.C.size();
            boolean z12 = this.X == 0;
            if (size4 != 1 || listB == null || listB.size() <= 0 || listB.get(0).b() == null || !f0.T(listB.get(0).b())) {
                if (a2.f106038e) {
                    a2.D("zzm-log", "mBuyedTipsContainer gone");
                }
                this.f65764n.setVisibility(8);
            } else {
                t1();
                this.f65764n.setVisibility(0);
                this.f65760l.setVisibility(0);
                if (a2.f106038e) {
                    a2.D("zzm-log", "feeResourceDatas.goods():");
                }
            }
            this.f65767o0 = false;
            if (this.f65769p0 > 0 && z12 && f0.J0()) {
                ArrayList<KGSong> arrayList = this.C;
                Drawable drawable = (arrayList == null || arrayList.size() <= 0) ? true : f0.r0(da0.d.c(this.C.get(0))) ? this.f106859g.getResources().getDrawable(R.drawable.img_tagofsong_vip) : this.f106859g.getResources().getDrawable(R.drawable.charge_icon);
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            if (this.f65769p0 == 0) {
                o1(false);
            }
            this.f65773r0 = S(z12);
            this.f65775s0 = T(z12);
            if (this.f65773r0) {
                o1(true);
            }
            if (this.C.size() == 1) {
                e0().y(this.C.get(0).getHashValue(), this.C.get(0).getMixId());
            } else {
                List<com.kugou.common.musicfees.framework.a<?>> list3 = this.f65779u0;
                if (list3 != null && list3.size() >= 1) {
                    e0().y(this.f65779u0.get(0).b().q(), this.f65779u0.get(0).b().x());
                }
            }
            if (z12) {
                if (this.f65769p0 == 0) {
                    e0().t(3023);
                } else {
                    e0().t(3001);
                }
            } else if (this.f65769p0 == 0) {
                e0().t(3022);
            } else {
                e0().t(3021);
            }
            if (this.f65769p0 == 0) {
                if (this.f65773r0) {
                    k1(this.f65762m);
                }
                if (size2 == 0 && size3 == 0) {
                    if (this.f65762m.getVisibility() == 8) {
                        p1();
                        return;
                    }
                    return;
                }
                z11 = true;
            } else {
                z11 = false;
            }
            if (z12) {
                int iC = a0.g().c(this.f65779u0, c0(), size4 == 1);
                if (a2.f106038e) {
                    a2.D("gehu/MusicSelectDialog", "[" + iC + ";]");
                }
                if (iC == 9) {
                    if (this.f65773r0) {
                        k1(this.f65762m);
                    }
                    p1();
                } else if (iC == 10) {
                    this.f65767o0 = false;
                    n1(this.f65762m, iI1);
                    p1();
                }
                o1(false);
            } else {
                if (!hx.a.E2() || size <= 0) {
                    TextView textView = this.f65762m;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("应版权方要求，其中");
                    sb2.append(this.f65769p0 > 0 ? "" + this.f65769p0 + "首需付费" : "");
                    textView.setText(sb2.toString());
                } else if (iI1 == 0) {
                    this.f65762m.setText("音乐包份额已用完，其中" + size + "首歌曲需付费");
                } else {
                    m1(this.f65762m, iI1, size);
                }
                if (this.f65762m.getVisibility() == 8 && z11) {
                    p1();
                }
            }
            if (!hx.a.f2()) {
                if (hx.a.H2() && hx.a.G2()) {
                    this.f65762m.setText("限时免费体验中，本次体验还能下载" + iI1 + "首付费歌曲");
                } else {
                    this.f65762m.setText("下载券需和畅听VIP同时使用，请先领取畅听VIP");
                }
            }
            if (!z12 || (list = this.f65779u0) == null || list.size() <= 0 || this.f65779u0.get(0) == null || this.f65779u0.get(0).b() == null || f0.a0(this.f65779u0.get(0).b())) {
                return;
            }
            this.I = false;
        }
    }

    private void F0(Context context) {
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(context, this, 458320255808558L).isSupported) && b0() == SongQuality.QUALITY_NONE.getType()) {
            if ("wifi".equals(SystemUtils.N1(context))) {
                g1(SongQuality.QUALITY_STANDARD.getType());
            } else if (n.H().l(KGConfigKeys.f36303t) == 1) {
                g1(SongQuality.QUALITY_LOW.getType());
            } else {
                g1(SongQuality.QUALITY_STANDARD.getType());
            }
        }
    }

    private void G0(int i11) {
        int i12;
        int i13;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 458367500449833L).isSupported) {
            int i14 = -1;
            this.f65768p = -1;
            boolean z11 = false;
            boolean z12 = false;
            for (int i15 = 0; i15 < this.B.size(); i15++) {
                if (this.B.get(i15).f65809e) {
                    i14 = i15;
                    z12 = true;
                } else {
                    if (this.B.get(i15).f65808d.getType() == i11) {
                        this.f65768p = i15;
                        z11 = true;
                    }
                    if (!z11 && i14 < 0) {
                        i14 = i15;
                    }
                }
            }
            for (int i16 : this.f65780v) {
                if (i16 == 2) {
                    this.A = true;
                    break;
                }
            }
            if (!z11 && i14 >= 0) {
                if (!z12 || (i13 = i14 - 1) < 0) {
                    this.f65768p = i14;
                } else {
                    this.f65768p = i13;
                }
            }
            ILoadTaskAction iLoadTaskAction = this.F;
            if (iLoadTaskAction == null || (i12 = this.f65768p) < 0) {
                return;
            }
            iLoadTaskAction.e(null, this.B.get(i12).f65808d);
        }
    }

    private void J0() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458303075939370L).isSupported) {
            this.f65784x = -1;
            this.f65785y = -1;
        }
    }

    private void K0(Bundle bundle) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(bundle, this, 458294486004776L).isSupported) {
            this.L = bundle.getBoolean("is_download_from_musiccloud", false);
            this.f65754g0 = bundle.getBoolean("is_download_all_cloudmusic", false);
            this.f65755h0 = bundle.getBoolean("is_download_all_thirdsong", false);
            this.f65756i0 = bundle.getBoolean("is_download_need_cloud_tracker", false);
            this.K = bundle.getInt("download_action_source", 1);
            this.f65750c0 = bundle.getLong("download_from_cloud_playlist_id", -1L);
            this.X = bundle.getInt("download_type", 0);
            String[] strArr = this.f65778u;
            SongQuality songQuality = SongQuality.QUALITY_LOW;
            strArr[songQuality.getType()] = bundle.getString(MusicSelectActivity.LOW_SIZE_KEY);
            String[] strArr2 = this.f65778u;
            SongQuality songQuality2 = SongQuality.QUALITY_STANDARD;
            strArr2[songQuality2.getType()] = bundle.getString(MusicSelectActivity.HIGH_SIZE_KEY);
            String[] strArr3 = this.f65778u;
            SongQuality songQuality3 = SongQuality.QUALITY_HIGHEST;
            strArr3[songQuality3.getType()] = bundle.getString(MusicSelectActivity.HIGHEST_SIZE_KEY);
            String[] strArr4 = this.f65778u;
            SongQuality songQuality4 = SongQuality.QUALITY_SUPER;
            strArr4[songQuality4.getType()] = bundle.getString(MusicSelectActivity.SUPER_SIZE_KEY);
            String[] strArr5 = this.f65778u;
            SongQuality songQuality5 = SongQuality.QUALITY_HIFI_HIGH;
            strArr5[songQuality5.getType()] = bundle.getString("hifi_high_size_key");
            String[] strArr6 = this.f65778u;
            SongQuality songQuality6 = SongQuality.QUALITY_VIPER_MASTERTAPE;
            strArr6[c1(songQuality6)] = bundle.getString("viper_mastertape_size_key");
            this.f65780v[songQuality.getType()] = bundle.getInt(MusicSelectActivity.LOW_QUALITY_SONG_CACHED_TYPE, -1);
            this.f65780v[songQuality2.getType()] = bundle.getInt(MusicSelectActivity.HIGH_QUALITY_SONG_CACHED_TYPE, -1);
            this.f65780v[songQuality3.getType()] = bundle.getInt(MusicSelectActivity.HIGHEST_QUALITY_SONG_CACHED_TYPE, -1);
            this.f65780v[songQuality4.getType()] = bundle.getInt(MusicSelectActivity.SUPER_QUALITY_SONG_CACHED_TYPE, -1);
            this.f65780v[songQuality5.getType()] = bundle.getInt("hifi_high_quality_song_cached_type", -1);
            this.f65780v[c1(songQuality6)] = bundle.getInt("viper_mastertape_quality_song_cached_type", -1);
            this.f65782w[songQuality.getType()] = bundle.getInt("low_quality_song_cached_file_type", 0);
            this.f65782w[songQuality2.getType()] = bundle.getInt("high_quality_song_cached_file_type", 0);
            this.f65782w[songQuality3.getType()] = bundle.getInt("highest_quality_song_cached_file_type", 0);
            this.f65782w[songQuality4.getType()] = bundle.getInt("super_quality_song_cached_file_type", 0);
            this.f65782w[songQuality5.getType()] = bundle.getInt("hifi_high_quality_song_cached_file_type", 0);
            this.f65782w[c1(songQuality6)] = bundle.getInt("viper_mastertape_quality_song_cached_file_type", 0);
            this.f65770q = bundle.getInt(MusicSelectActivity.HIGHEST_MUSIC_NUM, 0);
            this.f65772r = bundle.getInt(MusicSelectActivity.SUPER_MUSIC_NUM, 0);
            this.f65774s = bundle.getInt("hifi_high_music_num", 0);
            this.f65776t = bundle.getInt("viper_mastertape_music_num", 0);
            this.f65749b0 = bundle.getBoolean("download_histroy", false);
        }
    }

    private void N(@IntRange(from = -2147483648L) int i11) {
        boolean z11;
        KGSong next;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 458311665873964L).isSupported) {
            if ((!TextUtils.isEmpty(this.f65778u[c1(SongQuality.QUALITY_VIPER_MASTERTAPE)]) || this.f65776t > 0) && da0.m.i()) {
                String string = KGCommonApplication.getContext().getString(nl.n.quality_viper_master_tape);
                StringBuilder sb2 = new StringBuilder();
                com.kugou.android.common.widget.musicselect.c cVar = new com.kugou.android.common.widget.musicselect.c();
                sb2.append(string);
                cVar.f65806b = string;
                ArrayList<KGSong> arrayList = this.C;
                boolean z12 = true;
                if (arrayList != null) {
                    Iterator<KGSong> it = arrayList.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z11 = false;
                            break;
                        }
                        KGSong next2 = it.next();
                        if (!TextUtils.isEmpty(next2.getHashViperMastertape()) || z.f(next2.getQualityMap())) {
                            z11 = true;
                            break;
                        }
                    }
                    String strI2 = SystemUtils.I2(this.C.get(0).getSizeViperMastertape());
                    if (this.X == 0 && !TextUtils.isEmpty(strI2)) {
                        this.f65778u[c1(SongQuality.QUALITY_VIPER_MASTERTAPE)] = strI2;
                    }
                } else {
                    z11 = false;
                }
                String[] strArr = this.f65778u;
                SongQuality songQuality = SongQuality.QUALITY_VIPER_MASTERTAPE;
                if (!TextUtils.isEmpty(strArr[c1(songQuality)]) && this.f65780v[c1(songQuality)] != -1) {
                    if (this.f65780v[c1(songQuality)] == 1) {
                        cVar.f65810f = true;
                    } else if (N0(this.f65780v[c1(songQuality)], this.f65782w[c1(songQuality)])) {
                        this.f65784x = i11;
                    }
                }
                cVar.f65807c = sb2.toString();
                cVar.f65808d = songQuality;
                cVar.f65809e = N0(this.f65780v[c1(songQuality)], this.f65782w[c1(songQuality)]);
                ArrayList<KGSong> arrayList2 = this.C;
                if (arrayList2 == null) {
                    z12 = z11;
                    break;
                }
                Iterator<KGSong> it2 = arrayList2.iterator();
                do {
                    if (!it2.hasNext()) {
                        z12 = z11;
                        break;
                    } else {
                        next = it2.next();
                        if (!TextUtils.isEmpty(next.getHashViperMastertape())) {
                            break;
                        }
                    }
                } while (!z.f(next.getQualityMap()));
                if (z12) {
                    this.B.add(0, cVar);
                    this.f65785y = i11;
                }
            }
        }
    }

    private void R(Activity activity, Runnable runnable) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(activity, runnable, this, 458440514894890L).isSupported) {
            KGPermission.with(activity).runtime().permission(o4.f106271b).rationale(new KGCommonRational.Builder(activity).setTitleResId(R.string.permission_request_to_use_storage).setContentResId(R.string.permission_content_use_to_save_music).setLocationResId(R.string.permission_location).setBusinessCodeAndCallback(true, PermissionCode.STORAGE_DOWNLOAD_MUSIC, new f(activity)).buildHasBCode()).onDenied(new e(activity)).onGranted(new d(runnable)).start();
        }
    }

    private boolean S(boolean z11) {
        List<com.kugou.common.musicfees.framework.a<?>> listB0;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 458504939405353L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (!z11 || !da0.g.k() || (listB0 = this.f65748a0.b0()) == null || listB0.size() <= 0 || listB0.get(0).b() == null || !da0.e.l((KGSong) listB0.get(0).a())) {
            return false;
        }
        return f0.A0(listB0.get(0).b()) || f0.k(listB0.get(0).b());
    }

    private boolean T(boolean z11) {
        List<com.kugou.common.musicfees.framework.a<?>> listB0;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 458509234372650L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (!z11 || !da0.g.k() || (listB0 = this.f65748a0.b0()) == null || listB0.size() <= 0 || listB0.get(0).b() == null) {
            return false;
        }
        return da0.e.l((KGSong) listB0.get(0).a());
    }

    private void V() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458410450123307L).isSupported) {
            wj.a aVar = new wj.a("112946");
            ArrayList<KGSong> arrayList = this.C;
            int size = arrayList == null ? 0 : arrayList.size();
            aVar.f(true);
            aVar.e(size);
            int i11 = this.f65771q0;
            if (i11 <= 0) {
                aVar.c(1);
            } else {
                aVar.c(i11 < size ? 2 : 3);
            }
            aVar.a();
        }
    }

    private void W(boolean z11, int i11) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(Boolean.valueOf(z11), Integer.valueOf(i11), this, 458397565221416L).isSupported) {
            o0.b(new ob0.m(f0(z11, i11)));
        }
    }

    private boolean W0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458388975286318L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (this.C.size() == 1) {
            return (hx.a.g2() && this.Y.getInt("music_package_count", 0) == 1) || this.Y.getInt("vip_free_count", 0) == 1;
        }
        return false;
    }

    private void X() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458401860188713L).isSupported) {
            try {
                if (this.f65769p0 <= 0 || W0()) {
                    if (a2.f106038e) {
                        a2.D("PopRealtime", "普通歌曲下载弹窗曝光:1");
                    }
                    BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.h(this.f106859g, 1));
                } else {
                    ArrayList<KGSong> arrayList = this.C;
                    if (arrayList == null || arrayList.size() != 1) {
                        if (a2.f106038e) {
                            a2.D("PopRealtime", "收费歌曲(批量)下载弹窗曝光:5");
                        }
                        BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.h(this.f106859g, 5));
                    } else {
                        KGSong kGSong = this.C.get(0);
                        if (kGSong != null && "17".equals(kGSong.getSourceType())) {
                            if (a2.f106038e) {
                                a2.D("PopRealtime", "播放列表中，点击下载收费歌曲，出现弹窗曝光:11");
                            }
                            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.h(this.f106859g, 11));
                        } else if (kGSong == null || !"10".equals(kGSong.getSourceType())) {
                            if (a2.f106038e) {
                                a2.D("PopRealtime", "收费歌曲(单曲)下载弹窗曝光:2");
                            }
                            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.h(this.f106859g, 2));
                        } else {
                            if (a2.f106038e) {
                                a2.D("PopRealtime", "电台歌曲播放过程中，点击下载收费歌曲，出现弹窗曝光:12");
                            }
                            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.h(this.f106859g, 12));
                        }
                    }
                }
            } catch (Exception e11) {
                a2.l0(e11);
            }
            q4.j(new a());
        }
    }

    private int b0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458346025612844L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return DefaultPrefs.R0().a0();
    }

    private SongQuality d0(int i11) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 458470579666473L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy1Arg.result;
            }
        }
        SongQuality songQualityIntToSongQuality = SongQuality.QUALITY_NONE;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f65780v;
            if (i12 >= iArr.length) {
                break;
            }
            if (iArr[i12] == i11) {
                songQualityIntToSongQuality = SongQuality.intToSongQuality(i12);
                SongQuality songQuality = SongQuality.QUALITY_VIPER_MASTERTAPE;
                if (i12 == c1(songQuality)) {
                    songQualityIntToSongQuality = songQuality;
                }
            }
            i12++;
        }
        if (songQualityIntToSongQuality == SongQuality.QUALITY_NONE) {
            return null;
        }
        if (i11 == 3 || songQualityIntToSongQuality == null || U0(this.f65782w[c1(songQualityIntToSongQuality)])) {
            return songQualityIntToSongQuality;
        }
        return null;
    }

    private void d1() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458285896069678L).isSupported) {
            if (this.f65759k0 != null) {
                this.f65759k0.clear();
            } else {
                this.f65759k0 = new ArrayList<>();
            }
        }
    }

    private pb0.b e0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458547889078827L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (pb0.b) swordProxyResultProxy0Arg.result;
            }
        }
        if (this.J == null) {
            this.J = new pb0.b();
        }
        return this.J;
    }

    private void e1() {
        ArrayList<KGSong> arrayList;
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458363205482536L).isSupported) && !this.A && (arrayList = this.C) != null && this.X == 1) {
            ArrayList<LocalMusic> arrayListO0 = LocalMusicDao.o0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < arrayListO0.size(); i11++) {
                if (!arrayList2.contains(arrayListO0.get(i11))) {
                    arrayList2.add(arrayListO0.get(i11));
                }
            }
            if (arrayList2.size() > 0) {
                this.A = true;
            }
        }
    }

    private void f1() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458376090384427L).isSupported) {
            TypedArray typedArrayObtainStyledAttributes = this.f106859g.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowAnimationStyle});
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = this.f106859g.getTheme().obtainStyledAttributes(resourceId, new int[]{android.R.attr.activityCloseEnterAnimation, android.R.attr.activityCloseExitAnimation});
            this.N = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
            this.O = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
            typedArrayObtainStyledAttributes2.recycle();
            if (getWindow() != null) {
                WindowManager.LayoutParams attributes = getWindow().getAttributes();
                attributes.width = -1;
                attributes.gravity = 80;
                getWindow().setAttributes(attributes);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long g0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458406155156010L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        ArrayList<KGSong> arrayList = this.C;
        if (arrayList == null || arrayList.get(0) == null) {
            return 0L;
        }
        return this.C.get(0).getMixId();
    }

    private void g1(int i11) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 458354615547438L).isSupported) {
            DefaultPrefs.R0().e4(i11);
        }
    }

    private void h0() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458290191036975L).isSupported) {
            int iT2 = SystemUtils.t2(KGCommonApplication.getContext());
            int i11 = iT2 / 5;
            int iP2 = i11 - SystemUtils.P2();
            int i12 = ((int) ((iT2 * 1.5f) / 6.0f)) - i11;
            if (a2.f106038e) {
                a2.m(f65747x0, "initBgHeight() screenHeight: " + iT2 + ", innerHeight: " + iP2 + ", inner1Height: " + i12);
            }
        }
    }

    private void i0(AbsFrameworkActivity absFrameworkActivity) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(absFrameworkActivity, this, 458436219927593L).isSupported) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.kugou.android.action.vip_state_change");
            intentFilter.addAction("com.kugou.android.action.music_package_state_change");
            intentFilter.addAction("com.kugou.android.action.buy_music_success");
            j jVar = new j(absFrameworkActivity, this);
            this.f65763m0 = jVar;
            uv.b.registerReceiver(jVar, intentFilter);
        }
    }

    private void initViews() {
        this.f65760l = findViewById(nl.i.common_dialog_title_TipAndAd);
        this.f65762m = (TextView) findViewById(nl.i.common_dialog_tip_text);
        this.f65764n = findViewById(nl.i.kubi_buyed_tips_container);
        o1(true);
        this.f65758k = (ListView) findViewById(android.R.id.list);
    }

    private boolean isOutOfBounds(Context context, MotionEvent motionEvent) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(context, motionEvent, this, 458595133719598L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        int x11 = (int) motionEvent.getX();
        int y11 = (int) motionEvent.getY();
        int scaledWindowTouchSlop = ViewConfiguration.get(context).getScaledWindowTouchSlop();
        Window window = getWindow();
        if (window == null) {
            return true;
        }
        View decorView = window.getDecorView();
        int i11 = -scaledWindowTouchSlop;
        return x11 < i11 || y11 < i11 || x11 > decorView.getWidth() + scaledWindowTouchSlop || y11 > decorView.getHeight() + scaledWindowTouchSlop;
    }

    private void j0() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458358910514735L).isSupported) {
            Parcelable[] parcelableArray = this.Y.getParcelableArray(MusicSelectActivity.DOWNLOAD_SONGS);
            this.C = new ArrayList<>();
            if (parcelableArray != null) {
                int i11 = 0;
                for (Parcelable parcelable : parcelableArray) {
                    KGSong kGSong = (KGSong) parcelable;
                    this.C.add(kGSong);
                    if (!this.f65754g0 && kGSong.getMusicCloudInfo() != null) {
                        i11++;
                    }
                }
                if (this.C.size() == i11) {
                    this.f65754g0 = true;
                }
            }
            if (this.X == 0 && this.C.size() == 1) {
                String[] strArr = this.f65778u;
                SongQuality songQuality = SongQuality.QUALITY_HIFI_HIGH;
                if (strArr[songQuality.getType()] == null) {
                    long sizeHigh = this.C.get(0).getSizeHigh();
                    if (sizeHigh > 0) {
                        this.f65778u[songQuality.getType()] = SystemUtils.I2(sizeHigh);
                    }
                }
            }
        }
    }

    private void k1(TextView textView) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(textView, this, 458526414241838L).isSupported) {
            textView.setText(getContext().getString(R.string.kg_music_pkg_select_dlg_buyed_tip_v2));
            textView.setOnClickListener(this.f65777t0);
        }
    }

    private void m0() {
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458324550775855L).isSupported) && this.X == 1) {
            U();
            Y0();
        }
    }

    private void m1(TextView textView, int i11, int i12) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy3Arg(textView, Integer.valueOf(i11), Integer.valueOf(i12), this, 458530709209135L).isSupported) {
            if (da0.g.k()) {
                textView.setText(getContext().getString(R.string.kg_music_pkg_multi_remain_tip_v2, Integer.valueOf(i11), Integer.valueOf(i12)));
            } else {
                textView.setText(getContext().getString(R.string.kg_music_pkg_multi_remain_tip_v1, Integer.valueOf(i11), Integer.valueOf(i12)));
            }
        }
    }

    private void n1(TextView textView, int i11) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(textView, Integer.valueOf(i11), this, 458522119274541L).isSupported) {
            if (!da0.g.k()) {
                textView.setText(getContext().getString(R.string.kg_music_pkg_select_dlg_remain_tip_v1, Integer.valueOf(i11)));
                textView.setOnClickListener(null);
            } else if (this.f65775s0) {
                textView.setText(com.kugou.framework.musicfees.musicpkgV2.d.a().b(getContext().getString(R.string.kg_music_pkg_select_dlg_newcpy_remain_tip_v2, Integer.valueOf(i11))));
                textView.setOnClickListener(this.f65777t0);
            } else {
                textView.setText(com.kugou.framework.musicfees.musicpkgV2.d.a().b(getContext().getString(R.string.kg_music_pkg_select_dlg_remain_tip_v2, Integer.valueOf(i11))));
                textView.setOnClickListener(null);
            }
        }
    }

    private void o1(boolean z11) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 458513529339947L).isSupported) {
            this.f65762m.setVisibility(z11 ? 0 : 8);
        }
    }

    private void p1() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458371795417130L).isSupported) {
            this.D = 0;
            if (com.kugou.common.business.unicom.b.d()) {
                o1(true);
                this.f65762m.setText(R.string.dialog_download_music_tip);
                com.kugou.common.statistics.h.a(new com.kugou.common.business.unicom.d(KGCommonApplication.getContext(), 41));
            }
        }
    }

    private void q1(CharSequence charSequence) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(charSequence, this, 458341730645547L).isSupported) {
            KGCommonApplication.showMsg(charSequence.toString());
        }
    }

    private void r1() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458423335025198L).isSupported) {
            super.showFromBottom();
            if (!this.f65753f0) {
                m.g(new com.kugou.common.statistics.easytrace.task.a(getContext(), mb0.b.St));
            }
            EventBus.getDefault().register(this.f106859g.getClassLoader(), MusicSelectDialog.class.getName(), this);
        }
    }

    private void s1() {
        com.kugou.framework.musicfees.f fVar;
        DownloadTraceModel downloadTraceModelJ0;
        if ((SwordSwitches.switches5 != null && SwordProxy.proxy0Arg(this, 458479169601067L).isSupported) || (fVar = this.f65783w0) == null || (downloadTraceModelJ0 = fVar.J0()) == null) {
            return;
        }
        downloadTraceModelJ0.r(0);
        downloadTraceModelJ0.a();
    }

    private void t1() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458298780972073L).isSupported) {
            j2.d((TextView) findViewById(nl.i.kubi_buyed_tips_icon));
        }
    }

    public void C0() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458307370906667L).isSupported) {
            this.B = new ArrayList<>();
            com.kugou.android.common.widget.musicselect.c cVar = new com.kugou.android.common.widget.musicselect.c();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("流畅音质");
            cVar.f65806b = "流畅音质";
            String[] strArr = this.f65778u;
            SongQuality songQuality = SongQuality.QUALITY_LOW;
            if (!TextUtils.isEmpty(strArr[songQuality.getType()])) {
                this.f65785y = 1;
                sb2.append("(");
                sb2.append(this.f65778u[songQuality.getType()]);
                if (this.f65780v[songQuality.getType()] != -1 && this.f65780v[songQuality.getType()] != 1 && N0(this.f65780v[songQuality.getType()], this.f65782w[songQuality.getType()])) {
                    this.f65784x = 1;
                }
                sb2.append(")");
            }
            cVar.f65807c = sb2.toString();
            cVar.f65808d = songQuality;
            cVar.f65809e = N0(this.f65780v[songQuality.getType()], this.f65782w[songQuality.getType()]);
            this.B.add(cVar);
            if (n.H().l(KGConfigKeys.f36303t) != 1 || (this.f65749b0 && TextUtils.isEmpty(this.f65778u[songQuality.getType()]))) {
                this.B.remove(cVar);
            }
            StringBuilder sb3 = new StringBuilder();
            com.kugou.android.common.widget.musicselect.c cVar2 = new com.kugou.android.common.widget.musicselect.c();
            sb3.append("标准音质");
            cVar2.f65806b = "标准音质";
            String[] strArr2 = this.f65778u;
            SongQuality songQuality2 = SongQuality.QUALITY_STANDARD;
            if (!TextUtils.isEmpty(strArr2[songQuality2.getType()])) {
                this.f65785y = 2;
                sb3.append("(");
                sb3.append(this.f65778u[songQuality2.getType()]);
                if (this.f65780v[songQuality2.getType()] != -1) {
                    if (this.f65780v[songQuality2.getType()] == 1) {
                        cVar2.f65810f = true;
                    } else if (N0(this.f65780v[songQuality2.getType()], this.f65782w[songQuality2.getType()])) {
                        this.f65784x = 2;
                    }
                }
                sb3.append(")");
            }
            cVar2.f65807c = sb3.toString();
            cVar2.f65808d = songQuality2;
            cVar2.f65809e = N0(this.f65780v[songQuality2.getType()], this.f65782w[songQuality2.getType()]);
            this.B.add(0, cVar2);
            String[] strArr3 = this.f65778u;
            SongQuality songQuality3 = SongQuality.QUALITY_HIGHEST;
            if (!TextUtils.isEmpty(strArr3[songQuality3.getType()]) || this.f65770q > 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("HQ高品音质");
                com.kugou.android.common.widget.musicselect.c cVar3 = new com.kugou.android.common.widget.musicselect.c();
                cVar3.f65806b = "HQ高品音质";
                if (!TextUtils.isEmpty(this.f65778u[songQuality3.getType()])) {
                    this.f65785y = 3;
                    sb4.append("(");
                    sb4.append(this.f65778u[songQuality3.getType()]);
                    if (this.f65780v[songQuality3.getType()] != -1) {
                        if (this.f65780v[songQuality3.getType()] == 1) {
                            cVar3.f65810f = true;
                        } else if (N0(this.f65780v[songQuality3.getType()], this.f65782w[songQuality3.getType()])) {
                            this.f65784x = 3;
                        }
                    }
                    sb4.append(")");
                }
                cVar3.f65807c = sb4.toString();
                cVar3.f65808d = songQuality3;
                cVar3.f65809e = N0(this.f65780v[songQuality3.getType()], this.f65782w[songQuality3.getType()]);
                this.B.add(0, cVar3);
            }
            String[] strArr4 = this.f65778u;
            SongQuality songQuality4 = SongQuality.QUALITY_SUPER;
            if (!TextUtils.isEmpty(strArr4[songQuality4.getType()]) || this.f65772r > 0) {
                StringBuilder sb5 = new StringBuilder();
                com.kugou.android.common.widget.musicselect.c cVar4 = new com.kugou.android.common.widget.musicselect.c();
                sb5.append("SQ无损音质");
                cVar4.f65806b = "SQ无损音质";
                if (!TextUtils.isEmpty(this.f65778u[songQuality4.getType()])) {
                    this.f65785y = 4;
                    sb5.append("(");
                    sb5.append(this.f65778u[songQuality4.getType()]);
                    if (this.f65780v[songQuality4.getType()] != -1) {
                        if (this.f65780v[songQuality4.getType()] == 1) {
                            cVar4.f65810f = true;
                        } else if (N0(this.f65780v[songQuality4.getType()], this.f65782w[songQuality4.getType()])) {
                            this.f65784x = 4;
                        }
                    }
                    sb5.append(")");
                }
                cVar4.f65807c = sb5.toString();
                cVar4.f65808d = songQuality4;
                cVar4.f65809e = N0(this.f65780v[songQuality4.getType()], this.f65782w[songQuality4.getType()]);
                this.B.add(0, cVar4);
            }
            String[] strArr5 = this.f65778u;
            SongQuality songQuality5 = SongQuality.QUALITY_HIFI_HIGH;
            if ((!TextUtils.isEmpty(strArr5[songQuality5.getType()]) || this.f65774s > 0) && da0.m.g()) {
                String strK = f4.K(songQuality5.getType());
                StringBuilder sb6 = new StringBuilder();
                com.kugou.android.common.widget.musicselect.c cVar5 = new com.kugou.android.common.widget.musicselect.c();
                sb6.append(strK);
                cVar5.f65806b = "Hi-Res音质";
                if (!TextUtils.isEmpty(this.f65778u[songQuality5.getType()])) {
                    this.f65785y = 5;
                    if (this.f65780v[songQuality5.getType()] != -1) {
                        if (this.f65780v[songQuality5.getType()] == 1) {
                            cVar5.f65810f = true;
                        } else if (N0(this.f65780v[songQuality5.getType()], this.f65782w[songQuality5.getType()])) {
                            this.f65784x = 5;
                        }
                    }
                }
                cVar5.f65807c = sb6.toString();
                cVar5.f65808d = songQuality5;
                cVar5.f65809e = N0(this.f65780v[songQuality5.getType()], this.f65782w[songQuality5.getType()]);
                ArrayList<KGSong> arrayList = this.C;
                if (arrayList != null) {
                    Iterator<KGSong> it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (it.next().hasHifiQuality()) {
                            this.B.add(0, cVar5);
                            break;
                        }
                    }
                }
            }
            N(6);
        }
    }

    public boolean L0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458500644438056L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.I;
    }

    public boolean N0(int i11, int i12) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), Integer.valueOf(i12), this, 458560773980718L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        return i11 == 2 && U0(i12);
    }

    public void O() {
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458483464568364L).isSupported) && this.f65783w0.f() != null && this.f65783w0.f().size() > 0) {
            if (this.f65783w0.f().get(0).a() instanceof KGSong) {
                IShopAction iShopAction = this.f65748a0;
                ArrayList<KGSong> arrayList = this.C;
                iShopAction.l(arrayList != null ? arrayList.size() : 0);
            }
        }
    }

    public void O0(boolean z11) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 458577953850410L).isSupported) {
            this.f65781v0 = z11;
        }
    }

    public boolean P() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458539299144233L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<?>> listB0 = this.f65748a0.b0();
        if (listB0 != null && listB0.size() != 0) {
            for (com.kugou.common.musicfees.framework.a<?> aVar : listB0) {
                if (aVar != null && S0() && (aVar.a() instanceof KGSong)) {
                    KGSong kGSong = (KGSong) aVar.a();
                    com.kugou.framework.musicfees.f fVar = this.f65783w0;
                    if (fVar != null && !fVar.h1(kGSong)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean P0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458328845743656L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        for (int i11 = 0; i11 < this.B.size(); i11++) {
            if (!this.B.get(i11).f65809e) {
                return true;
            }
        }
        return false;
    }

    public void Q() {
        SongQuality songQuality;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458474874633770L).isSupported) {
            O();
            this.W = d0(2);
            SongQuality songQualityD0 = d0(3);
            com.kugou.common.apm.auto.d.e().R("112650");
            SongQuality songQuality2 = this.B.get(this.f65768p).f65808d;
            if (songQuality2 != null && (songQuality = this.W) != null && songQuality.getType() > songQuality2.getType()) {
                com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, this.f106859g.getResources().getString(R.string.kg_download_alreadydownlaod_tips_title), 1).show();
                BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getContext(), mb0.b.f160556c6));
                s1();
                dismissToBottom();
                if (this.f65748a0 != null) {
                    this.E.a();
                    return;
                }
                return;
            }
            if (songQuality2 == null || songQualityD0 == null || songQualityD0.getType() <= songQuality2.getType()) {
                if (songQuality2 == null || this.W == null) {
                    w1(this.X == 1);
                    return;
                } else {
                    w1(this.A);
                    BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getContext(), mb0.b.f160521b6));
                    return;
                }
            }
            q1("歌曲已在下载列表");
            s1();
            dismissToBottom();
            if (this.f65748a0 != null) {
                this.E.a();
            }
        }
    }

    public boolean S0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458603723654696L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.f65783w0 != null && com.kugou.framework.musicfees.f.c1();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027c  */
    /* JADX WARN: Code duplicated, block: B:24:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:36:0x0101  */
    /* JADX WARN: Code duplicated, block: B:37:0x010b  */
    /* JADX WARN: Code duplicated, block: B:40:0x0119  */
    /* JADX WARN: Code duplicated, block: B:48:0x0151  */
    /* JADX WARN: Code duplicated, block: B:50:0x0157  */
    /* JADX WARN: Code duplicated, block: B:51:0x0162  */
    /* JADX WARN: Code duplicated, block: B:53:0x016a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0174  */
    /* JADX WARN: Code duplicated, block: B:57:0x0184  */
    /* JADX WARN: Code duplicated, block: B:58:0x018f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0195  */
    /* JADX WARN: Code duplicated, block: B:61:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:75:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:77:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:78:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:80:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:81:0x0208  */
    /* JADX WARN: Code duplicated, block: B:83:0x0210  */
    /* JADX WARN: Code duplicated, block: B:84:0x021a  */
    /* JADX WARN: Code duplicated, block: B:87:0x022c  */
    /* JADX WARN: Code duplicated, block: B:88:0x0236  */
    /* JADX WARN: Code duplicated, block: B:90:0x023e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0248  */
    /* JADX WARN: Code duplicated, block: B:93:0x024e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0259  */
    /* JADX WARN: Code duplicated, block: B:96:0x025f  */
    /* JADX WARN: Code duplicated, block: B:97:0x026a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0272  */
    /* JADX WARN: Instruction removed from duplicated block: B:26:0x00c1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:40:0x0119, please report this as an issue */
    public void U() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458380385351724L).isSupported) {
            boolean zO = com.kugou.framework.service.ipc.util.a.INSTANCE.o();
            for (int i11 = 0; i11 < this.C.size(); i11++) {
                KGSong kGSong = this.C.get(i11);
                if (this.C.size() <= 1 || !this.f65756i0 || kGSong.getMusicCloudInfo() == null) {
                    MusicTransParamEnenty musicTransParamEnenty = kGSong.getMusicTransParamEnenty();
                    this.Q += (long) kGSong.getM4aSize();
                    if (a2.f106038e) {
                        a2.D("SIMON", "song.getSize() == " + kGSong.getSize());
                    }
                    if (!zO && musicTransParamEnenty != null && !TextUtils.isEmpty(musicTransParamEnenty.getOgg128Hash()) && musicTransParamEnenty.getOgg128FileSize() > 0) {
                        this.P += musicTransParamEnenty.getOgg128FileSize();
                    } else if (kGSong.getSize() > 0) {
                        this.P += kGSong.getSize();
                    } else {
                        this.P += (long) kGSong.getM4aSize();
                    }
                    if (a2.f106038e) {
                        a2.D("SIMON", "song.getSize_320() == " + kGSong.getSize_320());
                    }
                    if (!zO && musicTransParamEnenty != null && !TextUtils.isEmpty(musicTransParamEnenty.getOgg320Hash()) && musicTransParamEnenty.getOgg320FileSize() > 0) {
                        this.S += musicTransParamEnenty.getOgg320FileSize();
                    } else if (kGSong.getSize_320() > 0) {
                        this.S += (long) kGSong.getSize_320();
                    } else if (kGSong.getSize() > 0) {
                        this.S += kGSong.getSize();
                    } else {
                        this.S += (long) kGSong.getM4aSize();
                    }
                    if (kGSong.getSqSize() > 0) {
                        this.R += (long) kGSong.getSqSize();
                    } else if (kGSong.getSize_320() > 0) {
                        this.R += (long) kGSong.getSize_320();
                    } else if (kGSong.getSize() > 0) {
                        this.R += kGSong.getSize();
                    } else {
                        this.R += (long) kGSong.getM4aSize();
                    }
                    if (this.C.size() > 1 && kGSong.hasHifiQuality() && kGSong.getSizeHigh() <= 0) {
                        this.f65786z = false;
                    }
                    if (kGSong.getSizeHigh() > 0) {
                        this.T += kGSong.getSizeHigh();
                    } else if (kGSong.getSqSize() > 0) {
                        this.T += (long) kGSong.getSqSize();
                    } else if (kGSong.getSize_320() > 0) {
                        this.T += (long) kGSong.getSize_320();
                    } else if (kGSong.getSize() > 0) {
                        this.T += kGSong.getSize();
                    } else {
                        this.T += (long) kGSong.getM4aSize();
                    }
                    if (kGSong.getSizeViperMastertape() > 0) {
                        this.V += kGSong.getSizeViperMastertape();
                    } else if (kGSong.getSizeHigh() > 0) {
                        this.V += kGSong.getSizeHigh();
                    } else if (kGSong.getSqSize() > 0) {
                        this.V += (long) kGSong.getSqSize();
                    } else if (kGSong.getSize_320() > 0) {
                        this.V += (long) kGSong.getSize_320();
                    } else if (kGSong.getSize() > 0) {
                        this.V += kGSong.getSize();
                    } else {
                        this.V += (long) kGSong.getM4aSize();
                    }
                } else {
                    this.Q += kGSong.getMusicCloudInfo().e();
                    this.P += kGSong.getMusicCloudInfo().e();
                    this.S += kGSong.getMusicCloudInfo().e();
                    this.R += kGSong.getMusicCloudInfo().e();
                    this.T += kGSong.getMusicCloudInfo().e();
                    this.V += kGSong.getMusicCloudInfo().e();
                    if ((!f0.m0(kGSong.getCharge()) || !f0.v0(kGSong.getCharge())) && kGSong.getMixId() > 0) {
                        MusicTransParamEnenty musicTransParamEnenty2 = kGSong.getMusicTransParamEnenty();
                        this.Q += (long) kGSong.getM4aSize();
                        if (a2.f106038e) {
                            a2.D("SIMON", "song.getSize() == " + kGSong.getSize());
                        }
                        if (!zO) {
                            if (kGSong.getSize() > 0) {
                                this.P += kGSong.getSize();
                            } else {
                                this.P += (long) kGSong.getM4aSize();
                            }
                        } else if (kGSong.getSize() > 0) {
                            this.P += kGSong.getSize();
                        } else {
                            this.P += (long) kGSong.getM4aSize();
                        }
                        if (a2.f106038e) {
                            a2.D("SIMON", "song.getSize_320() == " + kGSong.getSize_320());
                        }
                        if (!zO) {
                            if (kGSong.getSize_320() > 0) {
                                this.S += (long) kGSong.getSize_320();
                            } else if (kGSong.getSize() > 0) {
                                this.S += kGSong.getSize();
                            } else {
                                this.S += (long) kGSong.getM4aSize();
                            }
                        } else if (kGSong.getSize_320() > 0) {
                            this.S += (long) kGSong.getSize_320();
                        } else if (kGSong.getSize() > 0) {
                            this.S += kGSong.getSize();
                        } else {
                            this.S += (long) kGSong.getM4aSize();
                        }
                        if (kGSong.getSqSize() > 0) {
                            this.R += (long) kGSong.getSqSize();
                        } else if (kGSong.getSize_320() > 0) {
                            this.R += (long) kGSong.getSize_320();
                        } else if (kGSong.getSize() > 0) {
                            this.R += kGSong.getSize();
                        } else {
                            this.R += (long) kGSong.getM4aSize();
                        }
                        if (this.C.size() > 1) {
                            this.f65786z = false;
                        }
                        if (kGSong.getSizeHigh() > 0) {
                            this.T += kGSong.getSizeHigh();
                        } else if (kGSong.getSqSize() > 0) {
                            this.T += (long) kGSong.getSqSize();
                        } else if (kGSong.getSize_320() > 0) {
                            this.T += (long) kGSong.getSize_320();
                        } else if (kGSong.getSize() > 0) {
                            this.T += kGSong.getSize();
                        } else {
                            this.T += (long) kGSong.getM4aSize();
                        }
                        if (kGSong.getSizeViperMastertape() > 0) {
                            this.V += kGSong.getSizeViperMastertape();
                        } else if (kGSong.getSizeHigh() > 0) {
                            this.V += kGSong.getSizeHigh();
                        } else if (kGSong.getSqSize() > 0) {
                            this.V += (long) kGSong.getSqSize();
                        } else if (kGSong.getSize_320() > 0) {
                            this.V += (long) kGSong.getSize_320();
                        } else if (kGSong.getSize() > 0) {
                            this.V += kGSong.getSize();
                        } else {
                            this.V += (long) kGSong.getM4aSize();
                        }
                    }
                }
            }
        }
    }

    public boolean U0(int i11) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 458556479013421L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return this.f65752e0 == i11;
    }

    public boolean V0() {
        ArrayList<KGSong> arrayList;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458333140710953L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (this.X == 0 && (arrayList = this.C) != null && arrayList.size() == 1) {
            KGSong kGSong = this.C.get(0);
            int[] iArr = this.f65780v;
            SongQuality songQuality = SongQuality.QUALITY_LOW;
            boolean zN0 = N0(iArr[songQuality.getType()], this.f65782w[songQuality.getType()]);
            int[] iArr2 = this.f65780v;
            SongQuality songQuality2 = SongQuality.QUALITY_STANDARD;
            boolean zN1 = N0(iArr2[songQuality2.getType()], this.f65782w[songQuality2.getType()]);
            int[] iArr3 = this.f65780v;
            SongQuality songQuality3 = SongQuality.QUALITY_HIGHEST;
            boolean zN2 = N0(iArr3[songQuality3.getType()], this.f65782w[songQuality3.getType()]);
            int[] iArr4 = this.f65780v;
            SongQuality songQuality4 = SongQuality.QUALITY_SUPER;
            boolean zN3 = N0(iArr4[songQuality4.getType()], this.f65782w[songQuality4.getType()]);
            int[] iArr5 = this.f65780v;
            SongQuality songQuality5 = SongQuality.QUALITY_HIFI_HIGH;
            boolean zN4 = N0(iArr5[songQuality5.getType()], this.f65782w[songQuality5.getType()]);
            int[] iArr6 = this.f65780v;
            SongQuality songQuality6 = SongQuality.QUALITY_VIPER_MASTERTAPE;
            boolean zN5 = N0(iArr6[c1(songQuality6)], this.f65782w[c1(songQuality6)]);
            if (kGSong.getSongQuality() == songQuality.getType()) {
                return zN0 || zN1 || zN2 || zN3;
            }
            if (kGSong.getSongQuality() == songQuality2.getType()) {
                return zN1 || zN2 || zN3;
            }
            if (kGSong.getSongQuality() == songQuality3.getType()) {
                return zN2 || zN3;
            }
            if (kGSong.getSongQuality() == songQuality4.getType()) {
                return zN3;
            }
            if (kGSong.getSongQuality() == songQuality5.getType()) {
                return zN4;
            }
            if (kGSong.getSongQuality() == songQuality6.getType()) {
                return zN5;
            }
        }
        return false;
    }

    public boolean X0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458599428686895L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        com.kugou.framework.musicfees.f fVar = this.f65783w0;
        return fVar != null && fVar.e1();
    }

    public void Y(boolean z11) {
        mb0.b bVar;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 458492054502958L).isSupported) {
            int type = ((com.kugou.android.common.widget.musicselect.c) this.f65766o.getItem(this.f65768p)).f65808d.getType();
            if (!this.M) {
                g1(type);
            }
            OnMusicReadyDownloadListener onMusicReadyDownloadListener = this.f65765n0;
            if (onMusicReadyDownloadListener != null) {
                onMusicReadyDownloadListener.a(SongQuality.intToSongQuality(type), z11, this.Z);
            }
            if (type == SongQuality.QUALITY_LOW.getType()) {
                bVar = mb0.b.W5;
            } else if (type == SongQuality.QUALITY_STANDARD.getType()) {
                bVar = mb0.b.V5;
            } else {
                bVar = type == SongQuality.QUALITY_HIGHEST.getType() ? mb0.b.U5 : mb0.b.T5;
            }
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(KGCommonApplication.getContext(), bVar));
            ILoadTaskAction iLoadTaskAction = this.F;
            if (iLoadTaskAction != null) {
                boolean z12 = false;
                pb0.b bVarF0 = f0(false, 4008);
                if ((this.f65756i0 || this.f65754g0) && (this.L || this.f65755h0 || this.M)) {
                    z12 = true;
                }
                iLoadTaskAction.q(type, bVarF0, z12);
            }
        }
    }

    public void Y0() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458384680319021L).isSupported) {
            for (int i11 = 0; i11 < this.B.size(); i11++) {
                com.kugou.android.common.widget.musicselect.c cVar = this.B.get(i11);
                if (cVar.f65808d == SongQuality.QUALITY_SUPER) {
                    if (this.C.size() == 1) {
                        cVar.f65807c += "(" + SystemUtils.I2(this.R) + ")";
                    } else {
                        cVar.f65807c += "(共" + SystemUtils.I2(this.R) + ")";
                    }
                }
                if (cVar.f65808d == SongQuality.QUALITY_HIGHEST) {
                    if (this.C.size() == 1) {
                        cVar.f65807c += "(" + SystemUtils.I2(this.S) + ")";
                    } else {
                        cVar.f65807c += "(共" + SystemUtils.I2(this.S) + ")";
                    }
                }
                if (cVar.f65808d == SongQuality.QUALITY_STANDARD) {
                    if (this.C.size() == 1) {
                        cVar.f65807c += "(" + SystemUtils.I2(this.P) + ")";
                    } else {
                        cVar.f65807c += "(共" + SystemUtils.I2(this.P) + ")";
                    }
                }
                if (cVar.f65808d == SongQuality.QUALITY_LOW) {
                    if (this.C.size() == 1) {
                        cVar.f65807c += "(" + SystemUtils.I2(this.Q) + ")";
                    } else {
                        cVar.f65807c += "(共" + SystemUtils.I2(this.Q) + ")";
                    }
                }
            }
        }
    }

    public boolean Z(SongQuality songQuality) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 458565068948015L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<?>> listB0 = this.f65748a0.b0();
        if (listB0 != null && listB0.size() != 0) {
            Iterator<com.kugou.common.musicfees.framework.a<?>> it = listB0.iterator();
            while (it.hasNext()) {
                if (f0.t(it.next(), songQuality, X0())) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean a0(SongQuality songQuality) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 458535004176936L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        List<com.kugou.common.musicfees.framework.a<?>> listB0 = this.f65748a0.b0();
        if (listB0 != null && listB0.size() != 0) {
            for (com.kugou.common.musicfees.framework.a<?> aVar : listB0) {
                if (aVar != null) {
                    if (aVar.b() != null) {
                        com.kugou.common.musicfees.mediastore.entity.e eVarF = da0.j.f(aVar.b(), songQuality);
                        if (eVarF != null && (f0.e(eVarF) || f0.A0(eVarF))) {
                            return true;
                        }
                    } else if (X0() && (aVar.a() instanceof KGSong)) {
                        KGSong kGSong = (KGSong) aVar.a();
                        if ((!f0.n0(kGSong.getCharge()) && f0.q0(kGSong.getFailProcess(), kGSong.getPayType())) || MusicPkgFeeUtilsV3.n(kGSong.getMusicTransParamEnenty())) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void a1(View view) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(view, this, 458457694764078L).isSupported) {
            com.kugou.framework.musicfees.f fVar = this.f65783w0;
            if (fVar != null) {
                fVar.q1(true);
                this.f65783w0.y1(this.K);
            }
            Q();
        }
    }

    public void b1() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458315960841261L).isSupported) {
            int i11 = this.f65785y;
            if (i11 == -1 || this.f65784x < i11) {
                if (P0()) {
                    return;
                }
                com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, this.f106859g.getResources().getString(R.string.kg_download_alreadydownlaod_tips_title), 1).show();
                dismissToBottom();
                return;
            }
            com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, this.f106859g.getResources().getString(R.string.kg_download_alreadydownlaodhighest_tips_title), 1).show();
            dismissToBottom();
            ILoadTaskAction iLoadTaskAction = this.E;
            if (iLoadTaskAction != null) {
                iLoadTaskAction.a();
            }
            ArrayList<KGSong> arrayList = this.C;
            if (arrayList == null || arrayList.size() <= 0) {
                return;
            }
            com.kugou.android.scan.util.a.a(this.C.get(0).getMixId());
        }
    }

    public com.kugou.framework.musicfees.f c0() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 458582248817707L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (com.kugou.framework.musicfees.f) swordProxyResultProxy0Arg.result;
            }
        }
        return this.f65783w0;
    }

    public int c1(SongQuality songQuality) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 458337435678250L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        if (songQuality == SongQuality.QUALITY_VIPER_MASTERTAPE) {
            return 5;
        }
        return songQuality.getType();
    }

    @Override // com.kugou.common.widget.PopupDialog, com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, com.kugou.common.dialog.control.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458427629992495L).isSupported) {
            AbsFrameworkActivity absFrameworkActivity = this.H;
            if (absFrameworkActivity != null && !absFrameworkActivity.isFinishing()) {
                super.dismissToBottom();
            }
            j jVar = this.f65763m0;
            if (jVar != null) {
                uv.b.unregisterReceiver(jVar);
            }
            EventBus.getDefault().unregister(this);
        }
    }

    @Override // com.kugou.common.widget.KGBottomDialog, com.kugou.common.widget.PopupDialog
    public void dismissToBottom() {
        AbsFrameworkActivity absFrameworkActivity;
        if ((SwordSwitches.switches5 != null && SwordProxy.proxy0Arg(this, 458431924960296L).isSupported) || (absFrameworkActivity = this.H) == null || absFrameworkActivity.isFinishing()) {
            return;
        }
        this.f65753f0 = true;
        super.dismissToBottom();
    }

    public pb0.b f0(boolean z11, int i11) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Boolean.valueOf(z11), Integer.valueOf(i11), this, 458393270253615L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (pb0.b) swordProxyResultProxy2Arg.result;
            }
        }
        e0().v(z11);
        if (!z11) {
            e0().n(i11);
        }
        if (ob0.m.h(e0().j())) {
            e0().w(-1);
        } else {
            e0().w(hx.a.H());
        }
        return e0();
    }

    public void h1(List<com.kugou.common.musicfees.framework.a<?>> list) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(list, this, 458573658883113L).isSupported) {
            this.f65779u0 = list;
        }
    }

    public void i1(AbsFrameworkActivity absFrameworkActivity, com.kugou.android.ads.entity.a aVar) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(absFrameworkActivity, aVar, this, 458449104829484L).isSupported) {
            this.G = aVar;
            String strG = com.kugou.android.ads.g.g(aVar.f31913b);
            if (a2.f106038e) {
                a2.m(f65747x0, "setIvAds(): mCanShowAds: " + this.I);
            }
            boolean zB = com.kugou.android.ads.e.b(CommonSettingPrefs.Q0().P1());
            if (!TextUtils.isEmpty(strG) && this.I && !zB) {
                try {
                    com.kugou.android.advertise.a.b(aVar.f31918g);
                    com.kugou.android.advertise.a.a(com.kugou.android.ads.g.b(aVar), 9);
                } catch (OutOfMemoryError e11) {
                    e11.printStackTrace();
                }
            }
            i0(absFrameworkActivity);
        }
    }

    public void l1(OnMusicReadyDownloadListener onMusicReadyDownloadListener) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(onMusicReadyDownloadListener, this, 458496349470255L).isSupported) {
            this.f65765n0 = onMusicReadyDownloadListener;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 == nl.i.closeAdTag) {
            AdcloseDialog adcloseDialog = new AdcloseDialog(this.H);
            adcloseDialog.a0(new c());
            adcloseDialog.show();
            return;
        }
        if (id2 == nl.i.iv_ads) {
            int i11 = this.G.f31916e;
            if (i11 == 0) {
                BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getContext(), mb0.b.Fw));
                ILoadTaskAction iLoadTaskAction = this.E;
                if (iLoadTaskAction != null) {
                    iLoadTaskAction.c();
                    return;
                }
                return;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    return;
                }
                BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getContext(), mb0.b.Gw));
                SystemUtils.p6(this.H, com.kugou.android.advertise.utils.d.a(com.kugou.android.ads.g.j(this.G.f31917f)));
                ILoadTaskAction iLoadTaskAction2 = this.E;
                if (iLoadTaskAction2 != null) {
                    iLoadTaskAction2.c();
                    return;
                }
                return;
            }
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getContext(), mb0.b.Gw));
            if (!SystemUtils.G3(this.f106859g)) {
                r4.w(this.f106859g, R.string.no_network);
                return;
            }
            if (!hx.a.m2()) {
                SystemUtils.e6(this.f106859g);
                return;
            }
            com.kugou.android.ads.entity.a aVar = this.G;
            KugouWebUtils.openWebFragment(aVar.f31915d, com.kugou.android.advertise.utils.d.a(com.kugou.android.ads.g.j(aVar.f31917f)));
            ILoadTaskAction iLoadTaskAction3 = this.E;
            if (iLoadTaskAction3 != null) {
                iLoadTaskAction3.c();
            }
        }
    }

    @Override // com.kugou.common.widget.KGBottomDialog, com.kugou.common.widget.PopupDialog
    public void onDismiss() {
        AbsFrameworkActivity absFrameworkActivity;
        if ((SwordSwitches.switches5 != null && SwordProxy.proxy0Arg(this, 458414745090604L).isSupported) || (absFrameworkActivity = this.H) == null || absFrameworkActivity.isFinishing()) {
            return;
        }
        super.dismiss();
    }

    public void onEventMainThread(SkinChangedEvent skinChangedEvent) {
        com.kugou.android.common.widget.musicselect.b bVar;
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(skinChangedEvent, this, 458608018621993L).isSupported) && (bVar = this.f65766o) != null) {
            bVar.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy4Arg(adapterView, view, Integer.valueOf(i11), Long.valueOf(j11), this, 458444809862187L).isSupported) {
            g gVar = new g(i11, view);
            m.g(new p(12821343, "click").i("" + g0()).n(this.f65771q0 <= 0 ? "1" : "2").o(this.f65766o.f65791c ? "1" : "0").p("" + this.B.get(i11).f65808d.getType()));
            if (PermissionHandler.hasStoragePermission(this.f106859g)) {
                gVar.run();
            } else {
                R(this.H, gVar);
            }
        }
    }

    @Override // com.kugou.common.dialog.control.g, android.app.Dialog
    public boolean onTouchEvent(@NonNull MotionEvent motionEvent) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(motionEvent, this, 458590838752301L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (isOutOfBounds(getContext(), motionEvent)) {
            dismissToBottom();
            ILoadTaskAction iLoadTaskAction = this.E;
            if (iLoadTaskAction != null) {
                iLoadTaskAction.a();
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.kugou.common.widget.KGBottomDialog, com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, android.app.Dialog
    public void show() {
        r1();
        X();
        W(true, -1);
    }

    @Override // com.kugou.common.widget.KGBottomDialog, com.kugou.common.widget.PopupDialog
    public void showFromBottom() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 458419040057901L).isSupported) {
            r1();
            X();
            W(true, -1);
            if (this.f65753f0) {
                return;
            }
            V();
        }
    }

    public void u1(boolean z11) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 458552184046124L).isSupported) {
            if (!z11 || !da0.g.k()) {
                this.f65752e0 = 0;
                return;
            }
            List<com.kugou.common.musicfees.framework.a<?>> listB0 = this.f65748a0.b0();
            if (listB0 == null || listB0.size() <= 0 || listB0.get(0).b() == null || !da0.g.p(listB0.get(0).b())) {
                return;
            }
            this.f65752e0 = 1;
        }
    }

    public void v1(Bundle bundle) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(bundle, this, 458569363915816L).isSupported) {
            this.f65779u0 = this.E.b(7);
            this.Y = bundle;
            if (this.C.size() == 1) {
                this.W = d0(2);
                int i11 = this.f65768p;
                if (i11 >= 0 && i11 + 1 <= this.f65766o.getCount()) {
                    SongQuality songQuality = this.B.get(this.f65768p).f65808d;
                    SongQuality songQuality2 = this.W;
                    if (songQuality2 != null && songQuality != null) {
                        if (songQuality2.getType() > songQuality.getType()) {
                            this.f65779u0 = null;
                        } else {
                            this.f65779u0 = this.E.b(8);
                        }
                    }
                }
                if (this.C.get(0).getMusicCloudInfo() != null) {
                    if (f0.U(this.C.get(0).getCharge())) {
                        this.f65755h0 = true;
                    }
                    this.f65754g0 = true;
                }
            }
            B0();
        }
    }

    public void w1(boolean z11) {
        int i11;
        int i12;
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 458487759535661L).isSupported) && (i11 = this.f65768p) >= 0 && i11 + 1 <= this.f65766o.getCount()) {
            if (i4.d(this.f65757j0)) {
                this.F.G(this.f65757j0);
            }
            boolean zP = (!com.kugou.android.useraccount.vippage.i.k() || hx.a.f2()) ? false : P();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("hasCoinBugMusic: ");
            sb2.append(zP);
            sb2.append(", getNormalBatchDownloadIgnoreAuthentication = ");
            sb2.append(com.kugou.android.useraccount.vippage.i.k());
            sb2.append(", !isMusicPackOrVipState = ");
            sb2.append(!hx.a.f2());
            Log.e("FeeLimitedFreeDataMgr", sb2.toString());
            com.kugou.android.common.widget.musicselect.c cVar = (com.kugou.android.common.widget.musicselect.c) this.f65766o.getItem(this.f65768p);
            if (!zP && !hx.a.f2() && a0(cVar.f65808d)) {
                SongQuality songQuality = cVar.f65808d;
                if (songQuality != SongQuality.QUALITY_STANDARD) {
                    if (songQuality == SongQuality.QUALITY_VIPER_MASTERTAPE) {
                        i12 = FeeFrontInterceptDialogUtils.SOURCE.VIPER_MASTERTAPE;
                    } else {
                        i12 = songQuality == SongQuality.QUALITY_HIFI_HIGH ? FeeFrontInterceptDialogUtils.SOURCE.HIRES : FeeFrontInterceptDialogUtils.SOURCE.SQ;
                    }
                    com.kugou.android.song25mode.f.o().L(i12, "download");
                    ILoadTaskAction iLoadTaskAction = this.E;
                    if (iLoadTaskAction != null) {
                        iLoadTaskAction.c();
                        return;
                    }
                    return;
                }
                if (!hx.a.G2()) {
                    new NeedCTVipDialog(this.H, true).show();
                    ILoadTaskAction iLoadTaskAction2 = this.E;
                    if (iLoadTaskAction2 != null) {
                        iLoadTaskAction2.c();
                        return;
                    }
                    return;
                }
            }
            Y(z11);
        }
    }
}
