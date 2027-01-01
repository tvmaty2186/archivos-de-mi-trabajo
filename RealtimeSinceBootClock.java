package com.facebook.common.time;

import android.os.SystemClock;
import defpackage.qx2;
import defpackage.ym6;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@qx2
public class RealtimeSinceBootClock implements ym6 {
    public static final RealtimeSinceBootClock a = new RealtimeSinceBootClock();

    private RealtimeSinceBootClock() {
    }

    @qx2
    public static RealtimeSinceBootClock get() {
        return a;
    }

    @Override // defpackage.ym6
    public final long now() {
        return SystemClock.elapsedRealtime();
    }

    @Override // defpackage.ym6
    public final long nowNanos() {
        return TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime());
    }
}
