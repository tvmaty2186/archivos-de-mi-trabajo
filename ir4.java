package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ir4 implements c22 {
    public final c22 a;
    public final int b;
    public final u98 c;
    public final byte[] d;
    public int e;

    public ir4(c22 c22Var, int i2, u98 u98Var) {
        jna.d(i2 > 0);
        this.a = c22Var;
        this.b = i2;
        this.c = u98Var;
        this.d = new byte[1];
        this.e = i2;
    }

    @Override // defpackage.c22
    public final long b(f22 f22Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.c22
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.c22
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // defpackage.c22
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.c22
    public final void i(n62 n62Var) {
        n62Var.getClass();
        this.a.i(n62Var);
    }

    @Override // defpackage.r12
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.e;
        c22 c22Var = this.a;
        if (i4 == 0) {
            byte[] bArr2 = this.d;
            int i5 = 0;
            if (c22Var.read(bArr2, 0, 1) != -1) {
                int i6 = (bArr2[0] & 255) << 4;
                if (i6 != 0) {
                    byte[] bArr3 = new byte[i6];
                    int i7 = i6;
                    while (i7 > 0) {
                        int i8 = c22Var.read(bArr3, i5, i7);
                        if (i8 != -1) {
                            i5 += i8;
                            i7 -= i8;
                        }
                    }
                    while (i6 > 0 && bArr3[i6 - 1] == 0) {
                        i6--;
                    }
                    if (i6 > 0) {
                        hl7 hl7Var = new hl7(bArr3, i6);
                        u98 u98Var = this.c;
                        long jMax = !u98Var.l ? u98Var.f4274i : Math.max(u98Var.m.i(true), u98Var.f4274i);
                        int iA = hl7Var.a();
                        v49 v49Var = u98Var.k;
                        v49Var.getClass();
                        v49Var.d(iA, hl7Var);
                        v49Var.c(jMax, 1, iA, 0, null);
                        u98Var.l = true;
                    }
                }
                this.e = this.b;
            }
            return -1;
        }
        int i9 = c22Var.read(bArr, i2, Math.min(this.e, i3));
        if (i9 != -1) {
            this.e -= i9;
        }
        return i9;
    }
}
