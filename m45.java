package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m45 extends rr4 {
    public final String b;
    public final String c;
    public final String d;

    public m45(String str, String str2, String str3) {
        super("----");
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || m45.class != obj.getClass()) {
            return false;
        }
        m45 m45Var = (m45) obj;
        return this.c.equals(m45Var.c) && this.b.equals(m45Var.b) && this.d.equals(m45Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + y02.d(y02.d(527, 31, this.b), 31, this.c);
    }

    @Override // defpackage.rr4
    public final String toString() {
        return this.a + ": domain=" + this.b + ", description=" + this.c;
    }
}
