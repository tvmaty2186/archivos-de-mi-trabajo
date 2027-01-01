package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ld6 {
    public final long a;
    public final long b;
    public final long c;
    public final float d;
    public final float e;

    static {
        new kd6().a();
        jya.J(0);
        jya.J(1);
        jya.J(2);
        jya.J(3);
        jya.J(4);
    }

    public ld6(kd6 kd6Var) {
        long j = kd6Var.a;
        long j2 = kd6Var.b;
        long j3 = kd6Var.c;
        float f = kd6Var.d;
        float f2 = kd6Var.e;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = f;
        this.e = f2;
    }

    public final kd6 a() {
        kd6 kd6Var = new kd6();
        kd6Var.a = this.a;
        kd6Var.b = this.b;
        kd6Var.c = this.c;
        kd6Var.d = this.d;
        kd6Var.e = this.e;
        return kd6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ld6)) {
            return false;
        }
        ld6 ld6Var = (ld6) obj;
        return this.a == ld6Var.a && this.b == ld6Var.b && this.c == ld6Var.c && this.d == ld6Var.d && this.e == ld6Var.e;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i2 = ((((int) (j ^ (j >>> 32))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.c;
        int i3 = (i2 + ((int) ((j3 >>> 32) ^ j3))) * 31;
        float f = this.d;
        int iFloatToIntBits = (i3 + (f != 0.0f ? Float.floatToIntBits(f) : 0)) * 31;
        float f2 = this.e;
        return iFloatToIntBits + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0);
    }
}
