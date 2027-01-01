package defpackage;

import kotlin.time.DurationUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xca implements oi1 {
    public final long a;

    public /* synthetic */ xca(long j) {
        this.a = j;
    }

    public static long b(long j) {
        bn6.a.getClass();
        long jB = bn6.b();
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        durationUnit.getClass();
        return (1 | (j - 1)) == Long.MAX_VALUE ? d33.m(ofa.y(j)) : ofa.S(jB, j, durationUnit);
    }

    @Override // kotlin.time.TimeMark
    public final long a() {
        return b(this.a);
    }

    @Override // defpackage.oi1
    public final long c(oi1 oi1Var) {
        oi1Var.getClass();
        boolean z = oi1Var instanceof xca;
        long j = this.a;
        if (!z) {
            throw new IllegalArgumentException("Subtracting or comparing time marks from different time sources is not possible: " + ((Object) ("ValueTimeMark(reading=" + j + ')')) + " and " + oi1Var);
        }
        long j2 = ((xca) oi1Var).a;
        bn6.a.getClass();
        DurationUnit durationUnit = DurationUnit.NANOSECONDS;
        durationUnit.getClass();
        if (((j2 - 1) | 1) != Long.MAX_VALUE) {
            return (1 | (j - 1)) == Long.MAX_VALUE ? ofa.y(j) : ofa.S(j, j2, durationUnit);
        }
        if (j != j2) {
            return d33.m(ofa.y(j2));
        }
        d33.b.getClass();
        return 0L;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ int compareTo(Object obj) {
        return hya.u(this, (oi1) obj);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xca) {
            return this.a == ((xca) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.a + ')';
    }
}
