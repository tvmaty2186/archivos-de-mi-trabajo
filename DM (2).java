package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class DM implements InterfaceC2668tP {
    public static byte[] A01;
    public static String[] A02 = {"F7Dtf", "yrKKUhPgAmWQtTugLXf5romTzOGIkr4i", "MFxH3M8qoqAmph5rwoRldDxySrIuqRTd", "mEXuswXNuIPGWlcWJSJjNKPAHBDwUkar", "myDcTTF", "WMaLOO0F3hvJj3Fd7ikzUtBWoV7z9rGN", "9JvRPXz4tn1bqdAndWp91", "7xBGAbldCAyQ8OMOYxQusefPJAhucKY5"};
    public final /* synthetic */ C07495y A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A02;
            if (strArr[2].charAt(27) != strArr[7].charAt(27)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[2] = "XeYF3RgfNHrT1JZ89Vz9wUhX8yQuABh3";
            strArr2[7] = "28lNng3c8KFswLbFbwN4vJRQbG3uGvHc";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            byte b = (byte) ((bArrCopyOfRange[i5] - i4) - 58);
            if (A02[4].length() != 7) {
                bArrCopyOfRange[i5] = b;
                i5++;
            } else {
                String[] strArr3 = A02;
                strArr3[0] = "ENd3I";
                strArr3[6] = "Ht2gJAR0v0LdmNnpgk7e8";
                bArrCopyOfRange[i5] = b;
                i5++;
            }
        }
    }

    public static void A01() {
        A01 = new byte[]{-38, -40, -54, -41, -60, -45, -58, -37, -50, -52, -58, -39, -50, -44, -45, -60, -50, -58, -57};
    }

    static {
        A01();
    }

    public DM(C07495y c07495y) {
        this.A00 = c07495y;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGC(String str) {
        this.A00.A0S = false;
        if (this.A00.A08 != null) {
            this.A00.A08.setProgress(100);
        }
        AbstractC2495qc.A0P(this.A00.A08, 8);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGE(String str) {
        this.A00.A0S = true;
        AbstractC2495qc.A0P(this.A00.A08, 0);
        if (this.A00.A07 != null) {
            this.A00.A07.setUrl(str);
        }
        if (!this.A00.A0P && this.A00.A02 > 1) {
            this.A00.A0P = true;
            this.A00.A12(A00(0, 19, 43));
        }
        C07495y.A03(this.A00);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGf(int i2) {
        if (this.A00.A0S && this.A00.A08 != null) {
            this.A00.A08.setProgress(i2);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGi(String str) {
        if (this.A00.A07 != null) {
            this.A00.A07.setTitle(str);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2668tP
    public final void AGl() {
        ((AbstractC0930Do) this.A00).A0D.AEH(14);
    }
}
