package com.kugou.android.app.player.dialog.styleb;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.byazt.ol.TTDownloadField;
import com.kugou.android.app.config.KGConfigKeys;
import com.kugou.android.app.eq.utils.EQFunctionUtil;
import com.kugou.android.app.l0;
import com.kugou.android.app.listentogether.record.t;
import com.kugou.android.app.player.cover.util.MultiCoverUtil;
import com.kugou.android.app.player.dialog.ISongMoreMenu;
import com.kugou.android.app.player.dialog.menu.MenuAction;
import com.kugou.android.app.player.dialog.menu.MenuItemAdapter;
import com.kugou.android.app.player.entity.FreeLinkInfo;
import com.kugou.android.app.player.presenter.IYoungPlayerPresenter;
import com.kugou.android.app.player.subview.base.IProvider;
import com.kugou.android.app.player.utils.x;
import com.kugou.android.app.player.utils.y;
import com.kugou.android.common.delegate.PadUIKit;
import com.kugou.android.common.utils.KGSystemUtil;
import com.kugou.android.common.utils.o;
import com.kugou.android.musiccloud.MusicCloudManager;
import com.kugou.android.musiccloud.bean.MusicCloudFile;
import com.kugou.android.ringtone.abconfig.RingToneABConfigHandle;
import com.kugou.android.tmeab.SimpleConfigHandler;
import com.kugou.common.R;
import com.kugou.common.app.KGCommonApplication;
import com.kugou.common.base.AbsFrameworkActivity;
import com.kugou.common.base.login.LoginEvent;
import com.kugou.common.base.login.LoginEventAnnotation;
import com.kugou.common.base.login.LoginEventDispatcher;
import com.kugou.common.constant.PlayerType;
import com.kugou.common.dialog8.ListMoreDialog;
import com.kugou.common.entity.SongQuality;
import com.kugou.common.filemanager.entity.KGFile;
import com.kugou.common.setting.CommonSettingPrefs;
import com.kugou.common.setting.DefaultPrefs;
import com.kugou.common.statistics.easytrace.task.p;
import com.kugou.common.statistics.easytrace.util.YoungTraceUtil;
import com.kugou.common.useraccount.entity.p0;
import com.kugou.common.useraccount.entity.z;
import com.kugou.common.utils.AsynQueryKubiBuyedUtil;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.f4;
import com.kugou.common.widget.ViewUtils;
import com.kugou.common.widget.base.NavigationBarStyle;
import com.kugou.common.widget.recyclerview.KGRecyclerView;
import com.kugou.common.widget.roundedimageview.RoundedImageView;
import com.kugou.framework.database.channel.entity.ChannelCommentHelper;
import com.kugou.framework.database.contribution.entity.ContributionEntity;
import com.kugou.framework.musicfees.d1;
import com.kugou.framework.musicfees.f0;
import com.kugou.framework.musicfees.feefront.FeeFrontInterceptDialogEntity;
import com.kugou.framework.musicfees.feefront.FeeFrontInterceptDialogUtils;
import com.kugou.framework.musicfees.utils.MusicPkgFeeUtilsV3;
import com.kugou.framework.scan.ScanUtil;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.ipc.iservice.musicalarm.KgAlarmLoopManager;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.YoungSettingPrefs;
import com.qq.e.tg.playable.TADPlayableActionName;
import com.tencent.ams.mosaic.MosaicEvent;
import com.tencent.kuikly.core.render.android.p001const.KRViewConst;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.rdelivery.net.BaseProto;
import com.tencentmusic.ad.adapter.common.stat.MadReportEvent;
import de.greenrobot.event.EventBus;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.Observable;
import rx.Subscription;
import rx.android.schedulers.AndroidSchedulers;
import rx.functions.Action1;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0002Ö\u0001\b&\u0018\u00002\u00020\u00012\u00020\u0002B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u000eJ\u001f\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\u00162\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\fH\u0002¢\u0006\u0004\b!\u0010\u000eJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\fH\u0002¢\u0006\u0004\b&\u0010\u000eJ\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010\u000eJ\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010\u000eJ\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u000eJ\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u000eJ\u000f\u0010+\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010\u000eJ\u000f\u0010,\u001a\u00020\fH\u0002¢\u0006\u0004\b,\u0010\u000eJ\u000f\u0010-\u001a\u00020\fH\u0002¢\u0006\u0004\b-\u0010\u000eJ\u000f\u0010.\u001a\u00020\fH\u0002¢\u0006\u0004\b.\u0010\u000eJ\u0017\u00100\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u0007H\u0002¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\f2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J+\u0010:\u001a\u00020\f2\u0006\u00106\u001a\u00020\u00072\u0006\u00107\u001a\u00020\u00162\n\b\u0002\u00109\u001a\u0004\u0018\u000108H\u0002¢\u0006\u0004\b:\u0010;J)\u0010>\u001a\u00020\f2\u0006\u00106\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u00072\b\u0010=\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\fH\u0002¢\u0006\u0004\b@\u0010\u000eJ\u0015\u0010C\u001a\b\u0012\u0004\u0012\u00020B0AH&¢\u0006\u0004\bC\u0010DJ\u000f\u0010E\u001a\u00020\fH\u0016¢\u0006\u0004\bE\u0010\u000eJ\u000f\u0010F\u001a\u000202H\u0014¢\u0006\u0004\bF\u0010GJ\u0017\u0010I\u001a\u00020\f2\u0006\u0010H\u001a\u00020\u0007H\u0016¢\u0006\u0004\bI\u00101J\u000f\u0010J\u001a\u00020\fH\u0004¢\u0006\u0004\bJ\u0010\u000eJ\u000f\u0010K\u001a\u00020\fH\u0004¢\u0006\u0004\bK\u0010\u000eJ\u0017\u0010N\u001a\u00020\f2\b\u0010M\u001a\u0004\u0018\u00010L¢\u0006\u0004\bN\u0010OJ\u0017\u0010N\u001a\u00020\f2\b\u0010M\u001a\u0004\u0018\u00010P¢\u0006\u0004\bN\u0010QJ\u0017\u0010N\u001a\u00020\f2\b\u0010M\u001a\u0004\u0018\u00010R¢\u0006\u0004\bN\u0010SJ\u0015\u0010N\u001a\u00020\f2\u0006\u0010M\u001a\u00020T¢\u0006\u0004\bN\u0010UJ\u000f\u0010V\u001a\u00020\fH\u0007¢\u0006\u0004\bV\u0010\u000eJ\u000f\u0010W\u001a\u000202H\u0014¢\u0006\u0004\bW\u0010GJ\u0019\u0010Y\u001a\u00020\f2\b\u0010X\u001a\u0004\u0018\u00010BH\u0014¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\fH\u0016¢\u0006\u0004\b[\u0010\u000eJ\u0017\u0010]\u001a\u00020\f2\u0006\u0010\\\u001a\u00020\u0007H\u0016¢\u0006\u0004\b]\u00101J\u000f\u0010^\u001a\u000202H\u0016¢\u0006\u0004\b^\u0010GJ\u000f\u0010_\u001a\u00020\fH\u0016¢\u0006\u0004\b_\u0010\u000eJ\u000f\u0010`\u001a\u00020\fH\u0016¢\u0006\u0004\b`\u0010\u000eJ\u000f\u0010a\u001a\u00020\fH\u0004¢\u0006\u0004\ba\u0010\u000eJ\u000f\u0010b\u001a\u00020\fH\u0014¢\u0006\u0004\bb\u0010\u000eJ\u000f\u0010c\u001a\u00020\fH\u0004¢\u0006\u0004\bc\u0010\u000eJ\u000f\u0010d\u001a\u00020\u0007H\u0014¢\u0006\u0004\bd\u0010eJ\u000f\u0010f\u001a\u00020\fH&¢\u0006\u0004\bf\u0010\u000eJ\u000f\u0010g\u001a\u00020\fH\u0016¢\u0006\u0004\bg\u0010\u000eJ\u000f\u0010i\u001a\u00020hH\u0014¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\f2\u0006\u0010k\u001a\u000202H\u0016¢\u0006\u0004\bl\u00105J\u0019\u0010n\u001a\u00020\f2\b\u0010m\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\bn\u0010oJ\u000f\u0010p\u001a\u00020\fH\u0016¢\u0006\u0004\bp\u0010\u000eJ\u000f\u0010q\u001a\u00020\fH\u0014¢\u0006\u0004\bq\u0010\u000eJ\u000f\u0010r\u001a\u00020\fH\u0004¢\u0006\u0004\br\u0010\u000eJ\u000f\u0010s\u001a\u00020\fH\u0004¢\u0006\u0004\bs\u0010\u000eJ\u000f\u0010t\u001a\u00020\fH\u0016¢\u0006\u0004\bt\u0010\u000eJ\u001d\u0010>\u001a\u00020\f2\u0006\u00106\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0007¢\u0006\u0004\b>\u0010uJ\u001f\u0010w\u001a\u00020\f2\u0006\u00106\u001a\u00020\u00072\u0006\u0010v\u001a\u000202H\u0004¢\u0006\u0004\bw\u0010xJ\u000f\u0010y\u001a\u00020\u0007H\u0014¢\u0006\u0004\by\u0010eJ\u0011\u0010{\u001a\u0004\u0018\u00010zH\u0014¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\u0007H\u0014¢\u0006\u0004\b}\u0010eJ\u000f\u0010~\u001a\u00020\u0007H\u0014¢\u0006\u0004\b~\u0010eJ#\u0010\u0081\u0001\u001a\u0002022\u0006\u0010\u007f\u001a\u00020\u00072\u0007\u0010M\u001a\u00030\u0080\u0001H\u0016¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001c\u0010\u0085\u0001\u001a\u00020\f2\b\u0010\u0084\u0001\u001a\u00030\u0083\u0001H\u0014¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001R'\u0010\u0006\u001a\u00020\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b\u0006\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0019\u0010\b\u001a\u00020\u00078\u0006¢\u0006\u000e\n\u0005\b\b\u0010\u008c\u0001\u001a\u0005\b\u008d\u0001\u0010eR\u0019\u0010\t\u001a\u00020\u00078\u0006¢\u0006\u000e\n\u0005\b\t\u0010\u008c\u0001\u001a\u0005\b\u008e\u0001\u0010eR\u001a\u0010\u0090\u0001\u001a\u00030\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R,\u0010\u0093\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R,\u0010\u009a\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009a\u0001\u0010\u009b\u0001\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001\"\u0006\b\u009e\u0001\u0010\u009f\u0001R,\u0010 \u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b \u0001\u0010\u009b\u0001\u001a\u0006\b¡\u0001\u0010\u009d\u0001\"\u0006\b¢\u0001\u0010\u009f\u0001R,\u0010£\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b£\u0001\u0010\u009b\u0001\u001a\u0006\b¤\u0001\u0010\u009d\u0001\"\u0006\b¥\u0001\u0010\u009f\u0001R,\u0010¦\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b¦\u0001\u0010\u009b\u0001\u001a\u0006\b§\u0001\u0010\u009d\u0001\"\u0006\b¨\u0001\u0010\u009f\u0001R,\u0010©\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b©\u0001\u0010\u009b\u0001\u001a\u0006\bª\u0001\u0010\u009d\u0001\"\u0006\b«\u0001\u0010\u009f\u0001R\u001a\u0010\u00ad\u0001\u001a\u00030¬\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u00ad\u0001\u0010®\u0001R\u001c\u0010¯\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¯\u0001\u0010\u0094\u0001R\u001c\u0010°\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010\u0094\u0001R\u001c\u0010±\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b±\u0001\u0010\u0094\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b²\u0001\u0010\u009b\u0001R\u001c\u0010³\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010\u0094\u0001R\u001c\u0010´\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010\u0094\u0001R\u001c\u0010¶\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010·\u0001R\u001c\u0010¸\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010\u009b\u0001R\u001c\u0010¹\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¹\u0001\u0010\u0094\u0001R\u001c\u0010»\u0001\u001a\u0005\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b»\u0001\u0010¼\u0001R\u001c\u0010½\u0001\u001a\u0005\u0018\u00010º\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¼\u0001R\u001c\u0010¾\u0001\u001a\u0005\u0018\u00010\u0099\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010\u009b\u0001R\u001c\u0010À\u0001\u001a\u0005\u0018\u00010¿\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÀ\u0001\u0010Á\u0001R\u001c\u0010Â\u0001\u001a\u0005\u0018\u00010µ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010·\u0001R'\u0010Ã\u0001\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0006\bÃ\u0001\u0010\u008c\u0001\u001a\u0005\bÄ\u0001\u0010e\"\u0005\bÅ\u0001\u00101R\u001c\u0010Ç\u0001\u001a\u0005\u0018\u00010Æ\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÇ\u0001\u0010È\u0001R!\u0010Î\u0001\u001a\u00030É\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÊ\u0001\u0010Ë\u0001\u001a\u0006\bÌ\u0001\u0010Í\u0001R\u0018\u0010Ð\u0001\u001a\u00030Ï\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÐ\u0001\u0010Ñ\u0001R\u0018\u0010Ó\u0001\u001a\u00030Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ô\u0001R\u0018\u0010Õ\u0001\u001a\u00030Ò\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÕ\u0001\u0010Ô\u0001R\u0018\u0010×\u0001\u001a\u00030Ö\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b×\u0001\u0010Ø\u0001R\u0017\u0010Ù\u0001\u001a\u00020\u00078\u0002X\u0082D¢\u0006\b\n\u0006\bÙ\u0001\u0010\u008c\u0001R\u001c\u0010Û\u0001\u001a\u0005\u0018\u00010Ú\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001¨\u0006Ý\u0001"}, d2 = {"Lcom/kugou/android/app/player/dialog/styleb/BaseMoreMenuDialogNew;", "Lcom/kugou/common/dialog/control/g;", "Lcom/kugou/android/app/player/dialog/ISongMoreMenu;", "Landroid/content/Context;", "context", "Lcom/kugou/android/app/player/subview/base/IProvider;", "provider", "", "headerLayoutId", "itemLayoutId", "<init>", "(Landroid/content/Context;Lcom/kugou/android/app/player/subview/base/IProvider;II)V", "Lkotlin/i;", "refreshVipText", "()V", "", "mixid", "queryKubiBuyedInfo", "(Ljava/lang/Long;)V", "cancelKubiBuyedInfoSubscription", "Lcom/kugou/common/musicfees/mediastore/entity/e;", "goods", "", "isBuyed", "setupAlbumClickListener", "(Lcom/kugou/common/musicfees/mediastore/entity/e;Ljava/lang/String;)V", "url", "setHreffromSource", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/kugou/common/entity/SongQuality;", "songQuality", "getVipTextBySongQuality", "(Lcom/kugou/common/entity/SongQuality;)Ljava/lang/String;", "checkScroll", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "configWindow", "(Landroid/app/Activity;)V", "refreshSingleBuyStatus", "refreshLisTogetherBg", "refreshViperStatus", "refreshPlaySpeedStatus", "processQualityStatus", "processPlayerTypeStatus", "barrageViewRefresh", "updateLandPlayer", "handleVolumeChanged", "offset", "handleVolumeKey", "(I)V", "", "fromSeekDrag", "refreshVolumeInfo", "(Z)V", "actionType", "subText", "", "extData", "notifySubText", "(ILjava/lang/String;Ljava/lang/Object;)V", "status", "titleText", "notifySwitchStatus", "(IILjava/lang/String;)V", "setupProgressDrawable", "", "Lcom/kugou/android/app/player/dialog/menu/MenuAction;", "getMenuActionList", "()Ljava/util/List;", "refreshVipTitleView", "customBgDialog", "()Z", "layoutResID", "setContentView", "refreshAdapter", "onInitView", "Lcom/kugou/common/useraccount/entity/z;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "(Lcom/kugou/common/useraccount/entity/z;)V", "Lcom/kugou/common/useraccount/entity/p0;", "(Lcom/kugou/common/useraccount/entity/p0;)V", "Lcom/kugou/framework/musicfees/feestrengthen/g;", "(Lcom/kugou/framework/musicfees/feestrengthen/g;)V", "Lnf/b;", "(Lnf/b;)V", "onLogin", "needTraceExpose", "menu", "onMenuExpose", "(Lcom/kugou/android/app/player/dialog/menu/MenuAction;)V", "switchMenu", "distance", "autoScroll", "isDisplayed", MadReportEvent.ACTION_SHOW, "dismiss", "refreshSongInfo", "refreshMultiCoverStatus", "refreshLisTogetherUserHead", "getDefaultOtherRes", "()I", "refreshBackground", "onSkinAllChanged", "Lcom/kugou/common/widget/base/NavigationBarStyle;", "navigationBarStyle", "()Lcom/kugou/common/widget/base/NavigationBarStyle;", MosaicEvent.KEY_EVENT_HAS_FOCUS, "onWindowFocusChanged", BaseProto.SystemBizConfigContent.KEY_TAB, "sendMenuFunBI", "(Ljava/lang/String;)V", "onMetaDataChanged", "onDialogShown", "updatePersonalConfig", "updateBulletIv", "onDestroy", "(II)V", "isNew", "notifyNewFlag", "(IZ)V", "getVolumeSeekBarHeight", "Landroid/graphics/drawable/Drawable;", "getVolumeSeekBarThumb", "()Landroid/graphics/drawable/Drawable;", "getVolumeSeekBarColor", "getLisLisTogetherColor", "keyCode", "Landroid/view/KeyEvent;", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "Landroid/content/res/Configuration;", "config", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Lcom/kugou/android/app/player/subview/base/IProvider;", "getProvider", "()Lcom/kugou/android/app/player/subview/base/IProvider;", "setProvider", "(Lcom/kugou/android/app/player/subview/base/IProvider;)V", "I", "getHeaderLayoutId", "getItemLayoutId", "Lcom/kugou/android/app/player/presenter/IYoungPlayerPresenter;", "iYoungPlayerPresenter", "Lcom/kugou/android/app/player/presenter/IYoungPlayerPresenter;", "Landroid/view/View;", "parentView", "Landroid/view/View;", "getParentView", "()Landroid/view/View;", "setParentView", "(Landroid/view/View;)V", "Landroid/widget/TextView;", "trackView", "Landroid/widget/TextView;", "getTrackView", "()Landroid/widget/TextView;", "setTrackView", "(Landroid/widget/TextView;)V", "getVipButton", "getGetVipButton", "setGetVipButton", "vipTipTv", "getVipTipTv", "setVipTipTv", "getAlbumButton", "getGetAlbumButton", "setGetAlbumButton", "digitalAlbumTag", "getDigitalAlbumTag", "setDigitalAlbumTag", "Lcom/kugou/common/widget/recyclerview/KGRecyclerView;", "recycleView", "Lcom/kugou/common/widget/recyclerview/KGRecyclerView;", "downloadView", "addToListView", "songEffectView", "songEffectSubTextView", "songEffectNewView", "clockCardView", "Landroid/widget/ImageView;", "clockCardImageView", "Landroid/widget/ImageView;", "clockCardTextView", "listenTogetherView", "Lcom/kugou/common/widget/roundedimageview/RoundedImageView;", "listenTogetherUserHead", "Lcom/kugou/common/widget/roundedimageview/RoundedImageView;", "listenTogetherAdd", "listenTogetherTitle", "Landroid/widget/SeekBar;", "volumeSeekBar", "Landroid/widget/SeekBar;", "volumeIcon", "scrollOffset", "getScrollOffset", "setScrollOffset", "Lrx/Subscription;", "kubiBuyedInfoSubscription", "Lrx/Subscription;", "Lcom/kugou/android/app/player/dialog/menu/MenuItemAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "getAdapter", "()Lcom/kugou/android/app/player/dialog/menu/MenuItemAdapter;", "adapter", "Lcom/kugou/framework/service/ipc/iservice/musicalarm/KgAlarmLoopManager$onTextChangeListener;", "timeEndTextChangeListener", "Lcom/kugou/framework/service/ipc/iservice/musicalarm/KgAlarmLoopManager$onTextChangeListener;", "Landroid/view/View$OnClickListener;", "muteClickListener", "Landroid/view/View$OnClickListener;", "clickListener", "com/kugou/android/app/player/dialog/styleb/BaseMoreMenuDialogNew$volumeChangeListener$1", "volumeChangeListener", "Lcom/kugou/android/app/player/dialog/styleb/BaseMoreMenuDialogNew$volumeChangeListener$1;", "volumeValueScale", "Lcom/kugou/android/app/player/drawable/h;", "progressDrawable", "Lcom/kugou/android/app/player/drawable/h;", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class BaseMoreMenuDialogNew extends com.kugou.common.dialog.control.g implements ISongMoreMenu {

    /* JADX INFO: renamed from: adapter$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy adapter;

    @Nullable
    private View addToListView;

    @NotNull
    private final View.OnClickListener clickListener;

    @Nullable
    private ImageView clockCardImageView;

    @Nullable
    private TextView clockCardTextView;

    @Nullable
    private View clockCardView;

    @Nullable
    private TextView digitalAlbumTag;

    @Nullable
    private View downloadView;

    @Nullable
    private TextView getAlbumButton;

    @Nullable
    private TextView getVipButton;
    private final int headerLayoutId;

    @NotNull
    private IYoungPlayerPresenter iYoungPlayerPresenter;
    private final int itemLayoutId;

    @Nullable
    private Subscription kubiBuyedInfoSubscription;

    @Nullable
    private RoundedImageView listenTogetherAdd;

    @Nullable
    private TextView listenTogetherTitle;

    @Nullable
    private RoundedImageView listenTogetherUserHead;

    @Nullable
    private View listenTogetherView;

    @NotNull
    private final View.OnClickListener muteClickListener;

    @Nullable
    private View parentView;

    @Nullable
    private com.kugou.android.app.player.drawable.h progressDrawable;

    @NotNull
    private IProvider provider;
    private KGRecyclerView recycleView;
    private int scrollOffset;

    @Nullable
    private View songEffectNewView;

    @Nullable
    private TextView songEffectSubTextView;

    @Nullable
    private View songEffectView;

    @NotNull
    private final KgAlarmLoopManager.onTextChangeListener timeEndTextChangeListener;

    @Nullable
    private TextView trackView;

    @Nullable
    private TextView vipTipTv;

    @NotNull
    private final BaseMoreMenuDialogNew$volumeChangeListener$1 volumeChangeListener;

    @Nullable
    private ImageView volumeIcon;

    @Nullable
    private SeekBar volumeSeekBar;
    private final int volumeValueScale;

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SongQuality.values().length];
            try {
                iArr[SongQuality.QUALITY_LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SongQuality.QUALITY_HIGHEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SongQuality.QUALITY_SUPER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SongQuality.QUALITY_HIFI_HIGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[SongQuality.QUALITY_VIPER_MASTERTAPE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.kugou.android.app.player.dialog.styleb.BaseMoreMenuDialogNew$volumeChangeListener$1] */
    public BaseMoreMenuDialogNew(@NotNull final Context context, @NotNull IProvider provider, int i11, int i12) {
        super(context, R.style.BottomDialogTheme);
        kotlin.jvm.internal.k.g(context, "context");
        kotlin.jvm.internal.k.g(provider, "provider");
        this.provider = provider;
        this.headerLayoutId = i11;
        this.itemLayoutId = i12;
        this.iYoungPlayerPresenter = new sf.b();
        this.scrollOffset = -1;
        this.adapter = LazyKt.lazy(new Function0() { // from class: com.kugou.android.app.player.dialog.styleb.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BaseMoreMenuDialogNew.adapter_delegate$lambda$0(this.f54752b);
            }
        });
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.kugou.android.app.player.dialog.styleb.i
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                BaseMoreMenuDialogNew._init_$lambda$1(this.f54753b, dialogInterface);
            }
        });
        setOnShowListener(new DialogInterface.OnShowListener() { // from class: com.kugou.android.app.player.dialog.styleb.j
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                BaseMoreMenuDialogNew._init_$lambda$3(this.f54754b, dialogInterface);
            }
        });
        this.timeEndTextChangeListener = new KgAlarmLoopManager.onTextChangeListener() { // from class: com.kugou.android.app.player.dialog.styleb.k
            @Override // com.kugou.framework.service.ipc.iservice.musicalarm.KgAlarmLoopManager.onTextChangeListener
            public final void a(String str) {
                BaseMoreMenuDialogNew.timeEndTextChangeListener$lambda$12(this.f54755a, str);
            }
        };
        this.muteClickListener = new View.OnClickListener() { // from class: com.kugou.android.app.player.dialog.styleb.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseMoreMenuDialogNew.muteClickListener$lambda$15(context, this, view);
            }
        };
        this.clickListener = new View.OnClickListener() { // from class: com.kugou.android.app.player.dialog.styleb.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BaseMoreMenuDialogNew.clickListener$lambda$17(this.f54758b, view);
            }
        };
        this.volumeChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.kugou.android.app.player.dialog.styleb.BaseMoreMenuDialogNew$volumeChangeListener$1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                if ((SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(seekBar, Integer.valueOf(progress), Boolean.valueOf(fromUser), this, 74427489381384L).isSupported) && fromUser) {
                    this.this$0.handleVolumeChanged();
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                if (SwordSwitches.switches1 != null) {
                    boolean z11 = SwordProxy.proxy1Arg(seekBar, this, 74431784348681L).isSupported;
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                if (SwordSwitches.switches1 != null) {
                    boolean z11 = SwordProxy.proxy1Arg(seekBar, this, 74436079315978L).isSupported;
                }
            }
        };
        this.volumeValueScale = 100;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(BaseMoreMenuDialogNew baseMoreMenuDialogNew, DialogInterface dialogInterface) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(baseMoreMenuDialogNew, dialogInterface, null, 74294345393161L).isSupported) {
            KgAlarmLoopManager.q().u(baseMoreMenuDialogNew.timeEndTextChangeListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$3(final BaseMoreMenuDialogNew baseMoreMenuDialogNew, DialogInterface dialogInterface) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(baseMoreMenuDialogNew, dialogInterface, null, 74302935327755L).isSupported) {
            baseMoreMenuDialogNew.refreshSongInfo();
            View view = baseMoreMenuDialogNew.parentView;
            if (view != null) {
                view.post(new Runnable() { // from class: com.kugou.android.app.player.dialog.styleb.d
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseMoreMenuDialogNew.lambda$3$lambda$2(this.f54746b);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MenuItemAdapter adapter_delegate$lambda$0(BaseMoreMenuDialogNew baseMoreMenuDialogNew) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(baseMoreMenuDialogNew, null, 74290050425864L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (MenuItemAdapter) swordProxyResultProxy1Arg.result;
            }
        }
        return new MenuItemAdapter(baseMoreMenuDialogNew.clickListener, baseMoreMenuDialogNew.itemLayoutId, baseMoreMenuDialogNew.customBgDialog());
    }

    private final void barrageViewRefresh() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74217035980303L).isSupported) {
            if (com.kugou.framework.setting.operator.a.e()) {
                notifySwitchStatus(26, 1, "弹幕已开");
            } else {
                notifySwitchStatus(26, 0, "弹幕已关");
            }
        }
    }

    private final void cancelKubiBuyedInfoSubscription() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74058122188298L).isSupported) {
            Subscription subscription = this.kubiBuyedInfoSubscription;
            if (subscription != null) {
                subscription.unsubscribe();
            }
            this.kubiBuyedInfoSubscription = null;
        }
    }

    private final void checkScroll() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74075302057486L).isSupported) && this.scrollOffset > 0) {
            KGRecyclerView kGRecyclerView = this.recycleView;
            if (kGRecyclerView == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView = null;
            }
            kGRecyclerView.smoothScrollBy(0, this.scrollOffset);
            this.scrollOffset = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void clickListener$lambda$17(BaseMoreMenuDialogNew baseMoreMenuDialogNew, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(baseMoreMenuDialogNew, view, null, 74341590033932L).isSupported) {
            baseMoreMenuDialogNew.dismiss();
            Object tag = view.getTag(R.id.tag_bind_data_2);
            if (tag instanceof MenuAction) {
                MenuAction menuAction = (MenuAction) tag;
                baseMoreMenuDialogNew.iYoungPlayerPresenter.a(menuAction.getActionType(), baseMoreMenuDialogNew.provider);
                if (menuAction.getActionType() == 4) {
                    baseMoreMenuDialogNew.sendMenuFunBI("倍速播放");
                }
                if (menuAction.getActionType() == 11) {
                    String str = kotlin.jvm.internal.k.b(menuAction.getExtData(), Boolean.TRUE) ? "1" : "0";
                    p pVar = new p(12821352, "click");
                    KGMusicWrapper kGMusicWrapperJ0 = baseMoreMenuDialogNew.provider.j0();
                    com.kugou.common.statistics.tool.m.g(pVar.i(kGMusicWrapperJ0 != null ? Long.valueOf(kGMusicWrapperJ0.getMixId()).toString() : null).v(ChannelCommentHelper.INSTANCE.getTzid(baseMoreMenuDialogNew.provider.l0())).n(str));
                }
            }
        }
    }

    private final void configWindow(Activity activity) {
        int i11;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(activity, this, 74126841666058L).isSupported) {
            Object systemService = activity.getSystemService("window");
            kotlin.jvm.internal.k.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            int[] iArr = {windowManager.getDefaultDisplay().getWidth(), windowManager.getDefaultDisplay().getHeight()};
            int[] iArrE2 = SystemUtils.e2(KGCommonApplication.getContext());
            if (iArrE2 == null || iArrE2[0] <= 0 || iArrE2[1] <= 0) {
                iArrE2 = iArr;
            }
            int i12 = iArr[0];
            if (i12 <= 0 || (i11 = iArrE2[0]) <= 0 || i12 / i11 > 0.8d) {
                iArr = iArrE2;
            }
            int i13 = iArr[0];
            float f11 = iArr[1] * 0.65f;
            Window window = getWindow();
            if (window != null) {
                window.getDecorView().setPadding(0, 0, 0, 0);
                WindowManager.LayoutParams attributes = window.getAttributes();
                attributes.width = i13;
                attributes.height = (int) f11;
                window.setAttributes(attributes);
                window.setGravity(80);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final MenuItemAdapter getAdapter() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74040942318606L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (MenuItemAdapter) swordProxyResultProxy0Arg.result;
            }
        }
        return (MenuItemAdapter) this.adapter.getValue();
    }

    private final String getVipTextBySongQuality(SongQuality songQuality) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(songQuality, this, 74071007090189L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        String vipTextBySongQuality = ListMoreDialog.getVipTextBySongQuality(songQuality);
        kotlin.jvm.internal.k.f(vipTextBySongQuality, "getVipTextBySongQuality(...)");
        return vipTextBySongQuality;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleVolumeChanged() {
        SeekBar seekBar;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74234215849995L).isSupported) && (seekBar = this.volumeSeekBar) != null) {
            int iMin = Math.min(y.s(seekBar.getContext()) * this.volumeValueScale, Math.max(0, seekBar.getProgress()));
            int i11 = iMin / this.volumeValueScale;
            if (i11 == 0 && iMin != 0) {
                i11 = 1;
            }
            o.B0(i11);
            refreshVolumeInfo(true);
        }
    }

    private final void handleVolumeKey(int offset) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(offset), this, 74238510817292L).isSupported) {
            int iQ = (y.q(getContext()) + offset) * this.volumeValueScale;
            SeekBar seekBar = this.volumeSeekBar;
            if (seekBar != null) {
                o.B0(Math.min(y.s(seekBar.getContext()) * this.volumeValueScale, Math.max(0, iQ)) / this.volumeValueScale);
                refreshVolumeInfo(false);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lambda$3$lambda$2(BaseMoreMenuDialogNew baseMoreMenuDialogNew) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(baseMoreMenuDialogNew, null, 74298640360458L).isSupported) {
            baseMoreMenuDialogNew.onDialogShown();
            baseMoreMenuDialogNew.checkScroll();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void muteClickListener$lambda$15(Context context, BaseMoreMenuDialogNew baseMoreMenuDialogNew, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(context, baseMoreMenuDialogNew, view, null, 74337295066635L).isSupported) {
            int iQ = y.q(context);
            if (iQ > 0) {
                CommonSettingPrefs.Q0().j6(iQ);
                o.B0(0);
                baseMoreMenuDialogNew.refreshVolumeInfo(false);
            } else {
                o.B0(Math.min(y.s(context), Math.max(0, CommonSettingPrefs.Q0().j1())));
                baseMoreMenuDialogNew.refreshVolumeInfo(false);
            }
        }
    }

    private final void notifySubText(int actionType, String subText, Object extData) {
        Pair<Integer, MenuAction> pairFindMenuAction;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(Integer.valueOf(actionType), subText, extData, this, 74247100751886L).isSupported) && (pairFindMenuAction = getAdapter().findMenuAction(actionType)) != null) {
            pairFindMenuAction.getSecond().setSubText(subText);
            pairFindMenuAction.getSecond().setExtData(extData);
            getAdapter().notifyItemChanged(pairFindMenuAction.getFirst().intValue() + 1);
        }
    }

    static /* synthetic */ void notifySubText$default(BaseMoreMenuDialogNew baseMoreMenuDialogNew, int i11, String str, Object obj, int i12, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: notifySubText");
        }
        if ((i12 & 4) != 0) {
            obj = null;
        }
        baseMoreMenuDialogNew.notifySubText(i11, str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInitView$lambda$7(BaseMoreMenuDialogNew baseMoreMenuDialogNew, View view) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(baseMoreMenuDialogNew, view, null, 74320115196943L).isSupported) && SystemUtils.D(KGCommonApplication.getContext())) {
            if (!hx.a.b2()) {
                KGSystemUtil.startLoginFragment(baseMoreMenuDialogNew.getContext(), 0);
                baseMoreMenuDialogNew.dismiss();
                return;
            }
            KGMusicWrapper kGMusicWrapperJ0 = baseMoreMenuDialogNew.provider.j0();
            SongQuality songQualityH = kGMusicWrapperJ0 != null ? da0.d.h(kGMusicWrapperJ0) : null;
            boolean zN = MusicPkgFeeUtilsV3.n(kGMusicWrapperJ0 != null ? kGMusicWrapperJ0.x1() : null);
            if (!hx.a.E2() && !zN && songQualityH != null) {
                if (songQualityH == SongQuality.QUALITY_HIFI_HIGH) {
                    com.kugou.android.song25mode.f.o().L(FeeFrontInterceptDialogUtils.SOURCE.QUALITY, "quality");
                } else {
                    com.kugou.android.song25mode.f.o().L(FeeFrontInterceptDialogUtils.SOURCE.SQ, "quality");
                }
                baseMoreMenuDialogNew.dismiss();
                return;
            }
            if (hx.a.p2()) {
                if (songQualityH == SongQuality.QUALITY_HIFI_HIGH) {
                    com.kugou.android.song25mode.f.o().L(200006, "quality");
                } else {
                    com.kugou.android.song25mode.f.o().L(200007, "quality");
                }
                baseMoreMenuDialogNew.dismiss();
                return;
            }
            FeeFrontInterceptDialogEntity feeFrontInterceptDialogEntity = new FeeFrontInterceptDialogEntity();
            KGMusicWrapper kGMusicWrapperJ1 = baseMoreMenuDialogNew.provider.j0();
            feeFrontInterceptDialogEntity.p(kGMusicWrapperJ1 != null ? kGMusicWrapperJ1.getMixId() : 0L);
            feeFrontInterceptDialogEntity.n(162);
            feeFrontInterceptDialogEntity.s(com.kugou.framework.musicfees.feestrengthen.f.e(90121));
            FeeFrontInterceptDialogUtils.c(baseMoreMenuDialogNew.getContext(), d1.J(), feeFrontInterceptDialogEntity, "5");
            baseMoreMenuDialogNew.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onInitView$lambda$8(BaseMoreMenuDialogNew baseMoreMenuDialogNew) {
        KGRecyclerView kGRecyclerView = null;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(baseMoreMenuDialogNew, null, 74324410164744L).isSupported) {
            KGRecyclerView kGRecyclerView2 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView2 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView2 = null;
            }
            baseMoreMenuDialogNew.downloadView = kGRecyclerView2.findViewById(nl.i.kg_player_more_menu_download);
            KGRecyclerView kGRecyclerView3 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView3 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView3 = null;
            }
            baseMoreMenuDialogNew.addToListView = kGRecyclerView3.findViewById(nl.i.kg_player_more_menu_add_to_list);
            KGRecyclerView kGRecyclerView4 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView4 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView4 = null;
            }
            baseMoreMenuDialogNew.songEffectView = kGRecyclerView4.findViewById(nl.i.kg_player_more_menu_song_effect);
            KGRecyclerView kGRecyclerView5 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView5 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView5 = null;
            }
            baseMoreMenuDialogNew.songEffectSubTextView = (TextView) kGRecyclerView5.findViewById(nl.i.kg_player_more_menu_song_effect_icon_sub_text);
            KGRecyclerView kGRecyclerView6 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView6 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView6 = null;
            }
            baseMoreMenuDialogNew.songEffectNewView = kGRecyclerView6.findViewById(nl.i.kg_player_more_menu_song_effect_new);
            KGRecyclerView kGRecyclerView7 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView7 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView7 = null;
            }
            baseMoreMenuDialogNew.clockCardView = kGRecyclerView7.findViewById(nl.i.kg_player_more_clock_card);
            KGRecyclerView kGRecyclerView8 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView8 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView8 = null;
            }
            ImageView imageView = (ImageView) kGRecyclerView8.findViewById(nl.i.kg_player_more_clock_card_icon);
            baseMoreMenuDialogNew.clockCardImageView = imageView;
            if (imageView == null) {
                KGRecyclerView kGRecyclerView9 = baseMoreMenuDialogNew.recycleView;
                if (kGRecyclerView9 == null) {
                    kotlin.jvm.internal.k.y("recycleView");
                    kGRecyclerView9 = null;
                }
                baseMoreMenuDialogNew.clockCardImageView = (ImageView) kGRecyclerView9.findViewById(nl.i.kg_player_more_clock_card);
            }
            KGRecyclerView kGRecyclerView10 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView10 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView10 = null;
            }
            baseMoreMenuDialogNew.clockCardTextView = (TextView) kGRecyclerView10.findViewById(nl.i.kg_player_more_clock_card_text);
            boolean zIsRingToneMoreSwitchOpen = RingToneABConfigHandle.INSTANCE.isRingToneMoreSwitchOpen();
            if (zIsRingToneMoreSwitchOpen) {
                ImageView imageView2 = baseMoreMenuDialogNew.clockCardImageView;
                if (imageView2 != null) {
                    imageView2.setImageResource(nl.g.kg_player_s_more_ring_ic_3);
                }
                TextView textView = baseMoreMenuDialogNew.clockCardTextView;
                if (textView != null) {
                    KGRecyclerView kGRecyclerView11 = baseMoreMenuDialogNew.recycleView;
                    if (kGRecyclerView11 == null) {
                        kotlin.jvm.internal.k.y("recycleView");
                        kGRecyclerView11 = null;
                    }
                    textView.setText(kGRecyclerView11.getResources().getString(nl.n.young_setting_ringtone_text));
                }
            }
            KGRecyclerView kGRecyclerView12 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView12 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView12 = null;
            }
            baseMoreMenuDialogNew.listenTogetherView = kGRecyclerView12.findViewById(nl.i.kg_player_more_listen_together_place_holder);
            KGRecyclerView kGRecyclerView13 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView13 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView13 = null;
            }
            baseMoreMenuDialogNew.listenTogetherUserHead = (RoundedImageView) kGRecyclerView13.findViewById(nl.i.kg_player_more_listen_together_user_avatar);
            KGRecyclerView kGRecyclerView14 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView14 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView14 = null;
            }
            baseMoreMenuDialogNew.listenTogetherAdd = (RoundedImageView) kGRecyclerView14.findViewById(nl.i.kg_player_more_listen_together_other_avatar);
            KGRecyclerView kGRecyclerView15 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView15 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView15 = null;
            }
            baseMoreMenuDialogNew.listenTogetherTitle = (TextView) kGRecyclerView15.findViewById(nl.i.kg_player_more_listen_together_title);
            if (com.kugou.common.utils.p.f(false)) {
                y.u(baseMoreMenuDialogNew.listenTogetherView, baseMoreMenuDialogNew.listenTogetherUserHead, baseMoreMenuDialogNew.listenTogetherAdd, baseMoreMenuDialogNew.listenTogetherTitle);
            }
            KGRecyclerView kGRecyclerView16 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView16 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView16 = null;
            }
            SeekBar seekBar = (SeekBar) kGRecyclerView16.findViewById(nl.i.kg_player_song_volume_seek_bar);
            baseMoreMenuDialogNew.volumeSeekBar = seekBar;
            if (seekBar != null) {
                seekBar.setOnSeekBarChangeListener(baseMoreMenuDialogNew.volumeChangeListener);
            }
            KGRecyclerView kGRecyclerView17 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView17 == null) {
                kotlin.jvm.internal.k.y("recycleView");
            } else {
                kGRecyclerView = kGRecyclerView17;
            }
            baseMoreMenuDialogNew.volumeIcon = (ImageView) kGRecyclerView.findViewById(nl.i.volume_icon);
            View view = baseMoreMenuDialogNew.downloadView;
            if (view != null) {
                view.setTag(R.id.tag_bind_data_2, MenuAction.INSTANCE.createTinyLineItem(1, 0, ""));
            }
            View view2 = baseMoreMenuDialogNew.addToListView;
            if (view2 != null) {
                view2.setTag(R.id.tag_bind_data_2, MenuAction.INSTANCE.createTinyLineItem(7, 0, ""));
            }
            View view3 = baseMoreMenuDialogNew.songEffectView;
            if (view3 != null) {
                view3.setTag(R.id.tag_bind_data_2, MenuAction.INSTANCE.createTinyLineItem(3, 0, ""));
            }
            View view4 = baseMoreMenuDialogNew.clockCardView;
            if (view4 != null) {
                view4.setTag(R.id.tag_bind_data_2, MenuAction.INSTANCE.createTinyLineItem(zIsRingToneMoreSwitchOpen ? 5 : 20, 0, ""));
            }
            View view5 = baseMoreMenuDialogNew.listenTogetherView;
            if (view5 != null) {
                view5.setTag(R.id.tag_bind_data_2, MenuAction.INSTANCE.createTinyLineItem(21, 0, ""));
            }
            ViewUtils.b(baseMoreMenuDialogNew.clickListener, baseMoreMenuDialogNew.songEffectView, baseMoreMenuDialogNew.downloadView, baseMoreMenuDialogNew.addToListView, baseMoreMenuDialogNew.clockCardView, baseMoreMenuDialogNew.listenTogetherView);
            ViewUtils.b(baseMoreMenuDialogNew.muteClickListener, baseMoreMenuDialogNew.volumeIcon);
            baseMoreMenuDialogNew.setupProgressDrawable();
            baseMoreMenuDialogNew.refreshVolumeInfo(false);
            baseMoreMenuDialogNew.refreshLisTogetherUserHead();
            baseMoreMenuDialogNew.refreshLisTogetherBg();
            baseMoreMenuDialogNew.refreshViperStatus();
            baseMoreMenuDialogNew.refreshVipTitleView();
        }
    }

    private final void processPlayerTypeStatus() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74195561143818L).isSupported) {
            notifySubText$default(this, 16, PlayerType.INSTANCE.getPlayerTypeName(DefaultPrefs.R0().T1()), null, 4, null);
        }
    }

    private final void processQualityStatus() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74191266176521L).isSupported) {
            KGMusicWrapper kGMusicWrapperU0 = PlaybackServiceUtil.u0();
            if (MusicCloudManager.c6().jr(kGMusicWrapperU0, true)) {
                if (PlaybackServiceUtil.j3()) {
                    notifySubText$default(this, 11, "云盘", null, 4, null);
                    return;
                }
                if (kGMusicWrapperU0 != null && (kGMusicWrapperU0.getMixId() <= 0 || f0.U(kGMusicWrapperU0.E0()))) {
                    PlaybackServiceUtil.Z6(true);
                    notifySubText$default(this, 11, "云盘", null, 4, null);
                    return;
                }
                KGFile kGFileC1 = PlaybackServiceUtil.c1();
                if (kGFileC1 != null) {
                    MusicCloudFile musicCloudFileF8 = MusicCloudManager.c6().f8(kGMusicWrapperU0 != null ? kGMusicWrapperU0.getMixId() : 0L, kGFileC1.X());
                    if (musicCloudFileF8 != null) {
                        String fileHash = musicCloudFileF8.getFileHash();
                        if (!TextUtils.isEmpty(fileHash) && kGMusicWrapperU0 != null && kGMusicWrapperU0.p2() && kotlin.jvm.internal.k.b(fileHash, kGFileC1.X()) && !ScanUtil.L(kGFileC1, false)) {
                            PlaybackServiceUtil.Z6(true);
                            notifySubText$default(this, 11, "云盘", null, 4, null);
                            return;
                        }
                    }
                }
            }
            int iI0 = PlaybackServiceUtil.I0();
            if (iI0 == -1) {
                notifySubText$default(this, 11, "标准", null, 4, null);
                return;
            }
            SongQuality songQualityIntToSongQuality = SongQuality.intToSongQuality(iI0);
            int i11 = songQualityIntToSongQuality != null ? WhenMappings.$EnumSwitchMapping$0[songQualityIntToSongQuality.ordinal()] : -1;
            if (i11 == 1) {
                notifySubText$default(this, 11, "流畅", null, 4, null);
                return;
            }
            if (i11 == 2) {
                notifySubText$default(this, 11, "高品", null, 4, null);
                return;
            }
            if (i11 == 3) {
                notifySubText$default(this, 11, "无损", null, 4, null);
                return;
            }
            if (i11 == 4) {
                String strD = da0.m.d();
                kotlin.jvm.internal.k.f(strD, "getHiresStr(...)");
                notifySubText$default(this, 11, strD, null, 4, null);
            } else {
                if (i11 != 5) {
                    notifySubText$default(this, 11, "标准", null, 4, null);
                    return;
                }
                String strF = da0.m.f();
                kotlin.jvm.internal.k.f(strF, "getMasterTapeStr(...)");
                notifySubText$default(this, 11, strF, null, 4, null);
            }
        }
    }

    private final void queryKubiBuyedInfo(final Long mixid) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(mixid, this, 74053827221001L).isSupported) {
            cancelKubiBuyedInfoSubscription();
            Observable<com.kugou.common.musicfees.mediastore.entity.e> observableF0 = AsynQueryKubiBuyedUtil.c(mixid, "kMoreDialog").f0(AndroidSchedulers.mainThread());
            final Function1 function1 = new Function1() { // from class: com.kugou.android.app.player.dialog.styleb.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return BaseMoreMenuDialogNew.queryKubiBuyedInfo$lambda$4(this.f54747b, mixid, (com.kugou.common.musicfees.mediastore.entity.e) obj);
                }
            };
            this.kubiBuyedInfoSubscription = observableF0.G0(new Action1() { // from class: com.kugou.android.app.player.dialog.styleb.f
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    BaseMoreMenuDialogNew.queryKubiBuyedInfo$lambda$5(function1, obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i queryKubiBuyedInfo$lambda$4(BaseMoreMenuDialogNew baseMoreMenuDialogNew, Long l11, com.kugou.common.musicfees.mediastore.entity.e eVar) {
        String str;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy3Arg = SwordProxy.proxy3Arg(baseMoreMenuDialogNew, l11, eVar, null, 74307230295052L);
            if (swordProxyResultProxy3Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy3Arg.result;
            }
        }
        KGMusicWrapper kGMusicWrapperJ0 = baseMoreMenuDialogNew.provider.j0();
        if (!kotlin.jvm.internal.k.b(kGMusicWrapperJ0 != null ? Long.valueOf(kGMusicWrapperJ0.getMixId()) : null, l11)) {
            return kotlin.i.INSTANCE;
        }
        if (eVar == null || !f4.W(eVar.P())) {
            TextView textView = baseMoreMenuDialogNew.getAlbumButton;
            if (textView != null) {
                textView.setOnClickListener(null);
            }
            y.u(baseMoreMenuDialogNew.getAlbumButton, baseMoreMenuDialogNew.digitalAlbumTag);
        } else {
            y.u(baseMoreMenuDialogNew.getVipButton);
            if (eVar.f() <= 0) {
                TextView textView2 = baseMoreMenuDialogNew.vipTipTv;
                if (textView2 != null) {
                    textView2.setText("数字专辑歌曲购买后可无限畅享");
                }
                TextView textView3 = baseMoreMenuDialogNew.getAlbumButton;
                if (textView3 != null) {
                    textView3.setText("立即支持");
                }
                y.u(baseMoreMenuDialogNew.digitalAlbumTag);
                str = "1";
            } else {
                TextView textView4 = baseMoreMenuDialogNew.vipTipTv;
                if (textView4 != null) {
                    textView4.setText("可永久播放和下载该歌曲");
                }
                TextView textView5 = baseMoreMenuDialogNew.getAlbumButton;
                if (textView5 != null) {
                    textView5.setText("继续支持");
                }
                y.O(baseMoreMenuDialogNew.digitalAlbumTag);
                str = "2";
            }
            y.O(baseMoreMenuDialogNew.getAlbumButton, baseMoreMenuDialogNew.vipTipTv);
            String strP = eVar.P();
            kotlin.jvm.internal.k.f(strP, "getTopic_url(...)");
            eVar.V0(baseMoreMenuDialogNew.setHreffromSource(strP));
            YoungTraceUtil.h(String.valueOf(eVar.x()), str);
            baseMoreMenuDialogNew.setupAlbumClickListener(eVar, str);
        }
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void queryKubiBuyedInfo$lambda$5(Function1 function1, Object obj) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(function1, obj, null, 74311525262349L).isSupported) {
            function1.invoke(obj);
        }
    }

    private final void refreshLisTogetherBg() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74169791339532L).isSupported) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(getLisLisTogetherColor());
            gradientDrawable.setCornerRadius(uk.b.b(50.0f));
            RoundedImageView roundedImageView = this.listenTogetherAdd;
            if (roundedImageView != null) {
                roundedImageView.setBackground(gradientDrawable);
            }
            RoundedImageView roundedImageView2 = this.listenTogetherUserHead;
            if (roundedImageView2 != null) {
                roundedImageView2.setBackground(gradientDrawable);
            }
        }
    }

    private final void refreshPlaySpeedStatus() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74178381274126L).isSupported) {
            if (x.i().k()) {
                notifySubText$default(this, 4, "", null, 4, null);
                return;
            }
            String strF = x.f(x.i().h(), "", PlaybackServiceUtil.u0());
            if (!TextUtils.isEmpty(strF)) {
                strF = strF + KRViewConst.X;
            }
            String str = strF;
            kotlin.jvm.internal.k.d(str);
            notifySubText$default(this, 4, str, null, 4, null);
        }
    }

    private final void refreshSingleBuyStatus() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74152611470344L).isSupported) {
            MenuAction.INSTANCE.fillSingleBuyMenuItemChanged(da0.d.c(this.provider.j0()), getMenuActionList());
            refreshAdapter();
        }
    }

    private final void refreshVipText() {
        CharSequence text;
        TextView textView;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74049532253704L).isSupported) {
            y.u(this.getAlbumButton, this.digitalAlbumTag);
            TextView textView2 = this.getVipButton;
            if (textView2 != null) {
                textView2.setText(d1.G());
            }
            boolean zB2 = hx.a.b2();
            if (!zB2 && com.kugou.framework.musicfees.feestrengthen.f.i() && (textView = this.getVipButton) != null) {
                textView.setText("开通1元起");
            }
            KGMusicWrapper kGMusicWrapperJ0 = this.provider.j0();
            boolean zN = MusicPkgFeeUtilsV3.n(kGMusicWrapperJ0 != null ? kGMusicWrapperJ0.x1() : null);
            SongQuality songQualityH = kGMusicWrapperJ0 != null ? da0.d.h(kGMusicWrapperJ0) : null;
            if ((!zB2 || !hx.a.E2()) && !zN) {
                TextView textView3 = this.vipTipTv;
                if (textView3 != null) {
                    textView3.setText(getVipTextBySongQuality(songQualityH));
                }
                y.P(this.getVipButton);
            } else if (hx.a.p2()) {
                TextView textView4 = this.vipTipTv;
                if (textView4 != null) {
                    textView4.setText(getVipTextBySongQuality(songQualityH));
                }
                y.P(this.getVipButton);
            } else if (com.kugou.framework.musicfees.feestrengthen.f.l()) {
                TextView textView5 = this.vipTipTv;
                if (textView5 != null) {
                    textView5.setText(com.kugou.framework.musicfees.feestrengthen.f.h((textView5 == null || (text = textView5.getText()) == null) ? null : text.toString()));
                }
                TextView textView6 = this.getVipButton;
                if (textView6 != null) {
                    textView6.setText(com.kugou.framework.musicfees.feestrengthen.f.g(d1.G()));
                }
                y.P(this.getVipButton);
            } else if (hx.a.E2()) {
                TextView textView7 = this.vipTipTv;
                if (textView7 != null) {
                    textView7.setText("你已开通VIP，下载的歌曲会员期内可离线播放");
                }
                y.u(this.getVipButton);
            } else if (hx.a.x1() > 0) {
                TextView textView8 = this.vipTipTv;
                if (textView8 != null) {
                    textView8.setText("开通会员即可畅听歌曲完整版");
                }
                y.P(this.getVipButton);
            } else if (hx.a.t1() > 0) {
                TextView textView9 = this.vipTipTv;
                if (textView9 != null) {
                    textView9.setText("开会员享歌曲完整版，每月续费仅" + d1.M());
                }
                y.P(this.getVipButton);
            } else if (hx.a.v1() > 0) {
                TextView textView10 = this.vipTipTv;
                if (textView10 != null) {
                    textView10.setText("开通会员即可畅听歌曲完整版");
                }
                y.P(this.getVipButton);
            } else if (zN) {
                TextView textView11 = this.vipTipTv;
                if (textView11 != null) {
                    textView11.setText("开通概念版会员即可畅听歌曲完整版");
                }
                y.P(this.getVipButton);
            } else {
                TextView textView12 = this.vipTipTv;
                if (textView12 != null) {
                    textView12.setText(getVipTextBySongQuality(songQualityH));
                }
                y.P(this.getVipButton);
            }
            KGMusicWrapper kGMusicWrapperJ1 = this.provider.j0();
            queryKubiBuyedInfo(kGMusicWrapperJ1 != null ? Long.valueOf(kGMusicWrapperJ1.getMixId()) : null);
        }
    }

    private final void refreshViperStatus() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74174086306829L).isSupported) {
            String strR = EQFunctionUtil.r();
            TextView textView = this.songEffectSubTextView;
            if (textView != null) {
                if (strR == null) {
                    strR = "";
                }
                textView.setText(strR);
            }
        }
    }

    private final void refreshVolumeInfo(boolean fromSeekDrag) {
        SeekBar seekBar;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(fromSeekDrag), this, 74242805784589L).isSupported) {
            int iS = y.s(getContext()) * this.volumeValueScale;
            int iQ = y.q(getContext()) * this.volumeValueScale;
            SeekBar seekBar2 = this.volumeSeekBar;
            if (seekBar2 != null) {
                seekBar2.setMax(iS);
            }
            if (!fromSeekDrag && (seekBar = this.volumeSeekBar) != null) {
                seekBar.setProgress(iQ);
            }
            if (iQ <= 0) {
                ImageView imageView = this.volumeIcon;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.kg_player_s_more_volume_mute_pic_ic_2);
                    return;
                }
                return;
            }
            ImageView imageView2 = this.volumeIcon;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.kg_player_s_more_volume_pic_ic_2);
            }
        }
    }

    private final String setHreffromSource(String url) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(url, this, 74066712122892L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        if (kotlin.text.o.contains$default((CharSequence) url, (CharSequence) "hreffrom", false, 2, (Object) null)) {
            return new Regex("hreffrom=[^&]*").replace(url, "hreffrom=88921");
        }
        return url + (kotlin.text.o.contains$default((CharSequence) url, (CharSequence) "?", false, 2, (Object) null) ? "&" : "?") + "hreffrom=88921";
    }

    private final void setupAlbumClickListener(final com.kugou.common.musicfees.mediastore.entity.e goods, final String isBuyed) {
        TextView textView;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(goods, isBuyed, this, 74062417155595L).isSupported) && (textView = this.getAlbumButton) != null) {
            textView.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.dialog.styleb.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    BaseMoreMenuDialogNew.setupAlbumClickListener$lambda$6(this.f54741b, goods, isBuyed, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupAlbumClickListener$lambda$6(BaseMoreMenuDialogNew baseMoreMenuDialogNew, com.kugou.common.musicfees.mediastore.entity.e eVar, String str, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(baseMoreMenuDialogNew, eVar, str, view, null, 74315820229646L).isSupported) {
            baseMoreMenuDialogNew.dismiss();
            YoungTraceUtil.b(String.valueOf(eVar.x()), str);
            l0.l(eVar.P());
        }
    }

    private final void setupProgressDrawable() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74264280621578L).isSupported) {
            SeekBar seekBar = this.volumeSeekBar;
            if (seekBar != null) {
                seekBar.setThumb(getVolumeSeekBarThumb());
            }
            com.kugou.android.app.player.drawable.h hVar = new com.kugou.android.app.player.drawable.h(getVolumeSeekBarHeight(), SystemUtils.R(10.0f), SystemUtils.R(5.0f), 1275068416, getVolumeSeekBarColor(), getVolumeSeekBarColor(), ContextCompat.getColor(getContext(), R.color.c_3ccff9), ContextCompat.getColor(getContext(), R.color.c_1ea1f5));
            this.progressDrawable = hVar;
            SeekBar seekBar2 = this.volumeSeekBar;
            if (seekBar2 != null) {
                seekBar2.setProgressDrawable(hVar);
            }
            SeekBar seekBar3 = this.volumeSeekBar;
            if (seekBar3 != null) {
                seekBar3.setProgress(seekBar3 != null ? seekBar3.getProgress() : 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void show$lambda$11$lambda$10(BaseMoreMenuDialogNew baseMoreMenuDialogNew, int i11) {
        KGRecyclerView kGRecyclerView = null;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(baseMoreMenuDialogNew, Integer.valueOf(i11), null, 74328705132041L).isSupported) {
            KGRecyclerView kGRecyclerView2 = baseMoreMenuDialogNew.recycleView;
            if (kGRecyclerView2 == null) {
                kotlin.jvm.internal.k.y("recycleView");
            } else {
                kGRecyclerView = kGRecyclerView2;
            }
            if (i11 < baseMoreMenuDialogNew.getAdapter().getCount()) {
                i11++;
            }
            kGRecyclerView.scrollToPosition(i11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void timeEndTextChangeListener$lambda$12(BaseMoreMenuDialogNew baseMoreMenuDialogNew, String str) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(baseMoreMenuDialogNew, str, null, 74333000099338L).isSupported) {
            kotlin.jvm.internal.k.d(str);
            notifySubText$default(baseMoreMenuDialogNew, 12, str, null, 4, null);
        }
    }

    private final void updateLandPlayer() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74221330948104L).isSupported) {
            if (hx.a.Z1()) {
                getAdapter().removeAction(9);
                return;
            }
            Pair<Integer, MenuAction> pairFindMenuAction = getAdapter().findMenuAction(9);
            if (pairFindMenuAction != null) {
                if (!SimpleConfigHandler.INSTANCE.getLandModeAb()) {
                    pairFindMenuAction.getSecond().setSwitchStatus(YoungSettingPrefs.C0().c2() ? 1 : 0);
                }
                boolean z11 = false;
                if (!YoungSettingPrefs.C0().d2() && !com.kugou.common.config.n.H().i(KGConfigKeys.f36436wu, false)) {
                    z11 = true;
                }
                pairFindMenuAction.getSecond().setNew(z11);
                pairFindMenuAction.getSecond().setFree(hx.a.b2() ? com.kugou.android.app.player.land.n.INSTANCE.z() : 1);
                MenuAction second = pairFindMenuAction.getSecond();
                com.kugou.android.app.player.land.n nVar = com.kugou.android.app.player.land.n.INSTANCE;
                second.setTimeLeft(nVar.t());
                pairFindMenuAction.getSecond().setLimitUse(nVar.F());
                getAdapter().notifyItemChanged(pairFindMenuAction.getFirst().intValue() + 1);
            }
        }
    }

    @Override // com.kugou.android.app.player.dialog.ISongMoreMenu
    public void autoScroll(int distance) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(distance), this, 74135431600652L).isSupported) {
            this.scrollOffset = distance;
        }
    }

    public boolean customBgDialog() {
        if (SwordSwitches.switches1 == null) {
            return false;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74079597024783L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return false;
    }

    @Override // com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, com.kugou.common.dialog.control.b, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74144021535246L).isSupported) {
            cancelKubiBuyedInfoSubscription();
            super.dismiss();
            EventBus.getDefault().unregister(this);
        }
    }

    public int getDefaultOtherRes() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74165496372235L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return nl.g.ic_young_listen_together_user_empty;
    }

    @Nullable
    public final TextView getDigitalAlbumTag() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74023762449418L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (TextView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.digitalAlbumTag;
    }

    @Nullable
    public final TextView getGetAlbumButton() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74015172514824L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (TextView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.getAlbumButton;
    }

    @Nullable
    public final TextView getGetVipButton() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 73997992645132L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (TextView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.getVipButton;
    }

    public final int getHeaderLayoutId() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 73972222840846L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.headerLayoutId;
    }

    public final int getItemLayoutId() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 73976517808143L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.itemLayoutId;
    }

    public int getLisLisTogetherColor() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74281460490766L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return d10.d.E() ? 2132482596 : -1;
    }

    @NotNull
    public abstract List<MenuAction> getMenuActionList();

    @Nullable
    public final View getParentView() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 73980812775944L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (View) swordProxyResultProxy0Arg.result;
            }
        }
        return this.parentView;
    }

    @NotNull
    public final IProvider getProvider() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 73963632906252L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (IProvider) swordProxyResultProxy0Arg.result;
            }
        }
        return this.provider;
    }

    public final int getScrollOffset() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74032352384012L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.scrollOffset;
    }

    @Nullable
    public final TextView getTrackView() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 73989402710538L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (TextView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.trackView;
    }

    @Nullable
    public final TextView getVipTipTv() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74006582579726L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (TextView) swordProxyResultProxy0Arg.result;
            }
        }
        return this.vipTipTv;
    }

    public int getVolumeSeekBarColor() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74277165523469L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return ContextCompat.getColor(getContext(), R.color.transparent);
    }

    public int getVolumeSeekBarHeight() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74268575588875L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return SystemUtils.R(5.0f);
    }

    @Nullable
    public Drawable getVolumeSeekBarThumb() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74272870556172L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (Drawable) swordProxyResultProxy0Arg.result;
            }
        }
        return com.kugou.common.skinpro.manager.c.D().y("skin_player_s_seekbar_thumb_ic", nl.g.skin_player_s_seekbar_thumb_ic);
    }

    @Override // com.kugou.android.app.player.dialog.ISongMoreMenu
    public boolean isDisplayed() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74139726567949L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return isShowing();
    }

    @Override // com.kugou.common.dialog.control.g
    @NotNull
    public NavigationBarStyle navigationBarStyle() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74182676241423L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (NavigationBarStyle) swordProxyResultProxy0Arg.result;
            }
        }
        return NavigationBarStyle.DARK;
    }

    public boolean needTraceExpose() {
        if (SwordSwitches.switches1 == null) {
            return true;
        }
        SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 74118251731464L);
        if (swordProxyResultProxy0Arg.isSupported) {
            return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
        }
        return true;
    }

    public final void notifyNewFlag(int actionType, boolean isNew) {
        Pair<Integer, MenuAction> pairFindMenuAction;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(Integer.valueOf(actionType), Boolean.valueOf(isNew), this, 74259985654281L).isSupported) && (pairFindMenuAction = getAdapter().findMenuAction(actionType)) != null) {
            pairFindMenuAction.getSecond().setNew(isNew);
            getAdapter().notifyItemChanged(pairFindMenuAction.getFirst().intValue() + 1);
        }
    }

    public final void notifySwitchStatus(int actionType, int status) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(Integer.valueOf(actionType), Integer.valueOf(status), this, 74251395719183L).isSupported) {
            notifySwitchStatus(actionType, status, null);
        }
    }

    @Override // com.kugou.common.dialog.control.k
    public void onConfigurationChanged(@NotNull Configuration config) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(config, this, 74285755458063L).isSupported) {
            kotlin.jvm.internal.k.g(config, "config");
            super.onConfigurationChanged(config);
            AbsFrameworkActivity activity = this.provider.getActivity();
            kotlin.jvm.internal.k.f(activity, "getActivity(...)");
            configWindow(activity);
            PadUIKit.INSTANCE.resetPadding(findViewById(nl.i.kg_player_more_menu_layout));
        }
    }

    @Override // com.kugou.android.app.player.dialog.ISongMoreMenu
    public void onDestroy() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74229920882698L).isSupported) {
            this.iYoungPlayerPresenter.onDestroy();
            KgAlarmLoopManager.q().u(this.timeEndTextChangeListener);
            KgAlarmLoopManager.q().t();
            if (this.provider.getActivity() == null || this.provider.getActivity().isDestroyed() || !isShowing()) {
                return;
            }
            dismiss();
        }
    }

    public void onDialogShown() {
        String product_word;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74208446045709L).isSupported) {
            if (YoungSettingPrefs.C0().S1()) {
                View view = this.songEffectNewView;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                View view2 = this.songEffectNewView;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                YoungSettingPrefs.C0().w3();
            }
            FreeLinkInfo freeLinkInfoK = com.kugou.android.app.player.protocol.x.INSTANCE.k();
            if (freeLinkInfoK == null || (product_word = freeLinkInfoK.getProduct_word()) == null) {
                product_word = "";
            }
            notifyNewFlag(16, false);
            if (freeLinkInfoK == null) {
                processPlayerTypeStatus();
            } else {
                notifySubText(16, product_word, freeLinkInfoK);
            }
            if (freeLinkInfoK != null && !TextUtils.isEmpty(product_word)) {
                com.kugou.android.app.player.protocol.x.t(freeLinkInfoK.getPid());
                com.kugou.common.statistics.tool.m.g(new p(12821320, TADPlayableActionName.EXPOSURE).n(String.valueOf(com.kugou.android.app.player.protocol.x.l(freeLinkInfoK))).o(com.kugou.android.app.player.protocol.x.m(freeLinkInfoK)));
            }
            String str = (hx.a.E2() || !hx.a.I2()) ? "0" : "1";
            p pVar = new p(12821351, TADPlayableActionName.EXPOSURE);
            KGMusicWrapper kGMusicWrapperJ0 = this.provider.j0();
            KGRecyclerView kGRecyclerView = null;
            com.kugou.common.statistics.tool.m.g(pVar.i(kGMusicWrapperJ0 != null ? Long.valueOf(kGMusicWrapperJ0.getMixId()).toString() : null).v(ChannelCommentHelper.INSTANCE.getTzid(this.provider.l0())).n(str));
            if (com.kugou.common.config.n.H().G(KGConfigKeys.f36129nt, true)) {
                if (YoungSettingPrefs.C0().i2()) {
                    notifyNewFlag(25, false);
                } else {
                    notifyNewFlag(25, true);
                    YoungSettingPrefs.C0().X3(true);
                }
            }
            updatePersonalConfig();
            updateBulletIv();
            updateLandPlayer();
            KGRecyclerView kGRecyclerView2 = this.recycleView;
            if (kGRecyclerView2 == null) {
                kotlin.jvm.internal.k.y("recycleView");
            } else {
                kGRecyclerView = kGRecyclerView2;
            }
            kGRecyclerView.scrollToPosition(0);
        }
    }

    public final void onEventMainThread(@Nullable z event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 74096776894475L).isSupported) {
            refreshVipText();
        }
    }

    public final void onInitView() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74092481927178L).isSupported) {
            LoginEventDispatcher.INSTANCE.getInstance().k(this);
            View viewFindViewById = findViewById(nl.i.kg_player_more_menu_layout);
            this.parentView = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(this.clickListener);
            }
            View view = this.parentView;
            KGRecyclerView kGRecyclerView = null;
            KGRecyclerView kGRecyclerView2 = view != null ? (KGRecyclerView) view.findViewById(nl.i.kg_player_song_more_menu_rv) : null;
            kotlin.jvm.internal.k.d(kGRecyclerView2);
            this.recycleView = kGRecyclerView2;
            if (kGRecyclerView2 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView2 = null;
            }
            KGRecyclerView kGRecyclerView3 = this.recycleView;
            if (kGRecyclerView3 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView3 = null;
            }
            kGRecyclerView2.setLayoutManager(new LinearLayoutManager(kGRecyclerView3.getContext(), 1, false));
            getAdapter().setData(getMenuActionList());
            KGRecyclerView kGRecyclerView4 = this.recycleView;
            if (kGRecyclerView4 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView4 = null;
            }
            kGRecyclerView4.setAdapter((KGRecyclerView.Adapter) getAdapter());
            KGRecyclerView kGRecyclerView5 = this.recycleView;
            if (kGRecyclerView5 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView5 = null;
            }
            KGRecyclerView kGRecyclerView6 = this.recycleView;
            if (kGRecyclerView6 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView6 = null;
            }
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(kGRecyclerView6.getContext());
            int i11 = this.headerLayoutId;
            KGRecyclerView kGRecyclerView7 = this.recycleView;
            if (kGRecyclerView7 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView7 = null;
            }
            kGRecyclerView5.addHeaderView(layoutInflaterFrom.inflate(i11, (ViewGroup) kGRecyclerView7, false));
            KGRecyclerView kGRecyclerView8 = this.recycleView;
            if (kGRecyclerView8 == null) {
                kotlin.jvm.internal.k.y("recycleView");
                kGRecyclerView8 = null;
            }
            kGRecyclerView8.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.kugou.android.app.player.dialog.styleb.BaseMoreMenuDialogNew.onInitView.1
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    if (SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(outRect, view2, parent, state, this, 73894913428492L).isSupported) {
                        kotlin.jvm.internal.k.g(outRect, "outRect");
                        kotlin.jvm.internal.k.g(view2, "view");
                        kotlin.jvm.internal.k.g(parent, "parent");
                        kotlin.jvm.internal.k.g(state, "state");
                        int childAdapterPosition = parent.getChildAdapterPosition(view2);
                        outRect.left = 0;
                        outRect.right = 0;
                        outRect.top = 0;
                        if (childAdapterPosition == BaseMoreMenuDialogNew.this.getAdapter().getCount()) {
                            outRect.bottom = uk.b.b(35.0f);
                        } else {
                            outRect.bottom = 0;
                        }
                    }
                }
            });
            if (needTraceExpose()) {
                KGRecyclerView kGRecyclerView9 = this.recycleView;
                if (kGRecyclerView9 == null) {
                    kotlin.jvm.internal.k.y("recycleView");
                    kGRecyclerView9 = null;
                }
                kGRecyclerView9.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.kugou.android.app.player.dialog.styleb.BaseMoreMenuDialogNew.onInitView.2
                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                        if (SwordSwitches.switches1 != null && SwordProxy.proxy2Arg(recyclerView, Integer.valueOf(newState), this, 74418899446286L).isSupported) {
                            return;
                        }
                        kotlin.jvm.internal.k.g(recyclerView, "recyclerView");
                        super.onScrollStateChanged(recyclerView, newState);
                        if (newState != 0) {
                            return;
                        }
                        KGRecyclerView kGRecyclerView10 = BaseMoreMenuDialogNew.this.recycleView;
                        if (kGRecyclerView10 == null) {
                            kotlin.jvm.internal.k.y("recycleView");
                            kGRecyclerView10 = null;
                        }
                        RecyclerView.LayoutManager layoutManager = kGRecyclerView10.getLayoutManager();
                        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                        if (linearLayoutManager == null) {
                            return;
                        }
                        BaseMoreMenuDialogNew baseMoreMenuDialogNew = BaseMoreMenuDialogNew.this;
                        int iFindFirstCompletelyVisibleItemPosition = linearLayoutManager.findFirstCompletelyVisibleItemPosition();
                        int iFindLastCompletelyVisibleItemPosition = linearLayoutManager.findLastCompletelyVisibleItemPosition();
                        if (iFindFirstCompletelyVisibleItemPosition > iFindLastCompletelyVisibleItemPosition) {
                            return;
                        }
                        while (true) {
                            MenuAction menuByPosition = baseMoreMenuDialogNew.getAdapter().getMenuByPosition(iFindFirstCompletelyVisibleItemPosition);
                            if (menuByPosition != null) {
                                baseMoreMenuDialogNew.onMenuExpose(menuByPosition);
                            }
                            if (iFindFirstCompletelyVisibleItemPosition == iFindLastCompletelyVisibleItemPosition) {
                                return;
                            } else {
                                iFindFirstCompletelyVisibleItemPosition++;
                            }
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                    public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
                        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(recyclerView, Integer.valueOf(dx2), Integer.valueOf(dy2), this, 74423194413583L).isSupported) {
                            kotlin.jvm.internal.k.g(recyclerView, "recyclerView");
                            super.onScrolled(recyclerView, dx2, dy2);
                        }
                    }
                });
            }
            View view2 = this.parentView;
            this.trackView = view2 != null ? (TextView) view2.findViewById(nl.i.kg_player_more_track_name) : null;
            View view3 = this.parentView;
            this.getVipButton = view3 != null ? (TextView) view3.findViewById(nl.i.kg_player_more_get_vip) : null;
            View view4 = this.parentView;
            this.getAlbumButton = view4 != null ? (TextView) view4.findViewById(nl.i.kg_player_more_album) : null;
            View view5 = this.parentView;
            this.digitalAlbumTag = view5 != null ? (TextView) view5.findViewById(nl.i.kg_player_digital_album_tag) : null;
            View view6 = this.parentView;
            this.vipTipTv = view6 != null ? (TextView) view6.findViewById(nl.i.kg_player_more_vip_tip) : null;
            if (com.kugou.framework.musicfees.feestrengthen.f.i()) {
                TextView textView = this.getVipButton;
                ViewGroup.LayoutParams layoutParams = textView != null ? textView.getLayoutParams() : null;
                if (layoutParams != null) {
                    layoutParams.height = SystemUtils.R(26.0f);
                }
                TextView textView2 = this.getVipButton;
                if (textView2 != null) {
                    textView2.setLayoutParams(layoutParams);
                }
                TextView textView3 = this.getVipButton;
                if (textView3 != null) {
                    textView3.setBackgroundResource(com.kugou.framework.musicfees.feestrengthen.f.d());
                }
            }
            TextView textView4 = this.getVipButton;
            if (textView4 != null) {
                textView4.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.dialog.styleb.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view7) {
                        BaseMoreMenuDialogNew.onInitView$lambda$7(this.f54744b, view7);
                    }
                });
            }
            KGRecyclerView kGRecyclerView10 = this.recycleView;
            if (kGRecyclerView10 == null) {
                kotlin.jvm.internal.k.y("recycleView");
            } else {
                kGRecyclerView = kGRecyclerView10;
            }
            kGRecyclerView.post(new Runnable() { // from class: com.kugou.android.app.player.dialog.styleb.c
                @Override // java.lang.Runnable
                public final void run() {
                    BaseMoreMenuDialogNew.onInitView$lambda$8(this.f54745b);
                }
            });
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, @NotNull KeyEvent event) {
        kotlin.jvm.internal.k.g(event, "event");
        if (isShowing()) {
            if (keyCode == 24) {
                handleVolumeKey(1);
                return true;
            }
            if (keyCode == 25) {
                handleVolumeKey(-1);
                return true;
            }
        }
        return super.onKeyDown(keyCode, event);
    }

    @LoginEventAnnotation(event = LoginEvent.Any)
    public final void onLogin() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74113956763663L).isSupported) {
            refreshVipText();
        }
    }

    public void onMenuExpose(@Nullable MenuAction menu) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(menu, this, 74122546698761L).isSupported) && menu != null && menu.getActionType() == 25 && !menu.getExposed()) {
            menu.setExposed(true);
            p pVar = new p(12821310, TADPlayableActionName.EXPOSURE);
            KGMusicWrapper kGMusicWrapperJ0 = this.provider.j0();
            com.kugou.common.statistics.tool.m.g(pVar.i(kGMusicWrapperJ0 != null ? Long.valueOf(kGMusicWrapperJ0.getMixId()).toString() : null).v(ChannelCommentHelper.INSTANCE.getTzid(this.provider.l0())).l(DefaultPrefs.R0().J1() == 2 ? "3" : "4"));
        }
    }

    @Override // com.kugou.android.app.player.dialog.ISongMoreMenu
    public void onMetaDataChanged() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74204151078412L).isSupported) {
            refreshSongInfo();
            if (isShowing()) {
                refreshVipText();
            }
        }
    }

    @Override // com.kugou.android.app.player.dialog.ISongMoreMenu
    public void onSkinAllChanged() {
        refreshBackground();
        if (isShowing()) {
            navigationBarStyle().apply(getWindow());
        }
        refreshPlaySpeedStatus();
        refreshLisTogetherBg();
        SeekBar seekBar = this.volumeSeekBar;
        if (seekBar != null) {
            seekBar.setThumb(getVolumeSeekBarThumb());
        }
        getAdapter().notifyDataSetChanged();
        refreshVipTitleView();
    }

    @Override // com.kugou.common.dialog.control.g, android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(hasFocus), this, 74186971209224L).isSupported) {
            super.onWindowFocusChanged(hasFocus);
            if (hasFocus) {
                navigationBarStyle().apply(getWindow());
            }
        }
    }

    public final void refreshAdapter() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74088186959881L).isSupported) {
            getAdapter().setData(getMenuActionList());
            getAdapter().notifyDataSetChanged();
            if (isShowing()) {
                updatePersonalConfig();
                updateLandPlayer();
            }
        }
    }

    public abstract void refreshBackground();

    public final void refreshLisTogetherUserHead() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74161201404938L).isSupported) && this.listenTogetherUserHead != null) {
            if (hx.a.l2()) {
                RoundedImageView roundedImageView = this.listenTogetherUserHead;
                if (roundedImageView != null) {
                    roundedImageView.setImageResource(R.drawable.kg_young_avatar_default_circle_no_alpha);
                }
            } else {
                com.bumptech.glide.k.z(getContext()).q(hx.a.Z0()).j(this.listenTogetherUserHead);
            }
            if (hx.a.Z1()) {
                com.bumptech.glide.k.z(getContext()).q(t.INSTANCE.u()).error(getDefaultOtherRes()).j(this.listenTogetherAdd);
                return;
            }
            RoundedImageView roundedImageView2 = this.listenTogetherAdd;
            if (roundedImageView2 != null) {
                roundedImageView2.setImageResource(getDefaultOtherRes());
            }
        }
    }

    public void refreshMultiCoverStatus() {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy0Arg(this, 74156906437641L).isSupported;
        }
    }

    public final void refreshSongInfo() {
        TextView textView;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74148316502543L).isSupported) {
            setCanceledOnTouchOutside(true);
            KGMusicWrapper kGMusicWrapperJ0 = this.provider.j0();
            if (kGMusicWrapperJ0 != null && (textView = this.trackView) != null) {
                textView.setText(kGMusicWrapperJ0.J0());
            }
            refreshBackground();
            processQualityStatus();
            processPlayerTypeStatus();
            refreshViperStatus();
            refreshPlaySpeedStatus();
            refreshLisTogetherUserHead();
            refreshMultiCoverStatus();
            refreshVolumeInfo(false);
            KgAlarmLoopManager.q().o(this.timeEndTextChangeListener);
            KgAlarmLoopManager.q().x();
            refreshSingleBuyStatus();
        }
    }

    public void refreshVipTitleView() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74045237285903L).isSupported) {
            refreshVipText();
        }
    }

    public final void sendMenuFunBI(@Nullable String tab) {
        String string;
        String commentId;
        String commentId2;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(tab, this, 74199856111115L).isSupported) {
            KGMusicWrapper kGMusicWrapperJ0 = this.provider.j0();
            String str = "";
            if (kGMusicWrapperJ0 == null || (string = Long.valueOf(kGMusicWrapperJ0.getMixId()).toString()) == null) {
                string = "";
            }
            ChannelCommentHelper.Companion companion = ChannelCommentHelper.INSTANCE;
            ContributionEntity contributionEntityL0 = this.provider.l0();
            if (contributionEntityL0 == null || (commentId = contributionEntityL0.getCommentId()) == null) {
                commentId = "";
            }
            String tzid = companion.getTzid(commentId);
            ContributionEntity contributionEntityL1 = this.provider.l0();
            if (contributionEntityL1 != null && (commentId2 = contributionEntityL1.getCommentId()) != null) {
                str = commentId2;
            }
            String pdid = companion.getPdid(str);
            p pVar = new p(3005, "click");
            if (TextUtils.isEmpty(tab)) {
                tab = "未知";
            }
            com.kugou.common.statistics.tool.m.g(pVar.a(BaseProto.SystemBizConfigContent.KEY_TAB, tab).a("mixsongid", string).a("tzid", tzid).a("pdid", pdid));
        }
    }

    @Override // com.kugou.common.dialog.control.k, android.app.Dialog
    public void setContentView(int layoutResID) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(layoutResID), this, 74083891992584L).isSupported) {
            super.setContentView(layoutResID);
            AbsFrameworkActivity activity = this.provider.getActivity();
            kotlin.jvm.internal.k.f(activity, "getActivity(...)");
            configWindow(activity);
            setCanceledOnTouchOutside(true);
            onInitView();
        }
    }

    public final void setDigitalAlbumTag(@Nullable TextView textView) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(textView, this, 74028057416715L).isSupported) {
            this.digitalAlbumTag = textView;
        }
    }

    public final void setGetAlbumButton(@Nullable TextView textView) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(textView, this, 74019467482121L).isSupported) {
            this.getAlbumButton = textView;
        }
    }

    public final void setGetVipButton(@Nullable TextView textView) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(textView, this, 74002287612429L).isSupported) {
            this.getVipButton = textView;
        }
    }

    public final void setParentView(@Nullable View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(view, this, 73985107743241L).isSupported) {
            this.parentView = view;
        }
    }

    public final void setProvider(@NotNull IProvider iProvider) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(iProvider, this, 73967927873549L).isSupported) {
            kotlin.jvm.internal.k.g(iProvider, "<set-?>");
            this.provider = iProvider;
        }
    }

    public final void setScrollOffset(int i11) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Integer.valueOf(i11), this, 74036647351309L).isSupported) {
            this.scrollOffset = i11;
        }
    }

    public final void setTrackView(@Nullable TextView textView) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(textView, this, 73993697677835L).isSupported) {
            this.trackView = textView;
        }
    }

    public final void setVipTipTv(@Nullable TextView textView) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(textView, this, 74010877547023L).isSupported) {
            this.vipTipTv = textView;
        }
    }

    @Override // com.kugou.common.dialog.control.g, com.kugou.common.dialog.control.k, android.app.Dialog
    public void show() {
        super.show();
        EventBus.getDefault().register(getContext().getClassLoader(), BaseMoreMenuDialogNew.class.getSimpleName(), this);
        refreshSongInfo();
        Pair<Integer, MenuAction> pairFindMenuAction = getAdapter().findMenuAction(19);
        if (pairFindMenuAction != null) {
            boolean zA = this.provider.n0().a();
            pairFindMenuAction.getSecond().setShowing(zA);
            final int iIntValue = pairFindMenuAction.getFirst().intValue() + 1;
            getAdapter().notifyItemChanged(iIntValue);
            if (zA) {
                KGRecyclerView kGRecyclerView = this.recycleView;
                if (kGRecyclerView == null) {
                    kotlin.jvm.internal.k.y("recycleView");
                    kGRecyclerView = null;
                }
                kGRecyclerView.postDelayed(new Runnable() { // from class: com.kugou.android.app.player.dialog.styleb.g
                    @Override // java.lang.Runnable
                    public final void run() {
                        BaseMoreMenuDialogNew.show$lambda$11$lambda$10(this.f54750b, iIntValue);
                    }
                }, 200L);
            }
        }
        refreshVipText();
    }

    @Override // com.kugou.android.app.player.dialog.ISongMoreMenu
    public void switchMenu() {
        if ((SwordSwitches.switches1 != null && SwordProxy.proxy0Arg(this, 74131136633355L).isSupported) || this.provider.getActivity() == null || this.provider.getActivity().isDestroyed()) {
            return;
        }
        if (isShowing()) {
            dismiss();
        } else {
            show();
            MultiCoverUtil.r();
        }
    }

    public final void updateBulletIv() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74225625915401L).isSupported) {
            if (j8.a.a().b() && DefaultPrefs.R0().t3()) {
                notifySwitchStatus(22, 1);
            } else {
                notifySwitchStatus(22, 0);
            }
            if (YoungSettingPrefs.C0().o("player_comment_bullet_clicked", false)) {
                notifyNewFlag(22, false);
            }
        }
    }

    public final void updatePersonalConfig() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 74212741013006L).isSupported) {
            if (com.kugou.common.userinfo.personalconfig.e.d().b().d() || !hx.a.b2()) {
                notifySwitchStatus(19, 0);
            } else {
                notifySwitchStatus(19, 1);
            }
            barrageViewRefresh();
        }
    }

    private final void notifySwitchStatus(int actionType, int status, String titleText) {
        Pair<Integer, MenuAction> pairFindMenuAction;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(Integer.valueOf(actionType), Integer.valueOf(status), titleText, this, 74255690686984L).isSupported) && (pairFindMenuAction = getAdapter().findMenuAction(actionType)) != null) {
            pairFindMenuAction.getSecond().setSwitchStatus(status);
            if (titleText != null) {
                pairFindMenuAction.getSecond().setTitleText(titleText);
            }
            getAdapter().notifyItemChanged(pairFindMenuAction.getFirst().intValue() + 1);
        }
    }

    public final void onEventMainThread(@Nullable p0 event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 74101071861772L).isSupported) {
            refreshVipText();
            if (a2.O()) {
                a2.i("mhs_vip_back", "VipBackFlowChangedEvent, update 6");
            }
        }
    }

    public final void onEventMainThread(@Nullable com.kugou.framework.musicfees.feestrengthen.g event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 74105366829069L).isSupported) {
            refreshVipText();
        }
    }

    public final void onEventMainThread(@NotNull nf.b event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 74109661796366L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            updateLandPlayer();
        }
    }
}
