package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class yj3 {
    public final bo3 a;

    public yj3(bo3 bo3Var) {
        this.a = bo3Var;
    }

    public final boolean equals(Object obj) {
        Object objValueOf = Float.valueOf(0.0f);
        if (this == obj) {
            return true;
        }
        if (obj instanceof yj3) {
            return objValueOf.equals(objValueOf) && this.a.equals(((yj3) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + (Float.hashCode(0.0f) * 31);
    }

    public final String toString() {
        return "Fade(alpha=0.0, animationSpec=" + this.a + ')';
    }
}
