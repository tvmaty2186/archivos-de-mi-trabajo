package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bp8 {
    public static final bp8 e = new bp8(0.0f, 0.0f, 0.0f, 0.0f);
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public bp8(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean a(long j) {
        return vc7.b(j) >= this.a && vc7.b(j) < this.c && vc7.c(j) >= this.b && vc7.c(j) < this.d;
    }

    public final long b() {
        return lu0.c((d() / 2.0f) + this.a, (c() / 2.0f) + this.b);
    }

    public final float c() {
        return this.d - this.b;
    }

    public final float d() {
        return this.c - this.a;
    }

    public final bp8 e(float f, float f2) {
        return new bp8(this.a + f, this.b + f2, this.c + f, this.d + f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp8)) {
            return false;
        }
        bp8 bp8Var = (bp8) obj;
        return Float.valueOf(this.a).equals(Float.valueOf(bp8Var.a)) && Float.valueOf(this.b).equals(Float.valueOf(bp8Var.b)) && Float.valueOf(this.c).equals(Float.valueOf(bp8Var.c)) && Float.valueOf(this.d).equals(Float.valueOf(bp8Var.d));
    }

    public final bp8 f(long j) {
        return new bp8(vc7.b(j) + this.a, vc7.c(j) + this.b, vc7.b(j) + this.c, vc7.c(j) + this.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + js1.a(this.c, js1.a(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + jx6.K(this.a) + ", " + jx6.K(this.b) + ", " + jx6.K(this.c) + ", " + jx6.K(this.d) + ')';
    }
}
