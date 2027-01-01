package kotlinx.coroutines.internal;

import defpackage.cy5;
import defpackage.fi5;
import defpackage.fs8;
import defpackage.fu5;
import defpackage.jl5;
import defpackage.r32;
import defpackage.z57;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.PropertyReference0Impl;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class a {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ AtomicReferenceFieldUpdater c;
    public static final /* synthetic */ long d;
    public static final /* synthetic */ long e;
    public static final /* synthetic */ long f;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Unsafe unsafe = cy5.a;
        d = unsafe.objectFieldOffset(a.class.getDeclaredField("_next$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_prev$volatile");
        e = unsafe.objectFieldOffset(a.class.getDeclaredField("_prev$volatile"));
        c = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_removedRef$volatile");
        f = unsafe.objectFieldOffset(a.class.getDeclaredField("_removedRef$volatile"));
    }

    public static a g(a aVar) {
        while (aVar.l()) {
            b.getClass();
            aVar = (a) cy5.a.getObjectVolatile(aVar, e);
        }
        return aVar;
    }

    public final boolean c(a aVar, int i2) {
        a aVarK;
        do {
            aVarK = k();
            if (aVarK instanceof fu5) {
                return (((fu5) aVarK).g & i2) == 0 && aVarK.c(aVar, i2);
            }
        } while (!aVarK.d(aVar, this));
        return true;
    }

    public final boolean d(a aVar, a aVar2) {
        b.getClass();
        Unsafe unsafe = cy5.a;
        unsafe.putObjectVolatile(aVar, e, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.getClass();
        unsafe.putObjectVolatile(aVar, d, aVar2);
        if (!jl5.A(atomicReferenceFieldUpdater, this, aVar2, aVar)) {
            return false;
        }
        aVar.h(aVar2);
        return true;
    }

    public final void e(z57 z57Var) {
        b.getClass();
        Unsafe unsafe = cy5.a;
        unsafe.putObjectVolatile(z57Var, e, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
        atomicReferenceFieldUpdater.getClass();
        unsafe.putObjectVolatile(z57Var, d, this);
        while (i() == this) {
            fi5 fi5Var = (fi5) this;
            if (jl5.y(atomicReferenceFieldUpdater, fi5Var, fi5Var, z57Var)) {
                z57Var.h(this);
                return;
            }
        }
    }

    public final a f() {
        a aVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objectVolatile;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b;
            atomicReferenceFieldUpdater2.getClass();
            Unsafe unsafe = cy5.a;
            long j = e;
            a aVar2 = (a) unsafe.getObjectVolatile(this, j);
            aVar = aVar2;
            while (true) {
                a aVar3 = null;
                while (true) {
                    atomicReferenceFieldUpdater = a;
                    atomicReferenceFieldUpdater.getClass();
                    jl5.x(aVar);
                    Unsafe unsafe2 = cy5.a;
                    objectVolatile = unsafe2.getObjectVolatile(aVar, d);
                    if (objectVolatile == this) {
                        if (aVar2 != aVar && !jl5.B(atomicReferenceFieldUpdater2, this, aVar2, aVar)) {
                            break;
                        }
                        break;
                    }
                    if (l()) {
                        return null;
                    }
                    if (!(objectVolatile instanceof fs8)) {
                        objectVolatile.getClass();
                        aVar3 = aVar;
                        aVar = (a) objectVolatile;
                    } else {
                        if (aVar3 != null) {
                            break;
                        }
                        jl5.x(aVar);
                        aVar = (a) unsafe2.getObjectVolatile(aVar, j);
                    }
                }
                if (!jl5.C(atomicReferenceFieldUpdater, aVar3, aVar, ((fs8) objectVolatile).a)) {
                    break;
                }
                aVar = aVar3;
            }
        }
        return aVar;
    }

    public final void h(a aVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        a aVar2;
        do {
            atomicReferenceFieldUpdater = b;
            atomicReferenceFieldUpdater.getClass();
            jl5.x(aVar);
            aVar2 = (a) cy5.a.getObjectVolatile(aVar, e);
            if (i() != aVar) {
                return;
            }
        } while (!jl5.D(atomicReferenceFieldUpdater, aVar, aVar2, this));
        if (l()) {
            aVar.f();
        }
    }

    public final Object i() {
        a.getClass();
        return cy5.a.getObjectVolatile(this, d);
    }

    public final a j() {
        Object objI = i();
        fs8 fs8Var = objI instanceof fs8 ? (fs8) objI : null;
        if (fs8Var != null) {
            return fs8Var.a;
        }
        objI.getClass();
        return (a) objI;
    }

    public final a k() {
        a aVarF = f();
        if (aVarF != null) {
            return aVarF;
        }
        b.getClass();
        return g((a) cy5.a.getObjectVolatile(this, e));
    }

    public boolean l() {
        return i() instanceof fs8;
    }

    public final fs8 m() {
        c.getClass();
        Unsafe unsafe = cy5.a;
        long j = f;
        fs8 fs8Var = (fs8) unsafe.getObjectVolatile(this, j);
        if (fs8Var != null) {
            return fs8Var;
        }
        fs8 fs8Var2 = new fs8(this);
        unsafe.putObjectVolatile(this, j, fs8Var2);
        return fs8Var2;
    }

    public String toString() {
        return new PropertyReference0Impl(this) { // from class: kotlinx.coroutines.internal.LockFreeLinkedListNode$toString$1
            @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
            public Object get() {
                return this.receiver.getClass().getSimpleName();
            }
        } + '@' + r32.p(this);
    }
}
