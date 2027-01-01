package defpackage;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class vpa extends k68 {
    public static final vpa c;

    static {
        spa.b.getClass();
        c = new vpa(wpa.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        return ((tpa) obj).a.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        upa upaVar = (upa) obj;
        upaVar.getClass();
        short sK = jl1Var.e(this.b, i2).k();
        rpa rpaVar = spa.b;
        upaVar.b(upaVar.d() + 1);
        short[] sArr = upaVar.a;
        int i3 = upaVar.b;
        upaVar.b = i3 + 1;
        sArr[i3] = sK;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        short[] sArr = ((tpa) obj).a;
        upa upaVar = new upa();
        upaVar.a = sArr;
        upaVar.b = sArr.length;
        upaVar.b(10);
        return upaVar;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new tpa(new short[0]);
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        short[] sArr = ((tpa) obj).a;
        kl1Var.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderY = kl1Var.y(this.b, i3);
            short s = sArr[i3];
            rpa rpaVar = spa.b;
            encoderY.k(s);
        }
    }
}
