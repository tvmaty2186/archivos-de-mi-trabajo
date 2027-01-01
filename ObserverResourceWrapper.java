package io.reactivex.internal.operators.observable;

import defpackage.ic7;
import defpackage.ww2;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ObserverResourceWrapper<T> extends AtomicReference<ww2> implements ic7, ww2 {
    private static final long serialVersionUID = -8612022020200669122L;
    final ic7 downstream;
    final AtomicReference<ww2> upstream = new AtomicReference<>();

    public ObserverResourceWrapper(ic7 ic7Var) {
        this.downstream = ic7Var;
    }

    @Override // defpackage.ww2
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    @Override // defpackage.ic7
    public void onComplete() {
        dispose();
        this.downstream.onComplete();
    }

    @Override // defpackage.ic7
    public void onError(Throwable th) {
        dispose();
        this.downstream.onError(th);
    }

    @Override // defpackage.ic7
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // defpackage.ic7
    public void onSubscribe(ww2 ww2Var) {
        if (DisposableHelper.setOnce(this.upstream, ww2Var)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void setResource(ww2 ww2Var) {
        DisposableHelper.set(this, ww2Var);
    }
}
