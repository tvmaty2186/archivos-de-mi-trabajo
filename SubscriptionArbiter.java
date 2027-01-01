package io.reactivex.internal.subscriptions;

import defpackage.e1a;
import defpackage.j2b;
import defpackage.ju1;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class SubscriptionArbiter extends AtomicInteger implements e1a {
    private static final long serialVersionUID = -2189523197179400958L;
    e1a actual;
    final boolean cancelOnReplace;
    volatile boolean cancelled;
    long requested;
    protected boolean unbounded;
    final AtomicReference<e1a> missedSubscription = new AtomicReference<>();
    final AtomicLong missedRequested = new AtomicLong();
    final AtomicLong missedProduced = new AtomicLong();

    public SubscriptionArbiter(boolean z) {
        this.cancelOnReplace = z;
    }

    @Override // defpackage.e1a
    public void cancel() {
        if (this.cancelled) {
            return;
        }
        this.cancelled = true;
        drain();
    }

    public final void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    public final void drainLoop() {
        int iAddAndGet = 1;
        long jD = 0;
        e1a e1aVar = null;
        do {
            e1a andSet = this.missedSubscription.get();
            if (andSet != null) {
                andSet = this.missedSubscription.getAndSet(null);
            }
            long andSet2 = this.missedRequested.get();
            if (andSet2 != 0) {
                andSet2 = this.missedRequested.getAndSet(0L);
            }
            long andSet3 = this.missedProduced.get();
            if (andSet3 != 0) {
                andSet3 = this.missedProduced.getAndSet(0L);
            }
            e1a e1aVar2 = this.actual;
            if (this.cancelled) {
                if (e1aVar2 != null) {
                    e1aVar2.cancel();
                    this.actual = null;
                }
                if (andSet != null) {
                    andSet.cancel();
                }
            } else {
                long jD2 = this.requested;
                if (jD2 != Long.MAX_VALUE) {
                    jD2 = ju1.d(jD2, andSet2);
                    if (jD2 != Long.MAX_VALUE) {
                        jD2 -= andSet3;
                        if (jD2 < 0) {
                            SubscriptionHelper.reportMoreProduced(jD2);
                            jD2 = 0;
                        }
                    }
                    this.requested = jD2;
                }
                if (andSet != null) {
                    if (e1aVar2 != null && this.cancelOnReplace) {
                        e1aVar2.cancel();
                    }
                    this.actual = andSet;
                    if (jD2 != 0) {
                        jD = ju1.d(jD, jD2);
                        e1aVar = andSet;
                    }
                } else if (e1aVar2 != null && andSet2 != 0) {
                    jD = ju1.d(jD, andSet2);
                    e1aVar = e1aVar2;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
        if (jD != 0) {
            e1aVar.request(jD);
        }
    }

    public final boolean isCancelled() {
        return this.cancelled;
    }

    public final boolean isUnbounded() {
        return this.unbounded;
    }

    public final void produced(long j) {
        if (this.unbounded) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            ju1.c(this.missedProduced, j);
            drain();
            return;
        }
        long j2 = this.requested;
        if (j2 != Long.MAX_VALUE) {
            long j3 = j2 - j;
            if (j3 < 0) {
                SubscriptionHelper.reportMoreProduced(j3);
                j3 = 0;
            }
            this.requested = j3;
        }
        if (decrementAndGet() == 0) {
            return;
        }
        drainLoop();
    }

    @Override // defpackage.e1a
    public final void request(long j) {
        if (!SubscriptionHelper.validate(j) || this.unbounded) {
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            ju1.c(this.missedRequested, j);
            drain();
            return;
        }
        long j2 = this.requested;
        if (j2 != Long.MAX_VALUE) {
            long jD = ju1.d(j2, j);
            this.requested = jD;
            if (jD == Long.MAX_VALUE) {
                this.unbounded = true;
            }
        }
        e1a e1aVar = this.actual;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (e1aVar != null) {
            e1aVar.request(j);
        }
    }

    public final void setSubscription(e1a e1aVar) {
        if (this.cancelled) {
            e1aVar.cancel();
            return;
        }
        if (e1aVar == null) {
            j2b.o("s is null");
            return;
        }
        if (get() != 0 || !compareAndSet(0, 1)) {
            e1a andSet = this.missedSubscription.getAndSet(e1aVar);
            if (andSet != null && this.cancelOnReplace) {
                andSet.cancel();
            }
            drain();
            return;
        }
        e1a e1aVar2 = this.actual;
        if (e1aVar2 != null && this.cancelOnReplace) {
            e1aVar2.cancel();
        }
        this.actual = e1aVar;
        long j = this.requested;
        if (decrementAndGet() != 0) {
            drainLoop();
        }
        if (j != 0) {
            e1aVar.request(j);
        }
    }
}
