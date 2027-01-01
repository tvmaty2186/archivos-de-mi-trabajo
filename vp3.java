package defpackage;

import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class vp3 extends gy9 {
    public wp3 o;
    public tp3 p;

    @Override // defpackage.gy9
    public final long c(hl7 hl7Var) {
        byte[] bArr = hl7Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i2 = (bArr[2] & 255) >> 4;
        if (i2 == 6 || i2 == 7) {
            hl7Var.B(4);
            hl7Var.w();
        }
        int iD = yzb.D(i2, hl7Var);
        hl7Var.A(0);
        return iD;
    }

    @Override // defpackage.gy9
    public final boolean e(hl7 hl7Var, long j, ee6 ee6Var) {
        byte[] bArr = hl7Var.a;
        wp3 wp3Var = this.o;
        if (wp3Var == null) {
            wp3 wp3Var2 = new wp3(bArr, 17, 1);
            this.o = wp3Var2;
            ee6Var.b = wp3Var2.d(Arrays.copyOfRange(bArr, 9, hl7Var.c), null);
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
                ee6Var.c = tp3Var;
            }
            ((ox3) ee6Var.b).getClass();
            return false;
        }
        j72 j72VarN = qhc.N(hl7Var);
        wp3 wp3Var3 = new wp3(wp3Var.b, wp3Var.c, wp3Var.d, wp3Var.e, wp3Var.f, wp3Var.f4508h, wp3Var.f4509i, wp3Var.k, j72VarN, (Metadata) wp3Var.m);
        this.o = wp3Var3;
        tp3 tp3Var2 = new tp3(1);
        tp3Var2.d = wp3Var3;
        tp3Var2.e = j72VarN;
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
