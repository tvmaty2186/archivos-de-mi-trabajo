package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l99 {
    public final r99 a;
    public final r99 b;

    public l99(r99 r99Var, r99 r99Var2) {
        this.a = r99Var;
        this.b = r99Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l99.class == obj.getClass()) {
            l99 l99Var = (l99) obj;
            if (this.a.equals(l99Var.a) && this.b.equals(l99Var.b)) {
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
        r99 r99Var = this.a;
        sb.append(r99Var);
        r99 r99Var2 = this.b;
        if (r99Var.equals(r99Var2)) {
            str = "";
        } else {
            str = ", " + r99Var2;
        }
        return dv9.l(sb, str, "]");
    }
}
