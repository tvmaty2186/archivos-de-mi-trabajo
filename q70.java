package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class q70 extends zu1 {
    public final long a;
    public final String b;
    public final tu1 c;
    public final uu1 d;
    public final vu1 e;
    public final yu1 f;

    public q70(long j, String str, tu1 tu1Var, uu1 uu1Var, vu1 vu1Var, yu1 yu1Var) {
        this.a = j;
        this.b = str;
        this.c = tu1Var;
        this.d = uu1Var;
        this.e = vu1Var;
        this.f = yu1Var;
    }

    @Override // defpackage.zu1
    public final tu1 b() {
        return this.c;
    }

    @Override // defpackage.zu1
    public final uu1 c() {
        return this.d;
    }

    @Override // defpackage.zu1
    public final vu1 d() {
        return this.e;
    }

    @Override // defpackage.zu1
    public final yu1 e() {
        return this.f;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zu1) {
            q70 q70Var = (q70) ((zu1) obj);
            if (this.a == q70Var.a && this.b.equals(q70Var.b) && this.c.equals(q70Var.c) && this.d.equals(q70Var.d)) {
                vu1 vu1Var = q70Var.e;
                vu1 vu1Var2 = this.e;
                if (vu1Var2 != null ? vu1Var2.equals(vu1Var) : vu1Var == null) {
                    yu1 yu1Var = q70Var.f;
                    yu1 yu1Var2 = this.f;
                    if (yu1Var2 != null ? yu1Var2.equals(yu1Var) : yu1Var == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.zu1
    public final long f() {
        return this.a;
    }

    @Override // defpackage.zu1
    public final String g() {
        return this.b;
    }

    public final p70 h() {
        p70 p70Var = new p70();
        p70Var.a = this.a;
        p70Var.b = this.b;
        p70Var.c = this.c;
        p70Var.d = this.d;
        p70Var.e = this.e;
        p70Var.f = this.f;
        p70Var.g = (byte) 1;
        return p70Var;
    }

    public final int hashCode() {
        long j = this.a;
        int iHashCode = (((((((((int) ((j >>> 32) ^ j)) ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode()) * 1000003) ^ this.d.hashCode()) * 1000003;
        vu1 vu1Var = this.e;
        int iHashCode2 = (iHashCode ^ (vu1Var == null ? 0 : vu1Var.hashCode())) * 1000003;
        yu1 yu1Var = this.f;
        return iHashCode2 ^ (yu1Var != null ? yu1Var.hashCode() : 0);
    }

    public final String toString() {
        return "Event{timestamp=" + this.a + ", type=" + this.b + ", app=" + this.c + ", device=" + this.d + ", log=" + this.e + ", rollouts=" + this.f + "}";
    }
}
