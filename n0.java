package defpackage;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.time.AbstractDoubleTimeSource;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class n0 implements oi1 {
    public final double a;
    public final AbstractDoubleTimeSource b;
    public final long c;

    public n0(double d, AbstractDoubleTimeSource abstractDoubleTimeSource, long j, DefaultConstructorMarker defaultConstructorMarker) {
        abstractDoubleTimeSource.getClass();
        this.a = d;
        this.b = abstractDoubleTimeSource;
        this.c = j;
    }

    @Override // kotlin.time.TimeMark
    public final long a() {
        rv.o0(this.b.b() - this.a, null);
        throw null;
    }

    @Override // defpackage.oi1
    public final long c(oi1 oi1Var) {
        oi1Var.getClass();
        if (oi1Var instanceof n0) {
            n0 n0Var = (n0) oi1Var;
            long j = n0Var.c;
            if (this.b.equals(n0Var.b)) {
                long j2 = this.c;
                if (d33.e(j2, j) && d33.h(j2)) {
                    d33.b.getClass();
                    return 0L;
                }
                d33.i(j2, d33.m(j));
                rv.o0(this.a - n0Var.a, null);
                throw null;
            }
        }
        gha.n("Subtracting or comparing time marks from different time sources is not possible: ", this, " and ", oi1Var);
        return 0L;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ int compareTo(Object obj) {
        return hya.u(this, (oi1) obj);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n0)) {
            return false;
        }
        if (!this.b.equals(((n0) obj).b)) {
            return false;
        }
        c((oi1) obj);
        d33.b.getClass();
        return d33.e(0L, 0L);
    }

    public final int hashCode() {
        rv.o0(this.a, null);
        throw null;
    }

    public final String toString() {
        throw null;
    }
}
