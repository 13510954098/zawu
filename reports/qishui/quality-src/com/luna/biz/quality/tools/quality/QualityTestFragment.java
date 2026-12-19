package com.luna.biz.quality.tools.quality;

import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.android.livesdkapi.LiveCommonConstants;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.bytedance.ies.sdk.widgets.perf.WidgetCostModule;
import com.luna.common.arch.page.fragment.BaseFragment;
import com.luna.common.arch.toast.ToastUtil;
import com.luna.common.arch.util.ApkChannel;
import com.luna.common.arch.util.AppUtil;
import com.luna.common.arch.widget.track.TrackExtKt;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.ErrorLogCommand;
import com.luna.common.tea.Page;
import com.luna.common.ui.bar.NavigationBar;
import com.luna.common.ui.iconfont.IconFontView;
import com.luna.common.util.ext.ResourceExtKt;
import com.luna.common.util.ext.view.ProgressBarExtKt;
import com.luna.music.R;
import com.ss.android.agilelogger.ALog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000*\u0001$\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020'H\u0016J\u001a\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u00172\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010.\u001a\u00020*H\u0002J\f\u0010/\u001a\u00020\u001c*\u00020\u0015H\u0002J\b\u00100\u001a\u00020*H\u0002J\u0010\u00101\u001a\u00020*2\u0006\u00102\u001a\u00020\u0017H\u0002J\u0010\u00103\u001a\u00020*2\u0006\u00102\u001a\u00020\u0017H\u0002J\u0010\u00104\u001a\u00020*2\u0006\u00102\u001a\u00020\u0017H\u0002J\u0010\u00105\u001a\u00020*2\u0006\u00102\u001a\u00020\u0017H\u0002J\u0010\u00106\u001a\u00020*2\u0006\u0010+\u001a\u00020\u0017H\u0002J\b\u00107\u001a\u00020*H\u0002J\f\u00108\u001a\u000209*\u00020\rH\u0002J\u0012\u0010:\u001a\u00020*2\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\u0012\u0010=\u001a\u00020*2\b\u0010;\u001a\u0004\u0018\u00010<H\u0002J\b\u0010>\u001a\u00020*H\u0002J\u0010\u0010?\u001a\u00020*2\u0006\u0010@\u001a\u00020AH\u0002J\u0012\u0010C\u001a\u00020*2\b\u0010,\u001a\u0004\u0018\u00010-H\u0016J\b\u0010D\u001a\u00020*H\u0016J\u0010\u0010E\u001a\u00020\u00152\u0006\u0010F\u001a\u00020GH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u00020$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u000e\u0010B\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006H"}, d2 = {"Lcom/luna/biz/quality/tools/quality/QualityTestFragment;", "Lcom/luna/common/arch/page/fragment/BaseFragment;", "<init>", "()V", "mLogger", "Lcom/luna/common/logger/HostLogger;", "mListener", "Lcom/luna/biz/quality/tools/quality/QualityTestAdapter$Listener;", "mQualityTestAdapter", "Lcom/luna/biz/quality/tools/quality/QualityTestAdapter;", "mViewModel", "Lcom/luna/biz/quality/tools/quality/QualityTestViewModel;", "mCardContainer", "Landroidx/viewpager2/widget/ViewPager2;", "mPlayOrPauseBtn", "Lcom/luna/common/ui/iconfont/IconFontView;", "mCurrentSeekBar", "Landroidx/appcompat/widget/AppCompatSeekBar;", "mTvCurrentPosition", "Landroid/widget/TextView;", "mDuration", "", "mLoadingView", "Landroid/view/View;", "mNavigationBar", "Lcom/luna/common/ui/bar/NavigationBar;", "mTvInstruction", "mIsSeeking", "", "mTvPrevious", "mTvNext", "mLlSubmitBtn", "Landroid/widget/LinearLayout;", "mTvSubmit", "mTvFinishedSongs", "mSeekBarListener", "com/luna/biz/quality/tools/quality/QualityTestFragment$mSeekBarListener$1", "Lcom/luna/biz/quality/tools/quality/QualityTestFragment$mSeekBarListener$1;", "getContentViewLayoutId", "", "getOverlapViewLayoutId", "onViewCreated", "", "view", "savedInstanceState", "Landroid/os/Bundle;", "initViewModel", "isSafeHost", "observeLiveData", "initTopNavigation", "rootView", "initInstruction", "initCardContainer", "initSubmitButton", "initNavigationTextViews", "updateFinishedSongsText", "getRecyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "updatePlayOrPauseBtn", "viewHolder", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "updateCurrentSeekBar", "updateNavigationButtonStates", "showConfirmationDialog", "request", "Lcom/luna/biz/quality/tools/quality/QualityTestSubmitRequest;", "mOldSoftInputMode", WidgetCostModule.TYPE_ON_CREATE, LiveCommonConstants.REASON_ON_DEDTROY, "formatDuration", "ms", "", "biz-quality-tools-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualityTestFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityTestFragment.kt\ncom/luna/biz/quality/tools/quality/QualityTestFragment\n+ 2 ViewModelExt.kt\ncom/luna/common/arch/util/ViewModelExtKt\n+ 3 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 4 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 5 LiveDataExt.kt\ncom/luna/common/arch/util/LiveDataExtKt\n+ 6 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 7 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,438:1\n38#2,5:439\n49#3:444\n50#3:463\n49#3:505\n50#3:524\n49#3:525\n50#3:544\n247#4:445\n232#4,17:446\n247#4:506\n232#4,17:507\n247#4:526\n232#4,17:527\n21#5,4:464\n21#5,4:468\n21#5,4:472\n21#5,4:476\n21#5,4:480\n21#5,4:484\n21#5,4:488\n21#5,4:492\n21#5,4:496\n21#5,4:500\n477#6:504\n360#7,3:545\n1761#7,2:548\n2746#7,3:550\n1763#7:553\n363#7,4:554\n*S KotlinDebug\n*F\n+ 1 QualityTestFragment.kt\ncom/luna/biz/quality/tools/quality/QualityTestFragment\n*L\n148#1:439,5\n155#1:444\n155#1:463\n354#1:505\n354#1:524\n364#1:525\n364#1:544\n155#1:445\n155#1:446,17\n354#1:506\n354#1:507,17\n364#1:526\n364#1:527,17\n173#1:464,4\n177#1:468,4\n181#1:472,4\n185#1:476,4\n194#1:480,4\n201#1:484,4\n205#1:488,4\n209#1:492,4\n218#1:496,4\n230#1:500,4\n348#1:504\n401#1:545,3\n402#1:548,2\n402#1:550,3\n402#1:553\n401#1:554,4\n*E\n"})
public final class QualityTestFragment extends BaseFragment {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static ChangeQuickRedirect f169831u;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final HostLogger f169832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final QualityTestAdapter.Listener f169833b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private QualityTestAdapter f169834c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    private QualityTestViewModel f169835d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private ViewPager2 f169836e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @Nullable
    private IconFontView f169837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @Nullable
    private AppCompatSeekBar f169838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @Nullable
    private TextView f169839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private String f169840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private View f169841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @Nullable
    private NavigationBar f169842k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @Nullable
    private TextView f169843l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f169844m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private TextView f169845n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private TextView f169846o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private LinearLayout f169847p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private TextView f169848q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private TextView f169849r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @NotNull
    private final QualityTestFragment$mSeekBarListener$1 f169850s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f169851t;

    @Override // com.luna.common.arch.page.fragment.BaseFragment
    public int getContentViewLayoutId() {
        return R.layout.__res_0x7f0d03f2;
    }

    @Override // com.luna.common.arch.page.fragment.BaseFragment
    public int getOverlapViewLayoutId() {
        return R.layout.__res_0x7f0d03f3;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [com.luna.biz.quality.tools.quality.QualityTestFragment$mSeekBarListener$1] */
    public QualityTestFragment() {
        super(new Page("quality_test"), null, null, 6, null);
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 140235).isSupported) {
            this.f169832a = new HostLogger("quality_test", "QualityTestFragment");
            this.f169833b = new QualityTestAdapter.Listener() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$mListener$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169857b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169857b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169858a, (Object) this, changeQuickRedirect2, false, 140184).isSupported;
                    }
                }

                @Override // com.luna.biz.quality.tools.quality.QualityTestViewHolder.Listener
                public void a(QualityTestViewData qualityTestViewData, TestQuality testQuality) {
                    QualityTestViewModel qualityTestViewModel;
                    ChangeQuickRedirect changeQuickRedirect2 = f169857b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) qualityTestViewData, (Object) testQuality, (Object) this, changeQuickRedirect2, false, 140185).isSupported) && (qualityTestViewModel = this.f169858a.f169835d) != null) {
                        QualityTestViewModel.M7(qualityTestViewModel, testQuality, null, true, 2, null);
                    }
                }

                @Override // com.luna.biz.quality.tools.quality.QualityTestViewHolder.Listener
                public void c(QualityTestViewData qualityTestViewData) {
                    Object next;
                    RecyclerView recyclerViewGc;
                    MutableLiveData<Boolean> mutableLiveDataR6;
                    ChangeQuickRedirect changeQuickRedirect2 = f169857b;
                    boolean zAreEqual = false;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) qualityTestViewData, (Object) this, changeQuickRedirect2, false, 140187).isSupported) {
                        QualityTestViewModel qualityTestViewModel = this.f169858a.f169835d;
                        if (qualityTestViewModel != null && (mutableLiveDataR6 = qualityTestViewModel.r6()) != null) {
                            zAreEqual = Intrinsics.areEqual(mutableLiveDataR6.getValue(), Boolean.FALSE);
                        }
                        if (zAreEqual) {
                            Iterator<T> it = qualityTestViewData.c().iterator();
                            do {
                                if (!it.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it.next();
                            } while (!((TestQuality) next).getF169967i());
                            if (((TestQuality) next) == null) {
                                ViewPager2 viewPager2 = this.f169858a.f169836e;
                                if (viewPager2 != null) {
                                    int currentItem = viewPager2.getCurrentItem();
                                    ViewPager2 viewPager3 = this.f169858a.f169836e;
                                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = (viewPager3 == null || (recyclerViewGc = this.f169858a.gc(viewPager3)) == null) ? null : recyclerViewGc.findViewHolderForAdapterPosition(currentItem);
                                    QualityTestViewHolder qualityTestViewHolder = viewHolderFindViewHolderForAdapterPosition instanceof QualityTestViewHolder ? (QualityTestViewHolder) viewHolderFindViewHolderForAdapterPosition : null;
                                    if (qualityTestViewHolder != null) {
                                        qualityTestViewHolder.l0();
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        QualityTestViewModel qualityTestViewModel2 = this.f169858a.f169835d;
                        if (qualityTestViewModel2 != null) {
                            qualityTestViewModel2.O6();
                        }
                    }
                }

                @Override // com.luna.biz.quality.tools.quality.QualityTestViewHolder.Listener
                public void b(QualityTestViewData qualityTestViewData) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169857b;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) qualityTestViewData, (Object) this, changeQuickRedirect2, false, 140186).isSupported) {
                        this.f169858a.xc();
                    }
                }
            };
            this.f169850s = new SeekBar.OnSeekBarChangeListener() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$mSeekBarListener$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169859b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169859b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169860a, (Object) this, changeQuickRedirect2, false, 140188).isSupported;
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStartTrackingTouch(SeekBar seekBar) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169859b;
                    if (changeQuickRedirect2 == null || !PatchProxy.proxy((Object) seekBar, (Object) this, changeQuickRedirect2, false, 140191).isSupported) {
                        this.f169860a.f169844m = true;
                        ViewPager2 viewPager2 = this.f169860a.f169836e;
                        if (viewPager2 != null) {
                            int currentItem = viewPager2.getCurrentItem();
                            QualityTestViewModel qualityTestViewModel = this.f169860a.f169835d;
                            if (qualityTestViewModel != null) {
                                qualityTestViewModel.R6(currentItem);
                            }
                        }
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onStopTrackingTouch(SeekBar seekBar) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169859b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) seekBar, (Object) this, changeQuickRedirect2, false, 140189).isSupported) && seekBar != null) {
                        float fA = ProgressBarExtKt.a(seekBar);
                        QualityTestViewModel qualityTestViewModel = this.f169860a.f169835d;
                        if (qualityTestViewModel != null) {
                            qualityTestViewModel.I7(fA);
                        }
                        this.f169860a.f169844m = false;
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                    QualityTestViewModel qualityTestViewModel;
                    ChangeQuickRedirect changeQuickRedirect2 = f169859b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) seekBar, progress, fromUser, (Object) this, changeQuickRedirect2, false, 140190).isSupported) && fromUser && seekBar != null && (qualityTestViewModel = this.f169860a.f169835d) != null) {
                        qualityTestViewModel.U6(ProgressBarExtKt.a(seekBar));
                    }
                }
            };
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) savedInstanceState, (Object) this, changeQuickRedirect, false, 140229).isSupported) {
            super.onViewCreated(view, savedInstanceState);
            sc();
            qc(view);
            ic(view);
            hc(view);
            oc(view);
            jc(view);
            uc();
        }
    }

    private final void sc() {
        String string;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 140216).isSupported) {
            QualityTestViewModel qualityTestViewModel = (QualityTestViewModel) ViewModelProviders.of(this, (ViewModelProvider.Factory) null).get(QualityTestViewModel.class);
            Bundle arguments = getArguments();
            String str = "http://10.75.222.101:8080";
            if (arguments != null && (string = arguments.getString("debug_resource_host", "http://10.75.222.101:8080")) != null) {
                str = string;
            }
            if (tc(str)) {
                qualityTestViewModel.B6(str);
            } else {
                HostLogger hostLogger = this.f169832a;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag = lazyLogger.buildTag(tag);
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLogger.getHostName());
                        sb2.append("-> ");
                        sb2.append("initViewModel(), not safe host: " + str);
                        ALog.e(strBuildTag, sb2.toString());
                    } else {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(hostLogger.getHostName());
                        sb3.append("-> ");
                        sb3.append("initViewModel(), not safe host: " + str);
                        lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb3.toString()));
                    }
                }
            }
            this.f169835d = qualityTestViewModel;
        }
    }

    private final boolean tc(String str) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) str, (Object) this, changeQuickRedirect, false, 140224);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (Intrinsics.areEqual(AppUtil.INSTANCE.getApkChannel(), ApkChannel.INSTANCE.b())) {
            return true;
        }
        String host = Uri.parse(str).getHost();
        if (host == null) {
            return false;
        }
        return StringsKt__StringsJVMKt.endsWith$default(host, ".qishui.com", false, 2, null);
    }

    private final void uc() {
        QualityTestViewModel qualityTestViewModel;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if ((changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 140212).isSupported) && (qualityTestViewModel = this.f169835d) != null) {
            qualityTestViewModel.y6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$1

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169861b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169861b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169862a, (Object) this, changeQuickRedirect2, false, 140192).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169861b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140193).isSupported) && t11 != 0) {
                        String str = (String) t11;
                        NavigationBar navigationBar = this.f169862a.f169842k;
                        if (navigationBar != null) {
                            navigationBar.setTitle(str);
                        }
                    }
                }
            });
            qualityTestViewModel.x6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$2

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169865b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169865b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169866a, (Object) this, changeQuickRedirect2, false, 140196).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169865b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140197).isSupported) && t11 != 0) {
                        String str = (String) t11;
                        TextView textView = this.f169866a.f169843l;
                        if (textView != null) {
                            textView.setText(str);
                        }
                    }
                }
            });
            qualityTestViewModel.r6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$3

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169867b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169867b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169868a, (Object) this, changeQuickRedirect2, false, 140198).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169867b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140199).isSupported) && t11 != 0) {
                        Boolean bool = (Boolean) t11;
                        IconFontView iconFontView = this.f169868a.f169837f;
                        if (iconFontView != null) {
                            iconFontView.setText(bool.booleanValue() ? R.string.__res_0x7f130d56 : R.string.__res_0x7f130d57);
                        }
                    }
                }
            });
            qualityTestViewModel.q6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$4

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169869b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169869b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169870a, (Object) this, changeQuickRedirect2, false, 140200).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169869b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140201).isSupported) && t11 != 0) {
                        Boolean bool = (Boolean) t11;
                        AppCompatSeekBar appCompatSeekBar = this.f169870a.f169838g;
                        if (appCompatSeekBar != null) {
                            appCompatSeekBar.setIndeterminate(bool.booleanValue());
                        }
                        TextView textView = this.f169870a.f169839h;
                        if (textView != null) {
                            textView.setVisibility(bool.booleanValue() ? 4 : 0);
                        }
                        AppCompatSeekBar appCompatSeekBar2 = this.f169870a.f169838g;
                        Drawable indeterminateDrawable = appCompatSeekBar2 != null ? appCompatSeekBar2.getIndeterminateDrawable() : null;
                        QualityTestLoadingDrawable qualityTestLoadingDrawable = indeterminateDrawable instanceof QualityTestLoadingDrawable ? (QualityTestLoadingDrawable) indeterminateDrawable : null;
                        if (qualityTestLoadingDrawable != null) {
                            if (bool.booleanValue()) {
                                qualityTestLoadingDrawable.start();
                            } else {
                                qualityTestLoadingDrawable.stop();
                            }
                        }
                    }
                }
            });
            qualityTestViewModel.t6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$5

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169871b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169871b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169872a, (Object) this, changeQuickRedirect2, false, 140202).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    AppCompatSeekBar appCompatSeekBar;
                    ChangeQuickRedirect changeQuickRedirect2 = f169871b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140203).isSupported) && t11 != 0) {
                        Float f11 = (Float) t11;
                        if (this.f169872a.f169844m || (appCompatSeekBar = this.f169872a.f169838g) == null) {
                            return;
                        }
                        ProgressBarExtKt.b(appCompatSeekBar, f11.floatValue());
                    }
                }
            });
            qualityTestViewModel.m6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$6

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169873b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169873b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169874a, (Object) this, changeQuickRedirect2, false, 140204).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169873b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140205).isSupported) && t11 != 0) {
                        Long l11 = (Long) t11;
                        TextView textView = this.f169874a.f169839h;
                        if (textView != null) {
                            QualityTestFragment qualityTestFragment = this.f169874a;
                            Object[] objArr = new Object[2];
                            objArr[0] = qualityTestFragment.fc(l11.longValue());
                            String str = this.f169874a.f169840i;
                            if (str == null) {
                                str = "00:00";
                            }
                            objArr[1] = str;
                            textView.setText(qualityTestFragment.getString(R.string.__res_0x7f13159d, objArr));
                        }
                    }
                }
            });
            qualityTestViewModel.p6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$7

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169875b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169875b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169876a, (Object) this, changeQuickRedirect2, false, 140206).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169875b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140207).isSupported) && t11 != 0) {
                        QualityTestFragment qualityTestFragment = this.f169876a;
                        qualityTestFragment.f169840i = qualityTestFragment.fc(((Long) t11).longValue());
                    }
                }
            });
            qualityTestViewModel.l6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$8

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169877b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169877b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169878a, (Object) this, changeQuickRedirect2, false, 140208).isSupported;
                    }
                }

                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169877b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140209).isSupported) && t11 != null) {
                        List list = (List) t11;
                        View view = this.f169878a.f169841j;
                        if (view != null) {
                            view.setVisibility(list.isEmpty() ? 0 : 8);
                        }
                        QualityTestAdapter qualityTestAdapter = this.f169878a.f169834c;
                        if (qualityTestAdapter != null) {
                            qualityTestAdapter.setData(list);
                        }
                    }
                }
            });
            qualityTestViewModel.n6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$9

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public static ChangeQuickRedirect f169879a;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169879a;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy(this, changeQuickRedirect2, false, 140210).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169879a;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140211).isSupported) && t11 != 0) {
                        QualityTestViewModel.DownloadEvent downloadEvent = (QualityTestViewModel.DownloadEvent) t11;
                        if (downloadEvent instanceof QualityTestViewModel.DownloadEvent.DownloadError) {
                            ToastUtil.showToast$default(ToastUtil.INSTANCE, "下载歌曲失败，请检查网络环境: " + ((QualityTestViewModel.DownloadEvent.DownloadError) downloadEvent).getF169955b(), false, null, null, 14, null);
                            return;
                        }
                        if (downloadEvent instanceof QualityTestViewModel.DownloadEvent.LoadDataError) {
                            ToastUtil.showToast$default(ToastUtil.INSTANCE, "加载歌曲失败，请检查网络环境: " + ((QualityTestViewModel.DownloadEvent.LoadDataError) downloadEvent).getF169957b(), false, null, null, 14, null);
                        }
                    }
                }
            });
            qualityTestViewModel.u6().observe(this, new Observer() { // from class: com.luna.biz.quality.tools.quality.QualityTestFragment$observeLiveData$$inlined$observeNotNul$10

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public static ChangeQuickRedirect f169863b;

                {
                    ChangeQuickRedirect changeQuickRedirect2 = f169863b;
                    if (changeQuickRedirect2 != null) {
                        boolean z11 = PatchProxy.proxy((Object) this.f169864a, (Object) this, changeQuickRedirect2, false, 140194).isSupported;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.Observer
                public final void onChanged(T t11) {
                    ChangeQuickRedirect changeQuickRedirect2 = f169863b;
                    if ((changeQuickRedirect2 == null || !PatchProxy.proxy((Object) t11, (Object) this, changeQuickRedirect2, false, 140195).isSupported) && t11 != 0) {
                        this.f169864a.vc((QualityTestSubmitRequest) t11);
                    }
                }
            });
        }
    }

    private final void qc(View view) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 140219).isSupported) {
            NavigationBar navigationBar = (NavigationBar) view.findViewById(R.id.cp__res_0x7f0a1872);
            this.f169842k = navigationBar;
            if (navigationBar != null) {
                navigationBar.setTitle("音质评测");
                navigationBar.setTitleColor(R.color.__res_0x7f060679);
                navigationBar.setNavigationIcon(R.string.__res_0x7f130128);
                navigationBar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.quality.tools.quality.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        QualityTestFragment.rc(this.f169973a, view2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rc(QualityTestFragment qualityTestFragment, View view) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityTestFragment, (Object) view, (Object) null, changeQuickRedirect, true, 140232).isSupported) {
            qualityTestFragment.exit();
        }
    }

    private final void ic(View view) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 140214).isSupported) {
            this.f169843l = (TextView) view.findViewById(R.id.f190695ox);
        }
    }

    private final void hc(View view) {
        View view2;
        MutableLiveData<List<QualityTestViewData>> mutableLiveDataL6;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 140228).isSupported) {
            this.f169836e = (ViewPager2) view.findViewById(R.id.ebw);
            QualityTestAdapter qualityTestAdapter = new QualityTestAdapter(this.f169833b);
            this.f169834c = qualityTestAdapter;
            ViewPager2 viewPager2 = this.f169836e;
            if (viewPager2 != null) {
                viewPager2.setAdapter(qualityTestAdapter);
            }
            ViewPager2 viewPager3 = this.f169836e;
            boolean z11 = true;
            if (viewPager3 != null) {
                viewPager3.setOrientation(1);
            }
            ViewPager2 viewPager4 = this.f169836e;
            if (viewPager4 != null) {
                viewPager4.registerOnPageChangeCallback(new QualityTestFragment$initCardContainer$1(this, view));
            }
            this.f169841j = view.findViewById(R.id.f190200az);
            QualityTestViewModel qualityTestViewModel = this.f169835d;
            List<QualityTestViewData> value = (qualityTestViewModel == null || (mutableLiveDataL6 = qualityTestViewModel.l6()) == null) ? null : mutableLiveDataL6.getValue();
            if (value != null && !value.isEmpty()) {
                z11 = false;
            }
            if (z11 && (view2 = this.f169841j) != null) {
                view2.setVisibility(0);
            }
            yc();
        }
    }

    private final void oc(View view) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 140226).isSupported) {
            this.f169847p = (LinearLayout) view.findViewById(R.id.___res_0x7f0a08ef);
            this.f169849r = (TextView) view.findViewById(R.id.d2k);
            this.f169848q = (TextView) view.findViewById(R.id.f190307d0);
            LinearLayout linearLayout = this.f169847p;
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.quality.tools.quality.a
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        QualityTestFragment.pc(this.f169971a, view2);
                    }
                });
            }
            LinearLayout linearLayout2 = this.f169847p;
            if (linearLayout2 != null) {
                linearLayout2.setBackgroundResource(R.drawable.__res_0x7f080960);
            }
            TextView textView = this.f169849r;
            if (textView != null) {
                textView.setTextColor(ResourceExtKt.getColor$default(R.color.__res_0x7f060677, null, 0, 3, null));
            }
            TextView textView2 = this.f169848q;
            if (textView2 != null) {
                textView2.setTextColor(ResourceExtKt.getColor$default(R.color.__res_0x7f060677, null, 0, 3, null));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void pc(QualityTestFragment qualityTestFragment, View view) {
        QualityTestViewModel qualityTestViewModel;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityTestFragment, (Object) view, (Object) null, changeQuickRedirect, true, 140233).isSupported) && (qualityTestViewModel = qualityTestFragment.f169835d) != null) {
            qualityTestViewModel.U7();
        }
    }

    private final void jc(final View view) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) view, (Object) this, changeQuickRedirect, false, 140218).isSupported) {
            this.f169845n = (TextView) view.findViewById(R.id.d46);
            this.f169846o = (TextView) view.findViewById(R.id.d4a);
            yc();
            TextView textView = this.f169845n;
            if (textView != null) {
                textView.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.quality.tools.quality.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        QualityTestFragment.kc(this.f169975a, view, view2);
                    }
                });
            }
            TextView textView2 = this.f169846o;
            if (textView2 != null) {
                textView2.setOnClickListener(new View.OnClickListener() { // from class: com.luna.biz.quality.tools.quality.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        QualityTestFragment.mc(this.f169978a, view, view2);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void kc(final QualityTestFragment qualityTestFragment, View view, View view2) {
        ViewPager2 viewPager2;
        final int currentItem;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityTestFragment, (Object) view, (Object) view2, (Object) null, changeQuickRedirect, true, 140220).isSupported) && (viewPager2 = qualityTestFragment.f169836e) != null && (currentItem = viewPager2.getCurrentItem()) > 0) {
            ViewPager2 viewPager3 = qualityTestFragment.f169836e;
            if (viewPager3 != null) {
                viewPager3.setCurrentItem(currentItem - 1, true);
            }
            view.post(new Runnable() { // from class: com.luna.biz.quality.tools.quality.f
                @Override // java.lang.Runnable
                public final void run() {
                    QualityTestFragment.lc(this.f169996a, currentItem);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void lc(QualityTestFragment qualityTestFragment, int i11) {
        RecyclerView recyclerViewGc;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityTestFragment, i11, (Object) null, changeQuickRedirect, true, 140215).isSupported) {
            ViewPager2 viewPager2 = qualityTestFragment.f169836e;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = (viewPager2 == null || (recyclerViewGc = qualityTestFragment.gc(viewPager2)) == null) ? null : recyclerViewGc.findViewHolderForAdapterPosition(i11 - 1);
            qualityTestFragment.zc(viewHolderFindViewHolderForAdapterPosition);
            qualityTestFragment.wc(viewHolderFindViewHolderForAdapterPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mc(final QualityTestFragment qualityTestFragment, View view, View view2) {
        ViewPager2 viewPager2;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if ((changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityTestFragment, (Object) view, (Object) view2, (Object) null, changeQuickRedirect, true, 140227).isSupported) && (viewPager2 = qualityTestFragment.f169836e) != null) {
            final int currentItem = viewPager2.getCurrentItem();
            QualityTestAdapter qualityTestAdapter = qualityTestFragment.f169834c;
            if (currentItem < (qualityTestAdapter != null ? qualityTestAdapter.getItemCount() : 0) - 1) {
                ViewPager2 viewPager3 = qualityTestFragment.f169836e;
                if (viewPager3 != null) {
                    viewPager3.setCurrentItem(currentItem + 1, true);
                }
                view.post(new Runnable() { // from class: com.luna.biz.quality.tools.quality.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        QualityTestFragment.nc(this.f169988a, currentItem);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void nc(QualityTestFragment qualityTestFragment, int i11) {
        RecyclerView recyclerViewGc;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityTestFragment, i11, (Object) null, changeQuickRedirect, true, 140236).isSupported) {
            ViewPager2 viewPager2 = qualityTestFragment.f169836e;
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = (viewPager2 == null || (recyclerViewGc = qualityTestFragment.gc(viewPager2)) == null) ? null : recyclerViewGc.findViewHolderForAdapterPosition(i11 + 1);
            qualityTestFragment.zc(viewHolderFindViewHolderForAdapterPosition);
            qualityTestFragment.wc(viewHolderFindViewHolderForAdapterPosition);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void xc() {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 140222).isSupported) {
            QualityTestAdapter qualityTestAdapter = this.f169834c;
            int itemCount = qualityTestAdapter != null ? qualityTestAdapter.getItemCount() : 0;
            QualityTestViewModel qualityTestViewModel = this.f169835d;
            int iG6 = qualityTestViewModel != null ? qualityTestViewModel.g6() : 0;
            TextView textView = this.f169849r;
            if (textView != null) {
                textView.setText(getString(R.string.__res_0x7f131599, Integer.valueOf(iG6), Integer.valueOf(itemCount)));
            }
            if (iG6 == itemCount) {
                LinearLayout linearLayout = this.f169847p;
                if (linearLayout != null) {
                    linearLayout.setBackgroundResource(R.drawable.__res_0x7f080961);
                }
                TextView textView2 = this.f169848q;
                if (textView2 != null) {
                    textView2.setTextColor(ResourceExtKt.getColor$default(R.color.__res_0x7f060678, null, 0, 3, null));
                }
                TextView textView3 = this.f169849r;
                if (textView3 != null) {
                    textView3.setTextColor(ResourceExtKt.getColor$default(R.color.__res_0x7f060678, null, 0, 3, null));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView gc(ViewPager2 viewPager2) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) viewPager2, (Object) this, changeQuickRedirect, false, 140231);
            if (patchProxyResultProxy.isSupported) {
                return (RecyclerView) patchProxyResultProxy.result;
            }
        }
        return (RecyclerView) SequencesKt___SequencesKt.first(SequencesKt___SequencesKt.filter(ViewGroupKt.getChildren(viewPager2), QualityTestFragment$getRecyclerView$$inlined$filterIsInstance$1.f169852a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zc(RecyclerView.ViewHolder viewHolder) {
        MutableLiveData<Boolean> mutableLiveDataR6;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        boolean zAreEqual = false;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) viewHolder, (Object) this, changeQuickRedirect, false, 140234).isSupported) {
            QualityTestViewHolder qualityTestViewHolder = viewHolder instanceof QualityTestViewHolder ? (QualityTestViewHolder) viewHolder : null;
            if (qualityTestViewHolder != null) {
                IconFontView iconFontViewF0 = qualityTestViewHolder.getF169917g();
                this.f169837f = iconFontViewF0;
                if (iconFontViewF0 != null) {
                    QualityTestViewModel qualityTestViewModel = this.f169835d;
                    if (qualityTestViewModel != null && (mutableLiveDataR6 = qualityTestViewModel.r6()) != null) {
                        zAreEqual = Intrinsics.areEqual(mutableLiveDataR6.getValue(), Boolean.TRUE);
                    }
                    iconFontViewF0.setText(zAreEqual ? R.string.__res_0x7f130d56 : R.string.__res_0x7f130d57);
                    return;
                }
                return;
            }
            HostLogger hostLogger = this.f169832a;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                if (!lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger.getHostName());
                    sb2.append("-> ");
                    sb2.append("updatePlayOrPauseBtn(),qualityViewHolder is null,  viewHolder: " + viewHolder);
                    lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb2.toString()));
                    return;
                }
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb3 = new StringBuilder();
                sb3.append(hostLogger.getHostName());
                sb3.append("-> ");
                sb3.append("updatePlayOrPauseBtn(),qualityViewHolder is null,  viewHolder: " + viewHolder);
                ALog.e(strBuildTag, sb3.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void wc(RecyclerView.ViewHolder viewHolder) {
        Rect bounds;
        Drawable progressDrawable;
        MutableLiveData<Boolean> mutableLiveDataQ6;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) viewHolder, (Object) this, changeQuickRedirect, false, 140223).isSupported) {
            QualityTestViewHolder qualityTestViewHolder = viewHolder instanceof QualityTestViewHolder ? (QualityTestViewHolder) viewHolder : null;
            if (qualityTestViewHolder == null) {
                HostLogger hostLogger = this.f169832a;
                String tag = hostLogger.getTag();
                LazyLogger lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.ERROR) <= 0) {
                    if (!lazyLogger.ensureLoggerInited()) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(hostLogger.getHostName());
                        sb2.append("-> ");
                        sb2.append("updateCurrentSeekBar(),qualityViewHolder is null,  viewHolder: " + viewHolder);
                        lazyLogger.addPendingLogCommand(new ErrorLogCommand(tag, null, sb2.toString()));
                        return;
                    }
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    sb3.append("-> ");
                    sb3.append("updateCurrentSeekBar(),qualityViewHolder is null,  viewHolder: " + viewHolder);
                    ALog.e(strBuildTag, sb3.toString());
                    return;
                }
                return;
            }
            AppCompatSeekBar appCompatSeekBar = this.f169838g;
            if (appCompatSeekBar != null) {
                appCompatSeekBar.setOnSeekBarChangeListener(null);
            }
            AppCompatSeekBar appCompatSeekBar2 = this.f169838g;
            if (appCompatSeekBar2 != null) {
                ProgressBarExtKt.b(appCompatSeekBar2, 0.0f);
            }
            this.f169838g = qualityTestViewHolder.getF169918h();
            this.f169839h = qualityTestViewHolder.getF169919i();
            QualityTestViewModel qualityTestViewModel = this.f169835d;
            boolean zAreEqual = (qualityTestViewModel == null || (mutableLiveDataQ6 = qualityTestViewModel.q6()) == null) ? false : Intrinsics.areEqual(mutableLiveDataQ6.getValue(), Boolean.TRUE);
            AppCompatSeekBar appCompatSeekBar3 = this.f169838g;
            if (appCompatSeekBar3 != null) {
                appCompatSeekBar3.setIndeterminate(zAreEqual);
            }
            TextView textView = this.f169839h;
            if (textView != null) {
                textView.setVisibility(zAreEqual ? 4 : 0);
            }
            AppCompatSeekBar appCompatSeekBar4 = this.f169838g;
            if (appCompatSeekBar4 != null) {
                QualityTestLoadingDrawable qualityTestLoadingDrawable = new QualityTestLoadingDrawable();
                AppCompatSeekBar appCompatSeekBar5 = this.f169838g;
                if (appCompatSeekBar5 == null || (progressDrawable = appCompatSeekBar5.getProgressDrawable()) == null || (bounds = progressDrawable.getBounds()) == null) {
                    bounds = qualityTestLoadingDrawable.getBounds();
                }
                qualityTestLoadingDrawable.setBounds(bounds);
                if (zAreEqual) {
                    qualityTestLoadingDrawable.start();
                }
                appCompatSeekBar4.setIndeterminateDrawable(qualityTestLoadingDrawable);
            }
            AppCompatSeekBar appCompatSeekBar6 = this.f169838g;
            if (appCompatSeekBar6 != null) {
                appCompatSeekBar6.setOnSeekBarChangeListener(this.f169850s);
            }
            TextView textView2 = this.f169839h;
            if (textView2 != null) {
                textView2.setText(fc(0L));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void yc() {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 140225).isSupported) {
            ViewPager2 viewPager2 = this.f169836e;
            int currentItem = viewPager2 != null ? viewPager2.getCurrentItem() : 0;
            QualityTestAdapter qualityTestAdapter = this.f169834c;
            int itemCount = qualityTestAdapter != null ? qualityTestAdapter.getItemCount() : 0;
            TextView textView = this.f169845n;
            if (textView != null) {
                textView.setText(TrackExtKt.insertIcon$default("返回上一首", R.string.__res_0x7f130beb, null, null, false, 0.0f, 30, null));
            }
            TextView textView2 = this.f169846o;
            if (textView2 != null) {
                textView2.setText(TrackExtKt.appendIcon$default("评测下一首", R.string.__res_0x7f130bec, null, null, 6, null));
            }
            TextView textView3 = this.f169845n;
            if (textView3 != null) {
                textView3.setEnabled(currentItem > 0);
            }
            TextView textView4 = this.f169846o;
            if (textView4 != null) {
                textView4.setEnabled(currentItem < itemCount - 1);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void vc(QualityTestSubmitRequest qualityTestSubmitRequest) {
        int i11;
        boolean z11;
        boolean z12;
        MutableLiveData<List<QualityTestViewData>> mutableLiveDataL6;
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) qualityTestSubmitRequest, (Object) this, changeQuickRedirect, false, 140230).isSupported) {
            QualityTestViewModel qualityTestViewModel = this.f169835d;
            List<QualityTestViewData> value = (qualityTestViewModel == null || (mutableLiveDataL6 = qualityTestViewModel.l6()) == null) ? null : mutableLiveDataL6.getValue();
            if (value == null) {
                i11 = -1;
                break;
            }
            Iterator<QualityTestViewData> it = value.iterator();
            i11 = 0;
            while (true) {
                if (!it.hasNext()) {
                    i11 = -1;
                    break;
                }
                List<QualityTestQuestion> listA = it.next().a();
                if (!(listA instanceof Collection) || !listA.isEmpty()) {
                    Iterator<T> it2 = listA.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            z12 = false;
                            break;
                        }
                        List<QualityTestOption> listA2 = ((QualityTestQuestion) it2.next()).a();
                        if (!(listA2 instanceof Collection) || !listA2.isEmpty()) {
                            Iterator<T> it3 = listA2.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    z11 = true;
                                    break;
                                } else if (((QualityTestOption) it3.next()).getF169967i()) {
                                    z11 = false;
                                    break;
                                }
                            }
                        } else {
                            z11 = true;
                            break;
                            break;
                        }
                        if (z11) {
                            z12 = true;
                            break;
                        }
                    }
                } else {
                    z12 = false;
                    break;
                }
                if (z12) {
                    break;
                } else {
                    i11++;
                }
            }
            if (i11 != -1) {
                ToastUtil.showToast$default(ToastUtil.INSTANCE, "您有题目尚未完成，请检查", false, null, null, 14, null);
                ViewPager2 viewPager2 = this.f169836e;
                if (viewPager2 != null) {
                    viewPager2.setCurrentItem(i11, true);
                    return;
                }
                return;
            }
            QualityTestViewModel qualityTestViewModel2 = this.f169835d;
            if (qualityTestViewModel2 != null) {
                qualityTestViewModel2.P5();
            }
        }
    }

    @Override // com.luna.common.arch.page.fragment.BaseFragment, androidx.navigation.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) savedInstanceState, (Object) this, changeQuickRedirect, false, 140213).isSupported) {
            super.onCreate(savedInstanceState);
            this.f169851t = requireActivity().getWindow().getAttributes().softInputMode;
            requireActivity().getWindow().setSoftInputMode(32);
            QualityTestManager.f169888a.c();
        }
    }

    @Override // com.luna.common.arch.page.fragment.BaseFragment, androidx.navigation.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 140221).isSupported) {
            super.onDestroy();
            requireActivity().getWindow().setSoftInputMode(this.f169851t);
            QualityTestManager.f169888a.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String fc(long j11) {
        ChangeQuickRedirect changeQuickRedirect = f169831u;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(j11, (Object) this, changeQuickRedirect, false, 140217);
            if (patchProxyResultProxy.isSupported) {
                return (String) patchProxyResultProxy.result;
            }
        }
        long j12 = j11 / ((long) 1000);
        long j13 = 60;
        return getString(R.string.__res_0x7f131596, Long.valueOf(j12 / j13), Long.valueOf(j12 % j13));
    }
}
