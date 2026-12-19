package com.kugou.android.download.dialog;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.Transformation;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.kugou.android.common.dialog.BaseDialogActivity;
import com.kugou.android.common.entity.KGSong;
import com.kugou.android.common.entity.LocalMusic;
import com.kugou.android.common.entity.Playlist;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.setting.DefaultPrefs;
import com.kugou.common.userCenter.UserInfoConstant$LoginSourceType;
import com.kugou.common.utils.ImageUtil;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.framework.database.KGPlayListDao;
import com.kugou.framework.database.LocalMusicDao;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.kugou.framework.setting.operator.SettingPrefs;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import java.text.DecimalFormat;
import java.util.ArrayList;
import nl.l;

/* JADX INFO: loaded from: classes8.dex */
public class MusicSelectActivity extends BaseDialogActivity implements AdapterView.OnItemClickListener, View.OnClickListener {
    public static final String DOWNLOAD_SONGS = "download_songs";
    public static final String DOWNLOAD_TYPE = "download_type";
    public static final String HAS_DOWNLOADED = "has_downloaded";
    public static final String HIGHEST_MUSIC_NUM = "highest_music_num";
    public static final String HIGHEST_QUALITY_SONG_CACHED_TYPE = "highest_quality_song_cached_type";
    public static final String HIGHEST_SIZE_KEY = "highest_size_key";
    public static final String HIGH_QUALITY_SONG_CACHED_TYPE = "high_quality_song_cached_type";
    public static final String HIGH_SIZE_KEY = "high_size_key";
    public static final String IS_COVER_DOWNLOAD = "is_cover_download";
    public static final String LOW_QUALITY_SONG_CACHED_TYPE = "low_quality_song_cached_type";
    public static final String LOW_SIZE_KEY = "low_size_key";
    public static final String SAVE_DIR_KEY = "save_dir_key";
    public static final String SELECT_INDEX_KEY = "select_index_key";
    public static final int SELECT_QUALITY_HIGHT = 1;
    public static final int SELECT_QUALITY_LOW = 0;
    public static final int SONG_CACHED = 1;
    public static final int SONG_DOWNLOADED = 2;
    public static final String SONG_QUALITY = "quality_key";
    public static final int STATUS_NORMAL = 0;
    public static final int STATUS_UNICOM = 1;
    public static final String SUPER_MUSIC_NUM = "super_music_num";
    public static final String SUPER_QUALITY_SONG_CACHED_TYPE = "super_quality_song_cached_type";
    public static final String SUPER_SIZE_KEY = "super_size_key";
    public static final String TAG = "com.kugou.android.download.dialog.MusicSelectActivity";
    public static final String TITLE_NAME_KEY = "title_name_key";
    public static final int TYPE_MULTY = 1;
    public static final int TYPE_SINGLE = 0;
    private int A;
    private int B;
    private boolean F;
    private boolean G;
    private int H;
    private int I;
    private boolean J;
    private ArrayList<Playlist> K;
    private ArrayList<j> L;
    private ArrayList<KGSong> M;
    private View N;
    View P;
    protected int Q;
    protected int R;
    private View S;
    private long T;
    private long U;
    private long V;
    private long W;
    private SongQuality X;
    private ImageView Y;
    private View Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private View f66521a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private int f66522b0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private int f66525e0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ListView f66528n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ListView f66529o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f66530p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f66531q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private h f66532r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private i f66533s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f66534t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f66535u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f66536v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f66537w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private int f66538x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f66539y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private int f66540z;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f66527m = 0;
    private final int C = 1;
    private final int D = 2;
    private final int E = 3;
    private boolean O = false;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private int f66523c0 = 0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private BroadcastReceiver f66524d0 = new b();

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final View.OnClickListener f66526f0 = new e();

    class a implements AdapterView.OnItemClickListener {
        a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy4Arg(adapterView, view, Integer.valueOf(i11), Long.valueOf(j11), this, 230008383958040L).isSupported) {
                if (MusicSelectActivity.this.f66535u == i11 - MusicSelectActivity.this.f66529o.getHeaderViewsCount()) {
                    MusicSelectActivity.this.f66535u = -1;
                } else {
                    MusicSelectActivity musicSelectActivity = MusicSelectActivity.this;
                    musicSelectActivity.f66535u = i11 - musicSelectActivity.f66529o.getHeaderViewsCount();
                }
                MusicSelectActivity.this.f66533s.notifyDataSetChanged();
            }
        }
    }

    class b extends BroadcastReceiver {
        b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String stringExtra;
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(context, intent, this, 229943959447577L).isSupported) {
                String action = intent.getAction();
                if ("com.kugou.android.add_net_fav_success".equals(action)) {
                    MusicSelectActivity.this.K(true);
                } else if ("android.intent.action.cloudmusic.success".equals(action) && (stringExtra = intent.getStringExtra("android.intent.action.cloudmusic.success.tag")) != null && stringExtra.equals(MusicSelectActivity.TAG)) {
                    MusicSelectActivity.this.operatMusicCallback(intent.getBooleanExtra("android.intent.action.cloudmusic.success.flag", true), intent.getBooleanExtra("android.intent.action.cloudmusic.success.isshowdialog", true), intent.getIntExtra("android.intent.action.cloudmusic.fail.result", 0));
                }
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MusicSelectActivity musicSelectActivity = MusicSelectActivity.this;
            musicSelectActivity.K(musicSelectActivity.O);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            MusicSelectActivity musicSelectActivity = MusicSelectActivity.this;
            musicSelectActivity.K(musicSelectActivity.O);
        }
    }

    class e implements View.OnClickListener {
        e() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            Intent intent = new Intent("com.kugou.android.action_unicom_go_to_buy");
            intent.putExtra("unicom_source_key", 3);
            intent.putExtra("path_access_to_unicom", 2);
            uv.b.sendBroadcast(intent);
            MusicSelectActivity.this.finish();
            com.kugou.common.statistics.h.a(new com.kugou.common.business.unicom.d(KGCommonApplication.getContext(), 23));
        }
    }

    class f implements View.OnClickListener {
        f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MusicSelectActivity.this.finish();
        }
    }

    private class g extends Animation {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private View f66541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f66542c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private View f66543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private LinearLayout.LayoutParams f66544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f66545f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f66546g;

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            View view;
            View view2;
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(Float.valueOf(f11), transformation, this, 229995499055645L).isSupported) {
                super.applyTransformation(f11, transformation);
                if (f11 >= 1.0f) {
                    if (this.f66546g) {
                        return;
                    }
                    int i11 = this.f66545f;
                    if (i11 == 0) {
                        View view3 = this.f66541b;
                        if (view3 != null) {
                            view3.setVisibility(0);
                            this.f66544e.bottomMargin = 0;
                            this.f66541b.requestLayout();
                            ImageUtil.m0(this.f66543d, f11 * 180.0f);
                            this.f66543d.requestLayout();
                        }
                    } else if (i11 == 1 && (view = this.f66541b) != null) {
                        view.setVisibility(0);
                        this.f66544e.bottomMargin = -this.f66542c;
                        this.f66541b.requestLayout();
                        ImageUtil.m0(this.f66543d, (1.0f - f11) * 180.0f);
                        this.f66543d.requestLayout();
                    }
                    this.f66546g = true;
                    return;
                }
                int i12 = this.f66545f;
                if (i12 != 0) {
                    if (i12 == 1 && (view2 = this.f66541b) != null) {
                        view2.setVisibility(0);
                        this.f66544e.bottomMargin = -((int) (this.f66542c * f11));
                        this.f66541b.requestLayout();
                        ImageUtil.m0(this.f66543d, (1.0f - f11) * 180.0f);
                        this.f66543d.requestLayout();
                        return;
                    }
                    return;
                }
                View view4 = this.f66541b;
                if (view4 != null) {
                    view4.setVisibility(0);
                    LinearLayout.LayoutParams layoutParams = this.f66544e;
                    int i13 = this.f66542c;
                    layoutParams.bottomMargin = (-i13) + ((int) (i13 * f11));
                    this.f66541b.requestLayout();
                    ImageUtil.m0(this.f66543d, f11 * 180.0f);
                    this.f66543d.requestLayout();
                }
            }
        }

        private g(View view, View view2, int i11, int i12) {
            this.f66546g = false;
            setDuration(200L);
            this.f66541b = view;
            this.f66543d = view2;
            this.f66542c = i11;
            this.f66544e = (LinearLayout.LayoutParams) view.getLayoutParams();
            this.f66545f = i12;
        }
    }

    class h extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final LayoutInflater f66547b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ArrayList<j> f66548c;

        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            TextView f66549a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            ImageView f66550b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            ImageView f66551c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ImageView f66552d;

            a() {
            }
        }

        h(Context context, ArrayList<j> arrayList) {
            this.f66547b = (LayoutInflater) context.getSystemService("layout_inflater");
            this.f66548c = arrayList;
        }

        @Override // android.widget.Adapter
        public int getCount() {
            ArrayList<j> arrayList = this.f66548c;
            if (arrayList != null) {
                return arrayList.size();
            }
            return 0;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 229999794022942L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return swordProxyResultProxy1Arg.result;
                }
            }
            return this.f66548c.get(i11);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            a aVar;
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(Integer.valueOf(i11), view, viewGroup, this, 230004088990239L);
                if (swordProxyResultProxy3Arg.isSupported) {
                    return (View) swordProxyResultProxy3Arg.result;
                }
            }
            if (view == null) {
                view = this.f66547b.inflate(l.music_down_select_item, (ViewGroup) null);
                aVar = new a();
                aVar.f66549a = (TextView) view.findViewById(nl.i.title);
                aVar.f66550b = (ImageView) view.findViewById(nl.i.image);
                aVar.f66551c = (ImageView) view.findViewById(nl.i.select);
                aVar.f66552d = (ImageView) view.findViewById(nl.i.quality_icon);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            aVar.f66549a.setText(this.f66548c.get(i11).f66561b);
            if (MusicSelectActivity.this.f66534t == i11) {
                aVar.f66551c.setVisibility(0);
            } else {
                aVar.f66551c.setVisibility(8);
            }
            if (hx.a.n1() == 65530 || !MusicSelectActivity.this.F || i11 == 0) {
                aVar.f66550b.setVisibility(8);
            } else {
                aVar.f66550b.setVisibility(8);
            }
            if (this.f66548c.get(i11).f66562c == SongQuality.QUALITY_VIPER_MASTERTAPE) {
                aVar.f66552d.setVisibility(0);
                aVar.f66552d.setImageResource(R.drawable.kg_ic_audio_item_viper_mastertape_mark);
            } else if (this.f66548c.get(i11).f66562c == SongQuality.QUALITY_HIFI_HIGH) {
                aVar.f66552d.setVisibility(0);
                aVar.f66552d.setImageResource(R.drawable.img_tagofsong_hires);
            } else if (this.f66548c.get(i11).f66562c == SongQuality.QUALITY_SUPER) {
                aVar.f66552d.setVisibility(0);
                aVar.f66552d.setImageResource(R.drawable.img_tagofsong_sq);
            } else if (this.f66548c.get(i11).f66562c == SongQuality.QUALITY_HIGHEST) {
                aVar.f66552d.setVisibility(0);
                aVar.f66552d.setImageResource(R.drawable.img_tagofsong_hq);
            } else {
                aVar.f66552d.setVisibility(8);
            }
            if (this.f66548c.get(i11).f66563d) {
                aVar.f66549a.setTextColor(MusicSelectActivity.this.getResources().getColor(R.color.gray));
                view.setEnabled(false);
            } else {
                aVar.f66549a.setTextColor(MusicSelectActivity.this.getResources().getColor(R.color.black));
                view.setEnabled(true);
            }
            aVar.f66551c.setTag(new Integer(i11));
            return view;
        }
    }

    class i extends BaseAdapter {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ArrayList<Playlist> f66553b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private LayoutInflater f66554c;

        class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            TextView f66555a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            ImageView f66556b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            ImageView f66557c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            ImageView f66558d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            TextView f66559e;

            a() {
            }
        }

        public i(Context context, ArrayList<Playlist> arrayList) {
            this.f66553b = arrayList;
            this.f66554c = (LayoutInflater) context.getSystemService("layout_inflater");
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f66553b.size();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 229823700361245L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return swordProxyResultProxy1Arg.result;
                }
            }
            return this.f66553b.get(i11);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            a aVar;
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(Integer.valueOf(i11), view, viewGroup, this, 229827995328542L);
                if (swordProxyResultProxy3Arg.isSupported) {
                    return (View) swordProxyResultProxy3Arg.result;
                }
            }
            if (view == null) {
                view = this.f66554c.inflate(l.music_down_select_item, (ViewGroup) null);
                aVar = new a();
                aVar.f66555a = (TextView) view.findViewById(nl.i.title);
                aVar.f66556b = (ImageView) view.findViewById(nl.i.image);
                aVar.f66557c = (ImageView) view.findViewById(nl.i.select);
                aVar.f66558d = (ImageView) view.findViewById(nl.i.quality_icon);
                aVar.f66559e = (TextView) view.findViewById(nl.i.number);
                view.setTag(aVar);
            } else {
                aVar = (a) view.getTag();
            }
            aVar.f66558d.setVisibility(8);
            aVar.f66556b.setVisibility(8);
            aVar.f66555a.setText(this.f66553b.get(i11).getName());
            if (MusicSelectActivity.this.f66535u == i11) {
                aVar.f66557c.setVisibility(0);
            } else {
                aVar.f66557c.setVisibility(8);
            }
            if (MusicSelectActivity.this.f66535u == i11) {
                aVar.f66559e.setVisibility(8);
            } else {
                aVar.f66559e.setVisibility(8);
            }
            aVar.f66557c.setTag(new Integer(i11));
            return view;
        }
    }

    class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        String f66560a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f66561b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        SongQuality f66562c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f66563d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f66564e;

        j() {
        }
    }

    private int G() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 229883829904411L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.mContext.getResources().getDimensionPixelOffset(R.dimen.list_item_height);
    }

    private String H(long j11) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 229853765132828L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        try {
            DecimalFormat decimalFormat = new DecimalFormat("#.#");
            double d11 = j11 / 1024.0d;
            double d12 = d11 / 1024.0d;
            String str = decimalFormat.format(d12 / 1024.0d);
            if (Float.parseFloat(str) >= 1.0f) {
                return str + "G";
            }
            String str2 = decimalFormat.format(d12);
            if (Float.parseFloat(str2) >= 1.0f) {
                return str2 + "M";
            }
            return decimalFormat.format(d11) + "KB";
        } catch (Exception e11) {
            a2.l0(e11);
            return "";
        }
    }

    private void I() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229909599708697L).isSupported) {
            if (this.f66539y == 2) {
                this.X = SongQuality.QUALITY_LOW;
            }
            if (this.f66540z == 2) {
                this.X = SongQuality.QUALITY_STANDARD;
            }
            if (this.A == 2) {
                this.X = SongQuality.QUALITY_HIGHEST;
            }
            if (this.B == 2) {
                this.X = SongQuality.QUALITY_SUPER;
            }
            SongQuality songQuality = this.L.get(this.f66534t).f66562c;
            SongQuality songQuality2 = this.X;
            if (songQuality2 == null || songQuality == null) {
                if (this.f66522b0 == 1) {
                    V(true);
                    return;
                } else {
                    V(false);
                    return;
                }
            }
            if (songQuality2.getType() > songQuality.getType()) {
                com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, getResources().getString(R.string.kg_download_alreadydownlaod_tips_title), 1).show();
                BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getApplicationContext(), mb0.b.f160556c6));
                finish();
                return;
            }
            if (this.J) {
                V(true);
            } else {
                V(false);
            }
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getApplicationContext(), mb0.b.f160521b6));
        }
    }

    private void J() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229849470165531L).isSupported) {
            for (int i11 = 0; i11 < this.M.size(); i11++) {
                KGSong kGSong = this.M.get(i11);
                this.U += (long) kGSong.getM4aSize();
                if (a2.f106038e) {
                    a2.D("SIMON", "song.getSize() == " + kGSong.getSize());
                }
                if (kGSong.getSize() > 0) {
                    this.T += kGSong.getSize();
                } else {
                    this.T += (long) kGSong.getM4aSize();
                }
                if (a2.f106038e) {
                    a2.D("SIMON", "song.getSize_320() == " + kGSong.getSize_320());
                }
                if (kGSong.getSize_320() > 0) {
                    this.W += (long) kGSong.getSize_320();
                } else if (kGSong.getSize() > 0) {
                    this.W += kGSong.getSize();
                } else {
                    this.W += (long) kGSong.getM4aSize();
                }
                if (kGSong.getSizeHigh() > 0) {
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

    /* JADX INFO: Access modifiers changed from: private */
    public void K(boolean z11) {
        int i11;
        mb0.b bVar;
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 229922484610588L).isSupported) && (i11 = this.f66534t) >= 0 && i11 + 1 <= this.f66532r.getCount()) {
            j jVar = (j) this.f66532r.getItem(this.f66534t);
            boolean z12 = jVar.f66563d;
            int type = jVar.f66562c.getType();
            T(type);
            Intent intent = new Intent();
            intent.putExtra(SONG_QUALITY, type);
            intent.putExtra(SAVE_DIR_KEY, this.f66536v);
            intent.putExtra(HAS_DOWNLOADED, z12);
            intent.putExtra("key_fragment_name", getIntent().getStringExtra("key_fragment_name"));
            intent.putExtra(IS_COVER_DOWNLOAD, z11);
            setResult(-1, intent);
            mb0.b bVar2 = mb0.b.f160621e;
            if (type == SongQuality.QUALITY_LOW.getType()) {
                bVar = mb0.b.W5;
            } else if (type == SongQuality.QUALITY_STANDARD.getType()) {
                bVar = mb0.b.V5;
            } else {
                bVar = type == SongQuality.QUALITY_HIGHEST.getType() ? mb0.b.U5 : mb0.b.T5;
            }
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(this, bVar));
            finish();
        }
    }

    private int L() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 229879534937114L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return DefaultPrefs.R0().a0();
    }

    private void M() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229862355067422L).isSupported) {
            Parcelable[] parcelableArray = getIntent().getExtras().getParcelableArray(DOWNLOAD_SONGS);
            this.M = new ArrayList<>();
            if (parcelableArray != null) {
                for (Parcelable parcelable : parcelableArray) {
                    this.M.add((KGSong) parcelable);
                }
            }
        }
    }

    private void N() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229836585263640L).isSupported) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.music_down_create_playlist_header, (ViewGroup) null);
            this.N = viewInflate;
            viewInflate.setBackgroundResource(nl.g.list_selector_bg);
        }
    }

    private void O(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 229870945002520L).isSupported) {
            int i12 = -1;
            this.f66534t = -1;
            boolean z11 = false;
            for (int i13 = 0; i13 < this.L.size(); i13++) {
                if (!this.L.get(i13).f66563d) {
                    if (this.L.get(i13).f66562c.getType() == i11) {
                        this.f66534t = i13;
                        z11 = true;
                    }
                    if (!z11 && i12 < 0) {
                        i12 = i13;
                    }
                }
            }
            if (this.f66539y == 2 || this.f66540z == 2 || this.A == 2 || this.B == 2) {
                this.J = true;
            }
            if (z11 || i12 < 0) {
                return;
            }
            this.f66534t = i12;
        }
    }

    private boolean P() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 229858060100125L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        for (int i11 = 0; i11 < this.L.size(); i11++) {
            if (!this.L.get(i11).f66563d) {
                return true;
            }
        }
        return false;
    }

    private void Q() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229845175198234L).isSupported) {
            for (int i11 = 0; i11 < this.L.size(); i11++) {
                j jVar = this.L.get(i11);
                if (jVar.f66562c == SongQuality.QUALITY_SUPER) {
                    jVar.f66561b += "(共" + H(this.V) + ")";
                }
                if (jVar.f66562c == SongQuality.QUALITY_HIGHEST) {
                    jVar.f66561b += "(共" + H(this.W) + ")";
                }
                if (jVar.f66562c == SongQuality.QUALITY_STANDARD) {
                    jVar.f66561b += "(共" + H(this.T) + ")";
                }
                if (jVar.f66562c == SongQuality.QUALITY_LOW) {
                    jVar.f66561b += "(共" + H(this.U) + ")";
                }
            }
        }
    }

    private void R() {
        ArrayList<KGSong> arrayList;
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229866650034719L).isSupported) && !this.J && (arrayList = this.M) != null && this.f66522b0 == 1) {
            ArrayList<LocalMusic> arrayListO0 = LocalMusicDao.o0(arrayList);
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < arrayListO0.size(); i11++) {
                if (!arrayList2.contains(arrayListO0.get(i11))) {
                    arrayList2.add(arrayListO0.get(i11));
                }
            }
            if (arrayList2.size() > 0) {
                this.J = true;
                this.f66525e0 = arrayList2.size();
            }
        }
    }

    private void S() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229888124871708L).isSupported) {
            TypedArray typedArrayObtainStyledAttributes = getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowAnimationStyle});
            int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            TypedArray typedArrayObtainStyledAttributes2 = getTheme().obtainStyledAttributes(resourceId, new int[]{android.R.attr.activityCloseEnterAnimation, android.R.attr.activityCloseExitAnimation});
            this.Q = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
            this.R = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
            typedArrayObtainStyledAttributes2.recycle();
            WindowManager.LayoutParams attributes = getWindow().getAttributes();
            attributes.width = -1;
            attributes.gravity = 80;
            getWindow().setAttributes(attributes);
        }
    }

    private void T(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 229875239969817L).isSupported) {
            DefaultPrefs.R0().e4(i11);
        }
    }

    private void U() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229939664480280L).isSupported) {
            View viewFindViewById = findViewById(nl.i.common_dialog_title_close);
            this.P = viewFindViewById;
            viewFindViewById.setOnClickListener(new f());
            if (com.kugou.common.business.unicom.b.H() || com.kugou.common.business.unicom.b.E() || !dw.d.t() || SystemUtils.L1(this) == 2) {
                this.f66523c0 = 0;
                this.f64169f.setText(R.string.unicom_dialog_new_download_btn_download);
                this.f64170g.setText(R.string.unicom_dialog_new_download_btn_cancel);
                this.P.setVisibility(8);
            } else {
                com.kugou.common.statistics.h.a(new com.kugou.common.business.unicom.d(KGCommonApplication.getContext(), 22));
                this.f66523c0 = 1;
                this.f64169f.setText(R.string.unicom_dialog_new_download_btn_unicom_download);
                this.f64170g.setText(R.string.unicom_dialog_new_download_btn_download);
                this.f64170g.setTextColor(this.f64169f.getTextColors());
                this.P.setVisibility(0);
            }
            if (com.kugou.common.business.unicom.b.d()) {
                this.f66531q.setVisibility(0);
                com.kugou.common.statistics.h.a(new com.kugou.common.business.unicom.d(KGCommonApplication.getContext(), 41));
            }
        }
    }

    private void V(boolean z11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 229913894675994L).isSupported) {
            this.O = z11;
            int i11 = this.f66534t;
            if (i11 < 0 || i11 + 1 > this.f66532r.getCount()) {
                return;
            }
            int i12 = this.f66535u;
            if (i12 >= 0) {
                this.K.get(i12);
            } else {
                K(z11);
            }
        }
    }

    @Override // com.kugou.common.base.AbsFrameworkActivity, android.app.Activity
    public void finish() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229926779577885L).isSupported) {
            super.finish();
            this.f66521a0.setVisibility(8);
            overridePendingTransition(this.Q, this.R);
        }
    }

    @Override // com.kugou.android.common.activity.AbsBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i12 != -1 || intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra(TITLE_NAME_KEY);
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        if (hx.a.V0() != 0) {
            ArrayList<Playlist> arrayListV = KGPlayListDao.V(0, 2);
            this.K = arrayListV;
            arrayListV.addAll(KGPlayListDao.V(1, 2));
        } else {
            this.K = KGPlayListDao.V(0, 1);
        }
        new Playlist();
        Playlist playlistG = (hx.a.b2() && SettingPrefs.N0().T2()) ? KGPlayListDao.G(this.mContext.getString(R.string.navigation_my_fav), 2) : KGPlayListDao.N(1L);
        if (playlistG != null) {
            this.K.add(0, playlistG);
        }
        for (int i13 = 0; i13 < this.K.size(); i13++) {
            if (stringExtra.equals(this.K.get(i13).getName())) {
                this.f66535u = i13;
            }
        }
        this.f66533s.notifyDataSetChanged();
        this.f66532r.notifyDataSetChanged();
        K(true);
    }

    @Override // com.kugou.android.common.dialog.BaseDialogActivity
    public void onCancelButtonClick(View view) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(view, this, 229896714806302L).isSupported) {
            if (this.f66523c0 == 1) {
                onDownload(view);
            } else {
                super.onCancelButtonClick(view);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (id2 != nl.i.collect_play_list_layout) {
            if (id2 == nl.i.transparent_bg) {
                finish();
                return;
            }
            return;
        }
        if (this.f66527m == 0) {
            this.f66527m = 1;
            this.f66529o.startAnimation(new g(this.f66529o, this.Y, G() * 2, 0));
        } else {
            this.f66527m = 0;
            this.f66529o.startAnimation(new g(this.f66529o, this.Y, G() * 2, 1));
        }
        this.f66529o.requestLayout();
    }

    @Override // com.kugou.android.common.dialog.BaseDialogActivity, com.kugou.android.common.activity.AbsBaseActivity, com.kugou.common.base.AbsPromptActivity, com.kugou.common.base.AbsFrameworkActivity, com.kugou.common.base.AbsSkinActivity, com.kugou.common.base.StateFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(bundle, this, 229832290295839L).isSupported) {
            this.f64171h = true;
            super.onCreate(bundle);
            try {
                setContentView(l.music_down_select_activity);
            } catch (OutOfMemoryError unused) {
                finish();
            }
            this.f66522b0 = getIntent().getIntExtra("download_type", 0);
            this.f66528n = (ListView) findViewById(android.R.id.list);
            this.f66529o = (ListView) findViewById(nl.i.play_list);
            this.Y = (ImageView) findViewById(nl.i.btn_toggle_menu_v);
            View viewFindViewById = findViewById(nl.i.collect_play_list_layout);
            this.Z = viewFindViewById;
            viewFindViewById.setOnClickListener(this);
            View viewFindViewById2 = findViewById(nl.i.transparent_bg);
            this.f66521a0 = viewFindViewById2;
            viewFindViewById2.setOnClickListener(this);
            this.f66530p = (TextView) findViewById(nl.i.tv_intro);
            this.S = findViewById(nl.i.play_list_layout);
            this.f64169f.setText(UserInfoConstant$LoginSourceType.DOWNLOAD);
            this.H = -1;
            this.I = -1;
            Intent intent = getIntent();
            String stringExtra = intent.getStringExtra(TITLE_NAME_KEY);
            if (TextUtils.isEmpty(stringExtra)) {
                setCommonTitle("下载选择");
            } else {
                setCommonTitle(stringExtra);
            }
            this.f66531q = (ImageView) findViewById(nl.i.common_dialog_title_tip_img);
            String stringExtra2 = intent.getStringExtra(LOW_SIZE_KEY);
            String stringExtra3 = intent.getStringExtra(HIGH_SIZE_KEY);
            String stringExtra4 = intent.getStringExtra(HIGHEST_SIZE_KEY);
            String stringExtra5 = intent.getStringExtra(SUPER_SIZE_KEY);
            this.f66539y = intent.getIntExtra(LOW_QUALITY_SONG_CACHED_TYPE, -1);
            this.f66540z = intent.getIntExtra(HIGH_QUALITY_SONG_CACHED_TYPE, -1);
            this.A = intent.getIntExtra(HIGHEST_QUALITY_SONG_CACHED_TYPE, -1);
            this.B = intent.getIntExtra(SUPER_QUALITY_SONG_CACHED_TYPE, -1);
            this.f66536v = intent.getStringExtra(SAVE_DIR_KEY);
            this.f66537w = intent.getIntExtra(HIGHEST_MUSIC_NUM, 0);
            this.f66538x = intent.getIntExtra(SUPER_MUSIC_NUM, 0);
            this.L = new ArrayList<>();
            j jVar = new j();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("流畅音质");
            jVar.f66560a = "流畅音质";
            if (!TextUtils.isEmpty(stringExtra2)) {
                this.I = 1;
                sb2.append("(");
                sb2.append(stringExtra2);
                int i11 = this.f66539y;
                if (i11 != -1 && i11 != 1) {
                    sb2.append(", 已下载");
                    this.H = 1;
                }
                sb2.append(")");
            }
            jVar.f66561b = sb2.toString();
            SongQuality songQuality = SongQuality.QUALITY_LOW;
            jVar.f66562c = songQuality;
            jVar.f66563d = this.f66539y == 2;
            this.L.add(jVar);
            StringBuilder sb3 = new StringBuilder();
            j jVar2 = new j();
            sb3.append("标准音质");
            jVar2.f66560a = "标准音质";
            if (!TextUtils.isEmpty(stringExtra3)) {
                this.I = 2;
                sb3.append("(");
                sb3.append(stringExtra3);
                int i12 = this.f66540z;
                if (i12 != -1) {
                    if (i12 == 1) {
                        jVar2.f66564e = true;
                    } else {
                        sb3.append(", 已下载");
                        this.H = 2;
                    }
                }
                sb3.append(")");
            }
            jVar2.f66561b = sb3.toString();
            SongQuality songQuality2 = SongQuality.QUALITY_STANDARD;
            jVar2.f66562c = songQuality2;
            jVar2.f66563d = this.f66540z == 2;
            this.L.add(jVar2);
            if (!TextUtils.isEmpty(stringExtra4) || this.f66537w > 0) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("高品音质");
                j jVar3 = new j();
                jVar3.f66560a = "高品音质";
                if (!TextUtils.isEmpty(stringExtra4)) {
                    this.I = 3;
                    sb4.append("(");
                    sb4.append(stringExtra4);
                    int i13 = this.A;
                    if (i13 != -1) {
                        if (i13 == 1) {
                            jVar3.f66564e = true;
                        } else {
                            sb4.append(", 已下载");
                            this.H = 3;
                        }
                    }
                    sb4.append(")");
                }
                jVar3.f66561b = sb4.toString();
                jVar3.f66562c = SongQuality.QUALITY_HIGHEST;
                jVar3.f66563d = this.A == 2;
                this.L.add(jVar3);
                this.F = true;
            }
            if (!TextUtils.isEmpty(stringExtra5) || this.f66538x > 0) {
                StringBuilder sb5 = new StringBuilder();
                j jVar4 = new j();
                sb5.append("无损音质");
                jVar4.f66560a = "无损音质";
                if (!TextUtils.isEmpty(stringExtra5)) {
                    this.I = 4;
                    sb5.append("(");
                    sb5.append(stringExtra5);
                    int i14 = this.B;
                    if (i14 != -1) {
                        if (i14 == 1) {
                            jVar4.f66564e = true;
                        } else {
                            sb5.append(", 已下载");
                            this.H = 4;
                        }
                    }
                    sb5.append(")");
                }
                jVar4.f66561b = sb5.toString();
                jVar4.f66562c = SongQuality.QUALITY_SUPER;
                jVar4.f66563d = this.B == 2;
                this.L.add(jVar4);
                this.G = true;
            }
            int i15 = this.I;
            if (i15 != -1 && this.H >= i15) {
                com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, getResources().getString(R.string.kg_download_alreadydownlaodhighest_tips_title), 1).show();
                finish();
            }
            if (!P()) {
                com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, getResources().getString(R.string.kg_download_alreadydownlaod_tips_title), 1).show();
                finish();
            }
            if (L() == SongQuality.QUALITY_NONE.getType()) {
                if ("wifi".equals(SystemUtils.N1(this))) {
                    T(songQuality2.getType());
                } else {
                    T(songQuality.getType());
                }
            }
            M();
            O(L());
            R();
            this.f66535u = -1;
            this.f66532r = new h(this, this.L);
            U();
            this.f66528n.setAdapter((ListAdapter) this.f66532r);
            this.f66528n.setOnItemClickListener(this);
            if (hx.a.V0() != 0) {
                ArrayList<Playlist> arrayListV = KGPlayListDao.V(0, 2);
                this.K = arrayListV;
                arrayListV.addAll(KGPlayListDao.V(1, 2));
            } else {
                this.K = KGPlayListDao.V(0, 1);
            }
            new Playlist();
            Playlist playlistG = (hx.a.b2() && SettingPrefs.N0().T2()) ? KGPlayListDao.G(this.mContext.getString(R.string.navigation_my_fav), 2) : KGPlayListDao.N(1L);
            if (playlistG != null) {
                this.K.add(0, playlistG);
            }
            N();
            this.f66529o.addHeaderView(this.N);
            this.f66533s = new i(this, this.K);
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f66529o.getLayoutParams();
            layoutParams.height = G() * 2;
            layoutParams.bottomMargin = (-G()) * 2;
            this.f66529o.setAdapter((ListAdapter) this.f66533s);
            this.f66529o.setOnItemClickListener(new a());
            S();
            if (this.f66522b0 == 1) {
                this.S.setVisibility(8);
                J();
                Q();
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.kugou.android.add_net_fav_success");
            intentFilter.addAction("android.intent.action.cloudmusic.success");
            uv.b.registerReceiver(this.f66524d0, intentFilter);
        }
    }

    @Override // com.kugou.android.common.dialog.BaseDialogActivity, com.kugou.android.common.activity.AbsBaseActivity, com.kugou.common.base.AbsFrameworkActivity, com.kugou.common.base.AbsSkinActivity, com.kugou.common.base.StateFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 229840880230937L).isSupported) {
            super.onDestroy();
            uv.b.unregisterReceiver(this.f66524d0);
        }
    }

    public void onDownload(View view) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(view, this, 229901009773599L).isSupported) {
            I();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i11, long j11) {
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy4Arg(adapterView, view, Integer.valueOf(i11), Long.valueOf(j11), this, 229935369512479L).isSupported) && !this.L.get(i11).f66563d) {
            this.f66534t = i11;
            this.f66532r.notifyDataSetChanged();
        }
    }

    @Override // com.kugou.android.common.dialog.BaseDialogActivity
    public void onOKButtonClick(View view) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(view, this, 229892419839005L).isSupported) {
            if (this.f66523c0 == 1) {
                onUnicomDownload(view);
            } else {
                onDownload(view);
            }
        }
    }

    public void onUnicomDownload(View view) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(view, this, 229905304741400L).isSupported) {
            this.f66526f0.onClick(view);
        }
    }

    public void operatMusicCallback(boolean z11, boolean z12, int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy3Arg(Boolean.valueOf(z11), Boolean.valueOf(z12), Integer.valueOf(i11), this, 229918189643291L).isSupported) {
            if (z11) {
                BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(this.mContext, mb0.b.Dw));
                runOnUiThread(new c());
            } else {
                if (z12) {
                    return;
                }
                runOnUiThread(new d());
            }
        }
    }
}
