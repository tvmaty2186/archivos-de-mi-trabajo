package io.reactivex.internal.subscribers;

import defpackage.bt9;
import defpackage.dy4;
import defpackage.e1a;
import defpackage.ee8;
import defpackage.ul9;
import defpackage.z0a;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class InnerQueuedSubscriber<T> extends AtomicReference<e1a> implements z0a, e1a {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final dy4 parent;
    final int prefetch;
    long produced;
    volatile ul9 queue;

    public InnerQueuedSubscriber(dy4 dy4Var, int i2) {
        this.prefetch = i2;
        this.limit = i2 - (i2 >> 2);
    }

    @Override // defpackage.e1a
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    @Override // defpackage.z0a
    public void onComplete() {
        throw null;
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        throw null;
    }

    @Override // defpackage.z0a
    public void onNext(T t) {
        if (this.fusionMode != 0) {
            throw null;
        }
        throw null;
    }

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (SubscriptionHelper.setOnce(this, e1aVar)) {
            if (e1aVar instanceof ee8) {
                ee8 ee8Var = (ee8) e1aVar;
                int iRequestFusion = ee8Var.requestFusion(3);
                if (iRequestFusion == 1) {
                    this.fusionMode = iRequestFusion;
                    this.queue = ee8Var;
                    this.done = true;
                    throw null;
                }
                if (iRequestFusion == 2) {
                    this.fusionMode = iRequestFusion;
                    this.queue = ee8Var;
                    int i2 = this.prefetch;
                    e1aVar.request(i2 >= 0 ? i2 : Long.MAX_VALUE);
                    return;
                }
            }
            int i3 = this.prefetch;
            this.queue = i3 < 0 ? new bt9(-i3) : new SpscArrayQueue(i3);
            int i4 = this.prefetch;
            e1aVar.request(i4 >= 0 ? i4 : Long.MAX_VALUE);
        }
    }

    public ul9 queue() {
        return this.queue;
    }

    @Override // defpackage.e1a
    public void request(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 < this.limit) {
                this.produced = j2;
            } else {
                this.produced = 0L;
                get().request(j2);
            }
        }
    }

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j = this.produced + 1;
            if (j != this.limit) {
                this.produced = j;
            } else {
                this.produced = 0L;
                get().request(j);
            }
        }
    }

    public void setDone() {
        this.done = true;
    }
}
