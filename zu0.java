package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class zu0 extends k68 {
    public static final zu0 c;

    static {
        lv0.a.getClass();
        c = new zu0(rv0.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        tu0 tu0Var = (tu0) obj;
        tu0Var.getClass();
        byte bG = jl1Var.g(this.b, i2);
        tu0Var.b(tu0Var.d() + 1);
        byte[] bArr = tu0Var.a;
        int i3 = tu0Var.b;
        tu0Var.b = i3 + 1;
        bArr[i3] = bG;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        tu0 tu0Var = new tu0();
        tu0Var.a = bArr;
        tu0Var.b = bArr.length;
        tu0Var.b(10);
        return tu0Var;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new byte[0];
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        byte[] bArr = (byte[]) obj;
        kl1Var.getClass();
        bArr.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            kl1Var.g(this.b, i3, bArr[i3]);
        }
    }
}
