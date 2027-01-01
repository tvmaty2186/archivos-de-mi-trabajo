package kotlinx.coroutines.sync;

import defpackage.abc;
import defpackage.bb9;
import defpackage.ca9;
import defpackage.cb9;
import defpackage.cy5;
import defpackage.dv9;
import defpackage.elb;
import defpackage.fe;
import defpackage.gha;
import defpackage.gx8;
import defpackage.ij6;
import defpackage.l8c;
import defpackage.m55;
import defpackage.o52;
import defpackage.pa9;
import defpackage.ra2;
import defpackage.xz0;
import defpackage.yz0;
import defpackage.zz0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final /* synthetic */ AtomicReferenceFieldUpdater c = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d;
    public static final /* synthetic */ AtomicReferenceFieldUpdater e;
    public static final /* synthetic */ AtomicLongFieldUpdater f;
    public static final /* synthetic */ AtomicIntegerFieldUpdater g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ long f3516h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ long f3517i;
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final int a;
    public final fe b;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    static {
        Unsafe unsafe = cy5.a;
        f3516h = unsafe.objectFieldOffset(b.class.getDeclaredField("head$volatile"));
        d = AtomicLongFieldUpdater.newUpdater(b.class, "deqIdx$volatile");
        e = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "tail$volatile");
        f3517i = unsafe.objectFieldOffset(b.class.getDeclaredField("tail$volatile"));
        f = AtomicLongFieldUpdater.newUpdater(b.class, "enqIdx$volatile");
        g = AtomicIntegerFieldUpdater.newUpdater(b.class, "_availablePermits$volatile");
    }

    public b(int i2, int i3) {
        this.a = i2;
        if (i2 <= 0) {
            gha.i(dv9.h("Semaphore should have at least 1 permit, but had ", i2));
            throw null;
        }
        if (i3 < 0 || i3 > i2) {
            gha.i(dv9.h("The number of acquired permits should be in 0..", i2));
            throw null;
        }
        cb9 cb9Var = new cb9(0L, null, 2);
        this.head$volatile = cb9Var;
        this.tail$volatile = cb9Var;
        this._availablePermits$volatile = i2 - i3;
        this.b = new fe(this, 11);
    }

    public final Object c(ContinuationImpl continuationImpl) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int andDecrement;
        int i2;
        do {
            atomicIntegerFieldUpdater = g;
            andDecrement = atomicIntegerFieldUpdater.getAndDecrement(this);
            i2 = this.a;
        } while (andDecrement > i2);
        if (andDecrement > 0) {
            return Unit.a;
        }
        zz0 zz0VarZ = abc.z(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl));
        try {
            if (!d(zz0VarZ)) {
                while (true) {
                    int andDecrement2 = atomicIntegerFieldUpdater.getAndDecrement(this);
                    if (andDecrement2 <= i2) {
                        if (andDecrement2 > 0) {
                            zz0VarZ.w(Unit.a, this.b);
                            break;
                        }
                        if (d(zz0VarZ)) {
                            break;
                        }
                    }
                }
            }
            Object objS = zz0VarZ.s();
            if (objS == m55.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(continuationImpl);
            }
            if (objS != m55.getCOROUTINE_SUSPENDED()) {
                objS = Unit.a;
            }
            return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
        } catch (Throwable th) {
            zz0VarZ.D();
            throw th;
        }
    }

    public final boolean d(elb elbVar) {
        Object objI;
        long j;
        cb9 cb9Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
        atomicReferenceFieldUpdater.getClass();
        Unsafe unsafe = cy5.a;
        long j2 = f3517i;
        cb9 cb9Var2 = (cb9) unsafe.getObjectVolatile(this, j2);
        long andIncrement = f.getAndIncrement(this);
        SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1 = SemaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1.INSTANCE;
        long j3 = andIncrement / ((long) bb9.f);
        loop0: while (true) {
            objI = l8c.i(cb9Var2, j3, semaphoreAndMutexImpl$addAcquireToQueue$createNewSegment$1);
            if (l8c.o(objI)) {
                break;
            }
            ca9 ca9VarN = l8c.n(objI);
            while (true) {
                ca9 ca9Var = (ca9) cy5.a.getObjectVolatile(this, j2);
                j = j2;
                cb9Var = cb9Var2;
                if (ca9Var.e >= ca9VarN.e) {
                    break loop0;
                }
                if (!ca9VarN.m()) {
                    break;
                }
                if (ij6.D(atomicReferenceFieldUpdater, this, ca9Var, ca9VarN)) {
                    if (!ca9Var.i()) {
                        break loop0;
                    }
                    ca9Var.h();
                    break loop0;
                }
                if (ca9VarN.i()) {
                    ca9VarN.h();
                }
                cb9Var2 = cb9Var;
                j2 = j;
            }
            cb9Var2 = cb9Var;
            j2 = j;
        }
        cb9 cb9Var3 = (cb9) l8c.n(objI);
        AtomicReferenceArray atomicReferenceArray = cb9Var3.g;
        int i2 = (int) (andIncrement % ((long) bb9.f));
        if (ij6.A(atomicReferenceArray, i2, elbVar)) {
            elbVar.c(cb9Var3, i2);
            return true;
        }
        if (!yz0.v(atomicReferenceArray, i2, bb9.b, bb9.c)) {
            return false;
        }
        ((xz0) elbVar).w(Unit.a, this.b);
        return true;
    }

    public final void e() {
        int i2;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = g;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            int i3 = this.a;
            if (andIncrement >= i3) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= i3) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, i3));
                gx8.e(i3, "The number of released permits cannot be greater than ");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
        } while (!f());
    }

    public final boolean f() {
        Object objI;
        long j;
        cb9 cb9Var;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c;
        atomicReferenceFieldUpdater.getClass();
        Unsafe unsafe = cy5.a;
        long j2 = f3516h;
        cb9 cb9Var2 = (cb9) unsafe.getObjectVolatile(this, j2);
        long andIncrement = d.getAndIncrement(this);
        long j3 = andIncrement / ((long) bb9.f);
        SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1 = SemaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1.INSTANCE;
        loop0: while (true) {
            objI = l8c.i(cb9Var2, j3, semaphoreAndMutexImpl$tryResumeNextFromQueue$createNewSegment$1);
            if (l8c.o(objI)) {
                break;
            }
            ca9 ca9VarN = l8c.n(objI);
            while (true) {
                ca9 ca9Var = (ca9) cy5.a.getObjectVolatile(this, j2);
                j = j2;
                cb9Var = cb9Var2;
                if (ca9Var.e >= ca9VarN.e) {
                    break loop0;
                }
                if (!ca9VarN.m()) {
                    break;
                }
                if (ij6.D(atomicReferenceFieldUpdater, this, ca9Var, ca9VarN)) {
                    if (!ca9Var.i()) {
                        break loop0;
                    }
                    ca9Var.h();
                    break loop0;
                }
                if (ca9VarN.i()) {
                    ca9VarN.h();
                }
                cb9Var2 = cb9Var;
                j2 = j;
            }
            cb9Var2 = cb9Var;
            j2 = j;
        }
        cb9 cb9Var3 = (cb9) l8c.n(objI);
        AtomicReferenceArray atomicReferenceArray = cb9Var3.g;
        cb9Var3.b();
        if (cb9Var3.e <= j3) {
            int i2 = (int) (andIncrement % ((long) bb9.f));
            Object andSet = atomicReferenceArray.getAndSet(i2, bb9.b);
            if (andSet == null) {
                int i3 = bb9.a;
                for (int i4 = 0; i4 < i3; i4++) {
                    if (atomicReferenceArray.get(i2) == bb9.c) {
                        return true;
                    }
                }
                return !yz0.v(atomicReferenceArray, i2, bb9.b, bb9.d);
            }
            if (andSet != bb9.e) {
                if (!(andSet instanceof xz0)) {
                    if (andSet instanceof pa9) {
                        return ((kotlinx.coroutines.selects.a) ((pa9) andSet)).i(this, Unit.a);
                    }
                    o52.g(andSet, "unexpected: ");
                    return false;
                }
                xz0 xz0Var = (xz0) andSet;
                ra2 ra2VarU = xz0Var.u(Unit.a, this.b);
                if (ra2VarU != null) {
                    xz0Var.q(ra2VarU);
                    return true;
                }
            }
        }
        return false;
    }
}
