package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class e1 {
    public Sdk.SDKMetric.SDKMetricType a;
    public String b;

    public e1(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        sDKMetricType.getClass();
        this.a = sDKMetricType;
    }

    public final void a(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        sDKMetricType.getClass();
        this.a = sDKMetricType;
    }

    public final Sdk.SDKMetric.SDKMetricType b() {
        return this.a;
    }

    public final String a() {
        return this.b;
    }

    public final void a(String str) {
        this.b = str;
    }
}
