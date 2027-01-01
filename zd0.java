package defpackage;

import com.google.common.io.BaseEncoding$DecodingException;
import java.math.RoundingMode;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zd0 {
    public final String a;
    public final char[] b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final byte[] g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean[] f4719h;

    public zd0(String str, char[] cArr) {
        byte[] bArr = new byte[128];
        Arrays.fill(bArr, (byte) -1);
        int i2 = 0;
        while (true) {
            if (i2 >= cArr.length) {
                this.a = str;
                this.b = cArr;
                try {
                    int I = sa2.I(cArr.length, RoundingMode.UNNECESSARY);
                    this.d = I;
                    int iNumberOfTrailingZeros = Integer.numberOfTrailingZeros(I);
                    int i3 = 1 << (3 - iNumberOfTrailingZeros);
                    this.e = i3;
                    this.f = I >> iNumberOfTrailingZeros;
                    this.c = cArr.length - 1;
                    this.g = bArr;
                    boolean[] zArr = new boolean[i3];
                    for (int i4 = 0; i4 < this.f; i4++) {
                        int i5 = this.d;
                        RoundingMode roundingMode = RoundingMode.CEILING;
                        zArr[sa2.q(i4 * 8, i5)] = true;
                    }
                    this.f4719h = zArr;
                    return;
                } catch (ArithmeticException e) {
                    throw new IllegalArgumentException("Illegal alphabet length " + cArr.length, e);
                }
            }
            char c = cArr[i2];
            if (!(c < 128)) {
                zg0.p(yk7.B("Non-ASCII character: %s", Character.valueOf(c)));
                throw null;
            }
            if (!(bArr[c] == -1)) {
                zg0.p(yk7.B("Duplicate character: %s", Character.valueOf(c)));
                throw null;
            }
            bArr[c] = (byte) i2;
            i2++;
        }
    }

    public final int a(char c) throws BaseEncoding$DecodingException {
        if (c > 127) {
            throw new BaseEncoding$DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
        }
        byte b = this.g[c];
        if (b != -1) {
            return b;
        }
        if (c > ' ' && c != 127) {
            throw new BaseEncoding$DecodingException(ij6.n("Unrecognized character: ", c));
        }
        throw new BaseEncoding$DecodingException("Unrecognized character: 0x" + Integer.toHexString(c));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof zd0) && Arrays.equals(this.b, ((zd0) obj).b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b) + 1237;
    }

    public final String toString() {
        return this.a;
    }
}
