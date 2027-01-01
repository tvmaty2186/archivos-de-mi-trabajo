package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class k80 extends xu1 {
    public final wu1 a;
    public final String b;
    public final String c;
    public final long d;

    public k80(l80 l80Var, String str, String str2, long j) {
        this.a = l80Var;
        this.b = str;
        this.c = str2;
        this.d = j;
    }

    @Override // defpackage.xu1
    public final String a() {
        return this.b;
    }

    @Override // defpackage.xu1
    public final String b() {
        return this.c;
    }

    @Override // defpackage.xu1
    public final wu1 c() {
        return this.a;
    }

    @Override // defpackage.xu1
    public final long d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xu1) {
            k80 k80Var = (k80) ((xu1) obj);
            if (this.a.equals(k80Var.a) && this.b.equals(k80Var.b) && this.c.equals(k80Var.c) && this.d == k80Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb.append(this.a);
        sb.append(", parameterKey=");
        sb.append(this.b);
        sb.append(", parameterValue=");
        sb.append(this.c);
        sb.append(", templateVersion=");
        return jl5.g(this.d, "}", sb);
    }
}
