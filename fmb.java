package defpackage;

import android.util.Pair;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fmb implements bi3 {
    public fi3 a;
    public cha b;
    public cmb e;
    public int c = 0;
    public long d = -1;
    public int f = -1;
    public long g = -1;

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.a = fi3Var;
        this.b = fi3Var.track(0, 1);
        fi3Var.endTracks();
    }

    /* JADX WARN: Code duplicated, block: B:58:0x0184  */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        byte[] bArr;
        int i2;
        bxb.n(this.b);
        int i3 = jya.a;
        int i4 = this.c;
        int iA = 4;
        if (i4 == 0) {
            bxb.m(di3Var.getPosition() == 0);
            int i5 = this.f;
            if (i5 != -1) {
                di3Var.skipFully(i5);
                this.c = 4;
                return 0;
            }
            if (!mq5.l(di3Var)) {
                throw ParserException.createForMalformedContainer("Unsupported or unrecognized wav file type.", null);
            }
            di3Var.skipFully((int) (di3Var.getPeekPosition() - di3Var.getPosition()));
            this.c = 1;
            return 0;
        }
        long j = -1;
        if (i4 == 1) {
            gl7 gl7Var = new gl7(8);
            dw5 dw5VarB = dw5.b(di3Var, gl7Var);
            if (dw5VarB.a != 1685272116) {
                di3Var.resetPeekPosition();
            } else {
                di3Var.advancePeekPosition(8);
                gl7Var.F(0);
                di3Var.peekFully(gl7Var.a, 0, 8);
                j = gl7Var.j();
                di3Var.skipFully(((int) dw5VarB.b) + 8);
            }
            this.d = j;
            this.c = 2;
            return 0;
        }
        if (i4 != 2) {
            if (i4 != 3) {
                if (i4 != 4) {
                    g0.e();
                    return 0;
                }
                bxb.m(this.g != -1);
                long position = this.g - di3Var.getPosition();
                cmb cmbVar = this.e;
                cmbVar.getClass();
                return cmbVar.c(di3Var, position) ? -1 : 0;
            }
            di3Var.resetPeekPosition();
            dw5 dw5VarY = mq5.Y(1684108385, di3Var, new gl7(8));
            di3Var.skipFully(8);
            Pair pairCreate = Pair.create(Long.valueOf(di3Var.getPosition()), Long.valueOf(dw5VarY.b));
            this.f = ((Long) pairCreate.first).intValue();
            long jLongValue = ((Long) pairCreate.second).longValue();
            long j2 = this.d;
            if (j2 != -1 && jLongValue == 4294967295L) {
                jLongValue = j2;
            }
            this.g = ((long) this.f) + jLongValue;
            long length = di3Var.getLength();
            if (length != -1 && this.g > length) {
                te6.J0("Data exceeds input length: " + this.g + ", " + length);
                this.g = length;
            }
            cmb cmbVar2 = this.e;
            cmbVar2.getClass();
            cmbVar2.a(this.f, this.g);
            this.c = 4;
            return 0;
        }
        gl7 gl7Var2 = new gl7(16);
        long j3 = mq5.Y(1718449184, di3Var, gl7Var2).b;
        bxb.m(j3 >= 16);
        di3Var.peekFully(gl7Var2.a, 0, 16);
        gl7Var2.F(0);
        int iM = gl7Var2.m();
        int iM2 = gl7Var2.m();
        int iL = gl7Var2.l();
        gl7Var2.l();
        int iM3 = gl7Var2.m();
        int iM4 = gl7Var2.m();
        int i6 = ((int) j3) - 16;
        if (i6 > 0) {
            bArr = new byte[i6];
            di3Var.peekFully(bArr, 0, i6);
        } else {
            bArr = jya.c;
        }
        byte[] bArr2 = bArr;
        di3Var.skipFully((int) (di3Var.getPeekPosition() - di3Var.getPosition()));
        hmb hmbVar = new hmb(iM, iM2, iL, iM3, iM4, bArr2);
        if (iM == 17) {
            this.e = new bmb(this.a, this.b, hmbVar);
        } else if (iM == 6) {
            this.e = new emb(this.a, this.b, hmbVar, MimeTypes.AUDIO_ALAW, -1);
        } else if (iM == 7) {
            this.e = new emb(this.a, this.b, hmbVar, MimeTypes.AUDIO_MLAW, -1);
        } else {
            if (iM == 1) {
                iA = jya.A(iM4);
                i2 = iA;
            } else {
                if (iM != 3) {
                    if (iM == 65534) {
                        iA = jya.A(iM4);
                        i2 = iA;
                    }
                } else if (iM4 == 32) {
                    i2 = iA;
                }
                i2 = 0;
            }
            if (i2 == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Unsupported WAV format type: " + iM);
            }
            this.e = new emb(this.a, this.b, hmbVar, MimeTypes.AUDIO_RAW, i2);
        }
        this.c = 3;
        return 0;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        return mq5.l(di3Var);
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.c = j == 0 ? 0 : 4;
        cmb cmbVar = this.e;
        if (cmbVar != null) {
            cmbVar.b(j2);
        }
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
