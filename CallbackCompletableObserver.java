package io.reactivex.internal.observers;

import defpackage.bh7;
import defpackage.d94;
import defpackage.e5;
import defpackage.nj1;
import defpackage.ww2;
import defpackage.yo1;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class CallbackCompletableObserver extends AtomicReference<ww2> implements nj1, ww2, yo1 {
    private static final long serialVersionUID = -4361286194466301354L;
    final e5 onComplete;
    final yo1 onError;

    public CallbackCompletableObserver(e5 e5Var) {
        this.onError = this;
        this.onComplete = e5Var;
    }

    @Override // defpackage.yo1
    public void accept(Throwable th) {
        bh7.C(new OnErrorNotImplementedException(th));
    }

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // defpackage.nj1
    public void onComplete() {
        try {
            this.onComplete.getClass();
        } catch (Throwable th) {
            d94.Q(th);
            bh7.C(th);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // defpackage.nj1
    public void onError(Throwable th) {
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            d94.Q(th2);
            bh7.C(th2);
        }
        lazySet(DisposableHelper.DISPOSED);
    }

    @Override // defpackage.nj1
    public void onSubscribe(ww2 ww2Var) {
        DisposableHelper.setOnce(this, ww2Var);
    }

    public CallbackCompletableObserver(yo1 yo1Var, e5 e5Var) {
        this.onError = yo1Var;
        this.onComplete = e5Var;
    }
}
