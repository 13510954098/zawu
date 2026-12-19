package da0;

import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.kuqun.player.KuqunQuality;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.utils.r4;
import com.kugou.common.utils.t2;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.SettingPrefs;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;

/* JADX INFO: loaded from: classes4.dex */
public class m {
    public static int a(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 527520768376886L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        if (i11 == SongQuality.QUALITY_VIPER_MASTERTAPE.getType() && !i()) {
            SongQuality songQuality = SongQuality.QUALITY_HIFI_HIGH;
            if (!h.n(songQuality.getType())) {
                songQuality = SongQuality.QUALITY_HIGHEST;
            }
            i11 = songQuality.getType();
        }
        if (i11 != SongQuality.QUALITY_HIFI_HIGH.getType() || g()) {
            return i11;
        }
        SongQuality songQuality2 = SongQuality.QUALITY_SUPER;
        if (!h.n(songQuality2.getType())) {
            songQuality2 = SongQuality.QUALITY_HIGHEST;
        }
        return songQuality2.getType();
    }

    public static String b() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 527525063344183L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return g() ? "开概念版VIP，享Hires、无损等好音质" : "开概念版VIP，享无损、高品等好音质";
    }

    public static int c() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 527533653279281L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return g() ? R.drawable.img_tagofsong_hires : R.drawable.img_tagofsong_sq;
    }

    public static String d() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 527529358311984L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return g() ? "Hires" : "无损";
    }

    public static int e() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 527542243213875L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return i() ? R.drawable.kg_ic_audio_item_viper_mastertape_mark : R.drawable.img_tagofsong_sq;
    }

    public static String f() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 527537948246578L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return i() ? "蝰蛇母带" : "无损";
    }

    public static boolean g() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 527512178442292L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        return com.kugou.common.config.n.H().i(KGConfigKeys.f35990jq, false);
    }

    private static boolean h(boolean z11, int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Boolean.valueOf(z11), Integer.valueOf(i11), null, 527507883474995L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (i11 == SongQuality.QUALITY_LOW.getType()) {
            return !z11;
        }
        return i11 == SongQuality.QUALITY_STANDARD.getType() || i11 == SongQuality.QUALITY_HIGHEST.getType() || i11 == SongQuality.QUALITY_SUPER.getType() || i11 == SongQuality.QUALITY_HIFI_HIGH.getType() || i11 == SongQuality.QUALITY_VIPER_MASTERTAPE.getType();
    }

    public static boolean i() {
        if (SwordSwitches.switches6 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 527516473409589L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    public static void j(int i11) {
        boolean z11;
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 527503588507698L).isSupported) && h(t2.D(KGCommonApplication.getContext()), i11)) {
            int iL1 = SettingPrefs.N0().L1();
            boolean z12 = true;
            if (iL1 != i11) {
                SettingPrefs.N0().P5(i11, false);
                com.kugou.framework.service.util.n.d("quality", "processGlobalSettings: " + iL1 + ", " + i11);
                z11 = true;
            } else {
                z11 = false;
            }
            if (SettingPrefs.N0().I1() != i11) {
                SettingPrefs.N0().K5(i11, false);
                com.kugou.framework.service.util.n.d("quality", "processGlobalSettings： " + iL1 + ", " + i11);
            } else {
                z12 = z11;
            }
            if (z12) {
                com.kugou.common.useraccount.settingcloud.c.e();
            }
        }
    }

    public static void k(int i11, int i12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), Integer.valueOf(i12), null, 527546538181172L).isSupported) {
            if (i12 == 0) {
                SettingPrefs.N0().J5(i11);
                SettingPrefs.N0().C4(true);
            } else if (i12 == 1) {
                SettingPrefs.N0().O5(i11);
            } else if (i12 == 2) {
                SettingPrefs.N0().M5(i11);
            }
            uv.b.sendBroadcast(new Intent("com.kugou.android.action.online_listen_quality_set_sucess"));
        }
    }

    public static boolean l(String str, int i11, boolean z11, boolean z12) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy4Arg = SwordProxy.proxy4Arg(str, Integer.valueOf(i11), Boolean.valueOf(z11), Boolean.valueOf(z12), null, 527499293540401L);
            if (swordProxyResultProxy4Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy4Arg.result).booleanValue();
            }
        }
        if (i11 == SongQuality.QUALITY_HIFI_HIGH.getType() || i11 == SongQuality.QUALITY_VIPER_MASTERTAPE.getType()) {
            com.kugou.framework.musicfees.dolby.b.c(i11);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!PlaybackServiceUtil.X2()) {
            com.kugou.common.log.c.c("quality", "switchMusicQuality: " + i11);
            PlaybackServiceUtil.l7(str, i11, z12);
        } else {
            if (PlaybackServiceUtil.r1()) {
                r4.y(KGCommonApplication.getContext(), "主播直播中，您暂时无法切换音质");
                return false;
            }
            KuqunQuality kuqunQuality = new KuqunQuality();
            kuqunQuality.setKuqunId(PlaybackServiceUtil.E0());
            kuqunQuality.setNormalHash(PlaybackServiceUtil.a1());
            kuqunQuality.setTargetHash(str);
            kuqunQuality.setQuality(i11);
            PlaybackServiceUtil.t(kuqunQuality);
        }
        if (!z11) {
            return true;
        }
        j(i11);
        return true;
    }
}
