package com.facebook.ads.redexgen.X;

import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class FC extends AbstractC2593sC {
    public static byte[] A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public final ImageView A00;
    public final LinearLayout A01;
    public final ScrollView A02;
    public final C1888ga A03;
    public final C1027Hi A04;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 55);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A05 = new byte[]{53, 22, 20, 28, 105, 70, 69, 89, 79, 10, 107, 78, 10, 120, 79, 90, 69, 88, 94, 67, 68, 77};
    }

    static {
        A01();
        A08 = (int) (AbstractC2454px.A02 * 8.0f);
        A07 = (int) (AbstractC2454px.A02 * 10.0f);
        A06 = (int) (AbstractC2454px.A02 * 44.0f);
    }

    public FC(C1027Hi c1027Hi, InterfaceC2293nG interfaceC2293nG, String str) {
        super(c1027Hi, interfaceC2293nG, str);
        this.A04 = c1027Hi;
        this.A03 = AbstractC1889gb.A00(this.A04.A02());
        this.A00 = new ImageView(getContext());
        this.A00.setPadding(A07, A07, A07, A07);
        this.A00.setColorFilter(-10459280);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(A06, A06);
        layoutParams.gravity = 3;
        this.A00.setLayoutParams(layoutParams);
        this.A02 = new ScrollView(getContext());
        this.A02.setFillViewport(true);
        AbstractC2495qc.A0O(this.A02, -218103809);
        this.A01 = new LinearLayout(getContext());
        this.A01.setOrientation(1);
        this.A01.setPadding(A08, A08, A08, A08);
        this.A02.addView(this.A01, new FrameLayout.LayoutParams(-1, -2));
        addView(this.A02, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0O() {
        this.A00.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.CROSS));
        this.A00.setOnClickListener(new ViewOnClickListenerC2612sV(this));
        this.A00.setContentDescription(A00(4, 18, 29));
        C2597sG c2597sG = new C2597sG(this.A04);
        c2597sG.setData(this.A03.A0H(), EnumC2506qn.HIDE_AD);
        c2597sG.setOnClickListener(new ViewOnClickListenerC2613sW(this, c2597sG));
        C2597sG c2597sG2 = new C2597sG(this.A04);
        c2597sG2.setData(this.A03.A0L(), EnumC2506qn.REPORT_AD);
        c2597sG2.setOnClickListener(new ViewOnClickListenerC2614sX(this, c2597sG2));
        C2597sG c2597sG3 = new C2597sG(this.A04);
        c2597sG3.setData(this.A03.A0M(), EnumC2506qn.AD_CHOICES_ICON);
        c2597sG3.setOnClickListener(new ViewOnClickListenerC2615sY(this, c2597sG3));
        LinearLayout.LayoutParams menuParams = new LinearLayout.LayoutParams(-2, -2);
        menuParams.setMargins(A08, A08, A08, A08);
        menuParams.gravity = 17;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        AbstractC2495qc.A0X(this.A01);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(linearLayout, layoutParams);
        linearLayout.addView(c2597sG, menuParams);
        linearLayout.addView(c2597sG2, menuParams);
        linearLayout.addView(c2597sG3, menuParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0P() {
        AbstractC2495qc.A0J(this);
        AbstractC2495qc.A0K(this);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0Q(C1892ge c1892ge, EnumC1890gc enumC1890gc) {
        String strA0H;
        EnumC2506qn enumC2506qn;
        int i2;
        this.A00.setOnClickListener(null);
        if (enumC1890gc == EnumC1890gc.A05) {
            strA0H = this.A03.A0F();
            enumC2506qn = EnumC2506qn.REPORT_AD;
            i2 = -552389;
        } else {
            strA0H = this.A03.A0H();
            enumC2506qn = EnumC2506qn.HIDE_AD;
            i2 = -13272859;
        }
        C2590s9 c2590s9A0H = new C2590s9(this.A04, this.A0D).A0H(strA0H);
        String title = this.A03.A0D();
        C2590s9 c2590s9A0G = c2590s9A0H.A0G(title);
        String title2 = c1892ge.A04();
        C2591sA adHiddenView = c2590s9A0G.A0E(title2).A0J(false).A0D(enumC2506qn).A0C(i2).A0K(false).A0I(false).A0L();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        AbstractC2495qc.A0X(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(adHiddenView, layoutParams);
        super.A0Q(c1892ge, enumC1890gc);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final void A0R(C1892ge c1892ge, EnumC1890gc enumC1890gc) {
        boolean isReportFlow = enumC1890gc == EnumC1890gc.A05;
        C2611sU c2611sU = new C2611sU(this.A04, c1892ge, this.A0D, isReportFlow ? EnumC2506qn.REPORT_AD : EnumC2506qn.HIDE_AD);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, 0);
        layoutParams.gravity = 17;
        layoutParams.weight = 1.0f;
        this.A00.setImageBitmap(AbstractC2507qo.A01(EnumC2506qn.BACK_ARROW));
        this.A00.setOnClickListener(new ViewOnClickListenerC2616sZ(this));
        this.A00.setContentDescription(A00(0, 4, 64));
        AbstractC2495qc.A0X(this.A01);
        this.A02.fullScroll(33);
        this.A01.removeAllViews();
        this.A01.addView(this.A00);
        this.A01.addView(c2611sU, layoutParams);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC2593sC
    public final boolean A0S() {
        return true;
    }
}
