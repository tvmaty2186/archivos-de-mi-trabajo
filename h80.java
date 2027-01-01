package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h80 extends uu1 {
    public final Double a;
    public final int b;
    public final boolean c;
    public final int d;
    public final long e;
    public final long f;

    public h80(Double d, int i2, boolean z, int i3, long j, long j2) {
        this.a = d;
        this.b = i2;
        this.c = z;
        this.d = i3;
        this.e = j;
        this.f = j2;
    }

    @Override // defpackage.uu1
    public final Double b() {
        return this.a;
    }

    @Override // defpackage.uu1
    public final int c() {
        return this.b;
    }

    @Override // defpackage.uu1
    public final long d() {
        return this.f;
    }

    @Override // defpackage.uu1
    public final int e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof uu1) {
            uu1 uu1Var = (uu1) obj;
            Double d = this.a;
            if (d != null ? d.equals(((h80) uu1Var).a) : ((h80) uu1Var).a == null) {
                h80 h80Var = (h80) uu1Var;
                if (this.b == h80Var.b && this.c == h80Var.c && this.d == h80Var.d && this.e == h80Var.e && this.f == h80Var.f) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.uu1
    public final long f() {
        return this.e;
    }

    @Override // defpackage.uu1
    public final boolean g() {
        return this.c;
    }

    public final int hashCode() {
        Double d = this.a;
        int iHashCode = ((((((((d == null ? 0 : d.hashCode()) ^ 1000003) * 1000003) ^ this.b) * 1000003) ^ (this.c ? 1231 : 1237)) * 1000003) ^ this.d) * 1000003;
        long j = this.e;
        long j2 = this.f;
        return ((int) (j2 ^ (j2 >>> 32))) ^ ((iHashCode ^ ((int) (j ^ (j >>> 32)))) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Device{batteryLevel=");
        sb.append(this.a);
        sb.append(", batteryVelocity=");
        sb.append(this.b);
        sb.append(", proximityOn=");
        sb.append(this.c);
        sb.append(", orientation=");
        sb.append(this.d);
        sb.append(", ramUsed=");
        sb.append(this.e);
        sb.append(", diskUsed=");
        return jl5.g(this.f, "}", sb);
    }
}
