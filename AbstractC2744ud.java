package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2744ud {
    public static float A00(C1804fE c1804fE) {
        int height = c1804fE.A0I().A01();
        int width = c1804fE.A0I().A00();
        if (width > 0) {
            return height / width;
        }
        return -1.0f;
    }

    public static int A01(double d) {
        int availableWidth = (int) (((double) (AbstractC2453pw.A00().widthPixels - (AbstractC2754un.A09 * 2))) / d);
        return availableWidth;
    }

    public static int A02(int bottomMargin) {
        int ctaMargin = AbstractC2495qc.A01(16);
        int ctaTextHeight = AbstractC2721uG.A0B;
        int ctaSpacing = ctaTextHeight * 2;
        int ctaTextHeight2 = AbstractC2754un.A09;
        int ctaMargin2 = ctaMargin + ctaSpacing + (ctaTextHeight2 * 2);
        int ctaTextHeight3 = AbstractC2453pw.A00().heightPixels;
        return (ctaTextHeight3 - bottomMargin) - ctaMargin2;
    }

    public static ViewOnClickListenerC2743uc A03(ViewOnClickListenerC0953El viewOnClickListenerC0953El, String str) {
        return new ViewOnClickListenerC2743uc(viewOnClickListenerC0953El, str);
    }

    public static boolean A04(double d) {
        return d < 0.9d;
    }

    public static boolean A05(double d, int i2) {
        return A02(i2) < A01(d);
    }

    public static boolean A06(int i2, int i3, double d) {
        return i2 == 2 || A05(d, i3);
    }
}
