package com.facebook.ads.redexgen.X;

import android.graphics.Color;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.gx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1910gx {
    public static byte[] A00;
    public static String[] A01 = {"5xFyhJyAmXwpndJ9EoKqTFqqLI0O0t2g", "XKBE22ujheeLcTYagdBtfv4d5l35c1GL", "dLXeMiu6Rni", "1iBW7", "i8dAz", "3kaHypJVzQjnFbgNDhrnWnyYOdOCg92b", "E8vO87QQkuay4qK7aMyGFQLc0ZjeOzJS", "6MpCOYCclTS"};
    public static final ThreadLocal<double[]> A02;

    public static String A07(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A08() {
        A00 = new byte[]{-104, -93, -89, -97, -104, 87, -92, -84, -86, -85, 87, -103, -100, 87, -103, -100, -85, -82, -100, -100, -91, 87, 103, 87, -104, -91, -101, 87, 105, 108, 108, 101, -72, -73, -71, -63, -67, -56, -59, -53, -60, -70, 118, -71, -73, -60, 118, -60, -59, -54, 118, -72, -69, 118, -54, -56, -73, -60, -55, -62, -53, -71, -69, -60, -54, -112, 118, 121, -11, -5, -6, -34, -1, 0, -90, -13, -5, -7, -6, -90, -18, -25, -4, -21, -90, -25, -90, -14, -21, -12, -19, -6, -18, -90, -11, -20, -90, -71, -76};
    }

    static {
        A08();
        A02 = new ThreadLocal<>();
    }

    public static double A00(int i2) {
        double[] dArrA0B = A0B();
        A0A(i2, dArrA0B);
        return dArrA0B[1] / 100.0d;
    }

    public static double A01(int i2, int i3) {
        if (Color.alpha(i3) == 255) {
            if (Color.alpha(i2) < 255) {
                i2 = A04(i2, i3);
            }
            double luminance2 = A00(i2) + 0.05d;
            double luminance1 = A00(i3) + 0.05d;
            return Math.max(luminance2, luminance1) / Math.min(luminance2, luminance1);
        }
        throw new IllegalArgumentException(A07(32, 36, 34) + Integer.toHexString(i3));
    }

    public static int A02(int i2, int i3) {
        if (i3 >= 0) {
            String[] strArr = A01;
            if (strArr[7].length() != strArr[2].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[4] = "QbRpT";
            strArr2[3] = "VTwjf";
            if (i3 <= 255) {
                return (16777215 & i2) | (i3 << 24);
            }
        }
        throw new IllegalArgumentException(A07(0, 32, 3));
    }

    public static int A03(int i2, int i3) {
        return 255 - (((255 - i3) * (255 - i2)) / 255);
    }

    public static int A04(int i2, int i3) {
        int iAlpha = Color.alpha(i3);
        int iAlpha2 = Color.alpha(i2);
        int g = A03(iAlpha2, iAlpha);
        int fgAlpha = Color.red(i2);
        int bgAlpha = Color.red(i3);
        int r = A06(fgAlpha, iAlpha2, bgAlpha, iAlpha, g);
        int fgAlpha2 = Color.green(i2);
        int bgAlpha2 = Color.green(i3);
        int a = A06(fgAlpha2, iAlpha2, bgAlpha2, iAlpha, g);
        int fgAlpha3 = Color.blue(i2);
        int bgAlpha3 = Color.blue(i3);
        return Color.argb(g, r, a, A06(fgAlpha3, iAlpha2, bgAlpha3, iAlpha, g));
    }

    public static int A05(int i2, int i3, float f) {
        float f2 = 1.0f - f;
        float fAlpha = Color.alpha(i2) * f2;
        float inverseRatio = Color.alpha(i3);
        float g = fAlpha + (inverseRatio * f);
        float fRed = Color.red(i2) * f2;
        float inverseRatio2 = Color.red(i3);
        float r = fRed + (inverseRatio2 * f);
        float a = Color.green(i2);
        float inverseRatio3 = Color.green(i3);
        float a2 = (a * f2) + (inverseRatio3 * f);
        float fBlue = Color.blue(i2) * f2;
        float inverseRatio4 = Color.blue(i3);
        float b = fBlue + (inverseRatio4 * f);
        return Color.argb((int) g, (int) r, (int) a2, (int) b);
    }

    public static int A06(int i2, int i3, int i4, int i5, int i6) {
        if (i6 == 0) {
            return 0;
        }
        int i7 = i2 * 255 * i3;
        if (A01[5].charAt(28) != 'g') {
            throw new RuntimeException();
        }
        String[] strArr = A01;
        strArr[6] = "EiJ3SZauLYptPcqesCwpBNypQb2YWqb9";
        strArr[0] = "xFHbgEBZ8DdXBDb1YuxLeCnMJFT4PyYq";
        return (i7 + ((i4 * i5) * (255 - i3))) / (i6 * 255);
    }

    public static void A09(int i2, int i3, int i4, double[] dArr) {
        double sb;
        double sr;
        double sb2;
        if (dArr.length == 3) {
            double sb3 = ((double) i2) / 255.0d;
            if (sb3 < 0.04045d) {
                sb = sb3 / 12.92d;
            } else {
                sb = Math.pow((sb3 + 0.055d) / 1.055d, 2.4d);
            }
            double sr2 = ((double) i3) / 255.0d;
            if (sr2 < 0.04045d) {
                sr = sr2 / 12.92d;
            } else {
                sr = Math.pow((sr2 + 0.055d) / 1.055d, 2.4d);
            }
            double sb4 = ((double) i4) / 255.0d;
            if (sb4 < 0.04045d) {
                sb2 = sb4 / 12.92d;
            } else {
                double sg = 0.055d + sb4;
                sb2 = Math.pow(sg / 1.055d, 2.4d);
            }
            double sg2 = 0.4124d * sb;
            dArr[0] = (sg2 + (0.3576d * sr) + (0.1805d * sb2)) * 100.0d;
            double sg3 = 0.2126d * sb;
            dArr[1] = (sg3 + (0.7152d * sr) + (0.0722d * sb2)) * 100.0d;
            double sg4 = 0.0193d * sb;
            dArr[2] = (sg4 + (0.1192d * sr) + (0.9505d * sb2)) * 100.0d;
            return;
        }
        throw new IllegalArgumentException(A07(68, 31, 82));
    }

    public static void A0A(int i2, double[] dArr) {
        A09(Color.red(i2), Color.green(i2), Color.blue(i2), dArr);
    }

    public static double[] A0B() {
        double[] dArr = A02.get();
        if (dArr == null) {
            double[] dArr2 = new double[3];
            A02.set(dArr2);
            return dArr2;
        }
        return dArr;
    }
}
