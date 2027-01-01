package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rm7 extends wm7 {
    public final float c;
    public final float d;
    public final float e;
    public final float f;

    public rm7(float f, float f2, float f3, float f4) {
        super(1);
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rm7)) {
            return false;
        }
        rm7 rm7Var = (rm7) obj;
        return Float.valueOf(this.c).equals(Float.valueOf(rm7Var.c)) && Float.valueOf(this.d).equals(Float.valueOf(rm7Var.d)) && Float.valueOf(this.e).equals(Float.valueOf(rm7Var.e)) && Float.valueOf(this.f).equals(Float.valueOf(rm7Var.f));
    }

    public final int hashCode() {
        return Float.hashCode(this.f) + js1.a(this.e, js1.a(this.d, Float.hashCode(this.c) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RelativeQuadTo(dx1=");
        sb.append(this.c);
        sb.append(", dy1=");
        sb.append(this.d);
        sb.append(", dx2=");
        sb.append(this.e);
        sb.append(", dy2=");
        return ij6.p(sb, this.f, ')');
    }
}
