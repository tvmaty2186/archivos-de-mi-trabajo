package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class l2 extends e1 {
    public Long c;
    public Long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        sDKMetricType.getClass();
        sDKMetricType.getClass();
    }

    public final long c() {
        long jNanoTime = System.nanoTime();
        Long l = this.d;
        long jLongValue = l != null ? l.longValue() : jNanoTime;
        Long l2 = this.c;
        if (l2 != null) {
            jNanoTime = l2.longValue();
        }
        return (jLongValue - jNanoTime) / 1000000;
    }

    public void d() {
        this.d = Long.valueOf(System.nanoTime());
    }

    public void e() {
        this.c = Long.valueOf(System.nanoTime());
    }
}
