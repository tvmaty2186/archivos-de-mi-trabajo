package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jd9 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3399i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final int n;

    public jd9(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this.a = i2;
        this.b = i3;
        this.c = i4;
        this.d = i5;
        this.e = i6;
        this.f = i7;
        this.g = i8;
        this.f3398h = i9;
        this.f3399i = i10;
        this.j = i11;
        this.k = i12;
        this.l = i13;
        this.m = i14;
        this.n = i15;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jd9)) {
            return false;
        }
        jd9 jd9Var = (jd9) obj;
        return this.a == jd9Var.a && this.b == jd9Var.b && this.c == jd9Var.c && this.d == jd9Var.d && this.e == jd9Var.e && this.f == jd9Var.f && this.g == jd9Var.g && this.f3398h == jd9Var.f3398h && this.f3399i == jd9Var.f3399i && this.j == jd9Var.j && this.k == jd9Var.k && this.l == jd9Var.l && this.m == jd9Var.m && this.n == jd9Var.n;
    }

    public final int hashCode() {
        return Integer.hashCode(this.n) + ij6.d(this.m, ij6.d(this.l, ij6.d(this.k, ij6.d(this.j, ij6.d(this.f3399i, ij6.d(this.f3398h, ij6.d(this.g, ij6.d(this.f, ij6.d(this.e, ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.a, this.b, "SeriesCombineCoverImageLayout(sideImageWidth=", ", sideImageHeight=", ", centerImageWidth=");
        dv9.r(this.c, this.d, ", centerImageHeight=", ", leftImageStart=", sbM);
        dv9.r(this.e, this.f, ", rightImageStart=", ", centerImageStart=", sbM);
        dv9.r(this.g, this.f3398h, ", sideImageTop=", ", centerImageTop=", sbM);
        dv9.r(this.f3399i, this.j, ", cornerRadius=", ", centerShadowBlurRadius=", sbM);
        dv9.r(this.k, this.l, ", centerShadowOffsetY=", ", leftImageTop=", sbM);
        return js1.h(this.m, this.n, ", rightImageTop=", ")", sbM);
    }
}
