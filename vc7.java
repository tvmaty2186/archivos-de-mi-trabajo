package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vc7 {
    public static final long b = lu0.c(0.0f, 0.0f);
    public static final long c = lu0.c(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY);
    public static final long d = lu0.c(Float.NaN, Float.NaN);
    public static final /* synthetic */ int e = 0;
    public final long a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final float b(long j) {
        if (j != d) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        j2b.h("Offset is unspecified");
        return 0.0f;
    }

    public static final float c(long j) {
        if (j != d) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        j2b.h("Offset is unspecified");
        return 0.0f;
    }

    public static final long d(long j, long j2) {
        return lu0.c(b(j) - b(j2), c(j) - c(j2));
    }

    public static final long e(long j, long j2) {
        return lu0.c(b(j2) + b(j), c(j2) + c(j));
    }

    public static String f(long j) {
        if (j == d) {
            return "Offset.Unspecified";
        }
        return "Offset(" + jx6.K(b(j)) + ", " + jx6.K(c(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vc7) {
            return this.a == ((vc7) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return f(this.a);
    }
}
