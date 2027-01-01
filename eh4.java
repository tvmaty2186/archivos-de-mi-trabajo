package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class eh4 {
    public final kr0 a;
    public final dh4 b;
    public final nu3 c;

    public eh4(kr0 kr0Var, dh4 dh4Var, nu3 nu3Var) {
        int i2 = kr0Var.b;
        this.a = kr0Var;
        this.b = dh4Var;
        this.c = nu3Var;
        int i3 = kr0Var.c;
        int i4 = kr0Var.a;
        if (i3 - i4 == 0 && kr0Var.d - i2 == 0) {
            zg0.p("Bounds must be non zero");
            throw null;
        }
        if (i4 == 0 || i2 == 0) {
            return;
        }
        zg0.p("Bounding rectangle must start at the top or left window edge for folding features");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (eh4.class.equals(obj != null ? obj.getClass() : null)) {
            obj.getClass();
            eh4 eh4Var = (eh4) obj;
            return this.a.equals(eh4Var.a) && this.b == eh4Var.b && this.c == eh4Var.c;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return eh4.class.getSimpleName() + " { " + this.a + ", type=" + this.b + ", state=" + this.c + " }";
    }
}
