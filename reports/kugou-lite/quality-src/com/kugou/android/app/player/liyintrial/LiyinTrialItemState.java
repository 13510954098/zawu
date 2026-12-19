package com.kugou.android.app.player.liyintrial;

import com.tencent.kuikly.core.module.ReflectionModule;
import com.tencent.mtt.hippy.dom.node.NodeProps;
import com.tencent.qqmusic.sword.Constants;
import com.tencent.qqmusic.sword.SwordProxy;
import com.tencent.qqmusic.sword.SwordProxyResult;
import com.tencent.qqmusic.sword.SwordSwitches;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.kugou.android.app.player.liyintrial.b, reason: from toString */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJB\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tHÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001f\u001a\u0004\b\u001d\u0010 ¨\u0006!"}, d2 = {"Lcom/kugou/android/app/player/liyintrial/b;", "", "", "trying", "", "seconds", NodeProps.VISIBLE, "", "sessionKey", "", "trialValidSeconds", "<init>", "(ZIZLjava/lang/String;J)V", "a", "(ZIZLjava/lang/String;J)Lcom/kugou/android/app/player/liyintrial/b;", ReflectionModule.METHOD_TO_STRING, "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "e", "()Z", "b", "I", com.byazt.qam.c.f18382pr, Constants.REFLECT_FIELD_FLAG, "d", "Ljava/lang/String;", "J", "()J", "impl_youngMassif_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class LiyinTrialItemState {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean trying;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
    private final int seconds;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
    private final boolean visible;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
    @NotNull
    private final String sessionKey;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
    private final long trialValidSeconds;

    public LiyinTrialItemState() {
        this(false, 0, false, null, 0L, 31, null);
    }

    public static /* synthetic */ LiyinTrialItemState copy$default(LiyinTrialItemState liyinTrialItemState, boolean z11, int i11, boolean z12, String str, long j11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z11 = liyinTrialItemState.trying;
        }
        if ((i12 & 2) != 0) {
            i11 = liyinTrialItemState.seconds;
        }
        int i13 = i11;
        if ((i12 & 4) != 0) {
            z12 = liyinTrialItemState.visible;
        }
        boolean z13 = z12;
        if ((i12 & 8) != 0) {
            str = liyinTrialItemState.sessionKey;
        }
        String str2 = str;
        if ((i12 & 16) != 0) {
            j11 = liyinTrialItemState.trialValidSeconds;
        }
        return liyinTrialItemState.a(z11, i13, z13, str2, j11);
    }

    @NotNull
    public final LiyinTrialItemState a(boolean trying, int seconds, boolean visible, @NotNull String sessionKey, long trialValidSeconds) {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy5Arg = SwordProxy.proxy5Arg(Boolean.valueOf(trying), Integer.valueOf(seconds), Boolean.valueOf(visible), sessionKey, Long.valueOf(trialValidSeconds), this, 30696131721738L);
            if (swordProxyResultProxy5Arg.isSupported) {
                return (LiyinTrialItemState) swordProxyResultProxy5Arg.result;
            }
        }
        kotlin.jvm.internal.k.g(sessionKey, "sessionKey");
        return new LiyinTrialItemState(trying, seconds, visible, sessionKey, trialValidSeconds);
    }

    public final int b() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30657477015561L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Integer) swordProxyResultProxy0Arg.result).intValue();
            }
        }
        return this.seconds;
    }

    @NotNull
    public final String c() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30666066950155L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return (String) swordProxyResultProxy0Arg.result;
            }
        }
        return this.sessionKey;
    }

    public final long d() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30670361917452L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Long) swordProxyResultProxy0Arg.result).longValue();
            }
        }
        return this.trialValidSeconds;
    }

    public final boolean e() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30653182048264L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.trying;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LiyinTrialItemState)) {
            return false;
        }
        LiyinTrialItemState liyinTrialItemState = (LiyinTrialItemState) other;
        return this.trying == liyinTrialItemState.trying && this.seconds == liyinTrialItemState.seconds && this.visible == liyinTrialItemState.visible && kotlin.jvm.internal.k.b(this.sessionKey, liyinTrialItemState.sessionKey) && this.trialValidSeconds == liyinTrialItemState.trialValidSeconds;
    }

    public final boolean f() {
        if (SwordSwitches.switches1 != null) {
            SwordProxyResult swordProxyResultProxy0Arg = SwordProxy.proxy0Arg(this, 30661771982858L);
            if (swordProxyResultProxy0Arg.isSupported) {
                return ((Boolean) swordProxyResultProxy0Arg.result).booleanValue();
            }
        }
        return this.visible;
    }

    public int hashCode() {
        return (((((((t7.d.a(this.trying) * 31) + this.seconds) * 31) + t7.d.a(this.visible)) * 31) + this.sessionKey.hashCode()) * 31) + com.kugou.android.ai.entity.d.a(this.trialValidSeconds);
    }

    @NotNull
    public String toString() {
        return "LiyinTrialItemState(trying=" + this.trying + ", seconds=" + this.seconds + ", visible=" + this.visible + ", sessionKey=" + this.sessionKey + ", trialValidSeconds=" + this.trialValidSeconds + ")";
    }

    public LiyinTrialItemState(boolean z11, int i11, boolean z12, @NotNull String sessionKey, long j11) {
        kotlin.jvm.internal.k.g(sessionKey, "sessionKey");
        this.trying = z11;
        this.seconds = i11;
        this.visible = z12;
        this.sessionKey = sessionKey;
        this.trialValidSeconds = j11;
    }

    public /* synthetic */ LiyinTrialItemState(boolean z11, int i11, boolean z12, String str, long j11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? false : z11, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) == 0 ? z12 : false, (i12 & 8) != 0 ? "" : str, (i12 & 16) != 0 ? 0L : j11);
    }
}
