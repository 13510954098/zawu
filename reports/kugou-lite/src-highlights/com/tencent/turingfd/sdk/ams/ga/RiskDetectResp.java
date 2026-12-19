package com.tencent.turingfd.sdk.ams.ga;

/* JADX INFO: loaded from: classes2.dex */
public interface RiskDetectResp {
    String getDeviceToken();

    long getErrorCode();

    long getStagePackTimeMillis();

    long getStageReqTimeMillis();

    boolean isDowngrade();
}
