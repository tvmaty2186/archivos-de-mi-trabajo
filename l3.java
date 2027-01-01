package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class l3 implements ci3 {
    public final j3 a = new j3(null, 1);
    public final hl7 b = new hl7(16384);
    public boolean c;

    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws EOFException, InterruptedIOException {
        hl7 hl7Var = this.b;
        int i2 = ((z72) ei3Var).read(hl7Var.a, 0, 16384);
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
        int i2;
        hl7 hl7Var = new hl7(10);
        int i3 = 0;
        while (true) {
            z72Var = (z72) ei3Var;
            z72Var.peekFully(hl7Var.a, 0, 10, false);
            hl7Var.A(0);
            if (hl7Var.s() != 4801587) {
                break;
            }
            hl7Var.B(3);
            int iP = hl7Var.p();
            i3 += iP + 10;
            z72Var.c(iP, false);
        }
        z72Var.f = 0;
        z72Var.c(i3, false);
        int i4 = 0;
        int i5 = i3;
        while (true) {
            int i6 = 7;
            z72Var.peekFully(hl7Var.a, 0, 7, false);
            hl7Var.A(0);
            int iV = hl7Var.v();
            if (iV == 44096 || iV == 44097) {
                i4++;
                if (i4 >= 4) {
                    return true;
                }
                byte[] bArr = hl7Var.a;
                if (bArr.length < 7) {
                    i2 = -1;
                } else {
                    int i7 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i7 == 65535) {
                        i7 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i6 = 4;
                    }
                    if (iV == 44097) {
                        i6 += 2;
                    }
                    i2 = i7 + i6;
                }
                if (i2 == -1) {
                    break;
                }
                z72Var.c(i2 - 7, false);
            } else {
                z72Var.f = 0;
                i5++;
                if (i5 - i3 >= 8192) {
                    break;
                }
                z72Var.c(i5, false);
                i4 = 0;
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
