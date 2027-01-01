package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g2 {
    public final long a;
    public final long b;

    static {
        new g2(-1L);
    }

    public g2() {
        this.a = 3600000L;
        try {
            this.b = SystemClock.elapsedRealtime() - 3600000;
        } catch (NullPointerException unused) {
            this.b = -1L;
        }
    }

    public g2(long j) {
        this.a = j;
        this.b = SystemClock.elapsedRealtime();
    }
}
