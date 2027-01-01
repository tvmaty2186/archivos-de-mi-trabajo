package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class yw9 {
    public final long a;
    public final long b;
    public final double c;
    public final double d;

    public yw9(long j, long j2) {
        this.a = j;
        this.b = j2;
        double d = j == 0 ? 0.0d : j2 / j;
        this.c = d;
        this.d = 1.0d - d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yw9)) {
            return false;
        }
        yw9 yw9Var = (yw9) obj;
        return this.a == yw9Var.a && this.b == yw9Var.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StorageSpaceStat(totalBytes=");
        sb.append(this.a);
        sb.append(", availableBytes=");
        return js1.j(sb, this.b, ')');
    }
}
