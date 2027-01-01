package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ac, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1520ac {
    public static byte[] A03;
    public static String[] A04 = {"Vs06DC9LHlP6nyu6Er7ul", "jn2l57RtHEsBzWvf", "sK4KgX9TYmFIqf4rNQDI4", "mbkGbmAZhWCeA1cnyzo8UhyYoFRvOSTP", "33xs35lHLZRpHyyr", "7pUFieMu9", "ApWal8vdP111uvOqJz2mkeUtKmBZZfpN", "4x5wKXs3ZKwzqSUsfKBflT081d"};
    public static final long[] A05;
    public int A00;
    public int A01;
    public final byte[] A02 = new byte[8];

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            int i6 = bArrCopyOfRange[i5] - i4;
            String[] strArr = A04;
            if (strArr[1].length() != strArr[4].length()) {
                throw new RuntimeException();
            }
            A04[7] = "22rUvuXjwgyrpPKYGMZNZI1h4r";
            bArrCopyOfRange[i5] = (byte) (i6 - 34);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-19, 14, -65, 21, 0, 11, 8, 3, -65, 21, 0, 17, 8, 13, 19, -65, 11, 4, 13, 6, 19, 7, -65, 12, 0, 18, 10, -65, 5, 14, 20, 13, 3};
    }

    static {
        A03();
        A05 = new long[]{128, 64, 32, 16, 8, 4, 2, 1};
    }

    public static int A00(int i2) {
        for (int i3 = 0; i3 < varIntLength; i3++) {
            if ((A05[i3] & ((long) i2)) != 0) {
                return i3 + 1;
            }
        }
        return -1;
    }

    public static long A01(byte[] bArr, int i2, boolean z) {
        long j = ((long) bArr[0]) & 255;
        if (z) {
            long varint = ~A05[i2 - 1];
            j &= varint;
        }
        for (int i3 = 1; i3 < i2; i3++) {
            long varint2 = bArr[i3];
            j = (j << 8) | (varint2 & 255);
        }
        return j;
    }

    public final int A04() {
        return this.A00;
    }

    public final long A05(Q9 q9, boolean z, boolean z2, int i2) throws IOException {
        if (this.A01 == 0) {
            if (!q9.AIe(this.A02, 0, 1, z)) {
                if (A04[7].length() != 26) {
                    throw new RuntimeException();
                }
                A04[7] = "1gfFMCzlWRYZYIL0Sl6pryqlN6";
                return -1L;
            }
            int firstByte = this.A02[0] & 255;
            this.A00 = A00(firstByte);
            if (this.A00 != -1) {
                this.A01 = 1;
            } else {
                throw new IllegalStateException(A02(0, 33, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE));
            }
        }
        int firstByte2 = this.A00;
        if (firstByte2 > i2) {
            this.A01 = 0;
            return -2L;
        }
        if (this.A00 != 1) {
            q9.readFully(this.A02, 1, this.A00 - 1);
        }
        this.A01 = 0;
        return A01(this.A02, this.A00, z2);
    }

    public final void A06() {
        this.A01 = 0;
        this.A00 = 0;
    }
}
