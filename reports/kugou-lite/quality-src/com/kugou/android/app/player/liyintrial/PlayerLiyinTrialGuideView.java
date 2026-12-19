package com.kugou.android.app.player.liyintrial;

import android.app.Activity;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.media.MediaPlayer;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.webkit.URLUtil;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import androidx.core.view.OneShotPreDrawListener;
import androidx.exifinterface.media.ExifInterface;
import com.bumptech.glide.request.animation.GlideAnimation;
import com.bumptech.glide.request.target.Target;
import com.byazt.ol.TTDownloadField;
import com.kugou.android.app.ForegroundHelper;
import com.kugou.android.app.ads.PlayerAdsManager;
import com.kugou.android.app.eq.entity.ViperCurrAttribute;
import com.kugou.android.app.eq.entity.ViperCurrEntity;
import com.kugou.android.app.eq.entity.ViperOfficialEffect;
import com.kugou.android.app.eq.soundeffect.DownloadableSoundEffect;
import com.kugou.android.app.eq.utils.EQFunctionUtil;
import com.kugou.android.app.player.YoungPlayerPageAPI;
import com.kugou.android.app.player.song.base.BaseSPlayerView;
import com.kugou.android.app.player.song.base.ISProvider;
import com.kugou.android.app.player.song.subview.e5;
import com.kugou.android.app.player.song.subview.k4;
import com.kugou.android.app.player.song.subview.s1;
import com.kugou.android.app.player.subview.base.IProvider;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.android.common.delegate.PadUIKit;
import com.kugou.common.base.AbsFrameworkActivity;
import com.kugou.common.base.ViewPagerFrameworkDelegate;
import com.kugou.common.utils.SVLightModeHelper;
import com.kugou.common.utils.SystemUtils;
import com.kugou.common.utils.a2;
import com.kugou.common.utils.d2;
import com.kugou.common.utils.r4;
import com.kugou.common.utils.s0;
import com.kugou.common.widget.base.NavigationBarStyle;
import com.kugou.fanxing.allinone.base.bi.agent.EVParam;
import com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface;
import com.kugou.framework.musicfees.ui.feeintercept.FeeInterceptWebActivity;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.kugou.framework.setting.operator.YoungSettingPrefs;
import com.tencent.ams.dsdk.core.hippy.DKHippyEvent;
import com.tencent.ams.fusion.widget.downloadcard.DownloadCardView;
import com.tencent.kuikly.core.render.android.p001const.KRViewConst;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.tdf.TDFCSSConstants;
import com.tencent.vectorlayout.vnutil.constant.VLConstants;
import com.tencentmusic.ad.dynamic.vl.widget.TMESurfaceWidget;
import com.tme.fireeye.crash.comm.info.Constants;
import com.tme.fireeye.lib.base.db.table.KeyValueTable;
import com.tme.qqmusic.qmkuikly.base.KKModuleConstants;
import de.greenrobot.event.EventBus;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 Ì\u00012\u00020\u0001:\u0002Í\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\nJ\u0019\u0010\u0010\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\rJ\u000f\u0010\u0013\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010 \u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010!J\u0011\u0010\"\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\nJ\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\nJ\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\nJ\u0017\u0010'\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b)\u0010(J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\nJ\u0017\u0010+\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b+\u0010(J\u0017\u0010,\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010(J\u001f\u0010-\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b-\u0010.J'\u00103\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b3\u00104J'\u00108\u001a\u00020\b2\u0006\u00100\u001a\u00020/2\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u000205H\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\bH\u0002¢\u0006\u0004\b:\u0010\nJ\u000f\u0010;\u001a\u00020\bH\u0002¢\u0006\u0004\b;\u0010\nJ\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u001cH\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u001cH\u0002¢\u0006\u0004\bC\u0010BJ\u000f\u0010D\u001a\u00020\u000bH\u0002¢\u0006\u0004\bD\u0010\rJ\u000f\u0010E\u001a\u00020\bH\u0002¢\u0006\u0004\bE\u0010\nJ\u0019\u0010H\u001a\u0004\u0018\u00010G2\u0006\u0010F\u001a\u00020\u001cH\u0002¢\u0006\u0004\bH\u0010IJ\u0017\u0010K\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020<H\u0002¢\u0006\u0004\bK\u0010LJ\u001f\u0010P\u001a\u00020\b2\u0006\u0010N\u001a\u00020M2\u0006\u0010O\u001a\u00020\u000bH\u0002¢\u0006\u0004\bP\u0010QJ\u0017\u0010R\u001a\u00020\b2\u0006\u0010O\u001a\u00020\u000bH\u0002¢\u0006\u0004\bR\u0010SJ\u000f\u0010T\u001a\u00020\bH\u0002¢\u0006\u0004\bT\u0010\nJ\u000f\u0010U\u001a\u00020\bH\u0002¢\u0006\u0004\bU\u0010\nJ\u000f\u0010V\u001a\u00020\bH\u0002¢\u0006\u0004\bV\u0010\nJ\u000f\u0010W\u001a\u00020\bH\u0002¢\u0006\u0004\bW\u0010\nJ\u0017\u0010Y\u001a\u00020<2\u0006\u0010X\u001a\u00020\u001cH\u0002¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\bH\u0016¢\u0006\u0004\b[\u0010\nJ\u000f\u0010\\\u001a\u00020\bH\u0016¢\u0006\u0004\b\\\u0010\nJ\u000f\u0010]\u001a\u00020\bH\u0016¢\u0006\u0004\b]\u0010\nJ\u000f\u0010^\u001a\u00020\bH\u0016¢\u0006\u0004\b^\u0010\nJ\u0017\u0010`\u001a\u00020\b2\u0006\u0010_\u001a\u00020\u000bH\u0016¢\u0006\u0004\b`\u0010SJ\u000f\u0010a\u001a\u00020\bH\u0016¢\u0006\u0004\ba\u0010\nJ\u000f\u0010b\u001a\u00020\bH\u0016¢\u0006\u0004\bb\u0010\nJ\r\u0010c\u001a\u00020\b¢\u0006\u0004\bc\u0010\nJ\u000f\u0010d\u001a\u00020\bH\u0016¢\u0006\u0004\bd\u0010\nJ\u000f\u0010e\u001a\u00020\bH\u0016¢\u0006\u0004\be\u0010\nJ\u0015\u0010h\u001a\u00020\b2\u0006\u0010g\u001a\u00020f¢\u0006\u0004\bh\u0010iJ\u0015\u0010h\u001a\u00020\b2\u0006\u0010g\u001a\u00020j¢\u0006\u0004\bh\u0010kJ\u0017\u0010m\u001a\u00020\b2\u0006\u0010l\u001a\u00020\u000bH\u0016¢\u0006\u0004\bm\u0010SJ\u000f\u0010n\u001a\u00020\bH\u0016¢\u0006\u0004\bn\u0010\nJ/\u0010s\u001a\u00020\b2\u0006\u0010o\u001a\u00020\u001c2\u0006\u0010p\u001a\u00020\u001c2\u0006\u0010q\u001a\u00020<2\u0006\u0010r\u001a\u00020<H\u0016¢\u0006\u0004\bs\u0010tJ\u0017\u0010v\u001a\u00020\b2\u0006\u0010u\u001a\u00020\u000bH\u0016¢\u0006\u0004\bv\u0010SJ\u000f\u0010w\u001a\u00020\bH\u0016¢\u0006\u0004\bw\u0010\nJ\u000f\u0010x\u001a\u00020\bH\u0016¢\u0006\u0004\bx\u0010\nJ\u0019\u0010{\u001a\u00020\b2\b\u0010z\u001a\u0004\u0018\u00010yH\u0016¢\u0006\u0004\b{\u0010|J\u000f\u0010}\u001a\u00020\bH\u0016¢\u0006\u0004\b}\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b~\u0010\u007fR\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010\u007fR\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bx\u0010\u0081\u0001R\u0019\u0010\u0085\u0001\u001a\u0002058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R#\u0010\u0088\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u0002050\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\ba\u0010\u0087\u0001R\"\u0010\u008c\u0001\u001a\u000b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0089\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u008b\u0001R$\u0010\u008e\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b0\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0087\u0001R#\u0010\u008f\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u000b0\u0086\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bn\u0010\u0087\u0001R$\u0010\u0091\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u0002050\u0086\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0087\u0001R\u001c\u0010\u0095\u0001\u001a\u0005\u0018\u00010\u0092\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001c\u0010\u0099\u0001\u001a\u0005\u0018\u00010\u0096\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001e\u0010\u009d\u0001\u001a\t\u0012\u0004\u0012\u00020\u00010\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u001c\u0010¡\u0001\u001a\u0005\u0018\u00010\u009e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001c\u0010¥\u0001\u001a\u0005\u0018\u00010¢\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\"\u0010©\u0001\u001a\u000b\u0012\u0004\u0012\u00020\u0014\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001c\u0010\u00ad\u0001\u001a\u0005\u0018\u00010ª\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001R)\u0010²\u0001\u001a\u0012\u0012\u0004\u0012\u00020\u0018\u0012\u0005\u0012\u00030¯\u0001\u0018\u00010®\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u0019\u0010µ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b³\u0001\u0010´\u0001R\u0019\u0010·\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¶\u0001\u0010´\u0001R\u0019\u0010¹\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¸\u0001\u0010´\u0001R\u0019\u0010»\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010´\u0001R\u0019\u0010¾\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R\u0017\u0010Á\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bv\u0010À\u0001R\u0019\u0010Ã\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010´\u0001R\u0019\u0010Å\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010½\u0001R\u0019\u0010Ç\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÆ\u0001\u0010½\u0001R\u0019\u0010É\u0001\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÈ\u0001\u0010½\u0001R\u0018\u0010Ë\u0001\u001a\u00030¿\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÊ\u0001\u0010À\u0001¨\u0006Î\u0001"}, d2 = {"Lcom/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView;", "Lcom/kugou/android/app/player/song/base/BaseSPlayerView;", "Landroid/view/ViewGroup;", "contentView", "Lcom/kugou/android/app/player/song/base/ISProvider;", "provider", "<init>", "(Landroid/view/ViewGroup;Lcom/kugou/android/app/player/song/base/ISProvider;)V", "Lkotlin/i;", "A1", "()V", "", "t1", "()Z", "V0", "logBlocked", "n1", "(Z)Z", "S0", "U0", "Ljava/io/File;", "videoFile", "X0", "(Ljava/io/File;)V", "Landroid/view/View;", "root", "w1", "(Landroid/view/View;)V", "", "m1", "()J", "parent", "C0", "(Landroid/view/ViewGroup;Landroid/view/ViewGroup;)V", "i1", "()Landroid/view/ViewGroup;", "P0", "o1", EVParam.f109114p1, "L0", "(Landroid/view/ViewGroup;)V", "D0", "L1", "N0", Constants.BASE_IN_PLUGIN_ID, "v1", "(Landroid/view/ViewGroup;Ljava/io/File;)V", "Landroid/view/TextureView;", "video", "Landroid/graphics/SurfaceTexture;", "surfaceTexture", "I1", "(Landroid/view/TextureView;Landroid/graphics/SurfaceTexture;Ljava/io/File;)V", "", "videoWidth", "videoHeight", "k1", "(Landroid/view/TextureView;II)V", "x1", "N1", "", "reason", "c1", "(Ljava/lang/String;)V", "userId", "H1", "(J)V", EVParam.f109112e1, "s1", "K0", "seconds", "Lorg/json/JSONObject;", "M1", "(J)Lorg/json/JSONObject;", "url", "u1", "(Ljava/lang/String;)Z", "Landroid/widget/ImageView;", "title", VLConstants.MEDIA_VALUE_COLOR_SCHEME_DARK, "O0", "(Landroid/widget/ImageView;Z)V", "G0", "(Z)V", "y1", "z1", "F0", "j1", "milliseconds", "l1", "(J)Ljava/lang/String;", "initView", DKHippyEvent.EVENT_RESUME, "onPause", "R", "isVisibleToUser", "setUserVisibleHint", "i", com.tencent.qqmusic.sword.Constants.REFLECT_FIELD_FLAG, "C1", "onSkinAllChanged", "a", "Lw7/b;", NotificationCompat.CATEGORY_EVENT, "onEventMainThread", "(Lw7/b;)V", "Lkf/f;", "(Lkf/f;)V", "whenQueueChanged", "b", "l", "current", "all", "currentStr", "allStr", "Q", "(JJLjava/lang/String;Ljava/lang/String;)V", "playing", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "U", "g", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "onDestroy", "e", "Landroid/view/ViewGroup;", "overlay", "Landroid/view/View;", "hiddenNewLyricContent", "h", "I", "newLyricContentVisibility", "", "Ljava/util/Map;", "hiddenTrialLyricViews", "Lkotlin/Function0;", "j", "Lkotlin/jvm/functions/Function0;", "restoreScenePanel", KeyValueTable.COLUMN_KEY, "blockedModeSwitchEnabledStates", "blockedModeSwitchClickableStates", "m", "newLyricControlLayers", "Landroid/view/ViewTreeObserver;", "n", "Landroid/view/ViewTreeObserver;", "newLyricFavObserver", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "o", "Landroid/view/ViewTreeObserver$OnPreDrawListener;", "newLyricFavListener", "", "p", "Ljava/util/List;", "playerViews", "Landroid/media/MediaPlayer;", "q", "Landroid/media/MediaPlayer;", "trialMediaPlayer", "Landroid/view/Surface;", "r", "Landroid/view/Surface;", "trialVideoSurface", "Lcom/bumptech/glide/request/target/Target;", TDFCSSConstants.TDF_CSS_S, "Lcom/bumptech/glide/request/target/Target;", "videoLoadTarget", "Lcom/kugou/android/app/player/liyintrial/x;", "t", "Lcom/kugou/android/app/player/liyintrial/x;", "titleMirror", "Lkotlin/Pair;", "", "u", "Lkotlin/Pair;", "raisedGuideHost", "v", "Z", "initialized", com.byazt.edb.w.f7583pr, "destroyed", KRViewConst.X, "closing", KRViewConst.Y, "voiceAdDialogCovering", "z", "J", "countdownEnd", "Ljava/lang/Runnable;", "Ljava/lang/Runnable;", "countdownAction", "B", "entryChecked", "C", "readySince", "D", "guideUserId", ExifInterface.LONGITUDE_EAST, "guideTrialSeconds", "F", "entryCheckAction", "G", "Companion", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerLiyinTrialGuideView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerLiyinTrialGuideView.kt\ncom/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 FLog.kt\ncom/kugou/common/utils/flog/FLog\n*L\n1#1,1257:1\n1#2:1258\n1869#3,2:1259\n1869#3,2:1273\n1869#3,2:1275\n1869#3,2:1277\n1869#3,2:1279\n1869#3,2:1281\n1869#3,2:1283\n1869#3,2:1285\n13493#4,2:1261\n13493#4,2:1271\n1310#4,2:1290\n1310#4,2:1298\n216#5,2:1263\n216#5,2:1265\n216#5,2:1267\n216#5,2:1269\n142#6:1287\n201#6,2:1288\n203#6,3:1292\n142#6:1295\n201#6,2:1296\n203#6,3:1300\n*S KotlinDebug\n*F\n+ 1 PlayerLiyinTrialGuideView.kt\ncom/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView\n*L\n556#1:1259,2\n1079#1:1273,2\n1120#1:1275,2\n1125#1:1277,2\n1132#1:1279,2\n1137#1:1281,2\n1146#1:1283,2\n1179#1:1285,2\n1011#1:1261,2\n1072#1:1271,2\n627#1:1290,2\n818#1:1298,2\n1046#1:1263,2\n1056#1:1265,2\n1059#1:1267,2\n1060#1:1269,2\n627#1:1287\n627#1:1288,2\n627#1:1292,3\n818#1:1295\n818#1:1296,2\n818#1:1300,3\n*E\n"})
public final class PlayerLiyinTrialGuideView extends BaseSPlayerView {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    private static WeakReference<PlayerLiyinTrialGuideView> H;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final Runnable countdownAction;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private boolean entryChecked;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private long readySince;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private long guideUserId;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private long guideTrialSeconds;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @NotNull
    private final Runnable entryCheckAction;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final ViewGroup contentView;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ViewGroup overlay;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private View hiddenNewLyricContent;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private int newLyricContentVisibility;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Map<View, Integer> hiddenTrialLyricViews;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Function0<kotlin.i> restoreScenePanel;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Map<View, Boolean> blockedModeSwitchEnabledStates;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Map<View, Boolean> blockedModeSwitchClickableStates;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Map<View, Integer> newLyricControlLayers;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ViewTreeObserver newLyricFavObserver;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ViewTreeObserver.OnPreDrawListener newLyricFavListener;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<BaseSPlayerView> playerViews;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private MediaPlayer trialMediaPlayer;

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Surface trialVideoSurface;

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Target<File> videoLoadTarget;

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private x titleMirror;

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private Pair<? extends View, Float> raisedGuideHost;

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    private boolean initialized;

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    private boolean destroyed;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    private boolean closing;

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    private boolean voiceAdDialogCovering;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private long countdownEnd;

    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000b\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00168\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u001e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$Companion;", "", "<init>", "()V", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "", "covering", "Lkotlin/i;", "setVoiceAdDialogCovering", "(Landroid/app/Activity;Z)V", "isShowing", "()Z", "Lcom/kugou/android/app/player/subview/base/IProvider;", "provider", "isVisible", "(Lcom/kugou/android/app/player/subview/base/IProvider;)Z", "dismissForBack", "", "LOG_TAG", "Ljava/lang/String;", "TITLE_IMAGES_CONFIG", "", "READY_CHECK_INTERVAL_MS", "J", "PLAYER_READY_DELAY_MS", "FADE_DURATION_MS", "Ljava/lang/ref/WeakReference;", "Lcom/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView;", "activeGuide", "Ljava/lang/ref/WeakReference;", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final boolean dismissForBack(@NotNull IProvider provider) {
            PlayerLiyinTrialGuideView playerLiyinTrialGuideView;
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(provider, this, 30631707211275L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            kotlin.jvm.internal.k.g(provider, "provider");
            WeakReference weakReference = PlayerLiyinTrialGuideView.H;
            if (weakReference == null || (playerLiyinTrialGuideView = (PlayerLiyinTrialGuideView) weakReference.get()) == null || playerLiyinTrialGuideView.F() != provider || playerLiyinTrialGuideView.overlay == null) {
                return false;
            }
            playerLiyinTrialGuideView.c1("back");
            return true;
        }

        public final boolean isShowing() {
            PlayerLiyinTrialGuideView playerLiyinTrialGuideView;
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30618822309384L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
                }
            }
            WeakReference weakReference = PlayerLiyinTrialGuideView.H;
            return ((weakReference == null || (playerLiyinTrialGuideView = (PlayerLiyinTrialGuideView) weakReference.get()) == null) ? null : playerLiyinTrialGuideView.overlay) != null;
        }

        public final boolean isVisible(@NotNull IProvider provider) {
            PlayerLiyinTrialGuideView playerLiyinTrialGuideView;
            ViewGroup viewGroup;
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(provider, this, 30623117276681L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            kotlin.jvm.internal.k.g(provider, "provider");
            WeakReference weakReference = PlayerLiyinTrialGuideView.H;
            return (weakReference == null || (playerLiyinTrialGuideView = (PlayerLiyinTrialGuideView) weakReference.get()) == null || playerLiyinTrialGuideView.F() != provider || (viewGroup = playerLiyinTrialGuideView.overlay) == null || !viewGroup.isShown()) ? false : true;
        }

        @JvmStatic
        public final void setVoiceAdDialogCovering(@NotNull Activity activity, boolean covering) {
            PlayerLiyinTrialGuideView playerLiyinTrialGuideView;
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(activity, Boolean.valueOf(covering), this, 30614527341583L).isSupported) {
                kotlin.jvm.internal.k.g(activity, "activity");
                WeakReference weakReference = PlayerLiyinTrialGuideView.H;
                if (weakReference == null || (playerLiyinTrialGuideView = (PlayerLiyinTrialGuideView) weakReference.get()) == null || playerLiyinTrialGuideView.F().getActivity() != activity || playerLiyinTrialGuideView.overlay == null) {
                    return;
                }
                playerLiyinTrialGuideView.voiceAdDialogCovering = covering;
            }
        }

        private Companion() {
        }

        public final boolean isShowing(@NotNull IProvider provider) {
            PlayerLiyinTrialGuideView playerLiyinTrialGuideView;
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(provider, this, 30627412243978L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            kotlin.jvm.internal.k.g(provider, "provider");
            WeakReference weakReference = PlayerLiyinTrialGuideView.H;
            if (weakReference == null || (playerLiyinTrialGuideView = (PlayerLiyinTrialGuideView) weakReference.get()) == null || playerLiyinTrialGuideView.F() != provider) {
                return false;
            }
            return (playerLiyinTrialGuideView.overlay == null && playerLiyinTrialGuideView.videoLoadTarget == null) ? false : true;
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$a", "Lcom/kugou/android/app/player/song/subview/e5;", "Lkotlin/i;", "a", "()V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a extends e5 {
        a(ViewGroup viewGroup, ISProvider iSProvider) {
            super(viewGroup, iSProvider);
        }

        @Override // com.kugou.android.app.player.song.subview.e5, com.kugou.android.app.player.song.base.BaseSPlayerView
        public void a() {
            if (SwordSwitches.switches1 != null) {
                boolean z11 = SwordProxy.proxy0Arg(this, 30648887080463L).isSupported;
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"com/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$b", "Lcom/kugou/android/app/player/song/subview/k4;", "Lkotlin/i;", "initView", "()V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b extends k4 {
        b(ViewGroup viewGroup, ISProvider iSProvider) {
            super(viewGroup, iSProvider);
        }

        @Override // com.kugou.android.app.player.song.subview.k4, com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
        public void initView() {
            super.initView();
            g();
            U();
        }
    }

    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\f\u001a\u00020\u00042\u000e\u0010\t\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"com/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$c", "Lcom/bumptech/glide/request/target/b;", "Landroid/graphics/Bitmap;", "resource", "Lkotlin/i;", "g", "(Landroid/graphics/Bitmap;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Landroid/graphics/drawable/Drawable;", "errorDrawable", "onLoadFailed", "(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends com.bumptech.glide.request.target.b {
        final /* synthetic */ ImageView $title;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(ImageView imageView) {
            super(imageView);
            this.$title = imageView;
        }

        @Override // com.bumptech.glide.request.target.b, com.bumptech.glide.request.target.e
        /* JADX INFO: renamed from: g */
        public void setResource(Bitmap resource) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(resource, this, 30163555768846L).isSupported) {
                super.setResource(resource);
                this.$title.setVisibility(resource == null ? 4 : 0);
            }
        }

        @Override // com.bumptech.glide.request.target.e, com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
        public void onLoadFailed(Exception e11, Drawable errorDrawable) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(e11, errorDrawable, this, 30167850736143L).isSupported) {
                super.onLoadFailed(e11, errorDrawable);
                this.$title.setVisibility(4);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"com/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$d", "Landroid/view/View$OnAttachStateChangeListener;", "Landroid/view/View;", "view", "Lkotlin/i;", "onViewAttachedToWindow", "(Landroid/view/View;)V", "onViewDetachedFromWindow", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class d implements View.OnAttachStateChangeListener {
        d() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(view, this, 30137785965064L).isSupported) {
                kotlin.jvm.internal.k.g(view, "view");
                PlayerLiyinTrialGuideView.this.w1(view);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(view, this, 30142080932361L).isSupported) {
                kotlin.jvm.internal.k.g(view, "view");
                Pair pair = PlayerLiyinTrialGuideView.this.raisedGuideHost;
                if (pair != null) {
                    ((View) pair.component1()).setTranslationZ(((Number) pair.component2()).floatValue());
                }
                PlayerLiyinTrialGuideView.this.raisedGuideHost = null;
            }
        }
    }

    @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ'\u0010\n\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$e", "Landroid/view/TextureView$SurfaceTextureListener;", "Landroid/graphics/SurfaceTexture;", TMESurfaceWidget.WIDGET_NAME, "", "width", "height", "Lkotlin/i;", "onSurfaceTextureAvailable", "(Landroid/graphics/SurfaceTexture;II)V", "onSurfaceTextureSizeChanged", "", "onSurfaceTextureDestroyed", "(Landroid/graphics/SurfaceTexture;)Z", "onSurfaceTextureUpdated", "(Landroid/graphics/SurfaceTexture;)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class e implements TextureView.SurfaceTextureListener {
        final /* synthetic */ TextureView $video;
        final /* synthetic */ File $videoFile;

        e(TextureView textureView, File file) {
            this.$video = textureView;
            this.$videoFile = file;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surface, int width, int height) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(surface, Integer.valueOf(width), Integer.valueOf(height), this, 30262340018189L).isSupported) {
                kotlin.jvm.internal.k.g(surface, "surface");
                PlayerLiyinTrialGuideView.this.I1(this.$video, surface, this.$videoFile);
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(surface, this, 30270929952783L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
                }
            }
            kotlin.jvm.internal.k.g(surface, "surface");
            PlayerLiyinTrialGuideView.this.x1();
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int width, int height) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(surface, Integer.valueOf(width), Integer.valueOf(height), this, 30266634985486L).isSupported) {
                kotlin.jvm.internal.k.g(surface, "surface");
                MediaPlayer mediaPlayer = PlayerLiyinTrialGuideView.this.trialMediaPlayer;
                if (mediaPlayer == null) {
                    return;
                }
                PlayerLiyinTrialGuideView.this.k1(this.$video, mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight());
            }
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surface) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(surface, this, 30275224920584L).isSupported) {
                kotlin.jvm.internal.k.g(surface, "surface");
            }
        }
    }

    @Metadata(d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0010\u0010\u0005\u001a\f\u0012\u0006\b\u0000\u0012\u00020\u0002\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\u000e\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0018\u00010\tj\u0004\u0018\u0001`\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$f", "Lcom/bumptech/glide/request/target/h;", "Ljava/io/File;", "resource", "Lcom/bumptech/glide/request/animation/GlideAnimation;", "glideAnimation", "Lkotlin/i;", "d", "(Ljava/io/File;Lcom/bumptech/glide/request/animation/GlideAnimation;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "Landroid/graphics/drawable/Drawable;", "errorDrawable", "onLoadFailed", "(Ljava/lang/Exception;Landroid/graphics/drawable/Drawable;)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class f extends com.bumptech.glide.request.target.h<File> {
        final /* synthetic */ boolean $dark;
        final /* synthetic */ int $mode;

        f(int i11, boolean z11) {
            this.$mode = i11;
            this.$dark = z11;
        }

        @Override // com.bumptech.glide.request.target.Target
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void onResourceReady(File resource, GlideAnimation<? super File> glideAnimation) {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(resource, glideAnimation, this, 30636002178572L).isSupported) {
                kotlin.jvm.internal.k.g(resource, "resource");
                if (PlayerLiyinTrialGuideView.this.videoLoadTarget != this) {
                    return;
                }
                if (!g0.INSTANCE.d(resource)) {
                    onLoadFailed(new IOException("试听动画缓存文件为空或不存在"), null);
                    return;
                }
                if (!PlayerLiyinTrialGuideView.this.U0() || PlayerLiyinTrialGuideView.this.F().getCurMode() != this.$mode || PlayerLiyinTrialGuideView.this.guideUserId != hx.a.V0() || !PlayerLiyinTrialGuideView.this.n1(true)) {
                    PlayerLiyinTrialGuideView.this.j1();
                } else if (PlayerLiyinTrialGuideView.this.s1() != this.$dark) {
                    PlayerLiyinTrialGuideView.this.j1();
                } else {
                    PlayerLiyinTrialGuideView.this.X0(resource);
                }
            }
        }

        @Override // com.bumptech.glide.request.target.a, com.bumptech.glide.request.target.Target
        public void onLoadFailed(Exception e11, Drawable errorDrawable) {
            if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(e11, errorDrawable, this, 30640297145869L).isSupported) && PlayerLiyinTrialGuideView.this.videoLoadTarget == this) {
                a2.m("LiyinTrialGuide", "试听动画下载失败: " + e11);
                PlayerLiyinTrialGuideView.this.entryChecked = false;
                PlayerLiyinTrialGuideView.this.j1();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\u0004¨\u0006\n"}, d2 = {"com/kugou/android/app/player/liyintrial/PlayerLiyinTrialGuideView$g", "Lcom/kugou/framework/musicfees/dolby/IFeeQualityUseInterface;", "Lkotlin/i;", "showProgressDialog", "()V", "", KKModuleConstants.HealthKitModule.KEY_SUCCESS, "a", "(Z)V", "dismissProgressDialog", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class g implements IFeeQualityUseInterface {
        final /* synthetic */ long $userId;
        final /* synthetic */ PlayerLiyinTrialGuideView this$0;

        g(long j11, PlayerLiyinTrialGuideView playerLiyinTrialGuideView) {
            this.$userId = j11;
            this.this$0 = playerLiyinTrialGuideView;
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void a(boolean success) {
            if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(success), this, 30704721656332L).isSupported) && success && this.$userId == hx.a.V0()) {
                ViperCurrEntity viperCurrEntityL1 = hx.a.l1();
                ViperCurrAttribute viperCurrAttributeB = viperCurrEntityL1 != null ? viperCurrEntityL1.b() : null;
                if (viperCurrAttributeB != null && viperCurrAttributeB.h0() != -16) {
                    com.kugou.framework.musicfees.dolby.e.i(EQFunctionUtil.s((int) viperCurrAttributeB.h0()));
                }
                com.kugou.android.app.player.liyintrial.d.INSTANCE.n(200106);
                this.this$0.e1(this.$userId);
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void dismissProgressDialog() {
            if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30709016623629L).isSupported) {
                com.kugou.android.app.player.liyintrial.d.INSTANCE.p(false);
            }
        }

        @Override // com.kugou.framework.musicfees.dolby.IFeeQualityUseInterface
        public void showProgressDialog() {
            if (SwordSwitches.switches1 != null) {
                boolean z11 = SwordProxy.proxy0Arg(this, 30700426689035L).isSupported;
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerLiyinTrialGuideView(@NotNull ViewGroup contentView, @NotNull ISProvider provider) {
        super(provider);
        kotlin.jvm.internal.k.g(contentView, "contentView");
        kotlin.jvm.internal.k.g(provider, "provider");
        this.contentView = contentView;
        this.hiddenTrialLyricViews = new LinkedHashMap();
        this.blockedModeSwitchEnabledStates = new LinkedHashMap();
        this.blockedModeSwitchClickableStates = new LinkedHashMap();
        this.newLyricControlLayers = new LinkedHashMap();
        this.playerViews = new ArrayList();
        this.countdownAction = new Runnable() { // from class: com.kugou.android.app.player.liyintrial.k
            @Override // java.lang.Runnable
            public final void run() {
                PlayerLiyinTrialGuideView.W0(this.f57295b);
            }
        };
        this.entryCheckAction = new Runnable() { // from class: com.kugou.android.app.player.liyintrial.l
            @Override // java.lang.Runnable
            public final void run() {
                PlayerLiyinTrialGuideView.h1(this.f57296b);
            }
        };
    }

    private final void A1() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30309584659464L).isSupported) && this.initialized && !this.destroyed && F().k0() && !this.entryChecked && !com.kugou.android.app.player.liyintrial.d.INSTANCE.g()) {
            this.contentView.removeCallbacks(this.entryCheckAction);
            this.contentView.postDelayed(this.entryCheckAction, 200L);
        }
    }

    @JvmStatic
    public static final void B1(@NotNull Activity activity, boolean z11) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(activity, Boolean.valueOf(z11), null, 30610232374286L).isSupported) {
            INSTANCE.setVoiceAdDialogCovering(activity, z11);
        }
    }

    private final void C0(ViewGroup parent, ViewGroup root) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(parent, root, this, 30369714202126L).isSupported) {
            int[] iArr = {nl.i.kg_player_song_content_title_layout, nl.i.kg_player_song_menu_layout, nl.i.kg_player_song_controller_layout};
            Integer numValueOf = null;
            for (int i11 = 0; i11 < 3; i11++) {
                View viewFindViewById = parent.findViewById(iArr[i11]);
                int iIndexOfChild = viewFindViewById != null ? parent.indexOfChild(viewFindViewById) : -1;
                if (iIndexOfChild >= 0) {
                    if (iIndexOfChild < (numValueOf != null ? numValueOf.intValue() : Integer.MAX_VALUE)) {
                        numValueOf = Integer.valueOf(iIndexOfChild);
                    }
                }
            }
            parent.addView(root, numValueOf != null ? numValueOf.intValue() : 0);
        }
    }

    private final void D0(ViewGroup root) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(root, this, 30395484006412L).isSupported) {
            PadUIKit.Companion.handleMargin$default(PadUIKit.INSTANCE, new View[]{root.findViewById(nl.i.kg_player_song_title_back), root.findViewById(nl.i.kg_player_song_content_title_contribution_layout), root.findViewById(nl.i.kg_player_song_menu_layout), root.findViewById(nl.i.kg_player_song_mode_button), root.findViewById(nl.i.kg_player_song_queue_button), root.findViewById(nl.i.kg_player_song_seek_bar), root.findViewById(nl.i.kg_player_song_seek_bar_bg), root.findViewById(nl.i.kg_player_song_controller_tracking_float_current), root.findViewById(nl.i.kg_player_song_controller_container)}, false, 2, null);
        }
    }

    private final void D1(final ViewGroup root) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(root, this, 30408368908303L).isSupported) {
            final int iJ = com.kugou.android.app.player.liyintrial.d.INSTANCE.j();
            final long jM1 = m1();
            ((TextView) root.findViewById(nl.i.liyin_trial_claim)).setText(getContext().getString(nl.n.liyin_trial_countdown, Integer.valueOf(iJ)));
            OneShotPreDrawListener.add(root, new Runnable() { // from class: com.kugou.android.app.player.liyintrial.i
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerLiyinTrialGuideView.E1(this.f57288b, root, jM1, iJ);
                }
            });
            root.animate().alpha(1.0f).setDuration(jM1).setInterpolator(new AccelerateDecelerateInterpolator()).withEndAction(new Runnable() { // from class: com.kugou.android.app.player.liyintrial.j
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerLiyinTrialGuideView.F1(this.f57292b, root, iJ);
                }
            }).start();
            a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void E1(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, ViewGroup viewGroup, long j11, int i11) {
        l20.a aVar;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(playerLiyinTrialGuideView, viewGroup, Long.valueOf(j11), Integer.valueOf(i11), null, 30575872635406L).isSupported) {
            if (playerLiyinTrialGuideView.overlay == viewGroup && !playerLiyinTrialGuideView.closing && playerLiyinTrialGuideView.S0() && viewGroup.isShown() && ((viewGroup.hasWindowFocus() || playerLiyinTrialGuideView.voiceAdDialogCovering) && playerLiyinTrialGuideView.guideUserId == hx.a.V0())) {
                com.kugou.android.app.player.liyintrial.d.INSTANCE.o();
                com.kugou.common.utils.flog.a aVar2 = com.kugou.common.utils.flog.a.INSTANCE;
                if (aVar2.d()) {
                    l20.a[] aVarArrE = aVar2.e();
                    int length = aVarArrE.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length) {
                            aVar = null;
                            break;
                        }
                        aVar = aVarArrE[i12];
                        if (aVar.a(3)) {
                            break;
                        } else {
                            i12++;
                        }
                    }
                    if (aVar != null) {
                        aVar2.k(3, "LiyinTrialGuide", "playerBgAd stage=liyin_guide_visible hostType=" + playerLiyinTrialGuideView.F().getHostType() + " fadeMs=" + j11 + " countdownSeconds=" + i11, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null).a();
                    }
                }
            }
            if (playerLiyinTrialGuideView.overlay != viewGroup || playerLiyinTrialGuideView.closing || playerLiyinTrialGuideView.playerViews.isEmpty()) {
                return;
            }
            playerLiyinTrialGuideView.L1();
        }
    }

    private final void F0() {
        ViewGroup viewGroup;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30481383353864L).isSupported) && (viewGroup = this.overlay) != null) {
            int i11 = s1() ? -1 : -16777216;
            int[] iArr = {nl.i.kg_player_song_controller_play_pre, nl.i.kg_player_song_controller_play, nl.i.kg_player_song_controller_play_next};
            for (int i12 = 0; i12 < 3; i12++) {
                ImageView imageView = (ImageView) viewGroup.findViewById(iArr[i12]);
                if (imageView != null) {
                    imageView.setImageTintList(ColorStateList.valueOf(i11));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void F1(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, ViewGroup viewGroup, int i11) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(playerLiyinTrialGuideView, viewGroup, Integer.valueOf(i11), null, 30580167602703L).isSupported) && playerLiyinTrialGuideView.overlay == viewGroup && !playerLiyinTrialGuideView.closing && playerLiyinTrialGuideView.S0()) {
            playerLiyinTrialGuideView.countdownEnd = SystemUtils.Q() + (((long) i11) * 1000);
            playerLiyinTrialGuideView.N1();
        }
    }

    private final void G0(boolean dark) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(dark), this, 30468498451469L).isSupported) {
            y1();
            if (this.hiddenNewLyricContent == null || dark) {
                return;
            }
            final Paint paint = new Paint();
            paint.setColorFilter(new PorterDuffColorFilter(DownloadCardView.COLOR_BUTTON_BACKGROUND_DARK, PorterDuff.Mode.SRC_IN));
            int[] iArr = {nl.i.kg_player_s_info_track_name, nl.i.kg_player_s_info_artist_name, nl.i.kg_player_song_title_back, nl.i.kg_player_song_change_full_view, nl.i.kg_player_song_controller_current_full, nl.i.kg_player_song_controller_duration_full, nl.i.kg_player_song_seek_bar_full, nl.i.kg_player_song_seek_bar_bg_full, nl.i.cl_kg_player_full_play_new, nl.i.cl_player_song_lyric_book_view_new, nl.i.cl_player_song_lyric_size_view_new, nl.i.kg_player_song_lyric_select_view_new};
            for (int i11 = 0; i11 < 12; i11++) {
                View viewFindViewById = this.contentView.findViewById(iArr[i11]);
                if (viewFindViewById != null) {
                    this.newLyricControlLayers.put(viewFindViewById, Integer.valueOf(viewFindViewById.getLayerType()));
                    viewFindViewById.setLayerType(2, paint);
                }
            }
            final View viewFindViewById2 = this.contentView.findViewById(nl.i.kg_player_song_like_button_full);
            if (viewFindViewById2 == null) {
                return;
            }
            final int layerType = viewFindViewById2.getLayerType();
            this.newLyricControlLayers.put(viewFindViewById2, Integer.valueOf(layerType));
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.kugou.android.app.player.liyintrial.t
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    return PlayerLiyinTrialGuideView.J0(viewFindViewById2, ref$ObjectRef, layerType, paint);
                }
            };
            this.newLyricFavListener = onPreDrawListener;
            ViewTreeObserver viewTreeObserver = viewFindViewById2.getViewTreeObserver();
            this.newLyricFavObserver = viewTreeObserver;
            if (viewTreeObserver != null) {
                viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
            }
        }
    }

    private final void H1(long userId) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Long.valueOf(userId), this, 30438433679886L).isSupported) && userId == hx.a.V0() && hasTrialQualification$default(this, false, 1, null)) {
            com.kugou.android.app.player.liyintrial.d dVar = com.kugou.android.app.player.liyintrial.d.INSTANCE;
            dVar.p(true);
            if (n90.f.z(new g(userId, this))) {
                return;
            }
            dVar.p(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void I1(final TextureView video, SurfaceTexture surfaceTexture, File videoFile) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(video, surfaceTexture, videoFile, this, 30416958843401L).isSupported) {
            x1();
            final MediaPlayer mediaPlayer = new MediaPlayer();
            Surface surface = new Surface(surfaceTexture);
            try {
                mediaPlayer.setDataSource(videoFile.getAbsolutePath());
                mediaPlayer.setSurface(surface);
                mediaPlayer.setLooping(false);
                mediaPlayer.setVolume(0.0f, 0.0f);
                mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.kugou.android.app.player.liyintrial.f
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer2) {
                        PlayerLiyinTrialGuideView.J1(this.f57265b, mediaPlayer, video, mediaPlayer2);
                    }
                });
                mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.kugou.android.app.player.liyintrial.m
                    @Override // android.media.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer2, int i11, int i12) {
                        return PlayerLiyinTrialGuideView.K1(this.f57297b, mediaPlayer, video, mediaPlayer2, i11, i12);
                    }
                });
                this.trialMediaPlayer = mediaPlayer;
                this.trialVideoSurface = surface;
                mediaPlayer.prepareAsync();
            } catch (Exception e11) {
                a2.m("LiyinTrialGuide", "试听动画初始化失败: " + e11);
                if (this.trialMediaPlayer == mediaPlayer) {
                    video.setVisibility(4);
                    this.trialMediaPlayer = null;
                    this.trialVideoSurface = null;
                }
                mediaPlayer.release();
                surface.release();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference failed for: r8v2, types: [T, java.lang.Boolean] */
    public static final boolean J0(View view, Ref$ObjectRef ref$ObjectRef, int i11, Paint paint) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy4Arg = SwordProxy.proxy4Arg(view, ref$ObjectRef, Integer.valueOf(i11), paint, null, 30605937406989L);
            if (swordProxyResultProxy4Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy4Arg.result).booleanValue();
            }
        }
        boolean zB = kotlin.jvm.internal.k.b(view.getTag(nl.i.kg_player_song_like_button), Boolean.TRUE);
        if (kotlin.jvm.internal.k.b(ref$ObjectRef.element, Boolean.valueOf(zB))) {
            return true;
        }
        if (!zB) {
            i11 = 2;
        }
        if (zB) {
            paint = null;
        }
        view.setLayerType(i11, paint);
        ref$ObjectRef.element = Boolean.valueOf(zB);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J1(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, MediaPlayer mediaPlayer, TextureView textureView, MediaPlayer mediaPlayer2) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(playerLiyinTrialGuideView, mediaPlayer, textureView, mediaPlayer2, null, 30584462570504L).isSupported) && playerLiyinTrialGuideView.trialMediaPlayer == mediaPlayer && playerLiyinTrialGuideView.overlay != null && playerLiyinTrialGuideView.S0()) {
            playerLiyinTrialGuideView.k1(textureView, mediaPlayer.getVideoWidth(), mediaPlayer.getVideoHeight());
            mediaPlayer.start();
        }
    }

    private final void K0() {
        ViewGroup viewGroup;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30451318582281L).isSupported) && (viewGroup = this.overlay) != null) {
            boolean zS1 = s1();
            viewGroup.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, zS1 ? new int[]{-13301425, -16185585} : new int[]{-1322758, -656129}));
            G0(zS1);
            F0();
            ImageView imageView = (ImageView) viewGroup.findViewById(nl.i.liyin_trial_skip_circle);
            ImageView imageView2 = (ImageView) viewGroup.findViewById(nl.i.liyin_trial_skip_icon);
            imageView.setImageTintList(ColorStateList.valueOf(zS1 ? 687865855 : -1));
            imageView2.setImageTintList(ColorStateList.valueOf(zS1 ? -1 : -16777216));
            ImageView imageView3 = (ImageView) viewGroup.findViewById(nl.i.liyin_trial_title);
            if (imageView3 != null) {
                O0(imageView3, zS1);
            }
            TextView textView = (TextView) viewGroup.findViewById(nl.i.liyin_trial_claim);
            textView.setTextColor(-6601729);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(-1);
            gradientDrawable.setCornerRadius(SystemUtils.R(81.0f));
            textView.setBackground(gradientDrawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean K1(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, MediaPlayer mediaPlayer, TextureView textureView, MediaPlayer mediaPlayer2, int i11, int i12) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy6Arg = SwordProxy.proxy6Arg(playerLiyinTrialGuideView, mediaPlayer, textureView, mediaPlayer2, Integer.valueOf(i11), Integer.valueOf(i12), null, 30588757537801L);
            if (swordProxyResultProxy6Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy6Arg.result).booleanValue();
            }
        }
        a2.m("LiyinTrialGuide", "试听动画播放失败: what=" + i11 + ", extra=" + i12);
        if (playerLiyinTrialGuideView.trialMediaPlayer != mediaPlayer) {
            return true;
        }
        textureView.setVisibility(4);
        playerLiyinTrialGuideView.x1();
        return true;
    }

    private final void L0(ViewGroup root) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(root, this, 30391189039115L).isSupported) {
            ViewGroup viewGroup = (ViewGroup) root.findViewById(nl.i.liyin_trial_foreground);
            if (viewGroup != null) {
                viewGroup.setPadding(0, SystemUtils.P2(), 0, 0);
            }
            D0(root);
            N0(root);
            for (BaseSPlayerView baseSPlayerView : this.playerViews) {
                baseSPlayerView.initView();
                if (F().getCurMode() == 2 && (baseSPlayerView instanceof e5)) {
                    ((e5) baseSPlayerView).f();
                } else {
                    baseSPlayerView.i();
                }
                baseSPlayerView.A(PlaybackServiceUtil.k3());
            }
            root.findViewById(nl.i.kg_player_song_menu_layout).setVisibility(8);
            root.findViewById(nl.i.kg_player_song_music_room_entry_2).setVisibility(8);
            L1();
        }
    }

    private final void L1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30399778973709L).isSupported) {
            long jK0 = PlaybackServiceUtil.K0();
            long jU0 = PlaybackServiceUtil.U0();
            Q(jK0, jU0, l1(jK0), l1(jU0));
        }
    }

    private final JSONObject M1(long seconds) {
        JSONArray jSONArrayOptJSONArray;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(seconds), this, 30455613549578L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (JSONObject) swordProxyResultProxy1Arg.result;
            }
        }
        String strG = com.kugou.common.config.n.H().g("young.player.liyin_trial_title_images", "");
        if (strG != null && !kotlin.text.o.n0(strG)) {
            try {
                jSONArrayOptJSONArray = new JSONObject(strG).optJSONArray("items");
            } catch (JSONException unused) {
                jSONArrayOptJSONArray = null;
            }
            if (jSONArrayOptJSONArray == null) {
                return null;
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i11 = 0; i11 < length; i11++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i11);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("seconds");
                    kotlin.jvm.internal.k.f(strOptString, "optString(...)");
                    Long lX = kotlin.text.o.x(strOptString);
                    if (lX != null) {
                        long jLongValue = lX.longValue();
                        if (jLongValue > 0 && jLongValue == seconds) {
                            return jSONObjectOptJSONObject;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        return null;
    }

    private final void N0(ViewGroup root) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(root, this, 30404073941006L).isSupported) {
            this.playerViews.add(new a(root, F()));
            this.playerViews.add(new b(root, F()));
            this.playerViews.add(new s1(root, F()));
        }
    }

    private final void N1() {
        ViewGroup viewGroup;
        if ((SwordSwitches.switches1 != null && SwordProxy.proxy0Arg(this, 30429843745292L).isSupported) || (viewGroup = this.overlay) == null || this.closing) {
            return;
        }
        if (!S0()) {
            j1();
            return;
        }
        if (this.guideUserId != hx.a.V0() || !hasTrialQualification$default(this, false, 1, null)) {
            j1();
            return;
        }
        long jD = kotlin.ranges.a.d(this.countdownEnd - SystemUtils.Q(), 0L);
        if (jD == 0) {
            c1("auto");
            return;
        }
        ((TextView) viewGroup.findViewById(nl.i.liyin_trial_claim)).setText(getContext().getString(nl.n.liyin_trial_countdown, Integer.valueOf((int) ((999 + jD) / 1000))));
        this.contentView.removeCallbacks(this.countdownAction);
        this.contentView.postDelayed(this.countdownAction, Math.min(jD, 1000L));
    }

    private final void O0(ImageView title, boolean dark) {
        String string;
        String strOptString;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(title, Boolean.valueOf(dark), this, 30464203484172L).isSupported) {
            com.bumptech.glide.k.g(title);
            long j11 = this.guideTrialSeconds;
            JSONObject jSONObjectM1 = M1(j11);
            String string2 = (jSONObjectM1 == null || (strOptString = jSONObjectM1.optString(dark ? "dark_url" : "light_url")) == null) ? null : kotlin.text.o.j1(strOptString).toString();
            if (string2 == null) {
                string2 = "";
            }
            if (!u1(string2)) {
                title.setImageResource(dark ? nl.g.kg_player_liyin_trial_title_default_dark : nl.g.kg_player_liyin_trial_title_default_light);
                title.setContentDescription(getContext().getString(nl.n.liyin_trial_title_default));
                title.setVisibility(0);
                return;
            }
            title.setVisibility(4);
            if (j11 % TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC == 0) {
                string = getContext().getString(nl.n.liyin_trial_title_days, Long.valueOf(j11 / TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC));
            } else if (j11 % 3600 == 0) {
                string = getContext().getString(nl.n.liyin_trial_title_hours, Long.valueOf(j11 / 3600));
            } else {
                string = j11 % 60 == 0 ? getContext().getString(nl.n.liyin_trial_title_minutes, Long.valueOf(j11 / 60)) : getContext().getString(nl.n.liyin_trial_title_seconds, Long.valueOf(j11));
            }
            title.setContentDescription(string);
            com.bumptech.glide.k.z(title.getContext()).q(string2).k0().dontAnimate().k(new c(title));
        }
    }

    private final void P0() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30378304137224L).isSupported) {
            int[] iArr = {nl.i.fl_player_song_change_full_view, nl.i.kg_player_song_change_full_view};
            for (int i11 = 0; i11 < 2; i11++) {
                View viewFindViewById = this.contentView.findViewById(iArr[i11]);
                if (viewFindViewById != null) {
                    if (!this.blockedModeSwitchEnabledStates.containsKey(viewFindViewById)) {
                        this.blockedModeSwitchEnabledStates.put(viewFindViewById, Boolean.valueOf(viewFindViewById.isEnabled()));
                        this.blockedModeSwitchClickableStates.put(viewFindViewById, Boolean.valueOf(viewFindViewById.isClickable()));
                    }
                    viewFindViewById.setEnabled(false);
                    viewFindViewById.setClickable(false);
                }
            }
        }
    }

    private final boolean S0() {
        com.kugou.android.app.l lVarK;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30331059495949L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        Activity activityB = ForegroundHelper.c().b();
        if (!this.destroyed) {
            if (F().k0()) {
                return true;
            }
            if (this.voiceAdDialogCovering && this.contentView.isShown() && (lVarK = com.kugou.android.app.l.k()) != null && lVarK.f50927c && SystemUtils.W4(getContext()) && (activityB == F().getActivity() || (activityB instanceof FeeInterceptWebActivity))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean U0() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30352534332938L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.initialized && !this.destroyed && t1() && com.kugou.android.app.player.liyintrial.d.INSTANCE.b() && this.overlay == null && !F().a() && !PlayerAdsManager.INSTANCE.G() && (F().getHostType() == 1 || F().getHostType() == 9 || F().getHostType() == 10 || F().getHostType() == 11);
    }

    private final void V0() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30318174594058L).isSupported) && this.initialized && !this.destroyed && F().k0() && !this.entryChecked && !com.kugou.android.app.player.liyintrial.d.INSTANCE.g()) {
            if (!t1()) {
                this.readySince = 0L;
                A1();
                return;
            }
            long jQ = SystemUtils.Q();
            if (this.readySince == 0) {
                this.readySince = jQ;
            }
            if (jQ - this.readySince < 1000) {
                A1();
                return;
            }
            this.entryChecked = true;
            if (U0() && hx.a.b2()) {
                if (!com.kugou.android.app.eq.utils.a.d()) {
                    C1();
                } else if (a2.f106038e) {
                    a2.i("LiyinTrialGuide", "stage=trial_gate allowed=false reason=has_privilege");
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W0(PlayerLiyinTrialGuideView playerLiyinTrialGuideView) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(playerLiyinTrialGuideView, null, 30541512896526L).isSupported) {
            playerLiyinTrialGuideView.N1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void X0(File videoFile) {
        int i11;
        ViewGroup viewGroup;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(videoFile, this, 30356829300235L).isSupported) {
            ViewGroup viewGroupI1 = i1();
            if (viewGroupI1 != null) {
                i11 = nl.l.kg_player_lq_new_lyric_liyin_trial_guide;
            } else if (F().getHostType() == 1) {
                i11 = nl.l.kg_player_s_liyin_trial_guide;
            } else {
                i11 = F().getHostType() == 11 ? nl.l.kg_player_fw_liyin_trial_guide : nl.l.kg_player_liyin_trial_guide;
            }
            if (viewGroupI1 != null) {
                viewGroup = viewGroupI1;
            } else if (F().getHostType() == 1 || (viewGroup = (ViewGroup) this.contentView.findViewById(nl.i.kg_player_content)) == null) {
                viewGroup = this.contentView;
            }
            View viewInflate = LayoutInflater.from(getContext()).inflate(i11, viewGroup, false);
            kotlin.jvm.internal.k.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup viewGroup2 = (ViewGroup) viewInflate;
            kf.b.observe$default(viewGroup2, null, 2, null);
            viewGroup2.addOnAttachStateChangeListener(new d());
            this.overlay = viewGroup2;
            this.closing = false;
            viewGroup2.setAlpha(0.0f);
            viewGroup2.setClickable(false);
            viewGroup2.setFocusable(false);
            H = new WeakReference<>(this);
            try {
                p1();
                if (F().getHostType() != 1) {
                    P0();
                    o1();
                }
                if (viewGroupI1 != null) {
                    View viewFindViewById = viewGroupI1.findViewById(nl.i.kg_player_song_lyric_layout_new_exclude_bg);
                    View viewFindViewById2 = viewFindViewById.findViewById(nl.i.kg_player_song_full_lyric_layout_new);
                    this.hiddenNewLyricContent = viewFindViewById2;
                    if (viewFindViewById2 != null) {
                        this.newLyricContentVisibility = viewFindViewById2.getVisibility();
                        viewFindViewById2.setVisibility(4);
                    }
                    viewGroupI1.addView(viewGroup2, viewGroupI1.indexOfChild(viewFindViewById));
                } else if (F().getHostType() == 1) {
                    this.titleMirror = new x(this.contentView, viewGroup2);
                    viewGroup.addView(viewGroup2);
                    L0(viewGroup2);
                    x xVar = this.titleMirror;
                    if (xVar != null) {
                        xVar.e();
                    }
                } else {
                    C0(viewGroup, viewGroup2);
                }
                com.kugou.framework.musicfees.dolby.entity.a aVarQ = n90.f.q();
                this.guideTrialSeconds = aVarQ != null ? aVarQ.h() : 0L;
                K0();
                viewGroup2.findViewById(nl.i.liyin_trial_skip).setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liyintrial.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PlayerLiyinTrialGuideView.Y0(this.f57308b, view);
                    }
                });
                viewGroup2.findViewById(nl.i.liyin_trial_claim).setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liyintrial.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PlayerLiyinTrialGuideView.Z0(this.f57309b, view);
                    }
                });
                View viewFindViewById3 = viewGroup2.findViewById(nl.i.liyin_trial_video_container);
                if (viewFindViewById3 != null) {
                    viewFindViewById3.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liyintrial.r
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PlayerLiyinTrialGuideView.a1(view);
                        }
                    });
                }
                View viewFindViewById4 = viewGroup2.findViewById(nl.i.kg_player_song_title_back);
                if (viewFindViewById4 != null) {
                    viewFindViewById4.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.liyintrial.s
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            PlayerLiyinTrialGuideView.b1(this.f57310b, view);
                        }
                    });
                }
                v1(viewGroup2, videoFile);
                D1(viewGroup2);
            } catch (Exception e11) {
                a2.m("LiyinTrialGuide", "试听预览初始化失败: " + e11);
                j1();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Y0(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(playerLiyinTrialGuideView, view, null, 30550102831624L).isSupported) {
            playerLiyinTrialGuideView.c1("skip");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Z0(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(playerLiyinTrialGuideView, view, null, 30554397798921L).isSupported) {
            playerLiyinTrialGuideView.c1("manual");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void a1(View view) {
        if (SwordSwitches.switches1 != null) {
            boolean z11 = SwordProxy.proxy1Arg(view, null, 30558692766218L).isSupported;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void b1(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, View view) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(playerLiyinTrialGuideView, view, null, 30562987733515L).isSupported) {
            playerLiyinTrialGuideView.c1("back");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c1(final String reason) {
        final ViewGroup viewGroup;
        if ((SwordSwitches.switches1 != null && SwordProxy.proxy1Arg(reason, this, 30434138712589L).isSupported) || (viewGroup = this.overlay) == null || this.closing) {
            return;
        }
        final long jM1 = m1();
        this.closing = true;
        this.contentView.removeCallbacks(this.countdownAction);
        viewGroup.findViewById(nl.i.liyin_trial_claim).setEnabled(false);
        viewGroup.findViewById(nl.i.liyin_trial_skip).setEnabled(false);
        viewGroup.animate().withEndAction(null).cancel();
        viewGroup.animate().alpha(0.0f).setDuration(jM1).withEndAction(new Runnable() { // from class: com.kugou.android.app.player.liyintrial.o
            @Override // java.lang.Runnable
            public final void run() {
                PlayerLiyinTrialGuideView.d1(this.f57304b, viewGroup, reason, jM1);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void d1(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, ViewGroup viewGroup, String str, long j11) {
        l20.a aVar;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(playerLiyinTrialGuideView, viewGroup, str, Long.valueOf(j11), null, 30593052505098L).isSupported) && playerLiyinTrialGuideView.overlay == viewGroup) {
            long j12 = playerLiyinTrialGuideView.guideUserId;
            int i11 = 0;
            boolean z11 = playerLiyinTrialGuideView.S0() && (kotlin.jvm.internal.k.b(str, "manual") || kotlin.jvm.internal.k.b(str, "auto"));
            playerLiyinTrialGuideView.j1();
            if (z11) {
                playerLiyinTrialGuideView.H1(j12);
            }
            com.kugou.common.utils.flog.a aVar2 = com.kugou.common.utils.flog.a.INSTANCE;
            if (aVar2.d()) {
                l20.a[] aVarArrE = aVar2.e();
                int length = aVarArrE.length;
                while (true) {
                    if (i11 >= length) {
                        aVar = null;
                        break;
                    }
                    aVar = aVarArrE[i11];
                    if (aVar.a(3)) {
                        break;
                    } else {
                        i11++;
                    }
                }
                if (aVar != null) {
                    aVar2.k(3, "LiyinTrialGuide", "playerBgAd stage=liyin_guide_dismiss reason=" + str + " fadeMs=" + j11, (16 & 8) != 0 ? null : null, (16 & 16) != 0 ? null : null).a();
                }
            }
            EventBus.getDefault().post(new LiyinTrialGuideResultEvent(str));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void e1(final long userId) {
        final ViperOfficialEffect viperOfficialEffectS;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Long.valueOf(userId), this, 30442728647183L).isSupported) && (viperOfficialEffectS = EQFunctionUtil.s(-16)) != null) {
            Parcelable parcelableB = com.kugou.android.app.eq.manager.e.b(viperOfficialEffectS);
            final DownloadableSoundEffect downloadableSoundEffect = parcelableB instanceof DownloadableSoundEffect ? (DownloadableSoundEffect) parcelableB : null;
            if (downloadableSoundEffect == null) {
                return;
            }
            d2.e().b(new Runnable() { // from class: com.kugou.android.app.player.liyintrial.n
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerLiyinTrialGuideView.f1(downloadableSoundEffect, userId, this, viperOfficialEffectS);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f1(DownloadableSoundEffect downloadableSoundEffect, final long j11, final PlayerLiyinTrialGuideView playerLiyinTrialGuideView, final ViperOfficialEffect viperOfficialEffect) {
        final boolean z11;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(downloadableSoundEffect, Long.valueOf(j11), playerLiyinTrialGuideView, viperOfficialEffect, null, 30601642439692L).isSupported) {
            boolean z12 = false;
            try {
                if (downloadableSoundEffect.b() || (downloadableSoundEffect.a() && downloadableSoundEffect.b())) {
                    z12 = true;
                }
                z11 = z12;
            } catch (Exception e11) {
                a2.m("LiyinTrialGuide", "试听音效资源准备失败: " + e11);
                z11 = false;
            }
            d2.l(new Runnable() { // from class: com.kugou.android.app.player.liyintrial.h
                @Override // java.lang.Runnable
                public final void run() {
                    PlayerLiyinTrialGuideView.g1(j11, z11, playerLiyinTrialGuideView, viperOfficialEffect);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g1(long j11, boolean z11, PlayerLiyinTrialGuideView playerLiyinTrialGuideView, ViperOfficialEffect viperOfficialEffect) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(Long.valueOf(j11), Boolean.valueOf(z11), playerLiyinTrialGuideView, viperOfficialEffect, null, 30597347472395L).isSupported) && hx.a.b2() && j11 == hx.a.V0()) {
            if (!z11) {
                r4.s(playerLiyinTrialGuideView.getContext(), "资源下载异常，请重试");
                return;
            }
            com.kugou.framework.musicfees.dolby.entity.a aVarQ = n90.f.q();
            long jA = com.kugou.android.useraccount.t.a();
            if (com.kugou.android.app.eq.utils.a.d() || (aVarQ != null && jA >= aVarQ.c() && jA < aVarQ.d())) {
                com.kugou.android.app.eq.i.e(viperOfficialEffect, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h1(PlayerLiyinTrialGuideView playerLiyinTrialGuideView) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(playerLiyinTrialGuideView, null, 30545807863823L).isSupported) {
            playerLiyinTrialGuideView.V0();
        }
    }

    static /* synthetic */ boolean hasTrialQualification$default(PlayerLiyinTrialGuideView playerLiyinTrialGuideView, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = false;
        }
        return playerLiyinTrialGuideView.n1(z11);
    }

    private final ViewGroup i1() {
        ViewGroup viewGroup;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30374009169423L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (ViewGroup) swordProxyResultProxy0Arg.result;
            }
        }
        if (F().getHostType() == 9 && F().getCurMode() == 2 && !YoungSettingPrefs.C0().W0() && (viewGroup = (ViewGroup) this.contentView.findViewById(nl.i.kg_player_song_lyric_layout_new)) != null && viewGroup.isShown()) {
            return viewGroup;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void j1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30532922961932L).isSupported) {
            this.voiceAdDialogCovering = false;
            this.contentView.removeCallbacks(this.entryCheckAction);
            this.readySince = 0L;
            this.contentView.removeCallbacks(this.countdownAction);
            Target<File> target = this.videoLoadTarget;
            this.videoLoadTarget = null;
            if (target != null) {
                com.bumptech.glide.k.h(target);
            }
            WeakReference<PlayerLiyinTrialGuideView> weakReference = H;
            if ((weakReference != null ? weakReference.get() : null) == this) {
                H = null;
            }
            ViewGroup viewGroup = this.overlay;
            if (viewGroup == null) {
                return;
            }
            this.overlay = null;
            ImageView imageView = (ImageView) viewGroup.findViewById(nl.i.liyin_trial_title);
            if (imageView != null) {
                com.bumptech.glide.k.g(imageView);
            }
            viewGroup.animate().withEndAction(null).cancel();
            x1();
            x xVar = this.titleMirror;
            if (xVar != null) {
                xVar.d();
            }
            this.titleMirror = null;
            Iterator<T> it = this.playerViews.iterator();
            while (it.hasNext()) {
                ((BaseSPlayerView) it.next()).onDestroy();
            }
            this.playerViews.clear();
            ViewParent parent = viewGroup.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(viewGroup);
            }
            z1();
            y1();
            View view = this.hiddenNewLyricContent;
            if (view != null) {
                view.setVisibility(this.newLyricContentVisibility);
            }
            this.hiddenNewLyricContent = null;
            if (F().k0()) {
                YoungPlayerPageAPI.Companion companion = YoungPlayerPageAPI.INSTANCE;
                companion.getDefault().e();
                NavigationBarStyle navigationBarStyleG = companion.getDefault().g();
                AbsFrameworkActivity activity = F().getActivity();
                navigationBarStyleG.apply(activity != null ? activity.getWindow() : null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k1(TextureView video, int videoWidth, int videoHeight) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(video, Integer.valueOf(videoWidth), Integer.valueOf(videoHeight), this, 30421253810698L).isSupported) {
            ViewParent parent = video.getParent();
            FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
            if (frameLayout != null && videoWidth > 0 && videoHeight > 0 && frameLayout.getWidth() > 0 && frameLayout.getHeight() > 0) {
                float f11 = videoWidth;
                float f12 = videoHeight;
                float fMax = Math.max(frameLayout.getWidth() / f11, frameLayout.getHeight() / f12);
                int iB = po0.a.b(f11 * fMax);
                int iB2 = po0.a.b(f12 * fMax);
                ViewGroup.LayoutParams layoutParams = video.getLayoutParams();
                FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                if (layoutParams2 == null) {
                    layoutParams2 = new FrameLayout.LayoutParams(iB, iB2);
                }
                if (layoutParams2.width == iB && layoutParams2.height == iB2 && layoutParams2.gravity == 17) {
                    return;
                }
                layoutParams2.width = iB;
                layoutParams2.height = iB2;
                layoutParams2.gravity = 17;
                video.setLayoutParams(layoutParams2);
            }
        }
    }

    private final String l1(long milliseconds) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Long.valueOf(milliseconds), this, 30537217929229L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (String) swordProxyResultProxy1Arg.result;
            }
        }
        String strO = s0.O(getContext(), kotlin.ranges.a.d(milliseconds, 0L) / 1000);
        kotlin.jvm.internal.k.f(strO, "makeTimeString(...)");
        return strO;
    }

    private final long m1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30365419234829L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        View viewFindViewById = this.contentView.findViewById(nl.i.player_full_ad_view);
        return (viewFindViewById != null && viewFindViewById.getVisibility() == 0 && viewFindViewById.isShown()) ? 0L : 400L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean n1(boolean logBlocked) {
        String str;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Boolean.valueOf(logBlocked), this, 30322469561355L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (com.kugou.android.app.player.liyintrial.d.INSTANCE.g()) {
            str = "claiming";
        } else if (com.kugou.android.app.player.liyintrial.e.a().f()) {
            str = "trial_active";
        } else if (com.kugou.android.app.eq.utils.a.d()) {
            str = "has_privilege";
        } else if (n90.f.f()) {
            str = !com.kugou.android.app.eq.i.a() ? "unsupported" : null;
        } else {
            str = "not_eligible";
        }
        if (logBlocked && str != null && a2.f106038e) {
            a2.i("LiyinTrialGuide", "stage=trial_gate allowed=false reason=" + str);
        }
        return str == null;
    }

    private final void o1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30382599104521L).isSupported) {
            int[] iArr = {nl.i.kg_video_lyric_view, nl.i.kg_player_song_lyric_layout};
            for (int i11 = 0; i11 < 2; i11++) {
                View viewFindViewById = this.contentView.findViewById(iArr[i11]);
                if (viewFindViewById != null && !this.hiddenTrialLyricViews.containsKey(viewFindViewById)) {
                    this.hiddenTrialLyricViews.put(viewFindViewById, Integer.valueOf(viewFindViewById.getVisibility()));
                    viewFindViewById.setVisibility(4);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, android.view.View] */
    private final void p1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30386894071818L).isSupported) {
            final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ref$ObjectRef.element = this.contentView.findViewById(nl.i.ll_player_scene_panel_root);
            final View viewFindViewById = this.contentView.findViewById(nl.i.vs_player_scene_panel);
            if (ref$ObjectRef.element == 0 && viewFindViewById == null) {
                return;
            }
            final Ref$IntRef ref$IntRef = new Ref$IntRef();
            View view = (View) ref$ObjectRef.element;
            ref$IntRef.element = view != null ? view.getVisibility() : 4;
            final ViewTreeObserver.OnPreDrawListener onPreDrawListener = new ViewTreeObserver.OnPreDrawListener() { // from class: com.kugou.android.app.player.liyintrial.u
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public final boolean onPreDraw() {
                    return PlayerLiyinTrialGuideView.q1(ref$ObjectRef, viewFindViewById, this, ref$IntRef);
                }
            };
            final ViewTreeObserver viewTreeObserver = this.contentView.getViewTreeObserver();
            viewTreeObserver.addOnPreDrawListener(onPreDrawListener);
            onPreDrawListener.onPreDraw();
            this.restoreScenePanel = new Function0() { // from class: com.kugou.android.app.player.liyintrial.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return PlayerLiyinTrialGuideView.r1(viewTreeObserver, onPreDrawListener, ref$ObjectRef, ref$IntRef);
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v6, types: [T, android.view.View] */
    public static final boolean q1(Ref$ObjectRef ref$ObjectRef, View view, PlayerLiyinTrialGuideView playerLiyinTrialGuideView, Ref$IntRef ref$IntRef) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy4Arg = SwordProxy.proxy4Arg(ref$ObjectRef, view, playerLiyinTrialGuideView, ref$IntRef, null, 30567282700812L);
            if (swordProxyResultProxy4Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy4Arg.result).booleanValue();
            }
        }
        if (ref$ObjectRef.element == 0) {
            if ((view != null ? view.getParent() : null) == null) {
                ?? FindViewById = playerLiyinTrialGuideView.contentView.findViewById(nl.i.ll_player_scene_panel_root);
                ref$ObjectRef.element = FindViewById;
                ref$IntRef.element = FindViewById != 0 ? FindViewById.getVisibility() : 4;
            }
        }
        View view2 = (View) ref$ObjectRef.element;
        if (view2 == null || view2.getVisibility() == 4) {
            return true;
        }
        int visibility = view2.getVisibility();
        ref$IntRef.element = visibility;
        if (visibility != 0) {
            return true;
        }
        view2.setVisibility(4);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final kotlin.i r1(ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnPreDrawListener onPreDrawListener, Ref$ObjectRef ref$ObjectRef, Ref$IntRef ref$IntRef) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy4Arg = SwordProxy.proxy4Arg(viewTreeObserver, onPreDrawListener, ref$ObjectRef, ref$IntRef, null, 30571577668109L);
            if (swordProxyResultProxy4Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy4Arg.result;
            }
        }
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
        }
        View view = (View) ref$ObjectRef.element;
        if (view != null && view.getVisibility() == 4) {
            view.setVisibility(ref$IntRef.element);
        }
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean s1() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30447023614984L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return F().getHostType() == 11 || com.kugou.android.app.player.liquid.q.j();
    }

    private final boolean t1() {
        ViewPagerFrameworkDelegate delegate;
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30313879626761L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        DelegateFragment fragment = F().getFragment();
        if (fragment == null || !F().k0() || !fragment.isFragmentFirstStartInvoked() || !fragment.isOnStackTop()) {
            return false;
        }
        AbsFrameworkActivity activity = F().getActivity();
        return (activity == null || (delegate = activity.getDelegate()) == null || !delegate.H0()) && this.contentView.isShown() && this.contentView.hasWindowFocus() && this.contentView.isLaidOut() && this.contentView.getWidth() > 0 && this.contentView.getHeight() > 0;
    }

    private final boolean u1(String url) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(url, this, 30459908516875L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        if (!URLUtil.isNetworkUrl(url)) {
            return false;
        }
        try {
            String host = new URI(url).getHost();
            return !(host == null || host.length() == 0);
        } catch (URISyntaxException unused) {
            return false;
        }
    }

    private final void v1(ViewGroup root, File videoFile) {
        TextureView textureView;
        SurfaceTexture surfaceTexture;
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(root, videoFile, this, 30412663876104L).isSupported) && (textureView = (TextureView) root.findViewById(nl.i.liyin_trial_video)) != null) {
            textureView.setVisibility(0);
            textureView.setSurfaceTextureListener(new e(textureView, videoFile));
            if (!textureView.isAvailable() || (surfaceTexture = textureView.getSurfaceTexture()) == null) {
                return;
            }
            I1(textureView, surfaceTexture, videoFile);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void w1(View root) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(root, this, 30361124267532L).isSupported) {
            do {
                ViewParent parent = root.getParent();
                ViewGroup viewGroup = this.contentView;
                if (parent == viewGroup) {
                    View viewFindViewById = viewGroup.findViewById(nl.i.player_full_ad_view);
                    float z11 = viewFindViewById != null ? viewFindViewById.getZ() : 0.0f;
                    this.raisedGuideHost = kotlin.f.a(root, Float.valueOf(root.getTranslationZ()));
                    root.setTranslationZ((Math.max(root.getZ(), z11) + 1.0f) - root.getElevation());
                    return;
                }
                Object parent2 = root.getParent();
                root = parent2 instanceof View ? (View) parent2 : null;
            } while (root != null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30425548777995L).isSupported) {
            MediaPlayer mediaPlayer = this.trialMediaPlayer;
            if (mediaPlayer != null) {
                try {
                    mediaPlayer.setOnPreparedListener(null);
                    mediaPlayer.setOnCompletionListener(null);
                    mediaPlayer.setOnErrorListener(null);
                    mediaPlayer.release();
                } catch (Exception e11) {
                    a2.m("LiyinTrialGuide", "试听动画播放器释放失败: " + e11);
                }
            }
            this.trialMediaPlayer = null;
            Surface surface = this.trialVideoSurface;
            if (surface != null) {
                surface.release();
            }
            this.trialVideoSurface = null;
        }
    }

    private final void y1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30472793418766L).isSupported) {
            ViewTreeObserver viewTreeObserver = this.newLyricFavObserver;
            ViewTreeObserver.OnPreDrawListener onPreDrawListener = this.newLyricFavListener;
            if (viewTreeObserver != null && viewTreeObserver.isAlive() && onPreDrawListener != null) {
                viewTreeObserver.removeOnPreDrawListener(onPreDrawListener);
            }
            this.newLyricFavObserver = null;
            this.newLyricFavListener = null;
            for (Map.Entry<View, Integer> entry : this.newLyricControlLayers.entrySet()) {
                entry.getKey().setLayerType(entry.getValue().intValue(), null);
            }
            this.newLyricControlLayers.clear();
        }
    }

    private final void z1() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30477088386063L).isSupported) {
            Function0<kotlin.i> function0 = this.restoreScenePanel;
            if (function0 != null) {
                function0.invoke();
            }
            this.restoreScenePanel = null;
            for (Map.Entry<View, Integer> entry : this.hiddenTrialLyricViews.entrySet()) {
                entry.getKey().setVisibility(entry.getValue().intValue());
            }
            this.hiddenTrialLyricViews.clear();
            for (Map.Entry<View, Boolean> entry2 : this.blockedModeSwitchEnabledStates.entrySet()) {
                entry2.getKey().setEnabled(entry2.getValue().booleanValue());
            }
            for (Map.Entry<View, Boolean> entry3 : this.blockedModeSwitchClickableStates.entrySet()) {
                entry3.getKey().setClickable(entry3.getValue().booleanValue());
            }
            this.blockedModeSwitchEnabledStates.clear();
            this.blockedModeSwitchClickableStates.clear();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void A(boolean playing) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(playing), this, 30511448124943L).isSupported) {
            Iterator<T> it = this.playerViews.iterator();
            while (it.hasNext()) {
                ((BaseSPlayerView) it.next()).A(playing);
            }
            F0();
        }
    }

    public final void C1() {
        if (U0() && this.videoLoadTarget == null && n1(true)) {
            this.guideUserId = hx.a.V0();
            int curMode = F().getCurMode();
            boolean zS1 = s1();
            f fVar = new f(curMode, zS1);
            this.videoLoadTarget = fVar;
            H = new WeakReference<>(this);
            g0.INSTANCE.b(zS1, fVar);
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void Q(long current, long all, @NotNull String currentStr, @NotNull String allStr) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy4Arg(Long.valueOf(current), Long.valueOf(all), currentStr, allStr, this, 30507153157646L).isSupported) {
            kotlin.jvm.internal.k.g(currentStr, "currentStr");
            kotlin.jvm.internal.k.g(allStr, "allStr");
            Iterator<T> it = this.playerViews.iterator();
            while (it.hasNext()) {
                ((BaseSPlayerView) it.next()).Q(current, all, currentStr, allStr);
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void R() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30335354463246L).isSupported) {
            this.entryChecked = false;
            j1();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void U() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30515743092744L).isSupported) {
            Iterator<T> it = this.playerViews.iterator();
            while (it.hasNext()) {
                ((BaseSPlayerView) it.next()).U();
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void a() {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30485678321161L).isSupported) && this.overlay != null && F().k0()) {
            SVLightModeHelper.g(F().getActivity(), F().getHostType() != 11);
            NavigationBarStyle navigationBarStyleG = YoungPlayerPageAPI.INSTANCE.getDefault().g();
            AbsFrameworkActivity activity = F().getActivity();
            navigationBarStyleG.apply(activity != null ? activity.getWindow() : null);
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void b(boolean whenQueueChanged) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(whenQueueChanged), this, 30498563223052L).isSupported) {
            j1();
            A1();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerMode
    public void f() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30348239365641L).isSupported) {
            j1();
            A1();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void g() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30520038060041L).isSupported) {
            Iterator<T> it = this.playerViews.iterator();
            while (it.hasNext()) {
                ((BaseSPlayerView) it.next()).g();
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerMode
    public void i() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30343944398344L).isSupported) {
            j1();
            A1();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void initView() {
        this.initialized = true;
        EventBus.getDefault().register(this);
        g0.INSTANCE.c();
        A1();
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void l() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30502858190349L).isSupported) {
            j1();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void onConfigurationChanged(@Nullable Configuration newConfig) {
        ViewGroup viewGroup;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(newConfig, this, 30524333027338L).isSupported) {
            if (!this.playerViews.isEmpty() && (viewGroup = this.overlay) != null) {
                D0(viewGroup);
            }
            Iterator<T> it = this.playerViews.iterator();
            while (it.hasNext()) {
                ((BaseSPlayerView) it.next()).onConfigurationChanged(newConfig);
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onDestroy() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30528627994635L).isSupported) {
            this.destroyed = true;
            if (this.initialized) {
                EventBus.getDefault().unregister(this);
            }
            this.initialized = false;
            j1();
        }
    }

    public final void onEventMainThread(@NotNull w7.b event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 30489973288458L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            a();
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onPause() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30326764528652L).isSupported) {
            this.entryChecked = false;
            if (this.voiceAdDialogCovering && this.overlay != null && S0()) {
                a2.D("LiyinTrialGuide", "语音广告H5覆盖，试听动画及领取倒计时继续");
            } else {
                j1();
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.subview.base.ILifeCycle
    public void onResume() {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy0Arg(this, 30305289691663L).isSupported) {
            this.voiceAdDialogCovering = false;
            if (this.overlay != null) {
                a();
            } else {
                A1();
            }
        }
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView, com.kugou.android.app.player.song.base.ISPlayerView
    public void onSkinAllChanged() {
        Iterator<T> it = this.playerViews.iterator();
        while (it.hasNext()) {
            ((BaseSPlayerView) it.next()).onSkinAllChanged();
        }
        K0();
        a();
    }

    @Override // com.kugou.android.app.player.song.base.BaseSPlayerView
    public void setUserVisibleHint(boolean isVisibleToUser) {
        if ((SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(Boolean.valueOf(isVisibleToUser), this, 30339649430543L).isSupported) && !isVisibleToUser) {
            this.entryChecked = false;
            j1();
        }
    }

    public final void onEventMainThread(@NotNull kf.f event) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(event, this, 30494268255755L).isSupported) {
            kotlin.jvm.internal.k.g(event, "event");
            if (event.f157915a == 120) {
                j1();
            }
        }
    }
}
