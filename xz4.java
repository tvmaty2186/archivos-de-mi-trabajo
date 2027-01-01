package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class xz4 extends k68 {
    public static final xz4 c;

    static {
        zz4.a.getClass();
        c = new xz4(h05.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        uz4 uz4Var = (uz4) obj;
        uz4Var.getClass();
        int iH = jl1Var.h(this.b, i2);
        uz4Var.b(uz4Var.d() + 1);
        int[] iArr = uz4Var.a;
        int i3 = uz4Var.b;
        uz4Var.b = i3 + 1;
        iArr[i3] = iH;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        uz4 uz4Var = new uz4();
        uz4Var.a = iArr;
        uz4Var.b = iArr.length;
        uz4Var.b(10);
        return uz4Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new int[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        int[] iArr = (int[]) obj;
        kl1Var.getClass();
        iArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.C(i3, iArr[i3], this.b);
        }
    }
}
