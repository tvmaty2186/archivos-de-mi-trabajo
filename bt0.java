package defpackage;

import android.support.v4.media.session.PlaybackStateCompat;
import com.applovin.shadow.okio.internal.Buffer;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.io.EOFException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.text.Charsets;
import kotlin.text.d;
import okio.ByteString;
import okio.SegmentedByteString;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class bt0 implements lt0, kt0, Cloneable, ByteChannel {
    public ba9 a;
    public long b;

    public final void A0(int i2) {
        ba9 ba9VarG0 = g0(2);
        byte[] bArr = ba9VarG0.a;
        int i3 = ba9VarG0.c;
        bArr[i3] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 1] = (byte) (i2 & 255);
        ba9VarG0.c = i3 + 2;
        this.b += 2;
    }

    public final void B0(int i2, int i3, String str) {
        char cCharAt;
        str.getClass();
        if (i2 < 0) {
            gha.i(dv9.h("beginIndex < 0: ", i2));
            return;
        }
        if (i3 < i2) {
            gha.i(jl5.e(i3, i2, "endIndex < beginIndex: ", " < "));
            return;
        }
        if (i3 > str.length()) {
            gha.g(str.length(), js1.m(i3, "endIndex > string.length: ", " > "));
            return;
        }
        while (i2 < i3) {
            char cCharAt2 = str.charAt(i2);
            if (cCharAt2 < 128) {
                ba9 ba9VarG0 = g0(1);
                byte[] bArr = ba9VarG0.a;
                int i4 = ba9VarG0.c - i2;
                int iMin = Math.min(i3, 8192 - i4);
                int i5 = i2 + 1;
                bArr[i2 + i4] = (byte) cCharAt2;
                while (true) {
                    i2 = i5;
                    if (i2 >= iMin || (cCharAt = str.charAt(i2)) >= 128) {
                        break;
                    }
                    i5 = i2 + 1;
                    bArr[i2 + i4] = (byte) cCharAt;
                }
                int i6 = ba9VarG0.c;
                int i7 = (i4 + i2) - i6;
                ba9VarG0.c = i6 + i7;
                this.b += (long) i7;
            } else {
                if (cCharAt2 < 2048) {
                    ba9 ba9VarG1 = g0(2);
                    byte[] bArr2 = ba9VarG1.a;
                    int i8 = ba9VarG1.c;
                    bArr2[i8] = (byte) ((cCharAt2 >> 6) | 192);
                    bArr2[i8 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    ba9VarG1.c = i8 + 2;
                    this.b += 2;
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    ba9 ba9VarG2 = g0(3);
                    byte[] bArr3 = ba9VarG2.a;
                    int i9 = ba9VarG2.c;
                    bArr3[i9] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i9 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i9 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    ba9VarG2.c = i9 + 3;
                    this.b += 3;
                } else {
                    int i10 = i2 + 1;
                    char cCharAt3 = i10 < i3 ? str.charAt(i10) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        m0(63);
                        i2 = i10;
                    } else {
                        int i11 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        ba9 ba9VarG3 = g0(4);
                        byte[] bArr4 = ba9VarG3.a;
                        int i12 = ba9VarG3.c;
                        bArr4[i12] = (byte) ((i11 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                        bArr4[i12 + 1] = (byte) (((i11 >> 12) & 63) | 128);
                        bArr4[i12 + 2] = (byte) (((i11 >> 6) & 63) | 128);
                        bArr4[i12 + 3] = (byte) ((i11 & 63) | 128);
                        ba9VarG3.c = i12 + 4;
                        this.b += 4;
                        i2 += 2;
                    }
                }
                i2++;
            }
        }
    }

    public final void C0(String str) {
        str.getClass();
        B0(0, str.length(), str);
    }

    public final void D0(int i2) {
        String strK;
        if (i2 < 128) {
            m0(i2);
            return;
        }
        if (i2 < 2048) {
            ba9 ba9VarG0 = g0(2);
            byte[] bArr = ba9VarG0.a;
            int i3 = ba9VarG0.c;
            bArr[i3] = (byte) ((i2 >> 6) | 192);
            bArr[i3 + 1] = (byte) ((i2 & 63) | 128);
            ba9VarG0.c = i3 + 2;
            this.b += 2;
            return;
        }
        if (55296 <= i2 && i2 < 57344) {
            m0(63);
            return;
        }
        if (i2 < 65536) {
            ba9 ba9VarG1 = g0(3);
            byte[] bArr2 = ba9VarG1.a;
            int i4 = ba9VarG1.c;
            bArr2[i4] = (byte) ((i2 >> 12) | 224);
            bArr2[i4 + 1] = (byte) (((i2 >> 6) & 63) | 128);
            bArr2[i4 + 2] = (byte) ((i2 & 63) | 128);
            ba9VarG1.c = i4 + 3;
            this.b += 3;
            return;
        }
        if (i2 <= 1114111) {
            ba9 ba9VarG2 = g0(4);
            byte[] bArr3 = ba9VarG2.a;
            int i5 = ba9VarG2.c;
            bArr3[i5] = (byte) ((i2 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
            bArr3[i5 + 1] = (byte) (((i2 >> 12) & 63) | 128);
            bArr3[i5 + 2] = (byte) (((i2 >> 6) & 63) | 128);
            bArr3[i5 + 3] = (byte) ((i2 & 63) | 128);
            ba9VarG2.c = i5 + 4;
            this.b += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i2 != 0) {
            char[] cArr = ki1.b;
            int i6 = 0;
            char[] cArr2 = {cArr[(i2 >> 28) & 15], cArr[(i2 >> 24) & 15], cArr[(i2 >> 20) & 15], cArr[(i2 >> 16) & 15], cArr[(i2 >> 12) & 15], cArr[(i2 >> 8) & 15], cArr[(i2 >> 4) & 15], cArr[i2 & 15]};
            while (i6 < 8 && cArr2[i6] == '0') {
                i6++;
            }
            strK = d.k(cArr2, i6, 8);
        } else {
            strK = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        sb.append(strK);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 J(ByteString byteString) {
        h0(byteString);
        return this;
    }

    public final long U(ByteString byteString) {
        byteString.getClass();
        return s(0L, byteString);
    }

    @Override // defpackage.lt0
    public final void W(bt0 bt0Var, long j) throws EOFException {
        bt0Var.getClass();
        long j2 = this.b;
        if (j2 >= j) {
            bt0Var.write(this, j);
        } else {
            bt0Var.write(this, j2);
            zg0.g();
        }
    }

    public final boolean Y(long j, ByteString byteString) {
        byteString.getClass();
        int size = byteString.size();
        if (j >= 0 && size >= 0 && this.b - j >= size && byteString.size() >= size) {
            for (int i2 = 0; i2 < size; i2++) {
                if (r(((long) i2) + j) == byteString.getByte(i2)) {
                }
            }
            return true;
        }
        return false;
    }

    public final ByteString Z() {
        long j = this.b;
        if (j <= 2147483647L) {
            return d0((int) j);
        }
        zg0.n(this.b, "size > Int.MAX_VALUE: ");
        return null;
    }

    public final ByteString d0(int i2) {
        if (i2 == 0) {
            return ByteString.EMPTY;
        }
        rv.m(this.b, 0L, i2);
        ba9 ba9Var = this.a;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i4 < i2) {
            ba9Var.getClass();
            int i6 = ba9Var.c;
            int i7 = ba9Var.b;
            if (i6 == i7) {
                zg0.o("s.limit == s.pos");
                return null;
            }
            i4 += i6 - i7;
            i5++;
            ba9Var = ba9Var.f;
        }
        byte[][] bArr = new byte[i5][];
        int[] iArr = new int[i5 * 2];
        ba9 ba9Var2 = this.a;
        int i8 = 0;
        while (i3 < i2) {
            ba9Var2.getClass();
            bArr[i8] = ba9Var2.a;
            i3 += ba9Var2.c - ba9Var2.b;
            iArr[i8] = Math.min(i3, i2);
            iArr[i8 + i5] = ba9Var2.b;
            ba9Var2.d = true;
            i8++;
            ba9Var2 = ba9Var2.f;
        }
        return new SegmentedByteString(bArr, iArr);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bt0)) {
            return false;
        }
        long j = this.b;
        bt0 bt0Var = (bt0) obj;
        if (j != bt0Var.b) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        ba9 ba9Var2 = bt0Var.a;
        ba9Var2.getClass();
        int i2 = ba9Var.b;
        int i3 = ba9Var2.b;
        long j2 = 0;
        while (j2 < this.b) {
            long jMin = Math.min(ba9Var.c - i2, ba9Var2.c - i3);
            long j3 = 0;
            while (j3 < jMin) {
                int i4 = i2 + 1;
                int i5 = i3 + 1;
                if (ba9Var.a[i2] != ba9Var2.a[i3]) {
                    return false;
                }
                j3++;
                i2 = i4;
                i3 = i5;
            }
            if (i2 == ba9Var.c) {
                ba9Var = ba9Var.f;
                ba9Var.getClass();
                i2 = ba9Var.b;
            }
            if (i3 == ba9Var2.c) {
                ba9Var2 = ba9Var2.f;
                ba9Var2.getClass();
                i3 = ba9Var2.b;
            }
            j2 += jMin;
        }
        return true;
    }

    @Override // defpackage.lt0
    public final boolean exhausted() {
        return this.b == 0;
    }

    public final ba9 g0(int i2) {
        if (i2 < 1 || i2 > 8192) {
            zg0.p("unexpected capacity");
            return null;
        }
        ba9 ba9Var = this.a;
        if (ba9Var == null) {
            ba9 ba9VarB = ja9.b();
            this.a = ba9VarB;
            ba9VarB.g = ba9VarB;
            ba9VarB.f = ba9VarB;
            return ba9VarB;
        }
        ba9 ba9Var2 = ba9Var.g;
        ba9Var2.getClass();
        if (ba9Var2.c + i2 <= 8192 && ba9Var2.e) {
            return ba9Var2;
        }
        ba9 ba9VarB2 = ja9.b();
        ba9Var2.b(ba9VarB2);
        return ba9VarB2;
    }

    public final void h0(ByteString byteString) {
        byteString.getClass();
        byteString.write$okio(this, 0, byteString.size());
    }

    public final int hashCode() {
        ba9 ba9Var = this.a;
        if (ba9Var == null) {
            return 0;
        }
        int i2 = 1;
        do {
            int i3 = ba9Var.c;
            for (int i4 = ba9Var.b; i4 < i3; i4++) {
                i2 = (i2 * 31) + ba9Var.a[i4];
            }
            ba9Var = ba9Var.f;
            ba9Var.getClass();
        } while (ba9Var != this.a);
        return i2;
    }

    public final long indexOf(byte b, long j, long j2) {
        ba9 ba9Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.b);
            ij6.y(sb, j, " fromIndex=", " toIndex=");
            zg0.r(sb, j2);
            return 0L;
        }
        long j4 = this.b;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (ba9Var = this.a) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                ba9Var = ba9Var.g;
                ba9Var.getClass();
                j4 -= (long) (ba9Var.c - ba9Var.b);
            }
            while (j4 < j2) {
                byte[] bArr = ba9Var.a;
                int iMin = (int) Math.min(ba9Var.c, (((long) ba9Var.b) + j2) - j4);
                for (int i2 = (int) ((((long) ba9Var.b) + j) - j4); i2 < iMin; i2++) {
                    if (bArr[i2] == b) {
                        return ((long) (i2 - ba9Var.b)) + j4;
                    }
                }
                j4 += (long) (ba9Var.c - ba9Var.b);
                ba9Var = ba9Var.f;
                ba9Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = ((long) (ba9Var.c - ba9Var.b)) + j3;
            if (j5 > j) {
                break;
            }
            ba9Var = ba9Var.f;
            ba9Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = ba9Var.a;
            int iMin2 = (int) Math.min(ba9Var.c, (((long) ba9Var.b) + j2) - j3);
            for (int i3 = (int) ((((long) ba9Var.b) + j) - j3); i3 < iMin2; i3++) {
                if (bArr2[i3] == b) {
                    return ((long) (i3 - ba9Var.b)) + j3;
                }
            }
            j3 += (long) (ba9Var.c - ba9Var.b);
            ba9Var = ba9Var.f;
            ba9Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.lt0
    public final InputStream inputStream() {
        return new ys0(this, 0);
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    @Override // defpackage.kt0
    public final long j(fq9 fq9Var) {
        fq9Var.getClass();
        long j = 0;
        while (true) {
            long j2 = fq9Var.read(this, PlaybackStateCompat.ACTION_PLAY_FROM_URI);
            if (j2 == -1) {
                return j;
            }
            j += j2;
        }
    }

    @Override // defpackage.lt0
    public final int j0(jh7 jh7Var) throws EOFException {
        jh7Var.getClass();
        int iD = b.d(this, jh7Var, false);
        if (iD == -1) {
            return -1;
        }
        skip(jh7Var.a[iD].size());
        return iD;
    }

    public final void k() throws EOFException {
        skip(this.b);
    }

    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public final bt0 clone() {
        bt0 bt0Var = new bt0();
        if (this.b == 0) {
            return bt0Var;
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        ba9 ba9VarC = ba9Var.c();
        bt0Var.a = ba9VarC;
        ba9VarC.g = ba9VarC;
        ba9VarC.f = ba9VarC;
        for (ba9 ba9Var2 = ba9Var.f; ba9Var2 != ba9Var; ba9Var2 = ba9Var2.f) {
            ba9 ba9Var3 = ba9VarC.g;
            ba9Var3.getClass();
            ba9Var2.getClass();
            ba9Var3.b(ba9Var2.c());
        }
        bt0Var.b = this.b;
        return bt0Var;
    }

    public final void m0(int i2) {
        ba9 ba9VarG0 = g0(1);
        byte[] bArr = ba9VarG0.a;
        int i3 = ba9VarG0.c;
        ba9VarG0.c = i3 + 1;
        bArr[i3] = (byte) i2;
        this.b++;
    }

    public final long n() {
        long j = this.b;
        if (j == 0) {
            return 0L;
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        ba9 ba9Var2 = ba9Var.g;
        ba9Var2.getClass();
        int i2 = ba9Var2.c;
        return (i2 >= 8192 || !ba9Var2.e) ? j : j - ((long) (i2 - ba9Var2.b));
    }

    public final void n0(long j) {
        boolean z;
        if (j == 0) {
            m0(48);
            return;
        }
        int i2 = 1;
        if (j < 0) {
            j = -j;
            if (j < 0) {
                C0("-9223372036854775808");
                return;
            }
            z = true;
        } else {
            z = false;
        }
        if (j < 100000000) {
            if (j < 10000) {
                if (j >= 100) {
                    i2 = j < 1000 ? 3 : 4;
                } else if (j >= 10) {
                    i2 = 2;
                }
            } else if (j < 1000000) {
                i2 = j < 100000 ? 5 : 6;
            } else {
                i2 = j < 10000000 ? 7 : 8;
            }
        } else if (j < 1000000000000L) {
            if (j < 10000000000L) {
                i2 = j < C.NANOS_PER_SECOND ? 9 : 10;
            } else {
                i2 = j < 100000000000L ? 11 : 12;
            }
        } else if (j < 1000000000000000L) {
            if (j < 10000000000000L) {
                i2 = 13;
            } else {
                i2 = j < 100000000000000L ? 14 : 15;
            }
        } else if (j < 100000000000000000L) {
            i2 = j < 10000000000000000L ? 16 : 17;
        } else {
            i2 = j < 1000000000000000000L ? 18 : 19;
        }
        if (z) {
            i2++;
        }
        ba9 ba9VarG0 = g0(i2);
        byte[] bArr = ba9VarG0.a;
        int i3 = ba9VarG0.c + i2;
        while (j != 0) {
            i3--;
            bArr[i3] = b.b()[(int) (j % 10)];
            j /= 10;
        }
        if (z) {
            bArr[i3 - 1] = 45;
        }
        ba9VarG0.c += i2;
        this.b += (long) i2;
    }

    @Override // defpackage.kt0
    public final OutputStream outputStream() {
        return new zs0(this, 0);
    }

    public final void p(long j, bt0 bt0Var, long j2) {
        bt0Var.getClass();
        long j3 = j;
        rv.m(this.b, j3, j2);
        if (j2 == 0) {
            return;
        }
        bt0Var.b += j2;
        ba9 ba9Var = this.a;
        while (true) {
            ba9Var.getClass();
            long j4 = ba9Var.c - ba9Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            ba9Var = ba9Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            ba9Var.getClass();
            ba9 ba9VarC = ba9Var.c();
            int i2 = ba9VarC.b + ((int) j3);
            ba9VarC.b = i2;
            ba9VarC.c = Math.min(i2 + ((int) j5), ba9VarC.c);
            ba9 ba9Var2 = bt0Var.a;
            if (ba9Var2 == null) {
                ba9VarC.g = ba9VarC;
                ba9VarC.f = ba9VarC;
                bt0Var.a = ba9VarC;
            } else {
                ba9 ba9Var3 = ba9Var2.g;
                ba9Var3.getClass();
                ba9Var3.b(ba9VarC);
            }
            j5 -= (long) (ba9VarC.c - ba9VarC.b);
            ba9Var = ba9Var.f;
            j3 = 0;
        }
    }

    @Override // defpackage.lt0
    public final in8 peek() {
        return sa2.d(new sn7(this));
    }

    @Override // defpackage.lt0
    public final long q0(im9 im9Var) {
        long j = this.b;
        if (j > 0) {
            im9Var.write(this, j);
        }
        return j;
    }

    public final byte r(long j) {
        rv.m(this.b, j, 1L);
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        long j2 = this.b;
        if (j2 - j < j) {
            while (j2 > j) {
                ba9Var = ba9Var.g;
                ba9Var.getClass();
                j2 -= (long) (ba9Var.c - ba9Var.b);
            }
            return ba9Var.a[(int) ((((long) ba9Var.b) + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i2 = ba9Var.c;
            int i3 = ba9Var.b;
            long j4 = ((long) (i2 - i3)) + j3;
            if (j4 > j) {
                return ba9Var.a[(int) ((((long) i3) + j) - j3)];
            }
            ba9Var = ba9Var.f;
            ba9Var.getClass();
            j3 = j4;
        }
    }

    public final int read(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        rv.m(bArr.length, i2, i3);
        ba9 ba9Var = this.a;
        if (ba9Var == null) {
            return -1;
        }
        int iMin = Math.min(i3, ba9Var.c - ba9Var.b);
        byte[] bArr2 = ba9Var.a;
        int i4 = ba9Var.b;
        lz.e(i2, i4, i4 + iMin, bArr2, bArr);
        int i5 = ba9Var.b + iMin;
        ba9Var.b = i5;
        this.b -= (long) iMin;
        if (i5 == ba9Var.c) {
            this.a = ba9Var.a();
            ja9.a(ba9Var);
        }
        return iMin;
    }

    @Override // defpackage.lt0
    public final byte readByte() {
        if (this.b == 0) {
            zg0.g();
            return (byte) 0;
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        int i2 = ba9Var.b;
        int i3 = ba9Var.c;
        int i4 = i2 + 1;
        byte b = ba9Var.a[i2];
        this.b--;
        if (i4 != i3) {
            ba9Var.b = i4;
            return b;
        }
        this.a = ba9Var.a();
        ja9.a(ba9Var);
        return b;
    }

    public final byte[] readByteArray(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            gha.i(y02.i(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            zg0.g();
            return null;
        }
        byte[] bArr = new byte[(int) j];
        readFully(bArr);
        return bArr;
    }

    @Override // defpackage.lt0
    public final ByteString readByteString(long j) throws EOFException {
        if (j < 0 || j > 2147483647L) {
            gha.i(y02.i(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            zg0.g();
            return null;
        }
        if (j < PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            return new ByteString(readByteArray(j));
        }
        ByteString byteStringD0 = d0((int) j);
        skip(j);
        return byteStringD0;
    }

    public final long readDecimalLong() throws EOFException {
        long j;
        char c;
        int i2;
        byte b;
        long j2 = 0;
        if (this.b == 0) {
            zg0.g();
            return 0L;
        }
        long j3 = -7;
        long j4 = 0;
        int i3 = 0;
        boolean z = false;
        boolean z2 = false;
        loop0: while (true) {
            ba9 ba9Var = this.a;
            ba9Var.getClass();
            byte[] bArr = ba9Var.a;
            int i4 = ba9Var.b;
            int i5 = ba9Var.c;
            while (true) {
                if (i4 >= i5) {
                    j = j2;
                    c = 0;
                    i2 = 1;
                    break;
                }
                c = 0;
                b = bArr[i4];
                i2 = 1;
                if (b >= 48 && b <= 57) {
                    int i6 = 48 - b;
                    if (j4 < Buffer.OVERFLOW_ZONE) {
                        break loop0;
                    }
                    j = j2;
                    if (j4 == Buffer.OVERFLOW_ZONE && i6 < j3) {
                        break loop0;
                    }
                    j4 = (j4 * 10) + ((long) i6);
                } else {
                    j = j2;
                    if (b != 45 || i3 != 0) {
                        z2 = true;
                        break;
                    }
                    j3--;
                    z = true;
                }
                i4++;
                i3++;
                j2 = j;
            }
            if (i4 == i5) {
                this.a = ba9Var.a();
                ja9.a(ba9Var);
            } else {
                ba9Var.b = i4;
            }
            if (z2 || this.a == null) {
                long j5 = this.b - ((long) i3);
                this.b = j5;
                if (i3 >= (z ? 2 : i2)) {
                    return z ? j4 : -j4;
                }
                if (j5 == j) {
                    zg0.g();
                    return 0L;
                }
                StringBuilder sbS = ij6.s(z ? "Expected a digit" : "Expected a digit or '-'", " but was 0x");
                byte bR = r(j);
                char[] cArr = ki1.b;
                char c2 = cArr[(bR >> 4) & 15];
                char c3 = cArr[bR & 15];
                char[] cArr2 = new char[2];
                cArr2[c] = c2;
                cArr2[i2] = c3;
                sbS.append(new String(cArr2));
                throw new NumberFormatException(sbS.toString());
            }
            j2 = j;
        }
        bt0 bt0Var = new bt0();
        bt0Var.n0(j4);
        bt0Var.m0(b);
        if (!z) {
            bt0Var.readByte();
        }
        throw new NumberFormatException("Number too large: ".concat(bt0Var.readUtf8()));
    }

    @Override // defpackage.lt0
    public final void readFully(byte[] bArr) throws EOFException {
        bArr.getClass();
        int i2 = 0;
        while (i2 < bArr.length) {
            int i3 = read(bArr, i2, bArr.length - i2);
            if (i3 == -1) {
                zg0.g();
                return;
            }
            i2 += i3;
        }
    }

    @Override // defpackage.lt0
    public final long readHexadecimalUnsignedLong() throws EOFException {
        int i2;
        if (this.b == 0) {
            zg0.g();
            return 0L;
        }
        int i3 = 0;
        boolean z = false;
        long j = 0;
        do {
            ba9 ba9Var = this.a;
            ba9Var.getClass();
            byte[] bArr = ba9Var.a;
            int i4 = ba9Var.b;
            int i5 = ba9Var.c;
            while (i4 < i5) {
                byte b = bArr[i4];
                if (b >= 48 && b <= 57) {
                    i2 = b - 48;
                } else if (b >= 97 && b <= 102) {
                    i2 = b - 87;
                } else {
                    if (b < 65 || b > 70) {
                        z = true;
                        if (i3 != 0) {
                            break;
                        }
                        char[] cArr = ki1.b;
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]})));
                    }
                    i2 = b - 55;
                }
                if (((-1152921504606846976L) & j) != 0) {
                    bt0 bt0Var = new bt0();
                    bt0Var.u0(j);
                    bt0Var.m0(b);
                    throw new NumberFormatException("Number too large: ".concat(bt0Var.readUtf8()));
                }
                j = (j << 4) | ((long) i2);
                i4++;
                i3++;
            }
            if (i4 == i5) {
                this.a = ba9Var.a();
                ja9.a(ba9Var);
            } else {
                ba9Var.b = i4;
            }
            if (z) {
                break;
            }
        } while (this.a != null);
        this.b -= (long) i3;
        return j;
    }

    @Override // defpackage.lt0
    public final int readInt() throws EOFException {
        if (this.b < 4) {
            zg0.g();
            return 0;
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        int i2 = ba9Var.b;
        int i3 = ba9Var.c;
        if (i3 - i2 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = ba9Var.a;
        int i4 = i2 + 3;
        int i5 = ((bArr[i2 + 1] & 255) << 16) | ((bArr[i2] & 255) << 24) | ((bArr[i2 + 2] & 255) << 8);
        int i6 = i2 + 4;
        int i7 = (bArr[i4] & 255) | i5;
        this.b -= 4;
        if (i6 != i3) {
            ba9Var.b = i6;
            return i7;
        }
        this.a = ba9Var.a();
        ja9.a(ba9Var);
        return i7;
    }

    @Override // defpackage.lt0
    public final int readIntLe() {
        return rv.h0(readInt());
    }

    @Override // defpackage.lt0
    public final long readLong() throws EOFException {
        if (this.b < 8) {
            zg0.g();
            return 0L;
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        int i2 = ba9Var.b;
        int i3 = ba9Var.c;
        if (i3 - i2 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = ba9Var.a;
        int i4 = i2 + 7;
        long j = ((((long) bArr[i2]) & 255) << 56) | ((((long) bArr[i2 + 1]) & 255) << 48) | ((((long) bArr[i2 + 2]) & 255) << 40) | ((((long) bArr[i2 + 3]) & 255) << 32) | ((((long) bArr[i2 + 4]) & 255) << 24) | ((((long) bArr[i2 + 5]) & 255) << 16) | ((((long) bArr[i2 + 6]) & 255) << 8);
        int i5 = i2 + 8;
        long j2 = j | (((long) bArr[i4]) & 255);
        this.b -= 8;
        if (i5 != i3) {
            ba9Var.b = i5;
            return j2;
        }
        this.a = ba9Var.a();
        ja9.a(ba9Var);
        return j2;
    }

    @Override // defpackage.lt0
    public final long readLongLe() {
        return rv.i0(readLong());
    }

    @Override // defpackage.lt0
    public final short readShort() throws EOFException {
        if (this.b < 2) {
            zg0.g();
            return (short) 0;
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        int i2 = ba9Var.b;
        int i3 = ba9Var.c;
        if (i3 - i2 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = ba9Var.a;
        int i4 = i2 + 1;
        int i5 = (bArr[i2] & 255) << 8;
        int i6 = i2 + 2;
        int i7 = (bArr[i4] & 255) | i5;
        this.b -= 2;
        if (i6 == i3) {
            this.a = ba9Var.a();
            ja9.a(ba9Var);
        } else {
            ba9Var.b = i6;
        }
        return (short) i7;
    }

    public final short readShortLe() throws EOFException {
        short s = readShort();
        return (short) (((s & 255) << 8) | ((65280 & s) >>> 8));
    }

    public final String readString(long j, Charset charset) throws EOFException {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            gha.i(y02.i(j, "byteCount: "));
            return null;
        }
        if (this.b < j) {
            zg0.g();
            return null;
        }
        if (j == 0) {
            return "";
        }
        ba9 ba9Var = this.a;
        ba9Var.getClass();
        int i2 = ba9Var.b;
        if (((long) i2) + j > ba9Var.c) {
            return new String(readByteArray(j), charset);
        }
        int i3 = (int) j;
        String str = new String(ba9Var.a, i2, i3, charset);
        int i4 = ba9Var.b + i3;
        ba9Var.b = i4;
        this.b -= j;
        if (i4 == ba9Var.c) {
            this.a = ba9Var.a();
            ja9.a(ba9Var);
        }
        return str;
    }

    public final String readUtf8() {
        return readString(this.b, Charsets.UTF_8);
    }

    @Override // defpackage.lt0
    public final String readUtf8LineStrict(long j) throws EOFException {
        if (j < 0) {
            gha.i(y02.i(j, "limit < 0: "));
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long jIndexOf = indexOf((byte) 10, 0L, j2);
        if (jIndexOf != -1) {
            return b.c(this, jIndexOf);
        }
        if (j2 < this.b && r(j2 - 1) == 13 && r(j2) == 10) {
            return b.c(this, j2);
        }
        bt0 bt0Var = new bt0();
        p(0L, bt0Var, Math.min(32L, this.b));
        zg0.m(Math.min(this.b, j), bt0Var.readByteString(bt0Var.b).hex());
        return null;
    }

    @Override // defpackage.lt0
    public final boolean request(long j) {
        return this.b >= j;
    }

    @Override // defpackage.lt0
    public final void require(long j) throws EOFException {
        if (this.b >= j) {
            return;
        }
        zg0.g();
    }

    public final long s(long j, ByteString byteString) {
        byteString.getClass();
        long j2 = 0;
        if (j < 0) {
            gha.i(y02.i(j, "fromIndex < 0: "));
            return 0L;
        }
        ba9 ba9Var = this.a;
        if (ba9Var == null) {
            return -1L;
        }
        long j3 = this.b;
        if (j3 - j < j) {
            while (j3 > j) {
                ba9Var = ba9Var.g;
                ba9Var.getClass();
                j3 -= (long) (ba9Var.c - ba9Var.b);
            }
            if (byteString.size() == 2) {
                byte b = byteString.getByte(0);
                byte b2 = byteString.getByte(1);
                while (j3 < this.b) {
                    byte[] bArr = ba9Var.a;
                    int i2 = ba9Var.c;
                    for (int i3 = (int) ((((long) ba9Var.b) + j) - j3); i3 < i2; i3++) {
                        byte b3 = bArr[i3];
                        if (b3 == b || b3 == b2) {
                            return ((long) (i3 - ba9Var.b)) + j3;
                        }
                    }
                    j3 += (long) (ba9Var.c - ba9Var.b);
                    ba9Var = ba9Var.f;
                    ba9Var.getClass();
                    j = j3;
                }
            } else {
                byte[] bArrInternalArray$okio = byteString.internalArray$okio();
                while (j3 < this.b) {
                    byte[] bArr2 = ba9Var.a;
                    int i4 = ba9Var.c;
                    for (int i5 = (int) ((((long) ba9Var.b) + j) - j3); i5 < i4; i5++) {
                        byte b4 = bArr2[i5];
                        for (byte b5 : bArrInternalArray$okio) {
                            if (b4 == b5) {
                                return ((long) (i5 - ba9Var.b)) + j3;
                            }
                        }
                    }
                    j3 += (long) (ba9Var.c - ba9Var.b);
                    ba9Var = ba9Var.f;
                    ba9Var.getClass();
                    j = j3;
                }
            }
            return -1L;
        }
        while (true) {
            long j4 = ((long) (ba9Var.c - ba9Var.b)) + j2;
            if (j4 > j) {
                break;
            }
            ba9Var = ba9Var.f;
            ba9Var.getClass();
            j2 = j4;
        }
        if (byteString.size() == 2) {
            byte b6 = byteString.getByte(0);
            byte b7 = byteString.getByte(1);
            while (j2 < this.b) {
                byte[] bArr3 = ba9Var.a;
                int i6 = ba9Var.c;
                for (int i7 = (int) ((((long) ba9Var.b) + j) - j2); i7 < i6; i7++) {
                    byte b8 = bArr3[i7];
                    if (b8 == b6 || b8 == b7) {
                        return ((long) (i7 - ba9Var.b)) + j2;
                    }
                }
                j2 += (long) (ba9Var.c - ba9Var.b);
                ba9Var = ba9Var.f;
                ba9Var.getClass();
                j = j2;
            }
        } else {
            byte[] bArrInternalArray$okio2 = byteString.internalArray$okio();
            while (j2 < this.b) {
                byte[] bArr4 = ba9Var.a;
                int i8 = ba9Var.c;
                for (int i9 = (int) ((((long) ba9Var.b) + j) - j2); i9 < i8; i9++) {
                    byte b9 = bArr4[i9];
                    for (byte b10 : bArrInternalArray$okio2) {
                        if (b9 == b10) {
                            return ((long) (i9 - ba9Var.b)) + j2;
                        }
                    }
                }
                j2 += (long) (ba9Var.c - ba9Var.b);
                ba9Var = ba9Var.f;
                ba9Var.getClass();
                j = j2;
            }
        }
        return -1L;
    }

    @Override // defpackage.lt0
    public final void skip(long j) throws EOFException {
        while (j > 0) {
            ba9 ba9Var = this.a;
            if (ba9Var == null) {
                zg0.g();
                return;
            }
            int iMin = (int) Math.min(j, ba9Var.c - ba9Var.b);
            long j2 = iMin;
            this.b -= j2;
            j -= j2;
            int i2 = ba9Var.b + iMin;
            ba9Var.b = i2;
            if (i2 == ba9Var.c) {
                this.a = ba9Var.a();
                ja9.a(ba9Var);
            }
        }
    }

    @Override // defpackage.fq9, defpackage.im9
    public final pda timeout() {
        return pda.NONE;
    }

    public final String toString() {
        return Z().toString();
    }

    public final void u0(long j) {
        if (j == 0) {
            m0(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i2 = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        ba9 ba9VarG0 = g0(i2);
        byte[] bArr = ba9VarG0.a;
        int i3 = ba9VarG0.c;
        for (int i4 = (i3 + i2) - 1; i4 >= i3; i4--) {
            bArr[i4] = b.b()[(int) (15 & j)];
            j >>>= 4;
        }
        ba9VarG0.c += i2;
        this.b += (long) i2;
    }

    public final void v0(int i2) {
        ba9 ba9VarG0 = g0(4);
        byte[] bArr = ba9VarG0.a;
        int i3 = ba9VarG0.c;
        bArr[i3] = (byte) ((i2 >>> 24) & 255);
        bArr[i3 + 1] = (byte) ((i2 >>> 16) & 255);
        bArr[i3 + 2] = (byte) ((i2 >>> 8) & 255);
        bArr[i3 + 3] = (byte) (i2 & 255);
        ba9VarG0.c = i3 + 4;
        this.b += 4;
    }

    @Override // defpackage.im9
    public final void write(bt0 bt0Var, long j) {
        ba9 ba9VarB;
        bt0Var.getClass();
        if (bt0Var == this) {
            zg0.p("source == this");
            return;
        }
        rv.m(bt0Var.b, 0L, j);
        while (j > 0) {
            ba9 ba9Var = bt0Var.a;
            ba9Var.getClass();
            int i2 = ba9Var.c;
            ba9 ba9Var2 = bt0Var.a;
            ba9Var2.getClass();
            long j2 = i2 - ba9Var2.b;
            int i3 = 0;
            if (j < j2) {
                ba9 ba9Var3 = this.a;
                ba9 ba9Var4 = ba9Var3 != null ? ba9Var3.g : null;
                if (ba9Var4 != null && ba9Var4.e) {
                    if ((((long) ba9Var4.c) + j) - ((long) (ba9Var4.d ? 0 : ba9Var4.b)) <= PlaybackStateCompat.ACTION_PLAY_FROM_URI) {
                        ba9 ba9Var5 = bt0Var.a;
                        ba9Var5.getClass();
                        ba9Var5.d(ba9Var4, (int) j);
                        bt0Var.b -= j;
                        this.b += j;
                        return;
                    }
                }
                ba9 ba9Var6 = bt0Var.a;
                ba9Var6.getClass();
                int i4 = (int) j;
                if (i4 <= 0 || i4 > ba9Var6.c - ba9Var6.b) {
                    zg0.p("byteCount out of range");
                    return;
                }
                if (i4 >= 1024) {
                    ba9VarB = ba9Var6.c();
                } else {
                    ba9VarB = ja9.b();
                    byte[] bArr = ba9Var6.a;
                    byte[] bArr2 = ba9VarB.a;
                    int i5 = ba9Var6.b;
                    lz.e(0, i5, i5 + i4, bArr, bArr2);
                }
                ba9VarB.c = ba9VarB.b + i4;
                ba9Var6.b += i4;
                ba9 ba9Var7 = ba9Var6.g;
                ba9Var7.getClass();
                ba9Var7.b(ba9VarB);
                bt0Var.a = ba9VarB;
            }
            ba9 ba9Var8 = bt0Var.a;
            ba9Var8.getClass();
            long j3 = ba9Var8.c - ba9Var8.b;
            bt0Var.a = ba9Var8.a();
            ba9 ba9Var9 = this.a;
            if (ba9Var9 == null) {
                this.a = ba9Var8;
                ba9Var8.g = ba9Var8;
                ba9Var8.f = ba9Var8;
            } else {
                ba9 ba9Var10 = ba9Var9.g;
                ba9Var10.getClass();
                ba9Var10.b(ba9Var8);
                ba9 ba9Var11 = ba9Var8.g;
                if (ba9Var11 == ba9Var8) {
                    j2b.h("cannot compact");
                    return;
                }
                ba9Var11.getClass();
                if (ba9Var11.e) {
                    int i6 = ba9Var8.c - ba9Var8.b;
                    ba9 ba9Var12 = ba9Var8.g;
                    ba9Var12.getClass();
                    int i7 = 8192 - ba9Var12.c;
                    ba9 ba9Var13 = ba9Var8.g;
                    ba9Var13.getClass();
                    if (!ba9Var13.d) {
                        ba9 ba9Var14 = ba9Var8.g;
                        ba9Var14.getClass();
                        i3 = ba9Var14.b;
                    }
                    if (i6 <= i7 + i3) {
                        ba9 ba9Var15 = ba9Var8.g;
                        ba9Var15.getClass();
                        ba9Var8.d(ba9Var15, i6);
                        ba9Var8.a();
                        ja9.a(ba9Var8);
                    }
                }
            }
            bt0Var.b -= j3;
            this.b += j3;
            j -= j3;
        }
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 writeByte(int i2) {
        m0(i2);
        return this;
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 writeDecimalLong(long j) {
        n0(j);
        return this;
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 writeHexadecimalUnsignedLong(long j) {
        u0(j);
        return this;
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 writeInt(int i2) {
        v0(i2);
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeIntLe(int i2) {
        v0(rv.h0(i2));
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 writeLongLe(long j) {
        z0(rv.i0(j));
        return this;
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 writeShort(int i2) {
        A0(i2);
        return this;
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 writeUtf8(String str) {
        C0(str);
        return this;
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 x0(int i2, int i3, byte[] bArr) {
        write(bArr, i2, i3);
        return this;
    }

    public final void z0(long j) {
        ba9 ba9VarG0 = g0(8);
        byte[] bArr = ba9VarG0.a;
        int i2 = ba9VarG0.c;
        bArr[i2] = (byte) ((j >>> 56) & 255);
        bArr[i2 + 1] = (byte) ((j >>> 48) & 255);
        bArr[i2 + 2] = (byte) ((j >>> 40) & 255);
        bArr[i2 + 3] = (byte) ((j >>> 32) & 255);
        bArr[i2 + 4] = (byte) ((j >>> 24) & 255);
        bArr[i2 + 5] = (byte) ((j >>> 16) & 255);
        bArr[i2 + 6] = (byte) ((j >>> 8) & 255);
        bArr[i2 + 7] = (byte) (j & 255);
        ba9VarG0.c = i2 + 8;
        this.b += 8;
    }

    @Override // defpackage.lt0
    public final String readUtf8(long j) {
        return readString(j, Charsets.UTF_8);
    }

    @Override // defpackage.lt0
    public final byte[] readByteArray() {
        return readByteArray(this.b);
    }

    @Override // defpackage.kt0
    public final bt0 buffer() {
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.im9
    public final void close() {
    }

    @Override // defpackage.kt0
    public final kt0 emit() {
        return this;
    }

    @Override // defpackage.kt0
    public final kt0 emitCompleteSegments() {
        return this;
    }

    @Override // defpackage.kt0, defpackage.im9, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.lt0, defpackage.kt0
    public final bt0 getBuffer() {
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        ba9 ba9Var = this.a;
        if (ba9Var == null) {
            return -1;
        }
        int iMin = Math.min(byteBuffer.remaining(), ba9Var.c - ba9Var.b);
        byteBuffer.put(ba9Var.a, ba9Var.b, iMin);
        int i2 = ba9Var.b + iMin;
        ba9Var.b = i2;
        this.b -= (long) iMin;
        if (i2 == ba9Var.c) {
            this.a = ba9Var.a();
            ja9.a(ba9Var);
        }
        return iMin;
    }

    @Override // defpackage.lt0
    public final ByteString readByteString() {
        return readByteString(this.b);
    }

    @Override // defpackage.lt0
    public final int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // defpackage.fq9
    public final long read(bt0 bt0Var, long j) {
        bt0Var.getClass();
        if (j >= 0) {
            long j2 = this.b;
            if (j2 == 0) {
                return -1L;
            }
            if (j > j2) {
                j = j2;
            }
            bt0Var.write(this, j);
            return j;
        }
        gha.i(y02.i(j, "byteCount < 0: "));
        return 0L;
    }

    @Override // defpackage.lt0
    public final String readString(Charset charset) {
        charset.getClass();
        return readString(this.b, charset);
    }

    @Override // defpackage.lt0
    public final String readUtf8LineStrict() {
        return readUtf8LineStrict(Long.MAX_VALUE);
    }

    @Override // defpackage.kt0
    public final /* bridge */ /* synthetic */ kt0 write(byte[] bArr) {
        m175write(bArr);
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int iRemaining = byteBuffer.remaining();
        int i2 = iRemaining;
        while (i2 > 0) {
            ba9 ba9VarG0 = g0(1);
            int iMin = Math.min(i2, 8192 - ba9VarG0.c);
            byteBuffer.get(ba9VarG0.a, ba9VarG0.c, iMin);
            i2 -= iMin;
            ba9VarG0.c += iMin;
        }
        this.b += (long) iRemaining;
        return iRemaining;
    }

    /* JADX INFO: renamed from: write, reason: collision with other method in class */
    public final void m175write(byte[] bArr) {
        bArr.getClass();
        write(bArr, 0, bArr.length);
    }

    public final void write(byte[] bArr, int i2, int i3) {
        bArr.getClass();
        long j = i3;
        rv.m(bArr.length, i2, j);
        int i4 = i3 + i2;
        while (i2 < i4) {
            ba9 ba9VarG0 = g0(1);
            int iMin = Math.min(i4 - i2, 8192 - ba9VarG0.c);
            int i5 = i2 + iMin;
            lz.e(ba9VarG0.c, i2, i5, bArr, ba9VarG0.a);
            ba9VarG0.c += iMin;
            i2 = i5;
        }
        this.b += j;
    }
}
