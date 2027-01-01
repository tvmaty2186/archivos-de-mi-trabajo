package defpackage;

import kotlinx.serialization.encoding.Encoder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class tna extends k68 {
    public static final tna c;

    static {
        qna.b.getClass();
        c = new tna(una.a);
    }

    @Override // defpackage.k0
    public final int d(Object obj) {
        return ((rna) obj).a.length;
    }

    @Override // defpackage.bd1, defpackage.k0
    public final void f(jl1 jl1Var, int i2, Object obj) {
        sna snaVar = (sna) obj;
        snaVar.getClass();
        byte bE = jl1Var.e(this.b, i2).E();
        pna pnaVar = qna.b;
        snaVar.b(snaVar.d() + 1);
        byte[] bArr = snaVar.a;
        int i3 = snaVar.b;
        snaVar.b = i3 + 1;
        bArr[i3] = bE;
    }

    @Override // defpackage.k0
    public final Object g(Object obj) {
        byte[] bArr = ((rna) obj).a;
        sna snaVar = new sna();
        snaVar.a = bArr;
        snaVar.b = bArr.length;
        snaVar.b(10);
        return snaVar;
    }

    @Override // defpackage.k68
    public final Object j() {
        return new rna(new byte[0]);
    }

    @Override // defpackage.k68
    public final void k(kl1 kl1Var, Object obj, int i2) {
        byte[] bArr = ((rna) obj).a;
        kl1Var.getClass();
        for (int i3 = 0; i3 < i2; i3++) {
            Encoder encoderY = kl1Var.y(this.b, i3);
            byte b = bArr[i3];
            pna pnaVar = qna.b;
            encoderY.f(b);
        }
    }
}
