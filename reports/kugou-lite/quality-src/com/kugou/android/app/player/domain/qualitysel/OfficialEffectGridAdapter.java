package com.kugou.android.app.player.domain.qualitysel;

import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.recyclerview.widget.RecyclerView;
import com.kugou.android.app.crossplatform.bean.Type;
import com.kugou.android.app.eq.entity.ViperOfficialEffect;
import com.kugou.android.app.player.land.entity.TemplateEntity;
import com.kugou.android.app.player.liyintrial.LiyinTrialItemState;
import com.kugou.common.skinpro.entity.SkinColorType;
import com.kugou.uilib.widget.imageview.KGUIImageView;
import com.tencent.kuikly.core.render.android.p001const.KRViewConst;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.tdf.core.node.factory.TDFNodeFactory;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0011\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003=>?B1\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0011\u0010\u0010J7\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u0004\u0018\u00010\u00042\u0006\u0010 \u001a\u00020\u0019¢\u0006\u0004\b!\u0010\"J\u001d\u0010$\u001a\u00020\u000e2\u000e\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00022\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020\u0019H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010+\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0019H\u0016¢\u0006\u0004\b,\u0010-J-\u00101\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u00192\f\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0019H\u0016¢\u0006\u0004\b3\u00104R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00106R\u0016\u0010<\u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;¨\u0006@"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$ViewHolder;", "", "Lcom/kugou/android/app/eq/entity/ViperOfficialEffect;", "mList", "", "newViperIds", "Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$Callback;", "mCallback", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$Callback;)V", TemplateEntity.EFFECT, "holder", "Lkotlin/i;", com.byazt.edb.w.f7583pr, "(Lcom/kugou/android/app/eq/entity/ViperOfficialEffect;Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$ViewHolder;)V", "v", "Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "icon", "Landroid/widget/TextView;", "name", "subName", "Lcom/kugou/android/app/player/domain/qualitysel/BlackWhiteSelectorImageButton;", "selectIcon", "", Type.state, "G", "(Lcom/kugou/uilib/widget/imageview/KGUIImageView;Landroid/widget/TextView;Landroid/widget/TextView;Lcom/kugou/android/app/player/domain/qualitysel/BlackWhiteSelectorImageButton;I)V", "Lcom/kugou/android/app/player/liyintrial/b;", "F", "(Lcom/kugou/android/app/player/liyintrial/b;)V", "position", KRViewConst.X, "(I)Lcom/kugou/android/app/eq/entity/ViperOfficialEffect;", TDFNodeFactory.XML_TAG_NAME_LIST, ExifInterface.LONGITUDE_EAST, "(Ljava/util/List;)V", "Landroid/view/ViewGroup;", "viewGroup", "i", "D", "(Landroid/view/ViewGroup;I)Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$ViewHolder;", "viewHolder", "z", "(Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$ViewHolder;I)V", "", "", "payloads", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "(Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$ViewHolder;ILjava/util/List;)V", "getItemCount", "()I", "n", "Ljava/util/List;", "o", "Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$Callback;", "p", "q", "Lcom/kugou/android/app/player/liyintrial/b;", "liyinTrialState", "TrialUpdate", "Callback", "ViewHolder", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOfficialEffectGridAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OfficialEffectGridAdapter.kt\ncom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,229:1\n360#2,7:230\n1740#2,3:237\n1#3:240\n*S KotlinDebug\n*F\n+ 1 OfficialEffectGridAdapter.kt\ncom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter\n*L\n45#1:230,7\n118#1:237,3\n*E\n"})
public final class OfficialEffectGridAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* JADX INFO: renamed from: n, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private List<? extends ViperOfficialEffect> mList;

    /* JADX INFO: renamed from: o, reason: collision with root package name and from kotlin metadata */
    @Nullable
    private final Callback mCallback;

    /* JADX INFO: renamed from: p, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private final List<Long> newViperIds;

    /* JADX INFO: renamed from: q, reason: collision with root package name and from kotlin metadata */
    @NotNull
    private LiyinTrialItemState liyinTrialState;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$Callback;", "", "Landroid/view/View;", "v", "", "position", "Lkotlin/i;", "a", "(Landroid/view/View;I)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Callback {
        void a(@NotNull View v11, int position);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$TrialUpdate;", "", "<init>", "(Ljava/lang/String;I)V", "ITEM", "BADGE", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class TrialUpdate {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ TrialUpdate[] $VALUES;
        public static final TrialUpdate ITEM = new TrialUpdate("ITEM", 0);
        public static final TrialUpdate BADGE = new TrialUpdate("BADGE", 1);

        private static final /* synthetic */ TrialUpdate[] $values() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 72043782496269L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (TrialUpdate[]) swordProxyResultProxy0Arg.result;
                }
            }
            return new TrialUpdate[]{ITEM, BADGE};
        }

        static {
            TrialUpdate[] trialUpdateArr$values = $values();
            $VALUES = trialUpdateArr$values;
            $ENTRIES = kotlin.enums.a.a(trialUpdateArr$values);
        }

        private TrialUpdate(String str, int i11) {
            super(str, i11);
        }

        @NotNull
        public static EnumEntries<TrialUpdate> getEntries() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 72039487528972L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (EnumEntries) swordProxyResultProxy0Arg.result;
                }
            }
            return $ENTRIES;
        }

        public static TrialUpdate valueOf(String str) {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(str, null, 72035192561675L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (TrialUpdate) swordProxyResultProxy1Arg.result;
                }
            }
            return (TrialUpdate) Enum.valueOf(TrialUpdate.class, str);
        }

        public static TrialUpdate[] values() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(null, 72030897594378L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (TrialUpdate[]) swordProxyResultProxy0Arg.result;
                }
            }
            return (TrialUpdate[]) $VALUES.clone();
        }
    }

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0010\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u001f\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0017\u0010%\u001a\u00020 8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010(\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b&\u0010\u0019\u001a\u0004\b'\u0010\u001b¨\u0006)"}, d2 = {"Lcom/kugou/android/app/player/domain/qualitysel/OfficialEffectGridAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "M", "Landroid/view/View;", "m", "()Landroid/view/View;", "mItemLayout", "Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "N", "Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "l", "()Lcom/kugou/uilib/widget/imageview/KGUIImageView;", "mIcon", "Landroid/widget/ImageView;", "O", "Landroid/widget/ImageView;", "o", "()Landroid/widget/ImageView;", "mSVIPLabel", "Landroid/widget/TextView;", "P", "Landroid/widget/TextView;", "n", "()Landroid/widget/TextView;", "mName", "Q", "q", "mSubName", "Lcom/kugou/android/app/player/domain/qualitysel/BlackWhiteSelectorImageButton;", "R", "Lcom/kugou/android/app/player/domain/qualitysel/BlackWhiteSelectorImageButton;", "p", "()Lcom/kugou/android/app/player/domain/qualitysel/BlackWhiteSelectorImageButton;", "mSelectIcon", ExifInterface.LATITUDE_SOUTH, "r", "mTrialBadge", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ViewHolder extends RecyclerView.ViewHolder {

        /* JADX INFO: renamed from: M, reason: from kotlin metadata */
        @NotNull
        private final View mItemLayout;

        /* JADX INFO: renamed from: N, reason: from kotlin metadata */
        @NotNull
        private final KGUIImageView mIcon;

        /* JADX INFO: renamed from: O, reason: from kotlin metadata */
        @NotNull
        private final ImageView mSVIPLabel;

        /* JADX INFO: renamed from: P, reason: from kotlin metadata */
        @NotNull
        private final TextView mName;

        /* JADX INFO: renamed from: Q, reason: from kotlin metadata */
        @NotNull
        private final TextView mSubName;

        /* JADX INFO: renamed from: R, reason: from kotlin metadata */
        @NotNull
        private final BlackWhiteSelectorImageButton mSelectIcon;

        /* JADX INFO: renamed from: S, reason: from kotlin metadata */
        @NotNull
        private final TextView mTrialBadge;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(@NotNull View itemView) {
            super(itemView);
            kotlin.jvm.internal.k.g(itemView, "itemView");
            View viewFindViewById = itemView.findViewById(nl.i.effect_item_layout);
            kotlin.jvm.internal.k.f(viewFindViewById, "findViewById(...)");
            this.mItemLayout = viewFindViewById;
            View viewFindViewById2 = itemView.findViewById(nl.i.icon);
            kotlin.jvm.internal.k.f(viewFindViewById2, "findViewById(...)");
            this.mIcon = (KGUIImageView) viewFindViewById2;
            View viewFindViewById3 = itemView.findViewById(nl.i.label_svip);
            kotlin.jvm.internal.k.f(viewFindViewById3, "findViewById(...)");
            this.mSVIPLabel = (ImageView) viewFindViewById3;
            View viewFindViewById4 = itemView.findViewById(nl.i.name);
            kotlin.jvm.internal.k.f(viewFindViewById4, "findViewById(...)");
            this.mName = (TextView) viewFindViewById4;
            View viewFindViewById5 = itemView.findViewById(nl.i.sub_name);
            kotlin.jvm.internal.k.f(viewFindViewById5, "findViewById(...)");
            this.mSubName = (TextView) viewFindViewById5;
            View viewFindViewById6 = itemView.findViewById(nl.i.select_icon);
            kotlin.jvm.internal.k.f(viewFindViewById6, "findViewById(...)");
            this.mSelectIcon = (BlackWhiteSelectorImageButton) viewFindViewById6;
            View viewFindViewById7 = itemView.findViewById(nl.i.liyin_trial_badge);
            kotlin.jvm.internal.k.f(viewFindViewById7, "findViewById(...)");
            this.mTrialBadge = (TextView) viewFindViewById7;
        }

        @NotNull
        public final KGUIImageView l() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72653667861515L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (KGUIImageView) swordProxyResultProxy0Arg.result;
                }
            }
            return this.mIcon;
        }

        @NotNull
        public final View m() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72649372894218L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (View) swordProxyResultProxy0Arg.result;
                }
            }
            return this.mItemLayout;
        }

        @NotNull
        public final TextView n() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72662257796109L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (TextView) swordProxyResultProxy0Arg.result;
                }
            }
            return this.mName;
        }

        @NotNull
        public final ImageView o() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72657962828812L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (ImageView) swordProxyResultProxy0Arg.result;
                }
            }
            return this.mSVIPLabel;
        }

        @NotNull
        public final BlackWhiteSelectorImageButton p() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72670847730703L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (BlackWhiteSelectorImageButton) swordProxyResultProxy0Arg.result;
                }
            }
            return this.mSelectIcon;
        }

        @NotNull
        public final TextView q() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72666552763406L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (TextView) swordProxyResultProxy0Arg.result;
                }
            }
            return this.mSubName;
        }

        @NotNull
        public final TextView r() {
            if (SwordSwitches.switches1 != null) {
                SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 72675142698504L);
                if (swordProxyResultProxy0Arg.isSupported) {
                    return (TextView) swordProxyResultProxy0Arg.result;
                }
            }
            return this.mTrialBadge;
        }
    }

    public OfficialEffectGridAdapter(@Nullable List<? extends ViperOfficialEffect> list, @Nullable List<Long> list2, @Nullable Callback callback) {
        this.mList = list;
        this.mCallback = callback;
        this.newViperIds = list2 == null ? kotlin.collections.p.m() : list2;
        this.liyinTrialState = new LiyinTrialItemState(false, 0, false, null, 0L, 31, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void C(ViewHolder viewHolder, OfficialEffectGridAdapter officialEffectGridAdapter, View view) {
        Callback callback;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(viewHolder, officialEffectGridAdapter, view, null, 72026602627081L).isSupported) {
            int adapterPosition = viewHolder.getAdapterPosition();
            if (officialEffectGridAdapter.x(adapterPosition) == null || (callback = officialEffectGridAdapter.mCallback) == null) {
                return;
            }
            kotlin.jvm.internal.k.d(view);
            callback.a(view, adapterPosition);
        }
    }

    private final void G(KGUIImageView icon, TextView name, TextView subName, BlackWhiteSelectorImageButton selectIcon, int state) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy5Arg(icon, name, subName, selectIcon, Integer.valueOf(state), this, 72022307659784L).isSupported) {
            if (state == 3) {
                int selected_text_color_dark_skin = d10.d.E() ? QualityAndEffectDialog.INSTANCE.getSELECTED_TEXT_COLOR_DARK_SKIN() : QualityAndEffectDialog.INSTANCE.getSELECTED_TEXT_COLOR();
                icon.setMaskColor(selected_text_color_dark_skin);
                name.setTextColor(selected_text_color_dark_skin);
                subName.setTextColor(d10.d.E() ? QualityAndEffectDialog.INSTANCE.getSELECTED_SECONDARY_TEXT_COLOR_DARK_SKIN() : QualityAndEffectDialog.INSTANCE.getSELECTED_SECONDARY_TEXT_COLOR());
                selectIcon.setVisibility(0);
                selectIcon.setSelected(true);
                return;
            }
            com.kugou.common.skinpro.manager.c cVarD = com.kugou.common.skinpro.manager.c.D();
            SkinColorType skinColorType = SkinColorType.PRIMARY_TEXT_5;
            icon.setMaskColor(cVarD.i(skinColorType));
            name.setTextColor(com.kugou.common.skinpro.manager.c.D().i(skinColorType));
            subName.setTextColor(com.kugou.common.skinpro.manager.c.D().i(SkinColorType.SECONDARY_TEXT_5));
            selectIcon.setVisibility(8);
            selectIcon.setSelected(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003a  */
    private final void v(ViperOfficialEffect effect, ViewHolder holder) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(effect, holder, this, 72018012691983L).isSupported) {
            char c11 = 1;
            if (!this.newViperIds.contains(Long.valueOf(effect.f37518p))) {
                int i11 = effect.f37518p;
                if (i11 == -9 || i11 == -16) {
                    int i12 = effect.f37516n;
                    if (i12 == 1) {
                        c11 = 4;
                    } else if (i12 == 0) {
                        c11 = 0;
                    } else {
                        c11 = 3;
                    }
                } else if (i11 == 0 || i11 == -8 || i11 == -10) {
                    c11 = 2;
                } else {
                    c11 = 0;
                }
            }
            holder.o().setVisibility(c11 != 3 ? 8 : 0);
        }
    }

    private final void w(ViperOfficialEffect effect, ViewHolder holder) {
        String string;
        String string2;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(effect, holder, this, 72013717724686L).isSupported) {
            LiyinTrialItemState liyinTrialItemState = this.liyinTrialState;
            boolean z11 = liyinTrialItemState.f() && effect.f37518p == -16;
            TextView textViewR = holder.r();
            if (!z11) {
                textViewR.setVisibility(8);
                return;
            }
            Resources resources = holder.itemView.getResources();
            holder.o().setVisibility(0);
            holder.p().setVisibility(8);
            long jD = liyinTrialItemState.d();
            TextView textViewQ = holder.q();
            if (liyinTrialItemState.e()) {
                string = effect.f37514l;
            } else if (jD <= 0) {
                string = resources.getString(nl.n.liyin_trial_item_ready);
            } else {
                string = jD < 3600 ? resources.getString(nl.n.liyin_trial_item_ready_minutes, Long.valueOf(jD / 60)) : resources.getString(nl.n.liyin_trial_item_ready_hours, Long.valueOf(jD / 3600));
            }
            textViewQ.setText(string);
            if (liyinTrialItemState.e()) {
                kotlin.jvm.internal.k.d(resources);
                string2 = com.kugou.android.app.player.liyintrial.e.b(resources, liyinTrialItemState.b());
            } else {
                string2 = resources.getString(nl.n.liyin_trial_badge_ready, Integer.valueOf(liyinTrialItemState.b()));
                kotlin.jvm.internal.k.d(string2);
            }
            textViewR.setText(string2);
            textViewR.setVisibility(0);
            if (liyinTrialItemState.e()) {
                return;
            }
            holder.q().setTextColor(Color.parseColor("#9B43FF"));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull ViewHolder holder, int position, @NotNull List<Object> payloads) {
        ViperOfficialEffect viperOfficialEffect;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy3Arg(holder, Integer.valueOf(position), payloads, this, 72009422757389L).isSupported) {
            kotlin.jvm.internal.k.g(holder, "holder");
            kotlin.jvm.internal.k.g(payloads, "payloads");
            if (!payloads.isEmpty()) {
                List<Object> list = payloads;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        if (it.next() == TrialUpdate.BADGE) {
                        }
                    }
                }
                List<? extends ViperOfficialEffect> list2 = this.mList;
                if (list2 == null || (viperOfficialEffect = (ViperOfficialEffect) kotlin.collections.p.j0(list2, position)) == null) {
                    return;
                }
                w(viperOfficialEffect, holder);
                return;
            }
            onBindViewHolder(holder, position);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NotNull
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public ViewHolder onCreateViewHolder(@NotNull ViewGroup viewGroup, int i11) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(viewGroup, Integer.valueOf(i11), this, 72000832822795L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (ViewHolder) swordProxyResultProxy2Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(nl.l.kg_quality_effect_grid_item, viewGroup, false);
        kotlin.jvm.internal.k.d(viewInflate);
        return new ViewHolder(viewInflate);
    }

    public final void E(@Nullable List<? extends ViperOfficialEffect> list) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(list, this, 71996537855498L).isSupported) {
            this.mList = list;
            notifyDataSetChanged();
        }
    }

    public final void F(@NotNull LiyinTrialItemState state) {
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy1Arg(state, this, 71987947920904L).isSupported) {
            kotlin.jvm.internal.k.g(state, "state");
            if (kotlin.jvm.internal.k.b(state, this.liyinTrialState)) {
                return;
            }
            int i11 = 0;
            boolean z11 = (state.f() == this.liyinTrialState.f() && state.e() == this.liyinTrialState.e()) ? false : true;
            this.liyinTrialState = state;
            List<? extends ViperOfficialEffect> list = this.mList;
            int i12 = -1;
            if (list != null) {
                Iterator<? extends ViperOfficialEffect> it = list.iterator();
                while (it.hasNext()) {
                    if (it.next().f37518p == -16) {
                        i12 = i11;
                        break;
                    }
                    i11++;
                }
            }
            if (i12 < 0) {
                return;
            }
            notifyItemChanged(i12, z11 ? TrialUpdate.ITEM : TrialUpdate.BADGE);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<? extends ViperOfficialEffect> list = this.mList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Nullable
    public final ViperOfficialEffect x(int position) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(Integer.valueOf(position), this, 71992242888201L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (ViperOfficialEffect) swordProxyResultProxy1Arg.result;
            }
        }
        List<? extends ViperOfficialEffect> list = this.mList;
        if (list != null && position >= 0 && position < list.size()) {
            return list.get(position);
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(@NotNull final ViewHolder viewHolder, int position) {
        ViperOfficialEffect viperOfficialEffect;
        if (SwordSwitches.switches1 == null || !SwordProxy.proxy2Arg(viewHolder, Integer.valueOf(position), this, 72005127790092L).isSupported) {
            kotlin.jvm.internal.k.g(viewHolder, "viewHolder");
            List<? extends ViperOfficialEffect> list = this.mList;
            if (list == null || (viperOfficialEffect = list.get(position)) == null) {
                return;
            }
            com.bumptech.glide.k.z(viewHolder.l().getContext()).q(viperOfficialEffect.f37513k).override(100, 100).j(viewHolder.l());
            v(viperOfficialEffect, viewHolder);
            viewHolder.n().setText(viperOfficialEffect.u0());
            viewHolder.q().setText(viperOfficialEffect.f37514l);
            if ("虚拟环境".equals(viperOfficialEffect.u0()) && TextUtils.isEmpty(viperOfficialEffect.f37514l)) {
                viewHolder.q().setText("虚拟环境音效");
            }
            G(viewHolder.l(), viewHolder.n(), viewHolder.q(), viewHolder.p(), viperOfficialEffect.f37515m);
            w(viperOfficialEffect, viewHolder);
            viewHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.kugou.android.app.player.domain.qualitysel.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OfficialEffectGridAdapter.C(viewHolder, this, view);
                }
            });
            viewHolder.m().setBackgroundColor(d10.d.E() ? Color.parseColor("#12B3B3B3") : -1);
        }
    }
}
