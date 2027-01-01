package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MW {
    public static byte[] A02;
    public static String[] A03 = {"n75oYGFtTuGt2YJaCez2YbXfKlRn3vY9", "Hf0r08oLMm8RX", "qHu3e7WEGyARpnInFf5oGKXaypsG6w4V", "fhLP6kjmi5Gj1MqqNE0k4MnQT6IGLVD6", "N1fKv13", "qBI1Ust2gVyUXax5EpDE0loBHoBPs7GC", "3nQQ7LAdDtlLNQI7eZ5AXwCigqn4NxNo", "W8B22LYFohqQsOaA3iJ1CURzmZTfsGj4"};
    public int A00;
    public long[] A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 24);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{107, 95, -78, -88, -71, -92, 95, -88, -78, 95, -32, 5, 13, -8, 3, 0, -5, -73, 0, 5, -5, -4, 15, -73};
    }

    static {
        A01();
    }

    public MW() {
        this(32);
    }

    public MW(int i2) {
        this.A01 = new long[i2];
    }

    public final int A02() {
        return this.A00;
    }

    public final long A03(int i2) {
        if (i2 >= 0 && i2 < this.A00) {
            return this.A01[i2];
        }
        throw new IndexOutOfBoundsException(A00(10, 14, 127) + i2 + A00(0, 10, 39) + this.A00);
    }

    public final void A04(long j) {
        if (this.A00 == this.A01.length) {
            this.A01 = Arrays.copyOf(this.A01, this.A00 * 2);
        }
        long[] jArr = this.A01;
        int i2 = this.A00;
        this.A00 = i2 + 1;
        jArr[i2] = j;
        if (A03[1].length() == 6) {
            throw new RuntimeException();
        }
        A03[3] = "b7q39rG5ZVH5MtiYGPDltqUaSTW5SWPr";
    }

    public final long[] A05() {
        return Arrays.copyOf(this.A01, this.A00);
    }
}
