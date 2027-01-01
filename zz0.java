package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.CoroutineStackFrame;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CompletionHandlerException;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.c;
import kotlinx.coroutines.d;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class zz0 extends lw2 implements xz0, CoroutineStackFrame, elb {
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(zz0.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(zz0.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f4785h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ long f4786i;
    public static final /* synthetic */ long j;
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final Continuation d;
    public final CoroutineContext e;

    static {
        Unsafe unsafe = cy5.a;
        j = unsafe.objectFieldOffset(zz0.class.getDeclaredField("_state$volatile"));
        f4785h = AtomicReferenceFieldUpdater.newUpdater(zz0.class, Object.class, "_parentHandle$volatile");
        f4786i = unsafe.objectFieldOffset(zz0.class.getDeclaredField("_parentHandle$volatile"));
    }

    public zz0(int i2, Continuation continuation) {
        super(i2);
        this.d = continuation;
        this.e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = z5.a;
    }

    public static void B(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public static Object I(g67 g67Var, Object obj, int i2, u44 u44Var) {
        if (obj instanceof sj1) {
            return obj;
        }
        if (i2 != 1 && i2 != 2) {
            return obj;
        }
        if (u44Var != null || (g67Var instanceof oz0)) {
            return new rj1(obj, g67Var instanceof oz0 ? (oz0) g67Var : null, u44Var, (Throwable) null, 16);
        }
        return obj;
    }

    public final boolean A() {
        if (this.c != 2) {
            return false;
        }
        Continuation continuation = this.d;
        continuation.getClass();
        return ((kw2) continuation).m();
    }

    public String C() {
        return "CancellableContinuation";
    }

    public final void D() {
        Throwable thO;
        Continuation continuation = this.d;
        kw2 kw2Var = continuation instanceof kw2 ? (kw2) continuation : null;
        if (kw2Var == null || (thO = kw2Var.o(this)) == null) {
            return;
        }
        m();
        a(thO);
    }

    public final boolean E() {
        g.getClass();
        Unsafe unsafe = cy5.a;
        long j2 = j;
        Object objectVolatile = unsafe.getObjectVolatile(this, j2);
        if ((objectVolatile instanceof rj1) && ((rj1) objectVolatile).d != null) {
            m();
            return false;
        }
        f.set(this, 536870911);
        unsafe.putObjectVolatile(this, j2, z5.a);
        return true;
    }

    public final void F(Object obj, Function1 function1) throws DispatchException {
        G(obj, this.c, function1 != null ? new fe(function1, 2) : null);
    }

    public final void G(Object obj, int i2, u44 u44Var) throws DispatchException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g67 g67Var;
        do {
            atomicReferenceFieldUpdater = g;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof g67)) {
                if (objectVolatile instanceof c01) {
                    c01 c01Var = (c01) objectVolatile;
                    if (c01Var.c()) {
                        if (u44Var != null) {
                            k(u44Var, c01Var.a, obj);
                            return;
                        }
                        return;
                    }
                }
                o52.g(obj, "Already resumed, but proposed with update ");
                return;
            }
            g67Var = (g67) objectVolatile;
        } while (!yz0.y(atomicReferenceFieldUpdater, this, g67Var, I(g67Var, obj, i2, u44Var)));
        if (!A()) {
            m();
        }
        n(i2);
    }

    public final void H(ns1 ns1Var, Unit unit) throws DispatchException {
        Continuation continuation = this.d;
        kw2 kw2Var = continuation instanceof kw2 ? (kw2) continuation : null;
        G(unit, (kw2Var != null ? kw2Var.d : null) == ns1Var ? 4 : this.c, null);
    }

    public final ra2 J(Object obj, u44 u44Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g67 g67Var;
        ra2 ra2Var = r32.a;
        do {
            atomicReferenceFieldUpdater = g;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof g67)) {
                return null;
            }
            g67Var = (g67) objectVolatile;
        } while (!yz0.y(atomicReferenceFieldUpdater, this, g67Var, I(g67Var, obj, this.c, u44Var)));
        if (!A()) {
            m();
        }
        return ra2Var;
    }

    @Override // defpackage.xz0
    public final boolean a(Throwable th) throws DispatchException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objectVolatile;
        g67 g67Var;
        do {
            atomicReferenceFieldUpdater = g;
            atomicReferenceFieldUpdater.getClass();
            objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (!(objectVolatile instanceof g67)) {
                return false;
            }
            g67Var = (g67) objectVolatile;
        } while (!yz0.x(atomicReferenceFieldUpdater, this, g67Var, new c01(this, th, (objectVolatile instanceof oz0) || (objectVolatile instanceof ca9))));
        if (g67Var instanceof oz0) {
            j((oz0) objectVolatile, th);
        } else if (g67Var instanceof ca9) {
            l((ca9) objectVolatile, th);
        }
        if (!A()) {
            m();
        }
        n(this.c);
        return true;
    }

    @Override // defpackage.elb
    public final void c(ca9 ca9Var, int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                j2b.h("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        z(ca9Var);
    }

    @Override // defpackage.lw2
    public final void d(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (objectVolatile instanceof g67) {
                j2b.h("Not completed");
                return;
            }
            if (objectVolatile instanceof sj1) {
                return;
            }
            if (objectVolatile instanceof rj1) {
                rj1 rj1Var = (rj1) objectVolatile;
                if (rj1Var.e != null) {
                    j2b.h("Must be called at most once");
                    return;
                }
                if (v10.x(atomicReferenceFieldUpdater, this, rj1Var, rj1.a(rj1Var, null, cancellationException, 15))) {
                    oz0 oz0Var = rj1Var.b;
                    if (oz0Var != null) {
                        j(oz0Var, cancellationException);
                    }
                    u44 u44Var = rj1Var.c;
                    if (u44Var != null) {
                        k(u44Var, cancellationException, rj1Var.a);
                        return;
                    }
                    return;
                }
                cancellationException2 = cancellationException;
            } else {
                cancellationException2 = cancellationException;
                if (yz0.z(atomicReferenceFieldUpdater, this, objectVolatile, new rj1(objectVolatile, (oz0) null, (u44) null, cancellationException2, 14))) {
                    return;
                }
            }
            cancellationException = cancellationException2;
        }
    }

    @Override // defpackage.lw2
    public final Continuation e() {
        return this.d;
    }

    @Override // defpackage.lw2
    public final Throwable f(Object obj) {
        Throwable thF = super.f(obj);
        if (thF != null) {
            return thF;
        }
        return null;
    }

    @Override // defpackage.lw2
    public final Object g(Object obj) {
        return obj instanceof rj1 ? ((rj1) obj).a : obj;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final CoroutineStackFrame getCallerFrame() {
        Continuation continuation = this.d;
        if (continuation instanceof CoroutineStackFrame) {
            return (CoroutineStackFrame) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final CoroutineContext getContext() {
        return this.e;
    }

    @Override // kotlin.coroutines.jvm.internal.CoroutineStackFrame
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.lw2
    public final Object i() {
        return t();
    }

    @Override // defpackage.xz0
    public final boolean isActive() {
        return t() instanceof g67;
    }

    public final void j(oz0 oz0Var, Throwable th) {
        try {
            oz0Var.a(th);
        } catch (Throwable th2) {
            te6.j0(this.e, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void k(u44 u44Var, Throwable th, Object obj) {
        CoroutineContext coroutineContext = this.e;
        try {
            u44Var.invoke(th, obj, coroutineContext);
        } catch (Throwable th2) {
            te6.j0(coroutineContext, new CompletionHandlerException("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void l(ca9 ca9Var, Throwable th) {
        CoroutineContext coroutineContext = this.e;
        int i2 = f.get(this) & 536870911;
        if (i2 == 536870911) {
            j2b.h("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            ca9Var.k(i2, coroutineContext);
        } catch (Throwable th2) {
            te6.j0(coroutineContext, new CompletionHandlerException("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void m() {
        dx2 dx2VarR = r();
        if (dx2VarR == null) {
            return;
        }
        dx2VarR.dispose();
        f4785h.getClass();
        cy5.a.putObjectVolatile(this, f4786i, b67.a);
    }

    public final void n(int i2) throws DispatchException {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    j2b.h("Already resumed");
                    return;
                }
                boolean z = i2 == 4;
                Continuation continuation = this.d;
                if (!z && (continuation instanceof kw2)) {
                    boolean z2 = i2 == 1 || i2 == 2;
                    int i5 = this.c;
                    if (z2 == (i5 == 1 || i5 == 2)) {
                        kw2 kw2Var = (kw2) continuation;
                        ns1 ns1Var = kw2Var.d;
                        CoroutineContext context = kw2Var.e.getContext();
                        if (xz8.L(ns1Var, context)) {
                            xz8.K(ns1Var, context, this);
                            return;
                        }
                        pc3 pc3VarA = xba.a();
                        if (pc3VarA.b >= 4294967296L) {
                            pc3VarA.u0(this);
                            return;
                        }
                        pc3VarA.v0(true);
                        try {
                            ki1.J(this, continuation, true);
                            do {
                            } while (pc3VarA.A0());
                        } catch (Throwable th) {
                            try {
                                h(th);
                            } finally {
                                pc3VarA.n0(true);
                            }
                        }
                        return;
                    }
                }
                ki1.J(this, continuation, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public Throwable o(d dVar) {
        return dVar.Z();
    }

    @Override // defpackage.xz0
    public final void q(Object obj) throws DispatchException {
        n(this.c);
    }

    public final dx2 r() {
        f4785h.getClass();
        return (dx2) cy5.a.getObjectVolatile(this, f4786i);
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(obj);
        if (thM809exceptionOrNullimpl != null) {
            obj = new sj1(thM809exceptionOrNullimpl);
        }
        G(obj, this.c, null);
    }

    public final Object s() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        xh5 xh5Var;
        boolean zA = A();
        do {
            atomicIntegerFieldUpdater = f;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    j2b.h("Already suspended");
                    return null;
                }
                if (zA) {
                    D();
                }
                Object objT = t();
                if (objT instanceof sj1) {
                    throw ((sj1) objT).a;
                }
                int i4 = this.c;
                if ((i4 != 1 && i4 != 2) || (xh5Var = (xh5) this.e.get(xj6.f4567h)) == null || xh5Var.isActive()) {
                    return g(objT);
                }
                CancellationException cancellationExceptionZ = xh5Var.Z();
                d(cancellationExceptionZ);
                throw cancellationExceptionZ;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (r() == null) {
            x();
        }
        if (zA) {
            D();
        }
        return m55.getCOROUTINE_SUSPENDED();
    }

    public final Object t() {
        g.getClass();
        return cy5.a.getObjectVolatile(this, j);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(C());
        sb.append('(');
        sb.append(r32.K(this.d));
        sb.append("){");
        Object objT = t();
        if (objT instanceof g67) {
            str = "Active";
        } else {
            str = objT instanceof c01 ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(r32.p(this));
        return sb.toString();
    }

    @Override // defpackage.xz0
    public final ra2 u(Object obj, u44 u44Var) {
        return J(obj, u44Var);
    }

    public final void v() {
        dx2 dx2VarX = x();
        if (dx2VarX == null || (t() instanceof g67)) {
            return;
        }
        dx2VarX.dispose();
        f4785h.getClass();
        cy5.a.putObjectVolatile(this, f4786i, b67.a);
    }

    @Override // defpackage.xz0
    public final void w(Object obj, u44 u44Var) throws DispatchException {
        G(obj, this.c, u44Var);
    }

    public final dx2 x() {
        xh5 xh5Var = (xh5) this.e.get(xj6.f4567h);
        if (xh5Var == null) {
            return null;
        }
        dx2 dx2VarG = c.g(xh5Var, new b61(this));
        v10.u(f4785h, this, dx2VarG);
        return dx2VarG;
    }

    public final void y(Function1 function1) {
        z(new nz0(function1, 0));
    }

    public final void z(g67 g67Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            atomicReferenceFieldUpdater.getClass();
            Object objectVolatile = cy5.a.getObjectVolatile(this, j);
            if (objectVolatile instanceof z5) {
                if (yz0.w(atomicReferenceFieldUpdater, this, (z5) objectVolatile, g67Var)) {
                    return;
                }
            } else {
                if ((objectVolatile instanceof oz0) || (objectVolatile instanceof ca9)) {
                    B(g67Var, objectVolatile);
                    throw null;
                }
                if (objectVolatile instanceof sj1) {
                    sj1 sj1Var = (sj1) objectVolatile;
                    if (!sj1Var.b()) {
                        B(g67Var, objectVolatile);
                        throw null;
                    }
                    if (objectVolatile instanceof c01) {
                        Throwable th = sj1Var.a;
                        if (g67Var instanceof oz0) {
                            j((oz0) g67Var, th);
                            return;
                        } else {
                            g67Var.getClass();
                            l((ca9) g67Var, th);
                            return;
                        }
                    }
                    return;
                }
                if (objectVolatile instanceof rj1) {
                    rj1 rj1Var = (rj1) objectVolatile;
                    if (rj1Var.b != null) {
                        B(g67Var, objectVolatile);
                        throw null;
                    }
                    if (g67Var instanceof ca9) {
                        return;
                    }
                    g67Var.getClass();
                    oz0 oz0Var = (oz0) g67Var;
                    Throwable th2 = rj1Var.e;
                    if (th2 != null) {
                        j(oz0Var, th2);
                        return;
                    } else if (v10.x(atomicReferenceFieldUpdater, this, rj1Var, rj1.a(rj1Var, oz0Var, null, 29))) {
                        return;
                    }
                } else {
                    if (g67Var instanceof ca9) {
                        return;
                    }
                    g67Var.getClass();
                    if (yz0.z(atomicReferenceFieldUpdater, this, objectVolatile, new rj1(objectVolatile, (oz0) g67Var, (u44) null, (Throwable) null, 28))) {
                        return;
                    }
                }
            }
        }
    }
}
