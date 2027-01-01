package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f1b {
    public static final long b = jna.a(0.0f, 0.0f);
    public static final /* synthetic */ int c = 0;
    public final long a;

    public /* synthetic */ f1b(long j) {
        this.a = j;
    }

    public static final float a(long j) {
        return Float.intBitsToFloat((int) (j >> 32));
    }

    public static final float b(long j) {
        return Float.intBitsToFloat((int) (j & 4294967295L));
    }

    public static final long c(long j, long j2) {
        return jna.a(a(j2) + a(j), b(j2) + b(j));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof f1b) {
            return this.a == ((f1b) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j = this.a;
        sb.append(a(j));
        sb.append(", ");
        sb.append(b(j));
        sb.append(") px/sec");
        return sb.toString();
    }
}
