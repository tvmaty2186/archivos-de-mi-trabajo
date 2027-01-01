package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class jm9 {
    public static final jm9 c;
    public final d12 a;
    public final d12 b;

    static {
        un2 un2Var = un2.q;
        c = new jm9(un2Var, un2Var);
    }

    public jm9(d12 d12Var, d12 d12Var2) {
        this.a = d12Var;
        this.b = d12Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jm9)) {
            return false;
        }
        jm9 jm9Var = (jm9) obj;
        return this.a.equals(jm9Var.a) && this.b.equals(jm9Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Size(width=" + this.a + ", height=" + this.b + ')';
    }
}
