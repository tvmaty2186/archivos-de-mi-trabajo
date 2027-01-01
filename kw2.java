package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DispatchException;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class kw2 extends lw2 implements CoroutineStackFrame, Continuation {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3529h = AtomicReferenceFieldUpdater.newUpdater(kw2.class, Object.class, "_reusableCancellableContinuation$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ long f3530i = cy5.a.objectFieldOffset(kw2.class.getDeclaredField("_reusableCancellableContinuation$volatile"));
    private volatile /* synthetic */ Object _reusableCancellableContinuation$volatile;
    public final ns1 d;
    public final Continuation e;
    public Object f;
    public final Object g;

    public kw2(ns1 ns1Var, Continuation continuation) {
        super(-1);
        this.d = ns1Var;
        this.e = continuation;
        this.f = xz8.b;
        this.g = tba.b(continuation.getContext());
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.e;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.e.getContext();
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.lw2
    public final Object i() {
        Object obj = this.f;
        this.f = xz8.b;
        return obj;
    }

    public final void j() {
        do {
            f3529h.getClass();
        } while (cy5.a.getObjectVolatile(this, f3530i) == xz8.c);
    }

    public final zz0 k() {
        ra2 ra2Var = xz8.c;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3529h;
            atomicReferenceFieldUpdater.getClass();
            Unsafe unsafe = cy5.a;
            long j = f3530i;
            Object objectVolatile = unsafe.getObjectVolatile(this, j);
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(this, j, ra2Var);
                return null;
            }
            if (objectVolatile instanceof zz0) {
                if (y02.w(atomicReferenceFieldUpdater, this, objectVolatile)) {
                    return (zz0) objectVolatile;
                }
            } else if (objectVolatile != ra2Var && !(objectVolatile instanceof Throwable)) {
                o52.g(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
    }

    public final zz0 l() {
        f3529h.getClass();
        Object objectVolatile = cy5.a.getObjectVolatile(this, f3530i);
        if (objectVolatile instanceof zz0) {
            return (zz0) objectVolatile;
        }
        return null;
    }

    public final boolean m() {
        f3529h.getClass();
        return cy5.a.getObjectVolatile(this, f3530i) != null;
    }

    public final boolean n(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3529h;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, f3530i);
            if (Intrinsics.b(objectVolatile, xz8.c)) {
                if (y02.D(atomicReferenceFieldUpdater, this, th)) {
                    return true;
                }
            } else {
                if (objectVolatile instanceof Throwable) {
                    return true;
                }
                if (y02.C(atomicReferenceFieldUpdater, this, objectVolatile)) {
                    return false;
                }
            }
        }
    }

    public final Throwable o(zz0 zz0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f3529h;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, f3530i);
            if (objectVolatile != xz8.c) {
                if (!(objectVolatile instanceof Throwable)) {
                    o52.g(objectVolatile, "Inconsistent state ");
                    return null;
                }
                Throwable th = (Throwable) objectVolatile;
                if (y02.x(atomicReferenceFieldUpdater, this, th)) {
                    return th;
                }
                zg0.p("Failed requirement.");
                return null;
            }
        } while (!y02.v(atomicReferenceFieldUpdater, this, zz0Var));
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) throws DispatchException {
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        Object sj1Var = thM809exceptionOrNullimpl == null ? obj : new sj1(thM809exceptionOrNullimpl);
        Continuation continuation = this.e;
        CoroutineContext context = continuation.getContext();
        ns1 ns1Var = this.d;
        if (xz8.L(ns1Var, context)) {
            this.f = sj1Var;
            this.c = 0;
            xz8.K(ns1Var, continuation.getContext(), this);
            return;
        }
        pc3 pc3VarA = xba.a();
        if (pc3VarA.b >= 4294967296L) {
            this.f = sj1Var;
            this.c = 0;
            pc3VarA.u0(this);
            return;
        }
        pc3VarA.v0(true);
        try {
            CoroutineContext context2 = continuation.getContext();
            Object objC = tba.c(context2, this.g);
            try {
                continuation.resumeWith(obj);
                Unit unit = Unit.a;
                tba.a(context2, objC);
                while (pc3VarA.A0()) {
                }
            } catch (Throwable th) {
                tba.a(context2, objC);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                h(th2);
            } finally {
                pc3VarA.n0(true);
            }
        }
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.d + ", " + r32.K(this.e) + ']';
    }

    @Override // defpackage.lw2
    public final Continuation e() {
        return this;
    }
}
