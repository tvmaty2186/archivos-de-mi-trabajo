package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1549b5 {
    public static byte[] A05;
    public C1570bQ A00;
    public EnumC1550b6 A01;
    public String A02;
    public String A03;
    public byte[] A04;

    static {
        A03();
    }

    public static String A02(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 21);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A05 = new byte[]{119};
    }

    public AbstractC1549b5(String str, C1543az c1543az, C1570bQ c1570bQ) {
        this.A03 = A02(0, 0, 77);
        if (str != null) {
            this.A03 = str;
        }
        if (c1543az != null && !c1543az.A06().isEmpty()) {
            this.A03 += A02(0, 1, 35) + c1543az.A06();
        }
        this.A00 = c1570bQ;
    }

    public final C1570bQ A04() {
        return this.A00;
    }

    public final EnumC1550b6 A05() {
        return this.A01;
    }

    public final String A06() {
        return this.A02;
    }

    public final String A07() {
        return this.A03;
    }

    public final byte[] A08() {
        return this.A04;
    }
}
