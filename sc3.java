package defpackage;

import kotlin.Unit;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class sc3 implements Runnable, Comparable, dx2 {

    @Nullable
    private volatile Object _heap;
    public long a;
    public int b = -1;

    public sc3(long j) {
        this.a = j;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = this.a - ((sc3) obj).a;
        if (j > 0) {
            return 1;
        }
        return j < 0 ? -1 : 0;
    }

    public final int d(long j, tc3 tc3Var, uc3 uc3Var) {
        synchronized (this) {
            if (this._heap == l8c.c) {
                return 2;
            }
            synchronized (tc3Var) {
                try {
                    sc3[] sc3VarArr = tc3Var.a;
                    sc3 sc3Var = sc3VarArr != null ? sc3VarArr[0] : null;
                    if (uc3.f4279h.get(uc3Var) == 1) {
                        return 1;
                    }
                    if (sc3Var == null) {
                        tc3Var.c = j;
                    } else {
                        long j2 = sc3Var.a;
                        if (j2 - j < 0) {
                            j = j2;
                        }
                        if (j - tc3Var.c > 0) {
                            tc3Var.c = j;
                        }
                    }
                    long j3 = this.a;
                    long j4 = tc3Var.c;
                    if (j3 - j4 < 0) {
                        this.a = j4;
                    }
                    tc3Var.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.dx2
    public final void dispose() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                ra2 ra2Var = l8c.c;
                if (obj == ra2Var) {
                    return;
                }
                tc3 tc3Var = obj instanceof tc3 ? (tc3) obj : null;
                if (tc3Var != null) {
                    synchronized (tc3Var) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof bca ? (bca) obj2 : null) != null) {
                            tc3Var.b(this.b);
                        }
                    }
                }
                this._heap = ra2Var;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e(tc3 tc3Var) {
        if (this._heap != l8c.c) {
            this._heap = tc3Var;
        } else {
            zg0.p("Failed requirement.");
        }
    }

    public String toString() {
        return js1.j(new StringBuilder("Delayed[nanos="), this.a, ']');
    }
}
