package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class vn7 implements is1 {
    public final float a;

    public vn7(float f) {
        this.a = f;
        if (f < 0.0f || f > 100.0f) {
            zg0.p("The percent should be in the range of [0, 100]");
            throw null;
        }
    }

    @Override // defpackage.is1
    public final float a(long j, xe2 xe2Var) {
        xe2Var.getClass();
        return (this.a / 100.0f) * mm9.c(j);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof vn7) && Float.valueOf(this.a).equals(Float.valueOf(((vn7) obj).a));
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + "%)";
    }
}
