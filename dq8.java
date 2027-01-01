package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dq8 {
    public final String a;
    public final long b;
    public final long c;
    public final long d;

    public dq8(long j, long j2, long j3, String str) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dq8)) {
            return false;
        }
        dq8 dq8Var = (dq8) obj;
        return this.a.equals(dq8Var.a) && this.b == dq8Var.b && this.c == dq8Var.c && this.d == dq8Var.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + y02.c(y02.c(this.a.hashCode() * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MyListQuery(uid=");
        sb.append(this.a);
        sb.append(", order=");
        sb.append(this.b);
        ij6.y(sb, this.c, ", catchupVersion=", ", preorderVersion=");
        return jl5.g(this.d, ")", sb);
    }
}
