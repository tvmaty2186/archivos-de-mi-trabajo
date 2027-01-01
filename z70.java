package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class z70 extends ou1 {
    public final String a;
    public final String b;
    public final long c;

    public z70(String str, String str2, long j) {
        this.a = str;
        this.b = str2;
        this.c = j;
    }

    @Override // defpackage.ou1
    public final long b() {
        return this.c;
    }

    @Override // defpackage.ou1
    public final String c() {
        return this.b;
    }

    @Override // defpackage.ou1
    public final String d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ou1) {
            z70 z70Var = (z70) ((ou1) obj);
            if (this.a.equals(z70Var.a) && this.b.equals(z70Var.b) && this.c == z70Var.c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        long j = this.c;
        return ((int) ((j >>> 32) ^ j)) ^ iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Signal{name=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", address=");
        return jl5.g(this.c, "}", sb);
    }
}
