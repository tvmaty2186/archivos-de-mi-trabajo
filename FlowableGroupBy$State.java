package io.reactivex.internal.operators.flowable;

import defpackage.bt9;
import defpackage.fc8;
import defpackage.ju1;
import defpackage.z0a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class FlowableGroupBy$State<T, K> extends BasicIntQueueSubscription<T> implements fc8 {
    private static final long serialVersionUID = -3852313036005250360L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final bt9 queue;
    final AtomicLong requested = new AtomicLong();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicReference<z0a> actual = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public FlowableGroupBy$State(int i2, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k, boolean z) {
        this.queue = new bt9(i2);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k;
        this.delayError = z;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, defpackage.e1a
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, z0a z0aVar, boolean z3) {
        if (this.cancelled.get()) {
            this.queue.a();
            return true;
        }
        if (!z) {
            return false;
        }
        if (z3) {
            if (!z2) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                z0aVar.onError(th);
            } else {
                z0aVar.onComplete();
            }
            return true;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.a();
            z0aVar.onError(th2);
            return true;
        }
        if (!z2) {
            return false;
        }
        z0aVar.onComplete();
        return true;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.queue.a();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    public void drainFused() {
        Throwable th;
        bt9 bt9Var = this.queue;
        z0a z0aVar = this.actual.get();
        int iAddAndGet = 1;
        while (true) {
            if (z0aVar != null) {
                if (this.cancelled.get()) {
                    bt9Var.a();
                    return;
                }
                boolean z = this.done;
                if (z && !this.delayError && (th = this.error) != null) {
                    bt9Var.a();
                    z0aVar.onError(th);
                    return;
                }
                z0aVar.onNext(null);
                if (z) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        z0aVar.onError(th2);
                        return;
                    } else {
                        z0aVar.onComplete();
                        return;
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (z0aVar == null) {
                z0aVar = this.actual.get();
            }
        }
    }

    public void drainNormal() {
        bt9 bt9Var = this.queue;
        boolean z = this.delayError;
        z0a z0aVar = this.actual.get();
        int iAddAndGet = 1;
        while (true) {
            if (z0aVar != null) {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    if (j2 == j) {
                        break;
                    }
                    boolean z2 = this.done;
                    Object objD = bt9Var.d();
                    boolean z3 = objD == null;
                    if (checkTerminated(z2, z3, z0aVar, z)) {
                        return;
                    }
                    if (z3) {
                        break;
                    }
                    z0aVar.onNext(objD);
                    j2++;
                }
                if (j2 == j && checkTerminated(this.done, bt9Var.b(), z0aVar, z)) {
                    return;
                }
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.parent.upstream.request(j2);
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (z0aVar == null) {
                z0aVar = this.actual.get();
            }
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.b();
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        this.queue.c(t);
        drain();
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public T poll() {
        T t = (T) this.queue.d();
        int i2 = this.produced;
        if (t != null) {
            this.produced = i2 + 1;
            return t;
        }
        if (i2 == 0) {
            return null;
        }
        this.produced = 0;
        this.parent.upstream.request(i2);
        return null;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, defpackage.e1a
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            ju1.c(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, defpackage.de8
    public int requestFusion(int i2) {
        if ((i2 & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    public void subscribe(z0a z0aVar) {
        if (!this.once.compareAndSet(false, true)) {
            EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), z0aVar);
            return;
        }
        z0aVar.onSubscribe(this);
        this.actual.lazySet(z0aVar);
        drain();
    }
}
