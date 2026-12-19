package com.bytedance.android.sif.container;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.PermissionRequest;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.Space;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.android.ad.bridges.depend.IShareDepend;
import com.bytedance.android.ad.bridges.depend.SifShareParams;
import com.bytedance.android.ad.bridges.event.BridgeEventCenter;
import com.bytedance.android.ad.bridges.event.BroadCastEventMsg;
import com.bytedance.android.ad.bridges.event.CloseEventMsg;
import com.bytedance.android.ad.bridges.event.EventType;
import com.bytedance.android.ad.bridges.event.IEventMsg;
import com.bytedance.android.ad.bridges.event.OnEventCallback;
import com.bytedance.android.ad.bridges.event.OpenEventMsg;
import com.bytedance.android.ad.bridges.event.UpdateNavBarEventMsg;
import com.bytedance.android.ad.bridges.log.SifLog;
import com.bytedance.android.ad.bridges.utils.NumberExtKt;
import com.bytedance.android.ad.data.base.SifLogger;
import com.bytedance.android.ad.data.base.model.extra.AdExtraParamsBundle;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.android.ad.data.base.model.web.CommonWebParamsBundle;
import com.bytedance.android.ad.data.base.settings.NativeButtonOptConfig;
import com.bytedance.android.ad.data.base.settings.SifSdkSettingsManager;
import com.bytedance.android.ad.data.base.settings.SifSettingsModel;
import com.bytedance.android.ad.sdk.api.screenshot.IAdScreenShotObserver;
import com.bytedance.android.ad.sdk.api.screenshot.IAdScreenShotService;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.android.livesdkapi.LiveCommonConstants;
import com.bytedance.android.sif.SifImplProviders;
import com.bytedance.android.sif.closedloop.ClosedLoopLoadState;
import com.bytedance.android.sif.event.SifAdLogUtils;
import com.bytedance.android.sif.initializer.depend.SifHostDependManager;
import com.bytedance.android.sif.initializer.depend.business.AbsTitleBarIconResIdProvider;
import com.bytedance.android.sif.initializer.depend.business.IAdBundleGetter;
import com.bytedance.android.sif.initializer.depend.business.IDisableSwipeHandler;
import com.bytedance.android.sif.initializer.depend.business.IDownloadPresenterProvider;
import com.bytedance.android.sif.initializer.depend.business.IErrorViewSetter;
import com.bytedance.android.sif.initializer.depend.business.IOverScrollListener;
import com.bytedance.android.sif.initializer.depend.business.IResourceLoadDepend;
import com.bytedance.android.sif.initializer.depend.business.ISifAccessKeyProvider;
import com.bytedance.android.sif.initializer.depend.business.ISifUrlInterceptor;
import com.bytedance.android.sif.initializer.depend.business.IWebScrollListener;
import com.bytedance.android.sif.initializer.depend.business.OnContainerCloseCallback;
import com.bytedance.android.sif.initializer.depend.business.SifAccessKeyLoader;
import com.bytedance.android.sif.initializer.depend.business.TitleBarIconRes;
import com.bytedance.android.sif.initializer.depend.global.IReportDepend;
import com.bytedance.android.sif.initializer.depend.web.IWebDownloadPresenter;
import com.bytedance.android.sif.initializer.web.WebOfflineResourceLoader;
import com.bytedance.android.sif.loader.SifLoaderBuilder;
import com.bytedance.android.sif.lynx.ISifLynxImplProvider;
import com.bytedance.android.sif.monitor.ISifMonitorDepend;
import com.bytedance.android.sif.preload.ISifPreloadInterceptor;
import com.bytedance.android.sif.preload.SifPreloadUtils;
import com.bytedance.android.sif.provider.SifViewServiceProvider;
import com.bytedance.android.sif.utils.PermissionUtilsKt;
import com.bytedance.android.sif.utils.SifOpenUtils;
import com.bytedance.android.sif.utils.SifUtils;
import com.bytedance.android.sif.utils.SifViewPreloadUtils;
import com.bytedance.android.sif.utils.SifViewUtils;
import com.bytedance.android.sif.utils.SifWebViewUtils;
import com.bytedance.android.sif.utils.ViewVisibilityWatcher;
import com.bytedance.android.sif.views.DefaultLoadingProgressBarView;
import com.bytedance.android.sif.views.SifTitleBar;
import com.bytedance.android.sif.views.popup.PopupWindowManager;
import com.bytedance.android.sif.views.statusview.ButtonStyle;
import com.bytedance.android.sif.views.statusview.SifDefaultStatus;
import com.bytedance.android.sif.views.statusview.SifDefaultView;
import com.bytedance.android.sif.views.statusview.SifStatusView;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiErrorType;
import com.bytedance.bdp.appbase.service.protocol.permission.constant.PermissionConstant;
import com.bytedance.caijing.sdk.infra.base.api.face.FaceService;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.android.base.runtime.BaseRuntime;
import com.bytedance.ies.android.base.runtime.depend.DialogBuilder;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletActivityDelegate;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IViewService;
import com.bytedance.ies.bullet.service.base.api.IBulletService;
import com.bytedance.ies.bullet.service.base.api.IServiceContext;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.resourceloader.config.CustomLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.context.IContextProviderFactory;
import com.bytedance.ies.bullet.service.monitor.ContainerStandardMonitorWrapper;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.LongParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.bullet.ui.common.IBulletViewProvider;
import com.bytedance.ies.sdk.widgets.perf.WidgetCostModule;
import com.bytedance.lynx.hybrid.param.RuntimeInfo;
import com.bytedance.sdk.openadsdk.downloadnew.core.TTDownloadField;
import com.luna.music.R;
import com.lynx.tasm.LynxError;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cert.manager.constants.BytedCertConstant;
import com.ss.android.mannor.ability.download.AdDownloadConstants;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.preRender.PlayBufferManager;
import com.ttnet.org.chromium.base.BaseSwitches;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.JvmAnnotationNames;
import kotlin.text.StringsKt__StringBuilderKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000Ê\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010!\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\b&\u0018\u0000 (2\u00020\u0001:\u000e\u0096\u0003\u0097\u0003\u0098\u0003\u0099\u0003\u009a\u0003\u009b\u0003\u009c\u0003B\u0011\u0012\u0006\u0010\u007f\u001a\u00020z¢\u0006\u0006\b\u0094\u0003\u0010\u0095\u0003J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\u001e\u0010\u000e\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\b\u0010\u0010\u001a\u00020\u0004H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0004H\u0002J\u001c\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00142\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002J\b\u0010\u0019\u001a\u00020\u0004H\u0002J\u0010\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0002J\u0012\u0010\u001f\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002J\u0010\u0010!\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0014H\u0002J\b\u0010\"\u001a\u00020\u0014H\u0002J\u0010\u0010%\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#H\u0002J\u0012\u0010(\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010&H\u0002J\b\u0010)\u001a\u00020\u0004H\u0002J\u000f\u0010*\u001a\u00020\u0004H\u0000¢\u0006\u0004\b*\u0010+J\u0012\u0010-\u001a\u0004\u0018\u00010,2\u0006\u0010$\u001a\u00020#H\u0016J,\u00103\u001a\u00020\u00042\u0006\u0010$\u001a\u00020#2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u00112\n\b\u0002\u00102\u001a\u0004\u0018\u000101H\u0016J\u0010\u00104\u001a\u0002012\u0006\u0010$\u001a\u00020#H\u0016J\u0010\u00105\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u00106\u001a\u00020\u0004H\u0016J\b\u00107\u001a\u00020\u0004H\u0016J\b\u00108\u001a\u00020\u0004H\u0016J\u0018\u0010=\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0016J\b\u0010>\u001a\u00020\u0004H\u0016J\u0006\u0010?\u001a\u00020\u0004J\u001a\u0010B\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\b\u0010A\u001a\u0004\u0018\u00010@H\u0016J\u001a\u0010C\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J$\u0010E\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010D\u001a\u0004\u0018\u00010;H\u0016J\b\u0010F\u001a\u00020\u0004H\u0014J\u0010\u0010I\u001a\u00020\u00042\u0006\u0010H\u001a\u00020GH\u0004J\u001a\u0010J\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010K\u001a\u00020\u0004H\u0016J\u001a\u0010L\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016J\u0018\u0010M\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\u0006\u0010<\u001a\u00020;H\u0016J\b\u0010N\u001a\u000201H\u0016J\b\u0010O\u001a\u00020\u0011H\u0014J\"\u0010P\u001a\u00020\u00042\u0006\u0010:\u001a\u0002092\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001b\u001a\u00020\u001aH\u0016J\b\u0010R\u001a\u00020QH\u0016J\u001a\u0010U\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\b\u0010T\u001a\u0004\u0018\u00010SH\u0014J\u001a\u0010X\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&2\b\u0010W\u001a\u0004\u0018\u00010VH\u0014J\u0010\u0010Y\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0014J\u0010\u0010Z\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0014J\u0006\u0010[\u001a\u00020\u0004J\u0006\u0010\\\u001a\u00020\u0004J\u0010\u0010]\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&H\u0014J\b\u0010^\u001a\u00020\u0011H\u0014J\b\u0010_\u001a\u00020\u0004H\u0016J\b\u0010`\u001a\u00020\u0004H\u0004J\u000e\u0010c\u001a\u00020\u00042\u0006\u0010b\u001a\u00020aJ\u000e\u0010d\u001a\u00020\u00042\u0006\u0010'\u001a\u00020&J\u0010\u0010g\u001a\u00020\u00042\b\u0010f\u001a\u0004\u0018\u00010eJ\b\u0010h\u001a\u00020\u0011H\u0004J\b\u0010i\u001a\u00020\u0004H\u0014J\u0010\u0010l\u001a\u00020\u00042\u0006\u0010k\u001a\u00020jH\u0014J\b\u0010m\u001a\u00020\u0004H\u0004J\b\u0010n\u001a\u00020\u0004H\u0014J\b\u0010o\u001a\u00020\u0004H\u0014J\u0012\u0010p\u001a\u0004\u0018\u00010V2\b\u0010\u0017\u001a\u0004\u0018\u00010VJ\u0016\u0010s\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010r0qH&J\b\u0010u\u001a\u00020tH&J\b\u0010v\u001a\u0004\u0018\u000101J\b\u0010w\u001a\u0004\u0018\u000101J\b\u0010y\u001a\u0004\u0018\u00010xR\u0017\u0010\u007f\u001a\u00020z8\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001c\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0080\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R\u001b\u0010\u0086\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001c\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001b\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008b\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b<\u0010\u008c\u0001R\u001c\u0010\u0091\u0001\u001a\u0005\u0018\u00010\u008e\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0094\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0093\u0001R)\u0010\u009a\u0001\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0095\u0001\u0010\u0093\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0019\u0010\u009c\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u0085\u0001R\u0019\u0010\u009e\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u0093\u0001R\u0019\u0010¡\u0001\u001a\u00030\u009f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b \u0001\u0010sR\u001b\u0010£\u0001\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¢\u0001\u0010\u0085\u0001R\u0019\u0010¥\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¤\u0001\u0010\u0093\u0001R\u001c\u0010©\u0001\u001a\u0005\u0018\u00010¦\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001b\u0010¬\u0001\u001a\u0004\u0018\u00010x8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u001a\u0010®\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\\\u0010\u00ad\u0001R\u0018\u0010¯\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010\u0093\u0001R \u0010±\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0013\u0010°\u0001R \u0010²\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b?\u0010°\u0001R \u0010³\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b*\u0010°\u0001R \u0010´\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b3\u0010°\u0001R!\u0010¶\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bµ\u0001\u0010°\u0001R \u0010·\u0001\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bI\u0010°\u0001R\u001a\u0010¸\u0001\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0003\u0010\u00ad\u0001R-\u0010»\u0001\u001a\u0017\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160q0¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010º\u0001R(\u0010¾\u0001\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\bo\u0010\u0093\u0001\u001a\u0006\b¼\u0001\u0010\u0097\u0001\"\u0006\b½\u0001\u0010\u0099\u0001R\u001f\u0010Ã\u0001\u001a\u00030¿\u00018\u0004X\u0084\u0004¢\u0006\u000f\n\u0005\bF\u0010À\u0001\u001a\u0006\bÁ\u0001\u0010Â\u0001R*\u0010È\u0001\u001a\u0004\u0018\u00010x8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\bm\u0010«\u0001\u001a\u0006\bÄ\u0001\u0010Å\u0001\"\u0006\bÆ\u0001\u0010Ç\u0001R+\u0010Ï\u0001\u001a\u0005\u0018\u00010É\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\bp\u0010Ê\u0001\u001a\u0006\bË\u0001\u0010Ì\u0001\"\u0006\bÍ\u0001\u0010Î\u0001R,\u0010Ö\u0001\u001a\u0005\u0018\u00010Ð\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÑ\u0001\u0010Ò\u0001\u001a\u0006\b\u0093\u0001\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R,\u0010Þ\u0001\u001a\u0005\u0018\u00010×\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bØ\u0001\u0010Ù\u0001\u001a\u0006\bÚ\u0001\u0010Û\u0001\"\u0006\bÜ\u0001\u0010Ý\u0001R+\u0010å\u0001\u001a\u0004\u0018\u00010a8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bß\u0001\u0010à\u0001\u001a\u0006\bá\u0001\u0010â\u0001\"\u0006\bã\u0001\u0010ä\u0001R,\u0010í\u0001\u001a\u0005\u0018\u00010æ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bç\u0001\u0010è\u0001\u001a\u0006\bé\u0001\u0010ê\u0001\"\u0006\bë\u0001\u0010ì\u0001R+\u0010ô\u0001\u001a\u0004\u0018\u00010j8\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bî\u0001\u0010ï\u0001\u001a\u0006\bð\u0001\u0010ñ\u0001\"\u0006\bò\u0001\u0010ó\u0001R,\u0010ü\u0001\u001a\u0005\u0018\u00010õ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bö\u0001\u0010÷\u0001\u001a\u0006\bø\u0001\u0010ù\u0001\"\u0006\bú\u0001\u0010û\u0001R+\u0010\u0083\u0002\u001a\u0005\u0018\u00010ý\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\bs\u0010þ\u0001\u001a\u0006\bÿ\u0001\u0010\u0080\u0002\"\u0006\b\u0081\u0002\u0010\u0082\u0002R,\u0010\u008a\u0002\u001a\u0005\u0018\u00010\u0084\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\bÿ\u0001\u0010\u0085\u0002\u001a\u0006\b\u0086\u0002\u0010\u0087\u0002\"\u0006\b\u0088\u0002\u0010\u0089\u0002R,\u0010\u0092\u0002\u001a\u0005\u0018\u00010\u008b\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u008c\u0002\u0010\u008d\u0002\u001a\u0006\b\u008e\u0002\u0010\u008f\u0002\"\u0006\b\u0090\u0002\u0010\u0091\u0002R,\u0010\u0099\u0002\u001a\u0005\u0018\u00010\u0093\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u0094\u0002\u0010\u0095\u0002\u001a\u0006\bÑ\u0001\u0010\u0096\u0002\"\u0006\b\u0097\u0002\u0010\u0098\u0002R)\u0010\u009d\u0002\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0018\n\u0006\b\u009a\u0002\u0010\u0093\u0001\u001a\u0006\b\u009b\u0002\u0010\u0097\u0001\"\u0006\b\u009c\u0002\u0010\u0099\u0001R+\u0010£\u0002\u001a\u0004\u0018\u00010G8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bÚ\u0001\u0010\u009e\u0002\u001a\u0006\b\u009f\u0002\u0010 \u0002\"\u0006\b¡\u0002\u0010¢\u0002R+\u0010¨\u0002\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¤\u0002\u0010\u00ad\u0001\u001a\u0006\b¤\u0002\u0010¥\u0002\"\u0006\b¦\u0002\u0010§\u0002R*\u00102\u001a\u0004\u0018\u00010x8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bá\u0001\u0010«\u0001\u001a\u0006\b©\u0002\u0010Å\u0001\"\u0006\bª\u0002\u0010Ç\u0001R+\u0010¯\u0002\u001a\u0004\u0018\u00010&8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u009f\u0002\u0010«\u0002\u001a\u0006\b\u0094\u0002\u0010¬\u0002\"\u0006\b\u00ad\u0002\u0010®\u0002R*\u0010$\u001a\u0004\u0018\u00010#8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b°\u0002\u0010±\u0002\u001a\u0006\b²\u0002\u0010³\u0002\"\u0006\b´\u0002\u0010µ\u0002R,\u0010¼\u0002\u001a\u0005\u0018\u00010¶\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b·\u0002\u0010¸\u0002\u001a\u0006\b\u009a\u0002\u0010¹\u0002\"\u0006\bº\u0002\u0010»\u0002R\u001c\u0010À\u0002\u001a\u00020,8\u0006¢\u0006\u0010\n\u0006\b½\u0002\u0010¾\u0002\u001a\u0006\bç\u0001\u0010¿\u0002R*\u0010Ä\u0002\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\"\u0010\u0085\u0001\u001a\u0006\b½\u0002\u0010Á\u0002\"\u0006\bÂ\u0002\u0010Ã\u0002R+\u0010É\u0002\u001a\u0004\u0018\u00010V8\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b¼\u0001\u0010Å\u0002\u001a\u0006\b·\u0002\u0010Æ\u0002\"\u0006\bÇ\u0002\u0010È\u0002R(\u00100\u001a\u0004\u0018\u00010\u00118\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0005\bu\u0010Ê\u0002\u001a\u0005\b0\u0010Ë\u0002\"\u0006\bÌ\u0002\u0010Í\u0002R,\u0010Ô\u0002\u001a\u0005\u0018\u00010Î\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b©\u0002\u0010Ï\u0002\u001a\u0006\bÐ\u0002\u0010Ñ\u0002\"\u0006\bÒ\u0002\u0010Ó\u0002R)\u0010Ù\u0002\u001a\u00030\u009f\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\b\u0093\u0001\u0010s\u001a\u0006\bÕ\u0002\u0010Ö\u0002\"\u0006\b×\u0002\u0010Ø\u0002R\u0019\u0010Ú\u0002\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÄ\u0001\u0010\u0093\u0001R\u0017\u0010Û\u0002\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008e\u0002\u0010\u0093\u0001R\u001c\u0010Þ\u0002\u001a\u0005\u0018\u00010Ü\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bð\u0001\u0010Ý\u0002R\u001a\u0010â\u0002\u001a\u00030ß\u00028\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0002\u0010á\u0002R\u0017\u0010å\u0002\u001a\u00030ã\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b_\u0010ä\u0002R(\u0010ç\u0002\u001a\u00020\u00148\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\b%\u0010\u0085\u0001\u001a\u0006\bî\u0001\u0010Á\u0002\"\u0006\bæ\u0002\u0010Ã\u0002R,\u0010î\u0002\u001a\u0005\u0018\u00010è\u00028\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\bé\u0002\u0010ê\u0002\u001a\u0006\b°\u0002\u0010ë\u0002\"\u0006\bì\u0002\u0010í\u0002R*\u0010ó\u0002\u001a\u0004\u0018\u00010r8\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0005\bc\u0010ï\u0002\u001a\u0006\bà\u0002\u0010ð\u0002\"\u0006\bñ\u0002\u0010ò\u0002R,\u0010ú\u0002\u001a\u0005\u0018\u00010ô\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\bõ\u0002\u0010ö\u0002\u001a\u0006\bö\u0001\u0010÷\u0002\"\u0006\bø\u0002\u0010ù\u0002RJ\u0010\u0080\u0003\u001a,\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0û\u0002j\u0015\u0012\u0004\u0012\u00020\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b`ü\u00028BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bý\u0002\u0010þ\u0002\u001a\u0006\bØ\u0001\u0010ÿ\u0002R,\u0010\u0087\u0003\u001a\u0005\u0018\u00010\u0081\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u0082\u0003\u0010\u0083\u0003\u001a\u0006\bß\u0001\u0010\u0084\u0003\"\u0006\b\u0085\u0003\u0010\u0086\u0003R#\u0010\u008b\u0003\u001a\u0005\u0018\u00010\u0088\u00038BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0089\u0003\u0010þ\u0002\u001a\u0006\b\u008c\u0002\u0010\u008a\u0003R,\u0010\u0093\u0003\u001a\u0005\u0018\u00010\u008c\u00038\u0016@\u0016X\u0096\u000e¢\u0006\u0018\n\u0006\b\u008d\u0003\u0010\u008e\u0003\u001a\u0006\b\u008f\u0003\u0010\u0090\u0003\"\u0006\b\u0091\u0003\u0010\u0092\u0003¨\u0006\u009d\u0003"}, d2 = {"Lcom/bytedance/android/sif/container/SifCommonRootContainer;", "Lcom/bytedance/android/sif/container/IBulletRootContainer;", "Lcom/bytedance/ies/bullet/kit/web/export/BulletWebChromeClient;", TextureRenderKeys.KEY_IS_X, "", "Q0", "Lcom/bytedance/ies/bullet/service/base/IKitViewService;", "kitView", "P0", "Lcom/bytedance/android/ad/bridges/event/EventType;", "eventType", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "Lcom/bytedance/android/ad/bridges/event/IEventMsg;", "eventCallback", "O0", "K0", "r0", "", "v0", "r", "", "eventName", "", "params", "S0", "g1", "Lcom/bytedance/ies/bullet/service/schema/SchemaModelUnion;", "schemaModelUnion", "R0", "", "title", JvmAnnotationNames.METADATA_DATA_FIELD_NAME, "status", "x0", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "Landroid/content/Context;", "context", "h0", "Landroid/app/Activity;", TTDownloadField.TT_ACTIVITY, "p0", "w0", "t", "()V", "Lcom/bytedance/ies/bullet/core/model/context/ContextProviderFactory;", "Q2", "Lcom/bytedance/android/sif/loader/SifLoaderBuilder;", "sifLoaderBuilder", "isViewContainer", "Landroid/view/ViewGroup;", "rootView", "u", "j1", "c1", "onBulletViewCreate", "onBulletViewRelease", "onClose", "Landroid/net/Uri;", "uri", "", "e", "onFallback", "G0", "s", "Lcom/bytedance/ies/bullet/core/container/IBulletContainer;", "container", "onLoadStart", "onKitViewCreate", LynxError.LYNX_THROWABLE, "onKitViewDestroy", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/bytedance/ies/bullet/kit/web/SSWebView;", "webView", "w", "onLoadUriSuccess", "onOpen", "onRuntimeReady", "onLoadFail", "F6", "y0", "onLoadModelSuccess", "Lcom/bytedance/ies/bullet/core/container/IBulletActivityDelegate;", "Y8", "Landroid/content/res/Configuration;", "newConfig", "F0", "Landroid/os/Bundle;", "savedInstanceState", "z0", "A0", "B0", "i1", BytedCertConstant.ReflectionConfigKey.PER_FRAME_NUM, "C0", "q", "g0", "D0", "Lcom/bytedance/ies/bullet/service/schema/model/BDXPageModel;", "uiModel", "j0", "U0", "Lcom/bytedance/android/ad/bridges/event/CloseEventMsg;", "event", "E0", "t0", "h1", "Lcom/bytedance/android/ad/data/base/model/web/CommonWebParamsBundle;", "commonBizWebParams", "H0", "B", TextureRenderKeys.KEY_IS_Y, "z", "C", "Lkotlin/Pair;", "Lcom/bytedance/android/sif/initializer/depend/web/IWebDownloadPresenter;", "J", "", "X", "L0", "N0", "Landroid/view/View;", "M0", "Lcom/bytedance/ies/bullet/service/context/IContextProviderFactory;", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "Lcom/bytedance/ies/bullet/service/context/IContextProviderFactory;", "getBulletCoreContextProviderFactory", "()Lcom/bytedance/ies/bullet/service/context/IContextProviderFactory;", "bulletCoreContextProviderFactory", "Lcom/bytedance/android/ad/data/base/model/extra/CommonExtraParamsBundle;", JvmAnnotationNames.SERIALIZED_IR_BYTES_FIELD_NAME, "Lcom/bytedance/android/ad/data/base/model/extra/CommonExtraParamsBundle;", "extraParams", "c", "Ljava/lang/String;", "currentUrl", "Lcom/bytedance/android/sif/views/statusview/SifStatusView;", "d", "Lcom/bytedance/android/sif/views/statusview/SifStatusView;", "mErrorView", "Lcom/bytedance/android/sif/views/popup/PopupWindowManager;", "Lcom/bytedance/android/sif/views/popup/PopupWindowManager;", "popupWindowManager", "Landroid/view/View$OnClickListener;", "f", "Landroid/view/View$OnClickListener;", "popupClickListener", "g", "Z", "isDownloadBinded", "h", "u0", "()Z", "b1", "(Z)V", "isRootViewInitialized", "i", "accessKey", "j", "isLoadFinished", "", JvmAnnotationNames.KIND_FIELD_NAME, "mResumeTime", "l", "mBackMethod", "m", "isFallback", "Lcom/bytedance/android/sif/utils/ViewVisibilityWatcher;", "n", "Lcom/bytedance/android/sif/utils/ViewVisibilityWatcher;", "visibilityWatcher", "o", "Landroid/view/View;", "visibilityView", "Lcom/bytedance/ies/bullet/service/base/IKitViewService;", "visibilityKitView", "requireWindowFocus", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "containerCloseEventImpl", "broadcastEventImpl", "navbarEventImpl", "showLoadingEventImpl", BaseSwitches.V, "hideLoadingEventImpl", "openEventImpl", "readyKitView", "", "Ljava/util/List;", "mPendingLynxEventList", ExifInterface.LONGITUDE_WEST, "setRightTitleBarLayoutCustom", "rightTitleBarLayoutCustom", "Lcom/bytedance/android/sif/container/SifTitleBarProvider;", "Lcom/bytedance/android/sif/container/SifTitleBarProvider;", "b0", "()Lcom/bytedance/android/sif/container/SifTitleBarProvider;", "titleBarProvider", "c0", "()Landroid/view/View;", "e1", "(Landroid/view/View;)V", "titleShadow", "Landroid/widget/Space;", "Landroid/widget/Space;", "a0", "()Landroid/widget/Space;", "setTitleBarDivide", "(Landroid/widget/Space;)V", "titleBarDivide", "Landroidx/appcompat/widget/AppCompatTextView;", ApiErrorType.DEVELOPER, "Landroidx/appcompat/widget/AppCompatTextView;", "()Landroidx/appcompat/widget/AppCompatTextView;", "setSifBgBrowserTitle", "(Landroidx/appcompat/widget/AppCompatTextView;)V", "sifBgBrowserTitle", "Lcom/bytedance/ies/bullet/service/schema/model/BDXContainerModel;", ExifInterface.LONGITUDE_EAST, "Lcom/bytedance/ies/bullet/service/schema/model/BDXContainerModel;", "O", "()Lcom/bytedance/ies/bullet/service/schema/model/BDXContainerModel;", "setMContainerModel", "(Lcom/bytedance/ies/bullet/service/schema/model/BDXContainerModel;)V", "mContainerModel", "F", "Lcom/bytedance/ies/bullet/service/schema/model/BDXPageModel;", "Q", "()Lcom/bytedance/ies/bullet/service/schema/model/BDXPageModel;", "setMUiModel", "(Lcom/bytedance/ies/bullet/service/schema/model/BDXPageModel;)V", "mUiModel", "Lcom/bytedance/ies/bullet/service/schema/ISchemaModel;", "G", "Lcom/bytedance/ies/bullet/service/schema/ISchemaModel;", "getMKitModel", "()Lcom/bytedance/ies/bullet/service/schema/ISchemaModel;", "setMKitModel", "(Lcom/bytedance/ies/bullet/service/schema/ISchemaModel;)V", "mKitModel", FaceService.neutralLabel, "Lcom/bytedance/android/ad/data/base/model/web/CommonWebParamsBundle;", "e0", "()Lcom/bytedance/android/ad/data/base/model/web/CommonWebParamsBundle;", "setWebParams", "(Lcom/bytedance/android/ad/data/base/model/web/CommonWebParamsBundle;)V", "webParams", "Lcom/bytedance/ies/bullet/service/schema/model/BDXLynxKitModel;", ApiErrorType.INFO, "Lcom/bytedance/ies/bullet/service/schema/model/BDXLynxKitModel;", "getLynxParams", "()Lcom/bytedance/ies/bullet/service/schema/model/BDXLynxKitModel;", "setLynxParams", "(Lcom/bytedance/ies/bullet/service/schema/model/BDXLynxKitModel;)V", "lynxParams", "Lcom/bytedance/android/sif/initializer/depend/business/IDownloadPresenterProvider;", "Lcom/bytedance/android/sif/initializer/depend/business/IDownloadPresenterProvider;", "K", "()Lcom/bytedance/android/sif/initializer/depend/business/IDownloadPresenterProvider;", "setDownloadPresenterProvider", "(Lcom/bytedance/android/sif/initializer/depend/business/IDownloadPresenterProvider;)V", "downloadPresenterProvider", "Lcom/bytedance/android/sif/initializer/depend/business/IErrorViewSetter;", "Lcom/bytedance/android/sif/initializer/depend/business/IErrorViewSetter;", "getErrorViewSetter", "()Lcom/bytedance/android/sif/initializer/depend/business/IErrorViewSetter;", "setErrorViewSetter", "(Lcom/bytedance/android/sif/initializer/depend/business/IErrorViewSetter;)V", "errorViewSetter", "Lcom/bytedance/android/sif/provider/SifViewServiceProvider;", "L", "Lcom/bytedance/android/sif/provider/SifViewServiceProvider;", "d0", "()Lcom/bytedance/android/sif/provider/SifViewServiceProvider;", "setViewService", "(Lcom/bytedance/android/sif/provider/SifViewServiceProvider;)V", "viewService", "Lcom/bytedance/android/ad/data/base/model/extra/AdExtraParamsBundle;", "M", "Lcom/bytedance/android/ad/data/base/model/extra/AdExtraParamsBundle;", "()Lcom/bytedance/android/ad/data/base/model/extra/AdExtraParamsBundle;", "X0", "(Lcom/bytedance/android/ad/data/base/model/extra/AdExtraParamsBundle;)V", "adExtraParams", "N", "s0", "W0", "isActivityVisible", "Lcom/bytedance/ies/bullet/kit/web/SSWebView;", "R", "()Lcom/bytedance/ies/bullet/kit/web/SSWebView;", "setMWebView", "(Lcom/bytedance/ies/bullet/kit/web/SSWebView;)V", "mWebView", "P", "()Lcom/bytedance/ies/bullet/service/base/IKitViewService;", "setMKitView", "(Lcom/bytedance/ies/bullet/service/base/IKitViewService;)V", "mKitView", "Y", "setRootView", "Landroid/app/Activity;", "()Landroid/app/Activity;", "setMActivity", "(Landroid/app/Activity;)V", "mActivity", ExifInterface.LATITUDE_SOUTH, "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "setContext", "(Landroid/content/Context;)V", "Lcom/bytedance/ies/bullet/ui/common/BulletContainerView;", ExifInterface.GPS_DIRECTION_TRUE, "Lcom/bytedance/ies/bullet/ui/common/BulletContainerView;", "()Lcom/bytedance/ies/bullet/ui/common/BulletContainerView;", "a1", "(Lcom/bytedance/ies/bullet/ui/common/BulletContainerView;)V", "mBulletContainerView", ApiErrorType.USER, "Lcom/bytedance/ies/bullet/core/model/context/ContextProviderFactory;", "()Lcom/bytedance/ies/bullet/core/model/context/ContextProviderFactory;", "contextProviderFactory", "()Ljava/lang/String;", "setOriginUrl", "(Ljava/lang/String;)V", RuntimeInfo.ORIGIN_URL, "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "setOriginParams", "(Landroid/os/Bundle;)V", "originParams", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "setViewContainer", "(Ljava/lang/Boolean;)V", "Lcom/bytedance/android/sif/container/ISifTitleBarCustomer;", "Lcom/bytedance/android/sif/container/ISifTitleBarCustomer;", "getTitleBarCustomer", "()Lcom/bytedance/android/sif/container/ISifTitleBarCustomer;", "setTitleBarCustomer", "(Lcom/bytedance/android/sif/container/ISifTitleBarCustomer;)V", "titleBarCustomer", "getPageStartTime", "()J", "setPageStartTime", "(J)V", "pageStartTime", "hasReportedStayPage", "enableScreenShotMonitor", "Lcom/bytedance/android/sif/preload/ISifPreloadInterceptor;", "Lcom/bytedance/android/sif/preload/ISifPreloadInterceptor;", "sifPreloadInterceptor", "Lcom/bytedance/android/sif/initializer/depend/business/OnContainerCloseCallback;", "f0", "Lcom/bytedance/android/sif/initializer/depend/business/OnContainerCloseCallback;", "backDelegate", "Lcom/bytedance/android/ad/sdk/api/screenshot/IAdScreenShotObserver;", "Lcom/bytedance/android/ad/sdk/api/screenshot/IAdScreenShotObserver;", "sifScreenShotObserver", "Z0", "currentTitleBarType", "Lcom/bytedance/android/sif/container/WebViewTouchDelegate;", "i0", "Lcom/bytedance/android/sif/container/WebViewTouchDelegate;", "()Lcom/bytedance/android/sif/container/WebViewTouchDelegate;", "setMWebViewTouchDelegate$sif_impl_core_release", "(Lcom/bytedance/android/sif/container/WebViewTouchDelegate;)V", "mWebViewTouchDelegate", "Lcom/bytedance/android/sif/initializer/depend/web/IWebDownloadPresenter;", "()Lcom/bytedance/android/sif/initializer/depend/web/IWebDownloadPresenter;", "f1", "(Lcom/bytedance/android/sif/initializer/depend/web/IWebDownloadPresenter;)V", "webViewDownloadPresenter", "Lcom/bytedance/android/sif/container/ISifBusinessHolder;", "k0", "Lcom/bytedance/android/sif/container/ISifBusinessHolder;", "()Lcom/bytedance/android/sif/container/ISifBusinessHolder;", "setCustomBusinessHolder", "(Lcom/bytedance/android/sif/container/ISifBusinessHolder;)V", "customBusinessHolder", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "l0", "Lkotlin/Lazy;", "()Ljava/util/HashMap;", "callbackRefList", "Lcom/bytedance/android/sif/container/IContainerBehavior;", "m0", "Lcom/bytedance/android/sif/container/IContainerBehavior;", "()Lcom/bytedance/android/sif/container/IContainerBehavior;", "Y0", "(Lcom/bytedance/android/sif/container/IContainerBehavior;)V", "containerBehavior", "Lcom/bytedance/android/sif/container/ISifRootContainerDelegate;", "n0", "()Lcom/bytedance/android/sif/container/ISifRootContainerDelegate;", "lynxRootContainerDelegate", "Lcom/bytedance/ies/bullet/service/base/lynx/ILynxClientDelegate;", "o0", "Lcom/bytedance/ies/bullet/service/base/lynx/ILynxClientDelegate;", "getLynxClient", "()Lcom/bytedance/ies/bullet/service/base/lynx/ILynxClientDelegate;", "setLynxClient", "(Lcom/bytedance/ies/bullet/service/base/lynx/ILynxClientDelegate;)V", "lynxClient", "<init>", "(Lcom/bytedance/ies/bullet/service/context/IContextProviderFactory;)V", "BroadcastEventImpl", "CloseEventCallbackImpl", "Companion", "HideLoadingEventImpl", "NavbarEventImpl", "OpenEventImpl", "ShowLoadingEventImpl", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
public abstract class SifCommonRootContainer implements IBulletRootContainer {

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    @Nullable
    private View titleShadow;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    @Nullable
    private Space titleBarDivide;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    @Nullable
    private AppCompatTextView sifBgBrowserTitle;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    @Nullable
    private BDXContainerModel mContainerModel;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    @Nullable
    private BDXPageModel mUiModel;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    @Nullable
    private ISchemaModel mKitModel;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    @Nullable
    private CommonWebParamsBundle webParams;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    @Nullable
    private BDXLynxKitModel lynxParams;

    /* JADX INFO: renamed from: J, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private IDownloadPresenterProvider downloadPresenterProvider;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    @Nullable
    private IErrorViewSetter errorViewSetter;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    @Nullable
    private SifViewServiceProvider viewService;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    @Nullable
    private AdExtraParamsBundle adExtraParams;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    private boolean isActivityVisible;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    @Nullable
    private SSWebView mWebView;

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    @Nullable
    private IKitViewService mKitView;

    /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
    @Nullable
    private View rootView;

    /* JADX INFO: renamed from: R, reason: from kotlin metadata */
    @Nullable
    private Activity mActivity;

    /* JADX INFO: renamed from: S, reason: from kotlin metadata */
    @Nullable
    private Context context;

    /* JADX INFO: renamed from: T, reason: from kotlin metadata */
    @Nullable
    private BulletContainerView mBulletContainerView;

    /* JADX INFO: renamed from: V, reason: from kotlin metadata */
    @Nullable
    private String originUrl;

    /* JADX INFO: renamed from: W, reason: from kotlin metadata */
    @Nullable
    private Bundle originParams;

    /* JADX INFO: renamed from: X, reason: from kotlin metadata */
    @Nullable
    private Boolean isViewContainer;

    /* JADX INFO: renamed from: Y, reason: from kotlin metadata */
    @Nullable
    private ISifTitleBarCustomer titleBarCustomer;

    /* JADX INFO: renamed from: Z, reason: from kotlin metadata */
    private long pageStartTime;

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final IContextProviderFactory bulletCoreContextProviderFactory;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private CommonExtraParamsBundle extraParams;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private String currentUrl;

    /* JADX INFO: renamed from: c0, reason: collision with root package name and from kotlin metadata */
    private boolean hasReportedStayPage;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private SifStatusView mErrorView;

    /* JADX INFO: renamed from: d0, reason: collision with root package name and from kotlin metadata */
    private final boolean enableScreenShotMonitor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private PopupWindowManager popupWindowManager;

    /* JADX INFO: renamed from: e0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ISifPreloadInterceptor sifPreloadInterceptor;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private View.OnClickListener popupClickListener;

    /* JADX INFO: renamed from: f0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private OnContainerCloseCallback backDelegate;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private boolean isDownloadBinded;

    /* JADX INFO: renamed from: g0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final IAdScreenShotObserver sifScreenShotObserver;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private boolean isRootViewInitialized;

    /* JADX INFO: renamed from: h0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String currentTitleBarType;

    /* JADX INFO: renamed from: i0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private WebViewTouchDelegate mWebViewTouchDelegate;

    /* JADX INFO: renamed from: j, reason: collision with root package name and from kotlin metadata */
    private boolean isLoadFinished;

    /* JADX INFO: renamed from: j0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private IWebDownloadPresenter webViewDownloadPresenter;

    /* JADX INFO: renamed from: k, reason: collision with root package name and from kotlin metadata */
    private long mResumeTime;

    /* JADX INFO: renamed from: k0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ISifBusinessHolder customBusinessHolder;

    /* JADX INFO: renamed from: l, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private String mBackMethod;

    /* JADX INFO: renamed from: l0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy callbackRefList;

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private boolean isFallback;

    /* JADX INFO: renamed from: m0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private IContainerBehavior containerBehavior;

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ViewVisibilityWatcher visibilityWatcher;

    /* JADX INFO: renamed from: n0, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final Lazy lynxRootContainerDelegate;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private View visibilityView;

    /* JADX INFO: renamed from: o0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private ILynxClientDelegate lynxClient;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private IKitViewService visibilityKitView;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    private boolean requireWindowFocus;

    /* JADX INFO: renamed from: x, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private IKitViewService readyKitView;

    /* JADX INFO: renamed from: z, reason: collision with root package name and from kotlin metadata */
    private boolean rightTitleBarLayoutCustom;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private String accessKey = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OnEventCallback<IEventMsg> containerCloseEventImpl = new CloseEventCallbackImpl();

    /* JADX INFO: renamed from: s, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OnEventCallback<IEventMsg> broadcastEventImpl = new BroadcastEventImpl();

    /* JADX INFO: renamed from: t, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OnEventCallback<IEventMsg> navbarEventImpl = new NavbarEventImpl();

    /* JADX INFO: renamed from: u, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OnEventCallback<IEventMsg> showLoadingEventImpl = new ShowLoadingEventImpl();

    /* JADX INFO: renamed from: v, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OnEventCallback<IEventMsg> hideLoadingEventImpl = new HideLoadingEventImpl();

    /* JADX INFO: renamed from: w, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private OnEventCallback<IEventMsg> openEventImpl = new OpenEventImpl();

    /* JADX INFO: renamed from: y, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private List<Pair<String, Object>> mPendingLynxEventList = new ArrayList();

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    @NotNull
    private final SifTitleBarProvider titleBarProvider = new SifTitleBarProvider();

    /* JADX INFO: renamed from: U, reason: from kotlin metadata */
    @NotNull
    private final ContextProviderFactory contextProviderFactory = new ContextProviderFactory();

    protected void A0(@NotNull Activity activity) {
    }

    protected void H0(@NotNull CommonWebParamsBundle commonBizWebParams) {
    }

    @NotNull
    public abstract Pair<Boolean, IWebDownloadPresenter> J();

    public abstract int X();

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onClose() {
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onOpen() {
    }

    protected boolean y0() {
        return false;
    }

    protected void z0(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
    }

    public SifCommonRootContainer(@NotNull IContextProviderFactory iContextProviderFactory) {
        this.bulletCoreContextProviderFactory = iContextProviderFactory;
        SifSettingsModel sifSettingsModel = SifSdkSettingsManager.f15944a.get();
        this.enableScreenShotMonitor = sifSettingsModel != null ? sifSettingsModel.getEnableScreenShotMonitor() : false;
        this.backDelegate = new OnContainerCloseCallback() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$backDelegate$1
            @Override // com.bytedance.android.sif.initializer.depend.business.OnContainerCloseCallback
            public void a(@Nullable Context currentContext) {
                Activity mActivity = this.f32951a.getMActivity();
                if (mActivity != null) {
                    mActivity.finish();
                }
            }
        };
        this.sifScreenShotObserver = new IAdScreenShotObserver() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$sifScreenShotObserver$1
            @Override // com.bytedance.android.ad.sdk.api.screenshot.IAdScreenShotObserver
            public void a() {
                SifAdLogUtils sifAdLogUtils = SifAdLogUtils.f33250a;
                BulletContainerView mBulletContainerView = this.f32972a.getMBulletContainerView();
                sifAdLogUtils.a(mBulletContainerView != null ? (AdExtraParamsBundle) mBulletContainerView.extraSchemaModelOfType(AdExtraParamsBundle.class) : null, SifAdLogUtils.DisplayType.FULL_SCREEN);
            }
        };
        this.currentTitleBarType = "";
        this.callbackRefList = LazyKt__LazyJVMKt.lazy(new Function0<HashMap<EventType, OnEventCallback<IEventMsg>>>() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$callbackRefList$2
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final HashMap<EventType, OnEventCallback<IEventMsg>> invoke() {
                return new HashMap<>();
            }
        });
        this.lynxRootContainerDelegate = LazyKt__LazyJVMKt.lazy(new Function0<ISifRootContainerDelegate>() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$lynxRootContainerDelegate$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final ISifRootContainerDelegate invoke() {
                ISifLynxImplProvider iSifLynxImplProviderA = SifImplProviders.f32783a.a();
                if (iSifLynxImplProviderA != null) {
                    return iSifLynxImplProviderA.getLynxRootContainerDelegate(this.this$0);
                }
                return null;
            }
        });
        this.lynxClient = new SifCommonRootContainer$lynxClient$1(this);
    }

    protected final void b1(boolean z11) {
        this.isRootViewInitialized = z11;
    }

    /* JADX INFO: renamed from: u0, reason: from getter */
    protected final boolean getIsRootViewInitialized() {
        return this.isRootViewInitialized;
    }

    /* JADX INFO: renamed from: W, reason: from getter */
    protected final boolean getRightTitleBarLayoutCustom() {
        return this.rightTitleBarLayoutCustom;
    }

    @NotNull
    /* JADX INFO: renamed from: b0, reason: from getter */
    protected final SifTitleBarProvider getTitleBarProvider() {
        return this.titleBarProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: c0, reason: from getter */
    protected final View getTitleShadow() {
        return this.titleShadow;
    }

    protected final void e1(@Nullable View view) {
        this.titleShadow = view;
    }

    @Nullable
    /* JADX INFO: renamed from: a0, reason: from getter */
    protected final Space getTitleBarDivide() {
        return this.titleBarDivide;
    }

    @Nullable
    /* JADX INFO: renamed from: Z, reason: from getter */
    protected final AppCompatTextView getSifBgBrowserTitle() {
        return this.sifBgBrowserTitle;
    }

    @Nullable
    /* JADX INFO: renamed from: O, reason: from getter */
    protected final BDXContainerModel getMContainerModel() {
        return this.mContainerModel;
    }

    @Nullable
    /* JADX INFO: renamed from: Q, reason: from getter */
    protected final BDXPageModel getMUiModel() {
        return this.mUiModel;
    }

    @Nullable
    /* JADX INFO: renamed from: e0, reason: from getter */
    protected final CommonWebParamsBundle getWebParams() {
        return this.webParams;
    }

    @Nullable
    /* JADX INFO: renamed from: K, reason: from getter */
    protected final IDownloadPresenterProvider getDownloadPresenterProvider() {
        return this.downloadPresenterProvider;
    }

    @Nullable
    /* JADX INFO: renamed from: d0, reason: from getter */
    protected final SifViewServiceProvider getViewService() {
        return this.viewService;
    }

    @Nullable
    /* JADX INFO: renamed from: D, reason: from getter */
    protected final AdExtraParamsBundle getAdExtraParams() {
        return this.adExtraParams;
    }

    protected final void X0(@Nullable AdExtraParamsBundle adExtraParamsBundle) {
        this.adExtraParams = adExtraParamsBundle;
    }

    protected final void W0(boolean z11) {
        this.isActivityVisible = z11;
    }

    /* JADX INFO: renamed from: s0, reason: from getter */
    protected final boolean getIsActivityVisible() {
        return this.isActivityVisible;
    }

    @Nullable
    /* JADX INFO: renamed from: R, reason: from getter */
    public final SSWebView getMWebView() {
        return this.mWebView;
    }

    @Nullable
    /* JADX INFO: renamed from: P, reason: from getter */
    public final IKitViewService getMKitView() {
        return this.mKitView;
    }

    @Nullable
    /* JADX INFO: renamed from: Y, reason: from getter */
    public final View getRootView() {
        return this.rootView;
    }

    @Nullable
    /* JADX INFO: renamed from: M, reason: from getter */
    public final Activity getMActivity() {
        return this.mActivity;
    }

    @Nullable
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    /* JADX INFO: renamed from: N, reason: from getter */
    public final BulletContainerView getMBulletContainerView() {
        return this.mBulletContainerView;
    }

    public final void a1(@Nullable BulletContainerView bulletContainerView) {
        this.mBulletContainerView = bulletContainerView;
    }

    @NotNull
    /* JADX INFO: renamed from: G, reason: from getter */
    public final ContextProviderFactory getContextProviderFactory() {
        return this.contextProviderFactory;
    }

    @Nullable
    /* JADX INFO: renamed from: U, reason: from getter */
    public final String getOriginUrl() {
        return this.originUrl;
    }

    @Nullable
    /* JADX INFO: renamed from: T, reason: from getter */
    public final Bundle getOriginParams() {
        return this.originParams;
    }

    public final void t() {
        this.backDelegate.a(this.context);
    }

    @NotNull
    /* JADX INFO: renamed from: H, reason: from getter */
    protected final String getCurrentTitleBarType() {
        return this.currentTitleBarType;
    }

    protected final void Z0(@NotNull String str) {
        this.currentTitleBarType = str;
    }

    @Nullable
    /* JADX INFO: renamed from: S, reason: from getter */
    public final WebViewTouchDelegate getMWebViewTouchDelegate() {
        return this.mWebViewTouchDelegate;
    }

    @Nullable
    /* JADX INFO: renamed from: f0, reason: from getter */
    protected final IWebDownloadPresenter getWebViewDownloadPresenter() {
        return this.webViewDownloadPresenter;
    }

    protected final void f1(@Nullable IWebDownloadPresenter iWebDownloadPresenter) {
        this.webViewDownloadPresenter = iWebDownloadPresenter;
    }

    @Nullable
    /* JADX INFO: renamed from: I, reason: from getter */
    public final ISifBusinessHolder getCustomBusinessHolder() {
        return this.customBusinessHolder;
    }

    private final HashMap<EventType, OnEventCallback<IEventMsg>> E() {
        return (HashMap) this.callbackRefList.getValue();
    }

    @Nullable
    /* JADX INFO: renamed from: F, reason: from getter */
    public final IContainerBehavior getContainerBehavior() {
        return this.containerBehavior;
    }

    public final void Y0(@Nullable IContainerBehavior iContainerBehavior) {
        this.containerBehavior = iContainerBehavior;
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer
    @Nullable
    public ContextProviderFactory Q2(@NotNull Context context) {
        return this.contextProviderFactory;
    }

    private final ISifRootContainerDelegate L() {
        return (ISifRootContainerDelegate) this.lynxRootContainerDelegate.getValue();
    }

    public static /* synthetic */ void v(SifCommonRootContainer sifCommonRootContainer, Context context, SifLoaderBuilder sifLoaderBuilder, boolean z11, ViewGroup viewGroup, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: config");
        }
        if ((i11 & 8) != 0) {
            viewGroup = null;
        }
        sifCommonRootContainer.u(context, sifLoaderBuilder, z11, viewGroup);
    }

    public void u(@NotNull Context context, @NotNull final SifLoaderBuilder sifLoaderBuilder, boolean isViewContainer, @Nullable ViewGroup rootView) {
        this.context = context;
        this.mActivity = context instanceof Activity ? (Activity) context : null;
        this.isViewContainer = Boolean.valueOf(isViewContainer);
        this.titleBarCustomer = sifLoaderBuilder.getTitleBarCustomer();
        this.customBusinessHolder = new CustomBusinessHolder(sifLoaderBuilder, sifLoaderBuilder.getWebViewClientDelegate(), x());
        sifLoaderBuilder.getContextProviderFactory().registerHolder(ISifBusinessHolder.class, this.customBusinessHolder);
        sifLoaderBuilder.getContextProviderFactory().registerHolder(IShowCloseAllDelegate.class, new IShowCloseAllDelegate() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$config$1
            @Override // com.bytedance.android.sif.container.IShowCloseAllDelegate
            public void a() {
                this.f32952a.h1();
            }
        });
        final SifFormCloseHandler sifFormCloseHandler = (SifFormCloseHandler) sifLoaderBuilder.getContextProviderFactory().provideInstance(SifFormCloseHandler.class);
        if (sifFormCloseHandler != null) {
            this.backDelegate = new OnContainerCloseCallback() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$config$2
                @Override // com.bytedance.android.sif.initializer.depend.business.OnContainerCloseCallback
                public void a(@Nullable Context currentContext) {
                    sifFormCloseHandler.close();
                }
            };
        } else {
            OnContainerCloseCallback onContainerCloseCallback = sifLoaderBuilder.getOnContainerCloseCallback();
            if (onContainerCloseCallback != null) {
                this.backDelegate = onContainerCloseCallback;
            }
        }
        Map<EventType, OnEventCallback<IEventMsg>> observeEvents = sifLoaderBuilder.getObserveEvents();
        if (!(!observeEvents.isEmpty())) {
            observeEvents = null;
        }
        if (observeEvents != null) {
            for (Map.Entry<EventType, OnEventCallback<IEventMsg>> entry : observeEvents.entrySet()) {
                E().put(entry.getKey(), entry.getValue());
            }
        }
        this.errorViewSetter = sifLoaderBuilder.getErrorViewSetter();
        this.downloadPresenterProvider = sifLoaderBuilder.getDownloadPresenterProvider();
        this.contextProviderFactory.merge(sifLoaderBuilder.getContextProviderFactory());
        Bundle params = sifLoaderBuilder.getParams();
        String string = params != null ? params.getString("bundle_origin_url") : null;
        if (string == null) {
            string = "";
        }
        this.originUrl = string;
        this.originParams = sifLoaderBuilder.getParams();
        if (rootView != null) {
            this.rootView = rootView;
        }
        ISifRootContainerDelegate iSifRootContainerDelegateL = L();
        if (iSifRootContainerDelegateL != null) {
            iSifRootContainerDelegateL.a(context, sifLoaderBuilder, isViewContainer, rootView);
        }
        List<? extends Class<? extends IXResourceLoader>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(SifAccessKeyLoader.class);
        listMutableListOf.add(WebOfflineResourceLoader.class);
        ContextProviderFactory contextProviderFactory = this.contextProviderFactory;
        CustomLoaderConfig customLoaderConfig = new CustomLoaderConfig(false);
        customLoaderConfig.setPriorityHigh(listMutableListOf);
        Unit unit = Unit.INSTANCE;
        contextProviderFactory.registerHolder(CustomLoaderConfig.class, customLoaderConfig);
        final Bundle params2 = sifLoaderBuilder.getParams();
        if (params2 != null) {
            this.contextProviderFactory.registerHolder(IAdBundleGetter.class, new IAdBundleGetter() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$config$8$1
            });
        }
        IResourceLoadDepend resourceLoadDepend = sifLoaderBuilder.getResourceLoadDepend();
        String str = resourceLoadDepend != null ? resourceLoadDepend.get$accessKey() : null;
        this.accessKey = str != null ? str : "";
        this.sifPreloadInterceptor = new ISifPreloadInterceptor() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$config$9
            @Override // com.bytedance.android.sif.preload.ISifPreloadInterceptor
            @Nullable
            public WebResourceResponse a(@NotNull String url) {
                LongParam longParamY;
                Long value;
                AdExtraParamsBundle adExtraParams = this.f32955a.getAdExtraParams();
                String string2 = (adExtraParams == null || (longParamY = adExtraParams.y()) == null || (value = longParamY.getValue()) == null) ? null : value.toString();
                if (string2 == null) {
                    string2 = "";
                }
                SifLoaderBuilder sifLoaderBuilder2 = sifLoaderBuilder;
                if (StringsKt__StringsKt.isBlank(string2)) {
                    string2 = SifUtils.f33604a.a(sifLoaderBuilder2, "creative_id");
                }
                return SifPreloadUtils.f33502a.b(string2, url);
            }
        };
    }

    private final BulletWebChromeClient x() {
        return new BulletWebChromeClient() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$createChromeClientDelegate$1

            /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
            @Nullable
            private View videoFrame;

            @Override // android.webkit.WebChromeClient
            public void onShowCustomView(@Nullable View view, @Nullable WebChromeClient.CustomViewCallback callback) {
                ViewGroup viewGroup;
                this.videoFrame = view;
                View rootView = this.f32961c.getRootView();
                if (rootView != null && (viewGroup = (ViewGroup) rootView.findViewById(R.id.do0)) != null) {
                    viewGroup.addView(this.videoFrame);
                }
                this.f32961c.B();
            }

            @Override // android.webkit.WebChromeClient
            public void onHideCustomView() {
                ViewGroup viewGroup;
                View rootView = this.f32961c.getRootView();
                if (rootView != null && (viewGroup = (ViewGroup) rootView.findViewById(R.id.do0)) != null) {
                    viewGroup.removeView(this.videoFrame);
                }
                this.videoFrame = null;
                this.f32961c.w0();
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(@NotNull WebView view, @Nullable String title) {
                this.f32961c.d1(title);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(@Nullable WebView view, int newProgress) {
                DefaultLoadingProgressBarView loadingProgressBarView;
                SifViewServiceProvider viewService = this.f32961c.getViewService();
                if (viewService == null || (loadingProgressBarView = viewService.getLoadingProgressBarView()) == null) {
                    return;
                }
                loadingProgressBarView.d(newProgress);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public void onPermissionRequest(@Nullable PermissionRequest request) {
                Object[] objArr = {request};
                if (!(HeliosOptimize.shouldSkip(102604, this, objArr) | HeliosOptimize.shouldSkip(102604, this))) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/webkit/PermissionRequest;)V");
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102604, "com/bytedance/android/sif/container/SifCommonRootContainer$createChromeClientDelegate$1", "onPermissionRequest", this, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
                Activity mActivity = this.f32961c.getMActivity();
                if (mActivity != null) {
                    PermissionUtilsKt.g(mActivity, request);
                }
            }
        };
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer
    @NotNull
    public ViewGroup j1(@NotNull Context context) {
        if (this.context == null) {
            this.context = context;
        }
        if (this.mActivity != null) {
            this.mActivity = context instanceof Activity ? (Activity) context : null;
        }
        if (this.rootView == null) {
            this.rootView = SifViewPreloadUtils.f33606a.b(context, X(), null, false);
        }
        View view = this.rootView;
        this.mErrorView = view != null ? (SifStatusView) view.findViewById(R.id.do5) : null;
        View view2 = this.rootView;
        AppCompatTextView appCompatTextView = view2 != null ? (AppCompatTextView) view2.findViewById(R.id.doy) : null;
        this.sifBgBrowserTitle = appCompatTextView;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        View view3 = this.rootView;
        Space space = view3 != null ? (Space) view3.findViewById(R.id.do8) : null;
        this.titleBarDivide = space;
        if (space != null) {
            space.setBackgroundColor(0);
        }
        BDXPageModel bDXPageModel = this.mUiModel;
        if (bDXPageModel != null) {
            j0(bDXPageModel);
        }
        return (ViewGroup) this.rootView;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    @Nullable
    public ILynxClientDelegate getLynxClient() {
        return this.lynxClient;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void setLynxClient(@Nullable ILynxClientDelegate iLynxClientDelegate) {
        this.lynxClient = iLynxClientDelegate;
    }

    public void c1(@NotNull SchemaModelUnion schemaModelUnion) {
        BDXPageModel bDXPageModel;
        StringParam title;
        ISchemaModel containerModel = schemaModelUnion.getContainerModel();
        String value = null;
        BDXContainerModel bDXContainerModel = containerModel instanceof BDXContainerModel ? (BDXContainerModel) containerModel : null;
        if (bDXContainerModel != null) {
            this.mContainerModel = bDXContainerModel;
        }
        ISchemaModel uiModel = schemaModelUnion.getUiModel();
        BDXPageModel bDXPageModel2 = uiModel instanceof BDXPageModel ? (BDXPageModel) uiModel : null;
        if (bDXPageModel2 != null) {
            this.mUiModel = bDXPageModel2;
        }
        ISchemaModel kitModel = schemaModelUnion.getKitModel();
        CommonWebParamsBundle commonWebParamsBundle = kitModel instanceof CommonWebParamsBundle ? (CommonWebParamsBundle) kitModel : null;
        if (commonWebParamsBundle != null) {
            BDXPageModel bDXPageModel3 = this.mUiModel;
            if (bDXPageModel3 != null && (title = bDXPageModel3.getTitle()) != null) {
                value = title.getValue();
            }
            if (!TextUtils.isEmpty(value) || (bDXPageModel = this.mUiModel) == null) {
                return;
            }
            bDXPageModel.setTitle(commonWebParamsBundle.Y());
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewCreate() {
        IBulletLifeCycle iBulletLifeCycleB;
        IAdScreenShotService iAdScreenShotService;
        if (this.enableScreenShotMonitor && (iAdScreenShotService = (IAdScreenShotService) BDASdkServiceManager.Companion.getService$default(BDASdkServiceManager.INSTANCE, IAdScreenShotService.class, null, 2, null)) != null) {
            iAdScreenShotService.c(this.sifScreenShotObserver);
        }
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        if (iSifBusinessHolder != null && (iBulletLifeCycleB = iSifBusinessHolder.getUriLoadDelegate()) != null) {
            iBulletLifeCycleB.onBulletViewCreate();
        }
        this.pageStartTime = System.currentTimeMillis();
        this.hasReportedStayPage = false;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle
    public void onBulletViewRelease() throws JSONException {
        IBulletLifeCycle iBulletLifeCycleB;
        IAdScreenShotService iAdScreenShotService;
        Q0();
        if (this.enableScreenShotMonitor && (iAdScreenShotService = (IAdScreenShotService) BDASdkServiceManager.Companion.getService$default(BDASdkServiceManager.INSTANCE, IAdScreenShotService.class, null, 2, null)) != null) {
            iAdScreenShotService.b(this.sifScreenShotObserver);
        }
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        if (iSifBusinessHolder != null && (iBulletLifeCycleB = iSifBusinessHolder.getUriLoadDelegate()) != null) {
            iBulletLifeCycleB.onBulletViewRelease();
        }
        if (!this.hasReportedStayPage) {
            this.hasReportedStayPage = true;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.pageStartTime;
            SifAdLogUtils sifAdLogUtils = SifAdLogUtils.f33250a;
            BulletContainerView bulletContainerView = this.mBulletContainerView;
            AdExtraParamsBundle adExtraParamsBundle = bulletContainerView != null ? (AdExtraParamsBundle) bulletContainerView.extraSchemaModelOfType(AdExtraParamsBundle.class) : null;
            IKitViewService iKitViewService = this.mKitView;
            sifAdLogUtils.b(adExtraParamsBundle, jCurrentTimeMillis, (iKitViewService != null ? iKitViewService.getKitType() : null) == KitType.LYNX);
        }
        SifViewServiceProvider sifViewServiceProvider = this.viewService;
        if (sifViewServiceProvider != null) {
            sifViewServiceProvider.F1();
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onFallback(@NotNull Uri uri, @NotNull Throwable e11) {
        IBulletLifeCycle iBulletLifeCycleB;
        ISifMonitorDepend iSifMonitorDepend = (ISifMonitorDepend) ServiceCenter.INSTANCE.instance().get("sif", ISifMonitorDepend.class);
        if (iSifMonitorDepend != null) {
            String message = e11.getMessage();
            if (message == null) {
                message = "";
            }
            iSifMonitorDepend.n(message);
        }
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        if (iSifBusinessHolder != null && (iBulletLifeCycleB = iSifBusinessHolder.getUriLoadDelegate()) != null) {
            iBulletLifeCycleB.onFallback(uri, e11);
        }
        this.isFallback = true;
        g1();
    }

    public void G0() {
        Q0();
        s();
        ISifMonitorDepend iSifMonitorDepend = (ISifMonitorDepend) ServiceCenter.INSTANCE.instance().get("sif", ISifMonitorDepend.class);
        if (iSifMonitorDepend != null) {
            SifSettingsModel sifSettingsModel = SifSdkSettingsManager.f15944a.get();
            iSifMonitorDepend.q(sifSettingsModel != null ? sifSettingsModel.getEnableSifMonitorCancel() : true);
        }
    }

    public final void s() {
        for (Map.Entry<EventType, OnEventCallback<IEventMsg>> entry : E().entrySet()) {
            BridgeEventCenter.INSTANCE.a().g(entry.getKey(), entry.getValue());
        }
        E().clear();
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(@NotNull Uri uri, @Nullable IBulletContainer container) {
        IBulletLifeCycle iBulletLifeCycleB;
        SifSdkSettingsManager sifSdkSettingsManager = SifSdkSettingsManager.f15944a;
        SifSettingsModel sifSettingsModel = sifSdkSettingsManager.get();
        if (NumberExtKt.a(sifSettingsModel != null ? Boolean.valueOf(sifSettingsModel.getEnableSifLoading()) : null) && SifHostDependManager.f33362a.g()) {
            g1();
        }
        this.isLoadFinished = false;
        this.isFallback = false;
        this.currentUrl = uri.toString();
        ClosedLoopLoadState closedLoopLoadState = (ClosedLoopLoadState) this.contextProviderFactory.provideInstance(ClosedLoopLoadState.class);
        boolean z11 = (closedLoopLoadState != null ? closedLoopLoadState.getResult() : null) == ClosedLoopLoadState.Result.HIT;
        SifSettingsModel sifSettingsModel2 = sifSdkSettingsManager.get();
        boolean z12 = sifSettingsModel2 != null && sifSettingsModel2.getEnableWindowFocusVisibility();
        boolean z13 = z11 || z12;
        this.requireWindowFocus = z13;
        ViewVisibilityWatcher viewVisibilityWatcher = this.visibilityWatcher;
        if (viewVisibilityWatcher != null) {
            viewVisibilityWatcher.q(z13);
        }
        SifLogger.c("SifCommonRootContainer", "window focus visibility=" + this.requireWindowFocus + " financeHit=" + z11 + " allPages=" + z12);
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        if (iSifBusinessHolder != null && (iBulletLifeCycleB = iSifBusinessHolder.getUriLoadDelegate()) != null) {
            iBulletLifeCycleB.onLoadStart(uri, container);
        }
        ContainerStandardMonitorWrapper containerStandardMonitorWrapper = ContainerStandardMonitorWrapper.INSTANCE;
        String sessionId = container != null ? container.getContainerId() : null;
        if (sessionId == null) {
            sessionId = "";
        }
        containerStandardMonitorWrapper.addContext(sessionId, "enable_sif_monitor", "1");
        ISifMonitorDepend iSifMonitorDepend = (ISifMonitorDepend) ServiceCenter.INSTANCE.instance().get("sif", ISifMonitorDepend.class);
        if (iSifMonitorDepend != null) {
            iSifMonitorDepend.n0();
        }
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(@NotNull Uri uri, @Nullable IKitViewService kitView) {
        IBulletLifeCycle iBulletLifeCycleB;
        ISifUrlInterceptor iSifUrlInterceptorL;
        if (kitView instanceof WebKitView) {
            WebKitView webKitView = (WebKitView) kitView;
            ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
            webKitView.setAdditionalHttpHeaders(iSifBusinessHolder != null ? iSifBusinessHolder.f() : null);
            SSWebView sSWebViewRealView = webKitView.realView();
            SSWebView sSWebView = this.mWebView;
            if ((sSWebView == null || !Intrinsics.areEqual(sSWebView, sSWebViewRealView)) && sSWebViewRealView != null) {
                sSWebViewRealView.setBackgroundColor(0);
                this.mWebView = sSWebViewRealView;
                w(sSWebViewRealView);
                WebViewTouchDelegate webViewTouchDelegate = new WebViewTouchDelegate(sSWebViewRealView, false, false, null, 14, null);
                this.mWebViewTouchDelegate = webViewTouchDelegate;
                ISifBusinessHolder iSifBusinessHolder2 = this.customBusinessHolder;
                if (iSifBusinessHolder2 != null) {
                    webViewTouchDelegate.g(iSifBusinessHolder2.getCanScrollVertically());
                    webViewTouchDelegate.h(iSifBusinessHolder2.getEnableScrollControl());
                    webViewTouchDelegate.i(iSifBusinessHolder2.getOutTouchDelegate());
                }
                sSWebViewRealView.setWebViewEventDelegate(webViewTouchDelegate);
                r0();
                ISifBusinessHolder iSifBusinessHolder3 = this.customBusinessHolder;
                if (iSifBusinessHolder3 != null && (iSifUrlInterceptorL = iSifBusinessHolder3.getUrlInterceptor()) != null) {
                    webKitView.getContext().getServiceContext().putDependency(ISifUrlInterceptor.class, iSifUrlInterceptorL);
                }
                webKitView.getContext().getServiceContext().putDependency(ISifPreloadInterceptor.class, this.sifPreloadInterceptor);
            }
        }
        Context context = this.context;
        if (context != null) {
            h0(context);
        }
        K0();
        IWebDownloadPresenter second = J().getSecond();
        if (second != null) {
            second.d(this.mWebView);
        }
        P0(kitView);
        ISifBusinessHolder iSifBusinessHolder4 = this.customBusinessHolder;
        if (iSifBusinessHolder4 != null && (iBulletLifeCycleB = iSifBusinessHolder4.getUriLoadDelegate()) != null) {
            iBulletLifeCycleB.onKitViewCreate(uri, kitView);
        }
        View viewRealView = kitView != null ? kitView.realView() : null;
        if (viewRealView != this.visibilityView) {
            Q0();
            this.visibilityView = viewRealView;
            if (viewRealView != null) {
                ViewVisibilityWatcher viewVisibilityWatcher = new ViewVisibilityWatcher(viewRealView, new ViewVisibilityWatcher.VisibleObserver() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$onKitViewCreate$4$1
                    @Override // com.bytedance.android.sif.utils.ViewVisibilityWatcher.VisibleObserver
                    public void onShow(boolean first) {
                        SifCommonRootContainer.T0(this.f32963a, "onShow", null, 2, null);
                    }

                    @Override // com.bytedance.android.sif.utils.ViewVisibilityWatcher.VisibleObserver
                    public void a() {
                        SifCommonRootContainer.T0(this.f32963a, "onHide", null, 2, null);
                    }
                }, null, this.requireWindowFocus, 4, null);
                viewVisibilityWatcher.l();
                this.visibilityWatcher = viewVisibilityWatcher;
            }
        }
        this.visibilityKitView = kitView;
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewDestroy(@NotNull Uri uri, @Nullable IKitViewService kitView, @Nullable Throwable throwable) {
        if (kitView == this.visibilityKitView) {
            Q0();
        }
    }

    private final void Q0() {
        ViewVisibilityWatcher viewVisibilityWatcher = this.visibilityWatcher;
        if (viewVisibilityWatcher != null) {
            viewVisibilityWatcher.o();
        }
        this.visibilityWatcher = null;
        this.visibilityView = null;
        this.visibilityKitView = null;
    }

    private final void P0(IKitViewService kitView) {
        OnEventCallback<IEventMsg> onEventCallback = this.containerCloseEventImpl;
        if (onEventCallback != null) {
            O0(EventType.CLOSE, onEventCallback);
        }
        OnEventCallback<IEventMsg> onEventCallback2 = this.broadcastEventImpl;
        if (onEventCallback2 != null) {
            O0(EventType.BROADCAST, onEventCallback2);
        }
        OnEventCallback<IEventMsg> onEventCallback3 = this.navbarEventImpl;
        if (onEventCallback3 != null) {
            O0(EventType.UPDATE_NAV_BAR, onEventCallback3);
        }
        OnEventCallback<IEventMsg> onEventCallback4 = this.showLoadingEventImpl;
        if (onEventCallback4 != null) {
            O0(EventType.SHOW_LOADING, onEventCallback4);
        }
        OnEventCallback<IEventMsg> onEventCallback5 = this.hideLoadingEventImpl;
        if (onEventCallback5 != null) {
            O0(EventType.HIDE_LOADING, onEventCallback5);
        }
        OnEventCallback<IEventMsg> onEventCallback6 = this.openEventImpl;
        if (onEventCallback6 != null) {
            O0(EventType.OPEN, onEventCallback6);
        }
    }

    private final void O0(EventType eventType, OnEventCallback<IEventMsg> eventCallback) {
        OnEventCallback<IEventMsg> onEventCallback = E().get(eventType);
        if (onEventCallback != null) {
            BridgeEventCenter.INSTANCE.a().g(eventType, onEventCallback);
        }
        BridgeEventCenter.INSTANCE.a().e(eventType, eventCallback);
        E().put(eventType, eventCallback);
    }

    protected void A() {
        Integer backIcon;
        AbsTitleBarIconResIdProvider absTitleBarIconResIdProviderC;
        BooleanParam hideNavBar;
        this.currentTitleBarType = "3";
        BDXPageModel bDXPageModel = this.mUiModel;
        if ((bDXPageModel == null || (hideNavBar = bDXPageModel.getHideNavBar()) == null) ? false : Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
            B();
            return;
        }
        UIUtils.setViewVisibility(this.titleBarDivide, 0);
        UIUtils.setViewVisibility(this.titleShadow, 8);
        AppCompatTextView appCompatTextView = this.sifBgBrowserTitle;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        BDXPageModel bDXPageModel2 = this.mUiModel;
        if (bDXPageModel2 != null) {
            this.titleBarProvider.b(bDXPageModel2);
            ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
            Unit unit = null;
            TitleBarIconRes titleBarIconResC = (iSifBusinessHolder == null || (absTitleBarIconResIdProviderC = iSifBusinessHolder.getTitleBarIconResIdProvider()) == null) ? null : absTitleBarIconResIdProviderC.c();
            if (titleBarIconResC != null && (backIcon = titleBarIconResC.getBackIcon()) != null) {
                int iIntValue = backIcon.intValue();
                ImageView backView = this.titleBarProvider.getBulletTitleBar().getBackView();
                if (backView != null) {
                    backView.setImageResource(iIntValue);
                    unit = Unit.INSTANCE;
                }
                if (unit != null) {
                    return;
                }
            }
            ImageView backView2 = this.titleBarProvider.getBulletTitleBar().getBackView();
            if (backView2 != null) {
                backView2.setImageResource(R.drawable.__res_0x7f0809f8);
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    protected final void w(@NotNull final SSWebView webView) {
        webView.setWebScrollListener(new SSWebView.WebScrollListener() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$configWebScrollListener$1
            @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
            public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
                IWebScrollListener scrollListener;
                SifLogger.c("SifCommonRootContainer", "onScrollChanged l:" + l11 + ", t:" + t11 + ", oldl:" + oldl + ", oldt:" + oldt + ", scrollX:" + webView.getScrollX() + ", scrollY:" + webView.getScrollY());
                ISifBusinessHolder customBusinessHolder = this.getCustomBusinessHolder();
                if (customBusinessHolder == null || (scrollListener = customBusinessHolder.getScrollListener()) == null) {
                    return;
                }
                scrollListener.a(l11, t11, oldl, oldt, webView.getScrollX(), webView.getScrollY());
            }
        });
        webView.setWebOverScrollByListener(new SSWebView.WebOverScrollByListener() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$configWebScrollListener$2
            @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebOverScrollByListener
            public void overScrollBy(int deltaX, int deltaY, int scrollX, int scrollY, int scrollRangeX, int scrollRangeY, int maxOverScrollX, int maxOverScrollY, boolean isTouchEvent) {
                IOverScrollListener overScrollListener;
                SifLogger.c("SifCommonRootContainer", "overScrollBy deltaX:" + deltaX + ", deltaY:" + deltaY + ", scrollX:" + scrollX + ", scrollY:" + scrollY + ", scrollRangeX:" + scrollRangeX + ", scrollRangeY:" + scrollRangeY + ", maxOverScrollX:" + maxOverScrollX + ", maxOverScrollY:" + maxOverScrollY + ", isTouchEvent:" + isTouchEvent);
                ISifBusinessHolder customBusinessHolder = this.f32959a.getCustomBusinessHolder();
                if (customBusinessHolder == null || (overScrollListener = customBusinessHolder.getOverScrollListener()) == null) {
                    return;
                }
                overScrollListener.overScrollBy(deltaX, deltaY, scrollX, scrollY, scrollRangeX, scrollRangeY, maxOverScrollX, maxOverScrollY, isTouchEvent);
            }
        });
    }

    private final void K0() {
        if (Intrinsics.areEqual(this.isViewContainer, Boolean.TRUE)) {
            p();
        }
    }

    private final void r0() {
        SSWebView sSWebView = this.mWebView;
        if (sSWebView != null) {
            SifSettingsModel sifSettingsModel = SifSdkSettingsManager.f15944a.get();
            if (sifSettingsModel != null) {
                sSWebView.setTimeInterval(sifSettingsModel.getWebViewAutoClickInterval());
            }
            CommonWebParamsBundle commonWebParamsBundle = this.webParams;
            if (commonWebParamsBundle == null || !commonWebParamsBundle.c0()) {
                return;
            }
            sSWebView.setLayerType(1, null);
        }
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(@NotNull Uri uri, @Nullable IKitViewService kitView) {
        NativeButtonOptConfig nativeButtonOptConfig;
        ISifBusinessHolder iSifBusinessHolder;
        IBulletLifeCycle iBulletLifeCycleB;
        SifStatusView sifStatusView = this.mErrorView;
        if (sifStatusView != null) {
            sifStatusView.setVisibility(8);
        }
        this.isLoadFinished = true;
        this.currentUrl = uri.toString();
        ISifRootContainerDelegate iSifRootContainerDelegateL = L();
        if (iSifRootContainerDelegateL != null) {
            iSifRootContainerDelegateL.onLoadUriSuccess(uri, kitView);
        }
        if (!Intrinsics.areEqual(this.isViewContainer, Boolean.TRUE) && (iSifBusinessHolder = this.customBusinessHolder) != null && (iBulletLifeCycleB = iSifBusinessHolder.getUriLoadDelegate()) != null) {
            iBulletLifeCycleB.onLoadUriSuccess(uri, kitView);
        }
        ISifMonitorDepend iSifMonitorDepend = (ISifMonitorDepend) ServiceCenter.INSTANCE.instance().get("sif", ISifMonitorDepend.class);
        if (iSifMonitorDepend != null) {
            ISifMonitorDepend.DefaultImpls.b(iSifMonitorDepend, true, kitView != null ? kitView.getKitType() : null, null, 4, null);
        }
        BulletContainerView bulletContainerView = this.mBulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.dispatchHideLoading();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("onLoadUriSuccess, kitType:");
        sb2.append(kitView != null ? kitView.getKitType() : null);
        SifLogger.c("color", sb2.toString());
        if ((kitView != null ? kitView.getKitType() : null) == KitType.LYNX) {
            return;
        }
        final View viewRealView = kitView != null ? kitView.realView() : null;
        if (viewRealView != null) {
            Runnable runnable = new Runnable() { // from class: com.bytedance.android.sif.container.h
                @Override // java.lang.Runnable
                public final void run() {
                    SifCommonRootContainer.J0(this.f33088a, viewRealView);
                }
            };
            SifSettingsModel sifSettingsModel = SifSdkSettingsManager.f15944a.get();
            viewRealView.postDelayed(runnable, (sifSettingsModel == null || (nativeButtonOptConfig = sifSettingsModel.getNativeButtonOptConfig()) == null) ? 300L : nativeButtonOptConfig.getCalculateColorDelayDuration());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void J0(SifCommonRootContainer sifCommonRootContainer, View view) {
        IWebDownloadPresenter second = sifCommonRootContainer.J().getSecond();
        if (second != null) {
            second.a(view);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onRuntimeReady(@NotNull Uri uri, @Nullable IKitViewService kitView) {
        if (kitView == null) {
            kitView = this.mKitView;
        }
        this.readyKitView = kitView;
        r();
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadFail(@NotNull Uri uri, @NotNull Throwable e11) {
        DefaultLoadingProgressBarView defaultLoadingProgressBarViewE1;
        IBulletLifeCycle iBulletLifeCycleB;
        SifLogger.f("SifCommonRootContainer", "onLoadFail" + e11.getMessage(), null, 4, null);
        IKitViewService iKitViewService = this.mKitView;
        if ((iKitViewService != null ? iKitViewService.getSccLevel() : null) == SccConfig.SccLevel.SAFE) {
            SifStatusView sifStatusView = this.mErrorView;
            if (sifStatusView != null) {
                sifStatusView.c();
            }
            SifStatusView sifStatusView2 = this.mErrorView;
            if (sifStatusView2 != null) {
                sifStatusView2.setVisibility(0);
            }
        }
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        if (iSifBusinessHolder != null && (iBulletLifeCycleB = iSifBusinessHolder.getUriLoadDelegate()) != null) {
            iBulletLifeCycleB.onLoadFail(uri, e11);
        }
        BulletContainerView bulletContainerView = this.mBulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.dispatchHideLoading();
        }
        SifViewServiceProvider sifViewServiceProvider = this.viewService;
        if (sifViewServiceProvider != null && (defaultLoadingProgressBarViewE1 = sifViewServiceProvider.getLoadingProgressBarView()) != null) {
            defaultLoadingProgressBarViewE1.hide();
        }
        ISifMonitorDepend iSifMonitorDepend = (ISifMonitorDepend) ServiceCenter.INSTANCE.instance().get("sif", ISifMonitorDepend.class);
        if (iSifMonitorDepend != null) {
            IKitViewService iKitViewService2 = this.mKitView;
            KitType kitType = iKitViewService2 != null ? iKitViewService2.getKitType() : null;
            String message = e11.getMessage();
            if (message == null) {
                message = "";
            }
            iSifMonitorDepend.u1(false, kitType, message);
        }
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer
    @NotNull
    public ViewGroup F6() {
        View view = this.rootView;
        ViewGroup frameLayout = view != null ? (ViewGroup) view.findViewById(R.id.do0) : null;
        if (frameLayout == null) {
            Activity activity = this.mActivity;
            if (activity == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            frameLayout = new FrameLayout(activity);
        }
        return frameLayout;
    }

    private final boolean v0() {
        IKitViewService iKitViewService = this.mKitView;
        return iKitViewService != null && iKitViewService == this.readyKitView;
    }

    private final void r() {
        if (v0()) {
            List<Pair> list = CollectionsKt___CollectionsKt.toList(this.mPendingLynxEventList);
            this.mPendingLynxEventList.clear();
            for (Pair pair : list) {
                S0((String) pair.getFirst(), pair.getSecond());
            }
        }
    }

    static /* synthetic */ void T0(SifCommonRootContainer sifCommonRootContainer, String str, Object obj, int i11, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sendEvent");
        }
        if ((i11 & 2) != 0) {
            obj = null;
        }
        sifCommonRootContainer.S0(str, obj);
    }

    private final void S0(String eventName, Object params) {
        if (!v0()) {
            this.mPendingLynxEventList.add(TuplesKt.to(eventName, params));
            return;
        }
        IKitViewService iKitViewService = this.mKitView;
        if (iKitViewService != null) {
            iKitViewService.sendEvent(eventName, params);
        }
    }

    @Override // com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(@NotNull Uri uri, @Nullable IKitViewService kitView, @NotNull SchemaModelUnion schemaModelUnion) {
        IBulletLifeCycle iBulletLifeCycleB;
        ViewGroup viewGroup;
        BooleanParam hideNavBar;
        Activity activity;
        BDXPageModel bDXPageModel;
        CommonWebParamsBundle commonWebParamsBundle;
        BooleanParam booleanParamE0;
        CommonWebParamsBundle commonWebParamsBundle2;
        StringParam stringParamY;
        BDXPageModel bDXPageModel2;
        StringParam title;
        ISifBusinessHolder iSifBusinessHolder;
        IDisableSwipeHandler iDisableSwipeHandlerP;
        IServiceContext serviceContext;
        this.mKitView = kitView;
        BulletContainerView bulletContainerView = this.mBulletContainerView;
        if (bulletContainerView != null && (serviceContext = bulletContainerView.getServiceContext()) != null) {
            serviceContext.putDependency(ISifAccessKeyProvider.class, new ISifAccessKeyProvider() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer.onLoadModelSuccess.1
                @Override // com.bytedance.android.sif.initializer.depend.business.ISifAccessKeyProvider
                @NotNull
                public String a() {
                    return SifCommonRootContainer.this.accessKey;
                }
            });
        }
        SifSdkSettingsManager sifSdkSettingsManager = SifSdkSettingsManager.f15944a;
        SifSettingsModel sifSettingsModel = sifSdkSettingsManager.get();
        String value = null;
        if (NumberExtKt.a(sifSettingsModel != null ? Boolean.valueOf(sifSettingsModel.getEnableSifLoading()) : null) && SifHostDependManager.f33362a.g()) {
            R0(schemaModelUnion);
        }
        ISchemaModel uiModel = schemaModelUnion.getUiModel();
        BDXPageModel bDXPageModel3 = uiModel instanceof BDXPageModel ? (BDXPageModel) uiModel : null;
        if (bDXPageModel3 != null) {
            this.mUiModel = bDXPageModel3;
        }
        ISchemaModel kitModel = schemaModelUnion.getKitModel();
        this.mKitModel = kitModel;
        if (kitModel instanceof CommonWebParamsBundle) {
            this.webParams = kitModel instanceof CommonWebParamsBundle ? (CommonWebParamsBundle) kitModel : null;
        } else if (kitModel instanceof BDXLynxKitModel) {
            this.lynxParams = kitModel instanceof BDXLynxKitModel ? (BDXLynxKitModel) kitModel : null;
        }
        BulletContainerView bulletContainerView2 = this.mBulletContainerView;
        this.extraParams = bulletContainerView2 != null ? (CommonExtraParamsBundle) bulletContainerView2.extraSchemaModelOfType(CommonExtraParamsBundle.class) : null;
        if (!y0() || q()) {
            CommonExtraParamsBundle commonExtraParamsBundle = this.extraParams;
            boolean zAreEqual = false;
            if (commonExtraParamsBundle != null) {
                if (Intrinsics.areEqual("0", commonExtraParamsBundle.b().getValue())) {
                    commonExtraParamsBundle.k(true);
                } else if (Intrinsics.areEqual("1", commonExtraParamsBundle.b().getValue())) {
                    commonExtraParamsBundle.k(false);
                }
                if (uri.isHierarchical()) {
                    SifSettingsModel sifSettingsModel2 = sifSdkSettingsManager.get();
                    List<String> listM = sifSettingsModel2 != null ? sifSettingsModel2.M() : null;
                    commonExtraParamsBundle.k(listM == null || !CollectionsKt___CollectionsKt.contains(listM, uri.getHost()));
                }
                if (commonExtraParamsBundle.getEnableSwipe() && (iSifBusinessHolder = this.customBusinessHolder) != null && (iDisableSwipeHandlerP = iSifBusinessHolder.getDisableSwipeHandler()) != null) {
                    iDisableSwipeHandlerP.a();
                }
            }
            p0(this.mActivity);
            BDXPageModel bDXPageModel4 = this.mUiModel;
            if (bDXPageModel4 != null && (title = bDXPageModel4.getTitle()) != null) {
                value = title.getValue();
            }
            if (TextUtils.isEmpty(value) && (commonWebParamsBundle2 = this.webParams) != null && (stringParamY = commonWebParamsBundle2.Y()) != null && (bDXPageModel2 = this.mUiModel) != null) {
                bDXPageModel2.setTitle(stringParamY);
            }
            CommonWebParamsBundle commonWebParamsBundle3 = this.webParams;
            if (((commonWebParamsBundle3 == null || (booleanParamE0 = commonWebParamsBundle3.e0()) == null) ? false : Intrinsics.areEqual(booleanParamE0.getValue(), Boolean.TRUE)) && (commonWebParamsBundle = this.webParams) != null) {
                commonWebParamsBundle.x0(new BooleanParam(Boolean.FALSE));
            }
            BDXPageModel bDXPageModel5 = this.mUiModel;
            if (bDXPageModel5 != null) {
                j0(bDXPageModel5);
            }
            SifTitleBar sifTitleBarA = this.titleBarProvider.getSifTitleBar();
            if (sifTitleBarA != null && (bDXPageModel = this.mUiModel) != null) {
                ISifTitleBarCustomer iSifTitleBarCustomer = this.titleBarCustomer;
                if (iSifTitleBarCustomer != null) {
                    iSifTitleBarCustomer.a(sifTitleBarA, bDXPageModel);
                }
                ISifTitleBarCustomer iSifTitleBarCustomer2 = this.titleBarCustomer;
                if (iSifTitleBarCustomer2 != null && iSifTitleBarCustomer2.b(sifTitleBarA.getRightCustomLayout(), bDXPageModel)) {
                    this.rightTitleBarLayoutCustom = true;
                    sifTitleBarA.setRightBtnVisibility(sifTitleBarA.getRightCustomLayout());
                }
            }
            CommonWebParamsBundle commonWebParamsBundle4 = this.webParams;
            if (commonWebParamsBundle4 != null) {
                if (commonWebParamsBundle4.X() && (activity = this.mActivity) != null && !activity.isFinishing()) {
                    SifViewUtils.f33607a.l(new DialogBuilder(activity, null, activity.getString(R.string.__res_0x7f1316b6), null, null, activity.getString(R.string.__res_0x7f1316b4), new DialogInterface.OnClickListener() { // from class: com.bytedance.android.sif.container.b
                        @Override // android.content.DialogInterface.OnClickListener
                        public final void onClick(DialogInterface dialogInterface, int i11) {
                            SifCommonRootContainer.I0(dialogInterface, i11);
                        }
                    }, null, false, 410, null));
                }
                H0(commonWebParamsBundle4);
            }
            BDXPageModel bDXPageModel6 = this.mUiModel;
            if (bDXPageModel6 != null && (hideNavBar = bDXPageModel6.getHideNavBar()) != null) {
                zAreEqual = Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE);
            }
            if (zAreEqual) {
                UIUtils.setViewVisibility(this.titleBarDivide, 8);
                View view = this.rootView;
                if (view != null && (viewGroup = (ViewGroup) view.findViewById(R.id.dpa)) != null) {
                    viewGroup.setVisibility(8);
                }
            }
            ISifBusinessHolder iSifBusinessHolder2 = this.customBusinessHolder;
            if (iSifBusinessHolder2 == null || (iBulletLifeCycleB = iSifBusinessHolder2.getUriLoadDelegate()) == null) {
                return;
            }
            iBulletLifeCycleB.onLoadModelSuccess(uri, kitView, schemaModelUnion);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void I0(DialogInterface dialogInterface, int i11) {
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
    }

    private final void g1() {
        DefaultLoadingProgressBarView defaultLoadingProgressBarViewE1;
        BulletContainerView bulletContainerView = this.mBulletContainerView;
        if (bulletContainerView != null) {
            bulletContainerView.dispatchShowLoading();
        }
        if (this.viewService == null) {
            IBulletService iBulletService = ServiceCenter.INSTANCE.instance().get("sif", IViewService.class);
            this.viewService = iBulletService instanceof SifViewServiceProvider ? (SifViewServiceProvider) iBulletService : null;
        }
        SifViewServiceProvider sifViewServiceProvider = this.viewService;
        if (sifViewServiceProvider == null || (defaultLoadingProgressBarViewE1 = sifViewServiceProvider.getLoadingProgressBarView()) == null) {
            return;
        }
        defaultLoadingProgressBarViewE1.show();
    }

    private final void R0(SchemaModelUnion schemaModelUnion) {
        ISchemaData schemaData = schemaModelUnion.getSchemaData();
        ISchemaMutableData iSchemaMutableData = schemaData instanceof ISchemaMutableData ? (ISchemaMutableData) schemaData : null;
        if (iSchemaMutableData != null) {
            iSchemaMutableData.removeParam("show_loading");
            Bundle bundle = iSchemaMutableData.get_innerBundle();
            if (bundle != null) {
                bundle.putBoolean("show_loading", true);
            }
            ISchemaModel containerModel = schemaModelUnion.getContainerModel();
            BDXContainerModel bDXContainerModel = containerModel instanceof BDXContainerModel ? (BDXContainerModel) containerModel : null;
            if (bDXContainerModel != null) {
                bDXContainerModel.setShowLoading(new BooleanParam(schemaModelUnion.getSchemaData(), "show_loading", Boolean.TRUE));
            }
        }
    }

    @Override // com.bytedance.android.sif.container.IBulletRootContainer
    @NotNull
    public IBulletActivityDelegate Y8() {
        return new BaseBulletActivityDelegate() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$provideActivityDelegate$1
            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public void onCreate(@NotNull Activity activity, @Nullable Bundle savedInstanceState) {
                this.f32965a.z0(activity, savedInstanceState);
                this.f32965a.x0(WidgetCostModule.TYPE_ON_CREATE);
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public void onDestroy(@NotNull Activity activity) {
                SifWebViewUtils.f33613a.a(this.f32965a.getMWebView());
                this.f32965a.A0(activity);
                BulletContainerView mBulletContainerView = this.f32965a.getMBulletContainerView();
                if (mBulletContainerView != null) {
                    mBulletContainerView.onEvent(new IEvent() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$provideActivityDelegate$1$onDestroy$1

                        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
                        @NotNull
                        private final String name = "close";

                        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
                        @Nullable
                        private final Object params;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @NotNull
                        public String getName() {
                            return this.name;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @Nullable
                        public Object getParams() {
                            return this.params;
                        }
                    });
                }
                this.f32965a.x0(LiveCommonConstants.REASON_ON_DEDTROY);
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public void onStart(@NotNull Activity activity) {
                this.f32965a.x0(WidgetCostModule.TYPE_ON_START);
                this.f32965a.W0(true);
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public void onStop(@NotNull Activity activity) {
                this.f32965a.x0("onStop");
                this.f32965a.W0(false);
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public void onPause(@NotNull Activity activity) throws JSONException {
                this.f32965a.x0("onPause");
                SSWebView mWebView = this.f32965a.getMWebView();
                if (mWebView != null) {
                    mWebView.onPause();
                }
                SifWebViewUtils.f33613a.o(this.f32965a.getMActivity(), this.f32965a.getMWebView());
                long jCurrentTimeMillis = System.currentTimeMillis() - this.f32965a.mResumeTime;
                this.f32965a.mResumeTime = 0L;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("duration", String.valueOf(jCurrentTimeMillis));
                SifLog.a().d("h5_stay_time").i(jSONObject).n(false);
                this.f32965a.B0(activity);
                BulletContainerView mBulletContainerView = this.f32965a.getMBulletContainerView();
                if (mBulletContainerView != null) {
                    mBulletContainerView.onEvent(new IEvent() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$provideActivityDelegate$1$onPause$1

                        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
                        @NotNull
                        private final String name = "invisible";

                        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
                        @Nullable
                        private final Object params;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @NotNull
                        public String getName() {
                            return this.name;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @Nullable
                        public Object getParams() {
                            return this.params;
                        }
                    });
                }
                SifLogger.c(PlayBufferManager.PRERENDER_KEY, "common onPause");
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public void onResume(@NotNull Activity activity) {
                this.f32965a.x0("onResume");
                SSWebView mWebView = this.f32965a.getMWebView();
                if (mWebView != null) {
                    mWebView.onResume();
                    mWebView.resumeTimers();
                }
                this.f32965a.mResumeTime = System.currentTimeMillis();
                this.f32965a.C0(activity);
                BulletContainerView mBulletContainerView = this.f32965a.getMBulletContainerView();
                if (mBulletContainerView != null) {
                    mBulletContainerView.onEvent(new IEvent() { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$provideActivityDelegate$1$onResume$2

                        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
                        @NotNull
                        private final String name = "visible";

                        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
                        @Nullable
                        private final Object params;

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @NotNull
                        public String getName() {
                            return this.name;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @Nullable
                        public Object getParams() {
                            return this.params;
                        }
                    });
                }
            }

            @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
            public void onConfigurationChanged(@NotNull Activity activity, @Nullable Configuration newConfig) {
                this.f32965a.F0(activity, newConfig);
            }
        };
    }

    protected void F0(@NotNull Activity activity, @Nullable Configuration newConfig) {
        SifLogger.c("sif-bullet", "onConfigurationChangedInner: activity = " + activity.getPackageName() + ", newConfig = " + newConfig);
    }

    protected void B0(@NotNull Activity activity) {
        i1();
    }

    public final void i1() {
        SifLogger.c("SifCommonRootContainer", "unbindDownload");
        View view = this.rootView;
        if (view != null) {
            IWebDownloadPresenter second = J().getSecond();
            if (second != null) {
                second.b(view, this.mWebView);
            }
            this.isDownloadBinded = false;
        }
    }

    public final void p() {
        View view;
        SifLogger.c("SifCommonRootContainer", "bindDownload isDownloadUnbind : " + this.isDownloadBinded);
        if (this.isDownloadBinded || (view = this.rootView) == null) {
            return;
        }
        Pair<Boolean, IWebDownloadPresenter> pairJ = J();
        IWebDownloadPresenter second = pairJ.getSecond();
        if (second != null) {
            second.c(view, this.mWebView);
        }
        this.isDownloadBinded = pairJ.getFirst().booleanValue();
    }

    protected void C0(@NotNull Activity activity) {
        p();
    }

    protected boolean q() {
        CommonExtraParamsBundle commonExtraParamsBundle = this.extraParams;
        boolean z11 = !TextUtils.isEmpty(commonExtraParamsBundle != null ? commonExtraParamsBundle.e() : null);
        if (!z11) {
            IHostContextDepend hostContextDepend = BaseRuntime.INSTANCE.getHostContextDepend();
            if ((hostContextDepend != null && hostContextDepend.isDebuggable()) && this.mActivity != null) {
                SifLogger.f("SifCommonRootContainer", "bullet参数不合法", null, 4, null);
            }
        }
        return z11;
    }

    public void g0() throws JSONException {
        SSWebView sSWebView = this.mWebView;
        boolean z11 = false;
        if (sSWebView != null && sSWebView.canGoBack()) {
            z11 = true;
        }
        if (z11) {
            SSWebView sSWebView2 = this.mWebView;
            if (sSWebView2 != null) {
                sSWebView2.goBack();
                return;
            }
            return;
        }
        D0();
    }

    protected final void D0() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("method", this.mBackMethod);
        SifLog.a().d("h5_leave_detail").i(jSONObject).n(false);
        this.backDelegate.a(this.context);
    }

    public final void j0(@NotNull BDXPageModel uiModel) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        AbsTitleBarIconResIdProvider absTitleBarIconResIdProviderC;
        TitleBarIconRes titleBarIconResC;
        ViewGroup viewGroup3;
        if (this.isFallback) {
            uiModel.setHideNavBar(new BooleanParam(Boolean.FALSE));
            SifHostDependManager.f33362a.o(true);
        }
        Context context = this.context;
        if (context != null) {
            this.titleBarProvider.initWithParams(context, Uri.EMPTY, uiModel);
            AppCompatTextView appCompatTextView = this.sifBgBrowserTitle;
            if (appCompatTextView != null) {
                String value = uiModel.getTitle().getValue();
                if (value == null) {
                    value = "";
                }
                appCompatTextView.setText(value);
            }
            View view = this.rootView;
            if (view != null && (viewGroup3 = (ViewGroup) view.findViewById(R.id.dpa)) != null) {
                if (viewGroup3.getChildCount() > 1) {
                    viewGroup3.removeViews(1, viewGroup3.getChildCount() - 1);
                }
                viewGroup3.addView(this.titleBarProvider.getBulletTitleBar().getTitleBarRoot());
            }
        }
        this.titleBarProvider.setBackListener(new View.OnClickListener() { // from class: com.bytedance.android.sif.container.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) throws JSONException {
                SifCommonRootContainer.k0(this.f33083a, view2);
            }
        });
        this.titleBarProvider.setCloseAllListener(new View.OnClickListener() { // from class: com.bytedance.android.sif.container.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                SifCommonRootContainer.l0(this.f33084a, view2);
            }
        });
        IBulletViewProvider.IBulletTitleBar bulletTitleBar = this.titleBarProvider.getBulletTitleBar();
        Integer value2 = uiModel.getNavBarColor().getValue();
        bulletTitleBar.setTitleBarBackgroundColor(value2 != null ? value2.intValue() : ContextCompat.getColor(bulletTitleBar.getTitleBarRoot().getContext(), R.color.__res_0x7f0606d0));
        ImageView reportView = bulletTitleBar.getReportView();
        if (reportView != null) {
            reportView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.sif.container.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SifCommonRootContainer.m0(this.f33085a, view2);
                }
            });
        }
        ImageView shareView = bulletTitleBar.getShareView();
        if (shareView != null) {
            shareView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.sif.container.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SifCommonRootContainer.n0(this.f33086a, view2);
                }
            });
        }
        ImageView moreButtonView = bulletTitleBar.getMoreButtonView();
        if (moreButtonView != null) {
            moreButtonView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.android.sif.container.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SifCommonRootContainer.o0(this.f33087a, view2);
                }
            });
        }
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        if (iSifBusinessHolder != null && (absTitleBarIconResIdProviderC = iSifBusinessHolder.getTitleBarIconResIdProvider()) != null && (titleBarIconResC = absTitleBarIconResIdProviderC.c()) != null) {
            Integer backIcon = titleBarIconResC.getBackIcon();
            if (backIcon != null) {
                int iIntValue = backIcon.intValue();
                ImageView backView = bulletTitleBar.getBackView();
                if (backView != null) {
                    backView.setImageResource(iIntValue);
                }
            }
            Integer closeAllIcon = titleBarIconResC.getCloseAllIcon();
            if (closeAllIcon != null) {
                int iIntValue2 = closeAllIcon.intValue();
                ImageView closeAllView = bulletTitleBar.getCloseAllView();
                if (closeAllView != null) {
                    closeAllView.setImageResource(iIntValue2);
                }
            }
            Integer reportIcon = titleBarIconResC.getReportIcon();
            if (reportIcon != null) {
                int iIntValue3 = reportIcon.intValue();
                ImageView reportView2 = bulletTitleBar.getReportView();
                if (reportView2 != null) {
                    reportView2.setImageResource(iIntValue3);
                }
            }
            Integer shareIcon = titleBarIconResC.getShareIcon();
            if (shareIcon != null) {
                int iIntValue4 = shareIcon.intValue();
                ImageView shareView2 = bulletTitleBar.getShareView();
                if (shareView2 != null) {
                    shareView2.setImageResource(iIntValue4);
                }
            }
            Integer moreIcon = titleBarIconResC.getMoreIcon();
            if (moreIcon != null) {
                int iIntValue5 = moreIcon.intValue();
                ImageView moreButtonView2 = bulletTitleBar.getMoreButtonView();
                if (moreButtonView2 != null) {
                    moreButtonView2.setImageResource(iIntValue5);
                }
            }
        }
        if (Intrinsics.areEqual(uiModel.getHideNavBar().getValue(), Boolean.TRUE)) {
            UIUtils.setViewVisibility(this.titleBarProvider.getBulletTitleBar().getTitleBarRoot(), 8);
            UIUtils.setViewVisibility(this.titleBarDivide, 8);
            View view2 = this.rootView;
            if (view2 == null || (viewGroup2 = (ViewGroup) view2.findViewById(R.id.dpa)) == null) {
                return;
            }
            viewGroup2.setVisibility(8);
            return;
        }
        UIUtils.setViewVisibility(this.titleBarProvider.getBulletTitleBar().getTitleBarRoot(), 0);
        UIUtils.setViewVisibility(this.titleBarDivide, 0);
        View view3 = this.rootView;
        if (view3 == null || (viewGroup = (ViewGroup) view3.findViewById(R.id.dpa)) == null) {
            return;
        }
        viewGroup.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k0(SifCommonRootContainer sifCommonRootContainer, View view) throws JSONException {
        sifCommonRootContainer.mBackMethod = "click_button";
        sifCommonRootContainer.g0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void l0(SifCommonRootContainer sifCommonRootContainer, View view) {
        sifCommonRootContainer.backDelegate.a(sifCommonRootContainer.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void m0(SifCommonRootContainer sifCommonRootContainer, View view) {
        IReportDepend iReportDependH;
        LongParam longParamY;
        Activity activity = sifCommonRootContainer.mActivity;
        if (activity == null || (iReportDependH = SifHostDependManager.f33362a.h()) == null) {
            return;
        }
        AdExtraParamsBundle adExtraParamsBundle = sifCommonRootContainer.adExtraParams;
        iReportDependH.a(activity, String.valueOf((adExtraParamsBundle == null || (longParamY = adExtraParamsBundle.y()) == null) ? null : longParamY.getValue()), sifCommonRootContainer.contextProviderFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n0(SifCommonRootContainer sifCommonRootContainer, View view) {
        IShareDepend iShareDependI;
        Activity activity = sifCommonRootContainer.mActivity;
        if (activity == null || (iShareDependI = SifHostDependManager.f33362a.i()) == null) {
            return;
        }
        SifShareParams sifShareParams = new SifShareParams(null, null, 3, null);
        sifShareParams.a(sifCommonRootContainer.originUrl);
        Unit unit = Unit.INSTANCE;
        iShareDependI.b(activity, sifShareParams, sifCommonRootContainer.mWebView, sifCommonRootContainer.contextProviderFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    public static final void o0(SifCommonRootContainer sifCommonRootContainer, View view) {
        boolean z11;
        PopupWindowManager popupWindowManager;
        PopupWindow popupWindowC;
        PopupWindowManager popupWindowManager2 = sifCommonRootContainer.popupWindowManager;
        if (popupWindowManager2 != null) {
            z11 = popupWindowManager2.a();
        }
        if (!z11 || (popupWindowManager = sifCommonRootContainer.popupWindowManager) == null || (popupWindowC = popupWindowManager.c(sifCommonRootContainer.popupClickListener)) == null) {
            return;
        }
        popupWindowC.showAsDropDown(view, 0, -12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d1(CharSequence title) {
        BooleanParam booleanParamF0;
        if (SifWebViewUtils.f33613a.j(title)) {
            return;
        }
        CommonWebParamsBundle commonWebParamsBundle = this.webParams;
        if (!((commonWebParamsBundle == null || (booleanParamF0 = commonWebParamsBundle.f0()) == null) ? false : Intrinsics.areEqual(booleanParamF0.getValue(), Boolean.TRUE)) || TextUtils.isEmpty(title)) {
            return;
        }
        TextView titleView = this.titleBarProvider.getBulletTitleBar().getTitleView();
        if (titleView != null) {
            titleView.setText(title);
        }
        AppCompatTextView appCompatTextView = this.sifBgBrowserTitle;
        if (appCompatTextView == null) {
            return;
        }
        appCompatTextView.setText(title);
    }

    public final void U0(@NotNull Activity activity) {
        this.mActivity = activity;
    }

    public final void E0(@Nullable CloseEventMsg event) {
        if (event != null) {
            Integer containerHashCode = event.getContainerHashCode();
            if (containerHashCode != null && containerHashCode.intValue() == 0) {
                return;
            }
            IKitViewService iKitViewService = this.mKitView;
            if ((iKitViewService != null ? iKitViewService.getKitType() : null) == KitType.LYNX) {
                IKitViewService iKitViewService2 = this.mKitView;
                if (Intrinsics.areEqual(iKitViewService2 != null ? Integer.valueOf(iKitViewService2.hashCode()) : null, event.getContainerHashCode())) {
                    this.backDelegate.a(this.context);
                    return;
                }
            }
            IKitViewService iKitViewService3 = this.mKitView;
            if ((iKitViewService3 != null ? iKitViewService3.getKitType() : null) == KitType.WEB) {
                SSWebView sSWebView = this.mWebView;
                if (Intrinsics.areEqual(sSWebView != null ? Integer.valueOf(sSWebView.hashCode()) : null, event.getContainerHashCode())) {
                    this.backDelegate.a(this.context);
                    return;
                }
            }
            if (this.mActivity instanceof SifContainerActivity) {
                this.backDelegate.a(this.context);
            }
        }
    }

    protected final boolean t0() {
        SifSettingsModel sifSettingsModel = SifSdkSettingsManager.f15944a.get();
        boolean z11 = false;
        if (sifSettingsModel != null && !sifSettingsModel.getEnableDynamicNavbar()) {
            z11 = true;
        }
        return !z11;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000d  */
    protected void h1() {
        boolean z11;
        SSWebView sSWebView = this.mWebView;
        if (sSWebView != null) {
            z11 = sSWebView.canGoBack();
        }
        if (z11) {
            UIUtils.setViewVisibility(this.titleBarProvider.getBulletTitleBar().getCloseAllView(), 0);
        } else {
            UIUtils.setViewVisibility(this.titleBarProvider.getBulletTitleBar().getCloseAllView(), 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x0(String status) {
        ALog.d("bullet_container", StringsKt__StringBuilderKt.append(StringsKt__StringBuilderKt.append(StringsKt__StringBuilderKt.append(StringsKt__StringBuilderKt.append(new StringBuilder(), "platform = ", V()), "status = ", status), "module_name = ", ""), "url = ", this.currentUrl).toString());
    }

    private final String V() {
        return this.webParams != null ? PermissionConstant.DomainKey.WEB_VIEW : "unknown";
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000c  */
    private final void h0(Context context) {
        View view;
        IErrorViewSetter iErrorViewSetter = this.errorViewSetter;
        if (iErrorViewSetter != null) {
            View viewA = iErrorViewSetter.a(context, this.mWebView);
            view = viewA;
            if (viewA == null) {
                SifDefaultView sifDefaultView = new SifDefaultView(context, null, 0, 6, null);
                sifDefaultView.setStatus(new SifDefaultStatus.Builder(context).d(R.drawable.__res_0x7f0809f1).e(R.string.__res_0x7f1316b5).c(R.string.__res_0x7f1316ad).b(ButtonStyle.BORDER, R.string.__res_0x7f1316b9, new View.OnClickListener() { // from class: com.bytedance.android.sif.container.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        SifCommonRootContainer.i0(this.f33082a, view2);
                    }
                }).getMStatus());
                sifDefaultView.setBackgroundColor(0);
                view = sifDefaultView;
            }
        } else {
            SifDefaultView sifDefaultView2 = new SifDefaultView(context, null, 0, 6, null);
            sifDefaultView2.setStatus(new SifDefaultStatus.Builder(context).d(R.drawable.__res_0x7f0809f1).e(R.string.__res_0x7f1316b5).c(R.string.__res_0x7f1316ad).b(ButtonStyle.BORDER, R.string.__res_0x7f1316b9, new View.OnClickListener() { // from class: com.bytedance.android.sif.container.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SifCommonRootContainer.i0(this.f33082a, view2);
                }
            }).getMStatus());
            sifDefaultView2.setBackgroundColor(0);
            view = sifDefaultView2;
        }
        SifStatusView sifStatusView = this.mErrorView;
        if (sifStatusView != null) {
            sifStatusView.setBuilder(SifStatusView.Builder.INSTANCE.a(context).g(view));
        }
        SifStatusView sifStatusView2 = this.mErrorView;
        if (sifStatusView2 == null) {
            return;
        }
        sifStatusView2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i0(SifCommonRootContainer sifCommonRootContainer, View view) {
        SSWebView sSWebView = sifCommonRootContainer.mWebView;
        if (sSWebView != null) {
            sSWebView.reload();
        }
    }

    private final void p0(final Activity activity) {
        PopupWindowManager popupWindowManager;
        BooleanParam booleanParamZ;
        if (activity != null) {
            if (this.popupClickListener == null) {
                this.popupClickListener = new View.OnClickListener() { // from class: com.bytedance.android.sif.container.i
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        SifCommonRootContainer.q0(this.f33090a, activity, view);
                    }
                };
            }
            this.popupWindowManager = new PopupWindowManager(activity, this.popupClickListener);
            CommonWebParamsBundle commonWebParamsBundle = this.webParams;
            if (!((commonWebParamsBundle == null || (booleanParamZ = commonWebParamsBundle.Z()) == null) ? false : Intrinsics.areEqual(booleanParamZ.getValue(), Boolean.TRUE)) || (popupWindowManager = this.popupWindowManager) == null) {
                return;
            }
            popupWindowManager.d("copylink", 4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(SifCommonRootContainer sifCommonRootContainer, Activity activity, View view) {
        SSWebView sSWebView;
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        PopupWindowManager popupWindowManager = sifCommonRootContainer.popupWindowManager;
        if (popupWindowManager != null) {
            popupWindowManager.b();
        }
        if (TextUtils.isEmpty(sifCommonRootContainer.currentUrl)) {
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.do9) {
            SifWebViewUtils.l(SifWebViewUtils.f33613a, activity, sifCommonRootContainer.currentUrl, false, 4, null);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == R.id.do_) {
            SifWebViewUtils.f33613a.b(activity, sifCommonRootContainer.currentUrl);
            UIUtils.displayToastWithIcon(activity, R.drawable.__res_0x7f0809f2, R.string.__res_0x7f1316ae);
        } else {
            if (numValueOf == null || numValueOf.intValue() != R.id.do__res_0x7f0a1e93 || (sSWebView = sifCommonRootContainer.mWebView) == null) {
                return;
            }
            sSWebView.reload();
        }
    }

    protected final void B() {
        ViewGroup viewGroup;
        UIUtils.setViewVisibility(this.titleBarProvider.getBulletTitleBar().getTitleBarRoot(), 8);
        UIUtils.setViewVisibility(this.titleBarDivide, 8);
        View view = this.rootView;
        if (view == null || (viewGroup = (ViewGroup) view.findViewById(R.id.dpa)) == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:21:0x0038  */
    public final void w0() {
        boolean z11;
        BooleanParam hideNavBar;
        IntegerParam titleBarStyle;
        Integer value;
        BooleanParam booleanParamI0;
        CommonWebParamsBundle commonWebParamsBundle = this.webParams;
        if (!((commonWebParamsBundle == null || (booleanParamI0 = commonWebParamsBundle.i0()) == null) ? false : Intrinsics.areEqual(booleanParamI0.getValue(), Boolean.TRUE))) {
            y();
            return;
        }
        BDXPageModel bDXPageModel = this.mUiModel;
        if (bDXPageModel != null && (titleBarStyle = bDXPageModel.getTitleBarStyle()) != null && (value = titleBarStyle.getValue()) != null) {
            z11 = value.intValue() == 1;
        }
        if (z11) {
            z();
            return;
        }
        BDXPageModel bDXPageModel2 = this.mUiModel;
        if ((bDXPageModel2 == null || (hideNavBar = bDXPageModel2.getHideNavBar()) == null) ? false : Intrinsics.areEqual(hideNavBar.getValue(), Boolean.TRUE)) {
            return;
        }
        UIUtils.setViewVisibility(this.titleBarProvider.getBulletTitleBar().getTitleBarRoot(), 0);
        UIUtils.setViewVisibility(this.titleBarDivide, 0);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:35:0x009c  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:59:0x0108  */
    protected void y() {
        ImageView backView;
        ImageView closeAllView;
        ImageView shareView;
        ImageView reportView;
        Integer moreIcon;
        Integer reportIcon;
        Unit unit;
        Integer shareIcon;
        Unit unit2;
        Integer closeAllIcon;
        Unit unit3;
        Integer backIcon;
        Unit unit4;
        AbsTitleBarIconResIdProvider absTitleBarIconResIdProviderC;
        this.currentTitleBarType = "1";
        UIUtils.setViewVisibility(this.titleBarDivide, 8);
        UIUtils.setViewVisibility(this.titleShadow, 8);
        AppCompatTextView appCompatTextView = this.sifBgBrowserTitle;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        SifTitleBarProvider sifTitleBarProvider = this.titleBarProvider;
        sifTitleBarProvider.getBulletTitleBar().setTitleBarBackgroundColor(0);
        TextView titleView = sifTitleBarProvider.getBulletTitleBar().getTitleView();
        if (titleView != null) {
            titleView.setVisibility(8);
        }
        sifTitleBarProvider.getBulletTitleBar().getTitleBarRoot().setBackgroundColor(0);
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        Unit unit5 = null;
        TitleBarIconRes titleBarIconResA = (iSifBusinessHolder == null || (absTitleBarIconResIdProviderC = iSifBusinessHolder.getTitleBarIconResIdProvider()) == null) ? null : absTitleBarIconResIdProviderC.a();
        if (titleBarIconResA != null && (backIcon = titleBarIconResA.getBackIcon()) != null) {
            int iIntValue = backIcon.intValue();
            ImageView backView2 = sifTitleBarProvider.getBulletTitleBar().getBackView();
            if (backView2 != null) {
                backView2.setImageResource(iIntValue);
                unit4 = Unit.INSTANCE;
            } else {
                unit4 = null;
            }
            if (unit4 == null) {
                backView = sifTitleBarProvider.getBulletTitleBar().getBackView();
                if (backView != null) {
                    backView.setImageResource(R.drawable.__res_0x7f0809f6);
                    Unit unit6 = Unit.INSTANCE;
                }
            }
        } else {
            backView = sifTitleBarProvider.getBulletTitleBar().getBackView();
            if (backView != null) {
                backView.setImageResource(R.drawable.__res_0x7f0809f6);
                Unit unit7 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (closeAllIcon = titleBarIconResA.getCloseAllIcon()) != null) {
            int iIntValue2 = closeAllIcon.intValue();
            ImageView closeAllView2 = sifTitleBarProvider.getBulletTitleBar().getCloseAllView();
            if (closeAllView2 != null) {
                closeAllView2.setImageResource(iIntValue2);
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            if (unit3 == null) {
                closeAllView = sifTitleBarProvider.getBulletTitleBar().getCloseAllView();
                if (closeAllView != null) {
                    closeAllView.setImageResource(R.drawable.__res_0x7f0809fa);
                    Unit unit8 = Unit.INSTANCE;
                }
            }
        } else {
            closeAllView = sifTitleBarProvider.getBulletTitleBar().getCloseAllView();
            if (closeAllView != null) {
                closeAllView.setImageResource(R.drawable.__res_0x7f0809fa);
                Unit unit9 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (shareIcon = titleBarIconResA.getShareIcon()) != null) {
            int iIntValue3 = shareIcon.intValue();
            ImageView shareView2 = sifTitleBarProvider.getBulletTitleBar().getShareView();
            if (shareView2 != null) {
                shareView2.setImageResource(iIntValue3);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                shareView = sifTitleBarProvider.getBulletTitleBar().getShareView();
                if (shareView != null) {
                    shareView.setImageResource(R.drawable.__res_0x7f080a01);
                    Unit unit10 = Unit.INSTANCE;
                }
            }
        } else {
            shareView = sifTitleBarProvider.getBulletTitleBar().getShareView();
            if (shareView != null) {
                shareView.setImageResource(R.drawable.__res_0x7f080a01);
                Unit unit11 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (reportIcon = titleBarIconResA.getReportIcon()) != null) {
            int iIntValue4 = reportIcon.intValue();
            ImageView reportView2 = sifTitleBarProvider.getBulletTitleBar().getReportView();
            if (reportView2 != null) {
                reportView2.setImageResource(iIntValue4);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                reportView = sifTitleBarProvider.getBulletTitleBar().getReportView();
                if (reportView != null) {
                    reportView.setImageResource(R.drawable.__res_0x7f0809fe);
                    Unit unit12 = Unit.INSTANCE;
                }
            }
        } else {
            reportView = sifTitleBarProvider.getBulletTitleBar().getReportView();
            if (reportView != null) {
                reportView.setImageResource(R.drawable.__res_0x7f0809fe);
                Unit unit13 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (moreIcon = titleBarIconResA.getMoreIcon()) != null) {
            int iIntValue5 = moreIcon.intValue();
            ImageView moreButtonView = sifTitleBarProvider.getBulletTitleBar().getMoreButtonView();
            if (moreButtonView != null) {
                moreButtonView.setImageResource(iIntValue5);
                unit5 = Unit.INSTANCE;
            }
            if (unit5 != null) {
                return;
            }
        }
        ImageView moreButtonView2 = sifTitleBarProvider.getBulletTitleBar().getMoreButtonView();
        if (moreButtonView2 != null) {
            moreButtonView2.setImageResource(R.drawable.__res_0x7f0809fc);
            Unit unit14 = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005b  */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    protected void z() {
        ImageView backView;
        ImageView shareView;
        ImageView reportView;
        Integer moreIcon;
        Integer reportIcon;
        Integer shareIcon;
        Unit unit;
        Integer closeAllIcon;
        Integer backIcon;
        Unit unit2;
        AbsTitleBarIconResIdProvider absTitleBarIconResIdProviderC;
        this.currentTitleBarType = "1";
        UIUtils.setViewVisibility(this.titleBarDivide, 8);
        UIUtils.setViewVisibility(this.titleShadow, 0);
        UIUtils.setViewVisibility(this.titleBarProvider.getBulletTitleBar().getTitleBarRoot(), 0);
        AppCompatTextView appCompatTextView = this.sifBgBrowserTitle;
        if (appCompatTextView != null) {
            appCompatTextView.setVisibility(8);
        }
        SifTitleBarProvider sifTitleBarProvider = this.titleBarProvider;
        sifTitleBarProvider.enterImmersiveMode();
        ISifBusinessHolder iSifBusinessHolder = this.customBusinessHolder;
        Unit unit3 = null;
        TitleBarIconRes titleBarIconResB = (iSifBusinessHolder == null || (absTitleBarIconResIdProviderC = iSifBusinessHolder.getTitleBarIconResIdProvider()) == null) ? null : absTitleBarIconResIdProviderC.b();
        if (titleBarIconResB != null && (backIcon = titleBarIconResB.getBackIcon()) != null) {
            int iIntValue = backIcon.intValue();
            ImageView backView2 = sifTitleBarProvider.getBulletTitleBar().getBackView();
            if (backView2 != null) {
                backView2.setImageResource(iIntValue);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                backView = sifTitleBarProvider.getBulletTitleBar().getBackView();
                if (backView != null) {
                    backView.setImageResource(R.drawable.__res_0x7f0809f7);
                    Unit unit4 = Unit.INSTANCE;
                }
            }
        } else {
            backView = sifTitleBarProvider.getBulletTitleBar().getBackView();
            if (backView != null) {
                backView.setImageResource(R.drawable.__res_0x7f0809f7);
                Unit unit5 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResB != null && (closeAllIcon = titleBarIconResB.getCloseAllIcon()) != null) {
            int iIntValue2 = closeAllIcon.intValue();
            ImageView closeAllView = sifTitleBarProvider.getBulletTitleBar().getCloseAllView();
            if (closeAllView != null) {
                closeAllView.setImageResource(iIntValue2);
            }
        }
        if (titleBarIconResB != null && (shareIcon = titleBarIconResB.getShareIcon()) != null) {
            int iIntValue3 = shareIcon.intValue();
            ImageView shareView2 = sifTitleBarProvider.getBulletTitleBar().getShareView();
            if (shareView2 != null) {
                shareView2.setImageResource(iIntValue3);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                shareView = sifTitleBarProvider.getBulletTitleBar().getShareView();
                if (shareView != null) {
                    shareView.setImageResource(R.drawable.__res_0x7f080a02);
                    Unit unit6 = Unit.INSTANCE;
                }
            }
        } else {
            shareView = sifTitleBarProvider.getBulletTitleBar().getShareView();
            if (shareView != null) {
                shareView.setImageResource(R.drawable.__res_0x7f080a02);
                Unit unit7 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResB != null && (reportIcon = titleBarIconResB.getReportIcon()) != null) {
            int iIntValue4 = reportIcon.intValue();
            ImageView reportView2 = sifTitleBarProvider.getBulletTitleBar().getReportView();
            if (reportView2 != null) {
                reportView2.setImageResource(iIntValue4);
                unit3 = Unit.INSTANCE;
            }
            if (unit3 == null) {
                reportView = sifTitleBarProvider.getBulletTitleBar().getReportView();
                if (reportView != null) {
                    reportView.setImageResource(R.drawable.__res_0x7f0809ff);
                    Unit unit8 = Unit.INSTANCE;
                }
            }
        } else {
            reportView = sifTitleBarProvider.getBulletTitleBar().getReportView();
            if (reportView != null) {
                reportView.setImageResource(R.drawable.__res_0x7f0809ff);
                Unit unit9 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResB == null || (moreIcon = titleBarIconResB.getMoreIcon()) == null) {
            return;
        }
        int iIntValue5 = moreIcon.intValue();
        ImageView moreButtonView = sifTitleBarProvider.getBulletTitleBar().getMoreButtonView();
        if (moreButtonView != null) {
            moreButtonView.setImageResource(iIntValue5);
        }
    }

    @Nullable
    public final Bundle C(@Nullable Bundle params) {
        if (params == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("title", params.getString("title"));
        bundle.putString("see_ad_reason", params.getString("see_ad_reason"));
        bundle.putString("see_ad_reason_web_url", params.getString("see_ad_reason_web_url"));
        bundle.putInt("ad_style_type", params.getInt("ad_style_type"));
        bundle.putSerializable("ad_filter_words", params.getSerializable("ad_filter_words"));
        bundle.putLong("ad_id", params.getLong("ad_id"));
        bundle.putString("bundle_download_app_log_extra", params.getString("bundle_download_app_log_extra"));
        bundle.putString(AdDownloadConstants.BUNDLE_WEB_URL, params.getString(AdDownloadConstants.BUNDLE_WEB_URL));
        return bundle;
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/sif/container/SifCommonRootContainer$CloseEventCallbackImpl;", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "Lcom/bytedance/android/ad/bridges/event/IEventMsg;", "eventMsg", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "<init>", "(Lcom/bytedance/android/sif/container/SifCommonRootContainer;)V", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
    public final class CloseEventCallbackImpl implements OnEventCallback<IEventMsg> {
        public CloseEventCallbackImpl() {
        }

        @Override // com.bytedance.android.ad.bridges.event.OnEventCallback
        public void a(@NotNull IEventMsg eventMsg) {
            if (eventMsg instanceof CloseEventMsg) {
                SifCommonRootContainer.this.E0((CloseEventMsg) eventMsg);
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/sif/container/SifCommonRootContainer$BroadcastEventImpl;", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "Lcom/bytedance/android/ad/bridges/event/IEventMsg;", "eventMsg", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "<init>", "(Lcom/bytedance/android/sif/container/SifCommonRootContainer;)V", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
    public final class BroadcastEventImpl implements OnEventCallback<IEventMsg> {
        public BroadcastEventImpl() {
        }

        @Override // com.bytedance.android.ad.bridges.event.OnEventCallback
        public void a(@NotNull final IEventMsg eventMsg) {
            if (eventMsg instanceof BroadCastEventMsg) {
                WebViewTouchDelegate mWebViewTouchDelegate = SifCommonRootContainer.this.getMWebViewTouchDelegate();
                if (mWebViewTouchDelegate != null) {
                    mWebViewTouchDelegate.f(((BroadCastEventMsg) eventMsg).getParams());
                }
                BulletContainerView mBulletContainerView = SifCommonRootContainer.this.getMBulletContainerView();
                if (mBulletContainerView != null) {
                    mBulletContainerView.onEvent(new IEvent(eventMsg) { // from class: com.bytedance.android.sif.container.SifCommonRootContainer$BroadcastEventImpl$onCallback$1

                        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
                        @NotNull
                        private final String name = "notification";

                        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
                        @Nullable
                        private final Object params;

                        {
                            this.params = ((BroadCastEventMsg) eventMsg).getParams();
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @NotNull
                        public String getName() {
                            return this.name;
                        }

                        @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
                        @Nullable
                        public Object getParams() {
                            return this.params;
                        }
                    });
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/sif/container/SifCommonRootContainer$NavbarEventImpl;", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "Lcom/bytedance/android/ad/bridges/event/IEventMsg;", "eventMsg", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "<init>", "(Lcom/bytedance/android/sif/container/SifCommonRootContainer;)V", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
    public final class NavbarEventImpl implements OnEventCallback<IEventMsg> {
        public NavbarEventImpl() {
        }

        @Override // com.bytedance.android.ad.bridges.event.OnEventCallback
        public void a(@NotNull IEventMsg eventMsg) {
            if (eventMsg instanceof UpdateNavBarEventMsg) {
                UpdateNavBarEventMsg updateNavBarEventMsg = (UpdateNavBarEventMsg) eventMsg;
                if (updateNavBarEventMsg.getType() != null && SifCommonRootContainer.this.t0() && Intrinsics.areEqual(updateNavBarEventMsg.getType(), "3") && Intrinsics.areEqual("1", SifCommonRootContainer.this.getCurrentTitleBarType())) {
                    SifCommonRootContainer.this.A();
                }
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/sif/container/SifCommonRootContainer$ShowLoadingEventImpl;", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "Lcom/bytedance/android/ad/bridges/event/IEventMsg;", "eventMsg", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "<init>", "(Lcom/bytedance/android/sif/container/SifCommonRootContainer;)V", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
    public final class ShowLoadingEventImpl implements OnEventCallback<IEventMsg> {
        public ShowLoadingEventImpl() {
        }

        @Override // com.bytedance.android.ad.bridges.event.OnEventCallback
        public void a(@NotNull IEventMsg eventMsg) {
            IContainerBehavior containerBehavior = SifCommonRootContainer.this.getContainerBehavior();
            if (containerBehavior != null) {
                containerBehavior.showLoading();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/sif/container/SifCommonRootContainer$HideLoadingEventImpl;", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "Lcom/bytedance/android/ad/bridges/event/IEventMsg;", "eventMsg", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "<init>", "(Lcom/bytedance/android/sif/container/SifCommonRootContainer;)V", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
    public final class HideLoadingEventImpl implements OnEventCallback<IEventMsg> {
        public HideLoadingEventImpl() {
        }

        @Override // com.bytedance.android.ad.bridges.event.OnEventCallback
        public void a(@NotNull IEventMsg eventMsg) {
            IContainerBehavior containerBehavior = SifCommonRootContainer.this.getContainerBehavior();
            if (containerBehavior != null) {
                containerBehavior.hideLoading();
            }
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\b"}, d2 = {"Lcom/bytedance/android/sif/container/SifCommonRootContainer$OpenEventImpl;", "Lcom/bytedance/android/ad/bridges/event/OnEventCallback;", "Lcom/bytedance/android/ad/bridges/event/IEventMsg;", "eventMsg", "", BytedCertConstant.ReflectionConfigKey.COLOR_ARRAY, "<init>", "(Lcom/bytedance/android/sif/container/SifCommonRootContainer;)V", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
    public final class OpenEventImpl implements OnEventCallback<IEventMsg> {
        public OpenEventImpl() {
        }

        @Override // com.bytedance.android.ad.bridges.event.OnEventCallback
        public void a(@NotNull IEventMsg eventMsg) {
            SifSettingsModel sifSettingsModel;
            List<String> listI;
            if ((eventMsg instanceof OpenEventMsg) && SifCommonRootContainer.this.getIsActivityVisible()) {
                OpenEventMsg openEventMsg = (OpenEventMsg) eventMsg;
                if (Intrinsics.areEqual(openEventMsg.getJsbName(), "openBrowser") && (sifSettingsModel = SifSdkSettingsManager.f15944a.get()) != null && (listI = sifSettingsModel.I()) != null) {
                    Iterator<String> it = listI.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith$default(openEventMsg.getSchema(), it.next(), false, 2, null)) {
                            SifOpenUtils.f33600a.a(openEventMsg.getSchema(), "from_open_browser_jsb", "1");
                            break;
                        }
                    }
                }
                SifOpenUtils sifOpenUtils = SifOpenUtils.f33600a;
                Activity mActivity = SifCommonRootContainer.this.getMActivity();
                String schema = openEventMsg.getSchema();
                AdExtraParamsBundle adExtraParamsBundle = openEventMsg.getAdExtraParamsBundle();
                if (adExtraParamsBundle == null) {
                    adExtraParamsBundle = SifCommonRootContainer.this.getAdExtraParams();
                }
                sifOpenUtils.k(mActivity, schema, adExtraParamsBundle);
            }
        }
    }

    @Nullable
    public final ViewGroup L0() {
        View view = this.rootView;
        if (view != null) {
            return (ViewGroup) view.findViewById(R.id.do7);
        }
        return null;
    }

    @Nullable
    public final ViewGroup N0() {
        View view = this.rootView;
        if (view != null) {
            return (ViewGroup) view.findViewById(R.id.dpa);
        }
        return null;
    }

    @Nullable
    public final View M0() {
        View view = this.rootView;
        if (view != null) {
            return view.findViewById(R.id.do8);
        }
        return null;
    }
}
