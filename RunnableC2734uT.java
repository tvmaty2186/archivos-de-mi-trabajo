package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.uT, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2734uT implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C07505z A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-12, 7, 2, 3, 13, -18, 10, -1, 23, 0, -1, 1, 9, -29, 16, 16, 13, 16};
    }

    public RunnableC2734uT(C07505z c07505z) {
        this.A00 = c07505z;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A13(A00(0, 18, 115));
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
