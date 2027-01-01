package defpackage;

import android.util.Pair;
import com.facebook.g0;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gmb implements ci3 {
    public gi3 a;
    public dha b;
    public int c;
    public long d;
    public dmb e;
    public int f;
    public long g;

    /* JADX WARN: Code duplicated, block: B:58:0x016b  */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException {
        byte[] bArr;
        int i2;
        jna.i(this.b);
        int i3 = iya.a;
        int i4 = this.c;
        int iO = 4;
        if (i4 == 0) {
            jna.h(((z72) ei3Var).d == 0);
            int i5 = this.f;
            if (i5 != -1) {
                ((z72) ei3Var).skipFully(i5);
                this.c = 4;
                return 0;
            }
            if (!n39.d(ei3Var)) {
                throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            z72 z72Var = (z72) ei3Var;
            z72Var.skipFully((int) (z72Var.getPeekPosition() - z72Var.d));
            this.c = 1;
            return 0;
        }
        long jG = -1;
        if (i4 == 1) {
            hl7 hl7Var = new hl7(8);
            dw5 dw5VarC = dw5.c(ei3Var, hl7Var);
            if (dw5VarC.a != 1685272116) {
                ((z72) ei3Var).f = 0;
            } else {
                z72 z72Var2 = (z72) ei3Var;
                z72Var2.c(8, false);
                hl7Var.A(0);
                z72Var2.peekFully(hl7Var.a, 0, 8, false);
                jG = hl7Var.g();
                z72Var2.skipFully(((int) dw5VarC.b) + 8);
            }
            this.d = jG;
            this.c = 2;
            return 0;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    g0.e();
                    return 0;
                }
                jna.h(this.g != -1);
                long j = this.g - ((z72) ei3Var).d;
                dmb dmbVar = this.e;
                dmbVar.getClass();
                return dmbVar.d(ei3Var, j) ? -1 : 0;
            }
            ((z72) ei3Var).f = 0;
            dw5 dw5VarI = n39.I(1684108385, ei3Var, new hl7(8));
            z72 z72Var3 = (z72) ei3Var;
            z72Var3.skipFully(8);
            Pair pairCreate = Pair.create(Long.valueOf(z72Var3.d), Long.valueOf(dw5VarI.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j2 = this.d;
            if (j2 != -1 && jLongValue == 4294967295L) {
                jLongValue = j2;
            }
            long j3 = ((long) this.f) + jLongValue;
            this.g = j3;
            long j4 = z72Var3.c;
            if (j4 != -1 && j3 > j4) {
                hw6.u0();
                this.g = j4;
            }
            dmb dmbVar2 = this.e;
            dmbVar2.getClass();
            dmbVar2.a(this.f, this.g);
            this.c = 4;
            return 0;
        }
        hl7 hl7Var2 = new hl7(16);
        long j5 = n39.I(1718449184, ei3Var, hl7Var2).b;
        jna.h(j5 >= 16);
        z72 z72Var4 = (z72) ei3Var;
        z72Var4.peekFully(hl7Var2.a, 0, 16, false);
        hl7Var2.A(0);
        int iJ = hl7Var2.j();
        int iJ2 = hl7Var2.j();
        int i6 = hl7Var2.i();
        hl7Var2.i();
        int iJ3 = hl7Var2.j();
        int iJ4 = hl7Var2.j();
        int i7 = ((int) j5) - 16;
        if (i7 > 0) {
            bArr = new byte[i7];
            z72Var4.peekFully(bArr, 0, i7, false);
        } else {
            bArr = iya.f;
        }
        byte[] bArr2 = bArr;
        z72Var4.skipFully((int) (z72Var4.getPeekPosition() - z72Var4.d));
        hmb hmbVar = new hmb(iJ, iJ2, i6, iJ3, iJ4, bArr2);
        if (iJ == 17) {
            this.e = new bmb(this.a, this.b, hmbVar);
        } else if (iJ == 6) {
            this.e = new emb(this.a, this.b, hmbVar, MimeTypes.AUDIO_ALAW, -1);
        } else if (iJ == 7) {
            this.e = new emb(this.a, this.b, hmbVar, MimeTypes.AUDIO_MLAW, -1);
        } else {
            if (iJ == 1) {
                iO = iya.o(iJ4);
                i2 = iO;
            } else {
                if (iJ != 3) {
                    if (iJ == 65534) {
                        iO = iya.o(iJ4);
                        i2 = iO;
                    }
                } else if (iJ4 == 32) {
                    i2 = iO;
                }
                i2 = 0;
            }
            if (i2 == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Unsupported WAV format type: " + iJ);
            }
            this.e = new emb(this.a, this.b, hmbVar, MimeTypes.AUDIO_RAW, i2);
        }
        this.c = 3;
        return 0;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.a = gi3Var;
        this.b = gi3Var.mo564track(0, 1);
        gi3Var.endTracks();
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        return n39.d(ei3Var);
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        dmb dmbVar = this.e;
        if (dmbVar != null) {
            dmbVar.b(j2);
        }
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
