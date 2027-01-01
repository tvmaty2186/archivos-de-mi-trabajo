package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class en4 {
    public final long a;
    public final long b;
    public final boolean c;

    public en4(long j, long j2, boolean z) {
        this.a = j;
        this.b = j2;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof en4)) {
            return false;
        }
        en4 en4Var = (en4) obj;
        return this.a == en4Var.a && this.b == en4Var.b && this.c == en4Var.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final int hashCode() {
        int iC = y02.c(Long.hashCode(this.a) * 31, 31, this.b);
        boolean z = this.c;
        ?? r4 = z;
        if (z) {
            r4 = 1;
        }
        return iC + r4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StartupMetrics(startTime=");
        sb.append(this.a);
        sb.append(", duration=");
        sb.append(this.b);
        sb.append(", isFinished=");
        return v10.k(sb, this.c, ')');
    }
}
