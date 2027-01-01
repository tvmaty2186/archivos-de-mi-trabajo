package defpackage;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ah implements bi3 {
    public final gl7 c;
    public final b31 d;
    public fi3 e;
    public long f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f66h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f67i;
    public final ch a = new ch(true, null, 0, MimeTypes.AUDIO_AAC);
    public final gl7 b = new gl7(VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
    public long g = -1;

    public ah(int i2) {
        gl7 gl7Var = new gl7(10);
        this.c = gl7Var;
        byte[] bArr = gl7Var.a;
        this.d = new b31(bArr, bArr.length, 2, (byte) 0);
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.e = fi3Var;
        this.a.j(fi3Var, new fla(0, 1, 0, (byte) 0));
        fi3Var.endTracks();
    }

    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        bxb.n(this.e);
        di3Var.getLength();
        gl7 gl7Var = this.b;
        int i2 = di3Var.read(gl7Var.a, 0, VttCssStyle.STYLE_HAS_SHADOW_WIDTH);
        boolean z = i2 == -1;
        if (!this.f67i) {
            this.e.f(new na0(C.TIME_UNSET));
            this.f67i = true;
        }
        if (z) {
            return -1;
        }
        gl7Var.F(0);
        gl7Var.E(i2);
        boolean z2 = this.f66h;
        ch chVar = this.a;
        if (!z2) {
            chVar.u = this.f;
            this.f66h = true;
        }
        chVar.i(gl7Var);
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        gl7 gl7Var;
        int i2 = 0;
        while (true) {
            gl7Var = this.c;
            di3Var.peekFully(gl7Var.a, 0, 10);
            gl7Var.F(0);
            if (gl7Var.w() != 4801587) {
                break;
            }
            gl7Var.G(3);
            int iS = gl7Var.s();
            i2 += iS + 10;
            di3Var.advancePeekPosition(iS);
        }
        di3Var.resetPeekPosition();
        di3Var.advancePeekPosition(i2);
        if (this.g == -1) {
            this.g = i2;
        }
        int i3 = 0;
        int i4 = 0;
        int i5 = i2;
        do {
            y72 y72Var = (y72) di3Var;
            y72Var.peekFully(gl7Var.a, 0, 2, false);
            gl7Var.F(0);
            if ((gl7Var.z() & 65526) == 65520) {
                i3++;
                if (i3 >= 4 && i4 > 188) {
                    return true;
                }
                y72Var.peekFully(gl7Var.a, 0, 4, false);
                b31 b31Var = this.d;
                b31Var.q(14);
                int i6 = b31Var.i(13);
                if (i6 <= 6) {
                    i5++;
                    y72Var.f = 0;
                    y72Var.b(i5, false);
                } else {
                    y72Var.b(i6 - 6, false);
                    i4 += i6;
                }
            } else {
                i5++;
                y72Var.f = 0;
                y72Var.b(i5, false);
            }
            i3 = 0;
            i4 = 0;
        } while (i5 - i2 < 8192);
        return false;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.f66h = false;
        this.a.seek();
        this.f = j2;
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
