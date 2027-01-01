package com.bytedance.sdk.component.lt.ycx.dj.zb;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx {
    private int ycx;
    private int zb;

    public ycx(int i2, int i3, long j) {
        if (i3 < i2) {
            j2b.h("atMostBatchSendCount should meet a condition (atMostBatchSendCount >= maxCacheCount)");
            throw null;
        }
        this.ycx = i2;
        this.zb = i3;
    }

    public static ycx sya() {
        return new ycx(1, 100, 172800000L);
    }

    public static ycx ycx(int i2, int i3) {
        return new ycx(i2, i3, 172800000L);
    }

    public int zb() {
        return this.zb;
    }

    public int ycx() {
        return this.ycx;
    }
}
