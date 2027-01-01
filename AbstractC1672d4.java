package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.d4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1672d4 {
    public static String[] A00 = {CampaignEx.JSON_KEY_AD_Q, "", "cPr4W3", "kHXWkKmkRb2eUHnaHguQys1Si10FXsIA", "uZFKxIG3z3l5tcvE1Z6QufsEmHWnbqe6", "qN4HGXOIb", "YM48h", "AHYaa4vORgLBjrBGzfRTL0sqCQyhHS18"};

    public static int A00(byte[] bArr, int i2, int i3) {
        while (i2 < i3) {
            byte b = bArr[i2];
            String[] strArr = A00;
            String str = strArr[3];
            String str2 = strArr[7];
            int iCharAt = str.charAt(6);
            int position = str2.charAt(6);
            if (iCharAt == position) {
                throw new RuntimeException();
            }
            String[] strArr2 = A00;
            strArr2[0] = "U";
            strArr2[6] = "9vOO0";
            if (b == 71) {
                break;
            }
            i2++;
        }
        return i2;
    }

    public static long A01(C1153Mk c1153Mk, int i2, int i3) {
        c1153Mk.A0f(i2);
        if (c1153Mk.A07() < 5) {
            return C.TIME_UNSET;
        }
        int pid = c1153Mk.A0C();
        int tsPacketHeader = 8388608 & pid;
        if (tsPacketHeader != 0) {
            return C.TIME_UNSET;
        }
        int tsPacketHeader2 = 2096896 & pid;
        if ((tsPacketHeader2 >> 8) != i3) {
            return C.TIME_UNSET;
        }
        int tsPacketHeader3 = pid & 32;
        int tsPacketHeader4 = tsPacketHeader3 != 0 ? 1 : 0;
        if (tsPacketHeader4 == 0) {
            return C.TIME_UNSET;
        }
        int tsPacketHeader5 = c1153Mk.A0I();
        if (tsPacketHeader5 >= 7) {
            int iA07 = c1153Mk.A07();
            if (A00[4].charAt(29) == 90) {
                throw new RuntimeException();
            }
            A00[5] = "kSPQfSkaSYbD7hJ";
            if (iA07 >= 7) {
                int tsPacketHeader6 = c1153Mk.A0I();
                if ((tsPacketHeader6 & 16) == 16) {
                    String[] strArr = A00;
                    String str = strArr[3];
                    String str2 = strArr[7];
                    int pid2 = str.charAt(6);
                    int tsPacketHeader7 = str2.charAt(6);
                    if (pid2 != tsPacketHeader7) {
                        String[] strArr2 = A00;
                        strArr2[2] = "1UwvFb";
                        strArr2[1] = "";
                        byte[] bArr = new byte[6];
                        int tsPacketHeader8 = bArr.length;
                        c1153Mk.A0k(bArr, 0, tsPacketHeader8);
                        return A02(bArr);
                    }
                    byte[] bArr2 = new byte[6];
                    int tsPacketHeader9 = bArr2.length;
                    c1153Mk.A0k(bArr2, 0, tsPacketHeader9);
                    return A02(bArr2);
                }
            }
        }
        return C.TIME_UNSET;
    }

    public static long A02(byte[] bArr) {
        return ((((long) bArr[0]) & 255) << 25) | ((((long) bArr[1]) & 255) << 17) | ((((long) bArr[2]) & 255) << 9) | ((((long) bArr[3]) & 255) << 1) | ((255 & ((long) bArr[4])) >> 7);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x002c  */
    public static boolean A03(byte[] bArr, int i2, int i3, int i4) {
        int i5 = 0;
        for (int i6 = -4; i6 <= 4; i6++) {
            int i7 = (i6 * 188) + i4;
            String[] strArr = A00;
            String str = strArr[3];
            String str2 = strArr[7];
            int i8 = str.charAt(6);
            int consecutiveSyncByteCount = str2.charAt(6);
            if (i8 != consecutiveSyncByteCount) {
                A00[5] = "yLEdlsl7C97OfRYEy8LQZix7JYsmYm";
                if (i7 < i2 || i7 >= i3) {
                    i5 = 0;
                } else {
                    int i9 = bArr[i7];
                    if (i9 != 71) {
                        i5 = 0;
                    } else {
                        i5++;
                        if (i5 == 5) {
                            int i10 = A00[5].length();
                            if (i10 != 29) {
                                String[] strArr2 = A00;
                                strArr2[0] = "8";
                                strArr2[6] = "tDl2F";
                                return true;
                            }
                        }
                    }
                }
            }
            throw new RuntimeException();
        }
        return false;
    }
}
