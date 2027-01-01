package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class fy5 {
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    public final int a;
    public final boolean b;
    public final int c;
    public final /* synthetic */ AtomicReferenceArray d;
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(fy5.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ long f2808h = cy5.a.objectFieldOffset(fy5.class.getDeclaredField("_next$volatile"));
    public static final /* synthetic */ AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(fy5.class, "_state$volatile");
    public static final ra2 g = new ra2("REMOVE_FROZEN");

    public fy5(int i2, boolean z) {
        this.a = i2;
        this.b = z;
        int i3 = i2 - 1;
        this.c = i3;
        this.d = new AtomicReferenceArray(i2);
        if (i3 > 1073741823) {
            j2b.h("Check failed.");
            throw null;
        }
        if ((i2 & i3) == 0) {
            return;
        }
        j2b.h("Check failed.");
        throw null;
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i2 = (int) (1073741823 & j);
            int i3 = (int) ((1152921503533105152L & j) >> 30);
            int i4 = this.c;
            if (((i3 + 2) & i4) == (i2 & i4)) {
                return 1;
            }
            boolean z = this.b;
            AtomicReferenceArray atomicReferenceArray = this.d;
            if (z || atomicReferenceArray.get(i3 & i4) == null) {
                fy5 fy5Var = this;
                if (f.compareAndSet(fy5Var, j, ((-1152921503533105153L) & j) | (((long) ((i3 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i3 & i4, obj);
                    fy5 fy5VarD = fy5Var;
                    while (true) {
                        if ((atomicLongFieldUpdater.get(fy5VarD) & 1152921504606846976L) == 0) {
                            return 0;
                        }
                        fy5VarD = fy5VarD.d();
                        AtomicReferenceArray atomicReferenceArray2 = fy5VarD.d;
                        int i5 = fy5VarD.c & i3;
                        Object obj2 = atomicReferenceArray2.get(i5);
                        if ((obj2 instanceof ey5) && ((ey5) obj2).a == i3) {
                            atomicReferenceArray2.set(i5, obj);
                        } else {
                            fy5VarD = null;
                        }
                        if (fy5VarD == null) {
                            return 0;
                        }
                    }
                } else {
                    this = fy5Var;
                }
            } else {
                int i6 = this.a;
                if (i6 < 1024 || ((i3 - i2) & 1073741823) > (i6 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final fy5 b(long j) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            atomicReferenceFieldUpdater.getClass();
            fy5 fy5Var = (fy5) cy5.a.getObjectVolatile(this, f2808h);
            if (fy5Var != null) {
                return fy5Var;
            }
            fy5 fy5Var2 = new fy5(this.a * 2, this.b);
            int i2 = (int) (1073741823 & j);
            int i3 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i4 = this.c;
                int i5 = i2 & i4;
                if (i5 != (i4 & i3)) {
                    Object ey5Var = this.d.get(i5);
                    if (ey5Var == null) {
                        ey5Var = new ey5(i2);
                    }
                    fy5Var2.d.set(fy5Var2.c & i2, ey5Var);
                    i2++;
                }
            }
            f.set(fy5Var2, (-1152921504606846977L) & j);
            jl5.w(atomicReferenceFieldUpdater, this, fy5Var2);
        }
    }

    public final boolean c() {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
            fy5 fy5Var = this;
            if (atomicLongFieldUpdater.compareAndSet(fy5Var, j, 2305843009213693952L | j)) {
                return true;
            }
            this = fy5Var;
        }
    }

    public final fy5 d() {
        long j;
        fy5 fy5Var;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                fy5Var = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            fy5Var = this;
            if (atomicLongFieldUpdater.compareAndSet(fy5Var, j, j2)) {
                j = j2;
                break;
            }
            this = fy5Var;
        }
        return fy5Var.b(j);
    }

    public final Object e() {
        fy5 fy5VarD = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long j = atomicLongFieldUpdater.get(fy5VarD);
            if ((j & 1152921504606846976L) != 0) {
                return g;
            }
            int i2 = (int) (j & 1073741823);
            int i3 = fy5VarD.c;
            int i4 = i2 & i3;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i3) != i4) {
                AtomicReferenceArray atomicReferenceArray = fy5VarD.d;
                Object obj = atomicReferenceArray.get(i4);
                boolean z = fy5VarD.b;
                if (obj == null) {
                    if (z) {
                    }
                } else if (!(obj instanceof ey5)) {
                    long j2 = (i2 + 1) & 1073741823;
                    if (f.compareAndSet(fy5VarD, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i4, null);
                        return obj;
                    }
                    fy5VarD = this;
                    if (z) {
                        while (true) {
                            long j3 = atomicLongFieldUpdater.get(fy5VarD);
                            int i5 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                fy5VarD = fy5VarD.d();
                            } else {
                                fy5 fy5Var = fy5VarD;
                                if (f.compareAndSet(fy5Var, j3, (j3 & (-1073741824)) | j2)) {
                                    fy5Var.d.set(i5 & fy5Var.c, null);
                                    fy5VarD = null;
                                } else {
                                    fy5VarD = fy5Var;
                                }
                            }
                            if (fy5VarD == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
