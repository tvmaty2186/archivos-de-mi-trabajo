package io.reactivex.internal.operators.flowable;

import defpackage.bh7;
import defpackage.bt9;
import defpackage.d94;
import defpackage.e1a;
import defpackage.hc4;
import defpackage.ju1;
import defpackage.t44;
import defpackage.z0a;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class FlowableGroupBy$GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<hc4> implements z0a {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final boolean delayError;
    boolean done;
    final z0a downstream;
    Throwable error;
    final Queue<a> evictedGroups;
    volatile boolean finished;
    final Map<Object, a> groups;
    final t44 keySelector;
    boolean outputFused;
    final bt9 queue;
    e1a upstream;
    final t44 valueSelector;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final AtomicLong requested = new AtomicLong();
    final AtomicInteger groupCount = new AtomicInteger(1);

    public FlowableGroupBy$GroupBySubscriber(z0a z0aVar, t44 t44Var, t44 t44Var2, int i2, boolean z, Map<Object, a> map, Queue<a> queue) {
        this.downstream = z0aVar;
        this.keySelector = t44Var;
        this.valueSelector = t44Var2;
        this.bufferSize = i2;
        this.delayError = z;
        this.groups = map;
        this.evictedGroups = queue;
        this.queue = new bt9(i2);
    }

    private void completeEvictions() {
        if (this.evictedGroups != null) {
            int i2 = 0;
            while (true) {
                a aVarPoll = this.evictedGroups.poll();
                if (aVarPoll == null) {
                    break;
                }
                aVarPoll.b.onComplete();
                i2++;
            }
            if (i2 != 0) {
                this.groupCount.addAndGet(-i2);
            }
        }
    }

    public void cancel(K k) {
        if (k == null) {
            k = (K) NULL_KEY;
        }
        this.groups.remove(k);
        if (this.groupCount.decrementAndGet() == 0) {
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.a();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, z0a z0aVar, bt9 bt9Var) {
        if (this.cancelled.get()) {
            bt9Var.a();
            return true;
        }
        if (this.delayError) {
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                z0aVar.onError(th);
            } else {
                z0aVar.onComplete();
            }
            return true;
        }
        if (!z) {
            return false;
        }
        Throwable th2 = this.error;
        if (th2 != null) {
            bt9Var.a();
            z0aVar.onError(th2);
            return true;
        }
        if (!z2) {
            return false;
        }
        z0aVar.onComplete();
        return true;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.queue.a();
    }

    public void drain() {
        if (getAndIncrement() != 0) {
            return;
        }
        if (this.outputFused) {
            drainFused();
        } else {
            drainNormal();
        }
    }

    public void drainFused() {
        Throwable th;
        bt9 bt9Var = this.queue;
        z0a z0aVar = this.downstream;
        int iAddAndGet = 1;
        while (!this.cancelled.get()) {
            boolean z = this.finished;
            if (z && !this.delayError && (th = this.error) != null) {
                bt9Var.a();
                z0aVar.onError(th);
                return;
            }
            z0aVar.onNext(null);
            if (z) {
                Throwable th2 = this.error;
                if (th2 != null) {
                    z0aVar.onError(th2);
                    return;
                } else {
                    z0aVar.onComplete();
                    return;
                }
            }
            iAddAndGet = addAndGet(-iAddAndGet);
            if (iAddAndGet == 0) {
                return;
            }
        }
        bt9Var.a();
    }

    public void drainNormal() {
        bt9 bt9Var = this.queue;
        z0a z0aVar = this.downstream;
        int iAddAndGet = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (j2 != j) {
                boolean z = this.finished;
                hc4 hc4Var = (hc4) bt9Var.d();
                boolean z2 = hc4Var == null;
                if (checkTerminated(z, z2, z0aVar, bt9Var)) {
                    return;
                }
                if (z2) {
                    break;
                }
                z0aVar.onNext(hc4Var);
                j2++;
            }
            if (j2 == j && checkTerminated(this.finished, bt9Var.b(), z0aVar, bt9Var)) {
                return;
            }
            if (j2 != 0) {
                if (j != Long.MAX_VALUE) {
                    this.requested.addAndGet(-j2);
                }
                this.upstream.request(j2);
            }
            iAddAndGet = addAndGet(-iAddAndGet);
        } while (iAddAndGet != 0);
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.queue.b();
    }

    @Override // defpackage.z0a
    public void onComplete() {
        if (this.done) {
            return;
        }
        Iterator<a> it = this.groups.values().iterator();
        while (it.hasNext()) {
            it.next().b.onComplete();
        }
        this.groups.clear();
        Queue<a> queue = this.evictedGroups;
        if (queue != null) {
            queue.clear();
        }
        this.done = true;
        this.finished = true;
        drain();
    }

    @Override // defpackage.z0a
    public void onError(Throwable th) {
        if (this.done) {
            bh7.C(th);
            return;
        }
        this.done = true;
        Iterator<a> it = this.groups.values().iterator();
        while (it.hasNext()) {
            it.next().b.onError(th);
        }
        this.groups.clear();
        Queue<a> queue = this.evictedGroups;
        if (queue != null) {
            queue.clear();
        }
        this.error = th;
        this.finished = true;
        drain();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.z0a
    public void onNext(T t) {
        boolean z;
        if (this.done) {
            return;
        }
        bt9 bt9Var = this.queue;
        try {
            Object objApply = this.keySelector.apply(t);
            Object obj = objApply != null ? objApply : NULL_KEY;
            a aVar = this.groups.get(obj);
            if (aVar != null) {
                z = false;
            } else {
                if (this.cancelled.get()) {
                    return;
                }
                int i2 = this.bufferSize;
                boolean z2 = this.delayError;
                int i3 = a.c;
                aVar = new a(objApply, new FlowableGroupBy$State(i2, this, objApply, z2));
                this.groups.put(obj, aVar);
                this.groupCount.getAndIncrement();
                z = true;
            }
            try {
                Object objApply2 = this.valueSelector.apply(t);
                if (objApply2 == null) {
                    throw new NullPointerException("The valueSelector returned null");
                }
                aVar.b.onNext(objApply2);
                completeEvictions();
                if (z) {
                    bt9Var.c(aVar);
                    drain();
                }
            } catch (Throwable th) {
                d94.Q(th);
                this.upstream.cancel();
                onError(th);
            }
        } catch (Throwable th2) {
            d94.Q(th2);
            this.upstream.cancel();
            onError(th2);
        }
    }

    @Override // defpackage.z0a
    public void onSubscribe(e1a e1aVar) {
        if (SubscriptionHelper.validate(this.upstream, e1aVar)) {
            this.upstream = e1aVar;
            this.downstream.onSubscribe(this);
            e1aVar.request(this.bufferSize);
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public hc4 poll() {
        return (hc4) this.queue.d();
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, defpackage.e1a
    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            ju1.c(this.requested, j);
            drain();
        }
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, defpackage.de8
    public int requestFusion(int i2) {
        if ((i2 & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    @Override // io.reactivex.internal.subscriptions.BasicIntQueueSubscription, defpackage.e1a
    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            completeEvictions();
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }
}
