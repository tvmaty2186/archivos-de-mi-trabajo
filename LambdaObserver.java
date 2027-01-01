package io.reactivex.internal.observers;

import defpackage.bh7;
import defpackage.d94;
import defpackage.e5;
import defpackage.ic7;
import defpackage.r34;
import defpackage.ww2;
import defpackage.yo1;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class LambdaObserver<T> extends AtomicReference<ww2> implements ic7, ww2 {
    private static final long serialVersionUID = -7251123623727029452L;
    final e5 onComplete;
    final yo1 onError;
    final yo1 onNext;
    final yo1 onSubscribe;

    public LambdaObserver(yo1 yo1Var, yo1 yo1Var2, e5 e5Var, yo1 yo1Var3) {
        this.onNext = yo1Var;
        this.onError = yo1Var2;
        this.onComplete = e5Var;
        this.onSubscribe = yo1Var3;
    }

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean hasCustomOnError() {
        return this.onError != r34.f4008h;
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    @Override // defpackage.ic7
    public void onComplete() {
        if (isDisposed()) {
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.getClass();
        } catch (Throwable th) {
            d94.Q(th);
            bh7.C(th);
        }
    }

    @Override // defpackage.ic7
    public void onError(Throwable th) {
        if (isDisposed()) {
            bh7.C(th);
            return;
        }
        lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            d94.Q(th2);
            bh7.C(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.ic7
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(t);
        } catch (Throwable th) {
            d94.Q(th);
            get().dispose();
            onError(th);
        }
    }

    @Override // defpackage.ic7
    public void onSubscribe(ww2 ww2Var) {
        if (DisposableHelper.setOnce(this, ww2Var)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                d94.Q(th);
                ww2Var.dispose();
                onError(th);
            }
        }
    }
}
