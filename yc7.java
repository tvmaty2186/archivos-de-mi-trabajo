package defpackage;

import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import io.bidmachine.media3.common.ParserException;
import io.bidmachine.media3.common.b;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class yc7 implements bi3 {
    public fi3 a;
    public gy9 b;
    public boolean c;

    public final boolean a(di3 di3Var) {
        boolean zM;
        cd7 cd7Var = new cd7(0);
        if (cd7Var.a(di3Var, true) && (cd7Var.a & 2) == 2) {
            int iMin = Math.min(cd7Var.e, 8);
            gl7 gl7Var = new gl7(iMin);
            di3Var.peekFully(gl7Var.a, 0, iMin);
            gl7Var.F(0);
            if (gl7Var.a() >= 5 && gl7Var.t() == 127 && gl7Var.v() == 1179402563) {
                this.b = new up3(0);
                return true;
            }
            gl7Var.F(0);
            try {
                zM = jx6.M(1, gl7Var, true);
            } catch (ParserException unused) {
                zM = false;
            }
            if (zM) {
                this.b = new xib(0);
            } else {
                gl7Var.F(0);
                if (lh7.g(gl7Var, lh7.p)) {
                    this.b = new lh7(0);
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.a = fi3Var;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0190 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x0191  */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        byte[] bArr;
        bxb.n(this.a);
        if (this.b == null) {
            if (!a(di3Var)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            di3Var.resetPeekPosition();
        }
        if (!this.c) {
            cha chaVarTrack = this.a.track(0, 1);
            this.a.endTracks();
            gy9 gy9Var = this.b;
            gy9Var.l = this.a;
            gy9Var.k = chaVarTrack;
            gy9Var.f(true);
            this.c = true;
        }
        gy9 gy9Var2 = this.b;
        bd7 bd7Var = (bd7) gy9Var2.j;
        bxb.n((cha) gy9Var2.k);
        int i2 = jya.a;
        int i3 = gy9Var2.e;
        if (i3 != 0) {
            if (i3 == 1) {
                di3Var.skipFully((int) gy9Var2.c);
                gy9Var2.e = 2;
                return 0;
            }
            if (i3 != 2) {
                if (i3 == 3) {
                    return -1;
                }
                g0.e();
                return 0;
            }
            long jD = ((dd7) gy9Var2.m).d(di3Var);
            if (jD >= 0) {
                sp3Var.b = jD;
                return 1;
            }
            if (jD < -1) {
                gy9Var2.a(-(jD + 2));
            }
            if (!gy9Var2.f2896h) {
                m99 m99VarCreateSeekMap = ((dd7) gy9Var2.m).createSeekMap();
                bxb.n(m99VarCreateSeekMap);
                ((fi3) gy9Var2.l).f(m99VarCreateSeekMap);
                cha chaVar = (cha) gy9Var2.k;
                m99VarCreateSeekMap.getDurationUs();
                chaVar.getClass();
                gy9Var2.f2896h = true;
            }
            if (gy9Var2.g <= 0 && !bd7Var.b(di3Var)) {
                gy9Var2.e = 3;
                return -1;
            }
            gy9Var2.g = 0L;
            gl7 gl7Var = (gl7) bd7Var.f;
            long jB = gy9Var2.b(gl7Var);
            if (jB >= 0) {
                long j = gy9Var2.d;
                if (j + jB >= gy9Var2.b) {
                    long j2 = (j * 1000000) / ((long) gy9Var2.f);
                    ((cha) gy9Var2.k).a(gl7Var, gl7Var.c, 0);
                    ((cha) gy9Var2.k).c(j2, 1, gl7Var.c, 0, null);
                    gy9Var2.b = -1L;
                }
            }
            gy9Var2.d += jB;
            return 0;
        }
        while (true) {
            boolean zB = bd7Var.b(di3Var);
            gl7 gl7Var2 = (gl7) bd7Var.f;
            if (!zB) {
                gy9Var2.e = 3;
                return -1;
            }
            long position = di3Var.getPosition();
            long j3 = gy9Var2.c;
            gy9Var2.g = position - j3;
            if (!gy9Var2.d(gl7Var2, j3, (ah6) gy9Var2.n)) {
                b bVar = (b) ((ah6) gy9Var2.n).b;
                gy9Var2.f = bVar.E;
                if (!gy9Var2.f2897i) {
                    ((cha) gy9Var2.k).d(bVar);
                    gy9Var2.f2897i = true;
                }
                tp3 tp3Var = (tp3) ((ah6) gy9Var2.n).c;
                if (tp3Var == null) {
                    if (di3Var.getLength() == -1) {
                        gy9Var2.m = new p57(16);
                    } else {
                        cd7 cd7Var = (cd7) bd7Var.e;
                        gy9Var2.m = new aa2(gy9Var2, gy9Var2.c, di3Var.getLength(), cd7Var.d + cd7Var.e, cd7Var.b, (cd7Var.a & 4) != 0);
                    }
                    gy9Var2.e = 2;
                    bArr = gl7Var2.a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    gl7Var2.D(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, gl7Var2.c)), gl7Var2.c);
                    return 0;
                }
                gy9Var2.m = tp3Var;
                gy9Var2.e = 2;
                bArr = gl7Var2.a;
                if (bArr.length == 65025) {
                    return 0;
                }
                gl7Var2.D(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, gl7Var2.c)), gl7Var2.c);
                return 0;
            }
            gy9Var2.c = di3Var.getPosition();
        }
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        try {
            return a(di3Var);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        gy9 gy9Var = this.b;
        if (gy9Var != null) {
            bd7 bd7Var = (bd7) gy9Var.j;
            cd7 cd7Var = (cd7) bd7Var.e;
            cd7Var.a = 0;
            cd7Var.b = 0L;
            cd7Var.c = 0;
            cd7Var.d = 0;
            cd7Var.e = 0;
            ((gl7) bd7Var.f).C(0);
            bd7Var.b = -1;
            bd7Var.d = false;
            if (j == 0) {
                gy9Var.f(!gy9Var.f2896h);
                return;
            }
            if (gy9Var.e != 0) {
                long j3 = (((long) gy9Var.f) * j2) / 1000000;
                gy9Var.b = j3;
                dd7 dd7Var = (dd7) gy9Var.m;
                int i2 = jya.a;
                dd7Var.startSeek(j3);
                gy9Var.e = 2;
            }
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
