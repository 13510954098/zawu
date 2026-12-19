package com.kugou.common.entity;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kugou.android.app.player.utils.y;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes10.dex */
public final class SongQuality {
    private String mDesc;
    private int mType;
    public static final SongQuality QUALITY_MULTITRACK = new SongQuality("QUALITY_MULTITRACK", 0, -2, "多音轨音质");
    public static final SongQuality QUALITY_NONE = new SongQuality("QUALITY_NONE", 1, -1, "");
    public static final SongQuality QUALITY_LOW = new SongQuality("QUALITY_LOW", 2, 0, "流畅音质");
    public static final SongQuality QUALITY_STANDARD = new SongQuality("QUALITY_STANDARD", 3, 1, "标准音质");
    public static final SongQuality QUALITY_HIGHEST = new SongQuality("QUALITY_HIGHEST", 4, 2, "高品音质");
    public static final SongQuality QUALITY_SUPER = new SongQuality("QUALITY_SUPER", 5, 3, "无损音质");
    public static final SongQuality QUALITY_HIFI_HIGH = new SongQuality("QUALITY_HIFI_HIGH", 6, 4, "Hi-Res音质");
    public static final SongQuality QUALITY_HIFI_SUPER = new SongQuality("QUALITY_HIFI_SUPER", 7, 5, "Hi-Res音质");
    public static final SongQuality QUALITY_DOLBY = new SongQuality("QUALITY_DOLBY", 8, 6, "杜比音质");
    public static final SongQuality QUALITY_VIPER = new SongQuality("QUALITY_VIPER", 9, 9, "蝰蛇全景声");
    public static final SongQuality QUALITY_MAGIC_PIANO = new SongQuality("QUALITY_MAGIC_PIANO", 10, 10, "音乐魔法-钢琴");
    public static final SongQuality QUALITY_MAGIC_ANCIENT = new SongQuality("QUALITY_MAGIC_ANCIENT", 11, 11, "音乐魔法-古风");
    public static final SongQuality QUALITY_MAGIC_DJ = new SongQuality("QUALITY_MAGIC_DJ", 12, 12, "音乐魔法-夜场");
    public static final SongQuality QUALITY_MAGIC_SUBWOOFER = new SongQuality("QUALITY_MAGIC_SUBWOOFER", 13, 13, "音乐魔法-低音炮");
    public static final SongQuality QUALITY_MAGIC_ACAPPELLA = new SongQuality("QUALITY_MAGIC_ACAPPELLA", 14, 14, "音乐魔法-人声伴奏");
    public static final SongQuality QUALITY_MAGIC_SURNAY = new SongQuality("QUALITY_MAGIC_SURNAY", 15, 15, "音乐魔法-唢呐");
    public static final SongQuality QUALITY_MAGIC_SAXOPHONE = new SongQuality("QUALITY_MAGIC_SAXOPHONE", 16, 16, "音乐魔法-萨克斯");
    public static final SongQuality QUALITY_MAGIC_GUITAR = new SongQuality("QUALITY_MAGIC_GUITAR", 17, 17, "音乐魔法-吉他");
    public static final SongQuality QUALITY_ACCOMPANY = new SongQuality("QUALITY_ACCOMPANY", 18, 18, "伴唱");
    public static final SongQuality QUALITY_VIPER_MASTERTAPE = new SongQuality("QUALITY_VIPER_MASTERTAPE", 19, 30, "蝰蛇母带");
    public static final SongQuality QUALITY_SUPER_PART = new SongQuality("QUALITY_SUPER_PART", 20, 31, "无损音质片段");
    public static final SongQuality QUALITY_HIRES_PART = new SongQuality("QUALITY_HIRES_PART", 21, 32, "Hi-Res音质片段");
    public static final SongQuality QUALITY_VIPER_CLEAR = new SongQuality("QUALITY_VIPER_CLEAR", 22, 33, "蝰蛇超清");
    public static final SongQuality QUALITY_VIPER_MASTERTAPE_PART = new SongQuality("QUALITY_VIPER_MASTERTAPE_PART", 23, 34, "蝰蛇母带音质片段");
    public static final SongQuality QUALITY_AI_JAY = new SongQuality("QUALITY_AI_JAY", 24, 35, "AI小伦");
    public static final SongQuality QUALITY_AI_JACKY = new SongQuality("QUALITY_AI_JACKY", 25, 36, "AI小友");
    public static final SongQuality QUALITY_AI_ANDY = new SongQuality("QUALITY_AI_ANDY", 26, 37, "AI小华");
    public static final SongQuality QUALITY_AI_FAYE = new SongQuality("QUALITY_AI_FAYE", 27, 38, "AI小菲");
    public static final SongQuality QUALITY_AI_GEM = new SongQuality("QUALITY_AI_GEM", 28, 41, "AI小棋");
    public static final SongQuality QUALITY_AI_LOLI = new SongQuality("QUALITY_AI_LOLI", 29, 42, "AI小萝");
    public static final SongQuality QUALITY_AI_SPONEGEBOB = new SongQuality("QUALITY_AI_SPONEGEBOB", 30, 43, "AI小绵");
    public static final SongQuality QUALITY_AI_CRAYON = new SongQuality("QUALITY_AI_CRAYON", 31, 44, "AI小新");
    public static final SongQuality QUALITY_AI_JAY_CLIP = new SongQuality("QUALITY_AI_JAY_CLIP", 32, 45, "AI小伦片段");
    public static final SongQuality QUALITY_AI_JACKY_CLIP = new SongQuality("QUALITY_AI_JACKY_CLIP", 33, 46, "AI小友片段");
    public static final SongQuality QUALITY_AI_ANDY_CLIP = new SongQuality("QUALITY_AI_ANDY_CLIP", 34, 47, "AI小华片段");
    public static final SongQuality QUALITY_AI_FAYE_CLIP = new SongQuality("QUALITY_AI_FAYE_CLIP", 35, 48, "AI小菲片段");
    public static final SongQuality QUALITY_AI_GEM_CLIP = new SongQuality("QUALITY_AI_GEM_CLIP", 36, 49, "AI小棋片段");
    public static final SongQuality QUALITY_AI_LOLI_CLIP = new SongQuality("QUALITY_AI_LOLI_CLIP", 37, 50, "AI小萝片段");
    public static final SongQuality QUALITY_AI_SPONEGEBOB_CLIP = new SongQuality("QUALITY_AI_SPONEGEBOB_CLIP", 38, 51, "AI小绵片段");
    public static final SongQuality QUALITY_AI_CRAYON_CLIP = new SongQuality("QUALITY_AI_CRAYON_CLIP", 39, 52, "AI小新片段");
    public static final SongQuality QUALITY_VIPER_HIFI = new SongQuality("QUALITY_VIPER_HIFI", 40, 53, "蝰蛇HiFi");
    public static final SongQuality QUALITY_ACCOMPANY_AI_CHORUS = new SongQuality("QUALITY_ACCOMPANY_AI_CHORUS", 41, 55, "伴唱");
    public static final SongQuality QUALITY_AUDIOBK_ATMOS = new SongQuality("QUALITY_AUDIOBK_ATMOS", 42, 60, "长音频-全景声");
    public static final SongQuality QUALITY_AUDIOBK_PAOV = new SongQuality("QUALITY_AUDIOBK_PAOV", 43, 61, "长音频-恐怖悬疑");
    public static final SongQuality QUALITY_AUDIOBK_ACAPPELLA = new SongQuality("QUALITY_AUDIOBK_ACAPPELLA", 44, 62, "长音频-纯净人声");
    public static final SongQuality QUALITY_AUDIOBK_AI_LLM = new SongQuality("QUALITY_AUDIOBK_AI_LLM", 45, 63, "长音频-AI大模型");
    public static final SongQuality QUALITY_DIALECT_WU = new SongQuality("QUALITY_DIALECT_WU", 46, 65, "吴语");
    public static final SongQuality QUALITY_DIALECT_SICHUAN = new SongQuality("QUALITY_DIALECT_SICHUAN", 47, 66, "四川话");
    public static final SongQuality QUALITY_DIALECT_SHANXI = new SongQuality("QUALITY_DIALECT_SHANXI", 48, 67, "陕西话");
    private static final /* synthetic */ SongQuality[] $VALUES = $values();

    private static /* synthetic */ SongQuality[] $values() {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 634031662401597L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (SongQuality[]) swordProxyResultProxy0Arg.result;
            }
        }
        return new SongQuality[]{QUALITY_MULTITRACK, QUALITY_NONE, QUALITY_LOW, QUALITY_STANDARD, QUALITY_HIGHEST, QUALITY_SUPER, QUALITY_HIFI_HIGH, QUALITY_HIFI_SUPER, QUALITY_DOLBY, QUALITY_VIPER, QUALITY_MAGIC_PIANO, QUALITY_MAGIC_ANCIENT, QUALITY_MAGIC_DJ, QUALITY_MAGIC_SUBWOOFER, QUALITY_MAGIC_ACAPPELLA, QUALITY_MAGIC_SURNAY, QUALITY_MAGIC_SAXOPHONE, QUALITY_MAGIC_GUITAR, QUALITY_ACCOMPANY, QUALITY_VIPER_MASTERTAPE, QUALITY_SUPER_PART, QUALITY_HIRES_PART, QUALITY_VIPER_CLEAR, QUALITY_VIPER_MASTERTAPE_PART, QUALITY_AI_JAY, QUALITY_AI_JACKY, QUALITY_AI_ANDY, QUALITY_AI_FAYE, QUALITY_AI_GEM, QUALITY_AI_LOLI, QUALITY_AI_SPONEGEBOB, QUALITY_AI_CRAYON, QUALITY_AI_JAY_CLIP, QUALITY_AI_JACKY_CLIP, QUALITY_AI_ANDY_CLIP, QUALITY_AI_FAYE_CLIP, QUALITY_AI_GEM_CLIP, QUALITY_AI_LOLI_CLIP, QUALITY_AI_SPONEGEBOB_CLIP, QUALITY_AI_CRAYON_CLIP, QUALITY_VIPER_HIFI, QUALITY_ACCOMPANY_AI_CHORUS, QUALITY_AUDIOBK_ATMOS, QUALITY_AUDIOBK_PAOV, QUALITY_AUDIOBK_ACAPPELLA, QUALITY_AUDIOBK_AI_LLM, QUALITY_DIALECT_WU, QUALITY_DIALECT_SICHUAN, QUALITY_DIALECT_SHANXI};
    }

    private SongQuality(String str, int i11, int i12) {
        super(str, i11);
        this.mType = i12;
    }

    public static int compareQualityType(int i11, int i12) {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(Integer.valueOf(i11), Integer.valueOf(i12), null, 634005892597311L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Integer) swordProxyResultProxy2Arg.result).intValue();
            }
        }
        if (i11 == i12) {
            return 0;
        }
        SongQuality songQuality = QUALITY_VIPER_MASTERTAPE;
        if (songQuality.getType() == i11) {
            return 1;
        }
        if (songQuality.getType() == i12) {
            return -1;
        }
        return i11 - i12;
    }

    public static SongQuality getMaxDownloadSongQuality() {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 634023072467003L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy0Arg.result;
            }
        }
        return (y.A() && y.z()) ? QUALITY_VIPER_CLEAR : QUALITY_VIPER_MASTERTAPE;
    }

    public static SongQuality getMaxListenSongQuality() {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 634018777499706L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy0Arg.result;
            }
        }
        return (y.A() && y.z()) ? QUALITY_VIPER_CLEAR : QUALITY_VIPER_MASTERTAPE;
    }

    public static SongQuality intToSongQuality(int i11) {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 633997302662717L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy1Arg.result;
            }
        }
        SongQuality songQuality = QUALITY_LOW;
        if (songQuality.getType() == i11) {
            return songQuality;
        }
        SongQuality songQuality2 = QUALITY_STANDARD;
        if (songQuality2.getType() == i11) {
            return songQuality2;
        }
        SongQuality songQuality3 = QUALITY_HIGHEST;
        if (songQuality3.getType() == i11) {
            return songQuality3;
        }
        SongQuality songQuality4 = QUALITY_SUPER;
        if (songQuality4.getType() == i11) {
            return songQuality4;
        }
        SongQuality songQuality5 = QUALITY_HIFI_HIGH;
        if (songQuality5.getType() == i11) {
            return songQuality5;
        }
        SongQuality songQuality6 = QUALITY_VIPER_MASTERTAPE;
        return songQuality6.getType() == i11 ? songQuality6 : QUALITY_NONE;
    }

    public static boolean isSupportBWS(int i11) {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 634027367434300L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        return i11 == QUALITY_VIPER_CLEAR.mType;
    }

    @NonNull
    public static SongQuality paramsToQuality(String str) {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 634014482532409L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy1Arg.result;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return QUALITY_HIGHEST;
        }
        if ("128".equals(str)) {
            return QUALITY_STANDARD;
        }
        if ("320".equals(str)) {
            return QUALITY_HIGHEST;
        }
        if ("flac".equals(str)) {
            return QUALITY_SUPER;
        }
        if ("high".equals(str)) {
            return QUALITY_HIFI_HIGH;
        }
        return "viper_tape".equals(str) ? QUALITY_VIPER_MASTERTAPE : QUALITY_NONE;
    }

    public static int qualityRefactorValue(int i11) {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 634001597630014L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Integer) swordProxyResultProxy1Arg.result).intValue();
            }
        }
        if (i11 == 0) {
            return QUALITY_LOW.getType();
        }
        if (i11 == 1) {
            return QUALITY_STANDARD.getType();
        }
        if (i11 == 2) {
            return QUALITY_HIGHEST.getType();
        }
        if (i11 == 3) {
            return QUALITY_SUPER.getType();
        }
        if (i11 != 4) {
            return i11 != 30 ? QUALITY_NONE.getType() : QUALITY_VIPER_MASTERTAPE.getType();
        }
        return QUALITY_HIFI_HIGH.getType();
    }

    public static String qualityToParams(int i11) {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(i11), null, 634010187565112L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        if (QUALITY_HIGHEST.getType() == i11) {
            return "320";
        }
        if (QUALITY_SUPER.getType() == i11) {
            return "flac";
        }
        if (QUALITY_HIFI_HIGH.getType() == i11) {
            return "high";
        }
        return QUALITY_VIPER_MASTERTAPE.getType() == i11 ? "viper_tape" : "128";
    }

    public static SongQuality valueOf(String str) {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 633975827826232L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (SongQuality) swordProxyResultProxy1Arg.result;
            }
        }
        return (SongQuality) Enum.valueOf(SongQuality.class, str);
    }

    public static SongQuality[] values() {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 633971532858431L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (SongQuality[]) swordProxyResultProxy0Arg.result;
            }
        }
        return (SongQuality[]) $VALUES.clone();
    }

    public String getDesc() {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 633980122793529L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.mDesc;
    }

    public int getType() {
        if (SwordSwitches.switches7 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 633988712728123L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.mType;
    }

    public void setDesc(String str) {
        if (SwordSwitches.switches7 == null || !SwordProxy.proxy1Arg(str, this, 633984417760826L).isSupported) {
            this.mDesc = str;
        }
    }

    public void setType(int i11) {
        if (SwordSwitches.switches7 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 633993007695420L).isSupported) {
            this.mType = i11;
        }
    }

    private SongQuality(String str, int i11, int i12, String str2) {
        super(str, i11);
        this.mType = i12;
        this.mDesc = str2;
    }
}
