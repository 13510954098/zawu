package com.kugou.framework.musicfees.ui.delegatetask.delegate;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.widget.Button;
import com.kugou.android.app.MediaActivity;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.app.flexowebview.KGFelxoWebFragment;
import com.kugou.android.app.flexowebview.KGFlexoWebActivity;
import com.kugou.android.app.swipeback.KGSwipeBackActivity;
import com.kugou.android.audiobook.detail.widget.AudiobookbuyDialog;
import com.kugou.android.common.widget.AlbumBuyImageDialog;
import com.kugou.android.common.widget.musicselect.MusicSelectDialog;
import com.kugou.android.kuqun.KuqunUtilsCommon;
import com.kugou.android.netmusic.bills.classfication.AlbumDetailFragment;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.base.AbsFrameworkActivity;
import com.kugou.common.base.AbsFrameworkFragment;
import com.kugou.common.config.CommonConfigKeys;
import com.kugou.common.config.ConfigKey;
import com.kugou.common.config.j0;
import com.kugou.common.dialog8.OnPopDialogClickListener;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.musicfees.framework.FeeTask;
import com.kugou.common.musicfees.mediastore.entity.HashOffset;
import com.kugou.common.network.ParamGenerator;
import com.kugou.common.network.checkip.RoamUtils;
import com.kugou.common.player.manager.PlayMode;
import com.kugou.common.setting.CommonSettingPrefs;
import com.kugou.common.skinpro.entity.SkinColorType;
import com.kugou.common.userCenter.UserInfoConstant$LoginSourceType;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.r4;
import com.kugou.common.utils.t3;
import com.kugou.common.utils.v4;
import com.kugou.common.utils.y4;
import com.kugou.fanxing.util.BaseClassify;
import com.kugou.framework.musicfees.VipJumpUtils;
import com.kugou.framework.musicfees.a0;
import com.kugou.framework.musicfees.a1;
import com.kugou.framework.musicfees.c1;
import com.kugou.framework.musicfees.d1;
import com.kugou.framework.musicfees.entity.KuBiBuyInfo;
import com.kugou.framework.musicfees.entity.PayPageJumpEntity;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.musicfees.feefront.FeeFrontInterceptDialogUtils;
import com.kugou.framework.musicfees.musicv3.PayPageJumpServices;
import com.kugou.framework.musicfees.ui.MulityMusicPkgDownDialog;
import com.kugou.framework.musicfees.ui.OnFeeDialogClickListener;
import com.kugou.framework.musicfees.ui.dialog.FeeInterceptDialog;
import com.kugou.framework.musicfees.ui.dialog.FeeStrengthenInterceptDialog;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.kugou.framework.musicfees.vip_chang.DownChangDialog;
import com.kugou.framework.musicfees.x;
import com.kugou.framework.musicfees.z;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.tasksys.entity.MyCoupon;
import com.qq.e.comm.util.AdErrorConvertor;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import de.greenrobot.event.EventBus;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import retrofit2.Call;
import retrofit2.Callback;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d extends com.kugou.framework.musicfees.ui.delegatetask.delegate.a {
    private volatile boolean K;
    private volatile boolean L;
    protected DialogInterface.OnKeyListener M;
    private NumberFormat N;
    private DialogInterface.OnKeyListener O;

    class a implements Runnable {
        final /* synthetic */ com.kugou.common.musicfees.mediastore.entity.e val$goods;

        /* JADX INFO: renamed from: com.kugou.framework.musicfees.ui.delegatetask.delegate.d$a$a, reason: collision with other inner class name */
        class C1636a implements OnPopDialogClickListener {
            C1636a() {
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onNegativeClick() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218854353723931L).isSupported) {
                    d.this.f114788r.dismiss();
                    d.this.finish();
                }
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onOptionClick(com.kugou.common.dialog8.h hVar) {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(hVar, this, 218850058756634L).isSupported) {
                    if (hVar.d() != 0) {
                        d.this.f114788r.dismiss();
                        d.this.finish();
                    } else {
                        if (!hx.a.b2()) {
                            d.this.Z();
                            return;
                        }
                        d dVar = d.this;
                        dVar.f1(dVar.h0(), false);
                        pb0.c cVarU0 = d.this.U0();
                        new pb0.b().w(d.this.h0()).t(3004).n(4002).p(cVarU0 != null ? cVarU0.a() : null).b();
                    }
                }
            }

            @Override // com.kugou.common.dialog8.OnPopDialogClickListener
            public void onPositiveClick() {
            }
        }

        a(com.kugou.common.musicfees.mediastore.entity.e eVar) {
            this.val$goods = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.kugou.common.dialog8.popdialogs.c cVar = d.this.f114788r;
            if (cVar == null || !cVar.isShowing()) {
                pb0.c cVarU0 = d.this.U0();
                if (hx.a.b2()) {
                    d dVar = d.this;
                    if (dVar.D) {
                        dVar.D = false;
                        dVar.f1(dVar.h0(), false);
                        new pb0.b().w(d.this.h0()).t(3004).n(4002).p(cVarU0 != null ? cVarU0.a() : null).b();
                    }
                }
                d.this.O1();
                d.this.f114788r = new com.kugou.common.dialog8.popdialogs.c(d.this.f114774c);
                d.this.f114788r.setNegativeHint("取消");
                d.this.f114788r.setCanceledOnTouchOutside(false);
                d.this.f114788r.setTitleVisible(false);
                d dVar2 = d.this;
                dVar2.f114788r.h0(dVar2.M1());
                d.this.f114788r.setDismissOnClickView(false);
                d.this.f114788r.setButtonMode(0);
                d.this.f114788r.setButtonMode(3);
                String string = da0.g.l() ? d.this.getActivity().getString(R.string.kg_music_pkg_download_coin_buy_text_v2) : d.this.getActivity().getString(R.string.kg_music_pkg_download_coin_buy_text_v1);
                d.this.f114788r.addOptionRow(string + "(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                d.this.f114788r.addOptionRow("取消", true);
                d.this.f114788r.setOnDialogClickListener(new C1636a());
                d dVar3 = d.this;
                dVar3.f114788r.setOnKeyListener(dVar3.M);
                d.this.f114788r.show();
                new pb0.b().w(d.this.h0()).n(-1).t(3004).p(cVarU0 != null ? cVarU0.a() : null).b();
            }
        }
    }

    class b implements Callback<PayPageJumpEntity> {
        b() {
        }

        @Override // retrofit2.Callback
        public void a(Call<PayPageJumpEntity> call, Throwable th2) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(call, th2, this, 218974612809759L).isSupported) {
                d.this.g2(true);
            }
        }

        @Override // retrofit2.Callback
        public void b(Call<PayPageJumpEntity> call, retrofit2.v<PayPageJumpEntity> vVar) {
            PayPageJumpEntity.DataBean dataBean;
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(call, vVar, this, 218970317842462L).isSupported) {
                PayPageJumpEntity payPageJumpEntityA = vVar.a();
                if (payPageJumpEntityA == null || payPageJumpEntityA.status != 1 || (dataBean = payPageJumpEntityA.data) == null) {
                    d.this.g2(false);
                } else if (1 == dataBean.is_can_jump_to) {
                    d.this.g2(true);
                } else {
                    d.this.g2(false);
                }
            }
        }
    }

    class c implements Runnable {
        final /* synthetic */ boolean val$isCanJumpBuy;

        class a implements AlbumBuyImageDialog.OnDialogClickListener {
            final /* synthetic */ com.kugou.common.musicfees.mediastore.entity.e val$goods;
            final /* synthetic */ List val$resourceDatas;

            a(com.kugou.common.musicfees.mediastore.entity.e eVar, List list) {
                this.val$goods = eVar;
                this.val$resourceDatas = list;
            }

            @Override // com.kugou.android.common.widget.AlbumBuyImageDialog.OnDialogClickListener
            public void a() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219236605818908L).isSupported) {
                    if (a2.f106038e) {
                        a2.i("AbsDialogDelegateFeeTask", "buyAlbum: goods.getTopic_url()=" + this.val$goods.P() + "  isCanJumpBuy=" + c.this.val$isCanJumpBuy);
                    }
                    if (!hx.a.b2()) {
                        AlbumBuyImageDialog albumBuyImageDialog = d.this.f114781k;
                        if (albumBuyImageDialog != null && albumBuyImageDialog.isShowing()) {
                            d.this.f114781k.dismiss();
                        }
                        d.this.r1();
                        return;
                    }
                    int i11 = 0;
                    if (!TextUtils.isEmpty(this.val$goods.P())) {
                        c cVar = c.this;
                        if (cVar.val$isCanJumpBuy) {
                            if (d.this.I1(this.val$goods)) {
                                d.this.N0(this.val$resourceDatas, false, 4003, ob0.m.f162627e);
                            }
                            i11 = 2;
                        } else {
                            AlbumBuyImageDialog albumBuyImageDialog2 = d.this.f114781k;
                            if (albumBuyImageDialog2 != null && albumBuyImageDialog2.isShowing()) {
                                d.this.f114781k.dismiss();
                            }
                            d.this.a0(this.val$resourceDatas);
                            d.this.N0(this.val$resourceDatas, false, 4003, ob0.m.f162627e);
                            i11 = 1;
                        }
                    } else if (d.this.I1(this.val$goods)) {
                        d.this.N0(this.val$resourceDatas, false, 4003, ob0.m.f162627e);
                    }
                    com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.a(KGCommonApplication.getContext(), mb0.b.RY).setSvar1(String.valueOf(i11)).setSvar2(this.val$goods.d()));
                    AlbumBuyImageDialog albumBuyImageDialog3 = d.this.f114781k;
                    if (albumBuyImageDialog3 == null || !albumBuyImageDialog3.isShowing()) {
                        return;
                    }
                    d.this.f114781k.dismiss();
                }
            }

            @Override // com.kugou.android.common.widget.AlbumBuyImageDialog.OnDialogClickListener
            public void b() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219240900786205L).isSupported) {
                    if (a2.f106038e) {
                        a2.i("AbsDialogDelegateFeeTask", "lookAlbumDetail: goods.getTopic_url()=" + this.val$goods.P());
                    }
                    d.this.f114781k.dismiss();
                    d.this.f114773b.a();
                    Bundle bundle = new Bundle();
                    bundle.putInt("albumid", t3.a(this.val$goods.d()));
                    bundle.putString(BaseClassify.LIVE_TYPE_KEY_SINGER, this.val$goods.M());
                    bundle.putString("mTitle", this.val$goods.e());
                    bundle.putString("mTitleClass", this.val$goods.e());
                    bundle.putString("imageurl", SystemUtils.d1(KGCommonApplication.getContext(), this.val$goods.u().e(), 1, true));
                    bundle.putInt("album_charge", this.val$goods.i());
                    bundle.putInt("album_count", this.val$goods.g());
                    com.kugou.common.base.i.n(AlbumDetailFragment.class, bundle);
                }
            }

            @Override // com.kugou.android.common.widget.AlbumBuyImageDialog.OnDialogClickListener
            public void close() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219245195753502L).isSupported) {
                    d.this.f114781k.dismiss();
                    d.this.f114773b.a();
                }
            }
        }

        c(boolean z11) {
            this.val$isCanJumpBuy = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<com.kugou.common.musicfees.framework.a<?>> listE0 = d.this.e0();
            if (listE0 == null || listE0.size() <= 0 || listE0.get(0) == null) {
                d.this.f114773b.a();
                return;
            }
            com.kugou.common.musicfees.mediastore.entity.e eVarB = listE0.get(0).b();
            Object objA = listE0.get(0).a();
            List<com.kugou.common.musicfees.framework.a<?>> listB = d.this.f114773b.b(8);
            List<com.kugou.common.musicfees.framework.a<?>> listB2 = d.this.f114773b.b(4);
            if (listB2 == null || listB2.size() == 0) {
                d.this.f114773b.f(listB, SongQuality.QUALITY_SUPER.getType());
            }
            d dVar = d.this;
            if (dVar.f114781k == null) {
                dVar.f114781k = new AlbumBuyImageDialog(d.this.f114774c);
            }
            d.this.f114781k.setDismissOnClickView(false);
            d.this.f114781k.setTitleVisible(false);
            d.this.f114781k.setCanceledOnTouchOutside(false);
            d.this.f114781k.setButtonMode(3);
            d.this.f114781k.f0(eVarB);
            d.this.f114781k.i0(objA);
            if ("Ringtone".equals(d.this.T().getType())) {
                d dVar2 = d.this;
                dVar2.f114781k.j0(dVar2.f114774c.getResources().getString(nl.n.kg_album_buy_ring_logic_tip));
            }
            d.this.f114781k.h0(!TextUtils.isEmpty(eVarB.P()));
            d.this.f114781k.g0(new a(eVarB, listE0));
            d dVar3 = d.this;
            dVar3.f114781k.setOnKeyListener(dVar3.M);
            d.this.f114781k.show();
            d.this.N0(listE0, true, -1, ob0.m.f162627e);
            String str = this.val$isCanJumpBuy ? "2" : "1";
            com.kugou.common.statistics.easytrace.task.a aVar = new com.kugou.common.statistics.easytrace.task.a(KGCommonApplication.getContext(), mb0.b.SY);
            if (TextUtils.isEmpty(eVarB.P())) {
                str = "0";
            }
            com.kugou.common.statistics.tool.m.g(aVar.setSvar1(str).setSvar2(eVarB.d()));
            d.this.O1();
        }
    }

    /* JADX INFO: renamed from: com.kugou.framework.musicfees.ui.delegatetask.delegate.d$d, reason: collision with other inner class name */
    class RunnableC1637d implements Runnable {

        /* JADX INFO: renamed from: com.kugou.framework.musicfees.ui.delegatetask.delegate.d$d$a */
        class a implements OnPopDialogClickListener {
            final /* synthetic */ List val$resourceDatas;

            a(List list) {
                this.val$resourceDatas = list;
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onNegativeClick() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219223720917017L).isSupported) {
                    d.this.f114780j.G0(-1);
                    d.this.f114780j.dismiss();
                    d dVar = d.this;
                    dVar.c2(dVar.r().f());
                    d.this.finish();
                }
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onOptionClick(com.kugou.common.dialog8.h hVar) {
                List<com.kugou.common.musicfees.framework.a<?>> listB;
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(hVar, this, 219219425949720L).isSupported) {
                    int iD = hVar.d();
                    if (iD == 0) {
                        d.this.f114780j.G0(0);
                        if (hx.a.b2()) {
                            d.this.f0(this.val$resourceDatas, ob0.m.f162627e);
                            return;
                        }
                        com.kugou.android.common.widget.wheel.a aVar = d.this.f114780j;
                        if (aVar != null && aVar.isShowing()) {
                            d.this.f114780j.dismiss();
                        }
                        d.this.r1();
                        return;
                    }
                    if (iD != 1) {
                        return;
                    }
                    d.this.f114780j.G0(1);
                    if (!hx.a.b2()) {
                        com.kugou.android.common.widget.wheel.a aVar2 = d.this.f114780j;
                        if (aVar2 != null && aVar2.isShowing()) {
                            d.this.f114780j.dismiss();
                        }
                        d.this.r1();
                        return;
                    }
                    if (!hx.a.g2()) {
                        d dVar = d.this;
                        dVar.u1(dVar.T0(this.val$resourceDatas, false, 4002));
                    } else if ((hx.a.p0() == 1 || hx.a.p0() == 2) && (listB = d.this.f114773b.b(4)) != null && listB.size() > 0) {
                        if (hx.a.d1() < listB.get(0).b().F()) {
                            d dVar2 = d.this;
                            dVar2.u1(dVar2.T0(this.val$resourceDatas, false, 4002));
                        }
                    }
                }
            }

            @Override // com.kugou.common.dialog8.OnPopDialogClickListener
            public void onPositiveClick() {
                d.this.f114780j.G0(-3);
                if (hx.a.b2()) {
                    if (TextUtils.isEmpty(((com.kugou.common.musicfees.framework.a) this.val$resourceDatas.get(0)).b().P())) {
                        return;
                    }
                    d.this.a0(this.val$resourceDatas);
                    d.this.N0(this.val$resourceDatas, false, 4003, ob0.m.f162627e);
                    return;
                }
                com.kugou.android.common.widget.wheel.a aVar = d.this.f114780j;
                if (aVar != null && aVar.isShowing()) {
                    d.this.f114780j.dismiss();
                }
                d.this.r1();
            }
        }

        RunnableC1637d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            List<com.kugou.common.musicfees.framework.a<?>> listE0 = d.this.e0();
            List<com.kugou.common.musicfees.framework.a<?>> listB = d.this.f114773b.b(8);
            List<com.kugou.common.musicfees.framework.a<?>> listB2 = d.this.f114773b.b(4);
            if (listB2 == null || listB2.size() == 0) {
                d.this.f114773b.f(listB, SongQuality.QUALITY_SUPER.getType());
            }
            com.kugou.android.common.widget.wheel.a aVar = d.this.f114780j;
            int iB0 = aVar != null ? aVar.b0() : -1;
            com.kugou.android.common.widget.wheel.a aVar2 = d.this.f114780j;
            if (aVar2 == null || !aVar2.isShowing()) {
                d.this.f114780j = new com.kugou.android.common.widget.wheel.a(d.this.f114774c);
                d.this.P1();
                d.this.f114780j.setDismissOnClickView(false);
                d.this.f114780j.setTitleVisible(false);
                d.this.f114780j.setCanceledOnTouchOutside(false);
                d.this.f114780j.setButtonMode(0);
                d.this.f114780j.setPositiveHint("购买");
                d.this.f114780j.setOnDialogClickListener(new a(listE0));
                d.this.Q1(listE0);
                d dVar = d.this;
                dVar.f114780j.setOnKeyListener(dVar.M);
                d.this.f114780j.show();
                d.this.N0(listE0, true, -1, ob0.m.f162627e);
                d.this.O1();
                d.this.f114782l = true;
                if (!hx.a.b2()) {
                    d dVar2 = d.this;
                    dVar2.C = dVar2.f114780j.d0();
                    return;
                }
                d dVar3 = d.this;
                if (dVar3.D) {
                    dVar3.D = false;
                    if (com.kugou.framework.musicfees.ui.g.h(d.this.C, dVar3.f114780j.d0())) {
                        if (iB0 == 0) {
                            d.this.f0(listE0, ob0.m.f162627e);
                            return;
                        }
                        if (iB0 != 1) {
                            if (iB0 != -3 || TextUtils.isEmpty(listE0.get(0).b().P())) {
                                return;
                            }
                            d.this.a0(listE0);
                            d.this.N0(listE0, false, 4003, ob0.m.f162627e);
                            return;
                        }
                        if (!hx.a.g2()) {
                            d dVar4 = d.this;
                            dVar4.u1(dVar4.T0(listE0, false, 4002));
                        } else if ((hx.a.p0() == 1 || hx.a.p0() == 2) && listB2 != null && listB2.size() > 0) {
                            if (hx.a.d1() < listB2.get(0).b().F()) {
                                d dVar5 = d.this;
                                dVar5.u1(dVar5.T0(listE0, false, 4002));
                            }
                        }
                    }
                }
            }
        }
    }

    class e implements DialogInterface.OnShowListener {
        e() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(dialogInterface, this, 219228015884314L).isSupported) {
                d dVar = d.this;
                dVar.S0(dVar.r());
            }
        }
    }

    class f implements Runnable {
        final /* synthetic */ boolean val$isShowMore;

        f(boolean z11) {
            this.val$isShowMore = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.j2(this.val$isShowMore);
        }
    }

    class g implements Runnable {
        final /* synthetic */ boolean val$isShowMore;

        g(boolean z11) {
            this.val$isShowMore = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.j2(this.val$isShowMore);
        }
    }

    class h implements Runnable {
        h() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.j2(true);
        }
    }

    class i implements Runnable {
        i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.u();
        }
    }

    class j implements DialogInterface.OnKeyListener {
        j() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(dialogInterface, Integer.valueOf(i11), keyEvent, this, 219249490720799L);
                if (swordProxyResultProxy3Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy3Arg.result).booleanValue();
                }
            }
            if (i11 != 4 || keyEvent.getAction() != 0) {
                return false;
            }
            d.this.u();
            d.this.f114773b.a();
            return false;
        }
    }

    class k implements Runnable {
        final /* synthetic */ String val$str;

        k(String str) {
            this.val$str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.kugou.common.toast.a.i(KGCommonApplication.getContext(), R.drawable.common_toast_succeed, this.val$str, 1).show();
        }
    }

    class l implements Runnable {
        final /* synthetic */ String val$message;
        final /* synthetic */ String val$type;

        class a implements OnPopDialogClickListener {
            a() {
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onNegativeClick() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219283850459679L).isSupported) {
                    if ("forbidden".equals(l.this.val$type)) {
                        d.this.q1();
                    }
                    d.this.f114787q.dismiss();
                    d.this.finish();
                }
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onOptionClick(com.kugou.common.dialog8.h hVar) {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(hVar, this, 219279555492382L).isSupported) {
                    if (!l.this.val$type.equals("open_mv_dialog")) {
                        if (l.this.val$type.equals("music")) {
                            if (hVar.d() != 0) {
                                d.this.a2();
                                d.this.f114787q.dismiss();
                                d.this.finish();
                                return;
                            } else {
                                d.this.Y1();
                                d.this.p1();
                                d.this.f114787q.dismiss();
                                d.this.finish();
                                return;
                            }
                        }
                        return;
                    }
                    int iD = hVar.d();
                    if (iD == 0) {
                        d.this.b2();
                        d.this.s1();
                        d.this.f114787q.dismiss();
                        d.this.finish();
                        return;
                    }
                    if (iD != 1) {
                        d.this.a2();
                        d.this.f114787q.dismiss();
                        d.this.finish();
                    } else {
                        d.this.Y1();
                        d.this.p1();
                        d.this.f114787q.dismiss();
                        d.this.finish();
                    }
                }
            }

            @Override // com.kugou.common.dialog8.OnPopDialogClickListener
            public void onPositiveClick() {
                if (l.this.val$type.equals("music") || "forbidden".equals(l.this.val$type) || l.this.val$type.equals("music_without_comment")) {
                    d.this.f114787q.dismiss();
                    d.this.finish();
                    return;
                }
                boolean z11 = ("open_mv_dialog".equals(l.this.val$type) || "download_music_dialog_now".equals(l.this.val$type)) ? false : true;
                if (!hx.a.b2() && z11) {
                    d.this.f114787q.dismiss();
                    d.this.r1();
                    return;
                }
                if (l.this.val$type.equals("buy")) {
                    d.this.C();
                    return;
                }
                if (l.this.val$type.equals("login")) {
                    d.this.r1();
                    return;
                }
                if (l.this.val$type.equals("OPEN_MUSIC")) {
                    d1.n(d.this.f114774c, 0, 0);
                    d dVar = d.this;
                    dVar.c1(dVar.f114771d, "OPEN_MUSIC");
                } else {
                    if (l.this.val$type.equals("vip")) {
                        d1.z(d.this.f114774c, 1, 2);
                        return;
                    }
                    if (l.this.val$type.equals("open_mv_dialog")) {
                        d.this.s1();
                        d.this.f114787q.dismiss();
                        d.this.finish();
                    } else if (l.this.val$type.equals("download_music_dialog_now")) {
                        d.this.n1();
                    }
                }
            }
        }

        class b implements DialogInterface.OnShowListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(dialogInterface, this, 219064807124508L).isSupported) {
                    l lVar = l.this;
                    d dVar = d.this;
                    dVar.R0(dVar.f114771d, lVar.val$type);
                }
            }
        }

        l(String str, String str2) {
            this.val$message = str;
            this.val$type = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.kugou.common.dialog8.popdialogs.c cVar = d.this.f114787q;
            if (cVar == null || !cVar.isShowing()) {
                d.this.f114787q = new com.kugou.common.dialog8.popdialogs.c(d.this.f114774c);
                d.this.f114787q.setNegativeHint("取消");
                d.this.f114787q.setCanceledOnTouchOutside(false);
                d.this.f114787q.setTitleVisible(false);
                d.this.f114787q.h0(this.val$message);
                d.this.f114787q.setDismissOnClickView(false);
                d.this.f114787q.setButtonMode(0);
                if (this.val$type.equals("vip")) {
                    d.this.f114787q.setButtonMode(2);
                    d.this.f114787q.setPositiveHint("开通VIP");
                } else if (this.val$type.equals("buy")) {
                    d.this.f114787q.setButtonMode(2);
                    d.this.f114787q.setPositiveHint("购买");
                } else if (this.val$type.equals("music")) {
                    d dVar = d.this;
                    if (dVar.f114771d instanceof com.kugou.framework.musicfees.t) {
                        dVar.f114787q.setButtonMode(3);
                        d.this.f114787q.addOptionRow("去看评论");
                        d.this.f114787q.addOptionRow("我知道了", true);
                    } else {
                        dVar.f114787q.setPositiveHint("知道了");
                        d.this.f114787q.setButtonMode(1);
                    }
                    d.this.Z1();
                } else if (this.val$type.equals("music_without_comment")) {
                    d.this.f114787q.setPositiveHint("知道了");
                    d.this.f114787q.setButtonMode(1);
                } else if (this.val$type.equals("login")) {
                    d.this.f114787q.setButtonMode(2);
                    d.this.f114787q.setPositiveHint("登录");
                } else if (this.val$type.equals("OPEN_MUSIC")) {
                    d.this.f114787q.setButtonMode(2);
                    d.this.f114787q.setPositiveHint("开通会员");
                } else if (this.val$type.equals("open_mv_dialog")) {
                    BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(d.this.f114774c, mb0.b.Tw));
                    d.this.f114787q.setButtonMode(3);
                    d.this.f114787q.addOptionRow("去看MV");
                    d.this.f114787q.addOptionRow("去看评论");
                    d.this.f114787q.addOptionRow("我知道了", true);
                    d.this.Z1();
                } else if (this.val$type.equals("download_music_dialog_now")) {
                    d.this.f114787q.setButtonMode(2);
                    d.this.f114787q.setNegativeHint("取消");
                    d.this.f114787q.setPositiveHint("现在下载");
                } else if (this.val$type.equals("forbidden")) {
                    if (com.kugou.android.app.o.b(1001)) {
                        EventBus.getDefault().post(new com.kugou.common.network.checkip.i(d.this.f114774c, 1001, null));
                        d.this.finish();
                        return;
                    } else {
                        d.this.f114787q.setButtonMode(2);
                        d.this.f114787q.setNegativeHint("定位有误？");
                        d.this.f114787q.setPositiveHint("我知道了");
                        ((Button) d.this.f114787q.findViewById(R.id.negativeBtn)).setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.HEADLINE_TEXT));
                    }
                }
                d.this.f114787q.setOnDialogClickListener(new a());
                d.this.f114787q.setOnShowListener(new b());
                if (a2.f106038e) {
                    a2.i("zhpu_listen_insert", "download show");
                }
                d.this.f114787q.show();
                d.this.O1();
                d dVar2 = d.this;
                dVar2.f114787q.setOnKeyListener(dVar2.M);
                if (!hx.a.b2()) {
                    d dVar3 = d.this;
                    dVar3.C = dVar3.f114787q.d0();
                    return;
                }
                d dVar4 = d.this;
                if (dVar4.D) {
                    dVar4.D = false;
                    if (com.kugou.framework.musicfees.ui.g.h(d.this.C, dVar4.f114787q.d0())) {
                        if (this.val$type.equals("vip")) {
                            d1.z(d.this.f114774c, 1, 2);
                        } else if (this.val$type.equals("OPEN_MUSIC")) {
                            d1.n(d.this.f114774c, 0, 0);
                            d dVar5 = d.this;
                            dVar5.c1(dVar5.f114771d, "OPEN_MUSIC");
                        }
                    }
                }
            }
        }
    }

    class m implements Runnable {
        final /* synthetic */ com.kugou.common.musicfees.mediastore.entity.e val$goods;
        final /* synthetic */ KGMusicWrapper val$kgMusicWrapper;
        final /* synthetic */ int val$type;

        class a implements FeeStrengthenInterceptDialog.FeeStrengthenInterceptDialogCall {
            final /* synthetic */ boolean val$canUseH5Buy;
            final /* synthetic */ pb0.b val$funnelEntity;
            final /* synthetic */ int val$tempType;

            a(int i11, pb0.b bVar, boolean z11) {
                this.val$tempType = i11;
                this.val$funnelEntity = bVar;
                this.val$canUseH5Buy = z11;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeStrengthenInterceptDialog.FeeStrengthenInterceptDialogCall
            public void a() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218300302934554L).isSupported) {
                    if (m.this.val$goods.W()) {
                        com.kugou.common.statistics.tool.m.g(new com.kugou.framework.statistics.easytrace.task.d(mb0.a.f160409q0).setSvar1(KuqunUtilsCommon.u(m.this.val$goods.v())));
                    }
                    d.this.m0();
                }
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeStrengthenInterceptDialog.FeeStrengthenInterceptDialogCall
            public int b() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218291712999960L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                if (m.this.val$goods.W()) {
                    com.kugou.common.statistics.tool.m.g(new com.kugou.framework.statistics.easytrace.task.d(mb0.a.f160416r0).setSvar1(KuqunUtilsCommon.u(m.this.val$goods.v())));
                }
                if (this.val$tempType == 7) {
                    if (m.this.val$goods.l() != null && !TextUtils.isEmpty(m.this.val$goods.l().b())) {
                        pb0.c cVarU0 = d.this.U0();
                        String strA = cVarU0 != null ? cVarU0.a() : "";
                        d1.X(d.this.getActivity(), m.this.val$goods.l().b(), "", m.this.val$goods.q(), this.val$funnelEntity.l(), strA, strA);
                    }
                    d.this.m0();
                    return 4000;
                }
                if (!hx.a.b2()) {
                    d.this.f114793w.B0(this.val$tempType);
                    d.this.r1();
                    d.this.m0();
                    return -2;
                }
                d dVar = d.this;
                String strG = this.val$funnelEntity.g();
                int iL = this.val$funnelEntity.l();
                m mVar = m.this;
                dVar.j1(strG, iL, d.this.H1(this.val$canUseH5Buy, mVar.val$goods, this.val$funnelEntity.l()), d.this.U0());
                d.this.m0();
                return 4000;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeStrengthenInterceptDialog.FeeStrengthenInterceptDialogCall
            public int c() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218296007967257L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                if (!SystemUtils.U(d.this.getActivity(), false)) {
                    d.this.m0();
                    return 4028;
                }
                d.this.X1();
                d.this.m0();
                return 4028;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeStrengthenInterceptDialog.FeeStrengthenInterceptDialogCall
            public int d() {
                KGMusicWrapper kGMusicWrapper;
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218287418032159L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                if (!SystemUtils.U(d.this.getActivity(), false)) {
                    d.this.m0();
                    return 4028;
                }
                MyCoupon.CouponInfo couponInfoN = com.kugou.framework.tasksys.e.p().n();
                KGMusicWrapper kGMusicWrapper2 = m.this.val$kgMusicWrapper;
                if (kGMusicWrapper2 == null || couponInfoN == null) {
                    com.kugou.fanxing.core.common.utils.j.c(KGCommonApplication.getContext(), R.string.info_play_failure_net_music_use_coupon, 0);
                } else {
                    kGMusicWrapper2.G2(couponInfoN.getCouponID());
                }
                m mVar = m.this;
                if (!(d.this.f114771d instanceof com.kugou.framework.musicfees.t) || (kGMusicWrapper = mVar.val$kgMusicWrapper) == null || kGMusicWrapper.k2()) {
                    PlaybackServiceUtil.b5(m.this.val$kgMusicWrapper);
                } else {
                    if (a2.f106038e) {
                        a2.D("zzm-log", "来自于listenFeeTask 并且不是30s kgMusicWrapper:" + m.this.val$kgMusicWrapper.F0());
                    }
                    d.this.f114771d.N(1000);
                }
                d.this.m0();
                return 4025;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeStrengthenInterceptDialog.FeeStrengthenInterceptDialogCall
            public int e() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218304597901851L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                if (!hx.a.b2()) {
                    d.this.f114793w.B0(5);
                    d.this.r1();
                    return -2;
                }
                m mVar = m.this;
                d dVar = d.this;
                dVar.g1(dVar.f114774c, mVar.val$goods, 0, this.val$funnelEntity.l(), a0.g().a(m.this.val$type));
                return 4002;
            }
        }

        m(int i11, com.kugou.common.musicfees.mediastore.entity.e eVar, KGMusicWrapper kGMusicWrapper) {
            this.val$type = i11;
            this.val$goods = eVar;
            this.val$kgMusicWrapper = kGMusicWrapper;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00e0  */
        /* JADX WARN: Code duplicated, block: B:48:0x0145  */
        /* JADX WARN: Code duplicated, block: B:71:0x01f7  */
        @Override // java.lang.Runnable
        public void run() {
            int i11;
            int i12;
            String strReplace = "版权方要求，会员专属歌曲不能免费试听，开通会员可提前%1$d天试听";
            FeeStrengthenInterceptDialog feeStrengthenInterceptDialog = d.this.f114793w;
            if (feeStrengthenInterceptDialog == null || !feeStrengthenInterceptDialog.isShowing()) {
                FeeStrengthenInterceptDialog feeStrengthenInterceptDialog2 = d.this.f114793w;
                if (feeStrengthenInterceptDialog2 != null && feeStrengthenInterceptDialog2.W() == this.val$type && hx.a.b2()) {
                    d dVar = d.this;
                    if (dVar.D) {
                        dVar.D = false;
                        int iX = dVar.f114793w.X();
                        d.this.f114793w.B0(1);
                        int iH0 = d.this.h0();
                        FeeStrengthenInterceptDialog feeStrengthenInterceptDialog3 = d.this.f114793w;
                        if (feeStrengthenInterceptDialog3 != null && feeStrengthenInterceptDialog3.V() != null) {
                            iH0 = d.this.f114793w.V().l();
                        }
                        int i13 = iH0;
                        if (iX == 5) {
                            d dVar2 = d.this;
                            dVar2.g1(dVar2.f114774c, this.val$goods, 0, i13, a0.g().a(this.val$type));
                            i12 = 4002;
                        } else {
                            d.this.k1(this.val$goods.q(), i13, d.this.U0());
                            i12 = 4000;
                        }
                        d.this.f114793w.U(i12);
                    }
                }
                d.this.O1();
                d.this.f114793w = new FeeStrengthenInterceptDialog(d.this.getActivity());
                d.this.f114793w.m0(this.val$type);
                d dVar3 = d.this;
                dVar3.f114793w.setOnKeyListener(dVar3.M);
                pb0.b bVar = new pb0.b();
                bVar.t(304301);
                if (this.val$goods.V()) {
                    FeeTask feeTask = d.this.f114771d;
                    if ((feeTask instanceof x) || ((feeTask instanceof com.kugou.framework.musicfees.t) && ((com.kugou.framework.musicfees.t) feeTask).y1())) {
                        bVar.w(2069);
                    } else {
                        bVar.w(d.this.h0());
                    }
                } else {
                    bVar.w(d.this.h0());
                }
                pb0.c cVarU0 = d.this.U0();
                if (cVarU0 != null) {
                    bVar.q(cVarU0);
                    bVar.p(cVarU0.a());
                }
                bVar.y(this.val$goods.q(), this.val$goods.x());
                d.this.f114793w.g0(bVar);
                if (!this.val$goods.W() && this.val$goods.V()) {
                    FeeTask feeTask2 = d.this.f114771d;
                    if ((feeTask2 instanceof com.kugou.framework.musicfees.t) && ((com.kugou.framework.musicfees.t) feeTask2).y1()) {
                        d.this.f114793w.j0(0);
                    } else {
                        d.this.f114793w.j0(1);
                        d.this.f114794x = true;
                    }
                } else {
                    d.this.f114793w.j0(0);
                }
                if (!this.val$goods.V() && this.val$goods.C() > 0) {
                    try {
                        String strD = com.kugou.common.config.n.H().d(KGConfigKeys.Aa);
                        if (TextUtils.isEmpty(strD)) {
                            strReplace = String.format("版权方要求，会员专属歌曲不能免费试听，开通会员可提前%1$d天试听", Integer.valueOf(this.val$goods.C()));
                        } else {
                            strReplace = strD.replace("{day}", this.val$goods.C() + "");
                        }
                    } catch (Exception unused) {
                        strReplace = String.format(strReplace, Integer.valueOf(this.val$goods.C()));
                    }
                    d.this.f114793w.i0(strReplace);
                }
                if (this.val$goods.l() != null) {
                    com.kugou.common.musicfees.mediastore.entity.b bVarL = this.val$goods.l();
                    String strE = bVarL.e();
                    if (!TextUtils.isEmpty(strE)) {
                        d.this.f114793w.i0(strE);
                    }
                    if (!TextUtils.isEmpty(bVarL.a())) {
                        d.this.f114793w.h0(bVarL.a());
                    }
                    if (TextUtils.isEmpty(bVarL.b())) {
                        i11 = 2;
                    } else {
                        i11 = 7;
                    }
                } else {
                    i11 = 2;
                }
                int i14 = this.val$type;
                boolean z11 = i14 == 7 || i14 == 3;
                boolean z12 = z11 && da0.l.a();
                d.this.f114793w.F0(false);
                if (da0.l.d() && z11 && !z12) {
                    d.this.f114793w.F0(true);
                }
                d.this.f114793w.f0(new a(i11, bVar, z12));
                d dVar4 = d.this;
                if (dVar4.f114794x) {
                    dVar4.m0();
                } else {
                    dVar4.f114793w.show();
                }
            }
        }
    }

    class n implements Runnable {
        final /* synthetic */ com.kugou.common.musicfees.mediastore.entity.e val$goods;
        final /* synthetic */ int val$type;

        class a implements DialogInterface.OnDismissListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (SwordSwitches.switches3 != null) {
                    boolean z11 = SwordProxy.proxy1Arg(dialogInterface, this, 219232310851611L).isSupported;
                }
            }
        }

        class b implements FeeInterceptDialog.FeeInterceptCall {
            final /* synthetic */ boolean val$canUseH5Buy;
            final /* synthetic */ pb0.b val$funnelEntity;
            final /* synthetic */ int val$tempType;

            b(int i11, pb0.b bVar, boolean z11) {
                this.val$tempType = i11;
                this.val$funnelEntity = bVar;
                this.val$canUseH5Buy = z11;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeInterceptDialog.FeeInterceptCall
            public void a() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218841468822040L).isSupported) {
                    d.this.m0();
                }
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeInterceptDialog.FeeInterceptCall
            public int b() {
                n nVar;
                int i11;
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218819993985051L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                int i12 = this.val$tempType;
                if (i12 == 1) {
                    d.this.m0();
                    return -2;
                }
                if (i12 == 7) {
                    if (n.this.val$goods.l() != null && !TextUtils.isEmpty(n.this.val$goods.l().b())) {
                        pb0.c cVarU0 = d.this.U0();
                        d1.X(d.this.getActivity(), n.this.val$goods.l().b(), "", n.this.val$goods.q(), this.val$funnelEntity.l(), "", cVarU0 != null ? cVarU0.a() : null);
                    }
                    return 4000;
                }
                if (!hx.a.b2()) {
                    d.this.f114792v.K0(this.val$tempType);
                    d.this.r1();
                    return -2;
                }
                int i13 = this.val$tempType;
                if (i13 == 3) {
                    d.this.t1(this.val$funnelEntity.g(), this.val$funnelEntity.l());
                    return 4000;
                }
                if (i13 == 5) {
                    d.this.f1(this.val$funnelEntity.l(), a0.g().a(n.this.val$type));
                    return 4002;
                }
                if (i13 == 4) {
                    d.this.g0(false, null, a0.g().a(n.this.val$type));
                    return 4000;
                }
                if (!RoamUtils.b() && ((i11 = (nVar = n.this).val$type) == 15 || i11 == 16)) {
                    RoamUtils.f(d.this.getActivity(), n.this.val$goods, this.val$funnelEntity.g(), this.val$funnelEntity.l());
                    return 4000;
                }
                d dVar = d.this;
                String strG = this.val$funnelEntity.g();
                int iL = this.val$funnelEntity.l();
                n nVar2 = n.this;
                dVar.j1(strG, iL, d.this.H1(this.val$canUseH5Buy, nVar2.val$goods, this.val$funnelEntity.l()), d.this.U0());
                return 4000;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeInterceptDialog.FeeInterceptCall
            public int c() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218824288952348L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                if (hx.a.b2()) {
                    d.this.f1(this.val$funnelEntity.l(), a0.g().a(n.this.val$type));
                    return 4002;
                }
                d.this.f114792v.K0(5);
                d.this.r1();
                return -2;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeInterceptDialog.FeeInterceptCall
            public int d() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218828583919645L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                d1.U(d.this.getActivity(), this.val$funnelEntity.g(), this.val$funnelEntity.l());
                return 4000;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeInterceptDialog.FeeInterceptCall
            public int e() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218837173854239L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                if (!hx.a.b2()) {
                    int i11 = this.val$tempType;
                    if (i11 == 4) {
                        d.this.f114792v.K0(2);
                    } else {
                        d.this.f114792v.K0(i11);
                    }
                    d.this.r1();
                    return -2;
                }
                int i12 = this.val$tempType;
                if (i12 == 3) {
                    n nVar = n.this;
                    d.this.t1(pb0.b.h(nVar.val$goods.q(), n.this.val$goods.x()), this.val$funnelEntity.l());
                    return 4004;
                }
                if (i12 == 5) {
                    d.this.f1(this.val$funnelEntity.l(), a0.g().a(n.this.val$type));
                    return 4004;
                }
                n nVar2 = n.this;
                d.this.k1(nVar2.val$goods.q(), this.val$funnelEntity.l(), d.this.U0());
                return 4004;
            }

            @Override // com.kugou.framework.musicfees.ui.dialog.FeeInterceptDialog.FeeInterceptCall
            public int f() {
                if (SwordSwitches.switches3 != null) {
                    SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218832878886942L);
                    if (swordProxyResultProxy0Arg.isSupported) {
                        return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                    }
                }
                n nVar = n.this;
                d.this.q0(nVar.val$goods);
                return AdErrorConvertor.ErrorCode.AD_DATA_NOT_READY;
            }
        }

        n(int i11, com.kugou.common.musicfees.mediastore.entity.e eVar) {
            this.val$type = i11;
            this.val$goods = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:48:0x012b  */
        /* JADX WARN: Code duplicated, block: B:66:0x01b6  */
        @Override // java.lang.Runnable
        public void run() {
            boolean z11;
            String str;
            char c11;
            String strReplace;
            boolean z12;
            boolean z13;
            int i11;
            int i12;
            int i13;
            int i14;
            int i15 = 1;
            String strReplace2 = "版权方要求，会员专属歌曲不能免费试听，开通会员可提前%1$d天试听";
            FeeInterceptDialog feeInterceptDialog = d.this.f114792v;
            if (feeInterceptDialog == null || !feeInterceptDialog.isShowing()) {
                FeeInterceptDialog feeInterceptDialog2 = d.this.f114792v;
                if (feeInterceptDialog2 != null && feeInterceptDialog2.U() == this.val$type && hx.a.b2()) {
                    d dVar = d.this;
                    if (dVar.D) {
                        dVar.D = false;
                        int iV = dVar.f114792v.V();
                        d.this.f114792v.K0(1);
                        int iH0 = d.this.h0();
                        FeeInterceptDialog feeInterceptDialog3 = d.this.f114792v;
                        if (feeInterceptDialog3 != null && feeInterceptDialog3.T() != null) {
                            iH0 = d.this.f114792v.T().l();
                        }
                        if (iV == 3) {
                            d.this.t1(pb0.b.h(this.val$goods.q(), this.val$goods.x()), iH0);
                        } else {
                            if (iV == 5) {
                                d.this.f1(iH0, a0.g().a(this.val$type));
                                i14 = 4002;
                            } else if (iV == 4) {
                                d.this.g0(false, null, a0.g().a(this.val$type));
                                i14 = -2;
                            } else if (RoamUtils.b() || !((i13 = this.val$type) == 15 || i13 == 16)) {
                                d.this.k1(this.val$goods.q(), iH0, d.this.U0());
                            } else {
                                AbsFrameworkActivity activity = d.this.getActivity();
                                com.kugou.common.musicfees.mediastore.entity.e eVar = this.val$goods;
                                RoamUtils.f(activity, eVar, eVar.q(), iH0);
                            }
                            d.this.f114792v.S(i14);
                        }
                        i14 = 4000;
                        d.this.f114792v.S(i14);
                    }
                }
                d.this.O1();
                d.this.f114792v = new FeeInterceptDialog(d.this.getActivity(), this.val$goods.C() > 0 ? 5 : 1);
                d.this.f114792v.G0(this.val$type);
                d dVar2 = d.this;
                dVar2.f114792v.setOnKeyListener(dVar2.M);
                pb0.b bVar = new pb0.b();
                if (this.val$goods.V()) {
                    FeeTask feeTask = d.this.f114771d;
                    if ((feeTask instanceof x) || ((feeTask instanceof com.kugou.framework.musicfees.t) && ((com.kugou.framework.musicfees.t) feeTask).y1())) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                } else {
                    z11 = false;
                }
                if (z11) {
                    bVar.t(3043);
                    bVar.w(2069);
                } else {
                    bVar.t(3004);
                    bVar.w(d.this.h0());
                }
                pb0.c cVarU0 = d.this.U0();
                if (cVarU0 != null) {
                    bVar.q(cVarU0);
                    bVar.p(cVarU0.a());
                }
                bVar.y(this.val$goods.q(), this.val$goods.x());
                d.this.f114792v.h0(bVar);
                String strE1 = d.this.e1(this.val$type, this.val$goods, true);
                if (TextUtils.isEmpty(d.this.L1(strE1))) {
                    if ((!MusicPkgFeeUtilsV3.n(this.val$goods.y()) && this.val$goods.C() <= 0) || this.val$type == 10) {
                        FeeTask feeTask2 = d.this.f114771d;
                        if (feeTask2 == null || !(feeTask2 instanceof a1)) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("版权方要求，试听该歌曲需");
                            sb2.append(hx.a.b2() ? "" : "登录后");
                            sb2.append(strE1);
                            strReplace2 = sb2.toString();
                        } else {
                            String strG0 = ((a1) feeTask2).g0();
                            if (this.val$type == 10) {
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("版权方要求，试听 ");
                                sb3.append(strG0);
                                sb3.append("需");
                                sb3.append(hx.a.b2() ? "" : "登录后");
                                sb3.append(strE1);
                                strReplace = sb3.toString();
                            } else {
                                String strD = com.kugou.common.config.n.H().d(new ConfigKey("listen.templateparam.playpage_change_charge_song"));
                                strReplace = TextUtils.isEmpty(strD) ? String.format("版权方要求，%s不能免费试听，开通会员后畅享", strG0) : strD.replace("{quality}", strG0);
                            }
                            c11 = 2;
                            String str2 = strReplace;
                            str = strG0;
                            strReplace2 = str2;
                        }
                    } else if (this.val$goods.V()) {
                        strReplace2 = "版权方要求，会员专属歌曲不能免费试听，可付费后畅享完整版";
                    } else if (this.val$goods.C() > 0) {
                        try {
                            String strD2 = com.kugou.common.config.n.H().d(new ConfigKey("listen.templateparam.play_charge_song_early"));
                            if (TextUtils.isEmpty(strD2)) {
                                strReplace2 = String.format("版权方要求，会员专属歌曲不能免费试听，开通会员可提前%1$d天试听", Integer.valueOf(this.val$goods.C()));
                            } else {
                                strReplace2 = strD2.replace("{day}", this.val$goods.C() + "");
                            }
                        } catch (Exception unused) {
                            strReplace2 = String.format(strReplace2, Integer.valueOf(this.val$goods.C()));
                        }
                    } else if (this.val$goods.V()) {
                        strReplace2 = "版权方要求，会员专属歌曲不能免费试听，可付费后畅享完整版";
                    } else {
                        strReplace2 = "版权方要求，会员专属歌曲不能免费试听，可付费后畅享";
                    }
                    str = "";
                    c11 = 0;
                } else {
                    strReplace2 = d.this.L1(strE1);
                    str = "";
                    c11 = 1;
                }
                int i16 = this.val$type;
                boolean z14 = i16 == 7 || i16 == 3;
                boolean z15 = z14 && da0.l.a();
                String string = da0.g.l() ? d.this.getActivity().getString(R.string.kg_music_pkg_download_coin_buy_text_v2) : d.this.getActivity().getString(R.string.kg_music_pkg_download_coin_buy_text_v1);
                d.this.f114792v.f0(0);
                if (da0.l.d() && z14 && !z15) {
                    d.this.f114792v.f0(2);
                    d.this.f114792v.C0(string);
                }
                if (this.val$type == 10) {
                    int iP0 = hx.a.p0();
                    if (iP0 <= 0 || hx.a.d1() != 0) {
                        d.this.f114792v.j0("继续试听");
                        i11 = 4;
                    } else {
                        if (iP0 == 1 || iP0 == 2) {
                            if (f0.d(this.val$goods)) {
                                d.this.f114792v.j0("升级音乐包");
                                if (da0.l.d()) {
                                    d.this.f114792v.f0(2);
                                    d.this.f114792v.C0(string);
                                }
                            } else {
                                d.this.f114792v.j0("升级音乐包");
                            }
                            if (c11 == 1) {
                                strReplace2 = "版权方要求，该歌曲不能下载，升级音乐包后可在线试听";
                            } else if (c11 == 2) {
                                strReplace2 = "版权方要求，试听" + str + "需升级音乐包";
                            } else {
                                strReplace2 = "音乐包份额已用完，升级为豪华音乐包即可试听VIP歌曲";
                            }
                            i11 = 3;
                        } else if (f0.d(this.val$goods)) {
                            d.this.f114792v.j0(string);
                            if (c11 == 1) {
                                strReplace2 = String.format("版权方要求，该歌曲不能下载，%1$s后可在线试听", string);
                            } else if (c11 == 2) {
                                strReplace2 = String.format("版权方要求，试听" + str + "需%1$s", string);
                            } else {
                                strReplace2 = String.format("音乐包份额不足，%1$s后即可试听VIP歌曲", string);
                            }
                            i11 = 5;
                        } else {
                            d.this.f114792v.j0("知道了");
                            strReplace2 = "音乐包额度已用完，无法试听歌曲";
                            i11 = 1;
                        }
                        z15 = false;
                    }
                    z13 = z15;
                    z12 = false;
                } else {
                    FeeTask feeTask3 = d.this.f114771d;
                    z12 = (feeTask3 instanceof com.kugou.framework.musicfees.t) || (feeTask3 instanceof x) || (feeTask3 instanceof a1);
                    if (hx.a.A1() || RoamUtils.b() || !((i12 = this.val$type) == 15 || i12 == 16)) {
                        d.this.f114792v.j0(d1.F());
                    } else {
                        strReplace2 = d.this.getActivity().getString(R.string.fees_dialog_message_copyright_listen_forbidden3);
                        d dVar3 = d.this;
                        dVar3.f114792v.j0(dVar3.getActivity().getString(R.string.fees_dialog_message_copyright_listen_forbidden3_btn));
                    }
                    z13 = z15;
                    i11 = 2;
                }
                if (z11) {
                    d.this.f114792v.f0(1);
                    com.kugou.common.musicfees.mediastore.entity.e eVar2 = this.val$goods;
                    d.this.f114792v.J0(KGCommonApplication.getContext().getString(nl.n.fee_listen_audition_format_text, Integer.valueOf(eVar2 != null ? HashOffset.f(eVar2.r()) : 30)));
                    d.this.f114792v.setOnDismissListener(new a());
                }
                d dVar4 = d.this;
                FeeTask feeTask4 = dVar4.f114771d;
                if (feeTask4 != null && (feeTask4 instanceof a1)) {
                    dVar4.f114792v = null;
                    dVar4.J(((a1) feeTask4).f0(), 0, 0, "");
                    return;
                }
                dVar4.f114792v.i0(false);
                if (!z12 || this.val$goods.l() == null) {
                    d.this.f114792v.m0(strReplace2);
                } else {
                    com.kugou.common.musicfees.mediastore.entity.b bVarL = this.val$goods.l();
                    String strE = bVarL.e();
                    String strC = bVarL.c();
                    if (!TextUtils.isEmpty(strE) && !TextUtils.isEmpty(strC)) {
                        d.this.f114792v.m0(strE);
                        d.this.f114792v.F0(strC);
                        i15 = 4;
                    } else if (!TextUtils.isEmpty(strE)) {
                        d.this.f114792v.m0(strE);
                        i15 = 2;
                    } else if (TextUtils.isEmpty(strC)) {
                        d.this.f114792v.m0(strReplace2);
                    } else {
                        d.this.f114792v.F0(strC);
                        i15 = 3;
                    }
                    if (!TextUtils.isEmpty(bVarL.a())) {
                        d.this.f114792v.j0(bVarL.a());
                    }
                    i11 = !TextUtils.isEmpty(bVarL.b()) ? 7 : i11;
                }
                d.this.f114792v.B0(i15);
                d.this.f114792v.g0(new b(i11, bVar, z13));
                d.this.f114792v.show();
            }
        }
    }

    class o implements Runnable {
        final /* synthetic */ com.kugou.common.musicfees.mediastore.entity.e val$goods;
        final /* synthetic */ int val$type;

        class a implements OnPopDialogClickListener {
            a() {
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onNegativeClick() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219210836014622L).isSupported) {
                    o oVar = o.this;
                    if (oVar.val$type == 12) {
                        d.this.q1();
                    }
                    d.this.f114784n.dismiss();
                    d dVar = d.this;
                    dVar.c2(dVar.f114771d.f());
                    d.this.finish();
                }
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onOptionClick(com.kugou.common.dialog8.h hVar) {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(hVar, this, 219206541047325L).isSupported) {
                    int iD = hVar.d();
                    if (iD == 0) {
                        d.this.f114784n.G0(0);
                        if (hx.a.b2()) {
                            o oVar = o.this;
                            d.this.T1(oVar.val$goods, oVar.val$type, 0, ob0.m.f162627e);
                            return;
                        } else {
                            d.this.f114784n.dismiss();
                            d.this.r1();
                            return;
                        }
                    }
                    if (iD == 1) {
                        d.this.f114784n.G0(1);
                        if (hx.a.b2()) {
                            o oVar2 = o.this;
                            d.this.V1(oVar2.val$goods, oVar2.val$type);
                        } else {
                            d.this.f114784n.dismiss();
                            d.this.r1();
                        }
                    }
                }
            }

            @Override // com.kugou.common.dialog8.OnPopDialogClickListener
            public void onPositiveClick() {
                o oVar = o.this;
                if (oVar.val$type == 12) {
                    d.this.f114784n.dismiss();
                    d dVar = d.this;
                    dVar.c2(dVar.f114771d.f());
                    d.this.finish();
                    return;
                }
                d.this.f114784n.G0(-3);
                if (hx.a.b2()) {
                    o oVar2 = o.this;
                    d.this.U1(oVar2.val$goods, oVar2.val$type, 3, ob0.m.f162627e);
                } else {
                    d.this.f114784n.dismiss();
                    d.this.r1();
                }
            }
        }

        class b implements DialogInterface.OnShowListener {
            b() {
            }

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(dialogInterface, this, 218867238625822L).isSupported) {
                    d dVar = d.this;
                    dVar.R0(dVar.f114771d, "OPEN_MUSIC");
                }
            }
        }

        o(com.kugou.common.musicfees.mediastore.entity.e eVar, int i11) {
            this.val$goods = eVar;
            this.val$type = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            String string;
            com.kugou.common.dialog8.popdialogs.c cVar = d.this.f114784n;
            if (cVar == null || !cVar.isShowing()) {
                com.kugou.common.dialog8.popdialogs.c cVar2 = d.this.f114784n;
                int iB0 = cVar2 != null ? cVar2.b0() : -1;
                d.this.f114784n = new com.kugou.common.dialog8.popdialogs.c(d.this.f114774c);
                int iF = a0.g().f(this.val$goods, true);
                String strD1 = d.this.d1(iF, this.val$goods);
                if (TextUtils.isEmpty(d.this.L1(strD1))) {
                    FeeTask feeTask = d.this.f114771d;
                    String str = "登录后";
                    if (feeTask instanceof a1) {
                        String strG0 = ((a1) feeTask).g0();
                        if (hx.a.b2() || (!strG0.equals("高品音质") && !strG0.equals("无损音质"))) {
                            str = "";
                        }
                        string = "应版权方要求，试听 " + strG0 + " “" + this.val$goods.A() + "”需" + str + d.this.d1(iF, this.val$goods);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("应版权方要求，试听“");
                        sb2.append(this.val$goods.A());
                        sb2.append("”需");
                        sb2.append(hx.a.b2() ? "" : "登录后");
                        sb2.append(strD1);
                        string = sb2.toString();
                    }
                } else {
                    string = d.this.L1(strD1);
                }
                d.this.f114784n.h0(string);
                d.this.f114784n.setNegativeHint("取消");
                d.this.f114784n.setCanceledOnTouchOutside(false);
                d.this.f114784n.setTitleVisible(false);
                d.this.f114784n.setButtonMode(0);
                d.this.f114784n.setOnDialogClickListener(new a());
                switch (this.val$type) {
                    case 1:
                        d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                        break;
                    case 2:
                        d.this.f114784n.addOptionRow("包月购买(8元/300首)");
                        break;
                    case 3:
                        int iP0 = hx.a.p0();
                        if (iP0 <= 0 || hx.a.d1() != 0) {
                            d.this.f114784n.addOptionRow("包月购买(8元/300首)");
                            d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                        } else if (iP0 == 1 || iP0 == 2) {
                            d.this.f114784n.addOptionRow("升级音乐包");
                            d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                        } else {
                            d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                        }
                        break;
                    case 4:
                        d.this.f114784n.setButtonMode(2);
                        d.this.f114784n.setPositiveHint("开通会员");
                        break;
                    case 5:
                        d.this.f114784n.setButtonMode(2);
                        d.this.f114784n.setPositiveHint("开通会员");
                        break;
                    case 6:
                        d.this.f114784n.setButtonMode(2);
                        d.this.f114784n.setPositiveHint("开通VIP");
                        break;
                    case 7:
                        d.this.f114784n.addOptionRow("开通会员");
                        d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                        break;
                    case 8:
                        d.this.f114784n.addOptionRow("开通VIP");
                        d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                        break;
                    case 10:
                        int iP1 = hx.a.p0();
                        if (iP1 <= 0 || hx.a.d1() != 0) {
                            d.this.f114784n.setButtonMode(2);
                            d.this.f114784n.setPositiveHint("继续试听");
                        } else if (iP1 == 1 || iP1 == 2) {
                            if (!f0.d(this.val$goods)) {
                                d.this.f114784n.setButtonMode(2);
                                d.this.f114784n.setPositiveHint("升级音乐包");
                            } else {
                                d.this.f114784n.addOptionRow("升级音乐包");
                                d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                            }
                        } else if (!f0.d(this.val$goods)) {
                            d.this.f114784n.h0("音乐包额度已用完，无法试听歌曲");
                            d.this.f114784n.setNegativeHint("知道了");
                        } else {
                            d.this.f114784n.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                        }
                        break;
                    case 11:
                        d.this.C();
                        break;
                    case 12:
                        c1.a aVarB = c1.b();
                        if (aVarB.f113777b) {
                            d.this.f114784n.setNegativeHint("我知道了");
                            d.this.f114784n.h0(aVarB.f113776a);
                        } else if (com.kugou.android.app.o.b(1001)) {
                            EventBus.getDefault().post(new com.kugou.common.network.checkip.i(d.this.f114774c, 1001, null));
                            d.this.finish();
                            return;
                        } else {
                            d.this.f114784n.setButtonMode(2);
                            d.this.f114784n.setNegativeHint("定位有误？");
                            d.this.f114784n.setPositiveHint("我知道了");
                            d.this.f114784n.h0(aVarB.f113776a);
                            ((Button) d.this.f114784n.findViewById(R.id.negativeBtn)).setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.HEADLINE_TEXT));
                        }
                        break;
                }
                if (this.val$type != 6) {
                    d.this.f114784n.setOnShowListener(new b());
                }
                d.this.f114784n.setDismissOnClickView(false);
                d.this.f114784n.show();
                d.this.P0(this.val$goods, true, -1, ob0.m.f162627e);
                d.this.O1();
                d dVar = d.this;
                dVar.f114784n.setOnKeyListener(dVar.M);
                com.kugou.framework.statistics.apm.d.d(1);
                if (hx.a.g2()) {
                    com.kugou.framework.statistics.apm.d.c(com.kugou.framework.statistics.apm.b.d());
                    com.kugou.framework.statistics.apm.d.f(false);
                    com.kugou.framework.statistics.apm.d.a();
                } else {
                    com.kugou.framework.statistics.apm.d.f(true);
                    com.kugou.framework.statistics.apm.d.a();
                }
                if (!hx.a.b2()) {
                    d dVar2 = d.this;
                    dVar2.C = dVar2.f114784n.d0();
                    return;
                }
                d dVar3 = d.this;
                if (dVar3.D) {
                    dVar3.D = false;
                    if (com.kugou.framework.musicfees.ui.g.h(d.this.C, dVar3.f114784n.d0())) {
                        if (iB0 == 0) {
                            d.this.T1(this.val$goods, this.val$type, 0, ob0.m.f162627e);
                        } else if (iB0 == 1) {
                            d.this.V1(this.val$goods, this.val$type);
                        } else if (iB0 == -3) {
                            d.this.U1(this.val$goods, this.val$type, 0, ob0.m.f162627e);
                        }
                    }
                }
            }
        }
    }

    class p implements Runnable {

        class a implements DialogInterface.OnDismissListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(dialogInterface, this, 219270965557788L).isSupported) {
                    d.this.m0();
                }
            }
        }

        class b implements DownChangDialog.OnDownChangDialogClickListener {
            b() {
            }

            @Override // com.kugou.framework.musicfees.vip_chang.DownChangDialog.OnDownChangDialogClickListener
            public void a() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219030447385628L).isSupported) {
                    d.this.Z();
                }
            }
        }

        p() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f114795y = new DownChangDialog(d.this.f114774c);
            d.this.f114795y.setOnDismissListener(new a());
            d.this.f114795y.W(new b());
            d.this.f114795y.setCanceledOnTouchOutside(false);
            d.this.f114795y.setTitleVisible(false);
            d.this.f114795y.setDismissOnClickView(false);
            d.this.O1();
            d.this.f114795y.show();
            d dVar = d.this;
            dVar.f114795y.setOnKeyListener(dVar.M);
        }
    }

    class q implements AudiobookbuyDialog.OnDialogClickListener {
        q() {
        }

        @Override // com.kugou.android.audiobook.detail.widget.AudiobookbuyDialog.OnDialogClickListener
        public void a() {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219266670590491L).isSupported) {
                r4.y(d.this.getActivity(), "该音频暂不支持购买");
            }
        }

        @Override // com.kugou.android.audiobook.detail.widget.AudiobookbuyDialog.OnDialogClickListener
        public void onCancel() {
            if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219262375623194L).isSupported) {
                d.this.finish();
            }
        }
    }

    class r implements DialogInterface.OnDismissListener {
        r() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if ((SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(dialogInterface, this, 219069102091805L).isSupported) && !d.this.f114790t.I()) {
                d.this.finish();
            }
        }
    }

    class s implements Runnable {
        final /* synthetic */ com.kugou.common.musicfees.mediastore.entity.e val$goods;
        final /* synthetic */ int val$type;

        class a implements OnPopDialogClickListener {
            a() {
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onNegativeClick() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219258080655897L).isSupported) {
                    s sVar = s.this;
                    if (sVar.val$type == 12) {
                        d.this.q1();
                    }
                    d.this.f114789s.dismiss();
                    d.this.finish();
                }
            }

            @Override // com.kugou.common.dialog8.OnDialogClickListener
            public void onOptionClick(com.kugou.common.dialog8.h hVar) {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(hVar, this, 219253785688600L).isSupported) {
                    int iD = hVar.d();
                    if (iD == 0) {
                        s sVar = s.this;
                        int i11 = sVar.val$type;
                        if (i11 == 1) {
                            d.this.f114789s.G0(5);
                            if (hx.a.b2()) {
                                d.this.c0(null, false);
                            } else {
                                d.this.f114789s.dismiss();
                                d.this.r1();
                            }
                        } else if (i11 == 8) {
                            d.this.f114789s.G0(4);
                            if (hx.a.b2()) {
                                d.this.m1(null, -1);
                            } else {
                                d.this.f114789s.dismiss();
                                d.this.r1();
                            }
                        }
                    }
                    if (iD == 1) {
                        s sVar2 = s.this;
                        int i12 = sVar2.val$type;
                        if (i12 == 3 || i12 == 10 || i12 == 7 || i12 == 8) {
                            d.this.f114789s.G0(5);
                            if (hx.a.b2()) {
                                d.this.c0(null, a0.g().a(s.this.val$type));
                            } else {
                                d.this.f114789s.dismiss();
                                d.this.r1();
                            }
                        }
                    }
                }
            }

            @Override // com.kugou.common.dialog8.OnPopDialogClickListener
            public void onPositiveClick() {
                s sVar = s.this;
                int i11 = sVar.val$type;
                if (12 == i11) {
                    d.this.f114789s.dismiss();
                    d.this.finish();
                    return;
                }
                if (i11 == 6) {
                    d.this.f114789s.G0(4);
                }
                if (!hx.a.b2()) {
                    d.this.f114789s.dismiss();
                    d.this.r1();
                } else {
                    s sVar2 = s.this;
                    if (sVar2.val$type != 6) {
                        return;
                    }
                    d.this.m1(null, -1);
                }
            }
        }

        s(com.kugou.common.musicfees.mediastore.entity.e eVar, int i11) {
            this.val$goods = eVar;
            this.val$type = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.kugou.common.dialog8.popdialogs.c cVar = d.this.f114789s;
            if (cVar == null || !cVar.isShowing()) {
                com.kugou.common.dialog8.popdialogs.c cVar2 = d.this.f114789s;
                int iB0 = cVar2 != null ? cVar2.b0() : -1;
                d.this.f114789s = new com.kugou.common.dialog8.popdialogs.c(d.this.f114774c);
                d.this.f114789s.h0("设置“" + this.val$goods.A() + "”为铃声，需" + d.this.d1(a0.g().f(this.val$goods, true), this.val$goods));
                d.this.f114789s.setNegativeHint("取消");
                d.this.f114789s.setCanceledOnTouchOutside(false);
                d.this.f114789s.setTitleVisible(false);
                d.this.f114789s.setButtonMode(0);
                d.this.f114789s.setOnDialogClickListener(new a());
                int i11 = this.val$type;
                if (i11 == 1) {
                    d.this.f114789s.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                } else if (i11 == 6) {
                    d.this.f114789s.setButtonMode(2);
                    d.this.f114789s.setPositiveHint("开通VIP");
                } else if (i11 == 8) {
                    d.this.f114789s.addOptionRow("开通VIP");
                    d.this.f114789s.addOptionRow("单首购买(" + f0.y(this.val$goods.G() / 100.0f) + "元/首)");
                } else if (i11 == 11) {
                    d.this.C();
                } else if (i11 == 12) {
                    c1.a aVarB = c1.b();
                    if (aVarB.f113777b) {
                        d.this.f114789s.setPositiveHint("我知道了");
                        d.this.f114789s.h0(aVarB.f113776a);
                    } else if (com.kugou.android.app.o.b(1001)) {
                        EventBus.getDefault().post(new com.kugou.common.network.checkip.i(d.this.f114774c, 1001, null));
                        d.this.finish();
                        return;
                    } else {
                        d.this.f114789s.setButtonMode(2);
                        d.this.f114789s.setNegativeHint("定位有误？");
                        d.this.f114789s.setPositiveHint("我知道了");
                        d.this.f114789s.h0(aVarB.f113776a);
                        ((Button) d.this.f114789s.findViewById(R.id.negativeBtn)).setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.HEADLINE_TEXT));
                    }
                }
                d.this.f114789s.setDismissOnClickView(false);
                d.this.f114789s.show();
                d.this.O1();
                d dVar = d.this;
                dVar.f114789s.setOnKeyListener(dVar.M);
                if (!hx.a.b2()) {
                    d dVar2 = d.this;
                    dVar2.C = dVar2.f114789s.d0();
                    return;
                }
                d dVar3 = d.this;
                if (dVar3.D) {
                    dVar3.D = false;
                    if (com.kugou.framework.musicfees.ui.g.h(d.this.C, dVar3.f114789s.d0())) {
                        if (iB0 == 4) {
                            d.this.m1(null, -1);
                        } else if (iB0 == 5) {
                            d.this.c0(null, a0.g().a(this.val$type));
                        }
                    }
                }
            }
        }
    }

    class t implements Runnable {
        final /* synthetic */ o90.e val$data;

        class a implements OnFeeDialogClickListener {
            a() {
            }

            @Override // com.kugou.framework.musicfees.ui.OnFeeDialogClickListener
            public void a() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218420562020382L).isSupported) {
                    d.this.Z();
                }
            }
        }

        t(o90.e eVar) {
            this.val$data = eVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.kugou.framework.musicfees.musicpkgV2.c cVar = d.this.f114783m;
            if (cVar == null || !cVar.isShowing()) {
                d dVar = d.this;
                d dVar2 = d.this;
                dVar.f114783m = new com.kugou.framework.musicfees.musicpkgV2.c(dVar2.f114774c, dVar2);
                if (!TextUtils.isEmpty(this.val$data.f162555a)) {
                    d.this.f114783m.j0(this.val$data.f162555a);
                }
                d dVar3 = d.this;
                dVar3.f114783m.T(dVar3.b0());
                d.this.f114783m.K0(this.val$data.f162556b);
                d.this.f114783m.m0(new a());
                d dVar4 = d.this;
                dVar4.f114783m.setOnKeyListener(dVar4.M);
                d.this.f114783m.show();
            }
        }
    }

    class u implements Runnable {
        final /* synthetic */ String val$msgString;

        u(String str) {
            this.val$msgString = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f114780j.h0(this.val$msgString);
            d.this.f114780j.L0("重试");
            if (d.this.f114780j.isShowing()) {
                return;
            }
            d.this.f114780j.show();
        }
    }

    class v implements Runnable {

        class a implements DialogInterface.OnShowListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnShowListener
            public void onShow(DialogInterface dialogInterface) {
                if (SwordSwitches.switches3 != null) {
                    boolean z11 = SwordProxy.proxy1Arg(dialogInterface, this, 219275260525085L).isSupported;
                }
            }
        }

        class b implements MulityMusicPkgDownDialog.OnDownloadAllFreeListener {
            b() {
            }

            @Override // com.kugou.framework.musicfees.ui.MulityMusicPkgDownDialog.OnDownloadAllFreeListener
            public void a() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219215130981919L).isSupported) {
                    d.this.f114771d.p().f(false);
                    d.this.f114779i.dismiss();
                    d.this.o2(1, null);
                }
            }
        }

        class c implements OnFeeDialogClickListener {
            c() {
            }

            @Override // com.kugou.framework.musicfees.ui.OnFeeDialogClickListener
            public void a() {
                if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 219073397059102L).isSupported) {
                    d.this.Z();
                }
            }
        }

        v() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.kugou.common.musicfees.mediastore.entity.e eVarB;
            String strM;
            MulityMusicPkgDownDialog mulityMusicPkgDownDialog = d.this.f114779i;
            if (mulityMusicPkgDownDialog != null && mulityMusicPkgDownDialog.isShowing()) {
                if (hx.a.b2()) {
                    d dVar = d.this;
                    if (dVar.D) {
                        dVar.D = false;
                        int iR = dVar.f114779i.R();
                        d.this.f114779i.f0(1);
                        if (!d.this.f114779i.isShowing()) {
                            d.this.f114779i.show();
                        }
                        if (iR == 2) {
                            MulityMusicPkgDownDialog mulityMusicPkgDownDialog2 = d.this.f114779i;
                            mulityMusicPkgDownDialog2.U(mulityMusicPkgDownDialog2.f114578x);
                            return;
                        } else {
                            if (iR == 6) {
                                d.this.f114779i.W();
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            List<com.kugou.common.musicfees.framework.a<?>> listB0 = d.this.b0();
            if (listB0 != null && listB0.size() > 0) {
                Iterator<com.kugou.common.musicfees.framework.a<?>> it = listB0.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        eVarB = null;
                        strM = null;
                        break;
                    }
                    com.kugou.common.musicfees.framework.a<?> next = it.next();
                    if (next != null && next.b() != null && a0.g().a(a0.g().e(next.b()))) {
                        eVarB = next.b();
                        strM = next.b().M();
                        if (!a2.f106038e) {
                            break;
                        }
                        a2.D("zzm-log", "feeResourceDatas singer:" + strM);
                        break;
                    }
                }
            } else {
                eVarB = null;
                strM = null;
                break;
            }
            if (!TextUtils.isEmpty(strM)) {
                d.this.f114773b.q(strM);
            }
            d dVar2 = d.this;
            d dVar3 = d.this;
            dVar2.f114779i = new MulityMusicPkgDownDialog(dVar3.f114774c, dVar3);
            d dVar4 = d.this;
            dVar4.f114779i.c0(dVar4.f114771d.h());
            d.this.f114779i.a0(eVarB);
            d dVar5 = d.this;
            dVar5.f114779i.b0(dVar5.b0());
            d dVar6 = d.this;
            dVar6.f114779i.g0((com.kugou.framework.musicfees.f) dVar6.f114771d);
            d.this.f114779i.i0();
            d.this.f114779i.setCanceledOnTouchOutside(false);
            d.this.f114779i.setOnShowListener(new a());
            d dVar7 = d.this;
            dVar7.f114779i.setOnKeyListener(dVar7.M);
            d.this.f114779i.d0(new b());
            d.this.f114779i.e0(new c());
            d dVar8 = d.this;
            dVar8.C = null;
            if (dVar8.f114779i.O() > 0) {
                d.this.f114779i.show();
            } else if (hx.a.d1() > 0) {
                r4.j(KGCommonApplication.getContext(), "下载数量不足，\n部分歌曲无法下载");
            } else {
                r4.j(KGCommonApplication.getContext(), "本月付费下载数量已用完");
            }
            d.this.O1();
        }
    }

    class w implements DialogInterface.OnKeyListener {
        w() {
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialogInterface, int i11, KeyEvent keyEvent) {
            if (SwordSwitches.switches3 != null) {
                SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(dialogInterface, Integer.valueOf(i11), keyEvent, this, 219034742352925L);
                if (swordProxyResultProxy3Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy3Arg.result).booleanValue();
                }
            }
            if (keyEvent.getAction() != 0 || i11 != 4) {
                return false;
            }
            MusicSelectDialog musicSelectDialog = d.this.f114778h;
            if (musicSelectDialog != null && musicSelectDialog.isShowing()) {
                d.this.f114778h.dismissToBottom();
            }
            MusicSelectDialog musicSelectDialog2 = d.this.f114778h;
            if (musicSelectDialog2 != null && musicSelectDialog2.isShowing()) {
                d.this.f114778h.dismiss();
            }
            com.kugou.android.common.widget.wheel.a aVar = d.this.f114780j;
            if (aVar != null && aVar.isShowing()) {
                d.this.f114780j.dismiss();
            }
            com.kugou.framework.musicfees.musicpkgV2.c cVar = d.this.f114783m;
            if (cVar != null && cVar.isShowing()) {
                d.this.f114783m.dismiss();
            }
            FeeInterceptDialog feeInterceptDialog = d.this.f114792v;
            if (feeInterceptDialog != null && feeInterceptDialog.isShowing()) {
                d.this.f114792v.dismiss();
            }
            FeeStrengthenInterceptDialog feeStrengthenInterceptDialog = d.this.f114793w;
            if (feeStrengthenInterceptDialog != null && feeStrengthenInterceptDialog.isShowing()) {
                d.this.f114793w.dismiss();
            }
            AlbumBuyImageDialog albumBuyImageDialog = d.this.f114781k;
            if (albumBuyImageDialog != null && albumBuyImageDialog.isShowing()) {
                d.this.f114781k.dismiss();
            }
            com.kugou.common.dialog8.popdialogs.c cVar2 = d.this.f114788r;
            if (cVar2 != null && cVar2.isShowing()) {
                d.this.f114788r.dismiss();
            }
            d.this.f114773b.a();
            return false;
        }
    }

    public d(FeeTask feeTask) {
        super(feeTask);
        this.K = false;
        this.L = false;
        this.M = new w();
        this.O = new j();
        feeTask.U(this);
    }

    private void G1(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(eVar, this, 218566590911000L).isSupported) {
            ((PayPageJumpServices) new retrofit2.w.b().n("AlbumBuy").o(com.kugou.common.config.n.H().c(KGConfigKeys.T9)).b(retrofit2.converter.gson.a.f()).m().e().c(PayPageJumpServices.class)).getPayPageJumpType(ParamGenerator.U().c("media_id", eVar.d()).b0()).n0(new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public KuBiBuyInfo H1(boolean z11, com.kugou.common.musicfees.mediastore.entity.e eVar, int i11) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(Boolean.valueOf(z11), eVar, Integer.valueOf(i11), this, 218665375159839L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (KuBiBuyInfo) swordProxyResultProxy3Arg.result;
            }
        }
        if (!z11) {
            return null;
        }
        KuBiBuyInfo kuBiBuyInfo = new KuBiBuyInfo();
        kuBiBuyInfo.f113837b = com.kugou.common.config.n.H().d(KGConfigKeys.N7);
        kuBiBuyInfo.f113838c = eVar.s();
        kuBiBuyInfo.f113839d = eVar.q();
        kuBiBuyInfo.f113840e = eVar.d();
        kuBiBuyInfo.f113843h = eVar.G() / 100.0f;
        String[] strArrA = com.kugou.framework.service.ipc.iservice.artistmatcher.a.a(eVar.A());
        kuBiBuyInfo.f113842g = v4.a(strArrA[0]);
        kuBiBuyInfo.f113841f = v4.a(strArrA[1]);
        kuBiBuyInfo.f113845j = i11;
        kuBiBuyInfo.f113844i = CommonSettingPrefs.Q0().k1();
        if (!a2.f106038e) {
            return kuBiBuyInfo;
        }
        a2.D("zzm-log", "购买：" + kuBiBuyInfo.a());
        return kuBiBuyInfo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean I1(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 218575180845594L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (!rp.a.a(this.f114774c)) {
            this.f114773b.a();
            return false;
        }
        if (!(this.f114771d instanceof x)) {
            this.f114773b.a();
        }
        AlbumBuyImageDialog albumBuyImageDialog = this.f114781k;
        if (albumBuyImageDialog != null && albumBuyImageDialog.isShowing()) {
            this.f114781k.dismiss();
        }
        String strD = com.kugou.common.config.n.H().d(KGConfigKeys.S9);
        AbsFrameworkFragment absFrameworkFragmentC = com.kugou.common.base.i.c();
        boolean zI = com.kugou.common.config.n.H().i(CommonConfigKeys.NC, true);
        Bundle bundle = new Bundle();
        bundle.putBoolean("felxo_fragment_has_title_menu", false);
        bundle.putBoolean("felxo_fragment_has_playing_bar", false);
        bundle.putBoolean("extra_full_page_transparent", true);
        bundle.putBoolean("extra_full_page_transparent_ignore_navigation", true);
        bundle.putBoolean(KGSwipeBackActivity.ACTIVITY_ONLY_CAN_EDGE_LEFT_SWIPE, false);
        bundle.putBoolean(KGSwipeBackActivity.ACTIVITY_NO_ENTER_EXIT_ANIMATION, false);
        bundle.putBoolean("kg_felxo_web_fragment_hide_progressbar", true);
        bundle.putBoolean("sendDestoryMsg", true);
        bundle.putString("web_url", strD + "?appid=" + SystemUtils.d0() + "&album_id=" + eVar.d());
        if (absFrameworkFragmentC == null || !zI) {
            Intent intent = new Intent(this.f114774c, (Class<?>) KGFlexoWebActivity.class);
            intent.putExtras(bundle);
            this.f114774c.startActivity(intent);
        } else {
            absFrameworkFragmentC.startFragment(KGFelxoWebFragment.class, bundle);
        }
        return true;
    }

    private String K1(int i11) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 218596655682079L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return N1().format(i11 / 100.0f);
    }

    private NumberFormat N1() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218600950649880L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (NumberFormat) swordProxyResultProxy0Arg.result;
            }
        }
        if (this.N == null) {
            this.N = new DecimalFormat("#.##");
        }
        return this.N;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P1() {
        List<com.kugou.common.musicfees.framework.a<?>> listB;
        String strJ1;
        if ((SwordSwitches.switches3 != null && SwordProxy.proxy0Arg(this, 218583770780188L).isSupported) || (listB = this.f114773b.b(8)) == null || listB.size() == 0) {
            return;
        }
        String strA = listB.get(0).b().A();
        if ("Album".equals(T().getType()) || S1(listB.get(0).b())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("应版权方要求，本专辑");
            sb2.append(hx.a.b2() ? "需要购买" : "需登录后购买");
            strJ1 = sb2.toString() + ("《" + strA.trim() + "》");
        } else {
            String strF = listB.get(0).c().f();
            boolean zEquals = "Download".equals(T().getType());
            String str = UserInfoConstant$LoginSourceType.DOWNLOAD;
            if (!zEquals && !"DownloadManager".equals(T().getType())) {
                if ("Listen".equals(T().getType())) {
                    str = "试听";
                } else if ("Collection".equals(T().getType())) {
                    str = UserInfoConstant$LoginSourceType.FAVORITE;
                }
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("应版权方要求,");
            sb3.append(str);
            sb3.append("“");
            sb3.append(strF.trim());
            sb3.append("”需");
            sb3.append(hx.a.b2() ? "要" : "登录后");
            sb3.append("购买所属专辑");
            String string = sb3.toString();
            if ("Ringtone".equals(T().getType())) {
                StringBuilder sb4 = new StringBuilder();
                sb4.append("应版权方要求,设置“");
                sb4.append(strF.trim());
                sb4.append("”为铃声,需");
                sb4.append(hx.a.b2() ? "要" : "登录后");
                sb4.append("购买所属专辑");
                string = sb4.toString();
            }
            StringBuilder sb5 = new StringBuilder();
            sb5.append("《");
            sb5.append(TextUtils.isEmpty(strA) ? "" : strA.trim());
            sb5.append("》");
            strJ1 = string + sb5.toString();
            if (!TextUtils.isEmpty(J1())) {
                strJ1 = J1();
            }
        }
        this.f114780j.h0(strJ1);
        this.f114780j.setOnShowListener(new e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q1(List<com.kugou.common.musicfees.framework.a<?>> list) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(list, this, 218592360714782L).isSupported) {
            int iG = list.get(0).b().G();
            int iF = list.get(0).b().F();
            if (iG == 0 || iG == -1) {
                iG = 2000;
            }
            if (!TextUtils.isEmpty(list.get(0).b().P())) {
                if (!TextUtils.isEmpty(list.get(0).b().O())) {
                    this.f114780j.J0(String.valueOf(list.get(0).b().O()));
                    return;
                } else {
                    this.f114780j.setButtonMode(2);
                    this.f114780j.setPositiveHint("购买");
                    return;
                }
            }
            if (f0.d(list.get(0).b()) && !f0.g(list.get(0).b())) {
                this.f114780j.J0("酷币购买(" + K1(iG) + "元/张)");
                return;
            }
            if (!hx.a.g2()) {
                this.f114780j.J0("包月购买(8元/300首)");
                this.f114780j.K0("酷币购买(" + K1(iG) + "元/张)");
                return;
            }
            if (hx.a.p0() == 1 || hx.a.p0() == 2) {
                if (hx.a.d1() >= iF) {
                    this.f114780j.J0("音乐包购买(" + iF + "点份额)");
                    return;
                }
                this.f114780j.J0("升级音乐包");
                this.f114780j.K0("酷币购买(" + K1(iG) + "元/张)");
                return;
            }
            if (hx.a.p0() == 3 || hx.a.p0() == 4) {
                if (hx.a.d1() < iF) {
                    this.f114780j.J0("酷币购买(" + K1(iG) + "元/张)");
                    return;
                }
                this.f114780j.K0("音乐包购买(" + iF + "点份额)");
            }
        }
    }

    private boolean R1(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 218562295943199L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return !TextUtils.isEmpty(eVar.P()) || (f0.d(eVar) && !f0.g(eVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T1(com.kugou.common.musicfees.mediastore.entity.e eVar, int i11, int i12, int i13) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy4Arg(eVar, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), this, 218678260062234L).isSupported) {
            if (i11 == 1) {
                c0(W0(eVar, false, 4002, i13), false);
                return;
            }
            if (i11 == 2) {
                i1(eVar.q(), h0());
                P0(eVar, false, 4000, i13);
                return;
            }
            if (i11 == 3) {
                int iP0 = hx.a.p0();
                if (iP0 <= 0 || hx.a.d1() != 0) {
                    i1(eVar.q(), h0());
                    P0(eVar, false, 4000, i13);
                    return;
                } else if (iP0 != 1 && iP0 != 2) {
                    c0(W0(eVar, false, 4002, i13), true);
                    return;
                } else {
                    t1(pb0.b.h(eVar.q(), eVar.x()), h0());
                    P0(eVar, false, 4000, i13);
                    return;
                }
            }
            if (i11 == 7) {
                l1(i12, eVar.q(), h0());
                P0(eVar, false, 4000, i13);
                return;
            }
            if (i11 == 8) {
                m1(eVar.q(), h0());
                P0(eVar, false, 4001, i13);
                return;
            }
            if (i11 != 10) {
                return;
            }
            int iP1 = hx.a.p0();
            if (iP1 <= 0 || hx.a.d1() != 0) {
                g0(false, W0(eVar, false, 4000, i13), true);
            } else if (iP1 != 1 && iP1 != 2) {
                c0(W0(eVar, false, 4002, i13), true);
            } else {
                t1(pb0.b.h(eVar.q(), eVar.x()), h0());
                P0(eVar, false, 4000, i13);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void U1(com.kugou.common.musicfees.mediastore.entity.e eVar, int i11, int i12, int i13) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy4Arg(eVar, Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), this, 218686849996828L).isSupported) {
            if (i11 == 4 || i11 == 5) {
                l1(i12, eVar.q(), h0());
                P0(eVar, false, 4000, i13);
                return;
            }
            if (i11 == 6) {
                m1(eVar.q(), h0());
                P0(eVar, false, 4001, i13);
                return;
            }
            if (i11 != 10) {
                return;
            }
            int iP0 = hx.a.p0();
            if (iP0 <= 0 || hx.a.d1() != 0) {
                g0(false, W0(eVar, false, 4000, i13), true);
            } else if (iP0 != 1 && iP0 != 2) {
                c0(W0(eVar, false, 4002, i13), true);
            } else {
                t1(pb0.b.h(eVar.q(), eVar.x()), h0());
                P0(eVar, false, 4000, i13);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V1(com.kugou.common.musicfees.mediastore.entity.e eVar, int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(eVar, Integer.valueOf(i11), this, 218682555029531L).isSupported) {
            if (i11 == 3 || i11 == 10 || i11 == 7 || i11 == 8) {
                c0(V0(eVar, false, 4002), a0.g().a(i11));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X1() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218656785225245L).isSupported) {
            String strD = com.kugou.common.config.n.H().d(CommonConfigKeys.kP);
            if (TextUtils.isEmpty(strD)) {
                strD = "https://h5.kugou.com/apps/taskCenter/index.html";
            }
            VipJumpUtils.c().e1(strD).d1("任务中心").i1(true).S0(5).J0(getActivity());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c2(List<com.kugou.common.musicfees.framework.a> list) {
        int iIntValue;
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(list, this, 218605245617177L).isSupported) && o0() == 1012 && list != null && !list.isEmpty()) {
            int i11 = 0;
            if (PlaybackServiceUtil.N1() == PlayMode.RANDOM) {
                ArrayList arrayList = new ArrayList();
                while (i11 < list.size()) {
                    com.kugou.common.musicfees.mediastore.entity.e eVarB = list.get(i11).b();
                    if (eVarB == null || f0.k0(eVarB)) {
                        arrayList.add(Integer.valueOf(i11));
                    }
                    i11++;
                }
                iIntValue = !arrayList.isEmpty() ? ((Integer) arrayList.get(y4.c(arrayList.size(), -1))).intValue() : -1;
            } else {
                while (true) {
                    if (i11 < list.size()) {
                        com.kugou.common.musicfees.mediastore.entity.e eVarB2 = list.get(i11).b();
                        if (eVarB2 == null || f0.k0(eVarB2)) {
                            iIntValue = i11;
                        } else {
                            i11++;
                        }
                    }
                }
            }
            if (iIntValue != -1) {
                EventBus.getDefault().post(new fq.d(iIntValue));
            }
        }
    }

    private void d2(int i11, com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if ((SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), eVar, this, 218661080192542L).isSupported) && eVar != null) {
            this.f114773b.runOnUIThread(new n(i11, eVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g2(boolean z11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 218570885878297L).isSupported) {
            this.f114773b.runOnUIThread(new c(z11));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j2(boolean z11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 218626720453662L).isSupported) {
            this.f114774c.showCheckFeeProgressDialog(R.string.waiting, this.O);
        }
    }

    private void n2(int i11, String str) {
        List<com.kugou.common.musicfees.framework.a<?>> listB0;
        if ((SwordSwitches.switches3 != null && SwordProxy.proxy2Arg(Integer.valueOf(i11), str, this, 218553706008605L).isSupported) || (listB0 = b0()) == null || listB0.size() == 0 || listB0.get(0) == null || listB0.get(0).b() == null) {
            return;
        }
        com.kugou.common.musicfees.mediastore.entity.e eVarB = listB0.get(0).b();
        String[] strArrA = com.kugou.framework.service.ipc.iservice.artistmatcher.a.a(eVarB.A());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("?hash=");
        sb2.append(eVarB.q());
        sb2.append("&id=");
        sb2.append(eVarB.s());
        sb2.append("&album_id=");
        sb2.append(eVarB.d());
        sb2.append("&songName=");
        sb2.append(v4.a(strArrA[1]));
        sb2.append("&singerName=");
        sb2.append(v4.a(strArrA[0]));
        sb2.append("&price=");
        sb2.append(eVarB.G() / 100.0f);
        sb2.append("&isHideMusic=");
        sb2.append(1);
        sb2.append("&mixSongId=");
        sb2.append(eVarB.x());
        sb2.append("&wallet=");
        sb2.append(CommonSettingPrefs.Q0().k1());
        if (TextUtils.isEmpty(str)) {
            com.kugou.android.song25mode.f.o().I(i11, sb2.toString());
        } else {
            com.kugou.android.song25mode.f.o().M(i11, sb2.toString(), str);
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void A(String str, String str2, List<com.kugou.common.musicfees.mediastore.entity.j> list) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy3Arg(str, str2, list, this, 218489281498142L).isSupported) {
            if ("buy".equals(str2)) {
                C();
                return;
            }
            if ("download_music_dialog".equals(str2)) {
                l2();
            } else if ("mulity_download_music_dialog".equals(str2)) {
                k2(str);
            } else {
                this.f114773b.runOnUIThread(new l(str, str2));
            }
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void C() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218579475812891L).isSupported) {
            List<com.kugou.common.musicfees.framework.a<?>> listE0 = e0();
            if (R1(listE0.get(0).b())) {
                G1(listE0.get(0).b());
            } else {
                this.f114782l = false;
                this.f114773b.runOnUIThread(new RunnableC1637d());
            }
        }
    }

    @Override // com.kugou.framework.musicfees.ui.delegatetask.delegate.g
    public boolean C0() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218643900323354L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.f114774c.isProgressDialogShowing();
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void E(int i11, com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), eVar, this, 218673965094937L).isSupported) {
            boolean z11 = true;
            if (i11 == 11) {
                C();
                com.kugou.framework.statistics.apm.d.d(3);
                com.kugou.framework.statistics.apm.d.f(true);
                com.kugou.framework.statistics.apm.d.a();
                return;
            }
            if (eVar == null) {
                com.kugou.framework.statistics.apm.d.c(com.kugou.framework.statistics.apm.b.j());
                com.kugou.framework.statistics.apm.d.f(false);
                com.kugou.framework.statistics.apm.d.a();
                return;
            }
            if (k90.a.A(eVar)) {
                r4.j(getActivity(), "该内容来自酷狗音乐App专属，完整版请前往酷狗音乐播放");
                return;
            }
            if (i11 != 4 && 2 != i11 && 10 != i11 && 3 != i11 && 5 != i11 && 7 != i11 && 15 != i11 && 16 != i11) {
                z11 = false;
            }
            if (i11 == 10 && com.kugou.android.app.common.comment.utils.p.H(hx.a.p0()) && hx.a.d1() == 0 && !f0.d(eVar)) {
                z11 = false;
            }
            if (!z11) {
                this.f114773b.runOnUIThread(new o(eVar, i11));
                return;
            }
            if (15 == i11 || 16 == i11 || 10 == i11 || !MusicPkgFeeUtilsV3.n(eVar.y()) || !W1()) {
                d2(i11, eVar);
                return;
            }
            if (e0() == null || e0().isEmpty() || !(e0().get(0).a() instanceof KGMusicWrapper)) {
                return;
            }
            KGMusicWrapper kGMusicWrapper = (KGMusicWrapper) e0().get(0).a();
            if (a2.f106038e) {
                a2.D("zzm-log", "设置kgmusicWrapper的值：" + kGMusicWrapper.getDisplayName());
            }
            K(i11, eVar, kGMusicWrapper);
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void J(int i11, int i12, int i13, String str) {
        int i14;
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy4Arg(Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf(i13), str, this, 218712619801114L).isSupported) {
            if (!j0.p() && this.K && da0.b.f()) {
                com.kugou.common.musicfees.framework.utils.a.d(this.f114772a, "showQualityFeeDialog isIsFeeInterceptWebActivityExist");
                return;
            }
            if (i11 == SongQuality.QUALITY_VIPER_MASTERTAPE.getType()) {
                i14 = FeeFrontInterceptDialogUtils.SOURCE.VIPER_MASTERTAPE;
            } else {
                i14 = i11 == SongQuality.QUALITY_HIFI_HIGH.getType() ? FeeFrontInterceptDialogUtils.SOURCE.HIRES : FeeFrontInterceptDialogUtils.SOURCE.SQ;
            }
            FeeTask feeTask = this.f114771d;
            if ((feeTask instanceof z) && ((z) feeTask).c0() == 2) {
                com.kugou.android.song25mode.f.o().H(i14);
            } else if (this.f114771d instanceof com.kugou.framework.musicfees.f) {
                com.kugou.android.song25mode.f.o().L(i14, "download");
            } else {
                com.kugou.android.song25mode.f.o().L(i14, "quality");
            }
            this.K = true;
        }
    }

    public String J1() {
        if (SwordSwitches.switches3 == null) {
            return null;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218729799670302L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return (String) swordProxyResultProxy0Arg.result;
        }
        return null;
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void K(int i11, com.kugou.common.musicfees.mediastore.entity.e eVar, KGMusicWrapper kGMusicWrapper) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy3Arg(Integer.valueOf(i11), eVar, kGMusicWrapper, this, 218652490257948L).isSupported) {
            if (eVar == null) {
                finish();
            } else if (k90.a.A(eVar)) {
                r4.j(getActivity(), "该内容来自酷狗音乐App专属，完整版请前往酷狗音乐播放");
            } else {
                com.kugou.framework.tasksys.e.p().m();
                this.f114773b.runOnUIThread(new m(i11, eVar, kGMusicWrapper));
            }
        }
    }

    @Override // com.kugou.framework.musicfees.ui.delegatetask.delegate.g
    public void K0() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218545116074011L).isSupported) {
            o2(1, null);
        }
    }

    public String L1(String str) {
        if (SwordSwitches.switches3 == null) {
            return null;
        }
        SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 218725504703005L);
        if (swordProxyResultProxy1Arg.isSupported) {
            return (String) swordProxyResultProxy1Arg.result;
        }
        return null;
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public List<com.kugou.common.musicfees.framework.a<?>> M(int i11) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 218691144964125L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (List) swordProxyResultProxy1Arg.result;
            }
        }
        List<com.kugou.common.musicfees.framework.a<?>> listB = this.f114773b.b(8);
        if (listB == null || listB.size() <= 0 || this.f114796z) {
            return null;
        }
        return this.f114773b.f(listB, i11);
    }

    public String M1() {
        if (SwordSwitches.switches3 == null) {
            return null;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218734094637599L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return (String) swordProxyResultProxy0Arg.result;
        }
        return null;
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void N() {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 218527936204319L).isSupported;
        }
    }

    public void O1() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218622425486365L).isSupported) {
            this.f114773b.runOnUIThread(new i());
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void R(o90.e eVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(eVar, this, 218523641237022L).isSupported) {
            this.f114773b.runOnUIThread(new t(eVar));
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void S(String str) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(str, this, 218708324833817L).isSupported) {
            r4.j(getActivity(), str);
            finish();
        }
    }

    boolean S1(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(eVar, this, 218588065747485L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return eVar != null && eVar.F() == b0().size() && "Collection".equals(T().getType());
    }

    public boolean W1() {
        if (SwordSwitches.switches3 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218669670127640L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    public void Y1() {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 218502166400537L).isSupported;
        }
    }

    public void Z1() {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 218493576465439L).isSupported;
        }
    }

    public void a2() {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 218506461367834L).isSupported;
        }
    }

    public void b2() {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 218497871433240L).isSupported;
        }
    }

    public void e2(String str) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(str, this, 218536526139417L).isSupported) {
            this.f114773b.runOnUIThread(new u(str));
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public boolean f() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218510756335131L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return getActivity() instanceof MediaActivity;
    }

    public void f2(String str) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(str, this, 218639605356057L).isSupported) {
            this.f114774c.runOnUiThread(new k(str));
        }
    }

    @Override // com.kugou.framework.musicfees.ui.delegatetask.delegate.a, com.kugou.framework.musicfees.ui.delegatetask.delegate.h, com.kugou.framework.musicfees.ui.delegatetask.delegate.g, com.kugou.framework.musicfees.ui.delegatetask.delegate.b, com.kugou.framework.musicfees.ui.delegatetask.delegate.c, com.kugou.framework.musicfees.ui.delegatetask.delegate.e, com.kugou.framework.musicfees.ui.delegatetask.delegate.callback.IShopAction, com.kugou.common.musicfees.framework.IShoppingCart
    public AbsFrameworkActivity getActivity() {
        if (SwordSwitches.switches3 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 218695439931422L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (AbsFrameworkActivity) swordProxyResultProxy0Arg.result;
            }
        }
        return this.f114774c;
    }

    public void h2() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218618130519068L).isSupported) {
            this.f114773b.runOnUIThread(new h());
        }
    }

    public void i2() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218631015420959L).isSupported) {
            j2(true);
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void j(int i11, boolean z11) {
        int iG;
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), Boolean.valueOf(z11), this, 218704029866520L).isSupported) {
            List<com.kugou.common.musicfees.framework.a<?>> listB = this.f114773b.b(8);
            int i12 = 200;
            if (listB != null && listB.size() > 0 && (iG = listB.get(0).b().G()) > 0) {
                i12 = iG;
            }
            w(i12, i11, z11);
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void k() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218716914768411L).isSupported) {
            DownChangDialog downChangDialog = this.f114795y;
            if (downChangDialog == null || !downChangDialog.isShowing()) {
                this.f114773b.runOnUIThread(new p());
            } else if (hx.a.b2() && this.D) {
                this.D = false;
                DownChangDialog downChangDialog2 = this.f114795y;
                downChangDialog2.V(downChangDialog2.U());
            }
        }
    }

    public void k2(String str) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(str, this, 218540821106714L).isSupported) {
            if (a2.f106038e) {
                a2.D("zzm-log", "showMulityDownDialog");
            }
            String string = "?multiBtn=";
            if (this.f114771d instanceof com.kugou.framework.musicfees.f) {
                if (com.kugou.android.useraccount.vippage.i.m() || com.kugou.android.useraccount.vippage.i.k()) {
                    a0 a0VarG = a0.g();
                    List<com.kugou.common.musicfees.framework.a<?>> listB0 = b0();
                    FeeTask feeTask = this.f114771d;
                    o90.c cVarI = a0VarG.i(listB0, (com.kugou.framework.musicfees.f) feeTask, ((com.kugou.framework.musicfees.f) feeTask).H0());
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("?multiBtn=");
                    sb2.append(cVarI.f162545c > 0 ? "1" : "0");
                    string = sb2.toString();
                } else {
                    a0 a0VarG2 = a0.g();
                    List<com.kugou.common.musicfees.framework.a<?>> listB1 = b0();
                    FeeTask feeTask2 = this.f114771d;
                    o90.c cVarH = a0VarG2.h(listB1, (com.kugou.framework.musicfees.f) feeTask2, ((com.kugou.framework.musicfees.f) feeTask2).H0());
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("?multiBtn=");
                    sb3.append(cVarH.f162545c > 0 ? "1" : "0");
                    string = sb3.toString();
                }
            }
            if ("multi_no_remain".equals(str)) {
                this.f114773b.runOnUIThread(new v());
            } else {
                com.kugou.android.song25mode.f.o().I(FeeFrontInterceptDialogUtils.SOURCE.MULTI_DOWN, string);
            }
        }
    }

    @Override // com.kugou.framework.musicfees.ui.delegatetask.delegate.g, com.kugou.framework.musicfees.ui.delegatetask.delegate.e
    public void l0() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218476396596251L).isSupported) {
            super.l0();
            if (p0()) {
                return;
            }
            i2();
        }
    }

    public void l2() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218558000975902L).isSupported) {
            if (!j0.p() && this.L && da0.b.f()) {
                com.kugou.common.musicfees.framework.utils.a.d(this.f114772a, "showMusicPkgDownDialog isIsFeeInterceptWebActivityExist");
                return;
            }
            if (this.f114771d instanceof com.kugou.framework.musicfees.f) {
                n2(FeeFrontInterceptDialogUtils.SOURCE.DOWN, "download");
            } else {
                m2(FeeFrontInterceptDialogUtils.SOURCE.DOWN);
            }
            this.L = true;
        }
    }

    public void m2(int i11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 218549411041308L).isSupported) {
            n2(i11, null);
        }
    }

    public void o2(int i11, List<com.kugou.common.musicfees.framework.a<?>> list) {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy2Arg(Integer.valueOf(i11), list, this, 218532231172120L).isSupported;
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void p(com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(eVar, this, 218484986530845L).isSupported) {
            if (eVar == null) {
                finish();
            } else {
                this.f114773b.runOnUIThread(new a(eVar));
            }
        }
    }

    public void p2() {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 218480691563548L).isSupported;
        }
    }

    @Override // com.kugou.framework.musicfees.ui.delegatetask.delegate.callback.IExternalFeeTaskAction, com.kugou.common.musicfees.framework.IShoppingCart
    public void u() {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy0Arg(this, 218635310388760L).isSupported) {
            this.f114774c.dismissProgressDialog();
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void v(int i11, long j11, int i12) {
        if (SwordSwitches.switches3 != null) {
            boolean z11 = SwordProxy.proxy3Arg(Integer.valueOf(i11), Long.valueOf(j11), Integer.valueOf(i12), this, 218721209735708L).isSupported;
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void x(int i11, com.kugou.common.musicfees.mediastore.entity.e eVar) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), eVar, this, 218519346269725L).isSupported) {
            if (a2.f106038e) {
                a2.i("hch-privilage", "showRintoneDialog");
            }
            if (i11 == 11) {
                C();
                return;
            }
            if (eVar == null) {
                return;
            }
            if (!h1(i11) && !da0.k.e()) {
                this.f114773b.runOnUIThread(new s(eVar, i11));
                return;
            }
            int iL0 = hx.a.L0();
            if (iL0 != 200201 && iL0 != 200203 && iL0 != 200202 && iL0 != 200204 && iL0 != 200205 && iL0 != 200206) {
                iL0 = FeeFrontInterceptDialogUtils.SOURCE.RINGTONE;
            }
            m2(iL0);
        }
    }

    @Override // com.kugou.framework.musicfees.ui.delegatetask.delegate.b
    public void x0(boolean z11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 218609540584474L).isSupported) {
            this.f114773b.runOnUIThread(new f(z11));
        }
    }

    @Override // com.kugou.common.musicfees.framework.IShoppingCart
    public void y(String str, String str2, String str3) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy3Arg(str, str2, str3, this, 218515051302428L).isSupported) {
            com.kugou.framework.musicfees.ui.g.b(this.f114790t);
            if (a2.f106038e) {
                a2.D("gehu.jump", str3);
            }
            AudiobookbuyDialog audiobookbuyDialog = new AudiobookbuyDialog(getActivity());
            this.f114790t = audiobookbuyDialog;
            audiobookbuyDialog.J(str);
            this.f114790t.M(str2);
            this.f114790t.K(str3);
            this.f114790t.L(new q());
            this.f114790t.setOnDismissListener(new r());
            this.f114790t.show();
        }
    }

    @Override // com.kugou.framework.musicfees.ui.delegatetask.delegate.b
    public void y0(boolean z11, long j11) {
        if (SwordSwitches.switches3 == null || !SwordProxy.proxy2Arg(Boolean.valueOf(z11), Long.valueOf(j11), this, 218613835551771L).isSupported) {
            this.f114773b.runOnUIThreadDelay(new g(z11), j11);
        }
    }
}
