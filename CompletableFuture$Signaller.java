package java8.util.concurrent;

import defpackage.ti3;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class CompletableFuture$Signaller extends CompletableFuture$Completion implements ti3 {
    final long deadline;
    boolean interrupted;
    final boolean interruptible;
    long nanos;
    volatile Thread thread = Thread.currentThread();

    public CompletableFuture$Signaller(boolean z, long j, long j2) {
        this.interruptible = z;
        this.nanos = j;
        this.deadline = j2;
    }

    @Override // defpackage.ti3
    public boolean block() {
        while (!isReleasable()) {
            if (this.deadline == 0) {
                LockSupport.park(this);
            } else {
                LockSupport.parkNanos(this, this.nanos);
            }
        }
        return true;
    }

    @Override // java8.util.concurrent.CompletableFuture$Completion
    public final boolean isLive() {
        return this.thread != null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:18:0x002f A[RETURN] */
    @Override // defpackage.ti3
    public boolean isReleasable() {
        if (Thread.interrupted()) {
            this.interrupted = true;
        }
        if (!this.interrupted || !this.interruptible) {
            long j = this.deadline;
            if (j == 0) {
                if (this.thread == null) {
                    return false;
                }
            } else if (this.nanos > 0) {
                long jNanoTime = j - System.nanoTime();
                this.nanos = jNanoTime;
                if (jNanoTime > 0) {
                    if (this.thread == null) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    @Override // java8.util.concurrent.CompletableFuture$Completion
    public final a tryFire(int i2) {
        Thread thread = this.thread;
        if (thread != null) {
            this.thread = null;
            LockSupport.unpark(thread);
        }
        return null;
    }
}
