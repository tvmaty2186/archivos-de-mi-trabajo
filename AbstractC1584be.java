package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.be, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1584be {
    public static byte[] A00;
    public static String[] A01 = {"48XKwvEfJwcBdJlmydZ9q3zfkin", "6Eo7i0CZW1196XN", "aXowqGz1hBflQs7Fuf7fRoRGcNLFrTNx", "gAAFCtpqIzP3FTGJKsRiwumwgWIAbR0S", "PLtPm1eHapmuYi4h4OX7mFr2OXf", "6zIbnojHGkgqELK", "waa5U278dWyFSUddW0JUuxhgYdzAs96v", "yzz8W9jxPw0m7asRAapG6VLaofjK"};

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 26);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{83, 117, 113, 69, 100, 121, 124, 2, 58, 56, 33, 33, 56, Utf8.REPLACEMENT_BYTE, 54, 113, 35, 52, 60, 48, 56, Utf8.REPLACEMENT_BYTE, 53, 52, 35, 113, 62, 55, 113, 60, 48, 61, 55, 62, 35, 60, 52, 53, 113, 2, 20, 24, 113, 31, 16, 29, 113, 36, Utf8.REPLACEMENT_BYTE, 56, 37, 127};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 14 out of bounds for length 14
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A04(long j, C1153Mk c1153Mk, ZP[] zpArr) {
        int iA0I = c1153Mk.A0I();
        if ((iA0I & 64) != 0) {
            c1153Mk.A0g(1);
            int i2 = (iA0I & 31) * 3;
            int iA09 = c1153Mk.A09();
            for (ZP zp : zpArr) {
                c1153Mk.A0f(iA09);
                zp.AK9(c1153Mk, i2);
                zp.AKC(j, 1, i2, 0, null);
            }
        }
    }

    static {
        A02();
    }

    public static int A00(C1153Mk c1153Mk) {
        int i2 = 0;
        while (value != 0) {
            int b = c1153Mk.A0I();
            i2 += b;
            if (b != 255) {
                return i2;
            }
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0039  */
    public static void A03(long j, C1153Mk c1153Mk, ZP[] zpArr) {
        while (true) {
            if (c1153Mk.A07() > 1) {
                int iA00 = A00(c1153Mk);
                int nextPayloadPosition = A00(c1153Mk);
                int iA09 = c1153Mk.A09() + nextPayloadPosition;
                if (nextPayloadPosition != -1) {
                    int iA07 = c1153Mk.A07();
                    if (A01[6].charAt(29) != '9') {
                        throw new RuntimeException();
                    }
                    A01[7] = "BK517ofCJita5znccar4agPI4WAj";
                    if (nextPayloadPosition > iA07) {
                        MV.A07(A01(0, 7, 10), A01(7, 45, 75));
                        iA09 = c1153Mk.A0A();
                    } else if (iA00 == 4 && nextPayloadPosition >= 8) {
                        int userDataTypeCode = c1153Mk.A0I();
                        int iA0M = c1153Mk.A0M();
                        int userIdentifier = 0;
                        if (iA0M == 49) {
                            userIdentifier = c1153Mk.A0C();
                        }
                        int iA0I = c1153Mk.A0I();
                        if (iA0M == 47) {
                            c1153Mk.A0g(1);
                        }
                        int i2 = (userDataTypeCode == 181 && (iA0M == 49 || iA0M == 47) && iA0I == 3) ? 1 : 0;
                        if (iA0M == 49) {
                            int providerCode = userIdentifier != 1195456820 ? 0 : 1;
                            i2 &= providerCode;
                        }
                        if (i2 != 0) {
                            A04(j, c1153Mk, zpArr);
                        }
                    }
                } else {
                    MV.A07(A01(0, 7, 10), A01(7, 45, 75));
                    iA09 = c1153Mk.A0A();
                }
                c1153Mk.A0f(iA09);
            } else {
                return;
            }
        }
    }
}
