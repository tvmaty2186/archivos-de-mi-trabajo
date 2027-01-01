package defpackage;

import com.cms.ad.sdk.api.Const;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.ParserException;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qj implements bi3 {
    public static final int[] q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] s;
    public static final byte[] t;
    public final yn2 b;
    public boolean c;
    public long d;
    public int e;
    public int f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f3971i;
    public fi3 j;
    public cha k;
    public cha l;
    public m99 m;
    public boolean n;
    public long o;
    public boolean p;
    public final byte[] a = new byte[1];
    public int g = -1;

    static {
        int i2 = jya.a;
        Charset charset = StandardCharsets.UTF_8;
        s = "#!AMR\n".getBytes(charset);
        t = "#!AMR-WB\n".getBytes(charset);
    }

    public qj() {
        yn2 yn2Var = new yn2();
        this.b = yn2Var;
        this.l = yn2Var;
    }

    public final int a(di3 di3Var) throws ParserException {
        boolean z;
        di3Var.resetPeekPosition();
        byte[] bArr = this.a;
        di3Var.peekFully(bArr, 0, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw ParserException.createForMalformedContainer("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i2 = (b >> 3) & 15;
        if (i2 >= 0 && i2 <= 15 && (((z = this.c) && (i2 < 10 || i2 > 13)) || (!z && (i2 < 12 || i2 > 14)))) {
            return z ? r[i2] : q[i2];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i2);
        throw ParserException.createForMalformedContainer(sb.toString(), null);
    }

    @Override // defpackage.bi3
    public final void b(fi3 fi3Var) {
        this.j = fi3Var;
        cha chaVarTrack = fi3Var.track(0, 1);
        this.k = chaVarTrack;
        this.l = chaVarTrack;
        fi3Var.endTracks();
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00eb A[PHI: r4
      0x00eb: PHI (r4v1 di3) = (r4v0 di3), (r4v5 di3) binds: [B:53:0x00e9, B:56:0x00f7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:58:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:61:0x0102  */
    @Override // defpackage.bi3
    public final int d(di3 di3Var, sp3 sp3Var) throws ParserException {
        di3 di3Var2;
        int iB;
        int i2;
        bxb.n(this.k);
        int i3 = jya.a;
        if (di3Var.getPosition() == 0 && !f(di3Var)) {
            throw ParserException.createForMalformedContainer("Could not find AMR header.", null);
        }
        if (!this.p) {
            this.p = true;
            boolean z = this.c;
            String str = MimeTypes.AUDIO_AMR_WB;
            String str2 = z ? MimeTypes.AUDIO_AMR_WB : "audio/amr";
            if (!z) {
                str = MimeTypes.AUDIO_AMR_NB;
            }
            int i4 = z ? 16000 : 8000;
            int i5 = z ? r[8] : q[7];
            cha chaVar = this.k;
            mx3 mx3Var = new mx3();
            mx3Var.l = rk6.p(str2);
            mx3Var.m = rk6.p(str);
            mx3Var.n = i5;
            mx3Var.C = 1;
            mx3Var.D = i4;
            dv9.t(mx3Var, chaVar);
        }
        int i6 = 0;
        if (this.f == 0) {
            try {
                int iA = a(di3Var);
                this.e = iA;
                this.f = iA;
                if (this.g == -1) {
                    di3Var.getPosition();
                    this.g = this.e;
                }
                if (this.g == this.e) {
                    this.f3970h++;
                }
                m99 m99Var = this.m;
                if (m99Var instanceof cx4) {
                    cx4 cx4Var = (cx4) m99Var;
                    long j = this.f3971i + this.d + Const.REPORT_TIME_INTERVAL;
                    long position = di3Var.getPosition() + ((long) this.e);
                    g06 g06Var = cx4Var.b;
                    int i7 = g06Var.b;
                    if (i7 == 0 || j - g06Var.c(i7 - 1) >= 100000) {
                        g06 g06Var2 = cx4Var.a;
                        g06 g06Var3 = cx4Var.b;
                        if (g06Var3.b == 0 && j > 0) {
                            g06Var2.a(0L);
                            g06Var3.a(0L);
                        }
                        g06Var2.a(position);
                        g06Var3.a(j);
                    }
                    if (this.n && Math.abs(this.o - j) < Const.REPORT_TIME_INTERVAL) {
                        this.n = false;
                        this.l = this.k;
                    }
                }
                di3Var2 = di3Var;
                iB = this.l.b(di3Var2, this.f, true);
                if (iB == -1) {
                    i6 = -1;
                } else {
                    i2 = this.f - iB;
                    this.f = i2;
                    if (i2 <= 0) {
                        this.l.c(this.d + this.f3971i, 1, this.e, 0, null);
                        this.d += Const.REPORT_TIME_INTERVAL;
                    }
                }
            } catch (EOFException unused) {
                di3Var2 = di3Var;
            }
        } else {
            di3Var2 = di3Var;
            iB = this.l.b(di3Var2, this.f, true);
            if (iB == -1) {
                i6 = -1;
            } else {
                i2 = this.f - iB;
                this.f = i2;
                if (i2 <= 0) {
                    this.l.c(this.d + this.f3971i, 1, this.e, 0, null);
                    this.d += Const.REPORT_TIME_INTERVAL;
                }
            }
        }
        di3Var2.getLength();
        if (this.m == null) {
            na0 na0Var = new na0(C.TIME_UNSET);
            this.m = na0Var;
            this.j.f(na0Var);
        }
        if (i6 == -1) {
            m99 m99Var2 = this.m;
            if (m99Var2 instanceof cx4) {
                ((cx4) m99Var2).c = this.f3971i + this.d;
                this.j.f(m99Var2);
                this.k.getClass();
            }
        }
        return i6;
    }

    @Override // defpackage.bi3
    public final boolean e(di3 di3Var) {
        return f(di3Var);
    }

    public final boolean f(di3 di3Var) {
        di3Var.resetPeekPosition();
        byte[] bArr = s;
        byte[] bArr2 = new byte[bArr.length];
        di3Var.peekFully(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.c = false;
            di3Var.skipFully(bArr.length);
            return true;
        }
        di3Var.resetPeekPosition();
        byte[] bArr3 = t;
        byte[] bArr4 = new byte[bArr3.length];
        di3Var.peekFully(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.c = true;
        di3Var.skipFully(bArr3.length);
        return true;
    }

    @Override // defpackage.bi3
    public final void seek(long j, long j2) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        this.o = j2;
        m99 m99Var = this.m;
        if (!(m99Var instanceof cx4)) {
            if (j == 0 || !(m99Var instanceof pn1)) {
                this.f3971i = 0L;
                return;
            } else {
                pn1 pn1Var = (pn1) m99Var;
                this.f3971i = (Math.max(0L, j - pn1Var.b) * 8000000) / ((long) pn1Var.e);
                return;
            }
        }
        cx4 cx4Var = (cx4) m99Var;
        g06 g06Var = cx4Var.b;
        long jC = g06Var.b == 0 ? C.TIME_UNSET : g06Var.c(jya.b(cx4Var.a, j));
        this.f3971i = jC;
        if (Math.abs(this.o - jC) < Const.REPORT_TIME_INTERVAL) {
            return;
        }
        this.n = true;
        this.l = this.b;
    }

    @Override // defpackage.bi3
    public final void release() {
    }
}
