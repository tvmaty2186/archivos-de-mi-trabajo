package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class gk9 extends k68 {
    public static final gk9 c;

    static {
        hk9.a.getClass();
        c = new gk9(ik9.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        fk9 fk9Var = (fk9) obj;
        fk9Var.getClass();
        short sN = jl1Var.n(this.b, i2);
        fk9Var.b(fk9Var.d() + 1);
        short[] sArr = fk9Var.a;
        int i3 = fk9Var.b;
        fk9Var.b = i3 + 1;
        sArr[i3] = sN;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        fk9 fk9Var = new fk9();
        fk9Var.a = sArr;
        fk9Var.b = sArr.length;
        fk9Var.b(10);
        return fk9Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new short[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        short[] sArr = (short[]) obj;
        kl1Var.getClass();
        sArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.v(this.b, i3, sArr[i3]);
        }
    }
}
