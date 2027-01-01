package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class hg8 {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public hg8(String str, long j, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final hg8 a(hg8 hg8Var, String str) {
        String strJ = e94.J(str, this.c);
        if (hg8Var == null) {
            return null;
        }
        long j = hg8Var.b;
        if (!strJ.equals(e94.J(str, hg8Var.c))) {
            return null;
        }
        long j2 = this.b;
        if (j2 != -1) {
            long j3 = this.a;
            if (j3 + j2 == hg8Var.a) {
                return new hg8(strJ, j3, j != -1 ? j2 + j : -1L);
            }
        }
        if (j == -1) {
            return null;
        }
        long j4 = hg8Var.a;
        if (j4 + j == this.a) {
            return new hg8(strJ, j4, j2 != -1 ? j + j2 : -1L);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hg8.class != obj.getClass()) {
            return false;
        }
        hg8 hg8Var = (hg8) obj;
        return this.a == hg8Var.a && this.b == hg8Var.b && this.c.equals(hg8Var.c);
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        }
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return jl5.g(this.b, ")", sb);
    }
}
