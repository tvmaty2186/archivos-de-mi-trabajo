package io.reactivex.internal.subscribers;

import defpackage.e1a;
import defpackage.z0a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class DeferredScalarSubscriber<T, R> extends DeferredScalarSubscription<R> implements z0a {
    private static final long serialVersionUID = 2984505488220891551L;
    protected boolean hasValue;
    protected e1a upstream;

    public DeferredScalarSubscriber(z0a z0aVar) {
        super(z0aVar);
    }

    @Override // io.reactivex.internal.subscriptions.DeferredScalarSubscription, io.reactivex.internal.subscriptions.BasicIntQueueSubscription, defpackage.e1a
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override // defpackage.z0a
    public void onComplete() {
        if (this.hasValue) {
            complete(this.value);
        } else {
            this.downstream.onComplete();
        }
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        this.value = null;
        this.downstream.onError(th);
    }

    @Override // defpackage.z0a
    public abstract /* synthetic */ void onNext(Object obj);

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (SubscriptionHelper.validate(this.upstream, e1aVar)) {
            this.upstream = e1aVar;
            this.downstream.onSubscribe(this);
            e1aVar.request(Long.MAX_VALUE);
        }
    }
}
