package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class k06 extends k68 {
    public static final k06 c;

    static {
        l06.a.getClass();
        c = new k06(v06.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        h06 h06Var = (h06) obj;
        h06Var.getClass();
        long jF = jl1Var.f(this.b, i2);
        h06Var.b(h06Var.d() + 1);
        long[] jArr = h06Var.a;
        int i3 = h06Var.b;
        h06Var.b = i3 + 1;
        jArr[i3] = jF;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        h06 h06Var = new h06();
        h06Var.a = jArr;
        h06Var.b = jArr.length;
        h06Var.b(10);
        return h06Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new long[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        long[] jArr = (long[]) obj;
        kl1Var.getClass();
        jArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.s(this.b, i3, jArr[i3]);
        }
    }
}
