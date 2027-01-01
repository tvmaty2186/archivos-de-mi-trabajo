package com.mbridge.msdk.foundation.tools;

import com.applovin.shadow.okio.Utf8;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.zg0;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class b0 {
    public byte[] a;
    public int b;
    private char[] c;

    public b0(byte[] bArr, int i2) {
        this.c = null;
        this.a = bArr;
        this.b = i2;
    }

    private String a(int i2) {
        if (i2 > 2048) {
            return new String(this.a, this.b, i2, StandardCharsets.UTF_8);
        }
        char[] cArrC = c(i2);
        byte[] bArr = this.a;
        int i3 = this.b;
        int i4 = i2 + i3;
        int i5 = 0;
        while (i3 < i4) {
            int i6 = i3 + 1;
            byte b = bArr[i3];
            if (b > 0) {
                cArrC[i5] = (char) b;
                i5++;
                i3 = i6;
            } else if (b < -32) {
                i3 += 2;
                cArrC[i5] = (char) ((bArr[i6] & Utf8.REPLACEMENT_BYTE) | ((b & 31) << 6));
                i5++;
            } else if (b < -16) {
                int i7 = i3 + 2;
                i3 += 3;
                cArrC[i5] = (char) (((bArr[i6] & Utf8.REPLACEMENT_BYTE) << 6) | ((b & 15) << 12) | (bArr[i7] & Utf8.REPLACEMENT_BYTE));
                i5++;
            } else {
                byte b2 = bArr[i6];
                int i8 = i3 + 3;
                byte b3 = bArr[i3 + 2];
                i3 += 4;
                int i9 = ((b2 & Utf8.REPLACEMENT_BYTE) << 12) | ((b & 7) << 18) | ((b3 & Utf8.REPLACEMENT_BYTE) << 6) | (bArr[i8] & Utf8.REPLACEMENT_BYTE);
                int i10 = i5 + 1;
                cArrC[i5] = (char) ((i9 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                i5 += 2;
                cArrC[i10] = (char) ((i9 & 1023) + Utf8.LOG_SURROGATE_HEADER);
            }
        }
        if (i3 <= i4) {
            return new String(cArrC, 0, i5);
        }
        zg0.p("Invalid String");
        return null;
    }

    public static int b(String str) {
        int length = str.length();
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = i2 + 1;
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                i3++;
            } else if (cCharAt < 2048) {
                i3 += 2;
            } else if (cCharAt < 55296 || cCharAt > 57343) {
                i3 += 3;
            } else {
                i2 += 2;
                i3 += 4;
            }
            i2 = i4;
        }
        return i3;
    }

    private char[] c(int i2) {
        char[] cArr = this.c;
        if (cArr == null) {
            if (i2 <= 256) {
                this.c = new char[256];
            } else {
                this.c = new char[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
            }
        } else if (cArr.length < i2) {
            this.c = new char[VttCssStyle.STYLE_HAS_SHADOW_WIDTH];
        }
        return this.c;
    }

    public static int f(int i2) {
        if ((i2 >> 7) == 0) {
            return 1;
        }
        if ((i2 >> 14) == 0) {
            return 2;
        }
        if ((i2 >> 21) == 0) {
            return 3;
        }
        return (i2 >> 28) == 0 ? 4 : 5;
    }

    public long d(int i2) {
        byte[] bArr = this.a;
        long j = (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40);
        return (((long) bArr[i2 + 7]) << 56) | j | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public String e(int i2) {
        if (i2 < 0) {
            return null;
        }
        if (i2 == 0) {
            return "";
        }
        String strA = a(i2);
        this.b += i2;
        return strA;
    }

    public int g() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        byte b = bArr[i2];
        if ((b >> 7) == 0) {
            return b;
        }
        int i4 = i2 + 2;
        this.b = i4;
        int i5 = (bArr[i3] << 7) | (b & 127);
        if ((i5 >> 14) == 0) {
            return i5;
        }
        int i6 = i2 + 3;
        this.b = i6;
        int i7 = (i5 & 16383) | (bArr[i4] << 14);
        if ((i7 >> 21) == 0) {
            return i7;
        }
        int i8 = i2 + 4;
        this.b = i8;
        int i9 = (i7 & 2097151) | (bArr[i6] << 21);
        if ((i9 >> 28) == 0) {
            return i9;
        }
        this.b = i2 + 5;
        return (bArr[i8] << 28) | (i9 & 268435455);
    }

    public void h(int i2) {
        this.b = c(this.b, i2);
    }

    public b0(int i2) {
        this(new byte[i2], 0);
    }

    public b0(byte[] bArr) {
        this(bArr, 0);
    }

    public long e() {
        long jD = d(this.b);
        this.b += 8;
        return jD;
    }

    public short f() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        int i4 = bArr[i2] & 255;
        this.b = i2 + 2;
        return (short) ((bArr[i3] << 8) | i4);
    }

    public float c() {
        return Float.intBitsToFloat(d());
    }

    public void c(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        a(str);
    }

    public int c(int i2, int i3) {
        while (true) {
            int i4 = i3 & (-128);
            byte[] bArr = this.a;
            if (i4 != 0) {
                bArr[i2] = (byte) ((i3 & 127) | 128);
                i3 >>>= 7;
                i2++;
            } else {
                int i5 = i2 + 1;
                bArr[i2] = (byte) i3;
                return i5;
            }
        }
    }

    public byte[] b(int i2) {
        byte[] bArr = new byte[i2];
        System.arraycopy(this.a, this.b, bArr, 0, i2);
        this.b += i2;
        return bArr;
    }

    public double b() {
        return Double.longBitsToDouble(e());
    }

    public void b(int i2, int i3) {
        byte[] bArr = this.a;
        bArr[i2] = (byte) i3;
        bArr[i2 + 1] = (byte) (i3 >> 8);
        bArr[i2 + 2] = (byte) (i3 >> 16);
        bArr[i2 + 3] = (byte) (i3 >> 24);
    }

    public void g(int i2) {
        byte[] bArr = this.a;
        int i3 = this.b;
        bArr[i3] = (byte) i2;
        bArr[i3 + 1] = (byte) (i2 >> 8);
        bArr[i3 + 2] = (byte) (i2 >> 16);
        this.b = i3 + 4;
        bArr[i3 + 3] = (byte) (i2 >> 24);
    }

    public int d() {
        byte[] bArr = this.a;
        int i2 = this.b;
        int i3 = ((bArr[i2 + 1] & 255) << 8) | (bArr[i2] & 255);
        int i4 = i2 + 3;
        int i5 = i3 | ((bArr[i2 + 2] & 255) << 16);
        this.b = i2 + 4;
        return (bArr[i4] << 24) | i5;
    }

    public long a(int i2, int i3) {
        long jD = 0;
        if (i3 <= 0) {
            return 0L;
        }
        int i4 = i3 >> 3;
        int i5 = i3 & 7;
        int i6 = 0;
        int i7 = i2;
        for (int i8 = 0; i8 < i4; i8++) {
            jD ^= d(i7);
            i7 += 8;
        }
        int i9 = i5 << 3;
        while (i6 < i9) {
            jD ^= (((long) this.a[i7]) & 255) << i6;
            i6 += 8;
            i7++;
        }
        int i10 = (i2 & 7) << 3;
        return (jD << i10) | (jD >>> (64 - i10));
    }

    public byte a() {
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        return bArr[i2];
    }

    public final void a(byte b) {
        byte[] bArr = this.a;
        int i2 = this.b;
        this.b = i2 + 1;
        bArr[i2] = b;
    }

    public void a(byte[] bArr) {
        int length = bArr.length;
        if (length > 0) {
            System.arraycopy(bArr, 0, this.a, this.b, length);
            this.b += length;
        }
    }

    public void a(long j) {
        a(this.b, j);
        this.b += 8;
    }

    public void a(int i2, long j) {
        byte[] bArr = this.a;
        bArr[i2] = (byte) j;
        bArr[i2 + 1] = (byte) (j >> 8);
        bArr[i2 + 2] = (byte) (j >> 16);
        bArr[i2 + 3] = (byte) (j >> 24);
        bArr[i2 + 4] = (byte) (j >> 32);
        bArr[i2 + 5] = (byte) (j >> 40);
        bArr[i2 + 6] = (byte) (j >> 48);
        bArr[i2 + 7] = (byte) (j >> 56);
    }

    public void a(short s) {
        byte[] bArr = this.a;
        int i2 = this.b;
        bArr[i2] = (byte) s;
        this.b = i2 + 2;
        bArr[i2 + 1] = (byte) (s >> 8);
    }

    private void a(String str) {
        byte[] bArr = this.a;
        int i2 = this.b;
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 1;
            char cCharAt = str.charAt(i3);
            if (cCharAt < 128) {
                bArr[i2] = (byte) cCharAt;
                i2++;
            } else if (cCharAt < 2048) {
                int i5 = i2 + 1;
                bArr[i2] = (byte) ((cCharAt >>> 6) | 192);
                i2 += 2;
                bArr[i5] = (byte) ((cCharAt & '?') | 128);
            } else if (cCharAt >= 55296 && cCharAt <= 57343) {
                i3 += 2;
                int iCharAt = ((cCharAt << '\n') + str.charAt(i4)) - 56613888;
                bArr[i2] = (byte) ((iCharAt >>> 18) | PsExtractor.VIDEO_STREAM_MASK);
                bArr[i2 + 1] = (byte) (((iCharAt >>> 12) & 63) | 128);
                int i6 = i2 + 3;
                bArr[i2 + 2] = (byte) (((iCharAt >>> 6) & 63) | 128);
                i2 += 4;
                bArr[i6] = (byte) ((iCharAt & 63) | 128);
            } else {
                bArr[i2] = (byte) ((cCharAt >>> '\f') | 224);
                int i7 = i2 + 2;
                bArr[i2 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                i2 += 3;
                bArr[i7] = (byte) ((cCharAt & '?') | 128);
            }
            i3 = i4;
        }
        this.b = i2;
    }
}
