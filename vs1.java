package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vs1 implements Executor, Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4411h = AtomicLongFieldUpdater.newUpdater(vs1.class, "parkedWorkersStack$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f4412i = AtomicLongFieldUpdater.newUpdater(vs1.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater j = AtomicIntegerFieldUpdater.newUpdater(vs1.class, "_isTerminated$volatile");
    public static final ra2 k = new ra2("NOT_IN_STACK");
    private volatile /* synthetic */ int _isTerminated$volatile;
    public final int a;
    public final int b;
    public final long c;
    private volatile /* synthetic */ long controlState$volatile;
    public final String d;
    public final ea4 e;
    public final ea4 f;
    public final aw8 g;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;

    public vs1(int i2, int i3, String str, long j2) {
        this.a = i2;
        this.b = i3;
        this.c = j2;
        this.d = str;
        if (i2 < 1) {
            gha.i(ij6.k(i2, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i3 < i2) {
            gha.i(jl5.e(i3, i2, "Max pool size ", " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i3 > 2097150) {
            gha.i(ij6.k(i3, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j2 <= 0) {
            gha.i(ij6.l(j2, "Idle worker keep alive time ", " must be positive"));
            throw null;
        }
        this.e = new ea4();
        this.f = new ea4();
        this.g = new aw8((i2 + 1) * 2);
        this.controlState$volatile = ((long) i2) << 42;
    }

    public static /* synthetic */ void i(vs1 vs1Var, Runnable runnable, int i2) {
        vs1Var.h(runnable, false, (i2 & 4) == 0);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x006e  */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws InterruptedException {
        int i2;
        c8a c8aVarA;
        if (j.compareAndSet(this, 0, 1)) {
            Thread threadCurrentThread = Thread.currentThread();
            us1 us1Var = null;
            us1 us1Var2 = threadCurrentThread instanceof us1 ? (us1) threadCurrentThread : null;
            if (us1Var2 != null && us1Var2.f4318h == this) {
                us1Var = us1Var2;
            }
            synchronized (this.g) {
                i2 = (int) (f4412i.get(this) & 2097151);
            }
            if (1 <= i2) {
                int i3 = 1;
                while (true) {
                    Object objB = this.g.b(i3);
                    objB.getClass();
                    us1 us1Var3 = (us1) objB;
                    if (us1Var3 != us1Var) {
                        while (us1Var3.getState() != Thread.State.TERMINATED) {
                            LockSupport.unpark(us1Var3);
                            us1Var3.join(10000L);
                        }
                        us1Var3.a.d(this.f);
                    }
                    if (i3 == i2) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            this.f.b();
            this.e.b();
            while (true) {
                if (us1Var != null) {
                    c8aVarA = us1Var.a(true);
                    if (c8aVarA == null) {
                        c8aVarA = (c8a) this.e.d();
                        if (c8aVarA == null) {
                            break;
                            break;
                        }
                    }
                } else {
                    c8aVarA = (c8a) this.e.d();
                    if (c8aVarA == null && (c8aVarA = (c8a) this.f.d()) == null) {
                        break;
                    }
                }
                try {
                    c8aVarA.run();
                } catch (Throwable th) {
                    Thread threadCurrentThread2 = Thread.currentThread();
                    threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th);
                }
            }
            if (us1Var != null) {
                us1Var.i(CoroutineScheduler$WorkerState.TERMINATED);
            }
            f4411h.set(this, 0L);
            f4412i.set(this, 0L);
        }
    }

    public final int d() {
        synchronized (this.g) {
            try {
                if (j.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = f4412i;
                long j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 & 2097151);
                int i3 = i2 - ((int) ((j2 & 4398044413952L) >> 21));
                if (i3 < 0) {
                    i3 = 0;
                }
                if (i3 >= this.a) {
                    return 0;
                }
                if (i2 >= this.b) {
                    return 0;
                }
                int i4 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i4 <= 0 || this.g.b(i4) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                us1 us1Var = new us1(this, i4);
                this.g.c(i4, us1Var);
                if (i4 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i5 = i3 + 1;
                us1Var.start();
                return i5;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        i(this, runnable, 6);
    }

    public final void h(Runnable runnable, boolean z, boolean z2) {
        c8a g8aVar;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState;
        j8a.f.getClass();
        long jNanoTime = System.nanoTime();
        if (runnable instanceof c8a) {
            g8aVar = (c8a) runnable;
            g8aVar.a = jNanoTime;
            g8aVar.b = z;
        } else {
            g8aVar = new g8a(runnable, jNanoTime, z);
        }
        boolean z3 = g8aVar.b;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f4412i;
        long jAddAndGet = z3 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread threadCurrentThread = Thread.currentThread();
        us1 us1Var = null;
        us1 us1Var2 = threadCurrentThread instanceof us1 ? (us1) threadCurrentThread : null;
        if (us1Var2 != null && us1Var2.f4318h == this) {
            us1Var = us1Var2;
        }
        if (us1Var != null && (coroutineScheduler$WorkerState = us1Var.c) != CoroutineScheduler$WorkerState.TERMINATED && (g8aVar.b || coroutineScheduler$WorkerState != CoroutineScheduler$WorkerState.BLOCKING)) {
            us1Var.g = true;
            g8aVar = us1Var.a.a(g8aVar, z2);
        }
        if (g8aVar != null) {
            if (!(g8aVar.b ? this.f.a(g8aVar) : this.e.a(g8aVar))) {
                throw new RejectedExecutionException(dv9.l(new StringBuilder(), this.d, " was terminated"));
            }
        }
        if (z3) {
            if (n() || m(jAddAndGet)) {
                return;
            }
            n();
            return;
        }
        if (n() || m(atomicLongFieldUpdater.get(this))) {
            return;
        }
        n();
    }

    public final void k(us1 us1Var, int i2, int i3) {
        while (true) {
            long j2 = f4411h.get(this);
            int i4 = (int) (2097151 & j2);
            long j3 = (2097152 + j2) & (-2097152);
            if (i4 == i2) {
                if (i3 == 0) {
                    Object objD = us1Var.d();
                    while (true) {
                        if (objD == k) {
                            i4 = -1;
                            break;
                        }
                        if (objD == null) {
                            i4 = 0;
                            break;
                        }
                        us1 us1Var2 = (us1) objD;
                        int iC = us1Var2.c();
                        if (iC != 0) {
                            i4 = iC;
                            break;
                        }
                        objD = us1Var2.d();
                    }
                } else {
                    i4 = i3;
                }
            }
            if (i4 >= 0) {
                vs1 vs1Var = this;
                if (f4411h.compareAndSet(vs1Var, j2, ((long) i4) | j3)) {
                    return;
                } else {
                    this = vs1Var;
                }
            }
        }
    }

    public final boolean m(long j2) {
        int i2 = ((int) (2097151 & j2)) - ((int) ((j2 & 4398044413952L) >> 21));
        if (i2 < 0) {
            i2 = 0;
        }
        int i3 = this.a;
        if (i2 < i3) {
            int iD = d();
            if (iD == 1 && i3 > 1) {
                d();
            }
            if (iD > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean n() {
        vs1 vs1Var;
        ra2 ra2Var;
        int iC;
        while (true) {
            long j2 = f4411h.get(this);
            us1 us1Var = (us1) this.g.b((int) (2097151 & j2));
            if (us1Var == null) {
                us1Var = null;
                vs1Var = this;
            } else {
                long j3 = (2097152 + j2) & (-2097152);
                Object objD = us1Var.d();
                while (true) {
                    ra2Var = k;
                    if (objD == ra2Var) {
                        iC = -1;
                        break;
                    }
                    if (objD == null) {
                        iC = 0;
                        break;
                    }
                    us1 us1Var2 = (us1) objD;
                    iC = us1Var2.c();
                    if (iC != 0) {
                        break;
                    }
                    objD = us1Var2.d();
                    j2 = j2;
                }
                if (iC >= 0) {
                    vs1 vs1Var2 = this;
                    boolean zCompareAndSet = f4411h.compareAndSet(vs1Var2, j2, ((long) iC) | j3);
                    vs1Var = vs1Var2;
                    if (zCompareAndSet) {
                        us1Var.h(ra2Var);
                    }
                    this = vs1Var;
                } else {
                    continue;
                }
            }
            if (us1Var == null) {
                return false;
            }
            if (us1.f4317i.compareAndSet(us1Var, -1, 0)) {
                LockSupport.unpark(us1Var);
                return true;
            }
            this = vs1Var;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        aw8 aw8Var = this.g;
        int iA = aw8Var.a();
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 1; i7 < iA; i7++) {
            us1 us1Var = (us1) aw8Var.b(i7);
            if (us1Var != null) {
                int iC = us1Var.a.c();
                int i8 = ts1.$EnumSwitchMapping$0[us1Var.c.ordinal()];
                if (i8 == 1) {
                    i4++;
                } else if (i8 == 2) {
                    i3++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iC);
                    sb.append('b');
                    arrayList.add(sb.toString());
                } else if (i8 == 3) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(iC);
                    sb2.append('c');
                    arrayList.add(sb2.toString());
                } else if (i8 == 4) {
                    i5++;
                    if (iC > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(iC);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (i8 != 5) {
                        l2c.g();
                        return null;
                    }
                    i6++;
                }
            }
        }
        long j2 = f4412i.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.d);
        sb4.append('@');
        sb4.append(r32.p(this));
        sb4.append("[Pool Size {core = ");
        int i9 = this.a;
        sb4.append(i9);
        sb4.append(", max = ");
        dv9.r(this.b, i2, "}, Worker States {CPU = ", ", blocking = ", sb4);
        dv9.r(i3, i4, ", parked = ", ", dormant = ", sb4);
        dv9.r(i5, i6, ", terminated = ", "}, running workers queues = ", sb4);
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.e.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.f.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j2));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j2) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i9 - ((int) ((j2 & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
