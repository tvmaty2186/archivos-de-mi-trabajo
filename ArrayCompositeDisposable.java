package io.reactivex.internal.disposables;

import defpackage.ww2;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ArrayCompositeDisposable extends AtomicReferenceArray<ww2> implements ww2 {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeDisposable(int i2) {
        super(i2);
    }

    @Override // defpackage.ww2
    public void dispose() {
        ww2 andSet;
        if (get(0) != DisposableHelper.DISPOSED) {
            int length = length();
            for (int i2 = 0; i2 < length; i2++) {
                ww2 ww2Var = get(i2);
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                if (ww2Var != disposableHelper && (andSet = getAndSet(i2, disposableHelper)) != disposableHelper && andSet != null) {
                    andSet.dispose();
                }
            }
        }
    }

    public boolean isDisposed() {
        return get(0) == DisposableHelper.DISPOSED;
    }

    public ww2 replaceResource(int i2, ww2 ww2Var) {
        ww2 ww2Var2;
        do {
            ww2Var2 = get(i2);
            if (ww2Var2 == DisposableHelper.DISPOSED) {
                ww2Var.dispose();
                return null;
            }
        } while (!compareAndSet(i2, ww2Var2, ww2Var));
        return ww2Var2;
    }

    public boolean setResource(int i2, ww2 ww2Var) {
        ww2 ww2Var2;
        do {
            ww2Var2 = get(i2);
            if (ww2Var2 == DisposableHelper.DISPOSED) {
                ww2Var.dispose();
                return false;
            }
        } while (!compareAndSet(i2, ww2Var2, ww2Var));
        if (ww2Var2 == null) {
            return true;
        }
        ww2Var2.dispose();
        return true;
    }
}
