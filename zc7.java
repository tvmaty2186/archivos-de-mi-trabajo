package defpackage;

import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ogg.OggPageHeader;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class zc7 implements ci3 {
    public gi3 a;
    public gy9 b;
    public boolean c;

    public final boolean a(ei3 ei3Var) {
        boolean zC;
        cd7 cd7Var = new cd7(1);
        if (cd7Var.b(ei3Var, true) && (cd7Var.a & 2) == 2) {
            int iMin = Math.min(cd7Var.e, 8);
            hl7 hl7Var = new hl7(iMin);
            ei3Var.peekFully(hl7Var.a, 0, iMin);
            hl7Var.A(0);
            if (hl7Var.a() >= 5 && hl7Var.q() == 127 && hl7Var.r() == 1179402563) {
                this.b = new vp3(1);
                return true;
            }
            hl7Var.A(0);
            try {
                zC = ajb.c(1, hl7Var, true);
            } catch (ParserException unused) {
                zC = false;
            }
            if (zC) {
                this.b = new yib(1);
            } else {
                hl7Var.A(0);
                if (mh7.g(hl7Var, mh7.p)) {
                    this.b = new mh7(1);
                }
            }
            return true;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x018a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:71:0x018b  */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException {
        byte[] bArr;
        jna.i(this.a);
        if (this.b == null) {
            if (!a(ei3Var)) {
                throw ParserException.createForMalformedContainer("Failed to determine bitstream type", null);
            }
            ((z72) ei3Var).f = 0;
        }
        if (!this.c) {
            dha dhaVarMo564track = this.a.mo564track(0, 1);
            this.a.endTracks();
            gy9 gy9Var = this.b;
            gy9Var.l = this.a;
            gy9Var.k = dhaVarMo564track;
            gy9Var.f(true);
            this.c = true;
        }
        gy9 gy9Var2 = this.b;
        bd7 bd7Var = (bd7) gy9Var2.j;
        jna.i((dha) gy9Var2.k);
        int i2 = iya.a;
        int i3 = gy9Var2.e;
        if (i3 != 0) {
            if (i3 == 1) {
                ((z72) ei3Var).skipFully((int) gy9Var2.c);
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
            long jB = ((ed7) gy9Var2.m).b(ei3Var);
            if (jB >= 0) {
                sp3Var.b = jB;
                return 1;
            }
            if (jB < -1) {
                gy9Var2.a(-(jB + 2));
            }
            if (!gy9Var2.f2896h) {
                n99 n99VarMo0createSeekMap = ((ed7) gy9Var2.m).mo0createSeekMap();
                jna.i(n99VarMo0createSeekMap);
                ((gi3) gy9Var2.l).h(n99VarMo0createSeekMap);
                gy9Var2.f2896h = true;
            }
            if (gy9Var2.g <= 0 && !bd7Var.c(ei3Var)) {
                gy9Var2.e = 3;
                return -1;
            }
            gy9Var2.g = 0L;
            hl7 hl7Var = (hl7) bd7Var.f;
            long jC = gy9Var2.c(hl7Var);
            if (jC >= 0) {
                long j = gy9Var2.d;
                if (j + jC >= gy9Var2.b) {
                    long j2 = (j * 1000000) / ((long) gy9Var2.f);
                    ((dha) gy9Var2.k).d(hl7Var.c, hl7Var);
                    ((dha) gy9Var2.k).c(j2, 1, hl7Var.c, 0, null);
                    gy9Var2.b = -1L;
                }
            }
            gy9Var2.d += jC;
            return 0;
        }
        while (true) {
            boolean zC = bd7Var.c(ei3Var);
            hl7 hl7Var2 = (hl7) bd7Var.f;
            if (!zC) {
                gy9Var2.e = 3;
                return -1;
            }
            long j3 = ((z72) ei3Var).d;
            long j4 = gy9Var2.c;
            gy9Var2.g = j3 - j4;
            if (!gy9Var2.e(hl7Var2, j4, (ee6) gy9Var2.n)) {
                ox3 ox3Var = (ox3) ((ee6) gy9Var2.n).b;
                gy9Var2.f = ox3Var.z;
                if (!gy9Var2.f2897i) {
                    ((dha) gy9Var2.k).b(ox3Var);
                    gy9Var2.f2897i = true;
                }
                tp3 tp3Var = (tp3) ((ee6) gy9Var2.n).c;
                if (tp3Var == null) {
                    long j5 = ((z72) ei3Var).c;
                    if (j5 == -1) {
                        gy9Var2.m = new q57(16);
                    } else {
                        cd7 cd7Var = (cd7) bd7Var.e;
                        gy9Var2.m = new aa2(gy9Var2, gy9Var2.c, j5, cd7Var.d + cd7Var.e, cd7Var.b, (cd7Var.a & 4) != 0, (byte) 0);
                    }
                    gy9Var2.e = 2;
                    bArr = hl7Var2.a;
                    if (bArr.length == 65025) {
                        return 0;
                    }
                    hl7Var2.y(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, hl7Var2.c)), hl7Var2.c);
                    return 0;
                }
                gy9Var2.m = tp3Var;
                gy9Var2.e = 2;
                bArr = hl7Var2.a;
                if (bArr.length == 65025) {
                    return 0;
                }
                hl7Var2.y(Arrays.copyOf(bArr, Math.max(OggPageHeader.MAX_PAGE_PAYLOAD, hl7Var2.c)), hl7Var2.c);
                return 0;
            }
            gy9Var2.c = ((z72) ei3Var).d;
        }
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.a = gi3Var;
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        try {
            return a(ei3Var);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // defpackage.ci3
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
            ((hl7) bd7Var.f).x(0);
            bd7Var.b = -1;
            bd7Var.d = false;
            if (j == 0) {
                gy9Var.f(!gy9Var.f2896h);
                return;
            }
            if (gy9Var.e != 0) {
                long j3 = (((long) gy9Var.f) * j2) / 1000000;
                gy9Var.b = j3;
                ed7 ed7Var = (ed7) gy9Var.m;
                int i2 = iya.a;
                ed7Var.startSeek(j3);
                gy9Var.e = 2;
            }
        }
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
