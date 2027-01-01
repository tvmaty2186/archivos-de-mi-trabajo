package defpackage;

import com.applovin.shadow.okio.Utf8;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hl7 {
    public byte[] a;
    public int b;
    public int c;

    public hl7(int i2) {
        this.a = new byte[i2];
        this.c = i2;
    }

    public final void A(int i2) {
        jna.d(i2 >= 0 && i2 <= this.c);
        this.b = i2;
    }

    public final void B(int i2) {
        A(this.b + i2);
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

    public final void c(byte[] bArr, int i2, int i3) {
        System.arraycopy(this.a, this.b, bArr, i2, i3);
        this.b += i3;
    }

    public final int d() {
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

    /* JADX WARN: Code duplicated, block: B:31:0x0065  */
    /* JADX WARN: Code duplicated, block: B:33:0x006b  */
    public final String e() {
        int i2;
        if (a() == 0) {
            return null;
        }
        int i3 = this.b;
        while (i3 < this.c) {
            byte b = this.a[i3];
            int i4 = iya.a;
            if (b == 10 || b == 13) {
                break;
            }
            i3++;
        }
        int i5 = this.b;
        if (i3 - i5 >= 3) {
            byte[] bArr = this.a;
            if (bArr[i5] == -17 && bArr[i5 + 1] == -69 && bArr[i5 + 2] == -65) {
                this.b = i5 + 3;
            }
        }
        byte[] bArr2 = this.a;
        int i6 = this.b;
        int i7 = iya.a;
        String str = new String(bArr2, i6, i3 - i6, w51.c);
        this.b = i3;
        int i8 = this.c;
        if (i3 != i8) {
            byte[] bArr3 = this.a;
            if (bArr3[i3] == 13) {
                int i9 = i3 + 1;
                this.b = i9;
                if (i9 != i8) {
                    i2 = this.b;
                    if (bArr3[i2] == 10) {
                        this.b = i2 + 1;
                    }
                }
            } else {
                i2 = this.b;
                if (bArr3[i2] == 10) {
                    this.b = i2 + 1;
                }
            }
        }
        return str;
    }

    public final int f() {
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

    public final long g() {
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

    public final long h() {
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

    public final int i() {
        int iF = f();
        if (iF >= 0) {
            return iF;
        }
        j2b.h(dv9.h("Top bit not zero: ", iF));
        return 0;
    }

    public final int j() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = bArr[i2] & 255;
        this.b = i2 + 2;
        return ((bArr[i3] & 255) << 8) | i4;
    }

    public final long k() {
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

    public final String l() {
        if (a() == 0) {
            return null;
        }
        int i2 = this.b;
        while (i2 < this.c && this.a[i2] != 0) {
            i2++;
        }
        byte[] bArr = this.a;
        int i3 = this.b;
        int i4 = iya.a;
        String str = new String(bArr, i3, i2 - i3, w51.c);
        this.b = i2;
        if (i2 < this.c) {
            this.b = i2 + 1;
        }
        return str;
    }

    public final String m(int i2) {
        if (i2 == 0) {
            return "";
        }
        int i3 = this.b;
        int i4 = (i3 + i2) - 1;
        int i5 = (i4 >= this.c || this.a[i4] != 0) ? i2 : i2 - 1;
        byte[] bArr = this.a;
        int i6 = iya.a;
        String str = new String(bArr, i3, i5, w51.c);
        this.b += i2;
        return str;
    }

    public final short n() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.b = i2 + 2;
        return (short) ((bArr[i3] & 255) | i4);
    }

    public final String o(int i2, Charset charset) {
        String str = new String(this.a, this.b, i2, charset);
        this.b += i2;
        return str;
    }

    public final int p() {
        return q() | (q() << 21) | (q() << 14) | (q() << 7);
    }

    public final int q() {
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        return bArr[i2] & 255;
    }

    public final long r() {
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

    public final int s() {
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

    public final int t() {
        int iD = d();
        if (iD >= 0) {
            return iD;
        }
        j2b.h(dv9.h("Top bit not zero: ", iD));
        return 0;
    }

    public final long u() {
        long jK = k();
        if (jK >= 0) {
            return jK;
        }
        j2b.h(y02.i(jK, "Top bit not zero: "));
        return 0L;
    }

    public final int v() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        int i4 = (bArr[i2] & 255) << 8;
        this.b = i2 + 2;
        return (bArr[i3] & 255) | i4;
    }

    public final long w() {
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

    public final void x(int i2) {
        byte[] bArr = this.a;
        if (bArr.length < i2) {
            bArr = new byte[i2];
        }
        y(bArr, i2);
    }

    public final void y(byte[] bArr, int i2) {
        this.a = bArr;
        this.c = i2;
        this.b = 0;
    }

    public final void z(int i2) {
        jna.d(i2 >= 0 && i2 <= this.a.length);
        this.c = i2;
    }

    public hl7() {
        this.a = iya.f;
    }

    public hl7(byte[] bArr) {
        this.a = bArr;
        this.c = bArr.length;
    }

    public hl7(byte[] bArr, int i2) {
        this.a = bArr;
        this.c = i2;
    }
}
