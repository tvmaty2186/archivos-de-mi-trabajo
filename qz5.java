package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qz5 extends gf8 {
    public final int k;
    public final int l;
    public final String m;
    public final int n;
    public final int o;

    public qz5(int i2, int i3, int i4, int i5, String str) {
        this.k = i2;
        this.l = i3;
        this.m = str;
        this.n = i4;
        this.o = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof qz5)) {
            return false;
        }
        qz5 qz5Var = (qz5) obj;
        return this.k == qz5Var.k && this.l == qz5Var.l && this.m.equals(qz5Var.m) && this.n == qz5Var.n && this.o == qz5Var.o;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + ij6.d(this.n, y02.d(ij6.d(this.l, Integer.hashCode(this.k) * 31, 31), 31, this.m), 31);
    }

    public final String toString() {
        StringBuilder sbM = jl5.m(this.k, this.l, "LastLoginChannel(id=", ", icon=", ", name=");
        yz0.l(this.n, this.m, ", background=", ", textColor=", sbM);
        return js1.k(sbM, ")", this.o);
    }
}
