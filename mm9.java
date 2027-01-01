package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mm9 {
    public static final long b = bxb.b(0.0f, 0.0f);
    public static final long c = bxb.b(Float.NaN, Float.NaN);
    public static final /* synthetic */ int d = 0;
    public final long a;

    public static final boolean a(long j, long j2) {
        return j == j2;
    }

    public static final float b(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j & 4294967295L));
        }
        j2b.h("Size is unspecified");
        return 0.0f;
    }

    public static final float c(long j) {
        return Math.min(Math.abs(d(j)), Math.abs(b(j)));
    }

    public static final float d(long j) {
        if (j != c) {
            return Float.intBitsToFloat((int) (j >> 32));
        }
        j2b.h("Size is unspecified");
        return 0.0f;
    }

    public static String e(long j) {
        if (j == c) {
            return "Size.Unspecified";
        }
        return "Size(" + jx6.K(d(j)) + ", " + jx6.K(b(j)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof mm9) {
            return this.a == ((mm9) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return e(this.a);
    }
}
