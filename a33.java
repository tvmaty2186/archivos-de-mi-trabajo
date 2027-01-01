package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class a33 implements dha {
    public final byte[] a = new byte[4096];

    @Override // defpackage.dha
    public final int a(r12 r12Var, int i2, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i3 = r12Var.read(bArr, 0, Math.min(bArr.length, i2));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    @Override // defpackage.dha
    public final void d(int i2, hl7 hl7Var) {
        hl7Var.B(i2);
    }

    @Override // defpackage.dha
    public final void b(ox3 ox3Var) {
    }

    @Override // defpackage.dha
    public final void c(long j, int i2, int i3, int i4, bha bhaVar) {
    }
}
