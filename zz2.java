package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zz2 implements is1 {
    public final float a;

    public zz2(float f) {
        this.a = f;
    }

    @Override // defpackage.is1
    public final float a(long j, xe2 xe2Var) {
        xe2Var.getClass();
        return xe2Var.G(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof zz2) && yz2.a(this.a, ((zz2) obj).a);
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.a + ".dp)";
    }
}
