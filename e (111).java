package com.google.common.hash;

import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public static final Unsafe b;
    public static final long c;
    public volatile long a;

    static {
        try {
            Unsafe unsafeD = Striped64.d();
            b = unsafeD;
            c = unsafeD.objectFieldOffset(e.class.getDeclaredField("a"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    public e(long j) {
        this.a = j;
    }

    public final boolean a(long j, long j2) {
        return b.compareAndSwapLong(this, c, j, j2);
    }
}
