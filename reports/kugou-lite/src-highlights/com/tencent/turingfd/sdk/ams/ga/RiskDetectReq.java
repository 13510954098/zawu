package com.tencent.turingfd.sdk.ams.ga;

import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class RiskDetectReq extends Damson {

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Map<Integer, String> f142655a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f142656b = true;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f142657c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f142658d = 0;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f142659e = false;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public Map<String, String> f142660f = null;

        public RiskDetectReq build() {
            return new RiskDetectReq(this);
        }

        public Builder cache(boolean z11) {
            this.f142656b = z11;
            return this;
        }

        public Builder forceDowngrade() {
            this.f142659e = true;
            return this;
        }

        public Builder inputParam(Map<Integer, String> map) {
            this.f142655a = map;
            return this;
        }

        public Builder packTimeoutMillis(int i11) {
            this.f142658d = i11;
            return this;
        }

        public Builder reqTimeoutMillis(int i11) {
            this.f142657c = i11;
            return this;
        }

        public Builder sourceInfo(Map<String, String> map) {
            this.f142660f = map;
            return this;
        }
    }

    public RiskDetectReq(Builder builder) {
        Map unused = builder.f142655a;
        boolean unused2 = builder.f142656b;
        int unused3 = builder.f142657c;
        int unused4 = builder.f142658d;
        boolean unused5 = builder.f142659e;
        Map unused6 = builder.f142660f;
    }
}
