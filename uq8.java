package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class uq8 {
    public static final AtomicIntegerFieldUpdater a = AtomicIntegerFieldUpdater.newUpdater(uq8.class, "copyCount");
    private volatile int copyCount;

    public final boolean a() {
        return this.copyCount > 0;
    }

    public final boolean b() {
        if (this.copyCount == 0) {
            return false;
        }
        int iDecrementAndGet = a.decrementAndGet(this);
        if (iDecrementAndGet >= 0) {
            return true;
        }
        if (iDecrementAndGet == -1) {
            this.copyCount = 0;
            return false;
        }
        l57.k(iDecrementAndGet + 1, "Shared copies count is negative: ");
        return false;
    }
}
