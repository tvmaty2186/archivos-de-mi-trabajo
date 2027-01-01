package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class h2 {
    public static volatile long a;
    public static volatile long b;
    public static volatile long c;
    public static final /* synthetic */ int d = 0;

    static {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (h2.class) {
            a = jCurrentTimeMillis;
            b = jElapsedRealtime;
            c = a - b;
        }
    }
}
