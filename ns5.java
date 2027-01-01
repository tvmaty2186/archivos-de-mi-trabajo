package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ns5 extends ns1 implements sc2 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater g = AtomicIntegerFieldUpdater.newUpdater(ns5.class, "runningWorkers$volatile");
    public final /* synthetic */ sc2 b;
    public final ns1 c;
    public final int d;
    public final dy5 e;
    public final Object f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* JADX WARN: Multi-variable type inference failed */
    public ns5(ns1 ns1Var, int i2) {
        sc2 sc2Var = ns1Var instanceof sc2 ? (sc2) ns1Var : null;
        this.b = sc2Var == null ? w72.a : sc2Var;
        this.c = ns1Var;
        this.d = i2;
        this.e = new dy5();
        this.f = new Object();
    }

    @Override // defpackage.sc2
    public final void a(long j, zz0 zz0Var) {
        this.b.a(j, zz0Var);
    }

    @Override // defpackage.sc2
    public final dx2 c(long j, qda qdaVar, CoroutineContext coroutineContext) {
        return this.b.c(j, qdaVar, coroutineContext);
    }

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableN0;
        this.e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
        if (atomicIntegerFieldUpdater.get(this) >= this.d || !u0() || (runnableN0 = n0()) == null) {
            return;
        }
        try {
            xz8.K(this.c, this, new ms5(0, this, runnableN0));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.ns1
    public final ns1 h0(int i2) {
        abc.r(1);
        return 1 >= this.d ? this : super.h0(1);
    }

    @Override // defpackage.ns1
    public final void n(CoroutineContext coroutineContext, Runnable runnable) {
        Runnable runnableN0;
        this.e.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
        if (atomicIntegerFieldUpdater.get(this) >= this.d || !u0() || (runnableN0 = n0()) == null) {
            return;
        }
        try {
            this.c.n(this, new ms5(0, this, runnableN0));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    public final Runnable n0() {
        while (true) {
            Runnable runnable = (Runnable) this.e.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.e.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // defpackage.ns1
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.c);
        sb.append(".limitedParallelism(");
        return v10.g(sb, this.d, ')');
    }

    public final boolean u0() {
        synchronized (this.f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            if (atomicIntegerFieldUpdater.get(this) >= this.d) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }
}
