package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class fq0 extends k68 {
    public static final fq0 c;

    static {
        gq0.a.getClass();
        c = new fq0(hq0.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        cq0 cq0Var = (cq0) obj;
        cq0Var.getClass();
        boolean zY = jl1Var.y(this.b, i2);
        cq0Var.b(cq0Var.d() + 1);
        boolean[] zArr = cq0Var.a;
        int i3 = cq0Var.b;
        cq0Var.b = i3 + 1;
        zArr[i3] = zY;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        cq0 cq0Var = new cq0();
        cq0Var.a = zArr;
        cq0Var.b = zArr.length;
        cq0Var.b(10);
        return cq0Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new boolean[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        boolean[] zArr = (boolean[]) obj;
        kl1Var.getClass();
        zArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.n(this.b, i3, zArr[i3]);
        }
    }
}
