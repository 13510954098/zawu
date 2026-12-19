package com.kugou.android.mymusic.localmusic;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.kugou.android.app.NavigationUtils;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.android.common.delegate.ListDelegate;
import com.kugou.android.common.entity.KGMusic;
import com.kugou.android.common.entity.LocalMusic;
import com.kugou.android.download.stat.DownloadTraceModel;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.base.page.PageInfoAnnotation;
import com.kugou.common.dialog8.OnPopDialogClickListener;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.setting.DefaultPrefs;
import com.kugou.common.skinpro.entity.SkinColorType;
import com.kugou.common.skinpro.widget.SkinCustomCheckbox;
import com.kugou.common.skinpro.widget.SkinDrawableTextView;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.i4;
import com.kugou.common.utils.w1;
import com.kugou.framework.musicfees.feefront.FeeFrontInterceptDialogUtils;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.kugou.framework.statistics.easytrace.task.MusicActionTask;
import com.kugou.ktv.ums.util.CommonUtil;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import de.greenrobot.event.EventBus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import rx.Observable;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.functions.Func1;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes12.dex */
@PageInfoAnnotation(id = 383686013)
public class LocalUpgradeFragment extends DelegateFragment {
    public static List<com.kugou.android.mymusic.localmusic.protocol.g.b> E;
    private int A;
    private com.kugou.framework.musicfees.ui.k B;
    private SongQuality C;
    private com.kugou.common.dialog8.popdialogs.c D;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Button f79222c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Button f79223d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Button f79224e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f79225f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private View f79226g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private View f79227h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private View f79228i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private TextView f79229j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private SkinDrawableTextView f79230k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private TextView f79232m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private SkinCustomCheckbox f79233n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private SongQuality f79234o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private View f79235p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ViewGroup f79236q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ViewGroup f79237r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private BroadcastReceiver f79238s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private BroadcastReceiver f79239t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Subscription f79240u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Subscription f79241v;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private n f79245z;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final m f79221b = new m();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f79231l = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    boolean f79242w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final com.kugou.android.mymusic.localmusic.protocol.g f79243x = new com.kugou.android.mymusic.localmusic.protocol.g();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private List<com.kugou.android.mymusic.localmusic.protocol.g.b> f79244y = null;

    class a implements Func1<List<com.kugou.android.mymusic.localmusic.protocol.g.b>, Object> {
        a() {
        }

        @Override // rx.functions.Func1
        public Object call(List<com.kugou.android.mymusic.localmusic.protocol.g.b> list) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(list, this, 250078766431257L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return swordProxyResultProxy1Arg.result;
                }
            }
            LocalUpgradeFragment localUpgradeFragment = LocalUpgradeFragment.this;
            if (localUpgradeFragment.f79242w) {
                return null;
            }
            localUpgradeFragment.f79244y = list;
            if (LocalUpgradeFragment.this.f79236q != null) {
                if (a2.f106038e) {
                    a2.F("vz-LocalUpgradeFragment", "onFragmentInit-initContentView");
                }
                LocalUpgradeFragment.this.ge();
            }
            if (!a2.O()) {
                return null;
            }
            a2.q("vz-LocalUpgradeFragment", "获取本地音乐数据完成 " + LocalUpgradeFragment.this.f79244y.size());
            return null;
        }
    }

    class b implements Func1<Object, List<com.kugou.android.mymusic.localmusic.protocol.g.b>> {
        final /* synthetic */ boolean val$finalIsNetException;

        b(boolean z11) {
            this.val$finalIsNetException = z11;
        }

        @Override // rx.functions.Func1
        public List<com.kugou.android.mymusic.localmusic.protocol.g.b> call(Object obj) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(obj, this, 251332896900125L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (List) swordProxyResultProxy1Arg.result;
                }
            }
            if (LocalUpgradeFragment.this.f79242w) {
                if (!a2.f106038e) {
                    return null;
                }
                a2.q("vz123", "onFragmentInit error ");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (this.val$finalIsNetException) {
                LocalUpgradeFragment.this.A = -1;
            } else {
                LocalUpgradeFragment localUpgradeFragment = LocalUpgradeFragment.this;
                localUpgradeFragment.A = localUpgradeFragment.f79243x.b(arrayList, false);
            }
            LocalUpgradeFragment.this.waitForFragmentFirstStart();
            return arrayList;
        }
    }

    class c implements ListDelegate.OnListEventListener {
        c() {
        }

        @Override // com.kugou.android.common.delegate.ListDelegate.OnListEventListener
        public void F(int i11) {
            if (SwordSwitches.switches3 != null) {
                boolean z11 = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 246574073065497L).isSupported;
            }
        }

        @Override // com.kugou.android.common.delegate.ListDelegate.OnListEventListener
        public boolean P(int i11) {
            if (SwordSwitches.switches3 == null) {
                return false;
            }
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 246578368032794L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
            return false;
        }

        @Override // com.kugou.android.common.delegate.ListDelegate.OnListEventListener
        public void onListItemClick(ListView listView, View view, int i11, long j11) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy4Arg(listView, view, Integer.valueOf(i11), Long.valueOf(j11), this, 246586957967388L).isSupported) {
                LocalUpgradeFragment.this.f79221b.k(listView, view, i11, j11);
                LocalUpgradeFragment.this.re();
            }
        }

        @Override // com.kugou.android.common.delegate.ListDelegate.OnListEventListener
        public void s(MenuItem menuItem, int i11, View view) {
            if (SwordSwitches.switches3 != null) {
                boolean z11 = SwordProxy.proxy3Arg(menuItem, Integer.valueOf(i11), view, this, 246582663000091L).isSupported;
            }
        }
    }

    class d implements OnPopDialogClickListener {
        final /* synthetic */ SongQuality val$q;

        d(SongQuality songQuality) {
            this.val$q = songQuality;
        }

        @Override // com.kugou.common.dialog8.OnDialogClickListener
        public void onNegativeClick() {
            if (SwordSwitches.switches3 != null) {
                boolean z11 = SwordProxy.proxy0Arg(this, 251075198858777L).isSupported;
            }
        }

        @Override // com.kugou.common.dialog8.OnDialogClickListener
        public void onOptionClick(com.kugou.common.dialog8.h hVar) {
            if (SwordSwitches.switches3 != null) {
                boolean z11 = SwordProxy.proxy1Arg(hVar, this, 251070903891480L).isSupported;
            }
        }

        @Override // com.kugou.common.dialog8.OnPopDialogClickListener
        public void onPositiveClick() {
            MusicActionTask.SelectedMode selectedMode;
            LocalMusic[] localMusicArrG = LocalUpgradeFragment.this.f79221b.g();
            if (localMusicArrG.length == LocalUpgradeFragment.this.f79221b.getCount()) {
                selectedMode = MusicActionTask.SelectedMode.ALl;
            } else {
                selectedMode = localMusicArrG.length == 1 ? MusicActionTask.SelectedMode.Single : MusicActionTask.SelectedMode.Mutil;
            }
            DownloadTraceModel downloadTraceModel = new DownloadTraceModel();
            downloadTraceModel.w(selectedMode);
            downloadTraceModel.z("单曲");
            downloadTraceModel.x("升级音质");
            downloadTraceModel.r(localMusicArrG.length);
            if (localMusicArrG.length > 0) {
                downloadTraceModel.v(localMusicArrG[0].getSource());
            }
            LocalUpgradeFragment localUpgradeFragment = LocalUpgradeFragment.this;
            localUpgradeFragment.downloadMusics(localUpgradeFragment.f79221b.g(), false, false, this.val$q.getType(), downloadTraceModel);
        }
    }

    static /* synthetic */ class e {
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
        }
    }

    class f implements Runnable {
        final /* synthetic */ SongQuality val$q;

        f(SongQuality songQuality) {
            this.val$q = songQuality;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zM = da0.h.m(this.val$q.getType());
            int i11 = FeeFrontInterceptDialogUtils.SOURCE.SQ;
            if (zM) {
                if (hx.a.B2() || !LocalUpgradeFragment.this.f79221b.d()) {
                    LocalUpgradeFragment.this.le(this.val$q);
                    return;
                } else {
                    com.kugou.android.song25mode.f.o().H(FeeFrontInterceptDialogUtils.SOURCE.SQ);
                    return;
                }
            }
            if (this.val$q.equals(SongQuality.QUALITY_VIPER_MASTERTAPE)) {
                i11 = FeeFrontInterceptDialogUtils.SOURCE.VIPER_MASTERTAPE;
            } else if (this.val$q.equals(SongQuality.QUALITY_HIFI_HIGH)) {
                i11 = FeeFrontInterceptDialogUtils.SOURCE.HIRES;
            }
            com.kugou.android.song25mode.f.o().H(i11);
        }
    }

    class g implements View.OnClickListener {
        final /* synthetic */ View val$loading;
        final /* synthetic */ View val$mRefreshView;

        g(View view, View view2) {
            this.val$mRefreshView = view;
            this.val$loading = view2;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.val$mRefreshView.setVisibility(8);
            if (this.val$loading != null) {
                LocalUpgradeFragment.this.f79236q.addView(this.val$loading);
            }
            LocalUpgradeFragment.this.fe();
        }
    }

    class h implements View.OnClickListener {
        h() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommonUtil.h()) {
                return;
            }
            LocalUpgradeFragment.this.ce(SongQuality.QUALITY_HIGHEST);
        }
    }

    class i implements View.OnClickListener {
        i() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommonUtil.h()) {
                return;
            }
            LocalUpgradeFragment.this.ce(SongQuality.QUALITY_SUPER);
        }
    }

    class j implements View.OnClickListener {
        j() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommonUtil.h()) {
                return;
            }
            LocalUpgradeFragment.this.ce(SongQuality.QUALITY_HIFI_HIGH);
        }
    }

    class k implements View.OnClickListener {
        k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            LocalUpgradeFragment localUpgradeFragment = LocalUpgradeFragment.this;
            localUpgradeFragment.f79221b.m(!localUpgradeFragment.f79233n.isChecked());
            LocalUpgradeFragment.this.re();
        }
    }

    class l extends BroadcastReceiver {

        class a implements Func1<Object, Object> {
            a() {
            }

            @Override // rx.functions.Func1
            public Object call(Object obj) {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(obj, this, 252402343772702L);
                    if (swordProxyResultProxy1Arg.isSupported) {
                        return swordProxyResultProxy1Arg.result;
                    }
                }
                LocalUpgradeFragment localUpgradeFragment = LocalUpgradeFragment.this;
                if (localUpgradeFragment.f79242w || obj == null) {
                    return null;
                }
                localUpgradeFragment.f79221b.p((List) obj);
                LocalUpgradeFragment.this.re();
                LocalUpgradeFragment.this.f79221b.notifyDataSetChanged();
                return null;
            }
        }

        class b implements Func1<Object, Object> {
            b() {
            }

            @Override // rx.functions.Func1
            public Object call(Object obj) {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(obj, this, 246466698881560L);
                    if (swordProxyResultProxy1Arg.isSupported) {
                        return swordProxyResultProxy1Arg.result;
                    }
                }
                LocalUpgradeFragment localUpgradeFragment = LocalUpgradeFragment.this;
                if (localUpgradeFragment.f79242w) {
                    return null;
                }
                com.kugou.android.mymusic.localmusic.protocol.g unused = localUpgradeFragment.f79243x;
                return com.kugou.android.mymusic.localmusic.protocol.g.c();
            }
        }

        l() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(context, intent, this, 243992797682200L).isSupported) {
                String action = intent.getAction();
                if (!"com.kugou.android.action.ACTION_DOWNLOAD_SONG_FINISH".equals(action)) {
                    if ("com.kugou.android.add_to_download_manager".equals(action)) {
                        LocalUpgradeFragment.this.f79241v = Observable.P(null).f0(Schedulers.io()).T(new b()).f0(AndroidSchedulers.mainThread()).T(new a()).C0();
                        return;
                    }
                    return;
                }
                if (a2.f106038e) {
                    a2.D("vz-LocalUpgradeFragment", "ACTION_DOWNLOAD_SONG_FINISH");
                }
                String stringExtra = intent.getStringExtra("download_finish_music_hash");
                int intExtra = intent.getIntExtra("download_finish_quelity_type", -1);
                LocalUpgradeFragment.this.ie();
                LocalUpgradeFragment.this.f79221b.o(stringExtra, intExtra);
            }
        }
    }

    static class m extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<com.kugou.android.mymusic.localmusic.protocol.g.b> f79246b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f79247c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f79248d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f79249e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f79250f = 0;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f79251g = 0;

        protected static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            View f79252a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            SkinCustomCheckbox f79253b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            TextView f79254c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            TextView f79255d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            TextView f79256e;

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            TextView f79257f;

            /* JADX INFO: renamed from: g, reason: collision with root package name */
            TextView f79258g;

            /* JADX INFO: renamed from: h, reason: collision with root package name */
            TextView f79259h;

            /* JADX INFO: renamed from: i, reason: collision with root package name */
            TextView f79260i;

            /* JADX INFO: renamed from: j, reason: collision with root package name */
            com.kugou.android.mymusic.localmusic.protocol.g.b f79261j;

            /* JADX INFO: renamed from: k, reason: collision with root package name */
            View f79262k;

            a(View view) {
                this.f79252a = view;
                this.f79253b = (SkinCustomCheckbox) view.findViewById(nl.i.checkBox);
                this.f79254c = (TextView) this.f79252a.findViewById(nl.i.song_name);
                this.f79256e = (TextView) this.f79252a.findViewById(nl.i.file_size);
                this.f79257f = (TextView) this.f79252a.findViewById(nl.i.hq_file_size);
                this.f79258g = (TextView) this.f79252a.findViewById(nl.i.sq_file_size);
                this.f79259h = (TextView) this.f79252a.findViewById(nl.i.hifi_file_size);
                this.f79260i = (TextView) this.f79252a.findViewById(nl.i.tv_downloading);
                this.f79255d = (TextView) this.f79252a.findViewById(nl.i.local_upgrade_fake_quelity_tv);
                this.f79262k = this.f79252a.findViewById(nl.i.local_upgrade_item_left_llyout);
                this.f79252a.setTag(this);
            }

            public com.kugou.android.mymusic.localmusic.protocol.g.b a() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 250680061861405L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return (com.kugou.android.mymusic.localmusic.protocol.g.b) swordProxyResultProxy0Arg.result;
                    }
                }
                return this.f79261j;
            }

            void b(com.kugou.android.mymusic.localmusic.protocol.g.b bVar) {
                int i11;
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(bVar, this, 250671471926811L).isSupported) {
                    this.f79261j = bVar;
                    this.f79254c.setText(bVar.f79880a.getTrackName());
                    int i12 = e.$SwitchMap$com$kugou$common$entity$SongQuality[bVar.e().ordinal()];
                    long size320 = -1;
                    if (i12 == 1) {
                        i11 = nl.g.kg_ic_audio_item_low_mark;
                    } else if (i12 == 2) {
                        i11 = nl.g.kg_ic_audio_item_normal_mark;
                    } else if (i12 == 3) {
                        i11 = R.drawable.img_tagofsong_hq;
                        size320 = bVar.f79880a.getSize320();
                    } else if (i12 == 4) {
                        i11 = R.drawable.img_tagofsong_sq;
                        size320 = bVar.f79880a.getSqSize();
                    } else if (i12 != 5) {
                        i11 = 0;
                    } else {
                        i11 = R.drawable.img_tagofsong_hires;
                        size320 = bVar.f79880a.getSizeHigh();
                    }
                    Drawable drawable = this.f79256e.getResources().getDrawable(i11);
                    if (bVar.h()) {
                        drawable.setAlpha(76);
                        this.f79255d.setVisibility(0);
                    } else {
                        drawable.setAlpha(255);
                        this.f79255d.setVisibility(4);
                    }
                    String str = null;
                    this.f79256e.setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
                    if (!bVar.a()) {
                        if (bVar.g()) {
                            if (bVar.f79880a.getFile() != null) {
                                this.f79256e.setText(bVar.f79880a.getFile().V());
                            }
                            str = "正在下载";
                        } else if (bVar.f()) {
                            this.f79256e.setText(SystemUtils.I2(size320));
                            str = "升级完成";
                        }
                        if (str == null) {
                            w1.k(str);
                            return;
                        }
                        this.f79253b.setIsNotCheck(true);
                        this.f79257f.setVisibility(4);
                        this.f79258g.setVisibility(4);
                        this.f79259h.setVisibility(4);
                        this.f79260i.setVisibility(0);
                        this.f79260i.setText(str);
                        return;
                    }
                    if (bVar.f79880a.getFile() != null) {
                        this.f79256e.setText(bVar.f79880a.getFile().V());
                    }
                    this.f79253b.setChecked(bVar.i());
                    this.f79253b.setIsNotCheck(false);
                    this.f79260i.setVisibility(8);
                    if (bVar.b()) {
                        this.f79257f.setVisibility(0);
                        this.f79257f.setText(SystemUtils.I2(bVar.f79880a.getSize320()));
                    } else {
                        this.f79257f.setVisibility(8);
                    }
                    if (bVar.d()) {
                        this.f79258g.setVisibility(0);
                        this.f79258g.setText(SystemUtils.I2(bVar.f79880a.getSqSize()));
                    } else {
                        this.f79258g.setVisibility(8);
                    }
                    if (!bVar.c()) {
                        this.f79259h.setVisibility(8);
                    } else {
                        this.f79259h.setVisibility(0);
                        this.f79259h.setText(SystemUtils.I2(bVar.f79880a.getSizeHigh()));
                    }
                }
            }

            public boolean c() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 250675766894108L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
                    }
                }
                boolean z11 = !this.f79253b.isChecked();
                this.f79253b.setChecked(z11);
                return z11;
            }
        }

        m() {
        }

        private View c(ViewGroup viewGroup) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(viewGroup, this, 251646429517342L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (View) swordProxyResultProxy1Arg.result;
                }
            }
            return new a(((LayoutInflater) viewGroup.getContext().getSystemService("layout_inflater")).inflate(nl.l.kg_local_upgrade_list_item, viewGroup, false)).f79252a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(String str, int i11) {
            if ((SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(str, Integer.valueOf(i11), this, 251607774811165L).isSupported) && this.f79246b != null && !TextUtils.isEmpty(str) && i11 >= 0) {
                for (com.kugou.android.mymusic.localmusic.protocol.g.b bVar : this.f79246b) {
                    if (bVar.g() && str.equals(bVar.f79880a.getFile().V0())) {
                        bVar.k(SongQuality.intToSongQuality(i11));
                        bVar.l();
                        notifyDataSetChanged();
                        if (a2.f106038e) {
                            a2.m("vz-LocalUpgradeFragment", "updateUpgradeListDownloadedState");
                            return;
                        }
                        return;
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void p(List<KGMusic> list) {
            List<com.kugou.android.mymusic.localmusic.protocol.g.b> list2;
            if ((SwordSwitches.switches3 != null && SwordProxy.proxy1Arg(list, this, 251612069778462L).isSupported) || (list2 = this.f79246b) == null || list == null) {
                return;
            }
            this.f79247c = 0L;
            this.f79248d = 0L;
            this.f79249e = 0L;
            this.f79250f = 0;
            this.f79251g = 0;
            for (com.kugou.android.mymusic.localmusic.protocol.g.b bVar : list2) {
                if (!bVar.a()) {
                    this.f79251g++;
                } else if (com.kugou.android.mymusic.localmusic.protocol.g.e(list, bVar.f79880a)) {
                    bVar.m();
                    this.f79251g++;
                } else if (bVar.i()) {
                    if (bVar.b()) {
                        this.f79247c += bVar.f79880a.getSize320();
                    }
                    if (bVar.d()) {
                        this.f79248d += bVar.f79880a.getSqSize();
                    }
                    if (bVar.c()) {
                        this.f79249e += bVar.f79880a.getSizeHigh();
                    }
                    this.f79250f++;
                }
            }
        }

        public boolean d() {
            com.kugou.common.musicfees.mediastore.entity.e eVar;
            List<com.kugou.common.musicfees.mediastore.entity.e> listL;
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 251603479843868L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
                }
            }
            List<com.kugou.android.mymusic.localmusic.protocol.g.b> list = this.f79246b;
            boolean z11 = false;
            if (list != null && this.f79250f > 0) {
                loop0: for (com.kugou.android.mymusic.localmusic.protocol.g.b bVar : list) {
                    if (bVar.i() && (eVar = bVar.f79883d) != null && (listL = eVar.L()) != null && !listL.isEmpty()) {
                        for (com.kugou.common.musicfees.mediastore.entity.e eVar2 : listL) {
                            if (eVar2.w() == 4) {
                                z11 = eVar2.N() == 0;
                                if (!z11) {
                                    break loop0;
                                }
                                Log.d("mhs", "exitHQFeeMusic hit， relatedGood = " + eVar2.A() + ", id = " + eVar2.x());
                                break loop0;
                            }
                        }
                    }
                }
            }
            return z11;
        }

        public int e() {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 251633544615451L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                }
            }
            return getCount() - this.f79251g;
        }

        public int f() {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 251629249648154L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                }
            }
            return this.f79250f;
        }

        public LocalMusic[] g() {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 251599184876571L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (LocalMusic[]) swordProxyResultProxy0Arg.result;
                }
            }
            int i11 = this.f79250f;
            LocalMusic[] localMusicArr = new LocalMusic[i11];
            List<com.kugou.android.mymusic.localmusic.protocol.g.b> list = this.f79246b;
            if (list != null && i11 > 0) {
                int i12 = 0;
                for (com.kugou.android.mymusic.localmusic.protocol.g.b bVar : list) {
                    if (bVar.i()) {
                        bVar.f79880a.setSource("/本地音乐/升级音质");
                        localMusicArr[i12] = bVar.f79880a;
                        i12++;
                    }
                }
            }
            return localMusicArr;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            List<com.kugou.android.mymusic.localmusic.protocol.g.b> list = this.f79246b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 251586299974680L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return swordProxyResultProxy1Arg.result;
                }
            }
            return Integer.valueOf(i11);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(Integer.valueOf(i11), view, viewGroup, this, 251590594941977L);
                if (swordProxyResultProxy3Arg.isSupported) {
                    return (View) swordProxyResultProxy3Arg.result;
                }
            }
            if (view == null) {
                view = c(viewGroup);
            }
            ((a) view.getTag()).b(this.f79246b.get(i11));
            return view;
        }

        public long h() {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 251616364745759L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Long) swordProxyResultProxy0Arg.result).longValue();
                }
            }
            return this.f79247c;
        }

        public long i() {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 251624954680857L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Long) swordProxyResultProxy0Arg.result).longValue();
                }
            }
            return this.f79249e;
        }

        public long j() {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 251620659713560L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Long) swordProxyResultProxy0Arg.result).longValue();
                }
            }
            return this.f79248d;
        }

        public void k(ListView listView, View view, int i11, long j11) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy4Arg(listView, view, Integer.valueOf(i11), Long.valueOf(j11), this, 251594889909274L).isSupported) {
                a aVar = (a) view.getTag();
                if (aVar.a().a()) {
                    l(aVar.c(), Integer.valueOf(i11));
                    BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(KGCommonApplication.getContext(), mb0.b.f161330x7));
                }
            }
        }

        void l(boolean z11, Integer num) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(Boolean.valueOf(z11), num, this, 251637839582748L).isSupported) {
                com.kugou.android.mymusic.localmusic.protocol.g.b bVar = this.f79246b.get(num.intValue());
                if (bVar.j(z11)) {
                    int i11 = z11 ? 1 : -1;
                    if (bVar.b()) {
                        this.f79247c += ((long) i11) * bVar.f79880a.getSize320();
                    }
                    if (bVar.d()) {
                        this.f79248d += ((long) i11) * bVar.f79880a.getSqSize();
                    }
                    if (bVar.c()) {
                        this.f79249e += ((long) i11) * bVar.f79880a.getSizeHigh();
                    }
                    this.f79250f += i11;
                    if (a2.O()) {
                        w1.n(this.f79250f >= 0);
                    }
                }
                notifyDataSetChanged();
                if (a2.f106038e) {
                    a2.D("vz-LocalUpgradeFragment", "select " + this.f79247c + ", " + this.f79248d);
                }
            }
        }

        public void m(boolean z11) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 251642134550045L).isSupported) {
                this.f79247c = 0L;
                this.f79248d = 0L;
                this.f79249e = 0L;
                this.f79250f = 0;
                this.f79251g = 0;
                List<com.kugou.android.mymusic.localmusic.protocol.g.b> list = this.f79246b;
                if (list == null) {
                    return;
                }
                for (com.kugou.android.mymusic.localmusic.protocol.g.b bVar : list) {
                    if (bVar.a()) {
                        bVar.j(z11);
                        if (z11) {
                            if (bVar.b()) {
                                this.f79247c += bVar.f79880a.getSize320();
                            }
                            if (bVar.d()) {
                                this.f79248d += bVar.f79880a.getSqSize();
                            }
                            if (bVar.c()) {
                                this.f79249e += bVar.f79880a.getSizeHigh();
                            }
                            this.f79250f++;
                        }
                    } else {
                        this.f79251g++;
                    }
                }
                notifyDataSetChanged();
                if (a2.f106038e) {
                    a2.D("vz-LocalUpgradeFragment", "selectAll " + this.f79247c + ", " + this.f79248d);
                }
            }
        }

        public void n(List<com.kugou.android.mymusic.localmusic.protocol.g.b> list) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(list, this, 251577710039582L).isSupported) {
                this.f79246b = list;
                m(true);
            }
        }
    }

    private static class n extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<LocalUpgradeFragment> f79263a;

        public n(LocalUpgradeFragment localUpgradeFragment) {
            this.f79263a = new WeakReference<>(localUpgradeFragment);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            LocalUpgradeFragment localUpgradeFragment;
            if ((SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(context, intent, this, 248846110798874L).isSupported) && (localUpgradeFragment = this.f79263a.get()) != null && localUpgradeFragment.isAlive()) {
                localUpgradeFragment.je(context, intent);
            }
        }
    }

    private void de(SongQuality songQuality) {
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(songQuality, this, 251010774348314L).isSupported) && songQuality != null) {
            f fVar = new f(songQuality);
            if (hx.a.b2()) {
                fVar.run();
            } else {
                NavigationUtils.g1(this, fVar);
            }
        }
    }

    private String ee(long j11) {
        String str;
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 251058018989085L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        if (j11 <= 0) {
            return "0.0M";
        }
        if (j11 > 0 && j11 < 102400) {
            return "0.1M";
        }
        float f11 = (j11 / 1024.0f) / 1024.0f;
        if (f11 > 1000.0f) {
            f11 /= 1024.0f;
            str = "G";
        } else {
            str = "M";
        }
        return String.format("%.1f", Float.valueOf(f11)) + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void fe() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 251036544152600L).isSupported) {
            if (this.f79243x.f79875a) {
                this.f79244y = null;
                return;
            }
            List<com.kugou.android.mymusic.localmusic.protocol.g.b> list = E;
            if (list != null) {
                this.f79244y = list;
            } else {
                this.f79240u = Observable.P(null).f0(Schedulers.io()).T(new b(!rp.a.a(getDelegate().getActivity()))).f0(AndroidSchedulers.mainThread()).T(new a()).C0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ge() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 251023659250205L).isSupported) {
            ViewGroup viewGroup = this.f79236q;
            if (viewGroup == null || this.f79244y == null) {
                if (a2.f106038e) {
                    a2.q("vz-LocalUpgradeFragment", "error initContentView failed!");
                    return;
                }
                return;
            }
            View viewFindViewById = viewGroup.findViewById(nl.i.loading_bar);
            if (this.f79235p == null) {
                this.f79235p = ((ViewStub) findViewById(nl.i.upgrade_no_item_vs)).inflate();
            }
            this.f79236q.removeView(viewFindViewById);
            View viewFindViewById2 = findViewById(nl.i.refresh_bar);
            viewFindViewById2.findViewById(nl.i.btn_refresh).setOnClickListener(new g(viewFindViewById2, viewFindViewById));
            if (a2.f106038e) {
                a2.F("vz-LocalUpgradeFragment", "initContentView begin");
            }
            this.f79237r = (ViewGroup) findViewById(nl.i.rlyout_local_upgrade_content_root);
            if (this.A < 0) {
                this.f79235p.setVisibility(8);
                this.f79237r.setVisibility(8);
                viewFindViewById2.setVisibility(0);
                return;
            }
            if (this.f79244y.size() == 0) {
                this.f79235p.setVisibility(0);
                this.f79237r.setVisibility(8);
                viewFindViewById2.setVisibility(8);
                ((TextView) this.f79235p.findViewById(nl.i.singer_no_item_txt)).setText("暂无歌曲可升级音质");
                return;
            }
            this.f79235p.setVisibility(8);
            viewFindViewById2.setVisibility(8);
            this.f79237r.setVisibility(0);
            this.f79221b.n(this.f79244y);
            getListDelegate().c0(this.f79221b);
            this.f79236q.findViewById(nl.i.layout_hires).setVisibility(da0.m.g() ? 0 : 8);
            this.f79222c = (Button) this.f79236q.findViewById(nl.i.upgrade_sq);
            this.f79223d = (Button) this.f79236q.findViewById(nl.i.upgrade_hq);
            this.f79224e = (Button) this.f79236q.findViewById(nl.i.upgrade_hires);
            this.f79225f = this.f79236q.findViewById(nl.i.upgrade_sq_flag);
            this.f79226g = this.f79236q.findViewById(nl.i.upgrade_hq_flag);
            this.f79227h = this.f79236q.findViewById(nl.i.upgrade_hires_flag);
            this.f79229j = (TextView) this.f79236q.findViewById(nl.i.local_upgrade_space_tip);
            SkinDrawableTextView skinDrawableTextView = (SkinDrawableTextView) this.f79236q.findViewById(nl.i.local_upgrade_space_warning_tip);
            this.f79230k = skinDrawableTextView;
            skinDrawableTextView.setmDrawableColorType(SkinColorType.COMMON_WIDGET);
            this.f79223d.setOnClickListener(new h());
            this.f79222c.setOnClickListener(new i());
            this.f79224e.setOnClickListener(new j());
            this.f79233n = (SkinCustomCheckbox) this.f79236q.findViewById(nl.i.bar_checkbox);
            ((LinearLayout) this.f79236q.findViewById(nl.i.common_editmode_bar_checkbox_layout)).setOnClickListener(new k());
            ie();
            ((TextView) this.f79236q.findViewById(nl.i.common_title_count_text)).setText("共" + this.f79221b.getCount() + "首歌曲可升级音质");
            TextView textView = (TextView) this.f79236q.findViewById(nl.i.tv_list_common_bar_header_cancel);
            this.f79232m = textView;
            removeViewFromSkinEngine(textView);
            this.f79232m.setTextColor(getResources().getColor(R.color.white));
            re();
            this.f79238s = new l();
            qe();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.kugou.android.add_to_download_manager");
            intentFilter.addAction("com.kugou.android.action.ACTION_DOWNLOAD_SONG_FINISH");
            uv.b.registerReceiver(this.f79238s, intentFilter);
        }
    }

    private void he() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 251040839119897L).isSupported) {
            enableTitleDelegate();
            enableListDelegate(new c());
            initDelegates();
            getTitleDelegate().f2(false);
            getTitleDelegate().y1(false);
            getTitleDelegate().c1("升级音质");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ie() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 251032249184799L).isSupported) {
            ArrayList<String> arrayListM = com.kugou.android.common.utils.o.m();
            if (arrayListM == null || arrayListM.isEmpty()) {
                this.f79236q.findViewById(nl.i.local_upgrade_sd_space_layout).setVisibility(8);
                return;
            }
            this.f79236q.findViewById(nl.i.local_upgrade_sd_space_layout).setVisibility(0);
            String strT0 = DefaultPrefs.R0().t0();
            for (String str : arrayListM) {
                if (!TextUtils.isEmpty(str) && strT0.startsWith(str)) {
                    this.f79231l = com.kugou.android.common.utils.o.V(str);
                }
            }
            this.f79229j.setVisibility(0);
            this.f79229j.setText("手机剩余可用空间：" + com.kugou.android.common.utils.u.a(this.f79231l));
        }
    }

    private void ke() {
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 250989299511325L).isSupported) && this.f79245z == null) {
            this.f79245z = new n(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.kugou.android.action.music_package_state_change");
            intentFilter.addAction("com.kugou.android.action.vip_state_change");
            uv.b.registerReceiver(this.f79245z, intentFilter);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void le(SongQuality songQuality) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(songQuality, this, 251062313956382L).isSupported) {
            com.kugou.common.dialog8.popdialogs.c cVar = new com.kugou.common.dialog8.popdialogs.c(getContext());
            this.D = cVar;
            cVar.setTitleVisible(false);
            this.D.h0("即将开始下载，确定升级为" + songQuality.getDesc() + "吗？");
            this.D.setButtonMode(2);
            this.D.setOnDialogClickListener(new d(songQuality));
            this.D.show();
        }
    }

    private void me() {
        n nVar;
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 250993594478622L).isSupported) && (nVar = this.f79245z) != null) {
            uv.b.f(nVar);
            this.f79245z = null;
        }
    }

    private void oe() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 250985004544028L).isSupported) {
            this.f79234o = null;
            BroadcastReceiver broadcastReceiver = this.f79239t;
            if (broadcastReceiver != null) {
                uv.b.f(broadcastReceiver);
                this.f79239t = null;
            }
        }
    }

    private void pe(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 251049429054491L).isSupported) {
            this.f79232m.setText("已选" + i11 + "首");
        }
    }

    private void qe() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 251027954217502L).isSupported) {
            View viewFindViewById = this.f79236q.findViewById(nl.i.list_common_bar_header_cancel);
            this.f79228i = viewFindViewById;
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            layoutParams.width = -2;
            layoutParams.height = i4.c(getContext(), 28.0f);
            this.f79228i.setLayoutParams(layoutParams);
            int iC = i4.c(getContext(), 10.0f);
            this.f79228i.setPadding(iC, 0, iC, 0);
            GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{-16720385, -16730881});
            gradientDrawable.setCornerRadius(i4.c(getContext(), 30.0f));
            this.f79228i.setBackground(gradientDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void re() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 251045134087194L).isSupported) {
            se(this.f79221b.h(), this.f79221b.j(), this.f79221b.i());
            pe(this.f79221b.f());
            if (this.f79221b.f() == this.f79221b.e()) {
                this.f79233n.setChecked(true);
            } else {
                this.f79233n.setChecked(false);
            }
        }
    }

    private void se(long j11, long j12, long j13) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy3Arg(Long.valueOf(j11), Long.valueOf(j12), Long.valueOf(j13), this, 251053724021788L).isSupported) {
            if (j11 > 0) {
                this.f79223d.setText("高品(" + ee(j11) + ")");
                this.f79223d.setEnabled(true);
                this.f79226g.setAlpha(1.0f);
            } else {
                this.f79223d.setText("高品");
                this.f79223d.setEnabled(false);
                this.f79226g.setAlpha(0.6f);
            }
            if (j12 > 0) {
                this.f79222c.setText("无损(" + ee(j12) + ")");
                this.f79222c.setEnabled(true);
                this.f79225f.setAlpha(1.0f);
            } else {
                this.f79222c.setText("无损");
                this.f79222c.setEnabled(false);
                this.f79225f.setAlpha(0.6f);
            }
            if (j13 > 0) {
                this.f79224e.setText("Hi-Res(" + ee(j13) + ")");
                this.f79224e.setEnabled(true);
                this.f79227h.setAlpha(1.0f);
            } else {
                this.f79224e.setText("Hi-Res");
                this.f79224e.setEnabled(false);
                this.f79227h.setAlpha(0.6f);
            }
            int i11 = da0.h.i();
            int iF = da0.h.f();
            if (iF == 1) {
                this.f79226g.setVisibility(8);
            } else if (iF == 2) {
                this.f79226g.setVisibility(0);
                this.f79226g.setBackgroundResource(nl.g.kg_local_update_vip);
            } else {
                this.f79226g.setVisibility(0);
                this.f79226g.setBackgroundResource(nl.g.kg_local_update_vip);
            }
            if (i11 == 1) {
                this.f79225f.setVisibility(8);
            } else if (i11 == 2) {
                this.f79225f.setVisibility(0);
                this.f79225f.setBackgroundResource(nl.g.kg_local_update_vip);
            } else {
                this.f79225f.setVisibility(0);
                this.f79225f.setBackgroundResource(nl.g.kg_local_update_vip);
            }
            ie();
            if (j11 > 0) {
                this.f79230k.setVisibility(this.f79231l > j11 ? 8 : 0);
                return;
            }
            if (j12 > 0) {
                this.f79230k.setVisibility(this.f79231l > j12 ? 8 : 0);
            } else if (j13 > 0) {
                this.f79230k.setVisibility(this.f79231l > j13 ? 8 : 0);
            } else {
                this.f79230k.setVisibility(this.f79231l > 0 ? 8 : 0);
            }
        }
    }

    public void ce(SongQuality songQuality) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(songQuality, this, 250997889445919L).isSupported) {
            this.f79234o = songQuality;
            de(songQuality);
        }
    }

    @Override // com.kugou.common.base.AbsFrameworkFragment
    public boolean hasMenu() {
        if (SwordSwitches.switches3 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 250976414609434L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    @Override // com.kugou.common.base.AbsFrameworkFragment
    public boolean hasNavigationBar() {
        if (SwordSwitches.switches3 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 250972119642137L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    @Override // com.kugou.common.base.AbsFrameworkFragment
    public boolean hasPlayingBar() {
        if (SwordSwitches.switches3 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 250967824674840L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    public void je(Context context, Intent intent) {
        com.kugou.framework.musicfees.ui.k kVar;
        SongQuality songQuality;
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(context, intent, this, 251066608923679L).isSupported) {
            String action = intent.getAction();
            if (("com.kugou.android.action.music_package_state_change".equals(action) || "com.kugou.android.action.vip_state_change".equals(action)) && (kVar = this.B) != null && kVar.isShowing() && (songQuality = this.C) != null) {
                de(songQuality);
            }
        }
    }

    public void ne() {
        BroadcastReceiver broadcastReceiver;
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 250980709576731L).isSupported) && (broadcastReceiver = this.f79238s) != null) {
            uv.b.unregisterReceiver(broadcastReceiver);
            this.f79238s = null;
        }
    }

    @Override // com.kugou.common.base.AbsFrameworkFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(bundle, this, 250963529707039L).isSupported) {
            super.onActivityCreated(bundle);
            ke();
        }
    }

    @Override // com.kugou.common.base.AbsFrameworkFragment, com.kugou.common.base.AbsSkinFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(layoutInflater, viewGroup, bundle, this, 250950644805148L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (View) swordProxyResultProxy3Arg.result;
            }
        }
        return layoutInflater.inflate(nl.l.kg_local_upgrade_fragment, viewGroup, false);
    }

    @Override // com.kugou.android.common.delegate.DelegateFragment, com.kugou.common.base.AbsFrameworkFragment, com.kugou.common.base.AbsSkinFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 250954939772445L).isSupported) {
            this.f79242w = true;
            super.onDestroy();
            E = null;
            ne();
            oe();
            me();
            EventBus.getDefault().unregister(this);
            Subscription subscription = this.f79241v;
            if (subscription != null) {
                if (subscription.isUnsubscribed()) {
                    this.f79241v.unsubscribe();
                }
                this.f79241v = null;
            }
            Subscription subscription2 = this.f79240u;
            if (subscription2 != null) {
                if (subscription2.isUnsubscribed()) {
                    this.f79240u.unsubscribe();
                }
                this.f79240u = null;
            }
            com.kugou.common.dialog8.popdialogs.c cVar = this.D;
            if (cVar != null && cVar.isShowing()) {
                this.D.dismiss();
            }
            com.kugou.framework.musicfees.ui.k kVar = this.B;
            if (kVar == null || !kVar.isShowing()) {
                return;
            }
            this.B.dismiss();
        }
    }

    public void onEventMainThread(wm.d dVar) {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy1Arg(dVar, this, 251019364282908L).isSupported;
        }
    }

    @Override // com.kugou.common.base.AbsFrameworkFragment
    public void onFragmentInit() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 250946349837851L).isSupported) {
            fe();
        }
    }

    @Override // com.kugou.android.common.delegate.DelegateFragment, com.kugou.common.base.AbsSkinFragment
    public void onSkinAllChanged() {
        super.onSkinAllChanged();
        TextView textView = this.f79232m;
        if (textView != null) {
            textView.setTextColor(getResources().getColor(R.color.white));
        }
        qe();
    }

    @Override // com.kugou.android.common.delegate.DelegateFragment, com.kugou.android.common.activity.AbsBaseFragment, com.kugou.common.base.AbsFrameworkFragment, com.kugou.common.base.AbsSkinFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(view, bundle, this, 250959234739742L).isSupported) {
            super.onViewCreated(view, bundle);
            he();
            this.f79236q = (ViewGroup) view;
            EventBus.getDefault().register(getActivity().getClassLoader(), getClass().getName(), this);
            if (this.f79244y != null) {
                if (a2.f106038e) {
                    a2.D("vz-LocalUpgradeFragment", "onViewCreated-initContentView");
                }
                ge();
            }
        }
    }

    @Override // com.kugou.android.common.delegate.DelegateFragment, com.kugou.common.base.AbsFrameworkFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 251015069315611L).isSupported) {
            super.setUserVisibleHint(z11);
            if (a2.f106038e) {
                a2.D(LocalUpgradeFragment.class.getSimpleName(), "isVisibleToUser = " + z11);
            }
            if (z11) {
                return;
            }
            com.kugou.framework.musicfees.ui.k kVar = this.B;
            if (kVar != null && kVar.isShowing()) {
                this.B.dismiss();
            }
            com.kugou.common.dialog8.popdialogs.c cVar = this.D;
            if (cVar == null || !cVar.isShowing()) {
                return;
            }
            this.D.dismiss();
        }
    }
}
