package com.kugou.android.ai.make;

import com.kugou.android.ai.dialog.AIProductBuildSuccessDialog;
import com.kugou.android.ai.entity.AIMaterielSongEntity;
import com.kugou.android.ai.entity.AIMaterielTimbreEntity;
import com.kugou.android.ai.entity.IPlayable;
import com.kugou.android.ai.entity.ITryListen;
import com.kugou.android.app.home.ai.entity.ChannelAITimbreEntity;
import com.kugou.android.app.virtualmodel.util.RetrofitHttpRequest;
import com.kugou.android.common.activity.AbsBaseActivity;
import com.kugou.android.common.delegate.DelegateFragment;
import com.kugou.android.common.entity.AISongExt;
import com.kugou.android.common.entity.KGSong;
import com.kugou.common.player.manager.Initiator;
import com.kugou.common.utils.SystemUtils;
import com.kugou.framework.service.entity.KGMusicWrapper;
import com.kugou.framework.service.util.PlaybackServiceUtil;
import com.tencent.qqmusic.sword.Constants;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import com.tencent.tdf.core.node.factory.TDFNodeFactory;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.Observable;
import rx.functions.Action1;
import rx.functions.Func1;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\fJ5\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00040\u0014j\b\u0012\u0004\u0012\u00020\u0004`\u00152\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, d2 = {"Lcom/kugou/android/ai/make/d;", "", "<init>", "()V", "Lcom/kugou/android/ai/entity/IPlayable;", "tryListen", "Lcom/kugou/android/common/entity/KGSong;", "d", "(Lcom/kugou/android/ai/entity/IPlayable;)Lcom/kugou/android/common/entity/KGSong;", "music", "", Constants.REFLECT_FIELD_FLAG, "(Lcom/kugou/android/ai/entity/IPlayable;)Z", "Lcom/kugou/framework/service/entity/KGMusicWrapper;", "other", "g", "(Lcom/kugou/android/ai/entity/IPlayable;Lcom/kugou/framework/service/entity/KGMusicWrapper;)Z", "e", "Lcom/kugou/android/common/delegate/DelegateFragment;", "fragment", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", TDFNodeFactory.XML_TAG_NAME_LIST, "", "position", "Lkotlin/i;", "h", "(Lcom/kugou/android/common/delegate/DelegateFragment;Ljava/util/ArrayList;I)V", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class d {

    @NotNull
    public static final d INSTANCE = new d();

    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAICorePlayHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AICorePlayHelper.kt\ncom/kugou/android/ai/make/AICorePlayHelper$playAll$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,225:1\n1869#2,2:226\n37#3:228\n36#3,3:229\n13537#4,3:232\n*S KotlinDebug\n*F\n+ 1 AICorePlayHelper.kt\ncom/kugou/android/ai/make/AICorePlayHelper$playAll$2\n*L\n121#1:226,2\n131#1:228\n131#1:229,3\n141#1:232,3\n*E\n"})
    static final class a implements Function1 {
        final /* synthetic */ ArrayList<IPlayable> $list;
        final /* synthetic */ int $position;
        final /* synthetic */ IPlayable $target;

        a(ArrayList<IPlayable> arrayList, int i11, IPlayable iPlayable) {
            this.$list = arrayList;
            this.$position = i11;
            this.$target = iPlayable;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Triple<Integer, KGSong[], Integer> invoke(Void r13) {
            IPlayable iPlayable;
            if (SwordSwitches.switches2 != null) {
                SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(r13, this, 193922069734934L);
                if (swordProxyResultProxy1Arg.isSupported) {
                    return (Triple) swordProxyResultProxy1Arg.result;
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = this.$list.iterator();
            while (it.hasNext()) {
                arrayList.add(d.INSTANCE.d((IPlayable) it.next()));
            }
            int i11 = this.$position;
            int i12 = (i11 < 0 || i11 >= arrayList.size()) ? 0 : this.$position;
            KGMusicWrapper[] kGMusicWrapperArrV1 = PlaybackServiceUtil.V1();
            KGSong[] kGSongArr = (KGSong[]) arrayList.toArray(new KGSong[0]);
            if (kGSongArr.length == 0) {
                return new Triple<>(0, null, null);
            }
            if (kGMusicWrapperArrV1 != null) {
                if (!(kGMusicWrapperArrV1.length == 0)) {
                    if (kGSongArr[0].musicLinkSource == kGMusicWrapperArrV1[0].getMusicLinkSource()) {
                        if (PlaybackServiceUtil.r3(SystemUtils.m1(kGSongArr), kGSongArr.length).booleanValue()) {
                            ri.a.INSTANCE.a("AIListenInPlayerHelper", "same queue, open by index " + i12);
                            return new Triple<>(1, null, Integer.valueOf(i12));
                        }
                        if (kGSongArr.length != 1 || (iPlayable = this.$target) == null) {
                            return new Triple<>(0, null, null);
                        }
                        int length = kGMusicWrapperArrV1.length;
                        int i13 = 0;
                        int i14 = 0;
                        while (i13 < length) {
                            int i15 = i14 + 1;
                            if (d.INSTANCE.g(iPlayable, kGMusicWrapperArrV1[i13])) {
                                ri.a.INSTANCE.a("AIListenInPlayerHelper", "same musicLinkSource, exist index:" + i14 + "， open by index");
                                return new Triple<>(1, null, Integer.valueOf(i14));
                            }
                            i13++;
                            i14 = i15;
                        }
                        ri.a.INSTANCE.a("AIListenInPlayerHelper", "same musicLinkSource, single song， insertPlay");
                        return new Triple<>(3, kGSongArr, 0);
                    }
                }
            }
            if (!PlaybackServiceUtil.r3(SystemUtils.m1(kGSongArr), kGSongArr.length).booleanValue()) {
                ri.a.INSTANCE.a("AIListenInPlayerHelper", "playAll");
                return new Triple<>(2, kGSongArr, Integer.valueOf(i12));
            }
            ri.a.INSTANCE.a("AIListenInPlayerHelper", "same queue, open by index " + i12);
            return new Triple<>(1, null, Integer.valueOf(i12));
        }
    }

    private d() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Triple i(Function1 function1, Object obj) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(function1, obj, null, 194939976999443L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (Triple) swordProxyResultProxy2Arg.result;
            }
        }
        return (Triple) function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.i j(DelegateFragment delegateFragment, Triple triple) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(delegateFragment, triple, null, 194944271966740L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return (kotlin.i) swordProxyResultProxy2Arg.result;
            }
        }
        KGSong[] kGSongArr = (KGSong[]) triple.getSecond();
        if ((kGSongArr == null || kGSongArr.length == 0) && ((Number) triple.getFirst()).intValue() != 1) {
            delegateFragment.dismissProgressDialog();
            return kotlin.i.INSTANCE;
        }
        Integer num = (Integer) triple.getThird();
        int iIntValue = num != null ? num.intValue() : 0;
        int iIntValue2 = ((Number) triple.getFirst()).intValue();
        if (iIntValue2 == 1) {
            PlaybackServiceUtil.P3(iIntValue, false);
        } else if (iIntValue2 == 2) {
            AbsBaseActivity context = delegateFragment.getContext();
            Initiator initiatorF = Initiator.f(delegateFragment.getPageKey());
            AbsBaseActivity context2 = delegateFragment.getContext();
            kotlin.jvm.internal.k.d(context2);
            PlaybackServiceUtil.q4(context, kGSongArr, iIntValue, -3L, initiatorF, context2.getMusicFeesDelegate(), true);
        } else if (iIntValue2 == 3) {
            AbsBaseActivity context3 = delegateFragment.getContext();
            Initiator initiatorF2 = Initiator.f(delegateFragment.getPageKey());
            AbsBaseActivity context4 = delegateFragment.getContext();
            kotlin.jvm.internal.k.d(context4);
            PlaybackServiceUtil.r2(context3, kGSongArr, true, initiatorF2, context4.getMusicFeesDelegate());
        }
        delegateFragment.dismissProgressDialog();
        return kotlin.i.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void k(Function1 function1, Object obj) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy2Arg(function1, obj, null, 194948566934037L).isSupported) {
            function1.invoke(obj);
        }
    }

    @NotNull
    public final KGSong d(@NotNull IPlayable tryListen) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(tryListen, this, 194918502162454L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return (KGSong) swordProxyResultProxy1Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(tryListen, "tryListen");
        KGSong kGSong = new KGSong("");
        kGSong.setType(1);
        kGSong.setTrackName(tryListen.d());
        kGSong.setArtistName(tryListen.e());
        kGSong.setDisplayName(kGSong.getArtistName() + " - " + kGSong.getTrackName());
        kGSong.setImgUrl(tryListen.b());
        if (tryListen.getFetchType() == 1) {
            kGSong.setAudioType(4);
            AIMaterielSongEntity aIMaterielSongEntity = tryListen instanceof AIMaterielSongEntity ? (AIMaterielSongEntity) tryListen : null;
            if (aIMaterielSongEntity != null) {
                kGSong.setMixId(aIMaterielSongEntity.j());
                kGSong.setHashValue(aIMaterielSongEntity.i());
                kGSong.musicLinkSource = 1050;
            }
        } else if (tryListen.getFetchType() == 0) {
            kGSong.setAudioType(5);
            if ((tryListen instanceof AIMaterielTimbreEntity) || (tryListen instanceof ChannelAITimbreEntity) || (tryListen instanceof da.c) || (tryListen instanceof com.kugou.android.ai.entity.b)) {
                kGSong.musicLinkSource = 1051;
                kGSong.setAudioId(tryListen.a());
                AISongExt aISongExt = new AISongExt();
                aISongExt.f64198b = (int) tryListen.a();
                aISongExt.f64200d = tryListen.b();
                aISongExt.f64212p = ((ITryListen) tryListen).getFileName();
                kGSong.setAISongExt(aISongExt);
                kGSong.setTrackName("AI音色：" + tryListen.d());
            }
        } else if (tryListen.getFetchType() == 2) {
            kGSong.setAudioType(3);
            kGSong.setAISongId(tryListen.a());
            if (tryListen instanceof AIProductBuildSuccessDialog.a) {
                AIProductBuildSuccessDialog.a aVar = (AIProductBuildSuccessDialog.a) tryListen;
                kGSong.setAISongExt(aVar.c().f100497j);
                kGSong.setAudioId(aVar.c().f100493f);
            }
        }
        return kGSong;
    }

    public final boolean e(@NotNull IPlayable music) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(music, this, 194931387064849L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        kotlin.jvm.internal.k.g(music, "music");
        return g(music, PlaybackServiceUtil.u0());
    }

    public final boolean f(@NotNull IPlayable music) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy1Arg = SwordProxy.proxy1Arg(music, this, 194922797129751L);
            if (swordProxyResultProxy1Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy1Arg.result).booleanValue();
            }
        }
        kotlin.jvm.internal.k.g(music, "music");
        return e(music) && PlaybackServiceUtil.l3(music.getFetchType() == 0);
    }

    public final boolean g(@Nullable IPlayable music, @Nullable KGMusicWrapper other) {
        if (SwordSwitches.switches2 != null) {
            SwordProxyResult swordProxyResultProxy2Arg = SwordProxy.proxy2Arg(music, other, this, 194927092097552L);
            if (swordProxyResultProxy2Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy2Arg.result).booleanValue();
            }
        }
        if (other == null || music == null) {
            return false;
        }
        if (music.getFetchType() == 0) {
            String fileName = music.getFileName();
            AISongExt aISongExtX = other.X();
            if (!kotlin.jvm.internal.k.b(fileName, aISongExtX != null ? aISongExtX.f64212p : null) || other.getMusicLinkSource() != 1051) {
                return false;
            }
        } else if (music.getFetchType() == 2) {
            if (music.a() != other.getAISongId() || other.getMusicLinkSource() != 1047) {
                return false;
            }
        } else if (music.getFetchType() != 1 || music.a() != other.getMixId() || other.getMusicLinkSource() != 1050) {
            return false;
        }
        return true;
    }

    public final void h(@NotNull final DelegateFragment fragment, @NotNull ArrayList<IPlayable> list, int position) {
        if (SwordSwitches.switches2 == null || !SwordProxy.proxy3Arg(fragment, list, Integer.valueOf(position), this, 194935682032146L).isSupported) {
            kotlin.jvm.internal.k.g(fragment, "fragment");
            kotlin.jvm.internal.k.g(list, "list");
            IPlayable iPlayable = (position < 0 || position >= list.size()) ? null : list.get(position);
            if (iPlayable != null && INSTANCE.e(iPlayable)) {
                if (PlaybackServiceUtil.k3()) {
                    PlaybackServiceUtil.pause(7);
                    return;
                } else {
                    PlaybackServiceUtil.i4(34);
                    return;
                }
            }
            fragment.showProgressDialog();
            Observable observableP = Observable.P(null);
            final a aVar = new a(list, position, iPlayable);
            Observable observableI = observableP.T(new Func1() { // from class: com.kugou.android.ai.make.a
                @Override // rx.functions.Func1
                public final Object call(Object obj) {
                    return d.i(aVar, obj);
                }
            }).i(RetrofitHttpRequest.a());
            final Function1 function1 = new Function1() { // from class: com.kugou.android.ai.make.b
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return d.j(fragment, (Triple) obj);
                }
            };
            observableI.G0(new Action1() { // from class: com.kugou.android.ai.make.c
                @Override // rx.functions.Action1
                public final void call(Object obj) {
                    d.k(function1, obj);
                }
            });
        }
    }
}
