package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.net.TrafficStats;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ky, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CallableC2154ky implements Callable<Boolean> {
    public static byte[] A02;
    public static String[] A03 = {"jwTNBF52XqMGgcVEiQTwvXvSBsl43Bcu", "zl9XISU", "9LwyCiCzMXmNgkxTRjX8XUqiNT4UlidW", "Jar4Zz8ck96tLH67JFbLbWmYESMeU49V", "Yd8bjyjazIom6Oxe2tnjIAJyfdSlHwWG", "VgUZ5KaBAYbzt3oMIew8EQ4BA2c", "hXTgBapwd4emagenALPcDOSBW5zmdf3H", "17k"};
    public final C2153kx A00;
    public final /* synthetic */ C2155kz A01;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A03[1].length() == 32) {
                throw new RuntimeException();
            }
            A03[3] = "";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 48);
            i5++;
        }
    }

    public static void A02() {
        A02 = new byte[]{-20, -16, -28, -22, -24};
    }

    static {
        A02();
    }

    public CallableC2154ky(C2155kz c2155kz, C2153kx c2153kx) {
        this.A01 = c2155kz;
        this.A00 = c2153kx;
    }

    private final Boolean A00() throws Throwable {
        if (AbstractC2380oi.A02(this)) {
            return null;
        }
        try {
            TrafficStats.setThreadStatsTag(61453);
            C1687dJ c1687dJ = new C1687dJ(this.A00.A08, this.A00.A07, this.A00.A06, A01(0, 5, 83), this.A00.A02, this.A00.A03);
            c1687dJ.A01 = this.A00.A05;
            c1687dJ.A00 = this.A00.A04;
            if (C2158l2.A06(this.A01.A04)) {
                C2155kz.A0F.put(this.A00.A08, c1687dJ);
            }
            boolean z = this.A01.A08;
            boolean zA01 = false;
            if (A03[3].length() != 5) {
                A03[4] = "CZcPy1KhLDdCOlGcBT5xxsnRB32IUDMD";
                if (z) {
                    zA01 = C2155kz.A03(this.A01.A04.A02()).AJw(c1687dJ, false).A01();
                } else if (this.A01.A03.A0F(this.A00) != null) {
                    zA01 = true;
                }
                l5 l5Var = this.A00.A01;
                if (l5Var != null && l5Var.A02()) {
                    int iA00 = l5Var.A00();
                    int iA01 = l5Var.A01();
                    if (iA00 <= 0 || iA01 <= 0) {
                        if (this.A01.A08) {
                            A04(this.A00.A08, c1687dJ);
                        } else {
                            A03(this.A00.A04, this.A00.A05);
                        }
                    } else if (this.A01.A08) {
                        c1687dJ.A00 = iA00;
                        c1687dJ.A01 = iA01;
                        A04(this.A00.A08, c1687dJ);
                    } else {
                        A03(iA00, iA01);
                    }
                }
                return Boolean.valueOf(zA01);
            }
            throw new RuntimeException();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
            return null;
        }
    }

    private void A03(int i2, int i3) {
        Bitmap bitmapA0G = this.A01.A03.A0G(this.A01.A04, this.A00.A08, i2, i3, this.A00.A02);
        if (bitmapA0G == null) {
            return;
        }
        this.A01.A07.put(this.A00.A08, bitmapA0G);
    }

    private void A04(String str, C1687dJ c1687dJ) {
        Bitmap bitmapA00 = C2155kz.A03(this.A01.A04.A02()).AJw(c1687dJ, true).A00();
        if (bitmapA00 == null) {
            return;
        }
        this.A01.A07.put(str, bitmapA00);
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        if (AbstractC2380oi.A02(this)) {
            return null;
        }
        try {
            return A00();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
            return null;
        }
    }
}
