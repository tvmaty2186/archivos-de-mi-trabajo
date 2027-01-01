package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class k3 implements bi3 {
    public final i3 a = new i3(null, 0, "audio/ac4", 1);
    public final gl7 b = new gl7(16384);
    public boolean c;

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.a.j(fi3Var, new fla(0, 1, 0, (byte) 0));
        fi3Var.endTracks();
        fi3Var.f(new na0(C.TIME_UNSET));
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) {
        gl7 gl7Var = this.b;
        int i2 = di3Var.read(gl7Var.a, 0, 16384);
        if (i2 == -1) {
            return -1;
        }
        gl7Var.F(0);
        gl7Var.E(i2);
        boolean z = this.c;
        i3 i3Var = this.a;
        if (!z) {
            i3Var.o = 0L;
            this.c = true;
        }
        i3Var.i(gl7Var);
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        y72 y72Var;
        int i2;
        gl7 gl7Var = new gl7(10);
        int i3 = 0;
        while (true) {
            y72Var = (y72) di3Var;
            y72Var.peekFully(gl7Var.a, 0, 10, false);
            gl7Var.F(0);
            if (gl7Var.w() != 4801587) {
                break;
            }
            gl7Var.G(3);
            int iS = gl7Var.s();
            i3 += iS + 10;
            y72Var.b(iS, false);
        }
        y72Var.f = 0;
        y72Var.b(i3, false);
        int i4 = 0;
        int i5 = i3;
        while (true) {
            int i6 = 7;
            y72Var.peekFully(gl7Var.a, 0, 7, false);
            gl7Var.F(0);
            int iZ = gl7Var.z();
            if (iZ == 44096 || iZ == 44097) {
                i4++;
                if (i4 >= 4) {
                    return true;
                }
                byte[] bArr = gl7Var.a;
                if (bArr.length < 7) {
                    i2 = -1;
                } else {
                    int i7 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i7 == 65535) {
                        i7 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i6 = 4;
                    }
                    if (iZ == 44097) {
                        i6 += 2;
                    }
                    i2 = i7 + i6;
                }
                if (i2 == -1) {
                    break;
                }
                y72Var.b(i2 - 7, false);
            } else {
                y72Var.f = 0;
                i5++;
                if (i5 - i3 >= 8192) {
                    break;
                }
                y72Var.b(i5, false);
                i4 = 0;
            }
        }
        return false;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.c = false;
        this.a.seek();
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
