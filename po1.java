package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class po1 {
    public static final int[] b = {18, 20, 17, 15};
    public static final int[] c = {65535, 262143, 32767, 8191};
    public static final int[] d = {32767, 8191, 65535, 262143};
    public final long a;

    public /* synthetic */ po1(long j) {
        this.a = j;
    }

    public static long a(int i2, int i3, long j) {
        int iE = e(j);
        int iD = d(j);
        if (i3 < 0 || i2 < 0) {
            gha.i(ij6.j(i3, i2, "minHeight(", ") and minWidth(", ") must be >= 0"));
            return 0L;
        }
        if (iE < i2 && iE != Integer.MAX_VALUE) {
            qh1.e("maxWidth(", iE, i2, ") must be >= minWidth(");
            return 0L;
        }
        if (iD >= i3 || iD == Integer.MAX_VALUE) {
            return d12.o(i2, iE, i3, iD);
        }
        qh1.e("maxHeight(", iD, i3, ") must be >= minHeight(");
        return 0L;
    }

    public static final boolean b(long j) {
        int i2 = (int) (3 & j);
        return (((int) (j >> (b[i2] + 31))) & d[i2]) != 0;
    }

    public static final boolean c(long j) {
        return (((int) (j >> 33)) & c[(int) (3 & j)]) != 0;
    }

    public static final int d(long j) {
        int i2 = (int) (3 & j);
        int i3 = ((int) (j >> (b[i2] + 31))) & d[i2];
        if (i3 == 0) {
            return Integer.MAX_VALUE;
        }
        return i3 - 1;
    }

    public static final int e(long j) {
        int i2 = ((int) (j >> 33)) & c[(int) (3 & j)];
        if (i2 == 0) {
            return Integer.MAX_VALUE;
        }
        return i2 - 1;
    }

    public static final int f(long j) {
        int i2 = (int) (3 & j);
        return ((int) (j >> b[i2])) & d[i2];
    }

    public static final int g(long j) {
        return ((int) (j >> 2)) & c[(int) (3 & j)];
    }

    public static String h(long j) {
        int iE = e(j);
        String strValueOf = iE == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iE);
        int iD = d(j);
        String strValueOf2 = iD != Integer.MAX_VALUE ? String.valueOf(iD) : "Infinity";
        StringBuilder sb = new StringBuilder("Constraints(minWidth = ");
        sb.append(g(j));
        sb.append(", maxWidth = ");
        sb.append(strValueOf);
        sb.append(", minHeight = ");
        sb.append(f(j));
        sb.append(", maxHeight = ");
        return ij6.i(')', strValueOf2, sb);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof po1) {
            return this.a == ((po1) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return h(this.a);
    }
}
