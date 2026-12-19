package com.kugou.android.app.player.domain.qualitysel;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface;
import com.kugou.android.app.player.domain.qualitysel.item.QualitySwitchItemView;
import com.kugou.android.app.player.domain.qualitysel.tips.IQualityVipTipsDelegate;
import com.kugou.android.common.utils.KGSystemUtil;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.skinpro.event.SkinChangedEvent;
import com.kugou.common.utils.ListUtil;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.l3;
import com.kugou.common.widget.ViewUtils;
import com.kugou.framework.musicfees.VipJumpUtils;
import com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.qq.e.tg.playable.TADPlayableActionName;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import de.greenrobot.event.EventBus;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public class ToneQualitySelDialog extends com.kugou.common.dialog8.b implements View.OnClickListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private LayoutInflater f55685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f55686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private w[] f55687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearLayout f55688e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private TextView f55689f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f55690g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private TextView f55691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private TextView f55692i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private w f55693j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.kugou.framework.musicfees.ui.b f55694k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    int f55695l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f55696m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    boolean f55697n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final IQualityItemClickInterface f55698o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private OnItemClickListener f55699p;

    public interface OnItemClickListener {
        boolean onItemClick(int i11);
    }

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ToneQualitySelDialog.this.dismiss();
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821106, "click").a("mixsongid", String.valueOf(ToneQualitySelDialog.this.i0())).n(String.valueOf(ToneQualitySelDialog.this.f55696m)));
            if (hx.a.b2()) {
                VipJumpUtils.c().i1(true).W0(90241).h1(4).J0(view.getContext());
            } else {
                KGSystemUtil.startLoginFragment(KGCommonApplication.getContext(), false, false);
            }
        }
    }

    class b implements IQualityItemClickInterface {
        b() {
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public void a(w wVar, View view) {
            if (SwordSwitches.switches3 != null) {
                boolean z11 = SwordProxy.proxy2Arg(wVar, view, this, 300355654347291L).isSupported;
            }
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public void b(View view, w wVar) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(view, wVar, this, 300342769445400L).isSupported) {
                ToneQualitySelDialog.this.onClick(view);
            }
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public void c(w wVar) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(wVar, this, 300351359379994L).isSupported) {
                ToneQualitySelDialog.this.dismiss();
            }
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public boolean d() {
            if (SwordSwitches.switches3 == null) {
                return true;
            }
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300347064412697L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
            return true;
        }
    }

    class c implements View.OnClickListener {
        final /* synthetic */ w val$ssvipItemtrail;

        c(w wVar) {
            this.val$ssvipItemtrail = wVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ToneQualitySelDialog.this.X0(this.val$ssvipItemtrail);
            ToneQualitySelDialog.this.L0(SongQuality.QUALITY_HIFI_HIGH.getType());
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821104, "click").a("mixsongid", String.valueOf(ToneQualitySelDialog.this.i0())));
        }
    }

    class d implements View.OnClickListener {
        final /* synthetic */ w val$qualityItemEntity;

        d(w wVar) {
            this.val$qualityItemEntity = wVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ToneQualitySelDialog.this.X0(this.val$qualityItemEntity);
        }
    }

    class e implements IFeeQualityUseInterface {
        final /* synthetic */ w val$qualityItemEntity;

        e(w wVar) {
            this.val$qualityItemEntity = wVar;
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void a(boolean z11) {
            if ((SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 300334179510302L).isSupported) && z11) {
                ToneQualitySelDialog.this.h0(this.val$qualityItemEntity, true, true);
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void dismissProgressDialog() {
            if ((SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300338474477599L).isSupported) && ToneQualitySelDialog.this.f55694k != null) {
                ToneQualitySelDialog.this.f55694k.a();
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void showProgressDialog() {
            if ((SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300329884543005L).isSupported) && ToneQualitySelDialog.this.f55694k != null) {
                ToneQualitySelDialog.this.f55694k.c(((com.kugou.common.dialog8.a) ToneQualitySelDialog.this).mContext);
            }
        }
    }

    public ToneQualitySelDialog(Context context) {
        super(context);
        this.f55686c = 0;
        this.f55687d = new w[0];
        this.f55695l = 1;
        this.f55696m = 1;
        this.f55697n = false;
        this.f55698o = new b();
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    private void B0(w wVar, View view) {
        String strB;
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(wVar, view, this, 300407193955359L).isSupported) {
            TextView textView = (TextView) view.findViewById(nl.i.kg_quality_ssvip_privilege);
            com.kugou.framework.musicfees.dolby.entity.a aVarD = wVar.d();
            com.kugou.common.musicfees.mediastore.entity.e eVarE = wVar.e();
            if (eVarE == null || aVarD == null) {
                strB = null;
            } else {
                boolean z11 = MusicPkgFeeUtilsV3.b(eVarE.y()) || f0.T(eVarE) || hx.a.A2();
                boolean z12 = f0.e(eVarE) || f0.A0(eVarE) || f0.a0(eVarE) || f0.e(eVarE);
                if (z11 || !z12) {
                    strB = null;
                } else if (aVarD.u()) {
                    strB = com.kugou.framework.musicfees.dolby.c.b(aVarD.i());
                    this.f55695l = 3;
                } else if (aVarD.a()) {
                    String strA = com.kugou.framework.musicfees.dolby.c.a(aVarD.i());
                    textView.setOnClickListener(new d(wVar));
                    strB = strA;
                } else {
                    strB = null;
                }
            }
            textView.setText(strB);
            com.kugou.android.app.player.utils.y.K(!TextUtils.isEmpty(strB), textView);
        }
    }

    private boolean C0(w wVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(wVar, this, 300424373825051L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return (wVar == null || wVar.f55754c.contains("云盘文件") || !p00.a.g(wVar.f55756e)) ? false : true;
    }

    private boolean F0(w wVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(wVar, this, 300415783890457L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return (wVar == null || wVar.f55754c.contains("云盘文件") || wVar.f55756e != SongQuality.QUALITY_HIFI_HIGH.getType() || wVar.d() == null || !wVar.d().a()) ? false : true;
    }

    public static boolean G0(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, null, 300428668792348L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        a2.D("zzm-log", "goods:" + eVar.N() + "charge:" + eVar.H());
        return (f0.k0(eVar) || f0.T(eVar)) ? false : true;
    }

    private List<w> J0() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300420078857754L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (List) swordProxyResultProxy0Arg.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        for (w wVar : this.f55687d) {
            if (C0(wVar)) {
                arrayList.add(wVar);
            }
        }
        return arrayList;
    }

    private w K0() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300411488923160L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (w) swordProxyResultProxy0Arg.result;
            }
        }
        for (w wVar : this.f55687d) {
            if (F0(wVar)) {
                return wVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 300467323498525L).isSupported) {
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821097, "click").a("type", String.valueOf(this.f55695l)).a("mixsongid", String.valueOf(i0())).a("svar1", j0() ? "1" : "0").o(this.f55697n ? "1" : "0").p(m0() ? "1" : "0").a("ivar4", p00.a.b(i11)));
        }
    }

    private void O0() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300450143629337L).isSupported) {
            P0(this.f55686c);
        }
    }

    private void V0() {
        String str;
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300394309053468L).isSupported) {
            w wVar = null;
            boolean z11 = false;
            for (w wVar2 : this.f55687d) {
                if (F0(wVar2)) {
                    wVar = wVar2;
                }
                if (p00.a.g(wVar2.f55756e) && !wVar2.f55754c.contains("云盘文件") && wVar2.e() != null && (MusicPkgFeeUtilsV3.b(wVar2.e().y()) || f0.T(wVar2.e()))) {
                    z11 = true;
                }
            }
            this.f55696m = 0;
            if (z11 || wVar != null) {
                com.kugou.android.app.player.utils.y.u(this.f55690g);
                this.f55689f.setGravity(17);
                this.f55695l = 2;
                str = "切换音质";
            } else {
                this.f55689f.setGravity(16);
                if (J0().isEmpty()) {
                    this.f55690g.setVisibility(hx.a.B2() ? 8 : 0);
                    this.f55690g.setText("开通概念版VIP");
                    this.f55696m = 1;
                    str = "概念版VIP专属音质";
                } else {
                    this.f55690g.setVisibility(hx.a.A2() ? 8 : 0);
                    this.f55690g.setText("开通超级VIP");
                    this.f55696m = 2;
                    str = "超级VIP专属音质";
                }
            }
            if (com.kugou.framework.musicfees.vip.d.e()) {
                IQualityVipTipsDelegate.INSTANCE.getDelegate().a(this, getTitleView());
                str = "选择音质";
            }
            this.f55689f.setText(str);
            if (com.kugou.android.app.player.utils.y.B(this.f55690g)) {
                com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821105, TADPlayableActionName.EXPOSURE).a("mixsongid", String.valueOf(i0())).n(String.valueOf(this.f55696m)));
                this.f55690g.setOnClickListener(new a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X0(w wVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(wVar, this, 300501683237405L).isSupported) {
            if (this.f55694k == null) {
                this.f55694k = new com.kugou.framework.musicfees.ui.b();
            }
            n90.f.C(wVar.d(), hx.a.V0(), new e(wVar));
        }
    }

    private boolean d0(w wVar) {
        com.kugou.framework.musicfees.dolby.entity.a aVarD;
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(wVar, this, 300488798335514L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (wVar == null || (aVarD = wVar.d()) == null || (!aVarD.a() && !aVarD.u())) {
            return false;
        }
        if (a2.f106038e) {
            a2.i("zhpu_select", "checkTrialStatus qualityLimitedInfo:" + aVarD);
        }
        if (aVarD.a()) {
            X0(wVar);
        } else if (aVarD.u()) {
            h0(wVar, false, true);
        }
        return true;
    }

    private LinearLayout e0() {
        LinearLayout linearLayout;
        w wVar;
        String str;
        View viewInflate;
        int iR;
        w wVar2;
        int i11 = 1;
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300402898988062L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (LinearLayout) swordProxyResultProxy0Arg.result;
            }
        }
        LinearLayout linearLayout2 = new LinearLayout(getContext());
        linearLayout2.setOrientation(1);
        w wVarK0 = K0();
        if (wVarK0 != null) {
            View viewInflate2 = this.f55685b.inflate(nl.l.kg_quality_switch_item_limit_layout, (ViewGroup) linearLayout2, false);
            viewInflate2.findViewById(nl.i.get_limit).setOnClickListener(new c(wVarK0));
            linearLayout2.addView(viewInflate2, -1, SystemUtils.R(75.0f));
        }
        List<w> listJ0 = J0();
        if (!ListUtil.l(listJ0)) {
            QualitySwitchItemView qualitySwitchItemView = new QualitySwitchItemView(getContext());
            qualitySwitchItemView.setQualityItemClickInterface(this.f55698o);
            qualitySwitchItemView.a(listJ0);
            linearLayout2.addView(qualitySwitchItemView, -1, SystemUtils.R(50.0f));
        }
        Drawable drawableG = l3.k().a(Color.parseColor("#F6B331")).i(SystemUtils.R(2.0f), SystemUtils.R(2.0f), SystemUtils.R(0.5f), SystemUtils.R(2.0f)).g();
        int i12 = 0;
        while (true) {
            w[] wVarArr = this.f55687d;
            if (i12 >= wVarArr.length) {
                return linearLayout2;
            }
            w wVar3 = wVarArr[i12];
            if (wVar3 == wVarK0 || C0(wVar3)) {
                linearLayout = linearLayout2;
                wVarK0 = wVarK0;
            } else {
                int i13 = wVar3.f55756e;
                SongQuality songQuality = SongQuality.QUALITY_HIFI_HIGH;
                if (i13 != songQuality.getType() || wVar3.f55754c.contains("云盘文件")) {
                    View viewInflate3 = this.f55685b.inflate(nl.l.kg_quality_switch_item_layout, (ViewGroup) linearLayout2, false);
                    int iR2 = SystemUtils.R(45.0f);
                    ((TextView) viewInflate3.findViewById(R.id.text1)).setText(String.format(Locale.CHINESE, "%s (%s)", wVar3.f55754c, wVar3.f55755d));
                    View viewFindViewById = viewInflate3.findViewById(R.id.icon2);
                    TextView textView = (TextView) viewInflate3.findViewById(nl.i.tv_limit);
                    textView.setBackground(drawableG);
                    textView.setVisibility(8);
                    ImageView imageView = (ImageView) viewInflate3.findViewById(nl.i.iv_q_vip);
                    imageView.setVisibility(8);
                    if (wVar3.f55754c.contains("云盘文件")) {
                        viewFindViewById.setVisibility(8);
                    } else if ((wVar3.f55756e != SongQuality.QUALITY_SUPER.getType() && wVar3.f55756e != songQuality.getType() && wVar3.f55756e != SongQuality.QUALITY_HIGHEST.getType()) || wVar3.e() == null || !f0.k0(wVar3.e()) || f0.Y(wVar3.e())) {
                        int i14 = 8;
                        com.kugou.common.musicfees.mediastore.entity.e eVarE = (wVar3.e() != null || (wVar = this.f55693j) == null) ? wVar3.e() : wVar.e();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("goods == null :");
                        sb2.append(eVarE == null);
                        a2.D("zzm-log", sb2.toString());
                        if (eVarE != null && G0(eVarE)) {
                            i14 = 0;
                        }
                        viewFindViewById.setVisibility(i14);
                    } else if (MusicPkgFeeUtilsV3.b(wVar3.e().y())) {
                        viewFindViewById.setVisibility(8);
                    } else {
                        da0.h.o(viewFindViewById, wVar3.f55756e, 1);
                    }
                    if ((wVar3.f55756e == SongQuality.QUALITY_SUPER.getType() || wVar3.f55756e == SongQuality.QUALITY_HIGHEST.getType()) && (hx.a.I2() || com.kugou.framework.musicfees.vip.d.e())) {
                        int iP3 = SystemUtils.p3();
                        if (iP3 >= 0 && !hx.a.E2()) {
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
                        } else if (com.kugou.framework.musicfees.vip.d.e()) {
                            imageView.setVisibility(0);
                        }
                        this.f55697n = (textView.getVisibility() == 0 || imageView.getVisibility() == 0) && viewFindViewById.getVisibility() == 0;
                    }
                    viewInflate = viewInflate3;
                    iR = iR2;
                } else {
                    viewInflate = this.f55685b.inflate(nl.l.kg_quality_switch_item_ssvip_listen_layout, (ViewGroup) linearLayout2, false);
                    iR = SystemUtils.R(60.0f);
                    View viewFindViewById2 = viewInflate.findViewById(nl.i.pay_icon);
                    this.f55691h = (TextView) viewInflate.findViewById(nl.i.kg_dolby_quality_name);
                    TextView textView2 = (TextView) viewInflate.findViewById(nl.i.kg_quality_tip);
                    this.f55692i = textView2;
                    View[] viewArr = new View[2];
                    viewArr[0] = this.f55691h;
                    viewArr[i11] = textView2;
                    g10.g.a(viewArr);
                    this.f55691h.setAlpha(0.9f);
                    this.f55692i.setAlpha(0.5f);
                    updateSkin();
                    this.f55692i.setTextSize(i11, 11.0f);
                    if (MusicPkgFeeUtilsV3.b(wVar3.e().y())) {
                        viewFindViewById2.setVisibility(8);
                    } else {
                        com.kugou.common.musicfees.mediastore.entity.e eVarE2 = (wVar3.e() != null || (wVar2 = this.f55693j) == null) ? wVar3.e() : wVar2.e();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append("goods == null :");
                        sb3.append(eVarE2 == null);
                        a2.D("zzm-log", sb3.toString());
                        viewFindViewById2.setVisibility((eVarE2 == null || !G0(eVarE2)) ? 8 : 0);
                    }
                    if (wVar3.d() != null) {
                        B0(wVar3, viewInflate);
                    }
                }
                viewInflate.setOnClickListener(this);
                viewInflate.setTag(Integer.valueOf(i12));
                viewInflate.setTag(nl.i.content_item_tag, wVar3);
                linearLayout = linearLayout2;
                linearLayout.addView(viewInflate, -1, iR);
            }
            i12++;
            linearLayout2 = linearLayout;
            wVarK0 = wVarK0;
            i11 = 1;
        }
    }

    private View f0() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300398604020765L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (View) swordProxyResultProxy0Arg.result;
            }
        }
        View viewInflate = LayoutInflater.from(this.mContext).inflate(com.kugou.framework.musicfees.vip.d.e() ? nl.l.kg_player_title_ly_quality_with_qvip : nl.l.kg_player_title_ly_quality, (ViewGroup) null);
        this.f55689f = (TextView) viewInflate.findViewById(nl.i.title);
        this.f55690g = (TextView) viewInflate.findViewById(nl.i.title_second);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h0(w wVar, boolean z11, boolean z12) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy3Arg(wVar, Boolean.valueOf(z11), Boolean.valueOf(z12), this, 300493093302811L).isSupported) {
            if (z12) {
                n90.f.v();
                n90.f.x(SongQuality.intToSongQuality(wVar.f55756e));
            }
            boolean zB = com.kugou.framework.musicfees.dolby.b.b();
            if (da0.m.l(wVar.f55753b, wVar.f55756e, true, false)) {
                EventBus.getDefault().post(new s80.c(false, wVar.f55756e, zB).f(z11).e(!com.kugou.framework.musicfees.dolby.b.a(wVar.f55756e, true, zB)));
            }
            dismiss();
        }
    }

    private void init() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300390014086171L).isSupported) {
            setTitleView(f0());
            V0();
            addBodyView(this.f55688e);
            getNegativeBtn().setVisibility(4);
            ViewUtils.y(getNegativeBtn(), -1, SystemUtils.R(25.0f));
            resizeLayoutForMiui12();
        }
    }

    public void N0(OnItemClickListener onItemClickListener) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(onItemClickListener, this, 300484503368217L).isSupported) {
            this.f55699p = onItemClickListener;
        }
    }

    public void P0(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 300454438596634L).isSupported) {
            U0(i11);
        }
    }

    public void S0(w wVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(wVar, this, 300437258726942L).isSupported) {
            this.f55693j = wVar;
        }
    }

    public void U0(int i11) {
        LinearLayout linearLayout;
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 300445848662040L).isSupported) && (linearLayout = this.f55688e) != null) {
            if (i11 < 0 || i11 >= this.f55687d.length) {
                i11 = this.f55687d.length - 1;
            }
            w wVar = this.f55687d[i11];
            int childCount = linearLayout.getChildCount();
            for (int i12 = 0; i12 < childCount; i12++) {
                View childAt = this.f55688e.getChildAt(i12);
                if (childAt instanceof QualitySwitchItemView) {
                    ((QualitySwitchItemView) childAt).setSelectQualityItemEntity(wVar);
                } else if (childAt.getTag(nl.i.content_item_tag) instanceof w) {
                    w wVar2 = (w) childAt.getTag(nl.i.content_item_tag);
                    View viewFindViewById = childAt.findViewById(R.id.icon);
                    if (wVar2 == wVar) {
                        viewFindViewById.setSelected(true);
                        viewFindViewById.setVisibility(0);
                    } else {
                        viewFindViewById.setVisibility(8);
                    }
                }
            }
        }
    }

    public void W0(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 300458733563931L).isSupported) {
            this.f55686c = i11;
            show();
            O0();
        }
    }

    public boolean c0(int i11) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 300497388270108L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        for (w wVar : this.f55687d) {
            if (!wVar.f55754c.contains("云盘文件")) {
                if (i11 == 8 && wVar.f55756e == SongQuality.QUALITY_VIPER_MASTERTAPE.getType()) {
                    boolean zA2 = hx.a.A2();
                    if (zA2 || (wVar.d() != null && wVar.d().u())) {
                        h0(wVar, false, !zA2);
                        return true;
                    }
                    if (wVar.d() != null && wVar.d().a()) {
                        X0(wVar);
                        return true;
                    }
                } else if (i11 == 7 && wVar.f55756e == SongQuality.QUALITY_HIFI_HIGH.getType()) {
                    boolean z11 = hx.a.B2() || hx.a.A2();
                    if (z11 || (wVar.d() != null && wVar.d().u())) {
                        h0(wVar, false, !z11);
                        return true;
                    }
                    if (wVar.d() != null && wVar.d().a()) {
                        X0(wVar);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.kugou.common.dialog8.a, com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, com.kugou.common.dialog.control.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 300463028531228L).isSupported) {
            super.dismiss();
            EventBus.getDefault().unregister(this);
        }
    }

    public void g0(w... wVarArr) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(wVarArr, this, 300432963759645L).isSupported) {
            this.f55687d = wVarArr;
        }
    }

    @Override // com.kugou.common.dialog8.a
    public View getTargetView() {
        if (SwordSwitches.switches3 == null) {
            return null;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300514568139800L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return (View) swordProxyResultProxy0Arg.result;
        }
        return null;
    }

    public long i0() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300480208400920L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        w wVar = this.f55693j;
        if (wVar != null) {
            return wVar.e().x();
        }
        return 0L;
    }

    @Override // com.kugou.common.dialog8.a
    public boolean isUseBlurDelegate() {
        if (SwordSwitches.switches3 == null) {
            return true;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300510273171999L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return true;
    }

    public boolean j0() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300471618465822L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (this.f55687d != null) {
            int i11 = 0;
            while (true) {
                w[] wVarArr = this.f55687d;
                if (i11 >= wVarArr.length) {
                    break;
                }
                if (wVarArr[i11].f55756e == SongQuality.QUALITY_HIFI_HIGH.getType()) {
                    return true;
                }
                i11++;
            }
        }
        return false;
    }

    public boolean m0() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 300475913433119L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (this.f55687d != null) {
            int i11 = 0;
            while (true) {
                w[] wVarArr = this.f55687d;
                if (i11 >= wVarArr.length) {
                    break;
                }
                if (wVarArr[i11].f55756e == SongQuality.QUALITY_VIPER_MASTERTAPE.getType()) {
                    return true;
                }
                i11++;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0050  */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        w wVar;
        Integer num = (Integer) view.getTag();
        if (num != null && num.intValue() == this.f55686c) {
            if (a2.f106038e) {
                a2.i("zhpu_select", "onClick curIndex:" + this.f55686c + ",pos:" + num);
            }
            dismiss();
            return;
        }
        if (num == null || num.intValue() < 0) {
            wVar = null;
        } else {
            int iIntValue = num.intValue();
            w[] wVarArr = this.f55687d;
            if (iIntValue < wVarArr.length) {
                wVar = wVarArr[num.intValue()];
            } else {
                wVar = null;
            }
        }
        if (wVar != null) {
            L0(wVar.f55756e);
        }
        if (d0(wVar)) {
            return;
        }
        OnItemClickListener onItemClickListener = this.f55699p;
        if (onItemClickListener == null || onItemClickListener.onItemClick(num.intValue())) {
            this.f55686c = num.intValue();
            O0();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(bundle, this, 300385719118874L).isSupported) {
            super.onCreate(bundle);
            this.f55685b = LayoutInflater.from(getContext());
            this.f55688e = e0();
            setBackgroundType(4);
            init();
        }
    }

    public void onEventMainThread(SkinChangedEvent skinChangedEvent) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(skinChangedEvent, this, 300505978204702L).isSupported) {
            O0();
            updateSkin();
        }
    }

    @Override // com.kugou.common.dialog8.a, com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, android.app.Dialog
    public void show() {
        super.show();
        com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821096, TADPlayableActionName.EXPOSURE).a("type", String.valueOf(this.f55695l)).a("mixsongid", String.valueOf(i0())).o(this.f55697n ? "1" : "0").p(m0() ? "1" : "0").a("svar1", j0() ? "1" : "0"));
        if (this.f55695l == 2) {
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821103, TADPlayableActionName.EXPOSURE).a("mixsongid", String.valueOf(i0())));
        }
        EventBus.getDefault().register(this.mContext.getClassLoader(), getClass().getName(), this);
    }

    public void updateSkin() {
        if (this.f55691h == null || this.f55692i == null) {
            return;
        }
        if (d10.d.E()) {
            this.f55691h.setTextColor(-9541);
            this.f55692i.setTextColor(-9541);
        } else {
            this.f55691h.setTextColor(-9356516);
            this.f55692i.setTextColor(-9356516);
        }
    }
}
