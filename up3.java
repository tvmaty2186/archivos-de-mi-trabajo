package defpackage;

import io.bidmachine.media3.common.b;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class up3 extends gy9 {
    public wp3 o;
    public tp3 p;

    @Override // defpackage.gy9
    public final long b(gl7 gl7Var) {
        byte[] bArr = gl7Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i2 = (bArr[2] & 255) >> 4;
        if (i2 == 6 || i2 == 7) {
            gl7Var.G(4);
            gl7Var.A();
        }
        int iK = bxb.K(i2, gl7Var);
        gl7Var.F(0);
        return iK;
    }

    @Override // defpackage.gy9
    public final boolean d(gl7 gl7Var, long j, ah6 ah6Var) {
        byte[] bArr = gl7Var.a;
        wp3 wp3Var = this.o;
        if (wp3Var == null) {
            wp3 wp3Var2 = new wp3(bArr, 17, 0);
            this.o = wp3Var2;
            mx3 mx3VarA = wp3Var2.e(Arrays.copyOfRange(bArr, 9, gl7Var.c), null).a();
            mx3VarA.l = rk6.p("audio/ogg");
            ah6Var.b = new b(mx3VarA);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) != 3) {
            if (b != -1) {
                return true;
            }
            tp3 tp3Var = this.p;
            if (tp3Var != null) {
                tp3Var.b = j;
                ah6Var.c = tp3Var;
            }
            ((b) ah6Var.b).getClass();
            return false;
        }
        b72 b72VarL = f6c.L(gl7Var);
        wp3 wp3Var3 = new wp3(wp3Var.b, wp3Var.c, wp3Var.d, wp3Var.e, wp3Var.f, wp3Var.f4508h, wp3Var.f4509i, wp3Var.k, b72VarL, (uj6) wp3Var.m);
        this.o = wp3Var3;
        tp3 tp3Var2 = new tp3(0);
        tp3Var2.d = wp3Var3;
        tp3Var2.e = b72VarL;
        tp3Var2.b = -1L;
        tp3Var2.c = -1L;
        this.p = tp3Var2;
        return true;
    }

    @Override // defpackage.gy9
    public final void f(boolean z) {
        super.f(z);
        if (z) {
            this.o = null;
            this.p = null;
        }
    }
}
