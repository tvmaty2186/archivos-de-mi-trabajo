package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class nm1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(nm1.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b;
    public static final /* synthetic */ long c;
    public static final /* synthetic */ long d;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Unsafe unsafe = cy5.a;
        c = unsafe.objectFieldOffset(nm1.class.getDeclaredField("_next$volatile"));
        b = AtomicReferenceFieldUpdater.newUpdater(nm1.class, Object.class, "_prev$volatile");
        d = unsafe.objectFieldOffset(nm1.class.getDeclaredField("_prev$volatile"));
    }

    public nm1(ca9 ca9Var) {
        this._prev$volatile = ca9Var;
    }

    public final void b() {
        b.getClass();
        cy5.a.putObjectVolatile(this, d, (Object) null);
    }

    public final nm1 c() {
        nm1 nm1VarF = f();
        while (nm1VarF != null && nm1VarF.g()) {
            b.getClass();
            nm1VarF = (nm1) cy5.a.getObjectVolatile(nm1VarF, d);
        }
        return nm1VarF;
    }

    public final nm1 d() {
        Object objE = e();
        if (objE == l8c.b) {
            return null;
        }
        return (nm1) objE;
    }

    public final Object e() {
        a.getClass();
        return cy5.a.getObjectVolatile(this, c);
    }

    public final nm1 f() {
        b.getClass();
        return (nm1) cy5.a.getObjectVolatile(this, d);
    }

    public abstract boolean g();

    public final void h() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Unsafe unsafe;
        Object objectVolatile;
        nm1 nm1VarD;
        if (d() == null) {
            return;
        }
        while (true) {
            nm1 nm1VarC = c();
            nm1 nm1VarD2 = d();
            nm1VarD2.getClass();
            while (nm1VarD2.g() && (nm1VarD = nm1VarD2.d()) != null) {
                nm1VarD2 = nm1VarD;
            }
            do {
                atomicReferenceFieldUpdater = b;
                atomicReferenceFieldUpdater.getClass();
                unsafe = cy5.a;
                objectVolatile = unsafe.getObjectVolatile(nm1VarD2, d);
            } while (!yz0.B(atomicReferenceFieldUpdater, nm1VarD2, objectVolatile, ((nm1) objectVolatile) == null ? null : nm1VarC));
            if (nm1VarC != null) {
                a.getClass();
                unsafe.putObjectVolatile(nm1VarC, c, nm1VarD2);
            }
            if (!nm1VarD2.g() || nm1VarD2.d() == null) {
                if (nm1VarC == null || !nm1VarC.g()) {
                    return;
                }
            }
        }
    }
}
