package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.io.InterruptedIOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class bh implements ci3 {
    public final hl7 c;
    public final b31 d;
    public gi3 e;
    public long f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f345h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f346i;
    public final dh a = new dh(true, null);
    public final hl7 b = new hl7(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
    public long g = -1;

    public bh() {
        hl7 hl7Var = new hl7(10);
        this.c = hl7Var;
        byte[] bArr = hl7Var.a;
        this.d = new b31(bArr, bArr.length, 3, (byte) 0);
    }

    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException, EOFException, InterruptedIOException {
        jna.i(this.e);
        long j = ((z72) ei3Var).c;
        hl7 hl7Var = this.b;
        int i2 = ((z72) ei3Var).read(hl7Var.a, 0, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        boolean z = i2 == -1;
        if (!this.f346i) {
            this.e.h(new oa0(C.TIME_UNSET));
            this.f346i = true;
        }
        if (z) {
            return -1;
        }
        hl7Var.A(0);
        hl7Var.z(i2);
        boolean z2 = this.f345h;
        dh dhVar = this.a;
        if (!z2) {
            dhVar.b(4, this.f);
            this.f345h = true;
        }
        dhVar.a(hl7Var);
        return 0;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.e = gi3Var;
        this.a.c(gi3Var, new fla(0, 1, 1, (byte) 0));
        gi3Var.endTracks();
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        hl7 hl7Var;
        int i2 = 0;
        while (true) {
            hl7Var = this.c;
            ei3Var.peekFully(hl7Var.a, 0, 10);
            hl7Var.A(0);
            if (hl7Var.s() != 4801587) {
                break;
            }
            hl7Var.B(3);
            int iP = hl7Var.p();
            i2 += iP + 10;
            ei3Var.advancePeekPosition(iP);
        }
        ei3Var.resetPeekPosition();
        ei3Var.advancePeekPosition(i2);
        if (this.g == -1) {
            this.g = i2;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = i2;
        do {
            z72 z72Var = (z72) ei3Var;
            z72Var.peekFully(hl7Var.a, 0, 2, false);
            hl7Var.A(0);
            if ((hl7Var.v() & 65526) == 65520) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                z72Var.peekFully(hl7Var.a, 0, 4, false);
                b31 b31Var = this.d;
                b31Var.q(14);
                int i6 = b31Var.i(13);
                if (i6 <= 6) {
                    i5++;
                    z72Var.f = 0;
                    z72Var.c(i5, false);
                } else {
                    z72Var.c(i6 - 6, false);
                    i4 += i6;
                }
            } else {
                i5++;
                z72Var.f = 0;
                z72Var.c(i5, false);
            }
            i3 = 0;
            i4 = 0;
        } while (i5 - i2 < 8192);
        return false;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.f345h = false;
        this.a.seek();
        this.f = j2;
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
