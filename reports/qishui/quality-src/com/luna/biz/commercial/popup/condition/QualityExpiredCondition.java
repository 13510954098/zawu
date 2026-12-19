package com.luna.biz.commercial.popup.condition;

import com.bytedance.hotfix.PatchProxy;
import com.bytedance.hotfix.PatchProxyResult;
import com.bytedance.hotfix.base.ChangeQuickRedirect;
import com.luna.biz.commercial.popup.PopupCondition;
import com.luna.biz.entitlement.IEntitlementServiceKt;
import com.luna.biz.entitlement.spi.AudioQualityTrial;
import com.luna.biz.entitlement.spi.IAudioTrailCenter;
import com.luna.common.arch.ab.popup.PopupPerformanceOptConfig;
import com.luna.common.arch.net.ServerTimeSynchronizer;
import com.luna.common.logger.HostLogger;
import com.luna.common.logger.LazyLogger;
import com.luna.common.logger.command.InfoLogCommand;
import com.luna.common.util.DateUtilKt;
import com.ss.android.agilelogger.ALog;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\t\u001a\u00020\u0007H\u0016¨\u0006\n"}, d2 = {"Lcom/luna/biz/commercial/popup/condition/QualityExpiredCondition;", "Lcom/luna/biz/commercial/popup/PopupCondition;", "<init>", "()V", "description", "", "isAllow", "", "isAllowLegacy", "isReport", "biz-commercial-facade-impl_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nQualityExpiredCondition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 QualityExpiredCondition.kt\ncom/luna/biz/commercial/popup/condition/QualityExpiredCondition\n+ 2 HostLogger.kt\ncom/luna/common/logger/HostLogger\n+ 3 LazyLogger.kt\ncom/luna/common/logger/LazyLogger\n*L\n1#1,94:1\n29#2:95\n30#2:104\n29#2:105\n30#2:114\n29#2:115\n30#2:124\n29#2:125\n30#2:134\n29#2:135\n30#2:144\n181#3,8:96\n181#3,8:106\n181#3,8:116\n181#3,8:126\n181#3,8:136\n*S KotlinDebug\n*F\n+ 1 QualityExpiredCondition.kt\ncom/luna/biz/commercial/popup/condition/QualityExpiredCondition\n*L\n23#1:95\n23#1:104\n28#1:105\n28#1:114\n35#1:115\n35#1:124\n39#1:125\n39#1:134\n54#1:135\n54#1:144\n23#1:96,8\n28#1:106,8\n35#1:116,8\n39#1:126,8\n54#1:136,8\n*E\n"})
public final class QualityExpiredCondition extends PopupCondition {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ChangeQuickRedirect f120760a;

    @Override // com.luna.biz.commercial.popup.PopupCondition
    @NotNull
    public String description() {
        return "音质限免过期弹窗展示条件";
    }

    @Override // com.luna.biz.commercial.popup.PopupCondition
    public boolean isReport() {
        return true;
    }

    public QualityExpiredCondition() {
        ChangeQuickRedirect changeQuickRedirect = f120760a;
        if (changeQuickRedirect != null) {
            boolean z11 = PatchProxy.proxy(this, changeQuickRedirect, false, 33138).isSupported;
        }
    }

    @Override // com.luna.biz.commercial.popup.PopupCondition
    public boolean isAllow() {
        ChangeQuickRedirect changeQuickRedirect = f120760a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 33136);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        if (!PopupPerformanceOptConfig.f176693a.b()) {
            return b();
        }
        AudioQualityExpirePopupShowCountConfig audioQualityExpirePopupShowCountConfig = AudioQualityExpirePopupShowCountConfig.f120670a;
        boolean zExist = audioQualityExpirePopupShowCountConfig.exist();
        if (!zExist) {
            HostLogger logger = getLogger();
            String tag = logger.getTag();
            LazyLogger lazyLogger = LazyLogger.INSTANCE;
            if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger.ensureLoggerInited()) {
                    ALog.i(lazyLogger.buildTag(tag), logger.getHostName() + "-> isAllow(), no quality trial participation record");
                } else {
                    lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, logger.getHostName() + "-> isAllow(), no quality trial participation record"));
                }
            }
            return false;
        }
        int iIntValue = audioQualityExpirePopupShowCountConfig.value().intValue();
        if (iIntValue != 0) {
            HostLogger logger2 = getLogger();
            String tag2 = logger2.getTag();
            LazyLogger lazyLogger2 = LazyLogger.INSTANCE;
            if (lazyLogger2.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger2.ensureLoggerInited()) {
                    String strBuildTag = lazyLogger2.buildTag(tag2);
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(logger2.getHostName());
                    sb2.append("-> ");
                    sb2.append("isAllow(), quality expired popup already shown, localCount=" + iIntValue);
                    ALog.i(strBuildTag, sb2.toString());
                } else {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(logger2.getHostName());
                    sb3.append("-> ");
                    sb3.append("isAllow(), quality expired popup already shown, localCount=" + iIntValue);
                    lazyLogger2.addPendingLogCommand(new InfoLogCommand(tag2, sb3.toString()));
                }
            }
            return false;
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
        long f124531d = audioQualityTrialN != null ? audioQualityTrialN.getF124531d() : 0L;
        if (f124531d == 0) {
            HostLogger logger3 = getLogger();
            String tag3 = logger3.getTag();
            LazyLogger lazyLogger3 = LazyLogger.INSTANCE;
            if (lazyLogger3.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
                if (lazyLogger3.ensureLoggerInited()) {
                    String strBuildTag2 = lazyLogger3.buildTag(tag3);
                    StringBuilder sb4 = new StringBuilder();
                    sb4.append(logger3.getHostName());
                    sb4.append("-> ");
                    sb4.append("isAllow(), no quality trial expiry, current active quality trial=" + audioQualityTrialN);
                    ALog.i(strBuildTag2, sb4.toString());
                } else {
                    StringBuilder sb5 = new StringBuilder();
                    sb5.append(logger3.getHostName());
                    sb5.append("-> ");
                    sb5.append("isAllow(), no quality trial expiry, current active quality trial=" + audioQualityTrialN);
                    lazyLogger3.addPendingLogCommand(new InfoLogCommand(tag3, sb5.toString()));
                }
            }
            return false;
        }
        long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
        HostLogger logger4 = getLogger();
        String tag4 = logger4.getTag();
        LazyLogger lazyLogger4 = LazyLogger.INSTANCE;
        if (lazyLogger4.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger4.ensureLoggerInited()) {
                String strBuildTag3 = lazyLogger4.buildTag(tag4);
                StringBuilder sb6 = new StringBuilder();
                sb6.append(logger4.getHostName());
                sb6.append("-> ");
                sb6.append("isAllow(), current active quality trial = " + audioQualityTrialN + ", now =" + jN + ", activity expired time = " + f124531d + ", localCount=" + iIntValue + ", hasJoinedQualityTrial=" + zExist);
                ALog.i(strBuildTag3, sb6.toString());
            } else {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(logger4.getHostName());
                sb7.append("-> ");
                sb7.append("isAllow(), current active quality trial = " + audioQualityTrialN + ", now =" + jN + ", activity expired time = " + f124531d + ", localCount=" + iIntValue + ", hasJoinedQualityTrial=" + zExist);
                lazyLogger4.addPendingLogCommand(new InfoLogCommand(tag4, sb7.toString()));
            }
        }
        return jN != 0 && jN > f124531d;
    }

    private final boolean b() {
        ChangeQuickRedirect changeQuickRedirect = f120760a;
        if (changeQuickRedirect != null) {
            PatchProxyResult patchProxyResultProxy = PatchProxy.proxy(this, changeQuickRedirect, false, 33137);
            if (patchProxyResultProxy.isSupported) {
                return patchProxyResultProxy.resultZ;
            }
        }
        IAudioTrailCenter iAudioTrailCenterB = IEntitlementServiceKt.b();
        AudioQualityTrial audioQualityTrialN = iAudioTrailCenterB != null ? iAudioTrailCenterB.n() : null;
        AudioQualityExpirePopupShowCountConfig audioQualityExpirePopupShowCountConfig = AudioQualityExpirePopupShowCountConfig.f120670a;
        int iIntValue = audioQualityExpirePopupShowCountConfig.value().intValue();
        boolean zExist = audioQualityExpirePopupShowCountConfig.exist();
        long jN = DateUtilKt.n(ServerTimeSynchronizer.INSTANCE.getServerUTCMillis());
        long f124531d = audioQualityTrialN != null ? audioQualityTrialN.getF124531d() : 0L;
        HostLogger logger = getLogger();
        String tag = logger.getTag();
        LazyLogger lazyLogger = LazyLogger.INSTANCE;
        if (lazyLogger.getMLogLevel().compareTo(LazyLogger.LogLevel.INFO) <= 0) {
            if (lazyLogger.ensureLoggerInited()) {
                String strBuildTag = lazyLogger.buildTag(tag);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(logger.getHostName());
                sb2.append("-> ");
                sb2.append("isAllow(), current active quality trial = " + audioQualityTrialN + ", now =" + jN + ", activity expired time = " + f124531d + ", localCount=" + iIntValue + ", hasJoinedQualityTrial=" + zExist);
                ALog.i(strBuildTag, sb2.toString());
            } else {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(logger.getHostName());
                sb3.append("-> ");
                sb3.append("isAllow(), current active quality trial = " + audioQualityTrialN + ", now =" + jN + ", activity expired time = " + f124531d + ", localCount=" + iIntValue + ", hasJoinedQualityTrial=" + zExist);
                lazyLogger.addPendingLogCommand(new InfoLogCommand(tag, sb3.toString()));
            }
        }
        return zExist && iIntValue == 0 && f124531d != 0 && jN != 0 && jN > f124531d;
    }
}
