package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class np3 implements ol0 {
    public final wp3 a;
    public final int b;
    public final sp3 c = new sp3(1);

    public np3(wp3 wp3Var, int i2) {
        this.a = wp3Var;
        this.b = i2;
    }

    public final long a(ei3 ei3Var) {
        sp3 sp3Var;
        wp3 wp3Var;
        int iA;
        while (true) {
            long peekPosition = ei3Var.getPeekPosition();
            long length = ei3Var.getLength() - 6;
            sp3Var = this.c;
            wp3Var = this.a;
            if (peekPosition >= length) {
                break;
            }
            long peekPosition2 = ei3Var.getPeekPosition();
            byte[] bArr = new byte[2];
            int i2 = 0;
            boolean zH = false;
            ei3Var.peekFully(bArr, 0, 2);
            int i3 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i4 = this.b;
            if (i3 != i4) {
                ei3Var.resetPeekPosition();
                ei3Var.advancePeekPosition((int) (peekPosition2 - ei3Var.getPosition()));
            } else {
                hl7 hl7Var = new hl7(16);
                System.arraycopy(bArr, 0, hl7Var.a, 0, 2);
                byte[] bArr2 = hl7Var.a;
                while (i2 < 14 && (iA = ei3Var.a(2 + i2, 14 - i2, bArr2)) != -1) {
                    i2 += iA;
                }
                hl7Var.z(i2);
                ei3Var.resetPeekPosition();
                ei3Var.advancePeekPosition((int) (peekPosition2 - ei3Var.getPosition()));
                zH = yzb.h(hl7Var, wp3Var, i4, sp3Var);
            }
            if (zH) {
                break;
            }
            ei3Var.advancePeekPosition(1);
        }
        if (ei3Var.getPeekPosition() < ei3Var.getLength() - 6) {
            return sp3Var.b;
        }
        ei3Var.advancePeekPosition((int) (ei3Var.getLength() - ei3Var.getPeekPosition()));
        return wp3Var.k;
    }

    @Override // defpackage.ol0
    public final ml0 b(ei3 ei3Var, long j) {
        long position = ei3Var.getPosition();
        long jA = a(ei3Var);
        long peekPosition = ei3Var.getPeekPosition();
        ei3Var.advancePeekPosition(Math.max(6, this.a.d));
        long jA2 = a(ei3Var);
        long peekPosition2 = ei3Var.getPeekPosition();
        if (jA > j || jA2 <= j) {
            return jA2 <= j ? new ml0(-2, jA2, peekPosition2) : new ml0(-1, jA, position);
        }
        return new ml0(0, C.TIME_UNSET, peekPosition);
    }
}
