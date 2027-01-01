package io.reactivex.internal.util;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class AtomicThrowable extends AtomicReference<Throwable> {
    private static final long serialVersionUID = 3949248817947090603L;

    public boolean addThrowable(Throwable th) {
        Throwable th2 = a.a;
        while (true) {
            Throwable th3 = get();
            if (th3 == a.a) {
                return false;
            }
            Throwable compositeException = th3 == null ? th : new CompositeException(th3, th);
            while (!compareAndSet(th3, compositeException)) {
                if (get() != th3) {
                }
            }
            return true;
        }
    }

    public boolean isTerminated() {
        return get() == a.a;
    }

    public Throwable terminate() {
        Throwable th = a.a;
        Throwable th2 = get();
        Throwable th3 = a.a;
        return th2 != th3 ? getAndSet(th3) : th2;
    }
}
