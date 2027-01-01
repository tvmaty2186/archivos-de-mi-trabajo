package defpackage;

import com.cms.ad.sdk.api.Const;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rj implements ci3 {
    public static final int[] n = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] o;
    public static final byte[] p;
    public static final byte[] q;
    public static final int r;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public boolean f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4056h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f4057i;
    public gi3 j;
    public dha k;
    public n99 l;
    public boolean m;
    public final byte[] a = new byte[1];
    public int g = -1;

    static {
        int[] iArr = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
        o = iArr;
        int i2 = iya.a;
        Charset charset = w51.c;
        p = "#!AMR\n".getBytes(charset);
        q = "#!AMR-WB\n".getBytes(charset);
        r = iArr[8];
    }

    public final int a(ei3 ei3Var) throws ParserException {
        boolean z;
        ei3Var.resetPeekPosition();
        byte[] bArr = this.a;
        ei3Var.peekFully(bArr, 0, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw ParserException.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i2 = (b >> 3) & 15;
        if (i2 >= 0 && i2 <= 15 && (((z = this.b) && (i2 < 10 || i2 > 13)) || (!z && (i2 < 12 || i2 > 14)))) {
            return z ? o[i2] : n[i2];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.b ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i2);
        throw ParserException.createForMalformedContainer(sb.toString(), null);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0078  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081  */
    @Override // defpackage.ci3
    public final int b(ei3 ei3Var, sp3 sp3Var) throws ParserException {
        int iA;
        int i2;
        jna.i(this.k);
        int i3 = iya.a;
        if (((z72) ei3Var).d == 0 && !e(ei3Var)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        if (!this.m) {
            this.m = true;
            boolean z = this.b;
            String str = z ? MimeTypes.AUDIO_AMR_WB : MimeTypes.AUDIO_AMR_NB;
            int i4 = z ? 16000 : 8000;
            dha dhaVar = this.k;
            nx3 nx3Var = new nx3();
            nx3Var.k = str;
            nx3Var.l = r;
            nx3Var.x = 1;
            nx3Var.y = i4;
            dhaVar.b(new ox3(nx3Var));
        }
        int i5 = -1;
        if (this.e == 0) {
            try {
                int iA2 = a(ei3Var);
                this.d = iA2;
                this.e = iA2;
                if (this.g == -1) {
                    this.g = iA2;
                }
                if (this.g == iA2) {
                    this.f4056h++;
                }
                iA = this.k.a(ei3Var, this.e, true);
                if (iA != -1) {
                    i2 = this.e - iA;
                    this.e = i2;
                    i5 = 0;
                    if (i2 <= 0) {
                        this.k.c(this.c + this.f4057i, 1, this.d, 0, null);
                        this.c += Const.REPORT_TIME_INTERVAL;
                    }
                }
            } catch (EOFException unused) {
            }
        } else {
            iA = this.k.a(ei3Var, this.e, true);
            if (iA != -1) {
                i2 = this.e - iA;
                this.e = i2;
                i5 = 0;
                if (i2 <= 0) {
                    this.k.c(this.c + this.f4057i, 1, this.d, 0, null);
                    this.c += Const.REPORT_TIME_INTERVAL;
                }
            }
        }
        if (!this.f) {
            oa0 oa0Var = new oa0(C.TIME_UNSET);
            this.l = oa0Var;
            this.j.h(oa0Var);
            this.f = true;
        }
        return i5;
    }

    @Override // defpackage.ci3
    public final void c(gi3 gi3Var) {
        this.j = gi3Var;
        this.k = gi3Var.mo564track(0, 1);
        gi3Var.endTracks();
    }

    @Override // defpackage.ci3
    public final boolean d(ei3 ei3Var) {
        return e(ei3Var);
    }

    public final boolean e(ei3 ei3Var) {
        ei3Var.resetPeekPosition();
        byte[] bArr = p;
        byte[] bArr2 = new byte[bArr.length];
        ei3Var.peekFully(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.b = false;
            ei3Var.skipFully(bArr.length);
            return true;
        }
        ei3Var.resetPeekPosition();
        byte[] bArr3 = q;
        byte[] bArr4 = new byte[bArr3.length];
        ei3Var.peekFully(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.b = true;
        ei3Var.skipFully(bArr3.length);
        return true;
    }

    @Override // defpackage.ci3
    public final void seek(long j, long j2) {
        this.c = 0L;
        this.d = 0;
        this.e = 0;
        if (j != 0) {
            n99 n99Var = this.l;
            if (n99Var instanceof qn1) {
                qn1 qn1Var = (qn1) n99Var;
                this.f4057i = (Math.max(0L, j - qn1Var.b) * 8000000) / ((long) qn1Var.e);
                return;
            }
        }
        this.f4057i = 0L;
    }

    @Override // defpackage.ci3
    public final void release() {
    }
}
