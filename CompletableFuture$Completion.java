package java8.util.concurrent;

import defpackage.jj1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
abstract class CompletableFuture$Completion extends FJTask<Void> implements Runnable, jj1 {
    volatile CompletableFuture$Completion next;

    @Override // java8.util.concurrent.FJTask
    public final boolean exec() {
        tryFire(1);
        return false;
    }

    public abstract boolean isLive();

    @Override // java.lang.Runnable
    public final void run() {
        tryFire(1);
    }

    public abstract a tryFire(int i2);

    @Override // java8.util.concurrent.FJTask
    public final Void getRawResult() {
        return null;
    }

    @Override // java8.util.concurrent.FJTask
    public final void setRawResult(Void r1) {
    }
}
