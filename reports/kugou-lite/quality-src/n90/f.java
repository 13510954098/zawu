package n90;

import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.exifinterface.media.ExifInterface;
import com.byazt.edb.w;
import com.google.gson.Gson;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.r4;
import com.kugou.framework.musicfees.IVipFeeInterface;
import com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface;
import com.kugou.framework.musicfees.ui.l;
import com.kugou.framework.service.KGPlayerManager;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.SettingPrefs;
import com.tencent.kuikly.core.render.android.p001const.KRViewConst;
import com.tencent.qqmusic.sword.Constants;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.rdelivery.net.BaseProto;
import com.tencent.tdf.TDFCSSConstants;
import com.tme.fireeye.lib.base.db.table.KeyValueTable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.i;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.k;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.Observable;
import rx.android.schedulers.AndroidSchedulers;
import rx.functions.Action1;
import rx.functions.Func1;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J/\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0018\u001a\u00020\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001d\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b\u001f\u0010 J)\u0010$\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010#\u001a\u0004\u0018\u00010\"H\u0007¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\u00132\u0006\u0010(\u001a\u00020\u000fH\u0007¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0004H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0004H\u0007¢\u0006\u0004\b,\u0010\u0003J\u000f\u0010-\u001a\u00020\u0004H\u0007¢\u0006\u0004\b-\u0010\u0003J\u0019\u0010.\u001a\u0004\u0018\u00010\u00132\u0006\u0010(\u001a\u00020\u000fH\u0007¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0013H\u0007¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0004H\u0007¢\u0006\u0004\b2\u0010\u0003J\u0017\u00105\u001a\u00020\u00042\u0006\u00104\u001a\u000203H\u0007¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u0004H\u0007¢\u0006\u0004\b7\u0010\u0003J\u000f\u00108\u001a\u00020\u0004H\u0007¢\u0006\u0004\b8\u0010\u0003J\u000f\u00109\u001a\u00020\u0004H\u0002¢\u0006\u0004\b9\u0010\u0003J\u0011\u0010:\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b:\u0010 J\u0011\u0010;\u001a\u0004\u0018\u00010\fH\u0007¢\u0006\u0004\b;\u0010 J\u000f\u0010<\u001a\u00020\u0013H\u0007¢\u0006\u0004\b<\u00101J\u0017\u0010=\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\"H\u0007¢\u0006\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, d2 = {"Ln90/f;", "", "<init>", "()V", "Lkotlin/i;", "u", "Lm90/b$a$a;", "trialListBean", "Lm90/b$a$b;", "userTrialListBean", "", BaseProto.PullResponse.KEY_SERVER_TIME, "Lcom/kugou/framework/musicfees/dolby/entity/a;", KeyValueTable.COLUMN_KEY, "(Lm90/b$a$a;Lm90/b$a$b;Ljava/lang/String;)Lcom/kugou/framework/musicfees/dolby/entity/a;", "", "type", "", "userid", "", "queryQualityResult", "privilegeLimitedInfo", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(IJZLcom/kugou/framework/musicfees/dolby/entity/a;)V", "B", "(Ljava/lang/String;)V", "qualityLimitedInfo", KRViewConst.Y, "(IJLcom/kugou/framework/musicfees/dolby/entity/a;)V", TDFCSSConstants.TDF_CSS_S, "(IJ)Lcom/kugou/framework/musicfees/dolby/entity/a;", "r", "()Lcom/kugou/framework/musicfees/dolby/entity/a;", "feeQualityLimitedInfo", "Lcom/kugou/framework/musicfees/dolby/IFeeQualityUseInterface;", "useInterface", "C", "(Lcom/kugou/framework/musicfees/dolby/entity/a;JLcom/kugou/framework/musicfees/dolby/IFeeQualityUseInterface;)V", "l", "()J", "musicQualityType", "p", "(I)Z", w.f7583pr, "n", "h", "g", "(I)Ljava/lang/Boolean;", "m", "()Z", "v", "Lcom/kugou/common/entity/SongQuality;", "quality", KRViewConst.X, "(Lcom/kugou/common/entity/SongQuality;)V", "i", "j", "o", "t", "q", Constants.REFLECT_FIELD_FLAG, "z", "(Lcom/kugou/framework/musicfees/dolby/IFeeQualityUseInterface;)Z", "", "a", "[I", "privilegeLimitedTypeList", "youngCommon_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFeePrivilegeLimitedUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FeePrivilegeLimitedUtils.kt\ncom/kugou/framework/musicfees/dolby/utils/FeePrivilegeLimitedUtils\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,546:1\n1869#2,2:547\n1869#2,2:549\n216#3,2:551\n*S KotlinDebug\n*F\n+ 1 FeePrivilegeLimitedUtils.kt\ncom/kugou/framework/musicfees/dolby/utils/FeePrivilegeLimitedUtils\n*L\n110#1:547,2\n114#1:549,2\n136#1:551,2\n*E\n"})
public final class f {

    @NotNull
    public static final f INSTANCE = new f();

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private static final int[] privilegeLimitedTypeList = {2, 32};

    private f() {
    }

    private final void A(int type, long userid, boolean queryQualityResult, com.kugou.framework.musicfees.dolby.entity.a privilegeLimitedInfo) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy4Arg(Integer.valueOf(type), Long.valueOf(userid), Boolean.valueOf(queryQualityResult), privilegeLimitedInfo, this, 478515192335404L).isSupported) {
            if (privilegeLimitedInfo == null) {
                if (queryQualityResult) {
                    y(type, userid, null);
                }
            } else {
                com.kugou.framework.musicfees.dolby.entity.a aVarS = s(type, userid);
                if (aVarS != null) {
                    privilegeLimitedInfo.m(aVarS.e());
                }
                if (privilegeLimitedInfo.u()) {
                    privilegeLimitedInfo.m(1);
                }
                y(type, userid, privilegeLimitedInfo);
            }
        }
    }

    private final void B(String serverTime) {
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(serverTime, this, 478519487302701L).isSupported) && com.kugou.common.msgcenter.utils.e.j(serverTime) > 0) {
            SystemUtils.S5(serverTime);
        }
    }

    @JvmStatic
    public static final void C(@NotNull final com.kugou.framework.musicfees.dolby.entity.a feeQualityLimitedInfo, final long userid, @Nullable final IFeeQualityUseInterface useInterface) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy3Arg(feeQualityLimitedInfo, Long.valueOf(userid), useInterface, null, 478540962139690L).isSupported) {
            k.g(feeQualityLimitedInfo, "feeQualityLimitedInfo");
            if (useInterface != null) {
                useInterface.showProgressDialog();
            }
            Observable observableF0 = Observable.P(feeQualityLimitedInfo).f0(Schedulers.io());
            final Function1 function1 = new Function1() { // from class: n90.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.D(feeQualityLimitedInfo, userid, (com.kugou.framework.musicfees.dolby.entity.a) obj);
                }
            };
            Observable observableF1 = observableF0.T(new Func1() { // from class: n90.b
                @Override // rx.functions.Func1
                public final Object call(Object obj) {
                    return f.E(function1, obj);
                }
            }).p(INSTANCE.l(), TimeUnit.MILLISECONDS).f0(AndroidSchedulers.mainThread());
            final Function1 function2 = new Function1() { // from class: n90.c
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return f.F(useInterface, (Boolean) obj);
                }
            };
            observableF1.H0(new Action1() { // from class: n90.d
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    f.G(function2, obj);
                }
            }, new Action1() { // from class: n90.e
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    f.H(useInterface, (Throwable) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:29:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:30:0x00da  */
    /* JADX WARN: Code duplicated, block: B:31:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:32:0x00e0  */
    public static final Boolean D(com.kugou.framework.musicfees.dolby.entity.a aVar, long j11, com.kugou.framework.musicfees.dolby.entity.a aVar2) {
        String str;
        boolean z11;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(aVar, Long.valueOf(j11), aVar2, null, 478613976584747L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (Boolean) swordProxyResultProxy3Arg.result;
            }
        }
        m90.c cVarB = m90.a.b(aVar);
        if (cVarB != null) {
            z11 = true;
            if (cVarB.getStatus() != 1 || cVarB.a() == null) {
                if (cVarB != null) {
                    switch (cVarB.getErrcode()) {
                        case 32000:
                        case 32001:
                        case 32006:
                            str = "活动已结束，感谢支持";
                            break;
                        case 32002:
                        default:
                            str = "系统繁忙，请稍后再试";
                            break;
                        case 32003:
                        case 32004:
                            str = "已体验限免，开会员畅享";
                            break;
                        case 32005:
                            str = "即将上线，敬请期待";
                            break;
                    }
                } else {
                    str = "网络繁忙, 请重试";
                }
                r4.j(KGCommonApplication.getContext(), str);
                com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "useDolbyLimited fail:" + cVarB);
                z11 = false;
            } else {
                int iF = aVar.f();
                if (iF == 2) {
                    com.kugou.framework.musicfees.dolby.b.d(SongQuality.QUALITY_HIFI_HIGH.getType());
                } else if (iF == 8) {
                    com.kugou.framework.musicfees.dolby.b.d(SongQuality.QUALITY_VIPER_MASTERTAPE.getType());
                }
                m90.c.a aVarA = cVarB.a();
                k.d(aVarA);
                aVar.k(com.kugou.common.msgcenter.utils.e.j(aVarA.a()));
                m90.c.a aVarA2 = cVarB.a();
                k.d(aVarA2);
                aVar.l(com.kugou.common.msgcenter.utils.e.j(aVarA2.b()));
                m90.c.a aVarA3 = cVarB.a();
                k.d(aVarA3);
                aVar.o(aVarA3.c());
                m90.c.a aVarA4 = cVarB.a();
                k.d(aVarA4);
                aVar.p(aVarA4.d());
                aVar.m(1);
                f fVar = INSTANCE;
                m90.c.a aVarA5 = cVarB.a();
                k.d(aVarA5);
                fVar.B(aVarA5.e());
                fVar.y(aVar.f(), j11, aVar);
                if (aVar.f() == 32) {
                    com.kugou.framework.musicfees.dolby.e.m();
                }
                com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "useDolbyLimited success:" + aVar);
            }
        } else {
            if (cVarB != null) {
                switch (cVarB.getErrcode()) {
                    case 32000:
                    case 32001:
                    case 32006:
                        str = "活动已结束，感谢支持";
                        break;
                    case 32002:
                    default:
                        str = "系统繁忙，请稍后再试";
                        break;
                    case 32003:
                    case 32004:
                        str = "已体验限免，开会员畅享";
                        break;
                    case 32005:
                        str = "即将上线，敬请期待";
                        break;
                }
            } else {
                str = "网络繁忙, 请重试";
            }
            r4.j(KGCommonApplication.getContext(), str);
            com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "useDolbyLimited fail:" + cVarB);
            z11 = false;
        }
        return Boolean.valueOf(z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Boolean E(Function1 function1, Object obj) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(function1, obj, null, 478618271552044L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (Boolean) swordProxyResultProxy2Arg.result;
            }
        }
        return (Boolean) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final i F(IFeeQualityUseInterface iFeeQualityUseInterface, Boolean bool) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(iFeeQualityUseInterface, bool, null, 478622566519341L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (i) swordProxyResultProxy2Arg.result;
            }
        }
        if (bool.booleanValue()) {
            INSTANCE.o();
        }
        if (iFeeQualityUseInterface != null) {
            k.d(bool);
            iFeeQualityUseInterface.a(bool.booleanValue());
            iFeeQualityUseInterface.dismissProgressDialog();
        }
        return i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G(Function1 function1, Object obj) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(function1, obj, null, 478626861486638L).isSupported) {
            function1.invoke(obj);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void H(IFeeQualityUseInterface iFeeQualityUseInterface, Throwable th2) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy2Arg(iFeeQualityUseInterface, th2, null, 478631156453935L).isSupported) {
            if (iFeeQualityUseInterface != null) {
                iFeeQualityUseInterface.dismissProgressDialog();
            }
            if (a2.f106038e) {
                a2.D("FeeQualityLimitedUtils", "useDolbyLimited e:" + Log.getStackTraceString(th2));
            }
        }
    }

    @JvmStatic
    public static final boolean f() {
        com.kugou.framework.musicfees.dolby.entity.a aVarQ;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 478605386650153L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return hx.a.b2() && (aVarQ = q()) != null && aVarQ.a();
    }

    @JvmStatic
    @Nullable
    public static final Boolean g(int musicQualityType) {
        Boolean bool = null;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(musicQualityType), null, 478566731943976L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (Boolean) swordProxyResultProxy1Arg.result;
            }
        }
        long jV0 = hx.a.V0();
        com.kugou.framework.musicfees.dolby.entity.a aVarS = s(musicQualityType, jV0);
        if (aVarS == null) {
            return null;
        }
        boolean zU = aVarS.u();
        Boolean boolValueOf = Boolean.valueOf(zU);
        if (zU) {
            return boolValueOf;
        }
        if (aVarS.e() == 1) {
            aVarS.m(0);
            INSTANCE.y(musicQualityType, jV0, aVarS);
            bool = boolValueOf;
        }
        com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "checkQualityLimited limited:" + bool + ",limitedInfo:" + aVarS + ",musicQualityType:" + musicQualityType + ",e:" + Log.getStackTraceString(new RuntimeException()));
        return bool;
    }

    @JvmStatic
    public static final void h() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(null, 478562436976175L).isSupported) {
            try {
                Boolean boolG = g(8);
                boolean z11 = boolG != null ? !boolG.booleanValue() : false;
                Boolean boolG2 = g(2);
                boolean z12 = boolG2 != null ? !boolG2.booleanValue() : false;
                if (z12) {
                    List<KGMusicWrapper> listU0 = KGPlayerManager.g4().U0();
                    if (listU0 != null) {
                        for (KGMusicWrapper kGMusicWrapper : listU0) {
                            if (kGMusicWrapper != null && kGMusicWrapper.s2() && ((z12 && kGMusicWrapper.R1() == SongQuality.QUALITY_HIFI_HIGH) || (z11 && kGMusicWrapper.R1() == SongQuality.QUALITY_VIPER_MASTERTAPE))) {
                                kGMusicWrapper.L();
                            }
                        }
                    }
                    INSTANCE.w();
                    if (a2.f106038e) {
                        a2.D("FeeQualityLimitedUtils", "checkQualityValidAndResetQuality");
                    }
                }
            } catch (Exception e11) {
                com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "checkQualityValidAndResetQuality e:" + Log.getStackTraceString(e11));
            }
        }
    }

    @JvmStatic
    public static final void i() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(null, 478583911813164L).isSupported) {
            com.kugou.framework.musicfees.feevoicead.b.M().S(-1);
        }
    }

    @JvmStatic
    public static final void j() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(null, 478588206780461L).isSupported) {
            com.kugou.framework.musicfees.feevoicead.b.M().T(-1);
        }
    }

    private final com.kugou.framework.musicfees.dolby.entity.a k(m90.b.a.C3790a trialListBean, m90.b.a.C3791b userTrialListBean, String serverTime) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(trialListBean, userTrialListBean, serverTime, this, 478506602400810L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (com.kugou.framework.musicfees.dolby.entity.a) swordProxyResultProxy3Arg.result;
            }
        }
        if (trialListBean == null) {
            return null;
        }
        com.kugou.framework.musicfees.dolby.entity.a aVar = new com.kugou.framework.musicfees.dolby.entity.a();
        aVar.r(trialListBean.b());
        aVar.j(trialListBean.a());
        aVar.t(trialListBean.d());
        aVar.s(trialListBean.c());
        if (userTrialListBean == null) {
            return aVar;
        }
        long j11 = com.kugou.common.msgcenter.utils.e.j(userTrialListBean.a());
        if (j11 <= 0) {
            throw new RuntimeException("start time error:" + userTrialListBean.a());
        }
        aVar.k(j11);
        long j12 = com.kugou.common.msgcenter.utils.e.j(userTrialListBean.b());
        if (j12 <= 0) {
            throw new RuntimeException("end time error:" + userTrialListBean.b());
        }
        aVar.l(j12);
        long j13 = com.kugou.common.msgcenter.utils.e.j(serverTime);
        if (j13 > 0) {
            aVar.q(j13);
        }
        aVar.p(userTrialListBean.d());
        aVar.o(userTrialListBean.c());
        return aVar;
    }

    private final long l() {
        if (SwordSwitches.switches5 == null) {
            return 1000L;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 478545257106987L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Long) swordProxyResultProxy0Arg.result).longValue();
        }
        return 1000L;
    }

    @JvmStatic
    public static final boolean m() {
        com.kugou.framework.musicfees.dolby.entity.a aVarR;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 478571026911273L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (!hx.a.b2() || hx.a.B2() || hx.a.A2() || (aVarR = r()) == null) {
            return false;
        }
        return aVarR.a();
    }

    @JvmStatic
    public static final void n() {
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(null, 478558142008878L).isSupported) && KGCommonApplication.isSupportProcess()) {
            KGMusicWrapper[] kGMusicWrapperArrV1 = PlaybackServiceUtil.V1();
            boolean z11 = false;
            if (kGMusicWrapperArrV1 != null) {
                Iterator itA = kotlin.jvm.internal.b.a(kGMusicWrapperArrV1);
                while (itA.hasNext()) {
                    KGMusicWrapper kGMusicWrapper = (KGMusicWrapper) itA.next();
                    if (kGMusicWrapper != null && kGMusicWrapper.s2() && (kGMusicWrapper.R1() == SongQuality.QUALITY_HIFI_HIGH || kGMusicWrapper.R1() == SongQuality.QUALITY_VIPER_MASTERTAPE)) {
                        kGMusicWrapper.L();
                        z11 = true;
                    }
                }
            }
            if (a2.f106038e) {
                a2.D("FeeQualityLimitedUtils", "logoutCheckQualityValidAndResetQuality haveChange:" + z11);
            }
        }
    }

    private final void o() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 478592501747758L).isSupported) {
            com.bumptech.glide.k.z(KGCommonApplication.getContext()).q("https://youthimgbssdl.kugou.com/0ed89b777336bbd3e86a7b605cef0b60.webp").q();
        }
    }

    @JvmStatic
    public static final boolean p(int musicQualityType) {
        com.kugou.framework.musicfees.dolby.entity.a aVarT;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(musicQualityType), null, 478549552074284L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (musicQualityType == SongQuality.QUALITY_HIFI_HIGH.getType()) {
            com.kugou.framework.musicfees.dolby.entity.a aVarR = r();
            if (aVarR != null) {
                return aVarR.u();
            }
            return false;
        }
        if (musicQualityType != SongQuality.QUALITY_VIPER_MASTERTAPE.getType() || (aVarT = t()) == null) {
            return false;
        }
        return aVarT.u();
    }

    @JvmStatic
    @Nullable
    public static final com.kugou.framework.musicfees.dolby.entity.a q() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 478601091682856L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (com.kugou.framework.musicfees.dolby.entity.a) swordProxyResultProxy0Arg.result;
            }
        }
        return s(32, hx.a.V0());
    }

    @JvmStatic
    @Nullable
    public static final com.kugou.framework.musicfees.dolby.entity.a r() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 478536667172393L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (com.kugou.framework.musicfees.dolby.entity.a) swordProxyResultProxy0Arg.result;
            }
        }
        return s(2, hx.a.V0());
    }

    @JvmStatic
    @Nullable
    public static final com.kugou.framework.musicfees.dolby.entity.a s(int type, long userid) {
        String strS;
        com.kugou.framework.musicfees.dolby.entity.a aVar = null;
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(type), Long.valueOf(userid), null, 478532372205096L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (com.kugou.framework.musicfees.dolby.entity.a) swordProxyResultProxy2Arg.result;
            }
        }
        if (type == 2) {
            strS = l.T().R(userid);
            k.d(strS);
        } else {
            strS = l.T().S(userid, type);
            k.d(strS);
        }
        if (!TextUtils.isEmpty(strS)) {
            try {
                aVar = (com.kugou.framework.musicfees.dolby.entity.a) new Gson().fromJson(strS, com.kugou.framework.musicfees.dolby.entity.a.class);
            } catch (Exception e11) {
                com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "queryCacheFeeQualityLimitedInfo e:" + Log.getStackTraceString(e11));
            }
        }
        if (aVar != null) {
            aVar.n(type);
        }
        return aVar;
    }

    @JvmStatic
    @Nullable
    public static final com.kugou.framework.musicfees.dolby.entity.a t() {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 478596796715055L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (com.kugou.framework.musicfees.dolby.entity.a) swordProxyResultProxy0Arg.result;
            }
        }
        return s(8, hx.a.V0());
    }

    @JvmStatic
    public static final void v() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(null, 478575321878570L).isSupported) {
            if (h.c()) {
                if (a2.f106038e) {
                    a2.D("FeeQualityLimitedUtils", "recordNeedRecoveryQuality disableViperRecovery");
                }
            } else {
                if (com.kugou.framework.musicfees.feevoicead.b.M().N() == -1) {
                    com.kugou.framework.musicfees.feevoicead.b.M().S(SettingPrefs.N0().I1());
                }
                if (com.kugou.framework.musicfees.feevoicead.b.M().O() == -1) {
                    com.kugou.framework.musicfees.feevoicead.b.M().T(SettingPrefs.N0().L1());
                }
            }
        }
    }

    private final void w() {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 478553847041581L).isSupported) {
            try {
                IVipFeeInterface iVipFeeInterface = (IVipFeeInterface) oa0.a.b().d(IVipFeeInterface.class);
                if (iVipFeeInterface != null) {
                    iVipFeeInterface.a();
                }
            } catch (Exception e11) {
                com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "resetInitQualitySetting e:" + Log.getStackTraceString(e11));
            }
        }
    }

    @JvmStatic
    public static final void x(@NotNull SongQuality quality) {
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy1Arg(quality, null, 478579616845867L).isSupported) {
            k.g(quality, "quality");
            l.T().a0(16, 0);
        }
    }

    private final void y(int type, long userid, com.kugou.framework.musicfees.dolby.entity.a qualityLimitedInfo) {
        String json;
        if (SwordSwitches.switches5 == null || !SwordProxy.proxy3Arg(Integer.valueOf(type), Long.valueOf(userid), qualityLimitedInfo, this, 478528077237295L).isSupported) {
            if (qualityLimitedInfo != null) {
                json = new Gson().toJson(qualityLimitedInfo);
                k.f(json, "toJson(...)");
            } else {
                json = "";
            }
            if (type == 2) {
                l.T().c0(userid, json);
            } else {
                l.T().d0(userid, type, json);
            }
        }
    }

    @JvmStatic
    public static final boolean z(@NotNull IFeeQualityUseInterface useInterface) {
        if (SwordSwitches.switches5 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(useInterface, null, 478609681617450L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        k.g(useInterface, "useInterface");
        com.kugou.framework.musicfees.dolby.entity.a aVarQ = q();
        if (aVarQ == null || !aVarQ.a()) {
            return false;
        }
        C(aVarQ, hx.a.V0(), useInterface);
        return true;
    }

    public final void u() {
        List<m90.b.a.C3791b> listC;
        List<m90.b.a.C3790a> listB;
        if ((SwordSwitches.switches5 == null || !SwordProxy.proxy0Arg(this, 478510897368107L).isSupported) && hx.a.b2()) {
            boolean z11 = true;
            if (hx.a.A2()) {
                com.kugou.framework.musicfees.feevoicead.b.M().R(true);
                return;
            }
            try {
                long jV0 = hx.a.V0();
                m90.b bVarA = m90.a.INSTANCE.a(jV0);
                HashMap map = new HashMap();
                if (bVarA == null || bVarA.getStatus() != 1 || bVarA.a() == null) {
                    z11 = false;
                } else {
                    SparseArray sparseArray = new SparseArray();
                    SparseArray sparseArray2 = new SparseArray();
                    m90.b.a aVarA = bVarA.a();
                    if (aVarA != null && (listB = aVarA.b()) != null) {
                        for (m90.b.a.C3790a c3790a : listB) {
                            sparseArray.put(c3790a.b(), c3790a);
                        }
                    }
                    m90.b.a aVarA2 = bVarA.a();
                    if (aVarA2 != null && (listC = aVarA2.c()) != null) {
                        for (m90.b.a.C3791b c3791b : listC) {
                            sparseArray2.put(c3791b.e(), c3791b);
                        }
                    }
                    m90.b.a aVarA3 = bVarA.a();
                    k.d(aVarA3);
                    String strA = aVarA3.a();
                    for (int i11 : privilegeLimitedTypeList) {
                    }
                }
                com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "queryLimited net result privilegeLimitedInfo:" + map);
                for (Map.Entry entry : map.entrySet()) {
                    INSTANCE.A(((Number) entry.getKey()).intValue(), jV0, z11, (com.kugou.framework.musicfees.dolby.entity.a) entry.getValue());
                }
            } catch (Exception e11) {
                com.kugou.common.musicfees.framework.utils.a.e("FeeQualityLimitedUtils", "queryLimited e:" + Log.getStackTraceString(e11));
            }
        }
    }
}
