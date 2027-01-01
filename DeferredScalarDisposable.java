package io.reactivex.internal.observers;

import defpackage.bh7;
import defpackage.ic7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class DeferredScalarDisposable<T> extends BasicIntQueueDisposable<T> {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 32;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    private static final long serialVersionUID = -5502432239815349361L;
    protected final ic7 downstream;
    protected T value;

    public DeferredScalarDisposable(ic7 ic7Var) {
        this.downstream = ic7Var;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final void clear() {
        lazySet(32);
        this.value = null;
    }

    public final void complete(T t) {
        int i2 = get();
        if ((i2 & 54) != 0) {
            return;
        }
        ic7 ic7Var = this.downstream;
        if (i2 == 8) {
            this.value = t;
            lazySet(16);
            ic7Var.onNext(null);
        } else {
            lazySet(2);
            ic7Var.onNext(t);
        }
        if (get() != 4) {
            ic7Var.onComplete();
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, defpackage.ww2
    public void dispose() {
        set(4);
        this.value = null;
    }

    public final void error(Throwable th) {
        if ((get() & 54) != 0) {
            bh7.C(th);
        } else {
            lazySet(2);
            this.downstream.onError(th);
        }
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final boolean isDisposed() {
        return get() == 4;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final boolean isEmpty() {
        return get() != 16;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final T poll() throws Exception {
        if (get() != 16) {
            return null;
        }
        T t = this.value;
        this.value = null;
        lazySet(32);
        return t;
    }

    @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, defpackage.de8
    public final int requestFusion(int i2) {
        if ((i2 & 2) == 0) {
            return 0;
        }
        lazySet(8);
        return 2;
    }

    public final boolean tryDispose() {
        return getAndSet(4) != 4;
    }

    public final void complete() {
        if ((get() & 54) != 0) {
            return;
        }
        lazySet(2);
        this.downstream.onComplete();
    }
}
