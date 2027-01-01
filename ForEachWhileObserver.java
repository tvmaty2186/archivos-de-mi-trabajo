package io.reactivex.internal.observers;

import defpackage.bh7;
import defpackage.d94;
import defpackage.e5;
import defpackage.ic7;
import defpackage.l48;
import defpackage.ww2;
import defpackage.yo1;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ForEachWhileObserver<T> extends AtomicReference<ww2> implements ic7, ww2 {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final e5 onComplete;
    final yo1 onError;
    final l48 onNext;

    public ForEachWhileObserver(l48 l48Var, yo1 yo1Var, e5 e5Var) {
        this.onNext = l48Var;
        this.onError = yo1Var;
        this.onComplete = e5Var;
    }

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(get());
    }

    @Override // defpackage.ic7
    public void onComplete() {
        if (this.done) {
            return;
        }
        this.done = true;
        try {
            this.onComplete.getClass();
        } catch (Throwable th) {
            d94.Q(th);
            bh7.C(th);
        }
    }

    @Override // defpackage.ic7
    public void onError(Throwable th) {
        if (this.done) {
            bh7.C(th);
            return;
        }
        this.done = true;
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            d94.Q(th2);
            bh7.C(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.ic7
    public void onNext(T t) {
        if (this.done) {
            return;
        }
        try {
            if (this.onNext.a()) {
                return;
            }
            dispose();
            onComplete();
        } catch (Throwable th) {
            d94.Q(th);
            dispose();
            onError(th);
        }
    }

    @Override // defpackage.ic7
    public void onSubscribe(ww2 ww2Var) {
        DisposableHelper.setOnce(this, ww2Var);
    }
}
