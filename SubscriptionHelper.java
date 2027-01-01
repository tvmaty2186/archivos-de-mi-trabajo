package io.reactivex.internal.subscriptions;

import defpackage.bh7;
import defpackage.e1a;
import defpackage.j2b;
import defpackage.ju1;
import defpackage.y02;
import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum SubscriptionHelper implements e1a {
    CANCELLED;

    public static boolean cancel(AtomicReference<e1a> atomicReference) {
        e1a andSet;
        e1a e1aVar = atomicReference.get();
        SubscriptionHelper subscriptionHelper = CANCELLED;
        if (e1aVar == subscriptionHelper || (andSet = atomicReference.getAndSet(subscriptionHelper)) == subscriptionHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.cancel();
        return true;
    }

    public static void deferredRequest(AtomicReference<e1a> atomicReference, AtomicLong atomicLong, long j) {
        e1a e1aVar = atomicReference.get();
        if (e1aVar != null) {
            e1aVar.request(j);
            return;
        }
        if (validate(j)) {
            ju1.c(atomicLong, j);
            e1a e1aVar2 = atomicReference.get();
            if (e1aVar2 != null) {
                long andSet = atomicLong.getAndSet(0L);
                if (andSet != 0) {
                    e1aVar2.request(andSet);
                }
            }
        }
    }

    public static boolean deferredSetOnce(AtomicReference<e1a> atomicReference, AtomicLong atomicLong, e1a e1aVar) {
        if (!setOnce(atomicReference, e1aVar)) {
            return false;
        }
        long andSet = atomicLong.getAndSet(0L);
        if (andSet == 0) {
            return true;
        }
        e1aVar.request(andSet);
        return true;
    }

    public static boolean replace(AtomicReference<e1a> atomicReference, e1a e1aVar) {
        while (true) {
            e1a e1aVar2 = atomicReference.get();
            if (e1aVar2 != CANCELLED) {
                while (!atomicReference.compareAndSet(e1aVar2, e1aVar)) {
                    if (atomicReference.get() != e1aVar2) {
                    }
                }
                return true;
            }
            if (e1aVar == null) {
                return false;
            }
            e1aVar.cancel();
            return false;
        }
    }

    public static void reportMoreProduced(long j) {
        bh7.C(new ProtocolViolationException(y02.i(j, "More produced than requested: ")));
    }

    public static void reportSubscriptionSet() {
        bh7.C(new ProtocolViolationException("Subscription already set!"));
    }

    public static boolean set(AtomicReference<e1a> atomicReference, e1a e1aVar) {
        while (true) {
            e1a e1aVar2 = atomicReference.get();
            if (e1aVar2 == CANCELLED) {
                if (e1aVar == null) {
                    return false;
                }
                e1aVar.cancel();
                return false;
            }
            do {
                if (atomicReference.compareAndSet(e1aVar2, e1aVar)) {
                    if (e1aVar2 == null) {
                        return true;
                    }
                    e1aVar2.cancel();
                    return true;
                }
            } while (atomicReference.get() == e1aVar2);
        }
    }

    public static boolean setOnce(AtomicReference<e1a> atomicReference, e1a e1aVar) {
        if (e1aVar == null) {
            j2b.o("s is null");
            return false;
        }
        while (!atomicReference.compareAndSet(null, e1aVar)) {
            if (atomicReference.get() != null) {
                e1aVar.cancel();
                if (atomicReference.get() != CANCELLED) {
                    reportSubscriptionSet();
                }
                return false;
            }
        }
        return true;
    }

    public static boolean validate(e1a e1aVar, e1a e1aVar2) {
        if (e1aVar2 == null) {
            bh7.C(new NullPointerException("next is null"));
            return false;
        }
        if (e1aVar == null) {
            return true;
        }
        e1aVar2.cancel();
        reportSubscriptionSet();
        return false;
    }

    public static boolean validate(long j) {
        if (j > 0) {
            return true;
        }
        bh7.C(new IllegalArgumentException(y02.i(j, "n > 0 required but it was ")));
        return false;
    }

    @Override // defpackage.e1a
    public void cancel() {
    }

    @Override // defpackage.e1a
    public void request(long j) {
    }

    public static boolean setOnce(AtomicReference<e1a> atomicReference, e1a e1aVar, long j) {
        if (!setOnce(atomicReference, e1aVar)) {
            return false;
        }
        e1aVar.request(j);
        return true;
    }
}
