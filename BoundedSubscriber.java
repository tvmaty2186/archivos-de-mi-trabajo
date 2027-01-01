package io.reactivex.internal.subscribers;

import defpackage.bh7;
import defpackage.d94;
import defpackage.e1a;
import defpackage.e5;
import defpackage.r34;
import defpackage.ww2;
import defpackage.yo1;
import defpackage.z0a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class BoundedSubscriber<T> extends AtomicReference<e1a> implements z0a, e1a, ww2 {
    private static final long serialVersionUID = -7251123623727029452L;
    final int bufferSize;
    int consumed;
    final int limit;
    final e5 onComplete;
    final yo1 onError;
    final yo1 onNext;
    final yo1 onSubscribe;

    public BoundedSubscriber(yo1 yo1Var, yo1 yo1Var2, e5 e5Var, yo1 yo1Var3, int i2) {
        this.onNext = yo1Var;
        this.onError = yo1Var2;
        this.onComplete = e5Var;
        this.onSubscribe = yo1Var3;
        this.bufferSize = i2;
        this.limit = i2 - (i2 >> 2);
    }

    @Override // defpackage.e1a
    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override // defpackage.ww2
    public void dispose() {
        cancel();
    }

    public boolean hasCustomOnError() {
        return this.onError != r34.f4008h;
    }

    public boolean isDisposed() {
        return get() == SubscriptionHelper.CANCELLED;
    }

    @Override // defpackage.z0a
    public void onComplete() {
        e1a e1aVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (e1aVar != subscriptionHelper) {
            lazySet(subscriptionHelper);
            try {
                this.onComplete.getClass();
            } catch (Throwable th) {
                d94.Q(th);
                bh7.C(th);
            }
        }
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        e1a e1aVar = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (e1aVar == subscriptionHelper) {
            bh7.C(th);
            return;
        }
        lazySet(subscriptionHelper);
        try {
            this.onError.accept(th);
        } catch (Throwable th2) {
            d94.Q(th2);
            bh7.C(new CompositeException(th, th2));
        }
    }

    @Override // defpackage.z0a
    public void onNext(T t) {
        if (isDisposed()) {
            return;
        }
        try {
            this.onNext.accept(t);
            int i2 = this.consumed + 1;
            if (i2 != this.limit) {
                this.consumed = i2;
            } else {
                this.consumed = 0;
                get().request(this.limit);
            }
        } catch (Throwable th) {
            d94.Q(th);
            get().cancel();
            onError(th);
        }
    }

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (SubscriptionHelper.setOnce(this, e1aVar)) {
            try {
                this.onSubscribe.accept(this);
            } catch (Throwable th) {
                d94.Q(th);
                e1aVar.cancel();
                onError(th);
            }
        }
    }

    @Override // defpackage.e1a
    public void request(long j) {
        get().request(j);
    }
}
