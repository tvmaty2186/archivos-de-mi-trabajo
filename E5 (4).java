package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class E5 implements InterfaceC2569ro {
    public static byte[] A01;
    public final /* synthetic */ C6U A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 11);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{80, 79, 67, 81, 121, 84, 67, 71, 66, 95, 121, 82, 73, 121, 85, 78, 73, 81};
    }

    public E5(C6U c6u) {
        this.A00 = c6u;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2569ro
    public final void AFO() {
        this.A00.A0B.A04(EnumC2300nN.A0M, null);
        this.A00.A09.A0F().A6h();
        this.A00.A0H.A0n(A00(0, 18, 45));
        this.A00.A0H.A0d();
    }
}
