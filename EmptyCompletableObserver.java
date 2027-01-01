package io.reactivex.internal.observers;

import defpackage.bh7;
import defpackage.nj1;
import defpackage.ww2;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class EmptyCompletableObserver extends AtomicReference<ww2> implements nj1, ww2 {
    private static final long serialVersionUID = -7545121636549663526L;

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return false;
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // defpackage.nj1
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // defpackage.nj1
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        bh7.C(new OnErrorNotImplementedException(th));
    }

    @Override // defpackage.nj1
    public void onSubscribe(ww2 ww2Var) {
        DisposableHelper.setOnce(this, ww2Var);
    }
}
