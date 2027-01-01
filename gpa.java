package defpackage;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class gpa extends k68 {
    public static final gpa c;

    static {
        dpa.b.getClass();
        c = new gpa(hpa.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        return ((epa) obj).a.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        fpa fpaVar = (fpa) obj;
        fpaVar.getClass();
        int iS = jl1Var.e(this.b, i2).s();
        apa apaVar = dpa.b;
        fpaVar.b(fpaVar.d() + 1);
        int[] iArr = fpaVar.a;
        int i3 = fpaVar.b;
        fpaVar.b = i3 + 1;
        iArr[i3] = iS;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        int[] iArr = ((epa) obj).a;
        fpa fpaVar = new fpa();
        fpaVar.a = iArr;
        fpaVar.b = iArr.length;
        fpaVar.b(10);
        return fpaVar;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new epa(new int[0]);
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        int[] iArr = ((epa) obj).a;
        kl1Var.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderY = kl1Var.y(this.b, i3);
            int i4 = iArr[i3];
            apa apaVar = dpa.b;
            encoderY.q(i4);
        }
    }
}
