package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nm7 extends wm7 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f3735h;

    public nm7(float f, float f2, float f3, float f4, float f5, float f6) {
        super(2);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = f5;
        this.f3735h = f6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nm7)) {
            return false;
        }
        nm7 nm7Var = (nm7) obj;
        return Float.valueOf(this.c).equals(Float.valueOf(nm7Var.c)) && Float.valueOf(this.d).equals(Float.valueOf(nm7Var.d)) && Float.valueOf(this.e).equals(Float.valueOf(nm7Var.e)) && Float.valueOf(this.f).equals(Float.valueOf(nm7Var.f)) && Float.valueOf(this.g).equals(Float.valueOf(nm7Var.g)) && Float.valueOf(this.f3735h).equals(Float.valueOf(nm7Var.f3735h));
    }

    public final int hashCode() {
        return Float.hashCode(this.f3735h) + js1.a(this.g, js1.a(this.f, js1.a(this.e, js1.a(this.d, Float.hashCode(this.c) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeCurveTo(dx1=");
        sb.append(this.c);
        sb.append(", dy1=");
        sb.append(this.d);
        sb.append(", dx2=");
        sb.append(this.e);
        sb.append(", dy2=");
        sb.append(this.f);
        sb.append(", dx3=");
        sb.append(this.g);
        sb.append(", dy3=");
        return ij6.p(sb, this.f3735h, ')');
    }
}
