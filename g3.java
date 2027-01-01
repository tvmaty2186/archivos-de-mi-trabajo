package defpackage;

import com.applovin.shadow.okio.Utf8;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g3 implements bi3 {
    public final i3 a = new i3(MimeTypes.AUDIO_AC3);
    public final gl7 b = new gl7(2786);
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
        int i2 = di3Var.read(gl7Var.a, 0, 2786);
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
        int iL;
        gl7 gl7Var = new gl7(10);
        int i2 = 0;
        while (true) {
            y72Var = (y72) di3Var;
            y72Var.peekFully(gl7Var.a, 0, 10, false);
            gl7Var.F(0);
            if (gl7Var.w() != 4801587) {
                break;
            }
            gl7Var.G(3);
            int iS = gl7Var.s();
            i2 += iS + 10;
            y72Var.b(iS, false);
        }
        y72Var.f = 0;
        y72Var.b(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            y72Var.peekFully(gl7Var.a, 0, 6, false);
            gl7Var.F(0);
            if (gl7Var.z() != 2935) {
                y72Var.f = 0;
                i4++;
                if (i4 - i2 >= 8192) {
                    break;
                }
                y72Var.b(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] bArr = gl7Var.a;
                if (bArr.length < 6) {
                    iL = -1;
                } else if (((bArr[5] & 248) >> 3) > 10) {
                    iL = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                } else {
                    byte b = bArr[4];
                    iL = jr0.l((b & 192) >> 6, b & Utf8.REPLACEMENT_BYTE);
                }
                if (iL == -1) {
                    break;
                }
                y72Var.b(iL - 6, false);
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
