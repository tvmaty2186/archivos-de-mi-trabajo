package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.rQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class RunnableC2545rQ implements Runnable {
    public static byte[] A01;
    public final /* synthetic */ C07766z A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 17);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-49, -30, -35, -34, -24, -55, -27, -38, -14, -37, -38, -36, -28, -66, -21, -21, -24, -21};
    }

    public RunnableC2545rQ(C07766z c07766z) {
        this.A00 = c07766z;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return;
        }
        try {
            this.A00.A00.A07.A0c(10);
            ((AbstractC0971Fd) this.A00.A00).A08.A0F().A3x(A00(0, 18, 104), this.A00.A00.A01);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
        }
    }
}
