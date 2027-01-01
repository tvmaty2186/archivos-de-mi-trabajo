package io.reactivex.internal.operators.observable;

import defpackage.d94;
import defpackage.ic7;
import defpackage.t44;
import defpackage.ww2;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ObservableGroupBy$GroupByObserver<T, K, V> extends AtomicInteger implements ic7, ww2 {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final boolean delayError;
    final ic7 downstream;
    final t44 keySelector;
    ww2 upstream;
    final t44 valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final Map<Object, a> groups = new ConcurrentHashMap();

    public ObservableGroupBy$GroupByObserver(ic7 ic7Var, t44 t44Var, t44 t44Var2, int i2, boolean z) {
        this.downstream = ic7Var;
        this.keySelector = t44Var;
        this.valueSelector = t44Var2;
        this.bufferSize = i2;
        this.delayError = z;
        lazySet(1);
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    @Override // defpackage.ww2
    public void dispose() {
        if (this.cancelled.compareAndSet(false, true) && decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }

    public boolean isDisposed() {
        return this.cancelled.get();
    }

    @Override // defpackage.ic7
    public void onComplete() {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((a) obj).b.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override // defpackage.ic7
    public void onError(Throwable th) {
        ArrayList arrayList = new ArrayList(this.groups.values());
        this.groups.clear();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((a) obj).b.onError(th);
        }
        this.downstream.onError(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.ic7
    public void onNext(T t) {
        try {
            Object objApply = this.keySelector.apply(t);
            Object obj = objApply != null ? objApply : NULL_KEY;
            a aVar = this.groups.get(obj);
            if (aVar == null) {
                if (this.cancelled.get()) {
                    return;
                }
                aVar = new a(objApply, new ObservableGroupBy$State(this.bufferSize, this, objApply, this.delayError));
                this.groups.put(obj, aVar);
                getAndIncrement();
                this.downstream.onNext(aVar);
            }
            try {
                Object objApply2 = this.valueSelector.apply(t);
                if (objApply2 == null) {
                    throw new NullPointerException("The value supplied is null");
                }
                aVar.b.onNext(objApply2);
            } catch (Throwable th) {
                d94.Q(th);
                this.upstream.dispose();
                onError(th);
            }
        } catch (Throwable th2) {
            d94.Q(th2);
            this.upstream.dispose();
            onError(th2);
        }
    }

    @Override // defpackage.ic7
    public void onSubscribe(ww2 ww2Var) {
        if (DisposableHelper.validate(this.upstream, ww2Var)) {
            this.upstream = ww2Var;
            this.downstream.onSubscribe(this);
        }
    }
}
