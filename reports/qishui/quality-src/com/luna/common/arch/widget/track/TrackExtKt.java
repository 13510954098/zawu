package com.luna.common.arch.widget.track;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.StringRes;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.common.arch.ab.ArtistSortLikeBadgeExp;
import com.luna.common.arch.ab.ItemShowAddToQueueIconExp;
import com.luna.common.arch.aboad.AbroadManager;
import com.luna.common.arch.asset.PossessionManager;
import com.luna.common.arch.color.BaseColors;
import com.luna.common.arch.commercial.digital.DigitalAssetInfoExtKt;
import com.luna.common.arch.commercial.digital.DigitalCheckStatus;
import com.luna.common.arch.commercial.digital.DigitalCheckStatusKt;
import com.luna.common.arch.config.PlayListCoverABConfig;
import com.luna.common.arch.config.RecommendTrackValueConfigKt;
import com.luna.common.arch.db.entity.AITrack;
import com.luna.common.arch.db.entity.AvailableStatus;
import com.luna.common.arch.db.entity.DisplayHint;
import com.luna.common.arch.db.entity.QualityBenefitInfo;
import com.luna.common.arch.db.entity.QualityProperty;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.db.entity.TrackLyric;
import com.luna.common.arch.db.entity.WarnInfo;
import com.luna.common.arch.db.entity.WarnType;
import com.luna.common.arch.db.entity.lyrics.NetLyricType;
import com.luna.common.arch.db.entity.lyrics.NetLyricsLanguage;
import com.luna.common.arch.download.TrackDownloadable;
import com.luna.common.arch.ext.PlayableUIExtKt;
import com.luna.common.arch.img.std.ImageExtKt;
import com.luna.common.arch.img.std.LunaImageSize;
import com.luna.common.arch.net.entity.BitRateInfo;
import com.luna.common.arch.net.entity.LabelDetail;
import com.luna.common.arch.net.entity.NetArtistLink;
import com.luna.common.arch.net.entity.NetColour;
import com.luna.common.arch.net.entity.UrlInfo;
import com.luna.common.arch.net.entity.track.LimitedFreeTrackValue;
import com.luna.common.arch.net.entity.track.LimitedFreeTrackValueKt;
import com.luna.common.arch.net.entity.track.NetLimitedFreeInfo;
import com.luna.common.arch.net.entity.track.NetPlayerColors;
import com.luna.common.arch.net.entity.url.TrackCoverFormat;
import com.luna.common.arch.net.entity.url.UrlInfoFormat;
import com.luna.common.arch.net.entity.user.UserBrief;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.arch.playable.TrackPlayable;
import com.luna.common.arch.playable.param.ToListTrackViewDataParam;
import com.luna.common.arch.spannable.RoundBackgroundSpan;
import com.luna.common.arch.sync.CollectState;
import com.luna.common.arch.sync.MediaCollectService;
import com.luna.common.arch.sync.MediaCollectServiceKt;
import com.luna.common.arch.tea.LoginEventContext;
import com.luna.common.arch.util.richtext.widget.SoundWaveSpanKt;
import com.luna.common.arch.util.system.ViewZoomUtilKt;
import com.luna.common.arch.widget.ExplicitExtKt;
import com.luna.common.arch.widget.collect.CollectViewData;
import com.luna.common.arch.widget.span.SubTitleSpan;
import com.luna.common.arch.widget.track.download.DownloadTrackViewData;
import com.luna.common.arch.widget.track.history.HistoryTrackViewData;
import com.luna.common.arch.widget.track.manage.ManageTrackViewData;
import com.luna.common.arch.widget.track.playlist.ListTrackViewData;
import com.luna.common.arch.widget.track.tag.TrackTagExtKt;
import com.luna.common.arch.widget.video.ListItemScene;
import com.luna.common.download.DownloadManager;
import com.luna.common.download.DownloadState;
import com.luna.common.image.ImageSize;
import com.luna.common.image.ImageTemplateType;
import com.luna.common.player.quality.Quality;
import com.luna.common.ui.iconfont.CustomTypefaceSpan;
import com.luna.common.ui.util.UIUtils;
import com.luna.common.util.ContextUtil;
import com.luna.common.util.DeviceUtil;
import com.luna.common.util.ext.BooleanExtKt;
import com.luna.common.util.ext.MathExtKt;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.music.R;
import com.ss.android.cert.manager.constants.EventConstant;
import com.ss.ttvideoengine.model.SubInfo;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\u001a\n\u0010\u0005\u001a\u00020\u0003*\u00020\u0004\u001a\u001e\u0010\u0006\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0001\u001a.\u0010\u0006\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\b\u001a.\u0010\r\u001a\u00020\u0001*\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\u00012\b\b\u0002\u0010\f\u001a\u00020\b\u001a\u0016\u0010\u000e\u001a\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\u0016\u0010\u0011\u001a\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a&\u0010\u000e\u001a\u00020\u0003*\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b\u001a\u0016\u0010\u0014\u001a\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\u0016\u0010\u0015\u001a\u00020\u0003*\u00020\u00042\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a&\u0010\u0014\u001a\u00020\u0003*\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0013\u001a\u00020\b\u001a&\u0010\u0016\u001a\u00020\u0003*\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0002\u001a\u0014\u0010\u0017\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001a\u0014\u0010\u001a\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001a\u001e\u0010\u001b\u001a\u00020\u0003*\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001a\n\u0010\u001d\u001a\u00020\u0003*\u00020\u0003\u001a\n\u0010\u001e\u001a\u00020\u0003*\u00020\u0003\u001a\u0014\u0010\u001f\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001a\n\u0010 \u001a\u00020\u0003*\u00020\u0003\u001a\u001c\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"*\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\b\u001a\u001c\u0010!\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"*\u00020%2\b\b\u0002\u0010$\u001a\u00020\b\u001a\u001c\u0010&\u001a\u00020#*\u00020\u00042\u0006\u0010'\u001a\u00020#2\b\b\u0002\u0010$\u001a\u00020\b\u001a\u001c\u0010(\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\"*\u00020\u00042\b\b\u0002\u0010$\u001a\u00020\b\u001a\n\u0010)\u001a\u00020\u0003*\u00020\u0003\u001a\u0014\u0010*\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001a\u0014\u0010+\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001a\u001c\u0010,\u001a\u00020\u0003*\u00020\u00032\u0006\u0010-\u001a\u00020\u00012\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001ay\u0010.\u001a\u00020\u0003*\u00020\u00032\u0006\u0010-\u001a\u00020\u00012\n\b\u0003\u0010/\u001a\u0004\u0018\u00010#2\b\b\u0002\u00100\u001a\u00020\b2\b\b\u0001\u00101\u001a\u00020#2\n\b\u0002\u00102\u001a\u0004\u0018\u00010\u00192\b\b\u0002\u00103\u001a\u00020#2\b\b\u0002\u00104\u001a\u00020#2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u00192\n\b\u0003\u00106\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u00107\u001a\n\u00108\u001a\u00020\u0003*\u00020\u0003\u001a\n\u00109\u001a\u00020\u0003*\u00020\u0003\u001a\u0014\u0010:\u001a\u00020\u0003*\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0019\u001aE\u0010;\u001a\u00020\u0003*\u00020\u00032\b\b\u0001\u0010<\u001a\u00020#2\n\b\u0003\u0010=\u001a\u0004\u0018\u00010#2\n\b\u0003\u00106\u001a\u0004\u0018\u00010#2\b\b\u0002\u0010>\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u0019¢\u0006\u0002\u0010?\u001a1\u0010@\u001a\u00020\u0003*\u00020\u00032\b\b\u0001\u0010<\u001a\u00020#2\n\b\u0003\u0010=\u001a\u0004\u0018\u00010#2\n\b\u0003\u00106\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010A\u001aL\u0010B\u001a\u00020\u0003*\u00020\u00042\b\b\u0002\u0010C\u001a\u00020\b2\b\b\u0002\u0010D\u001a\u00020\b2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010F\u001a\u00020\b2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001aJ\u0010I\u001a\u00020\u0003*\u00020\u00042\u0006\u0010C\u001a\u00020\b2\u0006\u0010D\u001a\u00020\b2\b\u0010E\u001a\u0004\u0018\u00010\u00012\u0006\u0010F\u001a\u00020\b2\b\u0010G\u001a\u0004\u0018\u00010H2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010J\u001a\u00020\bH\u0000\u001aL\u0010K\u001a\u00020\u0003*\u00020\u00042\b\b\u0002\u0010C\u001a\u00020\b2\b\b\u0002\u0010D\u001a\u00020\b2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010F\u001a\u00020\b2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001aj\u0010L\u001a\u00020\u0003*\u00020\u00042\u0006\u0010C\u001a\u00020\b2\b\b\u0002\u0010D\u001a\u00020\b2\n\b\u0002\u0010E\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010F\u001a\u00020\b2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010H2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\b2\b\b\u0002\u0010J\u001a\u00020\b2\b\b\u0002\u0010\u0012\u001a\u00020\bH\u0002\u001a\u0016\u0010M\u001a\u00020\b*\u0004\u0018\u00010\u00102\u0006\u0010\u0013\u001a\u00020\bH\u0002\u001a\u0016\u0010N\u001a\u00020\u0001*\u00020\u00042\n\b\u0002\u0010O\u001a\u0004\u0018\u00010P\u001a\n\u0010Q\u001a\u00020\u0001*\u00020\u0004\u001a\f\u0010Q\u001a\u00020\u0001*\u0004\u0018\u00010R\u001a\b\u0010S\u001a\u00020TH\u0002\u001a'\u0010N\u001a\u00020\u0001*\u00020\u00042\n\b\u0002\u0010U\u001a\u0004\u0018\u00010#2\n\b\u0002\u00105\u001a\u0004\u0018\u00010#¢\u0006\u0002\u0010V\u001a\n\u0010W\u001a\u00020\b*\u00020\u0004\u001a\n\u0010X\u001a\u00020\b*\u00020\u0004\u001a\u0011\u0010Y\u001a\u0004\u0018\u00010#*\u00020\u0004¢\u0006\u0002\u0010Z\u001a\n\u0010[\u001a\u00020\b*\u00020\u0004\u001a\n\u0010\\\u001a\u00020\b*\u00020\u0004\u001a\n\u0010]\u001a\u00020\b*\u00020\u0004\u001a\n\u0010^\u001a\u00020\b*\u00020\u0004\u001a\n\u0010_\u001a\u00020\b*\u00020\u0004\u001a\n\u0010`\u001a\u00020\b*\u00020\u0004\u001a\n\u0010a\u001a\u00020b*\u00020\u0004\u001a\n\u0010c\u001a\u00020\b*\u00020\u0004\u001a\u0014\u0010d\u001a\u00020\b*\u00020\u00042\b\u0010e\u001a\u0004\u0018\u00010H\u001a\n\u0010f\u001a\u00020\b*\u00020\u0004\u001a\u0014\u0010g\u001a\u00020\b*\u00020\u00042\b\u0010e\u001a\u0004\u0018\u00010h\u001a\n\u0010i\u001a\u00020\b*\u00020\u0004\u001a&\u0010j\u001a\u00020k*\u00020\u00042\u0006\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\u001a\u0010n\u001a\u00020o*\u00020p2\u0006\u0010l\u001a\u00020\b2\u0006\u0010m\u001a\u00020\b\u001a7\u0010q\u001a\u00020r*\u00020\u00042\u0006\u0010s\u001a\u00020t2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010\b2\u0006\u0010v\u001a\u00020\b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0002\u0010w\u001a\u001c\u0010x\u001a\u00020#*\u00020\u00042\u0006\u0010l\u001a\u00020\b2\b\b\u0002\u0010y\u001a\u00020\b\u001a&\u0010z\u001a\u00020#*\u00020\u00042\u0006\u0010l\u001a\u00020\b2\b\b\u0002\u0010y\u001a\u00020\b2\b\b\u0002\u0010{\u001a\u00020\b\u001a\u001c\u0010|\u001a\u00020#*\u00020\u00042\u0006\u0010l\u001a\u00020\b2\b\b\u0002\u0010y\u001a\u00020\b\u001a\u0014\u0010}\u001a\u00020#*\u00020\u00042\b\b\u0002\u0010y\u001a\u00020\b\u001a\n\u0010~\u001a\u00020#*\u00020\u0004\u001a%\u0010\u007f\u001a\u00030\u0080\u0001*\u00020\u00042\f\u0010\u0081\u0001\u001a\u0007\u0012\u0002\b\u00030\u0082\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u001a\f\u0010\u0083\u0001\u001a\u00030\u0084\u0001*\u00020\u0004\u001a\u000b\u0010\u0085\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000e\u0010\u0086\u0001\u001a\u00020#*\u0005\u0018\u00010\u0087\u0001\u001a\u000e\u0010\u0088\u0001\u001a\u00020\b*\u0005\u0018\u00010\u0087\u0001\u001a\u000b\u0010\u0089\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u008a\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u008b\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u008c\u0001\u001a\u00020\u0001*\u00020\u0004\u001a\u000b\u0010\u008d\u0001\u001a\u00020\u0001*\u00020\u0004\u001a\u000b\u0010\u008e\u0001\u001a\u00020#*\u00020\u0004\u001a\u000b\u0010\u008f\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u0090\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u0091\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u0092\u0001\u001a\u00020\b*\u00020\u0004\u001aB\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0094\u0001*\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020H2\u0007\u0010\u0096\u0001\u001a\u00020\b2 \b\u0002\u0010\u0097\u0001\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010H\u0012\u0004\u0012\u00020\b\u0018\u00010\u0098\u0001\u001aA\u0010\u0099\u0001\u001a\u0004\u0018\u00010H*\u00020\u00042\u0007\u0010\u0095\u0001\u001a\u00020H2\u0007\u0010\u0096\u0001\u001a\u00020\b2 \b\u0002\u0010\u0097\u0001\u001a\u0019\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010H\u0012\u0004\u0012\u00020\b\u0018\u00010\u0098\u0001\u001a\u001d\u0010\u009a\u0001\u001a\u00030\u009b\u0001*\u00020\u00042\u0006\u0010e\u001a\u00020H2\u0007\u0010\u0096\u0001\u001a\u00020\b\u001a\u0011\u0010\u009c\u0001\u001a\b\u0012\u0004\u0012\u00020H0\"*\u00020\u0004\u001a\u0013\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020h0\"*\u00020\u0004H\u0007\u001a\u000b\u0010\u009e\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u009f\u0001\u001a\u00020\b*\u00020\u0004\u001a\u0011\u0010 \u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\"*\u00020\u0004\u001a\u0011\u0010¡\u0001\u001a\b\u0012\u0004\u0012\u00020\u00010\"*\u00020\u0004\u001a\u000b\u0010¥\u0001\u001a\u00020#*\u00020\u0004\u001a\u000b\u0010¥\u0001\u001a\u00020#*\u00020%\u001a\u0010\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001*\u0004\u0018\u00010\u0004\u001a\u0010\u0010¦\u0001\u001a\u0005\u0018\u00010§\u0001*\u0004\u0018\u00010%\u001a\u000f\u0010¨\u0001\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0004\u001a\r\u0010©\u0001\u001a\u00020\b*\u0004\u0018\u00010\u0004\u001a\r\u0010ª\u0001\u001a\u00020\u0001*\u0004\u0018\u00010\u0004\u001a\r\u0010«\u0001\u001a\u0004\u0018\u00010\u0001*\u00020\u0004\u001a\u000b\u0010¬\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010\u00ad\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010®\u0001\u001a\u00020\b*\u00020\u0004\u001a\u000b\u0010¯\u0001\u001a\u00020\u0001*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000f\u0010¢\u0001\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010£\u0001\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000\"\u000f\u0010¤\u0001\u001a\u00020#X\u0082T¢\u0006\u0002\n\u0000¨\u0006°\u0001"}, d2 = {"mDefaultAlbumID", "", "getTitle", "", "Lcom/luna/common/arch/db/entity/Track;", "getTitleWithExplicitIcon", "getSubtitle", "isHideSubtitleAlbumName", "", "separate", "artistNameSeparate", "albumSeparate", "artistNameFirst", "getTrackSubTitle", "getQueueSubTitle", "limitedFreeInfo", "Lcom/luna/common/arch/net/entity/track/NetLimitedFreeInfo;", "getQueueSubTitleIncludingIapAdsBlock", "showVipForAdsFreeListening", "includeIapAdsBlock", "getQueueSubTitleWithAiIcon", "getQueueSubTitleWithAiIconIncludingIapAdsBlock", "buildQueueSubTitleWithAiIcon", "insertVipIcon", "textScale", "", "insertAdsFreeListeningTag", "insertAiIcon", "title", "insertMV", "insertMVIcon", "insertSearchMVIcon", "insertVideo", "getPlayPageBackgroundColorList", "", "", "withAlpha", "Lcom/luna/common/arch/db/entity/AITrack;", "getPlayPageBaseColor", "index", "getPlayPageBaseColors", "insertVipDownloadIcon", "insertPayIcon", "insertOriginIcon", "insertNewReleaseIcon", "tag", "insertTagWithBackground", "tagColor", "isIcon", "bgColor", "bgAlpha", "radius", "margin", "height", "dimen", "(Ljava/lang/CharSequence;Ljava/lang/String;Ljava/lang/Integer;ZILjava/lang/Float;IILjava/lang/Float;Ljava/lang/Integer;F)Ljava/lang/CharSequence;", "appendVipIcon", "appendSvipIcon", "insertDownloadedIcon", "insertIcon", "iconRes", "color", "withSpace", "(Ljava/lang/CharSequence;ILjava/lang/Integer;Ljava/lang/Integer;ZF)Ljava/lang/CharSequence;", "appendIcon", "(Ljava/lang/CharSequence;ILjava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/CharSequence;", "getSubTitleWithIcon", "downloaded", "hideAlbumName", "releaseTag", "showVipDownloadIcon", "audioQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "getSubTitleWithIconAndAiTag", "showAiTag", "getSubTitleWithIconV2", "buildSubTitleWithIconV2", "shouldShowAdsFreeListeningLabel", "getCoverUrl", SubInfo.KEY_FORMAT, "Lcom/luna/common/arch/net/entity/url/UrlInfoFormat;", "getPlayPageCoverUrl", "Lcom/luna/common/arch/net/entity/UrlInfo;", "getImageSize", "Lcom/luna/common/image/ImageSize;", "width", "(Lcom/luna/common/arch/db/entity/Track;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "isVipOnly", "needAiWarn", "getWarnType", "(Lcom/luna/common/arch/db/entity/Track;)Ljava/lang/Integer;", "showDigitalIconAble", "isDigitalAssetCanSale", "isDigitalAssetInPreSale", "isDigitalAssetEver", "hasPurchased", "isPurchasedDigitalAssetEver", "checkDigitalAssetInfo", "Lcom/luna/common/arch/commercial/digital/DigitalCheckStatus;", "isOriginal", "needVipDownload", GearStrategyConsts.EV_QUALITY, "onlyVipDownload", "onlyVipCanPlay", "Lcom/luna/common/player/quality/Quality;", "isDownloaded", "toHistoryViewData", "Lcom/luna/common/arch/widget/track/history/HistoryTrackViewData;", "isPlaying", "isPlayerPlaying", "toDownloadViewData", "Lcom/luna/common/arch/widget/track/download/DownloadTrackViewData;", "Lcom/luna/common/arch/download/TrackDownloadable;", "toManageViewData", "Lcom/luna/common/arch/widget/track/manage/ManageTrackViewData;", "queueItem", "Lcom/luna/common/arch/playable/TrackPlayable;", "isSelected", "showExplicitIcon", "(Lcom/luna/common/arch/db/entity/Track;Lcom/luna/common/arch/playable/TrackPlayable;Ljava/lang/Boolean;ZLcom/luna/common/arch/net/entity/track/NetLimitedFreeInfo;)Lcom/luna/common/arch/widget/track/manage/ManageTrackViewData;", "getTitleColor", "isDisabled", "getSubTitleColor", "useV2", "getSubTitleColorV1", "getSubTitleColorV2", "getLyricsViewColor", "toListTrackViewData", "Lcom/luna/common/arch/widget/track/playlist/ListTrackViewData;", "param", "Lcom/luna/common/arch/playable/param/ToListTrackViewDataParam;", "getCollectState", "Lcom/luna/common/arch/sync/CollectState;", "isCollect", "getAddToQueueIconResId", "Lcom/luna/common/arch/widget/video/ListItemScene;", "canShowCollectView", "normal", "purchasedOffline", "unPlayable", "getUnPlayableTips", "getUnDownloadTips", "getUnCollectTips", "noOperate", "invisible", "isAlbumInvisible", "isArtistInvisible", "getSuitableBitRate", "Lcom/luna/common/arch/net/entity/BitRateInfo;", "chooseQuality", "isVip", "filter", "Lkotlin/Function2;", "getSuitableAudioQuality", "getQualitySize", "", "getQualityOnlyVipDownload", "getQualityChargeCanPlay", "isTrackInfoValid", "isTrackInfoComplete", "getAuthorIdList", "getAuthorUserIdList", "LYRIC_TRANSLATION_LOADING", "NO_LYRIC_TRANSLATION", "HAS_LYRIC_TRANSLATION", "getLyricTranslationState", "getLyricType", "Lcom/luna/common/arch/db/entity/lyrics/NetLyricType;", "getGroupPaymentLevel", "is3PaymentLevel", "getSongReleaseDays", "getTrackReleaseTagInArtistPage", "hasLyrics", "hasDownloadPermission", "hasLossLessQuality", "getFormatDuration", "common-arch_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackExt.kt\ncom/luna/common/arch/widget/track/TrackExtKt\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1598:1\n1617#2,9:1599\n1869#2:1608\n1870#2:1610\n1626#2:1611\n543#2,6:1613\n1617#2,9:1626\n1869#2:1635\n1870#2:1637\n1626#2:1638\n1617#2,9:1639\n1869#2:1648\n1870#2:1650\n1626#2:1651\n1869#2,2:1652\n1869#2,2:1654\n1617#2,9:1656\n1869#2:1665\n1870#2:1667\n1626#2:1668\n1617#2,9:1669\n1869#2:1678\n1870#2:1681\n1626#2:1682\n1617#2,9:1683\n1869#2:1692\n1870#2:1694\n1626#2:1695\n1761#2,3:1696\n1#3:1609\n1#3:1612\n1#3:1636\n1#3:1649\n1#3:1666\n1#3:1679\n1#3:1680\n1#3:1693\n506#4,7:1619\n*S KotlinDebug\n*F\n+ 1 TrackExt.kt\ncom/luna/common/arch/widget/track/TrackExtKt\n*L\n451#1:1599,9\n451#1:1608\n451#1:1610\n451#1:1611\n1364#1:1613,6\n1396#1:1626,9\n1396#1:1635\n1396#1:1637\n1396#1:1638\n1401#1:1639,9\n1401#1:1648\n1401#1:1650\n1401#1:1651\n1427#1:1652,2\n1430#1:1654,2\n1433#1:1656,9\n1433#1:1665\n1433#1:1667\n1433#1:1668\n1455#1:1669,9\n1455#1:1678\n1455#1:1681\n1455#1:1682\n1462#1:1683,9\n1462#1:1692\n1462#1:1694\n1462#1:1695\n1586#1:1696,3\n451#1:1609\n1396#1:1636\n1401#1:1649\n1433#1:1666\n1455#1:1680\n1462#1:1693\n1396#1:1619,7\n*E\n"})
public final class TrackExtKt {
    private static final int HAS_LYRIC_TRANSLATION = 1;
    private static final int LYRIC_TRANSLATION_LOADING = -1;
    private static final int NO_LYRIC_TRANSLATION = 0;
    public static ChangeQuickRedirect changeQuickRedirect = null;

    @NotNull
    private static final String mDefaultAlbumID = "0";
    public volatile transient Object robustFieldMap;

    @NotNull
    public static final CharSequence getTitle(@NotNull Track track) {
        String title;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        boolean z11 = true;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172406);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        DisplayHint displayHint = track.getDisplayHint();
        if (displayHint == null || (title = displayHint.getTitle()) == null) {
            title = "";
        }
        if (title.length() > 0) {
            return title;
        }
        String subName = track.getSubName();
        if (subName != null && subName.length() != 0) {
            z11 = false;
        }
        if (z11) {
            return track.getName();
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(track.getName()).append((CharSequence) ((char) 65288 + track.getSubName() + (char) 65289));
        spannableStringBuilderAppend.setSpan(new SubTitleSpan(ResourceExtKt.getColor$default(R.color.__res_0x7f06037d, null, 0, 3, null), PlayableUIExtKt.e()), track.getName().length(), spannableStringBuilderAppend.length(), 33);
        return spannableStringBuilderAppend;
    }

    @NotNull
    public static final CharSequence getTitleWithExplicitIcon(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172412);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        if (track.getExplicit()) {
            return ExplicitExtKt.a(getTitle(track));
        }
        return getTitle(track);
    }

    public static /* synthetic */ String getSubtitle$default(Track track, boolean z11, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            str = "\u200b, ";
        }
        return getSubtitle(track, z11, str);
    }

    @NotNull
    public static final String getSubtitle(@NotNull Track track, boolean z11, @NotNull String str) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, (Object) str, (Object) null, changeQuickRedirect2, true, 172402);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return getSubtitle$default(track, z11, str, " · ", false, 8, null);
    }

    public static /* synthetic */ String getSubtitle$default(Track track, boolean z11, String str, String str2, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        return getSubtitle(track, z11, str, str2, z12);
    }

    @NotNull
    public static final String getSubtitle(@NotNull Track track, boolean z11, @NotNull String str, @NotNull String str2, boolean z12) {
        String subTitle;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{track, new Byte(z11 ? (byte) 1 : (byte) 0), str, str2, new Byte(z12 ? (byte) 1 : (byte) 0)}, (Object) null, changeQuickRedirect2, true, 172364);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        String allArtistName = track.getAllArtistName(str);
        String name = track.getAlbum().getName();
        DisplayHint displayHint = track.getDisplayHint();
        if (displayHint == null || (subTitle = displayHint.getSubTitle()) == null) {
            subTitle = "";
        }
        if (subTitle.length() > 0) {
            return subTitle;
        }
        if (z11) {
            return allArtistName.length() > 0 ? allArtistName : "";
        }
        if (allArtistName.length() > 0) {
            if (name.length() > 0) {
                if (z12) {
                    return allArtistName + str2 + name;
                }
                return name + str2 + allArtistName;
            }
        }
        if (allArtistName.length() > 0) {
            return allArtistName;
        }
        return name.length() > 0 ? name : "";
    }

    public static /* synthetic */ String getTrackSubTitle$default(Track track, boolean z11, String str, String str2, boolean z12, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            z12 = true;
        }
        return getTrackSubTitle(track, z11, str, str2, z12);
    }

    @NotNull
    public static final String getTrackSubTitle(@NotNull Track track, boolean z11, @NotNull String str, @NotNull String str2, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{track, new Byte(z11 ? (byte) 1 : (byte) 0), str, str2, new Byte(z12 ? (byte) 1 : (byte) 0)}, (Object) null, changeQuickRedirect2, true, 172354);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        String allArtistName = track.getAllArtistName(str);
        String name = track.getName();
        if (z11) {
            return allArtistName.length() > 0 ? allArtistName : "";
        }
        if (allArtistName.length() > 0) {
            if (name.length() > 0) {
                if (z12) {
                    return allArtistName + str2 + name;
                }
                return name + str2 + allArtistName;
            }
        }
        if (allArtistName.length() > 0) {
            return allArtistName;
        }
        return name.length() > 0 ? name : "";
    }

    public static /* synthetic */ CharSequence getQueueSubTitle$default(Track track, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            netLimitedFreeInfo = null;
        }
        return getQueueSubTitle(track, netLimitedFreeInfo);
    }

    @NotNull
    public static final CharSequence getQueueSubTitle(@NotNull Track track, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) netLimitedFreeInfo, (Object) null, changeQuickRedirect2, true, 172367);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return getSubTitleWithIcon$default(track, isDownloaded(track), false, null, false, null, netLimitedFreeInfo, 30, null);
    }

    public static /* synthetic */ CharSequence getQueueSubTitleIncludingIapAdsBlock$default(Track track, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            netLimitedFreeInfo = null;
        }
        return getQueueSubTitleIncludingIapAdsBlock(track, netLimitedFreeInfo);
    }

    @NotNull
    public static final CharSequence getQueueSubTitleIncludingIapAdsBlock(@NotNull Track track, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) netLimitedFreeInfo, (Object) null, changeQuickRedirect2, true, 172439);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return getQueueSubTitle(track, netLimitedFreeInfo, false, true);
    }

    public static /* synthetic */ CharSequence getQueueSubTitle$default(Track track, NetLimitedFreeInfo netLimitedFreeInfo, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return getQueueSubTitle(track, netLimitedFreeInfo, z11, z12);
    }

    @NotNull
    public static final CharSequence getQueueSubTitle(@NotNull Track track, @Nullable NetLimitedFreeInfo netLimitedFreeInfo, boolean z11, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) netLimitedFreeInfo, z11, z12, (Object) null, changeQuickRedirect2, true, 172449);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return buildSubTitleWithIconV2$default(track, isDownloaded(track), false, null, false, null, netLimitedFreeInfo, z12, false, z11, 158, null);
    }

    public static /* synthetic */ CharSequence getQueueSubTitleWithAiIcon$default(Track track, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            netLimitedFreeInfo = null;
        }
        return getQueueSubTitleWithAiIcon(track, netLimitedFreeInfo);
    }

    @NotNull
    public static final CharSequence getQueueSubTitleWithAiIcon(@NotNull Track track, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) netLimitedFreeInfo, (Object) null, changeQuickRedirect2, true, 172398);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return buildQueueSubTitleWithAiIcon(track, netLimitedFreeInfo, false, false);
    }

    public static /* synthetic */ CharSequence getQueueSubTitleWithAiIconIncludingIapAdsBlock$default(Track track, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            netLimitedFreeInfo = null;
        }
        return getQueueSubTitleWithAiIconIncludingIapAdsBlock(track, netLimitedFreeInfo);
    }

    @NotNull
    public static final CharSequence getQueueSubTitleWithAiIconIncludingIapAdsBlock(@NotNull Track track, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) netLimitedFreeInfo, (Object) null, changeQuickRedirect2, true, 172380);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return getQueueSubTitleWithAiIcon(track, netLimitedFreeInfo, false, true);
    }

    public static /* synthetic */ CharSequence getQueueSubTitleWithAiIcon$default(Track track, NetLimitedFreeInfo netLimitedFreeInfo, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z12 = false;
        }
        return getQueueSubTitleWithAiIcon(track, netLimitedFreeInfo, z11, z12);
    }

    @NotNull
    public static final CharSequence getQueueSubTitleWithAiIcon(@NotNull Track track, @Nullable NetLimitedFreeInfo netLimitedFreeInfo, boolean z11, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) netLimitedFreeInfo, z11, z12, (Object) null, changeQuickRedirect2, true, 172441);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return buildQueueSubTitleWithAiIcon(track, netLimitedFreeInfo, z12, z11);
    }

    private static final CharSequence buildQueueSubTitleWithAiIcon(Track track, NetLimitedFreeInfo netLimitedFreeInfo, boolean z11, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) netLimitedFreeInfo, z11, z12, (Object) null, changeQuickRedirect2, true, 172417);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        boolean z13 = false;
        CharSequence subtitle$default = getSubtitle$default(track, false, null, 3, null);
        if (needAiWarn(track)) {
            WarnInfo warnInfo = track.getWarnInfo();
            subtitle$default = insertAiIcon$default(subtitle$default, warnInfo != null ? warnInfo.getTitle() : null, 0.0f, 2, null);
        }
        boolean zShouldShowAdsFreeListeningLabel = shouldShowAdsFreeListeningLabel(netLimitedFreeInfo, z11);
        if (z12 && zShouldShowAdsFreeListeningLabel) {
            z13 = true;
        }
        if (z13) {
            subtitle$default = insertVipIcon$default(subtitle$default, 0.0f, 1, null);
        } else if (showDigitalIconAble(track)) {
            if (!hasPurchased(track)) {
                subtitle$default = insertPayIcon$default(subtitle$default, 0.0f, 1, null);
            } else if (zShouldShowAdsFreeListeningLabel) {
                subtitle$default = insertAdsFreeListeningTag$default(subtitle$default, 0.0f, 1, null);
            }
        } else if (zShouldShowAdsFreeListeningLabel) {
            subtitle$default = insertAdsFreeListeningTag$default(subtitle$default, 0.0f, 1, null);
        } else if (isVipOnly(track) && !unPlayable(track) && !hasPurchased(track)) {
            subtitle$default = insertVipIcon$default(subtitle$default, 0.0f, 1, null);
        }
        return isDownloaded(track) ? insertDownloadedIcon$default(subtitle$default, 0.0f, 1, null) : subtitle$default;
    }

    public static /* synthetic */ CharSequence insertVipIcon$default(CharSequence charSequence, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return insertVipIcon(charSequence, f11);
    }

    @NotNull
    public static final CharSequence insertVipIcon(@NotNull CharSequence charSequence, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, f11, (Object) null, changeQuickRedirect2, true, 172448);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground(charSequence, ResourceExtKt.getString(R.string.__res_0x7f130d8e), Integer.valueOf(R.color.__res_0x7f060327), true, R.color.__res_0x7f060327, Float.valueOf(0.2f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f0703c6), f11);
    }

    public static /* synthetic */ CharSequence insertAdsFreeListeningTag$default(CharSequence charSequence, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return insertAdsFreeListeningTag(charSequence, f11);
    }

    @NotNull
    public static final CharSequence insertAdsFreeListeningTag(@NotNull CharSequence charSequence, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, f11, (Object) null, changeQuickRedirect2, true, 172432);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground(charSequence, RecommendTrackValueConfigKt.a(), Integer.valueOf(R.color.__res_0x7f0608e4), false, R.color.__res_0x7f0608d9, null, ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f0703c6), f11);
    }

    public static /* synthetic */ CharSequence insertAiIcon$default(CharSequence charSequence, String str, float f11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f11 = 1.0f;
        }
        return insertAiIcon(charSequence, str, f11);
    }

    @NotNull
    public static final CharSequence insertAiIcon(@NotNull CharSequence charSequence, @Nullable String str, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) str, f11, (Object) null, changeQuickRedirect2, true, 172419);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        if (str == null) {
            str = "";
        }
        return insertTagWithBackground(charSequence, str, Integer.valueOf(R.color.__res_0x7f0600c2), true, R.color.__res_0x7f0600c4, Float.valueOf(0.1f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f07066c), f11);
    }

    @NotNull
    public static final CharSequence insertMV(@NotNull CharSequence charSequence) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) null, changeQuickRedirect2, true, 172438);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground$default(charSequence, "MV", Integer.valueOf(R.color.__res_0x7f0600c2), false, R.color.__res_0x7f0600c4, Float.valueOf(0.1f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f07066c), 0.0f, 512, null);
    }

    @NotNull
    public static final CharSequence insertMVIcon(@NotNull CharSequence charSequence) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) null, changeQuickRedirect2, true, 172421);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground$default(charSequence, "MV", Integer.valueOf(R.color.__res_0x7f06018b), false, R.color.__res_0x7f06018b, Float.valueOf(0.2f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f07066c), 0.0f, 512, null);
    }

    public static /* synthetic */ CharSequence insertSearchMVIcon$default(CharSequence charSequence, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = ViewZoomUtilKt.a();
        }
        return insertSearchMVIcon(charSequence, f11);
    }

    @NotNull
    public static final CharSequence insertSearchMVIcon(@NotNull CharSequence charSequence, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, f11, (Object) null, changeQuickRedirect2, true, 172433);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground(charSequence, "MV", Integer.valueOf(R.color.__res_0x7f06071d), false, R.color.__res_0x7f0608da, null, ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f07066c), f11);
    }

    @NotNull
    public static final CharSequence insertVideo(@NotNull CharSequence charSequence) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) null, changeQuickRedirect2, true, 172445);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground$default(charSequence, "视频", Integer.valueOf(R.color.__res_0x7f0600c2), false, R.color.__res_0x7f0600c4, Float.valueOf(0.1f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f07066c), 0.0f, 512, null);
    }

    public static /* synthetic */ List getPlayPageBackgroundColorList$default(Track track, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return getPlayPageBackgroundColorList(track, z11);
    }

    @Nullable
    public static final List<Integer> getPlayPageBackgroundColorList(@NotNull Track track, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, (Object) null, changeQuickRedirect2, true, 172360);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        NetPlayerColors colors = track.getColors();
        if (colors != null) {
            return colors.getGradientColorList(z11);
        }
        return null;
    }

    public static /* synthetic */ List getPlayPageBackgroundColorList$default(AITrack aITrack, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return getPlayPageBackgroundColorList(aITrack, z11);
    }

    @Nullable
    public static final List<Integer> getPlayPageBackgroundColorList(@NotNull AITrack aITrack, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) aITrack, z11, (Object) null, changeQuickRedirect2, true, 172386);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        NetPlayerColors colors = aITrack.getColors();
        if (colors != null) {
            return colors.getGradientColorList(z11);
        }
        return null;
    }

    public static /* synthetic */ int getPlayPageBaseColor$default(Track track, int i11, boolean z11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            z11 = true;
        }
        return getPlayPageBaseColor(track, i11, z11);
    }

    public static final int getPlayPageBaseColor(@NotNull Track track, int i11, boolean z11) {
        List<NetColour> baseColors;
        NetColour netColour;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, i11, z11, (Object) null, changeQuickRedirect2, true, 172384);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        NetPlayerColors colors = track.getColors();
        if (colors == null || (baseColors = colors.getBaseColors()) == null || (netColour = (NetColour) CollectionsKt___CollectionsKt.getOrNull(baseColors, i11)) == null) {
            return BaseColors.f177210a.d(i11);
        }
        String colorHexString = netColour.getColorHexString(z11);
        return colorHexString == null ? BaseColors.f177210a.d(i11) : com.luna.common.arch.util.ResourceExtKt.a(colorHexString, BaseColors.f177210a.d(i11));
    }

    public static /* synthetic */ List getPlayPageBaseColors$default(Track track, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        return getPlayPageBaseColors(track, z11);
    }

    @Nullable
    public static final List<Integer> getPlayPageBaseColors(@NotNull Track track, boolean z11) {
        List<NetColour> baseColors;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, (Object) null, changeQuickRedirect2, true, 172356);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        NetPlayerColors colors = track.getColors();
        if (colors == null || (baseColors = colors.getBaseColors()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = baseColors.iterator();
        while (it.hasNext()) {
            String colorHexString = ((NetColour) it.next()).getColorHexString(z11);
            Integer numValueOf = colorHexString == null ? null : Integer.valueOf(com.luna.common.arch.util.ResourceExtKt.b(colorHexString, 0, 1, null));
            if (numValueOf != null) {
                arrayList.add(numValueOf);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @NotNull
    public static final CharSequence insertVipDownloadIcon(@NotNull CharSequence charSequence) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) null, changeQuickRedirect2, true, 172375);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground$default(charSequence, ResourceExtKt.getString(R.string.__res_0x7f1308e9), Integer.valueOf(R.color.__res_0x7f060312), false, R.color.__res_0x7f0600c4, Float.valueOf(0.1f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f0703c6), 0.0f, 512, null);
    }

    public static /* synthetic */ CharSequence insertPayIcon$default(CharSequence charSequence, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return insertPayIcon(charSequence, f11);
    }

    @NotNull
    public static final CharSequence insertPayIcon(@NotNull CharSequence charSequence, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, f11, (Object) null, changeQuickRedirect2, true, 172440);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertNewReleaseIcon(charSequence, "付费", f11);
    }

    public static /* synthetic */ CharSequence insertOriginIcon$default(CharSequence charSequence, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return insertOriginIcon(charSequence, f11);
    }

    @NotNull
    public static final CharSequence insertOriginIcon(@NotNull CharSequence charSequence, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, f11, (Object) null, changeQuickRedirect2, true, 172372);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground(charSequence, ResourceExtKt.getString(R.string.__res_0x7f131643), Integer.valueOf(R.color.__res_0x7f060327), true, R.color.__res_0x7f060327, Float.valueOf(0.2f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f0703c6), f11);
    }

    public static /* synthetic */ CharSequence insertNewReleaseIcon$default(CharSequence charSequence, String str, float f11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            f11 = 1.0f;
        }
        return insertNewReleaseIcon(charSequence, str, f11);
    }

    @NotNull
    public static final CharSequence insertNewReleaseIcon(@NotNull CharSequence charSequence, @NotNull String str, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) str, f11, (Object) null, changeQuickRedirect2, true, 172362);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertTagWithBackground(charSequence, str, Integer.valueOf(R.color.__res_0x7f060327), false, R.color.__res_0x7f060327, Float.valueOf(0.2f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null)), Integer.valueOf(R.dimen.__res_0x7f0703c6), f11);
    }

    public static /* synthetic */ CharSequence insertTagWithBackground$default(CharSequence charSequence, String str, Integer num, boolean z11, int i11, Float f11, int i12, int i13, Float f12, Integer num2, float f13, int i14, Object obj) {
        return insertTagWithBackground(charSequence, str, (i14 & 2) != 0 ? null : num, (i14 & 4) != 0 ? false : z11, i11, (i14 & 16) != 0 ? Float.valueOf(1.0f) : f11, (i14 & 32) != 0 ? 0 : i12, (i14 & 64) != 0 ? 0 : i13, (i14 & 128) != 0 ? null : f12, (i14 & 256) != 0 ? null : num2, (i14 & 512) != 0 ? 1.0f : f13);
    }

    @NotNull
    public static final CharSequence insertTagWithBackground(@NotNull CharSequence charSequence, @NotNull String str, @ColorRes @Nullable Integer num, boolean z11, @ColorRes int i11, @Nullable Float f11, int i12, int i13, @Nullable Float f12, @DimenRes @Nullable Integer num2, float f13) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        Float fValueOf = null;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{charSequence, str, num, new Byte(z11 ? (byte) 1 : (byte) 0), new Integer(i11), f11, new Integer(i12), new Integer(i13), f12, num2, new Float(f13)}, (Object) null, changeQuickRedirect2, true, 172387);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(str + ' ').append(charSequence);
        Integer numValueOf = num2 != null ? Integer.valueOf(ResourceExtKt.getDimenPixelSize$default(num2.intValue(), null, 1, null)) : null;
        Integer numValueOf2 = numValueOf != null ? Integer.valueOf((int) Math.rint(numValueOf.intValue() * f13)) : null;
        if (z11) {
            spannableStringBuilderAppend.setSpan(new CustomTypefaceSpan(ContextUtil.INSTANCE.getContext(), UIUtils.f188400a.p()), 0, str.length(), 33);
        }
        spannableStringBuilderAppend.setSpan(new StyleSpan(1), 0, str.length(), 33);
        if (numValueOf2 != null) {
            spannableStringBuilderAppend.setSpan(new AbsoluteSizeSpan(numValueOf2.intValue()), 0, str.length(), 33);
        }
        Integer numValueOf3 = num != null ? Integer.valueOf(ResourceExtKt.getColor$default(num.intValue(), null, 0, 3, null)) : null;
        int color$default = ResourceExtKt.getColor$default(i11, null, 0, 3, null);
        if (f12 != null) {
            fValueOf = Float.valueOf((f12.floatValue() + (numValueOf2 != null ? numValueOf2.intValue() : 0)) - (numValueOf != null ? numValueOf.intValue() : 0));
        }
        spannableStringBuilderAppend.setSpan(new RoundBackgroundSpan(numValueOf3, color$default, f11, i13, i12, fValueOf), 0, str.length(), 33);
        return spannableStringBuilderAppend;
    }

    @NotNull
    public static final CharSequence appendVipIcon(@NotNull CharSequence charSequence) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) null, changeQuickRedirect2, true, 172357);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        SpannableString spannableString = new SpannableString(((Object) charSequence) + ' ' + ResourceExtKt.getString(R.string.__res_0x7f130d8e));
        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan(ContextUtil.INSTANCE.getContext(), UIUtils.f188400a.p());
        int length = charSequence.length() + 1;
        int length2 = spannableString.length();
        spannableString.setSpan(customTypefaceSpan, length, length2, 33);
        spannableString.setSpan(new AbsoluteSizeSpan(ResourceExtKt.getDimenPixelSize$default(R.dimen.__res_0x7f0703c6, null, 1, null)), length, length2, 33);
        int color$default = ResourceExtKt.getColor$default(R.color.__res_0x7f060327, null, 0, 3, null);
        spannableString.setSpan(new RoundBackgroundSpan(Integer.valueOf(color$default), color$default, Float.valueOf(0.2f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null))), length, length2, 33);
        return spannableString;
    }

    @NotNull
    public static final CharSequence appendSvipIcon(@NotNull CharSequence charSequence) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, (Object) null, changeQuickRedirect2, true, 172435);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        SpannableString spannableString = new SpannableString(((Object) charSequence) + ' ' + ResourceExtKt.getString(R.string.__res_0x7f130b08));
        CustomTypefaceSpan customTypefaceSpan = new CustomTypefaceSpan(ContextUtil.INSTANCE.getContext(), UIUtils.f188400a.p());
        int length = charSequence.length() + 1;
        int length2 = spannableString.length();
        spannableString.setSpan(customTypefaceSpan, length, length2, 33);
        spannableString.setSpan(new AbsoluteSizeSpan(ResourceExtKt.getDimenPixelSize$default(R.dimen.__res_0x7f0703c4, null, 1, null)), length, length2, 33);
        int color$default = ResourceExtKt.getColor$default(R.color.__res_0x7f060327, null, 0, 3, null);
        spannableString.setSpan(new RoundBackgroundSpan(Integer.valueOf(color$default), color$default, Float.valueOf(0.2f), ResourceExtKt.dip2px$default(4, null, 1, null), ResourceExtKt.dip2px$default(4, null, 1, null), Float.valueOf(ResourceExtKt.dip2px$default(16, null, 1, null))), length, length2, 33);
        return spannableString;
    }

    public static /* synthetic */ CharSequence insertDownloadedIcon$default(CharSequence charSequence, float f11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            f11 = 1.0f;
        }
        return insertDownloadedIcon(charSequence, f11);
    }

    @NotNull
    public static final CharSequence insertDownloadedIcon(@NotNull CharSequence charSequence, float f11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, f11, (Object) null, changeQuickRedirect2, true, 172376);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return insertIcon$default(charSequence, R.string.__res_0x7f130d0e, Integer.valueOf(R.color.__res_0x7f060312), Integer.valueOf(R.dimen.__res_0x7f0703a4), false, f11, 8, null);
    }

    public static /* synthetic */ CharSequence insertIcon$default(CharSequence charSequence, int i11, Integer num, Integer num2, boolean z11, float f11, int i12, Object obj) {
        return insertIcon(charSequence, i11, (i12 & 2) != 0 ? null : num, (i12 & 4) != 0 ? null : num2, (i12 & 8) != 0 ? true : z11, (i12 & 16) != 0 ? 1.0f : f11);
    }

    @NotNull
    public static final CharSequence insertIcon(@NotNull CharSequence charSequence, @StringRes int i11, @ColorRes @Nullable Integer num, @DimenRes @Nullable Integer num2, boolean z11, float f11) {
        SpannableStringBuilder spannableStringBuilder;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{charSequence, new Integer(i11), num, num2, new Byte(z11 ? (byte) 1 : (byte) 0), new Float(f11)}, (Object) null, changeQuickRedirect2, true, 172358);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        String string = ResourceExtKt.getString(i11);
        if (z11) {
            spannableStringBuilder = new SpannableStringBuilder(string + ' ').append(charSequence);
        } else {
            spannableStringBuilder = new SpannableStringBuilder(String.valueOf(string));
        }
        spannableStringBuilder.setSpan(new CustomTypefaceSpan(ContextUtil.INSTANCE.getContext(), UIUtils.f188400a.p()), 0, string.length(), 33);
        if (num != null) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan(ResourceExtKt.getColor$default(num.intValue(), null, 0, 3, null)), 0, string.length(), 33);
        }
        if (num2 != null) {
            spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) Math.rint(ResourceExtKt.getDimenPixelSize$default(num2.intValue(), null, 1, null) * f11)), 0, string.length(), 33);
        }
        return spannableStringBuilder;
    }

    public static /* synthetic */ CharSequence appendIcon$default(CharSequence charSequence, int i11, Integer num, Integer num2, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            num = null;
        }
        if ((i12 & 4) != 0) {
            num2 = null;
        }
        return appendIcon(charSequence, i11, num, num2);
    }

    @NotNull
    public static final CharSequence appendIcon(@NotNull CharSequence charSequence, @StringRes int i11, @ColorRes @Nullable Integer num, @DimenRes @Nullable Integer num2) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) charSequence, i11, (Object) num, (Object) num2, (Object) null, changeQuickRedirect2, true, 172407);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(charSequence).append((CharSequence) String.valueOf(ResourceExtKt.getString(i11)));
        spannableStringBuilderAppend.setSpan(new CustomTypefaceSpan(ContextUtil.INSTANCE.getContext(), UIUtils.f188400a.p()), charSequence.length(), spannableStringBuilderAppend.length(), 33);
        if (num != null) {
            spannableStringBuilderAppend.setSpan(new ForegroundColorSpan(ResourceExtKt.getColor$default(num.intValue(), null, 0, 3, null)), charSequence.length(), spannableStringBuilderAppend.length(), 33);
        }
        if (num2 != null) {
            spannableStringBuilderAppend.setSpan(new AbsoluteSizeSpan(ResourceExtKt.getDimenPixelSize$default(num2.intValue(), null, 1, null)), charSequence.length(), spannableStringBuilderAppend.length(), 33);
        }
        return spannableStringBuilderAppend;
    }

    public static /* synthetic */ CharSequence getSubTitleWithIcon$default(Track track, boolean z11, boolean z12, String str, boolean z13, AudioQuality audioQuality, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            z13 = false;
        }
        if ((i11 & 16) != 0) {
            audioQuality = null;
        }
        if ((i11 & 32) != 0) {
            netLimitedFreeInfo = null;
        }
        return getSubTitleWithIcon(track, z11, z12, str, z13, audioQuality, netLimitedFreeInfo);
    }

    @NotNull
    public static final CharSequence getSubTitleWithIcon(@NotNull Track track, boolean z11, boolean z12, @Nullable String str, boolean z13, @Nullable AudioQuality audioQuality, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{track, new Byte(z11 ? (byte) 1 : (byte) 0), new Byte(z12 ? (byte) 1 : (byte) 0), str, new Byte(z13 ? (byte) 1 : (byte) 0), audioQuality, netLimitedFreeInfo}, (Object) null, changeQuickRedirect2, true, 172408);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return getSubTitleWithIconV2(track, z11, z12, str, z13, audioQuality, netLimitedFreeInfo);
    }

    @NotNull
    public static final CharSequence getSubTitleWithIconAndAiTag(@NotNull Track track, boolean z11, boolean z12, @Nullable String str, boolean z13, @Nullable AudioQuality audioQuality, @Nullable NetLimitedFreeInfo netLimitedFreeInfo, boolean z14) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{track, new Byte(z11 ? (byte) 1 : (byte) 0), new Byte(z12 ? (byte) 1 : (byte) 0), str, new Byte(z13 ? (byte) 1 : (byte) 0), audioQuality, netLimitedFreeInfo, new Byte(z14 ? (byte) 1 : (byte) 0)}, (Object) null, changeQuickRedirect2, true, 172373);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return buildSubTitleWithIconV2(track, z11, z12, str, z13, audioQuality, netLimitedFreeInfo, false, z14, false);
    }

    public static /* synthetic */ CharSequence getSubTitleWithIconV2$default(Track track, boolean z11, boolean z12, String str, boolean z13, AudioQuality audioQuality, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            str = null;
        }
        if ((i11 & 8) != 0) {
            z13 = false;
        }
        if ((i11 & 16) != 0) {
            audioQuality = null;
        }
        if ((i11 & 32) != 0) {
            netLimitedFreeInfo = null;
        }
        return getSubTitleWithIconV2(track, z11, z12, str, z13, audioQuality, netLimitedFreeInfo);
    }

    @NotNull
    public static final CharSequence getSubTitleWithIconV2(@NotNull Track track, boolean z11, boolean z12, @Nullable String str, boolean z13, @Nullable AudioQuality audioQuality, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{track, new Byte(z11 ? (byte) 1 : (byte) 0), new Byte(z12 ? (byte) 1 : (byte) 0), str, new Byte(z13 ? (byte) 1 : (byte) 0), audioQuality, netLimitedFreeInfo}, (Object) null, changeQuickRedirect2, true, 172418);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return buildSubTitleWithIconV2$default(track, z11, z12, str, z13, audioQuality, netLimitedFreeInfo, false, false, false, 128, null);
    }

    static /* synthetic */ CharSequence buildSubTitleWithIconV2$default(Track track, boolean z11, boolean z12, String str, boolean z13, AudioQuality audioQuality, NetLimitedFreeInfo netLimitedFreeInfo, boolean z14, boolean z15, boolean z16, int i11, Object obj) {
        return buildSubTitleWithIconV2(track, z11, (i11 & 2) != 0 ? false : z12, (i11 & 4) != 0 ? null : str, (i11 & 8) != 0 ? false : z13, (i11 & 16) != 0 ? null : audioQuality, (i11 & 32) == 0 ? netLimitedFreeInfo : null, (i11 & 64) != 0 ? false : z14, (i11 & 128) != 0 ? false : z15, (i11 & 256) == 0 ? z16 : false);
    }

    private static final CharSequence buildSubTitleWithIconV2(Track track, boolean z11, boolean z12, String str, boolean z13, AudioQuality audioQuality, NetLimitedFreeInfo netLimitedFreeInfo, boolean z14, boolean z15, boolean z16) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        boolean z17 = false;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(new Object[]{track, new Byte(z11 ? (byte) 1 : (byte) 0), new Byte(z12 ? (byte) 1 : (byte) 0), str, new Byte(z13 ? (byte) 1 : (byte) 0), audioQuality, netLimitedFreeInfo, new Byte(z14 ? (byte) 1 : (byte) 0), new Byte(z15 ? (byte) 1 : (byte) 0), new Byte(z16 ? (byte) 1 : (byte) 0)}, (Object) null, changeQuickRedirect2, true, 172403);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        CharSequence subtitle$default = getSubtitle$default(track, z12, null, 2, null);
        if (z15) {
            WarnInfo warnInfo = track.getWarnInfo();
            subtitle$default = insertAiIcon$default(subtitle$default, warnInfo != null ? warnInfo.getTitle() : null, 0.0f, 2, null);
        }
        boolean zShouldShowAdsFreeListeningLabel = shouldShowAdsFreeListeningLabel(netLimitedFreeInfo, z14);
        boolean zShowDigitalIconAble = showDigitalIconAble(track);
        boolean zHasPurchased = hasPurchased(track);
        boolean z18 = z16 && zShouldShowAdsFreeListeningLabel;
        boolean z19 = zShouldShowAdsFreeListeningLabel && !z18 && (!zShowDigitalIconAble || zHasPurchased);
        if (!zShowDigitalIconAble && z13 && needVipDownload(track, audioQuality)) {
            z17 = true;
        }
        if (z19) {
            if (z17) {
                subtitle$default = insertVipDownloadIcon(subtitle$default);
            }
            subtitle$default = insertAdsFreeListeningTag$default(subtitle$default, 0.0f, 1, null);
        }
        if (str != null) {
            String str2 = StringsKt__StringsKt.isBlank(str) ^ true ? str : null;
            if (str2 != null) {
                subtitle$default = insertNewReleaseIcon$default(subtitle$default, str2, 0.0f, 2, null);
            }
        }
        if (z18) {
            subtitle$default = insertVipIcon$default(subtitle$default, 0.0f, 1, null);
        } else if (zShowDigitalIconAble) {
            if (!zHasPurchased) {
                subtitle$default = insertPayIcon$default(subtitle$default, 0.0f, 1, null);
            }
        } else if (!z19) {
            if (isVipOnly(track) && !unPlayable(track) && !zHasPurchased) {
                subtitle$default = insertVipIcon$default(subtitle$default, 0.0f, 1, null);
            } else if (z17) {
                subtitle$default = insertVipDownloadIcon(subtitle$default);
            }
        }
        return z11 ? insertDownloadedIcon$default(subtitle$default, 0.0f, 1, null) : subtitle$default;
    }

    private static final boolean shouldShowAdsFreeListeningLabel(NetLimitedFreeInfo netLimitedFreeInfo, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) netLimitedFreeInfo, z11, (Object) null, changeQuickRedirect2, true, 172415);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        LimitedFreeTrackValue limitedFreeTrackValueC = LimitedFreeTrackValueKt.c(netLimitedFreeInfo);
        return LimitedFreeTrackValueKt.e(limitedFreeTrackValueC) || (z11 && RecommendTrackValueConfigKt.c() && limitedFreeTrackValueC == LimitedFreeTrackValue.IAA_IAP_ADS_BLOCK);
    }

    public static /* synthetic */ String getCoverUrl$default(Track track, UrlInfoFormat urlInfoFormat, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            urlInfoFormat = null;
        }
        return getCoverUrl(track, urlInfoFormat);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final String getCoverUrl(@NotNull Track track, @Nullable UrlInfoFormat urlInfoFormat) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) urlInfoFormat, (Object) null, changeQuickRedirect2, true, 172399);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        if (urlInfoFormat == null) {
            urlInfoFormat = new TrackCoverFormat(objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, 3, objArr == true ? 1 : 0);
        }
        UrlInfo urlCover = track.getAlbum().getUrlCover();
        String formatUri = urlCover != null ? urlCover.getFormatUri(urlInfoFormat) : null;
        return formatUri == null ? "" : formatUri;
    }

    @NotNull
    public static final String getPlayPageCoverUrl(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172352);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return getPlayPageCoverUrl(track.getAlbum().getUrlCover());
    }

    @NotNull
    public static final String getPlayPageCoverUrl(@Nullable UrlInfo urlInfo) {
        String formatUri;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) urlInfo, (Object) null, changeQuickRedirect2, true, 172436);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return (urlInfo == null || (formatUri = urlInfo.getFormatUri(ImageExtKt.a(getImageSize(), ImageTemplateType.RESIZE))) == null) ? "" : formatUri;
    }

    private static final ImageSize getImageSize() {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(null, changeQuickRedirect2, true, 172413);
            if (patchProxyResultProxy.isSupported) {
                return (ImageSize) patchProxyResultProxy.result;
            }
        }
        int screenWidth = DeviceUtil.INSTANCE.getScreenWidth();
        if (screenWidth >= 0 && screenWidth < 501) {
            return LunaImageSize.Px480.f179155d;
        }
        if (501 <= screenWidth && screenWidth < 901) {
            return LunaImageSize.Px540.f179157d;
        }
        if (901 <= screenWidth && screenWidth < 1201) {
            return LunaImageSize.Px720.f179159d;
        }
        return LunaImageSize.Px1080.f179153d;
    }

    public static /* synthetic */ String getCoverUrl$default(Track track, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = null;
        }
        if ((i11 & 2) != 0) {
            num2 = null;
        }
        return getCoverUrl(track, num, num2);
    }

    @NotNull
    public static final String getCoverUrl(@NotNull Track track, @Nullable Integer num, @Nullable Integer num2) {
        String formatUri;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) num, (Object) num2, (Object) null, changeQuickRedirect2, true, 172366);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        UrlInfo urlCover = track.getAlbum().getUrlCover();
        return (urlCover == null || (formatUri = urlCover.getFormatUri(new TrackCoverFormat(num, num2))) == null) ? "" : formatUri;
    }

    public static final boolean isVipOnly(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172365);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return BooleanExtKt.isTrue(track.getOnlyVipPlayable());
    }

    public static final boolean needAiWarn(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172374);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        Integer warnType = getWarnType(track);
        return warnType != null && warnType.intValue() == WarnType.AI.getValue();
    }

    @Nullable
    public static final Integer getWarnType(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172414);
            if (patchProxyResultProxy.isSupported) {
                return (Integer) patchProxyResultProxy.result;
            }
        }
        WarnInfo warnInfo = track.getWarnInfo();
        if (warnInfo != null) {
            return warnInfo.getType();
        }
        return null;
    }

    public static final boolean showDigitalIconAble(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172392);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return Intrinsics.areEqual(track.getOnSale(), Boolean.TRUE);
    }

    public static final boolean isDigitalAssetCanSale(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172377);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return DigitalAssetInfoExtKt.a(track.getDigitalTrackInfo());
    }

    public static final boolean isDigitalAssetInPreSale(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172379);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return DigitalAssetInfoExtKt.e(track.getDigitalTrackInfo());
    }

    public static final boolean isDigitalAssetEver(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172427);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return DigitalAssetInfoExtKt.d(track.getDigitalTrackInfo());
    }

    public static final boolean hasPurchased(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172420);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return DigitalAssetInfoExtKt.c(track.getDigitalTrackInfo()) || PossessionManager.f177088a.e(track.getAlbum().getId());
    }

    public static final boolean isPurchasedDigitalAssetEver(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172353);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return isDigitalAssetEver(track) && hasPurchased(track);
    }

    @NotNull
    public static final DigitalCheckStatus checkDigitalAssetInfo(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172447);
            if (patchProxyResultProxy.isSupported) {
                return (DigitalCheckStatus) patchProxyResultProxy.result;
            }
        }
        if (isDigitalAssetEver(track)) {
            if (isDigitalAssetCanSale(track)) {
                if (hasPurchased(track)) {
                    if (!isDigitalAssetInPreSale(track)) {
                        return DigitalCheckStatus.CAN_PLAY;
                    }
                    return DigitalCheckStatus.PURCHASED_PRESALE;
                }
                Boolean onSale = track.getOnSale();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(onSale, bool)) {
                    return DigitalCheckStatus.ON_SALE_NOT_PURCHASE;
                }
                if (Intrinsics.areEqual(track.getOnlyVipPlayable(), bool)) {
                    return DigitalCheckStatus.ON_SALE_NOT_PURCHASE_VIP_NEED;
                }
                return DigitalCheckStatus.ON_SALE_NOT_PURCHASE_FREE;
            }
            return DigitalCheckStatus.DIGITAL_NOT_ON_SALE;
        }
        return DigitalCheckStatus.NOT_DIGITAL;
    }

    public static final boolean isOriginal(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172428);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return BooleanExtKt.isTrue(track.getIsOriginal());
    }

    public static final boolean needVipDownload(@NotNull Track track, @Nullable AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) audioQuality, (Object) null, changeQuickRedirect2, true, 172424);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (hasPurchased(track)) {
            return false;
        }
        return onlyVipDownload(track) || CollectionsKt___CollectionsKt.contains(getQualityOnlyVipDownload(track), audioQuality);
    }

    public static final boolean onlyVipDownload(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172416);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return BooleanExtKt.isTrue(track.getOnlyVipDownload());
    }

    public static final boolean onlyVipCanPlay(@NotNull Track track, @Nullable Quality quality) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) quality, (Object) null, changeQuickRedirect2, true, 172409);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return BooleanExtKt.isTrue(track.getOnlyVipPlayable()) || CollectionsKt___CollectionsKt.contains(getQualityChargeCanPlay(track), quality);
    }

    public static final boolean isDownloaded(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172391);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return DownloadManager.f184250a.i(track.getId()) != null;
    }

    public static /* synthetic */ HistoryTrackViewData toHistoryViewData$default(Track track, boolean z11, boolean z12, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            netLimitedFreeInfo = null;
        }
        return toHistoryViewData(track, z11, z12, netLimitedFreeInfo);
    }

    @NotNull
    public static final HistoryTrackViewData toHistoryViewData(@NotNull Track track, boolean z11, boolean z12, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        CharSequence title;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, z12, (Object) netLimitedFreeInfo, (Object) null, changeQuickRedirect2, true, 172355);
            if (patchProxyResultProxy.isSupported) {
                return (HistoryTrackViewData) patchProxyResultProxy.result;
            }
        }
        PlayListCoverABConfig playListCoverABConfig = PlayListCoverABConfig.f177902a;
        if (playListCoverABConfig.c() && z11) {
            title = SoundWaveSpanKt.c(getTitle(track));
        } else {
            title = getTitle(track);
        }
        CharSequence charSequence = title;
        String subtitle$default = getSubtitle$default(track, false, null, 3, null);
        String coverUrl$default = getCoverUrl$default(track, null, 1, null);
        float fA = PlayableUIExtKt.a(unPlayable(track));
        int titleColor$default = getTitleColor$default(track, z11, false, 2, null);
        int subTitleColor$default = getSubTitleColor$default(track, z11, false, playListCoverABConfig.c(), 2, null);
        boolean z13 = z11 && z12;
        ItemShowAddToQueueIconExp itemShowAddToQueueIconExp = ItemShowAddToQueueIconExp.f176476a;
        HistoryTrackViewData historyTrackViewData = new HistoryTrackViewData(charSequence, subtitle$default, coverUrl$default, fA, titleColor$default, subTitleColor$default, z13, itemShowAddToQueueIconExp.d(), itemShowAddToQueueIconExp.e(), new CollectViewData(isCollect(track), new LoginEventContext(track.getContext(), "group_collect_track")), MathExtKt.c(ArtistSortLikeBadgeExp.f176412a.a(), getCollectState(track).getF181483b()), !unPlayable(track));
        historyTrackViewData.setTagPresentation(TrackTagExtKt.d(track, null, netLimitedFreeInfo, isDownloaded(track), false, false, false, null, false, false, false, null, false, false, 8185, null));
        return historyTrackViewData;
    }

    @NotNull
    public static final DownloadTrackViewData toDownloadViewData(@NotNull TrackDownloadable trackDownloadable, boolean z11, boolean z12) {
        CharSequence title;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) trackDownloadable, z11, z12, (Object) null, changeQuickRedirect2, true, 172400);
            if (patchProxyResultProxy.isSupported) {
                return (DownloadTrackViewData) patchProxyResultProxy.result;
            }
        }
        isVipOnly(trackDownloadable.getF178843i());
        boolean z13 = trackDownloadable.getF184227a() == DownloadState.COMPLETE;
        PlayListCoverABConfig playListCoverABConfig = PlayListCoverABConfig.f177902a;
        if (playListCoverABConfig.c() && z11) {
            title = SoundWaveSpanKt.c(getTitle(trackDownloadable.getF178843i()));
        } else {
            title = getTitle(trackDownloadable.getF178843i());
        }
        CharSequence charSequence = title;
        String subtitle$default = getSubtitle$default(trackDownloadable.getF178843i(), false, null, 3, null);
        String coverUrl$default = getCoverUrl$default(trackDownloadable.getF178843i(), null, 1, null);
        float fA = PlayableUIExtKt.a(unPlayable(trackDownloadable.getF178843i()) || invisible(trackDownloadable.getF178843i()));
        int titleColor$default = getTitleColor$default(trackDownloadable.getF178843i(), z11, false, 2, null);
        int subTitleColor$default = getSubTitleColor$default(trackDownloadable.getF178843i(), z11, false, playListCoverABConfig.c(), 2, null);
        boolean z14 = z11 && z12;
        ItemShowAddToQueueIconExp itemShowAddToQueueIconExp = ItemShowAddToQueueIconExp.f176476a;
        DownloadTrackViewData downloadTrackViewData = new DownloadTrackViewData(charSequence, subtitle$default, coverUrl$default, fA, titleColor$default, subTitleColor$default, z14, itemShowAddToQueueIconExp.d(), itemShowAddToQueueIconExp.e(), new CollectViewData(isCollect(trackDownloadable.getF178843i()), new LoginEventContext(trackDownloadable.getF178843i().getContext(), "group_collect_track")), MathExtKt.c(ArtistSortLikeBadgeExp.f176412a.a(), getCollectState(trackDownloadable.getF178843i()).getF181483b()), !unPlayable(trackDownloadable.getF178843i()));
        downloadTrackViewData.setTagPresentation(TrackTagExtKt.d(trackDownloadable.getF178843i(), null, null, z13, false, false, false, null, false, false, true, QualityExtKt.h(trackDownloadable.getF178844j()), false, false, 6651, null));
        return downloadTrackViewData;
    }

    public static /* synthetic */ ManageTrackViewData toManageViewData$default(Track track, TrackPlayable trackPlayable, Boolean bool, boolean z11, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            bool = Boolean.FALSE;
        }
        if ((i11 & 8) != 0) {
            netLimitedFreeInfo = null;
        }
        return toManageViewData(track, trackPlayable, bool, z11, netLimitedFreeInfo);
    }

    @NotNull
    public static final ManageTrackViewData toManageViewData(@NotNull Track track, @NotNull TrackPlayable trackPlayable, @Nullable Boolean bool, boolean z11, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) trackPlayable, (Object) bool, z11, (Object) netLimitedFreeInfo, (Object) null, changeQuickRedirect2, true, 172393);
            if (patchProxyResultProxy.isSupported) {
                return (ManageTrackViewData) patchProxyResultProxy.result;
            }
        }
        CharSequence title = getTitle(track);
        boolean z12 = true;
        boolean z13 = !DigitalCheckStatusKt.b(checkDigitalAssetInfo(track)) || com.luna.common.arch.db.entity.TrackExtKt.h(trackPlayable);
        String subtitle$default = getSubtitle$default(track, false, null, 3, null);
        String coverUrl$default = getCoverUrl$default(track, null, 1, null);
        int titleColor = getTitleColor(track, false, z13);
        int subTitleColor = getSubTitleColor(track, false, z13, PlayListCoverABConfig.f177902a.c());
        if (!unPlayable(track) && !z13) {
            z12 = false;
        }
        ManageTrackViewData manageTrackViewData = new ManageTrackViewData(title, subtitle$default, coverUrl$default, titleColor, subTitleColor, PlayableUIExtKt.a(z12), bool != null ? bool.booleanValue() : false, null, 128, null);
        manageTrackViewData.setTagPresentation(TrackTagExtKt.d(track, null, null, isDownloaded(track), z11, trackPlayable.isMV(), false, null, false, false, true, null, false, false, 7651, null));
        return manageTrackViewData;
    }

    public static /* synthetic */ int getTitleColor$default(Track track, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        return getTitleColor(track, z11, z12);
    }

    public static final int getTitleColor(@NotNull Track track, boolean z11, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, z12, (Object) null, changeQuickRedirect2, true, 172363);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (z12 || !(normal(track) || purchasedOffline(track))) {
            return PlayableUIExtKt.f();
        }
        if (z11) {
            return PlayableUIExtKt.e();
        }
        return PlayableUIExtKt.d();
    }

    public static /* synthetic */ int getSubTitleColor$default(Track track, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        if ((i11 & 4) != 0) {
            z13 = false;
        }
        return getSubTitleColor(track, z11, z12, z13);
    }

    public static final int getSubTitleColor(@NotNull Track track, boolean z11, boolean z12, boolean z13) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, z12, z13, (Object) null, changeQuickRedirect2, true, 172429);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (z13) {
            return getSubTitleColorV2(track, z12);
        }
        return getSubTitleColorV1(track, z11, z12);
    }

    public static /* synthetic */ int getSubTitleColorV1$default(Track track, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z12 = false;
        }
        return getSubTitleColorV1(track, z11, z12);
    }

    public static final int getSubTitleColorV1(@NotNull Track track, boolean z11, boolean z12) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, z12, (Object) null, changeQuickRedirect2, true, 172396);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (z12 || !(normal(track) || purchasedOffline(track))) {
            return PlayableUIExtKt.f();
        }
        if (z11) {
            return PlayableUIExtKt.e();
        }
        return ResourceExtKt.getColor$default(R.color.__res_0x7f060312, null, 0, 3, null);
    }

    public static /* synthetic */ int getSubTitleColorV2$default(Track track, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return getSubTitleColorV2(track, z11);
    }

    public static final int getSubTitleColorV2(@NotNull Track track, boolean z11) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, z11, (Object) null, changeQuickRedirect2, true, 172443);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (z11 || (!normal(track) && !purchasedOffline(track))) {
            return PlayableUIExtKt.f();
        }
        return ResourceExtKt.getColor$default(R.color.__res_0x7f060312, null, 0, 3, null);
    }

    public static final int getLyricsViewColor(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172390);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (unPlayable(track)) {
            return PlayableUIExtKt.f();
        }
        return ResourceExtKt.getColor$default(R.color.__res_0x7f060312, null, 0, 3, null);
    }

    public static /* synthetic */ ListTrackViewData toListTrackViewData$default(Track track, ToListTrackViewDataParam toListTrackViewDataParam, NetLimitedFreeInfo netLimitedFreeInfo, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            netLimitedFreeInfo = null;
        }
        return toListTrackViewData(track, toListTrackViewDataParam, netLimitedFreeInfo);
    }

    @NotNull
    public static final ListTrackViewData toListTrackViewData(@NotNull Track track, @NotNull ToListTrackViewDataParam<?> toListTrackViewDataParam, @Nullable NetLimitedFreeInfo netLimitedFreeInfo) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) toListTrackViewDataParam, (Object) netLimitedFreeInfo, (Object) null, changeQuickRedirect2, true, 172426);
            if (patchProxyResultProxy.isSupported) {
                return (ListTrackViewData) patchProxyResultProxy.result;
            }
        }
        boolean zIsPlaying = toListTrackViewDataParam.getIsPlaying();
        boolean zIsPlayerPlaying = toListTrackViewDataParam.getIsPlayerPlaying();
        int index = toListTrackViewDataParam.getIndex();
        boolean zIsSubtitleHideAlbumName = toListTrackViewDataParam.getIsSubtitleHideAlbumName();
        boolean needExplicitIcon = toListTrackViewDataParam.getNeedExplicitIcon();
        boolean zIsDisabled = toListTrackViewDataParam.getIsDisabled();
        ListItemScene listItemScene = toListTrackViewDataParam.getListItemScene();
        boolean showCover = toListTrackViewDataParam.getShowCover();
        boolean showCollectView = toListTrackViewDataParam.getShowCollectView();
        int titleColor = getTitleColor(track, zIsPlaying, zIsDisabled);
        PlayListCoverABConfig playListCoverABConfig = PlayListCoverABConfig.f177902a;
        int subTitleColor = getSubTitleColor(track, zIsPlaying, zIsDisabled, playListCoverABConfig.c());
        CharSequence title = getTitle(track);
        if (playListCoverABConfig.c() && zIsPlaying) {
            title = SoundWaveSpanKt.c(title);
        }
        String subtitle$default = getSubtitle$default(track, zIsSubtitleHideAlbumName, null, 2, null);
        boolean z11 = true;
        String coverUrl$default = getCoverUrl$default(track, null, 1, null);
        if (!normal(track) && !purchasedOffline(track)) {
            z11 = false;
        }
        ListTrackViewData listTrackViewData = new ListTrackViewData(title, subtitle$default, coverUrl$default, PlayableUIExtKt.a(unPlayable(track) || zIsDisabled), titleColor, subTitleColor, PlayableUIExtKt.b(zIsPlaying, zIsDisabled, z11), R.string.__res_0x7f130c0c, ResourceExtKt.getColor$default(R.color.__res_0x7f06071d, null, 0, 3, null), String.valueOf(index), false, null, null, (playListCoverABConfig.c() && com.luna.common.arch.db.entity.TrackExtKt.g(track)) ? playListCoverABConfig.b() : 1, showCover, zIsPlaying && zIsPlayerPlaying, getAddToQueueIconResId(listItemScene), showCollectView, new CollectViewData(isCollect(track), new LoginEventContext(track.getContext(), "group_collect_track")), !unPlayable(track), toListTrackViewDataParam.getShowCollectCount(), getCollectState(track).getF181483b(), false, listItemScene == ListItemScene.PLAYLIST_SEARCH, 4201472, null);
        listTrackViewData.setTagPresentation(TrackTagExtKt.d(track, getSubtitle$default(track, zIsSubtitleHideAlbumName, null, 2, null), netLimitedFreeInfo, isDownloaded(track), needExplicitIcon, toListTrackViewDataParam.getQueueItem().isMV(), false, null, false, false, false, null, false, false, 8160, null));
        return listTrackViewData;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NotNull
    public static final CollectState getCollectState(@NotNull Track track) {
        CollectState collectState;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172397);
            if (patchProxyResultProxy.isSupported) {
                return (CollectState) patchProxyResultProxy.result;
            }
        }
        CollectState collectState2 = new CollectState(track.getIsCollected(), track.getCountCollected());
        MediaCollectService mediaCollectServiceA = MediaCollectServiceKt.a();
        return (mediaCollectServiceA == null || (collectState = (CollectState) mediaCollectServiceA.getState(track.getId(), collectState2)) == null) ? collectState2 : collectState;
    }

    public static final boolean isCollect(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172431);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return getCollectState(track).getF181482a();
    }

    public static final int getAddToQueueIconResId(@Nullable ListItemScene listItemScene) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) listItemScene, (Object) null, changeQuickRedirect2, true, 172404);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (listItemScene == ListItemScene.PLAYLIST || listItemScene == ListItemScene.ALBUM || listItemScene == ListItemScene.ARTIST || listItemScene == ListItemScene.DOWNLOAD || listItemScene == ListItemScene.HISTORY || listItemScene == ListItemScene.PLAYLIST_SEARCH) {
            return ItemShowAddToQueueIconExp.f176476a.d();
        }
        return 0;
    }

    public static final boolean canShowCollectView(@Nullable ListItemScene listItemScene) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) listItemScene, (Object) null, changeQuickRedirect2, true, 172405);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (ItemShowAddToQueueIconExp.f176476a.e()) {
            return listItemScene == ListItemScene.ALBUM || listItemScene == ListItemScene.DOWNLOAD || listItemScene == ListItemScene.HISTORY || listItemScene == ListItemScene.PLAYLIST_SEARCH;
        }
        return false;
    }

    public static final boolean normal(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172382);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AvailableStatus.f178422a.c(track.getStatus());
    }

    public static final boolean purchasedOffline(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172359);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AvailableStatus.f178422a.e(track.getStatus());
    }

    public static final boolean unPlayable(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172385);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AvailableStatus.f178422a.f(track.getStatus());
    }

    @NotNull
    public static final String getUnPlayableTips(@NotNull Track track) {
        String blockToast;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172381);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (AbroadManager.INSTANCE.isAbroadLimit()) {
            return ResourceExtKt.getString(R.string.__res_0x7f131912);
        }
        Integer status = track.getStatus();
        if (status != null && status.intValue() == 10) {
            DisplayHint displayHint = track.getDisplayHint();
            if (displayHint != null && (blockToast = displayHint.getBlockToast()) != null) {
                String str = StringsKt__StringsKt.isBlank(blockToast) ^ true ? blockToast : null;
                if (str != null) {
                    return str;
                }
            }
            return ResourceExtKt.getString(R.string.__res_0x7f130337);
        }
        return ResourceExtKt.getString(R.string.__res_0x7f130337);
    }

    @NotNull
    public static final String getUnDownloadTips(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172394);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (AbroadManager.INSTANCE.isAbroadLimit()) {
            return ResourceExtKt.getString(R.string.__res_0x7f131910);
        }
        return unPlayable(track) ? getUnPlayableTips(track) : TrackNoDownloadPermissionToastConfig.f183681b.value();
    }

    public static final int getUnCollectTips(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172395);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        return AbroadManager.INSTANCE.isAbroadLimit() ? R.string.__res_0x7f131911 : R.string.__res_0x7f130337;
    }

    public static final boolean noOperate(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172383);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AvailableStatus.f178422a.d(track.getStatus());
    }

    public static final boolean invisible(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172410);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return AvailableStatus.f178422a.b(track.getStatus());
    }

    public static final boolean isAlbumInvisible(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172451);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return (track.getAlbumId().length() == 0) || Intrinsics.areEqual(track.getAlbumId(), mDefaultAlbumID) || AvailableStatus.f178422a.d(track.getStatus());
    }

    public static final boolean isArtistInvisible(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172422);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return track.getArtists().isEmpty() || AvailableStatus.f178422a.d(track.getStatus());
    }

    public static /* synthetic */ BitRateInfo getSuitableBitRate$default(Track track, AudioQuality audioQuality, boolean z11, Function2 function2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function2 = null;
        }
        return getSuitableBitRate(track, audioQuality, z11, function2);
    }

    @Nullable
    public static final BitRateInfo getSuitableBitRate(@NotNull Track track, @NotNull AudioQuality audioQuality, boolean z11, @Nullable Function2<? super Track, ? super AudioQuality, Boolean> function2) {
        BitRateInfo bitRateInfo;
        BitRateInfo bitRateInfoPrevious;
        Quality qualityC;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) audioQuality, z11, (Object) function2, (Object) null, changeQuickRedirect2, true, 172401);
            if (patchProxyResultProxy.isSupported) {
                return (BitRateInfo) patchProxyResultProxy.result;
            }
        }
        Quality qualityJ = QualityExtKt.j(audioQuality, z11);
        List<BitRateInfo> bitRates = track.getBitRates();
        ListIterator<BitRateInfo> listIterator = bitRates.listIterator(bitRates.size());
        do {
            bitRateInfo = null;
            if (listIterator.hasPrevious()) {
                bitRateInfoPrevious = listIterator.previous();
                qualityC = Quality.Companion.c(Quality.INSTANCE, bitRateInfoPrevious.getQuality(), null, 2, null);
            }
            return bitRateInfo;
        } while (!(qualityC != null && qualityC.getValue() <= qualityJ.getValue() && (function2 == null || function2.invoke(track, QualityExtKt.h(qualityC)).booleanValue())));
        bitRateInfo = bitRateInfoPrevious;
        return bitRateInfo;
    }

    public static /* synthetic */ AudioQuality getSuitableAudioQuality$default(Track track, AudioQuality audioQuality, boolean z11, Function2 function2, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function2 = null;
        }
        return getSuitableAudioQuality(track, audioQuality, z11, function2);
    }

    @Nullable
    public static final AudioQuality getSuitableAudioQuality(@NotNull Track track, @NotNull AudioQuality audioQuality, boolean z11, @Nullable Function2<? super Track, ? super AudioQuality, Boolean> function2) {
        String quality;
        Quality qualityC;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) audioQuality, z11, (Object) function2, (Object) null, changeQuickRedirect2, true, 172425);
            if (patchProxyResultProxy.isSupported) {
                return (AudioQuality) patchProxyResultProxy.result;
            }
        }
        BitRateInfo suitableBitRate = getSuitableBitRate(track, audioQuality, z11, function2);
        if (suitableBitRate == null || (quality = suitableBitRate.getQuality()) == null || (qualityC = Quality.Companion.c(Quality.INSTANCE, quality, null, 2, null)) == null) {
            return null;
        }
        return QualityExtKt.h(qualityC);
    }

    public static final long getQualitySize(@NotNull Track track, @NotNull AudioQuality audioQuality, boolean z11) {
        Integer size;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) audioQuality, z11, (Object) null, changeQuickRedirect2, true, 172370);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultJ;
            }
        }
        BitRateInfo suitableBitRate$default = getSuitableBitRate$default(track, audioQuality, z11, null, 4, null);
        if (suitableBitRate$default == null || (size = suitableBitRate$default.getSize()) == null) {
            return 0L;
        }
        return size.intValue();
    }

    @NotNull
    public static final List<AudioQuality> getQualityOnlyVipDownload(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172361);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        if (track.qualityPlayMapNotEmpty()) {
            Map<String, QualityBenefitInfo> qualityMap = track.getQualityMap();
            if (qualityMap != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, QualityBenefitInfo> entry : qualityMap.entrySet()) {
                    QualityProperty downloadDetail = entry.getValue().getDownloadDetail();
                    if (BooleanExtKt.isTrue(downloadDetail != null ? downloadDetail.getNeedVip() : null)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Set setKeySet = linkedHashMap.keySet();
                if (setKeySet != null) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it = setKeySet.iterator();
                    while (it.hasNext()) {
                        Quality qualityC = Quality.Companion.c(Quality.INSTANCE, (String) it.next(), null, 2, null);
                        AudioQuality audioQualityH = qualityC != null ? QualityExtKt.h(qualityC) : null;
                        if (audioQualityH != null) {
                            arrayList.add(audioQualityH);
                        }
                    }
                    return arrayList;
                }
            }
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<String> qualityOnlyVipDownload = track.getQualityOnlyVipDownload();
        if (qualityOnlyVipDownload == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it2 = qualityOnlyVipDownload.iterator();
        while (it2.hasNext()) {
            Quality qualityC2 = Quality.Companion.c(Quality.INSTANCE, (String) it2.next(), null, 2, null);
            AudioQuality audioQualityH2 = qualityC2 != null ? QualityExtKt.h(qualityC2) : null;
            if (audioQualityH2 != null) {
                arrayList2.add(audioQualityH2);
            }
        }
        return arrayList2;
    }

    @Deprecated(message = "废弃，全景声音质需求中重新设计了音质播放和下载的权益，废弃qualityOnlyPurchasedCanPlay、qualityOnlyVipCanPlay字段")
    @NotNull
    public static final List<Quality> getQualityChargeCanPlay(@NotNull Track track) {
        List<String> qualityOnlyPurchasedCanPlay;
        List<String> qualityOnlyVipCanPlay;
        if (hasPurchased(track) || (qualityOnlyPurchasedCanPlay = track.getQualityOnlyPurchasedCanPlay()) == null) {
            qualityOnlyPurchasedCanPlay = CollectionsKt__CollectionsKt.emptyList();
        }
        if (hasPurchased(track) || (qualityOnlyVipCanPlay = track.getQualityOnlyVipCanPlay()) == null) {
            qualityOnlyVipCanPlay = CollectionsKt__CollectionsKt.emptyList();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = qualityOnlyPurchasedCanPlay.iterator();
        while (it.hasNext()) {
            linkedHashSet.add((String) it.next());
        }
        Iterator<T> it2 = qualityOnlyVipCanPlay.iterator();
        while (it2.hasNext()) {
            linkedHashSet.add((String) it2.next());
        }
        ArrayList arrayList = new ArrayList();
        Iterator it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            Quality qualityC = Quality.Companion.c(Quality.INSTANCE, (String) it3.next(), null, 2, null);
            if (qualityC != null) {
                arrayList.add(qualityC);
            }
        }
        return arrayList;
    }

    public static final boolean isTrackInfoValid(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172434);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (track.getAlbum().getId().length() > 0) {
            if (track.getVid().length() > 0) {
                return true;
            }
        }
        return false;
    }

    public static final boolean isTrackInfoComplete(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172389);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return (!isTrackInfoValid(track) || track.getTrackLyric() == null || track.getPlayerInfo() == null) ? false : true;
    }

    @NotNull
    public static final List<String> getAuthorIdList(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172430);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        ArrayList<NetArtistLink> artists = track.getArtists();
        ArrayList arrayList = new ArrayList();
        for (NetArtistLink netArtistLink : artists) {
            String id2 = netArtistLink.getId();
            if (StringsKt__StringsKt.isBlank(id2)) {
                UserBrief userInfo = netArtistLink.getUserInfo();
                id2 = userInfo != null ? userInfo.getId() : null;
            }
            if (id2 != null) {
                arrayList.add(id2);
            }
        }
        return arrayList;
    }

    @NotNull
    public static final List<String> getAuthorUserIdList(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172368);
            if (patchProxyResultProxy.isSupported) {
                return (List) patchProxyResultProxy.result;
            }
        }
        ArrayList<NetArtistLink> artists = track.getArtists();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = artists.iterator();
        while (it.hasNext()) {
            UserBrief userInfo = ((NetArtistLink) it.next()).getUserInfo();
            String id2 = userInfo != null ? userInfo.getId() : null;
            if (id2 != null) {
                arrayList.add(id2);
            }
        }
        return arrayList;
    }

    public static final int getLyricTranslationState(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172452);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (track.getTrackLyric() == null) {
            return -1;
        }
        TrackLyric trackLyric = track.getTrackLyric();
        Map<NetLyricsLanguage, TrackLyric> mapI = trackLyric != null ? trackLyric.i() : null;
        return mapI == null || mapI.isEmpty() ? 0 : 1;
    }

    public static final int getLyricTranslationState(@NotNull AITrack aITrack) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) aITrack, (Object) null, changeQuickRedirect2, true, 172411);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultI;
            }
        }
        if (aITrack.getTrackLyric() == null) {
            return -1;
        }
        TrackLyric trackLyric = aITrack.getTrackLyric();
        Map<NetLyricsLanguage, TrackLyric> mapI = trackLyric != null ? trackLyric.i() : null;
        return mapI == null || mapI.isEmpty() ? 0 : 1;
    }

    @Nullable
    public static final NetLyricType getLyricType(@Nullable Track track) {
        TrackLyric trackLyric;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172446);
            if (patchProxyResultProxy.isSupported) {
                return (NetLyricType) patchProxyResultProxy.result;
            }
        }
        if (track == null || (trackLyric = track.getTrackLyric()) == null) {
            return null;
        }
        return trackLyric.getF178507l();
    }

    @Nullable
    public static final NetLyricType getLyricType(@Nullable AITrack aITrack) {
        TrackLyric trackLyric;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) aITrack, (Object) null, changeQuickRedirect2, true, 172388);
            if (patchProxyResultProxy.isSupported) {
                return (NetLyricType) patchProxyResultProxy.result;
            }
        }
        if (aITrack == null || (trackLyric = aITrack.getTrackLyric()) == null) {
            return null;
        }
        return trackLyric.getF178507l();
    }

    @Nullable
    public static final String getGroupPaymentLevel(@Nullable Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172444);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        if (track != null && isDigitalAssetEver(track)) {
            return "4.0";
        }
        if (track != null ? Intrinsics.areEqual(track.getOnlyVipPlayable(), Boolean.TRUE) : false) {
            return EventConstant.Value.AUTH_VERSION_3;
        }
        if (track != null ? Intrinsics.areEqual(track.getOnlyVipDownload(), Boolean.TRUE) : false) {
            return "2.0";
        }
        if (track != null) {
            return "1.0";
        }
        return null;
    }

    public static final boolean is3PaymentLevel(@Nullable Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172371);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (track != null) {
            return Intrinsics.areEqual(track.getOnlyVipPlayable(), Boolean.TRUE);
        }
        return false;
    }

    @NotNull
    public static final String getSongReleaseDays(@Nullable Track track) {
        LabelDetail releaseLabel;
        String eventAttr;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172450);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return (track == null || (releaseLabel = track.getReleaseLabel()) == null || (eventAttr = releaseLabel.getEventAttr()) == null) ? "" : eventAttr;
    }

    @Nullable
    public static final String getTrackReleaseTagInArtistPage(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172442);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        LabelDetail releaseLabel = track.getReleaseLabel();
        if (releaseLabel != null) {
            return releaseLabel.getText();
        }
        return null;
    }

    public static final boolean hasLyrics(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172437);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        TrackLyric trackLyric = track.getTrackLyric();
        String strT = trackLyric != null ? trackLyric.getF178508m() : null;
        return !(strT == null || strT.length() == 0);
    }

    public static final boolean hasDownloadPermission(@NotNull Track track) {
        Integer downloadStatus;
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172378);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (com.luna.common.arch.db.entity.TrackExtKt.g(track) || unPlayable(track)) {
            return false;
        }
        return isPurchasedDigitalAssetEver(track) || !DigitalCheckStatusKt.a(checkDigitalAssetInfo(track)) || (downloadStatus = track.getDownloadStatus()) == null || downloadStatus.intValue() != 1;
    }

    public static final boolean hasLossLessQuality(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172369);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        List<BitRateInfo> bitRates = track.getBitRates();
        if (!(bitRates instanceof Collection) || !bitRates.isEmpty()) {
            Iterator<T> it = bitRates.iterator();
            while (it.hasNext()) {
                if (Quality.Companion.c(Quality.INSTANCE, ((BitRateInfo) it.next()).getQuality(), null, 2, null) == Quality.LOSSLESS) {
                    return true;
                }
            }
        }
        return false;
    }

    @NotNull
    public static final String getFormatDuration(@NotNull Track track) {
        ChangeQuickRedirect changeQuickRedirect2 = changeQuickRedirect;
        if (changeQuickRedirect2 != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) track, (Object) null, changeQuickRedirect2, true, 172423);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        return String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(track.getDuration() / 60000), Long.valueOf((track.getDuration() / 1000) % ((long) 60))}, 2));
    }
}
