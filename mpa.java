package defpackage;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class mpa extends k68 {
    public static final mpa c;

    static {
        jpa.b.getClass();
        c = new mpa(npa.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        return ((kpa) obj).a.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        lpa lpaVar = (lpa) obj;
        lpaVar.getClass();
        long jI = jl1Var.e(this.b, i2).i();
        ipa ipaVar = jpa.b;
        lpaVar.b(lpaVar.d() + 1);
        long[] jArr = lpaVar.a;
        int i3 = lpaVar.b;
        lpaVar.b = i3 + 1;
        jArr[i3] = jI;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        long[] jArr = ((kpa) obj).a;
        lpa lpaVar = new lpa();
        lpaVar.a = jArr;
        lpaVar.b = jArr.length;
        lpaVar.b(10);
        return lpaVar;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new kpa(new long[0]);
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        long[] jArr = ((kpa) obj).a;
        kl1Var.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderY = kl1Var.y(this.b, i3);
            long j = jArr[i3];
            ipa ipaVar = jpa.b;
            encoderY.x(j);
        }
    }
}
