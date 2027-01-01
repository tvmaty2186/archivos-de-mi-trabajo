package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.Unit;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.scheduling.CoroutineScheduler$WorkerState;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class us1 extends Thread {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4317i = AtomicIntegerFieldUpdater.newUpdater(us1.class, "workerCtl$volatile");
    public final bvb a;
    public final Ref$ObjectRef b;
    public CoroutineScheduler$WorkerState c;
    public long d;
    public long e;
    public int f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ vs1 f4318h;
    private volatile int indexInArray;

    @Nullable
    private volatile Object nextParkedWorker;
    private volatile /* synthetic */ int workerCtl$volatile;

    public us1(vs1 vs1Var, int i2) {
        this.f4318h = vs1Var;
        setDaemon(true);
        setContextClassLoader(vs1.class.getClassLoader());
        this.a = new bvb();
        this.b = new Ref$ObjectRef();
        this.c = CoroutineScheduler$WorkerState.DORMANT;
        this.nextParkedWorker = vs1.k;
        int iNanoTime = (int) System.nanoTime();
        this.f = iNanoTime == 0 ? 42 : iNanoTime;
        g(i2);
    }

    public final c8a a(boolean z) {
        c8a c8aVarF;
        c8a c8aVarF2;
        long j;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.c;
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        vs1 vs1Var = this.f4318h;
        bvb bvbVar = this.a;
        if (coroutineScheduler$WorkerState != coroutineScheduler$WorkerState2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = vs1.f4412i;
            do {
                j = atomicLongFieldUpdater.get(vs1Var);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    c8a c8aVarG = bvbVar.g();
                    return (c8aVarG == null && (c8aVarG = (c8a) vs1Var.f.d()) == null) ? j(1) : c8aVarG;
                }
            } while (!vs1.f4412i.compareAndSet(vs1Var, j, j - 4398046511104L));
            this.c = CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        }
        if (z) {
            boolean z2 = e(vs1Var.a * 2) == 0;
            if (z2 && (c8aVarF2 = f()) != null) {
                return c8aVarF2;
            }
            c8a c8aVarE = bvbVar.e();
            if (c8aVarE != null) {
                return c8aVarE;
            }
            if (!z2 && (c8aVarF = f()) != null) {
                return c8aVarF;
            }
        } else {
            c8a c8aVarF3 = f();
            if (c8aVarF3 != null) {
                return c8aVarF3;
            }
        }
        return j(3);
    }

    public final int c() {
        return this.indexInArray;
    }

    public final Object d() {
        return this.nextParkedWorker;
    }

    public final int e(int i2) {
        int i3 = this.f;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i7 & i6 : (Integer.MAX_VALUE & i6) % i2;
    }

    public final c8a f() {
        int iE = e(2);
        vs1 vs1Var = this.f4318h;
        ea4 ea4Var = vs1Var.f;
        ea4 ea4Var2 = vs1Var.e;
        if (iE == 0) {
            c8a c8aVar = (c8a) ea4Var2.d();
            return c8aVar != null ? c8aVar : (c8a) ea4Var.d();
        }
        c8a c8aVar2 = (c8a) ea4Var.d();
        return c8aVar2 != null ? c8aVar2 : (c8a) ea4Var2.d();
    }

    public final void g(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4318h.d);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void h(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean i(CoroutineScheduler$WorkerState coroutineScheduler$WorkerState) {
        CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = this.c;
        boolean z = coroutineScheduler$WorkerState2 == CoroutineScheduler$WorkerState.CPU_ACQUIRED;
        if (z) {
            vs1.f4412i.addAndGet(this.f4318h, 4398046511104L);
        }
        if (coroutineScheduler$WorkerState2 != coroutineScheduler$WorkerState) {
            this.c = coroutineScheduler$WorkerState;
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [c8a] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [c8a] */
    public final c8a j(int i2) {
        T tH;
        long jI;
        AtomicLongFieldUpdater atomicLongFieldUpdater = vs1.f4412i;
        vs1 vs1Var = this.f4318h;
        int i3 = (int) (atomicLongFieldUpdater.get(vs1Var) & 2097151);
        if (i3 < 2) {
            return null;
        }
        int iE = e(i3);
        long jMin = Long.MAX_VALUE;
        for (int i4 = 0; i4 < i3; i4++) {
            iE++;
            if (iE > i3) {
                iE = 1;
            }
            us1 us1Var = (us1) vs1Var.g.b(iE);
            if (us1Var != null && us1Var != this) {
                bvb bvbVar = us1Var.a;
                if (i2 != 3) {
                    bvbVar.getClass();
                    int i5 = bvb.d.get(bvbVar);
                    int i6 = bvb.c.get(bvbVar);
                    boolean z = i2 == 1;
                    while (true) {
                        if (i5 == i6 || (z && bvb.e.get(bvbVar) == 0)) {
                            tH = 0;
                            break;
                        }
                        int i7 = i5 + 1;
                        tH = bvbVar.h(i5, z);
                        if (tH != 0) {
                            break;
                        }
                        i5 = i7;
                    }
                } else {
                    tH = bvbVar.f();
                }
                Ref$ObjectRef ref$ObjectRef = this.b;
                if (tH != 0) {
                    ref$ObjectRef.element = tH;
                    jI = -1;
                } else {
                    jI = bvbVar.i(i2, ref$ObjectRef);
                }
                if (jI == -1) {
                    c8a c8aVar = (c8a) ref$ObjectRef.element;
                    ref$ObjectRef.element = null;
                    return c8aVar;
                }
                if (jI > 0) {
                    jMin = Math.min(jMin, jI);
                }
            }
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.e = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        long j;
        loop0: while (true) {
            boolean z = false;
            while (true) {
                if (vs1.j.get(this.f4318h) != 1) {
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState = this.c;
                    CoroutineScheduler$WorkerState coroutineScheduler$WorkerState2 = CoroutineScheduler$WorkerState.TERMINATED;
                    if (coroutineScheduler$WorkerState == coroutineScheduler$WorkerState2) {
                        break loop0;
                    }
                    c8a c8aVarA = a(this.g);
                    if (c8aVarA != null) {
                        this.e = 0L;
                        vs1 vs1Var = this.f4318h;
                        this.d = 0L;
                        if (this.c == CoroutineScheduler$WorkerState.PARKING) {
                            this.c = CoroutineScheduler$WorkerState.BLOCKING;
                        }
                        if (!c8aVarA.b) {
                            try {
                                c8aVarA.run();
                                break;
                            } catch (Throwable th) {
                                Thread threadCurrentThread = Thread.currentThread();
                                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
                                break;
                            }
                        }
                        if (i(CoroutineScheduler$WorkerState.BLOCKING) && !vs1Var.n() && !vs1Var.m(vs1.f4412i.get(vs1Var))) {
                            vs1Var.n();
                        }
                        try {
                            c8aVarA.run();
                        } catch (Throwable th2) {
                            Thread threadCurrentThread2 = Thread.currentThread();
                            threadCurrentThread2.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread2, th2);
                        }
                        vs1.f4412i.addAndGet(vs1Var, -2097152L);
                        if (this.c == coroutineScheduler$WorkerState2) {
                            break;
                        }
                        this.c = CoroutineScheduler$WorkerState.DORMANT;
                        break;
                    }
                    this.g = false;
                    if (this.e == 0) {
                        Object obj = this.nextParkedWorker;
                        ra2 ra2Var = vs1.k;
                        if (obj != ra2Var) {
                            f4317i.set(this, -1);
                            while (this.nextParkedWorker != vs1.k) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4317i;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                vs1 vs1Var2 = this.f4318h;
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = vs1.j;
                                if (atomicIntegerFieldUpdater2.get(vs1Var2) == 1) {
                                    break;
                                }
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState3 = this.c;
                                CoroutineScheduler$WorkerState coroutineScheduler$WorkerState4 = CoroutineScheduler$WorkerState.TERMINATED;
                                if (coroutineScheduler$WorkerState3 == coroutineScheduler$WorkerState4) {
                                    break;
                                }
                                i(CoroutineScheduler$WorkerState.PARKING);
                                Thread.interrupted();
                                if (this.d == 0) {
                                    j = 2097151;
                                    this.d = System.nanoTime() + this.f4318h.c;
                                } else {
                                    j = 2097151;
                                }
                                LockSupport.parkNanos(this.f4318h.c);
                                if (System.nanoTime() - this.d >= 0) {
                                    this.d = 0L;
                                    vs1 vs1Var3 = this.f4318h;
                                    synchronized (vs1Var3.g) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(vs1Var3) == 1)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater = vs1.f4412i;
                                                if (((int) (atomicLongFieldUpdater.get(vs1Var3) & j)) > vs1Var3.a) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i2 = this.indexInArray;
                                                        g(0);
                                                        vs1Var3.k(this, i2, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater.getAndDecrement(vs1Var3) & j);
                                                        if (andDecrement != i2) {
                                                            Object objB = vs1Var3.g.b(andDecrement);
                                                            objB.getClass();
                                                            us1 us1Var = (us1) objB;
                                                            vs1Var3.g.c(i2, us1Var);
                                                            us1Var.g(i2);
                                                            vs1Var3.k(us1Var, andDecrement, i2);
                                                        }
                                                        vs1Var3.g.c(andDecrement, null);
                                                        Unit unit = Unit.a;
                                                        this.c = coroutineScheduler$WorkerState4;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                    }
                                }
                            }
                        } else {
                            vs1 vs1Var4 = this.f4318h;
                            if (this.nextParkedWorker == ra2Var) {
                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = vs1.f4411h;
                                while (true) {
                                    long j2 = atomicLongFieldUpdater2.get(vs1Var4);
                                    int i3 = this.indexInArray;
                                    this.nextParkedWorker = vs1Var4.g.b((int) (j2 & 2097151));
                                    vs1 vs1Var5 = vs1Var4;
                                    if (vs1.f4411h.compareAndSet(vs1Var5, j2, ((j2 + 2097152) & (-2097152)) | ((long) i3))) {
                                        break;
                                    } else {
                                        vs1Var4 = vs1Var5;
                                    }
                                }
                            }
                        }
                    } else {
                        if (z) {
                            i(CoroutineScheduler$WorkerState.PARKING);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.e);
                            this.e = 0L;
                            break;
                        }
                        z = true;
                    }
                } else {
                    break loop0;
                }
            }
        }
        i(CoroutineScheduler$WorkerState.TERMINATED);
    }
}
