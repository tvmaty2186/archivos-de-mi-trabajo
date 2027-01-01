package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a03 {
    public static final long b;
    public static final /* synthetic */ int c = 0;
    public final long a;

    static {
        yk7.a(0.0f, 0.0f);
        b = yk7.a(Float.NaN, Float.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a03) {
            return this.a == ((a03) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        long j = this.a;
        long j2 = b;
        if (j == j2) {
            return "DpOffset.Unspecified";
        }
        StringBuilder sb = new StringBuilder("(");
        if (j == j2) {
            j2b.h("DpOffset is unspecified");
            return null;
        }
        sb.append((Object) yz2.b(Float.intBitsToFloat((int) (j >> 32))));
        sb.append(", ");
        if (j == j2) {
            j2b.h("DpOffset is unspecified");
            return null;
        }
        sb.append((Object) yz2.b(Float.intBitsToFloat((int) (j & 4294967295L))));
        sb.append(')');
        return sb.toString();
    }
}
