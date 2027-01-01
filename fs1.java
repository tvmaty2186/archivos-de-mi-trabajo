package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class fs1 {
    public final float a;
    public final float b;

    public fs1(vq5 vq5Var, float f, float f2) {
        this(vq5Var.a(f), vq5Var.a(f2));
    }

    public final fs1 a() {
        return new fs1(jr0.U(this.a), jr0.U(this.b));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fs1)) {
            return false;
        }
        fs1 fs1Var = (fs1) obj;
        return Float.compare(this.a, fs1Var.a) == 0 && Float.compare(this.b, fs1Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CornerRadii(horizontal=" + this.a + ", vertical=" + this.b + ")";
    }

    public fs1(float f, float f2) {
        this.a = f;
        this.b = f2;
    }
}
