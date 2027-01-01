package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class m96 extends l96 {
    public static int a(long j) {
        return Long.signum(j);
    }

    public static int b(double d) {
        if (Double.isNaN(d)) {
            zg0.p("Cannot round NaN value.");
            return 0;
        }
        if (d > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d);
    }

    public static int c(float f) {
        if (!Float.isNaN(f)) {
            return Math.round(f);
        }
        zg0.p("Cannot round NaN value.");
        return 0;
    }

    public static long d(double d) {
        if (!Double.isNaN(d)) {
            return Math.round(d);
        }
        zg0.p("Cannot round NaN value.");
        return 0L;
    }
}
