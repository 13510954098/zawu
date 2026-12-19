package com.luna.biz.playing.player.tea.performance.av;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.playing.common.repo.player.PlayerInfoStatus;
import com.luna.common.arch.ab.Android17AdaptSettingsKt;
import com.luna.common.arch.db.entity.CodecFormat;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.PreloadQualityDisableType;
import com.luna.common.arch.tea.PlayAction;
import com.luna.common.player.cache.AVCacheType;
import com.luna.common.player.kit.api.AVInfo;
import com.luna.common.player.mediaplayer.PlayerSubType;
import com.luna.common.player.quality.Quality;
import com.luna.common.tea.EventContext;
import com.luna.common.tea.Page;
import com.luna.common.util.ext.ParcelExtKt;
import com.ss.android.excitingvideo.monitor.ExcitingAdMonitorConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b&\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u0084\u00022\u00020\u0001:\u0002\u0084\u0002B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u001b\u0010û\u0001\u001a\u00030ü\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0007\u0010ý\u0001\u001a\u00020#H\u0016J\u0013\u0010þ\u0001\u001a\u00030ü\u00012\u0007\u0010ÿ\u0001\u001a\u00020\u0001H\u0016J\t\u0010\u0080\u0002\u001a\u00020\u0001H\u0014J\u0011\u0010\u0081\u0002\u001a\n\u0012\u0005\u0012\u00030\u0083\u00020\u0082\u0002H\u0016R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\r\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\n\"\u0004\b\u0015\u0010\fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010&R\u001e\u0010(\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b)\u0010$\"\u0004\b*\u0010&R\u001e\u0010+\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b,\u0010$\"\u0004\b-\u0010&R\u001e\u0010.\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b/\u0010$\"\u0004\b0\u0010&R\u001e\u00101\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\b2\u0010$\"\u0004\b3\u0010&R\u001e\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010;\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u0010\n\u0002\u0010:\u001a\u0004\b<\u00107\"\u0004\b=\u00109R\u001c\u0010>\u001a\u0004\u0018\u00010?X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010D\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001c\u0010J\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010G\"\u0004\bL\u0010IR\u001c\u0010M\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u0010\n\"\u0004\bO\u0010\fR\u001c\u0010P\u001a\u0004\u0018\u00010QX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR\u001e\u0010V\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\bV\u0010$\"\u0004\bW\u0010&R\u001e\u0010X\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\bY\u0010$\"\u0004\bZ\u0010&R\u001c\u0010[\u001a\u0004\u0018\u00010\\X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\u001c\u0010a\u001a\u0004\u0018\u00010\\X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010^\"\u0004\bc\u0010`R\u001c\u0010d\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\be\u0010\n\"\u0004\bf\u0010\fR\u001e\u0010g\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\bh\u0010$\"\u0004\bi\u0010&R\u001c\u0010j\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\n\"\u0004\bl\u0010\fR\u001e\u0010m\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\bn\u0010$\"\u0004\bo\u0010&R\u001e\u0010p\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0010\n\u0002\u0010'\u001a\u0004\bq\u0010$\"\u0004\br\u0010&R\u001c\u0010s\u001a\u0004\u0018\u00010EX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010G\"\u0004\bu\u0010IR\u001c\u0010v\u001a\u0004\u0018\u00010wX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R\u001c\u0010|\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b}\u0010\n\"\u0004\b~\u0010\fR\u001e\u0010\u007f\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\n\"\u0005\b\u0081\u0001\u0010\fR!\u0010\u0082\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b\u0082\u0001\u0010$\"\u0005\b\u0083\u0001\u0010&R!\u0010\u0084\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b\u0084\u0001\u0010$\"\u0005\b\u0085\u0001\u0010&R!\u0010\u0086\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b\u0087\u0001\u0010$\"\u0005\b\u0088\u0001\u0010&R!\u0010\u0089\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b\u008a\u0001\u0010$\"\u0005\b\u008b\u0001\u0010&R!\u0010\u008c\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b\u008c\u0001\u0010$\"\u0005\b\u008d\u0001\u0010&R!\u0010\u008e\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b\u008f\u0001\u0010$\"\u0005\b\u0090\u0001\u0010&R\u001f\u0010\u0091\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0092\u0001\u0010\n\"\u0005\b\u0093\u0001\u0010\fR%\u0010\u0094\u0001\u001a\u0005\u0018\u00010\u0095\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010\u009a\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R\u001f\u0010\u009b\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010\n\"\u0005\b\u009d\u0001\u0010\fR!\u0010\u009e\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b\u009e\u0001\u0010$\"\u0005\b\u009f\u0001\u0010&R\"\u0010 \u0001\u001a\u0005\u0018\u00010¡\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¢\u0001\u0010£\u0001\"\u0006\b¤\u0001\u0010¥\u0001R\"\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b¨\u0001\u0010©\u0001\"\u0006\bª\u0001\u0010«\u0001R\u001f\u0010¬\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u00ad\u0001\u0010\n\"\u0005\b®\u0001\u0010\fR!\u0010¯\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b°\u0001\u0010$\"\u0005\b±\u0001\u0010&R\u001f\u0010²\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b³\u0001\u0010\n\"\u0005\b´\u0001\u0010\fR\u001f\u0010µ\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¶\u0001\u0010\n\"\u0005\b·\u0001\u0010\fR\u001f\u0010¸\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¹\u0001\u0010\n\"\u0005\bº\u0001\u0010\fR\u001f\u0010»\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¼\u0001\u0010\n\"\u0005\b½\u0001\u0010\fR!\u0010¾\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\b¿\u0001\u0010$\"\u0005\bÀ\u0001\u0010&R!\u0010Á\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\bÂ\u0001\u0010$\"\u0005\bÃ\u0001\u0010&R!\u0010Ä\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\bÅ\u0001\u0010$\"\u0005\bÆ\u0001\u0010&R\u001f\u0010Ç\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÈ\u0001\u0010\n\"\u0005\bÉ\u0001\u0010\fR\u001f\u0010Ê\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bË\u0001\u0010\n\"\u0005\bÌ\u0001\u0010\fR%\u0010Í\u0001\u001a\u0005\u0018\u00010Î\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010Ó\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R/\u0010Ô\u0001\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\u0005\u0012\u00030\u0095\u0001\u0018\u00010Õ\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bÖ\u0001\u0010×\u0001\"\u0006\bØ\u0001\u0010Ù\u0001R\u001f\u0010Ú\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÛ\u0001\u0010\n\"\u0005\bÜ\u0001\u0010\fR\u001f\u0010Ý\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bÞ\u0001\u0010\n\"\u0005\bß\u0001\u0010\fR\u001f\u0010à\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bá\u0001\u0010\n\"\u0005\bâ\u0001\u0010\fR\"\u0010ã\u0001\u001a\u0005\u0018\u00010ä\u0001X\u0086\u000e¢\u0006\u0012\n\u0000\u001a\u0006\bå\u0001\u0010æ\u0001\"\u0006\bç\u0001\u0010è\u0001R!\u0010é\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\bê\u0001\u0010$\"\u0005\bë\u0001\u0010&R!\u0010ì\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\bí\u0001\u0010$\"\u0005\bî\u0001\u0010&R%\u0010ï\u0001\u001a\u0005\u0018\u00010ð\u0001X\u0086\u000e¢\u0006\u0015\n\u0003\u0010ô\u0001\u001a\u0006\bï\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R!\u0010õ\u0001\u001a\u0004\u0018\u00010#X\u0086\u000e¢\u0006\u0012\n\u0002\u0010'\u001a\u0005\bö\u0001\u0010$\"\u0005\b÷\u0001\u0010&R\u001f\u0010ø\u0001\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0000\u001a\u0005\bù\u0001\u0010\n\"\u0005\bú\u0001\u0010\f¨\u0006\u0085\u0002"}, d2 = {"Lcom/luna/biz/playing/player/tea/performance/av/AVPerformanceEventContext;", "Lcom/luna/common/tea/EventContext;", "<init>", "()V", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "playSessionId", "", "getPlaySessionId", "()Ljava/lang/String;", "setPlaySessionId", "(Ljava/lang/String;)V", ExcitingAdMonitorConstants.Key.VID, "getVid", "setVid", "clipVid", "getClipVid", "setClipVid", "queueId", "getQueueId", "setQueueId", "fromPage", "Lcom/luna/common/tea/Page;", "getFromPage", "()Lcom/luna/common/tea/Page;", "setFromPage", "(Lcom/luna/common/tea/Page;)V", "codecFormat", "Lcom/luna/common/arch/db/entity/CodecFormat;", "getCodecFormat", "()Lcom/luna/common/arch/db/entity/CodecFormat;", "setCodecFormat", "(Lcom/luna/common/arch/db/entity/CodecFormat;)V", "isHardwareDecode", "", "()Ljava/lang/Integer;", "setHardwareDecode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "codecProfile", "getCodecProfile", "setCodecProfile", "playBitrate", "getPlayBitrate", "setPlayBitrate", "videoModelBitrate", "getVideoModelBitrate", "setVideoModelBitrate", "audioBitrate", "getAudioBitrate", "setAudioBitrate", "cacheSizeBeforePlay", "", "getCacheSizeBeforePlay", "()Ljava/lang/Long;", "setCacheSizeBeforePlay", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "mediaSize", "getMediaSize", "setMediaSize", "userSelectedQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "getUserSelectedQuality", "()Lcom/luna/common/arch/playable/AudioQuality;", "setUserSelectedQuality", "(Lcom/luna/common/arch/playable/AudioQuality;)V", "playQuality", "Lcom/luna/common/player/quality/Quality;", "getPlayQuality", "()Lcom/luna/common/player/quality/Quality;", "setPlayQuality", "(Lcom/luna/common/player/quality/Quality;)V", "targetQuality", "getTargetQuality", "setTargetQuality", "encodeUserTag", "getEncodeUserTag", "setEncodeUserTag", "playerInfoStatus", "Lcom/luna/biz/playing/common/repo/player/PlayerInfoStatus;", "getPlayerInfoStatus", "()Lcom/luna/biz/playing/common/repo/player/PlayerInfoStatus;", "setPlayerInfoStatus", "(Lcom/luna/biz/playing/common/repo/player/PlayerInfoStatus;)V", "isVidDegradePlay", "setVidDegradePlay", "duration", "getDuration", "setDuration", "cacheType", "Lcom/luna/common/player/cache/AVCacheType;", "getCacheType", "()Lcom/luna/common/player/cache/AVCacheType;", "setCacheType", "(Lcom/luna/common/player/cache/AVCacheType;)V", "preRenderCacheType", "getPreRenderCacheType", "setPreRenderCacheType", "preRenderResult", "getPreRenderResult", "setPreRenderResult", "preRenderErrorCode", "getPreRenderErrorCode", "setPreRenderErrorCode", "preRenderErrorReason", "getPreRenderErrorReason", "setPreRenderErrorReason", "queuePlayCount", "getQueuePlayCount", "setQueuePlayCount", "queuePlayIndex", "getQueuePlayIndex", "setQueuePlayIndex", "preloadQuality", "getPreloadQuality", "setPreloadQuality", "preloadQualityDisableType", "Lcom/luna/common/arch/playable/PreloadQualityDisableType;", "getPreloadQualityDisableType", "()Lcom/luna/common/arch/playable/PreloadQualityDisableType;", "setPreloadQualityDisableType", "(Lcom/luna/common/arch/playable/PreloadQualityDisableType;)V", "playReason", "getPlayReason", "setPlayReason", "pauseReason", "getPauseReason", "setPauseReason", "isPreview", "setPreview", "isPreRender", "setPreRender", "width", "getWidth", "setWidth", "height", "getHeight", "setHeight", "isSuperResolution", "setSuperResolution", "srResult", "getSrResult", "setSrResult", "queueName", "getQueueName", "setQueueName", "videoFps", "", "getVideoFps", "()Ljava/lang/Float;", "setVideoFps", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "videoModelType", "getVideoModelType", "setVideoModelType", "isDashSource", "setDashSource", "playerSubType", "Lcom/luna/common/player/mediaplayer/PlayerSubType;", "getPlayerSubType", "()Lcom/luna/common/player/mediaplayer/PlayerSubType;", "setPlayerSubType", "(Lcom/luna/common/player/mediaplayer/PlayerSubType;)V", "playActionType", "Lcom/luna/common/arch/tea/PlayAction;", "getPlayActionType", "()Lcom/luna/common/arch/tea/PlayAction;", "setPlayActionType", "(Lcom/luna/common/arch/tea/PlayAction;)V", "mediaTagName", "getMediaTagName", "setMediaTagName", "originalDuration", "getOriginalDuration", "setOriginalDuration", "firstGenres", "getFirstGenres", "setFirstGenres", "secondGenres", "getSecondGenres", "setSecondGenres", "firstGenreIds", "getFirstGenreIds", "setFirstGenreIds", "secondGenreIds", "getSecondGenreIds", "setSecondGenreIds", "headMuteDuration", "getHeadMuteDuration", "setHeadMuteDuration", "tailMuteDuration", "getTailMuteDuration", "setTailMuteDuration", "needSkipMuteFragment", "getNeedSkipMuteFragment", "setNeedSkipMuteFragment", "dataSource", "getDataSource", "setDataSource", "candidateStage", "getCandidateStage", "setCandidateStage", "rerankScore", "", "getRerankScore", "()Ljava/lang/Double;", "setRerankScore", "(Ljava/lang/Double;)V", "Ljava/lang/Double;", "recommendParams", "", "getRecommendParams", "()Ljava/util/Map;", "setRecommendParams", "(Ljava/util/Map;)V", "listenMode", "getListenMode", "setListenMode", "listenTogetherType", "getListenTogetherType", "setListenTogetherType", "trialQuality", "getTrialQuality", "setTrialQuality", "avInfo", "Lcom/luna/common/player/kit/api/AVInfo;", "getAvInfo", "()Lcom/luna/common/player/kit/api/AVInfo;", "setAvInfo", "(Lcom/luna/common/player/kit/api/AVInfo;)V", "hasSkippedHeadFragment", "getHasSkippedHeadFragment", "setHasSkippedHeadFragment", "hasSkippedTailFragment", "getHasSkippedTailFragment", "setHasSkippedTailFragment", "isInstrumental", "", "()Ljava/lang/Boolean;", "setInstrumental", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "coldStartPlayCount", "getColdStartPlayCount", "setColdStartPlayCount", "simIdV3", "getSimIdV3", "setSimIdV3", "writeToParcel", "", "flags", "update", "eventContext", "newInstance", "getReflectSource", "", "", "CREATOR", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAVPerformanceEventContext.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AVPerformanceEventContext.kt\ncom/luna/biz/playing/player/tea/performance/av/AVPerformanceEventContext\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,600:1\n1#2:601\n*E\n"})
public class AVPerformanceEventContext extends EventContext {

    /* JADX INFO: renamed from: CREATOR, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static ChangeQuickRedirect changeQuickRedirect;

    @Nullable
    public Integer audioBitrate;

    @Nullable
    public AVInfo avInfo;

    @Nullable
    public Long cacheSizeBeforePlay;

    @Nullable
    public AVCacheType cacheType;

    @Nullable
    public String candidateStage;

    @Nullable
    public String clipVid;

    @Nullable
    public CodecFormat codecFormat;

    @Nullable
    public Integer codecProfile;

    @Nullable
    public Integer coldStartPlayCount;

    @Nullable
    public String dataSource;

    @Nullable
    public Integer duration;

    @Nullable
    public String encodeUserTag;

    @Nullable
    public String firstGenreIds;

    @Nullable
    public String firstGenres;

    @Nullable
    public Page fromPage;

    @Nullable
    public Integer hasSkippedHeadFragment;

    @Nullable
    public Integer hasSkippedTailFragment;

    @Nullable
    public Integer headMuteDuration;

    @Nullable
    public Integer height;

    @Nullable
    public Integer isDashSource;

    @Nullable
    public Integer isHardwareDecode;

    @Nullable
    public Boolean isInstrumental;

    @Nullable
    public Integer isPreRender;

    @Nullable
    public Integer isPreview;

    @Nullable
    public Integer isSuperResolution;

    @Nullable
    public Integer isVidDegradePlay;

    @Nullable
    public String listenMode;

    @Nullable
    public String listenTogetherType;

    @Nullable
    public Long mediaSize;

    @Nullable
    public String mediaTagName;

    @Nullable
    public Integer needSkipMuteFragment;

    @Nullable
    public Integer originalDuration;

    @Nullable
    public String pauseReason;

    @Nullable
    public PlayAction playActionType;

    @Nullable
    public Integer playBitrate;

    @Nullable
    public Quality playQuality;

    @Nullable
    public String playReason;

    @Nullable
    public String playSessionId;

    @Nullable
    public PlayerInfoStatus playerInfoStatus;

    @Nullable
    public PlayerSubType playerSubType;

    @Nullable
    public AVCacheType preRenderCacheType;

    @Nullable
    public Integer preRenderErrorCode;

    @Nullable
    public String preRenderErrorReason;

    @Nullable
    public String preRenderResult;

    @Nullable
    public Quality preloadQuality;

    @Nullable
    public PreloadQualityDisableType preloadQualityDisableType;

    @Nullable
    public String queueId;

    @Nullable
    public String queueName;

    @Nullable
    public Integer queuePlayCount;

    @Nullable
    public Integer queuePlayIndex;

    @Nullable
    public Map<String, Float> recommendParams;

    @Nullable
    public Double rerankScore;
    public volatile transient Object robustFieldMap;

    @Nullable
    public String secondGenreIds;

    @Nullable
    public String secondGenres;

    @Nullable
    public String simIdV3;

    @Nullable
    public Integer srResult;

    @Nullable
    public Integer tailMuteDuration;

    @Nullable
    public Quality targetQuality;

    @Nullable
    public String trialQuality;

    @Nullable
    public AudioQuality userSelectedQuality;

    @Nullable
    public String vid;

    @Nullable
    public Float videoFps;

    @Nullable
    public Integer videoModelBitrate;

    @Nullable
    public String videoModelType;

    @Nullable
    public Integer width;

    static {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (changeQuickRedirect2 == null || !PatchProxy.proxy(null, changeQuickRedirect2, true, 112320).isSupported) {
            INSTANCE = new Companion(defaultConstructorMarker);
        }
    }

    @Nullable
    public final String getPlaySessionId() {
        return this.playSessionId;
    }

    public final void setPlaySessionId(@Nullable String str) {
        this.playSessionId = str;
    }

    @Nullable
    public final String getVid() {
        return this.vid;
    }

    public final void setVid(@Nullable String str) {
        this.vid = str;
    }

    @Nullable
    public final String getClipVid() {
        return this.clipVid;
    }

    public final void setClipVid(@Nullable String str) {
        this.clipVid = str;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    public final void setQueueId(@Nullable String str) {
        this.queueId = str;
    }

    @Nullable
    public final Page getFromPage() {
        return this.fromPage;
    }

    public final void setFromPage(@Nullable Page page) {
        this.fromPage = page;
    }

    @Nullable
    public final CodecFormat getCodecFormat() {
        return this.codecFormat;
    }

    public final void setCodecFormat(@Nullable CodecFormat codecFormat) {
        this.codecFormat = codecFormat;
    }

    @Nullable
    /* JADX INFO: renamed from: isHardwareDecode, reason: from getter */
    public final Integer getIsHardwareDecode() {
        return this.isHardwareDecode;
    }

    public final void setHardwareDecode(@Nullable Integer num) {
        this.isHardwareDecode = num;
    }

    @Nullable
    public final Integer getCodecProfile() {
        return this.codecProfile;
    }

    public final void setCodecProfile(@Nullable Integer num) {
        this.codecProfile = num;
    }

    @Nullable
    public final Integer getPlayBitrate() {
        return this.playBitrate;
    }

    public final void setPlayBitrate(@Nullable Integer num) {
        this.playBitrate = num;
    }

    @Nullable
    public final Integer getVideoModelBitrate() {
        return this.videoModelBitrate;
    }

    public final void setVideoModelBitrate(@Nullable Integer num) {
        this.videoModelBitrate = num;
    }

    @Nullable
    public final Integer getAudioBitrate() {
        return this.audioBitrate;
    }

    public final void setAudioBitrate(@Nullable Integer num) {
        this.audioBitrate = num;
    }

    @Nullable
    public final Long getCacheSizeBeforePlay() {
        return this.cacheSizeBeforePlay;
    }

    public final void setCacheSizeBeforePlay(@Nullable Long l11) {
        this.cacheSizeBeforePlay = l11;
    }

    @Nullable
    public final Long getMediaSize() {
        return this.mediaSize;
    }

    public final void setMediaSize(@Nullable Long l11) {
        this.mediaSize = l11;
    }

    @Nullable
    public final AudioQuality getUserSelectedQuality() {
        return this.userSelectedQuality;
    }

    public final void setUserSelectedQuality(@Nullable AudioQuality audioQuality) {
        this.userSelectedQuality = audioQuality;
    }

    @Nullable
    public final Quality getPlayQuality() {
        return this.playQuality;
    }

    public final void setPlayQuality(@Nullable Quality quality) {
        this.playQuality = quality;
    }

    @Nullable
    public final Quality getTargetQuality() {
        return this.targetQuality;
    }

    public final void setTargetQuality(@Nullable Quality quality) {
        this.targetQuality = quality;
    }

    @Nullable
    public final String getEncodeUserTag() {
        return this.encodeUserTag;
    }

    public final void setEncodeUserTag(@Nullable String str) {
        this.encodeUserTag = str;
    }

    @Nullable
    public final PlayerInfoStatus getPlayerInfoStatus() {
        return this.playerInfoStatus;
    }

    public final void setPlayerInfoStatus(@Nullable PlayerInfoStatus playerInfoStatus) {
        this.playerInfoStatus = playerInfoStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: isVidDegradePlay, reason: from getter */
    public final Integer getIsVidDegradePlay() {
        return this.isVidDegradePlay;
    }

    public final void setVidDegradePlay(@Nullable Integer num) {
        this.isVidDegradePlay = num;
    }

    @Nullable
    public final Integer getDuration() {
        return this.duration;
    }

    public final void setDuration(@Nullable Integer num) {
        this.duration = num;
    }

    @Nullable
    public final AVCacheType getCacheType() {
        return this.cacheType;
    }

    public final void setCacheType(@Nullable AVCacheType aVCacheType) {
        this.cacheType = aVCacheType;
    }

    @Nullable
    public final AVCacheType getPreRenderCacheType() {
        return this.preRenderCacheType;
    }

    public final void setPreRenderCacheType(@Nullable AVCacheType aVCacheType) {
        this.preRenderCacheType = aVCacheType;
    }

    @Nullable
    public final String getPreRenderResult() {
        return this.preRenderResult;
    }

    public final void setPreRenderResult(@Nullable String str) {
        this.preRenderResult = str;
    }

    @Nullable
    public final Integer getPreRenderErrorCode() {
        return this.preRenderErrorCode;
    }

    public final void setPreRenderErrorCode(@Nullable Integer num) {
        this.preRenderErrorCode = num;
    }

    @Nullable
    public final String getPreRenderErrorReason() {
        return this.preRenderErrorReason;
    }

    public final void setPreRenderErrorReason(@Nullable String str) {
        this.preRenderErrorReason = str;
    }

    @Nullable
    public final Integer getQueuePlayCount() {
        return this.queuePlayCount;
    }

    public final void setQueuePlayCount(@Nullable Integer num) {
        this.queuePlayCount = num;
    }

    @Nullable
    public final Integer getQueuePlayIndex() {
        return this.queuePlayIndex;
    }

    public final void setQueuePlayIndex(@Nullable Integer num) {
        this.queuePlayIndex = num;
    }

    @Nullable
    public final Quality getPreloadQuality() {
        return this.preloadQuality;
    }

    public final void setPreloadQuality(@Nullable Quality quality) {
        this.preloadQuality = quality;
    }

    @Nullable
    public final PreloadQualityDisableType getPreloadQualityDisableType() {
        return this.preloadQualityDisableType;
    }

    public final void setPreloadQualityDisableType(@Nullable PreloadQualityDisableType preloadQualityDisableType) {
        this.preloadQualityDisableType = preloadQualityDisableType;
    }

    @Nullable
    public final String getPlayReason() {
        return this.playReason;
    }

    public final void setPlayReason(@Nullable String str) {
        this.playReason = str;
    }

    @Nullable
    public final String getPauseReason() {
        return this.pauseReason;
    }

    public final void setPauseReason(@Nullable String str) {
        this.pauseReason = str;
    }

    @Nullable
    /* JADX INFO: renamed from: isPreview, reason: from getter */
    public final Integer getIsPreview() {
        return this.isPreview;
    }

    public final void setPreview(@Nullable Integer num) {
        this.isPreview = num;
    }

    @Nullable
    /* JADX INFO: renamed from: isPreRender, reason: from getter */
    public final Integer getIsPreRender() {
        return this.isPreRender;
    }

    public final void setPreRender(@Nullable Integer num) {
        this.isPreRender = num;
    }

    @Nullable
    public final Integer getWidth() {
        return this.width;
    }

    public final void setWidth(@Nullable Integer num) {
        this.width = num;
    }

    @Nullable
    public final Integer getHeight() {
        return this.height;
    }

    public final void setHeight(@Nullable Integer num) {
        this.height = num;
    }

    @Nullable
    /* JADX INFO: renamed from: isSuperResolution, reason: from getter */
    public final Integer getIsSuperResolution() {
        return this.isSuperResolution;
    }

    public final void setSuperResolution(@Nullable Integer num) {
        this.isSuperResolution = num;
    }

    @Nullable
    public final Integer getSrResult() {
        return this.srResult;
    }

    public final void setSrResult(@Nullable Integer num) {
        this.srResult = num;
    }

    @Nullable
    public final String getQueueName() {
        return this.queueName;
    }

    public final void setQueueName(@Nullable String str) {
        this.queueName = str;
    }

    @Nullable
    public final Float getVideoFps() {
        return this.videoFps;
    }

    public final void setVideoFps(@Nullable Float f11) {
        this.videoFps = f11;
    }

    @Nullable
    public final String getVideoModelType() {
        return this.videoModelType;
    }

    public final void setVideoModelType(@Nullable String str) {
        this.videoModelType = str;
    }

    @Nullable
    /* JADX INFO: renamed from: isDashSource, reason: from getter */
    public final Integer getIsDashSource() {
        return this.isDashSource;
    }

    public final void setDashSource(@Nullable Integer num) {
        this.isDashSource = num;
    }

    @Nullable
    public final PlayerSubType getPlayerSubType() {
        return this.playerSubType;
    }

    public final void setPlayerSubType(@Nullable PlayerSubType playerSubType) {
        this.playerSubType = playerSubType;
    }

    @Nullable
    public final PlayAction getPlayActionType() {
        return this.playActionType;
    }

    public final void setPlayActionType(@Nullable PlayAction playAction) {
        this.playActionType = playAction;
    }

    @Nullable
    public final String getMediaTagName() {
        return this.mediaTagName;
    }

    public final void setMediaTagName(@Nullable String str) {
        this.mediaTagName = str;
    }

    @Nullable
    public final Integer getOriginalDuration() {
        return this.originalDuration;
    }

    public final void setOriginalDuration(@Nullable Integer num) {
        this.originalDuration = num;
    }

    @Nullable
    public final String getFirstGenres() {
        return this.firstGenres;
    }

    public final void setFirstGenres(@Nullable String str) {
        this.firstGenres = str;
    }

    @Nullable
    public final String getSecondGenres() {
        return this.secondGenres;
    }

    public final void setSecondGenres(@Nullable String str) {
        this.secondGenres = str;
    }

    @Nullable
    public final String getFirstGenreIds() {
        return this.firstGenreIds;
    }

    public final void setFirstGenreIds(@Nullable String str) {
        this.firstGenreIds = str;
    }

    @Nullable
    public final String getSecondGenreIds() {
        return this.secondGenreIds;
    }

    public final void setSecondGenreIds(@Nullable String str) {
        this.secondGenreIds = str;
    }

    @Nullable
    public final Integer getHeadMuteDuration() {
        return this.headMuteDuration;
    }

    public final void setHeadMuteDuration(@Nullable Integer num) {
        this.headMuteDuration = num;
    }

    @Nullable
    public final Integer getTailMuteDuration() {
        return this.tailMuteDuration;
    }

    public final void setTailMuteDuration(@Nullable Integer num) {
        this.tailMuteDuration = num;
    }

    @Nullable
    public final Integer getNeedSkipMuteFragment() {
        return this.needSkipMuteFragment;
    }

    public final void setNeedSkipMuteFragment(@Nullable Integer num) {
        this.needSkipMuteFragment = num;
    }

    @Nullable
    public final String getDataSource() {
        return this.dataSource;
    }

    public final void setDataSource(@Nullable String str) {
        this.dataSource = str;
    }

    @Nullable
    public final String getCandidateStage() {
        return this.candidateStage;
    }

    public final void setCandidateStage(@Nullable String str) {
        this.candidateStage = str;
    }

    @Nullable
    public final Double getRerankScore() {
        return this.rerankScore;
    }

    public final void setRerankScore(@Nullable Double d11) {
        this.rerankScore = d11;
    }

    @Nullable
    public final Map<String, Float> getRecommendParams() {
        return this.recommendParams;
    }

    public final void setRecommendParams(@Nullable Map<String, Float> map) {
        this.recommendParams = map;
    }

    @Nullable
    public final String getListenMode() {
        return this.listenMode;
    }

    public final void setListenMode(@Nullable String str) {
        this.listenMode = str;
    }

    @Nullable
    public final String getListenTogetherType() {
        return this.listenTogetherType;
    }

    public final void setListenTogetherType(@Nullable String str) {
        this.listenTogetherType = str;
    }

    @Nullable
    public final String getTrialQuality() {
        return this.trialQuality;
    }

    public final void setTrialQuality(@Nullable String str) {
        this.trialQuality = str;
    }

    @Nullable
    public final AVInfo getAvInfo() {
        return this.avInfo;
    }

    public final void setAvInfo(@Nullable AVInfo aVInfo) {
        this.avInfo = aVInfo;
    }

    @Nullable
    public final Integer getHasSkippedHeadFragment() {
        return this.hasSkippedHeadFragment;
    }

    public final void setHasSkippedHeadFragment(@Nullable Integer num) {
        this.hasSkippedHeadFragment = num;
    }

    @Nullable
    public final Integer getHasSkippedTailFragment() {
        return this.hasSkippedTailFragment;
    }

    public final void setHasSkippedTailFragment(@Nullable Integer num) {
        this.hasSkippedTailFragment = num;
    }

    @Nullable
    /* JADX INFO: renamed from: isInstrumental, reason: from getter */
    public final Boolean getIsInstrumental() {
        return this.isInstrumental;
    }

    public final void setInstrumental(@Nullable Boolean bool) {
        this.isInstrumental = bool;
    }

    @Nullable
    public final Integer getColdStartPlayCount() {
        return this.coldStartPlayCount;
    }

    public final void setColdStartPlayCount(@Nullable Integer num) {
        this.coldStartPlayCount = num;
    }

    @Nullable
    public final String getSimIdV3() {
        return this.simIdV3;
    }

    public final void setSimIdV3(@Nullable String str) {
        this.simIdV3 = str;
    }

    public AVPerformanceEventContext() {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 112322).isSupported;
        }
    }

    public AVPerformanceEventContext(@NotNull Parcel parcel) {
        super(parcel);
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) parcel, (Object) this, changeQuickRedirect2, false, 112323).isSupported) {
            this.playSessionId = parcel.readString();
            this.vid = parcel.readString();
            this.queueId = parcel.readString();
            String string = parcel.readString();
            this.fromPage = new Page(string == null ? "" : string);
            this.codecFormat = CodecFormat.INSTANCE.b(parcel.readString());
            this.isHardwareDecode = Integer.valueOf(parcel.readInt());
            this.codecProfile = Integer.valueOf(parcel.readInt());
            this.playBitrate = Integer.valueOf(parcel.readInt());
            this.videoModelBitrate = Integer.valueOf(parcel.readInt());
            this.audioBitrate = Integer.valueOf(parcel.readInt());
            this.cacheSizeBeforePlay = Long.valueOf(parcel.readLong());
            this.mediaSize = Long.valueOf(parcel.readLong());
            this.userSelectedQuality = AudioQuality.INSTANCE.h(parcel.readString());
            Quality.Companion companion = Quality.INSTANCE;
            Map<String, Float> map = null;
            this.playQuality = Quality.Companion.c(companion, parcel.readString(), null, 2, null);
            this.targetQuality = Quality.Companion.c(companion, parcel.readString(), null, 2, null);
            this.encodeUserTag = parcel.readString();
            this.playerInfoStatus = PlayerInfoStatus.INSTANCE.a(parcel.readString());
            this.isVidDegradePlay = Integer.valueOf(parcel.readInt());
            this.duration = Integer.valueOf(parcel.readInt());
            AVCacheType.Companion companion2 = AVCacheType.INSTANCE;
            this.cacheType = companion2.a(parcel.readString());
            this.preRenderCacheType = companion2.a(parcel.readString());
            this.preRenderResult = parcel.readString();
            Integer numValueOf = Integer.valueOf(parcel.readInt());
            this.preRenderErrorCode = numValueOf.intValue() >= 0 ? numValueOf : null;
            this.preRenderErrorReason = parcel.readString();
            this.queuePlayCount = Integer.valueOf(parcel.readInt());
            this.queuePlayIndex = Integer.valueOf(parcel.readInt());
            this.preloadQuality = Quality.Companion.c(companion, parcel.readString(), null, 2, null);
            this.preloadQualityDisableType = PreloadQualityDisableType.INSTANCE.a(parcel.readString());
            this.playReason = parcel.readString();
            this.isPreview = Integer.valueOf(parcel.readInt());
            this.isPreRender = Integer.valueOf(parcel.readInt());
            this.width = Integer.valueOf(parcel.readInt());
            this.height = Integer.valueOf(parcel.readInt());
            this.isSuperResolution = Integer.valueOf(parcel.readInt());
            this.srResult = Integer.valueOf(parcel.readInt());
            this.videoFps = Float.valueOf(parcel.readFloat());
            this.videoModelType = parcel.readString();
            this.isDashSource = Integer.valueOf(parcel.readInt());
            PlayerSubType.Companion companion3 = PlayerSubType.INSTANCE;
            String string2 = parcel.readString();
            this.playerSubType = companion3.a(string2 == null ? "" : string2);
            PlayAction.Companion companion4 = PlayAction.INSTANCE;
            String string3 = parcel.readString();
            this.playActionType = companion4.a(string3 == null ? "" : string3);
            this.pauseReason = parcel.readString();
            this.mediaTagName = parcel.readString();
            this.originalDuration = Integer.valueOf(parcel.readInt());
            this.firstGenres = parcel.readString();
            this.secondGenres = parcel.readString();
            this.firstGenreIds = parcel.readString();
            this.secondGenreIds = parcel.readString();
            this.headMuteDuration = Integer.valueOf(parcel.readInt());
            this.tailMuteDuration = Integer.valueOf(parcel.readInt());
            this.needSkipMuteFragment = Integer.valueOf(parcel.readInt());
            this.dataSource = parcel.readString();
            this.candidateStage = parcel.readString();
            this.listenMode = parcel.readString();
            this.listenTogetherType = parcel.readString();
            this.trialQuality = parcel.readString();
            this.hasSkippedHeadFragment = Integer.valueOf(parcel.readInt());
            this.hasSkippedTailFragment = Integer.valueOf(parcel.readInt());
            this.isInstrumental = Boolean.valueOf(parcel.readInt() == 1);
            Integer numValueOf2 = Integer.valueOf(parcel.readInt());
            this.coldStartPlayCount = numValueOf2.intValue() >= 0 ? numValueOf2 : null;
            String string4 = parcel.readString();
            this.simIdV3 = string4 != null ? string4 : "";
            Double dValueOf = Double.valueOf(parcel.readDouble());
            this.rerankScore = Double.isNaN(dValueOf.doubleValue()) ? null : dValueOf;
            Map<String, Float> mapC = ParcelExtKt.c(parcel, String.class, Float.class);
            if (mapC != null && (!mapC.isEmpty())) {
                map = mapC;
            }
            this.recommendParams = map;
        }
    }

    @Override // com.luna.common.tea.EventContext, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel parcel, int flags) {
        String value;
        String value2;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) parcel, flags, (Object) this, changeQuickRedirect2, false, 112321).isSupported) {
            super.writeToParcel(parcel, flags);
            parcel.writeString(this.playSessionId);
            parcel.writeString(this.vid);
            parcel.writeString(this.queueId);
            Page page = this.fromPage;
            parcel.writeString(page != null ? page.getName() : null);
            CodecFormat codecFormat = this.codecFormat;
            parcel.writeString(codecFormat != null ? codecFormat.getValue() : null);
            Integer num = this.isHardwareDecode;
            parcel.writeInt(num != null ? num.intValue() : -1);
            Integer num2 = this.codecProfile;
            parcel.writeInt(num2 != null ? num2.intValue() : -1);
            Integer num3 = this.playBitrate;
            parcel.writeInt(num3 != null ? num3.intValue() : -1);
            Integer num4 = this.videoModelBitrate;
            parcel.writeInt(num4 != null ? num4.intValue() : -1);
            Integer num5 = this.audioBitrate;
            parcel.writeInt(num5 != null ? num5.intValue() : -1);
            Long l11 = this.cacheSizeBeforePlay;
            parcel.writeLong(l11 != null ? l11.longValue() : -1L);
            Long l12 = this.mediaSize;
            parcel.writeLong(l12 != null ? l12.longValue() : -1L);
            AudioQuality audioQuality = this.userSelectedQuality;
            parcel.writeString(audioQuality != null ? audioQuality.getLabel() : null);
            Quality quality = this.playQuality;
            parcel.writeString(quality != null ? quality.getServerKey() : null);
            Quality quality2 = this.targetQuality;
            parcel.writeString(quality2 != null ? quality2.getServerKey() : null);
            parcel.writeString(this.encodeUserTag);
            PlayerInfoStatus playerInfoStatus = this.playerInfoStatus;
            parcel.writeString(playerInfoStatus != null ? playerInfoStatus.getValue() : null);
            Integer num6 = this.isVidDegradePlay;
            parcel.writeInt(num6 != null ? num6.intValue() : -1);
            Integer num7 = this.duration;
            parcel.writeInt(num7 != null ? num7.intValue() : -1);
            AVCacheType aVCacheType = this.cacheType;
            parcel.writeString(aVCacheType != null ? aVCacheType.getValue() : null);
            AVCacheType aVCacheType2 = this.preRenderCacheType;
            parcel.writeString(aVCacheType2 != null ? aVCacheType2.getValue() : null);
            parcel.writeString(this.preRenderResult);
            Integer num8 = this.preRenderErrorCode;
            parcel.writeInt(num8 != null ? num8.intValue() : -1);
            parcel.writeString(this.preRenderErrorReason);
            Integer num9 = this.queuePlayCount;
            parcel.writeInt(num9 != null ? num9.intValue() : -1);
            Integer num10 = this.queuePlayIndex;
            parcel.writeInt(num10 != null ? num10.intValue() : -1);
            Quality quality3 = this.preloadQuality;
            parcel.writeString(quality3 != null ? quality3.getServerKey() : null);
            PreloadQualityDisableType preloadQualityDisableType = this.preloadQualityDisableType;
            parcel.writeString(preloadQualityDisableType != null ? preloadQualityDisableType.getValue() : null);
            parcel.writeString(this.playReason);
            Integer num11 = this.isPreview;
            parcel.writeInt(num11 != null ? num11.intValue() : -1);
            Integer num12 = this.isPreRender;
            parcel.writeInt(num12 != null ? num12.intValue() : -1);
            Integer num13 = this.width;
            parcel.writeInt(num13 != null ? num13.intValue() : -1);
            Integer num14 = this.height;
            parcel.writeInt(num14 != null ? num14.intValue() : -1);
            Integer num15 = this.isSuperResolution;
            parcel.writeInt(num15 != null ? num15.intValue() : -1);
            Integer num16 = this.srResult;
            parcel.writeInt(num16 != null ? num16.intValue() : -1);
            Float f11 = this.videoFps;
            parcel.writeFloat(f11 != null ? f11.floatValue() : -1.0f);
            String str = this.videoModelType;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            parcel.writeString(str);
            Integer num17 = this.isDashSource;
            parcel.writeInt(num17 != null ? num17.intValue() : -1);
            PlayerSubType playerSubType = this.playerSubType;
            if (playerSubType == null || (value = playerSubType.getValue()) == null) {
                value = "";
            }
            parcel.writeString(value);
            PlayAction playAction = this.playActionType;
            if (playAction != null && (value2 = playAction.getValue()) != null) {
                str2 = value2;
            }
            parcel.writeString(str2);
            parcel.writeString(this.pauseReason);
            parcel.writeString(this.mediaTagName);
            Integer num18 = this.originalDuration;
            parcel.writeInt(num18 != null ? num18.intValue() : -1);
            parcel.writeString(this.firstGenres);
            parcel.writeString(this.secondGenres);
            parcel.writeString(this.firstGenreIds);
            parcel.writeString(this.secondGenreIds);
            Integer num19 = this.headMuteDuration;
            parcel.writeInt(num19 != null ? num19.intValue() : 0);
            Integer num20 = this.tailMuteDuration;
            parcel.writeInt(num20 != null ? num20.intValue() : 0);
            Integer num21 = this.needSkipMuteFragment;
            parcel.writeInt(num21 != null ? num21.intValue() : 0);
            parcel.writeString(this.dataSource);
            parcel.writeString(this.candidateStage);
            parcel.writeString(this.listenMode);
            parcel.writeString(this.listenTogetherType);
            parcel.writeString(this.trialQuality);
            Integer num22 = this.hasSkippedHeadFragment;
            parcel.writeInt(num22 != null ? num22.intValue() : 0);
            Integer num23 = this.hasSkippedTailFragment;
            parcel.writeInt(num23 != null ? num23.intValue() : 0);
            parcel.writeInt(Intrinsics.areEqual(this.isInstrumental, Boolean.TRUE) ? 1 : 0);
            Integer num24 = this.coldStartPlayCount;
            parcel.writeInt(num24 != null ? num24.intValue() : -1);
            parcel.writeString(this.simIdV3);
            Double d11 = this.rerankScore;
            parcel.writeDouble(d11 != null ? d11.doubleValue() : Double.NaN);
            ParcelExtKt.e(parcel, this.recommendParams);
        }
    }

    @Override // com.luna.common.tea.EventContext
    public void update(@NotNull EventContext eventContext) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) eventContext, (Object) this, changeQuickRedirect2, false, 112324).isSupported) {
            super.update(eventContext);
            if (eventContext instanceof AVPerformanceEventContext) {
                AVPerformanceEventContext aVPerformanceEventContext = (AVPerformanceEventContext) eventContext;
                this.playSessionId = aVPerformanceEventContext.playSessionId;
                this.vid = aVPerformanceEventContext.vid;
                this.queueId = eventContext.getQueueType();
                AVPerformanceEventContext aVPerformanceEventContext2 = (AVPerformanceEventContext) eventContext;
                this.fromPage = aVPerformanceEventContext2.fromPage;
                this.codecFormat = aVPerformanceEventContext2.codecFormat;
                this.isHardwareDecode = aVPerformanceEventContext2.isHardwareDecode;
                this.codecProfile = aVPerformanceEventContext2.codecProfile;
                this.playBitrate = aVPerformanceEventContext2.playBitrate;
                this.videoModelBitrate = aVPerformanceEventContext2.videoModelBitrate;
                this.audioBitrate = aVPerformanceEventContext2.audioBitrate;
                this.cacheSizeBeforePlay = aVPerformanceEventContext2.cacheSizeBeforePlay;
                this.mediaSize = aVPerformanceEventContext2.mediaSize;
                this.userSelectedQuality = aVPerformanceEventContext2.userSelectedQuality;
                this.playQuality = aVPerformanceEventContext2.playQuality;
                this.targetQuality = aVPerformanceEventContext2.targetQuality;
                this.encodeUserTag = aVPerformanceEventContext2.encodeUserTag;
                this.playerInfoStatus = aVPerformanceEventContext2.playerInfoStatus;
                this.isVidDegradePlay = aVPerformanceEventContext2.isVidDegradePlay;
                this.duration = aVPerformanceEventContext2.duration;
                this.cacheType = aVPerformanceEventContext2.cacheType;
                this.preRenderCacheType = aVPerformanceEventContext2.preRenderCacheType;
                this.preRenderResult = aVPerformanceEventContext2.preRenderResult;
                this.preRenderErrorCode = aVPerformanceEventContext2.preRenderErrorCode;
                this.preRenderErrorReason = aVPerformanceEventContext2.preRenderErrorReason;
                this.queuePlayCount = aVPerformanceEventContext2.queuePlayCount;
                this.queuePlayIndex = aVPerformanceEventContext2.queuePlayIndex;
                this.preloadQuality = aVPerformanceEventContext2.preloadQuality;
                this.preloadQualityDisableType = aVPerformanceEventContext2.preloadQualityDisableType;
                this.playReason = aVPerformanceEventContext2.playReason;
                this.isPreview = aVPerformanceEventContext2.isPreview;
                this.isPreRender = aVPerformanceEventContext2.isPreRender;
                this.width = aVPerformanceEventContext2.width;
                this.height = aVPerformanceEventContext2.height;
                this.isSuperResolution = aVPerformanceEventContext2.isSuperResolution;
                this.srResult = aVPerformanceEventContext2.srResult;
                this.videoFps = aVPerformanceEventContext2.videoFps;
                this.videoModelType = aVPerformanceEventContext2.videoModelType;
                this.isDashSource = aVPerformanceEventContext2.isDashSource;
                this.playerSubType = aVPerformanceEventContext2.playerSubType;
                this.playActionType = aVPerformanceEventContext2.playActionType;
                this.pauseReason = aVPerformanceEventContext2.pauseReason;
                this.mediaTagName = aVPerformanceEventContext2.mediaTagName;
                this.originalDuration = aVPerformanceEventContext2.originalDuration;
                this.firstGenres = aVPerformanceEventContext2.firstGenres;
                this.firstGenreIds = aVPerformanceEventContext2.firstGenreIds;
                this.secondGenres = aVPerformanceEventContext2.secondGenres;
                this.secondGenreIds = aVPerformanceEventContext2.secondGenreIds;
                this.headMuteDuration = aVPerformanceEventContext2.headMuteDuration;
                this.tailMuteDuration = aVPerformanceEventContext2.tailMuteDuration;
                this.needSkipMuteFragment = aVPerformanceEventContext2.needSkipMuteFragment;
                this.dataSource = aVPerformanceEventContext2.dataSource;
                this.candidateStage = aVPerformanceEventContext2.candidateStage;
                this.listenMode = aVPerformanceEventContext2.listenMode;
                this.listenTogetherType = aVPerformanceEventContext2.listenTogetherType;
                this.trialQuality = aVPerformanceEventContext2.trialQuality;
                this.avInfo = aVPerformanceEventContext2.avInfo;
                this.hasSkippedHeadFragment = aVPerformanceEventContext2.hasSkippedHeadFragment;
                this.hasSkippedTailFragment = aVPerformanceEventContext2.hasSkippedTailFragment;
                this.isInstrumental = aVPerformanceEventContext2.isInstrumental;
                this.coldStartPlayCount = aVPerformanceEventContext2.coldStartPlayCount;
                this.simIdV3 = aVPerformanceEventContext2.simIdV3;
                this.rerankScore = aVPerformanceEventContext2.rerankScore;
                this.recommendParams = aVPerformanceEventContext2.recommendParams;
            }
        }
    }

    @Override // com.luna.common.tea.EventContext
    @NotNull
    public EventContext newInstance() {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 112318);
            if (patchProxyResultProxy.isSupported) {
                return (EventContext) patchProxyResultProxy.result;
            }
        }
        return new AVPerformanceEventContext();
    }

    @Override // com.luna.common.tea.EventContext
    @NotNull
    public List<Object> getReflectSource() {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect2, false, 112319);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        return CollectionsKt__CollectionsKt.listOfNotNull(this, this.avInfo);
    }

    /* JADX INFO: renamed from: com.luna.biz.playing.player.tea.performance.av.AVPerformanceEventContext$CREATOR, reason: from kotlin metadata */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u001f\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/luna/biz/playing/player/tea/performance/av/AVPerformanceEventContext$CREATOR;", "Landroid/os/Parcelable$Creator;", "Lcom/luna/common/tea/EventContext;", "<init>", "()V", "createFromParcel", "parcel", "Landroid/os/Parcel;", "newArray", "", "size", "", "(I)[Lcom/luna/common/tea/EventContext;", "biz-playing-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements Parcelable.Creator<EventContext> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static ChangeQuickRedirect f158113a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f158113a;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 112317).isSupported;
            }
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public EventContext createFromParcel(@NotNull Parcel parcel) {
            ChangeQuickRedirect changeQuickRedirect = f158113a;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) parcel, (Object) this, changeQuickRedirect, false, 112315);
                if (patchProxyResultProxy.isSupported) {
                    return (EventContext) patchProxyResultProxy.result;
                }
            }
            if (Android17AdaptSettingsKt.a().getEnableParcelSizeCheckAdapt()) {
                return new AVPerformanceEventContext(parcel);
            }
            return EventContext.INSTANCE.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EventContext[] newArray(int i11) {
            ChangeQuickRedirect changeQuickRedirect = f158113a;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(i11, (Object) this, changeQuickRedirect, false, 112316);
                if (patchProxyResultProxy.isSupported) {
                    return (EventContext[]) patchProxyResultProxy.result;
                }
            }
            if (Android17AdaptSettingsKt.a().getEnableParcelSizeCheckAdapt()) {
                return new AVPerformanceEventContext[i11];
            }
            return EventContext.INSTANCE.newArray(i11);
        }
    }
}
