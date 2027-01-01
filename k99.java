package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k99 {
    public final q99 a;
    public final q99 b;

    public k99(q99 q99Var, q99 q99Var2) {
        this.a = q99Var;
        this.b = q99Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k99.class == obj.getClass()) {
            k99 k99Var = (k99) obj;
            if (this.a.equals(k99Var.a) && this.b.equals(k99Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("[");
        q99 q99Var = this.a;
        sb.append(q99Var);
        q99 q99Var2 = this.b;
        if (q99Var.equals(q99Var2)) {
            str = "";
        } else {
            str = ", " + q99Var2;
        }
        return dv9.l(sb, str, "]");
    }
}
