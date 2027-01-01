package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Z7 {
    public static byte[] A09;
    public static String[] A0A = {"zOmLVw1wOYNuCJ1TjwgbMqsIM5Xd7opF", "DAw4BH5fWJuC1obpY7F4FxSeogTwBsQZ", "aXYxY1", "iTPUJszOkDlZsEWmywTZiXhhhCUznJst", "Q6aDniWoDlm9yDNpt2RsHRUKhb3wqfmT", "PKWa1tqjowvfh4JX3", "gayczC2P77oJFgKeJRxvyPW3YGaeKHSf", "4UIRzKxl0gqc5LO5mrecLRijl69UlOly"};
    public final float A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final int A05;
    public final int A06;
    public final String A07;
    public final List<byte[]> A08;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 30 out of bounds for length 30
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Z7 A00(C1153Mk c1153Mk) throws L9 {
        try {
            c1153Mk.A0g(21);
            int iA0I = c1153Mk.A0I() & 3;
            int iA0I2 = c1153Mk.A0I();
            int i2 = 0;
            int iA09 = c1153Mk.A09();
            for (int i3 = 0; i3 < iA0I2; i3++) {
                c1153Mk.A0g(1);
                int iA0M = c1153Mk.A0M();
                for (int i4 = 0; i4 < iA0M; i4++) {
                    int iA0M2 = c1153Mk.A0M();
                    i2 += iA0M2 + 4;
                    c1153Mk.A0g(iA0M2);
                }
            }
            c1153Mk.A0f(iA09);
            byte[] bArr = new byte[i2];
            int i5 = 0;
            int i6 = -1;
            int i7 = -1;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            float f = 1.0f;
            String strA03 = null;
            for (int i11 = 0; i11 < iA0I2; i11++) {
                int iA0I3 = c1153Mk.A0I() & 63;
                int iA0M3 = c1153Mk.A0M();
                for (int i12 = 0; i12 < iA0M3; i12++) {
                    int iA0M4 = c1153Mk.A0M();
                    System.arraycopy(ZE.A03, 0, bArr, i5, ZE.A03.length);
                    int length = i5 + ZE.A03.length;
                    System.arraycopy(c1153Mk.A0l(), c1153Mk.A09(), bArr, length, iA0M4);
                    if (iA0I3 == 33 && i12 == 0) {
                        ZB zbA05 = ZE.A05(bArr, length, length + iA0M4);
                        i6 = zbA05.A0A;
                        i7 = zbA05.A08;
                        i8 = zbA05.A02;
                        i9 = zbA05.A01;
                        i10 = zbA05.A03;
                        f = zbA05.A00;
                        strA03 = Lv.A03(zbA05.A07, zbA05.A0B, zbA05.A06, zbA05.A05, zbA05.A0C, zbA05.A04);
                    }
                    i5 = length + iA0M4;
                    c1153Mk.A0g(iA0M4);
                }
            }
            return new Z7(i2 == 0 ? Collections.emptyList() : Collections.singletonList(bArr), iA0I + 1, i6, i7, f, strA03, i8, i9, i10);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw L9.A01(A01(0, 25, 39), e);
        }
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A09, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A0A;
            if (strArr[1].charAt(30) == strArr[0].charAt(30)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0A;
            strArr2[6] = "OWGNzODCc3sXotxEe2bKsTodwr07GUPT";
            strArr2[7] = "ajyXzdpkreABZpkMDEnWCkAnbIcU3asn";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 24);
            i5++;
        }
    }

    public static void A02() {
        A09 = new byte[]{-124, -79, -79, -82, -79, 95, -81, -96, -79, -78, -88, -83, -90, 95, -121, -124, -107, -126, 95, -94, -82, -83, -91, -88, -90};
    }

    static {
        A02();
    }

    public Z7(List<byte[]> initializationData, int i2, int i3, int i4, float f, String str, int i5, int i6, int i7) {
        this.A08 = initializationData;
        this.A05 = i2;
        this.A06 = i3;
        this.A04 = i4;
        this.A00 = f;
        this.A07 = str;
        this.A02 = i5;
        this.A01 = i6;
        this.A03 = i7;
    }
}
