package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mm7 extends wm7 {
    public final float c;
    public final float d;
    public final float e;
    public final boolean f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3653h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f3654i;

    public mm7(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        super(3);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = z;
        this.g = z2;
        this.f3653h = f4;
        this.f3654i = f5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mm7)) {
            return false;
        }
        mm7 mm7Var = (mm7) obj;
        return Float.valueOf(this.c).equals(Float.valueOf(mm7Var.c)) && Float.valueOf(this.d).equals(Float.valueOf(mm7Var.d)) && Float.valueOf(this.e).equals(Float.valueOf(mm7Var.e)) && this.f == mm7Var.f && this.g == mm7Var.g && Float.valueOf(this.f3653h).equals(Float.valueOf(mm7Var.f3653h)) && Float.valueOf(this.f3654i).equals(Float.valueOf(mm7Var.f3654i));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final int hashCode() {
        int iA = js1.a(this.e, js1.a(this.d, Float.hashCode(this.c) * 31, 31), 31);
        boolean z = this.f;
        ?? r3 = z;
        if (z) {
            r3 = 1;
        }
        int i2 = (iA + r3) * 31;
        boolean z2 = this.g;
        return Float.hashCode(this.f3654i) + js1.a(this.f3653h, (i2 + (z2 ? 1 : z2)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeArcTo(horizontalEllipseRadius=");
        sb.append(this.c);
        sb.append(", verticalEllipseRadius=");
        sb.append(this.d);
        sb.append(", theta=");
        sb.append(this.e);
        sb.append(", isMoreThanHalf=");
        sb.append(this.f);
        sb.append(", isPositiveArc=");
        sb.append(this.g);
        sb.append(", arcStartDx=");
        sb.append(this.f3653h);
        sb.append(", arcStartDy=");
        return ij6.p(sb, this.f3654i, ')');
    }
}
