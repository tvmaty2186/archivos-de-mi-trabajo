package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class oe6 {
    public final xe6 a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f3794h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f3795i;
    public final boolean j;

    public oe6(xe6 xe6Var, long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6 = true;
        bxb.h(!z5 || z3);
        bxb.h(!z4 || z3);
        if (z2 && (z3 || z4 || z5)) {
            z6 = false;
        }
        bxb.h(z6);
        this.a = xe6Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = j4;
        this.f = z;
        this.g = z2;
        this.f3794h = z3;
        this.f3795i = z4;
        this.j = z5;
    }

    public final oe6 a(long j) {
        if (j == this.c) {
            return this;
        }
        return new oe6(this.a, this.b, j, this.d, this.e, this.f, this.g, this.f3794h, this.f3795i, this.j);
    }

    public final oe6 b(long j) {
        if (j == this.b) {
            return this;
        }
        return new oe6(this.a, j, this.c, this.d, this.e, this.f, this.g, this.f3794h, this.f3795i, this.j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && oe6.class == obj.getClass()) {
            oe6 oe6Var = (oe6) obj;
            if (this.b == oe6Var.b && this.c == oe6Var.c && this.d == oe6Var.d && this.e == oe6Var.e && this.f == oe6Var.f && this.g == oe6Var.g && this.f3794h == oe6Var.f3794h && this.f3795i == oe6Var.f3795i && this.j == oe6Var.j && Objects.equals(this.a, oe6Var.a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((((((((this.a.hashCode() + 527) * 31) + ((int) this.b)) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + ((int) this.e)) * 31) + (this.f ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + (this.f3794h ? 1 : 0)) * 31) + (this.f3795i ? 1 : 0)) * 31) + (this.j ? 1 : 0);
    }
}
