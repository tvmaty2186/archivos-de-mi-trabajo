package defpackage;

import android.util.SparseArray;
import android.util.SparseIntArray;
import defpackage.jl5;
import defpackage.v10;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class cg0 implements w28 {
    public final Class a = getClass();
    public final dh6 b;
    public final y28 c;
    public final SparseArray d;
    public final Set e;
    public final boolean f;
    public final vz g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final vz f439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z28 f440i;

    public cg0(dh6 dh6Var, y28 y28Var, z28 z28Var) {
        dh6Var.getClass();
        this.b = dh6Var;
        y28Var.getClass();
        this.c = y28Var;
        z28Var.getClass();
        this.f440i = z28Var;
        SparseArray sparseArray = new SparseArray();
        this.d = sparseArray;
        SparseIntArray sparseIntArray = new SparseIntArray(0);
        synchronized (this) {
            try {
                sparseArray.clear();
                SparseIntArray sparseIntArray2 = y28Var.c;
                if (sparseIntArray2 != null) {
                    for (int i2 = 0; i2 < sparseIntArray2.size(); i2++) {
                        int iKeyAt = sparseIntArray2.keyAt(i2);
                        int iValueAt = sparseIntArray2.valueAt(i2);
                        int i3 = sparseIntArray.get(iKeyAt, 0);
                        SparseArray sparseArray2 = this.d;
                        int iH = h(iKeyAt);
                        this.c.getClass();
                        sparseArray2.put(iKeyAt, new us0(iH, iValueAt, i3));
                    }
                    this.f = false;
                } else {
                    this.f = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.e = Collections.newSetFromMap(new IdentityHashMap());
        this.f439h = new vz(1);
        this.g = new vz(1);
    }

    public abstract Object a(int i2);

    public final synchronized boolean b(int i2) {
        y28 y28Var = this.c;
        int i3 = y28Var.a;
        int i4 = this.g.c;
        if (i2 > i3 - i4) {
            this.f440i.getClass();
            return false;
        }
        int i5 = y28Var.b;
        if (i2 > i5 - (i4 + this.f439h.c)) {
            m(i5 - i2);
        }
        if (i2 <= i3 - (this.g.c + this.f439h.c)) {
            return true;
        }
        this.f440i.getClass();
        return false;
    }

    public abstract void c(Object obj);

    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c5 A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0011, B:6:0x001a, B:7:0x001b, B:9:0x0023, B:11:0x0043, B:12:0x004f, B:42:0x00fb, B:43:0x00fe, B:17:0x005f, B:20:0x006d, B:22:0x0073, B:25:0x007a, B:27:0x007e, B:29:0x0092, B:31:0x00af, B:28:0x0087, B:33:0x00c5, B:37:0x00cc, B:38:0x00d4, B:40:0x00db, B:41:0x00ee, B:47:0x0102, B:5:0x0012), top: B:52:0x0011, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:36:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:40:0x00db A[Catch: all -> 0x0059, TryCatch #1 {all -> 0x0059, blocks: (B:4:0x0011, B:6:0x001a, B:7:0x001b, B:9:0x0023, B:11:0x0043, B:12:0x004f, B:42:0x00fb, B:43:0x00fe, B:17:0x005f, B:20:0x006d, B:22:0x0073, B:25:0x007a, B:27:0x007e, B:29:0x0092, B:31:0x00af, B:28:0x0087, B:33:0x00c5, B:37:0x00cc, B:38:0x00d4, B:40:0x00db, B:41:0x00ee, B:47:0x0102, B:5:0x0012), top: B:52:0x0011, inners: #0 }] */
    @Override // defpackage.tw8
    public final void d(Object obj) {
        us0 us0Var;
        boolean z;
        boolean z2 = nl4.z(2);
        obj.getClass();
        int iG = g(obj);
        int iH = h(iG);
        synchronized (this) {
            try {
                synchronized (this) {
                    us0Var = (us0) this.d.get(iG);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (!this.e.remove(obj)) {
            Class cls = this.a;
            Object[] objArr = {Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iG)};
            xi3.a.getClass();
            if (nl4.z(6)) {
                nl4.C(6, cls.getSimpleName(), String.format(null, "release (free, value unrecognized) (object, size) = (%x, %s)", objArr));
            }
            c(obj);
            this.f440i.getClass();
        } else if (us0Var != null) {
            if (us0Var.c.size() + us0Var.d <= us0Var.b && !j() && k(obj)) {
                int i2 = us0Var.d;
                if (i2 > 0) {
                    us0Var.d = i2 - 1;
                    us0Var.c.add(obj);
                } else {
                    xi3.h("BUCKET", "Tried to release value %s from an empty bucket!", obj);
                }
                vz vzVar = this.f439h;
                vzVar.b++;
                vzVar.c += iH;
                this.g.a(iH);
                this.f440i.getClass();
                xi3.a.getClass();
                if (z2) {
                    xi3.i(this.a, "release (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iG));
                }
            } else {
                if (us0Var != null) {
                    if (us0Var.d > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    gf8.n(z);
                    us0Var.d--;
                }
                xi3.a.getClass();
                if (z2) {
                    xi3.i(this.a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iG));
                }
                c(obj);
                this.g.a(iH);
                this.f440i.getClass();
            }
        } else {
            if (us0Var != null) {
                if (us0Var.d > 0) {
                    z = true;
                } else {
                    z = false;
                }
                gf8.n(z);
                us0Var.d--;
            }
            xi3.a.getClass();
            if (z2) {
                xi3.i(this.a, "release (free) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(obj)), Integer.valueOf(iG));
            }
            c(obj);
            this.g.a(iH);
            this.f440i.getClass();
        }
        l();
    }

    public final synchronized us0 e(int i2) {
        try {
            us0 us0Var = (us0) this.d.get(i2);
            if (us0Var == null && this.f) {
                xi3.a.getClass();
                if (nl4.z(2)) {
                    xi3.k(Integer.valueOf(i2), this.a, "creating new bucket %s");
                }
                int iH = h(i2);
                this.c.getClass();
                us0 us0Var2 = new us0(iH, Integer.MAX_VALUE, 0);
                this.d.put(i2, us0Var2);
                return us0Var2;
            }
            return us0Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    public abstract int f(int i2);

    public abstract int g(Object obj);

    @Override // defpackage.w28
    public final Object get(int i2) {
        Object objA;
        Object objI;
        boolean z = nl4.z(2);
        synchronized (this) {
            try {
                gf8.n(!j() || this.f439h.c == 0);
            } catch (Throwable th) {
                throw th;
            }
        }
        int iF = f(i2);
        synchronized (this) {
            try {
                us0 us0VarE = e(iF);
                if (us0VarE != null && (objI = i(us0VarE)) != null) {
                    gf8.n(this.e.add(objI));
                    int iG = g(objI);
                    int iH = h(iG);
                    vz vzVar = this.g;
                    vzVar.b++;
                    vzVar.c += iH;
                    this.f439h.a(iH);
                    this.f440i.getClass();
                    l();
                    xi3.a.getClass();
                    if (z) {
                        xi3.i(this.a, "get (reuse) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objI)), Integer.valueOf(iG));
                    }
                    return objI;
                }
                final int iH2 = h(iF);
                if (!b(iH2)) {
                    final int i3 = this.c.a;
                    final int i4 = this.g.c;
                    final int i5 = this.f439h.c;
                    throw new RuntimeException(i3, i4, i5, iH2) { // from class: com.facebook.imagepipeline.memory.BasePool$PoolSizeViolationException
                        {
                            super(v10.d(i5, iH2, " Request size = ", jl5.m(i3, i4, "Pool hard cap violation? Hard cap = ", " Used size = ", " Free size = ")));
                        }
                    };
                }
                vz vzVar2 = this.g;
                vzVar2.b++;
                vzVar2.c += iH2;
                if (us0VarE != null) {
                    us0VarE.d++;
                }
                try {
                    objA = a(iF);
                } catch (Throwable th2) {
                    synchronized (this) {
                        this.g.a(iH2);
                        us0 us0VarE2 = e(iF);
                        if (us0VarE2 != null) {
                            gf8.n(us0VarE2.d > 0);
                            us0VarE2.d--;
                        }
                        if (Error.class.isInstance(th2)) {
                            throw ((Throwable) Error.class.cast(th2));
                        }
                        if (RuntimeException.class.isInstance(th2)) {
                            throw ((Throwable) RuntimeException.class.cast(th2));
                        }
                        objA = null;
                    }
                }
                synchronized (this) {
                    try {
                        gf8.n(this.e.add(objA));
                        synchronized (this) {
                            if (j()) {
                                m(this.c.b);
                            }
                        }
                        return objA;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                this.f440i.getClass();
                l();
                xi3.a.getClass();
                if (z) {
                    xi3.i(this.a, "get (alloc) (object, size) = (%x, %s)", Integer.valueOf(System.identityHashCode(objA)), Integer.valueOf(iF));
                }
                return objA;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    public abstract int h(int i2);

    public synchronized Object i(us0 us0Var) {
        Object objA;
        objA = us0Var.a();
        if (objA != null) {
            us0Var.d++;
        }
        return objA;
    }

    public final synchronized boolean j() {
        boolean z;
        z = this.g.c + this.f439h.c > this.c.b;
        if (z) {
            this.f440i.getClass();
        }
        return z;
    }

    public boolean k(Object obj) {
        obj.getClass();
        return true;
    }

    public final void l() {
        boolean z = nl4.z(2);
        nl4 nl4Var = xi3.a;
        nl4Var.getClass();
        if (z) {
            vz vzVar = this.g;
            Integer numValueOf = Integer.valueOf(vzVar.b);
            Integer numValueOf2 = Integer.valueOf(vzVar.c);
            vz vzVar2 = this.f439h;
            Integer numValueOf3 = Integer.valueOf(vzVar2.b);
            Integer numValueOf4 = Integer.valueOf(vzVar2.c);
            nl4Var.getClass();
            if (z) {
                nl4.C(2, this.a.getSimpleName(), String.format(null, "Used = (%d, %d); Free = (%d, %d)", numValueOf, numValueOf2, numValueOf3, numValueOf4));
            }
        }
    }

    public final synchronized void m(int i2) {
        boolean z = nl4.z(2);
        synchronized (this) {
            try {
                int i3 = this.g.c;
                int i4 = this.f439h.c;
                int iMin = Math.min((i3 + i4) - i2, i4);
                if (iMin <= 0) {
                    return;
                }
                xi3.a.getClass();
                if (z) {
                    xi3.j(this.a, "trimToSize: TargetSize = %d; Initial Size = %d; Bytes to free = %d", Integer.valueOf(i2), Integer.valueOf(this.g.c + this.f439h.c), Integer.valueOf(iMin));
                }
                l();
                for (int i5 = 0; i5 < this.d.size() && iMin > 0; i5++) {
                    us0 us0Var = (us0) this.d.valueAt(i5);
                    us0Var.getClass();
                    while (iMin > 0) {
                        Object objA = us0Var.a();
                        if (objA == null) {
                            break;
                        }
                        c(objA);
                        int i6 = us0Var.a;
                        iMin -= i6;
                        this.f439h.a(i6);
                    }
                }
                l();
                xi3.a.getClass();
                if (z) {
                    xi3.i(this.a, "trimToSize: TargetSize = %d; Final Size = %d", Integer.valueOf(i2), Integer.valueOf(this.g.c + this.f439h.c));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
