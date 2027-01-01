package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0902Cm extends AbstractRunnableC2388oq {
    public static byte[] A01;
    public final /* synthetic */ C07405p A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 76);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-50, -31, -36, -35, -25, -104, -17, -39, -21, -104, -26, -35, -18, -35, -22, -104, -24, -22, -35, -24, -39, -22, -35, -36};
    }

    public C0902Cm(C07405p c07405p) {
        this.A00 = c07405p;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        if (!this.A00.A0I) {
            this.A00.A0S(A00(0, 24, 44));
        }
    }
}
