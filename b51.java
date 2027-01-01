package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b51 extends k68 {
    public static final b51 c;

    static {
        d51.a.getClass();
        c = new b51(t51.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        x41 x41Var = (x41) obj;
        x41Var.getClass();
        char cQ = jl1Var.q(this.b, i2);
        x41Var.b(x41Var.d() + 1);
        char[] cArr = x41Var.a;
        int i3 = x41Var.b;
        x41Var.b = i3 + 1;
        cArr[i3] = cQ;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        x41 x41Var = new x41();
        x41Var.a = cArr;
        x41Var.b = cArr.length;
        x41Var.b(10);
        return x41Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new char[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        char[] cArr = (char[]) obj;
        kl1Var.getClass();
        cArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.E(this.b, i3, cArr[i3]);
        }
    }
}
