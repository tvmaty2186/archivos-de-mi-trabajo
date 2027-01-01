package defpackage;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h3 implements ci3 {
    public final j3 a = new j3(null, 0);
    public final hl7 b = new hl7(2786);
    public boolean c;

    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws EOFException, InterruptedIOException {
        hl7 hl7Var = this.b;
        int i2 = ((z72) ei3Var).read(hl7Var.a, 0, 2786);
        if (i2 == -1) {
            return -1;
        }
        hl7Var.A(0);
        hl7Var.z(i2);
        boolean z = this.c;
        j3 j3Var = this.a;
        if (!z) {
            j3Var.b(4, 0L);
            this.c = true;
        }
        j3Var.a(hl7Var);
        return 0;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.a.c(gi3Var, new fla(0, 1, 1, (byte) 0));
        gi3Var.endTracks();
        gi3Var.h(new oa0(C.TIME_UNSET));
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        z72 z72Var;
        int iC;
        hl7 hl7Var = new hl7(10);
        int i2 = 0;
        while (true) {
            z72Var = (z72) ei3Var;
            z72Var.peekFully(hl7Var.a, 0, 10, false);
            hl7Var.A(0);
            if (hl7Var.s() != 4801587) {
                break;
            }
            hl7Var.B(3);
            int iP = hl7Var.p();
            i2 += iP + 10;
            z72Var.c(iP, false);
        }
        z72Var.f = 0;
        z72Var.c(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            z72Var.peekFully(hl7Var.a, 0, 6, false);
            hl7Var.A(0);
            if (hl7Var.v() != 2935) {
                z72Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                z72Var.c(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = hl7Var.a;
                if (bArr.length < 6) {
                    iC = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iC = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iC = lu0.C((b & 192) >> 6, b & Utf8.REPLACEMENT_BYTE);
                }
                if (iC == -1) {
                    break;
                }
                z72Var.c(iC - 6, false);
            }
        }
        return false;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.c = false;
        this.a.seek();
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
