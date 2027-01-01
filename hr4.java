package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class hr4 implements b22 {
    public final b22 a;
    public final int b;
    public final t98 c;
    public final byte[] d;
    public int e;

    public hr4(b22 b22Var, int i2, t98 t98Var) {
        bxb.h(i2 > 0);
        this.a = b22Var;
        this.b = i2;
        this.c = t98Var;
        this.d = new byte[1];
        this.e = i2;
    }

    @Override // defpackage.b22
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.b22
    public final void d(m62 m62Var) {
        m62Var.getClass();
        this.a.d(m62Var);
    }

    @Override // defpackage.b22
    public final Map getResponseHeaders() {
        return this.a.getResponseHeaders();
    }

    @Override // defpackage.b22
    public final Uri getUri() {
        return this.a.getUri();
    }

    @Override // defpackage.b22
    public final long j(e22 e22Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.q12
    public final int read(byte[] bArr, int i2, int i3) {
        int i4 = this.e;
        b22 b22Var = this.a;
        if (i4 == 0) {
            byte[] bArr2 = this.d;
            if (b22Var.read(bArr2, 0, 1) != -1) {
                int i5 = (bArr2[0] & 255) << 4;
                if (i5 != 0) {
                    byte[] bArr3 = new byte[i5];
                    int i6 = i5;
                    int i7 = 0;
                    while (i6 > 0) {
                        int i8 = b22Var.read(bArr3, i7, i6);
                        if (i8 != -1) {
                            i7 += i8;
                            i6 -= i8;
                        }
                    }
                    while (i5 > 0 && bArr3[i5 - 1] == 0) {
                        i5--;
                    }
                    if (i5 > 0) {
                        gl7 gl7Var = new gl7(bArr3, i5);
                        t98 t98Var = this.c;
                        long jMax = !t98Var.l ? t98Var.f4186i : Math.max(t98Var.m.k(true), t98Var.f4186i);
                        int iA = gl7Var.a();
                        cha chaVar = t98Var.k;
                        chaVar.getClass();
                        chaVar.a(gl7Var, iA, 0);
                        chaVar.c(jMax, 1, iA, 0, null);
                        t98Var.l = true;
                    }
                }
                this.e = this.b;
            }
            return -1;
        }
        int i9 = b22Var.read(bArr, i2, Math.min(this.e, i3));
        if (i9 != -1) {
            this.e -= i9;
        }
        return i9;
    }
}
