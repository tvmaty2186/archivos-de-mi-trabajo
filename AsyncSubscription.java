package io.reactivex.internal.subscriptions;

import defpackage.e1a;
import defpackage.ww2;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class AsyncSubscription extends AtomicLong implements e1a, ww2 {
    private static final long serialVersionUID = 7028635084060361255L;
    final AtomicReference<e1a> actual;
    final AtomicReference<ww2> resource;

    public AsyncSubscription() {
        this.resource = new AtomicReference<>();
        this.actual = new AtomicReference<>();
    }

    @Override // defpackage.e1a
    public void cancel() {
        dispose();
    }

    @Override // defpackage.ww2
    public void dispose() {
        SubscriptionHelper.cancel(this.actual);
        DisposableHelper.dispose(this.resource);
    }

    public boolean isDisposed() {
        return this.actual.get() == SubscriptionHelper.CANCELLED;
    }

    public boolean replaceResource(ww2 ww2Var) {
        return DisposableHelper.replace(this.resource, ww2Var);
    }

    @Override // defpackage.e1a
    public void request(long j) {
        SubscriptionHelper.deferredRequest(this.actual, this, j);
    }

    public boolean setResource(ww2 ww2Var) {
        return DisposableHelper.set(this.resource, ww2Var);
    }

    public void setSubscription(e1a e1aVar) {
        SubscriptionHelper.deferredSetOnce(this.actual, this, e1aVar);
    }

    public AsyncSubscription(ww2 ww2Var) {
        this();
        this.resource.lazySet(ww2Var);
    }
}
