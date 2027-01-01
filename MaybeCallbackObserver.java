package io.reactivex.internal.operators.maybe;

import defpackage.bh7;
import defpackage.d94;
import defpackage.da6;
import defpackage.e5;
import defpackage.r34;
import defpackage.ww2;
import defpackage.yo1;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class MaybeCallbackObserver<T> extends AtomicReference<ww2> implements da6, ww2 {
    private static final long serialVersionUID = -6076952298809384986L;
    final e5 onComplete;
    final yo1 onError;
    final yo1 onSuccess;

    public MaybeCallbackObserver(yo1 yo1Var, yo1 yo1Var2, e5 e5Var) {
        this.onSuccess = yo1Var;
        this.onError = yo1Var2;
        this.onComplete = e5Var;
    }

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != r34.f4008h;
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // defpackage.da6
    public void onComplete() {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.getClass();
        } catch (Throwable th) {
            d94.Q(th);
            bh7.C(th);
        }
    }

    @Override // defpackage.da6
    public void onError(Throwable th) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            d94.Q(th2);
            bh7.C(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.da6
    public void onSubscribe(ww2 ww2Var) {
        DisposableHelper.setOnce(this, ww2Var);
    }

    public void onSuccess(T t) {
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(t);
        } catch (Throwable th) {
            d94.Q(th);
            bh7.C(th);
        }
    }
}
