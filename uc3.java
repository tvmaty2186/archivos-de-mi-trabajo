package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import kotlin.coroutines.CoroutineContext;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class uc3 extends pc3 implements sc2 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(uc3.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4279h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ long f4280i;
    public static final /* synthetic */ long j;
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    static {
        Unsafe unsafe = cy5.a;
        j = unsafe.objectFieldOffset(uc3.class.getDeclaredField("_queue$volatile"));
        g = AtomicReferenceFieldUpdater.newUpdater(uc3.class, Object.class, "_delayed$volatile");
        f4280i = unsafe.objectFieldOffset(uc3.class.getDeclaredField("_delayed$volatile"));
        f4279h = AtomicIntegerFieldUpdater.newUpdater(uc3.class, "_isCompleted$volatile");
    }

    public final void B0() {
        ra2 ra2Var = l8c.d;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                if (y02.y(atomicReferenceFieldUpdater, this)) {
                    return;
                }
            } else if (objectVolatile instanceof fy5) {
                ((fy5) objectVolatile).c();
                return;
            } else {
                if (objectVolatile == ra2Var) {
                    return;
                }
                fy5 fy5Var = new fy5(8, true);
                fy5Var.a((Runnable) objectVolatile);
                if (y02.A(atomicReferenceFieldUpdater, this, objectVolatile, fy5Var)) {
                    return;
                }
            }
        }
    }

    public final Runnable C0() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                return null;
            }
            if (objectVolatile instanceof fy5) {
                fy5 fy5Var = (fy5) objectVolatile;
                Object objE = fy5Var.e();
                if (objE != fy5.g) {
                    return (Runnable) objE;
                }
                y02.u(atomicReferenceFieldUpdater, this, objectVolatile, fy5Var.d());
            } else {
                if (objectVolatile == l8c.d) {
                    return null;
                }
                if (y02.z(atomicReferenceFieldUpdater, this, objectVolatile)) {
                    return (Runnable) objectVolatile;
                }
            }
        }
    }

    public void D0(Runnable runnable) {
        E0();
        if (!F0(runnable)) {
            v72.k.D0(runnable);
            return;
        }
        Thread threadH0 = H0();
        if (Thread.currentThread() != threadH0) {
            LockSupport.unpark(threadH0);
        }
    }

    public final void E0() {
        sc3 sc3VarB;
        g.getClass();
        tc3 tc3Var = (tc3) cy5.a.getObjectVolatile(this, f4280i);
        if (tc3Var == null || bca.b.get(tc3Var) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (tc3Var) {
                try {
                    sc3[] sc3VarArr = tc3Var.a;
                    sc3VarB = null;
                    sc3 sc3Var = sc3VarArr != null ? sc3VarArr[0] : null;
                    if (sc3Var != null) {
                        sc3VarB = ((jNanoTime - sc3Var.a) > 0L ? 1 : ((jNanoTime - sc3Var.a) == 0L ? 0 : -1)) >= 0 ? F0(sc3Var) : false ? tc3Var.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (sc3VarB != null);
    }

    public final boolean F0(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (f4279h.get(this) == 1) {
                return false;
            }
            if (objectVolatile == null) {
                if (y02.B(atomicReferenceFieldUpdater, this, runnable)) {
                    return true;
                }
            } else if (objectVolatile instanceof fy5) {
                fy5 fy5Var = (fy5) objectVolatile;
                int iA = fy5Var.a(runnable);
                if (iA == 0) {
                    return true;
                }
                if (iA == 1) {
                    y02.u(atomicReferenceFieldUpdater, this, objectVolatile, fy5Var.d());
                } else if (iA == 2) {
                    return false;
                }
            } else {
                if (objectVolatile == l8c.d) {
                    return false;
                }
                fy5 fy5Var2 = new fy5(8, true);
                fy5Var2.a((Runnable) objectVolatile);
                fy5Var2.a(runnable);
                if (y02.A(atomicReferenceFieldUpdater, this, objectVolatile, fy5Var2)) {
                    return true;
                }
            }
        }
    }

    public final long G0() {
        sc3 sc3Var;
        iy iyVar = this.d;
        if (((iyVar == null || iyVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
            f.getClass();
            Unsafe unsafe = cy5.a;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fy5) {
                    long j2 = fy5.f.get((fy5) objectVolatile);
                    if (((int) (1073741823 & j2)) != ((int) ((j2 & 1152921503533105152L) >> 30))) {
                        return 0L;
                    }
                } else if (objectVolatile == l8c.d) {
                    return Long.MAX_VALUE;
                }
            }
            g.getClass();
            tc3 tc3Var = (tc3) unsafe.getObjectVolatile(this, f4280i);
            if (tc3Var != null) {
                synchronized (tc3Var) {
                    sc3[] sc3VarArr = tc3Var.a;
                    sc3Var = sc3VarArr != null ? sc3VarArr[0] : null;
                }
                if (sc3Var != null) {
                    long jNanoTime = sc3Var.a - System.nanoTime();
                    if (jNanoTime >= 0) {
                        return jNanoTime;
                    }
                }
            }
            return Long.MAX_VALUE;
        }
        return 0L;
    }

    public abstract Thread H0();

    public final boolean I0() {
        iy iyVar = this.d;
        if (iyVar != null ? iyVar.isEmpty() : true) {
            g.getClass();
            Unsafe unsafe = cy5.a;
            tc3 tc3Var = (tc3) unsafe.getObjectVolatile(this, f4280i);
            if (tc3Var != null && bca.b.get(tc3Var) != 0) {
                return false;
            }
            f.getClass();
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile != null) {
                if (objectVolatile instanceof fy5) {
                    long j2 = fy5.f.get((fy5) objectVolatile);
                    return ((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30));
                }
                if (objectVolatile == l8c.d) {
                }
            }
            return true;
        }
        return false;
    }

    public void J0(long j2, sc3 sc3Var) {
        v72.k.M0(j2, sc3Var);
    }

    public final void K0() {
        sc3 sc3VarB;
        long jNanoTime = System.nanoTime();
        while (true) {
            g.getClass();
            tc3 tc3Var = (tc3) cy5.a.getObjectVolatile(this, f4280i);
            if (tc3Var == null) {
                return;
            }
            synchronized (tc3Var) {
                sc3VarB = bca.b.get(tc3Var) > 0 ? tc3Var.b(0) : null;
            }
            if (sc3VarB == null) {
                return;
            } else {
                J0(jNanoTime, sc3VarB);
            }
        }
    }

    public final void L0() {
        f.getClass();
        Unsafe unsafe = cy5.a;
        unsafe.putObjectVolatile(this, j, (Object) null);
        g.getClass();
        unsafe.putObjectVolatile(this, f4280i, (Object) null);
    }

    public final void M0(long j2, sc3 sc3Var) {
        Thread threadH0;
        int iN0 = N0(j2, sc3Var);
        if (iN0 == 0) {
            if (!O0(sc3Var) || Thread.currentThread() == (threadH0 = H0())) {
                return;
            }
            LockSupport.unpark(threadH0);
            return;
        }
        if (iN0 == 1) {
            J0(j2, sc3Var);
        } else {
            if (iN0 == 2) {
                return;
            }
            j2b.h("unexpected result");
        }
    }

    public final int N0(long j2, sc3 sc3Var) {
        if (f4279h.get(this) == 1) {
            return 1;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
        atomicReferenceFieldUpdater.getClass();
        Unsafe unsafe = cy5.a;
        long j3 = f4280i;
        tc3 tc3Var = (tc3) unsafe.getObjectVolatile(this, j3);
        if (tc3Var == null) {
            tc3 tc3Var2 = new tc3();
            tc3Var2.c = j2;
            y02.t(atomicReferenceFieldUpdater, this, tc3Var2);
            Object objectVolatile = unsafe.getObjectVolatile(this, j3);
            objectVolatile.getClass();
            tc3Var = (tc3) objectVolatile;
        }
        return sc3Var.d(j2, tc3Var, this);
    }

    public final boolean O0(sc3 sc3Var) {
        g.getClass();
        tc3 tc3Var = (tc3) cy5.a.getObjectVolatile(this, f4280i);
        sc3 sc3Var2 = null;
        if (tc3Var != null) {
            synchronized (tc3Var) {
                sc3[] sc3VarArr = tc3Var.a;
                sc3Var2 = sc3VarArr != null ? sc3VarArr[0] : null;
            }
        }
        return sc3Var2 == sc3Var;
    }

    @Override // defpackage.sc2
    public final void a(long j2, zz0 zz0Var) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j2;
        }
        if (j3 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            qc3 qc3Var = new qc3(this, j3 + jNanoTime, zz0Var);
            M0(jNanoTime, qc3Var);
            zz0Var.z(new nz0(qc3Var, 1));
        }
    }

    @Override // defpackage.sc2
    public dx2 c(long j2, qda qdaVar, CoroutineContext coroutineContext) {
        return hya.R(j2, qdaVar, coroutineContext);
    }

    @Override // defpackage.ns1
    public final void d(CoroutineContext coroutineContext, Runnable runnable) {
        D0(runnable);
    }

    @Override // defpackage.pc3
    public void shutdown() {
        xba.a.set(null);
        f4279h.set(this, 1);
        B0();
        while (z0() <= 0) {
        }
        K0();
    }

    @Override // defpackage.pc3
    public final long z0() {
        if (A0()) {
            return 0L;
        }
        E0();
        Runnable runnableC0 = C0();
        if (runnableC0 == null) {
            return G0();
        }
        runnableC0.run();
        return 0L;
    }
}
