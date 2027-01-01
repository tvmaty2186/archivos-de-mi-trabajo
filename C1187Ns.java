package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ns, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1187Ns extends IllegalStateException {
    public static byte[] A02;
    public final int A00;
    public final int A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 75);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{72, 84, 72, 86, 44, 27, 8, 8, 11, 28, 78, 26, 1, 1, 78, 29, 3, 15, 2, 2, 78, 70};
    }

    public C1187Ns(int i2, int i3) {
        super(A00(4, 18, 37) + i2 + A00(0, 3, 35) + i3 + A00(3, 1, 52));
        this.A00 = i2;
        this.A01 = i3;
    }
}
