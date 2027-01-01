package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class mp3 implements nl0 {
    public final wp3 a;
    public final int b;
    public final sp3 c = new sp3(0);

    public mp3(wp3 wp3Var, int i2) {
        this.a = wp3Var;
        this.b = i2;
    }

    public final long a(di3 di3Var) {
        sp3 sp3Var;
        wp3 wp3Var;
        int iA;
        while (true) {
            long peekPosition = di3Var.getPeekPosition();
            long length = di3Var.getLength() - 6;
            sp3Var = this.c;
            wp3Var = this.a;
            if (peekPosition >= length) {
                break;
            }
            long peekPosition2 = di3Var.getPeekPosition();
            byte[] bArr = new byte[2];
            int i2 = 0;
            boolean zF = false;
            di3Var.peekFully(bArr, 0, 2);
            int i3 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i4 = this.b;
            if (i3 != i4) {
                di3Var.resetPeekPosition();
                di3Var.advancePeekPosition((int) (peekPosition2 - di3Var.getPosition()));
            } else {
                gl7 gl7Var = new gl7(16);
                System.arraycopy(bArr, 0, gl7Var.a, 0, 2);
                byte[] bArr2 = gl7Var.a;
                while (i2 < 14 && (iA = di3Var.a(2 + i2, 14 - i2, bArr2)) != -1) {
                    i2 += iA;
                }
                gl7Var.E(i2);
                di3Var.resetPeekPosition();
                di3Var.advancePeekPosition((int) (peekPosition2 - di3Var.getPosition()));
                zF = bxb.f(gl7Var, wp3Var, i4, sp3Var);
            }
            if (zF) {
                break;
            }
            di3Var.advancePeekPosition(1);
        }
        if (di3Var.getPeekPosition() < di3Var.getLength() - 6) {
            return sp3Var.b;
        }
        di3Var.advancePeekPosition((int) (di3Var.getLength() - di3Var.getPeekPosition()));
        return wp3Var.k;
    }

    @Override // defpackage.nl0
    public final ml0 d(di3 di3Var, long j) {
        long position = di3Var.getPosition();
        long jA = a(di3Var);
        long peekPosition = di3Var.getPeekPosition();
        di3Var.advancePeekPosition(Math.max(6, this.a.d));
        long jA2 = a(di3Var);
        long peekPosition2 = di3Var.getPeekPosition();
        if (jA > j || jA2 <= j) {
            return jA2 <= j ? new ml0(-2, jA2, peekPosition2) : new ml0(-1, jA, position);
        }
        return new ml0(0, C.TIME_UNSET, peekPosition);
    }
}
