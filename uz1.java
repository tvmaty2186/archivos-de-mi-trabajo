package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class uz1 {
    public final xd8 a;
    public final boolean b;

    public uz1(xd8 xd8Var, boolean z) {
        this.a = xd8Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof uz1) {
            uz1 uz1Var = (uz1) obj;
            if (uz1Var.a.equals(this.a) && uz1Var.b == this.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.valueOf(this.b).hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }
}
