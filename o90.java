package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class o90 extends nz8 {
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final long f;

    public o90(String str, String str2, String str3, String str4, long j) {
        if (str == null) {
            j2b.o("Null rolloutId");
            throw null;
        }
        this.b = str;
        if (str2 == null) {
            j2b.o("Null parameterKey");
            throw null;
        }
        this.c = str2;
        this.d = str3;
        if (str4 == null) {
            j2b.o("Null variantId");
            throw null;
        }
        this.e = str4;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof nz8)) {
            return false;
        }
        o90 o90Var = (o90) ((nz8) obj);
        return this.b.equals(o90Var.b) && this.c.equals(o90Var.c) && this.d.equals(o90Var.d) && this.e.equals(o90Var.e) && this.f == o90Var.f;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.b.hashCode() ^ 1000003) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003) ^ this.e.hashCode()) * 1000003;
        long j = this.f;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RolloutAssignment{rolloutId=");
        sb.append(this.b);
        sb.append(", parameterKey=");
        sb.append(this.c);
        sb.append(", parameterValue=");
        sb.append(this.d);
        sb.append(", variantId=");
        sb.append(this.e);
        sb.append(", templateVersion=");
        return jl5.g(this.f, "}", sb);
    }
}
