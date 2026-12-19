package com.kugou.android.setting.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.app.flexowebview.KGFelxoWebActivity;
import com.kugou.android.app.home.common.dialog.NeedCTVipDialog;
import com.kugou.android.app.swipeback.KGSwipeBackActivity;
import com.kugou.android.common.delegate.PadUIKitDelegate;
import com.kugou.android.setting.util.SettingClickTrace;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.config.n;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.WifiAutoDownloadSwitchUitl;
import com.kugou.common.utils.l3;
import com.kugou.common.utils.r4;
import com.kugou.common.widget.base.NavigationBarContent;
import com.kugou.common.widget.base.NavigationBarPolicy;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.SettingPrefs;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordSwitches;
import da0.h;
import da0.m;
import nl.i;
import nl.l;

/* JADX INFO: loaded from: classes12.dex */
public class QualitySettingFragment extends KGSwipeBackActivity implements NavigationBarContent, View.OnClickListener {
    private View A;
    private View B;
    private View C;
    private ImageView D;
    private ImageView E;
    private TextView F;
    private ImageView G;
    private ImageView H;
    private ImageView I;
    private ImageView J;
    private ImageView K;
    private View L;
    private View M;
    private View N;
    private View O;
    private View P;
    private TextView Q;
    private TextView R;
    private TextView S;
    private TextView T;
    private TextView U;
    private TextView V;
    private TextView W;
    private ImageView X;
    private ImageView Y;
    private TextView Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private ImageView f88121a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private ImageView f88122b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private ImageView f88123c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private ImageView f88124d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private ImageView f88125e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private View f88126f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private View f88127g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private View f88128h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private View f88129i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private View f88130j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private TextView f88131k0;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private TextView f88132l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private ImageView f88133m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private TextView f88134m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private ImageView f88135n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private TextView f88136n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ImageView f88137o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private TextView f88138o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ImageView f88139p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private TextView f88140p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ImageView f88141q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private TextView f88142q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f88143r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private ImageView f88144r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f88145s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private ImageView f88146s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private TextView f88147t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private TextView f88148t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private TextView f88149u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private TextView f88150u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private TextView f88151v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private TextView f88152v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private TextView f88153w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ImageView f88154w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private TextView f88155x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private ImageView f88156x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private View f88157y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private View f88159z;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    final Drawable f88158y0 = l3.k().a(Color.parseColor("#F6B331")).i(SystemUtils.R(2.0f), SystemUtils.R(2.0f), SystemUtils.R(0.5f), SystemUtils.R(2.0f)).g();

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private long f88160z0 = 0;
    private BroadcastReceiver A0 = new a();

    class a extends BroadcastReceiver {
        a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if ((SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(context, intent, this, 463323892783147L).isSupported) && "com.kugou.android.action.online_listen_quality_set_sucess".equals(intent.getAction())) {
                QualitySettingFragment.this.v();
            }
        }
    }

    private void A(TextView textView, ImageView imageView) {
        String str;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(textView, imageView, this, 462452014409256L).isSupported) {
            textView.setVisibility(8);
            imageView.setVisibility(8);
            if (hx.a.I2() || com.kugou.framework.musicfees.vip.d.e()) {
                int iP3 = SystemUtils.p3();
                if (hx.a.E2() || iP3 < 0) {
                    if (com.kugou.framework.musicfees.vip.d.e()) {
                        imageView.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (iP3 > 0) {
                    str = "限免" + iP3 + "天";
                } else {
                    str = "限免不足1天";
                }
                if (com.kugou.framework.musicfees.vip.d.e()) {
                    imageView.setVisibility(0);
                } else {
                    textView.setVisibility(0);
                    textView.setText(str);
                }
            }
        }
    }

    private void C(SongQuality songQuality) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(songQuality, this, 462464899311147L).isSupported) {
            this.f88139p.setSelected(false);
            this.f88137o.setSelected(false);
            this.f88135n.setSelected(false);
            this.f88133m.setSelected(false);
            this.f88141q.setSelected(false);
            this.f88153w.setSelected(false);
            this.f88149u.setSelected(false);
            this.f88145s.setSelected(false);
            this.f88143r.setSelected(false);
            this.f88155x.setSelected(false);
            if (songQuality == SongQuality.QUALITY_STANDARD) {
                this.f88143r.setSelected(true);
                this.f88133m.setSelected(true);
                return;
            }
            if (songQuality == SongQuality.QUALITY_HIGHEST) {
                this.f88145s.setSelected(true);
                this.f88135n.setSelected(true);
                return;
            }
            if (songQuality == SongQuality.QUALITY_SUPER) {
                this.f88149u.setSelected(true);
                this.f88137o.setSelected(true);
            } else if (songQuality == SongQuality.QUALITY_HIFI_HIGH) {
                this.f88153w.setSelected(true);
                this.f88139p.setSelected(true);
            } else if (songQuality == SongQuality.QUALITY_VIPER_MASTERTAPE) {
                this.f88155x.setSelected(true);
                this.f88141q.setSelected(true);
            } else {
                this.f88143r.setSelected(true);
                this.f88133m.setSelected(true);
            }
        }
    }

    private void D(SongQuality songQuality) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(songQuality, this, 462469194278444L).isSupported) {
            this.J.setSelected(false);
            this.I.setSelected(false);
            this.H.setSelected(false);
            this.G.setSelected(false);
            this.K.setSelected(false);
            this.V.setSelected(false);
            this.T.setSelected(false);
            this.R.setSelected(false);
            this.Q.setSelected(false);
            this.W.setSelected(false);
            if (songQuality == SongQuality.QUALITY_STANDARD) {
                this.Q.setSelected(true);
                this.G.setSelected(true);
                return;
            }
            if (songQuality == SongQuality.QUALITY_HIGHEST) {
                this.R.setSelected(true);
                this.H.setSelected(true);
                return;
            }
            if (songQuality == SongQuality.QUALITY_SUPER) {
                this.T.setSelected(true);
                this.I.setSelected(true);
            } else if (songQuality == SongQuality.QUALITY_HIFI_HIGH) {
                this.V.setSelected(true);
                this.J.setSelected(true);
            } else if (songQuality == SongQuality.QUALITY_VIPER_MASTERTAPE) {
                this.W.setSelected(true);
                this.K.setSelected(true);
            } else {
                this.Q.setSelected(true);
                this.G.setSelected(true);
            }
        }
    }

    private void initView() {
        this.f88133m = (ImageView) findViewById(i.quality_2g_standard_image);
        this.f88135n = (ImageView) findViewById(i.quality_2g_high_image);
        this.f88137o = (ImageView) findViewById(i.quality_2g_super_image);
        this.f88139p = (ImageView) findViewById(i.quality_2g_hires_image);
        this.f88141q = (ImageView) findViewById(i.quality_2g_mastertape_image);
        this.f88157y = findViewById(i.quality_2g_standard_layout);
        this.f88159z = findViewById(i.quality_2g_high_layout);
        this.A = findViewById(i.quality_2g_super_layout);
        this.B = findViewById(i.quality_2g_hires_layout);
        this.C = findViewById(i.quality_2g_mastertape_layout);
        this.f88143r = (TextView) findViewById(i.quality_2g_standard_text);
        this.f88145s = (TextView) findViewById(i.quality_2g_high_text);
        this.f88147t = (TextView) findViewById(i.quality_2g_high_desc);
        this.f88149u = (TextView) findViewById(i.quality_2g_super_text);
        this.f88151v = (TextView) findViewById(i.quality_2g_super_desc);
        this.f88153w = (TextView) findViewById(i.quality_2g_hires_text);
        this.f88155x = (TextView) findViewById(i.quality_2g_mastertape_text);
        this.G = (ImageView) findViewById(i.quality_wifi_standard_image);
        this.H = (ImageView) findViewById(i.quality_wifi_high_image);
        this.I = (ImageView) findViewById(i.quality_wifi_super_image);
        this.J = (ImageView) findViewById(i.quality_wifi_hires_image);
        this.K = (ImageView) findViewById(i.quality_wifi_mastertape_image);
        this.L = findViewById(i.quality_wifi_standard_layout);
        this.M = findViewById(i.quality_wifi_high_layout);
        this.N = findViewById(i.quality_wifi_super_layout);
        this.O = findViewById(i.quality_wifi_hires_layout);
        this.P = findViewById(i.quality_wifi_mastertape_layout);
        this.Q = (TextView) findViewById(i.quality_wifi_standard_text);
        this.R = (TextView) findViewById(i.quality_wifi_high_text);
        this.S = (TextView) findViewById(i.quality_wifi_high_desc);
        this.T = (TextView) findViewById(i.quality_wifi_super_text);
        this.U = (TextView) findViewById(i.quality_wifi_super_desc);
        this.V = (TextView) findViewById(i.quality_wifi_hires_text);
        this.W = (TextView) findViewById(i.quality_wifi_mastertape_text);
        this.f88121a0 = (ImageView) findViewById(i.autodownload_quality_wifi_standard_image);
        this.f88122b0 = (ImageView) findViewById(i.autodownload_quality_wifi_high_image);
        this.f88123c0 = (ImageView) findViewById(i.autodownload_quality_wifi_super_image);
        this.f88124d0 = (ImageView) findViewById(i.autodownload_quality_wifi_hires_image);
        this.f88125e0 = (ImageView) findViewById(i.autodownload_quality_wifi_mastertape_image);
        this.f88126f0 = findViewById(i.autodownload_quality_wifi_standard_layout);
        this.f88127g0 = findViewById(i.autodownload_quality_wifi_high_layout);
        this.f88128h0 = findViewById(i.autodownload_quality_wifi_super_layout);
        this.f88129i0 = findViewById(i.autodownload_quality_wifi_hires_layout);
        this.f88130j0 = findViewById(i.autodownload_quality_wifi_mastertape_layout);
        this.f88131k0 = (TextView) findViewById(i.autodownload_quality_wifi_standard_text);
        this.f88132l0 = (TextView) findViewById(i.autodownload_quality_wifi_high_text);
        this.f88134m0 = (TextView) findViewById(i.autodownload_quality_wifi_high_desc);
        this.f88136n0 = (TextView) findViewById(i.autodownload_quality_wifi_super_text);
        this.f88138o0 = (TextView) findViewById(i.autodownload_quality_wifi_super_desc);
        this.f88140p0 = (TextView) findViewById(i.autodownload_quality_wifi_hires_text);
        this.f88142q0 = (TextView) findViewById(i.autodownload_quality_wifi_mastertape_text);
        this.f88150u0 = (TextView) findViewById(i.tv_limit);
        this.f88152v0 = (TextView) findViewById(i.tv_limit2);
        this.f88150u0.setBackground(this.f88158y0);
        this.f88152v0.setBackground(this.f88158y0);
        this.f88154w0 = (ImageView) findViewById(i.iv_q_vip);
        this.f88156x0 = (ImageView) findViewById(i.iv_q_vip2);
        this.F = (TextView) findViewById(i.quality_2g_mastertape_desc);
        this.Z = (TextView) findViewById(i.quality_wifi_mastertape_desc);
        this.f88148t0 = (TextView) findViewById(i.autodownload_quality_wifi_mastertape_desc);
        this.D = (ImageView) findViewById(i.quality_2g_mastertape_icon);
        this.X = (ImageView) findViewById(i.quality_wifi_mastertape_icon);
        this.f88144r0 = (ImageView) findViewById(i.autodownload_quality_wifi_mastertape_icon);
        this.E = (ImageView) findViewById(i.quality_2g_mastertape_intro);
        this.Y = (ImageView) findViewById(i.quality_wifi_mastertape_intro);
        this.f88146s0 = (ImageView) findViewById(i.autodownload_quality_wifi_mastertape_intro);
        this.f88157y.setOnClickListener(this);
        this.f88159z.setOnClickListener(this);
        this.A.setOnClickListener(this);
        this.B.setOnClickListener(this);
        this.C.setOnClickListener(this);
        this.L.setOnClickListener(this);
        this.M.setOnClickListener(this);
        this.N.setOnClickListener(this);
        this.O.setOnClickListener(this);
        this.P.setOnClickListener(this);
        this.f88126f0.setOnClickListener(this);
        this.f88127g0.setOnClickListener(this);
        this.f88128h0.setOnClickListener(this);
        this.f88129i0.setOnClickListener(this);
        this.f88130j0.setOnClickListener(this);
        this.E.setOnClickListener(this);
        this.Y.setOnClickListener(this);
        this.f88146s0.setOnClickListener(this);
        onSkinAllChanged();
    }

    private void registerReceiver() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462490669115433L).isSupported) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.kugou.android.action.online_listen_quality_set_sucess");
            uv.b.registerReceiver(this.A0, intentFilter);
        }
    }

    private void u() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462477784213038L).isSupported) {
            int i11 = R.string.quality_highest_tips_switch_close;
            int i12 = R.string.quality_super_tips_switch_close;
            int iE = h.e();
            int iH = h.h();
            int iF = h.f();
            int i13 = h.i();
            int i14 = iE != 1 ? R.string.quality_highest_tips_switch_open : i11;
            int i15 = iH != 1 ? R.string.quality_super_tips_switch_open : i12;
            if (iF != 1) {
                i11 = R.string.quality_highest_tips_switch_open;
            }
            if (i13 != 1) {
                i12 = R.string.quality_super_tips_switch_open;
            }
            this.f88147t.setText(i14);
            this.S.setText(i14);
            this.f88151v.setText(i15);
            this.U.setText(i15);
            this.f88134m0.setText(i11);
            this.f88138o0.setText(i12);
        }
    }

    private void unregisterReceiver() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462494964082730L).isSupported) {
            uv.b.unregisterReceiver(this.A0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462447719441455L).isSupported) {
            if (WifiAutoDownloadSwitchUitl.O().N()) {
                findViewById(i.autodownload_quality_wifi_layout).setVisibility(0);
            } else {
                findViewById(i.autodownload_quality_wifi_layout).setVisibility(8);
            }
            int iI1 = SettingPrefs.N0().I1();
            int iL1 = SettingPrefs.N0().L1();
            int iK1 = SettingPrefs.N0().K1();
            SongQuality songQuality = SongQuality.QUALITY_HIFI_HIGH;
            if (iI1 == songQuality.getType()) {
                C(songQuality);
            } else {
                SongQuality songQuality2 = SongQuality.QUALITY_SUPER;
                if (iI1 == songQuality2.getType()) {
                    C(songQuality2);
                } else {
                    SongQuality songQuality3 = SongQuality.QUALITY_VIPER_MASTERTAPE;
                    if (iI1 == songQuality3.getType()) {
                        C(songQuality3);
                    } else {
                        SongQuality songQuality4 = SongQuality.QUALITY_HIGHEST;
                        if (iI1 == songQuality4.getType()) {
                            C(songQuality4);
                        } else {
                            SongQuality songQuality5 = SongQuality.QUALITY_STANDARD;
                            if (iI1 == songQuality5.getType()) {
                                C(songQuality5);
                            } else {
                                C(SongQuality.QUALITY_LOW);
                            }
                        }
                    }
                }
            }
            SongQuality songQuality6 = SongQuality.QUALITY_HIGHEST;
            if (iL1 == songQuality6.getType()) {
                D(songQuality6);
            } else {
                SongQuality songQuality7 = SongQuality.QUALITY_SUPER;
                if (iL1 == songQuality7.getType()) {
                    D(songQuality7);
                } else if (iL1 == songQuality.getType()) {
                    D(songQuality);
                } else {
                    SongQuality songQuality8 = SongQuality.QUALITY_VIPER_MASTERTAPE;
                    if (iL1 == songQuality8.getType()) {
                        D(songQuality8);
                    } else {
                        D(SongQuality.QUALITY_STANDARD);
                    }
                }
            }
            SongQuality songQuality9 = SongQuality.QUALITY_VIPER_MASTERTAPE;
            if (iK1 == songQuality9.getType()) {
                z(songQuality9);
            } else if (iK1 == songQuality.getType()) {
                z(songQuality);
            } else {
                SongQuality songQuality10 = SongQuality.QUALITY_SUPER;
                if (iK1 == songQuality10.getType()) {
                    z(songQuality10);
                } else if (iK1 == songQuality6.getType()) {
                    z(songQuality6);
                } else {
                    z(SongQuality.QUALITY_STANDARD);
                }
            }
            w();
            x();
            A(this.f88150u0, this.f88154w0);
            A(this.f88152v0, this.f88156x0);
        }
    }

    private void w() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462456309376553L).isSupported) {
            if (m.g()) {
                this.B.setVisibility(0);
                this.O.setVisibility(0);
                this.f88129i0.setVisibility(0);
            } else {
                this.B.setVisibility(8);
                this.O.setVisibility(8);
                this.f88129i0.setVisibility(8);
            }
        }
    }

    private void x() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462460604343850L).isSupported) {
            if (m.i()) {
                this.C.setVisibility(0);
                this.P.setVisibility(0);
                this.f88130j0.setVisibility(0);
            } else {
                this.C.setVisibility(8);
                this.P.setVisibility(8);
                this.f88130j0.setVisibility(8);
            }
        }
    }

    private void z(SongQuality songQuality) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(songQuality, this, 462473489245741L).isSupported) {
            this.f88124d0.setSelected(false);
            this.f88123c0.setSelected(false);
            this.f88122b0.setSelected(false);
            this.f88121a0.setSelected(false);
            this.f88125e0.setSelected(false);
            this.f88140p0.setSelected(false);
            this.f88136n0.setSelected(false);
            this.f88132l0.setSelected(false);
            this.f88131k0.setSelected(false);
            this.f88142q0.setSelected(false);
            if (songQuality == SongQuality.QUALITY_STANDARD) {
                this.f88131k0.setSelected(true);
                this.f88121a0.setSelected(true);
                return;
            }
            if (songQuality == SongQuality.QUALITY_HIGHEST) {
                this.f88132l0.setSelected(true);
                this.f88122b0.setSelected(true);
                return;
            }
            if (songQuality == SongQuality.QUALITY_SUPER) {
                this.f88136n0.setSelected(true);
                this.f88123c0.setSelected(true);
            } else if (songQuality == SongQuality.QUALITY_HIFI_HIGH) {
                this.f88140p0.setSelected(true);
                this.f88124d0.setSelected(true);
            } else if (songQuality == SongQuality.QUALITY_VIPER_MASTERTAPE) {
                this.f88142q0.setSelected(true);
                this.f88125e0.setSelected(true);
            } else {
                this.f88131k0.setSelected(true);
                this.f88121a0.setSelected(true);
            }
        }
    }

    @Override // com.kugou.common.widget.base.NavigationBarContent
    public /* bridge */ /* synthetic */ NavigationBarPolicy navigationBarPolicy() {
        return com.kugou.common.widget.base.c.a(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id2 = view.getId();
        if (SystemClock.elapsedRealtime() - this.f88160z0 < 200) {
            return;
        }
        this.f88160z0 = SystemClock.elapsedRealtime();
        if (id2 == i.quality_2g_standard_layout) {
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getActivity(), mb0.b.f161195tk));
            SettingPrefs settingPrefsN0 = SettingPrefs.N0();
            SongQuality songQuality = SongQuality.QUALITY_STANDARD;
            settingPrefsN0.J5(songQuality.getType());
            SettingPrefs.N0().C4(true);
            C(songQuality);
            SettingClickTrace.INSTANCE.click("非Wi-Fi网络下试听音质", "标准音质");
            return;
        }
        if (id2 == i.quality_2g_high_layout) {
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getActivity(), mb0.b.f161232uk));
            com.kugou.common.musicfees.d.p(0, SongQuality.QUALITY_HIGHEST.getType(), getMusicFeesDelegate());
            SettingClickTrace.INSTANCE.click("非Wi-Fi网络下试听音质", "高品音质");
            return;
        }
        if (id2 == i.quality_2g_super_layout) {
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(this.mContext, mb0.b.Rk));
            if ((this.f88150u0.getVisibility() == 0 || this.f88154w0.getVisibility() == 0) && !hx.a.G2()) {
                new NeedCTVipDialog(getActivity(), false).show();
                return;
            } else {
                com.kugou.common.musicfees.d.p(0, SongQuality.QUALITY_SUPER.getType(), getMusicFeesDelegate());
                SettingClickTrace.INSTANCE.click("非Wi-Fi网络下试听音质", "无损音质");
                return;
            }
        }
        if (id2 == i.quality_2g_hires_layout) {
            if (PlaybackServiceUtil.E3()) {
                r4.j(KGCommonApplication.getContext(), "当前连接设备不支持Hi-Res音质");
                return;
            } else {
                com.kugou.common.musicfees.d.p(0, SongQuality.QUALITY_HIFI_HIGH.getType(), getMusicFeesDelegate());
                SettingClickTrace.INSTANCE.click("非Wi-Fi网络下试听音质", "Hi-Res音质");
                return;
            }
        }
        if (id2 == i.quality_2g_mastertape_layout) {
            if (PlaybackServiceUtil.E3()) {
                r4.j(KGCommonApplication.getContext(), "当前连接设备不支持Hi-Res音质");
                return;
            } else {
                com.kugou.common.musicfees.d.p(0, SongQuality.QUALITY_VIPER_MASTERTAPE.getType(), getMusicFeesDelegate());
                SettingClickTrace.INSTANCE.click("非Wi-Fi网络下试听音质", "蝰蛇母带音质");
                return;
            }
        }
        if (id2 == i.quality_wifi_standard_layout) {
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getActivity(), mb0.b.f161417zk));
            SettingPrefs settingPrefsN1 = SettingPrefs.N0();
            SongQuality songQuality2 = SongQuality.QUALITY_STANDARD;
            settingPrefsN1.O5(songQuality2.getType());
            D(songQuality2);
            SettingClickTrace.INSTANCE.click("Wi-Fi网络下试听音质", "标准音质");
            return;
        }
        if (id2 == i.quality_wifi_high_layout) {
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(getActivity(), mb0.b.Ak));
            com.kugou.common.musicfees.d.p(1, SongQuality.QUALITY_HIGHEST.getType(), getMusicFeesDelegate());
            SettingClickTrace.INSTANCE.click("Wi-Fi网络下试听音质", "高品音质");
            return;
        }
        if (id2 == i.quality_wifi_super_layout) {
            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(this.mContext, mb0.b.Sk));
            if ((this.f88152v0.getVisibility() == 0 || this.f88156x0.getVisibility() == 0) && !hx.a.G2()) {
                new NeedCTVipDialog(getActivity(), false).show();
                return;
            } else {
                com.kugou.common.musicfees.d.p(1, SongQuality.QUALITY_SUPER.getType(), getMusicFeesDelegate());
                SettingClickTrace.INSTANCE.click("Wi-Fi网络下试听音质", "无损音质");
                return;
            }
        }
        if (id2 == i.quality_wifi_hires_layout) {
            if (PlaybackServiceUtil.E3()) {
                r4.j(KGCommonApplication.getContext(), "当前连接设备不支持Hi-Res音质");
                return;
            } else {
                com.kugou.common.musicfees.d.p(1, SongQuality.QUALITY_HIFI_HIGH.getType(), getMusicFeesDelegate());
                SettingClickTrace.INSTANCE.click("Wi-Fi网络下试听音质", "Hi-Res音质");
                return;
            }
        }
        if (id2 == i.quality_wifi_mastertape_layout) {
            if (PlaybackServiceUtil.E3()) {
                r4.j(KGCommonApplication.getContext(), "当前连接设备不支持Hi-Res音质");
                return;
            } else {
                com.kugou.common.musicfees.d.p(1, SongQuality.QUALITY_VIPER_MASTERTAPE.getType(), getMusicFeesDelegate());
                SettingClickTrace.INSTANCE.click("Wi-Fi网络下试听音质", "蝰蛇母带音质");
                return;
            }
        }
        if (id2 == i.autodownload_quality_wifi_standard_layout) {
            SettingPrefs settingPrefsN2 = SettingPrefs.N0();
            SongQuality songQuality3 = SongQuality.QUALITY_STANDARD;
            settingPrefsN2.M5(songQuality3.getType());
            z(songQuality3);
            SettingClickTrace.INSTANCE.click("Wi-Fi下歌单自动下载音质", "标准音质");
            return;
        }
        if (id2 == i.autodownload_quality_wifi_high_layout) {
            com.kugou.common.musicfees.d.p(2, SongQuality.QUALITY_HIGHEST.getType(), getMusicFeesDelegate());
            SettingClickTrace.INSTANCE.click("Wi-Fi下歌单自动下载音质", "高品音质");
            return;
        }
        if (id2 == i.autodownload_quality_wifi_super_layout) {
            com.kugou.common.musicfees.d.p(2, SongQuality.QUALITY_SUPER.getType(), getMusicFeesDelegate());
            SettingClickTrace.INSTANCE.click("Wi-Fi下歌单自动下载音质", "无损音质");
            return;
        }
        if (id2 == i.autodownload_quality_wifi_hires_layout) {
            com.kugou.common.musicfees.d.p(2, SongQuality.QUALITY_HIFI_HIGH.getType(), getMusicFeesDelegate());
            SettingClickTrace.INSTANCE.click("Wi-Fi下歌单自动下载音质", "Hi-Res音质");
            return;
        }
        if (id2 == i.autodownload_quality_wifi_mastertape_layout) {
            com.kugou.common.musicfees.d.p(2, SongQuality.QUALITY_VIPER_MASTERTAPE.getType(), getMusicFeesDelegate());
            SettingClickTrace.INSTANCE.click("Wi-Fi下歌单自动下载音质", "蝰蛇母带音质");
            return;
        }
        if (id2 == i.quality_2g_mastertape_intro || id2 == i.quality_wifi_mastertape_intro || id2 == i.autodownload_quality_wifi_mastertape_intro) {
            String strD = n.H().d(KGConfigKeys.Eu);
            if (TextUtils.isEmpty(strD)) {
                strD = "https://activity.kugou.com/voo/v-2fb7fe03/index.html";
            }
            Bundle bundle = new Bundle();
            bundle.putString("web_url", strD);
            bundle.putBoolean("kg_felxo_web_fragment_is_waitfor_fragmentfirststart", false);
            Intent intent = new Intent();
            intent.setClass(getActivity(), KGFelxoWebActivity.class);
            intent.putExtras(bundle);
            startActivity(intent);
        }
    }

    @Override // com.kugou.android.app.swipeback.KGSwipeBackActivity, com.kugou.android.app.swipeback.SwipeBackActivity, com.kugou.android.common.delegate.DelegateActivity, com.kugou.android.common.activity.AbsBaseActivity, com.kugou.common.base.AbsPromptActivity, com.kugou.common.base.AbsFrameworkActivity, com.kugou.common.base.AbsSkinActivity, com.kugou.common.base.StateFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(bundle, this, 462443424474158L).isSupported) {
            super.onCreate(bundle);
            setContentView(l.setting_quality_activity);
            enableTitleDelegate();
            initDelegates();
            getTitleDelegate().v2();
            getTitleDelegate().c1(getString(R.string.quality_setting_title));
            getTitleDelegate().f2(false);
            getTitleDelegate().y1(false);
            initView();
            v();
            u();
            registerReceiver();
            new PadUIKitDelegate().b(findViewById(i.root_view));
        }
    }

    @Override // com.kugou.android.app.swipeback.KGSwipeBackActivity, com.kugou.android.common.delegate.DelegateActivity, com.kugou.android.common.activity.AbsBaseActivity, com.kugou.common.base.AbsFrameworkActivity, com.kugou.common.base.AbsSkinActivity, com.kugou.common.base.StateFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462486374148136L).isSupported) {
            unregisterReceiver();
            super.onDestroy();
        }
    }

    @Override // com.kugou.android.common.delegate.DelegateActivity, com.kugou.android.common.activity.AbsBaseActivity, com.kugou.common.base.AbsFrameworkActivity, com.kugou.common.base.AbsGrayModeActivity, com.kugou.common.base.StateFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 462482079180335L).isSupported) {
            super.onResume();
        }
    }

    @Override // com.kugou.android.common.activity.AbsBaseActivity, com.kugou.common.base.AbsSkinActivity
    public void onSkinAllChanged() {
        super.onSkinAllChanged();
        com.kugou.framework.musicfees.vip.b.e(this.f88155x, this.F, null, this.D, this.E);
        com.kugou.framework.musicfees.vip.b.e(this.W, this.Z, null, this.X, this.Y);
        com.kugou.framework.musicfees.vip.b.e(this.f88142q0, this.f88148t0, null, this.f88144r0, this.f88146s0);
    }
}
