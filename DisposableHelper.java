package io.reactivex.internal.disposables;

import defpackage.bh7;
import defpackage.j2b;
import defpackage.ww2;
import io.reactivex.exceptions.ProtocolViolationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum DisposableHelper implements ww2 {
    DISPOSED;

    public static boolean dispose(AtomicReference<ww2> atomicReference) {
        ww2 andSet;
        ww2 ww2Var = atomicReference.get();
        DisposableHelper disposableHelper = DISPOSED;
        if (ww2Var == disposableHelper || (andSet = atomicReference.getAndSet(disposableHelper)) == disposableHelper) {
            return false;
        }
        if (andSet == null) {
            return true;
        }
        andSet.dispose();
        return true;
    }

    public static boolean isDisposed(ww2 ww2Var) {
        return ww2Var == DISPOSED;
    }

    public static boolean replace(AtomicReference<ww2> atomicReference, ww2 ww2Var) {
        while (true) {
            ww2 ww2Var2 = atomicReference.get();
            if (ww2Var2 != DISPOSED) {
                while (!atomicReference.compareAndSet(ww2Var2, ww2Var)) {
                    if (atomicReference.get() != ww2Var2) {
                    }
                }
                return true;
            }
            if (ww2Var == null) {
                return false;
            }
            ww2Var.dispose();
            return false;
        }
    }

    public static void reportDisposableSet() {
        bh7.C(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean set(AtomicReference<ww2> atomicReference, ww2 ww2Var) {
        while (true) {
            ww2 ww2Var2 = atomicReference.get();
            if (ww2Var2 == DISPOSED) {
                if (ww2Var == null) {
                    return false;
                }
                ww2Var.dispose();
                return false;
            }
            do {
                if (atomicReference.compareAndSet(ww2Var2, ww2Var)) {
                    if (ww2Var2 == null) {
                        return true;
                    }
                    ww2Var2.dispose();
                    return true;
                }
            } while (atomicReference.get() == ww2Var2);
        }
    }

    public static boolean setOnce(AtomicReference<ww2> atomicReference, ww2 ww2Var) {
        if (ww2Var == null) {
            j2b.o("d is null");
            return false;
        }
        while (!atomicReference.compareAndSet(null, ww2Var)) {
            if (atomicReference.get() != null) {
                ww2Var.dispose();
                if (atomicReference.get() != DISPOSED) {
                    reportDisposableSet();
                }
                return false;
            }
        }
        return true;
    }

    public static boolean trySet(AtomicReference<ww2> atomicReference, ww2 ww2Var) {
        while (!atomicReference.compareAndSet(null, ww2Var)) {
            if (atomicReference.get() != null) {
                if (atomicReference.get() != DISPOSED) {
                    return false;
                }
                ww2Var.dispose();
                return false;
            }
        }
        return true;
    }

    public static boolean validate(ww2 ww2Var, ww2 ww2Var2) {
        if (ww2Var2 == null) {
            bh7.C(new NullPointerException("next is null"));
            return false;
        }
        if (ww2Var == null) {
            return true;
        }
        ww2Var2.dispose();
        reportDisposableSet();
        return false;
    }

    public boolean isDisposed() {
        return true;
    }

    @Override // defpackage.ww2
    public void dispose() {
    }
}
