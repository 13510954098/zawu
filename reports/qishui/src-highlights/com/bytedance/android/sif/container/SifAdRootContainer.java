package com.bytedance.android.sif.container;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.exifinterface.media.ExifInterface;
import com.bytedance.android.ad.data.base.SifLogger;
import com.bytedance.android.ad.data.base.model.extra.AdExtraParamsBundle;
import com.bytedance.android.ad.data.base.model.lynx.AdLynxParamsBundle;
import com.bytedance.android.ad.data.base.model.web.AdWebParamsBundle;
import com.bytedance.android.ad.data.base.model.web.CommonWebParamsBundle;
import com.bytedance.android.ad.security.api.AdSecManager;
import com.bytedance.android.ad.security.api.adlp.AdLpSecService;
import com.bytedance.android.sif.initializer.depend.business.AbsBottomBarContentProvider;
import com.bytedance.android.sif.initializer.depend.business.AbsTitleBarIconResIdProvider;
import com.bytedance.android.sif.initializer.depend.business.BaseDownloadPresenter;
import com.bytedance.android.sif.initializer.depend.business.IDownloadPresenterProvider;
import com.bytedance.android.sif.initializer.depend.business.IWebScrollListener;
import com.bytedance.android.sif.initializer.depend.business.TitleBarIconRes;
import com.bytedance.android.sif.initializer.depend.web.IWebDownloadPresenter;
import com.bytedance.android.sif.sec.AdSecSceneProvider;
import com.bytedance.android.sif.utils.StatusBarUtil;
import com.bytedance.android.sif.views.SifGradualChangeLinearLayout;
import com.bytedance.android.sif.views.SifOpenURLHintLayout;
import com.bytedance.android.sif.views.SifTitleBar;
import com.bytedance.android.sif.web.SifAdDownloadPresenter;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiErrorType;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.base.runtime.BaseRuntime;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.context.IContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.schema.model.BDXPageModel;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.NavBtnParam;
import com.bytedance.ies.bullet.service.sdk.param.NavBtnType;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.luna.music.R;
import com.ss.android.socialbase.appdownloader.ah.DevicePlans;
import com.ss.texturerender.TextureRenderKeys;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;

/* JADX INFO: loaded from: classes18.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 M2\u00020\u0001:\u0001NB\u000f\u0012\u0006\u0010J\u001a\u00020I¢\u0006\u0004\bK\u0010LJ\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0002H\u0002J\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0014\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002J\u0016\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00140\u0013H\u0016J\u0010\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u0016H\u0016J\u0010\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010\u001b\u001a\u00020\rH\u0016J\u001a\u0010 \u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016J\u001a\u0010#\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\u001a\u0010$\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016J\"\u0010%\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016J\b\u0010&\u001a\u00020\u0002H\u0014J\b\u0010'\u001a\u00020\u0002H\u0014J\b\u0010(\u001a\u00020\u0002H\u0014J\b\u0010)\u001a\u00020\u0002H\u0016R\u0018\u0010-\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0018\u0010<\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010?\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010A\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010>R\u0016\u0010D\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010G¨\u0006O"}, d2 = {"Lcom/bytedance/android/sif/container/SifAdRootContainer;", "Lcom/bytedance/android/sif/container/SifCommonRootContainer;", "", "r1", "", "m1", "Lcom/bytedance/ies/bullet/service/schema/SchemaModelUnion;", "schemaModelUnion", "q1", DevicePlans.DEVICE_PLAN_OPPO1, "Lcom/bytedance/android/ad/data/base/model/web/CommonWebParamsBundle;", "webParams", "isEnableDynamicTitleBar", "", "p1", "Lcom/bytedance/android/ad/data/base/model/extra/AdExtraParamsBundle;", "extraParams", "Lcom/bytedance/android/ad/security/api/adlp/AdLpSecService;", "n1", "Lkotlin/Pair;", "Lcom/bytedance/android/sif/initializer/depend/web/IWebDownloadPresenter;", "J", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "j1", "c1", "X", "Landroid/net/Uri;", "uri", "Lcom/bytedance/ies/bullet/core/container/IBulletContainer;", "container", "onLoadStart", "Lcom/bytedance/ies/bullet/service/base/IKitViewService;", "kitView", "onKitViewCreate", "onLoadUriSuccess", "onLoadModelSuccess", TextureRenderKeys.KEY_IS_Y, "z", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "G0", "Lcom/bytedance/android/sif/views/SifOpenURLHintLayout;", "q0", "Lcom/bytedance/android/sif/views/SifOpenURLHintLayout;", "urlHintLayout", "Landroid/widget/FrameLayout;", "r0", "Landroid/widget/FrameLayout;", "bottomBarContainer", "Lcom/bytedance/android/ad/data/base/model/lynx/AdLynxParamsBundle;", "s0", "Lcom/bytedance/android/ad/data/base/model/lynx/AdLynxParamsBundle;", "adLynxParams", "Lcom/bytedance/android/ad/data/base/model/web/AdWebParamsBundle;", "t0", "Lcom/bytedance/android/ad/data/base/model/web/AdWebParamsBundle;", "adWebParams", "u0", "Lcom/bytedance/android/ad/security/api/adlp/AdLpSecService;", "mAdLpSecService", "v0", "Z", "hasShowLynx", "w0", "reloadNewUrl", "x0", ApiErrorType.INFO, "loadStartedTimes", "Lcom/bytedance/android/sif/views/SifGradualChangeLinearLayout;", "y0", "Lcom/bytedance/android/sif/views/SifGradualChangeLinearLayout;", "gradualChangeLinearLayout", "Lcom/bytedance/ies/bullet/service/context/IContextProviderFactory;", "bulletCoreContextProviderFactory", "<init>", "(Lcom/bytedance/ies/bullet/service/context/IContextProviderFactory;)V", "z0", "Companion", "sif_impl_core_release"}, k = 1, mv = {1, 7, 1})
public final class SifAdRootContainer extends SifCommonRootContainer {

    /* JADX INFO: renamed from: q0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private SifOpenURLHintLayout urlHintLayout;

    /* JADX INFO: renamed from: r0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private FrameLayout bottomBarContainer;

    /* JADX INFO: renamed from: s0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private AdLynxParamsBundle adLynxParams;

    /* JADX INFO: renamed from: t0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private AdWebParamsBundle adWebParams;

    /* JADX INFO: renamed from: u0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private AdLpSecService mAdLpSecService;

    /* JADX INFO: renamed from: v0, reason: collision with root package name and from kotlin metadata */
    private boolean hasShowLynx;

    /* JADX INFO: renamed from: w0, reason: collision with root package name and from kotlin metadata */
    private boolean reloadNewUrl;

    /* JADX INFO: renamed from: x0, reason: collision with root package name and from kotlin metadata */
    private int loadStartedTimes;

    /* JADX INFO: renamed from: y0, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private SifGradualChangeLinearLayout gradualChangeLinearLayout;
    private static final String A0 = SifAdRootContainer.class.getSimpleName();

    @NotNull
    private static final ConcurrentHashMap<String, SifAdRootContainer> B0 = new ConcurrentHashMap<>();

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer
    public int X() {
        return R.layout.__res_0x7f0d0763;
    }

    public SifAdRootContainer(@NotNull IContextProviderFactory iContextProviderFactory) {
        super(iContextProviderFactory);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x006e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0077  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    @Override // com.bytedance.android.sif.container.SifCommonRootContainer
    @NotNull
    public Pair<Boolean, IWebDownloadPresenter> J() {
        AdExtraParamsBundle adExtraParamsBundle;
        Context mActivity;
        BaseDownloadPresenter sifAdDownloadPresenter;
        BulletContainerView mBulletContainerView = getMBulletContainerView();
        if (mBulletContainerView == null || (adExtraParamsBundle = (AdExtraParamsBundle) mBulletContainerView.extraSchemaModelOfType(AdExtraParamsBundle.class)) == null) {
            return TuplesKt.to(Boolean.FALSE, null);
        }
        if (getWebViewDownloadPresenter() == null) {
            BulletContainerView mBulletContainerView2 = getMBulletContainerView();
            SchemaModelUnion schemaModelUnion = mBulletContainerView2 != null ? mBulletContainerView2.getSchemaModelUnion() : null;
            ISchemaModel kitModel = schemaModelUnion != null ? schemaModelUnion.getKitModel() : null;
            AdWebParamsBundle adWebParamsBundle = kitModel instanceof AdWebParamsBundle ? (AdWebParamsBundle) kitModel : null;
            ISchemaModel kitModel2 = schemaModelUnion != null ? schemaModelUnion.getKitModel() : null;
            AdLynxParamsBundle adLynxParamsBundle = kitModel2 instanceof AdLynxParamsBundle ? (AdLynxParamsBundle) kitModel2 : null;
            IDownloadPresenterProvider downloadPresenterProvider = getDownloadPresenterProvider();
            if (downloadPresenterProvider != null) {
                Context mActivity2 = getMActivity();
                if (mActivity2 == null) {
                    mActivity2 = getContext();
                }
                ISifBusinessHolder customBusinessHolder = getCustomBusinessHolder();
                sifAdDownloadPresenter = downloadPresenterProvider.a(mActivity2, adExtraParamsBundle, adWebParamsBundle, adLynxParamsBundle, customBusinessHolder != null ? customBusinessHolder.getDownloadStatusBaseProvider() : null);
                if (sifAdDownloadPresenter == null) {
                    mActivity = getMActivity();
                    if (mActivity == null) {
                        mActivity = getContext();
                    }
                    Context context = mActivity;
                    ISifBusinessHolder customBusinessHolder2 = getCustomBusinessHolder();
                    sifAdDownloadPresenter = new SifAdDownloadPresenter(context, adWebParamsBundle, adLynxParamsBundle, adExtraParamsBundle, customBusinessHolder2 != null ? customBusinessHolder2.getDownloadStatusBaseProvider() : null);
                }
            } else {
                mActivity = getMActivity();
                if (mActivity == null) {
                    mActivity = getContext();
                }
                Context context2 = mActivity;
                ISifBusinessHolder customBusinessHolder3 = getCustomBusinessHolder();
                sifAdDownloadPresenter = new SifAdDownloadPresenter(context2, adWebParamsBundle, adLynxParamsBundle, adExtraParamsBundle, customBusinessHolder3 != null ? customBusinessHolder3.getDownloadStatusBaseProvider() : null);
            }
            sifAdDownloadPresenter.h(getContextProviderFactory());
            f1(sifAdDownloadPresenter);
        }
        return TuplesKt.to(Boolean.TRUE, getWebViewDownloadPresenter());
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer, com.bytedance.android.sif.container.IBulletRootContainer
    @NotNull
    public ViewGroup j1(@NotNull Context context) {
        ViewGroup viewGroupJ1 = super.j1(context);
        View rootView = getRootView();
        e1(rootView != null ? rootView.findViewById(R.id.dpb) : null);
        b1(true);
        View rootView2 = getRootView();
        this.gradualChangeLinearLayout = rootView2 != null ? (SifGradualChangeLinearLayout) rootView2.findViewById(R.id.do7) : null;
        View rootView3 = getRootView();
        this.urlHintLayout = rootView3 != null ? (SifOpenURLHintLayout) rootView3.findViewById(R.id.do__res_0x7f0a1e94) : null;
        View rootView4 = getRootView();
        FrameLayout frameLayout = rootView4 != null ? (FrameLayout) rootView4.findViewById(R.id.doz) : null;
        this.bottomBarContainer = frameLayout;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        r1();
        return viewGroupJ1;
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer
    public void c1(@NotNull SchemaModelUnion schemaModelUnion) {
        super.c1(schemaModelUnion);
        r1();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    private final void r1() {
        boolean z11;
        Application application;
        Context applicationContext;
        BooleanParam shouldFullScreen;
        BooleanParam transStatusBar;
        SifOpenURLHintLayout sifOpenURLHintLayout = this.urlHintLayout;
        if (sifOpenURLHintLayout == null || getOriginUrl() == null) {
            return;
        }
        BDXPageModel mUiModel = getMUiModel();
        int iA = 0;
        if ((mUiModel == null || (transStatusBar = mUiModel.getTransStatusBar()) == null) ? false : Intrinsics.areEqual(transStatusBar.getValue(), Boolean.TRUE)) {
            z11 = true;
        } else {
            BDXPageModel mUiModel2 = getMUiModel();
            if ((mUiModel2 == null || (shouldFullScreen = mUiModel2.getShouldFullScreen()) == null) ? false : Intrinsics.areEqual(shouldFullScreen.getValue(), Boolean.TRUE)) {
                z11 = true;
            } else {
                z11 = false;
            }
        }
        if (!z11 && m1()) {
            IHostContextDepend hostContextDepend = BaseRuntime.INSTANCE.getHostContextDepend();
            if (hostContextDepend == null || (application = hostContextDepend.getApplication()) == null || (applicationContext = application.getApplicationContext()) == null) {
                return;
            } else {
                iA = StatusBarUtil.f33616a.a(applicationContext);
            }
        }
        if (sifOpenURLHintLayout.getPaddingTop() != iA) {
            sifOpenURLHintLayout.setPadding(sifOpenURLHintLayout.getPaddingLeft(), iA, sifOpenURLHintLayout.getPaddingRight(), sifOpenURLHintLayout.getPaddingBottom());
        }
    }

    private final boolean m1() {
        boolean z11 = true;
        try {
            Bundle originParams = getOriginParams();
            if (originParams != null) {
                z11 = originParams.getBoolean("bundle_nav_bar_status_padding", true);
            }
        } catch (Throwable th2) {
            SifLogger.e(A0, "origin bundle parse failed", th2);
        }
        try {
            return Uri.parse(getOriginUrl()).getBooleanQueryParameter("bundle_nav_bar_status_padding", z11);
        } catch (Throwable th3) {
            SifLogger.e(A0, "origin url parse failed", th3);
            return z11;
        }
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer, com.bytedance.android.sif.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadStart(@NotNull Uri uri, @Nullable IBulletContainer container) {
        super.onLoadStart(uri, container);
        int i11 = this.loadStartedTimes + 1;
        this.loadStartedTimes = i11;
        if (i11 > 1) {
            this.reloadNewUrl = true;
        }
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer, com.bytedance.android.sif.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onKitViewCreate(@NotNull Uri uri, @Nullable IKitViewService kitView) {
        Resources resources;
        Resources resources2;
        super.onKitViewCreate(uri, kitView);
        try {
            View rootView = getRootView();
            TextView textView = rootView != null ? (TextView) rootView.findViewById(R.id.do1) : null;
            if ((kitView != null ? kitView.getKitType() : null) != KitType.LYNX) {
                if ((kitView != null ? kitView.getKitType() : null) == KitType.WEB && textView != null) {
                    Context context = getContext();
                    textView.setText((context == null || (resources = context.getResources()) == null) ? null : resources.getText(R.string.__res_0x7f130871));
                }
            } else if (textView != null) {
                Context context2 = getContext();
                textView.setText((context2 == null || (resources2 = context2.getResources()) == null) ? null : resources2.getText(R.string.__res_0x7f130870));
            }
        } catch (Throwable unused) {
        }
        if ((kitView != null ? kitView.getKitType() : null) != KitType.WEB || getAdExtraParams() == null) {
            return;
        }
        this.mAdLpSecService = n1(getAdExtraParams());
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer, com.bytedance.android.sif.container.IBulletRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadUriSuccess(@NotNull Uri uri, @Nullable IKitViewService kitView) {
        UIColorParam bgColor;
        Integer value;
        super.onLoadUriSuccess(uri, kitView);
        final SSWebView mWebView = getMWebView();
        if (mWebView != null) {
            mWebView.setWebScrollListener(new SSWebView.WebScrollListener() { // from class: com.bytedance.android.sif.container.SifAdRootContainer$onLoadUriSuccess$1$1
                @Override // com.bytedance.ies.bullet.kit.web.SSWebView.WebScrollListener
                public void onScrollChanged(int l11, int t11, int oldl, int oldt) {
                    IWebScrollListener scrollListener;
                    SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.f32900a.gradualChangeLinearLayout;
                    if (sifGradualChangeLinearLayout != null) {
                        sifGradualChangeLinearLayout.onScrollChanged(l11, t11, oldl, oldt);
                    }
                    SifLogger.c(SifAdRootContainer.A0, "onScrollChanged l:" + l11 + ", t:" + t11 + ", oldl:" + oldl + ", oldt:" + oldt + ", scrollX:" + mWebView.getScrollX() + ", scrollY:" + mWebView.getScrollY());
                    ISifBusinessHolder customBusinessHolder = this.f32900a.getCustomBusinessHolder();
                    if (customBusinessHolder == null || (scrollListener = customBusinessHolder.getScrollListener()) == null) {
                        return;
                    }
                    scrollListener.a(l11, t11, oldl, oldt, mWebView.getScrollX(), mWebView.getScrollY());
                }
            });
        }
        BDXContainerModel mContainerModel = getMContainerModel();
        if (mContainerModel == null || (bgColor = mContainerModel.getBgColor()) == null || (value = bgColor.getValue()) == null) {
            return;
        }
        int iIntValue = value.intValue();
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.gradualChangeLinearLayout;
        if (sifGradualChangeLinearLayout != null) {
            sifGradualChangeLinearLayout.setBackgroundColor(iIntValue);
        }
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
    public void onLoadModelSuccess(@NotNull Uri uri, @Nullable IKitViewService kitView, @NotNull SchemaModelUnion schemaModelUnion) {
        NavBtnParam navBtnType;
        ISchemaModel kitModel = schemaModelUnion.getKitModel();
        if (kitModel instanceof BDXLynxKitModel) {
            this.hasShowLynx = true;
        }
        if (this.hasShowLynx && (kitModel instanceof BDXWebKitModel)) {
            getTitleBarProvider().setInitiated(false);
            this.hasShowLynx = false;
        }
        if (this.reloadNewUrl) {
            getTitleBarProvider().setInitiated(false);
            this.reloadNewUrl = false;
        }
        this.adLynxParams = kitModel instanceof AdLynxParamsBundle ? (AdLynxParamsBundle) kitModel : null;
        this.adWebParams = kitModel instanceof AdWebParamsBundle ? (AdWebParamsBundle) kitModel : null;
        BulletContainerView mBulletContainerView = getMBulletContainerView();
        X0(mBulletContainerView != null ? (AdExtraParamsBundle) mBulletContainerView.extraSchemaModelOfType(AdExtraParamsBundle.class) : null);
        super.onLoadModelSuccess(uri, kitView, schemaModelUnion);
        r1();
        AdExtraParamsBundle adExtraParams = getAdExtraParams();
        if (adExtraParams != null) {
            q1(schemaModelUnion);
            String queryParameter = uri.getQueryParameter("log_extra");
            if (!TextUtils.isEmpty(queryParameter)) {
                adExtraParams.p0(new StringParam(queryParameter));
            }
            Boolean value = adExtraParams.R().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                BDXPageModel mUiModel = getMUiModel();
                if (((mUiModel == null || (navBtnType = mUiModel.getNavBtnType()) == null) ? null : navBtnType.getValue()) != NavBtnType.SHARE || Intrinsics.areEqual(adExtraParams.H().getValue(), bool)) {
                    UIUtils.setViewVisibility(getTitleBarProvider().getBulletTitleBar().getReportView(), getRightTitleBarLayoutCustom() ? 8 : 0);
                    UIUtils.setViewVisibility(getTitleBarProvider().getBulletTitleBar().getShareView(), 8);
                }
            }
            B0.put(adExtraParams.n(), this);
        }
        int iP1 = p1(getWebParams(), t0());
        if (iP1 == 1) {
            y();
        } else if (iP1 == 2) {
            o1();
        } else if (iP1 == 3) {
            z();
        }
        SifOpenURLHintLayout sifOpenURLHintLayout = this.urlHintLayout;
        if (sifOpenURLHintLayout != null) {
            ISifBusinessHolder customBusinessHolder = getCustomBusinessHolder();
            sifOpenURLHintLayout.j(customBusinessHolder != null ? customBusinessHolder.getOpenUrlHintConfig() : null);
        }
        CommonWebParamsBundle webParams = getWebParams();
        AdWebParamsBundle adWebParamsBundle = webParams instanceof AdWebParamsBundle ? (AdWebParamsBundle) webParams : null;
        if (adWebParamsBundle != null) {
            adWebParamsBundle.F0();
            Unit unit = Unit.INSTANCE;
        }
        IHostContextDepend hostContextDepend = BaseRuntime.INSTANCE.getHostContextDepend();
        if (hostContextDepend != null) {
            hostContextDepend.isDebuggable();
        }
    }

    private final void q1(SchemaModelUnion schemaModelUnion) {
        AbsBottomBarContentProvider bottomBarContentProvider;
        FrameLayout frameLayout = this.bottomBarContainer;
        if (frameLayout == null || !getIsRootViewInitialized()) {
            return;
        }
        try {
            ISifBusinessHolder customBusinessHolder = getCustomBusinessHolder();
            if (customBusinessHolder == null || (bottomBarContentProvider = customBusinessHolder.getBottomBarContentProvider()) == null) {
                return;
            }
            Context mActivity = getMActivity();
            if (mActivity == null && (mActivity = getContext()) == null) {
                mActivity = frameLayout.getContext();
            }
            bottomBarContentProvider.a(mActivity, frameLayout, getAdExtraParams(), schemaModelUnion);
        } catch (Throwable unused) {
            SifLogger.f(A0, "load bottom bar failed", null, 4, null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:55:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x0112  */
    /* JADX WARN: Code duplicated, block: B:68:0x011c  */
    /* JADX WARN: Code duplicated, block: B:77:0x0143  */
    /* JADX WARN: Code duplicated, block: B:79:0x014d  */
    private final void o1() {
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
        AbsTitleBarIconResIdProvider titleBarIconResIdProvider;
        Z0("2");
        UIUtils.setViewVisibility(getTitleBarDivide(), 0);
        UIUtils.setViewVisibility(getTitleShadow(), 8);
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.gradualChangeLinearLayout;
        if (sifGradualChangeLinearLayout != null) {
            sifGradualChangeLinearLayout.setGradualChangeMode(true);
        }
        AppCompatTextView sifBgBrowserTitle = getSifBgBrowserTitle();
        if (sifBgBrowserTitle != null) {
            sifBgBrowserTitle.setVisibility(0);
        }
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout2 = this.gradualChangeLinearLayout;
        if (sifGradualChangeLinearLayout2 != null) {
            sifGradualChangeLinearLayout2.setTitleBarGradualLayout(getSifBgBrowserTitle());
        }
        Context context = getContext();
        if (context != null) {
            AppCompatTextView sifBgBrowserTitle2 = getSifBgBrowserTitle();
            if (sifBgBrowserTitle2 != null) {
                sifBgBrowserTitle2.setBackground(ContextCompat.getDrawable(context, R.drawable.__res_0x7f0809e3));
            }
            AppCompatTextView sifBgBrowserTitle3 = getSifBgBrowserTitle();
            if (sifBgBrowserTitle3 != null) {
                sifBgBrowserTitle3.setTextColor(ContextCompat.getColor(context, R.color.__res_0x7f0606d1));
            }
        }
        SifTitleBarProvider titleBarProvider = getTitleBarProvider();
        SifTitleBar sifTitleBar = titleBarProvider.getSifTitleBar();
        if (sifTitleBar != null) {
            sifTitleBar.setBackgroundColor(0);
        }
        titleBarProvider.getBulletTitleBar().setTitleBarBackgroundColor(0);
        TextView titleView = titleBarProvider.getBulletTitleBar().getTitleView();
        if (titleView != null) {
            titleView.setVisibility(8);
        }
        ISifBusinessHolder customBusinessHolder = getCustomBusinessHolder();
        Unit unit5 = null;
        TitleBarIconRes titleBarIconResA = (customBusinessHolder == null || (titleBarIconResIdProvider = customBusinessHolder.getTitleBarIconResIdProvider()) == null) ? null : titleBarIconResIdProvider.a();
        if (titleBarIconResA != null && (backIcon = titleBarIconResA.getBackIcon()) != null) {
            int iIntValue = backIcon.intValue();
            ImageView backView2 = titleBarProvider.getBulletTitleBar().getBackView();
            if (backView2 != null) {
                backView2.setImageResource(iIntValue);
                unit4 = Unit.INSTANCE;
            } else {
                unit4 = null;
            }
            if (unit4 == null) {
                backView = titleBarProvider.getBulletTitleBar().getBackView();
                if (backView != null) {
                    backView.setImageResource(R.drawable.__res_0x7f0809f6);
                    Unit unit6 = Unit.INSTANCE;
                }
            }
        } else {
            backView = titleBarProvider.getBulletTitleBar().getBackView();
            if (backView != null) {
                backView.setImageResource(R.drawable.__res_0x7f0809f6);
                Unit unit7 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (closeAllIcon = titleBarIconResA.getCloseAllIcon()) != null) {
            int iIntValue2 = closeAllIcon.intValue();
            ImageView closeAllView2 = titleBarProvider.getBulletTitleBar().getCloseAllView();
            if (closeAllView2 != null) {
                closeAllView2.setImageResource(iIntValue2);
                unit3 = Unit.INSTANCE;
            } else {
                unit3 = null;
            }
            if (unit3 == null) {
                closeAllView = titleBarProvider.getBulletTitleBar().getCloseAllView();
                if (closeAllView != null) {
                    closeAllView.setImageResource(R.drawable.__res_0x7f0809fa);
                    Unit unit8 = Unit.INSTANCE;
                }
            }
        } else {
            closeAllView = titleBarProvider.getBulletTitleBar().getCloseAllView();
            if (closeAllView != null) {
                closeAllView.setImageResource(R.drawable.__res_0x7f0809fa);
                Unit unit9 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (shareIcon = titleBarIconResA.getShareIcon()) != null) {
            int iIntValue3 = shareIcon.intValue();
            ImageView shareView2 = titleBarProvider.getBulletTitleBar().getShareView();
            if (shareView2 != null) {
                shareView2.setImageResource(iIntValue3);
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                shareView = titleBarProvider.getBulletTitleBar().getShareView();
                if (shareView != null) {
                    shareView.setImageResource(R.drawable.__res_0x7f080a01);
                    Unit unit10 = Unit.INSTANCE;
                }
            }
        } else {
            shareView = titleBarProvider.getBulletTitleBar().getShareView();
            if (shareView != null) {
                shareView.setImageResource(R.drawable.__res_0x7f080a01);
                Unit unit11 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (reportIcon = titleBarIconResA.getReportIcon()) != null) {
            int iIntValue4 = reportIcon.intValue();
            ImageView reportView2 = titleBarProvider.getBulletTitleBar().getReportView();
            if (reportView2 != null) {
                reportView2.setImageResource(iIntValue4);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                reportView = titleBarProvider.getBulletTitleBar().getReportView();
                if (reportView != null) {
                    reportView.setImageResource(R.drawable.__res_0x7f0809fe);
                    Unit unit12 = Unit.INSTANCE;
                }
            }
        } else {
            reportView = titleBarProvider.getBulletTitleBar().getReportView();
            if (reportView != null) {
                reportView.setImageResource(R.drawable.__res_0x7f0809fe);
                Unit unit13 = Unit.INSTANCE;
            }
        }
        if (titleBarIconResA != null && (moreIcon = titleBarIconResA.getMoreIcon()) != null) {
            int iIntValue5 = moreIcon.intValue();
            ImageView moreButtonView = titleBarProvider.getBulletTitleBar().getMoreButtonView();
            if (moreButtonView != null) {
                moreButtonView.setImageResource(iIntValue5);
                unit5 = Unit.INSTANCE;
            }
            if (unit5 != null) {
                return;
            }
        }
        ImageView moreButtonView2 = titleBarProvider.getBulletTitleBar().getMoreButtonView();
        if (moreButtonView2 != null) {
            moreButtonView2.setImageResource(R.drawable.__res_0x7f0809fc);
            Unit unit14 = Unit.INSTANCE;
        }
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer
    protected void y() {
        super.y();
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.gradualChangeLinearLayout;
        if (sifGradualChangeLinearLayout == null) {
            return;
        }
        sifGradualChangeLinearLayout.setGradualChangeMode(false);
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer
    protected void z() {
        super.z();
        AppCompatTextView sifBgBrowserTitle = getSifBgBrowserTitle();
        if (sifBgBrowserTitle != null) {
            sifBgBrowserTitle.setVisibility(0);
        }
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.gradualChangeLinearLayout;
        if (sifGradualChangeLinearLayout == null) {
            return;
        }
        sifGradualChangeLinearLayout.setGradualChangeMode(false);
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer
    protected void A() {
        SifGradualChangeLinearLayout sifGradualChangeLinearLayout = this.gradualChangeLinearLayout;
        if (sifGradualChangeLinearLayout != null) {
            sifGradualChangeLinearLayout.setGradualChangeMode(false);
        }
        super.A();
    }

    private final int p1(CommonWebParamsBundle webParams, boolean isEnableDynamicTitleBar) {
        IntegerParam titleBarStyle;
        Integer value;
        if (webParams == null) {
            return 0;
        }
        if (webParams.h0().getValue() != null && isEnableDynamicTitleBar) {
            String value2 = webParams.h0().getValue();
            if (!Intrinsics.areEqual(value2, "1")) {
                return Intrinsics.areEqual(value2, "2") ? 2 : 0;
            }
        } else {
            BDXPageModel mUiModel = getMUiModel();
            if ((mUiModel == null || (titleBarStyle = mUiModel.getTitleBarStyle()) == null || (value = titleBarStyle.getValue()) == null || value.intValue() != 1) ? false : true) {
                return 3;
            }
            if (Intrinsics.areEqual(webParams.i0().getValue(), Boolean.TRUE)) {
                return 0;
            }
        }
        return 1;
    }

    @Override // com.bytedance.android.sif.container.SifCommonRootContainer
    public void G0() {
        super.G0();
        AdLpSecService adLpSecService = this.mAdLpSecService;
        if (adLpSecService != null) {
            adLpSecService.b();
        }
        Iterator<T> it = B0.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (Intrinsics.areEqual(entry.getValue(), this)) {
                B0.remove(entry.getKey());
            }
        }
    }

    private final AdLpSecService n1(AdExtraParamsBundle extraParams) throws JSONException {
        if (extraParams == null) {
            return null;
        }
        Activity mActivity = getMActivity();
        if (mActivity != null) {
            AdSecManager.INSTANCE.b(mActivity);
        }
        SSWebView mWebView = getMWebView();
        if (mWebView != null) {
            return AdSecManager.INSTANCE.a(new AdLpSecService.Config().j(extraParams.e()).g(extraParams.n()).h(extraParams.K()).i(AdSecSceneProvider.f33512a.a(extraParams)).k(mWebView));
        }
        return null;
    }
}
