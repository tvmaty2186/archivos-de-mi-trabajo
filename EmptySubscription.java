package io.reactivex.internal.subscriptions;

import defpackage.ee8;
import defpackage.z0a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum EmptySubscription implements ee8 {
    INSTANCE;

    public static void complete(z0a z0aVar) {
        z0aVar.onSubscribe(INSTANCE);
        z0aVar.onComplete();
    }

    public static void error(Throwable th, z0a z0aVar) {
        z0aVar.onSubscribe(INSTANCE);
        z0aVar.onError(th);
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object poll() {
        return null;
    }

    @Override // defpackage.e1a
    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    @Override // defpackage.de8
    public int requestFusion(int i2) {
        return i2 & 2;
    }

    @Override // java.lang.Enum
    public String toString() {
        return "EmptySubscription";
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // defpackage.e1a
    public void cancel() {
    }

    public void clear() {
    }
}
