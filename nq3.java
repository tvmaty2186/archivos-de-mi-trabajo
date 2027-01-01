package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class nq3 extends k68 {
    public static final nq3 c;

    static {
        oq3.a.getClass();
        c = new nq3(sq3.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        jq3 jq3Var = (jq3) obj;
        jq3Var.getClass();
        float fW = jl1Var.w(this.b, i2);
        jq3Var.b(jq3Var.d() + 1);
        float[] fArr = jq3Var.a;
        int i3 = jq3Var.b;
        jq3Var.b = i3 + 1;
        fArr[i3] = fW;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        jq3 jq3Var = new jq3();
        jq3Var.a = fArr;
        jq3Var.b = fArr.length;
        jq3Var.b(10);
        return jq3Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new float[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        float[] fArr = (float[]) obj;
        kl1Var.getClass();
        fArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.B(this.b, i3, fArr[i3]);
        }
    }
}
