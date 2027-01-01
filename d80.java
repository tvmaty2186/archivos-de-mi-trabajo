package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class d80 extends pu1 {
    public final long a;
    public final String b;
    public final String c;
    public final long d;
    public final int e;

    public d80(int i2, long j, long j2, String str, String str2) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = j2;
        this.e = i2;
    }

    @Override // defpackage.pu1
    public final String b() {
        return this.c;
    }

    @Override // defpackage.pu1
    public final int c() {
        return this.e;
    }

    @Override // defpackage.pu1
    public final long d() {
        return this.d;
    }

    @Override // defpackage.pu1
    public final long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pu1) {
            d80 d80Var = (d80) ((pu1) obj);
            if (this.a == d80Var.a && this.b.equals(d80Var.b)) {
                String str = d80Var.c;
                String str2 = this.c;
                if (str2 != null ? str2.equals(str) : str == null) {
                    if (this.d == d80Var.d && this.e == d80Var.e) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.pu1
    public final String f() {
        return this.b;
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = (((((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        String str = this.c;
        int iHashCode2 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j2 = this.d;
        return this.e ^ ((iHashCode2 ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Frame{pc=");
        sb.append(this.a);
        sb.append(", symbol=");
        sb.append(this.b);
        sb.append(", file=");
        sb.append(this.c);
        sb.append(", offset=");
        sb.append(this.d);
        sb.append(", importance=");
        return js1.k(sb, "}", this.e);
    }
}
