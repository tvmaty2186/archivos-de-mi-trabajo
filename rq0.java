package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rq0 {
    public final float a;
    public final ss0 b;

    public rq0(float f, ss0 ss0Var) {
        this.a = f;
        this.b = ss0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rq0)) {
            return false;
        }
        rq0 rq0Var = (rq0) obj;
        return yz2.a(this.a, rq0Var.a) && this.b.equals(rq0Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BorderStroke(width=" + ((Object) yz2.b(this.a)) + ", brush=" + this.b + ')';
    }
}
