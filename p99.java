package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class p99 {
    public static final p99 c;
    public final long a;
    public final long b;

    static {
        p99 p99Var = new p99(0L, 0L);
        new p99(Long.MAX_VALUE, Long.MAX_VALUE);
        new p99(Long.MAX_VALUE, 0L);
        new p99(0L, Long.MAX_VALUE);
        c = p99Var;
    }

    public p99(long j, long j2) {
        jna.d(j >= 0);
        jna.d(j2 >= 0);
        this.a = j;
        this.b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && p99.class == obj.getClass()) {
            p99 p99Var = (p99) obj;
            if (this.a == p99Var.a && this.b == p99Var.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.a) * 31) + ((int) this.b);
    }
}
