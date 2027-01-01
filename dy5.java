package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class dy5 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(dy5.class, Object.class, "_cur$volatile");
    public static final /* synthetic */ long b = cy5.a.objectFieldOffset(dy5.class.getDeclaredField("_cur$volatile"));
    private volatile /* synthetic */ Object _cur$volatile = new fy5(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            atomicReferenceFieldUpdater.getClass();
            fy5 fy5Var = (fy5) cy5.a.getObjectVolatile(this, b);
            int iA = fy5Var.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                jl5.v(atomicReferenceFieldUpdater, this, fy5Var, fy5Var.d());
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            atomicReferenceFieldUpdater.getClass();
            fy5 fy5Var = (fy5) cy5.a.getObjectVolatile(this, b);
            if (fy5Var.c()) {
                return;
            } else {
                jl5.v(atomicReferenceFieldUpdater, this, fy5Var, fy5Var.d());
            }
        }
    }

    public final int c() {
        a.getClass();
        fy5 fy5Var = (fy5) cy5.a.getObjectVolatile(this, b);
        fy5Var.getClass();
        long j = fy5.f.get(fy5Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            atomicReferenceFieldUpdater.getClass();
            fy5 fy5Var = (fy5) cy5.a.getObjectVolatile(this, b);
            Object objE = fy5Var.e();
            if (objE != fy5.g) {
                return objE;
            }
            jl5.v(atomicReferenceFieldUpdater, this, fy5Var, fy5Var.d());
        }
    }
}
