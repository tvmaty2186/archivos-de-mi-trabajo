package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cn, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0903Cn extends AbstractRunnableC2388oq {
    public static byte[] A01;
    public final /* synthetic */ C07405p A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 73);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{53, 10, 7, 6, 12, 67, 13, 6, 21, 6, 17, 67, 16, 23, 2, 17, 23, 6, 7, 67, 19, 15, 2, 26, 10, 13, 4};
    }

    public C0903Cn(C07405p c07405p) {
        this.A00 = c07405p;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        if (!this.A00.A0J) {
            this.A00.A0S(A00(0, 27, 42));
        }
    }
}
