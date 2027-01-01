package io.reactivex.internal.subscriptions;

import defpackage.ee8;
import defpackage.z0a;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ScalarSubscription<T> extends AtomicInteger implements ee8 {
    static final int CANCELLED = 2;
    static final int NO_REQUEST = 0;
    static final int REQUESTED = 1;
    private static final long serialVersionUID = -3830916580126663321L;
    final z0a subscriber;
    final T value;

    public ScalarSubscription(z0a z0aVar, T t) {
        this.subscriber = z0aVar;
        this.value = t;
    }

    @Override // defpackage.e1a
    public void cancel() {
        lazySet(2);
    }

    public void clear() {
        lazySet(1);
    }

    public boolean isCancelled() {
        return get() == 2;
    }

    public boolean isEmpty() {
        return get() != 0;
    }

    public boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public T poll() {
        if (get() != 0) {
            return null;
        }
        lazySet(1);
        return this.value;
    }

    @Override // defpackage.e1a
    public void request(long j) {
        if (SubscriptionHelper.validate(j) && compareAndSet(0, 1)) {
            z0a z0aVar = this.subscriber;
            z0aVar.onNext(this.value);
            if (get() != 2) {
                z0aVar.onComplete();
            }
        }
    }

    @Override // defpackage.de8
    public int requestFusion(int i2) {
        return i2 & 1;
    }

    public boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
