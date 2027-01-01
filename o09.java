package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class o09 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;
    public final long e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3772h;

    static {
        long j = gs1.a;
        e94.b(gs1.b(j), gs1.c(j));
    }

    public o09(float f, float f2, float f3, float f4, long j, long j2, long j3, long j4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.f3772h = j4;
    }

    public final float a() {
        return this.d - this.b;
    }

    public final float b() {
        return this.c - this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o09)) {
            return false;
        }
        o09 o09Var = (o09) obj;
        return Float.valueOf(this.a).equals(Float.valueOf(o09Var.a)) && Float.valueOf(this.b).equals(Float.valueOf(o09Var.b)) && Float.valueOf(this.c).equals(Float.valueOf(o09Var.c)) && Float.valueOf(this.d).equals(Float.valueOf(o09Var.d)) && gs1.a(this.e, o09Var.e) && gs1.a(this.f, o09Var.f) && gs1.a(this.g, o09Var.g) && gs1.a(this.f3772h, o09Var.f3772h);
    }

    public final int hashCode() {
        int iA = js1.a(this.d, js1.a(this.c, js1.a(this.b, Float.hashCode(this.a) * 31, 31), 31), 31);
        int i2 = gs1.b;
        return Long.hashCode(this.f3772h) + y02.c(y02.c(y02.c(iA, 31, this.e), 31, this.f), 31, this.g);
    }

    public final String toString() {
        String str = jx6.K(this.a) + ", " + jx6.K(this.b) + ", " + jx6.K(this.c) + ", " + jx6.K(this.d);
        long j = this.e;
        long j2 = this.f;
        boolean zA = gs1.a(j, j2);
        long j3 = this.g;
        long j4 = this.f3772h;
        if (!zA || !gs1.a(j2, j3) || !gs1.a(j3, j4)) {
            StringBuilder sbO = js1.o("RoundRect(rect=", str, ", topLeft=");
            sbO.append((Object) gs1.d(j));
            sbO.append(", topRight=");
            sbO.append((Object) gs1.d(j2));
            sbO.append(", bottomRight=");
            sbO.append((Object) gs1.d(j3));
            sbO.append(", bottomLeft=");
            sbO.append((Object) gs1.d(j4));
            sbO.append(')');
            return sbO.toString();
        }
        if (gs1.b(j) == gs1.c(j)) {
            StringBuilder sbO2 = js1.o("RoundRect(rect=", str, ", radius=");
            sbO2.append(jx6.K(gs1.b(j)));
            sbO2.append(')');
            return sbO2.toString();
        }
        StringBuilder sbO3 = js1.o("RoundRect(rect=", str, ", x=");
        sbO3.append(jx6.K(gs1.b(j)));
        sbO3.append(", y=");
        sbO3.append(jx6.K(gs1.c(j)));
        sbO3.append(')');
        return sbO3.toString();
    }
}
