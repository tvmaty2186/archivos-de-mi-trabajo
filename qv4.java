package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class qv4 {
    public static final qv4 d;
    public int a;
    public boolean b;
    public boolean c;

    static {
        qv4 qv4Var = new qv4();
        qv4Var.a = Integer.MAX_VALUE;
        qv4Var.b = true;
        qv4Var.c = true;
        d = qv4Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof qv4)) {
            return false;
        }
        qv4 qv4Var = (qv4) obj;
        return this.a == qv4Var.a && this.b == qv4Var.b && this.c == qv4Var.c;
    }

    public final int hashCode() {
        return (this.a ^ (this.b ? 4194304 : 0)) ^ (this.c ? 8388608 : 0);
    }
}
