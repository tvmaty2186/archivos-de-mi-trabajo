package defpackage;

import io.bidmachine.media3.common.b;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yn2 implements cha {
    public final byte[] a = new byte[4096];

    @Override // defpackage.cha
    public final void a(gl7 gl7Var, int i2, int i3) {
        gl7Var.G(i2);
    }

    @Override // defpackage.cha
    public final int b(q12 q12Var, int i2, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i3 = q12Var.read(bArr, 0, Math.min(bArr.length, i2));
        if (i3 != -1) {
            return i3;
        }
        if (z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    @Override // defpackage.cha
    public final void d(b bVar) {
    }

    @Override // defpackage.cha
    public final void c(long j, int i2, int i3, int i4, aha ahaVar) {
    }
}
