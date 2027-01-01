package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class v41 extends rr4 {
    public final String b;
    public final int c;
    public final int d;
    public final long e;
    public final long f;
    public final rr4[] g;

    public v41(String str, int i2, int i3, long j, long j2, rr4[] rr4VarArr) {
        super("CHAP");
        this.b = str;
        this.c = i2;
        this.d = i3;
        this.e = j;
        this.f = j2;
        this.g = rr4VarArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || v41.class != obj.getClass()) {
            return false;
        }
        v41 v41Var = (v41) obj;
        return this.c == v41Var.c && this.d == v41Var.d && this.e == v41Var.e && this.f == v41Var.f && this.b.equals(v41Var.b) && Arrays.equals(this.g, v41Var.g);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((((((((527 + this.c) * 31) + this.d) * 31) + ((int) this.e)) * 31) + ((int) this.f)) * 31);
    }
}
