package defpackage;

import com.applovin.shadow.okio.Utf8;
import com.google.common.collect.ImmutableSet;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gl7 {
    public static final char[] d = {'\r', '\n'};
    public static final char[] e = {'\n'};
    public static final ImmutableSet f = ImmutableSet.of(StandardCharsets.US_ASCII, StandardCharsets.UTF_8, StandardCharsets.UTF_16, StandardCharsets.UTF_16BE, StandardCharsets.UTF_16LE);
    public byte[] a;
    public int b;
    public int c;

    public gl7(int i2) {
        this.a = new byte[i2];
        this.c = i2;
    }

    public final long A() {
        int i2;
        int i3;
        long j = this.a[this.b];
        int i4 = 7;
        while (true) {
            if (i4 >= 0) {
                int i5 = 1 << i4;
                if ((((long) i5) & j) == 0) {
                    if (i4 < 6) {
                        j &= (long) (i5 - 1);
                        i3 = 7 - i4;
                        break;
                    }
                    if (i4 == 7) {
                        i3 = 1;
                        break;
                    }
                } else {
                    i4--;
                }
            }
            i3 = 0;
            break;
        }
        if (i3 == 0) {
            throw new NumberFormatException(y02.i(j, "Invalid UTF-8 sequence first byte: "));
        }
        for (i2 = 1; i2 < i3; i2++) {
            byte b = this.a[this.b + i2];
            if ((b & 192) != 128) {
                throw new NumberFormatException(y02.i(j, "Invalid UTF-8 sequence continuation byte: "));
            }
            j = (j << 6) | ((long) (b & Utf8.REPLACEMENT_BYTE));
        }
        this.b += i3;
        return j;
    }

    public final Charset B() {
        if (a() >= 3) {
            byte[] bArr = this.a;
            int i2 = this.b;
            if (bArr[i2] == -17 && bArr[i2 + 1] == -69 && bArr[i2 + 2] == -65) {
                this.b = i2 + 3;
                return StandardCharsets.UTF_8;
            }
        }
        if (a() < 2) {
            return null;
        }
        byte[] bArr2 = this.a;
        int i3 = this.b;
        byte b = bArr2[i3];
        if (b == -2 && bArr2[i3 + 1] == -1) {
            this.b = i3 + 2;
            return StandardCharsets.UTF_16BE;
        }
        if (b != -1 || bArr2[i3 + 1] != -2) {
            return null;
        }
        this.b = i3 + 2;
        return StandardCharsets.UTF_16LE;
    }

    public final void C(int i2) {
        byte[] bArr = this.a;
        if (bArr.length < i2) {
            bArr = new byte[i2];
        }
        D(bArr, i2);
    }

    public final void D(byte[] bArr, int i2) {
        this.a = bArr;
        this.c = i2;
        this.b = 0;
    }

    public final void E(int i2) {
        bxb.h(i2 >= 0 && i2 <= this.a.length);
        this.c = i2;
    }

    public final void F(int i2) {
        bxb.h(i2 >= 0 && i2 <= this.c);
        this.b = i2;
    }

    public final void G(int i2) {
        F(this.b + i2);
    }

    public final int a() {
        return this.c - this.b;
    }

    public final void b(int i2) {
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            this.a = Arrays.copyOf(bArr, i2);
        }
    }

    public final char c(Charset charset) {
        bxb.g("Unsupported charset: " + charset, f.contains(charset));
        return (char) (d(charset) >> 16);
    }

    public final int d(Charset charset) {
        byte b;
        byte b2 = 0;
        int i2 = 1;
        if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && a() >= 1) {
            b = this.a[this.b];
        } else {
            if ((charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) && a() >= 2) {
                byte[] bArr = this.a;
                int i3 = this.b;
                b2 = bArr[i3];
                b = bArr[i3 + 1];
            } else {
                if (!charset.equals(StandardCharsets.UTF_16LE) || a() < 2) {
                    return 0;
                }
                byte[] bArr2 = this.a;
                int i4 = this.b;
                b2 = bArr2[i4 + 1];
                b = bArr2[i4];
            }
            i2 = 2;
        }
        return ((b & 255) << 16) | (b2 << 24) | (i2 & 255);
    }

    public final void e(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.a, this.b, bArr, i2, i3);
        this.b += i3;
    }

    public final char f(Charset charset, char[] cArr) {
        int iD = d(charset);
        if (iD != 0) {
            char c = (char) (iD >> 16);
            for (char c2 : cArr) {
                if (c2 == c) {
                    this.b += iD & 65535;
                    return c;
                }
            }
        }
        return (char) 0;
    }

    public final int g() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 24;
        int i5 = i2 + 2;
        this.b = i5;
        int i6 = ((bArr[i3] & 255) << 16) | i4;
        int i7 = i2 + 3;
        this.b = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 8);
        this.b = i2 + 4;
        return (bArr[i7] & 255) | i8;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8 A[SYNTHETIC] */
    public final String h(Charset charset) {
        int i2;
        byte[] bArr;
        bxb.g("Unsupported charset: " + charset, f.contains(charset));
        if (a() == 0) {
            return null;
        }
        Charset charset2 = StandardCharsets.US_ASCII;
        if (!charset.equals(charset2)) {
            B();
        }
        if (charset.equals(StandardCharsets.UTF_8) || charset.equals(charset2)) {
            i2 = 1;
        } else {
            if (!charset.equals(StandardCharsets.UTF_16) && !charset.equals(StandardCharsets.UTF_16LE) && !charset.equals(StandardCharsets.UTF_16BE)) {
                ho3.g(charset, "Unsupported charset: ");
                return null;
            }
            i2 = 2;
        }
        int i3 = this.b;
        while (true) {
            int i4 = this.c;
            if (i3 >= i4 - (i2 - 1)) {
                i3 = i4;
                break;
            }
            if ((charset.equals(StandardCharsets.UTF_8) || charset.equals(StandardCharsets.US_ASCII)) && jya.M(this.a[i3])) {
                break;
            }
            if (charset.equals(StandardCharsets.UTF_16) || charset.equals(StandardCharsets.UTF_16BE)) {
                byte[] bArr2 = this.a;
                if (bArr2[i3] == 0 && jya.M(bArr2[i3 + 1])) {
                    break;
                }
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.a;
                    if (bArr[i3 + 1] == 0 && jya.M(bArr[i3])) {
                        break;
                    }
                }
                i3 += i2;
            } else {
                if (charset.equals(StandardCharsets.UTF_16LE)) {
                    bArr = this.a;
                    if (bArr[i3 + 1] == 0) {
                        continue;
                    }
                }
                i3 += i2;
            }
        }
        String strR = r(i3 - this.b, charset);
        if (this.b != this.c && f(charset, d) == '\r') {
            f(charset, e);
        }
        return strR;
    }

    public final int i() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = bArr[i2] & 255;
        int i5 = i2 + 2;
        this.b = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        int i7 = i2 + 3;
        this.b = i7;
        int i8 = i6 | ((bArr[i5] & 255) << 16);
        this.b = i2 + 4;
        return ((bArr[i7] & 255) << 24) | i8;
    }

    public final long j() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.b = i4;
        long j2 = j | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.b = i5;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 16);
        int i6 = i2 + 4;
        this.b = i6;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 24);
        int i7 = i2 + 5;
        this.b = i7;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 32);
        int i8 = i2 + 6;
        this.b = i8;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 40);
        int i9 = i2 + 7;
        this.b = i9;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 48);
        this.b = i2 + 8;
        return ((((long) bArr[i9]) & 255) << 56) | j7;
    }

    public final long k() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j = ((long) bArr[i2]) & 255;
        int i4 = i2 + 2;
        this.b = i4;
        long j2 = j | ((((long) bArr[i3]) & 255) << 8);
        int i5 = i2 + 3;
        this.b = i5;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 16);
        this.b = i2 + 4;
        return ((((long) bArr[i5]) & 255) << 24) | j3;
    }

    public final int l() {
        int i2 = i();
        if (i2 >= 0) {
            return i2;
        }
        j2b.h(dv9.h("Top bit not zero: ", i2));
        return 0;
    }

    public final int m() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = bArr[i2] & 255;
        this.b = i2 + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public final long n() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j = (((long) bArr[i2]) & 255) << 56;
        int i4 = i2 + 2;
        this.b = i4;
        long j2 = j | ((((long) bArr[i3]) & 255) << 48);
        int i5 = i2 + 3;
        this.b = i5;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 40);
        int i6 = i2 + 4;
        this.b = i6;
        long j4 = j3 | ((((long) bArr[i5]) & 255) << 32);
        int i7 = i2 + 5;
        this.b = i7;
        long j5 = j4 | ((((long) bArr[i6]) & 255) << 24);
        int i8 = i2 + 6;
        this.b = i8;
        long j6 = j5 | ((((long) bArr[i7]) & 255) << 16);
        int i9 = i2 + 7;
        this.b = i9;
        long j7 = j6 | ((((long) bArr[i8]) & 255) << 8);
        this.b = i2 + 8;
        return (((long) bArr[i9]) & 255) | j7;
    }

    public final String o() {
        if (a() == 0) {
            return null;
        }
        int i2 = this.b;
        while (i2 < this.c && this.a[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.a;
        int i3 = this.b;
        int i4 = jya.a;
        String str = new String(bArr, i3, i2 - i3, StandardCharsets.UTF_8);
        this.b = i2;
        if (i2 < this.c) {
            this.b = i2 + 1;
        }
        return str;
    }

    public final String p(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.b;
        int i4 = (i3 + i2) - 1;
        int i5 = (i4 >= this.c || this.a[i4] != 0) ? i2 : i2 - 1;
        byte[] bArr = this.a;
        int i6 = jya.a;
        String str = new String(bArr, i3, i5, StandardCharsets.UTF_8);
        this.b += i2;
        return str;
    }

    public final short q() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.b = i2 + 2;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public final String r(int i2, Charset charset) {
        String str = new String(this.a, this.b, i2, charset);
        this.b += i2;
        return str;
    }

    public final int s() {
        return t() | (t() << 21) | (t() << 14) | (t() << 7);
    }

    public final int t() {
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        return bArr[i2] & 255;
    }

    public final int u() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.b = i2 + 2;
        int i5 = (bArr[i3] & 255) | i4;
        this.b = i2 + 4;
        return i5;
    }

    public final long v() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        long j = (((long) bArr[i2]) & 255) << 24;
        int i4 = i2 + 2;
        this.b = i4;
        long j2 = j | ((((long) bArr[i3]) & 255) << 16);
        int i5 = i2 + 3;
        this.b = i5;
        long j3 = j2 | ((((long) bArr[i4]) & 255) << 8);
        this.b = i2 + 4;
        return (((long) bArr[i5]) & 255) | j3;
    }

    public final int w() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 16;
        int i5 = i2 + 2;
        this.b = i5;
        int i6 = ((bArr[i3] & 255) << 8) | i4;
        this.b = i2 + 3;
        return (bArr[i5] & 255) | i6;
    }

    public final int x() {
        int iG = g();
        if (iG >= 0) {
            return iG;
        }
        j2b.h(dv9.h("Top bit not zero: ", iG));
        return 0;
    }

    public final long y() {
        long jN = n();
        if (jN >= 0) {
            return jN;
        }
        j2b.h(y02.i(jN, "Top bit not zero: "));
        return 0L;
    }

    public final int z() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.b = i2 + 2;
        return (bArr[i3] & 255) | i4;
    }

    public gl7() {
        this.a = jya.c;
    }

    public gl7(byte[] bArr) {
        this.a = bArr;
        this.c = bArr.length;
    }

    public gl7(byte[] bArr, int i2) {
        this.a = bArr;
        this.c = i2;
    }
}
