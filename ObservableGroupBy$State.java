package io.reactivex.internal.operators.observable;

import defpackage.bt9;
import defpackage.ic7;
import defpackage.ww2;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class ObservableGroupBy$State<T, K> extends AtomicInteger implements ww2 {
    private static final long serialVersionUID = -3852313036005250360L;
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final K key;
    final ObservableGroupBy$GroupByObserver<?, K, T> parent;
    final bt9 queue;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicBoolean once = new AtomicBoolean();
    final AtomicReference<ic7> actual = new AtomicReference<>();

    public ObservableGroupBy$State(int i2, ObservableGroupBy$GroupByObserver<?, K, T> observableGroupBy$GroupByObserver, K k, boolean z) {
        this.queue = new bt9(i2);
        this.parent = observableGroupBy$GroupByObserver;
        this.key = k;
        this.delayError = z;
    }

    public boolean checkTerminated(boolean z, boolean z2, ic7 ic7Var, boolean z3) {
        if (this.cancelled.get()) {
            this.queue.a();
            this.parent.cancel(this.key);
            this.actual.lazySet(null);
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
            this.actual.lazySet(null);
            if (th != null) {
                ic7Var.onError(th);
            } else {
                ic7Var.onComplete();
            }
            return true;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            this.queue.a();
            this.actual.lazySet(null);
            ic7Var.onError(th2);
            return true;
        }
        if (!z2) {
            return false;
        }
        this.actual.lazySet(null);
        ic7Var.onComplete();
        return true;
    }

    @Override // defpackage.ww2
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && getAndIncrement() == 0) {
            this.actual.lazySet(null);
            this.parent.cancel(this.key);
        }
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        bt9 bt9Var = this.queue;
        boolean z = this.delayError;
        ic7 ic7Var = this.actual.get();
        int iAddAndGet = 1;
        while (true) {
            if (ic7Var != null) {
                while (true) {
                    boolean z2 = this.done;
                    Object objD = bt9Var.d();
                    boolean z3 = objD == null;
                    if (checkTerminated(z2, z3, ic7Var, z)) {
                        return;
                    }
                    if (z3) {
                        break;
                    } else {
                        ic7Var.onNext(objD);
                    }
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
            if (ic7Var == null) {
                ic7Var = this.actual.get();
            }
        }
    }

    public boolean isDisposed() {
        return this.cancelled.get();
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

    public void subscribe(ic7 ic7Var) {
        if (!this.once.compareAndSet(false, true)) {
            EmptyDisposable.error(new IllegalStateException("Only one Observer allowed!"), ic7Var);
            return;
        }
        ic7Var.onSubscribe(this);
        this.actual.lazySet(ic7Var);
        if (this.cancelled.get()) {
            this.actual.lazySet(null);
        } else {
            drain();
        }
    }
}
