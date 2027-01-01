package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ye2 implements xe2 {
    public final float a;
    public final float b;

    public ye2(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ye2)) {
            return false;
        }
        ye2 ye2Var = (ye2) obj;
        return Float.valueOf(this.a).equals(Float.valueOf(ye2Var.a)) && Float.valueOf(this.b).equals(Float.valueOf(ye2Var.b));
    }

    @Override // defpackage.xe2
    public final float getDensity() {
        return this.a;
    }

    @Override // defpackage.xe2
    public final float getFontScale() {
        return this.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DensityImpl(density=");
        sb.append(this.a);
        sb.append(", fontScale=");
        return ij6.p(sb, this.b, ')');
    }
}
