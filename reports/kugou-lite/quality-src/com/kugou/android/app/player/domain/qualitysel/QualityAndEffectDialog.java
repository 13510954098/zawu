package com.kugou.android.app.player.domain.qualitysel;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.kugou.android.app.FrameworkActivity;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.app.eq.entity.ViperCurrAttribute;
import com.kugou.android.app.eq.entity.ViperCurrEntity;
import com.kugou.android.app.eq.entity.ViperOfficialEffect;
import com.kugou.android.app.eq.soundeffect.DownloadableSoundEffect;
import com.kugou.android.app.eq.soundeffect.ThreeDLiyinPlusSoundEffect;
import com.kugou.android.app.eq.utils.EQFunctionUtil;
import com.kugou.android.app.home.common.dialog.NeedCTVipDialog;
import com.kugou.android.app.k0;
import com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface;
import com.kugou.android.app.player.domain.qualitysel.item.QualitySwitchItemView;
import com.kugou.android.app.player.land.entity.TemplateEntity;
import com.kugou.android.app.player.liyintrial.LiyinTrialItemState;
import com.kugou.android.app.player.liyintrial.PlayerLiyinTrialGuideView;
import com.kugou.android.common.entity.KGMusic;
import com.kugou.android.common.entity.KGSong;
import com.kugou.android.common.entity.z;
import com.kugou.android.common.utils.KGSystemUtil;
import com.kugou.android.musiccloud.MusicCloudManager;
import com.kugou.android.musiccloud.bean.MusicCloudFile;
import com.kugou.android.tmeab.SimpleConfigHandler;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.base.AbsFrameworkFragment;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.musicfees.MusicFeesInterface;
import com.kugou.common.network.protocol.H2QuicVersion;
import com.kugou.common.setting.DefaultPrefs;
import com.kugou.common.skinpro.entity.SkinColorType;
import com.kugou.common.skinpro.event.SkinChangedEvent;
import com.kugou.common.utils.ListUtil;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.d2;
import com.kugou.common.utils.f4;
import com.kugou.common.utils.l3;
import com.kugou.common.utils.q4;
import com.kugou.common.utils.r4;
import com.kugou.common.utils.t2;
import com.kugou.common.widget.KGProgressDialog;
import com.kugou.fanxing.allinone.base.bi.agent.EVParam;
import com.kugou.framework.musicfees.d0;
import com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface;
import com.kugou.framework.musicfees.entity.MusicTransParamEnenty;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.musicfees.feefront.FeeFrontInterceptDialogUtils;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.kugou.framework.scan.ScanUtil;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.BackgroundServiceUtil;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.YoungSettingPrefs;
import com.qq.e.tg.playable.TADPlayableActionName;
import com.tencent.ams.dsdk.core.hippy.DKHippyEvent;
import com.tencent.ams.mosaic.MosaicEvent;
import com.tencent.kuikly.core.render.android.p001const.KRViewConst;
import com.tencent.mtt.hippy.dom.node.NodeProps;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.tdf.TDFCSSConstants;
import com.tencent.tdf.script.TDFScriptConstantsKt;
import com.tencentmusic.ad.adapter.common.stat.MadReportEvent;
import com.tme.fireeye.crash.comm.info.Constants;
import com.tme.fireeye.lib.base.db.table.KeyValueTable;
import com.tme.qqmusic.qmkuikly.base.KKModuleConstants;
import de.greenrobot.event.EventBus;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000¬\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0011\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b*\u0002õ\u0001\u0018\u0000 \u0085\u00022\u00020\u00012\u00020\u0002:\u0006\u0086\u0002\u0087\u0002\u0088\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0010J\u000f\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0013\u0010\fJ\u0017\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001d\u0010\u0010J\u000f\u0010\u001e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u001e\u0010\tJ\u000f\u0010\u001f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010\fJ\u001f\u0010#\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020\u0007H\u0002¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010(\u001a\u00020'2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b(\u0010)J\u0015\u0010+\u001a\b\u0012\u0004\u0012\u00020 0*H\u0002¢\u0006\u0004\b+\u0010,J\u0019\u0010-\u001a\u00020'2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b-\u0010)J\u000f\u0010.\u001a\u00020\nH\u0002¢\u0006\u0004\b.\u0010\fJ\u000f\u0010/\u001a\u00020\nH\u0002¢\u0006\u0004\b/\u0010\fJ\u000f\u00100\u001a\u00020\nH\u0002¢\u0006\u0004\b0\u0010\fJ\u000f\u00101\u001a\u00020\nH\u0002¢\u0006\u0004\b1\u0010\fJ\u000f\u00102\u001a\u00020\nH\u0002¢\u0006\u0004\b2\u0010\fJ\u000f\u00104\u001a\u000203H\u0002¢\u0006\u0004\b4\u00105J\u0019\u00107\u001a\u00020\n2\b\b\u0002\u00106\u001a\u00020'H\u0002¢\u0006\u0004\b7\u00108J\u000f\u00109\u001a\u00020\nH\u0002¢\u0006\u0004\b9\u0010\fJ\u000f\u0010:\u001a\u00020\nH\u0002¢\u0006\u0004\b:\u0010\fJ\u0017\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u0010\u0010J\u0019\u0010>\u001a\u00020'2\b\u0010=\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b>\u0010?J#\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010 2\b\u0010=\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020C2\u0006\u0010@\u001a\u00020 H\u0002¢\u0006\u0004\bD\u0010EJ\u0017\u0010F\u001a\u00020'2\u0006\u0010@\u001a\u00020 H\u0002¢\u0006\u0004\bF\u0010)J9\u0010M\u001a\u00020\n2\u0006\u0010H\u001a\u00020G2\u0006\u0010@\u001a\u00020 2\u0006\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u00020'2\b\u0010L\u001a\u0004\u0018\u00010KH\u0002¢\u0006\u0004\bM\u0010NJ\u0019\u0010O\u001a\u00020'2\b\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\bO\u0010)J'\u0010R\u001a\u00020\n2\u0006\u0010!\u001a\u00020 2\u0006\u0010P\u001a\u00020'2\u0006\u0010Q\u001a\u00020'H\u0002¢\u0006\u0004\bR\u0010SJ\u0017\u0010T\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\nH\u0002¢\u0006\u0004\bV\u0010\fJ!\u0010Z\u001a\u00020\n2\u0006\u0010X\u001a\u00020W2\b\b\u0002\u0010Y\u001a\u00020'H\u0002¢\u0006\u0004\bZ\u0010[J\u0017\u0010\\\u001a\u00020\n2\u0006\u0010X\u001a\u00020WH\u0002¢\u0006\u0004\b\\\u0010]J\u000f\u0010^\u001a\u00020\nH\u0002¢\u0006\u0004\b^\u0010\fJ\u0019\u0010a\u001a\u00020\n2\b\u0010`\u001a\u0004\u0018\u00010_H\u0014¢\u0006\u0004\ba\u0010bJ\u0017\u0010e\u001a\u00020'2\u0006\u0010d\u001a\u00020cH\u0016¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\n¢\u0006\u0004\bg\u0010\fJ!\u0010j\u001a\u00020\n2\u0012\u0010i\u001a\n\u0012\u0006\b\u0001\u0012\u00020 0h\"\u00020 ¢\u0006\u0004\bj\u0010kJ\u0017\u0010m\u001a\u00020\n2\b\u0010l\u001a\u0004\u0018\u00010 ¢\u0006\u0004\bm\u0010UJ\u0015\u0010o\u001a\u00020\n2\u0006\u0010n\u001a\u00020\r¢\u0006\u0004\bo\u0010\u0010J\u0015\u0010p\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bp\u0010\u0010J\u0015\u0010q\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\bq\u0010\u0010J\u000f\u0010r\u001a\u00020\nH\u0016¢\u0006\u0004\br\u0010\fJ\u000f\u0010s\u001a\u00020\nH\u0016¢\u0006\u0004\bs\u0010\fJ\u0017\u0010u\u001a\u00020\n2\u0006\u0010t\u001a\u00020'H\u0016¢\u0006\u0004\bu\u00108J\u000f\u0010v\u001a\u00020\nH\u0014¢\u0006\u0004\bv\u0010\fJ\r\u0010w\u001a\u00020'¢\u0006\u0004\bw\u0010xJ\r\u0010y\u001a\u00020'¢\u0006\u0004\by\u0010xJ\r\u0010{\u001a\u00020z¢\u0006\u0004\b{\u0010|J\u0017\u0010~\u001a\u00020\n2\u0006\u0010}\u001a\u00020\u0007H\u0016¢\u0006\u0004\b~\u0010\u007fJ\u001a\u0010\u0082\u0001\u001a\u00020\n2\b\u0010\u0081\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001e\u0010\u0085\u0001\u001a\u00020\n2\f\u0010\u0081\u0001\u001a\u0007\u0012\u0002\b\u00030\u0084\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u001c\u0010\u0082\u0001\u001a\u00020\n2\n\u0010\u0081\u0001\u001a\u0005\u0018\u00010\u0087\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0088\u0001J\u000f\u0010\u0089\u0001\u001a\u00020\n¢\u0006\u0005\b\u0089\u0001\u0010\fJ\u001f\u0010\u008b\u0001\u001a\u00020\n2\u000b\b\u0002\u0010\u008a\u0001\u001a\u0004\u0018\u00010GH\u0007¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u0011\u0010\u008d\u0001\u001a\u00020'H\u0014¢\u0006\u0005\b\u008d\u0001\u0010xJ\u0013\u0010\u008e\u0001\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0005\b\u008e\u0001\u0010\tJ\u0019\u0010\u0090\u0001\u001a\u00030\u008f\u00012\u0006\u0010!\u001a\u00020 ¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u0015\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u0001H\u0016¢\u0006\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001a\u0010\u0098\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009b\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001a\u0010\u009d\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u0097\u0001R\u001a\u0010\u009f\u0001\u001a\u00030\u0095\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u0097\u0001R\u0019\u0010¢\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u001b\u0010¤\u0001\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010\u009a\u0001R\u001c\u0010¦\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¥\u0001\u0010\u0097\u0001R\u001a\u0010ª\u0001\u001a\u00030§\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001R\u0019\u0010¬\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¡\u0001R\u001f\u0010¯\u0001\u001a\b\u0012\u0004\u0012\u00020 0h8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010°\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001a\u0010·\u0001\u001a\u00030´\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001c\u0010¹\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u0097\u0001R\u001c\u0010»\u0001\u001a\u0005\u0018\u00010\u0095\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010\u0097\u0001R\u001a\u0010l\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u001c\u0010Á\u0001\u001a\u0005\u0018\u00010¾\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¿\u0001\u0010À\u0001R\u0019\u0010Ã\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010¡\u0001R\u0019\u0010Æ\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010Å\u0001R\u001c\u0010Ê\u0001\u001a\u0005\u0018\u00010Ç\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010É\u0001R\u001c\u0010Î\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÌ\u0001\u0010Í\u0001R\u001b\u0010Ï\u0001\u001a\u0005\u0018\u00010´\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b}\u0010¶\u0001R\u001c\u0010Ó\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Ò\u0001R\"\u0010×\u0001\u001a\u000b\u0012\u0004\u0012\u00020W\u0018\u00010Ô\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÕ\u0001\u0010Ö\u0001R\u0019\u0010Ù\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bØ\u0001\u0010Å\u0001R\u001c\u0010Ý\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u0019\u0010à\u0001\u001a\u00020z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÞ\u0001\u0010ß\u0001R\u0019\u0010â\u0001\u001a\u00020z8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bá\u0001\u0010ß\u0001R\u0018\u0010æ\u0001\u001a\u00030ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R\u0019\u0010è\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bç\u0001\u0010Å\u0001R\u0019\u0010ê\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bé\u0001\u0010Å\u0001R\u0019\u0010ì\u0001\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bë\u0001\u0010¡\u0001R\u0019\u0010î\u0001\u001a\u00020\u00078\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bí\u0001\u0010\u009a\u0001R\u0019\u0010ð\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bï\u0001\u0010ë\u0001R\u0019\u0010ñ\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010ë\u0001R\u0019\u0010ò\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bß\u0001\u0010Å\u0001R\u0019\u0010ô\u0001\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bó\u0001\u0010Å\u0001R\u0018\u0010ø\u0001\u001a\u00030õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R\u001c\u0010ü\u0001\u001a\u0005\u0018\u00010ù\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bú\u0001\u0010û\u0001R&\u0010\u0080\u0002\u001a\t\u0012\u0004\u0012\u00020z0Ô\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\bý\u0001\u0010þ\u0001\u001a\u0005\bÿ\u0001\u0010,R \u0010\u0084\u0002\u001a\t\u0018\u00010\u0081\u0002R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0002\u0010\u0083\u0002¨\u0006\u0089\u0002"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "Lcom/kugou/common/dialog8/b;", "Landroid/view/View$OnClickListener;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/view/View;", "a1", "()Landroid/view/View;", "Lkotlin/i;", "U0", "()V", "", "index", "f2", "(I)V", "targetTab", "N0", "K0", "", "dx", "W0", "(F)F", "M1", "I1", "(F)V", "totalDx", "L1", "j2", "X0", "u1", "Lcom/kugou/android/app/player/domain/qualitysel/w;", "qualityItemEntity", "itemView", "w1", "(Lcom/kugou/android/app/player/domain/qualitysel/w;Landroid/view/View;)V", "O1", "()Lcom/kugou/android/app/player/domain/qualitysel/w;", "", "z1", "(Lcom/kugou/android/app/player/domain/qualitysel/w;)Z", "", "N1", "()Ljava/util/List;", "y1", "U1", "R1", "P1", H2QuicVersion.HTTP2, "S1", "Lcom/kugou/android/app/player/liyintrial/b;", "f1", "()Lcom/kugou/android/app/player/liyintrial/b;", "resetDownloadState", "g2", "(Z)V", "Q1", "d2", "quality", "T1", "pos", "q1", "(Ljava/lang/Integer;)Z", "entity", EVParam.f109114p1, "(Lcom/kugou/android/app/player/domain/qualitysel/w;Ljava/lang/Integer;)V", "Lo90/a;", EVParam.f109112e1, "(Lcom/kugou/android/app/player/domain/qualitysel/w;)Lo90/a;", "S0", "Lcom/kugou/framework/service/entity/KGMusicWrapper;", "wrapper", "transferEntity", "isPlayMusicCloud", "Lcom/kugou/common/musicfees/MusicFeesInterface;", "feesDelegate", EVParam.f109113e2, "(Lcom/kugou/framework/service/entity/KGMusicWrapper;Lcom/kugou/android/app/player/domain/qualitysel/w;Lo90/a;ZLcom/kugou/common/musicfees/MusicFeesInterface;)V", "V0", "fromRecv", "fromTrial", "l1", "(Lcom/kugou/android/app/player/domain/qualitysel/w;ZZ)V", "k2", "(Lcom/kugou/android/app/player/domain/qualitysel/w;)V", "t1", "Lcom/kugou/android/app/eq/entity/ViperOfficialEffect;", "voe", "skipPrivilegeCheck", "l2", "(Lcom/kugou/android/app/eq/entity/ViperOfficialEffect;Z)V", "g1", "(Lcom/kugou/android/app/eq/entity/ViperOfficialEffect;)V", "E1", "Landroid/os/Bundle;", "savedInstanceState", TDFScriptConstantsKt.SCRIPT_FUNCTION_onCreate, "(Landroid/os/Bundle;)V", "Landroid/view/MotionEvent;", "ev", "dispatchTouchEvent", "(Landroid/view/MotionEvent;)Z", "updateSkin", "", "newItems", "k1", "([Lcom/kugou/android/app/player/domain/qualitysel/w;)V", "standardQualityEntity", "W1", "selectedIndex", "X1", "V1", "c2", MadReportEvent.ACTION_SHOW, "dismiss", MosaicEvent.KEY_EVENT_HAS_FOCUS, "onWindowFocusChanged", DKHippyEvent.EVENT_STOP, "r1", "()Z", "s1", "", "m1", "()J", "v", NodeProps.ON_CLICK, "(Landroid/view/View;)V", "Lcom/kugou/common/skinpro/event/SkinChangedEvent;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "(Lcom/kugou/common/skinpro/event/SkinChangedEvent;)V", "Lp8/o;", "onEvent", "(Lp8/o;)V", "Ls8/m;", "(Ls8/m;)V", "P0", "music", Constants.BASE_IN_PLUGIN_ID, "(Lcom/kugou/framework/service/entity/KGMusicWrapper;)V", "isUseBlurDelegate", "getTargetView", "", "o1", "(Lcom/kugou/android/app/player/domain/qualitysel/w;)Ljava/lang/String;", "", "getRadius", "()[F", "Landroid/widget/TextView;", "b", "Landroid/widget/TextView;", "mTitleQuality", com.byazt.qam.c.f18382pr, "Landroid/view/View;", "mTabLayout", "d", "mTabQuality", "e", "mTabEffect", com.tencent.qqmusic.sword.Constants.REFLECT_FIELD_FLAG, "I", "mCurrentTab", "g", "mVipBarLayout", "h", "mVipBarTextView", "Landroid/view/LayoutInflater;", "i", "Landroid/view/LayoutInflater;", "inflater", "j", "curIndex", KeyValueTable.COLUMN_KEY, "[Lcom/kugou/android/app/player/domain/qualitysel/w;", "items", "Landroid/widget/ScrollView;", "l", "Landroid/widget/ScrollView;", "mQualityScrollView", "Landroid/widget/LinearLayout;", "m", "Landroid/widget/LinearLayout;", "qualityContentView", "n", "hireTv", "o", "qualityTipsTv", "p", "Lcom/kugou/android/app/player/domain/qualitysel/w;", "Lcom/kugou/framework/musicfees/ui/b;", "q", "Lcom/kugou/framework/musicfees/ui/b;", "dismissLoadingDialog", "r", "type", TDFCSSConstants.TDF_CSS_S, "Z", "hasQLimit", "Landroid/widget/FrameLayout;", "t", "Landroid/widget/FrameLayout;", "effect_layout", "Landroidx/recyclerview/widget/RecyclerView;", "u", "Landroidx/recyclerview/widget/RecyclerView;", "effectRecyclerView", "effect_goto_layout", "Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter;", com.byazt.edb.w.f7583pr, "Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter;", "effectAdapter", "", KRViewConst.X, "Ljava/util/List;", "officialEffectList", KRViewConst.Y, "effectDataLoaded", "Lcom/kugou/common/widget/KGProgressDialog;", "z", "Lcom/kugou/common/widget/KGProgressDialog;", "effectDownloadLoadingDialog", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "J", "liyinClaimEndTime", "B", "liyinClaimUserId", "Ljava/lang/Runnable;", "C", "Ljava/lang/Runnable;", "liyinTrialUiAction", "D", "liyinTrialWasActive", ExifInterface.LONGITUDE_EAST, "liyinTabSelectionChanged", "F", "liyinTabShowVersion", "G", "mBodyRoot", "H", "mDownX", "mDownY", "mIsDragging", "K", "mIsScrollConfirmed", "com/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$c", "L", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$c;", "qualityItemClickInterface", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$OnItemClickListener;", "M", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$OnItemClickListener;", "onItemClickListener", "newViperIds$delegate", "Lkotlin/Lazy;", "n1", "newViperIds", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$a;", "N", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$a;", "loadTask", "O", "Companion", "a", "OnItemClickListener", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualityAndEffectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,2062:1\n3829#2:2063\n4344#2,2:2064\n1682#2,6:2074\n360#3,7:2066\n1869#3,2:2080\n1869#3,2:2082\n1#4:2073\n*S KotlinDebug\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog\n*L\n740#1:2063\n740#1:2064,2\n1262#1:2074,6\n1014#1:2066,7\n1457#1:2080,2\n1540#1:2082,2\n*E\n"})
public final class QualityAndEffectDialog extends com.kugou.common.dialog8.b implements View.OnClickListener {

    @Nullable
    private static WeakReference<QualityAndEffectDialog> P;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private long liyinClaimEndTime;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private long liyinClaimUserId;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @NotNull
    private final Runnable liyinTrialUiAction;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean liyinTrialWasActive;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private boolean liyinTabSelectionChanged;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private int liyinTabShowVersion;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private View mBodyRoot;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private float mDownX;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private float mDownY;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private boolean mIsDragging;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private boolean mIsScrollConfirmed;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @NotNull
    private final c qualityItemClickInterface;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @Nullable
    private OnItemClickListener onItemClickListener;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    @Nullable
    private a loadTask;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private TextView mTitleQuality;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private View mTabLayout;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private TextView mTabQuality;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private TextView mTabEffect;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int mCurrentTab;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private View mVipBarLayout;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private TextView mVipBarTextView;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    private LayoutInflater inflater;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private int curIndex;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private w[] items;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ScrollView mQualityScrollView;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private LinearLayout qualityContentView;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private TextView hireTv;

    /* JADX INFO: renamed from: newViperIds$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy newViperIds;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private TextView qualityTipsTv;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private w standardQualityEntity;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private com.kugou.framework.musicfees.ui.b dismissLoadingDialog;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    private int type;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    private boolean hasQLimit;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private FrameLayout effect_layout;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private RecyclerView effectRecyclerView;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private LinearLayout effect_goto_layout;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OfficialEffectGridAdapter effectAdapter;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private List<ViperOfficialEffect> officialEffectList;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean effectDataLoaded;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private KGProgressDialog effectDownloadLoadingDialog;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int Q = Color.parseColor("#6F471C");
    private static final int R = Color.parseColor("#EFBB83");
    private static final int S = Color.parseColor("#CC695035");
    private static final int T = Color.parseColor("#EFBB83");

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0012\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\r\u001a\u0004\b\u0015\u0010\u000fR\u0014\u0010\u0016\u001a\u00020\u000b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\rR\u001e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0018\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$Companion;", "", "<init>", "()V", "", "prepareLiyinTrialEndPopup", "()Z", "Lcom/kugou/common/musicfees/mediastore/entity/e;", "goods", "isShowPayIcon", "(Lcom/kugou/common/musicfees/mediastore/entity/e;)Z", "", "SELECTED_TEXT_COLOR", "I", "getSELECTED_TEXT_COLOR", "()I", "SELECTED_TEXT_COLOR_DARK_SKIN", "getSELECTED_TEXT_COLOR_DARK_SKIN", "SELECTED_SECONDARY_TEXT_COLOR", "getSELECTED_SECONDARY_TEXT_COLOR", "SELECTED_SECONDARY_TEXT_COLOR_DARK_SKIN", "getSELECTED_SECONDARY_TEXT_COLOR_DARK_SKIN", "TOUCH_SLOP", "Ljava/lang/ref/WeakReference;", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "showingDialog", "Ljava/lang/ref/WeakReference;", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int getSELECTED_SECONDARY_TEXT_COLOR() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72623603089932L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                }
            }
            return QualityAndEffectDialog.S;
        }

        public final int getSELECTED_SECONDARY_TEXT_COLOR_DARK_SKIN() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72627898057229L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                }
            }
            return QualityAndEffectDialog.T;
        }

        public final int getSELECTED_TEXT_COLOR() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72615013155338L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                }
            }
            return QualityAndEffectDialog.Q;
        }

        public final int getSELECTED_TEXT_COLOR_DARK_SKIN() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72619308122635L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Integer) swordProxyResultProxy0Arg.result).intValue();
                }
            }
            return QualityAndEffectDialog.R;
        }

        @JvmStatic
        public final boolean isShowPayIcon(@NotNull com.kugou.common.musicfees.mediastore.entity.e goods) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(goods, this, 72610718188041L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            kotlin.jvm.internal.k.g(goods, "goods");
            if (a2.f106038e) {
                a2.D("zzm-log", "goods:" + goods.N() + "charge:" + goods.H());
            }
            return (f0.k0(goods) || f0.T(goods)) ? false : true;
        }

        public final boolean prepareLiyinTrialEndPopup() {
            QualityAndEffectDialog qualityAndEffectDialog;
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72606423220744L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
                }
            }
            WeakReference weakReference = QualityAndEffectDialog.P;
            if (weakReference == null || (qualityAndEffectDialog = (QualityAndEffectDialog) weakReference.get()) == null || !qualityAndEffectDialog.isShowing()) {
                return true;
            }
            qualityAndEffectDialog.d2();
            RecyclerView recyclerView = qualityAndEffectDialog.effectRecyclerView;
            if (recyclerView != null && qualityAndEffectDialog.mCurrentTab == 1 && recyclerView.isShown() && recyclerView.isAttachedToWindow()) {
                if (recyclerView.hasPendingAdapterUpdates()) {
                    return false;
                }
                RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
                if (itemAnimator != null) {
                    itemAnimator.endAnimations();
                }
            }
            return true;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$OnItemClickListener;", "", "", "pos", "", "a", "(Ljava/lang/Integer;)Z", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface OnItemClickListener {
        boolean a(@Nullable Integer pos);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0001B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0015\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J!\u0010\u0018\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00122\b\u0010\u0016\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J%\u0010\u001d\u001a\u0004\u0018\u00010\u00042\u0012\u0010\u001c\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00020\u001b\"\u00020\u0002H\u0014¢\u0006\u0004\b\u001d\u0010\u001eJ\u0019\u0010\u001f\u001a\u00020\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u001f\u0010 R\"\u0010&\u001a\u0010\u0012\f\u0012\n #*\u0004\u0018\u00010\"0\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020\u00028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0010\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010-R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010-R\u0016\u00101\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u00100R\u0016\u00102\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u00100R\u0016\u00103\u001a\u00020\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010(¨\u00064"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$a;", "Landroid/os/AsyncTask;", "Lcom/kugou/framework/service/entity/KGMusicWrapper;", "", "Lcom/kugou/common/musicfees/mediastore/entity/a;", "<init>", "(Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;)V", "Lcom/kugou/common/musicfees/mediastore/entity/e;", "goods", "", "g", "(Lcom/kugou/common/musicfees/mediastore/entity/e;)Ljava/lang/String;", "Lcom/kugou/android/app/player/domain/qualitysel/w;", "entity", "goodsLevel", "Lkotlin/i;", com.byazt.qam.c.f18382pr, "(Lcom/kugou/android/app/player/domain/qualitysel/w;Lcom/kugou/common/musicfees/mediastore/entity/e;I)V", "", "h", "(Lcom/kugou/common/musicfees/mediastore/entity/e;)Z", "i", "result", "qualityLevel", "e", "(Lcom/kugou/common/musicfees/mediastore/entity/a;I)Z", "d", "", "params", com.tencent.qqmusic.sword.Constants.REFLECT_FIELD_FLAG, "([Lcom/kugou/framework/service/entity/KGMusicWrapper;)Lcom/kugou/common/musicfees/mediastore/entity/a;", "j", "(Lcom/kugou/common/musicfees/mediastore/entity/a;)V", "Ljava/lang/ref/WeakReference;", "Lcom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog;", "kotlin.jvm.PlatformType", "a", "Ljava/lang/ref/WeakReference;", "dialogRef", "b", "I", "resourceSize", "Lcom/kugou/framework/service/entity/KGMusicWrapper;", "wrapper", "Lcom/kugou/android/common/entity/KGMusic;", "Lcom/kugou/android/common/entity/KGMusic;", "kgMusic", "forFillHashMusic", "Z", "isNeedCompleteHash320", "isNeedCompleteSqHash", "popDialogSongQuality", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQualityAndEffectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$LoadQualityTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,2062:1\n1#2:2063\n360#3,7:2064\n37#4:2071\n36#4,3:2072\n*S KotlinDebug\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$LoadQualityTask\n*L\n1943#1:2064,7\n1952#1:2071\n1952#1:2072,3\n*E\n"})
    final class a extends AsyncTask<KGMusicWrapper, Integer, com.kugou.common.musicfees.mediastore.entity.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
        @NotNull
        private final WeakReference<QualityAndEffectDialog> dialogRef;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
        private int resourceSize;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
        private KGMusicWrapper wrapper;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private KGMusic kgMusic;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
        @Nullable
        private KGMusic forFillHashMusic;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
        private boolean isNeedCompleteHash320;

        /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
        private boolean isNeedCompleteSqHash;

        /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
        private int popDialogSongQuality = -1;

        /* JADX INFO: renamed from: com.kugou.android.app.player.domain.qualitysel.QualityAndEffectDialog$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public /* synthetic */ class C0641a {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[SongQuality.values().length];
                try {
                    iArr[SongQuality.QUALITY_LOW.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[SongQuality.QUALITY_STANDARD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[SongQuality.QUALITY_HIGHEST.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[SongQuality.QUALITY_SUPER.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[SongQuality.QUALITY_HIFI_HIGH.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[SongQuality.QUALITY_VIPER_MASTERTAPE.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public a() {
            this.dialogRef = new WeakReference<>(QualityAndEffectDialog.this);
        }

        private final void c(w entity, com.kugou.common.musicfees.mediastore.entity.e goods, int goodsLevel) {
            MusicTransParamEnenty musicTransParamEnentyY;
            if ((SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(entity, goods, Integer.valueOf(goodsLevel), this, 72559178579469L).isSupported) && com.kugou.framework.service.ipc.util.a.INSTANCE.o() && (musicTransParamEnentyY = goods.y()) != null) {
                if (goodsLevel == 2) {
                    if (TextUtils.isEmpty(musicTransParamEnentyY.getOgg128Hash()) || musicTransParamEnentyY.getOgg128FileSize() <= 0) {
                        return;
                    }
                    entity.k(f4.G(musicTransParamEnentyY.getOgg128FileSize()));
                    return;
                }
                if (goodsLevel == 4 && !TextUtils.isEmpty(musicTransParamEnentyY.getOgg320Hash()) && musicTransParamEnentyY.getOgg320FileSize() > 0) {
                    entity.k(f4.G(musicTransParamEnentyY.getOgg320FileSize()));
                }
            }
        }

        private final boolean d(com.kugou.common.musicfees.mediastore.entity.a result, int qualityLevel) {
            List<com.kugou.common.musicfees.mediastore.entity.e> listC;
            List<com.kugou.common.musicfees.mediastore.entity.e> listL;
            boolean z11;
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(result, Integer.valueOf(qualityLevel), this, 72576358449161L);
                if (swordProxyResultProxy2Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
                }
            }
            if (result == null || result.f() == 0 || (listC = result.c()) == null || listC.size() != this.resourceSize) {
                return false;
            }
            com.kugou.common.musicfees.mediastore.entity.e eVar = listC.get(0);
            if (i(eVar) || (listL = eVar.L()) == null) {
                return false;
            }
            loop0: while (true) {
                z11 = false;
                for (com.kugou.common.musicfees.mediastore.entity.e eVar2 : listL) {
                    if (qualityLevel == eVar2.w()) {
                        if (qualityLevel == 101 && !da0.m.i()) {
                            break loop0;
                        }
                        if (!MusicPkgFeeUtilsV3.b(eVar2.y()) && !f0.T(eVar2) && !f0.I(eVar2)) {
                            if (f0.a0(eVar2) || f0.A0(eVar2) || (f0.e(eVar2) && (!MusicPkgFeeUtilsV3.m(eVar2) || hx.a.p2() || hx.a.g2()))) {
                                z11 = true;
                            }
                        }
                    }
                }
                break loop0;
            }
            return z11;
        }

        private final boolean e(com.kugou.common.musicfees.mediastore.entity.a result, int qualityLevel) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(result, Integer.valueOf(qualityLevel), this, 72572063481864L);
                if (swordProxyResultProxy2Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
                }
            }
            if ((qualityLevel == 100 || qualityLevel == 101 || qualityLevel == 10) && hx.a.A2()) {
                return false;
            }
            if (qualityLevel == 6 && (hx.a.B2() || hx.a.A2() || hx.a.o2())) {
                return false;
            }
            return d(result, qualityLevel);
        }

        private final String g(com.kugou.common.musicfees.mediastore.entity.e goods) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(goods, this, 72554883612172L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (String) swordProxyResultProxy1Arg.result;
                }
            }
            if ((goods != null ? goods.u() : null) == null) {
                return "未知";
            }
            String strG = f4.G(goods.u().d());
            kotlin.jvm.internal.k.f(strG, "getSizeText(...)");
            return strG;
        }

        private final boolean h(com.kugou.common.musicfees.mediastore.entity.e goods) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(goods, this, 72563473546766L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            return (goods == null || f0.k0(goods) || !f0.I(goods)) ? false : true;
        }

        private final boolean i(com.kugou.common.musicfees.mediastore.entity.e goods) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(goods, this, 72567768514063L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            return goods != null && f0.Y(goods);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(KGMusic kGMusic) throws Throwable {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(kGMusic, null, 72580653416458L).isSupported) {
                com.kugou.framework.database.v.S0(kGMusic);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void l(KGMusic kGMusic) throws Throwable {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(kGMusic, null, 72584948383755L).isSupported) {
                com.kugou.framework.database.v.S0(kGMusic);
            }
        }

        @Override // android.os.AsyncTask
        @Nullable
        /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
        public com.kugou.common.musicfees.mediastore.entity.a doInBackground(@NotNull KGMusicWrapper... params) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(params, this, 72546293677578L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (com.kugou.common.musicfees.mediastore.entity.a) swordProxyResultProxy1Arg.result;
                }
            }
            kotlin.jvm.internal.k.g(params, "params");
            KGMusicWrapper kGMusicWrapper = params[0];
            this.wrapper = kGMusicWrapper;
            KGMusicWrapper kGMusicWrapper2 = null;
            if (kGMusicWrapper == null) {
                kotlin.jvm.internal.k.y("wrapper");
                kGMusicWrapper = null;
            }
            KGMusic kGMusicB = com.kugou.android.app.player.utils.b.b(kGMusicWrapper, true);
            this.kgMusic = kGMusicB;
            if (kGMusicB != null) {
                kotlin.jvm.internal.k.d(kGMusicB);
                if (kGMusicB.getIfCanDownload() == 0) {
                    KGMusic kGMusic = this.kgMusic;
                    kotlin.jvm.internal.k.d(kGMusic);
                    com.kugou.framework.mymusic.cloudtool.f0.k(kotlin.collections.p.h(kGMusic));
                }
            }
            KGMusicWrapper kGMusicWrapper3 = this.wrapper;
            if (kGMusicWrapper3 == null) {
                kotlin.jvm.internal.k.y("wrapper");
                kGMusicWrapper3 = null;
            }
            if (TextUtils.isEmpty(kGMusicWrapper3.getHashValue())) {
                return null;
            }
            KGMusicWrapper kGMusicWrapper4 = this.wrapper;
            if (kGMusicWrapper4 == null) {
                kotlin.jvm.internal.k.y("wrapper");
                kGMusicWrapper4 = null;
            }
            long mixId = kGMusicWrapper4.getMixId();
            KGMusicWrapper kGMusicWrapper5 = this.wrapper;
            if (kGMusicWrapper5 == null) {
                kotlin.jvm.internal.k.y("wrapper");
                kGMusicWrapper5 = null;
            }
            KGMusic kGMusicP = com.kugou.framework.database.v.P(mixId, kGMusicWrapper5.getHashValue());
            this.forFillHashMusic = kGMusicP;
            if (kGMusicP != null) {
                kotlin.jvm.internal.k.d(kGMusicP);
                this.isNeedCompleteHash320 = TextUtils.isEmpty(kGMusicP.getHash320());
                KGMusic kGMusic2 = this.forFillHashMusic;
                kotlin.jvm.internal.k.d(kGMusic2);
                this.isNeedCompleteSqHash = TextUtils.isEmpty(kGMusic2.getSqHash());
            }
            MusicCloudManager musicCloudManagerC6 = MusicCloudManager.c6();
            KGMusicWrapper kGMusicWrapper6 = this.wrapper;
            if (kGMusicWrapper6 == null) {
                kotlin.jvm.internal.k.y("wrapper");
                kGMusicWrapper6 = null;
            }
            if (musicCloudManagerC6.jr(kGMusicWrapper6, true)) {
                KGMusicWrapper kGMusicWrapper7 = this.wrapper;
                if (kGMusicWrapper7 == null) {
                    kotlin.jvm.internal.k.y("wrapper");
                    kGMusicWrapper7 = null;
                }
                if (kGMusicWrapper7.getMixId() <= 0) {
                    com.kugou.common.musicfees.mediastore.entity.a aVar = new com.kugou.common.musicfees.mediastore.entity.a();
                    aVar.l(2147483646);
                    return aVar;
                }
            }
            KGMusicWrapper kGMusicWrapper8 = this.wrapper;
            if (kGMusicWrapper8 == null) {
                kotlin.jvm.internal.k.y("wrapper");
                kGMusicWrapper8 = null;
            }
            List<com.kugou.common.musicfees.mediastore.entity.j> listS0 = f0.S0(kotlin.collections.p.e(kGMusicWrapper8));
            this.resourceSize = listS0.size();
            KGMusicWrapper kGMusicWrapper9 = this.wrapper;
            if (kGMusicWrapper9 == null) {
                kotlin.jvm.internal.k.y("wrapper");
                kGMusicWrapper9 = null;
            }
            this.popDialogSongQuality = kGMusicWrapper9.i1().l1();
            d0 d0Var = new d0();
            KGMusicWrapper kGMusicWrapper10 = this.wrapper;
            if (kGMusicWrapper10 == null) {
                kotlin.jvm.internal.k.y("wrapper");
            } else {
                kGMusicWrapper2 = kGMusicWrapper10;
            }
            com.kugou.common.musicfees.mediastore.entity.a aVarO = d0Var.o(listS0, com.kugou.common.musicfees.d.i(kGMusicWrapper2.J1()), "download", 1, 0);
            if (da0.m.g() && e(aVarO, 6)) {
                com.kugou.framework.musicfees.dolby.e.m();
            }
            return aVarO;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:152:0x0307  */
        /* JADX WARN: Code duplicated, block: B:154:0x0316  */
        /* JADX WARN: Code duplicated, block: B:188:0x03c8  */
        /* JADX WARN: Code duplicated, block: B:234:0x0493  */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(@Nullable com.kugou.common.musicfees.mediastore.entity.a result) {
            String str;
            String str2;
            String str3;
            String str4;
            w wVar;
            String str5;
            String str6;
            w wVar2;
            String str7;
            boolean z11;
            w wVar3;
            w wVar4;
            w wVar5;
            KGMusic kGMusic;
            KGMusic kGMusic2;
            KGMusic kGMusic3;
            MusicCloudFile musicCloudFileA7;
            if ((SwordSwitches.switches1 != null && SwordProxy.proxy1Arg(result, this, 72550588644875L).isSupported) || isCancelled() || this.dialogRef.get() == null) {
                return;
            }
            if (((com.kugou.common.dialog8.a) QualityAndEffectDialog.this).mContext instanceof Activity) {
                Context context = ((com.kugou.common.dialog8.a) QualityAndEffectDialog.this).mContext;
                kotlin.jvm.internal.k.e(context, "null cannot be cast to non-null type android.app.Activity");
                if (((Activity) context).isFinishing()) {
                    return;
                }
            }
            ArrayList arrayList = new ArrayList();
            if (result != null && result.d() == 2147483646) {
                r4.v(KGCommonApplication.getContext(), "云盘歌曲不能切换音质");
                return;
            }
            String str8 = "标准音质";
            String str9 = "流畅音质";
            String str10 = "云盘文件";
            String str11 = "wrapper";
            if (result == null || result.f() == 0) {
                str = "标准音质";
                str2 = "流畅音质";
                str3 = "云盘文件";
                str4 = "wrapper";
                wVar = null;
            } else {
                List<com.kugou.common.musicfees.mediastore.entity.e> listC = result.c();
                if (listC == null || listC.size() != this.resourceSize) {
                    return;
                }
                com.kugou.common.musicfees.mediastore.entity.e eVar = listC.get(0);
                if (h(eVar) || i(eVar)) {
                    r4.v(KGCommonApplication.getContext(), "该歌曲暂不支持音质切换");
                    return;
                }
                List<com.kugou.common.musicfees.mediastore.entity.e> listL = eVar.L();
                if (listL == null) {
                    return;
                }
                Iterator<com.kugou.common.musicfees.mediastore.entity.e> it = listL.iterator();
                w wVar6 = null;
                while (it.hasNext()) {
                    com.kugou.common.musicfees.mediastore.entity.e next = it.next();
                    if (next != null) {
                        MusicCloudManager musicCloudManagerC6 = MusicCloudManager.c6();
                        KGMusicWrapper kGMusicWrapper = this.wrapper;
                        if (kGMusicWrapper == null) {
                            kotlin.jvm.internal.k.y(str11);
                            z11 = true;
                            kGMusicWrapper = null;
                        } else {
                            z11 = true;
                        }
                        if (musicCloudManagerC6.jr(kGMusicWrapper, z11)) {
                            KGMusicWrapper kGMusicWrapper2 = this.wrapper;
                            if (kGMusicWrapper2 == null) {
                                kotlin.jvm.internal.k.y(str11);
                                kGMusicWrapper2 = null;
                            }
                            if (kGMusicWrapper2.Y1()) {
                                MusicCloudManager musicCloudManagerC7 = MusicCloudManager.c6();
                                KGMusicWrapper kGMusicWrapper3 = this.wrapper;
                                if (kGMusicWrapper3 == null) {
                                    kotlin.jvm.internal.k.y(str11);
                                    kGMusicWrapper3 = null;
                                }
                                long mixId = kGMusicWrapper3.getMixId();
                                wVar3 = wVar6;
                                KGMusicWrapper kGMusicWrapper4 = this.wrapper;
                                if (kGMusicWrapper4 == null) {
                                    kotlin.jvm.internal.k.y(str11);
                                    kGMusicWrapper4 = null;
                                }
                                musicCloudFileA7 = musicCloudManagerC7.f8(mixId, kGMusicWrapper4.i1().X());
                            } else {
                                wVar3 = wVar6;
                                KGMusicWrapper kGMusicWrapper5 = this.wrapper;
                                if (kGMusicWrapper5 == null) {
                                    kotlin.jvm.internal.k.y(str11);
                                    kGMusicWrapper5 = null;
                                }
                                if (kGMusicWrapper5.Z1()) {
                                    MusicCloudManager musicCloudManagerC8 = MusicCloudManager.c6();
                                    KGMusicWrapper kGMusicWrapper6 = this.wrapper;
                                    if (kGMusicWrapper6 == null) {
                                        kotlin.jvm.internal.k.y(str11);
                                        kGMusicWrapper6 = null;
                                    }
                                    long mixId2 = kGMusicWrapper6.getMixId();
                                    KGMusicWrapper kGMusicWrapper7 = this.wrapper;
                                    if (kGMusicWrapper7 == null) {
                                        kotlin.jvm.internal.k.y(str11);
                                        kGMusicWrapper7 = null;
                                    }
                                    musicCloudFileA7 = musicCloudManagerC8.A7(mixId2, kGMusicWrapper7.n1().getSid());
                                } else {
                                    musicCloudFileA7 = null;
                                }
                            }
                            if (musicCloudFileA7 != null) {
                                w wVar7 = new w(musicCloudFileA7.getFileHash(), str10, SystemUtils.I2(musicCloudFileA7.getFileSize()), musicCloudFileA7.getQualityType());
                                if (!arrayList.contains(wVar7)) {
                                    arrayList.add(wVar7);
                                }
                            }
                        } else {
                            str11 = str11;
                            wVar3 = wVar6;
                        }
                        int iW = next.w();
                        if (iW == 1 && !t2.D(KGCommonApplication.getContext()) && com.kugou.common.config.n.H().l(KGConfigKeys.f36303t) == 1) {
                            w wVar8 = new w(next.q(), str9, g(next), SongQuality.QUALITY_LOW.getType());
                            wVar8.j(next);
                            if (!arrayList.contains(wVar8)) {
                                arrayList.add(wVar8);
                            }
                        }
                        if (iW == 2) {
                            w wVar9 = new w(next.q(), str8, g(next), SongQuality.QUALITY_STANDARD.getType());
                            c(wVar9, next, 2);
                            wVar9.j(next);
                            if (!arrayList.contains(wVar9)) {
                                arrayList.add(wVar9);
                            }
                            wVar4 = wVar9;
                        } else {
                            wVar4 = wVar3;
                        }
                        if (iW == 4) {
                            wVar5 = wVar4;
                            w wVar10 = new w(next.q(), "高品音质", g(next), SongQuality.QUALITY_HIGHEST.getType());
                            c(wVar10, next, 4);
                            wVar10.j(next);
                            if (this.isNeedCompleteHash320 && (kGMusic3 = this.forFillHashMusic) != null) {
                                kotlin.jvm.internal.k.d(kGMusic3);
                                kGMusic3.setHash320(next.q());
                                com.kugou.common.musicfees.mediastore.entity.f fVarU = next.u();
                                if (fVarU != null) {
                                    int iD = fVarU.d();
                                    KGMusic kGMusic4 = this.forFillHashMusic;
                                    kotlin.jvm.internal.k.d(kGMusic4);
                                    kGMusic4.setSize320(iD);
                                }
                                final KGMusic kGMusic5 = this.forFillHashMusic;
                                kotlin.jvm.internal.k.d(kGMusic5);
                                d2.o(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.t
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        QualityAndEffectDialog.a.k(kGMusic5);
                                    }
                                });
                            }
                            if (!arrayList.contains(wVar10)) {
                                arrayList.add(wVar10);
                            }
                        } else {
                            wVar5 = wVar4;
                        }
                        if (iW == 5) {
                            com.kugou.common.musicfees.mediastore.entity.f fVarU2 = next.u();
                            boolean zG = kotlin.text.o.G(fVarU2 != null ? fVarU2.c() : null, "flac", true);
                            w wVar11 = new w(next.q(), "无损音质", g(next), SongQuality.QUALITY_SUPER.getType());
                            wVar11.j(next);
                            if ((this.isNeedCompleteSqHash || zG) && (kGMusic2 = this.forFillHashMusic) != null) {
                                kotlin.jvm.internal.k.d(kGMusic2);
                                kGMusic2.setSqHash(next.q());
                                com.kugou.common.musicfees.mediastore.entity.f fVarU3 = next.u();
                                if (fVarU3 != null) {
                                    int iD2 = fVarU3.d();
                                    KGMusic kGMusic6 = this.forFillHashMusic;
                                    kotlin.jvm.internal.k.d(kGMusic6);
                                    kGMusic6.setSqSize(iD2);
                                }
                                final KGMusic kGMusic7 = this.forFillHashMusic;
                                kotlin.jvm.internal.k.d(kGMusic7);
                                d2.o(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.u
                                    @Override // java.lang.Runnable
                                    public final void run() throws Throwable {
                                        QualityAndEffectDialog.a.l(kGMusic7);
                                    }
                                });
                            } else {
                                str8 = str8;
                                str9 = str9;
                            }
                            if (!arrayList.contains(wVar11) || zG) {
                                arrayList.remove(wVar11);
                                arrayList.add(wVar11);
                            }
                        } else {
                            str8 = str8;
                            str9 = str9;
                        }
                        if (iW == 6 && da0.m.g()) {
                            w wVar12 = new w(next.q(), "Hi-Res音质", g(next), SongQuality.QUALITY_HIFI_HIGH.getType());
                            wVar12.j(next);
                            if (e(result, 6)) {
                                wVar12.i(n90.f.r());
                            }
                            KGMusic kGMusic8 = this.kgMusic;
                            if (kGMusic8 != null) {
                                kotlin.jvm.internal.k.d(kGMusic8);
                                if (TextUtils.isEmpty(kGMusic8.getHashHigh())) {
                                    KGMusic kGMusic9 = this.kgMusic;
                                    kotlin.jvm.internal.k.d(kGMusic9);
                                    kGMusic9.setHashHigh(next.q());
                                }
                                if (arrayList.contains(wVar12)) {
                                    kGMusic = this.kgMusic;
                                    kotlin.jvm.internal.k.d(kGMusic);
                                    if (z.c(kGMusic.getQualityMap())) {
                                        arrayList.add(wVar12);
                                    }
                                } else {
                                    KGMusic kGMusic10 = this.kgMusic;
                                    kotlin.jvm.internal.k.d(kGMusic10);
                                    if (TextUtils.isEmpty(kGMusic10.getHashHigh())) {
                                        kGMusic = this.kgMusic;
                                        kotlin.jvm.internal.k.d(kGMusic);
                                        if (z.c(kGMusic.getQualityMap())) {
                                            arrayList.add(wVar12);
                                        }
                                    } else {
                                        arrayList.add(wVar12);
                                    }
                                }
                            } else {
                                KGSong kGSongW0 = PlaybackServiceUtil.w0();
                                if (kGSongW0 != null && TextUtils.isEmpty(kGSongW0.getHashHigh())) {
                                    kGSongW0.setHashHigh(next.q());
                                }
                                if (!arrayList.contains(wVar12) && kGSongW0 != null && (!TextUtils.isEmpty(kGSongW0.getHashHigh()) || z.c(kGSongW0.getQualityMap()))) {
                                    arrayList.add(wVar12);
                                }
                            }
                        }
                        if (iW == 101 && da0.m.i() && !k90.a.t(next.D())) {
                            w wVar13 = new w(next.q(), "蝰蛇母带音质", g(next), SongQuality.QUALITY_VIPER_MASTERTAPE.getType());
                            wVar13.j(next);
                            if (e(result, 101)) {
                                wVar13.i(n90.f.t());
                            }
                            KGMusic kGMusic11 = this.kgMusic;
                            if (kGMusic11 != null) {
                                kotlin.jvm.internal.k.d(kGMusic11);
                                if (TextUtils.isEmpty(kGMusic11.getHashViperMastertape())) {
                                    KGMusic kGMusic12 = this.kgMusic;
                                    kotlin.jvm.internal.k.d(kGMusic12);
                                    kGMusic12.setHashViperMastertape(next.q());
                                }
                                if (!arrayList.contains(wVar13)) {
                                    KGMusic kGMusic13 = this.kgMusic;
                                    kotlin.jvm.internal.k.d(kGMusic13);
                                    if (TextUtils.isEmpty(kGMusic13.getHashViperMastertape())) {
                                        KGMusic kGMusic14 = this.kgMusic;
                                        kotlin.jvm.internal.k.d(kGMusic14);
                                        if (z.f(kGMusic14.getQualityMap())) {
                                            arrayList.add(wVar13);
                                        }
                                    } else {
                                        arrayList.add(wVar13);
                                    }
                                }
                            } else {
                                KGSong kGSongW1 = PlaybackServiceUtil.w0();
                                if (kGSongW1 != null && TextUtils.isEmpty(kGSongW1.getHashViperMastertape())) {
                                    kGSongW1.setHashViperMastertape(next.q());
                                }
                                if (!arrayList.contains(wVar13) && kGSongW1 != null && (!TextUtils.isEmpty(kGSongW1.getHashViperMastertape()) || z.f(kGSongW1.getQualityMap()))) {
                                    arrayList.add(wVar13);
                                }
                            }
                        }
                        str8 = str8;
                        it = it;
                        str11 = str11;
                        str10 = str10;
                        wVar6 = wVar5;
                        str9 = str9;
                    }
                }
                str2 = str9;
                str3 = str10;
                str4 = str11;
                w wVar14 = wVar6;
                str = str8;
                wVar = wVar14;
            }
            KGMusicWrapper kGMusicWrapper8 = this.wrapper;
            if (kGMusicWrapper8 == null) {
                kotlin.jvm.internal.k.y(str4);
                kGMusicWrapper8 = null;
            }
            if (!TextUtils.isEmpty(kGMusicWrapper8.getHashValue())) {
                KGMusicWrapper kGMusicWrapper9 = this.wrapper;
                if (kGMusicWrapper9 == null) {
                    kotlin.jvm.internal.k.y(str4);
                    kGMusicWrapper9 = null;
                }
                String hashValue = kGMusicWrapper9.getHashValue();
                KGMusicWrapper kGMusicWrapper10 = this.wrapper;
                if (kGMusicWrapper10 == null) {
                    kotlin.jvm.internal.k.y(str4);
                    kGMusicWrapper10 = null;
                }
                List<KGFile> listF0 = com.kugou.common.filemanager.service.util.b.f0(hashValue, kGMusicWrapper10.getMixId());
                if (listF0 != null) {
                    for (KGFile kGFile : listF0) {
                        if (kGFile != null && ScanUtil.K(kGFile)) {
                            SongQuality songQualityIntToSongQuality = SongQuality.intToSongQuality(kGFile.l1());
                            switch (songQualityIntToSongQuality == null ? -1 : C0641a.$EnumSwitchMapping$0[songQualityIntToSongQuality.ordinal()]) {
                                case 1:
                                    str6 = str;
                                    str7 = str2;
                                    wVar2 = new w(kGFile.V0(), str7, kGFile.V(), songQualityIntToSongQuality.getType());
                                    break;
                                case 2:
                                    str6 = str;
                                    wVar2 = new w(kGFile.V0(), str6, kGFile.V(), songQualityIntToSongQuality.getType());
                                    str7 = str2;
                                    break;
                                case 3:
                                    wVar2 = new w(kGFile.V0(), "高品音质", kGFile.V(), songQualityIntToSongQuality.getType());
                                    str6 = str;
                                    str7 = str2;
                                    break;
                                case 4:
                                    wVar2 = new w(kGFile.V0(), "无损音质", kGFile.V(), songQualityIntToSongQuality.getType());
                                    str6 = str;
                                    str7 = str2;
                                    break;
                                case 5:
                                    if (da0.m.g()) {
                                        wVar2 = new w(kGFile.V0(), "Hi-Res音质", kGFile.V(), songQualityIntToSongQuality.getType());
                                        str6 = str;
                                        str7 = str2;
                                    } else {
                                        str6 = str;
                                        str7 = str2;
                                        wVar2 = null;
                                    }
                                    break;
                                case 6:
                                    if (da0.m.i()) {
                                        wVar2 = new w(kGFile.V0(), "蝰蛇母带音质", kGFile.V(), songQualityIntToSongQuality.getType());
                                        str6 = str;
                                        str7 = str2;
                                    } else {
                                        str6 = str;
                                        str7 = str2;
                                        wVar2 = null;
                                    }
                                    break;
                                default:
                                    str6 = str;
                                    str7 = str2;
                                    wVar2 = null;
                                    break;
                            }
                            if (wVar2 != null && !arrayList.contains(wVar2)) {
                                arrayList.add(wVar2);
                            }
                            str2 = str7;
                            str = str6;
                        }
                    }
                }
            }
            String str12 = str2;
            Collections.sort(arrayList);
            if (!t2.D(KGCommonApplication.getContext()) && com.kugou.common.config.n.H().l(KGConfigKeys.f36303t) == 1) {
                Iterator it2 = arrayList.iterator();
                kotlin.jvm.internal.k.f(it2, "iterator(...)");
                String hash = "";
                while (true) {
                    if (it2.hasNext()) {
                        Object next2 = it2.next();
                        kotlin.jvm.internal.k.f(next2, "next(...)");
                        w wVar15 = (w) next2;
                        if (wVar15.f55756e != SongQuality.QUALITY_LOW.getType()) {
                            if (wVar15.f55756e == SongQuality.QUALITY_STANDARD.getType()) {
                                hash = wVar15.f55753b;
                                kotlin.jvm.internal.k.f(hash, "hash");
                            }
                        }
                    } else if (!TextUtils.isEmpty(hash)) {
                        w wVar16 = new w(hash, str12, "约1M", SongQuality.QUALITY_LOW.getType());
                        if (!arrayList.contains(wVar16)) {
                            arrayList.add(wVar16);
                        }
                    }
                }
            }
            if (arrayList.isEmpty()) {
                r4.v(KGCommonApplication.getContext(), "没有找到可切换的音质");
                return;
            }
            int size = arrayList.size();
            int i11 = 0;
            while (true) {
                if (i11 < size) {
                    Object obj = arrayList.get(i11);
                    kotlin.jvm.internal.k.f(obj, "get(...)");
                    w wVar17 = (w) obj;
                    com.kugou.framework.musicfees.dolby.entity.a aVarD = wVar17.d();
                    if (aVarD != null && aVarD.u() && wVar17.f55756e == this.popDialogSongQuality) {
                    }
                    i11++;
                } else {
                    i11 = -1;
                }
            }
            if (i11 < 0) {
                int size2 = arrayList.size();
                int i12 = 0;
                while (i12 < size2) {
                    Object obj2 = arrayList.get(i12);
                    kotlin.jvm.internal.k.f(obj2, "get(...)");
                    w wVar18 = (w) obj2;
                    int i13 = wVar18.f55756e;
                    int i14 = this.popDialogSongQuality;
                    if (i13 == i14 || (i14 == SongQuality.QUALITY_VIPER_MASTERTAPE.getType() && wVar18.f55756e == SongQuality.QUALITY_SUPER.getType())) {
                        if (PlaybackServiceUtil.j3()) {
                            Iterator it3 = arrayList.iterator();
                            int i15 = 0;
                            while (true) {
                                if (it3.hasNext()) {
                                    String label = ((w) it3.next()).f55754c;
                                    kotlin.jvm.internal.k.f(label, "label");
                                    str5 = str3;
                                    if (!kotlin.text.o.contains$default((CharSequence) label, (CharSequence) str5, false, 2, (Object) null)) {
                                        i15++;
                                        str3 = str5;
                                    }
                                } else {
                                    str5 = str3;
                                    i15 = -1;
                                }
                            }
                            if (i15 >= 0) {
                                i11 = i15;
                            }
                        } else {
                            str5 = str3;
                            String label2 = wVar18.f55754c;
                            kotlin.jvm.internal.k.f(label2, "label");
                            if (!kotlin.text.o.contains$default((CharSequence) label2, (CharSequence) str5, false, 2, (Object) null)) {
                                i11 = i12;
                            }
                        }
                        i12++;
                        str3 = str5;
                    } else {
                        str5 = str3;
                    }
                    i12++;
                    str3 = str5;
                }
            }
            QualityAndEffectDialog qualityAndEffectDialog = QualityAndEffectDialog.this;
            w[] wVarArr = (w[]) arrayList.toArray(new w[0]);
            qualityAndEffectDialog.k1((w[]) Arrays.copyOf(wVarArr, wVarArr.length));
            QualityAndEffectDialog.this.W1(wVar);
            QualityAndEffectDialog.this.c2(i11);
        }
    }

    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"com/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$b", "Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$Callback;", "Landroid/view/View;", "v", "", "position", "Lkotlin/i;", "a", "(Landroid/view/View;I)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements OfficialEffectGridAdapter.Callback {
        final /* synthetic */ Ref$ObjectRef<OfficialEffectGridAdapter> $adapter;
        final /* synthetic */ QualityAndEffectDialog this$0;

        b(Ref$ObjectRef<OfficialEffectGridAdapter> ref$ObjectRef, QualityAndEffectDialog qualityAndEffectDialog) {
            this.$adapter = ref$ObjectRef;
            this.this$0 = qualityAndEffectDialog;
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.OfficialEffectGridAdapter.Callback
        public void a(View v11, int position) {
            ViperOfficialEffect viperOfficialEffectX;
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(v11, Integer.valueOf(position), this, 72541998710281L).isSupported) {
                kotlin.jvm.internal.k.g(v11, "v");
                OfficialEffectGridAdapter officialEffectGridAdapter = this.$adapter.element;
                if (officialEffectGridAdapter == null || (viperOfficialEffectX = officialEffectGridAdapter.x(position)) == null) {
                    return;
                }
                this.this$0.liyinClaimEndTime = 0L;
                QualityAndEffectDialog.useEffect$default(this.this$0, viperOfficialEffectX, false, 2, null);
            }
        }
    }

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$c", "Lcom/kugou/android/app/player/domain/qualitysel/item/IQualityItemClickInterface;", "Landroid/view/View;", "view", "Lcom/kugou/android/app/player/domain/qualitysel/w;", "entity", "Lkotlin/i;", "b", "(Landroid/view/View;Lcom/kugou/android/app/player/domain/qualitysel/w;)V", "", "d", "()Z", com.byazt.qam.c.f18382pr, "(Lcom/kugou/android/app/player/domain/qualitysel/w;)V", "a", "(Lcom/kugou/android/app/player/domain/qualitysel/w;Landroid/view/View;)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQualityAndEffectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$qualityItemClickInterface$1\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,2062:1\n1682#2,6:2063\n*S KotlinDebug\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$qualityItemClickInterface$1\n*L\n494#1:2063,6\n*E\n"})
    public static final class c implements IQualityItemClickInterface {
        c() {
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public void a(w entity, View view) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(entity, view, this, 72602128252943L).isSupported) {
                kotlin.jvm.internal.k.g(entity, "entity");
                kotlin.jvm.internal.k.g(view, "view");
            }
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public void b(View view, w entity) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(view, entity, this, 72589243351052L).isSupported) {
                kotlin.jvm.internal.k.g(view, "view");
                kotlin.jvm.internal.k.g(entity, "entity");
                w[] wVarArr = QualityAndEffectDialog.this.items;
                int length = wVarArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (wVarArr[i11] == entity) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    view.setTag(Integer.valueOf(i11));
                    view.setTag(nl.i.content_item_tag, entity);
                }
                QualityAndEffectDialog.this.onClick(view);
            }
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public void c(w entity) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(entity, this, 72597833285646L).isSupported) {
                kotlin.jvm.internal.k.g(entity, "entity");
                QualityAndEffectDialog.this.dismiss();
            }
        }

        @Override // com.kugou.android.app.player.domain.qualitysel.item.IQualityItemClickInterface
        public boolean d() {
            if (SwordSwitches.switches1 == null) {
                return true;
            }
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72593538318349L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
            return true;
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"com/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$d", "Lcom/kugou/framework/musicfees/dolby/IFeeQualityUseInterface;", "Lkotlin/i;", "showProgressDialog", "()V", "", KKModuleConstants.HealthKitModule.KEY_SUCCESS, "a", "(Z)V", "dismissProgressDialog", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements IFeeQualityUseInterface {
        final /* synthetic */ w $qualityItemEntity;

        d(w wVar) {
            this.$qualityItemEntity = wVar;
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void a(boolean success) {
            if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(success), this, 72168336549898L).isSupported) && success) {
                QualityAndEffectDialog.this.l1(this.$qualityItemEntity, true, true);
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void dismissProgressDialog() {
            com.kugou.framework.musicfees.ui.b bVar;
            if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72172631517195L).isSupported) && (bVar = QualityAndEffectDialog.this.dismissLoadingDialog) != null) {
                bVar.a();
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void showProgressDialog() {
            com.kugou.framework.musicfees.ui.b bVar;
            if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72164041582601L).isSupported) && (bVar = QualityAndEffectDialog.this.dismissLoadingDialog) != null) {
                bVar.c(((com.kugou.common.dialog8.a) QualityAndEffectDialog.this).mContext);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"com/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$e", "Lcom/kugou/framework/musicfees/dolby/IFeeQualityUseInterface;", "Lkotlin/i;", "showProgressDialog", "()V", "dismissProgressDialog", "", KKModuleConstants.HealthKitModule.KEY_SUCCESS, "a", "(Z)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nQualityAndEffectDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$useEffect$started$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,2062:1\n295#2,2:2063\n*S KotlinDebug\n*F\n+ 1 QualityAndEffectDialog.kt\ncom/kugou/android/app/player/domain/qualitysel/QualityAndEffectDialog$useEffect$started$1\n*L\n1373#1:2063,2\n*E\n"})
    public static final class e implements IFeeQualityUseInterface {
        final /* synthetic */ long $claimUserId;
        final /* synthetic */ ViperOfficialEffect $voe;
        final /* synthetic */ QualityAndEffectDialog this$0;

        e(long j11, QualityAndEffectDialog qualityAndEffectDialog, ViperOfficialEffect viperOfficialEffect) {
            this.$claimUserId = j11;
            this.this$0 = qualityAndEffectDialog;
            this.$voe = viperOfficialEffect;
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void a(boolean success) {
            if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(success), this, 72692322567692L).isSupported) && success && hx.a.b2() && this.$claimUserId == hx.a.V0()) {
                ViperCurrEntity viperCurrEntityL1 = hx.a.l1();
                ViperOfficialEffect viperOfficialEffect = null;
                Object obj = null;
                ViperCurrAttribute viperCurrAttributeB = viperCurrEntityL1 != null ? viperCurrEntityL1.b() : null;
                if (viperCurrAttributeB != null && viperCurrAttributeB.h0() != -16) {
                    List list = this.this$0.officialEffectList;
                    if (list != null) {
                        for (Object obj2 : list) {
                            if (((ViperOfficialEffect) obj2).f37518p == viperCurrAttributeB.h0()) {
                                obj = obj2;
                                break;
                            }
                        }
                        viperOfficialEffect = (ViperOfficialEffect) obj;
                    }
                    com.kugou.framework.musicfees.dolby.e.i(viperOfficialEffect);
                }
                com.kugou.android.app.player.liyintrial.d.INSTANCE.n(200108);
                ViperOfficialEffect viperOfficialEffect2 = this.$voe;
                if (viperOfficialEffect2.f37515m != 3) {
                    this.this$0.l2(viperOfficialEffect2, true);
                }
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void dismissProgressDialog() {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72688027600395L).isSupported) {
                com.kugou.android.app.player.liyintrial.d.INSTANCE.p(false);
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void showProgressDialog() {
            if (SwordSwitches.switches1 != null) {
                boolean z11 = SwordProxy.proxy0Arg(this, 72683732633098L).isSupported;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QualityAndEffectDialog(@NotNull Context context) {
        super(context);
        kotlin.jvm.internal.k.g(context, "context");
        this.items = new w[0];
        this.type = 1;
        this.liyinTrialUiAction = new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.q
            @Override // java.lang.Runnable
            public final void run() {
                QualityAndEffectDialog.A1(this.f55739b);
            }
        };
        this.qualityItemClickInterface = new c();
        this.newViperIds = LazyKt.lazy(new Function0() { // from class: com.kugou.android.app.player.domain.qualitysel.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return QualityAndEffectDialog.H1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void A1(QualityAndEffectDialog qualityAndEffectDialog) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(qualityAndEffectDialog, null, 72460394330126L).isSupported) {
            qualityAndEffectDialog.Q1();
        }
    }

    private final void E1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72408854722058L).isSupported) {
            new Thread(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.d
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.F1(this.f55706b);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(final QualityAndEffectDialog qualityAndEffectDialog) {
        RecyclerView recyclerView;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(qualityAndEffectDialog, null, 72520523873292L).isSupported) {
            try {
                final com.kugou.android.app.eq.protocol.m.c.a aVarB = com.kugou.android.app.eq.protocol.m.b();
                if (aVarB == null || aVarB.f38780a == null || (recyclerView = qualityAndEffectDialog.effectRecyclerView) == null) {
                    return;
                }
                recyclerView.post(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        QualityAndEffectDialog.G1(this.f55707b, aVarB);
                    }
                });
            } catch (Exception e11) {
                a2.l0(e11);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void G1(QualityAndEffectDialog qualityAndEffectDialog, com.kugou.android.app.eq.protocol.m.c.a aVar) {
        List<ViperOfficialEffect> list;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(qualityAndEffectDialog, aVar, null, 72516228905995L).isSupported) && qualityAndEffectDialog.isShowing() && (list = qualityAndEffectDialog.officialEffectList) != null) {
            for (ViperOfficialEffect viperOfficialEffect : aVar.f38780a) {
                for (ViperOfficialEffect viperOfficialEffect2 : list) {
                    if (kotlin.jvm.internal.k.b(viperOfficialEffect.f0(), viperOfficialEffect2.f0())) {
                        viperOfficialEffect2.f37505c = viperOfficialEffect.f37505c;
                        viperOfficialEffect2.f37508f = viperOfficialEffect.f37508f;
                        viperOfficialEffect2.f37510h = viperOfficialEffect.f37510h;
                        viperOfficialEffect2.f37511i = viperOfficialEffect.f37511i;
                        viperOfficialEffect2.f37513k = viperOfficialEffect.f37513k;
                        viperOfficialEffect2.f37514l = viperOfficialEffect.f37514l;
                        break;
                    }
                }
            }
            OfficialEffectGridAdapter officialEffectGridAdapter = qualityAndEffectDialog.effectAdapter;
            if (officialEffectGridAdapter != null) {
                officialEffectGridAdapter.E(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List H1() {
        Long lX;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 72524818840589L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (List) swordProxyResultProxy0Arg.result;
            }
        }
        ArrayList arrayList = new ArrayList();
        String strC2 = YoungSettingPrefs.C0().C2();
        if (!TextUtils.isEmpty(strC2)) {
            kotlin.jvm.internal.k.d(strC2);
            for (String str : kotlin.text.o.split$default((CharSequence) strC2, new String[]{","}, false, 0, 6, (Object) null)) {
                if (!kotlin.text.o.n0(str) && (lX = kotlin.text.o.x(str)) != null) {
                    arrayList.add(Long.valueOf(lX.longValue()));
                }
            }
        }
        return arrayList;
    }

    private final void I1(float dx2) {
        View view;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Float.valueOf(dx2), this, 72211286223372L).isSupported) {
            View view2 = this.mBodyRoot;
            View view3 = null;
            if (view2 == null) {
                kotlin.jvm.internal.k.y("mBodyRoot");
                view2 = null;
            }
            int width = view2.getWidth();
            if (this.mCurrentTab == 0) {
                view = this.qualityContentView;
                if (view == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    view = null;
                }
            } else {
                view = this.effect_layout;
                if (view == null) {
                    return;
                }
            }
            if (this.mCurrentTab == 0) {
                view3 = this.effect_layout;
                if (view3 == null) {
                    return;
                }
            } else {
                LinearLayout linearLayout = this.qualityContentView;
                if (linearLayout == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                } else {
                    view3 = linearLayout;
                }
            }
            view.setTranslationX(dx2);
            float f11 = width;
            if (this.mCurrentTab != 0) {
                f11 = -f11;
            }
            view3.setTranslationX(f11 + dx2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J1(QualityAndEffectDialog qualityAndEffectDialog) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(qualityAndEffectDialog, null, 72529113807886L).isSupported) {
            qualityAndEffectDialog.U1();
            qualityAndEffectDialog.updateSkin();
        }
    }

    private final void K0() {
        View view;
        final View view2;
        float width;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72198401321481L).isSupported) {
            View view3 = null;
            if (this.mCurrentTab == 0) {
                view = this.qualityContentView;
                if (view == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    view = null;
                }
            } else {
                view = this.effect_layout;
                if (view == null) {
                    return;
                }
            }
            if (this.mCurrentTab == 0) {
                view2 = this.effect_layout;
                if (view2 == null) {
                    return;
                }
            } else {
                LinearLayout linearLayout = this.qualityContentView;
                if (linearLayout == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    view2 = null;
                } else {
                    view2 = linearLayout;
                }
            }
            view.animate().translationX(0.0f).setDuration(250L).setInterpolator(new DecelerateInterpolator()).start();
            if (this.mCurrentTab == 0) {
                View view4 = this.mBodyRoot;
                if (view4 == null) {
                    kotlin.jvm.internal.k.y("mBodyRoot");
                } else {
                    view3 = view4;
                }
                width = view3.getWidth();
            } else {
                View view5 = this.mBodyRoot;
                if (view5 == null) {
                    kotlin.jvm.internal.k.y("mBodyRoot");
                } else {
                    view3 = view5;
                }
                width = -view3.getWidth();
            }
            view2.animate().translationX(width).setDuration(250L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.s
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.L0(view2);
                }
            }).start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K1(QualityAndEffectDialog qualityAndEffectDialog) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(qualityAndEffectDialog, null, 72533408775183L).isSupported) {
            qualityAndEffectDialog.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void L0(View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(view, null, 72481869167115L).isSupported) {
            view.setVisibility(8);
        }
    }

    private final void L1(float totalDx) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Float.valueOf(totalDx), this, 72215581190669L).isSupported) {
            View view = this.mBodyRoot;
            if (view == null) {
                kotlin.jvm.internal.k.y("mBodyRoot");
                view = null;
            }
            float width = view.getWidth() * 0.3f;
            int i11 = this.mCurrentTab;
            if (i11 != 0 ? totalDx <= width : totalDx >= (-width)) {
                K0();
            } else {
                N0(1 - i11);
            }
        }
    }

    private final void M1() {
        View view;
        float width;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72206991256075L).isSupported) {
            this.liyinTabSelectionChanged = true;
            if (1 - this.mCurrentTab == 1 && !this.effectDataLoaded) {
                t1();
            }
            View view2 = null;
            if (this.mCurrentTab == 0) {
                view = this.effect_layout;
                if (view == null) {
                    return;
                }
            } else {
                view = this.qualityContentView;
                if (view == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    view = null;
                }
            }
            view.setVisibility(0);
            if (this.mCurrentTab == 0) {
                View view3 = this.mBodyRoot;
                if (view3 == null) {
                    kotlin.jvm.internal.k.y("mBodyRoot");
                } else {
                    view2 = view3;
                }
                width = view2.getWidth();
            } else {
                View view4 = this.mBodyRoot;
                if (view4 == null) {
                    kotlin.jvm.internal.k.y("mBodyRoot");
                } else {
                    view2 = view4;
                }
                width = -view2.getWidth();
            }
            view.setTranslationX(width);
        }
    }

    private final void N0(final int targetTab) {
        final View view;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(targetTab), this, 72194106354184L).isSupported) {
            if (targetTab != 1) {
                d2();
            }
            View view2 = this.mBodyRoot;
            View view3 = null;
            if (view2 == null) {
                kotlin.jvm.internal.k.y("mBodyRoot");
                view2 = null;
            }
            int width = view2.getWidth();
            if (this.mCurrentTab == 0) {
                view = this.qualityContentView;
                if (view == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    view = null;
                }
            } else {
                view = this.effect_layout;
                if (view == null) {
                    return;
                }
            }
            if (this.mCurrentTab == 0) {
                view3 = this.effect_layout;
                if (view3 == null) {
                    return;
                }
            } else {
                LinearLayout linearLayout = this.qualityContentView;
                if (linearLayout == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                } else {
                    view3 = linearLayout;
                }
            }
            float f11 = width;
            if (this.mCurrentTab == 0) {
                f11 = -f11;
            }
            view.animate().translationX(f11).setDuration(250L).setInterpolator(new DecelerateInterpolator()).start();
            view3.animate().translationX(0.0f).setDuration(250L).setInterpolator(new DecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.c
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.O0(view, this, targetTab);
                }
            }).start();
        }
    }

    private final List<w> N1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72249940929549L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (List) swordProxyResultProxy0Arg.result;
            }
        }
        w[] wVarArr = this.items;
        ArrayList arrayList = new ArrayList();
        for (w wVar : wVarArr) {
            if (y1(wVar)) {
                arrayList.add(wVar);
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void O0(View view, QualityAndEffectDialog qualityAndEffectDialog, int i11) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(view, qualityAndEffectDialog, Integer.valueOf(i11), null, 72477574199818L).isSupported) {
            view.setVisibility(8);
            qualityAndEffectDialog.mCurrentTab = i11;
            qualityAndEffectDialog.j2(i11);
        }
    }

    private final w O1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72241350994955L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (w) swordProxyResultProxy0Arg.result;
            }
        }
        for (w wVar : this.items) {
            if (z1(wVar)) {
                return wVar;
            }
        }
        return null;
    }

    private final void P1() {
        LinearLayout linearLayout;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72292890603023L).isSupported) && (linearLayout = this.qualityContentView) != null) {
            if (linearLayout == null) {
                kotlin.jvm.internal.k.y("qualityContentView");
                linearLayout = null;
            }
            linearLayout.removeAllViews();
            this.hireTv = null;
            this.qualityTipsTv = null;
            this.hasQLimit = false;
            this.type = 1;
            u1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:78:0x010d  */
    private final void Q1() {
        RecyclerView recyclerView;
        Window window;
        View decorView;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72327250341903L).isSupported) && (recyclerView = this.effectRecyclerView) != null) {
            recyclerView.removeCallbacks(this.liyinTrialUiAction);
            if (isShowing()) {
                if (this.mCurrentTab == 1 && (window = getWindow()) != null && (decorView = window.getDecorView()) != null && decorView.hasWindowFocus()) {
                    LiyinTrialItemState liyinTrialItemStateF1 = f1();
                    syncEffectSelection$default(this, false, 1, null);
                    if (liyinTrialItemStateF1.f()) {
                        this.liyinClaimEndTime = 0L;
                        OfficialEffectGridAdapter officialEffectGridAdapter = this.effectAdapter;
                        if (officialEffectGridAdapter != null) {
                            officialEffectGridAdapter.F(liyinTrialItemStateF1);
                        }
                    } else {
                        List<ViperOfficialEffect> list = this.officialEffectList;
                        int i11 = -1;
                        if (list != null) {
                            Iterator<ViperOfficialEffect> it = list.iterator();
                            int i12 = 0;
                            while (it.hasNext()) {
                                if (it.next().f37518p == -16) {
                                    i11 = i12;
                                    break;
                                }
                                i12++;
                            }
                        }
                        List<ViperOfficialEffect> list2 = this.officialEffectList;
                        ViperOfficialEffect viperOfficialEffect = list2 != null ? (ViperOfficialEffect) kotlin.collections.p.j0(list2, i11) : null;
                        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i11);
                        View view = viewHolderFindViewHolderForAdapterPosition != null ? viewHolderFindViewHolderForAdapterPosition.itemView : null;
                        boolean z11 = view != null && view.isShown() && view.getGlobalVisibleRect(new Rect()) && ((viperOfficialEffect != null && viperOfficialEffect.f37515m == 2) || (viperOfficialEffect != null && viperOfficialEffect.f37515m == 3)) && !com.kugou.android.app.player.liyintrial.d.INSTANCE.g() && !PlayerLiyinTrialGuideView.INSTANCE.isShowing() && com.kugou.android.app.eq.i.a() && !com.kugou.android.app.eq.utils.a.d() && n90.f.f();
                        if (!z11 || this.liyinClaimUserId != hx.a.V0()) {
                            this.liyinClaimEndTime = 0L;
                        }
                        if (z11 && this.liyinClaimEndTime == 0) {
                            com.kugou.android.app.player.liyintrial.d dVar = com.kugou.android.app.player.liyintrial.d.INSTANCE;
                            if (dVar.b()) {
                                this.liyinClaimUserId = hx.a.V0();
                                this.liyinClaimEndTime = SystemUtils.Q() + (((long) dVar.j()) * 1000);
                                dVar.o();
                            }
                        }
                        long j11 = this.liyinClaimEndTime;
                        if (j11 > 0) {
                            long jD = kotlin.ranges.a.d(j11 - SystemUtils.Q(), 0L);
                            if (jD == 0) {
                                this.liyinClaimEndTime = 0L;
                                OfficialEffectGridAdapter officialEffectGridAdapter2 = this.effectAdapter;
                                if (officialEffectGridAdapter2 != null) {
                                    officialEffectGridAdapter2.F(new LiyinTrialItemState(false, 0, false, null, 0L, 31, null));
                                }
                                if (viperOfficialEffect != 0) {
                                    useEffect$default(this, viperOfficialEffect, false, 2, null);
                                }
                            } else {
                                OfficialEffectGridAdapter officialEffectGridAdapter3 = this.effectAdapter;
                                if (officialEffectGridAdapter3 != null) {
                                    officialEffectGridAdapter3.F(LiyinTrialItemState.copy$default(liyinTrialItemStateF1, false, (int) ((jD + 999) / 1000), true, null, 0L, 25, null));
                                }
                            }
                        } else {
                            OfficialEffectGridAdapter officialEffectGridAdapter4 = this.effectAdapter;
                            if (officialEffectGridAdapter4 != null) {
                                officialEffectGridAdapter4.F(new LiyinTrialItemState(false, 0, false, null, 0L, 31, null));
                            }
                        }
                    }
                    recyclerView.postDelayed(this.liyinTrialUiAction, 250L);
                    return;
                }
            }
            d2();
        }
    }

    private final void R1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72288595635726L).isSupported) {
            this.mCurrentTab = 0;
            LinearLayout linearLayout = this.qualityContentView;
            if (linearLayout != null) {
                LinearLayout linearLayout2 = null;
                if (linearLayout == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    linearLayout = null;
                }
                linearLayout.setVisibility(0);
                LinearLayout linearLayout3 = this.qualityContentView;
                if (linearLayout3 == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                } else {
                    linearLayout2 = linearLayout3;
                }
                linearLayout2.setTranslationX(0.0f);
            }
            FrameLayout frameLayout = this.effect_layout;
            if (frameLayout != null) {
                if (frameLayout != null) {
                    frameLayout.setVisibility(8);
                }
                FrameLayout frameLayout2 = this.effect_layout;
                if (frameLayout2 != null) {
                    frameLayout2.setTranslationX(0.0f);
                }
            }
            j2(0);
        }
    }

    private final boolean S0(w entity) {
        MusicTransParamEnenty musicTransParamEnentyY;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(entity, this, 72374494983178L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        com.kugou.common.musicfees.mediastore.entity.e eVarE = entity.e();
        if (eVarE == null || (musicTransParamEnentyY = eVarE.y()) == null) {
            return false;
        }
        if ((entity.f55756e != SongQuality.QUALITY_HIGHEST.getType() && entity.f55756e != SongQuality.QUALITY_SUPER.getType()) || MusicPkgFeeUtilsV3.b(musicTransParamEnentyY) || hx.a.E2() || ((f0.I0(eVarE) && entity.f55756e != SongQuality.QUALITY_SUPER.getType()) || f0.P(eVarE) || hx.a.G2() || !hx.a.I2())) {
            return false;
        }
        Context context = this.mContext;
        if (context instanceof FrameworkActivity) {
            new NeedCTVipDialog((Activity) context, false).show();
        }
        dismiss();
        return true;
    }

    private final void S1() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72301480538121L).isSupported) && isShowing() && SimpleConfigHandler.INSTANCE.isShowEffectTab() && !this.liyinTabSelectionChanged && this.qualityContentView != null) {
            LiyinTrialItemState liyinTrialItemStateF1 = f1();
            com.kugou.android.app.player.liyintrial.d dVar = com.kugou.android.app.player.liyintrial.d.INSTANCE;
            boolean z11 = dVar.b() && !com.kugou.android.app.eq.utils.a.d() && !dVar.g() && !PlayerLiyinTrialGuideView.INSTANCE.isShowing() && com.kugou.android.app.eq.i.a() && n90.f.f();
            if (liyinTrialItemStateF1.f() || z11) {
                if (!this.effectDataLoaded) {
                    t1();
                }
                LinearLayout linearLayout = this.qualityContentView;
                LinearLayout linearLayout2 = null;
                if (linearLayout == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    linearLayout = null;
                }
                linearLayout.setVisibility(8);
                LinearLayout linearLayout3 = this.qualityContentView;
                if (linearLayout3 == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                } else {
                    linearLayout2 = linearLayout3;
                }
                linearLayout2.setTranslationX(0.0f);
                FrameLayout frameLayout = this.effect_layout;
                if (frameLayout != null) {
                    frameLayout.setVisibility(0);
                }
                FrameLayout frameLayout2 = this.effect_layout;
                if (frameLayout2 != null) {
                    frameLayout2.setTranslationX(0.0f);
                }
                this.mCurrentTab = 1;
                j2(1);
            }
        }
    }

    private final void T1(int quality) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(quality), this, 72335840277001L).isSupported) {
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821097, "click").a("type", String.valueOf(this.type)).a("mixsongid", String.valueOf(m1())).a("svar1", r1() ? "1" : "0").o(this.hasQLimit ? "1" : "0").p(s1() ? "1" : "0").a("ivar4", p00.a.b(quality)));
        }
    }

    private final void U0() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72185516419086L).isSupported) {
            boolean z11 = hx.a.B2() || hx.a.A2();
            if (hx.a.b2() && z11) {
                View view = this.mVipBarLayout;
                if (view != null) {
                    view.setVisibility(8);
                    return;
                }
                return;
            }
            View view2 = this.mVipBarLayout;
            if (view2 != null) {
                view2.setVisibility(0);
            }
        }
    }

    private final void U1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72275710733835L).isSupported) {
            V1(this.curIndex);
        }
    }

    private final boolean V0(w qualityItemEntity) {
        com.kugou.framework.musicfees.dolby.entity.a aVarD;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(qualityItemEntity, this, 72383084917772L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (qualityItemEntity == null || (aVarD = qualityItemEntity.d()) == null || (!aVarD.a() && !aVarD.u())) {
            return false;
        }
        if (a2.f106038e) {
            a2.i("zhpu_select", "checkTrialStatus qualityLimitedInfo:" + aVarD);
        }
        if (aVarD.a()) {
            k2(qualityItemEntity);
        } else if (aVarD.u()) {
            l1(qualityItemEntity, false, true);
        }
        return true;
    }

    private final float W0(float dx2) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Float.valueOf(dx2), this, 72202696288778L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Float) swordProxyResultProxy1Arg.result).floatValue();
            }
        }
        int i11 = this.mCurrentTab;
        if (i11 == 0 && dx2 > 0.0f) {
            return 0.0f;
        }
        if (i11 != 1 || dx2 >= 0.0f) {
            return dx2;
        }
        return 0.0f;
    }

    private final View X0() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72224171125263L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (View) swordProxyResultProxy0Arg.result;
            }
        }
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater == null) {
            kotlin.jvm.internal.k.y("inflater");
            layoutInflater = null;
        }
        View viewInflate = layoutInflater.inflate(nl.l.kg_quality_effect_dialog_body, (ViewGroup) null);
        this.mBodyRoot = viewInflate.findViewById(nl.i.body_root);
        this.mQualityScrollView = (ScrollView) viewInflate.findViewById(nl.i.quality_scroll_view);
        this.qualityContentView = (LinearLayout) viewInflate.findViewById(nl.i.quality_content_view);
        if (SimpleConfigHandler.INSTANCE.isShowEffectTab()) {
            ScrollView scrollView = this.mQualityScrollView;
            if (scrollView != null && (layoutParams2 = scrollView.getLayoutParams()) != null) {
                layoutParams2.height = SystemUtils.R(400.0f);
            }
            this.effect_layout = (FrameLayout) viewInflate.findViewById(nl.i.effect_layout);
            this.effectRecyclerView = (RecyclerView) viewInflate.findViewById(nl.i.effect_recycler_view);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(nl.i.effect_goto_layout);
            this.effect_goto_layout = linearLayout;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.domain.qualitysel.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        QualityAndEffectDialog.Y0(view);
                    }
                });
            }
        } else {
            ScrollView scrollView2 = this.mQualityScrollView;
            if (scrollView2 != null && (layoutParams = scrollView2.getLayoutParams()) != null) {
                layoutParams.height = -2;
            }
            View viewFindViewById = viewInflate.findViewById(nl.i.effect_layout);
            if (viewFindViewById != null) {
                viewFindViewById.setVisibility(8);
            }
        }
        kotlin.jvm.internal.k.d(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(View view) {
        AbsFrameworkFragment absFrameworkFragmentC;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(view, null, 72486164134412L).isSupported) && (absFrameworkFragmentC = com.kugou.common.base.i.c()) != null) {
            k0.g(absFrameworkFragmentC, 1, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y1(final int i11, final QualityAndEffectDialog qualityAndEffectDialog, final long j11) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(Integer.valueOf(i11), qualityAndEffectDialog, Long.valueOf(j11), null, 72503344004104L).isSupported) {
            com.kugou.framework.musicfees.dolby.e.m();
            q4.i(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.f
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.a2(i11, qualityAndEffectDialog, j11);
                }
            });
        }
    }

    private final View a1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72181221451789L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (View) swordProxyResultProxy0Arg.result;
            }
        }
        TextView textView = null;
        View viewInflate = LayoutInflater.from(this.mContext).inflate(nl.l.kg_quality_effect_dialog_tab_header, (ViewGroup) null);
        this.mTitleQuality = (TextView) viewInflate.findViewById(nl.i.title_quality);
        this.mTabLayout = viewInflate.findViewById(nl.i.tab_layout);
        this.mTabQuality = (TextView) viewInflate.findViewById(nl.i.tab_quality);
        this.mTabEffect = (TextView) viewInflate.findViewById(nl.i.tab_effect);
        TextView textView2 = this.mTabQuality;
        if (textView2 == null) {
            kotlin.jvm.internal.k.y("mTabQuality");
            textView2 = null;
        }
        textView2.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.domain.qualitysel.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QualityAndEffectDialog.b1(this.f55702b, view);
            }
        });
        TextView textView3 = this.mTabEffect;
        if (textView3 == null) {
            kotlin.jvm.internal.k.y("mTabEffect");
            textView3 = null;
        }
        textView3.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.domain.qualitysel.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QualityAndEffectDialog.c1(this.f55732b, view);
            }
        });
        j2(0);
        this.mVipBarLayout = viewInflate.findViewById(nl.i.kg_quality_effect_dialog_vip_bar_layout);
        this.mVipBarTextView = (TextView) viewInflate.findViewById(nl.i.vip_text);
        int color = d10.d.E() ? Color.parseColor("#12B3B3B3") : -1;
        View view = this.mVipBarLayout;
        if (view != null) {
            view.setBackgroundColor(color);
        }
        View view2 = this.mVipBarLayout;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.domain.qualitysel.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) {
                    QualityAndEffectDialog.d1(this.f55733b, view3);
                }
            });
        }
        U0();
        if (SimpleConfigHandler.INSTANCE.isShowEffectTab()) {
            View view3 = this.mTabLayout;
            if (view3 == null) {
                kotlin.jvm.internal.k.y("mTabLayout");
                view3 = null;
            }
            view3.setVisibility(0);
            TextView textView4 = this.mTitleQuality;
            if (textView4 == null) {
                kotlin.jvm.internal.k.y("mTitleQuality");
            } else {
                textView = textView4;
            }
            textView.setVisibility(8);
            TextView textView5 = this.mVipBarTextView;
            if (textView5 != null) {
                textView5.setText("开通概念版VIP，畅享会员专属音质音效");
            }
        } else {
            View view4 = this.mTabLayout;
            if (view4 == null) {
                kotlin.jvm.internal.k.y("mTabLayout");
                view4 = null;
            }
            view4.setVisibility(8);
            TextView textView6 = this.mTitleQuality;
            if (textView6 == null) {
                kotlin.jvm.internal.k.y("mTitleQuality");
            } else {
                textView = textView6;
            }
            textView.setVisibility(0);
            TextView textView7 = this.mVipBarTextView;
            if (textView7 != null) {
                textView7.setText("开通概念版VIP，畅享会员专属音质");
            }
        }
        kotlin.jvm.internal.k.d(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a2(int i11, QualityAndEffectDialog qualityAndEffectDialog, long j11) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(Integer.valueOf(i11), qualityAndEffectDialog, Long.valueOf(j11), null, 72499049036303L).isSupported) && i11 == qualityAndEffectDialog.liyinTabShowVersion && j11 == hx.a.V0()) {
            qualityAndEffectDialog.S1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(QualityAndEffectDialog qualityAndEffectDialog, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(qualityAndEffectDialog, view, null, 72464689297423L).isSupported) {
            qualityAndEffectDialog.f2(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void c1(QualityAndEffectDialog qualityAndEffectDialog, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(qualityAndEffectDialog, view, null, 72468984265224L).isSupported) {
            qualityAndEffectDialog.f2(1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(QualityAndEffectDialog qualityAndEffectDialog, View view) {
        int i11;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(qualityAndEffectDialog, view, null, 72473279232521L).isSupported) {
            if (!hx.a.b2()) {
                KGSystemUtil.startLoginFragment(KGCommonApplication.getContext(), false, false);
                return;
            }
            if (qualityAndEffectDialog.mCurrentTab == 0) {
                i11 = qualityAndEffectDialog.r1() ? FeeFrontInterceptDialogUtils.SOURCE.HIRES : FeeFrontInterceptDialogUtils.SOURCE.SQ;
            } else {
                i11 = FeeFrontInterceptDialogUtils.SOURCE.EQ;
            }
            com.kugou.android.song25mode.f.o().L(i11, qualityAndEffectDialog.mCurrentTab == 0 ? "quality" : TemplateEntity.EFFECT);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d2() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72331545309704L).isSupported) {
            RecyclerView recyclerView = this.effectRecyclerView;
            if (recyclerView != null) {
                recyclerView.removeCallbacks(this.liyinTrialUiAction);
            }
            this.liyinClaimEndTime = 0L;
            LiyinTrialItemState liyinTrialItemStateF1 = f1();
            syncEffectSelection$default(this, false, 1, null);
            OfficialEffectGridAdapter officialEffectGridAdapter = this.effectAdapter;
            if (officialEffectGridAdapter != null) {
                officialEffectGridAdapter.F(liyinTrialItemStateF1);
            }
        }
    }

    private final o90.a e1(w entity) {
        MusicTransParamEnenty musicTransParamEnentyY;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(entity, this, 72370200015881L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (o90.a) swordProxyResultProxy1Arg.result;
            }
        }
        o90.a aVar = new o90.a();
        com.kugou.common.musicfees.mediastore.entity.e eVarE = entity.e();
        if (eVarE != null && (musicTransParamEnentyY = eVarE.y()) != null) {
            aVar.b(musicTransParamEnentyY.getAllQualityFree());
        }
        return aVar;
    }

    private final void e2(KGMusicWrapper wrapper, w entity, o90.a transferEntity, boolean isPlayMusicCloud, MusicFeesInterface feesDelegate) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy5Arg(wrapper, entity, transferEntity, Boolean.valueOf(isPlayMusicCloud), feesDelegate, this, 72378789950475L).isSupported) {
            PlaybackServiceUtil.t8(wrapper, entity.f55753b, entity.f55756e, da0.h.r(entity.f55756e) && entity.e() != null && f0.a0(entity.e()) && !da0.h.n(entity.f55756e), transferEntity, isPlayMusicCloud, feesDelegate);
        }
    }

    private final LiyinTrialItemState f1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72318660407309L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (LiyinTrialItemState) swordProxyResultProxy0Arg.result;
            }
        }
        LiyinTrialItemState liyinTrialItemStateA = com.kugou.android.app.player.liyintrial.e.a();
        boolean z11 = this.liyinTrialWasActive && !liyinTrialItemStateA.f();
        this.liyinTrialWasActive = liyinTrialItemStateA.e();
        if (z11) {
            com.kugou.framework.musicfees.dolby.e.m();
        }
        return liyinTrialItemStateA;
    }

    private final void f2(int index) {
        View view;
        float width;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(index), this, 72189811386383L).isSupported) {
            this.liyinTabSelectionChanged = true;
            if (this.mCurrentTab == index) {
                return;
            }
            if (index == 1 && !this.effectDataLoaded) {
                t1();
            }
            View view2 = null;
            if (index == 0) {
                view = this.qualityContentView;
                if (view == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    view = null;
                }
            } else {
                view = this.effect_layout;
                if (view == null) {
                    return;
                }
            }
            view.setVisibility(0);
            View view3 = this.mBodyRoot;
            if (index == 0) {
                if (view3 == null) {
                    kotlin.jvm.internal.k.y("mBodyRoot");
                } else {
                    view2 = view3;
                }
                width = -view2.getWidth();
            } else {
                if (view3 == null) {
                    kotlin.jvm.internal.k.y("mBodyRoot");
                } else {
                    view2 = view3;
                }
                width = view2.getWidth();
            }
            view.setTranslationX(width);
            N0(index);
        }
    }

    private final void g1(final ViperOfficialEffect voe) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(voe, this, 72404559754761L).isSupported) && voe.f37515m == 0) {
            voe.f37515m = 1;
            OfficialEffectGridAdapter officialEffectGridAdapter = this.effectAdapter;
            if (officialEffectGridAdapter != null) {
                officialEffectGridAdapter.E(this.officialEffectList);
            }
            Parcelable parcelableB = com.kugou.android.app.eq.manager.e.b(voe);
            final DownloadableSoundEffect downloadableSoundEffect = parcelableB instanceof DownloadableSoundEffect ? (DownloadableSoundEffect) parcelableB : null;
            if (downloadableSoundEffect == null) {
                voe.f37515m = 2;
                OfficialEffectGridAdapter officialEffectGridAdapter2 = this.effectAdapter;
                if (officialEffectGridAdapter2 != null) {
                    officialEffectGridAdapter2.E(this.officialEffectList);
                    return;
                }
                return;
            }
            final KGProgressDialog kGProgressDialog = new KGProgressDialog(getContext());
            kGProgressDialog.d(R.string.waiting);
            kGProgressDialog.setCanceledOnTouchOutside(false);
            kGProgressDialog.show();
            this.effectDownloadLoadingDialog = kGProgressDialog;
            d2.e().b(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.g
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.h1(downloadableSoundEffect, kGProgressDialog, this, voe);
                }
            });
        }
    }

    private final void g2(boolean resetDownloadState) {
        List<ViperOfficialEffect> list;
        OfficialEffectGridAdapter officialEffectGridAdapter;
        int i11;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(resetDownloadState), this, 72322955374606L).isSupported) && (list = this.officialEffectList) != null) {
            DefaultPrefs defaultPrefsR0 = DefaultPrefs.R0();
            int iM2 = defaultPrefsR0.m2();
            boolean zL2 = defaultPrefsR0.l2();
            boolean z11 = false;
            for (ViperOfficialEffect viperOfficialEffect : list) {
                if (resetDownloadState || (i11 = viperOfficialEffect.f37515m) == 2 || i11 == 3) {
                    int i12 = (zL2 && iM2 == viperOfficialEffect.f37518p) ? 3 : 2;
                    if (viperOfficialEffect.f37515m != i12) {
                        viperOfficialEffect.f37515m = i12;
                        z11 = true;
                    }
                }
            }
            if (!z11 || (officialEffectGridAdapter = this.effectAdapter) == null) {
                return;
            }
            officialEffectGridAdapter.E(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(final DownloadableSoundEffect downloadableSoundEffect, final KGProgressDialog kGProgressDialog, final QualityAndEffectDialog qualityAndEffectDialog, final ViperOfficialEffect viperOfficialEffect) {
        final boolean zA;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(downloadableSoundEffect, kGProgressDialog, qualityAndEffectDialog, viperOfficialEffect, null, 72511933938698L).isSupported) {
            try {
                zA = downloadableSoundEffect.a();
            } catch (Exception e11) {
                a2.l0(e11);
                zA = false;
            }
            q4.i(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.i
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.i1(kGProgressDialog, qualityAndEffectDialog, zA, downloadableSoundEffect, viperOfficialEffect);
                }
            });
        }
    }

    private final void h2() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72297185570824L).isSupported) {
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821096, TADPlayableActionName.EXPOSURE).a("type", String.valueOf(this.type)).a("mixsongid", String.valueOf(m1())).o(this.hasQLimit ? "1" : "0").p(s1() ? "1" : "0").a("svar1", r1() ? "1" : "0"));
            if (this.type == 2) {
                com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821103, TADPlayableActionName.EXPOSURE).a("mixsongid", String.valueOf(m1())));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i1(KGProgressDialog kGProgressDialog, QualityAndEffectDialog qualityAndEffectDialog, boolean z11, DownloadableSoundEffect downloadableSoundEffect, ViperOfficialEffect viperOfficialEffect) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy5Arg(kGProgressDialog, qualityAndEffectDialog, Boolean.valueOf(z11), downloadableSoundEffect, viperOfficialEffect, null, 72507638971401L).isSupported) {
            kGProgressDialog.dismiss();
            if (qualityAndEffectDialog.effectDownloadLoadingDialog == kGProgressDialog) {
                qualityAndEffectDialog.effectDownloadLoadingDialog = null;
            }
            if (qualityAndEffectDialog.isShowing()) {
                if (z11 && downloadableSoundEffect.b()) {
                    viperOfficialEffect.f37515m = 2;
                    useEffect$default(qualityAndEffectDialog, viperOfficialEffect, false, 2, null);
                    return;
                }
                viperOfficialEffect.f37515m = 2;
                OfficialEffectGridAdapter officialEffectGridAdapter = qualityAndEffectDialog.effectAdapter;
                if (officialEffectGridAdapter != null) {
                    officialEffectGridAdapter.E(qualityAndEffectDialog.officialEffectList);
                }
                r4.s(qualityAndEffectDialog.getContext(), "资源下载异常，请重试");
            }
        }
    }

    private final void j2(int index) {
        TextView textView;
        TextView textView2;
        if ((SwordSwitches.switches1 != null && SwordProxy.proxy1Arg(Integer.valueOf(index), this, 72219876157966L).isSupported) || (textView = this.mTabQuality) == null || (textView2 = this.mTabEffect) == null) {
            return;
        }
        TextView textView3 = null;
        if (index == 0) {
            if (textView == null) {
                kotlin.jvm.internal.k.y("mTabQuality");
                textView = null;
            }
            textView.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.PRIMARY_TEXT_5));
            TextView textView4 = this.mTabQuality;
            if (textView4 == null) {
                kotlin.jvm.internal.k.y("mTabQuality");
                textView4 = null;
            }
            textView4.setTypeface(Typeface.DEFAULT_BOLD);
            TextView textView5 = this.mTabEffect;
            if (textView5 == null) {
                kotlin.jvm.internal.k.y("mTabEffect");
                textView5 = null;
            }
            textView5.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.SECONDARY_TEXT_5));
            TextView textView6 = this.mTabEffect;
            if (textView6 == null) {
                kotlin.jvm.internal.k.y("mTabEffect");
            } else {
                textView3 = textView6;
            }
            textView3.setTypeface(Typeface.DEFAULT);
        } else {
            if (textView2 == null) {
                kotlin.jvm.internal.k.y("mTabEffect");
                textView2 = null;
            }
            textView2.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.PRIMARY_TEXT_5));
            TextView textView7 = this.mTabEffect;
            if (textView7 == null) {
                kotlin.jvm.internal.k.y("mTabEffect");
                textView7 = null;
            }
            textView7.setTypeface(Typeface.DEFAULT_BOLD);
            TextView textView8 = this.mTabQuality;
            if (textView8 == null) {
                kotlin.jvm.internal.k.y("mTabQuality");
                textView8 = null;
            }
            textView8.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.SECONDARY_TEXT_5));
            TextView textView9 = this.mTabQuality;
            if (textView9 == null) {
                kotlin.jvm.internal.k.y("mTabQuality");
            } else {
                textView3 = textView9;
            }
            textView3.setTypeface(Typeface.DEFAULT);
        }
        Q1();
    }

    private final void k2(w qualityItemEntity) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(qualityItemEntity, this, 72391674852366L).isSupported) {
            if (this.dismissLoadingDialog == null) {
                this.dismissLoadingDialog = new com.kugou.framework.musicfees.ui.b();
            }
            com.kugou.framework.musicfees.dolby.entity.a aVarD = qualityItemEntity.d();
            kotlin.jvm.internal.k.f(aVarD, "getFeeQualityLimitedInfo(...)");
            n90.f.C(aVarD, hx.a.V0(), new d(qualityItemEntity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l1(w qualityItemEntity, boolean fromRecv, boolean fromTrial) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(qualityItemEntity, Boolean.valueOf(fromRecv), Boolean.valueOf(fromTrial), this, 72387379885069L).isSupported) {
            if (fromTrial) {
                n90.f.v();
                SongQuality songQualityIntToSongQuality = SongQuality.intToSongQuality(qualityItemEntity.f55756e);
                kotlin.jvm.internal.k.f(songQualityIntToSongQuality, "intToSongQuality(...)");
                n90.f.x(songQualityIntToSongQuality);
            }
            boolean zB = com.kugou.framework.musicfees.dolby.b.b();
            int i11 = 0;
            if (da0.m.l(qualityItemEntity.f55753b, qualityItemEntity.f55756e, true, false)) {
                EventBus.getDefault().post(new s80.c(false, qualityItemEntity.f55756e, zB).f(fromRecv).e(!com.kugou.framework.musicfees.dolby.b.a(qualityItemEntity.f55756e, true, zB)));
                w[] wVarArr = this.items;
                int length = wVarArr.length;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    } else if (wVarArr[i11].f55756e == qualityItemEntity.f55756e) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (i11 >= 0) {
                    this.curIndex = i11;
                    U1();
                }
            }
            dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l2(ViperOfficialEffect voe, boolean skipPrivilegeCheck) {
        int i11;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(voe, Boolean.valueOf(skipPrivilegeCheck), this, 72400264787464L).isSupported) {
            if (!skipPrivilegeCheck && voe.f37518p == -16 && com.kugou.android.app.player.liyintrial.d.INSTANCE.g()) {
                return;
            }
            boolean z11 = voe.f37518p == -16 && f1().f();
            if (!skipPrivilegeCheck && voe.f37518p == -16 && !z11 && !com.kugou.android.app.eq.utils.a.d() && (((i11 = voe.f37515m) == 2 || i11 == 3) && n90.f.f())) {
                long jV0 = hx.a.V0();
                com.kugou.android.app.player.liyintrial.d dVar = com.kugou.android.app.player.liyintrial.d.INSTANCE;
                dVar.p(true);
                if (n90.f.z(new e(jV0, this, voe))) {
                    return;
                }
                dVar.p(false);
                return;
            }
            if (z11 && voe.f37515m == 3) {
                if (com.kugou.android.app.eq.utils.a.d()) {
                    return;
                }
                a2.D("LiyinTrialH5", "拉起试听中H5 sourceId=200108 url=https://activity.kugou.com/prepay/v-bb9de25f/privilege.html?action=effect");
                FeeFrontInterceptDialogUtils.h(getContext(), "https://activity.kugou.com/prepay/v-bb9de25f/privilege.html?action=effect", 200108, 1);
                return;
            }
            int i12 = voe.f37515m;
            if (i12 == 3) {
                voe.f37515m = 2;
                com.kugou.android.app.eq.i.e(voe, false);
                OfficialEffectGridAdapter officialEffectGridAdapter = this.effectAdapter;
                if (officialEffectGridAdapter != null) {
                    officialEffectGridAdapter.E(this.officialEffectList);
                    return;
                }
                return;
            }
            if (i12 == 2) {
                int i13 = voe.f37518p;
                if (i13 == -9 || i13 == -16) {
                    boolean z12 = i13 == -16;
                    int iA = z12 ? com.kugou.android.app.eq.utils.a.a(2) : com.kugou.android.app.eq.utils.a.b(com.kugou.android.app.eq.utils.a.c());
                    if (!skipPrivilegeCheck && !z11 && iA != 10) {
                        if (!z12) {
                            BackgroundServiceUtil.a(new com.kugou.framework.statistics.easytrace.task.d(KGCommonApplication.getContext(), mb0.b.vL));
                        }
                        if (z12) {
                            com.kugou.android.song25mode.f.o().L(FeeFrontInterceptDialogUtils.SOURCE.EQ_3D, "");
                            return;
                        } else {
                            com.kugou.android.song25mode.f.o().L(FeeFrontInterceptDialogUtils.SOURCE.EQ, TemplateEntity.EFFECT);
                            return;
                        }
                    }
                }
                Parcelable parcelableB = com.kugou.android.app.eq.manager.e.b(voe);
                if (parcelableB instanceof DownloadableSoundEffect) {
                    if (ThreeDLiyinPlusSoundEffect.z(voe) && !com.kugou.android.app.eq.i.a()) {
                        r4.s(getContext(), "当前版本不支持该音效");
                        return;
                    }
                    if (!((DownloadableSoundEffect) parcelableB).b()) {
                        if (SystemUtils.D(getContext())) {
                            voe.f37515m = 0;
                            OfficialEffectGridAdapter officialEffectGridAdapter2 = this.effectAdapter;
                            if (officialEffectGridAdapter2 != null) {
                                officialEffectGridAdapter2.E(this.officialEffectList);
                            }
                            g1(voe);
                            return;
                        }
                        return;
                    }
                }
                List<ViperOfficialEffect> list = this.officialEffectList;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((ViperOfficialEffect) it.next()).f37515m = 2;
                    }
                }
                voe.f37515m = 3;
                com.kugou.android.app.eq.i.e(voe, true);
                OfficialEffectGridAdapter officialEffectGridAdapter3 = this.effectAdapter;
                if (officialEffectGridAdapter3 != null) {
                    officialEffectGridAdapter3.E(this.officialEffectList);
                }
            }
        }
    }

    public static /* synthetic */ void loadAndShow$default(QualityAndEffectDialog qualityAndEffectDialog, KGMusicWrapper kGMusicWrapper, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            kGMusicWrapper = null;
        }
        qualityAndEffectDialog.D1(kGMusicWrapper);
    }

    private final List<Long> n1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72413149689355L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (List) swordProxyResultProxy0Arg.result;
            }
        }
        return (List) this.newViperIds.getValue();
    }

    private final void p1(w entity, Integer pos) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(entity, pos, this, 72365905048584L).isSupported) {
            OnItemClickListener onItemClickListener = this.onItemClickListener;
            if (onItemClickListener != null) {
                if (onItemClickListener == null || !onItemClickListener.a(pos) || pos == null) {
                    return;
                }
                this.curIndex = pos.intValue();
                U1();
                return;
            }
            if (entity == null || pos == null) {
                return;
            }
            String label = entity.f55754c;
            kotlin.jvm.internal.k.f(label, "label");
            boolean zContains$default = kotlin.text.o.contains$default((CharSequence) label, (CharSequence) "云盘文件", false, 2, (Object) null);
            KGMusicWrapper kGMusicWrapperU0 = PlaybackServiceUtil.u0();
            if (kGMusicWrapperU0 == null) {
                dismiss();
                return;
            }
            o90.a aVarE1 = e1(entity);
            if (S0(entity)) {
                return;
            }
            MusicFeesInterface musicFeesInterfaceA = com.kugou.common.base.i.a();
            if (com.kugou.framework.musicfees.ui.g.i(this)) {
                e2(kGMusicWrapperU0, entity, aVarE1, zContains$default, musicFeesInterfaceA);
                dismiss();
            }
        }
    }

    private final boolean q1(Integer pos) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(pos, this, 72361610080783L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (pos == null) {
            return false;
        }
        if (pos.intValue() != this.curIndex) {
            return false;
        }
        if (a2.f106038e) {
            a2.i("zhpu_select", "onClick curIndex:" + this.curIndex + ",pos:" + pos);
        }
        dismiss();
        return true;
    }

    static /* synthetic */ void syncEffectSelection$default(QualityAndEffectDialog qualityAndEffectDialog, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        qualityAndEffectDialog.g2(z11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.kugou.android.app.player.domain.qualitysel.OfficialEffectGridAdapter] */
    private final void t1() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72395969819663L).isSupported) && !this.effectDataLoaded) {
            this.effectDataLoaded = true;
            List<ViperOfficialEffect> listB = EQFunctionUtil.B();
            kotlin.jvm.internal.k.d(listB);
            this.officialEffectList = kotlin.collections.p.U0(listB);
            RecyclerView recyclerView = this.effectRecyclerView;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));
            }
            final int iR = SystemUtils.R(10.0f);
            RecyclerView recyclerView2 = this.effectRecyclerView;
            if (recyclerView2 != null) {
                recyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.kugou.android.app.player.domain.qualitysel.QualityAndEffectDialog$initEffectContent$1
                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                        if (SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(outRect, view, parent, state, this, 72679437665801L).isSupported) {
                            kotlin.jvm.internal.k.g(outRect, "outRect");
                            kotlin.jvm.internal.k.g(view, "view");
                            kotlin.jvm.internal.k.g(parent, "parent");
                            kotlin.jvm.internal.k.g(state, "state");
                            int i11 = iR;
                            outRect.set(i11 / 2, i11 / 2, i11 / 2, i11 / 2);
                        }
                    }
                });
            }
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? officialEffectGridAdapter = new OfficialEffectGridAdapter(listB, n1(), new b(ref$ObjectRef, this));
            ref$ObjectRef.element = officialEffectGridAdapter;
            officialEffectGridAdapter.F(f1());
            T t11 = ref$ObjectRef.element;
            this.effectAdapter = (OfficialEffectGridAdapter) t11;
            RecyclerView recyclerView3 = this.effectRecyclerView;
            if (recyclerView3 != null) {
                recyclerView3.setAdapter((RecyclerView.Adapter) t11);
            }
            E1();
        }
    }

    /* JADX WARN: Code duplicated, block: B:161:0x03a3  */
    private final void u1() {
        int i11;
        LinearLayout linearLayout;
        String str;
        View viewInflate;
        int iR;
        LinearLayout linearLayout2;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72232761060361L).isSupported) {
            final w wVarO1 = O1();
            String str2 = "inflater";
            String str3 = "qualityContentView";
            if (wVarO1 != null) {
                LayoutInflater layoutInflater = this.inflater;
                if (layoutInflater == null) {
                    kotlin.jvm.internal.k.y("inflater");
                    layoutInflater = null;
                }
                int i12 = nl.l.kg_quality_switch_item_limit_layout;
                LinearLayout linearLayout3 = this.qualityContentView;
                if (linearLayout3 == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    linearLayout3 = null;
                }
                View viewInflate2 = layoutInflater.inflate(i12, (ViewGroup) linearLayout3, false);
                viewInflate2.findViewById(nl.i.get_limit).setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.domain.qualitysel.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        QualityAndEffectDialog.v1(this.f55716b, wVarO1, view);
                    }
                });
                LinearLayout linearLayout4 = this.qualityContentView;
                if (linearLayout4 == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    linearLayout4 = null;
                }
                linearLayout4.addView(viewInflate2, -1, SystemUtils.R(75.0f));
            }
            List<w> listN1 = N1();
            if (!ListUtil.l(listN1)) {
                QualitySwitchItemView qualitySwitchItemView = new QualitySwitchItemView(getContext());
                qualitySwitchItemView.setQualityItemClickInterface(this.qualityItemClickInterface);
                qualitySwitchItemView.a(listN1);
                LinearLayout linearLayout5 = this.qualityContentView;
                if (linearLayout5 == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    linearLayout5 = null;
                }
                linearLayout5.addView(qualitySwitchItemView, -1, SystemUtils.R(50.0f));
            }
            Drawable drawableG = l3.k().a(Color.parseColor("#F6B331")).i(SystemUtils.R(2.0f), SystemUtils.R(2.0f), SystemUtils.R(0.5f), SystemUtils.R(2.0f)).g();
            kotlin.jvm.internal.k.f(drawableG, "build(...)");
            int length = this.items.length;
            int i13 = 0;
            while (i13 < length) {
                w wVar = this.items[i13];
                if (kotlin.jvm.internal.k.b(wVar, wVarO1) || y1(wVar)) {
                    str2 = str2;
                    str3 = str3;
                    i11 = length;
                } else {
                    int i14 = wVar.f55756e;
                    SongQuality songQuality = SongQuality.QUALITY_HIFI_HIGH;
                    if (i14 == songQuality.getType()) {
                        String label = wVar.f55754c;
                        kotlin.jvm.internal.k.f(label, "label");
                        i11 = length;
                        if (!kotlin.text.o.contains$default((CharSequence) label, (CharSequence) "云盘文件", false, 2, (Object) null)) {
                            LayoutInflater layoutInflater2 = this.inflater;
                            if (layoutInflater2 == null) {
                                kotlin.jvm.internal.k.y(str2);
                                layoutInflater2 = null;
                            }
                            int i15 = nl.l.kg_new_quality_switch_item_ssvip_listen_layout;
                            LinearLayout linearLayout6 = this.qualityContentView;
                            if (linearLayout6 == null) {
                                kotlin.jvm.internal.k.y(str3);
                                linearLayout6 = null;
                            }
                            viewInflate = layoutInflater2.inflate(i15, (ViewGroup) linearLayout6, false);
                            kotlin.jvm.internal.k.f(viewInflate, "inflate(...)");
                            iR = SystemUtils.R(60.0f);
                            View viewFindViewById = viewInflate.findViewById(nl.i.pay_icon);
                            this.hireTv = (TextView) viewInflate.findViewById(nl.i.kg_dolby_quality_name);
                            TextView textView = (TextView) viewInflate.findViewById(nl.i.kg_quality_tip);
                            this.qualityTipsTv = textView;
                            g10.g.a(this.hireTv, textView);
                            TextView textView2 = this.hireTv;
                            if (textView2 != null) {
                                textView2.setAlpha(0.9f);
                            }
                            updateSkin();
                            TextView textView3 = this.qualityTipsTv;
                            if (textView3 != null) {
                                textView3.setTextSize(1, 11.0f);
                            }
                            if (wVar.e() == null || !MusicPkgFeeUtilsV3.b(wVar.e().y())) {
                                com.kugou.common.musicfees.mediastore.entity.e eVarE = wVar.e();
                                if (eVarE == null) {
                                    w wVar2 = this.standardQualityEntity;
                                    eVarE = wVar2 != null ? wVar2.e() : null;
                                }
                                if (a2.f106038e) {
                                    a2.D("zzm-log", "goods == null :" + (eVarE == null));
                                }
                                viewFindViewById.setVisibility((eVarE == null || !INSTANCE.isShowPayIcon(eVarE)) ? 8 : 0);
                            } else {
                                viewFindViewById.setVisibility(8);
                            }
                            if (wVar.d() != null) {
                                w1(wVar, viewInflate);
                            }
                            linearLayout = null;
                        }
                        viewInflate.setOnClickListener(this);
                        viewInflate.setTag(Integer.valueOf(i13));
                        viewInflate.setTag(nl.i.content_item_tag, wVar);
                        linearLayout2 = this.qualityContentView;
                        if (linearLayout2 == null) {
                            kotlin.jvm.internal.k.y(str3);
                            linearLayout2 = linearLayout;
                        }
                        linearLayout2.addView(viewInflate, -1, iR);
                    } else {
                        i11 = length;
                    }
                    LayoutInflater layoutInflater3 = this.inflater;
                    if (layoutInflater3 == null) {
                        kotlin.jvm.internal.k.y(str2);
                        layoutInflater3 = null;
                    }
                    int i16 = nl.l.kg_new_quality_switch_item_layout;
                    LinearLayout linearLayout7 = this.qualityContentView;
                    if (linearLayout7 == null) {
                        kotlin.jvm.internal.k.y(str3);
                        linearLayout7 = null;
                    }
                    View viewInflate3 = layoutInflater3.inflate(i16, (ViewGroup) linearLayout7, false);
                    kotlin.jvm.internal.k.f(viewInflate3, "inflate(...)");
                    int iR2 = SystemUtils.R(60.0f);
                    TextView textView4 = (TextView) viewInflate3.findViewById(android.R.id.text1);
                    kotlin.jvm.internal.r rVar = kotlin.jvm.internal.r.INSTANCE;
                    String str4 = String.format(Locale.CHINESE, "%s", Arrays.copyOf(new Object[]{wVar.f55754c}, 1));
                    kotlin.jvm.internal.k.f(str4, "format(...)");
                    textView4.setText(str4);
                    View viewFindViewById2 = viewInflate3.findViewById(android.R.id.icon2);
                    TextView textView5 = (TextView) viewInflate3.findViewById(nl.i.tv_limit);
                    textView5.setBackground(drawableG);
                    textView5.setVisibility(8);
                    ImageView imageView = (ImageView) viewInflate3.findViewById(nl.i.iv_q_vip);
                    imageView.setVisibility(8);
                    String label2 = wVar.f55754c;
                    kotlin.jvm.internal.k.f(label2, "label");
                    linearLayout = null;
                    if (kotlin.text.o.contains$default((CharSequence) label2, (CharSequence) "云盘文件", false, 2, (Object) null)) {
                        viewFindViewById2.setVisibility(8);
                    } else if ((wVar.f55756e != SongQuality.QUALITY_SUPER.getType() && wVar.f55756e != songQuality.getType() && wVar.f55756e != SongQuality.QUALITY_HIGHEST.getType()) || wVar.e() == null || !f0.k0(wVar.e()) || f0.Y(wVar.e())) {
                        com.kugou.common.musicfees.mediastore.entity.e eVarE2 = wVar.e();
                        if (eVarE2 == null) {
                            w wVar3 = this.standardQualityEntity;
                            eVarE2 = wVar3 != null ? wVar3.e() : null;
                        }
                        if (a2.f106038e) {
                            a2.D("zzm-log", "goods == null :" + (eVarE2 == null));
                        }
                        viewFindViewById2.setVisibility((eVarE2 == null || !INSTANCE.isShowPayIcon(eVarE2)) ? 8 : 0);
                    } else if (MusicPkgFeeUtilsV3.b(wVar.e().y())) {
                        viewFindViewById2.setVisibility(8);
                    } else {
                        da0.h.o(viewFindViewById2, wVar.f55756e, 1);
                    }
                    if ((wVar.f55756e == SongQuality.QUALITY_SUPER.getType() || wVar.f55756e == SongQuality.QUALITY_HIGHEST.getType() || wVar.f55756e == songQuality.getType()) && (hx.a.I2() || com.kugou.framework.musicfees.vip.d.e())) {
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
                                textView5.setVisibility(0);
                                textView5.setText(str);
                            }
                        } else if (com.kugou.framework.musicfees.vip.d.e()) {
                            imageView.setVisibility(0);
                        }
                        this.hasQLimit = (textView5.getVisibility() == 0 || imageView.getVisibility() == 0) && viewFindViewById2.getVisibility() == 0;
                    }
                    ((TextView) viewInflate3.findViewById(nl.i.kg_quality_tip)).setText(o1(wVar) + "（" + wVar.f55755d + "）");
                    viewInflate = viewInflate3;
                    iR = iR2;
                    viewInflate.setOnClickListener(this);
                    viewInflate.setTag(Integer.valueOf(i13));
                    viewInflate.setTag(nl.i.content_item_tag, wVar);
                    linearLayout2 = this.qualityContentView;
                    if (linearLayout2 == null) {
                        kotlin.jvm.internal.k.y(str3);
                        linearLayout2 = linearLayout;
                    }
                    linearLayout2.addView(viewInflate, -1, iR);
                }
                i13++;
                wVarO1 = wVarO1;
                length = i11;
                str2 = str2;
                str3 = str3;
            }
        }
    }

    static /* synthetic */ void useEffect$default(QualityAndEffectDialog qualityAndEffectDialog, ViperOfficialEffect viperOfficialEffect, boolean z11, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        qualityAndEffectDialog.l2(viperOfficialEffect, z11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v1(QualityAndEffectDialog qualityAndEffectDialog, w wVar, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(qualityAndEffectDialog, wVar, view, null, 72490459101709L).isSupported) {
            qualityAndEffectDialog.k2(wVar);
            qualityAndEffectDialog.T1(SongQuality.QUALITY_HIFI_HIGH.getType());
            com.kugou.common.statistics.tool.m.g(new com.kugou.common.statistics.easytrace.task.p(12821104, "click").a("mixsongid", String.valueOf(qualityAndEffectDialog.m1())));
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x008e  */
    private final void w1(final w qualityItemEntity, View itemView) {
        String strB;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(qualityItemEntity, itemView, this, 72237056027658L).isSupported) {
            TextView textView = (TextView) itemView.findViewById(nl.i.kg_quality_ssvip_privilege);
            com.kugou.framework.musicfees.dolby.entity.a aVarD = qualityItemEntity.d();
            com.kugou.common.musicfees.mediastore.entity.e eVarE = qualityItemEntity.e();
            if (eVarE == null || aVarD == null) {
                strB = null;
            } else {
                boolean z11 = MusicPkgFeeUtilsV3.b(eVarE.y()) || f0.T(eVarE) || hx.a.A2();
                boolean z12 = f0.e(eVarE) || f0.A0(eVarE) || f0.a0(eVarE) || f0.e(eVarE);
                if (z11 || !z12) {
                    strB = null;
                } else if (aVarD.u()) {
                    strB = com.kugou.framework.musicfees.dolby.c.b(aVarD.i());
                    this.type = 3;
                } else if (aVarD.a()) {
                    String strA = com.kugou.framework.musicfees.dolby.c.a(aVarD.i());
                    textView.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.domain.qualitysel.j
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            QualityAndEffectDialog.x1(this.f55730b, qualityItemEntity, view);
                        }
                    });
                    strB = strA;
                } else {
                    strB = null;
                }
            }
            textView.setText(strB);
            com.kugou.android.app.player.utils.y.K(!TextUtils.isEmpty(strB), textView);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x1(QualityAndEffectDialog qualityAndEffectDialog, w wVar, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(qualityAndEffectDialog, wVar, view, null, 72494754069006L).isSupported) {
            qualityAndEffectDialog.k2(wVar);
        }
    }

    private final boolean y1(w qualityItemEntity) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(qualityItemEntity, this, 72254235896846L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (qualityItemEntity == null) {
            return false;
        }
        String label = qualityItemEntity.f55754c;
        kotlin.jvm.internal.k.f(label, "label");
        return !kotlin.text.o.contains$default((CharSequence) label, (CharSequence) "云盘文件", false, 2, (Object) null) && p00.a.g(qualityItemEntity.f55756e);
    }

    private final boolean z1(w qualityItemEntity) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(qualityItemEntity, this, 72245645962252L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (qualityItemEntity == null) {
            return false;
        }
        String label = qualityItemEntity.f55754c;
        kotlin.jvm.internal.k.f(label, "label");
        return !kotlin.text.o.contains$default((CharSequence) label, (CharSequence) "云盘文件", false, 2, (Object) null) && qualityItemEntity.f55756e == SongQuality.QUALITY_HIFI_HIGH.getType() && qualityItemEntity.d() != null && qualityItemEntity.d().a();
    }

    @JvmOverloads
    public final void C1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72456099362829L).isSupported) {
            loadAndShow$default(this, null, 1, null);
        }
    }

    @JvmOverloads
    public final void D1(@Nullable KGMusicWrapper music) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(music, this, 72434624526344L).isSupported) {
            if (music == null) {
                music = PlaybackServiceUtil.u0();
            }
            if (music == null) {
                a2.i("QualityDialog", "wrapper is null");
                return;
            }
            a aVar = this.loadTask;
            if (aVar != null) {
                aVar.cancel(true);
            }
            a aVar2 = new a();
            this.loadTask = aVar2;
            aVar2.execute(music);
        }
    }

    public final void P0() {
        a aVar;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72430329558543L).isSupported) && (aVar = this.loadTask) != null) {
            aVar.cancel(true);
        }
    }

    public final void V1(int index) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(index), this, 72280005701132L).isSupported) {
            X1(index);
        }
    }

    public final void W1(@Nullable w standardQualityEntity) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(standardQualityEntity, this, 72262825831944L).isSupported) {
            this.standardQualityEntity = standardQualityEntity;
        }
    }

    public final void X1(int selectedIndex) {
        LinearLayout linearLayout;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(selectedIndex), this, 72271415766538L).isSupported) && (linearLayout = this.qualityContentView) != null) {
            w[] wVarArr = this.items;
            if (wVarArr.length == 0) {
                return;
            }
            if (selectedIndex < 0 || selectedIndex >= wVarArr.length) {
                selectedIndex = wVarArr.length - 1;
            }
            w wVar = wVarArr[selectedIndex];
            if (linearLayout == null) {
                kotlin.jvm.internal.k.y("qualityContentView");
                linearLayout = null;
            }
            int childCount = linearLayout.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                LinearLayout linearLayout2 = this.qualityContentView;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.k.y("qualityContentView");
                    linearLayout2 = null;
                }
                View childAt = linearLayout2.getChildAt(i11);
                if (childAt instanceof QualitySwitchItemView) {
                    ((QualitySwitchItemView) childAt).setSelectQualityItemEntity(wVar);
                } else if (childAt.getTag(nl.i.content_item_tag) instanceof w) {
                    Object tag = childAt.getTag(nl.i.content_item_tag);
                    kotlin.jvm.internal.k.e(tag, "null cannot be cast to non-null type com.kugou.android.app.player.domain.qualitysel.QualityItemEntity");
                    w wVar2 = (w) tag;
                    View viewFindViewById = childAt.findViewById(android.R.id.icon);
                    TextView textView = (TextView) childAt.findViewById(nl.i.kg_dolby_quality_name);
                    TextView textView2 = (TextView) childAt.findViewById(android.R.id.text1);
                    TextView textView3 = (TextView) childAt.findViewById(nl.i.kg_quality_tip);
                    if (wVar2 == wVar) {
                        viewFindViewById.setSelected(true);
                        viewFindViewById.setVisibility(0);
                        int i12 = d10.d.E() ? R : Q;
                        if (textView2 != null) {
                            textView2.setTextColor(i12);
                        }
                        if (textView != null) {
                            textView.setTextColor(i12);
                        }
                        textView3.setTextColor(d10.d.E() ? T : S);
                    } else {
                        viewFindViewById.setVisibility(8);
                        if (textView2 != null) {
                            textView2.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.PRIMARY_TEXT_5));
                        }
                        if (textView != null) {
                            textView.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.PRIMARY_TEXT_5));
                        }
                        textView3.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.SECONDARY_TEXT_5));
                    }
                }
            }
        }
    }

    public final void c2(int index) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(index), this, 72284300668429L).isSupported) {
            if (index < 0 || index >= this.items.length) {
                index = this.items.length - 1;
            }
            this.curIndex = index;
            show();
            P1();
            h2();
            U1();
        }
    }

    @Override // com.kugou.common.dialog8.a, com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, com.kugou.common.dialog.control.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72305775505418L).isSupported) {
            WeakReference<QualityAndEffectDialog> weakReference = P;
            if ((weakReference != null ? weakReference.get() : null) == this) {
                P = null;
            }
            this.liyinTabShowVersion++;
            d2();
            KGProgressDialog kGProgressDialog = this.effectDownloadLoadingDialog;
            if (kGProgressDialog != null) {
                kGProgressDialog.dismiss();
            }
            this.effectDownloadLoadingDialog = null;
            super.dismiss();
            EventBus.getDefault().unregister(this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0087  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    @Override // com.kugou.common.dialog8.a, android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(@NotNull MotionEvent ev2) {
        View view;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(ev2, this, 72228466093064L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        kotlin.jvm.internal.k.g(ev2, "ev");
        if (SimpleConfigHandler.INSTANCE.isShowEffectTab() && (view = this.mBodyRoot) != null) {
            if (view == null) {
                kotlin.jvm.internal.k.y("mBodyRoot");
                view = null;
            }
            if (view.getWidth() != 0) {
                int action = ev2.getAction();
                if (action == 0) {
                    this.mDownX = ev2.getX();
                    this.mDownY = ev2.getY();
                    this.mIsDragging = false;
                    this.mIsScrollConfirmed = false;
                } else if (action == 1) {
                    if (this.mIsDragging) {
                        L1(ev2.getX() - this.mDownX);
                        this.mIsDragging = false;
                        return true;
                    }
                    this.mIsDragging = false;
                    this.mIsScrollConfirmed = false;
                } else if (action == 2) {
                    float x11 = ev2.getX() - this.mDownX;
                    float y11 = ev2.getY() - this.mDownY;
                    if (!this.mIsScrollConfirmed && Math.abs(x11) > 30.0f && Math.abs(x11) > Math.abs(y11)) {
                        this.mIsScrollConfirmed = true;
                        this.mIsDragging = true;
                        M1();
                    }
                    if (this.mIsDragging) {
                        I1(W0(x11));
                        return true;
                    }
                } else if (action == 3) {
                    if (this.mIsDragging) {
                        L1(ev2.getX() - this.mDownX);
                        this.mIsDragging = false;
                        return true;
                    }
                    this.mIsDragging = false;
                    this.mIsScrollConfirmed = false;
                }
                return super.dispatchTouchEvent(ev2);
            }
        }
        return super.dispatchTouchEvent(ev2);
    }

    @Override // com.kugou.common.dialog8.a
    @Nullable
    public float[] getRadius() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72451804395532L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (float[]) swordProxyResultProxy0Arg.result;
            }
        }
        float fR = SystemUtils.R(28.0f);
        return new float[]{fR, fR, fR, fR, 0.0f, 0.0f, 0.0f, 0.0f};
    }

    @Override // com.kugou.common.dialog8.a
    @Nullable
    public View getTargetView() {
        if (SwordSwitches.switches1 == null) {
            return null;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72443214460938L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return (View) swordProxyResultProxy0Arg.result;
        }
        return null;
    }

    @Override // com.kugou.common.dialog8.a
    public boolean isUseBlurDelegate() {
        if (SwordSwitches.switches1 == null) {
            return true;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72438919493641L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return true;
    }

    public final void k1(@NotNull w... newItems) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(newItems, this, 72258530864143L).isSupported) {
            kotlin.jvm.internal.k.g(newItems, "newItems");
            this.items = (w[]) Arrays.copyOf(newItems, newItems.length);
        }
    }

    public final long m1() {
        com.kugou.common.musicfees.mediastore.entity.e eVarE;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72348725178892L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        w wVar = this.standardQualityEntity;
        if (wVar == null || (eVarE = wVar.e()) == null) {
            return 0L;
        }
        return eVarE.x();
    }

    @NotNull
    public final String o1(@NotNull w qualityItemEntity) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(qualityItemEntity, this, 72447509428235L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(qualityItemEntity, "qualityItemEntity");
        String label = qualityItemEntity.f55754c;
        kotlin.jvm.internal.k.f(label, "label");
        if (kotlin.text.o.contains$default((CharSequence) label, (CharSequence) "云盘文件", false, 2, (Object) null)) {
            return "歌曲文件来源于你的本地上传";
        }
        if (qualityItemEntity.f55756e == SongQuality.QUALITY_SUPER.getType()) {
            return "高保真无损品质，听到最纯正的声音";
        }
        if (qualityItemEntity.f55756e == SongQuality.QUALITY_HIGHEST.getType()) {
            return "高频细节还原清晰细节";
        }
        SongQuality.QUALITY_STANDARD.getType();
        return "快捷清晰的音质";
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@NotNull View v11) {
        kotlin.jvm.internal.k.g(v11, "v");
        Object tag = v11.getTag();
        w wVar = null;
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        if (num != null) {
            int iIntValue = num.intValue();
            Integer num2 = (iIntValue < 0 || iIntValue >= this.items.length) ? null : num;
            if (num2 != null) {
                wVar = this.items[num2.intValue()];
            }
        }
        if (q1(num)) {
            return;
        }
        if (wVar != null) {
            T1(wVar.f55756e);
        }
        if (V0(wVar)) {
            return;
        }
        p1(wVar, num);
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(savedInstanceState, this, 72176926484492L).isSupported) {
            super.onCreate(savedInstanceState);
            this.inflater = LayoutInflater.from(getContext());
            setBackgroundType(4);
            setTitleView(a1());
            addBodyView(X0());
            getNegativeBtn().setVisibility(8);
            getmOptionArea().setVisibility(8);
            goneBottomDivider();
        }
    }

    public final void onEvent(@NotNull p8.o<?> event) {
        T t11;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 72421739623949L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            if (event.f163969a != 0 || (t11 = event.f163971c) == 0 || this.officialEffectList == null) {
                return;
            }
            kotlin.jvm.internal.k.e(t11, "null cannot be cast to non-null type com.kugou.android.app.eq.entity.ViperCurrAttribute");
            ViperCurrAttribute viperCurrAttribute = (ViperCurrAttribute) t11;
            List<ViperOfficialEffect> list = this.officialEffectList;
            kotlin.jvm.internal.k.d(list);
            for (ViperOfficialEffect viperOfficialEffect : list) {
                if (viperOfficialEffect.f37518p == viperCurrAttribute.h0()) {
                    viperOfficialEffect.f37515m = viperCurrAttribute.getState();
                    break;
                }
            }
            OfficialEffectGridAdapter officialEffectGridAdapter = this.effectAdapter;
            if (officialEffectGridAdapter != null) {
                officialEffectGridAdapter.E(this.officialEffectList);
            }
        }
    }

    public final void onEventMainThread(@NotNull SkinChangedEvent event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 72417444656652L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            q4.i(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.o
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.J1(this.f55738b);
                }
            });
        }
    }

    @Override // com.kugou.common.dialog.control.g, android.app.Dialog
    public void onStop() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 72314365440012L).isSupported) {
            d2();
            super.onStop();
        }
    }

    @Override // com.kugou.common.dialog.control.g, android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(hasFocus), this, 72310070472715L).isSupported) {
            super.onWindowFocusChanged(hasFocus);
            if (hasFocus) {
                Q1();
            } else {
                d2();
            }
        }
    }

    public final boolean r1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72340135244298L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        for (w wVar : this.items) {
            if (wVar.f55756e == SongQuality.QUALITY_HIFI_HIGH.getType()) {
                return true;
            }
        }
        return false;
    }

    public final boolean s1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72344430211595L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        for (w wVar : this.items) {
            if (wVar.f55756e == SongQuality.QUALITY_VIPER_MASTERTAPE.getType()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.kugou.common.dialog8.a, com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, android.app.Dialog
    public void show() {
        this.liyinTabSelectionChanged = false;
        final int i11 = this.liyinTabShowVersion + 1;
        this.liyinTabShowVersion = i11;
        d2();
        R1();
        super.show();
        P = new WeakReference<>(this);
        try {
            EventBus.getDefault().unregister(this);
        } catch (Exception unused) {
        }
        EventBus.getDefault().register(this.mContext.getClassLoader(), QualityAndEffectDialog.class.getName(), this);
        U0();
        g2(true);
        S1();
        if (isShowing() && SimpleConfigHandler.INSTANCE.isShowEffectTab()) {
            final long jV0 = hx.a.V0();
            d2.e().b(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.n
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.Y1(i11, this, jV0);
                }
            });
        }
    }

    public final void updateSkin() {
        if (this.hireTv != null && this.qualityTipsTv != null) {
            if (d10.d.E()) {
                TextView textView = this.hireTv;
                if (textView != null) {
                    textView.setTextColor(-9541);
                }
                TextView textView2 = this.qualityTipsTv;
                if (textView2 != null) {
                    textView2.setTextColor(-9541);
                }
            } else {
                TextView textView3 = this.hireTv;
                if (textView3 != null) {
                    textView3.setTextColor(-9356516);
                }
                TextView textView4 = this.qualityTipsTv;
                if (textView4 != null) {
                    textView4.setTextColor(-9356516);
                }
            }
        }
        int color = d10.d.E() ? Color.parseColor("#12B3B3B3") : -1;
        View view = this.mVipBarLayout;
        if (view != null) {
            view.setBackgroundColor(color);
        }
        OfficialEffectGridAdapter officialEffectGridAdapter = this.effectAdapter;
        if (officialEffectGridAdapter != null) {
            officialEffectGridAdapter.notifyDataSetChanged();
        }
    }

    public final void onEventMainThread(@Nullable s8.m event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 72426034591246L).isSupported) {
            q4.i(new Runnable() { // from class: com.kugou.android.app.player.domain.qualitysel.m
                @Override // java.lang.Runnable
                public final void run() {
                    QualityAndEffectDialog.K1(this.f55734b);
                }
            });
        }
    }
}
