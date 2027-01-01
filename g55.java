package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class g55 {
    public final int a;
    public final int b;
    public final String c;

    public g55(int i2, int i3, String str) {
        this.a = i2;
        this.b = i3;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g55)) {
            return false;
        }
        g55 g55Var = (g55) obj;
        return this.a == g55Var.a && this.b == g55Var.b && this.c.equals(g55Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ij6.d(this.b, Integer.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return dv9.l(jl5.m(this.a, this.b, "Interval(start=", ", end=", ", id="), this.c, ")");
    }
}
