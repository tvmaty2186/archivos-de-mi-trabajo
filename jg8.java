package defpackage;

import kotlin.ranges.IntRange;
import kotlin.ranges.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public class jg8 extends ig8 {
    public static double b(double d, double d2, double d3) {
        if (d2 <= d3) {
            if (d < d2) {
                return d2;
            }
            return d > d3 ? d3 : d;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + d3 + " is less than minimum " + d2 + '.');
    }

    public static float c(float f, float f2, float f3) {
        if (f2 <= f3) {
            if (f < f2) {
                return f2;
            }
            return f > f3 ? f3 : f;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + f3 + " is less than minimum " + f2 + '.');
    }

    public static int d(int i2, int i3, int i4) {
        if (i3 <= i4) {
            if (i2 < i3) {
                return i3;
            }
            return i2 > i4 ? i4 : i2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i4 + " is less than minimum " + i3 + '.');
    }

    public static long e(long j, long j2, long j3) {
        if (j2 > j3) {
            zg0.p(js1.j(ij6.r(j3, "Cannot coerce value to an empty range: maximum ", " is less than minimum "), j2, '.'));
            return 0L;
        }
        if (j < j2) {
            return j2;
        }
        return j > j3 ? j3 : j;
    }

    public static long f(long j, u06 u06Var) {
        if (u06Var.isEmpty()) {
            l57.u(u06Var, "Cannot coerce value to an empty range: ");
            return 0L;
        }
        if (j < ((Number) u06Var.c()).longValue()) {
            return ((Number) u06Var.c()).longValue();
        }
        return j > ((Number) u06Var.b()).longValue() ? ((Number) u06Var.b()).longValue() : j;
    }

    public static final Comparable g(Comparable comparable, fb1 fb1Var) {
        Float fValueOf = Float.valueOf(0.0f);
        if (fb1Var.b()) {
            l57.u(fb1Var, "Cannot coerce value to an empty range: ");
            return null;
        }
        if (!fb1.c(comparable, fValueOf) || fb1.c(fValueOf, comparable)) {
            return (!fb1.c(fb1Var.a(), comparable) || fb1.c(comparable, fb1Var.a())) ? comparable : fb1Var.a();
        }
        return fValueOf;
    }

    public static a h(int i2, int i3) {
        a.d.getClass();
        return new a(i2, i3, -1);
    }

    public static a i(a aVar, int i2) {
        aVar.getClass();
        ig8.a(i2 > 0, Integer.valueOf(i2));
        d05 d05Var = a.d;
        int i3 = aVar.a;
        int i4 = aVar.b;
        if (aVar.c <= 0) {
            i2 = -i2;
        }
        d05Var.getClass();
        return new a(i3, i4, i2);
    }

    public static IntRange j(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new IntRange(i2, i3 - 1, 1);
        }
        IntRange.e.getClass();
        return IntRange.f;
    }
}
