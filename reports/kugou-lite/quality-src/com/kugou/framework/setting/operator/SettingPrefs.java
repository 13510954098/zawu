package com.kugou.framework.setting.operator;

import android.text.TextUtils;
import com.huawei.updatesdk.service.otaupdate.UpdateKey;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.app.crossplatform.bean.Type;
import com.kugou.android.app.player.utils.AvatarUtils;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.exceptionreport.ERM;
import com.kugou.common.useraccount.settingcloud.KGYouthSoundQualityCloud;
import com.kugou.common.utils.a2;
import com.kugou.framework.lyric.loader.language.Language;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.vectorlayout.vnutil.constant.VLConstants;
import java.util.ArrayList;
import java.util.List;
import ob0.e0;

/* JADX INFO: loaded from: classes13.dex */
public class SettingPrefs extends com.kugou.common.preferences.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static volatile SettingPrefs f117570e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f117571d;

    public interface AlbumSortType {
    }

    public interface FolderSortType {
    }

    public interface HistoryListSortType {
    }

    public interface Keys {
    }

    public interface MusicSortType {
    }

    public interface ShowViewType {
    }

    public interface SingerSortType {
    }

    public interface UserMobileBoundSignal {
    }

    private SettingPrefs(String str) {
        super(str);
    }

    public static synchronized SettingPrefs N0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 549674210019892L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (SettingPrefs) swordProxyResultProxy0Arg.result;
            }
        }
        if (f117570e == null) {
            f117570e = new SettingPrefs(Type.setting);
        }
        return f117570e;
    }

    private int Q(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550975585130035L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        if (!w2()) {
            K5(t("play_2g_quality", i11), false);
        }
        int iT = t(x1(), i11);
        if (iT == SongQuality.QUALITY_LOW.getType() && com.kugou.common.config.n.H().l(KGConfigKeys.f36303t) != 1) {
            SongQuality songQuality = SongQuality.QUALITY_STANDARD;
            K5(songQuality.getType(), false);
            iT = songQuality.getType();
        }
        if (!p00.a.a(iT)) {
            return iT;
        }
        com.kugou.common.log.c.c("quality", "get2GQuality，开关关闭，降音质");
        return SongQuality.QUALITY_STANDARD.getType();
    }

    private String R0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551014239836212L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return hx.a.V0() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + "autodownload_wifi_quality";
    }

    public static boolean l3(List<Language> list, Language[] languageArr) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(list, languageArr, null, 549751519432246L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (languageArr == null || list == null) {
            return false;
        }
        for (Language language : languageArr) {
            if (!list.contains(language)) {
                return false;
            }
        }
        return true;
    }

    private String m3(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550889685782583L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return i11 != 2 ? "CONTRIBUTION_FILL_LAST_ONE" : "CONTRIBUTION_FILL_LAST_ONE_AI";
    }

    public long A0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552727931812915L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("key_last_fix_mix_id_time", 0L);
    }

    public boolean A1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551516751017521L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return N0().o("playlist_song_has_update", false);
    }

    public boolean A2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552319909913652L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("has_total_match_album_info", false);
    }

    public boolean A3(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550906865652275L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("APP_NOTICE_VERSION", i11);
    }

    public void A4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552500298542646L).isSupported) {
            B("key_is_fix_mix_id_for_894", z11);
        }
    }

    public void A5() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 550949815325749L).isSupported) {
            B("has_set_play_2g_quality_with_user_id", true);
        }
    }

    public boolean A6(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550108001723441L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("app_showing_which_view", i11);
    }

    public int B0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550189606103092L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        int iT = t("local_audio_folder_sort_type_key", 17);
        if (iT == 16) {
            return 17;
        }
        return iT;
    }

    public int B1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549742929497652L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("play_num", 0);
    }

    public boolean B2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552040737035315L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("has_update_old_comments_msg_in_db", false);
    }

    public void B3(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551589765462578L).isSupported) {
            N0().B("ACTION_AUDIO_IDENTIFY_SHOW_PLAYER_FRAGMENT", z11);
        }
    }

    public void B4() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 551052894542389L).isSupported) {
            B("has_long_click_share_lyric", true);
        }
    }

    public void B5(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 552556133118515L).isSupported) {
            G("key_play_kpi_session", str);
        }
    }

    public boolean B6(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550163836298806L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("local_audio_singer_sort_type_key", i11);
    }

    public boolean C0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549949087930932L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("flow_moment_follow_tips_shown", false);
    }

    public boolean C1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552148111219252L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("playqueue_cover", false);
    }

    public boolean C2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551594060429875L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return N0().o("ACTION_AUDIO_IDENTIFY_SHOW_PLAYER_FRAGMENT", false);
    }

    public boolean C3(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551173153628721L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("is_auto_scan_interrputed", z11);
    }

    public boolean C4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550936930423858L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("has_manual_switch_2g_play_quality", z11);
    }

    public boolean C5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 549747224464949L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("play_num", i11);
    }

    public void C6(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550206785972784L).isSupported) {
            F("local_sort_statistic_state_send", j11);
        }
    }

    public String D0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551203218400304L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("key_free_listen_userauthorization" + hx.a.V0(), "");
    }

    public String D1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551022829770806L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return hx.a.V0() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + "play_wifi_quality";
    }

    public boolean D2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551168858661424L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("is_auto_scan_interrputed", false);
    }

    public void D3(AvatarUtils.AvatarType avatarType) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(avatarType, this, 550915455586869L).isSupported) {
            E("show_album_screen_avatar_dft", avatarType.ordinal());
        }
    }

    public void D4() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 552856780833841L).isSupported) {
            B("key_has_migrate_old_history_queue", true);
        }
    }

    public void D5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552152406186549L).isSupported) {
            B("playqueue_cover", z11);
        }
    }

    public boolean D6(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550155246364212L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("local_audio_sort_type_key", i11);
    }

    public int E0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551091549248566L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        if (i11 == 2) {
            return t("play_mode_twolines_frequency", 0);
        }
        return i11 == 1 ? t("play_mode_multilines_frequency", 0) : t("play_mode_fullscreen_frequency", 0);
    }

    public int E1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550034987278384L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("app_play_lyric_type_new3", 2);
    }

    public boolean E2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550558973296178L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("check_oaid_new_install", true);
    }

    public void E3(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550327045058612L).isSupported) {
            E("buy_group_arrow_status", i11);
        }
    }

    public boolean E4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550223965841972L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("local_audio_folder_has_set_custom_sort", z11);
    }

    public void E5() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 550958405260343L).isSupported) {
            B("has_set_play_wifi_quality_with_user_id", true);
        }
    }

    public void E6(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 550258325580852L).isSupported) {
            G("last_splash_show_time", str);
        }
    }

    public boolean F0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551332067420726L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("show_goole_play_comment", false);
    }

    public int F1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550043577212978L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("version_code", -1);
    }

    public boolean F2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550550383361584L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("check_restore_scene_new_install", true);
    }

    public void F3(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552268370305584L).isSupported) {
            B("can_show_big_follow_all_view", z11);
        }
    }

    public void F4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552526068346932L).isSupported) {
            B("key_is_show_local_singer_focus_hint", z11);
        }
    }

    public boolean F5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550039282245681L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("app_play_lyric_type_new3", i11);
    }

    public boolean F6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552753701617201L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("STUDY_ROOM_STRICT_MODE", z11);
    }

    public int G0(String str) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 549837418779698L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        return t(str, 0);
    }

    public String G1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550365699764789L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("key_ostar_q16", "");
    }

    public boolean G2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550314160156721L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("cloudlist.is.login.tips", true);
    }

    public boolean G3(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551860348406321L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("IS_SHOW_CHANNEL_CREATE" + hx.a.V0(), z11);
    }

    public void G4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551830283634738L).isSupported) {
            B("has_show_low_memory_tip", z11);
        }
    }

    public boolean G5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550047872180275L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("version_code", i11);
    }

    public void G6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551469506376246L).isSupported) {
            B("user_super_man_dialog_showed", z11);
        }
    }

    public boolean H0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552762291551795L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_check_album_id_time", false);
    }

    public String H1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550374289699383L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("key_ostar_q36", "");
    }

    public boolean H2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551654189973041L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("is_cover", false);
    }

    public void H3(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552732226780212L).isSupported) {
            F("key_check_album_id_time", j11);
        }
    }

    public boolean H4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550571858198069L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isHasShowYoungModeDelayCheck", z11);
    }

    public void H5(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 550361404797492L).isSupported) {
            G("key_ostar_q16", str);
        }
    }

    public boolean H6(int i11, long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), Long.valueOf(j11), this, 551082959313972L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (i11 == 2) {
            return F("play_mode_twolines_time", j11);
        }
        return i11 == 1 ? F("play_mode_multilines_time", j11) : F("play_mode_fullscreen_time", j11);
    }

    public boolean I0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552547543183921L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_is_fix_lcoal_music_name_for_num_suffix", false);
    }

    public int I1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550971290162738L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        int iL = com.kugou.common.config.n.H().l(KGConfigKeys.f36481y7);
        if (a2.f106038e) {
            a2.i("lzm", "upgradeQualitySwitch: " + iL);
        }
        if ((iL != 0 && iL != 1) || t2()) {
            return Q(SongQuality.QUALITY_LOW.getType());
        }
        if (com.kugou.common.config.n.H().l(KGConfigKeys.f36303t) != 1) {
            return Q(SongQuality.QUALITY_STANDARD.getType());
        }
        boolean z11 = iL == 1;
        if (!w2()) {
            K5(t("play_2g_quality", (z11 ? SongQuality.QUALITY_STANDARD : SongQuality.QUALITY_LOW).getType()), false);
        }
        int iT = t(x1(), (z11 ? SongQuality.QUALITY_STANDARD : SongQuality.QUALITY_LOW).getType());
        if (z11) {
            return iT == SongQuality.QUALITY_LOW.getType() ? SongQuality.QUALITY_STANDARD.getType() : iT;
        }
        return iT == SongQuality.QUALITY_STANDARD.getType() ? SongQuality.QUALITY_LOW.getType() : iT;
    }

    public boolean I2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551705729581109L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("is_enable_ugc_upload_copyright", false);
    }

    public boolean I3(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550563268263475L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("check_oaid_new_install", z11);
    }

    public void I4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552324204880949L).isSupported) {
            B("has_total_match_album_info", z11);
        }
    }

    public void I5(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 550369994732086L).isSupported) {
            G("key_ostar_q36", str);
        }
    }

    public boolean I6(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550073641984561L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("hide_item_for_game", i11);
    }

    public boolean J0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552504593509943L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_is_fix_mix_id_for_894", false);
    }

    public int J1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550984175064629L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return I1();
    }

    public boolean J2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552483118673458L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_is_filter_by_file_length", true);
    }

    public boolean J3(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550554678328881L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("check_restore_scene_new_install", z11);
    }

    public void J4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551916182981686L).isSupported) {
            B("is_oprate_viper_eq", z11);
        }
    }

    public boolean J5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550962700228144L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return K5(i11, true);
    }

    public boolean J6(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550065052049463L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("hide_item_for_market", i11);
    }

    public boolean K0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551834578602035L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("has_show_low_memory_tip", false);
    }

    public int K1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551009944868915L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t(R0(), SongQuality.QUALITY_STANDARD.getType());
    }

    public boolean K2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550516023622704L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isFirstStart", true);
    }

    public void K3(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550335634993206L).isSupported) {
            E("cloud_disk_arrow_status", i11);
        }
    }

    public boolean K4(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550013512441395L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("installDate", j11);
    }

    public boolean K5(int i11, boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), Boolean.valueOf(z11), this, 550966995195441L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        A5();
        com.kugou.framework.service.util.n.d("quality", "setQuality2GPlay: " + i11);
        boolean zE = E(x1(), i11);
        if (z11 && com.kugou.common.useraccount.settingcloud.c.b(hx.a.V0(), "sound_quality")) {
            KGYouthSoundQualityCloud uploadSoundQuality = KGYouthSoundQualityCloud.getUploadSoundQuality();
            int iTransToCloudQuality = KGYouthSoundQualityCloud.transToCloudQuality(i11);
            if (uploadSoundQuality != null) {
                uploadSoundQuality.setC_noWifiQuality(iTransToCloudQuality);
            }
            com.kugou.common.useraccount.settingcloud.c.f(uploadSoundQuality, true);
        }
        return zE;
    }

    public boolean K6(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550580448132663L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("todayUseDate", j11);
    }

    public long L0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550009217474098L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("installDate", 0L);
    }

    public int L1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550997059967024L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        if (!x2()) {
            P5(t("play_wifi_quality", SongQuality.QUALITY_STANDARD.getType()), false);
        }
        String strD1 = D1();
        SongQuality songQuality = SongQuality.QUALITY_STANDARD;
        int iT = t(strD1, songQuality.getType());
        if (!p00.a.a(iT)) {
            return iT;
        }
        com.kugou.common.log.c.c("quality", "getQualityWIFIPlay，开关关闭，降音质");
        return songQuality.getType();
    }

    public boolean L2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551160268726326L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("fixed_songs_artist_name_lite", false);
    }

    public void L3(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550318455124018L).isSupported) {
            E("cloud_group_arrow_status", i11);
        }
    }

    public boolean L4(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 549961972832823L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E(UpdateKey.MARKET_INSTALL_TYPE, i11);
    }

    public boolean L5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550979880097332L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("play_3g_quality", i11);
    }

    public void L6(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 551460916441652L).isSupported) {
            F("TOPIC_REFRESH_TIME", j11);
        }
    }

    public void M() {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 549824533877303L).isSupported) && !Z2()) {
            C5(B1() + 1);
        }
    }

    public int M0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549957677865526L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t(UpdateKey.MARKET_INSTALL_TYPE, 0);
    }

    public int M1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549717159693366L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("save_recent_num", 0);
    }

    public boolean M2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550567563230772L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isHasShowYoungModeDelayCheck", false);
    }

    public boolean M3(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550309865189424L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("cloudlist.is.login.tips", z11);
    }

    public void M4(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552878255670326L).isSupported) {
            B("key_invite_dialog_has_show" + j11, true);
        }
    }

    public boolean M5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551001354934321L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return N5(i11, true);
    }

    public void M6(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 549983447669812L).isSupported) {
            G("KEY_TRACK_ERROR_MIXID", str);
        }
    }

    public void N() {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 549863188583984L).isSupported) && !Z2()) {
            X5(T1() + 1);
        }
    }

    public long N1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551250463041075L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("key_save_musiccloud_upload_click_time_in_download_manager", 0L);
    }

    public boolean N2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550666347480115L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        long jW = w("ringtone_user_vailtime", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        return jCurrentTimeMillis > jW && (jCurrentTimeMillis - jW) / 86400000 <= 30;
    }

    public boolean N3(int i11, String str) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), str, this, 550898275717681L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        return G(m3(i11), str);
    }

    public void N4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551701434613812L).isSupported) {
            B("is_enable_ugc_upload_copyright", z11);
        }
    }

    public boolean N5(int i11, boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), Boolean.valueOf(z11), this, 551005649901618L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        com.kugou.framework.service.util.n.d("quality", "setQualityWIFIAutoDownload: " + i11);
        boolean zE = E(R0(), i11);
        if (z11 && com.kugou.common.useraccount.settingcloud.c.b(hx.a.V0(), "sound_quality")) {
            KGYouthSoundQualityCloud uploadSoundQuality = KGYouthSoundQualityCloud.getUploadSoundQuality();
            int iTransToCloudQuality = KGYouthSoundQualityCloud.transToCloudQuality(i11);
            if (uploadSoundQuality != null) {
                uploadSoundQuality.setC_autodownWifiQuality(iTransToCloudQuality);
            }
            com.kugou.common.useraccount.settingcloud.c.f(uploadSoundQuality, true);
        }
        return zE;
    }

    public void N6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551692844679218L).isSupported) {
            B("ugc_frist_upload", z11);
        }
    }

    public void O() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 550679232382006L).isSupported) {
            G("new_add_kgsong", " ");
        }
    }

    public boolean O0(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552882550637623L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return o("key_invite_dialog_has_show" + j11, false);
    }

    public long O1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551241873106481L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("key_save_musiccloud_upload_click_time", 0L);
    }

    public boolean O2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552465938803766L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o(hx.a.V0() + "showed_meet_by_accident_user_info_guider", false);
    }

    public void O3(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551649895005744L).isSupported) {
            B("is_cover", z11);
        }
    }

    public boolean O4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550215375907378L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("local_audio_sort_is_first_custom_sort", z11);
    }

    public boolean O5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550988470031926L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return P5(i11, true);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    /* JADX WARN: Code duplicated, block: B:38:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x0067, please report this as an issue */
    public void O6(String str) {
        Exception e11;
        int i11;
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 549858893616183L).isSupported) {
            String strY = y("used_update_playlist_cover_pic_accounts", "");
            int i12 = 0;
            try {
                if (!TextUtils.isEmpty(strY)) {
                    String[] strArrSplit = strY.split(String.valueOf((char) 7));
                    int length = strArrSplit.length;
                    i11 = 0;
                    while (i12 < length) {
                        try {
                            String str2 = strArrSplit[i12];
                            if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                                i11 = 1;
                            }
                            i12++;
                        } catch (Exception e12) {
                            e11 = e12;
                            if (a2.f106038e) {
                                a2.m("zzm", "getUsedUpdateAccounts:" + e11.toString());
                            }
                            i12 = i11;
                            if (i12 == 0) {
                                StringBuilder sb2 = new StringBuilder(strY);
                                sb2.append(str);
                                sb2.append(String.valueOf((char) 7));
                                G("used_update_playlist_cover_pic_accounts", sb2.toString());
                                a2.m("zzm", "保存在本地的账号值：" + sb2.toString());
                            }
                        }
                    }
                    i12 = i11;
                }
            } catch (Exception e13) {
                e11 = e13;
                i11 = 0;
            }
            if (i12 == 0) {
                StringBuilder sb3 = new StringBuilder(strY);
                sb3.append(str);
                sb3.append(String.valueOf((char) 7));
                G("used_update_playlist_cover_pic_accounts", sb3.toString());
                a2.m("zzm", "保存在本地的账号值：" + sb3.toString());
            }
        }
    }

    public boolean P() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551525340952115L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return N0().k("playlist_song_has_update");
    }

    public boolean P0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550219670874675L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("local_audio_sort_is_first_custom_sort", true);
    }

    public long P1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552066506839601L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("INSTALL_APPS_UPDATE_TIME_KEY", 0L);
    }

    public boolean P2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551430851670069L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("mv_recommand_list_state", true);
    }

    public boolean P3(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 549888958387766L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("coverNewInstallDate", j11);
    }

    public boolean P4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550232555776566L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("local_audio_sort_is_first_play_count_sort", z11);
    }

    public boolean P5(int i11, boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), Boolean.valueOf(z11), this, 550992764999223L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        com.kugou.framework.service.util.n.d("quality", "setQualityWIFIPlay: " + i11);
        E5();
        boolean zE = E(D1(), i11);
        if (z11 && com.kugou.common.useraccount.settingcloud.c.b(hx.a.V0(), "sound_quality")) {
            KGYouthSoundQualityCloud uploadSoundQuality = KGYouthSoundQualityCloud.getUploadSoundQuality();
            int iTransToCloudQuality = KGYouthSoundQualityCloud.transToCloudQuality(i11);
            if (uploadSoundQuality != null) {
                uploadSoundQuality.setC_WifiQuality(iTransToCloudQuality);
            }
            com.kugou.common.useraccount.settingcloud.c.f(uploadSoundQuality, true);
        }
        return zE;
    }

    public void P6(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552380039456818L).isSupported) {
            F("user_center_get_bg_time" + hx.a.V0(), j11);
        }
    }

    public boolean Q0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552818126127664L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_is_lyric_single_line", true);
    }

    public String Q1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552075096774195L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("INSTALL_PACKAGE_NAMES_MD5", "");
    }

    public String Q2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549940497996338L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("need_upload_feedback_files", "");
    }

    public boolean Q3(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 549897548322864L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("coverInstallDateTemp", j11);
    }

    public void Q4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552822421094961L).isSupported) {
            B("key_is_lyric_single_line", z11);
        }
    }

    public boolean Q5(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550546088393783L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isReallyNewInstallWithChcek", z11);
    }

    public void Q6(long j11, long j12) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Long.valueOf(j11), Long.valueOf(j12), this, 551778744026166L).isSupported) {
            F(String.format("%s%d", "user_identity_uploaded_uid_", Long.valueOf(j11)), j12);
        }
    }

    public int R() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550348519895601L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("ai_group_arrow_status", 0);
    }

    public String R1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550503138720309L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("result_cancel_paths", "");
    }

    public boolean R2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550533203491892L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isNewInstall", true);
    }

    public void R3(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552517478412338L).isSupported) {
            F("key_cover_pre_version", j11);
        }
    }

    public boolean R4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550301275254326L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("local_net_playlist_merged", z11);
    }

    public boolean R5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 549721454660663L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("save_recent_num", i11);
    }

    public void R6(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551658484940338L).isSupported) {
            E("user_is_star", i11);
        }
    }

    public long S() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549867483551281L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("activeDate", 0L);
    }

    public long S0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552006377296435L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("last_clear_fee_data_time", 0L);
    }

    public int S1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551396491931189L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("VOLUME_SAVED_SIZE", 0);
    }

    public boolean S2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551130203954743L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("is_open_onekeyincrease_volumn", false);
    }

    public void S3(int i11, long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Integer.valueOf(i11), Long.valueOf(j11), this, 549687094921783L).isSupported) {
            E("current_discovery_play_list_id", i11);
            F("current_discovery_play_list_user_id", j11);
        }
    }

    public void S4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551370722126903L).isSupported) {
            B("show_vip_speed_download_off_dialog", z11);
        }
    }

    public void S5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552869665735732L).isSupported) {
            B("key_has_report_huawei_track_info", z11);
        }
    }

    public boolean S6() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550881095847989L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("SHOW_FAV_FM_NEXT_SONG_GUIDE", true);
    }

    public int T() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550185311135795L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("local_audio_album_sort_type_key", 11);
    }

    public int T0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550640577675829L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("last_message_push_content_id", 0);
    }

    public int T1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549828828845104L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("search_num", 0);
    }

    public boolean T2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550305570221623L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("local_net_playlist_merged", false);
    }

    public void T3(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551735794352692L).isSupported) {
            E("current_localaudio_size", i11);
        }
    }

    public void T4(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552010672263732L).isSupported) {
            F("last_clear_fee_data_time", j11);
        }
    }

    public void T5(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552062211872304L).isSupported) {
            F("INSTALL_APPS_UPDATE_TIME_KEY", j11);
        }
    }

    public boolean T6() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550464484014132L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("IDENTIFY_LYRIC_SEARCH_TIP", true);
    }

    public int U() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550902570684978L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("APP_NOTICE_VERSION", -1);
    }

    public long U0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552569018020406L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("key_last_report_intelligent_match_time", 0L);
    }

    public String U1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551602650364469L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("send_music_alarm_statistics_date", "2015-06-09");
    }

    public boolean U2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550541793426486L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isReallyNewInstallWithChcek", false);
    }

    public boolean U3(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 549682799954486L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("current_play_list", j11);
    }

    public void U4(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552573312987703L).isSupported) {
            F("key_last_report_intelligent_match_time", j11);
        }
    }

    public void U5(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 552070801806898L).isSupported) {
            G("INSTALL_PACKAGE_NAMES_MD5", str);
        }
    }

    public boolean U6() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550855326043703L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("SHOW_PLAYER_GUIDE", true);
    }

    public AvatarUtils.AvatarType V() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550911160619572L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (AvatarUtils.AvatarType) swordProxyResultProxy0Arg.result;
            }
        }
        return AvatarUtils.a(t("show_album_screen_avatar_dft", AvatarUtils.AvatarType.Album.ordinal()));
    }

    public long V0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551611240299063L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("show_vip_bar_time", 0L);
    }

    public int V1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552255485403189L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("key_share_to_wx_type", 0);
    }

    public boolean V2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550387174601778L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isSend30DaysAliveRecord", false);
    }

    public void V3(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552092276643383L).isSupported) {
            B("DATA_COLLECT_APP_IS_RESUME", z11);
        }
    }

    public void V4(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551413671800881L).isSupported) {
            E("last_update_mv_quality", i11);
        }
    }

    public boolean V5(String str) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 550498843753012L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return G("result_cancel_paths", str);
    }

    public int V6() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550872505913395L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("SHOW_PLAYER_REC_GUIDE", 0);
    }

    public int W() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550331340025909L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("buy_group_arrow_status", 0);
    }

    public int W0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551417966768178L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("last_update_mv_quality", -1);
    }

    public boolean W1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552234010566704L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_share_lyric_showed_make_counter_sign_tip", false);
    }

    public boolean W2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550395764536372L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isSend7DaysAliveRecord", false);
    }

    public void W3(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552087981676086L).isSupported) {
            F("DATA_COLLECT_APP_RESUME_POINT_TIME", j11);
        }
    }

    public void W4(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 551478096311344L).isSupported) {
            F("last_update_privilege_time" + hx.a.V0(), j11);
        }
    }

    public void W5(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551400786898486L).isSupported) {
            E("VOLUME_SAVED_SIZE", i11);
        }
    }

    public boolean W6() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552749406649904L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("STUDY_ROOM_STRICT_MODE", false);
    }

    public boolean X() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552272665272881L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("can_show_big_follow_all_view", true);
    }

    public long X0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551473801343543L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("last_update_privilege_time" + hx.a.V0(), 0L);
    }

    public boolean X1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552225420631606L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_share_lyric_showed_make_video_tip", false);
    }

    public boolean X2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550404354470966L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isSend90DaysAliveRecord", false);
    }

    public void X3(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552079391741492L).isSupported) {
            F("DATA_COLLECT_SAVE_LIVE_POINT", j11);
        }
    }

    public void X4(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 552835305996852L).isSupported) {
            E("KEY_LASTUSE_EMOJIGROUP_INDEX", i11);
        }
    }

    public boolean X5(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 549833123812401L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("search_num", i11);
    }

    public long Y() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552736521747509L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("key_check_album_id_time", 0L);
    }

    public int Y0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552839600964149L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("KEY_LASTUSE_EMOJIGROUP_INDEX", 0);
    }

    public String Y1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549927613093943L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("show_myassets", "");
    }

    public boolean Y2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550412944406064L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isSendActiveRecord", false);
    }

    public void Y3(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 551031419705904L).isSupported) {
            G(hx.a.V0() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + "definemine_setting", str);
        }
    }

    public void Y4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552715046911024L).isSupported) {
            B("key_local_music_del_file_tip_check", z11);
        }
    }

    public boolean Y5(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550391469569075L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isSend30DaysAliveRecord", z11);
    }

    public long Z() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552642032465463L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("close_playlist_rec_time", 0L);
    }

    public boolean Z0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552719341878321L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_local_music_del_file_tip_check", false);
    }

    public boolean Z1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550125181592629L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("pendant_self_show_guide", false);
    }

    public boolean Z2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550421534340658L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isSendDeepActiveRecord", false);
    }

    public void Z3(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 552831011029555L).isSupported) {
            E("key_desk_lyric_alpha_value", i11);
        }
    }

    public void Z4(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551727204418098L).isSupported) {
            E("last_localmusic_num", i11);
        }
    }

    public boolean Z5(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550400059503669L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isSend7DaysAliveRecord", z11);
    }

    public int a0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550339929960503L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("cloud_disk_arrow_status", 0);
    }

    public int a1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551731499385395L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("last_localmusic_num", -1);
    }

    public boolean a2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552216830697012L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_share_lyric_showed_normal_tip", false);
    }

    public boolean a3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550447304144944L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("isSendNewInstallRecord", false);
    }

    public boolean a4(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 549919023159349L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("dialog_update_pop_date", j11);
    }

    public void a5(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550249735646258L).isSupported) {
            F("localmusic_num_statistics_state_send", j11);
        }
    }

    public boolean a6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550408649438263L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isSend90DaysAliveRecord", z11);
    }

    public int b0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550322750091315L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("cloud_group_arrow_status", 2);
    }

    public long b1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550254030613555L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("localmusic_num_statistics_state_send", 0L);
    }

    public long b2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552208240762418L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("key_share_lyric_showed_guided_anmi", 0L);
    }

    public boolean b3() {
        if (SwordSwitches.switches6 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551362132192309L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    public boolean b4(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 549712864726069L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("save_downloaded_num", i11);
    }

    public void b5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 549794469106224L).isSupported) {
            B("player_lyric_chinese_type", z11);
        }
    }

    public boolean b6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550417239373361L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isSendActiveRecord", z11);
    }

    public String c0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550893980750384L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        return y(m3(i11), "");
    }

    public int c1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549992037604406L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        int iT = t("local_search_mode", 2);
        if (iT == 1 || iT == 2) {
            return iT;
        }
        ERM.a().b(11663416, 1, "" + iT);
        return 2;
    }

    public boolean c2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552199650827824L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_share_lyric_showed_guided_new", false);
    }

    public boolean c3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551233283171383L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("keys_musiccloud_uploading_tips", false);
    }

    public void c4(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550241145711664L).isSupported) {
            F("downloading_num_statistics_state_send", j11);
        }
    }

    public void c5(List<Language> list, Language language) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(list, language, this, 549760109367344L).isSupported) {
            if (list != null && list.size() == 3 && l3(list, new Language[]{Language.Transliteration, Language.Chinese})) {
                E("player_lyric_multi_type_transliteration_chinese", language.ordinal());
            } else {
                E("player_lyric_multi_type", language.ordinal());
            }
        }
    }

    public boolean c6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550425829307955L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isSendDeepActiveRecord", z11);
    }

    public long d0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549893253355063L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("coverInstallDateTemp", 0L);
    }

    public boolean d1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549790174138423L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("player_lyric_chinese_type", false);
    }

    public int d2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550176721201201L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("local_audio_singer_sort_type_key", 8);
    }

    public boolean d3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551147383824435L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("is_show_onekeyincrease_volumn_dialog", true);
    }

    public void d4(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 551138793889841L).isSupported) {
            F("open_onekeyincrease_volumn_timestamp", System.currentTimeMillis());
        }
    }

    public void d5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 549803059040818L).isSupported) {
            B("player_lyric_translate_type", z11);
        }
    }

    public void d6(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 551598355397172L).isSupported) {
            G("send_music_alarm_statistics_date", str);
        }
    }

    public int e0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551740089319989L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("current_localaudio_size", -1);
    }

    public Language e1(List<Language> list) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(list, this, 549755814399543L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (Language) swordProxyResultProxy1Arg.result;
            }
        }
        return Language.valuesCustom()[(list != null && list.size() == 3 && l3(list, new Language[]{Language.Transliteration, Language.Chinese})) ? t("player_lyric_multi_type_transliteration_chinese", 0) : t("player_lyric_multi_type", 1)];
    }

    public long e2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550211080940081L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("local_sort_statistic_state_send", 0L);
    }

    public boolean e3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551194628465206L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("is_show_set_skin_success_tip_dialog", true);
    }

    public void e4(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551907593047092L).isSupported) {
            E("eq_newbie_red_hot", i11);
        }
    }

    public void e5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 549785879171126L).isSupported) {
            B("player_lyric_transliteration_type_new", z11);
        }
    }

    public boolean e6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550451599112241L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isSendNewInstallRecord", z11);
    }

    public long f0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549678504987189L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("current_play_list", 0L);
    }

    public boolean f1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549798764073521L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("player_lyric_translate_type", true);
    }

    public int f2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550150951396915L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("fileformat_sort_type_key", 1);
    }

    public boolean f3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551276232845361L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("unc_show_first_start_dialog", false);
    }

    public void f4(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551890413177904L).isSupported) {
            E("eq_red_hot", i11);
        }
    }

    public void f5(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 552779471420983L).isSupported) {
            G(hx.a.V0() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + "key_musicselectdialog_last_playlists", str);
        }
    }

    public void f6(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 552251190435892L).isSupported) {
            E("key_share_to_wx_type", i11);
        }
    }

    public int g0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549691389889584L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("current_discovery_play_list_id", 0);
    }

    public boolean g1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549781584203829L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("player_lyric_transliteration_type_new", false);
    }

    public int g2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550159541331509L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("local_audio_sort_type_key", 0);
    }

    public boolean g3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551284822779955L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("unc_show_try_cancel_dialog", false);
    }

    public void g4(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551899003112498L).isSupported) {
            E("eq_tips_show", i11);
        }
    }

    public void g5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550202491004983L).isSupported) {
            B("match_type_switch_config", z11);
        }
    }

    public void g6(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551503866115126L).isSupported) {
            E("is_show_download_guide", i11);
        }
    }

    public int h0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549695684856881L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("current_discovery_play_list_user_id", 0);
    }

    public boolean h1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551864643373618L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("MAIN_PAGE_SET", false);
    }

    public String h2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550262620548149L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("last_splash_show_time", "");
    }

    public boolean h3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549901843290161L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("smallAvatarMode", true);
    }

    public boolean h4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550868210946098L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("EXIT_PLAYER_GUIDE", z11);
    }

    public void h5() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 552470233771063L).isSupported) {
            B(hx.a.V0() + "showed_meet_by_accident_user_info_guider", true);
        }
    }

    public void h6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550112296690738L).isSupported) {
            B("pendant_guide_show_guide", z11);
        }
    }

    public boolean i0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552096571611184L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("DATA_COLLECT_APP_IS_RESUME", true);
    }

    public boolean i1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552156701153846L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("msg_db_cover", false);
    }

    public long i2(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551078664346675L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Long) swordProxyResultProxy1Arg.result).longValue();
            }
        }
        if (i11 == 2) {
            return w("play_mode_twolines_time", 0L);
        }
        return i11 == 1 ? w("play_mode_multilines_time", 0L) : w("play_mode_fullscreen_time", 0L);
    }

    public boolean i3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551439441604663L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("user_super_man_dialog_showed", false);
    }

    public boolean i4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550885390815286L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("SHOW_FAV_FM_NEXT_SONG_GUIDE", z11);
    }

    public void i5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552160996121143L).isSupported) {
            B("msg_db_cover", z11);
        }
    }

    public void i6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552813831159863L).isSupported) {
            B("KEY_HAS_SHOW_QUEUE_HISTORY_GUIDE", z11);
        }
    }

    public Long j0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552100866578481L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (Long) swordProxyResultProxy0Arg.result;
            }
        }
        return Long.valueOf(w("DATA_COLLECT_APP_RESUME_POINT_TIME", 0L));
    }

    public int j1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552169586056241L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("msg_db_cover_retry_time", 0);
    }

    public int j2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550069347017264L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("hide_item_for_game", 0);
    }

    public boolean j3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551697139646515L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("ugc_frist_upload", true);
    }

    public void j4(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551744384287286L).isSupported) {
            E("last_file_isnotexit_song_num", i11);
        }
    }

    public void j5(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 552165291088944L).isSupported) {
            E("msg_db_cover_retry_time", i11);
        }
    }

    public boolean j6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550468778981429L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("IDENTIFY_LYRIC_SEARCH_TIP", z11);
    }

    public Long k0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552083686708789L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (Long) swordProxyResultProxy0Arg.result;
            }
        }
        return Long.valueOf(w("DATA_COLLECT_SAVE_LIVE_POINT", 0L));
    }

    public long k1(String str) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 549820238910006L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Long) swordProxyResultProxy1Arg.result).longValue();
            }
        }
        return w(str + "key_multitrack_hash_completion", 0L);
    }

    public int k2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550060757082166L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("hide_item_for_market", 0);
    }

    public boolean k3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551662779907635L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return t("user_is_star", 0) == 1;
    }

    public void k4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552487413640755L).isSupported) {
            B("key_is_filter_by_file_length", z11);
        }
    }

    public void k5(String str, long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, Long.valueOf(j11), this, 549815943942709L).isSupported) {
            F(str + "key_multitrack_hash_completion", j11);
        }
    }

    public void k6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552238305534001L).isSupported) {
            B("key_share_lyric_showed_make_counter_sign_tip", z11);
        }
    }

    public String l0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551027124738103L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y(hx.a.V0() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + "definemine_setting", null);
    }

    public boolean l1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551259052975669L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_musiccloud_backup_bar_has_visible_in_download_manager", false);
    }

    public long l2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550576153165366L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("todayUseDate", 0L);
    }

    public boolean l4(String str) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 550507433687606L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return G("filter_paths", str);
    }

    public void l5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551254758008372L).isSupported) {
            B("key_musiccloud_backup_bar_has_visible_in_download_manager", z11);
        }
    }

    public void l6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552229715598903L).isSupported) {
            B("key_share_lyric_showed_make_video_tip", z11);
        }
    }

    public int m0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 552826716062258L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        return t("key_desk_lyric_alpha_value", i11);
    }

    public boolean m1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551873233308212L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("MUSIC_CLOUD_DISK_NEW", true);
    }

    public String m2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549987742637109L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("KEY_TRACK_ERROR_MIXID", "");
    }

    public boolean m4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 549936203029041L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("filter_time", z11);
    }

    public boolean m5(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551877528275509L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("MUSIC_CLOUD_DISK_NEW", z11);
    }

    public void m6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551228988204086L).isSupported) {
            B("keys_musiccloud_uploading_tips", z11);
        }
    }

    public long n0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549914728192052L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("dialog_update_pop_date", -1L);
    }

    public boolean n1(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 551542520821303L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return N0().k("which_song_" + j11);
    }

    public boolean n2(String str, String str2) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(str, str2, this, 551529635919412L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        return N0().k("which_" + str + "_" + str2);
    }

    public boolean n3() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550198196037686L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("match_type_switch_config", true);
    }

    public boolean n4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550520318590001L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isFirstStart", z11);
    }

    public void n5(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550352814862898L).isSupported) {
            E("music_time_arrow_status", i11);
        }
    }

    public boolean n6(String str) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 549923318126646L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return G("show_myassets", str);
    }

    public long o0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551555405723698L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("discovery_bottom_ad_close_time", 0L);
    }

    public int o1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550357109830195L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("music_time_arrow_status", 16);
    }

    public ArrayList<String> o2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549854598648886L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (ArrayList) swordProxyResultProxy0Arg.result;
            }
        }
        String strY = y("used_update_playlist_cover_pic_accounts", "");
        ArrayList<String> arrayList = new ArrayList<>();
        try {
            if (!TextUtils.isEmpty(strY)) {
                for (String str : strY.split(String.valueOf((char) 7))) {
                    if (!TextUtils.isEmpty(str)) {
                        arrayList.add(str);
                    }
                }
            }
        } catch (Exception e11) {
            if (a2.f106038e) {
                a2.m("zzm", "getUsedUpdateAccounts:" + e11.toString());
            }
        }
        return arrayList;
    }

    public void o3(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 552594787824692L).isSupported) {
            G("key_discovery_special_category_top_four", str);
        }
    }

    public void o4(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 552611967694384L).isSupported) {
            G("app_first_start_send_success_date", str);
        }
    }

    public void o5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551422261735475L).isSupported) {
            B("mv_play_backend", z11);
        }
    }

    public boolean o6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551271937878064L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("is_show_onekeyincrease_volumn_dialog", z11);
    }

    public String p0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552599082791989L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("key_discovery_special_category_top_four", "");
    }

    public int p1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552143816251955L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("music_zone_unread_count", 0);
    }

    public long p2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552384334424115L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("user_center_get_bg_time" + hx.a.V0(), 0L);
    }

    public void p3(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 551546815789104L).isSupported) {
            N0().B("which_song_" + j11, true);
        }
    }

    public void p4(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552723636845618L).isSupported) {
            F("key_last_fix_mix_id_time", j11);
        }
    }

    public void p5(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551435146637366L).isSupported) {
            B("mv_recommand_list_state", z11);
        }
    }

    public boolean p6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550460189046835L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("is_show_guide_play", z11);
    }

    public int q0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549699979824178L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("download_num", 0);
    }

    public boolean q1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551426556702772L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("mv_play_backend", false);
    }

    public long q2(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 551783038993463L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Long) swordProxyResultProxy1Arg.result).longValue();
            }
        }
        return w(String.format("%s%d", "user_identity_uploaded_uid_", Long.valueOf(j11)), -1L);
    }

    public void q3(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 551508161082423L).isSupported) {
            N0().G("which_", str);
        }
    }

    public boolean q4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551164563693623L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("fixed_songs_artist_name_lite", z11);
    }

    public void q5(boolean z11, String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(Boolean.valueOf(z11), str, this, 549944792963635L).isSupported) {
            G("need_upload_feedback_files", z11 + "_" + str);
        }
    }

    public boolean q6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550477368916023L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        this.f117571d = z11;
        return B("is_show_guide_play_later", z11);
    }

    public int r0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549708569758772L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("save_downloaded_num", 0);
    }

    public long[] r1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550674937414709L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (long[]) swordProxyResultProxy0Arg.result;
            }
        }
        String strY = y("new_add_kgsong", "");
        if (strY == null || strY.equals("") || !strY.contains(",")) {
            return null;
        }
        String[] strArrSplit = strY.split(",");
        long[] jArr = new long[strArrSplit.length];
        int i11 = 0;
        for (int i12 = 0; i12 < strArrSplit.length; i12++) {
            String str = strArrSplit[i12];
            if (str != "") {
                try {
                    jArr[i12] = Long.parseLong(str);
                    i11++;
                } catch (Exception e11) {
                    a2.l0(e11);
                }
            }
        }
        long[] jArr2 = new long[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            jArr2[i13] = jArr[i13];
        }
        return jArr2;
    }

    public boolean r2(String str) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, this, 552264075337783L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        String strY = y("has_click_complete_userinfo_account", "");
        if (!TextUtils.isEmpty(strY)) {
            for (String str2 : strY.split(",")) {
                if (str2 != null && str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void r3(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551521045984818L).isSupported) {
            N0().B("playlist_song_has_update", z11);
        }
    }

    public boolean r4(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550193901070389L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("local_audio_folder_sort_type_key", i11);
    }

    public void r5(long[] jArr) {
        if ((SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(jArr, this, 550670642447412L).isSupported) && jArr.length > 0) {
            String str = "";
            for (long j11 : jArr) {
                str = str + j11 + ",";
            }
            G("new_add_kgsong", str + ",");
        }
    }

    public boolean r6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550859621011504L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("SHOW_PLAYER_GUIDE", z11);
    }

    public long s0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550245440678961L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("downloading_num_statistics_state_send", 0L);
    }

    public long s1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550593333035058L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("newDAUDate", 0L);
    }

    public boolean s2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552607672726583L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return B("key_has_fix_lcoal_music_album_name", false);
    }

    public void s3(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            boolean z12 = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551366427159606L).isSupported;
        }
    }

    public boolean s4(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 549953382898229L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("flow_moment_follow_tips_shown", z11);
    }

    public boolean s5(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550597628002355L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        yg.a.b0(j11);
        return F("newDAUDate", j11);
    }

    public boolean s6(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550876800880692L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("SHOW_PLAYER_REC_GUIDE", i11);
    }

    public long t0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551143088857138L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("open_onekeyincrease_volumn_timestamp", Long.MIN_VALUE);
    }

    public long t1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550601922969652L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("newDAULostDate", 0L);
    }

    public boolean t2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550941225391155L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("has_manual_switch_2g_play_quality", false);
    }

    public void t3(String str, String str2) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, str2, this, 551533930886709L).isSupported) {
            N0().B("which_" + str + "_" + str2, true);
        }
    }

    public void t4(String str, long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, Long.valueOf(j11), this, 551207513367601L).isSupported) {
            G("key_free_listen_userauthorization" + j11, str);
        }
    }

    public boolean t5(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550606217936949L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("newDAULostDate", j11);
    }

    public void t6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550116591658035L).isSupported) {
            B("pendant_self_show_guide", z11);
        }
    }

    public int u0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551911888014389L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        return t("eq_newbie_red_hot", i11);
    }

    public long u1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550000627539504L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("newInstallDate", 0L);
    }

    public boolean u2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552852485866544L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_has_migrate_old_history_queue", false);
    }

    public void u3(String str, String str2) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy2Arg(str, str2, this, 551538225854006L).isSupported) {
            N0().H("which_" + str + "_" + str2);
        }
    }

    public boolean u4(int i11, int i12) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), Integer.valueOf(i12), this, 551095844215863L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (i11 == 2) {
            return E("play_mode_twolines_frequency", i12);
        }
        return i11 == 1 ? E("play_mode_multilines_frequency", i12) : E("play_mode_fullscreen_frequency", i12);
    }

    public boolean u5(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 550537498459189L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("isNewInstall", z11);
    }

    public boolean u6(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551198923432503L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("is_show_set_skin_success_tip_dialog", z11);
    }

    public int v0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551894708145201L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        return t("eq_red_hot", i11);
    }

    public long v1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550584743100464L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return w("newTodayUseDate", 0L);
    }

    public boolean v2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550228260809269L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("local_audio_folder_has_set_custom_sort", false);
    }

    public void v3(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 552564723053109L).isSupported) {
            E("key_last_intelligent_match_switch_state", i11);
        }
    }

    public void v4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551327772453429L).isSupported) {
            B("show_goole_play_comment", z11);
        }
    }

    public boolean v5(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550004922506801L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("newInstallDate", j11);
    }

    public void v6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552221125664309L).isSupported) {
            B("key_share_lyric_showed_normal_tip", z11);
        }
    }

    public int w0(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 551903298079795L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        return t("eq_tips_show", i11);
    }

    public String w1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549772994269235L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("app_performance_apm", null);
    }

    public boolean w2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550945520358452L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("has_set_play_2g_quality_with_user_id", false);
    }

    public void w3(int i11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550344224928304L).isSupported) {
            E("ai_group_arrow_status", i11);
        }
    }

    public boolean w4(String str, int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(str, Integer.valueOf(i11), this, 549841713746995L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        return E(str, i11);
    }

    public boolean w5(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 550589038067761L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("newTodayUseDate", j11);
    }

    public void w6(long j11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Long.valueOf(j11), this, 552212535729715L).isSupported) {
            F("key_share_lyric_showed_guided_anmi", j11);
        }
    }

    public int x0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551748679254583L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return t("last_file_isnotexit_song_num", -1);
    }

    public String x1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551018534803509L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return hx.a.V0() + VLConstants.PROPERTY_KEY_DATA_DIVIDER + "play_2g_quality";
    }

    public boolean x2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550954110293046L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("has_set_play_wifi_quality_with_user_id", false);
    }

    public boolean x3(long j11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(j11), this, 549871778518578L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return F("activeDate", j11);
    }

    public void x4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552757996584498L).isSupported) {
            B("key_has_check_file_mix_id_for_mix_id_zero", z11);
        }
    }

    public boolean x5(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551134498922544L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("is_open_onekeyincrease_volumn", z11);
    }

    public void x6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552203945795121L).isSupported) {
            B("key_share_lyric_showed_guided_new", z11);
        }
    }

    public String y0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550511728654903L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return y("filter_paths", "");
    }

    public String y1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552551838151218L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        if (k("key_play_kpi_session")) {
            return y("key_play_kpi_session", "");
        }
        String strD = e0.D();
        B5(strD);
        if (a2.f106038e) {
            a2.i("lzm", "getPlayKpiSession defaultValue: " + strD);
        }
        return strD;
    }

    public boolean y2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 552530363314229L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("key_is_show_local_singer_focus_hint", false);
    }

    public boolean y3(int i11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 550181016168498L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return E("local_audio_album_sort_type_key", i11);
    }

    public void y4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552603377759286L).isSupported) {
            B("key_has_fix_lcoal_music_album_name", z11);
        }
    }

    public boolean y5(boolean z11) {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551108729118258L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return B("is_one_key_match_close_clicked", z11);
    }

    public void y6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551280527812658L).isSupported) {
            B("unc_show_first_start_dialog", z11);
        }
    }

    public boolean z0() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 549931908061744L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("filter_time", true);
    }

    public String z1() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 551512456050224L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return N0().y("which_", "");
    }

    public boolean z2() {
        if (SwordSwitches.switches6 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 550129476559926L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return o("pendant_comment_show_guide", false);
    }

    public void z3() {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy0Arg(this, 552036442068018L).isSupported) {
            B("has_update_old_comments_msg_in_db", true);
        }
    }

    public void z4(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 552543248216624L).isSupported) {
            B("key_is_fix_lcoal_music_name_for_num_suffix", z11);
        }
    }

    public void z5(String str) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(str, this, 549777289236532L).isSupported) {
            G("app_performance_apm", str);
        }
    }

    public void z6(boolean z11) {
        if (SwordSwitches.switches6 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(z11), this, 551289117747252L).isSupported) {
            B("unc_show_try_cancel_dialog", z11);
        }
    }
}
