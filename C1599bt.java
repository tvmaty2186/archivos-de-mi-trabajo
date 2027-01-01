package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1599bt {
    public static byte[] A05;
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;

    static {
        A02();
    }

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 8);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{19, 39, 14, 19, 12, 0, 21, 91, 55, 60, 54, 41, 46, 59, 40, 46, 48, 55, 58, 47, 38, 42, 59, 38, 42};
    }

    public C1599bt(int i2, int i3, int i4, int i5, int i6) {
        this.A02 = i2;
        this.A00 = i3;
        this.A03 = i4;
        this.A04 = i5;
        this.A01 = i6;
    }

    public static C1599bt A00(String str) {
        int i2 = -1;
        int i3 = -1;
        int i4 = -1;
        int i5 = -1;
        String strA01 = A01(1, 7, 105);
        AbstractC1131Ln.A07(str.startsWith(strA01));
        int startTimeIndex = strA01.length();
        String[] keys = TextUtils.split(str.substring(startTimeIndex), A01(0, 1, 55));
        int i6 = 0;
        while (true) {
            int startTimeIndex2 = keys.length;
            int textIndex = -1;
            if (i6 >= startTimeIndex2) {
                break;
            }
            String strA02 = XC.A01(keys[i6].trim());
            int startTimeIndex3 = strA02.hashCode();
            switch (startTimeIndex3) {
                case 100571:
                    if (strA02.equals(A01(8, 3, 90))) {
                        textIndex = 1;
                    }
                    break;
                case 3556653:
                    if (strA02.equals(A01(21, 4, 86))) {
                        textIndex = 3;
                    }
                    break;
                case 109757538:
                    if (strA02.equals(A01(11, 5, 82))) {
                        textIndex = 0;
                    }
                    break;
                case 109780401:
                    if (strA02.equals(A01(16, 5, 75))) {
                        textIndex = 2;
                    }
                    break;
            }
            switch (textIndex) {
                case 0:
                    i2 = i6;
                    break;
                case 1:
                    i3 = i6;
                    break;
                case 2:
                    i4 = i6;
                    break;
                case 3:
                    i5 = i6;
                    break;
            }
            i6++;
        }
        if (i2 != -1 && i3 != -1 && i5 != -1) {
            return new C1599bt(i2, i3, i4, i5, keys.length);
        }
        return null;
    }
}
