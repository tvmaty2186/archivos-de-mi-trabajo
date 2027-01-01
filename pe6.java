package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class pe6 {
    public final ye6 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3877i;

    public pe6(ye6 ye6Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4) {
        boolean z5 = true;
        jna.d(!z4 || z2);
        jna.d(!z3 || z2);
        if (z && (z2 || z3 || z4)) {
            z5 = false;
        }
        jna.d(z5);
        this.a = ye6Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.f3876h = z3;
        this.f3877i = z4;
    }

    public final pe6 a(long j) {
        if (j == this.c) {
            return this;
        }
        return new pe6(this.a, this.b, j, this.d, this.e, this.f, this.g, this.f3876h, this.f3877i);
    }

    public final pe6 b(long j) {
        if (j == this.b) {
            return this;
        }
        return new pe6(this.a, j, this.c, this.d, this.e, this.f, this.g, this.f3876h, this.f3877i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && pe6.class == obj.getClass()) {
            pe6 pe6Var = (pe6) obj;
            if (this.b == pe6Var.b && this.c == pe6Var.c && this.d == pe6Var.d && this.e == pe6Var.e && this.f == pe6Var.f && this.g == pe6Var.g && this.f3876h == pe6Var.f3876h && this.f3877i == pe6Var.f3877i && iya.a(this.a, pe6Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.f3876h ? 1 : 0)) * 31) + (this.f3877i ? 1 : 0);
    }
}
