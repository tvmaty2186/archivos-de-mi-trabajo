package io.reactivex.internal.disposables;

import defpackage.am9;
import defpackage.da6;
import defpackage.ic7;
import defpackage.nj1;
import defpackage.yd8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public enum EmptyDisposable implements yd8 {
    INSTANCE,
    NEVER;

    public static void complete(ic7 ic7Var) {
        ic7Var.onSubscribe(INSTANCE);
        ic7Var.onComplete();
    }

    public static void error(Throwable th, ic7 ic7Var) {
        ic7Var.onSubscribe(INSTANCE);
        ic7Var.onError(th);
    }

    public boolean isDisposed() {
        return this == INSTANCE;
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public Object poll() throws Exception {
        return null;
    }

    @Override // defpackage.de8
    public int requestFusion(int i2) {
        return i2 & 2;
    }

    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    public static void complete(da6 da6Var) {
        da6Var.onSubscribe(INSTANCE);
        da6Var.onComplete();
    }

    public static void error(Throwable th, nj1 nj1Var) {
        nj1Var.onSubscribe(INSTANCE);
        nj1Var.onError(th);
    }

    public static void complete(nj1 nj1Var) {
        nj1Var.onSubscribe(INSTANCE);
        nj1Var.onComplete();
    }

    public static void error(Throwable th, am9 am9Var) {
        am9Var.onSubscribe(INSTANCE);
        am9Var.onError(th);
    }

    public static void error(Throwable th, da6 da6Var) {
        da6Var.onSubscribe(INSTANCE);
        da6Var.onError(th);
    }

    public void clear() {
    }

    @Override // defpackage.ww2
    public void dispose() {
    }
}
