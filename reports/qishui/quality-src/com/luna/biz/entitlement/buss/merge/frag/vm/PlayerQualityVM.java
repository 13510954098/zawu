package com.luna.biz.entitlement.buss.merge.frag.vm;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.livesdkapi.vr.LiveVrEffectInfo;
import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.buss.merge.frag.vm.PlayerQualityVM;
import com.luna.biz.entitlement.buss.merge.holder.PlayerQualityHolderData;
import com.luna.biz.entitlement.config.QualityTrialConfig;
import com.luna.biz.entitlement.ext.BizEntitlementExtKt;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.biz.entitlement.spi.MixedAudioTrial;
import com.luna.biz.playing.IAudioQualityConfig;
import com.luna.biz.playing.IPlayingService;
import com.luna.biz.playing.IPlayingServiceKt;
import com.luna.common.arch.commercial.SpatialQualityConfig;
import com.luna.common.arch.db.entity.Track;
import com.luna.common.arch.ext.PlayableExtKt;
import com.luna.common.arch.lifecycle.livedata.MutableEnhancedLiveData;
import com.luna.common.arch.playable.AudioQuality;
import com.luna.common.arch.playable.QualityExtKt;
import com.luna.common.config.Option;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.player.quality.Quality;
import com.luna.common.player.queue.api.IPlayable;
import com.luna.common.player.queue.api.PlaySessionState;
import com.luna.common.util.ext.BooleanExtKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttvideoengine.selector.strategy.GearStrategyConsts;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0002J\u001c\u0010\u0016\u001a\u00020\u00102\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0018\u001a\u00020\fJ\u0014\u0010\r\u001a\u00020\u00102\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001d\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00060\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001b"}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/frag/vm/PlayerQualityVM;", "", "<init>", "()V", "holderListLiveData", "Landroidx/lifecycle/MutableLiveData;", "", "Lcom/luna/biz/entitlement/buss/merge/holder/PlayerQualityHolderData;", "getHolderListLiveData", "()Landroidx/lifecycle/MutableLiveData;", "canJoinActivityQualityList", "Lcom/luna/common/arch/lifecycle/livedata/MutableEnhancedLiveData;", "Lcom/luna/common/arch/playable/AudioQuality;", "getCanJoinActivityQualityList", "()Lcom/luna/common/arch/lifecycle/livedata/MutableEnhancedLiveData;", "loadQualityList", "", BaseAd.TYPE_PLAYABLE, "Lcom/luna/common/player/queue/api/IPlayable;", "isAvoid4Preview", "", "playQuality", "refreshQuality", ECLynxCard.VISIBLE_SOURCE_LIST, "selectQuality", "data", "Companion", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayerQualityVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayerQualityVM.kt\ncom/luna/biz/entitlement/buss/merge/frag/vm/PlayerQualityVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 4 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,212:1\n1#2:213\n29#3:214\n30#3:223\n29#3:260\n30#3:269\n29#3:272\n30#3:281\n29#3:294\n30#3:303\n29#3:308\n30#3:317\n29#3:318\n30#3:327\n29#3:335\n30#3:344\n181#4,8:215\n181#4,8:261\n181#4,8:273\n181#4,8:295\n181#4,8:309\n181#4,8:319\n181#4,8:336\n1563#5:224\n1634#5,3:225\n774#5:228\n865#5,2:229\n1563#5:231\n1634#5,2:232\n230#5,2:234\n1636#5:236\n1563#5:237\n1634#5,3:238\n295#5,2:241\n774#5:243\n865#5,2:244\n360#5,7:246\n360#5,7:253\n827#5:270\n855#5:271\n856#5:282\n1563#5:283\n1634#5,3:284\n1563#5:287\n1634#5,3:288\n827#5:291\n855#5,2:292\n1563#5:304\n1634#5,3:305\n1563#5:328\n1634#5,3:329\n1761#5,3:332\n*S KotlinDebug\n*F\n+ 1 PlayerQualityVM.kt\ncom/luna/biz/entitlement/buss/merge/frag/vm/PlayerQualityVM\n*L\n54#1:214\n54#1:223\n121#1:260\n121#1:269\n142#1:272\n142#1:281\n151#1:294\n151#1:303\n188#1:308\n188#1:317\n194#1:318\n194#1:327\n202#1:335\n202#1:344\n54#1:215,8\n121#1:261,8\n142#1:273,8\n151#1:295,8\n188#1:309,8\n194#1:319,8\n202#1:336,8\n65#1:224\n65#1:225,3\n67#1:228\n67#1:229,2\n70#1:231\n70#1:232,2\n72#1:234,2\n70#1:236\n75#1:237\n75#1:238,3\n84#1:241,2\n91#1:243\n91#1:244,2\n99#1:246,7\n100#1:253,7\n128#1:270\n128#1:271\n128#1:282\n149#1:283\n149#1:284,3\n150#1:287\n150#1:288,3\n150#1:291\n150#1:292,2\n167#1:304\n167#1:305,3\n200#1:328\n200#1:329,3\n201#1:332,3\n*E\n"})
public final class PlayerQualityVM {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NotNull
    public static final Companion f123469c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @NotNull
    private static final HostLogger f123470d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static ChangeQuickRedirect f123471e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NotNull
    private final MutableLiveData<List<PlayerQualityHolderData>> f123472a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotNull
    private final MutableEnhancedLiveData<List<AudioQuality>> f123473b;

    public PlayerQualityVM() {
        ChangeQuickRedirect changeQuickRedirect = f123471e;
        if (changeQuickRedirect == null || !PatchProxy.proxy(this, changeQuickRedirect, false, 39165).isSupported) {
            this.f123472a = new MutableLiveData<>();
            this.f123473b = new MutableEnhancedLiveData<>();
        }
    }

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0000¢\u0006\u0002\b\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/luna/biz/entitlement/buss/merge/frag/vm/PlayerQualityVM$Companion;", "", "<init>", "()V", "hostLogger", "Lcom/luna/common/logger/HostLogger;", "resolvePanelSelectedQuality", "Lcom/luna/common/arch/playable/AudioQuality;", "playQuality", "configuredQuality", "resolvePanelSelectedQuality$biz_entitlement_impl_release", "biz-entitlement-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static ChangeQuickRedirect f123474a;

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
            ChangeQuickRedirect changeQuickRedirect = f123474a;
            if (changeQuickRedirect != null) {
                boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 39159).isSupported;
            }
        }

        @Nullable
        public final AudioQuality a(@Nullable AudioQuality audioQuality, @Nullable AudioQuality audioQuality2) {
            ChangeQuickRedirect changeQuickRedirect = f123474a;
            if (changeQuickRedirect != null) {
                PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) audioQuality2, (Object) this, changeQuickRedirect, false, 39158);
                if (patchProxyResultProxy.isSupported) {
                    return (AudioQuality) patchProxyResultProxy.result;
                }
            }
            return (Intrinsics.areEqual(AudioQuality.INSTANCE.a(), audioQuality2) || audioQuality == null) ? audioQuality2 : audioQuality;
        }
    }

    static {
        ChangeQuickRedirect changeQuickRedirect = f123471e;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (changeQuickRedirect == null || !PatchProxy.proxy(null, changeQuickRedirect, true, 39163).isSupported) {
            f123469c = new Companion(defaultConstructorMarker);
            f123470d = new HostLogger("PlayerQualityMergePanel", "PlayerQualityVM");
        }
    }

    @NotNull
    public final MutableLiveData<List<PlayerQualityHolderData>> e() {
        return this.f123472a;
    }

    @NotNull
    public final MutableEnhancedLiveData<List<AudioQuality>> b() {
        return this.f123473b;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0279  */
    /* JADX WARN: Code duplicated, block: B:103:0x0283  */
    /* JADX WARN: Code duplicated, block: B:104:0x0288  */
    /* JADX WARN: Code duplicated, block: B:201:0x04e1  */
    /* JADX WARN: Code duplicated, block: B:210:0x050a  */
    /* JADX WARN: Code duplicated, block: B:213:0x050f  */
    /* JADX WARN: Code duplicated, block: B:214:0x051a  */
    /* JADX WARN: Code duplicated, block: B:216:0x051e  */
    /* JADX WARN: Code duplicated, block: B:217:0x0523  */
    /* JADX WARN: Code duplicated, block: B:219:0x0526  */
    /* JADX WARN: Code duplicated, block: B:222:0x052e  */
    /* JADX WARN: Code duplicated, block: B:225:0x0549  */
    /* JADX WARN: Code duplicated, block: B:227:0x0551  */
    /* JADX WARN: Code duplicated, block: B:229:0x056a  */
    /* JADX WARN: Code duplicated, block: B:230:0x056f  */
    /* JADX WARN: Code duplicated, block: B:232:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:234:0x05c2  */
    /* JADX WARN: Code duplicated, block: B:235:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:238:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:243:0x061d A[LOOP:9: B:241:0x0617->B:243:0x061d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:247:0x0648 A[LOOP:10: B:245:0x0642->B:247:0x0648, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:251:0x066b  */
    /* JADX WARN: Code duplicated, block: B:256:0x0690  */
    /* JADX WARN: Code duplicated, block: B:258:0x0698  */
    /* JADX WARN: Code duplicated, block: B:260:0x06b1  */
    /* JADX WARN: Code duplicated, block: B:261:0x06b6  */
    /* JADX WARN: Code duplicated, block: B:263:0x06de  */
    /* JADX WARN: Code duplicated, block: B:265:0x06fb  */
    /* JADX WARN: Code duplicated, block: B:266:0x0700  */
    /* JADX WARN: Code duplicated, block: B:27:0x004b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:296:0x05fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0052  */
    /* JADX WARN: Code duplicated, block: B:300:0x0678 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x0665 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0266  */
    public final void g(@Nullable IPlayable iPlayable) {
        AudioQuality globalAudioQuality;
        Track track;
        IPlayingService iPlayingService;
        AudioQuality audioQuality;
        List<Option<AudioQuality>> listEmptyList;
        List arrayList;
        Iterator<T> it;
        String label;
        Object next;
        ArrayList arrayList2;
        AudioQuality audioQuality2;
        ArrayList arrayList3;
        Iterator it2;
        ArrayList arrayList4;
        Iterator it3;
        ArrayList arrayList5;
        Iterator it4;
        ArrayList arrayList6;
        HostLogger hostLogger;
        String tag;
        LazyLogger lazyLogger;
        String playableId;
        String playableId2;
        Object next2;
        AudioQuality value;
        boolean z11;
        IPlayingService iPlayingService2;
        AudioQuality audioQualityResolvePlayableAudioQuality;
        boolean z12;
        HostLogger hostLogger2;
        String tag2;
        Set set;
        LazyLogger lazyLogger2;
        Iterator it5;
        boolean z13;
        String playableId3;
        String playableId4;
        List<AudioQuality> listC;
        Option option;
        IAudioQualityConfig audioQualityConfig;
        AudioQuality audioQualityH;
        ChangeQuickRedirect changeQuickRedirect = f123471e;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) iPlayable, (Object) this, changeQuickRedirect, false, 39164).isSupported) {
            Track track2 = iPlayable != null ? PlayableExtKt.getTrack(iPlayable) : null;
            PlaySessionState playSessionSate = iPlayable != null ? iPlayable.getPlaySessionSate() : null;
            Quality f185890b = playSessionSate != null ? playSessionSate.getF185890b() : null;
            AudioQuality audioQualityI = (f185890b == null || (audioQualityH = QualityExtKt.h(f185890b)) == null) ? null : QualityExtKt.i(audioQualityH);
            IPlayingService playingService = IPlayingServiceKt.getPlayingService();
            if (track2 != null) {
                globalAudioQuality = playingService != null ? playingService.getSelectAudioQuality(track2) : null;
                if (globalAudioQuality == null) {
                    if (playingService != null) {
                        globalAudioQuality = playingService.getGlobalAudioQuality();
                    } else {
                        globalAudioQuality = null;
                    }
                }
            } else if (playingService != null) {
                globalAudioQuality = playingService.getGlobalAudioQuality();
            } else {
                globalAudioQuality = null;
            }
            AudioQuality audioQualityA = f123469c.a(audioQualityI, globalAudioQuality);
            HostLogger hostLogger3 = f123470d;
            String tag3 = hostLogger3.getTag();
            LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
            if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                iPlayingService = playingService;
                track = track2;
                if (lazyLogger3.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger3.buildTag(tag3);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(hostLogger3.getHostName());
                    sb2.append("-> ");
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append("loadQualityList(), playable=");
                    sb3.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb3.append(", playableIdentity=");
                    sb3.append(iPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayable)) : null);
                    sb3.append(", sessionIdentity=");
                    sb3.append(playSessionSate != null ? Integer.valueOf(System.identityHashCode(playSessionSate)) : null);
                    sb3.append(", thread=");
                    sb3.append(ThreadMethodProxy.currentThread().getName());
                    sb3.append(", contentTargetQuality=");
                    sb3.append(f185890b);
                    sb3.append(", displayPlayQuality=");
                    sb3.append(audioQualityI);
                    sb3.append(", candidateAudioQuality=");
                    sb3.append(globalAudioQuality);
                    sb3.append(", selectQuality=");
                    audioQuality = audioQualityA;
                    sb3.append(audioQuality);
                    sb2.append(sb3.toString());
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(hostLogger3.getHostName());
                    sb4.append("-> ");
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("loadQualityList(), playable=");
                    sb5.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb5.append(", playableIdentity=");
                    sb5.append(iPlayable != null ? Integer.valueOf(System.identityHashCode(iPlayable)) : null);
                    sb5.append(", sessionIdentity=");
                    sb5.append(playSessionSate != null ? Integer.valueOf(System.identityHashCode(playSessionSate)) : null);
                    sb5.append(", thread=");
                    sb5.append(ThreadMethodProxy.currentThread().getName());
                    sb5.append(", contentTargetQuality=");
                    sb5.append(f185890b);
                    sb5.append(", displayPlayQuality=");
                    sb5.append(audioQualityI);
                    sb5.append(", candidateAudioQuality=");
                    sb5.append(globalAudioQuality);
                    sb5.append(", selectQuality=");
                    audioQuality = audioQualityA;
                    sb5.append(audioQuality);
                    sb4.append(sb5.toString());
                    lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag3, sb4.toString()));
                }
            } else {
                track = track2;
                iPlayingService = playingService;
                audioQuality = audioQualityA;
            }
            IPlayingService playingService2 = IPlayingServiceKt.getPlayingService();
            if (playingService2 == null || (audioQualityConfig = playingService2.getAudioQualityConfig()) == null || (listEmptyList = audioQualityConfig.candidates()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator<T> it6 = listEmptyList.iterator();
            while (it6.hasNext()) {
                arrayList7.add((AudioQuality) ((Option) it6.next()).getValue());
            }
            if (track == null || (listC = QualityExtKt.c(track)) == null) {
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                it = listEmptyList.iterator();
                while (it.hasNext()) {
                    Option option2 = (Option) it.next();
                    if (audioQuality != null) {
                        label = audioQuality.getLabel();
                    } else {
                        label = null;
                    }
                    arrayList.add(new PlayerQualityHolderData(option2, Intrinsics.areEqual(label, ((AudioQuality) option2.getValue()).getLabel())));
                }
            } else {
                ArrayList<AudioQuality> arrayList8 = new ArrayList();
                for (Object obj : listC) {
                    if (arrayList7.contains((AudioQuality) obj)) {
                        arrayList8.add(obj);
                    }
                }
                ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
                for (AudioQuality audioQuality3 : arrayList8) {
                    Iterator<T> it7 = listEmptyList.iterator();
                    do {
                        if (!it7.hasNext()) {
                            throw new NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                        option = (Option) it7.next();
                    } while (!Intrinsics.areEqual(option.getValue(), audioQuality3));
                    arrayList9.add(new PlayerQualityHolderData(option, Intrinsics.areEqual(audioQuality != null ? audioQuality.getLabel() : null, audioQuality3.getLabel())));
                }
                arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList9);
                if (arrayList == null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
                    it = listEmptyList.iterator();
                    while (it.hasNext()) {
                        Option option3 = (Option) it.next();
                        if (audioQuality != null) {
                            label = audioQuality.getLabel();
                        } else {
                            label = null;
                        }
                        arrayList.add(new PlayerQualityHolderData(option3, Intrinsics.areEqual(label, ((AudioQuality) option3.getValue()).getLabel())));
                    }
                }
            }
            ArrayList arrayList10 = new ArrayList();
            Iterator it8 = arrayList.iterator();
            do {
                if (!it8.hasNext()) {
                    next = null;
                    break;
                }
                next = it8.next();
            } while (!Intrinsics.areEqual(((PlayerQualityHolderData) next).a().getValue(), AudioQuality.INSTANCE.a()));
            PlayerQualityHolderData playerQualityHolderData = (PlayerQualityHolderData) next;
            if (playerQualityHolderData != null) {
                arrayList10.add(playerQualityHolderData);
            }
            ArrayList arrayList11 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (true ^ Intrinsics.areEqual(((PlayerQualityHolderData) obj2).a().getValue(), AudioQuality.INSTANCE.a())) {
                    arrayList11.add(obj2);
                }
            }
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.reversed(arrayList11));
            if (SpatialQualityConfig.f177253a.Q() == 1) {
                Iterator it9 = mutableList.iterator();
                int i11 = 0;
                while (true) {
                    if (!it9.hasNext()) {
                        i11 = -1;
                        break;
                    } else if (Intrinsics.areEqual(((PlayerQualityHolderData) it9.next()).a().getValue(), AudioQuality.INSTANCE.g())) {
                        break;
                    } else {
                        i11++;
                    }
                }
                Iterator it10 = mutableList.iterator();
                int i12 = 0;
                while (true) {
                    if (!it10.hasNext()) {
                        i12 = -1;
                        break;
                    } else if (Intrinsics.areEqual(((PlayerQualityHolderData) it10.next()).a().getValue(), AudioQuality.INSTANCE.d())) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i11 != -1 && i12 != -1 && i11 > i12) {
                    mutableList.add(i12, (PlayerQualityHolderData) mutableList.remove(i11));
                }
            }
            arrayList10.addAll(mutableList);
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
            List<AudioQuality> listA = audioQualityTrialN != null ? audioQualityTrialN.a() : null;
            if (listA == null) {
                listA = CollectionsKt__CollectionsKt.emptyList();
            }
            if (listA.isEmpty()) {
                listA = CollectionsKt__CollectionsKt.listOfNotNull(audioQualityTrialN != null ? audioQualityTrialN.getF124534g() : null);
            }
            Set set2 = CollectionsKt___CollectionsKt.toSet(listA);
            AudioQuality audioQualityH2 = f185890b != null ? QualityExtKt.h(f185890b) : null;
            boolean zIsTrue = BooleanExtKt.isTrue(audioQualityTrialN != null ? Boolean.valueOf(BizEntitlementExtKt.d(audioQualityTrialN)) : null);
            HostLogger hostLogger4 = f123470d;
            String tag4 = hostLogger4.getTag();
            LazyLogger lazyLogger4 = LazyLogger.INSTANCE;
            if (lazyLogger4.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                arrayList2 = arrayList10;
                if (lazyLogger4.ensureLoggerInited()) {
                    AudioQuality audioQuality4 = audioQualityH2;
                    String strBuildTag2 = lazyLogger4.buildTag(tag4);
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(hostLogger4.getHostName());
                    sb6.append("-> ");
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append("filterTrialQuality(), start, playable=");
                    sb7.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb7.append(", trialKey=");
                    sb7.append(audioQualityTrialN != null ? audioQualityTrialN.getF124536i() : null);
                    sb7.append(", trialStatus=");
                    sb7.append(audioQualityTrialN != null ? audioQualityTrialN.getF124529b() : null);
                    sb7.append(", trialInUse=");
                    sb7.append(zIsTrue);
                    sb7.append(", activeTrialQualities=");
                    sb7.append(set2);
                    sb7.append(", contentTargetQuality=");
                    sb7.append(f185890b);
                    sb7.append(", effectiveContentQuality=");
                    audioQuality2 = audioQuality4;
                    sb7.append(audioQuality2);
                    sb6.append(sb7.toString());
                    ALog.i(strBuildTag2, sb6.toString());
                } else {
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(hostLogger4.getHostName());
                    sb8.append("-> ");
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append("filterTrialQuality(), start, playable=");
                    sb9.append(iPlayable != null ? iPlayable.getPlayableId() : null);
                    sb9.append(", trialKey=");
                    sb9.append(audioQualityTrialN != null ? audioQualityTrialN.getF124536i() : null);
                    sb9.append(", trialStatus=");
                    sb9.append(audioQualityTrialN != null ? audioQualityTrialN.getF124529b() : null);
                    sb9.append(", trialInUse=");
                    sb9.append(zIsTrue);
                    sb9.append(", activeTrialQualities=");
                    sb9.append(set2);
                    sb9.append(", contentTargetQuality=");
                    sb9.append(f185890b);
                    sb9.append(", effectiveContentQuality=");
                    sb9.append(audioQualityH2);
                    sb8.append(sb9.toString());
                    lazyLogger4.addPendingLogCommand(new InfoLogCommand(tag4, sb8.toString()));
                }
                arrayList3 = new ArrayList();
                it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    next2 = it2.next();
                    value = ((PlayerQualityHolderData) next2).a().getValue();
                    if (!zIsTrue && set2.contains(value)) {
                        if (f(value) && !Intrinsics.areEqual(audioQuality2, value)) {
                            z11 = true;
                        }
                        if (z11) {
                            iPlayingService2 = iPlayingService;
                            if (iPlayingService != null) {
                                audioQualityResolvePlayableAudioQuality = iPlayingService2.resolvePlayableAudioQuality(iPlayable, value);
                            } else {
                                audioQualityResolvePlayableAudioQuality = null;
                            }
                            if (audioQualityResolvePlayableAudioQuality != null || Intrinsics.areEqual(audioQualityResolvePlayableAudioQuality, value)) {
                                z12 = false;
                            } else {
                                z12 = true;
                            }
                            hostLogger2 = f123470d;
                            tag2 = hostLogger2.getTag();
                            set = set2;
                            lazyLogger2 = LazyLogger.INSTANCE;
                            it5 = it2;
                            z13 = zIsTrue;
                            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                                if (lazyLogger2.ensureLoggerInited()) {
                                    String strBuildTag3 = lazyLogger2.buildTag(tag2);
                                    StringBuilder sb10 = new StringBuilder();
                                    sb10.append(hostLogger2.getHostName());
                                    sb10.append("-> ");
                                    StringBuilder sb11 = new StringBuilder();
                                    sb11.append("filterTrialQuality(), resolve, playable=");
                                    if (iPlayable != null) {
                                        playableId3 = iPlayable.getPlayableId();
                                    } else {
                                        playableId3 = null;
                                    }
                                    sb11.append(playableId3);
                                    sb11.append(", quality=");
                                    sb11.append(value);
                                    sb11.append(", effectiveContentQuality=");
                                    sb11.append(audioQuality2);
                                    sb11.append(", resolvedQuality=");
                                    sb11.append(audioQualityResolvePlayableAudioQuality);
                                    sb11.append(", shouldHide=");
                                    sb11.append(z12);
                                    sb10.append(sb11.toString());
                                    ALog.i(strBuildTag3, sb10.toString());
                                } else {
                                    StringBuilder sb12 = new StringBuilder();
                                    sb12.append(hostLogger2.getHostName());
                                    sb12.append("-> ");
                                    StringBuilder sb13 = new StringBuilder();
                                    sb13.append("filterTrialQuality(), resolve, playable=");
                                    if (iPlayable != null) {
                                        playableId4 = iPlayable.getPlayableId();
                                    } else {
                                        playableId4 = null;
                                    }
                                    sb13.append(playableId4);
                                    sb13.append(", quality=");
                                    sb13.append(value);
                                    sb13.append(", effectiveContentQuality=");
                                    sb13.append(audioQuality2);
                                    sb13.append(", resolvedQuality=");
                                    sb13.append(audioQualityResolvePlayableAudioQuality);
                                    sb13.append(", shouldHide=");
                                    sb13.append(z12);
                                    sb12.append(sb13.toString());
                                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb12.toString()));
                                }
                            }
                        } else {
                            it5 = it2;
                            z13 = zIsTrue;
                            iPlayingService2 = iPlayingService;
                            z12 = false;
                            set = set2;
                        }
                        if (!z12) {
                            arrayList3.add(next2);
                        }
                        set2 = set;
                        it2 = it5;
                        zIsTrue = z13;
                        iPlayingService = iPlayingService2;
                    }
                    if (z11) {
                        it5 = it2;
                        z13 = zIsTrue;
                        iPlayingService2 = iPlayingService;
                        z12 = false;
                        set = set2;
                    } else {
                        iPlayingService2 = iPlayingService;
                        if (iPlayingService != null) {
                            audioQualityResolvePlayableAudioQuality = iPlayingService2.resolvePlayableAudioQuality(iPlayable, value);
                        } else {
                            audioQualityResolvePlayableAudioQuality = null;
                        }
                        if (audioQualityResolvePlayableAudioQuality != null) {
                            z12 = false;
                        } else {
                            z12 = false;
                        }
                        hostLogger2 = f123470d;
                        tag2 = hostLogger2.getTag();
                        set = set2;
                        lazyLogger2 = LazyLogger.INSTANCE;
                        it5 = it2;
                        z13 = zIsTrue;
                        if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                            if (lazyLogger2.ensureLoggerInited()) {
                                StringBuilder sb14 = new StringBuilder();
                                sb14.append(hostLogger2.getHostName());
                                sb14.append("-> ");
                                StringBuilder sb15 = new StringBuilder();
                                sb15.append("filterTrialQuality(), resolve, playable=");
                                if (iPlayable != null) {
                                    playableId4 = iPlayable.getPlayableId();
                                } else {
                                    playableId4 = null;
                                }
                                sb15.append(playableId4);
                                sb15.append(", quality=");
                                sb15.append(value);
                                sb15.append(", effectiveContentQuality=");
                                sb15.append(audioQuality2);
                                sb15.append(", resolvedQuality=");
                                sb15.append(audioQualityResolvePlayableAudioQuality);
                                sb15.append(", shouldHide=");
                                sb15.append(z12);
                                sb14.append(sb15.toString());
                                lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb14.toString()));
                            } else {
                                String strBuildTag4 = lazyLogger2.buildTag(tag2);
                                StringBuilder sb16 = new StringBuilder();
                                sb16.append(hostLogger2.getHostName());
                                sb16.append("-> ");
                                StringBuilder sb17 = new StringBuilder();
                                sb17.append("filterTrialQuality(), resolve, playable=");
                                if (iPlayable != null) {
                                    playableId3 = iPlayable.getPlayableId();
                                } else {
                                    playableId3 = null;
                                }
                                sb17.append(playableId3);
                                sb17.append(", quality=");
                                sb17.append(value);
                                sb17.append(", effectiveContentQuality=");
                                sb17.append(audioQuality2);
                                sb17.append(", resolvedQuality=");
                                sb17.append(audioQualityResolvePlayableAudioQuality);
                                sb17.append(", shouldHide=");
                                sb17.append(z12);
                                sb16.append(sb17.toString());
                                ALog.i(strBuildTag4, sb16.toString());
                            }
                        }
                    }
                    if (!z12) {
                        arrayList3.add(next2);
                    }
                    set2 = set;
                    it2 = it5;
                    zIsTrue = z13;
                    iPlayingService = iPlayingService2;
                }
                arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    arrayList4.add(((PlayerQualityHolderData) it3.next()).a().getValue());
                }
                ArrayList arrayList12 = arrayList2;
                arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList12, 10));
                it4 = arrayList12.iterator();
                while (it4.hasNext()) {
                    arrayList5.add(((PlayerQualityHolderData) it4.next()).a().getValue());
                }
                arrayList6 = new ArrayList();
                for (Object obj3 : arrayList5) {
                    if (!arrayList4.contains((AudioQuality) obj3)) {
                        arrayList6.add(obj3);
                    }
                }
                hostLogger = f123470d;
                tag = hostLogger.getTag();
                lazyLogger = LazyLogger.INSTANCE;
                if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        String strBuildTag5 = lazyLogger.buildTag(tag);
                        StringBuilder sb18 = new StringBuilder();
                        sb18.append(hostLogger.getHostName());
                        sb18.append("-> ");
                        StringBuilder sb19 = new StringBuilder();
                        sb19.append("filterTrialQuality(), result, playable=");
                        if (iPlayable != null) {
                            playableId = iPlayable.getPlayableId();
                        } else {
                            playableId = null;
                        }
                        sb19.append(playableId);
                        sb19.append(", visibleQualities=");
                        sb19.append(arrayList4);
                        sb19.append(", hiddenQualities=");
                        sb19.append(arrayList6);
                        sb18.append(sb19.toString());
                        ALog.i(strBuildTag5, sb18.toString());
                    } else {
                        StringBuilder sb20 = new StringBuilder();
                        sb20.append(hostLogger.getHostName());
                        sb20.append("-> ");
                        StringBuilder sb21 = new StringBuilder();
                        sb21.append("filterTrialQuality(), result, playable=");
                        if (iPlayable != null) {
                            playableId2 = iPlayable.getPlayableId();
                        } else {
                            playableId2 = null;
                        }
                        sb21.append(playableId2);
                        sb21.append(", visibleQualities=");
                        sb21.append(arrayList4);
                        sb21.append(", hiddenQualities=");
                        sb21.append(arrayList6);
                        sb20.append(sb21.toString());
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb20.toString()));
                    }
                }
                this.f123472a.postValue(arrayList3);
            }
            arrayList2 = arrayList10;
            audioQuality2 = audioQualityH2;
            arrayList3 = new ArrayList();
            it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                next2 = it2.next();
                value = ((PlayerQualityHolderData) next2).a().getValue();
                z11 = !zIsTrue ? false : false;
                if (z11) {
                    it5 = it2;
                    z13 = zIsTrue;
                    iPlayingService2 = iPlayingService;
                    z12 = false;
                    set = set2;
                } else {
                    iPlayingService2 = iPlayingService;
                    if (iPlayingService != null) {
                        audioQualityResolvePlayableAudioQuality = iPlayingService2.resolvePlayableAudioQuality(iPlayable, value);
                    } else {
                        audioQualityResolvePlayableAudioQuality = null;
                    }
                    if (audioQualityResolvePlayableAudioQuality != null) {
                        z12 = false;
                    } else {
                        z12 = false;
                    }
                    hostLogger2 = f123470d;
                    tag2 = hostLogger2.getTag();
                    set = set2;
                    lazyLogger2 = LazyLogger.INSTANCE;
                    it5 = it2;
                    z13 = zIsTrue;
                    if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                        if (lazyLogger2.ensureLoggerInited()) {
                            StringBuilder sb110 = new StringBuilder();
                            sb110.append(hostLogger2.getHostName());
                            sb110.append("-> ");
                            StringBuilder sb111 = new StringBuilder();
                            sb111.append("filterTrialQuality(), resolve, playable=");
                            if (iPlayable != null) {
                                playableId4 = iPlayable.getPlayableId();
                            } else {
                                playableId4 = null;
                            }
                            sb111.append(playableId4);
                            sb111.append(", quality=");
                            sb111.append(value);
                            sb111.append(", effectiveContentQuality=");
                            sb111.append(audioQuality2);
                            sb111.append(", resolvedQuality=");
                            sb111.append(audioQualityResolvePlayableAudioQuality);
                            sb111.append(", shouldHide=");
                            sb111.append(z12);
                            sb110.append(sb111.toString());
                            lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb110.toString()));
                        } else {
                            String strBuildTag6 = lazyLogger2.buildTag(tag2);
                            StringBuilder sb112 = new StringBuilder();
                            sb112.append(hostLogger2.getHostName());
                            sb112.append("-> ");
                            StringBuilder sb113 = new StringBuilder();
                            sb113.append("filterTrialQuality(), resolve, playable=");
                            if (iPlayable != null) {
                                playableId3 = iPlayable.getPlayableId();
                            } else {
                                playableId3 = null;
                            }
                            sb113.append(playableId3);
                            sb113.append(", quality=");
                            sb113.append(value);
                            sb113.append(", effectiveContentQuality=");
                            sb113.append(audioQuality2);
                            sb113.append(", resolvedQuality=");
                            sb113.append(audioQualityResolvePlayableAudioQuality);
                            sb113.append(", shouldHide=");
                            sb113.append(z12);
                            sb112.append(sb113.toString());
                            ALog.i(strBuildTag6, sb112.toString());
                        }
                    }
                }
                if (!z12) {
                    arrayList3.add(next2);
                }
                set2 = set;
                it2 = it5;
                zIsTrue = z13;
                iPlayingService = iPlayingService2;
            }
            arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(((PlayerQualityHolderData) it3.next()).a().getValue());
            }
            ArrayList arrayList13 = arrayList2;
            arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList13, 10));
            it4 = arrayList13.iterator();
            while (it4.hasNext()) {
                arrayList5.add(((PlayerQualityHolderData) it4.next()).a().getValue());
            }
            arrayList6 = new ArrayList();
            while (r4.hasNext()) {
                if (!arrayList4.contains((AudioQuality) obj3)) {
                    arrayList6.add(obj3);
                }
            }
            hostLogger = f123470d;
            tag = hostLogger.getTag();
            lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    StringBuilder sb22 = new StringBuilder();
                    sb22.append(hostLogger.getHostName());
                    sb22.append("-> ");
                    StringBuilder sb23 = new StringBuilder();
                    sb23.append("filterTrialQuality(), result, playable=");
                    if (iPlayable != null) {
                        playableId2 = iPlayable.getPlayableId();
                    } else {
                        playableId2 = null;
                    }
                    sb23.append(playableId2);
                    sb23.append(", visibleQualities=");
                    sb23.append(arrayList4);
                    sb23.append(", hiddenQualities=");
                    sb23.append(arrayList6);
                    sb22.append(sb23.toString());
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb22.toString()));
                } else {
                    String strBuildTag7 = lazyLogger.buildTag(tag);
                    StringBuilder sb114 = new StringBuilder();
                    sb114.append(hostLogger.getHostName());
                    sb114.append("-> ");
                    StringBuilder sb115 = new StringBuilder();
                    sb115.append("filterTrialQuality(), result, playable=");
                    if (iPlayable != null) {
                        playableId = iPlayable.getPlayableId();
                    } else {
                        playableId = null;
                    }
                    sb115.append(playableId);
                    sb115.append(", visibleQualities=");
                    sb115.append(arrayList4);
                    sb115.append(", hiddenQualities=");
                    sb115.append(arrayList6);
                    sb114.append(sb115.toString());
                    ALog.i(strBuildTag7, sb114.toString());
                }
            }
            this.f123472a.postValue(arrayList3);
        }
    }

    private final boolean f(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123471e;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) this, changeQuickRedirect, false, 39160);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        return (audioQuality != null ? audioQuality.getLabel() : null) != null && QualityTrialConfig.f123879a.F().contains(audioQuality.getLabel());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004b  */
    public final void c(@NotNull List<PlayerQualityHolderData> list) {
        List<AudioQuality> listC;
        String str;
        LazyLogger lazyLogger;
        boolean z11;
        StringBuilder sb2;
        String strJoinToString$default;
        LazyLogger lazyLogger2;
        MixedAudioTrial mixedAudioTrialF;
        ChangeQuickRedirect changeQuickRedirect = f123471e;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) list, (Object) this, changeQuickRedirect, false, 39162).isSupported) {
            IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
            boolean zIsTrue = BooleanExtKt.isTrue(iAudioTrailCenterB != null ? Boolean.valueOf(IAudioTrailCenter.DefaultImpls.a(iAudioTrailCenterB, 3, null, 2, null)) : null);
            if (zIsTrue) {
                IAudioTrailCenter iAudioTrailCenterB2 = IEntitlementServiceKt.b();
                if (iAudioTrailCenterB2 == null || (mixedAudioTrialF = IAudioTrailCenter.DefaultImpls.f(iAudioTrailCenterB2, null, 1, null)) == null) {
                    listC = null;
                } else {
                    listC = mixedAudioTrialF.d();
                }
            } else {
                IAudioTrailCenter iAudioTrailCenterB3 = IEntitlementServiceKt.b();
                if (iAudioTrailCenterB3 != null) {
                    listC = IAudioTrailCenter.DefaultImpls.c(iAudioTrailCenterB3, null, 1, null);
                } else {
                    listC = null;
                }
            }
            HostLogger hostLogger = f123470d;
            String tag = hostLogger.getTag();
            LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
            LazyLogger.LogLevel mLogLevel = lazyLogger3.getMLogLevel();
            LazyLogger.LogLevel logLevel = LazyLogger.LogLevel.INFO;
            if (mLogLevel.compareTo(logLevel) <= 0) {
                boolean zEnsureLoggerInited = lazyLogger3.ensureLoggerInited();
                String str2 = LiveVrEffectInfo.STREAM_FORMAT_LITE_MODE_6DOF_OFF_MIXED;
                if (zEnsureLoggerInited) {
                    String strJoinToString$default2 = null;
                    lazyLogger = lazyLogger3;
                    String strBuildTag = lazyLogger.buildTag(tag);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(hostLogger.getHostName());
                    str = "-> ";
                    sb3.append(str);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append("getCanJoinActivityQualityList(), activityType=");
                    if (!zIsTrue) {
                        str2 = GearStrategyConsts.EV_QUALITY;
                    }
                    sb4.append(str2);
                    sb4.append(", activityQuality=");
                    if (listC != null) {
                        strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listC, null, null, null, 0, null, new Function1() { // from class: nb.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PlayerQualityVM.d((AudioQuality) obj);
                            }
                        }, 31, null);
                        sb2 = sb4;
                    } else {
                        sb2 = sb4;
                    }
                    sb2.append(strJoinToString$default2);
                    sb3.append(sb2.toString());
                    ALog.i(strBuildTag, sb3.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append("getCanJoinActivityQualityList(), activityType=");
                    if (!zIsTrue) {
                        str2 = GearStrategyConsts.EV_QUALITY;
                    }
                    sb5.append(str2);
                    sb5.append(", activityQuality=");
                    if (listC != null) {
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listC, null, null, null, 0, null, new Function1() { // from class: nb.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PlayerQualityVM.d((AudioQuality) obj);
                            }
                        }, 31, null);
                        lazyLogger2 = lazyLogger3;
                    } else {
                        strJoinToString$default = null;
                        lazyLogger2 = lazyLogger3;
                    }
                    sb5.append(strJoinToString$default);
                    r7.append(sb5.toString());
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag, hostLogger.getHostName() + "-> "));
                    lazyLogger = lazyLogger2;
                    str = "-> ";
                }
            } else {
                str = "-> ";
                lazyLogger = lazyLogger3;
            }
            if (listC == null || listC.isEmpty()) {
                String tag2 = hostLogger.getTag();
                if (lazyLogger.getMLogLevel().compareTo(logLevel) <= 0) {
                    if (lazyLogger.ensureLoggerInited()) {
                        ALog.i(lazyLogger.buildTag(tag2), hostLogger.getHostName() + str + "getCanJoinActivityQualityList(), activityQuality is null or empty");
                    } else {
                        lazyLogger.addPendingLogCommand(new InfoLogCommand(tag2, hostLogger.getHostName() + str + "getCanJoinActivityQualityList(), activityQuality is null or empty"));
                    }
                }
                this.f123473b.postValue(CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((PlayerQualityHolderData) it.next()).a().getValue());
            }
            if (!(listC instanceof Collection) || !listC.isEmpty()) {
                Iterator<T> it2 = listC.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = false;
                        break;
                    } else if (arrayList.contains((AudioQuality) it2.next())) {
                        z11 = true;
                        break;
                    }
                }
            } else {
                z11 = false;
                break;
            }
            if (z11) {
                this.f123473b.postValue(listC);
                return;
            }
            HostLogger hostLogger2 = f123470d;
            String tag3 = hostLogger2.getTag();
            LazyLogger lazyLogger4 = LazyLogger.INSTANCE;
            if (lazyLogger4.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger4.ensureLoggerInited()) {
                    ALog.i(lazyLogger4.buildTag(tag3), hostLogger2.getHostName() + str + "getCanJoinActivityQualityList(), activity quality not in quality list");
                } else {
                    lazyLogger4.addPendingLogCommand(new InfoLogCommand(tag3, hostLogger2.getHostName() + str + "getCanJoinActivityQualityList(), activity quality not in quality list"));
                }
            }
            this.f123473b.postValue(CollectionsKt__CollectionsKt.emptyList());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123471e;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy((Object) audioQuality, (Object) null, changeQuickRedirect, true, 39161);
            if (patchProxyResultProxy.isSupported) {
                return (CharSequence) patchProxyResultProxy.result;
            }
        }
        return audioQuality.getLabel();
    }

    public final void h(@NotNull List<PlayerQualityHolderData> list, @NotNull AudioQuality audioQuality) {
        ChangeQuickRedirect changeQuickRedirect = f123471e;
        if (changeQuickRedirect == null || !PatchProxy.proxy((Object) list, (Object) audioQuality, (Object) this, changeQuickRedirect, false, 39166).isSupported) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (PlayerQualityHolderData playerQualityHolderData : list) {
                arrayList.add(new PlayerQualityHolderData(playerQualityHolderData.a(), Intrinsics.areEqual(playerQualityHolderData.a().getValue(), audioQuality)));
            }
            this.f123472a.postValue(arrayList);
        }
    }
}
