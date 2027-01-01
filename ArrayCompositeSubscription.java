package io.reactivex.internal.subscriptions;

import defpackage.e1a;
import defpackage.ww2;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ArrayCompositeSubscription extends AtomicReferenceArray<e1a> implements ww2 {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeSubscription(int i2) {
        super(i2);
    }

    @Override // defpackage.ww2
    public void dispose() {
        e1a andSet;
        if (get(0) != SubscriptionHelper.CANCELLED) {
            int length = length();
            for (int i2 = 0; i2 < length; i2++) {
                e1a e1aVar = get(i2);
                SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
                if (e1aVar != subscriptionHelper && (andSet = getAndSet(i2, subscriptionHelper)) != subscriptionHelper && andSet != null) {
                    andSet.cancel();
                }
            }
        }
    }

    public boolean isDisposed() {
        return get(0) == SubscriptionHelper.CANCELLED;
    }

    public e1a replaceResource(int i2, e1a e1aVar) {
        e1a e1aVar2;
        do {
            e1aVar2 = get(i2);
            if (e1aVar2 == SubscriptionHelper.CANCELLED) {
                if (e1aVar == null) {
                    return null;
                }
                e1aVar.cancel();
                return null;
            }
        } while (!compareAndSet(i2, e1aVar2, e1aVar));
        return e1aVar2;
    }

    public boolean setResource(int i2, e1a e1aVar) {
        e1a e1aVar2;
        do {
            e1aVar2 = get(i2);
            if (e1aVar2 == SubscriptionHelper.CANCELLED) {
                if (e1aVar == null) {
                    return false;
                }
                e1aVar.cancel();
                return false;
            }
        } while (!compareAndSet(i2, e1aVar2, e1aVar));
        if (e1aVar2 == null) {
            return true;
        }
        e1aVar2.cancel();
        return true;
    }
}
