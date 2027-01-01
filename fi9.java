package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class fi9 {
    public final v09 a;
    public final v09 b;
    public final v09 c;

    public fi9(v09 v09Var, v09 v09Var2, v09 v09Var3) {
        this.a = v09Var;
        this.b = v09Var2;
        this.c = v09Var3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fi9)) {
            return false;
        }
        fi9 fi9Var = (fi9) obj;
        return this.a.equals(fi9Var.a) && this.b.equals(fi9Var.b) && this.c.equals(fi9Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Shapes(small=" + this.a + ", medium=" + this.b + ", large=" + this.c + ')';
    }
}
