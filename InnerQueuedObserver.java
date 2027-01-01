package io.reactivex.internal.observers;

import defpackage.bt9;
import defpackage.cy4;
import defpackage.ic7;
import defpackage.ul9;
import defpackage.ww2;
import defpackage.yd8;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class InnerQueuedObserver<T> extends AtomicReference<ww2> implements ic7, ww2 {
    private static final long serialVersionUID = -5417183359794346637L;
    volatile boolean done;
    int fusionMode;
    final cy4 parent;
    final int prefetch;
    ul9 queue;

    public InnerQueuedObserver(cy4 cy4Var, int i2) {
        this.prefetch = i2;
    }

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public int fusionMode() {
        return this.fusionMode;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // defpackage.ic7
    public void onComplete() {
        throw null;
    }

    @Override // defpackage.ic7
    public void onError(Throwable th) {
        throw null;
    }

    @Override // defpackage.ic7
    public void onNext(T t) {
        if (this.fusionMode != 0) {
            throw null;
        }
        throw null;
    }

    @Override // defpackage.ic7
    public void onSubscribe(ww2 ww2Var) {
        if (DisposableHelper.setOnce(this, ww2Var)) {
            if (ww2Var instanceof yd8) {
                yd8 yd8Var = (yd8) ww2Var;
                int iRequestFusion = yd8Var.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = yd8Var;
                    this.done = true;
                    throw null;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = yd8Var;
                    return;
                }
            }
            int i2 = -this.prefetch;
            this.queue = i2 < 0 ? new bt9(-i2) : new SpscArrayQueue(i2);
        }
    }

    public ul9 queue() {
        return this.queue;
    }

    public void setDone() {
        this.done = true;
    }
}
