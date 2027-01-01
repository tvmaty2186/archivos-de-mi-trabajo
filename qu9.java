package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class qu9 {
    public final String a;
    public final long b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public qu9(String str, long j, boolean z, boolean z2, boolean z3) {
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qu9)) {
            return false;
        }
        qu9 qu9Var = (qu9) obj;
        return this.a.equals(qu9Var.a) && this.b == qu9Var.b && this.c == qu9Var.c && this.d == qu9Var.d && this.e == qu9Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + qub.a(qub.a(y02.c(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupMetric(initializerName=");
        sb.append(this.a);
        sb.append(", durationMs=");
        sb.append(this.b);
        sb.append(", isAsync=");
        sb.append(this.c);
        sb.append(", success=");
        sb.append(this.d);
        sb.append(", wasCancelled=");
        return v10.k(sb, this.e, ')');
    }
}
