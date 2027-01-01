package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2140kk {
    public static InterfaceC2141kl A00;
    public static byte[] A01;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A01 = new byte[]{-24, -21, -12, -23, -18, -13, -25, -8, -15};
    }

    static {
        A02();
        A00 = null;
    }

    public static void A01() {
        synchronized (C2140kk.class) {
            if (A00 == null) {
                return;
            }
            C2196lg c2196lg = new C2196lg(A00.AJt());
            c2196lg.A05(1);
            C1026Hh c1026HhA00 = AbstractC2163l9.A00();
            if (c1026HhA00 != null) {
                c1026HhA00.A08().ABz(A00(0, 9, 109), 3401, c2196lg);
            }
            A00.reset();
        }
    }

    public static void A03(long j) {
        if (j > 0) {
            A00 = new C1036Hr();
            new C2142km(j);
        }
    }
}
