package io.reactivex.internal.subscribers;

import defpackage.e1a;
import defpackage.ww2;
import defpackage.z0a;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class SubscriberResourceWrapper<T> extends AtomicReference<ww2> implements z0a, ww2, e1a {
    private static final long serialVersionUID = -8612022020200669122L;
    final z0a downstream;
    final AtomicReference<e1a> upstream = new AtomicReference<>();

    public SubscriberResourceWrapper(z0a z0aVar) {
        this.downstream = z0aVar;
    }

    @Override // defpackage.e1a
    public void cancel() {
        dispose();
    }

    @Override // defpackage.ww2
    public void dispose() {
        SubscriptionHelper.cancel(this.upstream);
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return this.upstream.get() == SubscriptionHelper.CANCELLED;
    }

    @Override // defpackage.z0a
    public void onComplete() {
        DisposableHelper.dispose(this);
        this.downstream.onComplete();
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        DisposableHelper.dispose(this);
        this.downstream.onError(th);
    }

    @Override // defpackage.z0a
    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (SubscriptionHelper.setOnce(this.upstream, e1aVar)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override // defpackage.e1a
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.upstream.get().request(j);
        }
    }

    public void setResource(ww2 ww2Var) {
        DisposableHelper.set(this, ww2Var);
    }
}
