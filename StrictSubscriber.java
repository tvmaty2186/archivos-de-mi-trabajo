package io.reactivex.internal.subscribers;

import defpackage.bh7;
import defpackage.e1a;
import defpackage.y02;
import defpackage.z0a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public class StrictSubscriber<T> extends AtomicInteger implements z0a, e1a {
    private static final long serialVersionUID = -4945028590049415624L;
    volatile boolean done;
    final z0a downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();
    final AtomicReference<e1a> upstream = new AtomicReference<>();
    final AtomicBoolean once = new AtomicBoolean();

    public StrictSubscriber(z0a z0aVar) {
        this.downstream = z0aVar;
    }

    @Override // defpackage.e1a
    public void cancel() {
        if (this.done) {
            return;
        }
        SubscriptionHelper.cancel(this.upstream);
    }

    @Override // defpackage.z0a
    public void onComplete() {
        this.done = true;
        z0a z0aVar = this.downstream;
        AtomicThrowable atomicThrowable = this.error;
        if (getAndIncrement() == 0) {
            Throwable thTerminate = atomicThrowable.terminate();
            if (thTerminate != null) {
                z0aVar.onError(thTerminate);
            } else {
                z0aVar.onComplete();
            }
        }
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        this.done = true;
        z0a z0aVar = this.downstream;
        AtomicThrowable atomicThrowable = this.error;
        if (!atomicThrowable.addThrowable(th)) {
            bh7.C(th);
        } else if (getAndIncrement() == 0) {
            z0aVar.onError(atomicThrowable.terminate());
        }
    }

    @Override // defpackage.z0a
    public void onNext(T t) {
        z0a z0aVar = this.downstream;
        AtomicThrowable atomicThrowable = this.error;
        if (get() == 0 && compareAndSet(0, 1)) {
            z0aVar.onNext(t);
            if (decrementAndGet() != 0) {
                Throwable thTerminate = atomicThrowable.terminate();
                if (thTerminate != null) {
                    z0aVar.onError(thTerminate);
                } else {
                    z0aVar.onComplete();
                }
            }
        }
    }

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (this.once.compareAndSet(false, true)) {
            this.downstream.onSubscribe(this);
            SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, e1aVar);
        } else {
            e1aVar.cancel();
            cancel();
            onError(new IllegalStateException("§2.12 violated: onSubscribe must be called at most once"));
        }
    }

    @Override // defpackage.e1a
    public void request(long j) {
        if (j > 0) {
            SubscriptionHelper.deferredRequest(this.upstream, this.requested, j);
        } else {
            cancel();
            onError(new IllegalArgumentException(y02.i(j, "§3.9 violated: positive request amount required but it was ")));
        }
    }
}
