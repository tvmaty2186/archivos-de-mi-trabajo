package io.reactivex.internal.subscribers;

import defpackage.e1a;
import defpackage.z0a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class BlockingSubscriber<T> extends AtomicReference<e1a> implements z0a, e1a {
    public static final Object TERMINATED = new Object();
    private static final long serialVersionUID = -4875965440900746268L;
    final Queue<Object> queue;

    public BlockingSubscriber(Queue<Object> queue) {
        this.queue = queue;
    }

    @Override // defpackage.e1a
    public void cancel() {
        if (SubscriptionHelper.cancel(this)) {
            this.queue.offer(TERMINATED);
        }
    }

    public boolean isCancelled() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // defpackage.z0a
    public void onComplete() {
        this.queue.offer(NotificationLite.complete());
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        this.queue.offer(NotificationLite.error(th));
    }

    @Override // defpackage.z0a
    public void onNext(T t) {
        this.queue.offer(NotificationLite.next(t));
    }

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (SubscriptionHelper.setOnce(this, e1aVar)) {
            this.queue.offer(NotificationLite.subscription(this));
        }
    }

    @Override // defpackage.e1a
    public void request(long j) {
        get().request(j);
    }
}
