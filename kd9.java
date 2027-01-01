package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class kd9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;

    public kd9(int i2, int i3, int i4, int i5, int i6) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kd9)) {
            return false;
        }
        kd9 kd9Var = (kd9) obj;
        return this.a == kd9Var.a && this.b == kd9Var.b && this.c == kd9Var.c && this.d == kd9Var.d && this.e == kd9Var.e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.e) + ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.a, this.b, "SeriesCombineCoverImageLoadSpec(sideImageWidth=", ", sideImageHeight=", ", centerImageWidth=");
        dv9.r(this.c, this.d, ", centerImageHeight=", ", cornerRadius=", sbM);
        return js1.k(sbM, ")", this.e);
    }
}
