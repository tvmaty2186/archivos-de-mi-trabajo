package com.facebook.common.time;

import defpackage.qx2;
import defpackage.ym6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class AwakeTimeSinceBootClock implements ym6 {

    @qx2
    private static final AwakeTimeSinceBootClock INSTANCE = new AwakeTimeSinceBootClock();

    private AwakeTimeSinceBootClock() {
    }

    @qx2
    public static AwakeTimeSinceBootClock get() {
        return INSTANCE;
    }

    @Override // defpackage.ym6
    @qx2
    public /* bridge */ /* synthetic */ long now() {
        return super.now();
    }

    @Override // defpackage.ym6
    @qx2
    public long nowNanos() {
        return System.nanoTime();
    }
}
