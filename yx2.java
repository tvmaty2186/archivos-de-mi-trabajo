package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class yx2 extends k68 {
    public static final yx2 c;

    static {
        ay2.a.getClass();
        c = new yx2(dy2.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        vx2 vx2Var = (vx2) obj;
        vx2Var.getClass();
        double dC = jl1Var.C(this.b, i2);
        vx2Var.b(vx2Var.d() + 1);
        double[] dArr = vx2Var.a;
        int i3 = vx2Var.b;
        vx2Var.b = i3 + 1;
        dArr[i3] = dC;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        vx2 vx2Var = new vx2();
        vx2Var.a = dArr;
        vx2Var.b = dArr.length;
        vx2Var.b(10);
        return vx2Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new double[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        double[] dArr = (double[]) obj;
        kl1Var.getClass();
        dArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.F(this.b, i3, dArr[i3]);
        }
    }
}
