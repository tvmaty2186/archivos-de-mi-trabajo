package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class hd6 implements ku0 {
    public static final ed6 f;
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    static {
        new fd6().a();
        f = new ed6(0);
    }

    public hd6(fd6 fd6Var) {
        this.a = fd6Var.a;
        this.b = fd6Var.b;
        this.c = fd6Var.c;
        this.d = fd6Var.d;
        this.e = fd6Var.e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hd6)) {
            return false;
        }
        hd6 hd6Var = (hd6) obj;
        return this.a == hd6Var.a && this.b == hd6Var.b && this.c == hd6Var.c && this.d == hd6Var.d && this.e == hd6Var.e;
    }

    public final int hashCode() {
        long j = this.a;
        int i2 = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        return ((((((i2 + ((int) ((j2 >>> 32) ^ j2))) * 31) + (this.c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0);
    }
}
