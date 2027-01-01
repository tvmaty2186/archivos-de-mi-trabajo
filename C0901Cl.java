package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C0901Cl extends AbstractRunnableC2388oq {
    public static byte[] A02;
    public final /* synthetic */ C07405p A00;
    public final /* synthetic */ C5V A01;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 85);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{10, 61, 46, 46, 45, 58, 33, 38, 47, 104, 33, 38, 44, 45, 46, 33, 38, 33, 60, 45, 36, 49};
    }

    public C0901Cl(C07405p c07405p, C5V c5v) {
        this.A00 = c07405p;
        this.A01 = c5v;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        if (this.A00.A0P.getState() == EnumC1618cC.A02 && this.A00.A0P.getCurrentPositionInMillis() == A00()) {
            this.A00.A0S(A00(0, 22, 29));
        }
    }
}
