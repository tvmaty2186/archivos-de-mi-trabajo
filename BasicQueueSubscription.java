package io.reactivex.internal.subscriptions;

import defpackage.ee8;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BasicQueueSubscription<T> extends AtomicLong implements ee8 {
    private static final long serialVersionUID = -6671519529404341862L;

    @Override // defpackage.e1a
    public abstract /* synthetic */ void cancel();

    public abstract /* synthetic */ void clear();

    public abstract /* synthetic */ boolean isEmpty();

    public final boolean offer(T t) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public abstract /* synthetic */ Object poll() throws Exception;

    @Override // defpackage.e1a
    public abstract /* synthetic */ void request(long j);

    @Override // defpackage.de8
    public abstract /* synthetic */ int requestFusion(int i2);

    public final boolean offer(T t, T t2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
