package io.reactivex.internal.observers;

import defpackage.ic7;
import defpackage.ww2;
import io.reactivex.internal.disposables.DisposableHelper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class DeferredScalarObserver<T, R> extends DeferredScalarDisposable<R> implements ic7 {
    private static final long serialVersionUID = -266195175408988651L;
    protected ww2 upstream;

    public DeferredScalarObserver(ic7 ic7Var) {
        super(ic7Var);
    }

    @Override // io.reactivex.internal.observers.DeferredScalarDisposable, io.reactivex.internal.observers.BasicIntQueueDisposable, defpackage.ww2
    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    @Override // defpackage.ic7
    public void onComplete() {
        T t = this.value;
        if (t == null) {
            complete();
        } else {
            this.value = null;
            complete(t);
        }
    }

    @Override // defpackage.ic7
    public void onError(Throwable th) {
        this.value = null;
        error(th);
    }

    @Override // defpackage.ic7
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // defpackage.ic7
    public void onSubscribe(ww2 ww2Var) {
        if (DisposableHelper.validate(this.upstream, ww2Var)) {
            this.upstream = ww2Var;
            this.downstream.onSubscribe(this);
        }
    }
}
