package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pz5 extends gf8 {
    public final int k;
    public final int l;
    public final String m;

    public pz5(int i2, int i3, String str) {
        this.k = i2;
        this.l = i3;
        this.m = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz5)) {
            return false;
        }
        pz5 pz5Var = (pz5) obj;
        return this.k == pz5Var.k && this.l == pz5Var.l && this.m.equals(pz5Var.m);
    }

    public final int hashCode() {
        return this.m.hashCode() + ij6.d(this.l, Integer.hashCode(this.k) * 31, 31);
    }

    public final String toString() {
        return dv9.l(jl5.m(this.k, this.l, "CommonLoginChannel(id=", ", icon=", ", name="), this.m, ")");
    }
}
