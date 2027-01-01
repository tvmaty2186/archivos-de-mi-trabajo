package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1446Yp {
    public static byte[] A00;
    public static String[] A01 = {"JKm0JUAjQEUHOkcp6hO5rnWr8MwHHkDW", "TUTC0kMJz1fV", "ctliOTGP2wkkCylecXDLY", "7yUThtqIf", "AJVWBaJPAROkxsDLWVyTf9VXCdLa0S3R", "l9NKwaE5DphjYVOjujGINoU8XccIVo6S", "LcQIihvayP3Cbpd3FHlBSzSyBU3Sxvoc", "huNpIJsJ2h6PoPtozajWK"};

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 83);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A00 = new byte[]{7, 33, 37, 17, 48, 45, 40, 20, 44, 46, 55, 55, 46, 41, 32, 103, 53, 34, 42, 38, 46, 41, 35, 34, 53, 103, 40, 33, 103, 42, 38, 43, 33, 40, 53, 42, 34, 35, 103, 20, 2, 14, 103, 9, 6, 11, 103, 50, 41, 46, 51, 105};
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

    /* JADX WARN: Code duplicated, block: B:10:0x003d  */
    public static void A03(long j, C1153Mk c1153Mk, ZP[] zpArr) {
        while (true) {
            int iA07 = c1153Mk.A07();
            String[] strArr = A01;
            if (strArr[0].charAt(12) == strArr[6].charAt(12)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[0] = "QuwVt3McBrRQsTYg5HbYJlPhURdGltNk";
            strArr2[6] = "E2RIVQJLzAlCF03p6JKrmJJT1m8evFc3";
            if (iA07 > 1) {
                int iA00 = A00(c1153Mk);
                int iA01 = A00(c1153Mk);
                int iA09 = c1153Mk.A09() + iA01;
                if (iA01 != -1) {
                    int payloadType = c1153Mk.A07();
                    if (iA01 > payloadType) {
                        MV.A07(A01(0, 7, 23), A01(7, 45, 20));
                        iA09 = c1153Mk.A0A();
                    } else if (iA00 == 4 && iA01 >= 8) {
                        int iA0I = c1153Mk.A0I();
                        int userIdentifier = c1153Mk.A0M();
                        int providerCode = 0;
                        if (userIdentifier == 49) {
                            providerCode = c1153Mk.A0C();
                        }
                        int iA0I2 = c1153Mk.A0I();
                        if (userIdentifier == 47) {
                            c1153Mk.A0g(1);
                        }
                        boolean z = iA0I == 181 && (userIdentifier == 49 || userIdentifier == 47) && iA0I2 == 3;
                        if (userIdentifier == 49) {
                            z &= providerCode == 1195456820;
                        }
                        if (z) {
                            A04(j, c1153Mk, zpArr);
                        }
                    }
                } else {
                    MV.A07(A01(0, 7, 23), A01(7, 45, 20));
                    iA09 = c1153Mk.A0A();
                }
                c1153Mk.A0f(iA09);
            } else {
                return;
            }
        }
    }

    public static void A04(long j, C1153Mk c1153Mk, ZP[] zpArr) {
        int firstByte = c1153Mk.A0I();
        if (!((firstByte & 64) != 0)) {
            return;
        }
        c1153Mk.A0g(1);
        int i2 = (firstByte & 31) * 3;
        int iA09 = c1153Mk.A09();
        for (ZP zp : zpArr) {
            c1153Mk.A0f(iA09);
            zp.AK9(c1153Mk, i2);
            if (j != C.TIME_UNSET) {
                String[] strArr = A01;
                if (strArr[0].charAt(12) == strArr[6].charAt(12)) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A01;
                strArr2[0] = "lwAucefG6GoIk2MFZH0nph40fdR061wg";
                strArr2[6] = "Yi999lFOlA7299JVgsHEsxtW0HZbsSnk";
                zp.AKC(j, 1, i2, 0, null);
            }
        }
    }
}
