package io.reactivex.internal.subscribers;

import defpackage.bh7;
import defpackage.d94;
import defpackage.e1a;
import defpackage.e5;
import defpackage.l48;
import defpackage.ww2;
import defpackage.yo1;
import defpackage.z0a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ForEachWhileSubscriber<T> extends AtomicReference<e1a> implements z0a, ww2 {
    private static final long serialVersionUID = -4403180040475402120L;
    boolean done;
    final e5 onComplete;
    final yo1 onError;
    final l48 onNext;

    public ForEachWhileSubscriber(l48 l48Var, yo1 yo1Var, e5 e5Var) {
        this.onNext = l48Var;
        this.onError = yo1Var;
        this.onComplete = e5Var;
    }

    @Override // defpackage.ww2
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // defpackage.z0a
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

    @Override // defpackage.z0a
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

    @Override // defpackage.z0a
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

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        SubscriptionHelper.setOnce(this, e1aVar, Long.MAX_VALUE);
    }
}
